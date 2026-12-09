// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class n1d extends View {
    public final /* synthetic */ t1d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1d(t1d t1dVar, Context context) {
        super(context);
        this.a = t1dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
