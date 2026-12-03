// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d06 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h06 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ d06(h06 h06Var, boolean z, byte b) {
        this.a = b;
        this.b = h06Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        h06 h06Var = this.b;
        switch (b) {
            case 0:
                h06.z0(h06Var.getContext(), h06Var.j1, h06Var.o1, z);
                break;
            default:
                h06.z0(h06Var.getContext(), h06Var.j1, h06Var.o1, z);
                break;
        }
    }
}
