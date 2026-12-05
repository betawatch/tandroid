// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cjc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ijc b;

    public /* synthetic */ cjc(ijc ijcVar, byte b) {
        this.a = b;
        this.b = ijcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ijc ijcVar = this.b;
        switch (b) {
            case 0:
                ijcVar.X0(true);
                break;
            case 1:
                ijcVar.U1.setVisibility(8);
                break;
            case 2:
                ijcVar.T0();
                ijcVar.b1(true, false);
                break;
            case 3:
                zm7 zm7Var = ijcVar.Q1;
                zm7Var.b.s(ag6.M0(2131745508, null), true);
                break;
            case 4:
                zm7 zm7Var2 = ijcVar.Q1;
                zm7Var2.b.s(ag6.M0(2131749431, null), true);
                break;
            case 5:
                ijcVar.T0();
                ijcVar.b1(true, false);
                break;
            case 6:
                ijcVar.U1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = ijcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(sw6.d0(ijcVar.a).j1);
                    ijcVar.a1(true, true);
                    break;
                }
                break;
            case 8:
                ijcVar.T0();
                ijcVar.b1(true, false);
                break;
            case 9:
                ijcVar.a1(true, true);
                break;
            case 10:
                ijcVar.dismiss();
                break;
            default:
                ijcVar.T0();
                ijcVar.b1(true, false);
                break;
        }
    }
}
