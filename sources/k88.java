// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class k88 extends View {
    public final Paint E;
    public boolean F;
    public boolean G;
    public int a;
    public final rtb b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final sl h;
    public final sl n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public k88(Context context, rtb rtbVar) {
        super(context);
        this.c = 0.0f;
        j63 j63Var = j63.h;
        this.h = new sl(this, 350L, j63Var);
        this.n = new sl(this, 350L, j63Var);
        this.E = new Paint(1);
        this.b = rtbVar;
        this.a = wtb.v0(wtb.s8, rtbVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        pg7 pg7Var;
        og7 og7Var = null;
        if (i2 >= 0 && i >= 0 && (pg7Var = yg7.s1(i).G3) != null) {
            og7Var = pg7Var.d(i2);
        }
        c(og7Var, z);
    }

    public final void c(og7 og7Var, boolean z) {
        this.d = false;
        rtb rtbVar = this.b;
        if (og7Var == null) {
            this.d = true;
            int v0 = wtb.v0(wtb.s8, rtbVar);
            this.f = v0;
            this.e = v0;
        } else {
            boolean b = rtbVar != null ? rtbVar.b() : wtb.I.o();
            this.e = og7Var.c(b);
            this.f = og7Var.d(b);
        }
        if (!z) {
            this.h.a(this.e, true);
            this.n.a(this.f, true);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int v0;
        boolean z = this.d;
        sl slVar = this.n;
        sl slVar2 = this.h;
        if (z && (this.e != (v0 = wtb.v0(wtb.s8, this.b)) || this.f != v0)) {
            this.f = v0;
            this.e = v0;
            slVar2.a(v0, true);
            slVar.a(v0, true);
        }
        int a = slVar2.a(this.e, false);
        int a2 = slVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.E;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = ol.a;
            float f5 = f - 0.0f;
            float f6 = f3 - 0.0f;
            float sqrt = ((float) Math.sqrt((f6 * f6) + (f5 * f5))) * 0.75f;
            this.s = a2;
            this.r = a;
            RadialGradient radialGradient2 = new RadialGradient(f2, f4, sqrt, new int[]{a2, a}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            this.y = radialGradient2;
            paint.setShader(radialGradient2);
            a();
        }
        if (this.c >= 1.0f || this.F) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawColor(this.a);
        }
        paint.setAlpha(this.F ? ds7.d4 : (int) (this.c * 255.0f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    public int getActionBarButtonColor() {
        int i = wtb.v8;
        rtb rtbVar = this.b;
        return lo2.f(this.c, wtb.v0(i, rtbVar), this.d ? wtb.v0(i, rtbVar) : -1);
    }

    public int getColor() {
        return lo2.f(this.c, wtb.v0(wtb.s8, this.b), lo2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int i = wtb.s8;
        rtb rtbVar = this.b;
        int v0 = ol.B(wtb.v0(i, rtbVar)) > 0.721f ? wtb.v0(wtb.v8, rtbVar) : wtb.a(0.08f, -0.08f, wtb.v0(i, rtbVar));
        sl slVar = this.h;
        int i2 = slVar.c;
        sl slVar2 = this.n;
        return lo2.f(this.c, v0, ol.B(lo2.f(0.75f, i2, slVar2.c)) > 0.721f ? wtb.v0(wtb.v6, rtbVar) : wtb.a(0.08f, -0.08f, lo2.f(0.75f, slVar.c, slVar2.c)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.G) {
            i2 = np8.E(230.0f, ol.m, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }

    public void setProgressToGradient(float f) {
        if (Math.abs(this.c - f) > 0.001f) {
            this.c = f;
            a();
            invalidate();
        }
    }

    public void a() {
    }
}
