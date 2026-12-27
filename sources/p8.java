// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p8 extends FrameLayout {
    public final z71 a;
    public final View b;
    public final krd c;
    public final Paint d;
    public boolean e;

    public p8(Context context, krd krdVar) {
        super(context);
        this.d = new Paint(1);
        this.c = krdVar;
        View view = new View(context);
        this.b = view;
        addView(view, tzg.o(-1, -1));
        z71 z71Var = new z71(krdVar, context, true);
        this.a = z71Var;
        addView(z71Var, tzg.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        z71 z71Var = this.a;
        z71Var.k();
        z71Var.setShowZero(true);
        z71Var.setEnabled(true);
        z71Var.c(i, z);
        z71Var.i(qo6.M0(2131753148, null), z, true);
        qsd.h(ord.b5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int u0 = ord.u0(ord.U6, this.c);
            Paint paint = this.d;
            paint.setColor(u0);
            paint.setAlpha(e38.d4);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        z71 z71Var = this.a;
        z71Var.setShowZero(false);
        z71Var.setEnabled(true);
        z71Var.i(qo6.a0("Close", null, 2131751964, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        this.e = false;
        z71 z71Var = this.a;
        z71Var.setShowZero(false);
        z71Var.setEnabled(true);
        z71Var.i(z ? qo6.a0("BoostingUseLink", null, 2131753129, new Object[0]) : qo6.a0("OK", null, 2131747396, new Object[0]), false, true);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
