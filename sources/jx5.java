// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jx5 extends FrameLayout implements ptb {
    public final bf0 a;
    public final ura b;
    public final ura c;
    public final pc0 d;
    public final ei2 e;
    public gx2 f;
    public CharSequence h;
    public int n;

    public jx5(Context context, boolean z) {
        super(context);
        this.d = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(23.0f));
        addView(bf0Var, sye.d(46, 46.0f, (qf6.a0 ? 5 : 3) | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = qf6.a0;
        addView(linearLayout, sye.d(-1, -1.0f, es7.D1, z2 ? 0 : 72, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, sye.l(1.0f, 0, 58));
        ura uraVar = new ura(context);
        this.b = uraVar;
        uub.W(uraVar, wtb.G6, null);
        uraVar.setTypeface(pl.o());
        uraVar.setTextSize(15);
        uraVar.setGravity((qf6.a0 ? 5 : 3) | 48);
        frameLayout.addView(uraVar, sye.d(-1, 20.0f, (qf6.a0 ? 5 : 3) | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        ura uraVar2 = new ura(context);
        this.c = uraVar2;
        uraVar2.setTextSize(13);
        uraVar2.setGravity((qf6.a0 ? 5 : 3) | 48);
        frameLayout.addView(uraVar2, sye.d(-1, 20.0f, (qf6.a0 ? 5 : 3) | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            ei2 ei2Var = new ei2(21, null, context);
            this.e = ei2Var;
            ei2Var.b(-1, wtb.d6, wtb.k7);
            ei2Var.setDrawUnchecked(false);
            ei2Var.setDrawBackgroundAsArc(3);
            boolean z3 = qf6.a0;
            addView(ei2Var, sye.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 40.0f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        e19 e19Var = new e19(context);
        e19Var.setText(qf6.M0(2131748920, null));
        e19Var.setTextSize(1, 14.0f);
        uub.X(e19Var, wtb.Ji, null);
        e19Var.setProgressColor(wtb.w0(null, wtb.Ei, false));
        int i = wtb.Yl;
        fg0 e = otb.e(wtb.w0(null, i, false), 16.0f);
        qub M = uub.M(i);
        qub e2 = uub.e(i);
        e19Var.setBackground(e);
        uub.j(e19Var, e, M, e2, null);
        e19Var.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        linearLayout.addView(e19Var, sye.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        e19Var.setOnClickListener(new oe5(this, (byte) 11));
    }

    public final void a(gx2 gx2Var, CharSequence charSequence) {
        this.f = gx2Var;
        this.h = charSequence;
        if (gx2Var == null) {
            return;
        }
        long j = gx2Var.a;
        String str = gx2Var.i;
        String str2 = gx2Var.j;
        pc0 pc0Var = this.d;
        pc0Var.j(j, str, str2, null);
        CharSequence charSequence2 = this.h;
        ura uraVar = this.b;
        if (charSequence2 != null) {
            uraVar.l(charSequence2, true);
        } else {
            gx2 gx2Var2 = this.f;
            uraVar.l(jx2.m(0, gx2Var2.i, gx2Var2.j), false);
        }
        int i = wtb.y6;
        Integer valueOf = Integer.valueOf(i);
        ura uraVar2 = this.c;
        uraVar2.setTag(valueOf);
        uub.W(uraVar2, i, null);
        gx2 gx2Var3 = this.f;
        int i2 = gx2Var3.l;
        if (i2 > 0) {
            uraVar2.l(qf6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            uraVar2.l((CharSequence) gx2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(pc0Var);
    }

    public gx2 getContact() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // ptb
    public final void updateColors() {
        try {
            int w0 = (((((((((((((wtb.w0(null, wtb.J7, false) * 31) + wtb.w0(null, wtb.O7, false)) * 31) + wtb.w0(null, wtb.P7, false)) * 31) + wtb.w0(null, wtb.Q7, false)) * 31) + wtb.w0(null, wtb.R7, false)) * 31) + wtb.w0(null, wtb.S7, false)) * 31) + wtb.w0(null, wtb.T7, false)) * 31) + wtb.w0(null, wtb.U7, false);
            if (w0 != this.n) {
                this.n = w0;
                bf0 bf0Var = this.a;
                if (bf0Var != null) {
                    bf0Var.invalidate();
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
