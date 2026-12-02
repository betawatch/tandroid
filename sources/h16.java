// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h16 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xra c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h16(xra xraVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = xraVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        xra xraVar = this.c;
        switch (b) {
            case 0:
                y16 y16Var = (y16) xraVar;
                if (y16Var.Q1 == ((m16) obj)) {
                    y16Var.Q1 = null;
                }
                y16Var.q0(false);
                y16Var.E0(i);
                break;
            default:
                m18 m18Var = (m18) xraVar;
                m18Var.e2 = null;
                if (((boolean[]) obj)[0]) {
                    m18Var.y0(false);
                }
                m18Var.Q0(i);
                break;
        }
    }
}
