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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hw extends View implements h0c {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public hw(Activity activity, up5 up5Var) {
        super(activity);
        this.b = up5Var;
        jp2 jp2Var = new jp2(new ColorDrawable(p0c.v0(null, p0c.zl, false)), p0c.W0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = jp2Var;
        jp2Var.x = true;
        setBackgroundDrawable(jp2Var);
        setImportantForAccessibility(2);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(p0c.zl));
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
                pv8.d().f(-bm.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - bm.M(2.0f), pv8.d().e());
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
                jp2 jp2Var = (jp2) this.c;
                up5 up5Var = (up5) this.b;
                int i3 = p0c.zl;
                ((o) up5Var).getClass();
                p0c.z1(jp2Var, p0c.t0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // h0c
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    jp2 jp2Var = (jp2) this.c;
                    if (jp2Var != null && ((up5) this.b) != null) {
                        p0c.z1(jp2Var, p0c.v0(null, p0c.zl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(p0c.v0(null, p0c.b5, false));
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
