// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gc6 extends s89 {
    public final /* synthetic */ jc6 s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc6(jc6 jc6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = jc6Var;
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}
