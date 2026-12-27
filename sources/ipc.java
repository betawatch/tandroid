// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ipc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public TL_stories.MediaAreaCoordinates coordinates;
    public TL_wallet.nftItem nft;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.cardSticker";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = TL_stories.MediaAreaCoordinates.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.nft = TL_wallet.nftItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-218035014);
        this.coordinates.serializeToStream(outputSerializedData);
        this.nft.serializeToStream(outputSerializedData);
    }
}
