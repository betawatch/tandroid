// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class as2 extends j11 {
    public jtc R1;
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
    public as2(Context context, TLRPC.Chat chat, long j, cxc cxcVar) {
        super(2, 0, (z6c) null, context, false);
        ub9 ub9Var;
        int i;
        int i2;
        ub9 ub9Var2;
        TLRPC.User b2 = cq7.w1(this.a).b2(Long.valueOf(j));
        TLRPC.Chat O0 = cq7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = lvc.v(b2);
        this.U1 = fh2.V(O0);
        this.E1 = false;
        this.D1 = cn.M(12.0f);
        this.n1.setTitle(F0());
        p0(d7c.U6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        frameLayout.setPadding(0, cn.M(3.0f), 0, cn.M(3.0f));
        frameLayout.setLayoutParams(new ho9(-1, -2));
        ub9 ub9Var3 = new ub9(context, null);
        if (O0 != null) {
            ub9Var = ub9Var3;
            i = -1;
            ub9Var.v(O0, null, O0.title, uo6.H(' ', "Members", O0.participants_count), false, false);
        } else {
            ub9Var = ub9Var3;
            i = -1;
            if (b2 != null) {
                i2 = -1;
                ub9Var2 = ub9Var;
                ub9Var2.v(b2, null, im3.l(b2), uo6.M0(2131753111, null), false, false);
                frameLayout.addView(ub9Var2, eff.c(-2.0f, i2));
                un9 un9Var = this.m1;
                int i3 = this.v0;
                un9Var.setPadding(i3, 0, i3, cn.M(64.0f) + cn.n);
                this.m1.z1();
                this.m1.setClipToPadding(false);
                this.m1.setOnItemClickListener(new t(this, (byte) 16));
                d81 d81Var = new d81(this.K0, context, true);
                if (chat == null) {
                    d81Var.setText(uo6.M0(fh2.w(27, chat) ? 2131751897 : 2131751894, null));
                } else {
                    d81Var.setText(uo6.M0(2131751862, null));
                }
                d81Var.f();
                d81Var.setOnClickListener(new b0(this, cxcVar, chat, (byte) 25));
                this.b.addView(d81Var, eff.f(48.0f, -1, 80, cn.M(12.0f) + this.v0, 0, cn.M(12.0f) + this.v0, cn.M(12.0f) + cn.n));
                this.R1.O(false);
            }
        }
        i2 = i;
        ub9Var2 = ub9Var;
        frameLayout.addView(ub9Var2, eff.c(-2.0f, i2));
        un9 un9Var2 = this.m1;
        int i32 = this.v0;
        un9Var2.setPadding(i32, 0, i32, cn.M(64.0f) + cn.n);
        this.m1.z1();
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new t(this, (byte) 16));
        d81 d81Var2 = new d81(this.K0, context, true);
        if (chat == null) {
        }
        d81Var2.f();
        d81Var2.setOnClickListener(new b0(this, cxcVar, chat, (byte) 25));
        this.b.addView(d81Var2, eff.f(48.0f, -1, 80, cn.M(12.0f) + this.v0, 0, cn.M(12.0f) + this.v0, cn.M(12.0f) + cn.n));
        this.R1.O(false);
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.a, 0, false, new nc2(this, (byte) 7), this.K0);
        this.R1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override // j11
    public final CharSequence F0() {
        return uo6.M0(this.V1 ? 2131751905 : 2131751900, null);
    }

    public final void U0(cxc cxcVar, boolean z, boolean z2) {
        if (z2 && !z && !this.V1) {
            el.M(getContext(), this.K0, uo6.M0(2131751893, null), uo6.M0(this.U1 ? 2131751896 : 2131751895, null), uo6.M0(2131754479, null), new jn7((Object) this, (Object) cxcVar, z, (byte) 16)).show();
        } else {
            cxcVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            int i = this.W1 + 1;
            un9 un9Var = this.m1;
            View b1 = un9Var.b1(i);
            if (b1 instanceof bj9) {
                ((bj9) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = un9Var.b1(this.W1 + 2);
            if (b12 instanceof bj9) {
                ((bj9) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}
