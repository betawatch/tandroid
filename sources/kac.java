// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kac extends jac {
    public final /* synthetic */ byte a;

    public /* synthetic */ kac(byte b) {
        this.a = b;
    }

    @Override // jac, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.flags = inputSerializedData.readInt32(z) & (-3);
                this.currency = inputSerializedData.readString(z);
                this.amount = inputSerializedData.readInt64(z);
                this.days = inputSerializedData.readInt32(z) * 30;
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.cryptoCurrency = inputSerializedData.readString(z);
                    this.cryptoAmount = inputSerializedData.readInt64(z);
                    break;
                }
                break;
            default:
                this.flags = inputSerializedData.readInt32(z);
                this.currency = inputSerializedData.readString(z);
                this.amount = inputSerializedData.readInt64(z);
                this.days = inputSerializedData.readInt32(z) * 30;
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.cryptoCurrency = inputSerializedData.readString(z);
                    this.cryptoAmount = inputSerializedData.readInt64(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.message = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                    break;
                }
                break;
        }
    }
}
