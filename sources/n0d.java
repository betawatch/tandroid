// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class n0d extends View {
    public final /* synthetic */ t0d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0d(t0d t0dVar, Context context) {
        super(context);
        this.a = t0dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
