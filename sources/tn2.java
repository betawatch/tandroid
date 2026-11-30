// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tn2 extends oy0 {
    public ccc S1;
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
    public tn2(Context context, TLRPC.Chat chat, long j, gfc gfcVar) {
        super((kqb) null, context, false);
        hx8 hx8Var;
        int i;
        int i2;
        hx8 hx8Var2;
        TLRPC.User X1 = ce7.s1(this.a).X1(Long.valueOf(j));
        TLRPC.Chat M0 = ce7.s1(this.a).M0(Long.valueOf(-j));
        this.W1 = cec.v(X1);
        this.V1 = fd2.V(M0);
        this.F1 = false;
        this.E1 = gl.M(12.0f);
        this.o1.setTitle(K0());
        t0(pqb.a7);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.setPadding(0, gl.M(3.0f), 0, gl.M(3.0f));
        frameLayout.setLayoutParams(new z99(-1, -2));
        hx8 hx8Var3 = new hx8(context, null);
        if (M0 != null) {
            hx8Var = hx8Var3;
            i = -1;
            hx8Var.C(M0, null, M0.title, sc6.H(' ', "Members", M0.participants_count), false, false);
        } else {
            hx8Var = hx8Var3;
            i = -1;
            if (X1 != null) {
                i2 = -1;
                hx8Var2 = hx8Var;
                hx8Var2.C(X1, null, fg3.l(X1), sc6.M0(2131753141, null), false, false);
                frameLayout.addView(hx8Var2, que.c(-2.0f, i2));
                l99 l99Var = this.n1;
                int i3 = this.u0;
                l99Var.setPadding(i3, 0, i3, gl.M(64.0f) + gl.n);
                this.n1.u1();
                this.n1.setClipToPadding(false);
                this.n1.setOnItemClickListener(new u(this, (byte) 15));
                d51 d51Var = new d51(this.J0, context, true);
                if (chat == null) {
                    d51Var.setText(sc6.M0(fd2.w(27, chat) ? 2131751931 : 2131751928, null));
                } else {
                    d51Var.setText(sc6.M0(2131751896, null));
                }
                d51Var.f();
                d51Var.setOnClickListener(new c0(this, gfcVar, chat, (byte) 25));
                this.b.addView(d51Var, que.f(48.0f, -1, 80, gl.M(12.0f) + this.u0, 0, gl.M(12.0f) + this.u0, gl.M(12.0f) + gl.n));
                this.S1.O(false);
            }
        }
        i2 = i;
        hx8Var2 = hx8Var;
        frameLayout.addView(hx8Var2, que.c(-2.0f, i2));
        l99 l99Var2 = this.n1;
        int i32 = this.u0;
        l99Var2.setPadding(i32, 0, i32, gl.M(64.0f) + gl.n);
        this.n1.u1();
        this.n1.setClipToPadding(false);
        this.n1.setOnItemClickListener(new u(this, (byte) 15));
        d51 d51Var2 = new d51(this.J0, context, true);
        if (chat == null) {
        }
        d51Var2.f();
        d51Var2.setOnClickListener(new c0(this, gfcVar, chat, (byte) 25));
        this.b.addView(d51Var2, que.f(48.0f, -1, 80, gl.M(12.0f) + this.u0, 0, gl.M(12.0f) + this.u0, gl.M(12.0f) + gl.n));
        this.S1.O(false);
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(this.n1, getContext(), this.a, 0, false, new t82(this, (byte) 7), this.J0);
        this.S1 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return sc6.M0(this.W1 ? 2131751939 : 2131751934, null);
    }

    public final void Z0(gfc gfcVar, boolean z, boolean z2) {
        if (z2 && !z && !this.W1) {
            ij.M(getContext(), this.J0, sc6.M0(2131751927, null), sc6.M0(this.V1 ? 2131751930 : 2131751929, null), sc6.M0(2131754479, null), new hb7((Object) this, (Object) gfcVar, z, (byte) 15)).show();
        } else {
            gfcVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void a1(boolean z) {
        boolean z2;
        if (this.T1 != z) {
            this.T1 = z;
            int i = this.X1 + 1;
            l99 l99Var = this.n1;
            View X0 = l99Var.X0(i);
            if (X0 instanceof p49) {
                ((p49) X0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View X02 = l99Var.X0(this.X1 + 2);
            if (X02 instanceof p49) {
                ((p49) X02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.S1.O(true);
            }
        }
    }
}
