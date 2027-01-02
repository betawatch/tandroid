// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class pmd extends TLObject {
    public static pmd a(InputSerializedData inputSerializedData, int i, boolean z) {
        pmd pmdVar;
        if (i != 1155883043) {
            pmdVar = i != 1508266805 ? null : new rmd();
        } else {
            qmd qmdVar = new qmd();
            qmdVar.params = new ArrayList<>();
            pmdVar = qmdVar;
        }
        return (pmd) TLObject.TLdeserialize("messages.EmojiGameInfo", pmdVar, inputSerializedData, i, z);
    }
}
