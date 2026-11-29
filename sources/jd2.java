// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jd2 extends View implements tqb {
    public final hdc a;
    public final wqb b;
    public int c;
    public int d;
    public vc2 e;
    public float f;
    public int h;

    public jd2(Context context, wqb wqbVar) {
        super(context);
        this.b = wqbVar;
        hdc hdcVar = new hdc();
        this.a = hdcVar;
        hdcVar.setCallback(this);
        hdcVar.n = nd6.M0(2131743450, null);
        hdcVar.o = nd6.M0(2131743451, null);
        hdcVar.p = nd6.M0(2131743449, null);
        hdcVar.j = new zo1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        wqb wqbVar = this.b;
        if (wqbVar != null) {
            wqbVar.b(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            brb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float L = hm.L(18.0f);
        float L2 = hm.L(6.0f);
        float L3 = hm.L(18.0f) + this.c;
        float L4 = hm.L(6.0f) + this.d;
        float L5 = hm.L(18.0f);
        float L6 = hm.L(18.0f);
        Paint d = wqbVar != null ? wqbVar.d("paintChatActionBackground") : null;
        if (d == null) {
            d = brb.T0("paintChatActionBackground");
        }
        canvas.drawRoundRect(L, L2, L3, L4, L5, L6, d);
        if (wqbVar != null ? wqbVar.g() : brb.b1()) {
            canvas.drawRoundRect(hm.L(18.0f), hm.L(6.0f), hm.L(18.0f) + this.c, hm.L(6.0f) + this.d, hm.L(18.0f), hm.L(18.0f), brb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int L = hm.L(18.0f);
        int L2 = hm.L(6.0f);
        int L3 = hm.L(18.0f) + this.c;
        int L4 = hm.L(6.0f) + this.d;
        hdc hdcVar = this.a;
        hdcVar.setBounds(L, L2, L3, L4);
        hdcVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int L = size - hm.L(36.0f);
        this.c = L;
        int a = this.a.a(L);
        this.d = a;
        setMeasuredDimension(size, hm.L(12.0f) + a);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(vc2 vc2Var) {
        this.e = vc2Var;
    }

    @Override // tqb
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
