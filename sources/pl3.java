// default package

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pl3 extends j11 {
    public final ol3 R1;
    public final u91 S1;
    public final la7 T1;
    public p91 U1;
    public final kf5[] V1;
    public final hl2[] W1;
    public final LinearLayout X1;
    public final m91 Y1;
    public final long Z1;
    public final fa1 a2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    public pl3(ba1 ba1Var, u91 u91Var, fa1 fa1Var, la7 la7Var) {
        super((e) ba1Var, false, !fa1Var.h(), (z6c) null);
        String M0;
        int i;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.V1 = new kf5[8];
        this.W1 = new hl2[8];
        this.T1 = la7Var;
        this.S1 = u91Var;
        this.a2 = fa1Var;
        this.Z1 = u91Var.a;
        this.s0 = false;
        S0();
        this.s0 = true;
        this.t1 = 0.2f;
        Activity parentActivity = ba1Var.getParentActivity();
        E();
        this.x0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.X1 = linearLayout;
        linearLayout.setOrientation(1);
        ol3 ol3Var = new ol3(getContext(), u91Var.a, la7Var);
        this.R1 = ol3Var;
        linearLayout.addView(ol3Var, eff.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        hl2 hl2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = uo6.M0(2131748402, str2);
                i = d7c.Uj;
            } else if (i3 == r6) {
                M0 = uo6.M0(2131748398, str2);
                i = d7c.Qj;
            } else if (i3 == 2) {
                M0 = uo6.M0(2131748407, str2);
                i = d7c.Rj;
            } else if (i3 == 3) {
                M0 = uo6.M0(2131748404, str2);
                i = d7c.Sj;
            } else if (i3 == 4) {
                M0 = uo6.M0(2131748414, str2);
                i = d7c.Vj;
            } else if (i3 == 5) {
                M0 = uo6.M0(2131748400, str2);
                i = d7c.Wj;
            } else if (i3 == 7) {
                M0 = uo6.M0(2131748399, str2);
                i = d7c.Xj;
            } else {
                M0 = uo6.M0(2131748405, str2);
                i = d7c.Yj;
            }
            String str3 = M0;
            int i4 = i;
            v91 v91Var = (v91) u91Var.d.get(i3);
            long j = v91Var != null ? v91Var.a : 0L;
            kf5[] kf5VarArr = this.V1;
            if (j > 0) {
                kf5 kf5Var = new kf5();
                Paint paint = new Paint((int) r6);
                kf5Var.e = paint;
                kf5Var.b = r6;
                kf5Var.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(cn.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                kf5VarArr[i3] = kf5Var;
                kf5 kf5Var2 = this.V1[i3];
                kf5Var2.d = j;
                kf5Var2.a = i4;
                hl2 hl2Var2 = new hl2(4, 21, null, parentActivity, false);
                hl2Var2.setTag(Integer.valueOf(i3));
                hl2Var2.setBackgroundDrawable(d7c.L0(false));
                this.X1.addView(hl2Var2, eff.o(-1, 50));
                hl2Var2.e(str3, cn.j0(j, false, false), true, true, false);
                if (hl2Var2.getTextView() != null) {
                    f8c.X(hl2Var2.getTextView(), d7c.d5, null);
                } else {
                    hl2Var2.setTextColor(d7c.v0(null, d7c.d5, false));
                }
                int i5 = d7c.e7;
                dl2 dl2Var = hl2Var2.r;
                if (dl2Var != null) {
                    dl2Var.b(i4, i4, i5);
                }
                hl2Var2.setOnClickListener(new wk3(this, fa1Var, (byte) 1));
                this.W1[i3] = hl2Var2;
                hl2Var = hl2Var2;
                str = null;
            } else {
                str = str2;
                kf5VarArr[i3] = str;
                this.W1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (hl2Var != null) {
            hl2Var.setNeedDivider(false);
        }
        ol3 ol3Var2 = this.R1;
        kf5[] kf5VarArr2 = this.V1;
        ol3Var2.b = kf5VarArr2;
        ol3Var2.J = fa1Var;
        ol3Var2.invalidate();
        ol3Var2.c = new float[kf5VarArr2.length];
        ol3Var2.d = new float[kf5VarArr2.length];
        ol3Var2.e = new float[kf5VarArr2.length];
        ol3Var2.c(false);
        if (ol3Var2.H > 1) {
            ol3Var2.f = 0.0f;
        } else {
            ol3Var2.f = 1.0f;
        }
        m91 m91Var = new m91(this, getContext(), ba1Var);
        this.Y1 = m91Var;
        int M = cn.M(80.0f);
        if (m91Var.x == null) {
            m91Var.w = M;
            int i6 = 0;
            while (true) {
                o4d o4dVar = m91Var.n;
                if (i6 >= o4dVar.getViewPages().length) {
                    break;
                }
                un9 a = m91Var.a(o4dVar.getViewPages()[i6]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i6++;
            }
        }
        this.Y1.setCacheModel(fa1Var);
        this.Y1.setDelegate(new zl2(this, fa1Var, (byte) 23));
        d11 d11Var = this.s1;
        if (d11Var != null) {
            d11Var.setChildLayout(this.Y1);
        } else {
            U0();
            this.X1.addView(this.U1, eff.r(-1, 72, 80));
        }
        if (this.U1 != null) {
            this.U1.a(this.R1.a(), true);
        }
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        return new i01(this, (byte) 1);
    }

    @Override // j11
    public final CharSequence F0() {
        return this.q1.getMessagesController().e1(this.Z1);
    }

    @Override // j11
    public final void L0(j5b j5bVar) {
        this.m1.l(new zs2(this, (byte) 6));
        if (this.s1 != null) {
            U0();
            j5bVar.addView(this.U1, eff.e(-1, 72, 80));
        }
    }

    public final void U0() {
        p91 p91Var = new p91(getContext());
        this.U1 = p91Var;
        p91Var.a.setOnClickListener(new vk3(this, (byte) 1));
        ol3 ol3Var = this.R1;
        if (ol3Var != null) {
            this.U1.a(ol3Var.a(), true);
        }
    }
}
