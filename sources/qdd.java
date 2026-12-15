// default package

import android.view.View;
import android.view.Window;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class qdd extends qef {
    public final Window a;
    public final lx8 b;

    public qdd(Window window, lx8 lx8Var) {
        this.a = window;
        this.b = lx8Var;
    }

    @Override // qef
    public final void a() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    h(4);
                } else if (i == 2) {
                    h(2);
                } else if (i == 8) {
                    ((jv8) this.b.b).v2();
                }
            }
        }
    }

    @Override // qef
    public final boolean c() {
        return (this.a.getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
    }

    @Override // qef
    public final void e(boolean z) {
        if (!z) {
            i(TLObject.FLAG_13);
            return;
        }
        Window window = this.a;
        window.clearFlags(67108864);
        window.addFlags(TLObject.FLAG_31);
        h(TLObject.FLAG_13);
    }

    @Override // qef
    public final void f() {
        this.a.getDecorView().setTag(356039078, 2);
        i(2048);
        h(TLObject.FLAG_12);
    }

    @Override // qef
    public final void g() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    i(4);
                    this.a.clearFlags(1024);
                } else if (i == 2) {
                    i(2);
                } else if (i == 8) {
                    ((jv8) this.b.b).P2();
                }
            }
        }
    }

    public final void h(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | i);
    }

    public final void i(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~i));
    }
}
