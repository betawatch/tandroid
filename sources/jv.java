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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class jv extends View implements xsb {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public jv(Activity activity, xl5 xl5Var) {
        super(activity);
        this.b = xl5Var;
        co2 co2Var = new co2(new ColorDrawable(etb.w0(null, etb.Hl, false)), etb.V0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = co2Var;
        co2Var.x = true;
        setBackgroundDrawable(co2Var);
        setImportantForAccessibility(2);
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(etb.Hl));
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
                sp8.d().f(-gl.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - gl.M(2.0f), sp8.d().e());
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
                xl5 xl5Var = (xl5) this.b;
                int i3 = etb.Hl;
                ((o) xl5Var).getClass();
                etb.z1(co2Var, etb.u0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // xsb
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    co2 co2Var = (co2) this.c;
                    if (co2Var != null && ((xl5) this.b) != null) {
                        etb.z1(co2Var, etb.w0(null, etb.Hl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(etb.w0(null, etb.h5, false));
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
