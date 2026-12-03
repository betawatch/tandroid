// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class k18 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c28 b;

    public /* synthetic */ k18(c28 c28Var, byte b) {
        this.a = b;
        this.b = c28Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.A0(false);
                break;
            default:
                c28Var.A0(false);
                break;
        }
    }
}
