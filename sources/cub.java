// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class cub extends yt5 {
    public final /* synthetic */ kub a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cub(kub kubVar, Context context) {
        super(context);
        this.a = kubVar;
    }

    @Override // yt5, android.view.View
    public final void invalidate() {
        super.invalidate();
        u40 u40Var = this.a.J0;
        if (u40Var != null) {
            u40Var.m();
        }
    }
}
