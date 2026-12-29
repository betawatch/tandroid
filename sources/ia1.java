// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia1 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ia1(ab1 ab1Var, int i, byte b) {
        this.a = b;
        this.b = ab1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ab1 ab1Var = this.b;
        switch (b) {
            case 0:
                ab1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ab1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
