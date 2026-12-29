// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gp2 extends d01 {
    public f8f R1;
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
    public gp2(Context context, bxb bxbVar, long j, ubf ubfVar) {
        super(2, 0, (ule) null, context, false);
        l59 l59Var;
        int i;
        int i2;
        l59 l59Var2;
        k2d b2 = mk7.w1(this.a).b2(Long.valueOf(j));
        bxb O0 = mk7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = faf.v(b2);
        this.U1 = qe2.V(O0);
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        this.n1.setTitle(F0());
        q0(yle.U6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        frameLayout.setPadding(0, nm.M(3.0f), 0, nm.M(3.0f));
        frameLayout.setLayoutParams(new oh9(-1, -2));
        l59 l59Var3 = new l59(context, null);
        if (O0 != null) {
            l59Var = l59Var3;
            i = -1;
            l59Var.w(O0, null, O0.title, fj6.H(' ', "Members", O0.participants_count), false, false);
        } else {
            l59Var = l59Var3;
            i = -1;
            if (b2 != null) {
                i2 = -1;
                l59Var2 = l59Var;
                l59Var2.w(b2, null, gj3.l(b2), fj6.M0(2131753111, null), false, false);
                frameLayout.addView(l59Var2, euh.c(-2.0f, i2));
                ch9 ch9Var = this.m1;
                int i3 = this.v0;
                ch9Var.setPadding(i3, 0, i3, nm.M(64.0f) + nm.n);
                this.m1.z1();
                this.m1.setClipToPadding(false);
                this.m1.setOnItemClickListener(new t(this, (byte) 16));
                w61 w61Var = new w61(this.K0, context, true);
                if (bxbVar == null) {
                    w61Var.setText(fj6.M0(qe2.w(27, bxbVar) ? 2131751897 : 2131751894, null));
                } else {
                    w61Var.setText(fj6.M0(2131751862, null));
                }
                w61Var.f();
                w61Var.setOnClickListener(new b0(this, ubfVar, bxbVar, (byte) 25));
                this.b.addView(w61Var, euh.f(48.0f, -1, 80, nm.M(12.0f) + this.v0, 0, nm.M(12.0f) + this.v0, nm.M(12.0f) + nm.n));
                this.R1.O(false);
            }
        }
        i2 = i;
        l59Var2 = l59Var;
        frameLayout.addView(l59Var2, euh.c(-2.0f, i2));
        ch9 ch9Var2 = this.m1;
        int i32 = this.v0;
        ch9Var2.setPadding(i32, 0, i32, nm.M(64.0f) + nm.n);
        this.m1.z1();
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new t(this, (byte) 16));
        w61 w61Var2 = new w61(this.K0, context, true);
        if (bxbVar == null) {
        }
        w61Var2.f();
        w61Var2.setOnClickListener(new b0(this, ubfVar, bxbVar, (byte) 25));
        this.b.addView(w61Var2, euh.f(48.0f, -1, 80, nm.M(12.0f) + this.v0, 0, nm.M(12.0f) + this.v0, nm.M(12.0f) + nm.n));
        this.R1.O(false);
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(this.m1, getContext(), this.a, 0, false, new ga2(this, (byte) 7), this.K0);
        this.R1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return fj6.M0(this.V1 ? 2131751905 : 2131751900, null);
    }

    public final void U0(ubf ubfVar, boolean z, boolean z2) {
        if (z2 && !z && !this.V1) {
            qk.M(getContext(), this.K0, fj6.M0(2131751893, null), fj6.M0(this.U1 ? 2131751896 : 2131751895, null), fj6.M0(2131754479, null), new lh7((Object) this, (Object) ubfVar, z, (byte) 16)).show();
        } else {
            ubfVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            int i = this.W1 + 1;
            ch9 ch9Var = this.m1;
            View b1 = ch9Var.b1(i);
            if (b1 instanceof oc9) {
                ((oc9) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = ch9Var.b1(this.W1 + 2);
            if (b12 instanceof oc9) {
                ((oc9) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}
