// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b66 extends FrameLayout implements ypd {
    public final vg0 a;
    public final j4b b;
    public final j4b c;
    public final je0 d;
    public final vk2 e;
    public xz2 f;
    public CharSequence h;
    public int n;

    public b66(Context context, boolean z) {
        super(context);
        this.d = new je0((bqd) null);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(23.0f));
        addView(vg0Var, hyg.d(46, 46.0f, (oo6.a0 ? 5 : 3) | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = oo6.a0;
        addView(linearLayout, hyg.d(-1, -1.0f, q28.D1, z2 ? 0 : 72, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, hyg.l(1.0f, 0, 58));
        j4b j4bVar = new j4b(context);
        this.b = j4bVar;
        hrd.W(j4bVar, fqd.A6, null);
        j4bVar.setTypeface(an.o());
        j4bVar.setTextSize(15);
        j4bVar.setGravity((oo6.a0 ? 5 : 3) | 48);
        frameLayout.addView(j4bVar, hyg.d(-1, 20.0f, (oo6.a0 ? 5 : 3) | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        j4b j4bVar2 = new j4b(context);
        this.c = j4bVar2;
        j4bVar2.setTextSize(13);
        j4bVar2.setGravity((oo6.a0 ? 5 : 3) | 48);
        frameLayout.addView(j4bVar2, hyg.d(-1, 20.0f, (oo6.a0 ? 5 : 3) | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            vk2 vk2Var = new vk2(21, null, context);
            this.e = vk2Var;
            vk2Var.b(-1, fqd.X5, fqd.e7);
            vk2Var.setDrawUnchecked(false);
            vk2Var.setDrawBackgroundAsArc(3);
            boolean z3 = oo6.a0;
            addView(vk2Var, hyg.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 40.0f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        ic9 ic9Var = new ic9(context);
        ic9Var.setText(oo6.M0(2131748816, null));
        ic9Var.setTextSize(1, 14.0f);
        hrd.X(ic9Var, fqd.Bi, null);
        ic9Var.setProgressColor(fqd.v0(null, fqd.wi, false));
        int i = fqd.Ql;
        f3a e = xpd.e(fqd.v0(null, i, false), 16.0f);
        drd M = hrd.M(i);
        drd e2 = hrd.e(i);
        ic9Var.setBackground(e);
        hrd.j(ic9Var, e, M, e2, null);
        ic9Var.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        linearLayout.addView(ic9Var, hyg.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        ic9Var.setOnClickListener(new s75(this, (byte) 17));
    }

    public final void a(xz2 xz2Var, CharSequence charSequence) {
        this.f = xz2Var;
        this.h = charSequence;
        if (xz2Var == null) {
            return;
        }
        long j = xz2Var.a;
        String str = xz2Var.i;
        String str2 = xz2Var.j;
        je0 je0Var = this.d;
        je0Var.j(j, str, str2, null);
        CharSequence charSequence2 = this.h;
        j4b j4bVar = this.b;
        if (charSequence2 != null) {
            j4bVar.l(charSequence2, true);
        } else {
            xz2 xz2Var2 = this.f;
            j4bVar.l(a03.m(0, xz2Var2.i, xz2Var2.j), false);
        }
        int i = fqd.s6;
        Integer valueOf = Integer.valueOf(i);
        j4b j4bVar2 = this.c;
        j4bVar2.setTag(valueOf);
        hrd.W(j4bVar2, i, null);
        xz2 xz2Var3 = this.f;
        int i2 = xz2Var3.l;
        if (i2 > 0) {
            j4bVar2.l(oo6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            j4bVar2.l((CharSequence) xz2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(je0Var);
    }

    public xz2 getContact() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // ypd
    public final void updateColors() {
        try {
            int v0 = (((((((((((((fqd.v0(null, fqd.D7, false) * 31) + fqd.v0(null, fqd.I7, false)) * 31) + fqd.v0(null, fqd.J7, false)) * 31) + fqd.v0(null, fqd.K7, false)) * 31) + fqd.v0(null, fqd.L7, false)) * 31) + fqd.v0(null, fqd.M7, false)) * 31) + fqd.v0(null, fqd.N7, false)) * 31) + fqd.v0(null, fqd.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                vg0 vg0Var = this.a;
                if (vg0Var != null) {
                    vg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
