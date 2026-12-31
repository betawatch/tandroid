// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class lzb extends TLObject {
    public static lzb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject nzbVar;
        switch (i) {
            case 125026432:
                nzbVar = new nzb();
                break;
            case 235681199:
                nzbVar = new ozb();
                break;
            case 530584407:
                nzbVar = new pzb();
                break;
            case 535407039:
                nzbVar = new mzb();
                break;
            default:
                nzbVar = null;
                break;
        }
        return (lzb) TLObject.TLdeserialize("InputAiComposeTone", nzbVar, inputSerializedData, i, z);
    }
}
