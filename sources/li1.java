// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class li1 extends FrameLayout implements otb {
    public tra a;
    public mqb b;
    public bm c;
    public rtb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = wtb.v0(wtb.r8[i2], this.d);
        } else {
            yg7 s1 = yg7.s1(i);
            pg7 pg7Var = z ? s1.F3 : s1.G3;
            b(pg7Var != null ? pg7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(og7 og7Var) {
        rtb rtbVar = this.d;
        if (og7Var != null) {
            this.f = og7Var.e(0, rtbVar);
            return;
        }
        int i = wtb.s8;
        if (ol.B(wtb.v0(i, rtbVar)) > 0.8f) {
            this.f = wtb.v0(wtb.n6, rtbVar);
        } else if (ol.B(wtb.v0(i, rtbVar)) < 0.2f) {
            this.f = wtb.p1(0.5f, wtb.v0(wtb.A8, rtbVar));
        } else {
            this.f = wtb.v(wtb.v0(wtb.d6, rtbVar), wtb.p1(0.7f, g98.z0(wtb.v0(i, rtbVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        bm bmVar = this.c;
        if (j == 0) {
            bmVar.g(null, z2);
            if (this.b == null) {
                this.b = new mqb(of6.M0(2131752269, null), 16.0f, null);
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
                this.b = new mqb(of6.M0(2131752269, null), 16.0f, null);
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
        rtb rtbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        bm bmVar = this.c;
        bmVar.k(Integer.valueOf(this.f));
        mqb mqbVar = this.b;
        if (mqbVar != null) {
            canvas2 = canvas;
            mqbVar.c((getMeasuredWidth() - this.b.j()) - ol.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, wtb.v0(wtb.q6, rtbVar), canvas2);
        } else {
            canvas2 = canvas;
            bmVar.draw(canvas2);
        }
        if (this.e) {
            Paint e = rtbVar != null ? rtbVar.e("paintDivider") : wtb.j0;
            if (e != null) {
                canvas2.drawLine(of6.a0 ? 0.0f : ol.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(23.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    public final void e(int i) {
        tra traVar = this.a;
        if (i <= 0) {
            traVar.i(null);
            return;
        }
        traVar.i(new oc(i, this.d, getContext(), false));
        traVar.setDrawablePadding(ol.M(6.0f));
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

    @Override // otb
    public final void updateColors() {
        tra traVar = this.a;
        if (traVar != null) {
            traVar.setTextColor(wtb.v0(wtb.G6, this.d));
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
