// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class qwb extends TLObject {
    public static qwb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qwb) TLObject.TLdeserialize("ChatReactions", i != -352570692 ? i != 1385335754 ? i != 1713193015 ? null : new twb() : new rwb() : new swb(), inputSerializedData, i, z);
    }
}
