// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class s8d extends TLObject {
    public static s8d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i == -1445536993) {
            tLObject = new u8d();
        } else if (i != -1110810265) {
            tLObject = i != 1648005024 ? null : new t8d();
        } else {
            v8d v8dVar = new v8d();
            v8dVar.match_codes = new ArrayList<>();
            tLObject = v8dVar;
        }
        return (s8d) TLObject.TLdeserialize("UrlAuthResult", tLObject, inputSerializedData, i, z);
    }
}
