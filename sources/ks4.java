// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ks4 extends qve implements jpc, p76, m0a, pt4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final mt4 d;
    public final /* synthetic */ ls4 e;

    public ks4(ls4 ls4Var) {
        this.e = ls4Var;
        Handler handler = new Handler();
        this.a = ls4Var;
        this.b = ls4Var;
        this.c = handler;
        this.d = new mt4();
    }

    @Override // qve
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // qve
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // jpc
    public final ipc f() {
        return this.e.f();
    }

    @Override // m0a
    public final bp g() {
        return (bp) this.e.e.d;
    }

    @Override // p76
    public final r76 m() {
        return this.e.L;
    }

    @Override // pt4
    public final void a() {
    }
}
