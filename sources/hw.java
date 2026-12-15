// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hw extends View implements zxb {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public hw(Activity activity, jp5 jp5Var) {
        super(activity);
        this.b = jp5Var;
        lp2 lp2Var = new lp2(new ColorDrawable(gyb.v0(null, gyb.zl, false)), gyb.V0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = lp2Var;
        lp2Var.x = true;
        setBackgroundDrawable(lp2Var);
        setImportantForAccessibility(2);
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(gyb.zl));
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                float measuredWidth = getMeasuredWidth() / 2.0f;
                float measuredHeight = getMeasuredHeight() / 2.0f;
                canvas.drawCircle(measuredWidth, measuredHeight, getMeasuredWidth() / 2.0f, (Paint) this.b);
                yt8.d().f(-bm.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - bm.M(2.0f), yt8.d().e());
                float M = bm.M(18.0f) / 2.0f;
                Drawable drawable = this.c;
                drawable.setBounds((int) (measuredWidth - M), (int) (measuredHeight - M), (int) (measuredWidth + M), (int) (measuredHeight + M));
                drawable.draw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(12.0f));
                lp2 lp2Var = (lp2) this.c;
                jp5 jp5Var = (jp5) this.b;
                int i3 = gyb.zl;
                ((o) jp5Var).getClass();
                gyb.z1(lp2Var, gyb.t0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // zxb
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    lp2 lp2Var = (lp2) this.c;
                    if (lp2Var != null && ((jp5) this.b) != null) {
                        gyb.z1(lp2Var, gyb.v0(null, gyb.zl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(gyb.v0(null, gyb.b5, false));
                invalidate();
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public /* synthetic */ hw(Context context) {
        super(context);
    }
}
