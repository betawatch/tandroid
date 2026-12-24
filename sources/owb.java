// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class owb extends vq6 {
    public final /* synthetic */ pwb V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owb(pwb pwbVar, Context context, float f) {
        super(context, f);
        this.V = pwbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.V.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
