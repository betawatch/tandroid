// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class or4 extends cyh implements sqf, w66, xx9, ss4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final ps4 d;
    public final /* synthetic */ pr4 e;

    public or4(pr4 pr4Var) {
        this.e = pr4Var;
        Handler handler = new Handler();
        this.a = pr4Var;
        this.b = pr4Var;
        this.c = handler;
        this.d = new ps4();
    }

    @Override // cyh
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // cyh
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // sqf
    public final rqf f() {
        return this.e.f();
    }

    @Override // xx9
    public final cq g() {
        return (cq) this.e.e.d;
    }

    @Override // w66
    public final y66 m() {
        return this.e.O;
    }

    @Override // ss4
    public final void a() {
    }
}
