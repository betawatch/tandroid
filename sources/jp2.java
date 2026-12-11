// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jp2 extends wz0 {
    public rhc O1;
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
    public jp2(Context context, TLRPC.Chat chat, long j, xkc xkcVar) {
        super((ewb) null, context, false);
        b39 b39Var;
        int i;
        int i2;
        b39 b39Var2;
        TLRPC.User X1 = li7.s1(this.a).X1(Long.valueOf(j));
        TLRPC.Chat M0 = li7.s1(this.a).M0(Long.valueOf(-j));
        this.S1 = rjc.v(X1);
        this.R1 = ve2.V(M0);
        this.B1 = false;
        this.A1 = am.M(12.0f);
        this.k1.setTitle(E0());
        p0(jwb.a7);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        frameLayout.setPadding(0, am.M(3.0f), 0, am.M(3.0f));
        frameLayout.setLayoutParams(new lf9(-1, -2));
        b39 b39Var3 = new b39(context, null);
        if (M0 != null) {
            b39Var = b39Var3;
            i = -1;
            b39Var.x(M0, null, M0.title, jh6.H(' ', "Members", M0.participants_count), false, false);
        } else {
            b39Var = b39Var3;
            i = -1;
            if (X1 != null) {
                i2 = -1;
                b39Var2 = b39Var;
                b39Var2.x(X1, null, fi3.l(X1), jh6.M0(2131753143, null), false, false);
                frameLayout.addView(b39Var2, b1f.c(-2.0f, i2));
                ye9 ye9Var = this.j1;
                int i3 = this.s0;
                ye9Var.setPadding(i3, 0, i3, am.M(64.0f) + am.n);
                this.j1.y1();
                this.j1.setClipToPadding(false);
                this.j1.setOnItemClickListener(new u(this, (byte) 15));
                l61 l61Var = new l61(this.H0, context, true);
                if (chat == null) {
                    l61Var.setText(jh6.M0(ve2.w(27, chat) ? 2131751933 : 2131751930, null));
                } else {
                    l61Var.setText(jh6.M0(2131751898, null));
                }
                l61Var.f();
                l61Var.setOnClickListener(new c0(this, xkcVar, chat, (byte) 25));
                this.b.addView(l61Var, b1f.f(48.0f, -1, 80, am.M(12.0f) + this.s0, 0, am.M(12.0f) + this.s0, am.M(12.0f) + am.n));
                this.O1.O(false);
            }
        }
        i2 = i;
        b39Var2 = b39Var;
        frameLayout.addView(b39Var2, b1f.c(-2.0f, i2));
        ye9 ye9Var2 = this.j1;
        int i32 = this.s0;
        ye9Var2.setPadding(i32, 0, i32, am.M(64.0f) + am.n);
        this.j1.y1();
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new u(this, (byte) 15));
        l61 l61Var2 = new l61(this.H0, context, true);
        if (chat == null) {
        }
        l61Var2.f();
        l61Var2.setOnClickListener(new c0(this, xkcVar, chat, (byte) 25));
        this.b.addView(l61Var2, b1f.f(48.0f, -1, 80, am.M(12.0f) + this.s0, 0, am.M(12.0f) + this.s0, am.M(12.0f) + am.n));
        this.O1.O(false);
    }

    @Override // wz0
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.a, 0, false, new ia2(this, (byte) 7), this.H0);
        this.O1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return jh6.M0(this.S1 ? 2131751941 : 2131751936, null);
    }

    public final void T0(xkc xkcVar, boolean z, boolean z2) {
        if (z2 && !z && !this.S1) {
            ck.M(getContext(), this.H0, jh6.M0(2131751929, null), jh6.M0(this.R1 ? 2131751932 : 2131751931, null), jh6.M0(2131754479, null), new pf7((Object) this, (Object) xkcVar, z, (byte) 15)).show();
        } else {
            xkcVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            int i = this.T1 + 1;
            ye9 ye9Var = this.j1;
            View Z0 = ye9Var.Z0(i);
            if (Z0 instanceof fa9) {
                ((fa9) Z0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Z02 = ye9Var.Z0(this.T1 + 2);
            if (Z02 instanceof fa9) {
                ((fa9) Z02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
