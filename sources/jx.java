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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jx extends View implements w6c {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public jx(Activity activity, ev5 ev5Var) {
        super(activity);
        this.b = ev5Var;
        qr2 qr2Var = new qr2(new ColorDrawable(d7c.v0(null, d7c.zl, false)), d7c.X0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = qr2Var;
        qr2Var.x = true;
        setBackgroundDrawable(qr2Var);
        setImportantForAccessibility(2);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(d7c.zl));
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
                e19.d().f(-cn.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - cn.M(2.0f), e19.d().e());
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
                qr2 qr2Var = (qr2) this.c;
                ev5 ev5Var = (ev5) this.b;
                int i3 = d7c.zl;
                ((o) ev5Var).getClass();
                d7c.A1(qr2Var, d7c.t0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // w6c
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    qr2 qr2Var = (qr2) this.c;
                    if (qr2Var != null && ((ev5) this.b) != null) {
                        d7c.A1(qr2Var, d7c.v0(null, d7c.zl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(d7c.v0(null, d7c.b5, false));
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
