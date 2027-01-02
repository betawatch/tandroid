// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ut1 extends lda {
    public final /* synthetic */ byte T2 = 1;
    public final /* synthetic */ Object U2;
    public final /* synthetic */ Object V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut1(wt1 wt1Var, Activity activity, ku1 ku1Var, ArrayList arrayList, boolean z, boolean z2, ave aveVar, boolean z3, n57 n57Var) {
        super(activity, ku1Var, arrayList, null, null, z, null, null, false, false, z2, null, aveVar);
        this.V2 = wt1Var;
        this.U2 = n57Var;
        this.U1 = z3;
    }

    @Override // lda, ny0
    public final void C() {
        int i;
        switch (this.T2) {
            case 0:
                ku1 ku1Var = ((wt1) this.V2).a;
                Activity parentActivity = ku1Var.getParentActivity();
                i = ((e) ku1Var).classGuid;
                pm.a3(parentActivity, i);
                super.C();
                if (ku1Var.e0.getVisibility() == 0) {
                    ku1Var.fragmentView.requestLayout();
                    break;
                }
                break;
            default:
                super.C();
                break;
        }
    }

    @Override // lda
    public final void H0(xj6 xj6Var, int i, xvb xvbVar, boolean z) {
        int i2;
        d41 b0;
        byte b = this.T2;
        Object obj = this.V2;
        switch (b) {
            case 0:
                ku1 ku1Var = ((wt1) obj).a;
                int i3 = ku1.Yd;
                ku1Var.o6();
                if (ku1Var.R3 != null && z) {
                    if (xj6Var.m() != 1) {
                        ku1Var.R3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(xj6Var.m()), null, null);
                        break;
                    } else {
                        if (((krb) xj6Var.n(0)).id == ku1Var.getUserConfig().e()) {
                            i2 = i;
                            if (d41.b0(ku1Var).h0(i2, ((krb) xj6Var.n(0)).id)) {
                            }
                        } else {
                            i2 = i;
                        }
                        ku1Var.R3.k(((krb) xj6Var.n(0)).id, 53, Integer.valueOf(i2), xvbVar, null, null);
                        break;
                    }
                }
                break;
            default:
                if (z && (b0 = d41.b0((e) this.U2)) != null) {
                    if (xj6Var.m() == 1) {
                        long j = xj6Var.j(0);
                        if (j == yhf.h(this.a).n) {
                            w31 G = b0.G(R.raw.saved_messages, 5000, pm.X2(md6.a0(null, null, 2131749668, new Object[0])));
                            G.s = false;
                            G.j();
                        } else {
                            int i4 = this.a;
                            if (j < 0) {
                                w31 G2 = b0.G(R.raw.forward, 5000, pm.X2(md6.a0(null, null, 2131749672, xvbVar != null ? xvbVar.title : rd7.w1(i4).O0(Long.valueOf(-j)).title)));
                                G2.s = false;
                                G2.j();
                            } else {
                                w31 G3 = b0.G(R.raw.forward, 5000, pm.X2(md6.a0(null, null, 2131749672, rd7.w1(i4).b2(Long.valueOf(j)).first_name)));
                                G3.s = false;
                                G3.j();
                            }
                        }
                    } else {
                        w31 Q = b0.Q(R.raw.forward, 36, pm.X2(md6.G(xj6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(xj6Var.m()))));
                        Q.s = false;
                        Q.j();
                    }
                    try {
                        ((cfa) obj).performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // lda
    public final void I0(View view) {
        switch (this.T2) {
            case 0:
                ku1 ku1Var = ((wt1) this.V2).a;
                n57 n57Var = (n57) this.U2;
                y8b b = view instanceof oda ? a9b.b((oda) view) : null;
                ArrayList arrayList = new ArrayList();
                i57 i57Var = n57Var.h1() != 0 ? (i57) ku1Var.U6.f(n57Var.h1()) : null;
                if (i57Var != null) {
                    arrayList.addAll(i57Var.d);
                } else {
                    arrayList.add(n57Var);
                }
                e9b D = e9b.D(ku1Var.getParentActivity(), this.a);
                D.V = new st1(this, D, view, (byte) 0);
                D.U(b, s5b.x(arrayList));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut1(cfa cfaVar, Context context, String str, String str2, ave aveVar, e eVar) {
        super(context, null, str, false, str2, false, aveVar);
        this.V2 = cfaVar;
        this.U2 = eVar;
    }
}
