// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oxb extends TLObject {
    public int flags;
    public ArrayList<bnc> peers;
    public boolean revoked;
    public String title;
    public String url;

    public static oxb a(InputSerializedData inputSerializedData, int i, boolean z) {
        oxb oxbVar;
        if (206668204 != i) {
            oxbVar = null;
        } else {
            oxbVar = new oxb();
            oxbVar.peers = new ArrayList<>();
        }
        return (oxb) TLObject.TLdeserialize("exportedChatlistInvite", oxbVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "exportedChatlistInvite";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        this.url = inputSerializedData.readString(z);
        this.peers = Vector.deserialize(inputSerializedData, new u27((byte) 26), z);
        this.revoked = TLObject.hasFlag(this.flags, 1);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(206668204);
        int flag = TLObject.setFlag(this.flags, 1, this.revoked);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.url);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
