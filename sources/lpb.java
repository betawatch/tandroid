// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class lpb extends TLObject {
    public long emoji_id;
    public String title;

    public static lpb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (lpb) TLObject.TLdeserialize("AiComposeTone", i != -1683135468 ? i != -805945687 ? null : new npb() : new opb(), inputSerializedData, i, z);
    }
}
