// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tb8 extends FrameLayout implements fwb {
    public final TextView a;
    public dtb b;
    public final om c;
    public final /* synthetic */ ub8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb8(ub8 ub8Var, Context context) {
        super(context);
        this.d = ub8Var;
        int i = nwb.d6;
        bc8 bc8Var = ub8Var.q0;
        lxb.h(i, bc8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        lxb.X(textView, nwb.G6, bc8Var.getResourceProvider());
        boolean z = ub8Var.n0;
        boolean z2 = bc8Var.a;
        if (z) {
            textView.setText(kh6.M0(z2 ? 2131752271 : 2131743318, null));
        } else {
            textView.setText(kh6.M0(z2 ? 2131752284 : 2131743321, null));
        }
        addView(textView, k1f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new om(bm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        oi7 oi7Var;
        ni7 d;
        int i2;
        iwb iwbVar;
        iwb iwbVar2;
        iwb iwbVar3;
        iwb iwbVar4;
        ub8 ub8Var = this.d;
        bc8 bc8Var = ub8Var.q0;
        int i3 = ub8Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return bc8Var.getThemedColor(nwb.r8[i3]);
            }
            if (ub8Var.n0) {
                i2 = ((e) bc8Var).currentAccount;
                oi7Var = xi7.s1(i2).H3;
            } else {
                i = ((e) bc8Var).currentAccount;
                oi7Var = xi7.s1(i).I3;
            }
            return (oi7Var == null || (d = oi7Var.d(ub8Var.h)) == null) ? bc8Var.getThemedColor(nwb.r8[0]) : d.f();
        }
        int i4 = nwb.s8;
        if (bm.B(bc8Var.getThemedColor(i4)) > 0.8f) {
            int i5 = nwb.n6;
            iwbVar4 = ((e) bc8Var).resourceProvider;
            return nwb.w0(i5, iwbVar4);
        }
        if (bm.B(bc8Var.getThemedColor(i4)) < 0.2f) {
            int i6 = nwb.A8;
            iwbVar3 = ((e) bc8Var).resourceProvider;
            return nwb.r1(0.5f, nwb.w0(i6, iwbVar3));
        }
        int i7 = nwb.d6;
        iwbVar = ((e) bc8Var).resourceProvider;
        int w0 = nwb.w0(i7, iwbVar);
        iwbVar2 = ((e) bc8Var).resourceProvider;
        return nwb.v(w0, nwb.r1(0.7f, bc8.z0(nwb.w0(i4, iwbVar2))));
    }

    public final void b(boolean z) {
        ub8 ub8Var = this.d;
        long j = ub8Var.n;
        om omVar = this.c;
        if (j != 0) {
            omVar.j(j, z);
            this.b = null;
        } else {
            omVar.g(null, z);
            if (this.b == null) {
                this.b = new dtb(kh6.M0(ub8Var.q0.a ? 2131752270 : 2131743317, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = kh6.a0;
        om omVar = this.c;
        int M = z ? bm.M(21.0f) : (getWidth() - omVar.s) - bm.M(21.0f);
        int height = getHeight();
        int i = omVar.s;
        int i2 = omVar.s;
        omVar.setBounds(M, (height - i) / 2, kh6.a0 ? bm.M(21.0f) + i2 : getWidth() - bm.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        om omVar = this.c;
        omVar.k(valueOf);
        dtb dtbVar = this.b;
        if (dtbVar != null) {
            dtbVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(nwb.q6), canvas);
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

    @Override // fwb
    public final void updateColors() {
        bc8 bc8Var = this.d.q0;
        setBackgroundColor(bc8Var.getThemedColor(nwb.d6));
        this.a.setTextColor(bc8Var.getThemedColor(nwb.G6));
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
