// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class he5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ jg5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = jg5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        jh5 jh5Var;
        jg5 jg5Var = this.d;
        fe5 fe5Var = jg5Var.h1;
        if (jg5Var.S3 != 1.0f) {
            if (jg5Var.I4 != null && jg5Var.M4) {
                canvas.save();
                float measuredHeight = (jg5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / jg5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - jg5Var.S3) * measuredHeight;
                float M = bm.M(13.0f);
                float f2 = jg5Var.S3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                jg5Var.I4.getAvatarWavesDrawable().a(canvas, jg5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, jg5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                jg5Var.I4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                jg5Var.I4.getAvatarImageView().t(i, i, i2, i2);
                jg5Var.I4.getAvatarImageView().getImageReceiver().g(canvas);
                jg5Var.I4.getAvatarImageView().setRoundRadius(jg5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (jg5Var.L4 != null && jg5Var.K4 == null && jg5Var.A4) {
                canvas.save();
                float measuredHeight2 = (jg5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / jg5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - jg5Var.S3) * measuredHeight2;
                float M2 = bm.M(13.0f);
                float f4 = jg5Var.S3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                jg5Var.L4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                jg5Var.L4.getAvatarImageView().t(i3, i3, i4, i4);
                jg5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                jg5Var.L4.getAvatarImageView().setRoundRadius(jg5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        fe5Var.setAlpha(jg5Var.S3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (fe5Var.j1) {
            for (int i5 = 0; i5 < fe5Var.getChildCount(); i5++) {
                view = fe5Var.getChildAt(i5);
                if (view instanceof w39) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (jh5Var = jg5Var.K4) != null && jh5Var.w && !jg5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            fe5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-fe5Var.getMeasuredWidth())) {
                i6 += fe5Var.getMeasuredWidth() << 1;
            } else if (i6 > fe5Var.getMeasuredWidth()) {
                i6 -= fe5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            jg5Var.K4.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.d.b.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
    }
}
