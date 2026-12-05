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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oy8 extends View {
    public static final /* synthetic */ int r = 0;
    public final RectF a;
    public final TextPaint b;
    public final Paint c;
    public final ValueAnimator d;
    public final float[] e;
    public final a18 f;
    public boolean h;
    public final /* synthetic */ ProfileActivity n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.n = profileActivity;
        this.a = new RectF();
        this.e = new float[]{0.0f, 1.0f};
        a18 adapter = profileActivity.o0.getAdapter();
        this.f = adapter;
        setVisibility(8);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setColor(-1);
        textPaint.setTypeface(Typeface.SANS_SERIF);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(pl.O(15.0f));
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(637534208);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.setInterpolator(j63.j);
        ofFloat.addUpdateListener(new pd6(this, (byte) 26));
        ofFloat.addListener(new ki4((byte) 25, this, profileActivity.n1));
        profileActivity.o0.b(new uj2(this, (byte) 1));
        adapter.a.registerObserver(new t63(this, (byte) 2));
    }

    public final void a(boolean z) {
        a aVar;
        int i;
        a aVar2;
        ProfileActivity profileActivity = this.n;
        if (z) {
            ny8 ny8Var = profileActivity.N;
            ny8Var.K = ny8Var.M;
            ny8Var.L = ny8Var.N;
            ny8Var.O = 0.0f;
            ny8Var.P = 1;
        }
        profileActivity.N.invalidate();
        float measureText = this.b.measureText(((String) this.f.d(profileActivity.o0.getCurrentItem())).toString());
        float measuredWidth = getMeasuredWidth() - pl.M(54.0f);
        RectF rectF = this.a;
        rectF.right = measuredWidth;
        rectF.left = measuredWidth - (pl.O(16.0f) + measureText);
        aVar = ((e) profileActivity).actionBar;
        if (aVar != null) {
            aVar2 = ((e) profileActivity).actionBar;
            if (aVar2.getOccupyStatusBar()) {
                i = pl.m;
                float M = pl.M(15.0f) + i;
                rectF.top = M;
                rectF.bottom = M + pl.M(26.0f);
                setPivotX(rectF.centerX());
                setPivotY(rectF.centerY());
                invalidate();
            }
        }
        i = 0;
        float M2 = pl.M(15.0f) + i;
        rectF.top = M2;
        rectF.bottom = M2 + pl.M(26.0f);
        setPivotX(rectF.centerX());
        setPivotY(rectF.centerY());
        invalidate();
    }

    public final void b(float f) {
        ProfileActivity profileActivity = this.n;
        boolean z = profileActivity.q2 && profileActivity.o0.getRealCount() > 20;
        if (z != this.h) {
            this.h = z;
            ValueAnimator valueAnimator = this.d;
            valueAnimator.cancel();
            float animatedFraction = valueAnimator.getAnimatedFraction();
            float[] fArr = this.e;
            float U1 = pl.U1(animatedFraction, fArr);
            if (f <= 0.0f) {
                valueAnimator.setDuration(0L);
            } else if (z) {
                valueAnimator.setDuration((long) (((1.0f - U1) * 250.0f) / f));
            } else {
                valueAnimator.setDuration((long) ((250.0f * U1) / f));
            }
            fArr[0] = U1;
            fArr[1] = z ? 1.0f : 0.0f;
            valueAnimator.start();
        }
    }

    public final void c() {
        zw8 zw8Var;
        ProfileActivity profileActivity = this.n;
        if (profileActivity.T0 == null || (zw8Var = profileActivity.o0) == null || !profileActivity.q2) {
            return;
        }
        int realPosition = zw8Var.getRealPosition();
        usa usaVar = profileActivity.T0;
        if (realPosition == 0) {
            usaVar.u(33);
            profileActivity.T0.S(36);
        } else {
            usaVar.S(33);
            profileActivity.T0.u(36);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float O = pl.O(12.0f);
        Paint paint = this.c;
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, O, O, paint);
        canvas.drawText(((String) this.f.d(this.n.o0.getCurrentItem())).toString(), rectF.centerX(), pl.O(18.5f) + rectF.top, this.b);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        a(false);
    }
}
