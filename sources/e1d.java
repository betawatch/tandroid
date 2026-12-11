// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class e1d extends View {
    public final /* synthetic */ k1d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1d(k1d k1dVar, Context context) {
        super(context);
        this.a = k1dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
