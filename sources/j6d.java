// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class j6d extends TLObject {
    public nkc current_algo;
    public String email_unconfirmed_pattern;
    public boolean has_password;
    public boolean has_recovery;
    public boolean has_secure_values;
    public String hint;
    public String login_email_pattern;
    public nkc new_algo;
    public mpc new_secure_algo;
    public int pending_reset_date;
    public byte[] secure_random;
    public byte[] srp_B;
    public long srp_id;

    public static j6d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (j6d) TLObject.TLdeserialize("account.Password", i != -1787080453 ? i != 408623183 ? null : new n6d() : new m6d(), inputSerializedData, i, z);
    }
}
