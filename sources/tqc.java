// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tqc extends sqc {
    @Override // sqc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-241);
        this.flags = readInt32;
        this.canceled = TLObject.hasFlag(readInt32, 1);
        this.can_refulfill = TLObject.hasFlag(this.flags, 2);
        this.missing_balance = TLObject.hasFlag(this.flags, 4);
        this.id = inputSerializedData.readString(z);
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.until_date = inputSerializedData.readInt32(z);
        this.pricing = rqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.chat_invite_hash = inputSerializedData.readString(z);
        }
    }
}
