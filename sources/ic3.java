// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic3 implements td6, oe9, je9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ic3(nk nkVar, int i, tn8 tn8Var, tn8 tn8Var2) {
        this.b = nkVar;
        this.a = i;
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        dc9 dc9Var;
        ec9 ec9Var = (ec9) this.b;
        if (this.a == 5 || (dc9Var = ec9Var.h0) == null || !(view instanceof cc9)) {
            return false;
        }
        dc9Var.l(ec9Var, ((cc9) view).e, true, false);
        return true;
    }

    @Override // td6
    public final void invoke(Object obj) {
        nk nkVar = (nk) this.b;
        ok okVar = (ok) obj;
        okVar.getClass();
        okVar.y(nkVar, this.a);
    }

    @Override // je9
    public final int run() {
        zwa zwaVar = (zwa) this.b;
        return zwaVar.a.H1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ic3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
