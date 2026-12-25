// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tj5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ ul5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = ul5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        um5 um5Var;
        ul5 ul5Var = this.d;
        rj5 rj5Var = ul5Var.k1;
        if (ul5Var.V3 != 1.0f) {
            if (ul5Var.L4 != null && ul5Var.P4) {
                canvas.save();
                float measuredHeight = (ul5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / ul5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - ul5Var.V3) * measuredHeight;
                float M = cn.M(13.0f);
                float f2 = ul5Var.V3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                ul5Var.L4.getAvatarWavesDrawable().a(canvas, ul5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, ul5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                ul5Var.L4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ul5Var.L4.getAvatarImageView().t(i, i, i2, i2);
                ul5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                ul5Var.L4.getAvatarImageView().setRoundRadius(ul5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (ul5Var.O4 != null && ul5Var.N4 == null && ul5Var.D4) {
                canvas.save();
                float measuredHeight2 = (ul5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / ul5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - ul5Var.V3) * measuredHeight2;
                float M2 = cn.M(13.0f);
                float f4 = ul5Var.V3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                ul5Var.O4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ul5Var.O4.getAvatarImageView().t(i3, i3, i4, i4);
                ul5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                ul5Var.O4.getAvatarImageView().setRoundRadius(ul5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        rj5Var.setAlpha(ul5Var.V3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{cn.M(13.0f), cn.M(13.0f), cn.M(13.0f), cn.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (rj5Var.m1) {
            for (int i5 = 0; i5 < rj5Var.getChildCount(); i5++) {
                view = rj5Var.getChildAt(i5);
                if (view instanceof o99) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (um5Var = ul5Var.N4) != null && um5Var.w && !ul5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            rj5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-rj5Var.getMeasuredWidth())) {
                i6 += rj5Var.getMeasuredWidth() << 1;
            } else if (i6 > rj5Var.getMeasuredWidth()) {
                i6 -= rj5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            ul5Var.N4.draw(canvas);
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
