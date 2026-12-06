// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class r06 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v06 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ r06(v06 v06Var, boolean z, byte b) {
        this.a = b;
        this.b = v06Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        v06 v06Var = this.b;
        switch (b) {
            case 0:
                v06.z0(v06Var.getContext(), v06Var.j1, v06Var.o1, z);
                break;
            default:
                v06.z0(v06Var.getContext(), v06Var.j1, v06Var.o1, z);
                break;
        }
    }
}
