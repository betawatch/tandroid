// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i16 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ wra c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i16(wra wraVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = wraVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        wra wraVar = this.c;
        switch (b) {
            case 0:
                z16 z16Var = (z16) wraVar;
                if (z16Var.Q1 == ((n16) obj)) {
                    z16Var.Q1 = null;
                }
                z16Var.r0(false);
                z16Var.F0(i);
                break;
            default:
                l18 l18Var = (l18) wraVar;
                l18Var.e2 = null;
                if (((boolean[]) obj)[0]) {
                    l18Var.y0(false);
                }
                l18Var.Q0(i);
                break;
        }
    }
}
