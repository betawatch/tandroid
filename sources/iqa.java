// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class iqa extends kd9 {
    public final Context c;
    public boolean d;
    public ss2 e;
    public final /* synthetic */ oqa f;

    public iqa(oqa oqaVar, Context context) {
        this.f = oqaVar;
        this.c = context;
    }

    @Override // be9
    public boolean D(ef9 ef9Var) {
        return false;
    }

    @Override // kd9
    public final boolean E(ce9 ce9Var) {
        oqa oqaVar = this.f;
        if (!oqaVar.u0()) {
            int ceil = (int) Math.ceil(e() / ((this == oqaVar.K || oqaVar.C1(this) != -1) ? oqaVar.p1[0] : oqaVar.t1));
            if (ce9Var.getChildCount() != 0 && ce9Var.getChildAt(0).getMeasuredHeight() * ceil > ce9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // kd9
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((opa) arrayList.get(i2)).b) {
                return ((opa) arrayList.get(i2)).a;
            }
        }
        return ((opa) f10.g(1, arrayList)).a;
    }

    @Override // kd9
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ce9Var.getChildAt(0).getMeasuredHeight();
        oqa oqaVar = this.f;
        if (oqaVar.D1(this) != -1 || this == oqaVar.L) {
            i = oqaVar.t1;
        } else {
            int C1 = oqaVar.C1(this);
            int[] iArr2 = oqaVar.p1;
            i = C1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = ce9Var.getMeasuredHeight() - ce9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // kd9
    public final float H(ce9 ce9Var) {
        int i;
        oqa oqaVar = this.f;
        if (this == oqaVar.L || oqaVar.D1(this) != -1) {
            i = oqaVar.t1;
        } else {
            int C1 = oqaVar.C1(this);
            int[] iArr = oqaVar.p1;
            i = C1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (ce9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = ce9Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.S(ce9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - ce9Var.getPaddingTop())) / ((ceil * measuredHeight) - (ce9Var.getMeasuredHeight() - ce9Var.getPaddingTop()));
    }

    @Override // kd9
    public void I() {
        this.f.r1(0, true);
    }

    @Override // kd9
    public final void J(ce9 ce9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < ce9Var.getChildCount(); i2++) {
                View childAt = ce9Var.getChildAt(i2);
                if (childAt instanceof sqa) {
                    i = ((sqa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, ce9Var, true);
            }
        }
    }

    @Override // kd9
    public final void K() {
        this.d = true;
        jpa R = this.f.R(0);
        if (R != null) {
            oqa.q1(R, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r0[1] != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (r5[1] != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0082, code lost:
    
        if (r3[1] != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0086, code lost:
    
        if (r0.l == false) goto L39;
     */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        oqa oqaVar = this.f;
        boolean B = ai3.B(oqaVar.m1);
        dqa[] dqaVarArr = oqaVar.w1;
        if (B) {
            if (dqaVarArr[0].a.size() != 0 || dqaVarArr[0].g) {
                if (dqaVarArr[0].a.size() == 0) {
                    boolean[] zArr = dqaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = dqaVarArr[0].c().size() + dqaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = dqaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        dqa dqaVar = dqaVarArr[0];
        if (dqaVar.o) {
            return dqaVar.e();
        }
        if (dqaVar.a.size() != 0 || dqaVarArr[0].g) {
            if (dqaVarArr[0].a.size() == 0) {
                dqa dqaVar2 = dqaVarArr[0];
                boolean[] zArr3 = dqaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (dqaVarArr[0].e() != 0) {
                return Math.max(dqaVarArr[0].e(), dqaVarArr[0].c().size() + dqaVarArr[0].d());
            }
            size = dqaVarArr[0].c().size() + dqaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            dqa dqaVar3 = dqaVarArr[0];
            boolean[] zArr4 = dqaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = dqaVar3.r;
            if ((z ? dqaVar3.u : dqaVar3.n) != 0) {
                return (z ? dqaVar3.u : dqaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // ie9
    public int d(int i) {
        dqa[] dqaVarArr = this.f.w1;
        if (!this.d && dqaVarArr[0].c().size() == 0) {
            dqa dqaVar = dqaVarArr[0];
            if (!dqaVar.g && dqaVar.l) {
                return 2;
            }
        }
        dqaVarArr[0].getClass();
        dqaVarArr[0].c().size();
        dqaVarArr[0].getClass();
        return 0;
    }

    @Override // ie9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // ie9
    public void t(ef9 ef9Var, int i) {
        oqa oqaVar = this.f;
        int[] iArr = oqaVar.p1;
        dqa[] dqaVarArr = oqaVar.w1;
        if (ef9Var.f == 0) {
            ArrayList c = dqaVarArr[0].c();
            int d = i - dqaVarArr[0].d();
            View view = ef9Var.a;
            if (view instanceof sqa) {
                sqa sqaVar = (sqa) view;
                int messageId = sqaVar.getMessageId();
                int i2 = this == oqaVar.K ? iArr[0] : oqaVar.C1(this) != -1 ? iArr[1] : oqaVar.t1;
                if (d < 0 || d >= c.size()) {
                    sqaVar.k(i2, null, false);
                    sqaVar.i(false, false);
                    return;
                }
                k97 k97Var = (k97) c.get(d);
                boolean z = k97Var.f1() == messageId;
                if (oqaVar.F1) {
                    sqaVar.i(oqaVar.c1[(k97.B0(k97Var.k) > oqaVar.m1 ? 1 : (k97.B0(k97Var.k) == oqaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(k97Var.f1()) >= 0, z);
                } else {
                    sqaVar.i(false, z);
                }
                sqaVar.k(i2, k97Var, false);
            }
        }
    }

    @Override // ie9
    public ef9 x(ViewGroup viewGroup, int i) {
        oqa oqaVar = this.f;
        nvb nvbVar = oqaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            qi H = oqa.H(0, oqaVar.m1, nvbVar, context);
            H.setLayoutParams(new qe9(-1, -1));
            return new md9(H);
        }
        if (this.e == null) {
            this.e = new ss2(viewGroup.getContext(), nvbVar);
        }
        sqa sqaVar = new sqa(context, this.e, oqaVar.y1.getCurrentAccount());
        if (i == 19) {
            sqaVar.x0 = true;
        }
        sqaVar.setGradientView(oqaVar.E);
        if (oqaVar.C1(this) != -1) {
            sqaVar.e0 = true;
        }
        sqaVar.setLayoutParams(new qe9(-1, -2));
        return new md9(sqaVar);
    }
}
