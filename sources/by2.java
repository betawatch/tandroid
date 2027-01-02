// default package

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class by2 {
    public final x53 a;
    public final yy6 b;

    public by2(x53 x53Var, ee4 ee4Var) {
        this.a = x53Var;
        this.b = new yy6(ee4Var);
    }

    public final String a(String str) {
        String substring;
        yy6 yy6Var = this.b;
        synchronized (yy6Var) {
            if (Objects.equals((String) yy6Var.c, str)) {
                return (String) yy6Var.d;
            }
            ee4 ee4Var = (ee4) yy6Var.b;
            ay2 ay2Var = yy6.n;
            File file = new File((File) ee4Var.d, str);
            file.mkdirs();
            List e = ee4.e(file.listFiles(ay2Var));
            if (e.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(e, yy6.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        yy6 yy6Var = this.b;
        synchronized (yy6Var) {
            if (!Objects.equals((String) yy6Var.c, str)) {
                yy6.g0((ee4) yy6Var.b, str, (String) yy6Var.d);
                yy6Var.c = str;
            }
        }
    }
}
