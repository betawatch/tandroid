// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class fw3 extends Dialog {
    public final /* synthetic */ wv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw3(wv0 wv0Var, Context context) {
        super(context);
        this.a = wv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        gw3 gw3Var = (gw3) this.a.b;
        gw3Var.a.m(false);
        gw3Var.a.f();
    }
}
