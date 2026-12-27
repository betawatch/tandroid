// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o18 {
    public static final o18[] g = new o18[4];
    public final int a;
    public boolean c;
    public boolean d;
    public m18 f;
    public final s05 b = new s05(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public o18(int i) {
        this.a = i;
    }

    public static o18 b(int i) {
        o18[] o18VarArr = g;
        if (o18VarArr[i] == null) {
            o18VarArr[i] = new o18(i);
        }
        return o18VarArr[i];
    }

    public final File a() {
        return new File(a.h(), uwb.j(new StringBuilder("news_translations_"), this.a, ".dat"));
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
            Utilities.e.b(new m18(this, (byte) 1));
        }
    }
}
