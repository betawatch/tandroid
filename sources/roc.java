// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class roc extends TLObject {
    public static roc a(InputSerializedData inputSerializedData, int i, boolean z) {
        roc rocVar;
        if (i != -1427448608) {
            rocVar = i != 2050977279 ? null : new toc();
        } else {
            soc socVar = new soc();
            socVar.backdrops = new ArrayList<>();
            rocVar = socVar;
        }
        return (roc) TLObject.TLdeserialize("ShareThemeBackdrops", rocVar, inputSerializedData, i, z);
    }
}
