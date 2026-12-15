// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ s7b(Context context, vy0[] vy0VarArr) {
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
                q0b q0bVar = new q0b(context);
                if (!bm.R1() && !bm.v1(vy0VarArr[0].f1) && (vy0Var = vy0VarArr[0]) != null && (eVar = vy0Var.f1) != null) {
                    q0bVar.U(eVar);
                }
                q0bVar.show();
                break;
            case 1:
                vy0VarArr[0].dismiss();
                v11.u(context, ki6.M0(2131751994, null));
                break;
            case 2:
                vy0VarArr[0].dismiss();
                v11.w(context, ki6.M0(2131751989, null), false);
                break;
            default:
                vy0VarArr[0].dismiss();
                v11.u(context, ki6.M0(2131751986, null));
                break;
        }
    }

    public /* synthetic */ s7b(vy0[] vy0VarArr, Context context, byte b) {
        this.a = b;
        this.b = vy0VarArr;
        this.c = context;
    }
}
