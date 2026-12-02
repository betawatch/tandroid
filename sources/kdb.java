// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
