// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nc2 extends View implements qrb {
    public final dec a;
    public final trb b;
    public int c;
    public int d;
    public zb2 e;
    public float f;
    public int h;

    public nc2(Context context, trb trbVar) {
        super(context);
        this.b = trbVar;
        dec decVar = new dec();
        this.a = decVar;
        decVar.setCallback(this);
        decVar.n = xd6.M0(2131743474, null);
        decVar.o = xd6.M0(2131743475, null);
        decVar.p = xd6.M0(2131743473, null);
        decVar.j = new io1(this, (byte) 27);
    }

    public final void a(Canvas canvas) {
        trb trbVar = this.b;
        if (trbVar != null) {
            trbVar.b(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            xrb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = hl.M(18.0f);
        float M2 = hl.M(6.0f);
        float M3 = hl.M(18.0f) + this.c;
        float M4 = hl.M(6.0f) + this.d;
        float M5 = hl.M(18.0f);
        float M6 = hl.M(18.0f);
        Paint d = trbVar != null ? trbVar.d("paintChatActionBackground") : null;
        if (d == null) {
            d = xrb.T0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, d);
        if (trbVar != null ? trbVar.g() : xrb.b1()) {
            canvas.drawRoundRect(hl.M(18.0f), hl.M(6.0f), hl.M(18.0f) + this.c, hl.M(6.0f) + this.d, hl.M(18.0f), hl.M(18.0f), xrb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int M = hl.M(18.0f);
        int M2 = hl.M(6.0f);
        int M3 = hl.M(18.0f) + this.c;
        int M4 = hl.M(6.0f) + this.d;
        dec decVar = this.a;
        decVar.setBounds(M, M2, M3, M4);
        decVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - hl.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, hl.M(12.0f) + a);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(zb2 zb2Var) {
        this.e = zb2Var;
    }

    @Override // qrb
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
