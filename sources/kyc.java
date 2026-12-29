// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kyc extends rvc {
    public final /* synthetic */ byte a;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "updateLoginToken";
            case 1:
                return "updateMasks";
            default:
                return "updateStarGiftCraftFail";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(1448076945);
                break;
            case 1:
                outputSerializedData.writeInt32(-1809079651);
                break;
            default:
                outputSerializedData.writeInt32(-1408818108);
                break;
        }
    }
}
