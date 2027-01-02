// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class irc extends erc {
    public Boolean bot;
    public int flags;
    public Boolean premium;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "requestPeerTypeUser";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.bot = Boolean.valueOf(inputSerializedData.readBool(z));
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.premium = Boolean.valueOf(inputSerializedData.readBool(z));
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1597737472);
        int flag = TLObject.setFlag(this.flags, 1, this.bot != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.premium != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeBool(this.bot.booleanValue());
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeBool(this.premium.booleanValue());
        }
    }
}
