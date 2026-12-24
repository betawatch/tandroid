// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class gt4 extends r1f implements mvc, ma6, p4a, lu4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final iu4 d;
    public final /* synthetic */ ht4 e;

    public gt4(ht4 ht4Var) {
        this.e = ht4Var;
        Handler handler = new Handler();
        this.a = ht4Var;
        this.b = ht4Var;
        this.c = handler;
        this.d = new iu4();
    }

    @Override // r1f
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // r1f
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // mvc
    public final lvc f() {
        return this.e.f();
    }

    @Override // p4a
    public final op g() {
        return (op) this.e.e.d;
    }

    @Override // ma6
    public final oa6 m() {
        return this.e.L;
    }

    @Override // lu4
    public final void a() {
    }
}
