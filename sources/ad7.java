// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ad7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ad7(gg7 gg7Var, int i, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                gg7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                gg7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
