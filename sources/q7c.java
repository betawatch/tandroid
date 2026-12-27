// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q7c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public TL_stars.StarGift gift;
    public TL_stars.StarGiftAuctionState state;
    public TL_stars.TL_StarGiftAuctionUserState user_state;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftActiveAuctionState";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.state = TL_stars.StarGiftAuctionState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user_state = TL_stars.TL_StarGiftAuctionUserState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-753154979);
        this.gift.serializeToStream(outputSerializedData);
        this.state.serializeToStream(outputSerializedData);
        this.user_state.serializeToStream(outputSerializedData);
    }
}
