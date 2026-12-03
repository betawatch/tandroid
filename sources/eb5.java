// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class eb5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ fd5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = fd5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        ge5 ge5Var;
        fd5 fd5Var = this.d;
        cb5 cb5Var = fd5Var.h1;
        if (fd5Var.S3 != 1.0f) {
            if (fd5Var.I4 != null && fd5Var.M4) {
                canvas.save();
                float measuredHeight = (fd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / fd5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - fd5Var.S3) * measuredHeight;
                float M = pl.M(13.0f);
                float f2 = fd5Var.S3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                fd5Var.I4.getAvatarWavesDrawable().a(canvas, fd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, fd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                fd5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                fd5Var.I4.getAvatarImageView().t(i, i, i2, i2);
                fd5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                fd5Var.I4.getAvatarImageView().setRoundRadius(fd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (fd5Var.L4 != null && fd5Var.K4 == null && fd5Var.A4) {
                canvas.save();
                float measuredHeight2 = (fd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / fd5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - fd5Var.S3) * measuredHeight2;
                float M2 = pl.M(13.0f);
                float f4 = fd5Var.S3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                fd5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                fd5Var.L4.getAvatarImageView().t(i3, i3, i4, i4);
                fd5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                fd5Var.L4.getAvatarImageView().setRoundRadius(fd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        cb5Var.setAlpha(fd5Var.S3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{pl.M(13.0f), pl.M(13.0f), pl.M(13.0f), pl.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (cb5Var.j1) {
            for (int i5 = 0; i5 < cb5Var.getChildCount(); i5++) {
                view = cb5Var.getChildAt(i5);
                if (view instanceof ny8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (ge5Var = fd5Var.K4) != null && ge5Var.w && !fd5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            cb5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-cb5Var.getMeasuredWidth())) {
                i6 += cb5Var.getMeasuredWidth() << 1;
            } else if (i6 > cb5Var.getMeasuredWidth()) {
                i6 -= cb5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            fd5Var.K4.draw(canvas);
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
