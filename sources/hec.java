// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hec extends gec {
    public final /* synthetic */ byte a;

    public hec(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.vcard = "";
                break;
        }
    }

    @Override // gec, org.telegram.tgnet.TLObject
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
