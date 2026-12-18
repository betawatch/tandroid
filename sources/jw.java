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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jw extends View implements c6c {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public jw(Activity activity, bu5 bu5Var) {
        super(activity);
        this.b = bu5Var;
        pq2 pq2Var = new pq2(new ColorDrawable(j6c.v0(null, j6c.zl, false)), j6c.V0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = pq2Var;
        pq2Var.x = true;
        setBackgroundDrawable(pq2Var);
        setImportantForAccessibility(2);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(j6c.zl));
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
                q09.d().f(-cm.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - cm.M(2.0f), q09.d().e());
                float M = cm.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(12.0f));
                pq2 pq2Var = (pq2) this.c;
                bu5 bu5Var = (bu5) this.b;
                int i3 = j6c.zl;
                ((o) bu5Var).getClass();
                j6c.z1(pq2Var, j6c.t0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // c6c
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    pq2 pq2Var = (pq2) this.c;
                    if (pq2Var != null && ((bu5) this.b) != null) {
                        j6c.z1(pq2Var, j6c.v0(null, j6c.zl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(j6c.v0(null, j6c.b5, false));
                invalidate();
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public /* synthetic */ jw(Context context) {
        super(context);
    }
}
