// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class ik8 extends View {
    public final Paint H;
    public boolean I;
    public boolean J;
    public int a;
    public final h8c b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final gn h;
    public final gn n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public ik8(Context context, h8c h8cVar) {
        super(context);
        this.c = 0.0f;
        m93 m93Var = m93.h;
        this.h = new gn(this, 350L, m93Var);
        this.n = new gn(this, 350L, m93Var);
        this.H = new Paint(1);
        this.b = h8cVar;
        this.a = l8c.u0(l8c.m8, h8cVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        gq7 gq7Var;
        fq7 fq7Var = null;
        if (i2 >= 0 && i >= 0 && (gq7Var = pq7.v1(i).L3) != null) {
            fq7Var = gq7Var.d(i2);
        }
        c(fq7Var, z);
    }

    public final void c(fq7 fq7Var, boolean z) {
        this.d = false;
        h8c h8cVar = this.b;
        if (fq7Var == null) {
            this.d = true;
            int u0 = l8c.u0(l8c.m8, h8cVar);
            this.f = u0;
            this.e = u0;
        } else {
            boolean a = h8cVar != null ? h8cVar.a() : l8c.I.o();
            this.e = fq7Var.c(a);
            this.f = fq7Var.d(a);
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
        gn gnVar = this.n;
        gn gnVar2 = this.h;
        if (z && (this.e != (u0 = l8c.u0(l8c.m8, this.b)) || this.f != u0)) {
            this.f = u0;
            this.e = u0;
            gnVar2.a(u0, true);
            gnVar.a(u0, true);
        }
        int a = gnVar2.a(this.e, false);
        int a2 = gnVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.H;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = cn.a;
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
        if (this.c >= 1.0f || this.I) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawColor(this.a);
        }
        paint.setAlpha(this.I ? j38.d4 : (int) (this.c * 255.0f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    public int getActionBarButtonColor() {
        int i = l8c.p8;
        h8c h8cVar = this.b;
        return or2.f(this.c, l8c.u0(i, h8cVar), this.d ? l8c.u0(i, h8cVar) : -1);
    }

    public int getColor() {
        return or2.f(this.c, l8c.u0(l8c.m8, this.b), or2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int i = l8c.m8;
        h8c h8cVar = this.b;
        int u0 = cn.B(l8c.u0(i, h8cVar)) > 0.721f ? l8c.u0(l8c.p8, h8cVar) : l8c.a(0.08f, -0.08f, l8c.u0(i, h8cVar));
        gn gnVar = this.h;
        int i2 = gnVar.c;
        gn gnVar2 = this.n;
        return or2.f(this.c, u0, cn.B(or2.f(0.75f, i2, gnVar2.c)) > 0.721f ? l8c.u0(l8c.p6, h8cVar) : l8c.a(0.08f, -0.08f, or2.f(0.75f, gnVar.c, gnVar2.c)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.J) {
            i2 = View.MeasureSpec.makeMeasureSpec(cn.M(230.0f) + cn.m, TLObject.FLAG_30);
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
