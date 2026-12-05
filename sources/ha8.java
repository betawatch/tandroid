// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ha8 extends FrameLayout implements evb {
    public final TextView a;
    public asb b;
    public final cm c;
    public final /* synthetic */ ia8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha8(ia8 ia8Var, Context context) {
        super(context);
        this.d = ia8Var;
        int i = lvb.d6;
        pa8 pa8Var = ia8Var.q0;
        jwb.h(i, pa8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        jwb.X(textView, lvb.G6, pa8Var.getResourceProvider());
        boolean z = ia8Var.n0;
        boolean z2 = pa8Var.a;
        if (z) {
            textView.setText(ag6.M0(z2 ? 2131752270 : 2131743326, null));
        } else {
            textView.setText(ag6.M0(z2 ? 2131752283 : 2131743329, null));
        }
        addView(textView, j0f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new cm(pl.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        bh7 bh7Var;
        ah7 d;
        int i2;
        hvb hvbVar;
        hvb hvbVar2;
        hvb hvbVar3;
        hvb hvbVar4;
        ia8 ia8Var = this.d;
        pa8 pa8Var = ia8Var.q0;
        int i3 = ia8Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return pa8Var.getThemedColor(lvb.r8[i3]);
            }
            if (ia8Var.n0) {
                i2 = ((e) pa8Var).currentAccount;
                bh7Var = kh7.s1(i2).H3;
            } else {
                i = ((e) pa8Var).currentAccount;
                bh7Var = kh7.s1(i).I3;
            }
            return (bh7Var == null || (d = bh7Var.d(ia8Var.h)) == null) ? pa8Var.getThemedColor(lvb.r8[0]) : d.f();
        }
        int i4 = lvb.s8;
        if (pl.B(pa8Var.getThemedColor(i4)) > 0.8f) {
            int i5 = lvb.n6;
            hvbVar4 = ((e) pa8Var).resourceProvider;
            return lvb.v0(i5, hvbVar4);
        }
        if (pl.B(pa8Var.getThemedColor(i4)) < 0.2f) {
            int i6 = lvb.A8;
            hvbVar3 = ((e) pa8Var).resourceProvider;
            return lvb.p1(0.5f, lvb.v0(i6, hvbVar3));
        }
        int i7 = lvb.d6;
        hvbVar = ((e) pa8Var).resourceProvider;
        int v0 = lvb.v0(i7, hvbVar);
        hvbVar2 = ((e) pa8Var).resourceProvider;
        return lvb.v(v0, lvb.p1(0.7f, pa8.z0(lvb.v0(i4, hvbVar2))));
    }

    public final void b(boolean z) {
        ia8 ia8Var = this.d;
        long j = ia8Var.n;
        cm cmVar = this.c;
        if (j != 0) {
            cmVar.j(j, z);
            this.b = null;
        } else {
            cmVar.g(null, z);
            if (this.b == null) {
                this.b = new asb(ag6.M0(ia8Var.q0.a ? 2131752269 : 2131743325, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = ag6.a0;
        cm cmVar = this.c;
        int M = z ? pl.M(21.0f) : (getWidth() - cmVar.s) - pl.M(21.0f);
        int height = getHeight();
        int i = cmVar.s;
        int i2 = cmVar.s;
        cmVar.setBounds(M, (height - i) / 2, ag6.a0 ? pl.M(21.0f) + i2 : getWidth() - pl.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        cm cmVar = this.c;
        cmVar.k(valueOf);
        asb asbVar = this.b;
        if (asbVar != null) {
            asbVar.c((getMeasuredWidth() - this.b.j()) - pl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(lvb.q6), canvas);
        } else {
            cmVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
    }

    @Override // evb
    public final void updateColors() {
        pa8 pa8Var = this.d.q0;
        setBackgroundColor(pa8Var.getThemedColor(lvb.d6));
        this.a.setTextColor(pa8Var.getThemedColor(lvb.G6));
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
