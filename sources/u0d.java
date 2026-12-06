// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class u0d extends View {
    public final /* synthetic */ a1d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0d(a1d a1dVar, Context context) {
        super(context);
        this.a = a1dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
