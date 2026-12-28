// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class upb extends TLObject {
    public static upb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (upb) TLObject.TLdeserialize("AttachMenuBots", i != -237467044 ? i != 1011024320 ? null : new wpb() : new xpb(), inputSerializedData, i, z);
    }
}
