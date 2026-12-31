// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ofc extends nfc {
    public final /* synthetic */ byte a;

    public ofc(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.vcard = "";
                break;
        }
    }

    @Override // nfc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.phone_number = inputSerializedData.readString(z);
                this.first_name = inputSerializedData.readString(z);
                this.last_name = inputSerializedData.readString(z);
                this.vcard = inputSerializedData.readString(z);
                this.user_id = inputSerializedData.readInt32(z);
                break;
            default:
                this.phone_number = inputSerializedData.readString(z);
                this.first_name = inputSerializedData.readString(z);
                this.last_name = inputSerializedData.readString(z);
                this.user_id = inputSerializedData.readInt32(z);
                break;
        }
    }
}
