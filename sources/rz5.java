// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz5 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ rz5(wz5 wz5Var, boolean z, byte b) {
        this.a = b;
        this.b = wz5Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                wz5.z0(wz5Var.getContext(), wz5Var.m1, wz5Var.r1, z);
                break;
            default:
                wz5.z0(wz5Var.getContext(), wz5Var.m1, wz5Var.r1, z);
                break;
        }
    }
}
