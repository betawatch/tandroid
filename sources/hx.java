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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hx extends View implements ypd {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public hx(Activity activity, xu5 xu5Var) {
        super(activity);
        this.b = xu5Var;
        jr2 jr2Var = new jr2(new ColorDrawable(fqd.v0(null, fqd.zl, false)), fqd.X0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = jr2Var;
        jr2Var.x = true;
        setBackgroundDrawable(jr2Var);
        setImportantForAccessibility(2);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(fqd.zl));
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
                a19.d().f(-an.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - an.M(2.0f), a19.d().e());
                float M = an.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(12.0f));
                jr2 jr2Var = (jr2) this.c;
                xu5 xu5Var = (xu5) this.b;
                int i3 = fqd.zl;
                ((o) xu5Var).getClass();
                fqd.A1(jr2Var, fqd.t0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // ypd
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    jr2 jr2Var = (jr2) this.c;
                    if (jr2Var != null && ((xu5) this.b) != null) {
                        fqd.A1(jr2Var, fqd.v0(null, fqd.zl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(fqd.v0(null, fqd.b5, false));
                invalidate();
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public /* synthetic */ hx(Context context) {
        super(context);
    }
}
