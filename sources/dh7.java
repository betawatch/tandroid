// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class dh7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ dh7(mk7 mk7Var, int i, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                mk7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                mk7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
