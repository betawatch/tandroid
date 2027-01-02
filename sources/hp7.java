// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hp7 {
    public static final hp7[] g = new hp7[4];
    public final int a;
    public boolean c;
    public boolean d;
    public gp7 f;
    public final ks4 b = new ks4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public hp7(int i) {
        this.a = i;
    }

    public static hp7 b(int i) {
        hp7[] hp7VarArr = g;
        if (hp7VarArr[i] == null) {
            hp7VarArr[i] = new hp7(i);
        }
        return hp7VarArr[i];
    }

    public final File a() {
        return new File(a.h(), dja.k(new StringBuilder("news_translations_"), this.a, ".dat"));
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
            Utilities.e.b(new gp7(this, (byte) 1));
        }
    }
}
