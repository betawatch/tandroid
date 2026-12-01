// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz5 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ iz5(mz5 mz5Var, boolean z, byte b) {
        this.a = b;
        this.b = mz5Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        mz5 mz5Var = this.b;
        switch (b) {
            case 0:
                mz5.z0(mz5Var.getContext(), mz5Var.j1, mz5Var.o1, z);
                break;
            default:
                mz5.z0(mz5Var.getContext(), mz5Var.j1, mz5Var.o1, z);
                break;
        }
    }
}
