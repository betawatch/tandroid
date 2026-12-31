// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class c0c extends TLObject {
    public long access_hash;
    public long channel_id;

    public static c0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject h0cVar;
        switch (i) {
            case -1343524562:
                h0cVar = new h0c();
                break;
            case -292807034:
                h0cVar = new e0c();
                break;
            case -212145112:
                h0cVar = new d0c();
                break;
            case 707290417:
                h0cVar = new g0c();
                break;
            case 1536380829:
                h0cVar = new f0c();
                break;
            default:
                h0cVar = null;
                break;
        }
        return (c0c) TLObject.TLdeserialize("InputChannel", h0cVar, inputSerializedData, i, z);
    }
}
