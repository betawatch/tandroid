// default package

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ms4 extends vve implements qpc, u76, x0a, tt4 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final qt4 d;
    public final /* synthetic */ ns4 e;

    public ms4(ns4 ns4Var) {
        this.e = ns4Var;
        Handler handler = new Handler();
        this.a = ns4Var;
        this.b = ns4Var;
        this.c = handler;
        this.d = new qt4();
    }

    @Override // vve
    public final View b(int i) {
        return this.e.findViewById(i);
    }

    @Override // vve
    public final boolean c() {
        Window window = this.e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // qpc
    public final ppc f() {
        return this.e.f();
    }

    @Override // x0a
    public final gp g() {
        return (gp) this.e.e.d;
    }

    @Override // u76
    public final w76 m() {
        return this.e.L;
    }

    @Override // tt4
    public final void a() {
    }
}
