// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class g25 implements l35, u25 {
    public final int a;
    public final /* synthetic */ h25 b;

    public g25(h25 h25Var, int i) {
        this.b = h25Var;
        this.a = i;
    }

    @Override // l35
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override // u25
    public final int a() {
        boolean c = xg4.c(this.a);
        h25 h25Var = this.b;
        return c ? h25Var.s : h25Var.q;
    }

    @Override // u25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override // u25
    public final int e() {
        boolean c = xg4.c(this.a);
        h25 h25Var = this.b;
        return c ? h25Var.n : h25Var.m;
    }

    @Override // u25
    public final int f() {
        boolean c = xg4.c(this.a);
        h25 h25Var = this.b;
        return c ? h25Var.r : h25Var.p;
    }

    @Override // u25
    public final boolean g() {
        return true;
    }
}
