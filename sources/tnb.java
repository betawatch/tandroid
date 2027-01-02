// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tnb extends snb {
    public final /* synthetic */ byte a;

    public /* synthetic */ tnb(byte b) {
        this.a = b;
    }

    @Override // snb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.user_id = inputSerializedData.readInt32(z);
                this.inviter_id = inputSerializedData.readInt32(z);
                this.date = inputSerializedData.readInt32(z);
                break;
            default:
                this.user_id = inputSerializedData.readInt64(z);
                this.inviter_id = inputSerializedData.readInt64(z);
                this.date = inputSerializedData.readInt32(z);
                break;
        }
    }
}
