// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class tua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;
    public final /* synthetic */ String c;

    public /* synthetic */ tua(zxa zxaVar, String str, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zxa zxaVar = this.b;
                String str = this.c;
                j4h.w(zxaVar.getContext(), ((String) gg7.w1(zxaVar.a).r4.Y1.g) + str, false);
                break;
            case 1:
                zxa zxaVar2 = this.b;
                String str2 = this.c;
                j4h.w(zxaVar2.getContext(), ((String) gg7.w1(zxaVar2.a).r4.Y1.g) + str2, false);
                break;
            case 2:
                zxa zxaVar3 = this.b;
                String str3 = this.c;
                zxaVar3.dismiss();
                j4h.u(zxaVar3.getContext(), "https://" + gg7.w1(zxaVar3.a).S2 + "/" + str3);
                break;
            case 3:
                zxa zxaVar4 = this.b;
                String str4 = this.c;
                j4h.w(zxaVar4.getContext(), ((String) gg7.w1(zxaVar4.a).r4.Y1.g) + str4, false);
                break;
            case 4:
                zxa zxaVar5 = this.b;
                String str5 = this.c;
                j4h.w(zxaVar5.getContext(), ((String) gg7.w1(zxaVar5.a).r4.Y1.g) + str5, false);
                break;
            case 5:
                zxa zxaVar6 = this.b;
                String str6 = this.c;
                j4h.w(zxaVar6.getContext(), ((String) gg7.w1(zxaVar6.a).r4.Y1.g) + str6, false);
                break;
            case 6:
                zxa zxaVar7 = this.b;
                String str7 = this.c;
                j4h.w(zxaVar7.getContext(), ((String) gg7.w1(zxaVar7.a).r4.Y1.g) + str7, false);
                break;
            case 7:
                zxa zxaVar8 = this.b;
                String str8 = this.c;
                long j = zxaVar8.R1;
                zxaVar8.e2.setLoading(false);
                if (!TextUtils.isEmpty(str8)) {
                    zxaVar8.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof wu1) {
                            wu1 wu1Var = (wu1) R;
                            if (wu1Var.a() == j) {
                                j41.b0(wu1Var).I(R.raw.gift, rf6.M0(2131744514, null), pm.X2(rf6.a0(null, null, 2131744512, nth.s(j)))).k(true);
                                break;
                            }
                        }
                        ws7 f = ws7.f(zxaVar8.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        ws7.f(zxaVar8.a).k(5, Long.valueOf(j), bool);
                        wu1 ra = wu1.ra(j);
                        ra.whenFullyVisible(new jua(zxaVar8, ra, (byte) 10));
                        R.presentFragment(ra);
                        break;
                    }
                } else {
                    zxaVar8.E2(0, true, null);
                    break;
                }
                break;
            default:
                zxa zxaVar9 = this.b;
                pm.g(this.c);
                c41 k = zxaVar9.j().k(false);
                k.u = true;
                k.j();
                break;
        }
    }
}
