// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class d56 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ vwa c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d56(vwa vwaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = vwaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        vwa vwaVar = this.c;
        switch (b) {
            case 0:
                u56 u56Var = (u56) vwaVar;
                if (u56Var.F1 == ((j56) obj)) {
                    u56Var.F1 = null;
                }
                u56Var.k0(false);
                u56Var.y0(i);
                break;
            default:
                q78 q78Var = (q78) vwaVar;
                q78Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    q78Var.s0(false);
                }
                q78Var.L0(i);
                break;
        }
    }
}
