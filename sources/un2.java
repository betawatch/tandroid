// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class un2 extends oy0 {
    public jdc S1;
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
    public un2(Context context, TLRPC.Chat chat, long j, ngc ngcVar) {
        super((trb) null, context, false);
        qy8 qy8Var;
        int i;
        int i2;
        qy8 qy8Var2;
        TLRPC.User X1 = ef7.s1(this.a).X1(Long.valueOf(j));
        TLRPC.Chat M0 = ef7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = jfc.v(X1);
        this.V1 = gd2.V(M0);
        this.F1 = false;
        this.E1 = hl.M(12.0f);
        this.o1.setTitle(K0());
        u0(xrb.a7);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.setPadding(0, hl.M(3.0f), 0, hl.M(3.0f));
        frameLayout.setLayoutParams(new gb9(-1, -2));
        qy8 qy8Var3 = new qy8(context, null);
        if (M0 != null) {
            qy8Var = qy8Var3;
            i = -1;
            qy8Var.z(M0, null, M0.title, xd6.H(' ', "Members", M0.participants_count), false, false);
        } else {
            qy8Var = qy8Var3;
            i = -1;
            if (X1 != null) {
                i2 = -1;
                qy8Var2 = qy8Var;
                qy8Var2.z(X1, null, ig3.l(X1), xd6.M0(2131753141, null), false, false);
                frameLayout.addView(qy8Var2, rwe.c(-2.0f, i2));
                ra9 ra9Var = this.n1;
                int i3 = this.u0;
                ra9Var.setPadding(i3, 0, i3, hl.M(64.0f) + hl.n);
                this.n1.u1();
                this.n1.setClipToPadding(false);
                this.n1.setOnItemClickListener(new u(this, (byte) 15));
                d51 d51Var = new d51(this.J0, context, true);
                if (chat == null) {
                    d51Var.setText(xd6.M0(gd2.w(27, chat) ? 2131751931 : 2131751928, null));
                } else {
                    d51Var.setText(xd6.M0(2131751896, null));
                }
                d51Var.f();
                d51Var.setOnClickListener(new c0(this, ngcVar, chat, (byte) 25));
                this.b.addView(d51Var, rwe.f(48.0f, -1, 80, hl.M(12.0f) + this.u0, 0, hl.M(12.0f) + this.u0, hl.M(12.0f) + hl.n));
                this.S1.O(false);
            }
        }
        i2 = i;
        qy8Var2 = qy8Var;
        frameLayout.addView(qy8Var2, rwe.c(-2.0f, i2));
        ra9 ra9Var2 = this.n1;
        int i32 = this.u0;
        ra9Var2.setPadding(i32, 0, i32, hl.M(64.0f) + hl.n);
        this.n1.u1();
        this.n1.setClipToPadding(false);
        this.n1.setOnItemClickListener(new u(this, (byte) 15));
        d51 d51Var2 = new d51(this.J0, context, true);
        if (chat == null) {
        }
        d51Var2.f();
        d51Var2.setOnClickListener(new c0(this, ngcVar, chat, (byte) 25));
        this.b.addView(d51Var2, rwe.f(48.0f, -1, 80, hl.M(12.0f) + this.u0, 0, hl.M(12.0f) + this.u0, hl.M(12.0f) + hl.n));
        this.S1.O(false);
    }

    @Override // oy0
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.a, 0, false, new u82(this, (byte) 7), this.J0);
        this.S1 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return xd6.M0(this.W1 ? 2131751939 : 2131751934, null);
    }

    public final void Z0(ngc ngcVar, boolean z, boolean z2) {
        if (z2 && !z && !this.W1) {
            jj.M(getContext(), this.J0, xd6.M0(2131751927, null), xd6.M0(this.V1 ? 2131751930 : 2131751929, null), xd6.M0(2131754479, null), new jc7((Object) this, (Object) ngcVar, z, (byte) 15)).show();
        } else {
            ngcVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void a1(boolean z) {
        boolean z2;
        if (this.T1 != z) {
            this.T1 = z;
            int i = this.X1 + 1;
            ra9 ra9Var = this.n1;
            View X0 = ra9Var.X0(i);
            if (X0 instanceof v59) {
                ((v59) X0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View X02 = ra9Var.X0(this.X1 + 2);
            if (X02 instanceof v59) {
                ((v59) X02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.S1.O(true);
            }
        }
    }
}
