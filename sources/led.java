// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class led extends TLObject {
    public umc current_algo;
    public String email_unconfirmed_pattern;
    public boolean has_password;
    public boolean has_recovery;
    public boolean has_secure_values;
    public String hint;
    public String login_email_pattern;
    public umc new_algo;
    public vtc new_secure_algo;
    public int pending_reset_date;
    public byte[] secure_random;
    public byte[] srp_B;
    public long srp_id;

    public static led a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (led) TLObject.TLdeserialize("account.Password", i != -1787080453 ? i != 408623183 ? null : new ped() : new oed(), inputSerializedData, i, z);
    }
}
