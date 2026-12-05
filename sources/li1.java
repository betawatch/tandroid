// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class li1 extends FrameLayout implements evb {
    public gta a;
    public asb b;
    public cm c;
    public hvb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = lvb.v0(lvb.r8[i2], this.d);
        } else {
            kh7 s1 = kh7.s1(i);
            bh7 bh7Var = z ? s1.H3 : s1.I3;
            b(bh7Var != null ? bh7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(ah7 ah7Var) {
        hvb hvbVar = this.d;
        if (ah7Var != null) {
            this.f = ah7Var.e(0, hvbVar);
            return;
        }
        int i = lvb.s8;
        if (pl.B(lvb.v0(i, hvbVar)) > 0.8f) {
            this.f = lvb.v0(lvb.n6, hvbVar);
        } else if (pl.B(lvb.v0(i, hvbVar)) < 0.2f) {
            this.f = lvb.p1(0.5f, lvb.v0(lvb.A8, hvbVar));
        } else {
            this.f = lvb.v(lvb.v0(lvb.d6, hvbVar), lvb.p1(0.7f, pa8.z0(lvb.v0(i, hvbVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        cm cmVar = this.c;
        if (j == 0) {
            cmVar.g(null, z2);
            if (this.b == null) {
                this.b = new asb(ag6.M0(2131752269, null), 16.0f, null);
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
                this.b = new asb(ag6.M0(2131752269, null), 16.0f, null);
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
        hvb hvbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        cm cmVar = this.c;
        cmVar.k(Integer.valueOf(this.f));
        asb asbVar = this.b;
        if (asbVar != null) {
            canvas2 = canvas;
            asbVar.c((getMeasuredWidth() - this.b.j()) - pl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, lvb.v0(lvb.q6, hvbVar), canvas2);
        } else {
            canvas2 = canvas;
            cmVar.draw(canvas2);
        }
        if (this.e) {
            Paint e = hvbVar != null ? hvbVar.e("paintDivider") : lvb.j0;
            if (e != null) {
                canvas2.drawLine(ag6.a0 ? 0.0f : pl.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(23.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    public final void e(int i) {
        gta gtaVar = this.a;
        if (i <= 0) {
            gtaVar.i(null);
            return;
        }
        gtaVar.i(new pc(i, this.d, getContext(), false));
        gtaVar.setDrawablePadding(pl.M(6.0f));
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

    @Override // evb
    public final void updateColors() {
        gta gtaVar = this.a;
        if (gtaVar != null) {
            gtaVar.setTextColor(lvb.v0(lvb.G6, this.d));
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
