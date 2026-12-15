// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ru7 {
    public static final ru7[] g = new ru7[4];
    public final int a;
    public boolean c;
    public boolean d;
    public qu7 f;
    public final qv4 b = new qv4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public ru7(int i) {
        this.a = i;
    }

    public static ru7 b(int i) {
        ru7[] ru7VarArr = g;
        if (ru7VarArr[i] == null) {
            ru7VarArr[i] = new ru7(i);
        }
        return ru7VarArr[i];
    }

    public final File a() {
        return new File(a.h(), qs9.k(new StringBuilder("news_translations_"), this.a, ".dat"));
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
            Utilities.e.b(new qu7(this, (byte) 1));
        }
    }
}
