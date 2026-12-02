// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class cyc extends View {
    public final /* synthetic */ iyc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cyc(iyc iycVar, Context context) {
        super(context);
        this.a = iycVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
