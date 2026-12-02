// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class i86 extends d39 {
    public final /* synthetic */ l86 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i86(l86 l86Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = l86Var;
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
