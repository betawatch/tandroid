// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m1c extends l1c {
    public final /* synthetic */ byte a;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "emailVerifyPurposeLoginChange";
            default:
                return "emailVerifyPurposePassport";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(1383932651);
                break;
            default:
                outputSerializedData.writeInt32(-1141565819);
                break;
        }
    }
}
