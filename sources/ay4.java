// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ay4 extends evg implements doe, fg6, qba, fz4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final cz4 d;
    public final /* synthetic */ by4 e;

    public ay4(by4 by4Var) {
        this.e = by4Var;
        Handler handler = new Handler();
        this.a = by4Var;
        this.b = by4Var;
        this.c = handler;
        this.d = new cz4();
    }

    @Override // evg
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // evg
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // doe
    public final coe f() {
        return this.e.f();
    }

    @Override // qba
    public final nq g() {
        return (nq) this.e.e.d;
    }

    @Override // fg6
    public final hg6 m() {
        return this.e.O;
    }

    @Override // fz4
    public final void a() {
    }
}
