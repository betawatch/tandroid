// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hoc extends goc {
    public final /* synthetic */ byte a;

    public /* synthetic */ hoc(byte b) {
        this.a = b;
    }

    @Override // goc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.text = ndi.a(inputSerializedData.readString(z));
                this.option = inputSerializedData.readByteArray(z);
                break;
            default:
                this.text = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.option = inputSerializedData.readByteArray(z);
                break;
        }
    }
}
