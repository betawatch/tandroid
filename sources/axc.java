// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class axc extends zwc {
    public final /* synthetic */ byte b;

    public /* synthetic */ axc(byte b) {
        this.b = b;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.b) {
            case 0:
                return "starGiftAuctionRound";
            default:
                return "starGiftAuctionRoundExtendable";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.b) {
            case 0:
                this.num = inputSerializedData.readInt32(z);
                this.duration = inputSerializedData.readInt32(z);
                break;
            default:
                this.num = inputSerializedData.readInt32(z);
                this.duration = inputSerializedData.readInt32(z);
                this.extend_top = inputSerializedData.readInt32(z);
                this.current_window = inputSerializedData.readInt32(z);
                break;
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.b) {
            case 0:
                outputSerializedData.writeInt32(984483112);
                outputSerializedData.writeInt32(this.num);
                outputSerializedData.writeInt32(this.duration);
                break;
            default:
                outputSerializedData.writeInt32(178266597);
                outputSerializedData.writeInt32(this.num);
                outputSerializedData.writeInt32(this.duration);
                outputSerializedData.writeInt32(this.extend_top);
                outputSerializedData.writeInt32(this.current_window);
                break;
        }
    }
}
