// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class h9c extends p9c {
    public final /* synthetic */ jcb P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9c(Context context, String str, String str2, CharSequence charSequence, jcb jcbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = jcbVar;
    }

    @Override // p9c, ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        jcb jcbVar = this.P1;
        if (jcbVar != null) {
            jcbVar.run();
        }
    }
}
