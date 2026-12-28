// default package

import android.app.Activity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pye extends yye {
    public final /* synthetic */ Runnable S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pye(Activity activity, String str, String str2, CharSequence charSequence, p5c p5cVar, int i, boolean z, Runnable runnable) {
        super(activity, str, str2, charSequence, p5cVar, i, z, null);
        this.S1 = runnable;
    }

    @Override // yye, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        this.S1.run();
    }
}
