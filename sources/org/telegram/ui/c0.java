package org.telegram.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c0 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    Path a0;

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        this.a0.rewind();
        RectF rectF = cm.P;
        rectF.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        this.a0.addRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), Path.Direction.CW);
        canvas.clipPath(this.a0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
