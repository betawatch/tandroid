// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ggd extends View {
    public final /* synthetic */ mgd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ggd(mgd mgdVar, Context context) {
        super(context);
        this.a = mgdVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
