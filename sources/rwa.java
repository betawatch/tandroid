// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;
    public final /* synthetic */ String c;

    public /* synthetic */ rwa(wza wzaVar, String str, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wza wzaVar = this.b;
                String str = this.c;
                y01.w(wzaVar.getContext(), fg7.s1(wzaVar.a).l4.P1.f + str, false);
                break;
            case 1:
                wza wzaVar2 = this.b;
                String str2 = this.c;
                y01.w(wzaVar2.getContext(), fg7.s1(wzaVar2.a).l4.P1.f + str2, false);
                break;
            case 2:
                wza wzaVar3 = this.b;
                String str3 = this.c;
                y01.w(wzaVar3.getContext(), fg7.s1(wzaVar3.a).l4.P1.f + str3, false);
                break;
            case 3:
                wza wzaVar4 = this.b;
                String str4 = this.c;
                y01.w(wzaVar4.getContext(), fg7.s1(wzaVar4.a).l4.P1.f + str4, false);
                break;
            case 4:
                wza wzaVar5 = this.b;
                String str5 = this.c;
                long j = wzaVar5.O1;
                wzaVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    wzaVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof ov1) {
                            ov1 ov1Var = (ov1) Q;
                            if (ov1Var.a() == j) {
                                p31.b0(ov1Var).I(R.raw.gift, ve6.M0(2131744745, null), gl.T2(ve6.a0(null, null, 2131744743, bh3.s(j)))).k(true);
                                break;
                            }
                        }
                        nr7 f = nr7.f(wzaVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        nr7.f(wzaVar5.a).k(5, Long.valueOf(j), bool);
                        ov1 fa = ov1.fa(j);
                        fa.whenFullyVisible(new bca(wzaVar5, fa, (byte) 21));
                        Q.presentFragment(fa);
                        break;
                    }
                } else {
                    wzaVar5.u2(0, true, null);
                    break;
                }
                break;
            case 5:
                wza wzaVar6 = this.b;
                gl.g(this.c);
                h31 k = wzaVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                wza wzaVar7 = this.b;
                String str6 = this.c;
                wzaVar7.dismiss();
                y01.u(wzaVar7.getContext(), "https://" + fg7.s1(wzaVar7.a).N2 + "/" + str6);
                break;
            case 7:
                wza wzaVar8 = this.b;
                String str7 = this.c;
                y01.w(wzaVar8.getContext(), fg7.s1(wzaVar8.a).l4.P1.f + str7, false);
                break;
            default:
                wza wzaVar9 = this.b;
                String str8 = this.c;
                y01.w(wzaVar9.getContext(), fg7.s1(wzaVar9.a).l4.P1.f + str8, false);
                break;
        }
    }
}
