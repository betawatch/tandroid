// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lq4 extends oqe implements vkc, f56, ow9, qr4 {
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

    @Override // oqe
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // oqe
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // vkc
    public final ukc f() {
        return this.e.f();
    }

    @Override // ow9
    public final op g() {
        return (op) this.e.e.d;
    }

    @Override // f56
    public final h56 m() {
        return this.e.L;
    }

    @Override // qr4
    public final void a() {
    }
}
