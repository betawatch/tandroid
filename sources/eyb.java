// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class eyb extends TLObject {
    public static eyb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (eyb) TLObject.TLdeserialize("DialogPeer", i != -445792507 ? i != 795199716 ? i != 1363483106 ? null : new hyb() : new gyb() : new fyb(), inputSerializedData, i, z);
    }
}
