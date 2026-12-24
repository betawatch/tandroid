// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gy4 extends vbf implements x4d, ng6, yba, lz4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final iz4 d;
    public final /* synthetic */ hy4 e;

    public gy4(hy4 hy4Var) {
        this.e = hy4Var;
        Handler handler = new Handler();
        this.a = hy4Var;
        this.b = hy4Var;
        this.c = handler;
        this.d = new iz4();
    }

    @Override // vbf
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // vbf
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // x4d
    public final w4d f() {
        return this.e.f();
    }

    @Override // yba
    public final pq g() {
        return (pq) this.e.e.d;
    }

    @Override // ng6
    public final pg6 m() {
        return this.e.O;
    }

    @Override // lz4
    public final void a() {
    }
}
