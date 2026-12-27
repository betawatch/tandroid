// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c28 {
    public static final c28[] g = new c28[4];
    public final int a;
    public boolean c;
    public boolean d;
    public b28 f;
    public final t05 b = new t05(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public c28(int i) {
        this.a = i;
    }

    public static c28 b(int i) {
        c28[] c28VarArr = g;
        if (c28VarArr[i] == null) {
            c28VarArr[i] = new c28(i);
        }
        return c28VarArr[i];
    }

    public final File a() {
        return new File(a.h(), ayb.j(new StringBuilder("news_translations_"), this.a, ".dat"));
    }

    public final void c(Runnable runnable) {
        if (this.c) {
            if (runnable != null) {
                runnable.run();
            }
        } else {
            if (runnable != null) {
                this.e.add(runnable);
            }
            if (this.d) {
                return;
            }
            this.d = true;
            Utilities.e.b(new b28(this, (byte) 1));
        }
    }
}
