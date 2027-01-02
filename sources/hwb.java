// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hwb extends fwb {
    public final /* synthetic */ byte a;

    public hwb(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.access_hash = 0L;
                break;
        }
    }

    @Override // fwb, org.telegram.tgnet.TLObject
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
