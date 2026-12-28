// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class qmc extends TLObject {
    public static qmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qmc) TLObject.TLdeserialize("SecureFile", i != -534283678 ? i != 1679398724 ? i != 2097791614 ? null : new rmc() : new smc() : new tmc(), inputSerializedData, i, z);
    }
}
