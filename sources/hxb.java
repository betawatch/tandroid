// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hxb extends bxb {
    private int flags;
    public ArrayList<oxb> peer_types;
    public String query;
    public boolean same_peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inlineButtonTypeSwitchInline";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.same_peer = TLObject.hasFlag(readInt32, 1);
        this.query = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.peer_types = Vector.deserializeEnum(inputSerializedData, new ffb((byte) 14), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1820901387);
        int flag = TLObject.setFlag(this.flags, 1, this.same_peer);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.peer_types != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.query);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serializeEnum(outputSerializedData, this.peer_types);
        }
    }
}
