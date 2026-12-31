// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hc5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ rd5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc5(rd5 rd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = rd5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        qe5 qe5Var;
        rd5 rd5Var = this.d;
        fc5 fc5Var = rd5Var.k1;
        if (rd5Var.V3 != 1.0f) {
            if (rd5Var.L4 != null && rd5Var.P4) {
                canvas.save();
                float measuredHeight = (rd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / rd5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - rd5Var.V3) * measuredHeight;
                float M = pm.M(13.0f);
                float f2 = rd5Var.V3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                rd5Var.L4.getAvatarWavesDrawable().a(canvas, rd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, rd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                rd5Var.L4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rd5Var.L4.getAvatarImageView().t(i, i, i2, i2);
                rd5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                rd5Var.L4.getAvatarImageView().setRoundRadius(rd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (rd5Var.O4 != null && rd5Var.N4 == null && rd5Var.D4) {
                canvas.save();
                float measuredHeight2 = (rd5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / rd5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - rd5Var.V3) * measuredHeight2;
                float M2 = pm.M(13.0f);
                float f4 = rd5Var.V3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                rd5Var.O4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rd5Var.O4.getAvatarImageView().t(i3, i3, i4, i4);
                rd5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                rd5Var.O4.getAvatarImageView().setRoundRadius(rd5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        fc5Var.setAlpha(rd5Var.V3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{pm.M(13.0f), pm.M(13.0f), pm.M(13.0f), pm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (fc5Var.m1) {
            for (int i5 = 0; i5 < fc5Var.getChildCount(); i5++) {
                view = fc5Var.getChildAt(i5);
                if (view instanceof cy8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (qe5Var = rd5Var.N4) != null && qe5Var.w && !rd5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            fc5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-fc5Var.getMeasuredWidth())) {
                i6 += fc5Var.getMeasuredWidth() << 1;
            } else if (i6 > fc5Var.getMeasuredWidth()) {
                i6 -= fc5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            rd5Var.N4.draw(canvas);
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
