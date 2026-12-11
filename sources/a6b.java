// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ a6b(Context context, vy0[] vy0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = vy0VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vy0 vy0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        vy0[] vy0VarArr = this.b;
        switch (b) {
            case 0:
                aza azaVar = new aza(context);
                if (!am.R1() && !am.v1(vy0VarArr[0].f1) && (vy0Var = vy0VarArr[0]) != null && (eVar = vy0Var.f1) != null) {
                    azaVar.U(eVar);
                }
                azaVar.show();
                break;
            case 1:
                vy0VarArr[0].dismiss();
                v11.u(context, jh6.M0(2131751994, null));
                break;
            case 2:
                vy0VarArr[0].dismiss();
                v11.w(context, jh6.M0(2131751989, null), false);
                break;
            default:
                vy0VarArr[0].dismiss();
                v11.u(context, jh6.M0(2131751986, null));
                break;
        }
    }

    public /* synthetic */ a6b(vy0[] vy0VarArr, Context context, byte b) {
        this.a = b;
        this.b = vy0VarArr;
        this.c = context;
    }
}
