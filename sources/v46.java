// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v46 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ qwa c;
    public final /* synthetic */ Object d;

    public /* synthetic */ v46(qwa qwaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = qwaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        qwa qwaVar = this.c;
        switch (b) {
            case 0:
                m56 m56Var = (m56) qwaVar;
                if (m56Var.B1 == ((a56) obj)) {
                    m56Var.B1 = null;
                }
                m56Var.k0(false);
                m56Var.y0(i);
                break;
            default:
                u58 u58Var = (u58) qwaVar;
                u58Var.P1 = null;
                if (((boolean[]) obj)[0]) {
                    u58Var.s0(false);
                }
                u58Var.L0(i);
                break;
        }
    }
}
