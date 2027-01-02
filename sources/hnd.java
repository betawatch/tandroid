// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class hnd extends TLObject {
    public static hnd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1963942446) {
            tLObject = i != 223655517 ? null : new jnd();
        } else {
            ind indVar = new ind();
            indVar.sets = new ArrayList<>();
            tLObject = indVar;
        }
        return (hnd) TLObject.TLdeserialize("messages.FoundStickerSets", tLObject, inputSerializedData, i, z);
    }
}
