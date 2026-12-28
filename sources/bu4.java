// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bu4 extends amh implements ref, da6, a2a, fv4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final cv4 d;
    public final /* synthetic */ cu4 e;

    public bu4(cu4 cu4Var) {
        this.e = cu4Var;
        Handler handler = new Handler();
        this.a = cu4Var;
        this.b = cu4Var;
        this.c = handler;
        this.d = new cv4();
    }

    @Override // amh
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // amh
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // ref
    public final qef f() {
        return this.e.f();
    }

    @Override // a2a
    public final aq g() {
        return (aq) this.e.e.d;
    }

    @Override // da6
    public final fa6 m() {
        return this.e.O;
    }

    @Override // fv4
    public final void a() {
    }
}
