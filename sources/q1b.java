// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ q1b(Context context, nx0[] nx0VarArr) {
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
                qua quaVar = new qua(context);
                if (!hl.P1() && !hl.t1(nx0VarArr[0].i1) && (nx0Var = nx0VarArr[0]) != null && (eVar = nx0Var.i1) != null) {
                    quaVar.Y(eVar);
                }
                quaVar.show();
                break;
            case 1:
                nx0VarArr[0].dismiss();
                n01.u(context, xd6.M0(2131751992, null));
                break;
            case 2:
                nx0VarArr[0].dismiss();
                n01.w(context, xd6.M0(2131751987, null), false);
                break;
            default:
                nx0VarArr[0].dismiss();
                n01.u(context, xd6.M0(2131751984, null));
                break;
        }
    }

    public /* synthetic */ q1b(nx0[] nx0VarArr, Context context, byte b) {
        this.a = b;
        this.b = nx0VarArr;
        this.c = context;
    }
}
