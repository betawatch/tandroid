// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class n6d extends m6d {
    @Override // m6d, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-65);
        this.flags = readInt32;
        this.has_recovery = TLObject.hasFlag(readInt32, 1);
        this.has_secure_values = TLObject.hasFlag(this.flags, 2);
        this.has_password = TLObject.hasFlag(this.flags, 4);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.current_algo = nkc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.srp_B = inputSerializedData.readByteArray(z);
            this.srp_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.hint = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.email_unconfirmed_pattern = inputSerializedData.readString(z);
        }
        this.new_algo = nkc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_secure_algo = mpc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.secure_random = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.pending_reset_date = inputSerializedData.readInt32(z);
        }
    }
}
