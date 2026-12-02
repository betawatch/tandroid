package org.telegram.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class c0 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    Path U;

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.save();
        this.U.rewind();
        RectF rectF = gl.P;
        rectF.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        this.U.addRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), Path.Direction.CW);
        canvas.clipPath(this.U);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
