// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rdc extends zdc {
    public final /* synthetic */ fub P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rdc(Context context, String str, String str2, CharSequence charSequence, fub fubVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = fubVar;
    }

    @Override // zdc, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        fub fubVar = this.P1;
        if (fubVar != null) {
            fubVar.run();
        }
    }
}
