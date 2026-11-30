// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l95 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ lb5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l95(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = lb5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        mc5 mc5Var;
        lb5 lb5Var = this.d;
        j95 j95Var = lb5Var.l1;
        if (lb5Var.W3 != 1.0f) {
            if (lb5Var.M4 != null && lb5Var.Q4) {
                canvas.save();
                float measuredHeight = (lb5Var.M4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / lb5Var.M4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - lb5Var.W3) * measuredHeight;
                float M = hl.M(13.0f);
                float f2 = lb5Var.W3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                lb5Var.M4.getAvatarWavesDrawable().a(canvas, lb5Var.M4.getAvatarImageView().getMeasuredHeight() / 2, lb5Var.M4.getAvatarImageView().getMeasuredHeight() / 2, this);
                lb5Var.M4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                lb5Var.M4.getAvatarImageView().t(i, i, i2, i2);
                lb5Var.M4.getAvatarImageView().getImageReceiver().h(canvas, null);
                lb5Var.M4.getAvatarImageView().setRoundRadius(lb5Var.M4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (lb5Var.P4 != null && lb5Var.O4 == null && lb5Var.E4) {
                canvas.save();
                float measuredHeight2 = (lb5Var.P4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / lb5Var.P4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - lb5Var.W3) * measuredHeight2;
                float M2 = hl.M(13.0f);
                float f4 = lb5Var.W3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                lb5Var.P4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                lb5Var.P4.getAvatarImageView().t(i3, i3, i4, i4);
                lb5Var.P4.getAvatarImageView().getImageReceiver().h(canvas, null);
                lb5Var.P4.getAvatarImageView().setRoundRadius(lb5Var.P4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        j95Var.setAlpha(lb5Var.W3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{hl.M(13.0f), hl.M(13.0f), hl.M(13.0f), hl.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (j95Var.j1) {
            for (int i5 = 0; i5 < j95Var.getChildCount(); i5++) {
                view = j95Var.getChildAt(i5);
                if (view instanceof rw8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (mc5Var = lb5Var.O4) != null && mc5Var.w && !lb5Var.v4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            j95Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-j95Var.getMeasuredWidth())) {
                i6 += j95Var.getMeasuredWidth() << 1;
            } else if (i6 > j95Var.getMeasuredWidth()) {
                i6 -= j95Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            lb5Var.O4.draw(canvas);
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
