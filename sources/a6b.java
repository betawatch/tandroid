// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class a6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ a6b(Context context, dz0[] dz0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = dz0VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dz0 dz0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        dz0[] dz0VarArr = this.b;
        switch (b) {
            case 0:
                wya wyaVar = new wya(context);
                if (!nm.S1() && !nm.w1(dz0VarArr[0].i1) && (dz0Var = dz0VarArr[0]) != null && (eVar = dz0Var.i1) != null) {
                    wyaVar.U(eVar);
                }
                wyaVar.show();
                break;
            case 1:
                dz0VarArr[0].dismiss();
                e21.u(context, ki6.M0(2131751958, null));
                break;
            case 2:
                dz0VarArr[0].dismiss();
                e21.w(context, ki6.M0(2131751953, null), false);
                break;
            default:
                dz0VarArr[0].dismiss();
                e21.u(context, ki6.M0(2131751950, null));
                break;
        }
    }

    public /* synthetic */ a6b(dz0[] dz0VarArr, Context context, byte b) {
        this.a = b;
        this.b = dz0VarArr;
        this.c = context;
    }
}
