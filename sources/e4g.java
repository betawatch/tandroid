// default package

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class e4g extends k6i {
    public final WindowInsetsController a;
    public final Window b;

    public e4g(Window window, v87 v87Var) {
        this.a = window.getInsetsController();
        this.b = window;
    }

    @Override // k6i
    public final void a() {
        this.a.hide(519);
    }

    @Override // k6i
    public boolean b() {
        this.a.setSystemBarsAppearance(0, 0);
        return (this.a.getSystemBarsAppearance() & 16) != 0;
    }

    @Override // k6i
    public boolean c() {
        this.a.setSystemBarsAppearance(0, 0);
        return (this.a.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // k6i
    public final void d() {
        i(16);
        this.a.setSystemBarsAppearance(0, 16);
    }

    @Override // k6i
    public final void e(boolean z) {
        if (z) {
            h(TLObject.FLAG_13);
            this.a.setSystemBarsAppearance(8, 8);
        } else {
            i(TLObject.FLAG_13);
            this.a.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // k6i
    public void f() {
        this.b.getDecorView().setTag(356039078, 2);
        i(2048);
        h(TLObject.FLAG_12);
    }

    @Override // k6i
    public final void g() {
        this.a.show(519);
    }

    public final void h(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | i);
    }

    public final void i(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~i));
    }
}
