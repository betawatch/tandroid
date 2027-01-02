// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jec extends iec {
    public final /* synthetic */ byte a;

    public jec(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                break;
            default:
                this.emoticon = "";
                break;
        }
    }

    @Override // iec, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.value = inputSerializedData.readInt32(z);
                break;
            default:
                this.value = inputSerializedData.readInt32(z);
                this.emoticon = inputSerializedData.readString(z);
                break;
        }
    }
}
