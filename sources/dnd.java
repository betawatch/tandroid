// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class dnd extends TLObject {
    public static dnd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1103615738) {
            tLObject = i != -958657434 ? null : new fnd();
        } else {
            end endVar = new end();
            endVar.sets = new ArrayList<>();
            endVar.unread = new ArrayList<>();
            tLObject = endVar;
        }
        return (dnd) TLObject.TLdeserialize("messages.FeaturedStickers", tLObject, inputSerializedData, i, z);
    }
}
