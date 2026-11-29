// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c95 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ db5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c95(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = db5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        ec5 ec5Var;
        db5 db5Var = this.d;
        a95 a95Var = db5Var.l1;
        if (db5Var.W3 != 1.0f) {
            if (db5Var.M4 != null && db5Var.Q4) {
                canvas.save();
                float measuredHeight = (db5Var.M4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / db5Var.M4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - db5Var.W3) * measuredHeight;
                float L = hm.L(13.0f);
                float f2 = db5Var.W3;
                int i = (int) ((L * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                db5Var.M4.getAvatarWavesDrawable().a(canvas, db5Var.M4.getAvatarImageView().getMeasuredHeight() / 2, db5Var.M4.getAvatarImageView().getMeasuredHeight() / 2, this);
                db5Var.M4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                db5Var.M4.getAvatarImageView().t(i, i, i2, i2);
                db5Var.M4.getAvatarImageView().getImageReceiver().h(canvas, null);
                db5Var.M4.getAvatarImageView().setRoundRadius(db5Var.M4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (db5Var.P4 != null && db5Var.O4 == null && db5Var.E4) {
                canvas.save();
                float measuredHeight2 = (db5Var.P4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / db5Var.P4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - db5Var.W3) * measuredHeight2;
                float L2 = hm.L(13.0f);
                float f4 = db5Var.W3;
                int i3 = (int) ((L2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                db5Var.P4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                db5Var.P4.getAvatarImageView().t(i3, i3, i4, i4);
                db5Var.P4.getAvatarImageView().getImageReceiver().h(canvas, null);
                db5Var.P4.getAvatarImageView().setRoundRadius(db5Var.P4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        a95Var.setAlpha(db5Var.W3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{hm.L(13.0f), hm.L(13.0f), hm.L(13.0f), hm.L(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (a95Var.j1) {
            for (int i5 = 0; i5 < a95Var.getChildCount(); i5++) {
                view = a95Var.getChildAt(i5);
                if (view instanceof rv8) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (ec5Var = db5Var.O4) != null && ec5Var.w && !db5Var.v4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            a95Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-a95Var.getMeasuredWidth())) {
                i6 += a95Var.getMeasuredWidth() << 1;
            } else if (i6 > a95Var.getMeasuredWidth()) {
                i6 -= a95Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            db5Var.O4.draw(canvas);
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
