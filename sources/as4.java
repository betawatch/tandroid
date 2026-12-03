// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class as4 extends aue implements tnc, e76, ez9, ft4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final ct4 d;
    public final /* synthetic */ bs4 e;

    public as4(bs4 bs4Var) {
        this.e = bs4Var;
        Handler handler = new Handler();
        this.a = bs4Var;
        this.b = bs4Var;
        this.c = handler;
        this.d = new ct4();
    }

    @Override // aue
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // aue
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // tnc
    public final snc f() {
        return this.e.f();
    }

    @Override // ez9
    public final ap g() {
        return (ap) this.e.e.d;
    }

    @Override // e76
    public final g76 m() {
        return this.e.L;
    }

    @Override // ft4
    public final void a() {
    }
}
