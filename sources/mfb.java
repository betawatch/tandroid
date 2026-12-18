// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ mfb(Context context, jz0[] jz0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = jz0VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jz0 jz0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        jz0[] jz0VarArr = this.b;
        switch (b) {
            case 0:
                j8b j8bVar = new j8b(context);
                if (!cm.R1() && !cm.v1(jz0VarArr[0].i1) && (jz0Var = jz0VarArr[0]) != null && (eVar = jz0Var.i1) != null) {
                    j8bVar.T(eVar);
                }
                j8bVar.show();
                break;
            case 1:
                jz0VarArr[0].dismiss();
                l21.u(context, on6.M0(2131751994, null));
                break;
            case 2:
                jz0VarArr[0].dismiss();
                l21.w(context, on6.M0(2131751989, null), false);
                break;
            default:
                jz0VarArr[0].dismiss();
                l21.u(context, on6.M0(2131751986, null));
                break;
        }
    }

    public /* synthetic */ mfb(jz0[] jz0VarArr, Context context, byte b) {
        this.a = b;
        this.b = jz0VarArr;
        this.c = context;
    }
}
