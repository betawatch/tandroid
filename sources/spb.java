// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class spb extends rpb {
    public final /* synthetic */ byte a;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "contactLinkContact";
            case 1:
                return "contactLinkNone";
            default:
                return "contactLinkUnknown";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-721239344);
                break;
            case 1:
                outputSerializedData.writeInt32(-17968211);
                break;
            default:
                outputSerializedData.writeInt32(1599050311);
                break;
        }
    }
}
