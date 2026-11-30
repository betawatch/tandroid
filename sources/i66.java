// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i66 extends r09 {
    public final /* synthetic */ l66 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i66(l66 l66Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.t1 = l66Var;
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        this.t1.F = null;
    }
}
