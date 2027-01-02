// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class aob extends znb {
    public final /* synthetic */ byte a;

    public /* synthetic */ aob(byte b) {
        this.a = b;
    }

    @Override // znb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.flags = inputSerializedData.readInt32(z);
                this.chat_id = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.self_participant = qnb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                    break;
                }
                break;
            default:
                this.chat_id = inputSerializedData.readInt32(z);
                break;
        }
    }
}
