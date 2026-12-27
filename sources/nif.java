// default package

import android.util.Base64;
import android.util.Log;
import java.io.IOException;

/* loaded from: classes.dex */
public final class nif extends tgf {
    public final Object i;
    public String j;
    public llg k;

    public nif(sg8 sg8Var, String str, llg llgVar) {
        super(sg8Var, str, llgVar);
        this.i = new Object();
    }

    @Override // tgf
    public final Object d(String str) {
        llg llgVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    llg g = llg.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                llgVar = this.k;
            }
            return llgVar;
        } catch (IOException | IllegalArgumentException unused) {
            String str2 = this.b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + str2.length() + 27);
            sb.append("Invalid byte[] value for ");
            sb.append(str2);
            sb.append(": ");
            sb.append(str);
            Log.e("PhenotypeFlag", sb.toString());
            return null;
        }
    }
}
