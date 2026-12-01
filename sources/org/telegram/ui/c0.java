package org.telegram.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
