// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class kdb extends l96 {
    public final /* synthetic */ mdb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kdb(mdb mdbVar, Context context, float f) {
        super(context, f);
        this.u0 = mdbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
