// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uud extends TLObject {
    public static final /* synthetic */ int a = 0;
    public n8c coordinates;
    public bvd nft;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.cardSticker";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = n8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.nft = bvd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-218035014);
        this.coordinates.serializeToStream(outputSerializedData);
        this.nft.serializeToStream(outputSerializedData);
    }
}
