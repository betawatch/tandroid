// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kb8 extends FrameLayout implements bwb {
    public final TextView a;
    public ysb b;
    public final nm c;
    public final /* synthetic */ lb8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb8(lb8 lb8Var, Context context) {
        super(context);
        this.d = lb8Var;
        int i = jwb.d6;
        sb8 sb8Var = lb8Var.q0;
        hxb.h(i, sb8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        hxb.X(textView, jwb.G6, sb8Var.getResourceProvider());
        boolean z = lb8Var.n0;
        boolean z2 = sb8Var.a;
        if (z) {
            textView.setText(jh6.M0(z2 ? 2131752272 : 2131743304, null));
        } else {
            textView.setText(jh6.M0(z2 ? 2131752285 : 2131743307, null));
        }
        addView(textView, b1f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new nm(am.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        bi7 bi7Var;
        ai7 d;
        int i2;
        ewb ewbVar;
        ewb ewbVar2;
        ewb ewbVar3;
        ewb ewbVar4;
        lb8 lb8Var = this.d;
        sb8 sb8Var = lb8Var.q0;
        int i3 = lb8Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return sb8Var.getThemedColor(jwb.r8[i3]);
            }
            if (lb8Var.n0) {
                i2 = ((e) sb8Var).currentAccount;
                bi7Var = li7.s1(i2).H3;
            } else {
                i = ((e) sb8Var).currentAccount;
                bi7Var = li7.s1(i).I3;
            }
            return (bi7Var == null || (d = bi7Var.d(lb8Var.h)) == null) ? sb8Var.getThemedColor(jwb.r8[0]) : d.f();
        }
        int i4 = jwb.s8;
        if (am.B(sb8Var.getThemedColor(i4)) > 0.8f) {
            int i5 = jwb.n6;
            ewbVar4 = ((e) sb8Var).resourceProvider;
            return jwb.w0(i5, ewbVar4);
        }
        if (am.B(sb8Var.getThemedColor(i4)) < 0.2f) {
            int i6 = jwb.A8;
            ewbVar3 = ((e) sb8Var).resourceProvider;
            return jwb.r1(0.5f, jwb.w0(i6, ewbVar3));
        }
        int i7 = jwb.d6;
        ewbVar = ((e) sb8Var).resourceProvider;
        int w0 = jwb.w0(i7, ewbVar);
        ewbVar2 = ((e) sb8Var).resourceProvider;
        return jwb.v(w0, jwb.r1(0.7f, sb8.A0(jwb.w0(i4, ewbVar2))));
    }

    public final void b(boolean z) {
        lb8 lb8Var = this.d;
        long j = lb8Var.n;
        nm nmVar = this.c;
        if (j != 0) {
            nmVar.j(j, z);
            this.b = null;
        } else {
            nmVar.g(null, z);
            if (this.b == null) {
                this.b = new ysb(jh6.M0(lb8Var.q0.a ? 2131752271 : 2131743303, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = jh6.a0;
        nm nmVar = this.c;
        int M = z ? am.M(21.0f) : (getWidth() - nmVar.s) - am.M(21.0f);
        int height = getHeight();
        int i = nmVar.s;
        int i2 = nmVar.s;
        nmVar.setBounds(M, (height - i) / 2, jh6.a0 ? am.M(21.0f) + i2 : getWidth() - am.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        nm nmVar = this.c;
        nmVar.k(valueOf);
        ysb ysbVar = this.b;
        if (ysbVar != null) {
            ysbVar.c((getMeasuredWidth() - this.b.j()) - am.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(jwb.q6), canvas);
        } else {
            nmVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), TLObject.FLAG_30));
    }

    @Override // bwb
    public final void updateColors() {
        sb8 sb8Var = this.d.q0;
        setBackgroundColor(sb8Var.getThemedColor(jwb.d6));
        this.a.setTextColor(sb8Var.getThemedColor(jwb.G6));
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
