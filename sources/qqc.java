// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class qqc extends TLObject {
    public long tag_long_id;

    public static qqc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject uqcVar;
        switch (i) {
            case -1992950669:
                uqcVar = new uqc();
                break;
            case 455247544:
                uqcVar = new vqc();
                break;
            case 1379771627:
                uqcVar = new xqc();
                break;
            case 2046153753:
                uqcVar = new wqc();
                break;
            default:
                uqcVar = null;
                break;
        }
        return (qqc) TLObject.TLdeserialize("Reaction", uqcVar, inputSerializedData, i, z);
    }
}
