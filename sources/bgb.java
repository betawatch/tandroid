// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class bgb extends xk5 {
    public final /* synthetic */ jgb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgb(jgb jgbVar, Context context) {
        super(context);
        this.a = jgbVar;
    }

    @Override // xk5, android.view.View
    public final void invalidate() {
        super.invalidate();
        c30 c30Var = this.a.G0;
        if (c30Var != null) {
            c30Var.m();
        }
    }
}
