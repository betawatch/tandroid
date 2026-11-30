// default package

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ez2 {
    public final b73 a;
    public final wz6 b;

    public ez2(b73 b73Var, ie4 ie4Var) {
        this.a = b73Var;
        this.b = new wz6(ie4Var);
    }

    public final String a(String str) {
        String substring;
        wz6 wz6Var = this.b;
        synchronized (wz6Var) {
            if (Objects.equals((String) wz6Var.c, str)) {
                return (String) wz6Var.d;
            }
            ie4 ie4Var = (ie4) wz6Var.b;
            dz2 dz2Var = wz6.n;
            File file = new File((File) ie4Var.d, str);
            file.mkdirs();
            List g = ie4.g(file.listFiles(dz2Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, wz6.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        wz6 wz6Var = this.b;
        synchronized (wz6Var) {
            if (!Objects.equals((String) wz6Var.c, str)) {
                wz6.b0((ie4) wz6Var.b, str, (String) wz6Var.d);
                wz6Var.c = str;
            }
        }
    }
}
