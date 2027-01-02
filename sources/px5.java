// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class px5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux5 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ px5(ux5 ux5Var, boolean z, byte b) {
        this.a = b;
        this.b = ux5Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        ux5 ux5Var = this.b;
        switch (b) {
            case 0:
                ux5.A0(ux5Var.getContext(), ux5Var.m1, ux5Var.r1, z);
                break;
            default:
                ux5.A0(ux5Var.getContext(), ux5Var.m1, ux5Var.r1, z);
                break;
        }
    }
}
