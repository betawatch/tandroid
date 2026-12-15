// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;
    public final /* synthetic */ String c;

    public /* synthetic */ h1b(p4b p4bVar, String str, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                p4b p4bVar = this.b;
                String str = this.c;
                v11.w(p4bVar.getContext(), ij7.s1(p4bVar.a).n4.P1.f + str, false);
                break;
            case 1:
                p4b p4bVar2 = this.b;
                String str2 = this.c;
                v11.w(p4bVar2.getContext(), ij7.s1(p4bVar2.a).n4.P1.f + str2, false);
                break;
            case 2:
                p4b p4bVar3 = this.b;
                String str3 = this.c;
                v11.w(p4bVar3.getContext(), ij7.s1(p4bVar3.a).n4.P1.f + str3, false);
                break;
            case 3:
                p4b p4bVar4 = this.b;
                String str4 = this.c;
                v11.w(p4bVar4.getContext(), ij7.s1(p4bVar4.a).n4.P1.f + str4, false);
                break;
            case 4:
                p4b p4bVar5 = this.b;
                String str5 = this.c;
                long j = p4bVar5.O1;
                p4bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    p4bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof gw1) {
                            gw1 gw1Var = (gw1) Q;
                            if (gw1Var.a() == j) {
                                m41.b0(gw1Var).I(R.raw.gift, fi6.M0(2131744656, null), bm.V2(fi6.a0(null, null, 2131744654, ri3.s(j)))).k(true);
                                break;
                            }
                        }
                        ov7 f = ov7.f(p4bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        ov7.f(p4bVar5.a).k(5, Long.valueOf(j), bool);
                        gw1 da = gw1.da(j);
                        da.whenFullyVisible(new hra(p4bVar5, da, (byte) 16));
                        Q.presentFragment(da);
                        break;
                    }
                } else {
                    p4bVar5.w2(0, true, null);
                    break;
                }
                break;
            case 5:
                p4b p4bVar6 = this.b;
                bm.g(this.c);
                e41 k = p4bVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                p4b p4bVar7 = this.b;
                String str6 = this.c;
                p4bVar7.dismiss();
                v11.u(p4bVar7.getContext(), "https://" + ij7.s1(p4bVar7.a).P2 + "/" + str6);
                break;
            case 7:
                p4b p4bVar8 = this.b;
                String str7 = this.c;
                v11.w(p4bVar8.getContext(), ij7.s1(p4bVar8.a).n4.P1.f + str7, false);
                break;
            default:
                p4b p4bVar9 = this.b;
                String str8 = this.c;
                v11.w(p4bVar9.getContext(), ij7.s1(p4bVar9.a).n4.P1.f + str8, false);
                break;
        }
    }
}
