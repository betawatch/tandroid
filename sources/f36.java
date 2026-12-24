// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f36 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j36 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ f36(j36 j36Var, boolean z, byte b) {
        this.a = b;
        this.b = j36Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        j36 j36Var = this.b;
        switch (b) {
            case 0:
                j36.A0(j36Var.getContext(), j36Var.j1, j36Var.o1, z);
                break;
            default:
                j36.A0(j36Var.getContext(), j36Var.j1, j36Var.o1, z);
                break;
        }
    }
}
