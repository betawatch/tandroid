// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pyb extends nyb {
    public final /* synthetic */ byte a;

    public pyb(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.access_hash = 0L;
                break;
        }
    }

    @Override // nyb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this._long = inputSerializedData.readDouble(z);
                this.lat = inputSerializedData.readDouble(z);
                this.access_hash = inputSerializedData.readInt64(z);
                break;
            default:
                this._long = inputSerializedData.readDouble(z);
                this.lat = inputSerializedData.readDouble(z);
                break;
        }
    }
}
