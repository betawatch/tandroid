// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class swa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;
    public final /* synthetic */ String c;

    public /* synthetic */ swa(xza xzaVar, String str, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                xza xzaVar = this.b;
                String str = this.c;
                y01.w(xzaVar.getContext(), fg7.s1(xzaVar.a).l4.P1.f + str, false);
                break;
            case 1:
                xza xzaVar2 = this.b;
                String str2 = this.c;
                y01.w(xzaVar2.getContext(), fg7.s1(xzaVar2.a).l4.P1.f + str2, false);
                break;
            case 2:
                xza xzaVar3 = this.b;
                String str3 = this.c;
                y01.w(xzaVar3.getContext(), fg7.s1(xzaVar3.a).l4.P1.f + str3, false);
                break;
            case 3:
                xza xzaVar4 = this.b;
                String str4 = this.c;
                y01.w(xzaVar4.getContext(), fg7.s1(xzaVar4.a).l4.P1.f + str4, false);
                break;
            case 4:
                xza xzaVar5 = this.b;
                String str5 = this.c;
                long j = xzaVar5.O1;
                xzaVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    xzaVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof ov1) {
                            ov1 ov1Var = (ov1) Q;
                            if (ov1Var.a() == j) {
                                p31.b0(ov1Var).I(R.raw.gift, ue6.M0(2131744740, null), gl.T2(ue6.a0(null, null, 2131744738, bh3.s(j)))).k(true);
                                break;
                            }
                        }
                        or7 f = or7.f(xzaVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        or7.f(xzaVar5.a).k(5, Long.valueOf(j), bool);
                        ov1 ga = ov1.ga(j);
                        ga.whenFullyVisible(new vba(xzaVar5, ga, (byte) 22));
                        Q.presentFragment(ga);
                        break;
                    }
                } else {
                    xzaVar5.u2(0, true, null);
                    break;
                }
                break;
            case 5:
                xza xzaVar6 = this.b;
                gl.g(this.c);
                h31 k = xzaVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                xza xzaVar7 = this.b;
                String str6 = this.c;
                xzaVar7.dismiss();
                y01.u(xzaVar7.getContext(), "https://" + fg7.s1(xzaVar7.a).N2 + "/" + str6);
                break;
            case 7:
                xza xzaVar8 = this.b;
                String str7 = this.c;
                y01.w(xzaVar8.getContext(), fg7.s1(xzaVar8.a).l4.P1.f + str7, false);
                break;
            default:
                xza xzaVar9 = this.b;
                String str8 = this.c;
                y01.w(xzaVar9.getContext(), fg7.s1(xzaVar9.a).l4.P1.f + str8, false);
                break;
        }
    }
}
