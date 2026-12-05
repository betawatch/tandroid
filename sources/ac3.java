// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac3 implements kc6, jd9, ed9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ac3(ck ckVar, int i, pm8 pm8Var, pm8 pm8Var2) {
        this.b = ckVar;
        this.a = i;
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        ya9 ya9Var;
        za9 za9Var = (za9) this.b;
        if (this.a == 5 || (ya9Var = za9Var.h0) == null || !(view instanceof xa9)) {
            return false;
        }
        ya9Var.j(za9Var, ((xa9) view).e, true, false);
        return true;
    }

    @Override // kc6
    public final void invoke(Object obj) {
        ck ckVar = (ck) this.b;
        dk dkVar = (dk) obj;
        dkVar.getClass();
        dkVar.y(ckVar, this.a);
    }

    @Override // ed9
    public final int run() {
        bwa bwaVar = (bwa) this.b;
        return bwaVar.a.G1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ac3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
