// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class ksa extends lf9 {
    public final Context c;
    public boolean d;
    public it2 e;
    public final /* synthetic */ qsa f;

    public ksa(qsa qsaVar, Context context) {
        this.f = qsaVar;
        this.c = context;
    }

    @Override // cg9
    public boolean D(eh9 eh9Var) {
        return false;
    }

    @Override // lf9
    public final boolean E(dg9 dg9Var) {
        qsa qsaVar = this.f;
        if (!qsaVar.u0()) {
            int ceil = (int) Math.ceil(e() / ((this == qsaVar.K || qsaVar.C1(this) != -1) ? qsaVar.p1[0] : qsaVar.t1));
            if (dg9Var.getChildCount() != 0 && dg9Var.getChildAt(0).getMeasuredHeight() * ceil > dg9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // lf9
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((qra) arrayList.get(i2)).b) {
                return ((qra) arrayList.get(i2)).a;
            }
        }
        return ((qra) o40.h(1, arrayList)).a;
    }

    @Override // lf9
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = dg9Var.getChildAt(0).getMeasuredHeight();
        qsa qsaVar = this.f;
        if (qsaVar.D1(this) != -1 || this == qsaVar.L) {
            i = qsaVar.t1;
        } else {
            int C1 = qsaVar.C1(this);
            int[] iArr2 = qsaVar.p1;
            i = C1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = dg9Var.getMeasuredHeight() - dg9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // lf9
    public final float H(dg9 dg9Var) {
        int i;
        qsa qsaVar = this.f;
        if (this == qsaVar.L || qsaVar.D1(this) != -1) {
            i = qsaVar.t1;
        } else {
            int C1 = qsaVar.C1(this);
            int[] iArr = qsaVar.p1;
            i = C1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (dg9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = dg9Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.T(dg9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - dg9Var.getPaddingTop())) / ((ceil * measuredHeight) - (dg9Var.getMeasuredHeight() - dg9Var.getPaddingTop()));
    }

    @Override // lf9
    public void I() {
        this.f.r1(0, true);
    }

    @Override // lf9
    public final void J(dg9 dg9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < dg9Var.getChildCount(); i2++) {
                View childAt = dg9Var.getChildAt(i2);
                if (childAt instanceof tsa) {
                    i = ((tsa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, dg9Var, true);
            }
        }
    }

    @Override // lf9
    public final void K() {
        this.d = true;
        kra R = this.f.R(0);
        if (R != null) {
            qsa.q1(R, null, false);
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
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        qsa qsaVar = this.f;
        boolean B = si3.B(qsaVar.m1);
        fsa[] fsaVarArr = qsaVar.w1;
        if (B) {
            if (fsaVarArr[0].a.size() != 0 || fsaVarArr[0].g) {
                if (fsaVarArr[0].a.size() == 0) {
                    boolean[] zArr = fsaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = fsaVarArr[0].c().size() + fsaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = fsaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        fsa fsaVar = fsaVarArr[0];
        if (fsaVar.o) {
            return fsaVar.e();
        }
        if (fsaVar.a.size() != 0 || fsaVarArr[0].g) {
            if (fsaVarArr[0].a.size() == 0) {
                fsa fsaVar2 = fsaVarArr[0];
                boolean[] zArr3 = fsaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (fsaVarArr[0].e() != 0) {
                return Math.max(fsaVarArr[0].e(), fsaVarArr[0].c().size() + fsaVarArr[0].d());
            }
            size = fsaVarArr[0].c().size() + fsaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            fsa fsaVar3 = fsaVarArr[0];
            boolean[] zArr4 = fsaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = fsaVar3.r;
            if ((z ? fsaVar3.u : fsaVar3.n) != 0) {
                return (z ? fsaVar3.u : fsaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // ig9
    public int d(int i) {
        fsa[] fsaVarArr = this.f.w1;
        if (!this.d && fsaVarArr[0].c().size() == 0) {
            fsa fsaVar = fsaVarArr[0];
            if (!fsaVar.g && fsaVar.l) {
                return 2;
            }
        }
        fsaVarArr[0].getClass();
        fsaVarArr[0].c().size();
        fsaVarArr[0].getClass();
        return 0;
    }

    @Override // ig9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // ig9
    public void t(eh9 eh9Var, int i) {
        qsa qsaVar = this.f;
        int[] iArr = qsaVar.p1;
        fsa[] fsaVarArr = qsaVar.w1;
        if (eh9Var.f == 0) {
            ArrayList c = fsaVarArr[0].c();
            int d = i - fsaVarArr[0].d();
            View view = eh9Var.a;
            if (view instanceof tsa) {
                tsa tsaVar = (tsa) view;
                int messageId = tsaVar.getMessageId();
                int i2 = this == qsaVar.K ? iArr[0] : qsaVar.C1(this) != -1 ? iArr[1] : qsaVar.t1;
                if (d < 0 || d >= c.size()) {
                    tsaVar.k(i2, null, false);
                    tsaVar.i(false, false);
                    return;
                }
                ab7 ab7Var = (ab7) c.get(d);
                boolean z = ab7Var.f1() == messageId;
                if (qsaVar.F1) {
                    tsaVar.i(qsaVar.c1[(ab7.B0(ab7Var.k) > qsaVar.m1 ? 1 : (ab7.B0(ab7Var.k) == qsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ab7Var.f1()) >= 0, z);
                } else {
                    tsaVar.i(false, z);
                }
                tsaVar.k(i2, ab7Var, false);
            }
        }
    }

    @Override // ig9
    public eh9 x(ViewGroup viewGroup, int i) {
        qsa qsaVar = this.f;
        yxb yxbVar = qsaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wi H = qsa.H(0, qsaVar.m1, yxbVar, context);
            H.setLayoutParams(new qg9(-1, -1));
            return new nf9(H);
        }
        if (this.e == null) {
            this.e = new it2(viewGroup.getContext(), yxbVar);
        }
        tsa tsaVar = new tsa(context, this.e, qsaVar.y1.getCurrentAccount());
        if (i == 19) {
            tsaVar.x0 = true;
        }
        tsaVar.setGradientView(qsaVar.E);
        if (qsaVar.C1(this) != -1) {
            tsaVar.e0 = true;
        }
        tsaVar.setLayoutParams(new qg9(-1, -2));
        return new nf9(tsaVar);
    }
}
