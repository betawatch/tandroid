// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rpc extends View {
    public jqa a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        jqa jqaVar;
        if (this.b || (jqaVar = this.a) == null) {
            return;
        }
        jqaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
