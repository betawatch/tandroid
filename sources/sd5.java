// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sd5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ sf5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = sf5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        tg5 tg5Var;
        sf5 sf5Var = this.d;
        qd5 qd5Var = sf5Var.h1;
        if (sf5Var.S3 != 1.0f) {
            if (sf5Var.I4 != null && sf5Var.M4) {
                canvas.save();
                float measuredHeight = (sf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / sf5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - sf5Var.S3) * measuredHeight;
                float M = bm.M(13.0f);
                float f2 = sf5Var.S3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                sf5Var.I4.getAvatarWavesDrawable().a(canvas, sf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, sf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                sf5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                sf5Var.I4.getAvatarImageView().t(i, i, i2, i2);
                sf5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                sf5Var.I4.getAvatarImageView().setRoundRadius(sf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (sf5Var.L4 != null && sf5Var.K4 == null && sf5Var.A4) {
                canvas.save();
                float measuredHeight2 = (sf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / sf5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - sf5Var.S3) * measuredHeight2;
                float M2 = bm.M(13.0f);
                float f4 = sf5Var.S3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                sf5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                sf5Var.L4.getAvatarImageView().t(i3, i3, i4, i4);
                sf5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                sf5Var.L4.getAvatarImageView().setRoundRadius(sf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        qd5Var.setAlpha(sf5Var.S3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (qd5Var.j1) {
            for (int i5 = 0; i5 < qd5Var.getChildCount(); i5++) {
                view = qd5Var.getChildAt(i5);
                if (view instanceof f29) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (tg5Var = sf5Var.K4) != null && tg5Var.w && !sf5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            qd5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-qd5Var.getMeasuredWidth())) {
                i6 += qd5Var.getMeasuredWidth() << 1;
            } else if (i6 > qd5Var.getMeasuredWidth()) {
                i6 -= qd5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            sf5Var.K4.draw(canvas);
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
