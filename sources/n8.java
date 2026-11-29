// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n8 extends FrameLayout {
    public final c61 a;
    public final View b;
    public final wqb c;
    public final Paint d;
    public boolean e;

    public n8(Context context, wqb wqbVar) {
        super(context);
        this.d = new Paint(1);
        this.c = wqbVar;
        View view = new View(context);
        this.b = view;
        addView(view, dve.o(-1, -1));
        c61 c61Var = new c61(wqbVar, context, true);
        this.a = c61Var;
        addView(c61Var, dve.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        c61 c61Var = this.a;
        c61Var.k();
        c61Var.setShowZero(true);
        c61Var.setEnabled(true);
        c61Var.c(i, z);
        c61Var.i(nd6.M0(2131753154, null), z, true);
        asb.h(brb.h5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int v0 = brb.v0(brb.a7, this.c);
            Paint paint = this.d;
            paint.setColor(v0);
            paint.setAlpha(op7.d4);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        c61 c61Var = this.a;
        c61Var.setShowZero(false);
        c61Var.setEnabled(true);
        c61Var.i(nd6.a0("Close", null, 2131751974, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        this.e = false;
        c61 c61Var = this.a;
        c61Var.setShowZero(false);
        c61Var.setEnabled(true);
        c61Var.i(z ? nd6.a0("BoostingUseLink", null, 2131753135, new Object[0]) : nd6.a0("OK", null, 2131747526, new Object[0]), false, true);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
