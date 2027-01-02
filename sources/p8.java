// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p8 extends FrameLayout {
    public final e61 a;
    public final View b;
    public final ave c;
    public final Paint d;
    public boolean e;

    public p8(Context context, ave aveVar) {
        super(context);
        this.d = new Paint(1);
        this.c = aveVar;
        View view = new View(context);
        this.b = view;
        addView(view, f2i.o(-1, -1));
        e61 e61Var = new e61(aveVar, context, true);
        this.a = e61Var;
        addView(e61Var, f2i.d(-1, 48.0f, 17, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public final void a(int i, boolean z) {
        this.e = true;
        e61 e61Var = this.a;
        e61Var.k();
        e61Var.setShowZero(true);
        e61Var.setEnabled(true);
        e61Var.c(i, z);
        e61Var.i(md6.M0(2131753148, null), z, true);
        fwe.h(eve.b5, this.c, this.b);
    }

    public final void b(boolean z) {
        this.a.setLoading(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.e) {
            int u0 = eve.u0(eve.U6, this.c);
            Paint paint = this.d;
            paint.setColor(u0);
            paint.setAlpha(jq7.d4);
            canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
        }
    }

    public void setCloseStyle(boolean z) {
        this.e = false;
        e61 e61Var = this.a;
        e61Var.setShowZero(false);
        e61Var.setEnabled(true);
        e61Var.i(md6.a0("Close", null, 2131751964, new Object[0]), false, true);
        this.e = z;
    }

    public void setOkStyle(boolean z) {
        this.e = false;
        e61 e61Var = this.a;
        e61Var.setShowZero(false);
        e61Var.setEnabled(true);
        e61Var.i(z ? md6.a0("BoostingUseLink", null, 2131753129, new Object[0]) : md6.a0("OK", null, 2131747363, new Object[0]), false, true);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
