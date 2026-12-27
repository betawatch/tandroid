// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;
    public final /* synthetic */ String c;

    public /* synthetic */ fbb(geb gebVar, String str, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                geb gebVar = this.b;
                String str = this.c;
                g31.w(gebVar.getContext(), kq7.w1(gebVar.a).r4.X1.f + str, false);
                break;
            case 1:
                geb gebVar2 = this.b;
                String str2 = this.c;
                g31.w(gebVar2.getContext(), kq7.w1(gebVar2.a).r4.X1.f + str2, false);
                break;
            case 2:
                geb gebVar3 = this.b;
                String str3 = this.c;
                g31.w(gebVar3.getContext(), kq7.w1(gebVar3.a).r4.X1.f + str3, false);
                break;
            case 3:
                geb gebVar4 = this.b;
                String str4 = this.c;
                g31.w(gebVar4.getContext(), kq7.w1(gebVar4.a).r4.X1.f + str4, false);
                break;
            case 4:
                geb gebVar5 = this.b;
                String str5 = this.c;
                long j = gebVar5.R1;
                gebVar5.e2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    gebVar5.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof rx1) {
                            rx1 rx1Var = (rx1) R;
                            if (rx1Var.a() == j) {
                                x51.b0(rx1Var).I(R.raw.gift, qo6.M0(2131744549, null), an.X2(qo6.a0(null, null, 2131744547, dm3.s(j)))).k(true);
                                break;
                            }
                        }
                        e38 f = e38.f(gebVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        e38.f(gebVar5.a).k(5, Long.valueOf(j), bool);
                        rx1 ra = rx1.ra(j);
                        ra.whenFullyVisible(new jbb(gebVar5, ra, (byte) 7));
                        R.presentFragment(ra);
                        break;
                    }
                } else {
                    gebVar5.D2(0, true, null);
                    break;
                }
                break;
            case 5:
                geb gebVar6 = this.b;
                an.g(this.c);
                q51 k = gebVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                geb gebVar7 = this.b;
                String str6 = this.c;
                gebVar7.dismiss();
                g31.u(gebVar7.getContext(), "https://" + kq7.w1(gebVar7.a).S2 + "/" + str6);
                break;
            case 7:
                geb gebVar8 = this.b;
                String str7 = this.c;
                g31.w(gebVar8.getContext(), kq7.w1(gebVar8.a).r4.X1.f + str7, false);
                break;
            default:
                geb gebVar9 = this.b;
                String str8 = this.c;
                g31.w(gebVar9.getContext(), kq7.w1(gebVar9.a).r4.X1.f + str8, false);
                break;
        }
    }
}
