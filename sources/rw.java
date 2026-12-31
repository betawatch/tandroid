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
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rw extends View implements tue {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public rw(Activity activity, gm5 gm5Var) {
        super(activity);
        this.b = gm5Var;
        in2 in2Var = new in2(new ColorDrawable(ave.v0(null, ave.zl, false)), ave.X0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = in2Var;
        in2Var.x = true;
        setBackgroundDrawable(in2Var);
        setImportantForAccessibility(2);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(ave.zl));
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
                kq8.d().f(-pm.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - pm.M(2.0f), kq8.d().e());
                float M = pm.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(12.0f));
                in2 in2Var = (in2) this.c;
                gm5 gm5Var = (gm5) this.b;
                int i3 = ave.zl;
                ((l) gm5Var).getClass();
                ave.A1(in2Var, ave.t0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // tue
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    in2 in2Var = (in2) this.c;
                    if (in2Var != null && ((gm5) this.b) != null) {
                        ave.A1(in2Var, ave.v0(null, ave.zl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(ave.v0(null, ave.b5, false));
                invalidate();
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public /* synthetic */ rw(Context context) {
        super(context);
    }
}
