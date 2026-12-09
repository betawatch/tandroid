// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bz5 extends FrameLayout implements fwb {
    public final lf0 a;
    public final qua b;
    public final qua c;
    public final zc0 d;
    public final mi2 e;
    public px2 f;
    public CharSequence h;
    public int n;

    public bz5(Context context, boolean z) {
        super(context);
        this.d = new zc0((iwb) null);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(23.0f));
        addView(lf0Var, k1f.d(46, 46.0f, (kh6.a0 ? 5 : 3) | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = kh6.a0;
        addView(linearLayout, k1f.d(-1, -1.0f, dv7.D1, z2 ? 0 : 72, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, k1f.l(1.0f, 0, 58));
        qua quaVar = new qua(context);
        this.b = quaVar;
        lxb.W(quaVar, nwb.G6, null);
        quaVar.setTypeface(bm.o());
        quaVar.setTextSize(15);
        quaVar.setGravity((kh6.a0 ? 5 : 3) | 48);
        frameLayout.addView(quaVar, k1f.d(-1, 20.0f, (kh6.a0 ? 5 : 3) | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        qua quaVar2 = new qua(context);
        this.c = quaVar2;
        quaVar2.setTextSize(13);
        quaVar2.setGravity((kh6.a0 ? 5 : 3) | 48);
        frameLayout.addView(quaVar2, k1f.d(-1, 20.0f, (kh6.a0 ? 5 : 3) | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            mi2 mi2Var = new mi2(21, null, context);
            this.e = mi2Var;
            mi2Var.b(-1, nwb.d6, nwb.k7);
            mi2Var.setDrawUnchecked(false);
            mi2Var.setDrawBackgroundAsArc(3);
            boolean z3 = kh6.a0;
            addView(mi2Var, k1f.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 40.0f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        f49 f49Var = new f49(context);
        f49Var.setText(kh6.M0(2131748912, null));
        f49Var.setTextSize(1, 14.0f);
        lxb.X(f49Var, nwb.Hi, null);
        f49Var.setProgressColor(nwb.x0(null, nwb.Ci, false));
        int i = nwb.Wl;
        pg0 e = ewb.e(nwb.x0(null, i, false), 16.0f);
        hxb M = lxb.M(i);
        hxb e2 = lxb.e(i);
        f49Var.setBackground(e);
        lxb.j(f49Var, e, M, e2, null);
        f49Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        linearLayout.addView(f49Var, k1f.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        f49Var.setOnClickListener(new tf5(this, (byte) 13));
    }

    public final void a(px2 px2Var, CharSequence charSequence) {
        this.f = px2Var;
        this.h = charSequence;
        if (px2Var == null) {
            return;
        }
        long j = px2Var.a;
        String str = px2Var.i;
        String str2 = px2Var.j;
        zc0 zc0Var = this.d;
        zc0Var.j(j, str, str2, null);
        CharSequence charSequence2 = this.h;
        qua quaVar = this.b;
        if (charSequence2 != null) {
            quaVar.l(charSequence2, true);
        } else {
            px2 px2Var2 = this.f;
            quaVar.l(sx2.m(0, px2Var2.i, px2Var2.j), false);
        }
        int i = nwb.y6;
        Integer valueOf = Integer.valueOf(i);
        qua quaVar2 = this.c;
        quaVar2.setTag(valueOf);
        lxb.W(quaVar2, i, null);
        px2 px2Var3 = this.f;
        int i2 = px2Var3.l;
        if (i2 > 0) {
            quaVar2.l(kh6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            quaVar2.l((CharSequence) px2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(zc0Var);
    }

    public px2 getContact() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // fwb
    public final void updateColors() {
        try {
            int x0 = (((((((((((((nwb.x0(null, nwb.J7, false) * 31) + nwb.x0(null, nwb.O7, false)) * 31) + nwb.x0(null, nwb.P7, false)) * 31) + nwb.x0(null, nwb.Q7, false)) * 31) + nwb.x0(null, nwb.R7, false)) * 31) + nwb.x0(null, nwb.S7, false)) * 31) + nwb.x0(null, nwb.T7, false)) * 31) + nwb.x0(null, nwb.U7, false);
            if (x0 != this.n) {
                this.n = x0;
                lf0 lf0Var = this.a;
                if (lf0Var != null) {
                    lf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
