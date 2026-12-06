// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class pw3 extends Dialog {
    public final /* synthetic */ uv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw3(uv0 uv0Var, Context context) {
        super(context);
        this.a = uv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        qw3 qw3Var = (qw3) this.a.b;
        qw3Var.a.m(false);
        qw3Var.a.f();
    }
}
