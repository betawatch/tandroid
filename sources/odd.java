// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class odd extends TLObject {
    public long hash;

    public static odd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (odd) TLObject.TLdeserialize("messages.SavedReactionTags", i != -2003084817 ? i != 844731658 ? null : new pdd() : new qdd(), inputSerializedData, i, z);
    }
}
