// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mi6 extends cg9 {
    public final /* synthetic */ pi6 s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi6(pi6 pi6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = pi6Var;
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}
