// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class khb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i01[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ khb(Context context, i01[] i01VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = i01VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i01 i01Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        i01[] i01VarArr = this.b;
        switch (b) {
            case 0:
                fab fabVar = new fab(context);
                if (!cn.S1() && !cn.w1(i01VarArr[0].i1) && (i01Var = i01VarArr[0]) != null && (eVar = i01Var.i1) != null) {
                    fabVar.U(eVar);
                }
                fabVar.show();
                break;
            case 1:
                i01VarArr[0].dismiss();
                m31.u(context, xo6.M0(2131751958, null));
                break;
            case 2:
                i01VarArr[0].dismiss();
                m31.w(context, xo6.M0(2131751953, null), false);
                break;
            default:
                i01VarArr[0].dismiss();
                m31.u(context, xo6.M0(2131751950, null));
                break;
        }
    }

    public /* synthetic */ khb(i01[] i01VarArr, Context context, byte b) {
        this.a = b;
        this.b = i01VarArr;
        this.c = context;
    }
}
