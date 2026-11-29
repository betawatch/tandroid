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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kw extends View implements tqb {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public kw(Activity activity, rk5 rk5Var) {
        super(activity);
        this.b = rk5Var;
        go2 go2Var = new go2(new ColorDrawable(brb.w0(null, brb.Hl, false)), brb.V0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = go2Var;
        go2Var.x = true;
        setBackgroundDrawable(go2Var);
        setImportantForAccessibility(2);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(brb.Hl));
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
                nn8.d().f(-hm.L(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - hm.L(2.0f), nn8.d().e());
                float L = hm.L(18.0f) / 2.0f;
                Drawable drawable = this.c;
                drawable.setBounds((int) (measuredWidth - L), (int) (measuredHeight - L), (int) (measuredWidth + L), (int) (measuredHeight + L));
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(12.0f));
                go2 go2Var = (go2) this.c;
                rk5 rk5Var = (rk5) this.b;
                int i3 = brb.Hl;
                ((o) rk5Var).getClass();
                brb.z1(go2Var, brb.u0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // tqb
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    go2 go2Var = (go2) this.c;
                    if (go2Var != null && ((rk5) this.b) != null) {
                        brb.z1(go2Var, brb.w0(null, brb.Hl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(brb.w0(null, brb.h5, false));
                invalidate();
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public /* synthetic */ kw(Context context) {
        super(context);
    }
}
