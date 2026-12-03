// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mi1 extends FrameLayout implements ptb {
    public ura a;
    public nqb b;
    public cm c;
    public stb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = wtb.v0(wtb.r8[i2], this.d);
        } else {
            ah7 s1 = ah7.s1(i);
            rg7 rg7Var = z ? s1.H3 : s1.I3;
            b(rg7Var != null ? rg7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(qg7 qg7Var) {
        stb stbVar = this.d;
        if (qg7Var != null) {
            this.f = qg7Var.e(0, stbVar);
            return;
        }
        int i = wtb.s8;
        if (pl.B(wtb.v0(i, stbVar)) > 0.8f) {
            this.f = wtb.v0(wtb.n6, stbVar);
        } else if (pl.B(wtb.v0(i, stbVar)) < 0.2f) {
            this.f = wtb.p1(0.5f, wtb.v0(wtb.A8, stbVar));
        } else {
            this.f = wtb.v(wtb.v0(wtb.d6, stbVar), wtb.p1(0.7f, h98.z0(wtb.v0(i, stbVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        cm cmVar = this.c;
        if (j == 0) {
            cmVar.g(null, z2);
            if (this.b == null) {
                this.b = new nqb(qf6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            cmVar.j(j, z2);
            this.b = null;
        }
        cmVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        cm cmVar = this.c;
        if (document == null) {
            cmVar.g(null, false);
            if (this.b == null) {
                this.b = new nqb(qf6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            cmVar.i(document, false);
            this.b = null;
        }
        cmVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        stb stbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        cm cmVar = this.c;
        cmVar.k(Integer.valueOf(this.f));
        nqb nqbVar = this.b;
        if (nqbVar != null) {
            canvas2 = canvas;
            nqbVar.c((getMeasuredWidth() - this.b.j()) - pl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, wtb.v0(wtb.q6, stbVar), canvas2);
        } else {
            canvas2 = canvas;
            cmVar.draw(canvas2);
        }
        if (this.e) {
            Paint e = stbVar != null ? stbVar.e("paintDivider") : wtb.j0;
            if (e != null) {
                canvas2.drawLine(qf6.a0 ? 0.0f : pl.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qf6.a0 ? pl.M(23.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    public final void e(int i) {
        ura uraVar = this.a;
        if (i <= 0) {
            uraVar.i(null);
            return;
        }
        uraVar.i(new pc(i, this.d, getContext(), false));
        uraVar.setDrawablePadding(pl.M(6.0f));
    }

    public final void f() {
        cm cmVar = this.c;
        cmVar.setBounds((getWidth() - cmVar.s) - pl.M(21.0f), (getHeight() - cmVar.s) / 2, getWidth() - pl.M(21.0f), (getHeight() + cmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        ura uraVar = this.a;
        if (uraVar != null) {
            uraVar.setTextColor(wtb.v0(wtb.G6, this.d));
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
