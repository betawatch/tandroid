// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;
    public final /* synthetic */ String c;

    public /* synthetic */ lxa(q0b q0bVar, String str, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                q0b q0bVar = this.b;
                String str = this.c;
                l11.w(q0bVar.getContext(), ah7.s1(q0bVar.a).n4.Q1.f + str, false);
                break;
            case 1:
                q0b q0bVar2 = this.b;
                String str2 = this.c;
                l11.w(q0bVar2.getContext(), ah7.s1(q0bVar2.a).n4.Q1.f + str2, false);
                break;
            case 2:
                q0b q0bVar3 = this.b;
                String str3 = this.c;
                l11.w(q0bVar3.getContext(), ah7.s1(q0bVar3.a).n4.Q1.f + str3, false);
                break;
            case 3:
                q0b q0bVar4 = this.b;
                String str4 = this.c;
                l11.w(q0bVar4.getContext(), ah7.s1(q0bVar4.a).n4.Q1.f + str4, false);
                break;
            case 4:
                q0b q0bVar5 = this.b;
                String str5 = this.c;
                long j = q0bVar5.O1;
                q0bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    q0bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof cw1) {
                            cw1 cw1Var = (cw1) Q;
                            if (cw1Var.a() == j) {
                                c41.b0(cw1Var).I(R.raw.gift, qf6.M0(2131744737, null), pl.U2(qf6.a0(null, null, 2131744735, vh3.s(j)))).k(true);
                                break;
                            }
                        }
                        es7 f = es7.f(q0bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        es7.f(q0bVar5.a).k(5, Long.valueOf(j), bool);
                        cw1 ga = cw1.ga(j);
                        ga.whenFullyVisible(new kca(q0bVar5, ga, (byte) 22));
                        Q.presentFragment(ga);
                        break;
                    }
                } else {
                    q0bVar5.u2(0, true, null);
                    break;
                }
                break;
            case 5:
                q0b q0bVar6 = this.b;
                pl.g(this.c);
                u31 k = q0bVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                q0b q0bVar7 = this.b;
                String str6 = this.c;
                q0bVar7.dismiss();
                l11.u(q0bVar7.getContext(), "https://" + ah7.s1(q0bVar7.a).P2 + "/" + str6);
                break;
            case 7:
                q0b q0bVar8 = this.b;
                String str7 = this.c;
                l11.w(q0bVar8.getContext(), ah7.s1(q0bVar8.a).n4.Q1.f + str7, false);
                break;
            default:
                q0b q0bVar9 = this.b;
                String str8 = this.c;
                l11.w(q0bVar9.getContext(), ah7.s1(q0bVar9.a).n4.Q1.f + str8, false);
                break;
        }
    }
}
