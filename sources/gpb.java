// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gpb extends fpb {
    public final /* synthetic */ byte a;

    public /* synthetic */ gpb(byte b) {
        this.a = b;
    }

    @Override // fpb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.id = inputSerializedData.readInt32(z);
                this.title = inputSerializedData.readString(z);
                break;
            default:
                this.id = inputSerializedData.readInt32(z);
                this.title = inputSerializedData.readString(z);
                inputSerializedData.readInt32(z);
                break;
        }
    }
}
