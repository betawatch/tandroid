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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gw extends View implements bwb {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public gw(Activity activity, jo5 jo5Var) {
        super(activity);
        this.b = jo5Var;
        zo2 zo2Var = new zo2(new ColorDrawable(jwb.x0(null, jwb.Fl, false)), jwb.W0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = zo2Var;
        zo2Var.x = true;
        setBackgroundDrawable(zo2Var);
        setImportantForAccessibility(2);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(jwb.Fl));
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
                ss8.d().f(-am.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - am.M(2.0f), ss8.d().e());
                float M = am.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(12.0f));
                zo2 zo2Var = (zo2) this.c;
                jo5 jo5Var = (jo5) this.b;
                int i3 = jwb.Fl;
                ((o) jo5Var).getClass();
                jwb.B1(zo2Var, jwb.v0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // bwb
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    zo2 zo2Var = (zo2) this.c;
                    if (zo2Var != null && ((jo5) this.b) != null) {
                        jwb.B1(zo2Var, jwb.x0(null, jwb.Fl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(jwb.x0(null, jwb.h5, false));
                invalidate();
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public /* synthetic */ gw(Context context) {
        super(context);
    }
}
