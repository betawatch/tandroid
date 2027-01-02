// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class g8c extends TLObject {
    public String key;
    public String value;

    public static g8c a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (g8c) TLObject.TLdeserialize("LangPackString", i != -892239370 ? i != 695856818 ? i != 1816636575 ? null : new j8c() : new i8c() : new h8c(), inputSerializedData, i, z);
    }
}
