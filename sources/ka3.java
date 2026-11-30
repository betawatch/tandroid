// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ka3 implements e96, b99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ka3(tj tjVar, int i, ei8 ei8Var, ei8 ei8Var2) {
        this.b = tjVar;
        this.a = i;
    }

    @Override // b99
    public final boolean e(int i, View view) {
        p69 p69Var;
        q69 q69Var = (q69) this.b;
        if (this.a == 5 || (p69Var = q69Var.h0) == null || !(view instanceof o69)) {
            return false;
        }
        p69Var.a(q69Var, ((o69) view).e, true, false);
        return true;
    }

    @Override // e96
    public final void invoke(Object obj) {
        tj tjVar = (tj) this.b;
        uj ujVar = (uj) obj;
        ujVar.getClass();
        ujVar.y(tjVar, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ka3(q69 q69Var, int i) {
        this.b = q69Var;
        this.a = i;
    }
}
