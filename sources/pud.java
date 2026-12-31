// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pud extends TLObject {
    public static final /* synthetic */ int a = 0;
    public s9c coordinates;
    public wud nft;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.cardSticker";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = s9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.nft = wud.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-218035014);
        this.coordinates.serializeToStream(outputSerializedData);
        this.nft.serializeToStream(outputSerializedData);
    }
}
