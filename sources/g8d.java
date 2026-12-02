// default package

import android.view.View;
import android.view.Window;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class g8d extends z8f {
    public final Window a;
    public final jc9 b;

    public g8d(Window window, jc9 jc9Var) {
        this.a = window;
        this.b = jc9Var;
    }

    @Override // z8f
    public final void a() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    f(4);
                } else if (i == 2) {
                    f(2);
                } else if (i == 8) {
                    ((xm8) this.b.b).s();
                }
            }
        }
    }

    @Override // z8f
    public final void c(boolean z) {
        if (!z) {
            g(TLObject.FLAG_13);
            return;
        }
        Window window = this.a;
        window.clearFlags(67108864);
        window.addFlags(TLObject.FLAG_31);
        f(TLObject.FLAG_13);
    }

    @Override // z8f
    public final void d() {
        this.a.getDecorView().setTag(356039078, 2);
        g(2048);
        f(TLObject.FLAG_12);
    }

    @Override // z8f
    public final void e() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    g(4);
                    this.a.clearFlags(1024);
                } else if (i == 2) {
                    g(2);
                } else if (i == 8) {
                    ((xm8) this.b.b).T();
                }
            }
        }
    }

    public final void f(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | i);
    }

    public final void g(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~i));
    }
}
