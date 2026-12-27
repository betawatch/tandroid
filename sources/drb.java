// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class drb extends fj6 {
    public final /* synthetic */ frb x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public drb(frb frbVar, Context context, float f) {
        super(context, f);
        this.x0 = frbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
