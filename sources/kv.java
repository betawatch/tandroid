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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kv extends View implements hqb {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public kv(Activity activity, wj5 wj5Var) {
        super(activity);
        this.b = wj5Var;
        in2 in2Var = new in2(new ColorDrawable(pqb.w0(null, pqb.Hl, false)), pqb.V0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = in2Var;
        in2Var.x = true;
        setBackgroundDrawable(in2Var);
        setImportantForAccessibility(2);
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(pqb.Hl));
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
                en8.d().f(-gl.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - gl.M(2.0f), en8.d().e());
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
                in2 in2Var = (in2) this.c;
                wj5 wj5Var = (wj5) this.b;
                int i3 = pqb.Hl;
                ((o) wj5Var).getClass();
                pqb.z1(in2Var, pqb.u0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // hqb
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    in2 in2Var = (in2) this.c;
                    if (in2Var != null && ((wj5) this.b) != null) {
                        pqb.z1(in2Var, pqb.w0(null, pqb.Hl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(pqb.w0(null, pqb.h5, false));
                invalidate();
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public /* synthetic */ kv(Context context) {
        super(context);
    }
}
