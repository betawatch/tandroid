// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cra implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;

    public /* synthetic */ cra(bta btaVar, byte b) {
        this.a = b;
        this.b = btaVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bta btaVar = this.b;
        switch (b) {
            case 0:
                btaVar.e2.setLoading(false);
                break;
            default:
                btaVar.e2.setLoading(false);
                break;
        }
    }
}
