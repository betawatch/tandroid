// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class emc extends TLObject {
    public boolean checkbox;
    public boolean checked;
    public int flags;
    public String num;
    public int value;

    public static emc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject fmcVar;
        switch (i) {
            case -1879910928:
                fmcVar = new fmc();
                break;
            case -1730311882:
                fmcVar = new gmc();
                break;
            case 352522633:
                fmcVar = new hmc();
                break;
            case 1577484359:
                fmcVar = new imc();
                break;
            default:
                fmcVar = null;
                break;
        }
        return (emc) TLObject.TLdeserialize("PageListOrderedItem", fmcVar, inputSerializedData, i, z);
    }
}
