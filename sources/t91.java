// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class t91 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oa1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ t91(oa1 oa1Var, int i, byte b) {
        this.a = b;
        this.b = oa1Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        oa1 oa1Var = this.b;
        switch (b) {
            case 0:
                oa1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                oa1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
