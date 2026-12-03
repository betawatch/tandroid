// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n91 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ia1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ n91(ia1 ia1Var, int i, byte b) {
        this.a = b;
        this.b = ia1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        ia1 ia1Var = this.b;
        switch (b) {
            case 0:
                ia1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                ia1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
