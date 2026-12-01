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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jv extends View implements vsb {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public jv(Activity activity, yl5 yl5Var) {
        super(activity);
        this.b = yl5Var;
        co2 co2Var = new co2(new ColorDrawable(ctb.w0(null, ctb.Hl, false)), ctb.V0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = co2Var;
        co2Var.x = true;
        setBackgroundDrawable(co2Var);
        setImportantForAccessibility(2);
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(ctb.Hl));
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
                rp8.d().f(-gl.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - gl.M(2.0f), rp8.d().e());
                float M = gl.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(12.0f));
                co2 co2Var = (co2) this.c;
                yl5 yl5Var = (yl5) this.b;
                int i3 = ctb.Hl;
                ((o) yl5Var).getClass();
                ctb.z1(co2Var, ctb.u0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // vsb
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    co2 co2Var = (co2) this.c;
                    if (co2Var != null && ((yl5) this.b) != null) {
                        ctb.z1(co2Var, ctb.w0(null, ctb.Hl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(ctb.w0(null, ctb.h5, false));
                invalidate();
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public /* synthetic */ jv(Context context) {
        super(context);
    }
}
