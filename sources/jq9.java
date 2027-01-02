// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq9 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq9 b;

    public /* synthetic */ jq9(vq9 vq9Var, byte b) {
        this.a = b;
        this.b = vq9Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        vq9 vq9Var = this.b;
        switch (b) {
            case 0:
                vq9Var.dismiss();
                break;
            default:
                vq9Var.N0 = null;
                break;
        }
    }
}
