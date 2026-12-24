// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class dwb extends fv5 {
    public final /* synthetic */ lwb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dwb(lwb lwbVar, Context context) {
        super(context);
        this.a = lwbVar;
    }

    @Override // fv5, android.view.View
    public final void invalidate() {
        super.invalidate();
        u50 u50Var = this.a.J0;
        if (u50Var != null) {
            u50Var.m();
        }
    }
}
