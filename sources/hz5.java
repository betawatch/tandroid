// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ kpa c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hz5(kpa kpaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = kpaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        kpa kpaVar = this.c;
        switch (b) {
            case 0:
                yz5 yz5Var = (yz5) kpaVar;
                if (yz5Var.K1 == ((mz5) obj)) {
                    yz5Var.K1 = null;
                }
                yz5Var.q0(false);
                yz5Var.E0(i);
                break;
            default:
                az7 az7Var = (az7) kpaVar;
                az7Var.Y1 = null;
                if (((boolean[]) obj)[0]) {
                    az7Var.y0(false);
                }
                az7Var.Q0(i);
                break;
        }
    }
}
