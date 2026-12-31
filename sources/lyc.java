// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class lyc extends TLObject {
    public bnc peer;

    public static lyc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tycVar;
        switch (i) {
            case -1779253276:
                tycVar = new tyc();
                break;
            case -1269320843:
                tycVar = new pyc();
                break;
            case -670195363:
                tycVar = new myc();
                break;
            case -382740222:
                tycVar = new qyc();
                break;
            case -110658899:
                tycVar = new nyc();
                break;
            case 621656824:
                tycVar = new syc();
                break;
            case 1617438738:
                tycVar = new oyc();
                break;
            case 2069236235:
                tycVar = new ryc();
                break;
            default:
                tycVar = null;
                break;
        }
        return (lyc) TLObject.TLdeserialize("StarsTransactionPeer", tycVar, inputSerializedData, i, z);
    }
}
