// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class fjc extends TLObject {
    public static fjc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject hjcVar;
        switch (i) {
            case -2096391452:
                hjcVar = new hjc();
                break;
            case -1746354498:
                hjcVar = new gjc();
                break;
            case -9666487:
                hjcVar = new jjc();
                break;
            case 1863070943:
                hjcVar = new ijc();
                break;
            default:
                hjcVar = null;
                break;
        }
        return (fjc) TLObject.TLdeserialize("NotificationSound", hjcVar, inputSerializedData, i, z);
    }
}
