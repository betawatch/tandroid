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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class gq8 extends ub9 {
    public final Paint f3;
    private Path g3;
    public final /* synthetic */ jq8 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq8(jq8 jq8Var, Context context) {
        super(context, null);
        this.h3 = jq8Var;
        Paint paint = new Paint(1);
        this.f3 = paint;
        paint.setColor(etb.w0(null, etb.h5, false));
        this.g3 = new Path();
    }

    @Override // ub9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        this.g3.rewind();
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.g3.addRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), Path.Direction.CW);
        int w0 = etb.w0(null, etb.h5, false);
        Paint paint = this.f3;
        paint.setColor(w0);
        canvas.drawPath(this.g3, paint);
        canvas.save();
        canvas.clipPath(this.g3);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // ub9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.h3.n.r0 >= 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.h3.n.r0 >= 1.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        PremiumPreviewFragment premiumPreviewFragment = this.h3.n;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            ArrayList arrayList = premiumPreviewFragment.d;
            if (i5 >= arrayList.size()) {
                premiumPreviewFragment.P = i6;
                return;
            }
            premiumPreviewFragment.N.a((lq8) arrayList.get(i5), false);
            premiumPreviewFragment.N.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
            ((lq8) arrayList.get(i5)).h = i6;
            i6 += premiumPreviewFragment.N.getMeasuredHeight();
            i5++;
        }
    }
}
