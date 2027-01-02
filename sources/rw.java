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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rw extends View implements xue {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public rw(Activity activity, ik5 ik5Var) {
        super(activity);
        this.b = ik5Var;
        mm2 mm2Var = new mm2(new ColorDrawable(eve.v0(null, eve.zl, false)), eve.X0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = mm2Var;
        mm2Var.x = true;
        setBackgroundDrawable(mm2Var);
        setImportantForAccessibility(2);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(eve.zl));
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
                kn8.d().f(-pm.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - pm.M(2.0f), kn8.d().e());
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
                mm2 mm2Var = (mm2) this.c;
                ik5 ik5Var = (ik5) this.b;
                int i3 = eve.zl;
                ((l) ik5Var).getClass();
                eve.A1(mm2Var, eve.t0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // xue
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    mm2 mm2Var = (mm2) this.c;
                    if (mm2Var != null && ((ik5) this.b) != null) {
                        eve.A1(mm2Var, eve.v0(null, eve.zl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(eve.v0(null, eve.b5, false));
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
