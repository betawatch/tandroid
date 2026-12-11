// default package

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fb3 extends View implements bwb {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(13.0f), TLObject.FLAG_30));
        setTop(this.c);
    }

    public void setTop(boolean z) {
        this.a.rewind();
        this.c = z;
        if (z) {
            float M = am.M(14.0f);
            RectF rectF = am.P;
            rectF.set(0.0f, am.M(4.0f), getMeasuredWidth(), am.M(4.0f) + (getMeasuredHeight() << 1));
            this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        float M2 = am.M(8.0f);
        RectF rectF2 = am.P;
        rectF2.set(0.0f, ((-getMeasuredHeight()) << 1) - am.M(4.0f), getMeasuredWidth(), getMeasuredHeight() - am.M(4.0f));
        this.a.addRoundRect(rectF2, M2, M2, Path.Direction.CW);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            this.b.setColor(jwb.x0(null, jwb.d6, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
