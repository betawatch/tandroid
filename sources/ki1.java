// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ki1 extends FrameLayout implements tqb {
    public yoa a;
    public qnb b;
    public um c;
    public wqb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = brb.v0(brb.r8[i2], this.d);
        } else {
            ye7 t1 = ye7.t1(i);
            pe7 pe7Var = z ? t1.F3 : t1.G3;
            b(pe7Var != null ? pe7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(oe7 oe7Var) {
        wqb wqbVar = this.d;
        if (oe7Var != null) {
            this.f = oe7Var.e(0, wqbVar);
            return;
        }
        int i = brb.s8;
        if (hm.B(brb.v0(i, wqbVar)) > 0.8f) {
            this.f = brb.v0(brb.n6, wqbVar);
        } else if (hm.B(brb.v0(i, wqbVar)) < 0.2f) {
            this.f = brb.p1(0.5f, brb.v0(brb.A8, wqbVar));
        } else {
            this.f = brb.v(brb.v0(brb.d6, wqbVar), brb.p1(0.7f, p68.z0(brb.v0(i, wqbVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        um umVar = this.c;
        if (j == 0) {
            umVar.g(null, z2);
            if (this.b == null) {
                this.b = new qnb(nd6.M0(2131752245, null), 16.0f, null);
            }
        } else {
            umVar.j(j, z2);
            this.b = null;
        }
        umVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        um umVar = this.c;
        if (document == null) {
            umVar.g(null, false);
            if (this.b == null) {
                this.b = new qnb(nd6.M0(2131752245, null), 16.0f, null);
            }
        } else {
            umVar.i(document, false);
            this.b = null;
        }
        umVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        wqb wqbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        um umVar = this.c;
        umVar.k(Integer.valueOf(this.f));
        qnb qnbVar = this.b;
        if (qnbVar != null) {
            canvas2 = canvas;
            qnbVar.c((getMeasuredWidth() - this.b.j()) - hm.L(19.0f), getMeasuredHeight() / 2.0f, 1.0f, brb.v0(brb.q6, wqbVar), canvas2);
        } else {
            canvas2 = canvas;
            umVar.draw(canvas2);
        }
        if (this.e) {
            Paint d = wqbVar != null ? wqbVar.d("paintDivider") : brb.j0;
            if (d != null) {
                canvas2.drawLine(nd6.a0 ? 0.0f : hm.L(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(23.0f) : 0), getMeasuredHeight() - 1, d);
            }
        }
    }

    public final void e(int i) {
        yoa yoaVar = this.a;
        if (i <= 0) {
            yoaVar.i(null);
            return;
        }
        yoaVar.i(new id(i, this.d, getContext(), false));
        yoaVar.setDrawablePadding(hm.L(6.0f));
    }

    public final void f() {
        um umVar = this.c;
        umVar.setBounds((getWidth() - umVar.s) - hm.L(21.0f), (getHeight() - umVar.s) / 2, getWidth() - hm.L(21.0f), (getHeight() + umVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
        yoa yoaVar = this.a;
        if (yoaVar != null) {
            yoaVar.setTextColor(brb.v0(brb.G6, this.d));
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
