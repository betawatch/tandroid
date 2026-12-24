// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class tp2 extends sz0 {
    public jmc O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tp2(Context context, TLRPC.Chat chat, long j, cqc cqcVar) {
        super(2, 0, (k0c) null, context, false);
        d69 d69Var;
        int i;
        int i2;
        d69 d69Var2;
        TLRPC.User Z1 = pk7.u1(this.a).Z1(Long.valueOf(j));
        TLRPC.Chat M0 = pk7.u1(this.a).M0(Long.valueOf(-j));
        this.S1 = moc.v(Z1);
        this.R1 = bf2.V(M0);
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        this.k1.setTitle(F0());
        q0(p0c.U6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        frameLayout.setPadding(0, bm.M(3.0f), 0, bm.M(3.0f));
        frameLayout.setLayoutParams(new oi9(-1, -2));
        d69 d69Var3 = new d69(context, null);
        if (M0 != null) {
            d69Var = d69Var3;
            i = -1;
            d69Var.x(M0, null, M0.title, wi6.H(' ', "Members", M0.participants_count), false, false);
        } else {
            d69Var = d69Var3;
            i = -1;
            if (Z1 != null) {
                i2 = -1;
                d69Var2 = d69Var;
                d69Var2.x(Z1, null, qi3.l(Z1), wi6.M0(2131753143, null), false, false);
                frameLayout.addView(d69Var2, n6f.c(-2.0f, i2));
                bi9 bi9Var = this.j1;
                int i3 = this.s0;
                bi9Var.setPadding(i3, 0, i3, bm.M(64.0f) + bm.n);
                this.j1.z1();
                this.j1.setClipToPadding(false);
                this.j1.setOnItemClickListener(new u(this, (byte) 15));
                l61 l61Var = new l61(this.H0, context, true);
                if (chat == null) {
                    l61Var.setText(wi6.M0(bf2.w(27, chat) ? 2131751930 : 2131751927, null));
                } else {
                    l61Var.setText(wi6.M0(2131751895, null));
                }
                l61Var.f();
                l61Var.setOnClickListener(new c0(this, cqcVar, chat, (byte) 25));
                this.b.addView(l61Var, n6f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(12.0f) + bm.n));
                this.O1.O(false);
            }
        }
        i2 = i;
        d69Var2 = d69Var;
        frameLayout.addView(d69Var2, n6f.c(-2.0f, i2));
        bi9 bi9Var2 = this.j1;
        int i32 = this.s0;
        bi9Var2.setPadding(i32, 0, i32, bm.M(64.0f) + bm.n);
        this.j1.z1();
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new u(this, (byte) 15));
        l61 l61Var2 = new l61(this.H0, context, true);
        if (chat == null) {
        }
        l61Var2.f();
        l61Var2.setOnClickListener(new c0(this, cqcVar, chat, (byte) 25));
        this.b.addView(l61Var2, n6f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(12.0f) + bm.n));
        this.O1.O(false);
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, false, new ka2(this, (byte) 7), this.H0);
        this.O1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override // sz0
    public final CharSequence F0() {
        return wi6.M0(this.S1 ? 2131751938 : 2131751933, null);
    }

    public final void U0(cqc cqcVar, boolean z, boolean z2) {
        if (z2 && !z && !this.S1) {
            dk.M(getContext(), this.H0, wi6.M0(2131751926, null), wi6.M0(this.R1 ? 2131751929 : 2131751928, null), wi6.M0(2131754479, null), new vh7((Object) this, (Object) cqcVar, z, (byte) 15)).show();
        } else {
            cqcVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            int i = this.T1 + 1;
            bi9 bi9Var = this.j1;
            View b1 = bi9Var.b1(i);
            if (b1 instanceof id9) {
                ((id9) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = bi9Var.b1(this.T1 + 2);
            if (b12 instanceof id9) {
                ((id9) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
