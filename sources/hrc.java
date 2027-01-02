// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hrc extends erc {
    public boolean bot_managed;
    public int flags;
    public String suggested_name;
    public String suggested_username;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "requestPeerTypeCreateBot";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.bot_managed = TLObject.hasFlag(readInt32, 1);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.suggested_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.suggested_username = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1048699000);
        int flag = TLObject.setFlag(this.flags, 1, this.bot_managed);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.suggested_name != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.suggested_username != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.suggested_name);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.suggested_username);
        }
    }
}
