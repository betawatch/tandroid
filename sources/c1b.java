// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class c1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ String c;

    public /* synthetic */ c1b(v4b v4bVar, String str, byte b) {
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
                f21.w(v4bVar.getContext(), ((String) mk7.w1(v4bVar.a).r4.Y1.g) + str, false);
                break;
            case 1:
                v4b v4bVar2 = this.b;
                String str2 = this.c;
                f21.w(v4bVar2.getContext(), ((String) mk7.w1(v4bVar2.a).r4.Y1.g) + str2, false);
                break;
            case 2:
                v4b v4bVar3 = this.b;
                String str3 = this.c;
                v4bVar3.dismiss();
                f21.u(v4bVar3.getContext(), "https://" + mk7.w1(v4bVar3.a).S2 + "/" + str3);
                break;
            case 3:
                v4b v4bVar4 = this.b;
                String str4 = this.c;
                f21.w(v4bVar4.getContext(), ((String) mk7.w1(v4bVar4.a).r4.Y1.g) + str4, false);
                break;
            case 4:
                v4b v4bVar5 = this.b;
                String str5 = this.c;
                f21.w(v4bVar5.getContext(), ((String) mk7.w1(v4bVar5.a).r4.Y1.g) + str5, false);
                break;
            case 5:
                v4b v4bVar6 = this.b;
                String str6 = this.c;
                f21.w(v4bVar6.getContext(), ((String) mk7.w1(v4bVar6.a).r4.Y1.g) + str6, false);
                break;
            case 6:
                v4b v4bVar7 = this.b;
                String str7 = this.c;
                f21.w(v4bVar7.getContext(), ((String) mk7.w1(v4bVar7.a).r4.Y1.g) + str7, false);
                break;
            case 7:
                v4b v4bVar8 = this.b;
                String str8 = this.c;
                long j = v4bVar8.R1;
                v4bVar8.e2.setLoading(false);
                if (!TextUtils.isEmpty(str8)) {
                    v4bVar8.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof yv1) {
                            yv1 yv1Var = (yv1) R;
                            if (yv1Var.a() == j) {
                                v41.b0(yv1Var).I(R.raw.gift, fj6.M0(2131744516, null), nm.X2(fj6.a0(null, null, 2131744514, gj3.s(j)))).k(true);
                                break;
                            }
                        }
                        ex7 f = ex7.f(v4bVar8.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        ex7.f(v4bVar8.a).k(5, Long.valueOf(j), bool);
                        yv1 ra = yv1.ra(j);
                        ra.whenFullyVisible(new o1b(v4bVar8, ra, (byte) 8));
                        R.presentFragment(ra);
                        break;
                    }
                } else {
                    v4bVar8.D2(0, true, null);
                    break;
                }
                break;
            default:
                v4b v4bVar9 = this.b;
                nm.g(this.c);
                o41 k = v4bVar9.i().k(false);
                k.u = true;
                k.j();
                break;
        }
    }
}
