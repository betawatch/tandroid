// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class aqf extends View {
    public final /* synthetic */ hqf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aqf(hqf hqfVar, Context context) {
        super(context);
        this.a = hqfVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
