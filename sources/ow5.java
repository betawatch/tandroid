// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ow5 extends FrameLayout implements vsb {
    public final ne0 a;
    public final dra b;
    public final dra c;
    public final bc0 d;
    public final qh2 e;
    public mw2 f;
    public CharSequence h;
    public int n;

    public ow5(Context context, boolean z) {
        super(context);
        this.d = new bc0((ysb) null);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(23.0f));
        addView(ne0Var, uxe.d(46, 46.0f, (ve6.a0 ? 5 : 3) | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = ve6.a0;
        addView(linearLayout, uxe.d(-1, -1.0f, nr7.D1, z2 ? 0 : 72, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, uxe.l(1.0f, 0, 58));
        dra draVar = new dra(context);
        this.b = draVar;
        aub.W(draVar, ctb.G6, null);
        draVar.setTypeface(gl.o());
        draVar.setTextSize(15);
        draVar.setGravity((ve6.a0 ? 5 : 3) | 48);
        frameLayout.addView(draVar, uxe.d(-1, 20.0f, (ve6.a0 ? 5 : 3) | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        dra draVar2 = new dra(context);
        this.c = draVar2;
        draVar2.setTextSize(13);
        draVar2.setGravity((ve6.a0 ? 5 : 3) | 48);
        frameLayout.addView(draVar2, uxe.d(-1, 20.0f, (ve6.a0 ? 5 : 3) | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            qh2 qh2Var = new qh2(21, null, context);
            this.e = qh2Var;
            qh2Var.b(-1, ctb.d6, ctb.k7);
            qh2Var.setDrawUnchecked(false);
            qh2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ve6.a0;
            addView(qh2Var, uxe.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 40.0f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        m09 m09Var = new m09(context);
        m09Var.setText(ve6.M0(2131748920, null));
        m09Var.setTextSize(1, 14.0f);
        aub.X(m09Var, ctb.Ji, null);
        m09Var.setProgressColor(ctb.w0(null, ctb.Ei, false));
        int i = ctb.Yl;
        rf0 e = usb.e(ctb.w0(null, i, false), 16.0f);
        wtb M = aub.M(i);
        wtb e2 = aub.e(i);
        m09Var.setBackground(e);
        aub.j(m09Var, e, M, e2, null);
        m09Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        linearLayout.addView(m09Var, uxe.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        m09Var.setOnClickListener(new td5(this, (byte) 11));
    }

    public final void a(mw2 mw2Var, CharSequence charSequence) {
        this.f = mw2Var;
        this.h = charSequence;
        if (mw2Var == null) {
            return;
        }
        long j = mw2Var.a;
        String str = mw2Var.i;
        String str2 = mw2Var.j;
        bc0 bc0Var = this.d;
        bc0Var.j(j, str, str2, null);
        CharSequence charSequence2 = this.h;
        dra draVar = this.b;
        if (charSequence2 != null) {
            draVar.l(charSequence2, true);
        } else {
            mw2 mw2Var2 = this.f;
            draVar.l(pw2.m(0, mw2Var2.i, mw2Var2.j), false);
        }
        int i = ctb.y6;
        Integer valueOf = Integer.valueOf(i);
        dra draVar2 = this.c;
        draVar2.setTag(valueOf);
        aub.W(draVar2, i, null);
        mw2 mw2Var3 = this.f;
        int i2 = mw2Var3.l;
        if (i2 > 0) {
            draVar2.l(ve6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            draVar2.l((CharSequence) mw2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(bc0Var);
    }

    public mw2 getContact() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // vsb
    public final void updateColors() {
        try {
            int w0 = (((((((((((((ctb.w0(null, ctb.J7, false) * 31) + ctb.w0(null, ctb.O7, false)) * 31) + ctb.w0(null, ctb.P7, false)) * 31) + ctb.w0(null, ctb.Q7, false)) * 31) + ctb.w0(null, ctb.R7, false)) * 31) + ctb.w0(null, ctb.S7, false)) * 31) + ctb.w0(null, ctb.T7, false)) * 31) + ctb.w0(null, ctb.U7, false);
            if (w0 != this.n) {
                this.n = w0;
                ne0 ne0Var = this.a;
                if (ne0Var != null) {
                    ne0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
