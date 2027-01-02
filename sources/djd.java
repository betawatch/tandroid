// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class djd extends TLObject {
    public static djd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -323604576) {
            tLObject = i != 2043617685 ? null : new fjd();
        } else {
            ejd ejdVar = new ejd();
            ejdVar.categories = new ArrayList<>();
            ejdVar.selected = new ArrayList<>();
            tLObject = ejdVar;
        }
        return (djd) TLObject.TLdeserialize("feed.InterestCategories", tLObject, inputSerializedData, i, z);
    }
}
