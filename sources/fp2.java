// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fp2 extends d01 {
    public o4f R1;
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
    public fp2(Context context, tub tubVar, long j, d8f d8fVar) {
        super(2, 0, (wie) null, context, false);
        t39 t39Var;
        int i;
        int i2;
        t39 t39Var2;
        qzc b2 = gj7.w1(this.a).b2(Long.valueOf(j));
        tub O0 = gj7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = n6f.v(b2);
        this.U1 = pe2.V(O0);
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        this.n1.setTitle(F0());
        q0(aje.U6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T1 = frameLayout;
        frameLayout.setPadding(0, nm.M(3.0f), 0, nm.M(3.0f));
        frameLayout.setLayoutParams(new wf9(-1, -2));
        t39 t39Var3 = new t39(context, null);
        if (O0 != null) {
            t39Var = t39Var3;
            i = -1;
            t39Var.w(O0, null, O0.title, ki6.H(' ', "Members", O0.participants_count), false, false);
        } else {
            t39Var = t39Var3;
            i = -1;
            if (b2 != null) {
                i2 = -1;
                t39Var2 = t39Var;
                t39Var2.w(b2, null, fj3.l(b2), ki6.M0(2131753111, null), false, false);
                frameLayout.addView(t39Var2, nqh.c(-2.0f, i2));
                kf9 kf9Var = this.m1;
                int i3 = this.v0;
                kf9Var.setPadding(i3, 0, i3, nm.M(64.0f) + nm.n);
                this.m1.z1();
                this.m1.setClipToPadding(false);
                this.m1.setOnItemClickListener(new t(this, (byte) 16));
                v61 v61Var = new v61(this.K0, context, true);
                if (tubVar == null) {
                    v61Var.setText(ki6.M0(pe2.w(27, tubVar) ? 2131751897 : 2131751894, null));
                } else {
                    v61Var.setText(ki6.M0(2131751862, null));
                }
                v61Var.f();
                v61Var.setOnClickListener(new b0(this, d8fVar, tubVar, (byte) 25));
                this.b.addView(v61Var, nqh.f(48.0f, -1, 80, nm.M(12.0f) + this.v0, 0, nm.M(12.0f) + this.v0, nm.M(12.0f) + nm.n));
                this.R1.O(false);
            }
        }
        i2 = i;
        t39Var2 = t39Var;
        frameLayout.addView(t39Var2, nqh.c(-2.0f, i2));
        kf9 kf9Var2 = this.m1;
        int i32 = this.v0;
        kf9Var2.setPadding(i32, 0, i32, nm.M(64.0f) + nm.n);
        this.m1.z1();
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new t(this, (byte) 16));
        v61 v61Var2 = new v61(this.K0, context, true);
        if (tubVar == null) {
        }
        v61Var2.f();
        v61Var2.setOnClickListener(new b0(this, d8fVar, tubVar, (byte) 25));
        this.b.addView(v61Var2, nqh.f(48.0f, -1, 80, nm.M(12.0f) + this.v0, 0, nm.M(12.0f) + this.v0, nm.M(12.0f) + nm.n));
        this.R1.O(false);
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.a, 0, false, new fa2(this, (byte) 7), this.K0);
        this.R1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return ki6.M0(this.V1 ? 2131751905 : 2131751900, null);
    }

    public final void U0(d8f d8fVar, boolean z, boolean z2) {
        if (z2 && !z && !this.V1) {
            qk.M(getContext(), this.K0, ki6.M0(2131751893, null), ki6.M0(this.U1 ? 2131751896 : 2131751895, null), ki6.M0(2131754479, null), new eg7((Object) this, (Object) d8fVar, z, (byte) 16)).show();
        } else {
            d8fVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void V0(boolean z) {
        boolean z2;
        if (this.S1 != z) {
            this.S1 = z;
            int i = this.W1 + 1;
            kf9 kf9Var = this.m1;
            View b1 = kf9Var.b1(i);
            if (b1 instanceof va9) {
                ((va9) b1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View b12 = kf9Var.b1(this.W1 + 2);
            if (b12 instanceof va9) {
                ((va9) b12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.R1.O(true);
            }
        }
    }
}
