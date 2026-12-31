// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ifd extends TLObject {
    public static ifd a(InputSerializedData inputSerializedData, int i, boolean z) {
        ifd ifdVar;
        if (i != -1707242387) {
            ifdVar = i != -199313886 ? null : new kfd();
        } else {
            jfd jfdVar = new jfd();
            jfdVar.themes = new ArrayList<>();
            ifdVar = jfdVar;
        }
        return (ifd) TLObject.TLdeserialize("account.Themes", ifdVar, inputSerializedData, i, z);
    }
}
