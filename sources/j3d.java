// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class j3d extends View {
    public final /* synthetic */ p3d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3d(p3d p3dVar, Context context) {
        super(context);
        this.a = p3dVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
