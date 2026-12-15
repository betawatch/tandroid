// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dt4 extends cye implements trc, v96, p2a, ju4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final gu4 d;
    public final /* synthetic */ et4 e;

    public dt4(et4 et4Var) {
        this.e = et4Var;
        Handler handler = new Handler();
        this.a = et4Var;
        this.b = et4Var;
        this.c = handler;
        this.d = new gu4();
    }

    @Override // cye
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // cye
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // trc
    public final src f() {
        return this.e.f();
    }

    @Override // p2a
    public final op g() {
        return (op) this.e.e.d;
    }

    @Override // v96
    public final x96 m() {
        return this.e.L;
    }

    @Override // ju4
    public final void a() {
    }
}
