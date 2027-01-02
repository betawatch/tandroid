// default package

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class pbg extends ufi {
    public final WindowInsetsController a;
    public final Window b;

    public pbg(Window window, cla claVar) {
        this.a = window.getInsetsController();
        this.b = window;
    }

    @Override // ufi
    public final void a() {
        this.a.hide(519);
    }

    @Override // ufi
    public boolean b() {
        this.a.setSystemBarsAppearance(0, 0);
        return (this.a.getSystemBarsAppearance() & 16) != 0;
    }

    @Override // ufi
    public boolean c() {
        this.a.setSystemBarsAppearance(0, 0);
        return (this.a.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // ufi
    public final void d() {
        i(16);
        this.a.setSystemBarsAppearance(0, 16);
    }

    @Override // ufi
    public final void e(boolean z) {
        if (z) {
            h(TLObject.FLAG_13);
            this.a.setSystemBarsAppearance(8, 8);
        } else {
            i(TLObject.FLAG_13);
            this.a.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // ufi
    public void f() {
        this.b.getDecorView().setTag(356039078, 2);
        i(2048);
        h(TLObject.FLAG_12);
    }

    @Override // ufi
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
