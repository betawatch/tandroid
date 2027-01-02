// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dwc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public cwc gift;
    public bxc state;
    public fxc user_state;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftActiveAuctionState";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = cwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.state = bxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user_state = fxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-753154979);
        this.gift.serializeToStream(outputSerializedData);
        this.state.serializeToStream(outputSerializedData);
        this.user_state.serializeToStream(outputSerializedData);
    }
}
