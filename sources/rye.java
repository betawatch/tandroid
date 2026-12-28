// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rye extends yye {
    public final /* synthetic */ ghb S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rye(Context context, String str, String str2, CharSequence charSequence, ghb ghbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.S1 = ghbVar;
    }

    @Override // yye, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        ghb ghbVar = this.S1;
        if (ghbVar != null) {
            ghbVar.run();
        }
    }
}
