// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class l68 extends View {
    public final Paint H;
    public boolean I;
    public boolean J;
    public int a;
    public final ave b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final tm h;
    public final tm n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public l68(Context context, ave aveVar) {
        super(context);
        this.c = 0.0f;
        q33 q33Var = q33.h;
        this.h = new tm(this, 350L, q33Var);
        this.n = new tm(this, 350L, q33Var);
        this.H = new Paint(1);
        this.b = aveVar;
        this.a = eve.u0(eve.m8, aveVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        vz0 vz0Var;
        hd7 hd7Var = null;
        if (i2 >= 0 && i >= 0 && (vz0Var = rd7.w1(i).L3) != null) {
            hd7Var = vz0Var.g(i2);
        }
        c(hd7Var, z);
    }

    public final void c(hd7 hd7Var, boolean z) {
        this.d = false;
        ave aveVar = this.b;
        if (hd7Var == null) {
            this.d = true;
            int u0 = eve.u0(eve.m8, aveVar);
            this.f = u0;
            this.e = u0;
        } else {
            boolean a = aveVar != null ? aveVar.a() : eve.I.o();
            this.e = hd7Var.c(a);
            this.f = hd7Var.d(a);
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
        tm tmVar = this.n;
        tm tmVar2 = this.h;
        if (z && (this.e != (u0 = eve.u0(eve.m8, this.b)) || this.f != u0)) {
            this.f = u0;
            this.e = u0;
            tmVar2.a(u0, true);
            tmVar.a(u0, true);
        }
        int a = tmVar2.a(this.e, false);
        int a2 = tmVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.H;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = pm.a;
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
        paint.setAlpha(this.I ? jq7.d4 : (int) (this.c * 255.0f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    public int getActionBarButtonColor() {
        int i = eve.p8;
        ave aveVar = this.b;
        return im2.f(this.c, eve.u0(i, aveVar), this.d ? eve.u0(i, aveVar) : -1);
    }

    public int getColor() {
        return im2.f(this.c, eve.u0(eve.m8, this.b), im2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int i = eve.m8;
        ave aveVar = this.b;
        int u0 = pm.B(eve.u0(i, aveVar)) > 0.721f ? eve.u0(eve.p8, aveVar) : eve.a(0.08f, -0.08f, eve.u0(i, aveVar));
        tm tmVar = this.h;
        int i2 = tmVar.c;
        tm tmVar2 = this.n;
        return im2.f(this.c, u0, pm.B(im2.f(0.75f, i2, tmVar2.c)) > 0.721f ? eve.u0(eve.p6, aveVar) : eve.a(0.08f, -0.08f, im2.f(0.75f, tmVar.c, tmVar2.c)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.J) {
            i2 = View.MeasureSpec.makeMeasureSpec(pm.M(230.0f) + pm.m, TLObject.FLAG_30);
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
