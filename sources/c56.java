// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c56 extends rm8 {
    public final /* synthetic */ o56 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c56(o56 o56Var, Context context, kqb kqbVar) {
        super(kqbVar, context, true);
        this.S = o56Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.a2) {
            return;
        }
        super.invalidate();
    }
}
