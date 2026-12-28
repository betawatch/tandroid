// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class pac extends TLObject {
    public String few_value;
    public String key;
    public String many_value;
    public String one_value;
    public String other_value;
    public String two_value;
    public String value;
    public String zero_value;

    public static pac a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (pac) TLObject.TLdeserialize("LangPackString", i != -892239370 ? i != 695856818 ? i != 1816636575 ? null : new sac() : new rac() : new qac(), inputSerializedData, i, z);
    }
}
