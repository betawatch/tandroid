// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pdc extends xdc {
    public final /* synthetic */ cub P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pdc(Context context, String str, String str2, CharSequence charSequence, cub cubVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = cubVar;
    }

    @Override // xdc, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        cub cubVar = this.P1;
        if (cubVar != null) {
            cubVar.run();
        }
    }
}
