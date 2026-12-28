// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class h2c extends TLObject {
    public long access_hash;
    public long channel_id;

    public static h2c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject m2cVar;
        switch (i) {
            case -1343524562:
                m2cVar = new m2c();
                break;
            case -292807034:
                m2cVar = new j2c();
                break;
            case -212145112:
                m2cVar = new i2c();
                break;
            case 707290417:
                m2cVar = new l2c();
                break;
            case 1536380829:
                m2cVar = new k2c();
                break;
            default:
                m2cVar = null;
                break;
        }
        return (h2c) TLObject.TLdeserialize("InputChannel", m2cVar, inputSerializedData, i, z);
    }
}
