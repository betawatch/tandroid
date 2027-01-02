// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui6 b;

    public /* synthetic */ qi6(ui6 ui6Var, byte b) {
        this.a = b;
        this.b = ui6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ui6 ui6Var = this.b;
        switch (b) {
            case 0:
                ui6Var.y0.finishFragment();
                break;
            case 1:
                ui6Var.y0.finishFragment();
                break;
            case 2:
                ui6Var.y0.finishFragment();
                break;
            default:
                ui6Var.y0.finishFragment();
                break;
        }
    }
}
