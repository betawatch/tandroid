// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class lgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h01[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ lgb(Context context, h01[] h01VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = h01VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h01 h01Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        h01[] h01VarArr = this.b;
        switch (b) {
            case 0:
                g9b g9bVar = new g9b(context);
                if (!cn.S1() && !cn.w1(h01VarArr[0].i1) && (h01Var = h01VarArr[0]) != null && (eVar = h01Var.i1) != null) {
                    g9bVar.U(eVar);
                }
                g9bVar.show();
                break;
            case 1:
                h01VarArr[0].dismiss();
                k31.u(context, uo6.M0(2131751958, null));
                break;
            case 2:
                h01VarArr[0].dismiss();
                k31.w(context, uo6.M0(2131751953, null), false);
                break;
            default:
                h01VarArr[0].dismiss();
                k31.u(context, uo6.M0(2131751950, null));
                break;
        }
    }

    public /* synthetic */ lgb(h01[] h01VarArr, Context context, byte b) {
        this.a = b;
        this.b = h01VarArr;
        this.c = context;
    }
}
