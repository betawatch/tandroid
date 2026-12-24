// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ j6b c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hb6(j6b j6bVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = j6bVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        j6b j6bVar = this.c;
        switch (b) {
            case 0:
                zb6 zb6Var = (zb6) j6bVar;
                if (zb6Var.F1 == ((nb6) obj)) {
                    zb6Var.F1 = null;
                }
                zb6Var.k0(false);
                zb6Var.y0(i);
                break;
            default:
                xd8 xd8Var = (xd8) j6bVar;
                xd8Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    xd8Var.s0(false);
                }
                xd8Var.L0(i);
                break;
        }
    }
}
