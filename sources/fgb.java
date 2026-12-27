// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d01[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ fgb(Context context, d01[] d01VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = d01VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d01 d01Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        d01[] d01VarArr = this.b;
        switch (b) {
            case 0:
                z8b z8bVar = new z8b(context);
                if (!an.S1() && !an.w1(d01VarArr[0].i1) && (d01Var = d01VarArr[0]) != null && (eVar = d01Var.i1) != null) {
                    z8bVar.U(eVar);
                }
                z8bVar.show();
                break;
            case 1:
                d01VarArr[0].dismiss();
                f31.u(context, oo6.M0(2131751958, null));
                break;
            case 2:
                d01VarArr[0].dismiss();
                f31.w(context, oo6.M0(2131751953, null), false);
                break;
            default:
                d01VarArr[0].dismiss();
                f31.u(context, oo6.M0(2131751950, null));
                break;
        }
    }

    public /* synthetic */ fgb(d01[] d01VarArr, Context context, byte b) {
        this.a = b;
        this.b = d01VarArr;
        this.c = context;
    }
}
