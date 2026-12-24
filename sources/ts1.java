// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ts1 extends gw1 {
    public final /* synthetic */ zv1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts1(zv1 zv1Var, Context context, k0c k0cVar, mr1 mr1Var, sm0 sm0Var) {
        super(context, k0cVar, mr1Var, sm0Var);
        this.N = zv1Var;
    }

    @Override // gw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Md.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
