// default package

import android.view.View;
import android.view.Window;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class fdd extends eef {
    public final Window a;
    public final hx8 b;

    public fdd(Window window, hx8 hx8Var) {
        this.a = window;
        this.b = hx8Var;
    }

    @Override // eef
    public final void a() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    h(4);
                } else if (i == 2) {
                    h(2);
                } else if (i == 8) {
                    ((fv8) this.b.b).v2();
                }
            }
        }
    }

    @Override // eef
    public final boolean c() {
        return (this.a.getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0;
    }

    @Override // eef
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

    @Override // eef
    public final void f() {
        this.a.getDecorView().setTag(356039078, 2);
        i(2048);
        h(TLObject.FLAG_12);
    }

    @Override // eef
    public final void g() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    i(4);
                    this.a.clearFlags(1024);
                } else if (i == 2) {
                    i(2);
                } else if (i == 8) {
                    ((fv8) this.b.b).P2();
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
