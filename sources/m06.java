// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m06 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q06 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ m06(q06 q06Var, boolean z, byte b) {
        this.a = b;
        this.b = q06Var;
        this.c = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        q06 q06Var = this.b;
        switch (b) {
            case 0:
                q06.z0(q06Var.getContext(), q06Var.j1, q06Var.o1, z);
                break;
            default:
                q06.z0(q06Var.getContext(), q06Var.j1, q06Var.o1, z);
                break;
        }
    }
}
