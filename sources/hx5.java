// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hx5 extends FrameLayout implements otb {
    public final af0 a;
    public final tra b;
    public final tra c;
    public final oc0 d;
    public final di2 e;
    public fx2 f;
    public CharSequence h;
    public int n;

    public hx5(Context context, boolean z) {
        super(context);
        this.d = new oc0((rtb) null);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(23.0f));
        addView(af0Var, sye.d(46, 46.0f, (of6.a0 ? 5 : 3) | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = of6.a0;
        addView(linearLayout, sye.d(-1, -1.0f, ds7.D1, z2 ? 0 : 72, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, sye.l(1.0f, 0, 58));
        tra traVar = new tra(context);
        this.b = traVar;
        uub.W(traVar, wtb.G6, null);
        traVar.setTypeface(ol.o());
        traVar.setTextSize(15);
        traVar.setGravity((of6.a0 ? 5 : 3) | 48);
        frameLayout.addView(traVar, sye.d(-1, 20.0f, (of6.a0 ? 5 : 3) | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        tra traVar2 = new tra(context);
        this.c = traVar2;
        traVar2.setTextSize(13);
        traVar2.setGravity((of6.a0 ? 5 : 3) | 48);
        frameLayout.addView(traVar2, sye.d(-1, 20.0f, (of6.a0 ? 5 : 3) | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            di2 di2Var = new di2(21, null, context);
            this.e = di2Var;
            di2Var.b(-1, wtb.d6, wtb.k7);
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(3);
            boolean z3 = of6.a0;
            addView(di2Var, sye.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 40.0f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        d19 d19Var = new d19(context);
        d19Var.setText(of6.M0(2131748920, null));
        d19Var.setTextSize(1, 14.0f);
        uub.X(d19Var, wtb.Ji, null);
        d19Var.setProgressColor(wtb.w0(null, wtb.Ei, false));
        int i = wtb.Yl;
        eg0 e = ntb.e(wtb.w0(null, i, false), 16.0f);
        qub M = uub.M(i);
        qub e2 = uub.e(i);
        d19Var.setBackground(e);
        uub.j(d19Var, e, M, e2, null);
        d19Var.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        linearLayout.addView(d19Var, sye.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        d19Var.setOnClickListener(new me5(this, (byte) 11));
    }

    public final void a(fx2 fx2Var, CharSequence charSequence) {
        this.f = fx2Var;
        this.h = charSequence;
        if (fx2Var == null) {
            return;
        }
        long j = fx2Var.a;
        String str = fx2Var.i;
        String str2 = fx2Var.j;
        oc0 oc0Var = this.d;
        oc0Var.j(j, str, str2, null);
        CharSequence charSequence2 = this.h;
        tra traVar = this.b;
        if (charSequence2 != null) {
            traVar.l(charSequence2, true);
        } else {
            fx2 fx2Var2 = this.f;
            traVar.l(ix2.m(0, fx2Var2.i, fx2Var2.j), false);
        }
        int i = wtb.y6;
        Integer valueOf = Integer.valueOf(i);
        tra traVar2 = this.c;
        traVar2.setTag(valueOf);
        uub.W(traVar2, i, null);
        fx2 fx2Var3 = this.f;
        int i2 = fx2Var3.l;
        if (i2 > 0) {
            traVar2.l(of6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            traVar2.l((CharSequence) fx2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(oc0Var);
    }

    public fx2 getContact() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // otb
    public final void updateColors() {
        try {
            int w0 = (((((((((((((wtb.w0(null, wtb.J7, false) * 31) + wtb.w0(null, wtb.O7, false)) * 31) + wtb.w0(null, wtb.P7, false)) * 31) + wtb.w0(null, wtb.Q7, false)) * 31) + wtb.w0(null, wtb.R7, false)) * 31) + wtb.w0(null, wtb.S7, false)) * 31) + wtb.w0(null, wtb.T7, false)) * 31) + wtb.w0(null, wtb.U7, false);
            if (w0 != this.n) {
                this.n = w0;
                af0 af0Var = this.a;
                if (af0Var != null) {
                    af0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
