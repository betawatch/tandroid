// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b91 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w91 b;
    public final /* synthetic */ int c;

    public /* synthetic */ b91(w91 w91Var, int i, byte b) {
        this.a = b;
        this.b = w91Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        w91 w91Var = this.b;
        switch (b) {
            case 0:
                w91Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                w91Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
