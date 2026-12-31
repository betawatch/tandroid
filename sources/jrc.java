// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class jrc extends TLObject {
    public static jrc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i == -1917633461) {
            tLObject = new mrc();
        } else if (i != -253435722) {
            tLObject = i != 1862904881 ? null : new krc();
        } else {
            lrc lrcVar = new lrc();
            lrcVar.options = new ArrayList<>();
            tLObject = lrcVar;
        }
        return (jrc) TLObject.TLdeserialize("ReportResult", tLObject, inputSerializedData, i, z);
    }
}
