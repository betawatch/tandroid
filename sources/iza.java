// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class iza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;
    public final /* synthetic */ String c;

    public /* synthetic */ iza(m2b m2bVar, String str, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                m2b m2bVar = this.b;
                String str = this.c;
                q11.w(m2bVar.getContext(), qh7.s1(m2bVar.a).n4.R1.f + str, false);
                break;
            case 1:
                m2b m2bVar2 = this.b;
                String str2 = this.c;
                q11.w(m2bVar2.getContext(), qh7.s1(m2bVar2.a).n4.R1.f + str2, false);
                break;
            case 2:
                m2b m2bVar3 = this.b;
                String str3 = this.c;
                q11.w(m2bVar3.getContext(), qh7.s1(m2bVar3.a).n4.R1.f + str3, false);
                break;
            case 3:
                m2b m2bVar4 = this.b;
                String str4 = this.c;
                q11.w(m2bVar4.getContext(), qh7.s1(m2bVar4.a).n4.R1.f + str4, false);
                break;
            case 4:
                m2b m2bVar5 = this.b;
                String str5 = this.c;
                long j = m2bVar5.O1;
                m2bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    m2bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof gw1) {
                            gw1 gw1Var = (gw1) Q;
                            if (gw1Var.a() == j) {
                                h41.b0(gw1Var).I(R.raw.gift, fg6.M0(2131744695, null), ul.U2(fg6.a0(null, null, 2131744693, ai3.s(j)))).k(true);
                                break;
                            }
                        }
                        yt7 f = yt7.f(m2bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        yt7.f(m2bVar5.a).k(5, Long.valueOf(j), bool);
                        gw1 ga = gw1.ga(j);
                        ga.whenFullyVisible(new yza((Object) m2bVar5, (Object) ga, (byte) 3));
                        Q.presentFragment(ga);
                        break;
                    }
                } else {
                    m2bVar5.u2(0, true, null);
                    break;
                }
                break;
            case 5:
                m2b m2bVar6 = this.b;
                ul.g(this.c);
                z31 k = m2bVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                m2b m2bVar7 = this.b;
                String str6 = this.c;
                m2bVar7.dismiss();
                q11.u(m2bVar7.getContext(), "https://" + qh7.s1(m2bVar7.a).P2 + "/" + str6);
                break;
            case 7:
                m2b m2bVar8 = this.b;
                String str7 = this.c;
                q11.w(m2bVar8.getContext(), qh7.s1(m2bVar8.a).n4.R1.f + str7, false);
                break;
            default:
                m2b m2bVar9 = this.b;
                String str8 = this.c;
                q11.w(m2bVar9.getContext(), qh7.s1(m2bVar9.a).n4.R1.f + str8, false);
                break;
        }
    }
}
