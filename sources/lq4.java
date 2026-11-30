// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lq4 extends vre implements rlc, n56, mx9, qr4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final nr4 d;
    public final /* synthetic */ mq4 e;

    public lq4(mq4 mq4Var) {
        this.e = mq4Var;
        Handler handler = new Handler();
        this.a = mq4Var;
        this.b = mq4Var;
        this.c = handler;
        this.d = new nr4();
    }

    @Override // vre
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // vre
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // rlc
    public final qlc f() {
        return this.e.f();
    }

    @Override // mx9
    public final oo g() {
        return (oo) this.e.e.d;
    }

    @Override // n56
    public final p56 m() {
        return this.e.L;
    }

    @Override // qr4
    public final void a() {
    }
}
