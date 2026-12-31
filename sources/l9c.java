// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class l9c extends TLObject {
    public String few_value;
    public String key;
    public String many_value;
    public String one_value;
    public String other_value;
    public String two_value;
    public String value;
    public String zero_value;

    public static l9c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (l9c) TLObject.TLdeserialize("LangPackString", i != -892239370 ? i != 695856818 ? i != 1816636575 ? null : new o9c() : new n9c() : new m9c(), inputSerializedData, i, z);
    }
}
