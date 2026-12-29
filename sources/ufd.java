// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ufd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static ufd a(InputSerializedData inputSerializedData, int i, boolean z) {
        wfd wfdVar;
        if (i == -1334846497) {
            wfdVar = new wfd();
        } else if (i != -352454890) {
            wfdVar = null;
        } else {
            vfd vfdVar = new vfd();
            vfdVar.reactions = new ArrayList<>();
            wfdVar = vfdVar;
        }
        return (ufd) TLObject.TLdeserialize("messages.Reactions", wfdVar, inputSerializedData, i, z);
    }
}
