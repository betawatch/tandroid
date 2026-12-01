// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ir4 extends bte implements vmc, l66, oy9, ns4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final ks4 d;
    public final /* synthetic */ jr4 e;

    public ir4(jr4 jr4Var) {
        this.e = jr4Var;
        Handler handler = new Handler();
        this.a = jr4Var;
        this.b = jr4Var;
        this.c = handler;
        this.d = new ks4();
    }

    @Override // bte
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // bte
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // vmc
    public final umc f() {
        return this.e.f();
    }

    @Override // oy9
    public final no g() {
        return (no) this.e.e.d;
    }

    @Override // l66
    public final n66 m() {
        return this.e.L;
    }

    @Override // ns4
    public final void a() {
    }
}
