// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;
    public final /* synthetic */ String c;

    public /* synthetic */ gab(hdb hdbVar, String str, byte b) {
        this.a = b;
        this.b = hdbVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hdb hdbVar = this.b;
                String str = this.c;
                f31.w(hdbVar.getContext(), wp7.w1(hdbVar.a).r4.W1.f + str, false);
                break;
            case 1:
                hdb hdbVar2 = this.b;
                String str2 = this.c;
                f31.w(hdbVar2.getContext(), wp7.w1(hdbVar2.a).r4.W1.f + str2, false);
                break;
            case 2:
                hdb hdbVar3 = this.b;
                String str3 = this.c;
                f31.w(hdbVar3.getContext(), wp7.w1(hdbVar3.a).r4.W1.f + str3, false);
                break;
            case 3:
                hdb hdbVar4 = this.b;
                String str4 = this.c;
                f31.w(hdbVar4.getContext(), wp7.w1(hdbVar4.a).r4.W1.f + str4, false);
                break;
            case 4:
                hdb hdbVar5 = this.b;
                String str5 = this.c;
                long j = hdbVar5.R1;
                hdbVar5.e2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    hdbVar5.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof qx1) {
                            qx1 qx1Var = (qx1) R;
                            if (qx1Var.a() == j) {
                                w51.b0(qx1Var).I(R.raw.gift, oo6.M0(2131744549, null), an.X2(oo6.a0(null, null, 2131744547, cm3.s(j)))).k(true);
                                break;
                            }
                        }
                        q28 f = q28.f(hdbVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        q28.f(hdbVar5.a).k(5, Long.valueOf(j), bool);
                        qx1 ra = qx1.ra(j);
                        ra.whenFullyVisible(new uab(hdbVar5, ra, (byte) 4));
                        R.presentFragment(ra);
                        break;
                    }
                } else {
                    hdbVar5.D2(0, true, null);
                    break;
                }
                break;
            case 5:
                hdb hdbVar6 = this.b;
                an.g(this.c);
                p51 k = hdbVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                hdb hdbVar7 = this.b;
                String str6 = this.c;
                hdbVar7.dismiss();
                f31.u(hdbVar7.getContext(), "https://" + wp7.w1(hdbVar7.a).S2 + "/" + str6);
                break;
            case 7:
                hdb hdbVar8 = this.b;
                String str7 = this.c;
                f31.w(hdbVar8.getContext(), wp7.w1(hdbVar8.a).r4.W1.f + str7, false);
                break;
            default:
                hdb hdbVar9 = this.b;
                String str8 = this.c;
                f31.w(hdbVar9.getContext(), wp7.w1(hdbVar9.a).r4.W1.f + str8, false);
                break;
        }
    }
}
