// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f19 extends bn9 {
    public final Paint j3;
    private Path k3;
    public final /* synthetic */ i19 l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f19(i19 i19Var, Context context) {
        super(context, null);
        this.l3 = i19Var;
        Paint paint = new Paint(1);
        this.j3 = paint;
        paint.setColor(j6c.v0(null, j6c.b5, false));
        this.k3 = new Path();
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        this.k3.rewind();
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.k3.addRoundRect(rectF, cm.M(16.0f), cm.M(16.0f), Path.Direction.CW);
        int v0 = j6c.v0(null, j6c.b5, false);
        Paint paint = this.j3;
        paint.setColor(v0);
        canvas.drawPath(this.k3, paint);
        canvas.save();
        canvas.clipPath(this.k3);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.l3.n.u0 >= 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.l3.n.u0 >= 1.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        PremiumPreviewFragment premiumPreviewFragment = this.l3.n;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            ArrayList arrayList = premiumPreviewFragment.d;
            if (i5 >= arrayList.size()) {
                premiumPreviewFragment.S = i6;
                return;
            }
            premiumPreviewFragment.Q.a((k19) arrayList.get(i5), false);
            premiumPreviewFragment.Q.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
            ((k19) arrayList.get(i5)).h = i6;
            i6 += premiumPreviewFragment.Q.getMeasuredHeight();
            i5++;
        }
    }
}
