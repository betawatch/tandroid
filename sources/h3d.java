// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class h3d extends View {
    public final /* synthetic */ n3d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3d(n3d n3dVar, Context context) {
        super(context);
        this.a = n3dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
