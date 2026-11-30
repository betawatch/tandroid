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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kv extends View implements qrb {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public kv(Activity activity, al5 al5Var) {
        super(activity);
        this.b = al5Var;
        jn2 jn2Var = new jn2(new ColorDrawable(xrb.w0(null, xrb.Hl, false)), xrb.V0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = jn2Var;
        jn2Var.x = true;
        setBackgroundDrawable(jn2Var);
        setImportantForAccessibility(2);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(xrb.Hl));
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
                mo8.d().f(-hl.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - hl.M(2.0f), mo8.d().e());
                float M = hl.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(12.0f));
                jn2 jn2Var = (jn2) this.c;
                al5 al5Var = (al5) this.b;
                int i3 = xrb.Hl;
                ((o) al5Var).getClass();
                xrb.z1(jn2Var, xrb.u0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // qrb
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    jn2 jn2Var = (jn2) this.c;
                    if (jn2Var != null && ((al5) this.b) != null) {
                        xrb.z1(jn2Var, xrb.w0(null, xrb.Hl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(xrb.w0(null, xrb.h5, false));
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
