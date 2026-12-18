// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class tdd extends View {
    public final /* synthetic */ zdd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tdd(zdd zddVar, Context context) {
        super(context);
        this.a = zddVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
