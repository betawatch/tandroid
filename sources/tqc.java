// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class tqc implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ OutputSerializedData b;

    public /* synthetic */ tqc(OutputSerializedData outputSerializedData, byte b) {
        this.a = b;
        this.b = outputSerializedData;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        OutputSerializedData outputSerializedData = this.b;
        switch (b) {
            case 0:
                outputSerializedData.writeInt64(((Long) obj).longValue());
                break;
            case 1:
                outputSerializedData.writeInt32(((Integer) obj).intValue());
                break;
            case 2:
                outputSerializedData.writeByteArray((byte[]) obj);
                break;
            default:
                outputSerializedData.writeString((String) obj);
                break;
        }
    }
}
