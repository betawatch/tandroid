// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class okf implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ OutputSerializedData b;

    public /* synthetic */ okf(OutputSerializedData outputSerializedData, byte b) {
        this.a = b;
        this.b = outputSerializedData;
    }

    @Override // xjf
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
