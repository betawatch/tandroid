// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jmc extends rmc {
    public final /* synthetic */ stb S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jmc(Context context, String str, String str2, CharSequence charSequence, stb stbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.S1 = stbVar;
    }

    @Override // rmc, jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        stb stbVar = this.S1;
        if (stbVar != null) {
            stbVar.run();
        }
    }
}
