// default package

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class q03 {
    public final q83 a;
    public final d57 b;

    public q03(q83 q83Var, bi4 bi4Var) {
        this.a = q83Var;
        this.b = new d57(bi4Var);
    }

    public final String a(String str) {
        String substring;
        d57 d57Var = this.b;
        synchronized (d57Var) {
            if (Objects.equals((String) d57Var.c, str)) {
                return (String) d57Var.d;
            }
            bi4 bi4Var = (bi4) d57Var.b;
            p03 p03Var = d57.n;
            File file = new File((File) bi4Var.d, str);
            file.mkdirs();
            List e = bi4.e(file.listFiles(p03Var));
            if (e.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(e, d57.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        d57 d57Var = this.b;
        synchronized (d57Var) {
            if (!Objects.equals((String) d57Var.c, str)) {
                d57.X((bi4) d57Var.b, str, (String) d57Var.d);
                d57Var.c = str;
            }
        }
    }
}
