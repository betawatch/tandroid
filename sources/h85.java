// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h85 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ ha5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h85(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = ha5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        hb5 hb5Var;
        ha5 ha5Var = this.d;
        f85 f85Var = ha5Var.l1;
        if (ha5Var.W3 != 1.0f) {
            if (ha5Var.M4 != null && ha5Var.Q4) {
                canvas.save();
                float measuredHeight = (ha5Var.M4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / ha5Var.M4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - ha5Var.W3) * measuredHeight;
                float M = gl.M(13.0f);
                float f2 = ha5Var.W3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                ha5Var.M4.getAvatarWavesDrawable().a(canvas, ha5Var.M4.getAvatarImageView().getMeasuredHeight() / 2, ha5Var.M4.getAvatarImageView().getMeasuredHeight() / 2, this);
                ha5Var.M4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ha5Var.M4.getAvatarImageView().t(i, i, i2, i2);
                ha5Var.M4.getAvatarImageView().getImageReceiver().h(canvas, null);
                ha5Var.M4.getAvatarImageView().setRoundRadius(ha5Var.M4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (ha5Var.P4 != null && ha5Var.O4 == null && ha5Var.E4) {
                canvas.save();
                float measuredHeight2 = (ha5Var.P4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / ha5Var.P4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - ha5Var.W3) * measuredHeight2;
                float M2 = gl.M(13.0f);
                float f4 = ha5Var.W3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                ha5Var.P4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ha5Var.P4.getAvatarImageView().t(i3, i3, i4, i4);
                ha5Var.P4.getAvatarImageView().getImageReceiver().h(canvas, null);
                ha5Var.P4.getAvatarImageView().setRoundRadius(ha5Var.P4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        f85Var.setAlpha(ha5Var.W3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{gl.M(13.0f), gl.M(13.0f), gl.M(13.0f), gl.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (f85Var.j1) {
            for (int i5 = 0; i5 < f85Var.getChildCount(); i5++) {
                view = f85Var.getChildAt(i5);
                if (view instanceof iv8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (hb5Var = ha5Var.O4) != null && hb5Var.w && !ha5Var.v4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            f85Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-f85Var.getMeasuredWidth())) {
                i6 += f85Var.getMeasuredWidth() << 1;
            } else if (i6 > f85Var.getMeasuredWidth()) {
                i6 -= f85Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            ha5Var.O4.draw(canvas);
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
