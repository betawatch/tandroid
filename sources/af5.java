// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class af5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ mg5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af5(mg5 mg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = mg5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        lh5 lh5Var;
        mg5 mg5Var = this.d;
        ye5 ye5Var = mg5Var.k1;
        if (mg5Var.V3 != 1.0f) {
            if (mg5Var.L4 != null && mg5Var.P4) {
                canvas.save();
                float measuredHeight = (mg5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / mg5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - mg5Var.V3) * measuredHeight;
                float M = nm.M(13.0f);
                float f2 = mg5Var.V3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                mg5Var.L4.getAvatarWavesDrawable().a(canvas, mg5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, mg5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                mg5Var.L4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                mg5Var.L4.getAvatarImageView().t(i, i, i2, i2);
                mg5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                mg5Var.L4.getAvatarImageView().setRoundRadius(mg5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (mg5Var.O4 != null && mg5Var.N4 == null && mg5Var.D4) {
                canvas.save();
                float measuredHeight2 = (mg5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / mg5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - mg5Var.V3) * measuredHeight2;
                float M2 = nm.M(13.0f);
                float f4 = mg5Var.V3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                mg5Var.O4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                mg5Var.O4.getAvatarImageView().t(i3, i3, i4, i4);
                mg5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                mg5Var.O4.getAvatarImageView().setRoundRadius(mg5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        ye5Var.setAlpha(mg5Var.V3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{nm.M(13.0f), nm.M(13.0f), nm.M(13.0f), nm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (ye5Var.m1) {
            for (int i5 = 0; i5 < ye5Var.getChildCount(); i5++) {
                view = ye5Var.getChildAt(i5);
                if (view instanceof p19) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (lh5Var = mg5Var.N4) != null && lh5Var.w && !mg5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            ye5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-ye5Var.getMeasuredWidth())) {
                i6 += ye5Var.getMeasuredWidth() << 1;
            } else if (i6 > ye5Var.getMeasuredWidth()) {
                i6 -= ye5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            mg5Var.N4.draw(canvas);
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
