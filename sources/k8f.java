// default package

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class k8f extends z9h {
    public final WindowInsetsController a;
    public final Window b;

    public k8f(Window window, h8a h8aVar) {
        this.a = window.getInsetsController();
        this.b = window;
    }

    @Override // z9h
    public final void a() {
        this.a.hide(519);
    }

    @Override // z9h
    public boolean b() {
        this.a.setSystemBarsAppearance(0, 0);
        return (this.a.getSystemBarsAppearance() & 16) != 0;
    }

    @Override // z9h
    public boolean c() {
        this.a.setSystemBarsAppearance(0, 0);
        return (this.a.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // z9h
    public final void d() {
        i(16);
        this.a.setSystemBarsAppearance(0, 16);
    }

    @Override // z9h
    public final void e(boolean z) {
        if (z) {
            h(TLObject.FLAG_13);
            this.a.setSystemBarsAppearance(8, 8);
        } else {
            i(TLObject.FLAG_13);
            this.a.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // z9h
    public void f() {
        this.b.getDecorView().setTag(356039078, 2);
        i(2048);
        h(TLObject.FLAG_12);
    }

    @Override // z9h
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
