// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class omd extends TLObject {
    public static omd a(InputSerializedData inputSerializedData, int i, boolean z) {
        omd omdVar;
        if (i != -2011186869) {
            omdVar = i != 1874111879 ? null : new qmd();
        } else {
            pmd pmdVar = new pmd();
            pmdVar.groups = new ArrayList<>();
            omdVar = pmdVar;
        }
        return (omd) TLObject.TLdeserialize("messages.EmojiGroups", omdVar, inputSerializedData, i, z);
    }
}
