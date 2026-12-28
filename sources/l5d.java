// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l5d extends j5d {
    @Override // j5d, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-5);
        this.flags = readInt32;
        this.setup_password_required = TLObject.hasFlag(readInt32, 2);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.otherwise_relogin_days = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.tmp_sessions = inputSerializedData.readInt32(z);
        }
        this.user = qzc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
