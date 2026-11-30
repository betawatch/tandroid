// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ j0b(Context context, nx0[] nx0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = nx0VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nx0 nx0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        nx0[] nx0VarArr = this.b;
        switch (b) {
            case 0:
                ita itaVar = new ita(context);
                if (!gl.P1() && !gl.t1(nx0VarArr[0].i1) && (nx0Var = nx0VarArr[0]) != null && (eVar = nx0Var.i1) != null) {
                    itaVar.X(eVar);
                }
                itaVar.show();
                break;
            case 1:
                nx0VarArr[0].dismiss();
                n01.u(context, sc6.M0(2131751992, null));
                break;
            case 2:
                nx0VarArr[0].dismiss();
                n01.w(context, sc6.M0(2131751987, null), false);
                break;
            default:
                nx0VarArr[0].dismiss();
                n01.u(context, sc6.M0(2131751984, null));
                break;
        }
    }

    public /* synthetic */ j0b(nx0[] nx0VarArr, Context context, byte b) {
        this.a = b;
        this.b = nx0VarArr;
        this.c = context;
    }
}
