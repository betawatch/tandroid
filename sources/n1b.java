// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ String c;

    public /* synthetic */ n1b(v4b v4bVar, String str, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                v4b v4bVar = this.b;
                String str = this.c;
                v11.w(v4bVar.getContext(), oj7.s1(v4bVar.a).n4.P1.f + str, false);
                break;
            case 1:
                v4b v4bVar2 = this.b;
                String str2 = this.c;
                v11.w(v4bVar2.getContext(), oj7.s1(v4bVar2.a).n4.P1.f + str2, false);
                break;
            case 2:
                v4b v4bVar3 = this.b;
                String str3 = this.c;
                v11.w(v4bVar3.getContext(), oj7.s1(v4bVar3.a).n4.P1.f + str3, false);
                break;
            case 3:
                v4b v4bVar4 = this.b;
                String str4 = this.c;
                v11.w(v4bVar4.getContext(), oj7.s1(v4bVar4.a).n4.P1.f + str4, false);
                break;
            case 4:
                v4b v4bVar5 = this.b;
                String str5 = this.c;
                long j = v4bVar5.O1;
                v4bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    v4bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof gw1) {
                            gw1 gw1Var = (gw1) Q;
                            if (gw1Var.a() == j) {
                                m41.b0(gw1Var).I(R.raw.gift, ki6.M0(2131744656, null), bm.V2(ki6.a0(null, null, 2131744654, si3.s(j)))).k(true);
                                break;
                            }
                        }
                        uv7 f = uv7.f(v4bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        uv7.f(v4bVar5.a).k(5, Long.valueOf(j), bool);
                        gw1 da = gw1.da(j);
                        da.whenFullyVisible(new dra(v4bVar5, da, (byte) 17));
                        Q.presentFragment(da);
                        break;
                    }
                } else {
                    v4bVar5.w2(0, true, null);
                    break;
                }
                break;
            case 5:
                v4b v4bVar6 = this.b;
                bm.g(this.c);
                e41 k = v4bVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                v4b v4bVar7 = this.b;
                String str6 = this.c;
                v4bVar7.dismiss();
                v11.u(v4bVar7.getContext(), "https://" + oj7.s1(v4bVar7.a).P2 + "/" + str6);
                break;
            case 7:
                v4b v4bVar8 = this.b;
                String str7 = this.c;
                v11.w(v4bVar8.getContext(), oj7.s1(v4bVar8.a).n4.P1.f + str7, false);
                break;
            default:
                v4b v4bVar9 = this.b;
                String str8 = this.c;
                v11.w(v4bVar9.getContext(), oj7.s1(v4bVar9.a).n4.P1.f + str8, false);
                break;
        }
    }
}
