// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p66 extends a09 {
    public final /* synthetic */ s66 s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p66(s66 s66Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = s66Var;
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}
