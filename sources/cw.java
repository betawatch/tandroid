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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cw extends View implements kvb {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public cw(Activity activity, gn5 gn5Var) {
        super(activity);
        this.b = gn5Var;
        uo2 uo2Var = new uo2(new ColorDrawable(svb.x0(null, svb.Fl, false)), svb.W0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = uo2Var;
        uo2Var.x = true;
        setBackgroundDrawable(uo2Var);
        setImportantForAccessibility(2);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(svb.Fl));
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
                xr8.d().f(-ul.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - ul.M(2.0f), xr8.d().e());
                float M = ul.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(12.0f));
                uo2 uo2Var = (uo2) this.c;
                gn5 gn5Var = (gn5) this.b;
                int i3 = svb.Fl;
                ((o) gn5Var).getClass();
                svb.B1(uo2Var, svb.v0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // kvb
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    uo2 uo2Var = (uo2) this.c;
                    if (uo2Var != null && ((gn5) this.b) != null) {
                        svb.B1(uo2Var, svb.x0(null, svb.Fl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(svb.x0(null, svb.h5, false));
                invalidate();
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public /* synthetic */ cw(Context context) {
        super(context);
    }
}
