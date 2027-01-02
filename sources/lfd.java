// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class lfd extends TLObject {
    public static lfd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -1707242387) {
            tLObject = i != -199313886 ? null : new nfd();
        } else {
            mfd mfdVar = new mfd();
            mfdVar.themes = new ArrayList<>();
            tLObject = mfdVar;
        }
        return (lfd) TLObject.TLdeserialize("account.Themes", tLObject, inputSerializedData, i, z);
    }
}
