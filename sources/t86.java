// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t86 extends j39 {
    public final /* synthetic */ w86 s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t86(w86 w86Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.s1 = w86Var;
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        super.dismiss();
        this.s1.I = null;
    }
}
