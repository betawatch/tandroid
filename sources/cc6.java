// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cc6 extends z69 {
    public final /* synthetic */ fc6 s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc6(fc6 fc6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = fc6Var;
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}
