// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sn2 extends sz0 {
    public kgf R1;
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
    public sn2(Context context, iqb iqbVar, long j, yjf yjfVar) {
        super(2, 0, (wue) null, context, false);
        f09 f09Var;
        int i;
        int i2;
        f09 f09Var2;
        s8d b2 = gg7.w1(this.a).b2(Long.valueOf(j));
        iqb O0 = gg7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = iif.v(b2);
        this.U1 = gd2.V(O0);
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        this.n1.setTitle(E0());
        p0(ave.U6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        frameLayout.setPadding(0, pm.M(3.0f), 0, pm.M(3.0f));
        frameLayout.setLayoutParams(new dc9(-1, -2));
        f09 f09Var3 = new f09(context, null);
        if (O0 != null) {
            f09Var = f09Var3;
            i = -1;
            f09Var.v(O0, null, O0.title, rf6.H(' ', "Members", O0.participants_count), false, false);
        } else {
            f09Var = f09Var3;
            i = -1;
            if (b2 != null) {
                i2 = -1;
                f09Var2 = f09Var;
                f09Var2.v(b2, null, nth.l(b2), rf6.M0(2131753111, null), false, false);
                frameLayout.addView(f09Var2, g2i.c(-2.0f, i2));
                rb9 rb9Var = this.m1;
                int i3 = this.v0;
                rb9Var.setPadding(i3, 0, i3, pm.M(64.0f) + pm.n);
                this.m1.z1();
                this.m1.setClipToPadding(false);
                this.m1.setOnItemClickListener(new t(this, (byte) 16));
                k61 k61Var = new k61(this.K0, context, true);
                if (iqbVar == null) {
                    k61Var.setText(rf6.M0(gd2.w(27, iqbVar) ? 2131751897 : 2131751894, null));
                } else {
                    k61Var.setText(rf6.M0(2131751862, null));
                }
                k61Var.f();
                k61Var.setOnClickListener(new b0(this, yjfVar, iqbVar, (byte) 25));
                this.b.addView(k61Var, g2i.f(48.0f, -1, 80, pm.M(12.0f) + this.v0, 0, pm.M(12.0f) + this.v0, pm.M(12.0f) + pm.n));
                this.R1.O(false);
            }
        }
        i2 = i;
        f09Var2 = f09Var;
        frameLayout.addView(f09Var2, g2i.c(-2.0f, i2));
        rb9 rb9Var2 = this.m1;
        int i32 = this.v0;
        rb9Var2.setPadding(i32, 0, i32, pm.M(64.0f) + pm.n);
        this.m1.z1();
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new t(this, (byte) 16));
        k61 k61Var2 = new k61(this.K0, context, true);
        if (iqbVar == null) {
        }
        k61Var2.f();
        k61Var2.setOnClickListener(new b0(this, yjfVar, iqbVar, (byte) 25));
        this.b.addView(k61Var2, g2i.f(48.0f, -1, 80, pm.M(12.0f) + this.v0, 0, pm.M(12.0f) + this.v0, pm.M(12.0f) + pm.n));
        this.R1.O(false);
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.a, 0, false, new z82(this, (byte) 7), this.K0);
        this.R1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override // sz0
    public final CharSequence E0() {
        return rf6.M0(this.V1 ? 2131751905 : 2131751900, null);
    }

    public final void U0(yjf yjfVar, boolean z, boolean z2) {
        if (z2 && !z && !this.V1) {
            sk.M(getContext(), this.K0, rf6.M0(2131751893, null), rf6.M0(this.U1 ? 2131751896 : 2131751895, null), rf6.M0(2131754479, null), new kd7((Object) this, (Object) yjfVar, z, (byte) 16)).show();
        } else {
            yjfVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            int i = this.W1 + 1;
            rb9 rb9Var = this.m1;
            View b1 = rb9Var.b1(i);
            if (b1 instanceof g79) {
                ((g79) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = rb9Var.b1(this.W1 + 2);
            if (b12 instanceof g79) {
                ((g79) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}
