// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o3d extends a2d {
    private int flags;
    public bnc peer;
    public ArrayList<Integer> messages = new ArrayList<>();
    public ArrayList<Integer> sent_messages = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateDeleteScheduledMessages";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages = Vector.deserializeInt(inputSerializedData, z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.sent_messages = Vector.deserializeInt(inputSerializedData, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-223929981);
        outputSerializedData.writeInt32(this.flags);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.messages);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeInt(outputSerializedData, this.sent_messages);
        }
    }
}
