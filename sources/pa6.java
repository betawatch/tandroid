// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pa6 extends it8 {
    public final /* synthetic */ bb6 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa6(bb6 bb6Var, Context context, yxb yxbVar) {
        super(yxbVar, context, true);
        this.S = bb6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
