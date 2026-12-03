// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class bs4 extends bue implements unc, f76, fz9, gt4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final dt4 d;
    public final /* synthetic */ cs4 e;

    public bs4(cs4 cs4Var) {
        this.e = cs4Var;
        Handler handler = new Handler();
        this.a = cs4Var;
        this.b = cs4Var;
        this.c = handler;
        this.d = new dt4();
    }

    @Override // bue
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // bue
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // unc
    public final tnc f() {
        return this.e.f();
    }

    @Override // fz9
    public final ap g() {
        return (ap) this.e.e.d;
    }

    @Override // f76
    public final h76 m() {
        return this.e.L;
    }

    @Override // gt4
    public final void a() {
    }
}
