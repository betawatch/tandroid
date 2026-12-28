// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class iza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;
    public final /* synthetic */ String c;

    public /* synthetic */ iza(c3b c3bVar, String str, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c3b c3bVar = this.b;
                String str = this.c;
                e21.w(c3bVar.getContext(), ((String) gj7.w1(c3bVar.a).r4.W1.g) + str, false);
                break;
            case 1:
                c3b c3bVar2 = this.b;
                String str2 = this.c;
                e21.w(c3bVar2.getContext(), ((String) gj7.w1(c3bVar2.a).r4.W1.g) + str2, false);
                break;
            case 2:
                c3b c3bVar3 = this.b;
                String str3 = this.c;
                c3bVar3.dismiss();
                e21.u(c3bVar3.getContext(), "https://" + gj7.w1(c3bVar3.a).S2 + "/" + str3);
                break;
            case 3:
                c3b c3bVar4 = this.b;
                String str4 = this.c;
                e21.w(c3bVar4.getContext(), ((String) gj7.w1(c3bVar4.a).r4.W1.g) + str4, false);
                break;
            case 4:
                c3b c3bVar5 = this.b;
                String str5 = this.c;
                e21.w(c3bVar5.getContext(), ((String) gj7.w1(c3bVar5.a).r4.W1.g) + str5, false);
                break;
            case 5:
                c3b c3bVar6 = this.b;
                String str6 = this.c;
                e21.w(c3bVar6.getContext(), ((String) gj7.w1(c3bVar6.a).r4.W1.g) + str6, false);
                break;
            case 6:
                c3b c3bVar7 = this.b;
                String str7 = this.c;
                e21.w(c3bVar7.getContext(), ((String) gj7.w1(c3bVar7.a).r4.W1.g) + str7, false);
                break;
            case 7:
                c3b c3bVar8 = this.b;
                String str8 = this.c;
                long j = c3bVar8.R1;
                c3bVar8.e2.setLoading(false);
                if (!TextUtils.isEmpty(str8)) {
                    c3bVar8.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof yv1) {
                            yv1 yv1Var = (yv1) R;
                            if (yv1Var.a() == j) {
                                u41.b0(yv1Var).I(R.raw.gift, ki6.M0(2131744549, null), nm.X2(ki6.a0(null, null, 2131744547, fj3.s(j)))).k(true);
                                break;
                            }
                        }
                        yv7 f = yv7.f(c3bVar8.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        yv7.f(c3bVar8.a).k(5, Long.valueOf(j), bool);
                        yv1 ra = yv1.ra(j);
                        ra.whenFullyVisible(new r0b((Object) c3bVar8, (Object) ra, (byte) 3));
                        R.presentFragment(ra);
                        break;
                    }
                } else {
                    c3bVar8.D2(0, true, null);
                    break;
                }
                break;
            default:
                c3b c3bVar9 = this.b;
                nm.g(this.c);
                n41 k = c3bVar9.i().k(false);
                k.u = true;
                k.j();
                break;
        }
    }
}
