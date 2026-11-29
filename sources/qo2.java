// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qo2 extends nz0 {
    public ncc S1;
    public boolean T1;
    public final FrameLayout U1;
    public final boolean V1;
    public final boolean W1;
    public int X1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qo2(Context context, TLRPC.Chat chat, long j, rfc rfcVar) {
        super((wqb) null, context, false);
        rx8 rx8Var;
        int i;
        int i2;
        rx8 rx8Var2;
        TLRPC.User Y1 = ye7.t1(this.a).Y1(Long.valueOf(j));
        TLRPC.Chat N0 = ye7.t1(this.a).N0(Long.valueOf(-j));
        this.W1 = nec.v(Y1);
        this.V1 = de2.V(N0);
        this.F1 = false;
        this.E1 = hm.L(12.0f);
        this.o1.setTitle(K0());
        u0(brb.a7);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.setPadding(0, hm.L(3.0f), 0, hm.L(3.0f));
        frameLayout.setLayoutParams(new ja9(-1, -2));
        rx8 rx8Var3 = new rx8(context, null);
        if (N0 != null) {
            rx8Var = rx8Var3;
            i = -1;
            rx8Var.z(N0, null, N0.title, nd6.H(' ', "Members", N0.participants_count), false, false);
        } else {
            rx8Var = rx8Var3;
            i = -1;
            if (Y1 != null) {
                i2 = -1;
                rx8Var2 = rx8Var;
                rx8Var2.z(Y1, null, fh3.l(Y1), nd6.M0(2131753117, null), false, false);
                frameLayout.addView(rx8Var2, dve.c(-2.0f, i2));
                u99 u99Var = this.n1;
                int i3 = this.u0;
                u99Var.setPadding(i3, 0, i3, hm.L(64.0f) + hm.n);
                this.n1.t1();
                this.n1.setClipToPadding(false);
                this.n1.setOnItemClickListener(new u(this, (byte) 16));
                c61 c61Var = new c61(this.J0, context, true);
                if (chat == null) {
                    c61Var.setText(nd6.M0(de2.w(27, chat) ? 2131751907 : 2131751904, null));
                } else {
                    c61Var.setText(nd6.M0(2131751872, null));
                }
                c61Var.f();
                c61Var.setOnClickListener(new c0(this, rfcVar, chat, (byte) 25));
                this.b.addView(c61Var, dve.f(48.0f, -1, 80, hm.L(12.0f) + this.u0, 0, hm.L(12.0f) + this.u0, hm.L(12.0f) + hm.n));
                this.S1.O(false);
            }
        }
        i2 = i;
        rx8Var2 = rx8Var;
        frameLayout.addView(rx8Var2, dve.c(-2.0f, i2));
        u99 u99Var2 = this.n1;
        int i32 = this.u0;
        u99Var2.setPadding(i32, 0, i32, hm.L(64.0f) + hm.n);
        this.n1.t1();
        this.n1.setClipToPadding(false);
        this.n1.setOnItemClickListener(new u(this, (byte) 16));
        c61 c61Var2 = new c61(this.J0, context, true);
        if (chat == null) {
        }
        c61Var2.f();
        c61Var2.setOnClickListener(new c0(this, rfcVar, chat, (byte) 25));
        this.b.addView(c61Var2, dve.f(48.0f, -1, 80, hm.L(12.0f) + this.u0, 0, hm.L(12.0f) + this.u0, hm.L(12.0f) + hm.n));
        this.S1.O(false);
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.a, 0, false, new q92(this, (byte) 7), this.J0);
        this.S1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override // nz0
    public final CharSequence K0() {
        return nd6.M0(this.W1 ? 2131751915 : 2131751910, null);
    }

    public final void Z0(rfc rfcVar, boolean z, boolean z2) {
        if (z2 && !z && !this.W1) {
            jk.M(getContext(), this.J0, nd6.M0(2131751903, null), nd6.M0(this.V1 ? 2131751906 : 2131751905, null), nd6.M0(2131754479, null), new ec7((Object) this, (Object) rfcVar, z, (byte) 15)).show();
        } else {
            rfcVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void a1(boolean z) {
        boolean z2;
        if (this.T1 != z) {
            this.T1 = z;
            int i = this.X1 + 1;
            u99 u99Var = this.n1;
            View W0 = u99Var.W0(i);
            if (W0 instanceof w49) {
                ((w49) W0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View W02 = u99Var.W0(this.X1 + 2);
            if (W02 instanceof w49) {
                ((w49) W02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.S1.O(true);
            }
        }
    }
}
