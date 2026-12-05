// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mb5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ nd5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = nd5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        ne5 ne5Var;
        nd5 nd5Var = this.d;
        kb5 kb5Var = nd5Var.h1;
        if (nd5Var.S3 != 1.0f) {
            if (nd5Var.I4 != null && nd5Var.M4) {
                canvas.save();
                float measuredHeight = (nd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / nd5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - nd5Var.S3) * measuredHeight;
                float M = pl.M(13.0f);
                float f2 = nd5Var.S3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                nd5Var.I4.getAvatarWavesDrawable().a(canvas, nd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, nd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                nd5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                nd5Var.I4.getAvatarImageView().t(i, i, i2, i2);
                nd5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                nd5Var.I4.getAvatarImageView().setRoundRadius(nd5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (nd5Var.L4 != null && nd5Var.K4 == null && nd5Var.A4) {
                canvas.save();
                float measuredHeight2 = (nd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / nd5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - nd5Var.S3) * measuredHeight2;
                float M2 = pl.M(13.0f);
                float f4 = nd5Var.S3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                nd5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                nd5Var.L4.getAvatarImageView().t(i3, i3, i4, i4);
                nd5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                nd5Var.L4.getAvatarImageView().setRoundRadius(nd5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        kb5Var.setAlpha(nd5Var.S3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{pl.M(13.0f), pl.M(13.0f), pl.M(13.0f), pl.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (kb5Var.j1) {
            for (int i5 = 0; i5 < kb5Var.getChildCount(); i5++) {
                view = kb5Var.getChildAt(i5);
                if (view instanceof uz8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (ne5Var = nd5Var.K4) != null && ne5Var.w && !nd5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            kb5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-kb5Var.getMeasuredWidth())) {
                i6 += kb5Var.getMeasuredWidth() << 1;
            } else if (i6 > kb5Var.getMeasuredWidth()) {
                i6 -= kb5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            nd5Var.K4.draw(canvas);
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
