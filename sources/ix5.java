// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ix5 extends FrameLayout implements ptb {
    public final af0 a;
    public final ura b;
    public final ura c;
    public final oc0 d;
    public final di2 e;
    public fx2 f;
    public CharSequence h;
    public int n;

    public ix5(Context context, boolean z) {
        super(context);
        this.d = new oc0((stb) null);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(23.0f));
        addView(af0Var, tye.d(46, 46.0f, (pf6.a0 ? 5 : 3) | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = pf6.a0;
        addView(linearLayout, tye.d(-1, -1.0f, es7.D1, z2 ? 0 : 72, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, tye.l(1.0f, 0, 58));
        ura uraVar = new ura(context);
        this.b = uraVar;
        vub.W(uraVar, xtb.G6, null);
        uraVar.setTypeface(ol.o());
        uraVar.setTextSize(15);
        uraVar.setGravity((pf6.a0 ? 5 : 3) | 48);
        frameLayout.addView(uraVar, tye.d(-1, 20.0f, (pf6.a0 ? 5 : 3) | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        ura uraVar2 = new ura(context);
        this.c = uraVar2;
        uraVar2.setTextSize(13);
        uraVar2.setGravity((pf6.a0 ? 5 : 3) | 48);
        frameLayout.addView(uraVar2, tye.d(-1, 20.0f, (pf6.a0 ? 5 : 3) | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            di2 di2Var = new di2(21, null, context);
            this.e = di2Var;
            di2Var.b(-1, xtb.d6, xtb.k7);
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(3);
            boolean z3 = pf6.a0;
            addView(di2Var, tye.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 40.0f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        e19 e19Var = new e19(context);
        e19Var.setText(pf6.M0(2131748920, null));
        e19Var.setTextSize(1, 14.0f);
        vub.X(e19Var, xtb.Ji, null);
        e19Var.setProgressColor(xtb.w0(null, xtb.Ei, false));
        int i = xtb.Yl;
        eg0 e = otb.e(xtb.w0(null, i, false), 16.0f);
        rub M = vub.M(i);
        rub e2 = vub.e(i);
        e19Var.setBackground(e);
        vub.j(e19Var, e, M, e2, null);
        e19Var.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        linearLayout.addView(e19Var, tye.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        e19Var.setOnClickListener(new ne5(this, (byte) 11));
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
        ura uraVar = this.b;
        if (charSequence2 != null) {
            uraVar.l(charSequence2, true);
        } else {
            fx2 fx2Var2 = this.f;
            uraVar.l(ix2.m(0, fx2Var2.i, fx2Var2.j), false);
        }
        int i = xtb.y6;
        Integer valueOf = Integer.valueOf(i);
        ura uraVar2 = this.c;
        uraVar2.setTag(valueOf);
        vub.W(uraVar2, i, null);
        fx2 fx2Var3 = this.f;
        int i2 = fx2Var3.l;
        if (i2 > 0) {
            uraVar2.l(pf6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            uraVar2.l((CharSequence) fx2Var3.e.get(0), false);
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

    @Override // ptb
    public final void updateColors() {
        try {
            int w0 = (((((((((((((xtb.w0(null, xtb.J7, false) * 31) + xtb.w0(null, xtb.O7, false)) * 31) + xtb.w0(null, xtb.P7, false)) * 31) + xtb.w0(null, xtb.Q7, false)) * 31) + xtb.w0(null, xtb.R7, false)) * 31) + xtb.w0(null, xtb.S7, false)) * 31) + xtb.w0(null, xtb.T7, false)) * 31) + xtb.w0(null, xtb.U7, false);
            if (w0 != this.n) {
                this.n = w0;
                af0 af0Var = this.a;
                if (af0Var != null) {
                    af0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
