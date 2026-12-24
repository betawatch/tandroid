// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class isb extends nj6 {
    public final /* synthetic */ ksb x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public isb(ksb ksbVar, Context context, float f) {
        super(context, f);
        this.x0 = ksbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
