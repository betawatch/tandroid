// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mo2 extends zy0 {
    public oec O1;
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
    public mo2(Context context, TLRPC.Chat chat, long j, shc shcVar) {
        super((ysb) null, context, false);
        tz8 tz8Var;
        int i;
        int i2;
        tz8 tz8Var2;
        TLRPC.User X1 = fg7.s1(this.a).X1(Long.valueOf(j));
        TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(-j));
        this.S1 = ogc.v(X1);
        this.R1 = ae2.V(M0);
        this.B1 = false;
        this.A1 = gl.M(12.0f);
        this.k1.setTitle(E0());
        p0(ctb.a7);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        frameLayout.setPadding(0, gl.M(3.0f), 0, gl.M(3.0f));
        frameLayout.setLayoutParams(new kc9(-1, -2));
        tz8 tz8Var3 = new tz8(context, null);
        if (M0 != null) {
            tz8Var = tz8Var3;
            i = -1;
            tz8Var.y(M0, null, M0.title, ve6.H(' ', "Members", M0.participants_count), false, false);
        } else {
            tz8Var = tz8Var3;
            i = -1;
            if (X1 != null) {
                i2 = -1;
                tz8Var2 = tz8Var;
                tz8Var2.y(X1, null, bh3.l(X1), ve6.M0(2131753141, null), false, false);
                frameLayout.addView(tz8Var2, uxe.c(-2.0f, i2));
                tb9 tb9Var = this.j1;
                int i3 = this.s0;
                tb9Var.setPadding(i3, 0, i3, gl.M(64.0f) + gl.n);
                this.j1.x1();
                this.j1.setClipToPadding(false);
                this.j1.setOnItemClickListener(new u(this, (byte) 15));
                o51 o51Var = new o51(this.H0, context, true);
                if (chat == null) {
                    o51Var.setText(ve6.M0(ae2.w(27, chat) ? 2131751931 : 2131751928, null));
                } else {
                    o51Var.setText(ve6.M0(2131751896, null));
                }
                o51Var.f();
                o51Var.setOnClickListener(new c0(this, shcVar, chat, (byte) 25));
                this.b.addView(o51Var, uxe.f(48.0f, -1, 80, gl.M(12.0f) + this.s0, 0, gl.M(12.0f) + this.s0, gl.M(12.0f) + gl.n));
                this.O1.O(false);
            }
        }
        i2 = i;
        tz8Var2 = tz8Var;
        frameLayout.addView(tz8Var2, uxe.c(-2.0f, i2));
        tb9 tb9Var2 = this.j1;
        int i32 = this.s0;
        tb9Var2.setPadding(i32, 0, i32, gl.M(64.0f) + gl.n);
        this.j1.x1();
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new u(this, (byte) 15));
        o51 o51Var2 = new o51(this.H0, context, true);
        if (chat == null) {
        }
        o51Var2.f();
        o51Var2.setOnClickListener(new c0(this, shcVar, chat, (byte) 25));
        this.b.addView(o51Var2, uxe.f(48.0f, -1, 80, gl.M(12.0f) + this.s0, 0, gl.M(12.0f) + this.s0, gl.M(12.0f) + gl.n));
        this.O1.O(false);
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(this.j1, getContext(), this.a, 0, false, new o92(this, (byte) 7), this.H0);
        this.O1 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        return ve6.M0(this.S1 ? 2131751939 : 2131751934, null);
    }

    public final void T0(shc shcVar, boolean z, boolean z2) {
        if (z2 && !z && !this.S1) {
            ij.M(getContext(), this.H0, ve6.M0(2131751927, null), ve6.M0(this.R1 ? 2131751930 : 2131751929, null), ve6.M0(2131754479, null), new kd7((Object) this, (Object) shcVar, z, (byte) 15)).show();
        } else {
            shcVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            int i = this.T1 + 1;
            tb9 tb9Var = this.j1;
            View Y0 = tb9Var.Y0(i);
            if (Y0 instanceof x69) {
                ((x69) Y0).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View Y02 = tb9Var.Y0(this.T1 + 2);
            if (Y02 instanceof x69) {
                ((x69) Y02).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
