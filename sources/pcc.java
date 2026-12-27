// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pcc extends x9c {
    public final /* synthetic */ byte a;

    public /* synthetic */ pcc(byte b) {
        this.a = b;
    }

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
