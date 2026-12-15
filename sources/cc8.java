// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class cc8 extends View {
    public final Paint E;
    public boolean F;
    public boolean G;
    public int a;
    public final ayb b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final fm h;
    public final fm n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public cc8(Context context, ayb aybVar) {
        super(context);
        this.c = 0.0f;
        f73 f73Var = f73.h;
        this.h = new fm(this, 350L, f73Var);
        this.n = new fm(this, 350L, f73Var);
        this.E = new Paint(1);
        this.b = aybVar;
        this.a = eyb.u0(eyb.m8, aybVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        cj7 cj7Var;
        bj7 bj7Var = null;
        if (i2 >= 0 && i >= 0 && (cj7Var = mj7.s1(i).I3) != null) {
            bj7Var = cj7Var.d(i2);
        }
        c(bj7Var, z);
    }

    public final void c(bj7 bj7Var, boolean z) {
        this.d = false;
        ayb aybVar = this.b;
        if (bj7Var == null) {
            this.d = true;
            int u0 = eyb.u0(eyb.m8, aybVar);
            this.f = u0;
            this.e = u0;
        } else {
            boolean a = aybVar != null ? aybVar.a() : eyb.I.o();
            this.e = bj7Var.c(a);
            this.f = bj7Var.d(a);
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
        int u0;
        boolean z = this.d;
        fm fmVar = this.n;
        fm fmVar2 = this.h;
        if (z && (this.e != (u0 = eyb.u0(eyb.m8, this.b)) || this.f != u0)) {
            this.f = u0;
            this.e = u0;
            fmVar2.a(u0, true);
            fmVar.a(u0, true);
        }
        int a = fmVar2.a(this.e, false);
        int a2 = fmVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.E;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = bm.a;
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
        paint.setAlpha(this.F ? sv7.d4 : (int) (this.c * 255.0f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    public int getActionBarButtonColor() {
        int i = eyb.p8;
        ayb aybVar = this.b;
        return hp2.f(this.c, eyb.u0(i, aybVar), this.d ? eyb.u0(i, aybVar) : -1);
    }

    public int getColor() {
        return hp2.f(this.c, eyb.u0(eyb.m8, this.b), hp2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int i = eyb.m8;
        ayb aybVar = this.b;
        int u0 = bm.B(eyb.u0(i, aybVar)) > 0.721f ? eyb.u0(eyb.p8, aybVar) : eyb.a(0.08f, -0.08f, eyb.u0(i, aybVar));
        fm fmVar = this.h;
        int i2 = fmVar.c;
        fm fmVar2 = this.n;
        return hp2.f(this.c, u0, bm.B(hp2.f(0.75f, i2, fmVar2.c)) > 0.721f ? eyb.u0(eyb.p6, aybVar) : eyb.a(0.08f, -0.08f, hp2.f(0.75f, fmVar.c, fmVar2.c)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.G) {
            i2 = View.MeasureSpec.makeMeasureSpec(bm.M(230.0f) + bm.m, TLObject.FLAG_30);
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
