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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jx extends View implements e8c {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public jx(Activity activity, iv5 iv5Var) {
        super(activity);
        this.b = iv5Var;
        sr2 sr2Var = new sr2(new ColorDrawable(l8c.v0(null, l8c.zl, false)), l8c.X0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = sr2Var;
        sr2Var.x = true;
        setBackgroundDrawable(sr2Var);
        setImportantForAccessibility(2);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(l8c.zl));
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
                d29.d().f(-cn.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - cn.M(2.0f), d29.d().e());
                float M = cn.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(12.0f));
                sr2 sr2Var = (sr2) this.c;
                iv5 iv5Var = (iv5) this.b;
                int i3 = l8c.zl;
                ((o) iv5Var).getClass();
                l8c.A1(sr2Var, l8c.t0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // e8c
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    sr2 sr2Var = (sr2) this.c;
                    if (sr2Var != null && ((iv5) this.b) != null) {
                        l8c.A1(sr2Var, l8c.v0(null, l8c.zl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(l8c.v0(null, l8c.b5, false));
                invalidate();
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public /* synthetic */ jx(Context context) {
        super(context);
    }
}
