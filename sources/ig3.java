// default package

import android.app.Activity;
import android.graphics.Paint;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ig3 extends zy0 {
    public final hg3 O1;
    public final f71 P1;
    public final u07 Q1;
    public a71 R1;
    public final i65[] S1;
    public final vh2[] T1;
    public final LinearLayout U1;
    public final x61 V1;
    public final long W1;
    public final p71 X1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v7 */
    public ig3(l71 l71Var, f71 f71Var, p71 p71Var, u07 u07Var) {
        super((e) l71Var, false, !p71Var.h(), (ysb) null);
        String M0;
        int i;
        String str;
        ?? r6 = 1;
        String str2 = null;
        int i2 = 8;
        this.S1 = new i65[8];
        this.T1 = new vh2[8];
        this.Q1 = u07Var;
        this.P1 = f71Var;
        this.X1 = p71Var;
        this.W1 = f71Var.a;
        this.p0 = false;
        R0();
        this.p0 = true;
        this.q1 = 0.2f;
        Activity parentActivity = l71Var.getParentActivity();
        G();
        this.u0 = false;
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        hg3 hg3Var = new hg3(getContext(), f71Var.a, u07Var);
        this.O1 = hg3Var;
        linearLayout.addView(hg3Var, uxe.t(-2, -2, 1, 0, 16, 0, 16));
        int i3 = 0;
        vh2 vh2Var = null;
        while (i3 < i2) {
            if (i3 == 0) {
                M0 = ve6.M0(2131748509, str2);
                i = ctb.ck;
            } else if (i3 == r6) {
                M0 = ve6.M0(2131748505, str2);
                i = ctb.Yj;
            } else if (i3 == 2) {
                M0 = ve6.M0(2131748514, str2);
                i = ctb.Zj;
            } else if (i3 == 3) {
                M0 = ve6.M0(2131748511, str2);
                i = ctb.ak;
            } else if (i3 == 4) {
                M0 = ve6.M0(2131748521, str2);
                i = ctb.dk;
            } else if (i3 == 5) {
                M0 = ve6.M0(2131748507, str2);
                i = ctb.ek;
            } else if (i3 == 7) {
                M0 = ve6.M0(2131748506, str2);
                i = ctb.fk;
            } else {
                M0 = ve6.M0(2131748512, str2);
                i = ctb.gk;
            }
            String str3 = M0;
            int i4 = i;
            g71 g71Var = (g71) f71Var.d.get(i3);
            Activity activity = parentActivity;
            long j = g71Var != null ? g71Var.a : 0L;
            i65[] i65VarArr = this.S1;
            if (j > 0) {
                i65 i65Var = new i65();
                Paint paint = new Paint((int) r6);
                i65Var.e = paint;
                i65Var.b = r6;
                i65Var.c = false;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(gl.M(5.0f));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                i65VarArr[i3] = i65Var;
                i65 i65Var2 = this.S1[i3];
                i65Var2.d = j;
                i65Var2.a = i4;
                parentActivity = activity;
                vh2 vh2Var2 = new vh2(parentActivity, 4, 21, false, null);
                vh2Var2.setTag(Integer.valueOf(i3));
                vh2Var2.setBackgroundDrawable(ctb.L0(false));
                this.U1.addView(vh2Var2, uxe.o(-1, 50));
                vh2Var2.e(str3, gl.j0(j, false, false), true, true, false);
                if (vh2Var2.getTextView() != null) {
                    aub.X(vh2Var2.getTextView(), ctb.j5, null);
                } else {
                    vh2Var2.setTextColor(ctb.w0(null, ctb.j5, false));
                }
                int i5 = ctb.k7;
                qh2 qh2Var = vh2Var2.r;
                if (qh2Var != null) {
                    qh2Var.b(i4, i4, i5);
                }
                vh2Var2.setOnClickListener(new pf3(this, p71Var, (byte) 1));
                this.T1[i3] = vh2Var2;
                vh2Var = vh2Var2;
                str = null;
            } else {
                str = str2;
                parentActivity = activity;
                i65VarArr[i3] = str;
                this.T1[i3] = str;
            }
            i3++;
            str2 = str;
            i2 = 8;
            r6 = 1;
        }
        if (vh2Var != null) {
            vh2Var.setNeedDivider(false);
        }
        hg3 hg3Var2 = this.O1;
        i65[] i65VarArr2 = this.S1;
        hg3Var2.b = i65VarArr2;
        hg3Var2.G = p71Var;
        hg3Var2.invalidate();
        hg3Var2.c = new float[i65VarArr2.length];
        hg3Var2.d = new float[i65VarArr2.length];
        hg3Var2.e = new float[i65VarArr2.length];
        hg3Var2.c(false);
        if (hg3Var2.E > 1) {
            hg3Var2.f = 0.0f;
        } else {
            hg3Var2.f = 1.0f;
        }
        x61 x61Var = new x61(this, getContext(), l71Var);
        this.V1 = x61Var;
        int M = gl.M(80.0f);
        if (x61Var.x == null) {
            x61Var.w = M;
            int i6 = 0;
            while (true) {
                xnc xncVar = x61Var.n;
                if (i6 >= xncVar.getViewPages().length) {
                    break;
                }
                tb9 a = x61Var.a(xncVar.getViewPages()[i6]);
                if (a != null) {
                    a.setPadding(a.getPaddingLeft(), 0, a.getPaddingRight(), M);
                }
                i6++;
            }
        }
        this.V1.setCacheModel(p71Var);
        this.V1.setDelegate(new u07(this, p71Var, (byte) 22));
        ty0 ty0Var = this.p1;
        if (ty0Var != null) {
            ty0Var.setChildLayout(this.V1);
        } else {
            T0();
            this.U1.addView(this.R1, uxe.r(-1, 72, 80));
        }
        if (this.R1 != null) {
            this.R1.a(this.O1.a(), true);
        }
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        return new zx0(this, (byte) 1);
    }

    @Override // zy0
    public final CharSequence E0() {
        return this.n1.getMessagesController().c1(this.W1);
    }

    @Override // zy0
    public final void K0(vra vraVar) {
        this.j1.j(new tp2(this, (byte) 5));
        if (this.p1 != null) {
            T0();
            vraVar.addView(this.R1, uxe.e(-1, 72, 80));
        }
    }

    public final void T0() {
        a71 a71Var = new a71(getContext());
        this.R1 = a71Var;
        a71Var.a.setOnClickListener(new f91(this, (byte) 29));
        hg3 hg3Var = this.O1;
        if (hg3Var != null) {
            this.R1.a(hg3Var.a(), true);
        }
    }
}
