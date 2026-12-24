// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class r6d extends View {
    public final /* synthetic */ x6d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6d(x6d x6dVar, Context context) {
        super(context);
        this.a = x6dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
