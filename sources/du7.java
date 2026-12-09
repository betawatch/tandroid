// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class du7 {
    public static final du7[] g = new du7[4];
    public final int a;
    public boolean c;
    public boolean d;
    public cu7 f;
    public final bv4 b = new bv4(64, 0.75f, true, (byte) 2);
    public final ArrayList e = new ArrayList();

    public du7(int i) {
        this.a = i;
    }

    public static du7 b(int i) {
        du7[] du7VarArr = g;
        if (du7VarArr[i] == null) {
            du7VarArr[i] = new du7(i);
        }
        return du7VarArr[i];
    }

    public final File a() {
        return new File(a.h(), op9.l(new StringBuilder("news_translations_"), this.a, ".dat"));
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
            Utilities.e.b(new cu7(this, (byte) 1));
        }
    }
}
