// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ q0b(Context context, my0[] my0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = my0VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        my0 my0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        my0[] my0VarArr = this.b;
        switch (b) {
            case 0:
                rta rtaVar = new rta(context);
                if (!hm.O1() && !hm.s1(my0VarArr[0].i1) && (my0Var = my0VarArr[0]) != null && (eVar = my0Var.i1) != null) {
                    rtaVar.Y(eVar);
                }
                rtaVar.show();
                break;
            case 1:
                my0VarArr[0].dismiss();
                m11.u(context, nd6.M0(2131751968, null));
                break;
            case 2:
                my0VarArr[0].dismiss();
                m11.w(context, nd6.M0(2131751963, null), false);
                break;
            default:
                my0VarArr[0].dismiss();
                m11.u(context, nd6.M0(2131751960, null));
                break;
        }
    }

    public /* synthetic */ q0b(my0[] my0VarArr, Context context, byte b) {
        this.a = b;
        this.b = my0VarArr;
        this.c = context;
    }
}
