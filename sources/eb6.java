// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class eb6 extends cv8 {
    public final /* synthetic */ qb6 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb6(qb6 qb6Var, Context context, k0c k0cVar) {
        super(k0cVar, context, true);
        this.U = qb6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.U.W1) {
            return;
        }
        super.invalidate();
    }
}
