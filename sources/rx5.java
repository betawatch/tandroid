// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rx5 extends FrameLayout implements evb {
    public final bf0 a;
    public final gta b;
    public final gta c;
    public final pc0 d;
    public final di2 e;
    public fx2 f;
    public CharSequence h;
    public int n;

    public rx5(Context context, boolean z) {
        super(context);
        this.d = new pc0((hvb) null);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(23.0f));
        addView(bf0Var, j0f.d(46, 46.0f, (ag6.a0 ? 5 : 3) | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = ag6.a0;
        addView(linearLayout, j0f.d(-1, -1.0f, rt7.D1, z2 ? 0 : 72, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, j0f.l(1.0f, 0, 58));
        gta gtaVar = new gta(context);
        this.b = gtaVar;
        jwb.W(gtaVar, lvb.G6, null);
        gtaVar.setTypeface(pl.o());
        gtaVar.setTextSize(15);
        gtaVar.setGravity((ag6.a0 ? 5 : 3) | 48);
        frameLayout.addView(gtaVar, j0f.d(-1, 20.0f, (ag6.a0 ? 5 : 3) | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        gta gtaVar2 = new gta(context);
        this.c = gtaVar2;
        gtaVar2.setTextSize(13);
        gtaVar2.setGravity((ag6.a0 ? 5 : 3) | 48);
        frameLayout.addView(gtaVar2, j0f.d(-1, 20.0f, (ag6.a0 ? 5 : 3) | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            di2 di2Var = new di2(21, null, context);
            this.e = di2Var;
            di2Var.b(-1, lvb.d6, lvb.k7);
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(3);
            boolean z3 = ag6.a0;
            addView(di2Var, j0f.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 40.0f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        l29 l29Var = new l29(context);
        l29Var.setText(ag6.M0(2131748920, null));
        l29Var.setTextSize(1, 14.0f);
        jwb.X(l29Var, lvb.Ji, null);
        l29Var.setProgressColor(lvb.w0(null, lvb.Ei, false));
        int i = lvb.Yl;
        fg0 e = dvb.e(lvb.w0(null, i, false), 16.0f);
        fwb M = jwb.M(i);
        fwb e2 = jwb.e(i);
        l29Var.setBackground(e);
        jwb.j(l29Var, e, M, e2, null);
        l29Var.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        linearLayout.addView(l29Var, j0f.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        l29Var.setOnClickListener(new ve5(this, (byte) 11));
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
        pc0 pc0Var = this.d;
        pc0Var.j(j, str, str2, null);
        CharSequence charSequence2 = this.h;
        gta gtaVar = this.b;
        if (charSequence2 != null) {
            gtaVar.l(charSequence2, true);
        } else {
            fx2 fx2Var2 = this.f;
            gtaVar.l(ix2.m(0, fx2Var2.i, fx2Var2.j), false);
        }
        int i = lvb.y6;
        Integer valueOf = Integer.valueOf(i);
        gta gtaVar2 = this.c;
        gtaVar2.setTag(valueOf);
        jwb.W(gtaVar2, i, null);
        fx2 fx2Var3 = this.f;
        int i2 = fx2Var3.l;
        if (i2 > 0) {
            gtaVar2.l(ag6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            gtaVar2.l((CharSequence) fx2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(pc0Var);
    }

    public fx2 getContact() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // evb
    public final void updateColors() {
        try {
            int w0 = (((((((((((((lvb.w0(null, lvb.J7, false) * 31) + lvb.w0(null, lvb.O7, false)) * 31) + lvb.w0(null, lvb.P7, false)) * 31) + lvb.w0(null, lvb.Q7, false)) * 31) + lvb.w0(null, lvb.R7, false)) * 31) + lvb.w0(null, lvb.S7, false)) * 31) + lvb.w0(null, lvb.T7, false)) * 31) + lvb.w0(null, lvb.U7, false);
            if (w0 != this.n) {
                this.n = w0;
                bf0 bf0Var = this.a;
                if (bf0Var != null) {
                    bf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
