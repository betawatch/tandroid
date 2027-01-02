// default package

import org.telegram.tgnet.InputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bub extends ytb {
    public final /* synthetic */ byte a;

    public /* synthetic */ bub(byte b) {
        this.a = b;
    }

    @Override // ytb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.flags |= 1;
                this.document_id = inputSerializedData.readInt64(z);
                this.until = inputSerializedData.readInt32(z);
                break;
            default:
                this.document_id = inputSerializedData.readInt64(z);
                break;
        }
    }
}
