// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ft4 extends mye implements bsc, x96, s2a, lu4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final iu4 d;
    public final /* synthetic */ gt4 e;

    public ft4(gt4 gt4Var) {
        this.e = gt4Var;
        Handler handler = new Handler();
        this.a = gt4Var;
        this.b = gt4Var;
        this.c = handler;
        this.d = new iu4();
    }

    @Override // mye
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // mye
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // bsc
    public final asc f() {
        return this.e.f();
    }

    @Override // s2a
    public final op g() {
        return (op) this.e.e.d;
    }

    @Override // x96
    public final z96 m() {
        return this.e.L;
    }

    @Override // lu4
    public final void a() {
    }
}
