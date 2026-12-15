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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hw extends View implements vxb {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public hw(Activity activity, gp5 gp5Var) {
        super(activity);
        this.b = gp5Var;
        lp2 lp2Var = new lp2(new ColorDrawable(cyb.v0(null, cyb.zl, false)), cyb.V0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = lp2Var;
        lp2Var.x = true;
        setBackgroundDrawable(lp2Var);
        setImportantForAccessibility(2);
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(cyb.zl));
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
                vt8.d().f(-bm.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - bm.M(2.0f), vt8.d().e());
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
                gp5 gp5Var = (gp5) this.b;
                int i3 = cyb.zl;
                ((o) gp5Var).getClass();
                cyb.z1(lp2Var, cyb.t0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // vxb
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    lp2 lp2Var = (lp2) this.c;
                    if (lp2Var != null && ((gp5) this.b) != null) {
                        cyb.z1(lp2Var, cyb.v0(null, cyb.zl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(cyb.v0(null, cyb.b5, false));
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
