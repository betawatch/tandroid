// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qs4 extends gwe implements aqc, z86, j1a, wt4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final tt4 d;
    public final /* synthetic */ rs4 e;

    public qs4(rs4 rs4Var) {
        this.e = rs4Var;
        Handler handler = new Handler();
        this.a = rs4Var;
        this.b = rs4Var;
        this.c = handler;
        this.d = new tt4();
    }

    @Override // gwe
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // gwe
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // aqc
    public final zpc f() {
        return this.e.f();
    }

    @Override // j1a
    public final np g() {
        return (np) this.e.e.d;
    }

    @Override // z86
    public final b96 m() {
        return this.e.L;
    }

    @Override // wt4
    public final void a() {
    }
}
