// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc3 implements af6, sg9, ng9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gc3(al alVar, int i, gq8 gq8Var, gq8 gq8Var2) {
        this.b = alVar;
        this.a = i;
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        me9 me9Var;
        ne9 ne9Var = (ne9) this.b;
        if (this.a == 5 || (me9Var = ne9Var.k0) == null || !(view instanceof le9)) {
            return false;
        }
        me9Var.B(ne9Var, ((le9) view).e, true, false);
        return true;
    }

    @Override // af6
    public final void invoke(Object obj) {
        al alVar = (al) this.b;
        bl blVar = (bl) obj;
        blVar.getClass();
        blVar.w(alVar, this.a);
    }

    @Override // ng9
    public final int run() {
        sya syaVar = (sya) this.b;
        return syaVar.a.J1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
