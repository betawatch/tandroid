// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ e6b(Context context, vy0[] vy0VarArr) {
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
                gza gzaVar = new gza(context);
                if (!bm.R1() && !bm.v1(vy0VarArr[0].f1) && (vy0Var = vy0VarArr[0]) != null && (eVar = vy0Var.f1) != null) {
                    gzaVar.U(eVar);
                }
                gzaVar.show();
                break;
            case 1:
                vy0VarArr[0].dismiss();
                v11.u(context, kh6.M0(2131751993, null));
                break;
            case 2:
                vy0VarArr[0].dismiss();
                v11.w(context, kh6.M0(2131751988, null), false);
                break;
            default:
                vy0VarArr[0].dismiss();
                v11.u(context, kh6.M0(2131751985, null));
                break;
        }
    }

    public /* synthetic */ e6b(vy0[] vy0VarArr, Context context, byte b) {
        this.a = b;
        this.b = vy0VarArr;
        this.c = context;
    }
}
