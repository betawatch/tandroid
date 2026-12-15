// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gt4 extends oye implements dsc, y96, t2a, mu4 {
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

    @Override // oye
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // oye
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // dsc
    public final csc f() {
        return this.e.f();
    }

    @Override // t2a
    public final op g() {
        return (op) this.e.e.d;
    }

    @Override // y96
    public final aa6 m() {
        return this.e.L;
    }

    @Override // mu4
    public final void a() {
    }
}
