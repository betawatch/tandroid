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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ls8 extends ce9 {
    public final Paint g3;
    private Path h3;
    public final /* synthetic */ os8 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls8(os8 os8Var, Context context) {
        super(context, null);
        this.i3 = os8Var;
        Paint paint = new Paint(1);
        this.g3 = paint;
        paint.setColor(svb.x0(null, svb.h5, false));
        this.h3 = new Path();
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        this.h3.rewind();
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.h3.addRoundRect(rectF, ul.M(16.0f), ul.M(16.0f), Path.Direction.CW);
        int x0 = svb.x0(null, svb.h5, false);
        Paint paint = this.g3;
        paint.setColor(x0);
        canvas.drawPath(this.h3, paint);
        canvas.save();
        canvas.clipPath(this.h3);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.i3.n.r0 >= 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.i3.n.r0 >= 1.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        PremiumPreviewFragment premiumPreviewFragment = this.i3.n;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            ArrayList arrayList = premiumPreviewFragment.d;
            if (i5 >= arrayList.size()) {
                premiumPreviewFragment.P = i6;
                return;
            }
            premiumPreviewFragment.N.a((qs8) arrayList.get(i5), false);
            premiumPreviewFragment.N.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
            ((qs8) arrayList.get(i5)).h = i6;
            i6 += premiumPreviewFragment.N.getMeasuredHeight();
            i5++;
        }
    }
}
