// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class r6c extends TLObject {
    public n8c coordinates;
    public String nft_address;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputWalletCardSticker";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = n8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.nft_address = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1474250151);
        this.coordinates.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.nft_address);
    }
}
