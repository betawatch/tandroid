// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;
    public final /* synthetic */ String c;

    public /* synthetic */ c0b(h3b h3bVar, String str, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                h3b h3bVar = this.b;
                String str = this.c;
                v11.w(h3bVar.getContext(), xi7.s1(h3bVar.a).n4.R1.f + str, false);
                break;
            case 1:
                h3b h3bVar2 = this.b;
                String str2 = this.c;
                v11.w(h3bVar2.getContext(), xi7.s1(h3bVar2.a).n4.R1.f + str2, false);
                break;
            case 2:
                h3b h3bVar3 = this.b;
                String str3 = this.c;
                v11.w(h3bVar3.getContext(), xi7.s1(h3bVar3.a).n4.R1.f + str3, false);
                break;
            case 3:
                h3b h3bVar4 = this.b;
                String str4 = this.c;
                v11.w(h3bVar4.getContext(), xi7.s1(h3bVar4.a).n4.R1.f + str4, false);
                break;
            case 4:
                h3b h3bVar5 = this.b;
                String str5 = this.c;
                long j = h3bVar5.O1;
                h3bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    h3bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof kw1) {
                            kw1 kw1Var = (kw1) Q;
                            if (kw1Var.a() == j) {
                                m41.b0(kw1Var).I(R.raw.gift, kh6.M0(2131744686, null), bm.V2(kh6.a0(null, null, 2131744684, gi3.s(j)))).k(true);
                                break;
                            }
                        }
                        dv7 f = dv7.f(h3bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        dv7.f(h3bVar5.a).k(5, Long.valueOf(j), bool);
                        kw1 ga = kw1.ga(j);
                        ga.whenFullyVisible(new fqa(h3bVar5, ga, (byte) 14));
                        Q.presentFragment(ga);
                        break;
                    }
                } else {
                    h3bVar5.v2(0, true, null);
                    break;
                }
                break;
            case 5:
                h3b h3bVar6 = this.b;
                bm.g(this.c);
                e41 k = h3bVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                h3b h3bVar7 = this.b;
                String str6 = this.c;
                h3bVar7.dismiss();
                v11.u(h3bVar7.getContext(), "https://" + xi7.s1(h3bVar7.a).P2 + "/" + str6);
                break;
            case 7:
                h3b h3bVar8 = this.b;
                String str7 = this.c;
                v11.w(h3bVar8.getContext(), xi7.s1(h3bVar8.a).n4.R1.f + str7, false);
                break;
            default:
                h3b h3bVar9 = this.b;
                String str8 = this.c;
                v11.w(h3bVar9.getContext(), xi7.s1(h3bVar9.a).n4.R1.f + str8, false);
                break;
        }
    }
}
