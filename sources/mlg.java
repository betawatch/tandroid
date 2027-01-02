// default package

import android.util.Base64;
import android.util.Log;
import java.io.IOException;

/* loaded from: classes.dex */
public final class mlg extends sjg {
    public final Object i;
    public String j;
    public ioh k;

    public mlg(mlf mlfVar, String str, ioh iohVar) {
        super(mlfVar, str, iohVar);
        this.i = new Object();
    }

    @Override // sjg
    public final Object d(String str) {
        ioh iohVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    ioh g = ioh.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                iohVar = this.k;
            }
            return iohVar;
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
