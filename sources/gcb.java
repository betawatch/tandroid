// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gcb extends n86 {
    public final /* synthetic */ icb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gcb(icb icbVar, Context context, float f) {
        super(context, f);
        this.u0 = icbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
