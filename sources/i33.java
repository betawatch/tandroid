// default package

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i33 {
    public final lb3 a;
    public final fa7 b;

    public i33(lb3 lb3Var, sl4 sl4Var) {
        this.a = lb3Var;
        this.b = new fa7(sl4Var);
    }

    public final String a(String str) {
        String substring;
        fa7 fa7Var = this.b;
        synchronized (fa7Var) {
            if (Objects.equals((String) fa7Var.c, str)) {
                return (String) fa7Var.d;
            }
            sl4 sl4Var = (sl4) fa7Var.b;
            h33 h33Var = fa7.n;
            File file = new File((File) sl4Var.d, str);
            file.mkdirs();
            List e = sl4.e(file.listFiles(h33Var));
            if (e.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(e, fa7.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        fa7 fa7Var = this.b;
        synchronized (fa7Var) {
            if (!Objects.equals((String) fa7Var.c, str)) {
                fa7.h0((sl4) fa7Var.b, str, (String) fa7Var.d);
                fa7Var.c = str;
            }
        }
    }
}
