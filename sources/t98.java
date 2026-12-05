// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class t98 extends View {
    public final Paint E;
    public boolean F;
    public boolean G;
    public int a;
    public final hvb b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final tl h;
    public final tl n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public t98(Context context, hvb hvbVar) {
        super(context);
        this.c = 0.0f;
        j63 j63Var = j63.h;
        this.h = new tl(this, 350L, j63Var);
        this.n = new tl(this, 350L, j63Var);
        this.E = new Paint(1);
        this.b = hvbVar;
        this.a = lvb.v0(lvb.s8, hvbVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        bh7 bh7Var;
        ah7 ah7Var = null;
        if (i2 >= 0 && i >= 0 && (bh7Var = kh7.s1(i).I3) != null) {
            ah7Var = bh7Var.d(i2);
        }
        c(ah7Var, z);
    }

    public final void c(ah7 ah7Var, boolean z) {
        this.d = false;
        hvb hvbVar = this.b;
        if (ah7Var == null) {
            this.d = true;
            int v0 = lvb.v0(lvb.s8, hvbVar);
            this.f = v0;
            this.e = v0;
        } else {
            boolean b = hvbVar != null ? hvbVar.b() : lvb.I.o();
            this.e = ah7Var.c(b);
            this.f = ah7Var.d(b);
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
        tl tlVar = this.n;
        tl tlVar2 = this.h;
        if (z && (this.e != (v0 = lvb.v0(lvb.s8, this.b)) || this.f != v0)) {
            this.f = v0;
            this.e = v0;
            tlVar2.a(v0, true);
            tlVar.a(v0, true);
        }
        int a = tlVar2.a(this.e, false);
        int a2 = tlVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.E;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = pl.a;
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
        paint.setAlpha(this.F ? rt7.d4 : (int) (this.c * 255.0f));
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    public int getActionBarButtonColor() {
        int i = lvb.v8;
        hvb hvbVar = this.b;
        return mo2.f(this.c, lvb.v0(i, hvbVar), this.d ? lvb.v0(i, hvbVar) : -1);
    }

    public int getColor() {
        return mo2.f(this.c, lvb.v0(lvb.s8, this.b), mo2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int i = lvb.s8;
        hvb hvbVar = this.b;
        int v0 = pl.B(lvb.v0(i, hvbVar)) > 0.721f ? lvb.v0(lvb.v8, hvbVar) : lvb.a(0.08f, -0.08f, lvb.v0(i, hvbVar));
        tl tlVar = this.h;
        int i2 = tlVar.c;
        tl tlVar2 = this.n;
        return mo2.f(this.c, v0, pl.B(mo2.f(0.75f, i2, tlVar2.c)) > 0.721f ? lvb.v0(lvb.v6, hvbVar) : lvb.a(0.08f, -0.08f, mo2.f(0.75f, tlVar.c, tlVar2.c)));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.G) {
            i2 = xq8.E(230.0f, pl.m, TLObject.FLAG_30);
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
