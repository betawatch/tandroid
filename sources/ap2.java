// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ap2 extends mz0 {
    public lfc O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ap2(Context context, TLRPC.Chat chat, long j, qic qicVar) {
        super((stb) null, context, false);
        m09 m09Var;
        int i;
        int i2;
        m09 m09Var2;
        TLRPC.User X1 = ah7.s1(this.a).X1(Long.valueOf(j));
        TLRPC.Chat M0 = ah7.s1(this.a).M0(Long.valueOf(-j));
        this.S1 = mhc.v(X1);
        this.R1 = oe2.V(M0);
        this.B1 = false;
        this.A1 = pl.M(12.0f);
        this.k1.setTitle(E0());
        p0(wtb.a7);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        frameLayout.setPadding(0, pl.M(3.0f), 0, pl.M(3.0f));
        frameLayout.setLayoutParams(new bd9(-1, -2));
        m09 m09Var3 = new m09(context, null);
        if (M0 != null) {
            m09Var = m09Var3;
            i = -1;
            m09Var.y(M0, null, M0.title, qf6.H(' ', "Members", M0.participants_count), false, false);
        } else {
            m09Var = m09Var3;
            i = -1;
            if (X1 != null) {
                i2 = -1;
                m09Var2 = m09Var;
                m09Var2.y(X1, null, vh3.l(X1), qf6.M0(2131753141, null), false, false);
                frameLayout.addView(m09Var2, sye.c(-2.0f, i2));
                mc9 mc9Var = this.j1;
                int i3 = this.s0;
                mc9Var.setPadding(i3, 0, i3, pl.M(64.0f) + pl.n);
                this.j1.y1();
                this.j1.setClipToPadding(false);
                this.j1.setOnItemClickListener(new u(this, (byte) 15));
                b61 b61Var = new b61(this.H0, context, true);
                if (chat == null) {
                    b61Var.setText(qf6.M0(oe2.w(27, chat) ? 2131751931 : 2131751928, null));
                } else {
                    b61Var.setText(qf6.M0(2131751896, null));
                }
                b61Var.f();
                b61Var.setOnClickListener(new c0(this, qicVar, chat, (byte) 25));
                this.b.addView(b61Var, sye.f(48.0f, -1, 80, pl.M(12.0f) + this.s0, 0, pl.M(12.0f) + this.s0, pl.M(12.0f) + pl.n));
                this.O1.O(false);
            }
        }
        i2 = i;
        m09Var2 = m09Var;
        frameLayout.addView(m09Var2, sye.c(-2.0f, i2));
        mc9 mc9Var2 = this.j1;
        int i32 = this.s0;
        mc9Var2.setPadding(i32, 0, i32, pl.M(64.0f) + pl.n);
        this.j1.y1();
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new u(this, (byte) 15));
        b61 b61Var2 = new b61(this.H0, context, true);
        if (chat == null) {
        }
        b61Var2.f();
        b61Var2.setOnClickListener(new c0(this, qicVar, chat, (byte) 25));
        this.b.addView(b61Var2, sye.f(48.0f, -1, 80, pl.M(12.0f) + this.s0, 0, pl.M(12.0f) + this.s0, pl.M(12.0f) + pl.n));
        this.O1.O(false);
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, false, new ca2(this, (byte) 7), this.H0);
        this.O1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override // mz0
    public final CharSequence E0() {
        return qf6.M0(this.S1 ? 2131751939 : 2131751934, null);
    }

    public final void T0(qic qicVar, boolean z, boolean z2) {
        if (z2 && !z && !this.S1) {
            rj.M(getContext(), this.H0, qf6.M0(2131751927, null), qf6.M0(this.R1 ? 2131751930 : 2131751929, null), qf6.M0(2131754479, null), new ie7((Object) this, (Object) qicVar, z, (byte) 15)).show();
        } else {
            qicVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            int i = this.T1 + 1;
            mc9 mc9Var = this.j1;
            View Y0 = mc9Var.Y0(i);
            if (Y0 instanceof r79) {
                ((r79) Y0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Y02 = mc9Var.Y0(this.T1 + 2);
            if (Y02 instanceof r79) {
                ((r79) Y02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
