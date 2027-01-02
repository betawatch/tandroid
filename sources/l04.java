// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l04 extends i13 {
    public final /* synthetic */ d24 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l04(d24 d24Var) {
        super((byte) 8);
        this.b = d24Var;
    }

    @Override // i13
    public final boolean a() {
        return this.b.x1.b();
    }

    @Override // i13
    public final String[] e() {
        return this.b.a1;
    }

    @Override // i13
    public final boolean f() {
        return this.b.x1.f();
    }

    @Override // i13
    public final boolean g(mx mxVar, MotionEvent motionEvent) {
        aw2 e = aw2.e();
        d24 d24Var = this.b;
        d24Var.getMeasuredHeight();
        return e.h(motionEvent, mxVar, d24Var.j2, d24Var.d2);
    }

    @Override // i13
    public final boolean h(mx mxVar, k09 k09Var, MotionEvent motionEvent) {
        aw2 e = aw2.e();
        d24 d24Var = this.b;
        d24Var.getMeasuredHeight();
        return e.i(motionEvent, mxVar, k09Var, d24Var.j2, d24Var.d2);
    }

    @Override // i13
    public final void i(int i, dsb dsbVar, Object obj, boolean z) {
        this.b.x1.O(null, dsbVar, null, obj, null, z, i);
    }

    @Override // i13
    public final void j(vzc vzcVar, boolean z) {
        d24 d24Var = this.b;
        d24Var.x1.e1(vzcVar);
        if (z) {
            d24Var.X(true);
        }
    }

    @Override // i13
    public final void k(vzc vzcVar) {
        this.b.x1.M2(vzcVar);
    }

    @Override // i13
    public final void n(String[] strArr) {
        this.b.a1 = strArr;
    }
}
