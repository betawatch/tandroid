// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k7d extends e2d {
    public long gift_id;
    public fxc user_state;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateStarGiftAuctionUserState";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift_id = inputSerializedData.readInt64(z);
        this.user_state = fxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-598150370);
        outputSerializedData.writeInt64(this.gift_id);
        this.user_state.serializeToStream(outputSerializedData);
    }
}
