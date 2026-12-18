// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;
    public final /* synthetic */ String c;

    public /* synthetic */ f9b(pcb pcbVar, String str, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 0;
        switch (this.a) {
            case 0:
                pcb pcbVar = this.b;
                String str = this.c;
                l21.w(pcbVar.getContext(), ep7.s1(pcbVar.a).q4.Q1.f + str, false);
                break;
            case 1:
                pcb pcbVar2 = this.b;
                String str2 = this.c;
                l21.w(pcbVar2.getContext(), ep7.s1(pcbVar2.a).q4.Q1.f + str2, false);
                break;
            case 2:
                pcb pcbVar3 = this.b;
                String str3 = this.c;
                l21.w(pcbVar3.getContext(), ep7.s1(pcbVar3.a).q4.Q1.f + str3, false);
                break;
            case 3:
                pcb pcbVar4 = this.b;
                String str4 = this.c;
                l21.w(pcbVar4.getContext(), ep7.s1(pcbVar4.a).q4.Q1.f + str4, false);
                break;
            case 4:
                pcb pcbVar5 = this.b;
                String str5 = this.c;
                long j = pcbVar5.R1;
                pcbVar5.e2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    pcbVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof zw1) {
                            zw1 zw1Var = (zw1) Q;
                            if (zw1Var.a() == j) {
                                d51.b0(zw1Var).I(R.raw.gift, on6.M0(2131744620, null), cm.V2(on6.a0(null, null, 2131744618, gl3.s(j)))).k(true);
                                break;
                            }
                        }
                        v18 f = v18.f(pcbVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        v18.f(pcbVar5.a).k(5, Long.valueOf(j), bool);
                        zw1 ka = zw1.ka(j);
                        ka.whenFullyVisible(new gab(pcbVar5, ka, b));
                        Q.presentFragment(ka);
                        break;
                    }
                } else {
                    pcbVar5.z2(0, true, null);
                    break;
                }
                break;
            case 5:
                pcb pcbVar6 = this.b;
                cm.g(this.c);
                w41 k = pcbVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                pcb pcbVar7 = this.b;
                String str6 = this.c;
                pcbVar7.dismiss();
                l21.u(pcbVar7.getContext(), "https://" + ep7.s1(pcbVar7.a).S2 + "/" + str6);
                break;
            case 7:
                pcb pcbVar8 = this.b;
                String str7 = this.c;
                l21.w(pcbVar8.getContext(), ep7.s1(pcbVar8.a).q4.Q1.f + str7, false);
                break;
            default:
                pcb pcbVar9 = this.b;
                String str8 = this.c;
                l21.w(pcbVar9.getContext(), ep7.s1(pcbVar9.a).q4.Q1.f + str8, false);
                break;
        }
    }
}
