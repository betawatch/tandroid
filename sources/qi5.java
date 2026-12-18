// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qi5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ rk5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = rk5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        rl5 rl5Var;
        rk5 rk5Var = this.d;
        oi5 oi5Var = rk5Var.k1;
        if (rk5Var.V3 != 1.0f) {
            if (rk5Var.L4 != null && rk5Var.P4) {
                canvas.save();
                float measuredHeight = (rk5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / rk5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - rk5Var.V3) * measuredHeight;
                float M = cm.M(13.0f);
                float f2 = rk5Var.V3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                rk5Var.L4.getAvatarWavesDrawable().a(canvas, rk5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, rk5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                rk5Var.L4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rk5Var.L4.getAvatarImageView().t(i, i, i2, i2);
                rk5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                rk5Var.L4.getAvatarImageView().setRoundRadius(rk5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (rk5Var.O4 != null && rk5Var.N4 == null && rk5Var.D4) {
                canvas.save();
                float measuredHeight2 = (rk5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / rk5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - rk5Var.V3) * measuredHeight2;
                float M2 = cm.M(13.0f);
                float f4 = rk5Var.V3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                rk5Var.O4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rk5Var.O4.getAvatarImageView().t(i3, i3, i4, i4);
                rk5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                rk5Var.O4.getAvatarImageView().setRoundRadius(rk5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        oi5Var.setAlpha(rk5Var.V3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{cm.M(13.0f), cm.M(13.0f), cm.M(13.0f), cm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (oi5Var.m1) {
            for (int i5 = 0; i5 < oi5Var.getChildCount(); i5++) {
                view = oi5Var.getChildAt(i5);
                if (view instanceof c99) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (rl5Var = rk5Var.N4) != null && rl5Var.w && !rk5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            oi5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-oi5Var.getMeasuredWidth())) {
                i6 += oi5Var.getMeasuredWidth() << 1;
            } else if (i6 > oi5Var.getMeasuredWidth()) {
                i6 -= oi5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            rk5Var.N4.draw(canvas);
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
