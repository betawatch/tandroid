// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;
    public final /* synthetic */ String c;

    public /* synthetic */ k1b(s4b s4bVar, String str, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                s4b s4bVar = this.b;
                String str = this.c;
                v11.w(s4bVar.getContext(), lj7.s1(s4bVar.a).n4.P1.f + str, false);
                break;
            case 1:
                s4b s4bVar2 = this.b;
                String str2 = this.c;
                v11.w(s4bVar2.getContext(), lj7.s1(s4bVar2.a).n4.P1.f + str2, false);
                break;
            case 2:
                s4b s4bVar3 = this.b;
                String str3 = this.c;
                v11.w(s4bVar3.getContext(), lj7.s1(s4bVar3.a).n4.P1.f + str3, false);
                break;
            case 3:
                s4b s4bVar4 = this.b;
                String str4 = this.c;
                v11.w(s4bVar4.getContext(), lj7.s1(s4bVar4.a).n4.P1.f + str4, false);
                break;
            case 4:
                s4b s4bVar5 = this.b;
                String str5 = this.c;
                long j = s4bVar5.O1;
                s4bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    s4bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof gw1) {
                            gw1 gw1Var = (gw1) Q;
                            if (gw1Var.a() == j) {
                                m41.b0(gw1Var).I(R.raw.gift, hi6.M0(2131744656, null), bm.V2(hi6.a0(null, null, 2131744654, si3.s(j)))).k(true);
                                break;
                            }
                        }
                        rv7 f = rv7.f(s4bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        rv7.f(s4bVar5.a).k(5, Long.valueOf(j), bool);
                        gw1 da = gw1.da(j);
                        da.whenFullyVisible(new ara(s4bVar5, da, (byte) 17));
                        Q.presentFragment(da);
                        break;
                    }
                } else {
                    s4bVar5.w2(0, true, null);
                    break;
                }
                break;
            case 5:
                s4b s4bVar6 = this.b;
                bm.g(this.c);
                e41 k = s4bVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                s4b s4bVar7 = this.b;
                String str6 = this.c;
                s4bVar7.dismiss();
                v11.u(s4bVar7.getContext(), "https://" + lj7.s1(s4bVar7.a).P2 + "/" + str6);
                break;
            case 7:
                s4b s4bVar8 = this.b;
                String str7 = this.c;
                v11.w(s4bVar8.getContext(), lj7.s1(s4bVar8.a).n4.P1.f + str7, false);
                break;
            default:
                s4b s4bVar9 = this.b;
                String str8 = this.c;
                v11.w(s4bVar9.getContext(), lj7.s1(s4bVar9.a).n4.P1.f + str8, false);
                break;
        }
    }
}
