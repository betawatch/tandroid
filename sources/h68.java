// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h68 extends FrameLayout implements tqb {
    public final TextView a;
    public qnb b;
    public final um c;
    public final /* synthetic */ i68 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h68(i68 i68Var, Context context) {
        super(context);
        this.d = i68Var;
        int i = brb.d6;
        p68 p68Var = i68Var.q0;
        asb.h(i, p68Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        asb.X(textView, brb.G6, p68Var.getResourceProvider());
        boolean z = i68Var.n0;
        boolean z2 = p68Var.a;
        if (z) {
            textView.setText(nd6.M0(z2 ? 2131752246 : 2131743353, null));
        } else {
            textView.setText(nd6.M0(z2 ? 2131752259 : 2131743356, null));
        }
        addView(textView, dve.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new um(hm.L(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        pe7 pe7Var;
        oe7 d;
        int i2;
        wqb wqbVar;
        wqb wqbVar2;
        wqb wqbVar3;
        wqb wqbVar4;
        i68 i68Var = this.d;
        p68 p68Var = i68Var.q0;
        int i3 = i68Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return p68Var.getThemedColor(brb.r8[i3]);
            }
            if (i68Var.n0) {
                i2 = ((e) p68Var).currentAccount;
                pe7Var = ye7.t1(i2).F3;
            } else {
                i = ((e) p68Var).currentAccount;
                pe7Var = ye7.t1(i).G3;
            }
            return (pe7Var == null || (d = pe7Var.d(i68Var.h)) == null) ? p68Var.getThemedColor(brb.r8[0]) : d.f();
        }
        int i4 = brb.s8;
        if (hm.B(p68Var.getThemedColor(i4)) > 0.8f) {
            int i5 = brb.n6;
            wqbVar4 = ((e) p68Var).resourceProvider;
            return brb.v0(i5, wqbVar4);
        }
        if (hm.B(p68Var.getThemedColor(i4)) < 0.2f) {
            int i6 = brb.A8;
            wqbVar3 = ((e) p68Var).resourceProvider;
            return brb.p1(0.5f, brb.v0(i6, wqbVar3));
        }
        int i7 = brb.d6;
        wqbVar = ((e) p68Var).resourceProvider;
        int v0 = brb.v0(i7, wqbVar);
        wqbVar2 = ((e) p68Var).resourceProvider;
        return brb.v(v0, brb.p1(0.7f, p68.z0(brb.v0(i4, wqbVar2))));
    }

    public final void b(boolean z) {
        i68 i68Var = this.d;
        long j = i68Var.n;
        um umVar = this.c;
        if (j != 0) {
            umVar.j(j, z);
            this.b = null;
        } else {
            umVar.g(null, z);
            if (this.b == null) {
                this.b = new qnb(nd6.M0(i68Var.q0.a ? 2131752245 : 2131743352, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = nd6.a0;
        um umVar = this.c;
        int L = z ? hm.L(21.0f) : (getWidth() - umVar.s) - hm.L(21.0f);
        int height = getHeight();
        int i = umVar.s;
        int i2 = umVar.s;
        umVar.setBounds(L, (height - i) / 2, nd6.a0 ? hm.L(21.0f) + i2 : getWidth() - hm.L(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        um umVar = this.c;
        umVar.k(valueOf);
        qnb qnbVar = this.b;
        if (qnbVar != null) {
            qnbVar.c((getMeasuredWidth() - this.b.j()) - hm.L(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(brb.q6), canvas);
        } else {
            umVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
        p68 p68Var = this.d.q0;
        setBackgroundColor(p68Var.getThemedColor(brb.d6));
        this.a.setTextColor(p68Var.getThemedColor(brb.G6));
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
