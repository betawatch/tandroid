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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tw extends View implements rle {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public tw(Activity activity, mp5 mp5Var) {
        super(activity);
        this.b = mp5Var;
        wo2 wo2Var = new wo2(new ColorDrawable(yle.v0(null, yle.zl, false)), yle.X0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = wo2Var;
        wo2Var.x = true;
        setBackgroundDrawable(wo2Var);
        setImportantForAccessibility(2);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(yle.zl));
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
                hv8.d().f(-nm.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - nm.M(2.0f), hv8.d().e());
                float M = nm.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(12.0f));
                wo2 wo2Var = (wo2) this.c;
                mp5 mp5Var = (mp5) this.b;
                int i3 = yle.zl;
                ((l) mp5Var).getClass();
                yle.A1(wo2Var, yle.t0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // rle
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    wo2 wo2Var = (wo2) this.c;
                    if (wo2Var != null && ((mp5) this.b) != null) {
                        yle.A1(wo2Var, yle.v0(null, yle.zl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(yle.v0(null, yle.b5, false));
                invalidate();
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public /* synthetic */ tw(Context context) {
        super(context);
    }
}
