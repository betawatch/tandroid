// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class pkf implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ OutputSerializedData b;

    public /* synthetic */ pkf(OutputSerializedData outputSerializedData, byte b) {
        this.a = b;
        this.b = outputSerializedData;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        OutputSerializedData outputSerializedData = this.b;
        switch (b) {
            case 0:
                outputSerializedData.writeString((String) obj);
                break;
            case 1:
                outputSerializedData.writeInt64(((Long) obj).longValue());
                break;
            case 2:
                outputSerializedData.writeInt32(((Integer) obj).intValue());
                break;
            case 3:
                ((TLEnum) obj).serializeToStream(outputSerializedData);
                break;
            default:
                outputSerializedData.writeByteArray((byte[]) obj);
                break;
        }
    }
}
