// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class su3 extends Dialog {
    public final /* synthetic */ qu0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su3(qu0 qu0Var, Context context) {
        super(context);
        this.a = qu0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        tu3 tu3Var = (tu3) this.a.b;
        tu3Var.a.k(false);
        tu3Var.a.e();
    }
}
