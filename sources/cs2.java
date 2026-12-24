// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cs2 extends k11 {
    public suc R1;
    public boolean S1;
    public final FrameLayout T1;
    public final boolean U1;
    public final boolean V1;
    public int W1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cs2(Context context, TLRPC.Chat chat, long j, kyc kycVar) {
        super(2, 0, (h8c) null, context, false);
        tc9 tc9Var;
        int i;
        int i2;
        tc9 tc9Var2;
        TLRPC.User a2 = pq7.v1(this.a).a2(Long.valueOf(j));
        TLRPC.Chat N0 = pq7.v1(this.a).N0(Long.valueOf(-j));
        this.V1 = uwc.v(a2);
        this.U1 = hh2.V(N0);
        this.E1 = false;
        this.D1 = cn.M(12.0f);
        this.n1.setTitle(F0());
        p0(l8c.U6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        frameLayout.setPadding(0, cn.M(3.0f), 0, cn.M(3.0f));
        frameLayout.setLayoutParams(new hp9(-1, -2));
        tc9 tc9Var3 = new tc9(context, null);
        if (N0 != null) {
            tc9Var = tc9Var3;
            i = -1;
            tc9Var.v(N0, null, N0.title, xo6.H(' ', "Members", N0.participants_count), false, false);
        } else {
            tc9Var = tc9Var3;
            i = -1;
            if (a2 != null) {
                i2 = -1;
                tc9Var2 = tc9Var;
                tc9Var2.v(a2, null, km3.l(a2), xo6.M0(2131753111, null), false, false);
                frameLayout.addView(tc9Var2, mgf.c(-2.0f, i2));
                uo9 uo9Var = this.m1;
                int i3 = this.v0;
                uo9Var.setPadding(i3, 0, i3, cn.M(64.0f) + cn.n);
                this.m1.z1();
                this.m1.setClipToPadding(false);
                this.m1.setOnItemClickListener(new t(this, (byte) 16));
                f81 f81Var = new f81(this.K0, context, true);
                if (chat == null) {
                    f81Var.setText(xo6.M0(hh2.w(27, chat) ? 2131751897 : 2131751894, null));
                } else {
                    f81Var.setText(xo6.M0(2131751862, null));
                }
                f81Var.f();
                f81Var.setOnClickListener(new b0(this, kycVar, chat, (byte) 25));
                this.b.addView(f81Var, mgf.f(48.0f, -1, 80, cn.M(12.0f) + this.v0, 0, cn.M(12.0f) + this.v0, cn.M(12.0f) + cn.n));
                this.R1.O(false);
            }
        }
        i2 = i;
        tc9Var2 = tc9Var;
        frameLayout.addView(tc9Var2, mgf.c(-2.0f, i2));
        uo9 uo9Var2 = this.m1;
        int i32 = this.v0;
        uo9Var2.setPadding(i32, 0, i32, cn.M(64.0f) + cn.n);
        this.m1.z1();
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new t(this, (byte) 16));
        f81 f81Var2 = new f81(this.K0, context, true);
        if (chat == null) {
        }
        f81Var2.f();
        f81Var2.setOnClickListener(new b0(this, kycVar, chat, (byte) 25));
        this.b.addView(f81Var2, mgf.f(48.0f, -1, 80, cn.M(12.0f) + this.v0, 0, cn.M(12.0f) + this.v0, cn.M(12.0f) + cn.n));
        this.R1.O(false);
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.a, 0, false, new pc2(this, (byte) 7), this.K0);
        this.R1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override // k11
    public final CharSequence F0() {
        return xo6.M0(this.V1 ? 2131751905 : 2131751900, null);
    }

    public final void U0(kyc kycVar, boolean z, boolean z2) {
        if (z2 && !z && !this.V1) {
            el.M(getContext(), this.K0, xo6.M0(2131751893, null), xo6.M0(this.U1 ? 2131751896 : 2131751895, null), xo6.M0(2131754479, null), new xn7((Object) this, (Object) kycVar, z, (byte) 16)).show();
        } else {
            kycVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            int i = this.W1 + 1;
            uo9 uo9Var = this.m1;
            View b1 = uo9Var.b1(i);
            if (b1 instanceof bk9) {
                ((bk9) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = uo9Var.b1(this.W1 + 2);
            if (b12 instanceof bk9) {
                ((bk9) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}
