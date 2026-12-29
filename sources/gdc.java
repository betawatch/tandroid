// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class gdc extends TLObject {
    public String few_value;
    public String key;
    public String many_value;
    public String one_value;
    public String other_value;
    public String two_value;
    public String value;
    public String zero_value;

    public static gdc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (gdc) TLObject.TLdeserialize("LangPackString", i != -892239370 ? i != 695856818 ? i != 1816636575 ? null : new jdc() : new idc() : new hdc(), inputSerializedData, i, z);
    }
}
