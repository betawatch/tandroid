// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class bj8 extends View {
    public final Paint H;
    public boolean I;
    public boolean J;
    public int a;
    public final bqd b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final en h;
    public final en n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public bj8(Context context, bqd bqdVar) {
        super(context);
        this.c = 0.0f;
        c93 c93Var = c93.h;
        this.h = new en(this, 350L, c93Var);
        this.n = new en(this, 350L, c93Var);
        this.H = new Paint(1);
        this.b = bqdVar;
        this.a = fqd.u0(fqd.m8, bqdVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        np7 np7Var;
        mp7 mp7Var = null;
        if (i2 >= 0 && i >= 0 && (np7Var = wp7.w1(i).L3) != null) {
            mp7Var = np7Var.d(i2);
        }
        c(mp7Var, z);
    }

    public final void c(mp7 mp7Var, boolean z) {
        this.d = false;
        bqd bqdVar = this.b;
        if (mp7Var == null) {
            this.d = true;
            int u0 = fqd.u0(fqd.m8, bqdVar);
            this.f = u0;
            this.e = u0;
        } else {
            boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
            this.e = mp7Var.c(a);
            this.f = mp7Var.d(a);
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
        en enVar = this.n;
        en enVar2 = this.h;
        if (z && (this.e != (u0 = fqd.u0(fqd.m8, this.b)) || this.f != u0)) {
            this.f = u0;
            this.e = u0;
            enVar2.a(u0, true);
            enVar.a(u0, true);
        }
        int a = enVar2.a(this.e, false);
        int a2 = enVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.H;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = an.a;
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
        paint.setAlpha(this.I ? q28.d4 : (int) (this.c * 255.0f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    public int getActionBarButtonColor() {
        int i = fqd.p8;
        bqd bqdVar = this.b;
        return fr2.f(this.c, fqd.u0(i, bqdVar), this.d ? fqd.u0(i, bqdVar) : -1);
    }

    public int getColor() {
        return fr2.f(this.c, fqd.u0(fqd.m8, this.b), fr2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int i = fqd.m8;
        bqd bqdVar = this.b;
        int u0 = an.B(fqd.u0(i, bqdVar)) > 0.721f ? fqd.u0(fqd.p8, bqdVar) : fqd.a(0.08f, -0.08f, fqd.u0(i, bqdVar));
        en enVar = this.h;
        int i2 = enVar.c;
        en enVar2 = this.n;
        return fr2.f(this.c, u0, an.B(fr2.f(0.75f, i2, enVar2.c)) > 0.721f ? fqd.u0(fqd.p6, bqdVar) : fqd.a(0.08f, -0.08f, fr2.f(0.75f, enVar.c, enVar2.c)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.J) {
            i2 = View.MeasureSpec.makeMeasureSpec(an.M(230.0f) + an.m, TLObject.FLAG_30);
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
