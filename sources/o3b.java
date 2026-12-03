// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ o3b(Context context, ly0[] ly0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = ly0VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ly0 ly0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        ly0[] ly0VarArr = this.b;
        switch (b) {
            case 0:
                owa owaVar = new owa(context);
                if (!pl.Q1() && !pl.u1(ly0VarArr[0].f1) && (ly0Var = ly0VarArr[0]) != null && (eVar = ly0Var.f1) != null) {
                    owaVar.U(eVar);
                }
                owaVar.show();
                break;
            case 1:
                ly0VarArr[0].dismiss();
                l11.u(context, qf6.M0(2131751992, null));
                break;
            case 2:
                ly0VarArr[0].dismiss();
                l11.w(context, qf6.M0(2131751987, null), false);
                break;
            default:
                ly0VarArr[0].dismiss();
                l11.u(context, qf6.M0(2131751984, null));
                break;
        }
    }

    public /* synthetic */ o3b(ly0[] ly0VarArr, Context context, byte b) {
        this.a = b;
        this.b = ly0VarArr;
        this.c = context;
    }
}
