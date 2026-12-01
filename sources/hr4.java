// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class hr4 extends cte implements zmc, k66, py9, ms4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final js4 d;
    public final /* synthetic */ ir4 e;

    public hr4(ir4 ir4Var) {
        this.e = ir4Var;
        Handler handler = new Handler();
        this.a = ir4Var;
        this.b = ir4Var;
        this.c = handler;
        this.d = new js4();
    }

    @Override // cte
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // cte
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // zmc
    public final ymc f() {
        return this.e.f();
    }

    @Override // py9
    public final no g() {
        return (no) this.e.e.d;
    }

    @Override // k66
    public final m66 m() {
        return this.e.L;
    }

    @Override // ms4
    public final void a() {
    }
}
