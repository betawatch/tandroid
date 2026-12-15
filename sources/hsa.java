// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class hsa extends if9 {
    public final Context c;
    public boolean d;
    public it2 e;
    public final /* synthetic */ nsa f;

    public hsa(nsa nsaVar, Context context) {
        this.f = nsaVar;
        this.c = context;
    }

    @Override // zf9
    public boolean D(bh9 bh9Var) {
        return false;
    }

    @Override // if9
    public final boolean E(ag9 ag9Var) {
        nsa nsaVar = this.f;
        if (!nsaVar.u0()) {
            int ceil = (int) Math.ceil(e() / ((this == nsaVar.K || nsaVar.C1(this) != -1) ? nsaVar.p1[0] : nsaVar.t1));
            if (ag9Var.getChildCount() != 0 && ag9Var.getChildAt(0).getMeasuredHeight() * ceil > ag9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // if9
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((nra) arrayList.get(i2)).b) {
                return ((nra) arrayList.get(i2)).a;
            }
        }
        return ((nra) o40.h(1, arrayList)).a;
    }

    @Override // if9
    public final void G(ag9 ag9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ag9Var.getChildAt(0).getMeasuredHeight();
        nsa nsaVar = this.f;
        if (nsaVar.D1(this) != -1 || this == nsaVar.L) {
            i = nsaVar.t1;
        } else {
            int C1 = nsaVar.C1(this);
            int[] iArr2 = nsaVar.p1;
            i = C1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = ag9Var.getMeasuredHeight() - ag9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // if9
    public final float H(ag9 ag9Var) {
        int i;
        nsa nsaVar = this.f;
        if (this == nsaVar.L || nsaVar.D1(this) != -1) {
            i = nsaVar.t1;
        } else {
            int C1 = nsaVar.C1(this);
            int[] iArr = nsaVar.p1;
            i = C1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (ag9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = ag9Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.T(ag9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - ag9Var.getPaddingTop())) / ((ceil * measuredHeight) - (ag9Var.getMeasuredHeight() - ag9Var.getPaddingTop()));
    }

    @Override // if9
    public void I() {
        this.f.r1(0, true);
    }

    @Override // if9
    public final void J(ag9 ag9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < ag9Var.getChildCount(); i2++) {
                View childAt = ag9Var.getChildAt(i2);
                if (childAt instanceof qsa) {
                    i = ((qsa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, ag9Var, true);
            }
        }
    }

    @Override // if9
    public final void K() {
        this.d = true;
        gra R = this.f.R(0);
        if (R != null) {
            nsa.q1(R, null, false);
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
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        nsa nsaVar = this.f;
        boolean B = ri3.B(nsaVar.m1);
        csa[] csaVarArr = nsaVar.w1;
        if (B) {
            if (csaVarArr[0].a.size() != 0 || csaVarArr[0].g) {
                if (csaVarArr[0].a.size() == 0) {
                    boolean[] zArr = csaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = csaVarArr[0].c().size() + csaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = csaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        csa csaVar = csaVarArr[0];
        if (csaVar.o) {
            return csaVar.e();
        }
        if (csaVar.a.size() != 0 || csaVarArr[0].g) {
            if (csaVarArr[0].a.size() == 0) {
                csa csaVar2 = csaVarArr[0];
                boolean[] zArr3 = csaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (csaVarArr[0].e() != 0) {
                return Math.max(csaVarArr[0].e(), csaVarArr[0].c().size() + csaVarArr[0].d());
            }
            size = csaVarArr[0].c().size() + csaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            csa csaVar3 = csaVarArr[0];
            boolean[] zArr4 = csaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = csaVar3.r;
            if ((z ? csaVar3.u : csaVar3.n) != 0) {
                return (z ? csaVar3.u : csaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // fg9
    public int d(int i) {
        csa[] csaVarArr = this.f.w1;
        if (!this.d && csaVarArr[0].c().size() == 0) {
            csa csaVar = csaVarArr[0];
            if (!csaVar.g && csaVar.l) {
                return 2;
            }
        }
        csaVarArr[0].getClass();
        csaVarArr[0].c().size();
        csaVarArr[0].getClass();
        return 0;
    }

    @Override // fg9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // fg9
    public void t(bh9 bh9Var, int i) {
        nsa nsaVar = this.f;
        int[] iArr = nsaVar.p1;
        csa[] csaVarArr = nsaVar.w1;
        if (bh9Var.f == 0) {
            ArrayList c = csaVarArr[0].c();
            int d = i - csaVarArr[0].d();
            View view = bh9Var.a;
            if (view instanceof qsa) {
                qsa qsaVar = (qsa) view;
                int messageId = qsaVar.getMessageId();
                int i2 = this == nsaVar.K ? iArr[0] : nsaVar.C1(this) != -1 ? iArr[1] : nsaVar.t1;
                if (d < 0 || d >= c.size()) {
                    qsaVar.k(i2, null, false);
                    qsaVar.i(false, false);
                    return;
                }
                xa7 xa7Var = (xa7) c.get(d);
                boolean z = xa7Var.f1() == messageId;
                if (nsaVar.F1) {
                    qsaVar.i(nsaVar.c1[(xa7.B0(xa7Var.k) > nsaVar.m1 ? 1 : (xa7.B0(xa7Var.k) == nsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var.f1()) >= 0, z);
                } else {
                    qsaVar.i(false, z);
                }
                qsaVar.k(i2, xa7Var, false);
            }
        }
    }

    @Override // fg9
    public bh9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.f;
        rxb rxbVar = nsaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wi H = nsa.H(0, nsaVar.m1, rxbVar, context);
            H.setLayoutParams(new ng9(-1, -1));
            return new kf9(H);
        }
        if (this.e == null) {
            this.e = new it2(viewGroup.getContext(), rxbVar);
        }
        qsa qsaVar = new qsa(context, this.e, nsaVar.y1.getCurrentAccount());
        if (i == 19) {
            qsaVar.x0 = true;
        }
        qsaVar.setGradientView(nsaVar.E);
        if (nsaVar.C1(this) != -1) {
            qsaVar.e0 = true;
        }
        qsaVar.setLayoutParams(new ng9(-1, -2));
        return new kf9(qsaVar);
    }
}
