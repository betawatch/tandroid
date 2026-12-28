// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class bcd extends TLObject {
    public static bcd a(InputSerializedData inputSerializedData, int i, boolean z) {
        bcd bcdVar;
        if (i != -1963942446) {
            bcdVar = i != 223655517 ? null : new dcd();
        } else {
            ccd ccdVar = new ccd();
            ccdVar.sets = new ArrayList<>();
            bcdVar = ccdVar;
        }
        return (bcd) TLObject.TLdeserialize("messages.FoundStickerSets", bcdVar, inputSerializedData, i, z);
    }
}
