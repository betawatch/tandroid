// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cf5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ og5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf5(og5 og5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = og5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        nh5 nh5Var;
        og5 og5Var = this.d;
        af5 af5Var = og5Var.k1;
        if (og5Var.V3 != 1.0f) {
            if (og5Var.L4 != null && og5Var.P4) {
                canvas.save();
                float measuredHeight = (og5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / og5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - og5Var.V3) * measuredHeight;
                float M = nm.M(13.0f);
                float f2 = og5Var.V3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                og5Var.L4.getAvatarWavesDrawable().a(canvas, og5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, og5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                og5Var.L4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                og5Var.L4.getAvatarImageView().t(i, i, i2, i2);
                og5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                og5Var.L4.getAvatarImageView().setRoundRadius(og5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (og5Var.O4 != null && og5Var.N4 == null && og5Var.D4) {
                canvas.save();
                float measuredHeight2 = (og5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / og5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - og5Var.V3) * measuredHeight2;
                float M2 = nm.M(13.0f);
                float f4 = og5Var.V3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                og5Var.O4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                og5Var.O4.getAvatarImageView().t(i3, i3, i4, i4);
                og5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                og5Var.O4.getAvatarImageView().setRoundRadius(og5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        af5Var.setAlpha(og5Var.V3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{nm.M(13.0f), nm.M(13.0f), nm.M(13.0f), nm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (af5Var.m1) {
            for (int i5 = 0; i5 < af5Var.getChildCount(); i5++) {
                view = af5Var.getChildAt(i5);
                if (view instanceof g39) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (nh5Var = og5Var.N4) != null && nh5Var.w && !og5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            af5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-af5Var.getMeasuredWidth())) {
                i6 += af5Var.getMeasuredWidth() << 1;
            } else if (i6 > af5Var.getMeasuredWidth()) {
                i6 -= af5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            og5Var.N4.draw(canvas);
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
