// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m76 extends z19 {
    public final /* synthetic */ p76 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m76(p76 p76Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.t1 = p76Var;
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        this.t1.F = null;
    }
}
