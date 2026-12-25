// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class pab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;
    public final /* synthetic */ String c;

    public /* synthetic */ pab(ndb ndbVar, String str, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ndb ndbVar = this.b;
                String str = this.c;
                k31.w(ndbVar.getContext(), cq7.w1(ndbVar.a).r4.V1.f + str, false);
                break;
            case 1:
                ndb ndbVar2 = this.b;
                String str2 = this.c;
                k31.w(ndbVar2.getContext(), cq7.w1(ndbVar2.a).r4.V1.f + str2, false);
                break;
            case 2:
                ndb ndbVar3 = this.b;
                String str3 = this.c;
                k31.w(ndbVar3.getContext(), cq7.w1(ndbVar3.a).r4.V1.f + str3, false);
                break;
            case 3:
                ndb ndbVar4 = this.b;
                String str4 = this.c;
                k31.w(ndbVar4.getContext(), cq7.w1(ndbVar4.a).r4.V1.f + str4, false);
                break;
            case 4:
                ndb ndbVar5 = this.b;
                String str5 = this.c;
                long j = ndbVar5.R1;
                ndbVar5.e2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    ndbVar5.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof wx1) {
                            wx1 wx1Var = (wx1) R;
                            if (wx1Var.a() == j) {
                                b61.b0(wx1Var).I(R.raw.gift, uo6.M0(2131744549, null), cn.W2(uo6.a0(null, null, 2131744547, im3.s(j)))).k(true);
                                break;
                            }
                        }
                        v28 f = v28.f(ndbVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        v28.f(ndbVar5.a).k(5, Long.valueOf(j), bool);
                        wx1 oa = wx1.oa(j);
                        oa.whenFullyVisible(new xab(ndbVar5, oa, (byte) 5));
                        R.presentFragment(oa);
                        break;
                    }
                } else {
                    ndbVar5.D2(0, true, null);
                    break;
                }
                break;
            case 5:
                ndb ndbVar6 = this.b;
                cn.g(this.c);
                u51 k = ndbVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                ndb ndbVar7 = this.b;
                String str6 = this.c;
                ndbVar7.dismiss();
                k31.u(ndbVar7.getContext(), "https://" + cq7.w1(ndbVar7.a).S2 + "/" + str6);
                break;
            case 7:
                ndb ndbVar8 = this.b;
                String str7 = this.c;
                k31.w(ndbVar8.getContext(), cq7.w1(ndbVar8.a).r4.V1.f + str7, false);
                break;
            default:
                ndb ndbVar9 = this.b;
                String str8 = this.c;
                k31.w(ndbVar9.getContext(), cq7.w1(ndbVar9.a).r4.V1.f + str8, false);
                break;
        }
    }
}
