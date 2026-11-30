// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p81 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k91 b;
    public final /* synthetic */ int c;

    public /* synthetic */ p81(k91 k91Var, int i, byte b) {
        this.a = b;
        this.b = k91Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        k91 k91Var = this.b;
        switch (b) {
            case 0:
                k91Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                k91Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
