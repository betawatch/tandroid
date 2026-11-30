// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class it1 extends oo0 {
    public final /* synthetic */ lt1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it1(lt1 lt1Var, Context context, int i, kqb kqbVar) {
        super(i, kqbVar, context);
        this.f = lt1Var;
    }

    @Override // oo0
    public final int getSideMenuWidth() {
        cv1 cv1Var = this.f.R;
        int i = cv1.Bd;
        return cv1Var.n7();
    }
}
