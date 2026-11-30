// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mc2 extends View implements hqb {
    public final wcc a;
    public final kqb b;
    public int c;
    public int d;
    public yb2 e;
    public float f;
    public int h;

    public mc2(Context context, kqb kqbVar) {
        super(context);
        this.b = kqbVar;
        wcc wccVar = new wcc();
        this.a = wccVar;
        wccVar.setCallback(this);
        wccVar.n = sc6.M0(2131743474, null);
        wccVar.o = sc6.M0(2131743475, null);
        wccVar.p = sc6.M0(2131743473, null);
        wccVar.j = new io1(this, (byte) 27);
    }

    public final void a(Canvas canvas) {
        kqb kqbVar = this.b;
        if (kqbVar != null) {
            kqbVar.b(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            pqb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = gl.M(18.0f);
        float M2 = gl.M(6.0f);
        float M3 = gl.M(18.0f) + this.c;
        float M4 = gl.M(6.0f) + this.d;
        float M5 = gl.M(18.0f);
        float M6 = gl.M(18.0f);
        Paint d = kqbVar != null ? kqbVar.d("paintChatActionBackground") : null;
        if (d == null) {
            d = pqb.T0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, d);
        if (kqbVar != null ? kqbVar.g() : pqb.b1()) {
            canvas.drawRoundRect(gl.M(18.0f), gl.M(6.0f), gl.M(18.0f) + this.c, gl.M(6.0f) + this.d, gl.M(18.0f), gl.M(18.0f), pqb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int M = gl.M(18.0f);
        int M2 = gl.M(6.0f);
        int M3 = gl.M(18.0f) + this.c;
        int M4 = gl.M(6.0f) + this.d;
        wcc wccVar = this.a;
        wccVar.setBounds(M, M2, M3, M4);
        wccVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - gl.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, gl.M(12.0f) + a);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(yb2 yb2Var) {
        this.e = yb2Var;
    }

    @Override // hqb
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
