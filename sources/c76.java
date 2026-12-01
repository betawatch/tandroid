// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class c76 extends fp8 {
    public final /* synthetic */ o76 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c76(o76 o76Var, Context context, atb atbVar) {
        super(atbVar, context, true);
        this.S = o76Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
