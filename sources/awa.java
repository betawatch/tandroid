// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class awa extends qec {
    public final /* synthetic */ fwa Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awa(fwa fwaVar, ub9 ub9Var, Context context, int i, cn8 cn8Var, atb atbVar) {
        super(ub9Var, context, i, 0, true, cn8Var, atbVar);
        this.Q = fwaVar;
    }

    @Override // qec, cc9
    public final void t(zc9 zc9Var, int i) {
        super.t(zc9Var, i);
        View view = zc9Var.a;
        if (view instanceof dwa) {
            dwa dwaVar = (dwa) view;
            bwa bwaVar = dwaVar.w;
            boolean V0 = this.Q.V0(bwaVar);
            dwaVar.c.f(V0, false);
            dwaVar.r.a(V0, false);
            dwaVar.setOnClickListener(new f29(this, bwaVar, (byte) 17));
        }
    }
}
