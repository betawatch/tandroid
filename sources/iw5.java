// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8d b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ qb9 h;

    public /* synthetic */ iw5(qb9 qb9Var, s8d s8dVar, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = qb9Var;
        this.b = s8dVar;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        wue wueVar;
        byte b = this.a;
        qb9 qb9Var = this.h;
        switch (b) {
            case 0:
                qw5 qw5Var = ((lw5) qb9Var).c;
                sqe.b(qw5Var.getContext(), qw5Var.a, -qw5Var.Z1, this.b, this.c, this.d, this.e, this.f, qw5Var.K0);
                break;
            case 1:
                ProfileActivity profileActivity = ((ww8) qb9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                wueVar = ((e) profileActivity).resourceProvider;
                sqe.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, wueVar);
                break;
            default:
                tla tlaVar = ((nka) qb9Var).f;
                sqe.b(tlaVar.getContext(), tlaVar.k1.getCurrentAccount(), tlaVar.c1, this.b, this.c, this.d, this.e, this.f, tlaVar.u1);
                break;
        }
    }
}
