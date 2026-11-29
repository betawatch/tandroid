// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;
    public final /* synthetic */ String c;

    public /* synthetic */ oua(sxa sxaVar, String str, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                sxa sxaVar = this.b;
                String str = this.c;
                m11.w(sxaVar.getContext(), ye7.t1(sxaVar.a).m4.O1.f + str, false);
                break;
            case 1:
                sxa sxaVar2 = this.b;
                String str2 = this.c;
                m11.w(sxaVar2.getContext(), ye7.t1(sxaVar2.a).m4.O1.f + str2, false);
                break;
            case 2:
                sxa sxaVar3 = this.b;
                String str3 = this.c;
                m11.w(sxaVar3.getContext(), ye7.t1(sxaVar3.a).m4.O1.f + str3, false);
                break;
            case 3:
                sxa sxaVar4 = this.b;
                String str4 = this.c;
                m11.w(sxaVar4.getContext(), ye7.t1(sxaVar4.a).m4.O1.f + str4, false);
                break;
            case 4:
                sxa sxaVar5 = this.b;
                String str5 = this.c;
                long j = sxaVar5.S1;
                sxaVar5.f2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    sxaVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof zv1) {
                            zv1 zv1Var = (zv1) Q;
                            if (zv1Var.a() == j) {
                                d41.b0(zv1Var).I(R.raw.gift, nd6.M0(2131744721, null), hm.S2(nd6.a0(null, null, 2131744719, fh3.s(j)))).k(true);
                                break;
                            }
                        }
                        op7 f = op7.f(sxaVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        op7.f(sxaVar5.a).k(5, Long.valueOf(j), bool);
                        zv1 ha = zv1.ha(j);
                        ha.whenFullyVisible(new naa(sxaVar5, ha, (byte) 18));
                        Q.presentFragment(ha);
                        break;
                    }
                } else {
                    sxaVar5.A2(0, true, null);
                    break;
                }
                break;
            case 5:
                sxa sxaVar6 = this.b;
                hm.g(this.c);
                v31 k = sxaVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                sxa sxaVar7 = this.b;
                String str6 = this.c;
                sxaVar7.dismiss();
                m11.u(sxaVar7.getContext(), "https://" + ye7.t1(sxaVar7.a).N2 + "/" + str6);
                break;
            case 7:
                sxa sxaVar8 = this.b;
                String str7 = this.c;
                m11.w(sxaVar8.getContext(), ye7.t1(sxaVar8.a).m4.O1.f + str7, false);
                break;
            default:
                sxa sxaVar9 = this.b;
                String str8 = this.c;
                m11.w(sxaVar9.getContext(), ye7.t1(sxaVar9.a).m4.O1.f + str8, false);
                break;
        }
    }
}
