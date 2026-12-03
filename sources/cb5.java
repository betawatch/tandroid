// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cb5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ dd5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = dd5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        ee5 ee5Var;
        dd5 dd5Var = this.d;
        ab5 ab5Var = dd5Var.h1;
        if (dd5Var.S3 != 1.0f) {
            if (dd5Var.I4 != null && dd5Var.M4) {
                canvas.save();
                float measuredHeight = (dd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / dd5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - dd5Var.S3) * measuredHeight;
                float M = ol.M(13.0f);
                float f2 = dd5Var.S3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                dd5Var.I4.getAvatarWavesDrawable().a(canvas, dd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, dd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                dd5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                dd5Var.I4.getAvatarImageView().t(i, i, i2, i2);
                dd5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                dd5Var.I4.getAvatarImageView().setRoundRadius(dd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (dd5Var.L4 != null && dd5Var.K4 == null && dd5Var.A4) {
                canvas.save();
                float measuredHeight2 = (dd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / dd5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - dd5Var.S3) * measuredHeight2;
                float M2 = ol.M(13.0f);
                float f4 = dd5Var.S3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                dd5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                dd5Var.L4.getAvatarImageView().t(i3, i3, i4, i4);
                dd5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                dd5Var.L4.getAvatarImageView().setRoundRadius(dd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        ab5Var.setAlpha(dd5Var.S3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{ol.M(13.0f), ol.M(13.0f), ol.M(13.0f), ol.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (ab5Var.j1) {
            for (int i5 = 0; i5 < ab5Var.getChildCount(); i5++) {
                view = ab5Var.getChildAt(i5);
                if (view instanceof ly8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (ee5Var = dd5Var.K4) != null && ee5Var.w && !dd5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            ab5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-ab5Var.getMeasuredWidth())) {
                i6 += ab5Var.getMeasuredWidth() << 1;
            } else if (i6 > ab5Var.getMeasuredWidth()) {
                i6 -= ab5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            dd5Var.K4.draw(canvas);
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
