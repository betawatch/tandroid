// default package

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class r33 {
    public final ub3 a;
    public final bb7 b;

    public r33(ub3 ub3Var, am4 am4Var) {
        this.a = ub3Var;
        this.b = new bb7(am4Var);
    }

    public final String a(String str) {
        String substring;
        bb7 bb7Var = this.b;
        synchronized (bb7Var) {
            if (Objects.equals((String) bb7Var.c, str)) {
                return (String) bb7Var.d;
            }
            am4 am4Var = (am4) bb7Var.b;
            q33 q33Var = bb7.n;
            File file = new File((File) am4Var.d, str);
            file.mkdirs();
            List e = am4.e(file.listFiles(q33Var));
            if (e.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(e, bb7.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        bb7 bb7Var = this.b;
        synchronized (bb7Var) {
            if (!Objects.equals((String) bb7Var.c, str)) {
                bb7.j0((am4) bb7Var.b, str, (String) bb7Var.d);
                bb7Var.c = str;
            }
        }
    }
}
