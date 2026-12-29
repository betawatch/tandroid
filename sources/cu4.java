// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cu4 extends rph implements oif, ha6, v3a, gv4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final dv4 d;
    public final /* synthetic */ du4 e;

    public cu4(du4 du4Var) {
        this.e = du4Var;
        Handler handler = new Handler();
        this.a = du4Var;
        this.b = du4Var;
        this.c = handler;
        this.d = new dv4();
    }

    @Override // rph
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // rph
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // oif
    public final nif f() {
        return this.e.f();
    }

    @Override // v3a
    public final aq g() {
        return (aq) this.e.e.d;
    }

    @Override // ha6
    public final ja6 m() {
        return this.e.O;
    }

    @Override // gv4
    public final void a() {
    }
}
