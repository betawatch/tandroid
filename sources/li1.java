// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class li1 extends FrameLayout implements ptb {
    public ura a;
    public nqb b;
    public bm c;
    public stb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = xtb.v0(xtb.r8[i2], this.d);
        } else {
            zg7 s1 = zg7.s1(i);
            qg7 qg7Var = z ? s1.F3 : s1.G3;
            b(qg7Var != null ? qg7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(pg7 pg7Var) {
        stb stbVar = this.d;
        if (pg7Var != null) {
            this.f = pg7Var.e(0, stbVar);
            return;
        }
        int i = xtb.s8;
        if (ol.B(xtb.v0(i, stbVar)) > 0.8f) {
            this.f = xtb.v0(xtb.n6, stbVar);
        } else if (ol.B(xtb.v0(i, stbVar)) < 0.2f) {
            this.f = xtb.p1(0.5f, xtb.v0(xtb.A8, stbVar));
        } else {
            this.f = xtb.v(xtb.v0(xtb.d6, stbVar), xtb.p1(0.7f, h98.z0(xtb.v0(i, stbVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        bm bmVar = this.c;
        if (j == 0) {
            bmVar.g(null, z2);
            if (this.b == null) {
                this.b = new nqb(pf6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            bmVar.j(j, z2);
            this.b = null;
        }
        bmVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        bm bmVar = this.c;
        if (document == null) {
            bmVar.g(null, false);
            if (this.b == null) {
                this.b = new nqb(pf6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            bmVar.i(document, false);
            this.b = null;
        }
        bmVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        stb stbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        bm bmVar = this.c;
        bmVar.k(Integer.valueOf(this.f));
        nqb nqbVar = this.b;
        if (nqbVar != null) {
            canvas2 = canvas;
            nqbVar.c((getMeasuredWidth() - this.b.j()) - ol.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, xtb.v0(xtb.q6, stbVar), canvas2);
        } else {
            canvas2 = canvas;
            bmVar.draw(canvas2);
        }
        if (this.e) {
            Paint e = stbVar != null ? stbVar.e("paintDivider") : xtb.j0;
            if (e != null) {
                canvas2.drawLine(pf6.a0 ? 0.0f : ol.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (pf6.a0 ? ol.M(23.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    public final void e(int i) {
        ura uraVar = this.a;
        if (i <= 0) {
            uraVar.i(null);
            return;
        }
        uraVar.i(new oc(i, this.d, getContext(), false));
        uraVar.setDrawablePadding(ol.M(6.0f));
    }

    public final void f() {
        bm bmVar = this.c;
        bmVar.setBounds((getWidth() - bmVar.s) - ol.M(21.0f), (getHeight() - bmVar.s) / 2, getWidth() - ol.M(21.0f), (getHeight() + bmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        ura uraVar = this.a;
        if (uraVar != null) {
            uraVar.setTextColor(xtb.v0(xtb.G6, this.d));
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
