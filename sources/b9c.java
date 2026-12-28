// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class b9c extends TLObject {
    public long access_hash;
    public long user_id;

    public static b9c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject d9cVar;
        switch (i) {
            case -1182234929:
                d9cVar = new d9c();
                break;
            case -668391402:
                d9cVar = new h9c();
                break;
            case -233744186:
                d9cVar = new c9c();
                break;
            case -138301121:
                d9cVar = new g9c();
                break;
            case 497305826:
                d9cVar = new e9c();
                break;
            case 756118935:
                d9cVar = new f9c();
                break;
            default:
                d9cVar = null;
                break;
        }
        return (b9c) TLObject.TLdeserialize("InputUser", d9cVar, inputSerializedData, i, z);
    }
}
