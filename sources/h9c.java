// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
