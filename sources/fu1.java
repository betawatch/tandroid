// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fu1 extends bia {
    public final /* synthetic */ byte T2 = 0;
    public final /* synthetic */ Object U2;
    public final /* synthetic */ Object V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu1(iu1 iu1Var, Activity activity, wu1 wu1Var, ArrayList arrayList, boolean z, boolean z2, wue wueVar, boolean z3, z77 z77Var) {
        super(activity, wu1Var, arrayList, null, null, z, null, null, false, false, z2, null, wueVar);
        this.V2 = iu1Var;
        this.U2 = z77Var;
        this.U1 = z3;
    }

    @Override // bia, sy0
    public final void C() {
        int i;
        switch (this.T2) {
            case 0:
                wu1 wu1Var = ((iu1) this.V2).a;
                Activity parentActivity = wu1Var.getParentActivity();
                i = ((e) wu1Var).classGuid;
                pm.a3(parentActivity, i);
                super.C();
                if (wu1Var.e0.getVisibility() == 0) {
                    wu1Var.fragmentView.requestLayout();
                    break;
                }
                break;
            default:
                super.C();
                break;
        }
    }

    @Override // bia
    public final void H0(bm6 bm6Var, int i, fyb fybVar, boolean z) {
        int i2;
        j41 b0;
        byte b = this.T2;
        Object obj = this.V2;
        switch (b) {
            case 0:
                wu1 wu1Var = ((iu1) obj).a;
                int i3 = wu1.Yd;
                wu1Var.o6();
                if (wu1Var.R3 != null && z) {
                    if (bm6Var.m() != 1) {
                        wu1Var.R3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(bm6Var.m()), null, null);
                        break;
                    } else {
                        if (((qub) bm6Var.n(0)).id == wu1Var.getUserConfig().e()) {
                            i2 = i;
                            if (j41.b0(wu1Var).h0(i2, ((qub) bm6Var.n(0)).id)) {
                            }
                        } else {
                            i2 = i;
                        }
                        wu1Var.R3.k(((qub) bm6Var.n(0)).id, 53, Integer.valueOf(i2), fybVar, null, null);
                        break;
                    }
                }
                break;
            default:
                if (z && (b0 = j41.b0((e) this.U2)) != null) {
                    if (bm6Var.m() == 1) {
                        long j = bm6Var.j(0);
                        if (j == zhf.h(this.a).n) {
                            c41 G = b0.G(R.raw.saved_messages, 5000, pm.X2(rf6.a0(null, null, 2131749668, new Object[0])));
                            G.s = false;
                            G.j();
                        } else {
                            int i4 = this.a;
                            if (j < 0) {
                                c41 G2 = b0.G(R.raw.forward, 5000, pm.X2(rf6.a0(null, null, 2131749672, fybVar != null ? fybVar.title : gg7.w1(i4).O0(Long.valueOf(-j)).title)));
                                G2.s = false;
                                G2.j();
                            } else {
                                c41 G3 = b0.G(R.raw.forward, 5000, pm.X2(rf6.a0(null, null, 2131749672, gg7.w1(i4).b2(Long.valueOf(j)).first_name)));
                                G3.s = false;
                                G3.j();
                            }
                        }
                    } else {
                        c41 Q = b0.Q(R.raw.forward, 36, pm.X2(rf6.G(bm6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(bm6Var.m()))));
                        Q.s = false;
                        Q.j();
                    }
                    try {
                        ((sja) obj).performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // bia
    public final void I0(View view) {
        switch (this.T2) {
            case 0:
                wu1 wu1Var = ((iu1) this.V2).a;
                z77 z77Var = (z77) this.U2;
                heb b = view instanceof eia ? jeb.b((eia) view) : null;
                ArrayList arrayList = new ArrayList();
                u77 u77Var = z77Var.h1() != 0 ? (u77) wu1Var.U6.f(z77Var.h1()) : null;
                if (u77Var != null) {
                    arrayList.addAll(u77Var.d);
                } else {
                    arrayList.add(z77Var);
                }
                neb D = neb.D(wu1Var.getParentActivity(), this.a);
                D.V = new du1(this, D, view, (byte) 0);
                D.U(b, bbb.x(arrayList));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu1(sja sjaVar, Context context, String str, String str2, wue wueVar, e eVar) {
        super(context, null, str, false, str2, false, wueVar);
        this.V2 = sjaVar;
        this.U2 = eVar;
    }
}
