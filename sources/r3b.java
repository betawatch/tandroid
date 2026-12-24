// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;
    public final /* synthetic */ String c;

    public /* synthetic */ r3b(o6b o6bVar, String str, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                o6b o6bVar = this.b;
                String str = this.c;
                s11.w(o6bVar.getContext(), pk7.u1(o6bVar.a).n4.V1.f + str, false);
                break;
            case 1:
                o6b o6bVar2 = this.b;
                String str2 = this.c;
                s11.w(o6bVar2.getContext(), pk7.u1(o6bVar2.a).n4.V1.f + str2, false);
                break;
            case 2:
                o6b o6bVar3 = this.b;
                String str3 = this.c;
                s11.w(o6bVar3.getContext(), pk7.u1(o6bVar3.a).n4.V1.f + str3, false);
                break;
            case 3:
                o6b o6bVar4 = this.b;
                String str4 = this.c;
                s11.w(o6bVar4.getContext(), pk7.u1(o6bVar4.a).n4.V1.f + str4, false);
                break;
            case 4:
                o6b o6bVar5 = this.b;
                String str5 = this.c;
                long j = o6bVar5.O1;
                o6bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    o6bVar5.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof zv1) {
                            zv1 zv1Var = (zv1) R;
                            if (zv1Var.a() == j) {
                                j41.b0(zv1Var).I(R.raw.gift, wi6.M0(2131744577, null), bm.W2(wi6.a0(null, null, 2131744575, qi3.s(j)))).k(true);
                                break;
                            }
                        }
                        xw7 f = xw7.f(o6bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        xw7.f(o6bVar5.a).k(5, Long.valueOf(j), bool);
                        zv1 fa = zv1.fa(j);
                        fa.whenFullyVisible(new qma(o6bVar5, fa, (byte) 24));
                        R.presentFragment(fa);
                        break;
                    }
                } else {
                    o6bVar5.D2(0, true, null);
                    break;
                }
                break;
            case 5:
                o6b o6bVar6 = this.b;
                bm.g(this.c);
                b41 k = o6bVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                o6b o6bVar7 = this.b;
                String str6 = this.c;
                o6bVar7.dismiss();
                s11.u(o6bVar7.getContext(), "https://" + pk7.u1(o6bVar7.a).P2 + "/" + str6);
                break;
            case 7:
                o6b o6bVar8 = this.b;
                String str7 = this.c;
                s11.w(o6bVar8.getContext(), pk7.u1(o6bVar8.a).n4.V1.f + str7, false);
                break;
            default:
                o6b o6bVar9 = this.b;
                String str8 = this.c;
                s11.w(o6bVar9.getContext(), pk7.u1(o6bVar9.a).n4.V1.f + str8, false);
                break;
        }
    }
}
