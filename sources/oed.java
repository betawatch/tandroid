// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class oed extends TLObject {
    public rlc current_algo;
    public String email_unconfirmed_pattern;
    public boolean has_password;
    public boolean has_recovery;
    public boolean has_secure_values;
    public String hint;
    public String login_email_pattern;
    public rlc new_algo;
    public ntc new_secure_algo;
    public int pending_reset_date;
    public byte[] secure_random;
    public byte[] srp_B;
    public long srp_id;

    public static oed a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (oed) TLObject.TLdeserialize("account.Password", i != -1787080453 ? i != 408623183 ? null : new sed() : new red(), inputSerializedData, i, z);
    }
}
