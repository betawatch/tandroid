// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bc3 implements ac6, cc9, xb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bc3(ck ckVar, int i, il8 il8Var, il8 il8Var2) {
        this.b = ckVar;
        this.a = i;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        r99 r99Var;
        s99 s99Var = (s99) this.b;
        if (this.a == 5 || (r99Var = s99Var.h0) == null || !(view instanceof q99)) {
            return false;
        }
        r99Var.k(s99Var, ((q99) view).e, true, false);
        return true;
    }

    @Override // ac6
    public final void invoke(Object obj) {
        ck ckVar = (ck) this.b;
        dk dkVar = (dk) obj;
        dkVar.getClass();
        dkVar.y(ckVar, this.a);
    }

    @Override // xb9
    public final int run() {
        oua ouaVar = (oua) this.b;
        return ouaVar.a.H1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
