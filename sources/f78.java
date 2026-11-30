// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class f78 extends FrameLayout implements qrb {
    public final TextView a;
    public mob b;
    public final ul c;
    public final /* synthetic */ g78 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f78(g78 g78Var, Context context) {
        super(context);
        this.d = g78Var;
        int i = xrb.d6;
        n78 n78Var = g78Var.q0;
        vsb.h(i, n78Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        vsb.X(textView, xrb.G6, n78Var.getResourceProvider());
        boolean z = g78Var.n0;
        boolean z2 = n78Var.a;
        if (z) {
            textView.setText(xd6.M0(z2 ? 2131752270 : 2131743377, null));
        } else {
            textView.setText(xd6.M0(z2 ? 2131752283 : 2131743380, null));
        }
        addView(textView, rwe.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new ul(hl.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        ve7 ve7Var;
        ue7 d;
        int i2;
        trb trbVar;
        trb trbVar2;
        trb trbVar3;
        trb trbVar4;
        g78 g78Var = this.d;
        n78 n78Var = g78Var.q0;
        int i3 = g78Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return n78Var.getThemedColor(xrb.r8[i3]);
            }
            if (g78Var.n0) {
                i2 = ((e) n78Var).currentAccount;
                ve7Var = ef7.s1(i2).F3;
            } else {
                i = ((e) n78Var).currentAccount;
                ve7Var = ef7.s1(i).G3;
            }
            return (ve7Var == null || (d = ve7Var.d(g78Var.h)) == null) ? n78Var.getThemedColor(xrb.r8[0]) : d.f();
        }
        int i4 = xrb.s8;
        if (hl.B(n78Var.getThemedColor(i4)) > 0.8f) {
            int i5 = xrb.n6;
            trbVar4 = ((e) n78Var).resourceProvider;
            return xrb.v0(i5, trbVar4);
        }
        if (hl.B(n78Var.getThemedColor(i4)) < 0.2f) {
            int i6 = xrb.A8;
            trbVar3 = ((e) n78Var).resourceProvider;
            return xrb.p1(0.5f, xrb.v0(i6, trbVar3));
        }
        int i7 = xrb.d6;
        trbVar = ((e) n78Var).resourceProvider;
        int v0 = xrb.v0(i7, trbVar);
        trbVar2 = ((e) n78Var).resourceProvider;
        return xrb.v(v0, xrb.p1(0.7f, n78.y0(xrb.v0(i4, trbVar2))));
    }

    public final void b(boolean z) {
        g78 g78Var = this.d;
        long j = g78Var.n;
        ul ulVar = this.c;
        if (j != 0) {
            ulVar.j(j, z);
            this.b = null;
        } else {
            ulVar.g(null, z);
            if (this.b == null) {
                this.b = new mob(xd6.M0(g78Var.q0.a ? 2131752269 : 2131743376, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = xd6.a0;
        ul ulVar = this.c;
        int M = z ? hl.M(21.0f) : (getWidth() - ulVar.s) - hl.M(21.0f);
        int height = getHeight();
        int i = ulVar.s;
        int i2 = ulVar.s;
        ulVar.setBounds(M, (height - i) / 2, xd6.a0 ? hl.M(21.0f) + i2 : getWidth() - hl.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        ul ulVar = this.c;
        ulVar.k(valueOf);
        mob mobVar = this.b;
        if (mobVar != null) {
            mobVar.c((getMeasuredWidth() - this.b.j()) - hl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(xrb.q6), canvas);
        } else {
            ulVar.draw(canvas);
        }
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        n78 n78Var = this.d.q0;
        setBackgroundColor(n78Var.getThemedColor(xrb.d6));
        this.a.setTextColor(n78Var.getThemedColor(xrb.G6));
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
