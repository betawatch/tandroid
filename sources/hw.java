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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hw extends View implements fwb {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public hw(Activity activity, ko5 ko5Var) {
        super(activity);
        this.b = ko5Var;
        zo2 zo2Var = new zo2(new ColorDrawable(nwb.x0(null, nwb.Fl, false)), nwb.W0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = zo2Var;
        zo2Var.x = true;
        setBackgroundDrawable(zo2Var);
        setImportantForAccessibility(2);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(nwb.Fl));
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
                ct8.d().f(-bm.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - bm.M(2.0f), ct8.d().e());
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
                zo2 zo2Var = (zo2) this.c;
                ko5 ko5Var = (ko5) this.b;
                int i3 = nwb.Fl;
                ((o) ko5Var).getClass();
                nwb.B1(zo2Var, nwb.v0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // fwb
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    zo2 zo2Var = (zo2) this.c;
                    if (zo2Var != null && ((ko5) this.b) != null) {
                        nwb.B1(zo2Var, nwb.x0(null, nwb.Fl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(nwb.x0(null, nwb.h5, false));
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
