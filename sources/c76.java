// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
