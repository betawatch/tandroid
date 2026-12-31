// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class aoc extends TLObject {
    public String slug;

    public static aoc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject eocVar;
        switch (i) {
            case -2048646399:
                eocVar = new eoc();
                break;
            case -1615072777:
                eocVar = new doc();
                break;
            case -527056480:
                eocVar = new coc((byte) 0);
                break;
            case -84416311:
                eocVar = new boc();
                break;
            case 1471006352:
                eocVar = new coc((byte) 1);
                break;
            default:
                eocVar = null;
                break;
        }
        return (aoc) TLObject.TLdeserialize("PhoneCallDiscardReason", eocVar, inputSerializedData, i, z);
    }
}
