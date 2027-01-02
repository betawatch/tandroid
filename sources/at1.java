// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class at1 extends zp0 {
    public final /* synthetic */ et1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(et1 et1Var, Context context, int i, ave aveVar) {
        super(i, aveVar, context);
        this.f = et1Var;
    }

    @Override // zp0
    public final int getSideMenuWidth() {
        ku1 ku1Var = this.f.U;
        int i = ku1.Yd;
        return ku1Var.x7();
    }
}
