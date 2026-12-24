// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ry0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ m9b(Context context, ry0[] ry0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = ry0VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ry0 ry0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        ry0[] ry0VarArr = this.b;
        switch (b) {
            case 0:
                k2b k2bVar = new k2b(context);
                if (!bm.S1() && !bm.w1(ry0VarArr[0].f1) && (ry0Var = ry0VarArr[0]) != null && (eVar = ry0Var.f1) != null) {
                    k2bVar.U(eVar);
                }
                k2bVar.show();
                break;
            case 1:
                ry0VarArr[0].dismiss();
                s11.u(context, wi6.M0(2131751991, null));
                break;
            case 2:
                ry0VarArr[0].dismiss();
                s11.w(context, wi6.M0(2131751986, null), false);
                break;
            default:
                ry0VarArr[0].dismiss();
                s11.u(context, wi6.M0(2131751983, null));
                break;
        }
    }

    public /* synthetic */ m9b(ry0[] ry0VarArr, Context context, byte b) {
        this.a = b;
        this.b = ry0VarArr;
        this.c = context;
    }
}
