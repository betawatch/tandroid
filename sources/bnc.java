// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class bnc extends TLObject {
    public long channel_id;
    public long chat_id;
    public long user_id;

    public static bnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject xncVar;
        switch (i) {
            case -1649296275:
                xncVar = new xnc();
                break;
            case -1566230754:
                xncVar = new snc();
                break;
            case -1160714821:
                xncVar = new vnc();
                break;
            case -1109531342:
                xncVar = new tnc();
                break;
            case 918946202:
                xncVar = new unc();
                break;
            case 1498486562:
                xncVar = new wnc();
                break;
            default:
                xncVar = null;
                break;
        }
        return (bnc) TLObject.TLdeserialize("Peer", xncVar, inputSerializedData, i, z);
    }
}
