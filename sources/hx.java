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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hx extends View implements hrd {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public hx(Activity activity, zu5 zu5Var) {
        super(activity);
        this.b = zu5Var;
        kr2 kr2Var = new kr2(new ColorDrawable(ord.v0(null, ord.zl, false)), ord.X0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = kr2Var;
        kr2Var.x = true;
        setBackgroundDrawable(kr2Var);
        setImportantForAccessibility(2);
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(ord.zl));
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
                a29.d().f(-an.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - an.M(2.0f), a29.d().e());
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
                kr2 kr2Var = (kr2) this.c;
                zu5 zu5Var = (zu5) this.b;
                int i3 = ord.zl;
                ((o) zu5Var).getClass();
                ord.A1(kr2Var, ord.t0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // hrd
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    kr2 kr2Var = (kr2) this.c;
                    if (kr2Var != null && ((zu5) this.b) != null) {
                        ord.A1(kr2Var, ord.v0(null, ord.zl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(ord.v0(null, ord.b5, false));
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
