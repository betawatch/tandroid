// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c06 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ spa c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c06(spa spaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = spaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        spa spaVar = this.c;
        switch (b) {
            case 0:
                t06 t06Var = (t06) spaVar;
                if (t06Var.Q1 == ((h06) obj)) {
                    t06Var.Q1 = null;
                }
                t06Var.q0(false);
                t06Var.E0(i);
                break;
            default:
                mz7 mz7Var = (mz7) spaVar;
                mz7Var.e2 = null;
                if (((boolean[]) obj)[0]) {
                    mz7Var.y0(false);
                }
                mz7Var.Q0(i);
                break;
        }
    }
}
