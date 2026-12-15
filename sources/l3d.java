// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class l3d extends View {
    public final /* synthetic */ r3d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3d(r3d r3dVar, Context context) {
        super(context);
        this.a = r3dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
