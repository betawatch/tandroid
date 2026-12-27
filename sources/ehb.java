// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ehb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d01[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ ehb(Context context, d01[] d01VarArr) {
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
                y9b y9bVar = new y9b(context);
                if (!an.S1() && !an.w1(d01VarArr[0].i1) && (d01Var = d01VarArr[0]) != null && (eVar = d01Var.i1) != null) {
                    y9bVar.U(eVar);
                }
                y9bVar.show();
                break;
            case 1:
                d01VarArr[0].dismiss();
                g31.u(context, qo6.M0(2131751958, null));
                break;
            case 2:
                d01VarArr[0].dismiss();
                g31.w(context, qo6.M0(2131751953, null), false);
                break;
            default:
                d01VarArr[0].dismiss();
                g31.u(context, qo6.M0(2131751950, null));
                break;
        }
    }

    public /* synthetic */ ehb(d01[] d01VarArr, Context context, byte b) {
        this.a = b;
        this.b = d01VarArr;
        this.c = context;
    }
}
