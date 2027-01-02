// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class pvc extends TLObject {
    public static pvc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1427448608) {
            tLObject = i != 2050977279 ? null : new rvc();
        } else {
            qvc qvcVar = new qvc();
            qvcVar.backdrops = new ArrayList<>();
            tLObject = qvcVar;
        }
        return (pvc) TLObject.TLdeserialize("ShareThemeBackdrops", tLObject, inputSerializedData, i, z);
    }
}
