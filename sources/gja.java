// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gja extends e29 {
    public final /* synthetic */ hja Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gja(hja hjaVar, Context context) {
        super(2, null, context);
        this.Q = hjaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        hja hjaVar = this.Q;
        if (hjaVar.getParent() instanceof View) {
            ((View) hjaVar.getParent()).invalidate();
        }
    }
}
