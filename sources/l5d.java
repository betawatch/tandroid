// default package

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class l5d extends b6f {
    public final WindowInsetsController a;
    public final Window b;

    public l5d(Window window, gh9 gh9Var) {
        this.a = window.getInsetsController();
        this.b = window;
    }

    @Override // b6f
    public final void a() {
        this.a.hide(519);
    }

    @Override // b6f
    public final void b() {
        g(16);
        this.a.setSystemBarsAppearance(0, 16);
    }

    @Override // b6f
    public final void c(boolean z) {
        if (z) {
            f(TLObject.FLAG_13);
            this.a.setSystemBarsAppearance(8, 8);
        } else {
            g(TLObject.FLAG_13);
            this.a.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // b6f
    public void d() {
        this.b.getDecorView().setTag(356039078, 2);
        g(2048);
        f(TLObject.FLAG_12);
    }

    @Override // b6f
    public final void e() {
        this.a.show(519);
    }

    public final void f(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | i);
    }

    public final void g(int i) {
        View decorView = this.b.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~i));
    }
}
