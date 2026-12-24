// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fu1 extends vp0 {
    public final /* synthetic */ iu1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu1(iu1 iu1Var, Context context, int i, k0c k0cVar) {
        super(i, k0cVar, context);
        this.f = iu1Var;
    }

    @Override // vp0
    public final int getSideMenuWidth() {
        zv1 zv1Var = this.f.R;
        int i = zv1.Sd;
        return zv1Var.m7();
    }
}
