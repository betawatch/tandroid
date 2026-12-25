// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ey4 extends paf implements m3d, kg6, yaa, jz4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final gz4 d;
    public final /* synthetic */ fy4 e;

    public ey4(fy4 fy4Var) {
        this.e = fy4Var;
        Handler handler = new Handler();
        this.a = fy4Var;
        this.b = fy4Var;
        this.c = handler;
        this.d = new gz4();
    }

    @Override // paf
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // paf
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // m3d
    public final l3d f() {
        return this.e.f();
    }

    @Override // yaa
    public final pq g() {
        return (pq) this.e.e.d;
    }

    @Override // kg6
    public final mg6 m() {
        return this.e.O;
    }

    @Override // jz4
    public final void a() {
    }
}
