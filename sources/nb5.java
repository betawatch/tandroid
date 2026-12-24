// default package

import android.util.Base64;
import org.json.JSONObject;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class nb5 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final boolean f;

    public nb5(JSONObject jSONObject) {
        String string = jSONObject.getString("address");
        this.a = string;
        if (string.contains(":") || !WalletEngine2.isValidAddress(string)) {
            vi6.i("Expected a friendly destination address");
            throw null;
        }
        this.f = (Base64.decode(string.replace('-', '+').replace('_', '/'), 2)[0] & Byte.MAX_VALUE) == 17;
        Object obj = jSONObject.get("amount");
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.matches("[0-9]+")) {
                long parseLong = Long.parseLong(str);
                this.e = parseLong;
                if (jSONObject.has("extra_currency") && jSONObject.getJSONObject("extra_currency").length() != 0) {
                    vi6.i("Extra currencies are not supported");
                    throw null;
                }
                if (parseLong < 0) {
                    vi6.i("Transfer amount must not be negative");
                    throw null;
                }
                String string2 = jSONObject.has("payload") ? jSONObject.getString("payload") : null;
                this.b = string2;
                String string3 = jSONObject.has("stateInit") ? jSONObject.getString("stateInit") : null;
                this.c = string3;
                if ((string2 == null || WalletEngine2.isValidCellBoc(string2)) && (string3 == null || WalletEngine2.isValidCellBoc(string3))) {
                    this.d = WalletEngine2.textCommentFromBody(string2);
                    return;
                } else {
                    vi6.i("Invalid transaction cell");
                    throw null;
                }
            }
        }
        vi6.i("Invalid transfer amount");
        throw null;
    }
}
