// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class be9 implements de9 {
    public final /* synthetic */ vo1 a;
    public final /* synthetic */ d41 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ e73 d;
    public final /* synthetic */ fhc e;

    public be9(vo1 vo1Var, d41 d41Var, Context context, e73 e73Var, fhc fhcVar) {
        this.a = vo1Var;
        this.b = d41Var;
        this.c = context;
        this.d = e73Var;
        this.e = fhcVar;
    }

    @Override // de9
    public final void d() {
        hm.d3(new zd9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // de9
    public final void f() {
        hm.d3(new d29(this.a, this.b, (byte) 14), 200L);
    }

    @Override // de9
    public final void i() {
        this.e.run();
    }
}
