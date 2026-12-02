// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ia5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ jc5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = jc5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        kd5 kd5Var;
        jc5 jc5Var = this.d;
        ga5 ga5Var = jc5Var.h1;
        if (jc5Var.S3 != 1.0f) {
            if (jc5Var.I4 != null && jc5Var.M4) {
                canvas.save();
                float measuredHeight = (jc5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / jc5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - jc5Var.S3) * measuredHeight;
                float M = gl.M(13.0f);
                float f2 = jc5Var.S3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                jc5Var.I4.getAvatarWavesDrawable().a(canvas, jc5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, jc5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                jc5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                jc5Var.I4.getAvatarImageView().t(i, i, i2, i2);
                jc5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                jc5Var.I4.getAvatarImageView().setRoundRadius(jc5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (jc5Var.L4 != null && jc5Var.K4 == null && jc5Var.A4) {
                canvas.save();
                float measuredHeight2 = (jc5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / jc5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - jc5Var.S3) * measuredHeight2;
                float M2 = gl.M(13.0f);
                float f4 = jc5Var.S3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                jc5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                jc5Var.L4.getAvatarImageView().t(i3, i3, i4, i4);
                jc5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                jc5Var.L4.getAvatarImageView().setRoundRadius(jc5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        ga5Var.setAlpha(jc5Var.S3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{gl.M(13.0f), gl.M(13.0f), gl.M(13.0f), gl.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (ga5Var.j1) {
            for (int i5 = 0; i5 < ga5Var.getChildCount(); i5++) {
                view = ga5Var.getChildAt(i5);
                if (view instanceof vx8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (kd5Var = jc5Var.K4) != null && kd5Var.w && !jc5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            ga5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-ga5Var.getMeasuredWidth())) {
                i6 += ga5Var.getMeasuredWidth() << 1;
            } else if (i6 > ga5Var.getMeasuredWidth()) {
                i6 -= ga5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            jc5Var.K4.draw(canvas);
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
