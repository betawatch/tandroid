// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
