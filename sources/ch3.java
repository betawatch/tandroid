// default package

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ch3 extends mz0 {
    public final bh3 O1;
    public final s71 P1;
    public final o17 Q1;
    public n71 R1;
    public final d75[] S1;
    public final ji2[] T1;
    public final LinearLayout U1;
    public final k71 V1;
    public final long W1;
    public final c81 X1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v7 */
    public ch3(y71 y71Var, s71 s71Var, c81 c81Var, o17 o17Var) {
        super((e) y71Var, false, !c81Var.h(), (stb) null);
        String M0;
        int i;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.S1 = new d75[8];
        this.T1 = new ji2[8];
        this.Q1 = o17Var;
        this.P1 = s71Var;
        this.X1 = c81Var;
        this.W1 = s71Var.a;
        this.p0 = false;
        R0();
        this.p0 = true;
        this.q1 = 0.2f;
        Activity parentActivity = y71Var.getParentActivity();
        F();
        this.u0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        bh3 bh3Var = new bh3(getContext(), s71Var.a, o17Var);
        this.O1 = bh3Var;
        linearLayout.addView(bh3Var, sye.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        ji2 ji2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = qf6.M0(2131748506, str2);
                i = wtb.ck;
            } else if (i3 == r6) {
                M0 = qf6.M0(2131748502, str2);
                i = wtb.Yj;
            } else if (i3 == 2) {
                M0 = qf6.M0(2131748511, str2);
                i = wtb.Zj;
            } else if (i3 == 3) {
                M0 = qf6.M0(2131748508, str2);
                i = wtb.ak;
            } else if (i3 == 4) {
                M0 = qf6.M0(2131748518, str2);
                i = wtb.dk;
            } else if (i3 == 5) {
                M0 = qf6.M0(2131748504, str2);
                i = wtb.ek;
            } else if (i3 == 7) {
                M0 = qf6.M0(2131748503, str2);
                i = wtb.fk;
            } else {
                M0 = qf6.M0(2131748509, str2);
                i = wtb.gk;
            }
            String str3 = M0;
            int i4 = i;
            t71 t71Var = (t71) s71Var.d.get(i3);
            Activity activity = parentActivity;
            long j = t71Var != null ? t71Var.a : 0L;
            d75[] d75VarArr = this.S1;
            if (j > 0) {
                d75 d75Var = new d75();
                Paint paint = new Paint((int) r6);
                d75Var.e = paint;
                d75Var.b = r6;
                d75Var.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(pl.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                d75VarArr[i3] = d75Var;
                d75 d75Var2 = this.S1[i3];
                d75Var2.d = j;
                d75Var2.a = i4;
                parentActivity = activity;
                ji2 ji2Var2 = new ji2(parentActivity, 4, 21, false, null);
                ji2Var2.setTag(Integer.valueOf(i3));
                ji2Var2.setBackgroundDrawable(wtb.L0(false));
                this.U1.addView(ji2Var2, sye.o(-1, 50));
                ji2Var2.e(str3, pl.j0(j, false, false), true, true, false);
                if (ji2Var2.getTextView() != null) {
                    uub.X(ji2Var2.getTextView(), wtb.j5, null);
                } else {
                    ji2Var2.setTextColor(wtb.w0(null, wtb.j5, false));
                }
                int i5 = wtb.k7;
                ei2 ei2Var = ji2Var2.r;
                if (ei2Var != null) {
                    ei2Var.b(i4, i4, i5);
                }
                ji2Var2.setOnClickListener(new jg3(this, c81Var, (byte) 1));
                this.T1[i3] = ji2Var2;
                ji2Var = ji2Var2;
                str = null;
            } else {
                str = str2;
                parentActivity = activity;
                d75VarArr[i3] = str;
                this.T1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (ji2Var != null) {
            ji2Var.setNeedDivider(false);
        }
        bh3 bh3Var2 = this.O1;
        d75[] d75VarArr2 = this.S1;
        bh3Var2.b = d75VarArr2;
        bh3Var2.G = c81Var;
        bh3Var2.invalidate();
        bh3Var2.c = new float[d75VarArr2.length];
        bh3Var2.d = new float[d75VarArr2.length];
        bh3Var2.e = new float[d75VarArr2.length];
        bh3Var2.c(false);
        if (bh3Var2.E > 1) {
            bh3Var2.f = 0.0f;
        } else {
            bh3Var2.f = 1.0f;
        }
        k71 k71Var = new k71(this, getContext(), y71Var);
        this.V1 = k71Var;
        int M = pl.M(80.0f);
        if (k71Var.x == null) {
            k71Var.w = M;
            int i6 = 0;
            while (true) {
                woc wocVar = k71Var.n;
                if (i6 >= wocVar.getViewPages().length) {
                    break;
                }
                mc9 a = k71Var.a(wocVar.getViewPages()[i6]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i6++;
            }
        }
        this.V1.setCacheModel(c81Var);
        this.V1.setDelegate(new o17(this, c81Var, (byte) 22));
        gz0 gz0Var = this.p1;
        if (gz0Var != null) {
            gz0Var.setChildLayout(this.V1);
        } else {
            T0();
            this.U1.addView(this.R1, sye.r(-1, 72, 80));
        }
        if (this.R1 != null) {
            this.R1.a(this.O1.a(), true);
        }
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        return new my0(this, (byte) 1);
    }

    @Override // mz0
    public final CharSequence E0() {
        return this.n1.getMessagesController().c1(this.W1);
    }

    @Override // mz0
    public final void K0(psa psaVar) {
        this.j1.j(new hq2(this, (byte) 5));
        if (this.p1 != null) {
            T0();
            psaVar.addView(this.R1, sye.e(-1, 72, 80));
        }
    }

    public final void T0() {
        n71 n71Var = new n71(getContext());
        this.R1 = n71Var;
        n71Var.a.setOnClickListener(new s91(this, (byte) 29));
        bh3 bh3Var = this.O1;
        if (bh3Var != null) {
            this.R1.a(bh3Var.a(), true);
        }
    }
}
