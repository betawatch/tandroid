// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ti1 extends FrameLayout implements bwb {
    public kua a;
    public ysb b;
    public nm c;
    public ewb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = jwb.w0(jwb.r8[i2], this.d);
        } else {
            li7 s1 = li7.s1(i);
            bi7 bi7Var = z ? s1.H3 : s1.I3;
            b(bi7Var != null ? bi7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(ai7 ai7Var) {
        ewb ewbVar = this.d;
        if (ai7Var != null) {
            this.f = ai7Var.e(0, ewbVar);
            return;
        }
        int i = jwb.s8;
        if (am.B(jwb.w0(i, ewbVar)) > 0.8f) {
            this.f = jwb.w0(jwb.n6, ewbVar);
        } else if (am.B(jwb.w0(i, ewbVar)) < 0.2f) {
            this.f = jwb.r1(0.5f, jwb.w0(jwb.A8, ewbVar));
        } else {
            this.f = jwb.v(jwb.w0(jwb.d6, ewbVar), jwb.r1(0.7f, sb8.A0(jwb.w0(i, ewbVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        nm nmVar = this.c;
        if (j == 0) {
            nmVar.g(null, z2);
            if (this.b == null) {
                this.b = new ysb(jh6.M0(2131752271, null), 16.0f, null);
            }
        } else {
            nmVar.j(j, z2);
            this.b = null;
        }
        nmVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        nm nmVar = this.c;
        if (document == null) {
            nmVar.g(null, false);
            if (this.b == null) {
                this.b = new ysb(jh6.M0(2131752271, null), 16.0f, null);
            }
        } else {
            nmVar.i(document, false);
            this.b = null;
        }
        nmVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        ewb ewbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        nm nmVar = this.c;
        nmVar.k(Integer.valueOf(this.f));
        ysb ysbVar = this.b;
        if (ysbVar != null) {
            canvas2 = canvas;
            ysbVar.c((getMeasuredWidth() - this.b.j()) - am.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, jwb.w0(jwb.q6, ewbVar), canvas2);
        } else {
            canvas2 = canvas;
            nmVar.draw(canvas2);
        }
        if (this.e) {
            Paint e = ewbVar != null ? ewbVar.e("paintDivider") : jwb.j0;
            if (e != null) {
                canvas2.drawLine(jh6.a0 ? 0.0f : am.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(23.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    public final void e(int i) {
        kua kuaVar = this.a;
        if (i <= 0) {
            kuaVar.i(null);
            return;
        }
        kuaVar.i(new rc(i, this.d, getContext(), false));
        kuaVar.setDrawablePadding(am.M(6.0f));
    }

    public final void f() {
        nm nmVar = this.c;
        nmVar.setBounds((getWidth() - nmVar.s) - am.M(21.0f), (getHeight() - nmVar.s) / 2, getWidth() - am.M(21.0f), (getHeight() + nmVar.s) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), TLObject.FLAG_30));
    }

    @Override // bwb
    public final void updateColors() {
        kua kuaVar = this.a;
        if (kuaVar != null) {
            kuaVar.setTextColor(jwb.w0(jwb.G6, this.d));
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
