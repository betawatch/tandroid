// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class la5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ vb5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la5(vb5 vb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = vb5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        uc5 uc5Var;
        vb5 vb5Var = this.d;
        ja5 ja5Var = vb5Var.k1;
        if (vb5Var.V3 != 1.0f) {
            if (vb5Var.L4 != null && vb5Var.P4) {
                canvas.save();
                float measuredHeight = (vb5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / vb5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - vb5Var.V3) * measuredHeight;
                float M = pm.M(13.0f);
                float f2 = vb5Var.V3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                vb5Var.L4.getAvatarWavesDrawable().a(vb5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, vb5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, canvas, this);
                vb5Var.L4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                vb5Var.L4.getAvatarImageView().t(i, i, i2, i2);
                vb5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                vb5Var.L4.getAvatarImageView().setRoundRadius(vb5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (vb5Var.O4 != null && vb5Var.N4 == null && vb5Var.D4) {
                canvas.save();
                float measuredHeight2 = (vb5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / vb5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - vb5Var.V3) * measuredHeight2;
                float M2 = pm.M(13.0f);
                float f4 = vb5Var.V3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                vb5Var.O4.getAvatarImageView().getImageReceiver().g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                vb5Var.O4.getAvatarImageView().t(i3, i3, i4, i4);
                vb5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                vb5Var.O4.getAvatarImageView().setRoundRadius(vb5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        ja5Var.setAlpha(vb5Var.V3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{pm.M(13.0f), pm.M(13.0f), pm.M(13.0f), pm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (ja5Var.m1) {
            for (int i5 = 0; i5 < ja5Var.getChildCount(); i5++) {
                view = ja5Var.getChildAt(i5);
                if (view instanceof uu8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (uc5Var = vb5Var.N4) != null && uc5Var.w && !vb5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            ja5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-ja5Var.getMeasuredWidth())) {
                i6 += ja5Var.getMeasuredWidth() << 1;
            } else if (i6 > ja5Var.getMeasuredWidth()) {
                i6 -= ja5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            vb5Var.N4.draw(canvas);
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
