// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f89 extends View {
    public static final /* synthetic */ int r = 0;
    public final RectF a;
    public final TextPaint b;
    public final Paint c;
    public final ValueAnimator d;
    public final float[] e;
    public final ia8 f;
    public boolean h;
    public final /* synthetic */ ProfileActivity n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f89(ProfileActivity profileActivity, Context context) {
        super(context);
        this.n = profileActivity;
        this.a = new RectF();
        this.e = new float[]{0.0f, 1.0f};
        ia8 adapter = profileActivity.r0.getAdapter();
        this.f = adapter;
        setVisibility(8);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setColor(-1);
        textPaint.setTypeface(Typeface.SANS_SERIF);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(an.O(15.0f));
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(637534208);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.setInterpolator(c93.j);
        ofFloat.addUpdateListener(new e69(this, (byte) 2));
        ofFloat.addListener(new op4((byte) 24, this, profileActivity.q1));
        profileActivity.r0.b(new mm2(this, (byte) 1));
        adapter.a.registerObserver(new m93(this, (byte) 2));
    }

    public final void a(boolean z) {
        a aVar;
        int i;
        a aVar2;
        ProfileActivity profileActivity = this.n;
        if (z) {
            d89 d89Var = profileActivity.Q;
            d89Var.N = d89Var.P;
            d89Var.O = d89Var.Q;
            d89Var.R = 0.0f;
            d89Var.S = 1;
        }
        profileActivity.Q.invalidate();
        float measureText = this.b.measureText(((String) this.f.d(profileActivity.r0.getCurrentItem())).toString());
        float measuredWidth = getMeasuredWidth() - an.M(54.0f);
        RectF rectF = this.a;
        rectF.right = measuredWidth;
        rectF.left = measuredWidth - (an.O(16.0f) + measureText);
        aVar = ((e) profileActivity).actionBar;
        if (aVar != null) {
            aVar2 = ((e) profileActivity).actionBar;
            if (aVar2.getOccupyStatusBar()) {
                i = an.m;
                float M = an.M(15.0f) + i;
                rectF.top = M;
                rectF.bottom = M + an.M(26.0f);
                setPivotX(rectF.centerX());
                setPivotY(rectF.centerY());
                invalidate();
            }
        }
        i = 0;
        float M2 = an.M(15.0f) + i;
        rectF.top = M2;
        rectF.bottom = M2 + an.M(26.0f);
        setPivotX(rectF.centerX());
        setPivotY(rectF.centerY());
        invalidate();
    }

    public final void b(float f) {
        ProfileActivity profileActivity = this.n;
        boolean z = profileActivity.t2 && profileActivity.r0.getRealCount() > 20;
        if (z != this.h) {
            this.h = z;
            ValueAnimator valueAnimator = this.d;
            valueAnimator.cancel();
            float animatedFraction = valueAnimator.getAnimatedFraction();
            float[] fArr = this.e;
            float W1 = an.W1(animatedFraction, fArr);
            if (f <= 0.0f) {
                valueAnimator.setDuration(0L);
            } else if (z) {
                valueAnimator.setDuration((long) (((1.0f - W1) * 250.0f) / f));
            } else {
                valueAnimator.setDuration((long) ((250.0f * W1) / f));
            }
            fArr[0] = W1;
            fArr[1] = z ? 1.0f : 0.0f;
            valueAnimator.start();
        }
    }

    public final void c() {
        p69 p69Var;
        ProfileActivity profileActivity = this.n;
        if (profileActivity.W0 == null || (p69Var = profileActivity.r0) == null || !profileActivity.t2) {
            return;
        }
        int realPosition = p69Var.getRealPosition();
        v3b v3bVar = profileActivity.W0;
        if (realPosition == 0) {
            v3bVar.u(33);
            profileActivity.W0.S(36);
        } else {
            v3bVar.S(33);
            profileActivity.W0.u(36);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float O = an.O(12.0f);
        Paint paint = this.c;
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, O, O, paint);
        canvas.drawText(((String) this.f.d(this.n.r0.getCurrentItem())).toString(), rectF.centerX(), an.O(18.5f) + rectF.top, this.b);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        a(false);
    }
}
