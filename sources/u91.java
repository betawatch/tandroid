// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class u91 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ la1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ u91(la1 la1Var, int i, byte b) {
        this.a = b;
        this.b = la1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        la1 la1Var = this.b;
        switch (b) {
            case 0:
                la1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                la1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
