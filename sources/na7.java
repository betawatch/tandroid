// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class na7 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ na7(rd7 rd7Var, int i, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.c;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                rd7Var.getConnectionsManager().cancelRequest(i, true);
                break;
            default:
                rd7Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
