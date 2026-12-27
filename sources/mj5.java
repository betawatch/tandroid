// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mj5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ nl5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj5(nl5 nl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = nl5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        nm5 nm5Var;
        nl5 nl5Var = this.d;
        kj5 kj5Var = nl5Var.k1;
        if (nl5Var.V3 != 1.0f) {
            if (nl5Var.L4 != null && nl5Var.P4) {
                canvas.save();
                float measuredHeight = (nl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / nl5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - nl5Var.V3) * measuredHeight;
                float M = an.M(13.0f);
                float f2 = nl5Var.V3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                nl5Var.L4.getAvatarWavesDrawable().a(canvas, nl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, nl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                nl5Var.L4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                nl5Var.L4.getAvatarImageView().t(i, i, i2, i2);
                nl5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                nl5Var.L4.getAvatarImageView().setRoundRadius(nl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (nl5Var.O4 != null && nl5Var.N4 == null && nl5Var.D4) {
                canvas.save();
                float measuredHeight2 = (nl5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / nl5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - nl5Var.V3) * measuredHeight2;
                float M2 = an.M(13.0f);
                float f4 = nl5Var.V3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                nl5Var.O4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                nl5Var.O4.getAvatarImageView().t(i3, i3, i4, i4);
                nl5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                nl5Var.O4.getAvatarImageView().setRoundRadius(nl5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        kj5Var.setAlpha(nl5Var.V3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{an.M(13.0f), an.M(13.0f), an.M(13.0f), an.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (kj5Var.m1) {
            for (int i5 = 0; i5 < kj5Var.getChildCount(); i5++) {
                view = kj5Var.getChildAt(i5);
                if (view instanceof k99) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (nm5Var = nl5Var.N4) != null && nm5Var.w && !nl5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            kj5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-kj5Var.getMeasuredWidth())) {
                i6 += kj5Var.getMeasuredWidth() << 1;
            } else if (i6 > kj5Var.getMeasuredWidth()) {
                i6 -= kj5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            nl5Var.N4.draw(canvas);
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
