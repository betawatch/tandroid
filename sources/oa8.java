// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oa8 extends FrameLayout implements kvb {
    public final TextView a;
    public hsb b;
    public final hm c;
    public final /* synthetic */ pa8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa8(pa8 pa8Var, Context context) {
        super(context);
        this.d = pa8Var;
        int i = svb.d6;
        wa8 wa8Var = pa8Var.q0;
        qwb.h(i, wa8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        qwb.X(textView, svb.G6, wa8Var.getResourceProvider());
        boolean z = pa8Var.n0;
        boolean z2 = wa8Var.a;
        if (z) {
            textView.setText(fg6.M0(z2 ? 2131752271 : 2131743327, null));
        } else {
            textView.setText(fg6.M0(z2 ? 2131752284 : 2131743330, null));
        }
        addView(textView, n0f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new hm(ul.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        hh7 hh7Var;
        gh7 d;
        int i2;
        nvb nvbVar;
        nvb nvbVar2;
        nvb nvbVar3;
        nvb nvbVar4;
        pa8 pa8Var = this.d;
        wa8 wa8Var = pa8Var.q0;
        int i3 = pa8Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return wa8Var.getThemedColor(svb.r8[i3]);
            }
            if (pa8Var.n0) {
                i2 = ((e) wa8Var).currentAccount;
                hh7Var = qh7.s1(i2).H3;
            } else {
                i = ((e) wa8Var).currentAccount;
                hh7Var = qh7.s1(i).I3;
            }
            return (hh7Var == null || (d = hh7Var.d(pa8Var.h)) == null) ? wa8Var.getThemedColor(svb.r8[0]) : d.f();
        }
        int i4 = svb.s8;
        if (ul.B(wa8Var.getThemedColor(i4)) > 0.8f) {
            int i5 = svb.n6;
            nvbVar4 = ((e) wa8Var).resourceProvider;
            return svb.w0(i5, nvbVar4);
        }
        if (ul.B(wa8Var.getThemedColor(i4)) < 0.2f) {
            int i6 = svb.A8;
            nvbVar3 = ((e) wa8Var).resourceProvider;
            return svb.r1(0.5f, svb.w0(i6, nvbVar3));
        }
        int i7 = svb.d6;
        nvbVar = ((e) wa8Var).resourceProvider;
        int w0 = svb.w0(i7, nvbVar);
        nvbVar2 = ((e) wa8Var).resourceProvider;
        return svb.v(w0, svb.r1(0.7f, wa8.z0(svb.w0(i4, nvbVar2))));
    }

    public final void b(boolean z) {
        pa8 pa8Var = this.d;
        long j = pa8Var.n;
        hm hmVar = this.c;
        if (j != 0) {
            hmVar.j(j, z);
            this.b = null;
        } else {
            hmVar.g(null, z);
            if (this.b == null) {
                this.b = new hsb(fg6.M0(pa8Var.q0.a ? 2131752270 : 2131743326, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = fg6.a0;
        hm hmVar = this.c;
        int M = z ? ul.M(21.0f) : (getWidth() - hmVar.s) - ul.M(21.0f);
        int height = getHeight();
        int i = hmVar.s;
        int i2 = hmVar.s;
        hmVar.setBounds(M, (height - i) / 2, fg6.a0 ? ul.M(21.0f) + i2 : getWidth() - ul.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        hm hmVar = this.c;
        hmVar.k(valueOf);
        hsb hsbVar = this.b;
        if (hsbVar != null) {
            hsbVar.c((getMeasuredWidth() - this.b.j()) - ul.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(svb.q6), canvas);
        } else {
            hmVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        wa8 wa8Var = this.d.q0;
        setBackgroundColor(wa8Var.getThemedColor(svb.d6));
        this.a.setTextColor(wa8Var.getThemedColor(svb.G6));
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
