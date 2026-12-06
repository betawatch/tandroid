// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ep2 extends rz0 {
    public hhc O1;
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
    public ep2(Context context, TLRPC.Chat chat, long j, mkc mkcVar) {
        super((nvb) null, context, false);
        c29 c29Var;
        int i;
        int i2;
        c29 c29Var2;
        TLRPC.User X1 = qh7.s1(this.a).X1(Long.valueOf(j));
        TLRPC.Chat M0 = qh7.s1(this.a).M0(Long.valueOf(-j));
        this.S1 = ijc.v(X1);
        this.R1 = se2.V(M0);
        this.B1 = false;
        this.A1 = ul.M(12.0f);
        this.k1.setTitle(E0());
        p0(svb.a7);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        frameLayout.setPadding(0, ul.M(3.0f), 0, ul.M(3.0f));
        frameLayout.setLayoutParams(new qe9(-1, -2));
        c29 c29Var3 = new c29(context, null);
        if (M0 != null) {
            c29Var = c29Var3;
            i = -1;
            c29Var.z(M0, null, M0.title, fg6.H(' ', "Members", M0.participants_count), false, false);
        } else {
            c29Var = c29Var3;
            i = -1;
            if (X1 != null) {
                i2 = -1;
                c29Var2 = c29Var;
                c29Var2.z(X1, null, ai3.l(X1), fg6.M0(2131753142, null), false, false);
                frameLayout.addView(c29Var2, n0f.c(-2.0f, i2));
                ce9 ce9Var = this.j1;
                int i3 = this.s0;
                ce9Var.setPadding(i3, 0, i3, ul.M(64.0f) + ul.n);
                this.j1.y1();
                this.j1.setClipToPadding(false);
                this.j1.setOnItemClickListener(new u(this, (byte) 15));
                g61 g61Var = new g61(this.H0, context, true);
                if (chat == null) {
                    g61Var.setText(fg6.M0(se2.w(27, chat) ? 2131751932 : 2131751929, null));
                } else {
                    g61Var.setText(fg6.M0(2131751897, null));
                }
                g61Var.f();
                g61Var.setOnClickListener(new c0(this, mkcVar, chat, (byte) 25));
                this.b.addView(g61Var, n0f.f(48.0f, -1, 80, ul.M(12.0f) + this.s0, 0, ul.M(12.0f) + this.s0, ul.M(12.0f) + ul.n));
                this.O1.O(false);
            }
        }
        i2 = i;
        c29Var2 = c29Var;
        frameLayout.addView(c29Var2, n0f.c(-2.0f, i2));
        ce9 ce9Var2 = this.j1;
        int i32 = this.s0;
        ce9Var2.setPadding(i32, 0, i32, ul.M(64.0f) + ul.n);
        this.j1.y1();
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new u(this, (byte) 15));
        g61 g61Var2 = new g61(this.H0, context, true);
        if (chat == null) {
        }
        g61Var2.f();
        g61Var2.setOnClickListener(new c0(this, mkcVar, chat, (byte) 25));
        this.b.addView(g61Var2, n0f.f(48.0f, -1, 80, ul.M(12.0f) + this.s0, 0, ul.M(12.0f) + this.s0, ul.M(12.0f) + ul.n));
        this.O1.O(false);
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.a, 0, false, new ga2(this, (byte) 7), this.H0);
        this.O1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override // rz0
    public final CharSequence E0() {
        return fg6.M0(this.S1 ? 2131751940 : 2131751935, null);
    }

    public final void T0(mkc mkcVar, boolean z, boolean z2) {
        if (z2 && !z && !this.S1) {
            xj.M(getContext(), this.H0, fg6.M0(2131751928, null), fg6.M0(this.R1 ? 2131751931 : 2131751930, null), fg6.M0(2131754479, null), new we7((Object) this, (Object) mkcVar, z, (byte) 15)).show();
        } else {
            mkcVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            int i = this.T1 + 1;
            ce9 ce9Var = this.j1;
            View Z0 = ce9Var.Z0(i);
            if (Z0 instanceof j99) {
                ((j99) Z0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Z02 = ce9Var.Z0(this.T1 + 2);
            if (Z02 instanceof j99) {
                ((j99) Z02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
