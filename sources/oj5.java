// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class oj5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ pl5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = pl5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        pm5 pm5Var;
        pl5 pl5Var = this.d;
        mj5 mj5Var = pl5Var.k1;
        if (pl5Var.V3 != 1.0f) {
            if (pl5Var.L4 != null && pl5Var.P4) {
                canvas.save();
                float measuredHeight = (pl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / pl5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - pl5Var.V3) * measuredHeight;
                float M = an.M(13.0f);
                float f2 = pl5Var.V3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                pl5Var.L4.getAvatarWavesDrawable().a(canvas, pl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, pl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                pl5Var.L4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                pl5Var.L4.getAvatarImageView().t(i, i, i2, i2);
                pl5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                pl5Var.L4.getAvatarImageView().setRoundRadius(pl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (pl5Var.O4 != null && pl5Var.N4 == null && pl5Var.D4) {
                canvas.save();
                float measuredHeight2 = (pl5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / pl5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - pl5Var.V3) * measuredHeight2;
                float M2 = an.M(13.0f);
                float f4 = pl5Var.V3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                pl5Var.O4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                pl5Var.O4.getAvatarImageView().t(i3, i3, i4, i4);
                pl5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                pl5Var.O4.getAvatarImageView().setRoundRadius(pl5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        mj5Var.setAlpha(pl5Var.V3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{an.M(13.0f), an.M(13.0f), an.M(13.0f), an.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (mj5Var.m1) {
            for (int i5 = 0; i5 < mj5Var.getChildCount(); i5++) {
                view = mj5Var.getChildAt(i5);
                if (view instanceof ja9) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (pm5Var = pl5Var.N4) != null && pm5Var.w && !pl5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            mj5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-mj5Var.getMeasuredWidth())) {
                i6 += mj5Var.getMeasuredWidth() << 1;
            } else if (i6 > mj5Var.getMeasuredWidth()) {
                i6 -= mj5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            pl5Var.N4.draw(canvas);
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
