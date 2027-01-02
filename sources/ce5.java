// default package

import android.app.Activity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ce5 extends u56 {
    public final /* synthetic */ de5 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce5(de5 de5Var, de5 de5Var2, Activity activity, int i, int i2, ave aveVar) {
        super(i, i2, aveVar, activity, de5Var2);
        this.R2 = de5Var;
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        this.R2.F0 = false;
    }

    @Override // ny0
    public final void j0() {
        this.R2.F0 = false;
    }
}
