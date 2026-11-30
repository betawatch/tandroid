// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mh1 extends FrameLayout implements hqb {
    public qoa a;
    public enb b;
    public tl c;
    public kqb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = pqb.v0(pqb.r8[i2], this.d);
        } else {
            ce7 s1 = ce7.s1(i);
            td7 td7Var = z ? s1.F3 : s1.G3;
            b(td7Var != null ? td7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(sd7 sd7Var) {
        kqb kqbVar = this.d;
        if (sd7Var != null) {
            this.f = sd7Var.e(0, kqbVar);
            return;
        }
        int i = pqb.s8;
        if (gl.B(pqb.v0(i, kqbVar)) > 0.8f) {
            this.f = pqb.v0(pqb.n6, kqbVar);
        } else if (gl.B(pqb.v0(i, kqbVar)) < 0.2f) {
            this.f = pqb.p1(0.5f, pqb.v0(pqb.A8, kqbVar));
        } else {
            this.f = pqb.v(pqb.v0(pqb.d6, kqbVar), pqb.p1(0.7f, g68.y0(pqb.v0(i, kqbVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        tl tlVar = this.c;
        if (j == 0) {
            tlVar.g(null, z2);
            if (this.b == null) {
                this.b = new enb(sc6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            tlVar.j(j, z2);
            this.b = null;
        }
        tlVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        tl tlVar = this.c;
        if (document == null) {
            tlVar.g(null, false);
            if (this.b == null) {
                this.b = new enb(sc6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            tlVar.i(document, false);
            this.b = null;
        }
        tlVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        kqb kqbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        tl tlVar = this.c;
        tlVar.k(Integer.valueOf(this.f));
        enb enbVar = this.b;
        if (enbVar != null) {
            canvas2 = canvas;
            enbVar.c((getMeasuredWidth() - this.b.j()) - gl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, pqb.v0(pqb.q6, kqbVar), canvas2);
        } else {
            canvas2 = canvas;
            tlVar.draw(canvas2);
        }
        if (this.e) {
            Paint d = kqbVar != null ? kqbVar.d("paintDivider") : pqb.j0;
            if (d != null) {
                canvas2.drawLine(sc6.a0 ? 0.0f : gl.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(23.0f) : 0), getMeasuredHeight() - 1, d);
            }
        }
    }

    public final void e(int i) {
        qoa qoaVar = this.a;
        if (i <= 0) {
            qoaVar.i(null);
            return;
        }
        qoaVar.i(new gc(i, this.d, getContext(), false));
        qoaVar.setDrawablePadding(gl.M(6.0f));
    }

    public final void f() {
        tl tlVar = this.c;
        tlVar.setBounds((getWidth() - tlVar.s) - gl.M(21.0f), (getHeight() - tlVar.s) / 2, getWidth() - gl.M(21.0f), (getHeight() + tlVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
    }

    @Override // hqb
    public final void updateColors() {
        qoa qoaVar = this.a;
        if (qoaVar != null) {
            qoaVar.setTextColor(pqb.v0(pqb.G6, this.d));
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
