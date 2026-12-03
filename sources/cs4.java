// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class cs4 extends aue implements unc, g76, fz9, ht4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final et4 d;
    public final /* synthetic */ ds4 e;

    public cs4(ds4 ds4Var) {
        this.e = ds4Var;
        Handler handler = new Handler();
        this.a = ds4Var;
        this.b = ds4Var;
        this.c = handler;
        this.d = new et4();
    }

    @Override // aue
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // aue
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // unc
    public final tnc f() {
        return this.e.f();
    }

    @Override // fz9
    public final bp g() {
        return (bp) this.e.e.d;
    }

    @Override // g76
    public final i76 m() {
        return this.e.L;
    }

    @Override // ht4
    public final void a() {
    }
}
