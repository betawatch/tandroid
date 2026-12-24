// default package

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class h13 {
    public final f93 a;
    public final b57 b;

    public h13(f93 f93Var, eh4 eh4Var) {
        this.a = f93Var;
        this.b = new b57(eh4Var);
    }

    public final String a(String str) {
        String substring;
        b57 b57Var = this.b;
        synchronized (b57Var) {
            if (Objects.equals((String) b57Var.c, str)) {
                return (String) b57Var.d;
            }
            eh4 eh4Var = (eh4) b57Var.b;
            g13 g13Var = b57.n;
            File file = new File((File) eh4Var.d, str);
            file.mkdirs();
            List e = eh4.e(file.listFiles(g13Var));
            if (e.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(e, b57.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        b57 b57Var = this.b;
        synchronized (b57Var) {
            if (!Objects.equals((String) b57Var.c, str)) {
                b57.f0((eh4) b57Var.b, str, (String) b57Var.d);
                b57Var.c = str;
            }
        }
    }
}
