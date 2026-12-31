// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class grd extends TLObject {
    public byte[] body;
    public String destination;
    private int flags;
    public frd init_state;
    public int mode;
    public long value;

    public static grd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (grd) TLObject.TLdeserialize("payments.starGiftOnchainOfferTxMessage", -2003007979 != i ? null : new grd(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftOnchainOfferTxMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.destination = inputSerializedData.readString(z);
        this.value = inputSerializedData.readInt64(z);
        this.mode = inputSerializedData.readInt32(z);
        this.body = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.init_state = (frd) TLObject.TLdeserialize("payments.starGiftOnchainOfferTxInitState", 148300917 != readInt32 ? null : new frd(), inputSerializedData, readInt32, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2003007979);
        int flag = TLObject.setFlag(this.flags, 1, this.init_state != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.destination);
        outputSerializedData.writeInt64(this.value);
        outputSerializedData.writeInt32(this.mode);
        outputSerializedData.writeByteArray(this.body);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.init_state.serializeToStream(outputSerializedData);
        }
    }
}
