// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class tmd extends TLObject {
    public static tmd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2011186869) {
            tLObject = i != 1874111879 ? null : new vmd();
        } else {
            umd umdVar = new umd();
            umdVar.groups = new ArrayList<>();
            tLObject = umdVar;
        }
        return (tmd) TLObject.TLdeserialize("messages.EmojiGroups", tLObject, inputSerializedData, i, z);
    }
}
