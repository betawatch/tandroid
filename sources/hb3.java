// default package

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hb3 extends View implements fwb {
    Path a;
    public Paint b;
    public boolean c;

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        requestLayout();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.a, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(13.0f), TLObject.FLAG_30));
        setTop(this.c);
    }

    public void setTop(boolean z) {
        this.a.rewind();
        this.c = z;
        if (z) {
            float M = bm.M(14.0f);
            RectF rectF = bm.P;
            rectF.set(0.0f, bm.M(4.0f), getMeasuredWidth(), bm.M(4.0f) + (getMeasuredHeight() << 1));
            this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        float M2 = bm.M(8.0f);
        RectF rectF2 = bm.P;
        rectF2.set(0.0f, ((-getMeasuredHeight()) << 1) - bm.M(4.0f), getMeasuredWidth(), getMeasuredHeight() - bm.M(4.0f));
        this.a.addRoundRect(rectF2, M2, M2, Path.Direction.CW);
    }

    @Override // fwb
    public final void updateColors() {
        try {
            this.b.setColor(nwb.x0(null, nwb.d6, false));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
