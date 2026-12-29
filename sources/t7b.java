// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class t7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ t7b(Context context, dz0[] dz0VarArr) {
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
                r0b r0bVar = new r0b(context);
                if (!nm.S1() && !nm.w1(dz0VarArr[0].i1) && (dz0Var = dz0VarArr[0]) != null && (eVar = dz0Var.i1) != null) {
                    r0bVar.U(eVar);
                }
                r0bVar.show();
                break;
            case 1:
                dz0VarArr[0].dismiss();
                f21.u(context, fj6.M0(2131751958, null));
                break;
            case 2:
                dz0VarArr[0].dismiss();
                f21.w(context, fj6.M0(2131751953, null), false);
                break;
            default:
                dz0VarArr[0].dismiss();
                f21.u(context, fj6.M0(2131751950, null));
                break;
        }
    }

    public /* synthetic */ t7b(dz0[] dz0VarArr, Context context, byte b) {
        this.a = b;
        this.b = dz0VarArr;
        this.c = context;
    }
}
