// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p8 extends FrameLayout {
    public final y71 a;
    public final View b;
    public final bqd c;
    public final Paint d;
    public boolean e;

    public p8(Context context, bqd bqdVar) {
        super(context);
        this.d = new Paint(1);
        this.c = bqdVar;
        View view = new View(context);
        this.b = view;
        addView(view, hyg.o(-1, -1));
        y71 y71Var = new y71(bqdVar, context, true);
        this.a = y71Var;
        addView(y71Var, hyg.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        y71 y71Var = this.a;
        y71Var.k();
        y71Var.setShowZero(true);
        y71Var.setEnabled(true);
        y71Var.c(i, z);
        y71Var.i(oo6.M0(2131753148, null), z, true);
        hrd.h(fqd.b5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int u0 = fqd.u0(fqd.U6, this.c);
            Paint paint = this.d;
            paint.setColor(u0);
            paint.setAlpha(q28.d4);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        y71 y71Var = this.a;
        y71Var.setShowZero(false);
        y71Var.setEnabled(true);
        y71Var.i(oo6.a0("Close", null, 2131751964, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        this.e = false;
        y71 y71Var = this.a;
        y71Var.setShowZero(false);
        y71Var.setEnabled(true);
        y71Var.i(z ? oo6.a0("BoostingUseLink", null, 2131753129, new Object[0]) : oo6.a0("OK", null, 2131747396, new Object[0]), false, true);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
