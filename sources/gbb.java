// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gbb extends f86 {
    public final /* synthetic */ ibb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gbb(ibb ibbVar, Context context, float f) {
        super(context, f);
        this.u0 = ibbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
