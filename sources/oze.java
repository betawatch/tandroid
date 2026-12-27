// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class oze extends View {
    public final /* synthetic */ uze a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oze(uze uzeVar, Context context) {
        super(context);
        this.a = uzeVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
