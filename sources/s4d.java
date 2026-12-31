// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class s4d extends a2d {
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
