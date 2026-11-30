// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qd9 implements sd9 {
    public final /* synthetic */ xn1 a;
    public final /* synthetic */ e31 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ f63 d;
    public final /* synthetic */ ugc e;

    public qd9(xn1 xn1Var, e31 e31Var, Context context, f63 f63Var, ugc ugcVar) {
        this.a = xn1Var;
        this.b = e31Var;
        this.c = context;
        this.d = f63Var;
        this.e = ugcVar;
    }

    @Override // sd9
    public final void d() {
        gl.e3(new od9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // sd9
    public final void f() {
        gl.e3(new v19(this.a, this.b, (byte) 16), 200L);
    }

    @Override // sd9
    public final void i() {
        this.e.run();
    }
}
