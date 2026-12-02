// default package

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class bh3 extends lz0 {
    public final ah3 O1;
    public final r71 P1;
    public final n17 Q1;
    public m71 R1;
    public final c75[] S1;
    public final ii2[] T1;
    public final LinearLayout U1;
    public final j71 V1;
    public final long W1;
    public final b81 X1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v7 */
    public bh3(x71 x71Var, r71 r71Var, b81 b81Var, n17 n17Var) {
        super((e) x71Var, false, !b81Var.h(), (stb) null);
        String M0;
        int i;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.S1 = new c75[8];
        this.T1 = new ii2[8];
        this.Q1 = n17Var;
        this.P1 = r71Var;
        this.X1 = b81Var;
        this.W1 = r71Var.a;
        this.p0 = false;
        R0();
        this.p0 = true;
        this.q1 = 0.2f;
        Activity parentActivity = x71Var.getParentActivity();
        F();
        this.u0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        ah3 ah3Var = new ah3(getContext(), r71Var.a, n17Var);
        this.O1 = ah3Var;
        linearLayout.addView(ah3Var, tye.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        ii2 ii2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = pf6.M0(2131748506, str2);
                i = xtb.ck;
            } else if (i3 == r6) {
                M0 = pf6.M0(2131748502, str2);
                i = xtb.Yj;
            } else if (i3 == 2) {
                M0 = pf6.M0(2131748511, str2);
                i = xtb.Zj;
            } else if (i3 == 3) {
                M0 = pf6.M0(2131748508, str2);
                i = xtb.ak;
            } else if (i3 == 4) {
                M0 = pf6.M0(2131748518, str2);
                i = xtb.dk;
            } else if (i3 == 5) {
                M0 = pf6.M0(2131748504, str2);
                i = xtb.ek;
            } else if (i3 == 7) {
                M0 = pf6.M0(2131748503, str2);
                i = xtb.fk;
            } else {
                M0 = pf6.M0(2131748509, str2);
                i = xtb.gk;
            }
            String str3 = M0;
            int i4 = i;
            s71 s71Var = (s71) r71Var.d.get(i3);
            Activity activity = parentActivity;
            long j = s71Var != null ? s71Var.a : 0L;
            c75[] c75VarArr = this.S1;
            if (j > 0) {
                c75 c75Var = new c75();
                Paint paint = new Paint((int) r6);
                c75Var.e = paint;
                c75Var.b = r6;
                c75Var.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(ol.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                c75VarArr[i3] = c75Var;
                c75 c75Var2 = this.S1[i3];
                c75Var2.d = j;
                c75Var2.a = i4;
                parentActivity = activity;
                ii2 ii2Var2 = new ii2(parentActivity, 4, 21, false, null);
                ii2Var2.setTag(Integer.valueOf(i3));
                ii2Var2.setBackgroundDrawable(xtb.L0(false));
                this.U1.addView(ii2Var2, tye.o(-1, 50));
                ii2Var2.e(str3, ol.j0(j, false, false), true, true, false);
                if (ii2Var2.getTextView() != null) {
                    vub.X(ii2Var2.getTextView(), xtb.j5, null);
                } else {
                    ii2Var2.setTextColor(xtb.w0(null, xtb.j5, false));
                }
                int i5 = xtb.k7;
                di2 di2Var = ii2Var2.r;
                if (di2Var != null) {
                    di2Var.b(i4, i4, i5);
                }
                ii2Var2.setOnClickListener(new ig3(this, b81Var, (byte) 1));
                this.T1[i3] = ii2Var2;
                ii2Var = ii2Var2;
                str = null;
            } else {
                str = str2;
                parentActivity = activity;
                c75VarArr[i3] = str;
                this.T1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (ii2Var != null) {
            ii2Var.setNeedDivider(false);
        }
        ah3 ah3Var2 = this.O1;
        c75[] c75VarArr2 = this.S1;
        ah3Var2.b = c75VarArr2;
        ah3Var2.G = b81Var;
        ah3Var2.invalidate();
        ah3Var2.c = new float[c75VarArr2.length];
        ah3Var2.d = new float[c75VarArr2.length];
        ah3Var2.e = new float[c75VarArr2.length];
        ah3Var2.c(false);
        if (ah3Var2.E > 1) {
            ah3Var2.f = 0.0f;
        } else {
            ah3Var2.f = 1.0f;
        }
        j71 j71Var = new j71(this, getContext(), x71Var);
        this.V1 = j71Var;
        int M = ol.M(80.0f);
        if (j71Var.x == null) {
            j71Var.w = M;
            int i6 = 0;
            while (true) {
                woc wocVar = j71Var.n;
                if (i6 >= wocVar.getViewPages().length) {
                    break;
                }
                mc9 a = j71Var.a(wocVar.getViewPages()[i6]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i6++;
            }
        }
        this.V1.setCacheModel(b81Var);
        this.V1.setDelegate(new n17(this, b81Var, (byte) 22));
        fz0 fz0Var = this.p1;
        if (fz0Var != null) {
            fz0Var.setChildLayout(this.V1);
        } else {
            T0();
            this.U1.addView(this.R1, tye.r(-1, 72, 80));
        }
        if (this.R1 != null) {
            this.R1.a(this.O1.a(), true);
        }
    }

    @Override // lz0
    public final lc9 B0(mc9 mc9Var) {
        return new ly0(this, (byte) 1);
    }

    @Override // lz0
    public final CharSequence E0() {
        return this.n1.getMessagesController().c1(this.W1);
    }

    @Override // lz0
    public final void K0(psa psaVar) {
        this.j1.j(new gq2(this, (byte) 5));
        if (this.p1 != null) {
            T0();
            psaVar.addView(this.R1, tye.e(-1, 72, 80));
        }
    }

    public final void T0() {
        m71 m71Var = new m71(getContext());
        this.R1 = m71Var;
        m71Var.a.setOnClickListener(new r91(this, (byte) 29));
        ah3 ah3Var = this.O1;
        if (ah3Var != null) {
            this.R1.a(ah3Var.a(), true);
        }
    }
}
