// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class j88 extends FrameLayout implements xsb {
    public final TextView a;
    public upb b;
    public final tl c;
    public final /* synthetic */ k88 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j88(k88 k88Var, Context context) {
        super(context);
        this.d = k88Var;
        int i = etb.d6;
        r88 r88Var = k88Var.q0;
        cub.h(i, r88Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        cub.X(textView, etb.G6, r88Var.getResourceProvider());
        boolean z = k88Var.n0;
        boolean z2 = r88Var.a;
        if (z) {
            textView.setText(ue6.M0(z2 ? 2131752270 : 2131743372, null));
        } else {
            textView.setText(ue6.M0(z2 ? 2131752283 : 2131743375, null));
        }
        addView(textView, vxe.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new tl(gl.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        wf7 wf7Var;
        vf7 d;
        int i2;
        atb atbVar;
        atb atbVar2;
        atb atbVar3;
        atb atbVar4;
        k88 k88Var = this.d;
        r88 r88Var = k88Var.q0;
        int i3 = k88Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return r88Var.getThemedColor(etb.r8[i3]);
            }
            if (k88Var.n0) {
                i2 = ((e) r88Var).currentAccount;
                wf7Var = fg7.s1(i2).F3;
            } else {
                i = ((e) r88Var).currentAccount;
                wf7Var = fg7.s1(i).G3;
            }
            return (wf7Var == null || (d = wf7Var.d(k88Var.h)) == null) ? r88Var.getThemedColor(etb.r8[0]) : d.f();
        }
        int i4 = etb.s8;
        if (gl.B(r88Var.getThemedColor(i4)) > 0.8f) {
            int i5 = etb.n6;
            atbVar4 = ((e) r88Var).resourceProvider;
            return etb.v0(i5, atbVar4);
        }
        if (gl.B(r88Var.getThemedColor(i4)) < 0.2f) {
            int i6 = etb.A8;
            atbVar3 = ((e) r88Var).resourceProvider;
            return etb.p1(0.5f, etb.v0(i6, atbVar3));
        }
        int i7 = etb.d6;
        atbVar = ((e) r88Var).resourceProvider;
        int v0 = etb.v0(i7, atbVar);
        atbVar2 = ((e) r88Var).resourceProvider;
        return etb.v(v0, etb.p1(0.7f, r88.z0(etb.v0(i4, atbVar2))));
    }

    public final void b(boolean z) {
        k88 k88Var = this.d;
        long j = k88Var.n;
        tl tlVar = this.c;
        if (j != 0) {
            tlVar.j(j, z);
            this.b = null;
        } else {
            tlVar.g(null, z);
            if (this.b == null) {
                this.b = new upb(ue6.M0(k88Var.q0.a ? 2131752269 : 2131743371, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = ue6.a0;
        tl tlVar = this.c;
        int M = z ? gl.M(21.0f) : (getWidth() - tlVar.s) - gl.M(21.0f);
        int height = getHeight();
        int i = tlVar.s;
        int i2 = tlVar.s;
        tlVar.setBounds(M, (height - i) / 2, ue6.a0 ? gl.M(21.0f) + i2 : getWidth() - gl.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        tl tlVar = this.c;
        tlVar.k(valueOf);
        upb upbVar = this.b;
        if (upbVar != null) {
            upbVar.c((getMeasuredWidth() - this.b.j()) - gl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(etb.q6), canvas);
        } else {
            tlVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
    }

    @Override // xsb
    public final void updateColors() {
        r88 r88Var = this.d.q0;
        setBackgroundColor(r88Var.getThemedColor(etb.d6));
        this.a.setTextColor(r88Var.getThemedColor(etb.G6));
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
