// default package

import android.app.Activity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qye extends yye {
    public final /* synthetic */ qo1 S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qye(Activity activity, String str, String str2, p5c p5cVar, int i, ylc ylcVar, qo1 qo1Var) {
        super(activity, str, str2, null, p5cVar, i, false, ylcVar);
        this.S1 = qo1Var;
    }

    @Override // yye, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        this.S1.run();
    }
}
