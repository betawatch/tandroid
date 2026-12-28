// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class p3d extends TLObject {
    public vhc current_algo;
    public String email_unconfirmed_pattern;
    public boolean has_password;
    public boolean has_recovery;
    public boolean has_secure_values;
    public String hint;
    public String login_email_pattern;
    public vhc new_algo;
    public umc new_secure_algo;
    public int pending_reset_date;
    public byte[] secure_random;
    public byte[] srp_B;
    public long srp_id;

    public static p3d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (p3d) TLObject.TLdeserialize("account.Password", i != -1787080453 ? i != 408623183 ? null : new t3d() : new s3d(), inputSerializedData, i, z);
    }
}
