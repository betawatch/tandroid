// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class d36 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h36 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ d36(h36 h36Var, boolean z, byte b) {
        this.a = b;
        this.b = h36Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        h36 h36Var = this.b;
        switch (b) {
            case 0:
                h36.A0(h36Var.getContext(), h36Var.m1, h36Var.r1, z);
                break;
            default:
                h36.A0(h36Var.getContext(), h36Var.m1, h36Var.r1, z);
                break;
        }
    }
}
