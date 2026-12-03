// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class db5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ ed5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db5(ed5 ed5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = ed5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        fe5 fe5Var;
        ed5 ed5Var = this.d;
        bb5 bb5Var = ed5Var.h1;
        if (ed5Var.S3 != 1.0f) {
            if (ed5Var.I4 != null && ed5Var.M4) {
                canvas.save();
                float measuredHeight = (ed5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / ed5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - ed5Var.S3) * measuredHeight;
                float M = ol.M(13.0f);
                float f2 = ed5Var.S3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                ed5Var.I4.getAvatarWavesDrawable().a(canvas, ed5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, ed5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                ed5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ed5Var.I4.getAvatarImageView().t(i, i, i2, i2);
                ed5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                ed5Var.I4.getAvatarImageView().setRoundRadius(ed5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (ed5Var.L4 != null && ed5Var.K4 == null && ed5Var.A4) {
                canvas.save();
                float measuredHeight2 = (ed5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / ed5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - ed5Var.S3) * measuredHeight2;
                float M2 = ol.M(13.0f);
                float f4 = ed5Var.S3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                ed5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ed5Var.L4.getAvatarImageView().t(i3, i3, i4, i4);
                ed5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                ed5Var.L4.getAvatarImageView().setRoundRadius(ed5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        bb5Var.setAlpha(ed5Var.S3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{ol.M(13.0f), ol.M(13.0f), ol.M(13.0f), ol.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (bb5Var.j1) {
            for (int i5 = 0; i5 < bb5Var.getChildCount(); i5++) {
                view = bb5Var.getChildAt(i5);
                if (view instanceof my8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (fe5Var = ed5Var.K4) != null && fe5Var.w && !ed5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            bb5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-bb5Var.getMeasuredWidth())) {
                i6 += bb5Var.getMeasuredWidth() << 1;
            } else if (i6 > bb5Var.getMeasuredWidth()) {
                i6 -= bb5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            ed5Var.K4.draw(canvas);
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
