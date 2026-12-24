// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ge8 extends FrameLayout implements h0c {
    public final TextView a;
    public dxb b;
    public final om c;
    public final /* synthetic */ he8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge8(he8 he8Var, Context context) {
        super(context);
        this.d = he8Var;
        int i = p0c.X5;
        oe8 oe8Var = he8Var.q0;
        r1c.h(i, oe8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        r1c.X(textView, p0c.A6, oe8Var.getResourceProvider());
        boolean z = he8Var.n0;
        boolean z2 = oe8Var.a;
        if (z) {
            textView.setText(wi6.M0(z2 ? 2131752269 : 2131743207, null));
        } else {
            textView.setText(wi6.M0(z2 ? 2131752282 : 2131743210, null));
        }
        addView(textView, n6f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new om(bm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        gk7 gk7Var;
        fk7 d;
        int i2;
        k0c k0cVar;
        k0c k0cVar2;
        k0c k0cVar3;
        k0c k0cVar4;
        he8 he8Var = this.d;
        oe8 oe8Var = he8Var.q0;
        int i3 = he8Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return oe8Var.getThemedColor(p0c.l8[i3]);
            }
            if (he8Var.n0) {
                i2 = ((e) oe8Var).currentAccount;
                gk7Var = pk7.u1(i2).H3;
            } else {
                i = ((e) oe8Var).currentAccount;
                gk7Var = pk7.u1(i).I3;
            }
            return (gk7Var == null || (d = gk7Var.d(he8Var.h)) == null) ? oe8Var.getThemedColor(p0c.l8[0]) : d.f();
        }
        int i4 = p0c.m8;
        if (bm.B(oe8Var.getThemedColor(i4)) > 0.8f) {
            int i5 = p0c.h6;
            k0cVar4 = ((e) oe8Var).resourceProvider;
            return p0c.u0(i5, k0cVar4);
        }
        if (bm.B(oe8Var.getThemedColor(i4)) < 0.2f) {
            int i6 = p0c.u8;
            k0cVar3 = ((e) oe8Var).resourceProvider;
            return p0c.p1(0.5f, p0c.u0(i6, k0cVar3));
        }
        int i7 = p0c.X5;
        k0cVar = ((e) oe8Var).resourceProvider;
        int u0 = p0c.u0(i7, k0cVar);
        k0cVar2 = ((e) oe8Var).resourceProvider;
        return p0c.s(u0, p0c.p1(0.7f, oe8.A0(p0c.u0(i4, k0cVar2))));
    }

    public final void b(boolean z) {
        he8 he8Var = this.d;
        long j = he8Var.n;
        om omVar = this.c;
        if (j != 0) {
            omVar.j(j, z);
            this.b = null;
        } else {
            omVar.g(null, z);
            if (this.b == null) {
                this.b = new dxb(wi6.M0(he8Var.q0.a ? 2131752268 : 2131743206, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = wi6.a0;
        om omVar = this.c;
        int M = z ? bm.M(21.0f) : (getWidth() - omVar.s) - bm.M(21.0f);
        int height = getHeight();
        int i = omVar.s;
        int i2 = omVar.s;
        omVar.setBounds(M, (height - i) / 2, wi6.a0 ? bm.M(21.0f) + i2 : getWidth() - bm.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        om omVar = this.c;
        omVar.k(valueOf);
        dxb dxbVar = this.b;
        if (dxbVar != null) {
            dxbVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(p0c.k6), canvas);
        } else {
            omVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        oe8 oe8Var = this.d.q0;
        setBackgroundColor(oe8Var.getThemedColor(p0c.X5));
        this.a.setTextColor(oe8Var.getThemedColor(p0c.A6));
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
