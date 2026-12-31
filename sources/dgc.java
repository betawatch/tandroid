// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dgc extends agc {
    public final /* synthetic */ byte a;

    public /* synthetic */ dgc(byte b) {
        this.a = b;
    }

    @Override // agc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = (inputSerializedData.readInt32(z) & (-45)) | 16;
                this.flags = readInt32;
                this.only_new_subscribers = TLObject.hasFlag(readInt32, 1);
                this.channels = Vector.deserializeLong(inputSerializedData, z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.countries_iso2 = Vector.deserializeString(inputSerializedData, z);
                }
                this.quantity = inputSerializedData.readInt32(z);
                this.months = inputSerializedData.readInt32(z);
                this.until_date = inputSerializedData.readInt32(z);
                break;
            default:
                int readInt322 = (inputSerializedData.readInt32(z) & (-33)) | 16;
                this.flags = readInt322;
                this.only_new_subscribers = TLObject.hasFlag(readInt322, 1);
                this.winners_are_visible = TLObject.hasFlag(this.flags, 4);
                this.channels = Vector.deserializeLong(inputSerializedData, z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.countries_iso2 = Vector.deserializeString(inputSerializedData, z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.prize_description = inputSerializedData.readString(z);
                }
                this.quantity = inputSerializedData.readInt32(z);
                this.months = inputSerializedData.readInt32(z);
                this.until_date = inputSerializedData.readInt32(z);
                break;
        }
    }
}
