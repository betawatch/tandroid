// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class mgb extends uf6 {
    public final /* synthetic */ ngb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mgb(ngb ngbVar, Context context, float f) {
        super(context, f);
        this.S = ngbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
