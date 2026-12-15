// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ud5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ uf5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud5(uf5 uf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = uf5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        vg5 vg5Var;
        uf5 uf5Var = this.d;
        sd5 sd5Var = uf5Var.h1;
        if (uf5Var.S3 != 1.0f) {
            if (uf5Var.I4 != null && uf5Var.M4) {
                canvas.save();
                float measuredHeight = (uf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / uf5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - uf5Var.S3) * measuredHeight;
                float M = bm.M(13.0f);
                float f2 = uf5Var.S3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                uf5Var.I4.getAvatarWavesDrawable().a(canvas, uf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, uf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                uf5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                uf5Var.I4.getAvatarImageView().t(i, i, i2, i2);
                uf5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                uf5Var.I4.getAvatarImageView().setRoundRadius(uf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (uf5Var.L4 != null && uf5Var.K4 == null && uf5Var.A4) {
                canvas.save();
                float measuredHeight2 = (uf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / uf5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - uf5Var.S3) * measuredHeight2;
                float M2 = bm.M(13.0f);
                float f4 = uf5Var.S3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                uf5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                uf5Var.L4.getAvatarImageView().t(i3, i3, i4, i4);
                uf5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                uf5Var.L4.getAvatarImageView().setRoundRadius(uf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        sd5Var.setAlpha(uf5Var.S3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (sd5Var.j1) {
            for (int i5 = 0; i5 < sd5Var.getChildCount(); i5++) {
                view = sd5Var.getChildAt(i5);
                if (view instanceof i29) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (vg5Var = uf5Var.K4) != null && vg5Var.w && !uf5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            sd5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-sd5Var.getMeasuredWidth())) {
                i6 += sd5Var.getMeasuredWidth() << 1;
            } else if (i6 > sd5Var.getMeasuredWidth()) {
                i6 -= sd5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            uf5Var.K4.draw(canvas);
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
