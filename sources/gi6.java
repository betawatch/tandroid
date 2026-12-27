// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gi6 extends zf9 {
    public final /* synthetic */ ji6 s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi6(ji6 ji6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = ji6Var;
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}
