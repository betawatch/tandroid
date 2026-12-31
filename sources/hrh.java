// default package

import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class hrh {
    public static m13 a(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        try {
            int hashCode = str.hashCode();
            if (hashCode != -1678407252) {
                if (hashCode != -543568185) {
                    if (hashCode == -95037569 && str.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                        try {
                            String string = bundle.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON");
                            string.getClass();
                            return new c23(string, bundle);
                        } catch (Exception unused) {
                            throw new zt4();
                        }
                    }
                } else if (str.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                    return new n13("android.credentials.TYPE_PASSWORD_CREDENTIAL", bundle);
                }
                throw new zt4();
            }
            if (str.equals("androidx.credentials.TYPE_DIGITAL_CREDENTIAL")) {
                try {
                    String string2 = bundle.getString("androidx.credentials.BUNDLE_KEY_RESPONSE_JSON");
                    string2.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("androidx.credentials.BUNDLE_KEY_RESPONSE_JSON", string2);
                    n13 n13Var = new n13("androidx.credentials.TYPE_DIGITAL_CREDENTIAL", bundle2);
                    if (string2.length() != 0) {
                        try {
                            new JSONObject(string2);
                            return n13Var;
                        } catch (Exception unused2) {
                        }
                    }
                    throw new IllegalArgumentException("responseJson must not be empty, and must be a valid JSON");
                } catch (Exception unused3) {
                    throw new zt4();
                }
            }
            throw new zt4();
        } catch (zt4 unused4) {
            n13 n13Var2 = new n13(str, bundle);
            if (str.length() > 0) {
                return n13Var2;
            }
            qf6.j("type should not be empty");
            return null;
        }
    }
}
