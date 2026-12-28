// default package

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class u8f implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ OutputSerializedData b;

    public /* synthetic */ u8f(OutputSerializedData outputSerializedData, byte b) {
        this.a = b;
        this.b = outputSerializedData;
    }

    @Override // d8f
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
