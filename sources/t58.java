// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class t58 extends View {
    public final Paint E;
    public boolean F;
    public boolean G;
    public int a;
    public final wqb b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final lm h;
    public final lm n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public t58(Context context, wqb wqbVar) {
        super(context);
        this.c = 0.0f;
        r53 r53Var = r53.h;
        this.h = new lm(this, 350L, r53Var);
        this.n = new lm(this, 350L, r53Var);
        this.E = new Paint(1);
        this.b = wqbVar;
        this.a = brb.v0(brb.s8, wqbVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        pe7 pe7Var;
        oe7 oe7Var = null;
        if (i2 >= 0 && i >= 0 && (pe7Var = ye7.t1(i).G3) != null) {
            oe7Var = pe7Var.d(i2);
        }
        c(oe7Var, z);
    }

    public final void c(oe7 oe7Var, boolean z) {
        this.d = false;
        wqb wqbVar = this.b;
        if (oe7Var == null) {
            this.d = true;
            int v0 = brb.v0(brb.s8, wqbVar);
            this.f = v0;
            this.e = v0;
        } else {
            boolean a = wqbVar != null ? wqbVar.a() : brb.I.o();
            this.e = oe7Var.c(a);
            this.f = oe7Var.d(a);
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
        lm lmVar = this.n;
        lm lmVar2 = this.h;
        if (z && (this.e != (v0 = brb.v0(brb.s8, this.b)) || this.f != v0)) {
            this.f = v0;
            this.e = v0;
            lmVar2.a(v0, true);
            lmVar.a(v0, true);
        }
        int a = lmVar2.a(this.e, false);
        int a2 = lmVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.E;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = hm.a;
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
        paint.setAlpha(this.F ? op7.d4 : (int) (this.c * 255.0f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    public int getActionBarButtonColor() {
        int i = brb.v8;
        wqb wqbVar = this.b;
        return co2.f(this.c, brb.v0(i, wqbVar), this.d ? brb.v0(i, wqbVar) : -1);
    }

    public int getColor() {
        return co2.f(this.c, brb.v0(brb.s8, this.b), co2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int i = brb.s8;
        wqb wqbVar = this.b;
        int v0 = hm.B(brb.v0(i, wqbVar)) > 0.721f ? brb.v0(brb.v8, wqbVar) : brb.a(0.08f, -0.08f, brb.v0(i, wqbVar));
        lm lmVar = this.h;
        int i2 = lmVar.c;
        lm lmVar2 = this.n;
        return co2.f(this.c, v0, hm.B(co2.f(0.75f, i2, lmVar2.c)) > 0.721f ? brb.v0(brb.v6, wqbVar) : brb.a(0.08f, -0.08f, co2.f(0.75f, lmVar.c, lmVar2.c)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.G) {
            i2 = um8.E(230.0f, hm.m, TLObject.FLAG_30);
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
