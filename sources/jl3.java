// default package

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jl3 extends e11 {
    public final il3 R1;
    public final p91 S1;
    public final ea7 T1;
    public k91 U1;
    public final ef5[] V1;
    public final zk2[] W1;
    public final LinearLayout X1;
    public final h91 Y1;
    public final long Z1;
    public final aa1 a2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    public jl3(w91 w91Var, p91 p91Var, aa1 aa1Var, ea7 ea7Var) {
        super((e) w91Var, false, !aa1Var.h(), (bqd) null);
        String M0;
        int i;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.V1 = new ef5[8];
        this.W1 = new zk2[8];
        this.T1 = ea7Var;
        this.S1 = p91Var;
        this.a2 = aa1Var;
        this.Z1 = p91Var.a;
        this.s0 = false;
        S0();
        this.s0 = true;
        this.t1 = 0.2f;
        Activity parentActivity = w91Var.getParentActivity();
        D();
        this.x0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.X1 = linearLayout;
        linearLayout.setOrientation(1);
        il3 il3Var = new il3(getContext(), p91Var.a, ea7Var);
        this.R1 = il3Var;
        linearLayout.addView(il3Var, hyg.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        zk2 zk2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = oo6.M0(2131748402, str2);
                i = fqd.Uj;
            } else if (i3 == r6) {
                M0 = oo6.M0(2131748398, str2);
                i = fqd.Qj;
            } else if (i3 == 2) {
                M0 = oo6.M0(2131748407, str2);
                i = fqd.Rj;
            } else if (i3 == 3) {
                M0 = oo6.M0(2131748404, str2);
                i = fqd.Sj;
            } else if (i3 == 4) {
                M0 = oo6.M0(2131748414, str2);
                i = fqd.Vj;
            } else if (i3 == 5) {
                M0 = oo6.M0(2131748400, str2);
                i = fqd.Wj;
            } else if (i3 == 7) {
                M0 = oo6.M0(2131748399, str2);
                i = fqd.Xj;
            } else {
                M0 = oo6.M0(2131748405, str2);
                i = fqd.Yj;
            }
            String str3 = M0;
            int i4 = i;
            q91 q91Var = (q91) p91Var.d.get(i3);
            long j = q91Var != null ? q91Var.a : 0L;
            ef5[] ef5VarArr = this.V1;
            if (j > 0) {
                ef5 ef5Var = new ef5();
                Paint paint = new Paint((int) r6);
                ef5Var.e = paint;
                ef5Var.b = r6;
                ef5Var.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(an.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                ef5VarArr[i3] = ef5Var;
                ef5 ef5Var2 = this.V1[i3];
                ef5Var2.d = j;
                ef5Var2.a = i4;
                zk2 zk2Var2 = new zk2(4, 21, null, parentActivity, false);
                zk2Var2.setTag(Integer.valueOf(i3));
                zk2Var2.setBackgroundDrawable(fqd.L0(false));
                this.X1.addView(zk2Var2, hyg.o(-1, 50));
                zk2Var2.e(str3, an.j0(j, false, false), true, true, false);
                if (zk2Var2.getTextView() != null) {
                    hrd.X(zk2Var2.getTextView(), fqd.d5, null);
                } else {
                    zk2Var2.setTextColor(fqd.v0(null, fqd.d5, false));
                }
                int i5 = fqd.e7;
                vk2 vk2Var = zk2Var2.r;
                if (vk2Var != null) {
                    vk2Var.b(i4, i4, i5);
                }
                zk2Var2.setOnClickListener(new pk3(this, aa1Var, (byte) 1));
                this.W1[i3] = zk2Var2;
                zk2Var = zk2Var2;
                str = null;
            } else {
                str = str2;
                ef5VarArr[i3] = str;
                this.W1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (zk2Var != null) {
            zk2Var.setNeedDivider(false);
        }
        il3 il3Var2 = this.R1;
        ef5[] ef5VarArr2 = this.V1;
        il3Var2.b = ef5VarArr2;
        il3Var2.J = aa1Var;
        il3Var2.invalidate();
        il3Var2.c = new float[ef5VarArr2.length];
        il3Var2.d = new float[ef5VarArr2.length];
        il3Var2.e = new float[ef5VarArr2.length];
        il3Var2.c(false);
        if (il3Var2.H > 1) {
            il3Var2.f = 0.0f;
        } else {
            il3Var2.f = 1.0f;
        }
        h91 h91Var = new h91(this, getContext(), w91Var);
        this.Y1 = h91Var;
        int M = an.M(80.0f);
        if (h91Var.x == null) {
            h91Var.w = M;
            int i6 = 0;
            while (true) {
                qne qneVar = h91Var.n;
                if (i6 >= qneVar.getViewPages().length) {
                    break;
                }
                pn9 a = h91Var.a(qneVar.getViewPages()[i6]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i6++;
            }
        }
        this.Y1.setCacheModel(aa1Var);
        this.Y1.setDelegate(new rl2(this, aa1Var, (byte) 23));
        y01 y01Var = this.s1;
        if (y01Var != null) {
            y01Var.setChildLayout(this.Y1);
        } else {
            U0();
            this.X1.addView(this.U1, hyg.r(-1, 72, 80));
        }
        if (this.U1 != null) {
            this.U1.a(this.R1.a(), true);
        }
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        return new zc(this, (byte) 4);
    }

    @Override // e11
    public final CharSequence F0() {
        return this.q1.getMessagesController().e1(this.Z1);
    }

    @Override // e11
    public final void L0(c5b c5bVar) {
        this.m1.l(new ss2(this, (byte) 6));
        if (this.s1 != null) {
            U0();
            c5bVar.addView(this.U1, hyg.e(-1, 72, 80));
        }
    }

    public final void U0() {
        k91 k91Var = new k91(getContext());
        this.U1 = k91Var;
        k91Var.a.setOnClickListener(new ok3(this, (byte) 1));
        il3 il3Var = this.R1;
        if (il3Var != null) {
            this.U1.a(il3Var.a(), true);
        }
    }
}
