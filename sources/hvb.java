// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hvb extends TLObject {
    public int flags;
    public ArrayList<ylc> peers;
    public boolean revoked;
    public String title;
    public String url;

    public static hvb a(InputSerializedData inputSerializedData, int i, boolean z) {
        hvb hvbVar;
        if (206668204 != i) {
            hvbVar = null;
        } else {
            hvbVar = new hvb();
            hvbVar.peers = new ArrayList<>();
        }
        return (hvb) TLObject.TLdeserialize("exportedChatlistInvite", hvbVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "exportedChatlistInvite";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.revoked = TLObject.hasFlag(readInt32, 1);
        this.title = inputSerializedData.readString(z);
        this.url = inputSerializedData.readString(z);
        this.peers = Vector.deserialize(inputSerializedData, new m07((byte) 26), z);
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
