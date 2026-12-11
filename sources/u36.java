// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u36 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ cva c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u36(cva cvaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = cvaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        cva cvaVar = this.c;
        switch (b) {
            case 0:
                l46 l46Var = (l46) cvaVar;
                if (l46Var.A1 == ((z36) obj)) {
                    l46Var.A1 = null;
                }
                l46Var.k0(false);
                l46Var.y0(i);
                break;
            default:
                m48 m48Var = (m48) cvaVar;
                m48Var.O1 = null;
                if (((boolean[]) obj)[0]) {
                    m48Var.s0(false);
                }
                m48Var.L0(i);
                break;
        }
    }
}
