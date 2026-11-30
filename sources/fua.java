// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;
    public final /* synthetic */ String c;

    public /* synthetic */ fua(kxa kxaVar, String str, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                kxa kxaVar = this.b;
                String str = this.c;
                n01.w(kxaVar.getContext(), ce7.s1(kxaVar.a).l4.O1.f + str, false);
                break;
            case 1:
                kxa kxaVar2 = this.b;
                String str2 = this.c;
                n01.w(kxaVar2.getContext(), ce7.s1(kxaVar2.a).l4.O1.f + str2, false);
                break;
            case 2:
                kxa kxaVar3 = this.b;
                String str3 = this.c;
                n01.w(kxaVar3.getContext(), ce7.s1(kxaVar3.a).l4.O1.f + str3, false);
                break;
            case 3:
                kxa kxaVar4 = this.b;
                String str4 = this.c;
                n01.w(kxaVar4.getContext(), ce7.s1(kxaVar4.a).l4.O1.f + str4, false);
                break;
            case 4:
                kxa kxaVar5 = this.b;
                String str5 = this.c;
                long j = kxaVar5.S1;
                kxaVar5.f2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    kxaVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof cv1) {
                            cv1 cv1Var = (cv1) Q;
                            if (cv1Var.a() == j) {
                                e31.b0(cv1Var).I(R.raw.gift, sc6.M0(2131744745, null), gl.T2(sc6.a0(null, null, 2131744743, fg3.s(j)))).k(true);
                                break;
                            }
                        }
                        ep7 f = ep7.f(kxaVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        ep7.f(kxaVar5.a).k(5, Long.valueOf(j), bool);
                        cv1 ga = cv1.ga(j);
                        ga.whenFullyVisible(new x9a(kxaVar5, ga, (byte) 20));
                        Q.presentFragment(ga);
                        break;
                    }
                } else {
                    kxaVar5.A2(0, true, null);
                    break;
                }
                break;
            case 5:
                kxa kxaVar6 = this.b;
                gl.g(this.c);
                w21 k = kxaVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                kxa kxaVar7 = this.b;
                String str6 = this.c;
                kxaVar7.dismiss();
                n01.u(kxaVar7.getContext(), "https://" + ce7.s1(kxaVar7.a).N2 + "/" + str6);
                break;
            case 7:
                kxa kxaVar8 = this.b;
                String str7 = this.c;
                n01.w(kxaVar8.getContext(), ce7.s1(kxaVar8.a).l4.O1.f + str7, false);
                break;
            default:
                kxa kxaVar9 = this.b;
                String str8 = this.c;
                n01.w(kxaVar9.getContext(), ce7.s1(kxaVar9.a).l4.O1.f + str8, false);
                break;
        }
    }
}
