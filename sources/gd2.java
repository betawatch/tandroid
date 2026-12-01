// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gd2 extends View implements vsb {
    public final ifc a;
    public final ysb b;
    public int c;
    public int d;
    public sc2 e;
    public float f;
    public int h;

    public gd2(Context context, ysb ysbVar) {
        super(context);
        this.b = ysbVar;
        ifc ifcVar = new ifc();
        this.a = ifcVar;
        ifcVar.setCallback(this);
        ifcVar.n = ve6.M0(2131743474, null);
        ifcVar.o = ve6.M0(2131743475, null);
        ifcVar.p = ve6.M0(2131743473, null);
        ifcVar.j = new no1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        ysb ysbVar = this.b;
        if (ysbVar != null) {
            ysbVar.c(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            ctb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = gl.M(18.0f);
        float M2 = gl.M(6.0f);
        float M3 = gl.M(18.0f) + this.c;
        float M4 = gl.M(6.0f) + this.d;
        float M5 = gl.M(18.0f);
        float M6 = gl.M(18.0f);
        Paint e = ysbVar != null ? ysbVar.e("paintChatActionBackground") : null;
        if (e == null) {
            e = ctb.T0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, e);
        if (ysbVar != null ? ysbVar.h() : ctb.b1()) {
            canvas.drawRoundRect(gl.M(18.0f), gl.M(6.0f), gl.M(18.0f) + this.c, gl.M(6.0f) + this.d, gl.M(18.0f), gl.M(18.0f), ctb.h2);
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
        ifc ifcVar = this.a;
        ifcVar.setBounds(M, M2, M3, M4);
        ifcVar.draw(canvas);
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

    public void setDelegate(sc2 sc2Var) {
        this.e = sc2Var;
    }

    @Override // vsb
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
