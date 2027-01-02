// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class uqc extends rqc {
    int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "replyKeyboardForceReply";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.single_use = TLObject.hasFlag(readInt32, 2);
        this.selective = TLObject.hasFlag(this.flags, 4);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.placeholder = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2035021048);
        int flag = TLObject.setFlag(this.flags, 2, this.single_use);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.selective);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.placeholder != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.placeholder);
        }
    }
}
