// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;
    public final /* synthetic */ String c;

    public /* synthetic */ kxa(p0b p0bVar, String str, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                p0b p0bVar = this.b;
                String str = this.c;
                k11.w(p0bVar.getContext(), yg7.s1(p0bVar.a).l4.Q1.f + str, false);
                break;
            case 1:
                p0b p0bVar2 = this.b;
                String str2 = this.c;
                k11.w(p0bVar2.getContext(), yg7.s1(p0bVar2.a).l4.Q1.f + str2, false);
                break;
            case 2:
                p0b p0bVar3 = this.b;
                String str3 = this.c;
                k11.w(p0bVar3.getContext(), yg7.s1(p0bVar3.a).l4.Q1.f + str3, false);
                break;
            case 3:
                p0b p0bVar4 = this.b;
                String str4 = this.c;
                k11.w(p0bVar4.getContext(), yg7.s1(p0bVar4.a).l4.Q1.f + str4, false);
                break;
            case 4:
                p0b p0bVar5 = this.b;
                String str5 = this.c;
                long j = p0bVar5.O1;
                p0bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    p0bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof bw1) {
                            bw1 bw1Var = (bw1) Q;
                            if (bw1Var.a() == j) {
                                b41.b0(bw1Var).I(R.raw.gift, of6.M0(2131744739, null), ol.T2(of6.a0(null, null, 2131744737, uh3.s(j)))).k(true);
                                break;
                            }
                        }
                        ds7 f = ds7.f(p0bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        ds7.f(p0bVar5.a).k(5, Long.valueOf(j), bool);
                        bw1 ga = bw1.ga(j);
                        ga.whenFullyVisible(new jca(p0bVar5, ga, (byte) 22));
                        Q.presentFragment(ga);
                        break;
                    }
                } else {
                    p0bVar5.u2(0, true, null);
                    break;
                }
                break;
            case 5:
                p0b p0bVar6 = this.b;
                ol.g(this.c);
                t31 k = p0bVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                p0b p0bVar7 = this.b;
                String str6 = this.c;
                p0bVar7.dismiss();
                k11.u(p0bVar7.getContext(), "https://" + yg7.s1(p0bVar7.a).N2 + "/" + str6);
                break;
            case 7:
                p0b p0bVar8 = this.b;
                String str7 = this.c;
                k11.w(p0bVar8.getContext(), yg7.s1(p0bVar8.a).l4.Q1.f + str7, false);
                break;
            default:
                p0b p0bVar9 = this.b;
                String str8 = this.c;
                k11.w(p0bVar9.getContext(), yg7.s1(p0bVar9.a).l4.Q1.f + str8, false);
                break;
        }
    }
}
