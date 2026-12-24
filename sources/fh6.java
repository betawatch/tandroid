// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fh6 extends q19 {
    public final /* synthetic */ rh6 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh6(rh6 rh6Var, Context context, h8c h8cVar) {
        super(h8cVar, context, true);
        this.a0 = rh6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
