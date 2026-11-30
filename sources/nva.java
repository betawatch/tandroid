// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;
    public final /* synthetic */ String c;

    public /* synthetic */ nva(sya syaVar, String str, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                sya syaVar = this.b;
                String str = this.c;
                n01.w(syaVar.getContext(), ef7.s1(syaVar.a).l4.P1.f + str, false);
                break;
            case 1:
                sya syaVar2 = this.b;
                String str2 = this.c;
                n01.w(syaVar2.getContext(), ef7.s1(syaVar2.a).l4.P1.f + str2, false);
                break;
            case 2:
                sya syaVar3 = this.b;
                String str3 = this.c;
                n01.w(syaVar3.getContext(), ef7.s1(syaVar3.a).l4.P1.f + str3, false);
                break;
            case 3:
                sya syaVar4 = this.b;
                String str4 = this.c;
                n01.w(syaVar4.getContext(), ef7.s1(syaVar4.a).l4.P1.f + str4, false);
                break;
            case 4:
                sya syaVar5 = this.b;
                String str5 = this.c;
                long j = syaVar5.S1;
                syaVar5.f2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    syaVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof cv1) {
                            cv1 cv1Var = (cv1) Q;
                            if (cv1Var.a() == j) {
                                e31.b0(cv1Var).I(R.raw.gift, xd6.M0(2131744745, null), hl.T2(xd6.a0(null, null, 2131744743, ig3.s(j)))).k(true);
                                break;
                            }
                        }
                        lq7 f = lq7.f(syaVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        lq7.f(syaVar5.a).k(5, Long.valueOf(j), bool);
                        cv1 fa = cv1.fa(j);
                        fa.whenFullyVisible(new yaa(syaVar5, fa, (byte) 21));
                        Q.presentFragment(fa);
                        break;
                    }
                } else {
                    syaVar5.A2(0, true, null);
                    break;
                }
                break;
            case 5:
                sya syaVar6 = this.b;
                hl.g(this.c);
                w21 k = syaVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                sya syaVar7 = this.b;
                String str6 = this.c;
                syaVar7.dismiss();
                n01.u(syaVar7.getContext(), "https://" + ef7.s1(syaVar7.a).N2 + "/" + str6);
                break;
            case 7:
                sya syaVar8 = this.b;
                String str7 = this.c;
                n01.w(syaVar8.getContext(), ef7.s1(syaVar8.a).l4.P1.f + str7, false);
                break;
            default:
                sya syaVar9 = this.b;
                String str8 = this.c;
                n01.w(syaVar9.getContext(), ef7.s1(syaVar9.a).l4.P1.f + str8, false);
                break;
        }
    }
}
