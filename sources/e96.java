// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class e96 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i96 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ e96(i96 i96Var, boolean z, byte b) {
        this.a = b;
        this.b = i96Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                i96.A0(i96Var.getContext(), i96Var.m1, i96Var.r1, z);
                break;
            default:
                i96.A0(i96Var.getContext(), i96Var.m1, i96Var.r1, z);
                break;
        }
    }
}
