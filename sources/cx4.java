// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cx4 extends i9f implements n2d, ef6, kaa, hy4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final ey4 d;
    public final /* synthetic */ dx4 e;

    public cx4(dx4 dx4Var) {
        this.e = dx4Var;
        Handler handler = new Handler();
        this.a = dx4Var;
        this.b = dx4Var;
        this.c = handler;
        this.d = new ey4();
    }

    @Override // i9f
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // i9f
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // n2d
    public final m2d f() {
        return this.e.f();
    }

    @Override // kaa
    public final pp g() {
        return (pp) this.e.e.d;
    }

    @Override // ef6
    public final gf6 m() {
        return this.e.O;
    }

    @Override // hy4
    public final void a() {
    }
}
