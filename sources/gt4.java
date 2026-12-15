// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gt4 extends qye implements fsc, aa6, v2a, mu4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final ju4 d;
    public final /* synthetic */ ht4 e;

    public gt4(ht4 ht4Var) {
        this.e = ht4Var;
        Handler handler = new Handler();
        this.a = ht4Var;
        this.b = ht4Var;
        this.c = handler;
        this.d = new ju4();
    }

    @Override // qye
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // qye
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // fsc
    public final esc f() {
        return this.e.f();
    }

    @Override // v2a
    public final op g() {
        return (op) this.e.e.d;
    }

    @Override // aa6
    public final ca6 m() {
        return this.e.L;
    }

    @Override // mu4
    public final void a() {
    }
}
