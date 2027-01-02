// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class o91 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fa1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ o91(fa1 fa1Var, int i, byte b) {
        this.a = b;
        this.b = fa1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        fa1 fa1Var = this.b;
        switch (b) {
            case 0:
                fa1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                fa1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
