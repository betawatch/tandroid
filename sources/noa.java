// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class noa extends tb9 {
    public final Context c;
    public boolean d;
    public ns2 e;
    public final /* synthetic */ toa f;

    public noa(toa toaVar, Context context) {
        this.f = toaVar;
        this.c = context;
    }

    @Override // kc9
    public boolean D(od9 od9Var) {
        return false;
    }

    @Override // tb9
    public final boolean E(lc9 lc9Var) {
        toa toaVar = this.f;
        if (!toaVar.q0()) {
            int ceil = (int) Math.ceil(e() / ((this == toaVar.K || toaVar.x1(this) != -1) ? toaVar.p1[0] : toaVar.t1));
            if (lc9Var.getChildCount() != 0 && lc9Var.getChildAt(0).getMeasuredHeight() * ceil > lc9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // tb9
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((sna) arrayList.get(i2)).b) {
                return ((sna) arrayList.get(i2)).a;
            }
        }
        return ((sna) z00.g(1, arrayList)).a;
    }

    @Override // tb9
    public final void G(lc9 lc9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = lc9Var.getChildAt(0).getMeasuredHeight();
        toa toaVar = this.f;
        if (toaVar.y1(this) != -1 || this == toaVar.L) {
            i = toaVar.t1;
        } else {
            int x1 = toaVar.x1(this);
            int[] iArr2 = toaVar.p1;
            i = x1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = lc9Var.getMeasuredHeight() - lc9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // tb9
    public final float H(lc9 lc9Var) {
        int i;
        toa toaVar = this.f;
        if (this == toaVar.L || toaVar.y1(this) != -1) {
            i = toaVar.t1;
        } else {
            int x1 = toaVar.x1(this);
            int[] iArr = toaVar.p1;
            i = x1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (lc9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = lc9Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.S(lc9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - lc9Var.getPaddingTop())) / ((ceil * measuredHeight) - (lc9Var.getMeasuredHeight() - lc9Var.getPaddingTop()));
    }

    @Override // tb9
    public void I() {
        this.f.n1(0, true);
    }

    @Override // tb9
    public final void J(lc9 lc9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < lc9Var.getChildCount(); i2++) {
                View childAt = lc9Var.getChildAt(i2);
                if (childAt instanceof xoa) {
                    i = ((xoa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, lc9Var, true);
            }
        }
    }

    @Override // tb9
    public final void K() {
        this.d = true;
        nna P = this.f.P(0);
        if (P != null) {
            toa.m1(P, null, false);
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
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        toa toaVar = this.f;
        boolean B = uh3.B(toaVar.m1);
        ioa[] ioaVarArr = toaVar.w1;
        if (B) {
            if (ioaVarArr[0].a.size() != 0 || ioaVarArr[0].g) {
                if (ioaVarArr[0].a.size() == 0) {
                    boolean[] zArr = ioaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = ioaVarArr[0].c().size() + ioaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = ioaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        ioa ioaVar = ioaVarArr[0];
        if (ioaVar.o) {
            return ioaVar.e();
        }
        if (ioaVar.a.size() != 0 || ioaVarArr[0].g) {
            if (ioaVarArr[0].a.size() == 0) {
                ioa ioaVar2 = ioaVarArr[0];
                boolean[] zArr3 = ioaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (ioaVarArr[0].e() != 0) {
                return Math.max(ioaVarArr[0].e(), ioaVarArr[0].c().size() + ioaVarArr[0].d());
            }
            size = ioaVarArr[0].c().size() + ioaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            ioa ioaVar3 = ioaVarArr[0];
            boolean[] zArr4 = ioaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = ioaVar3.r;
            if ((z ? ioaVar3.u : ioaVar3.n) != 0) {
                return (z ? ioaVar3.u : ioaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // rc9
    public int d(int i) {
        ioa[] ioaVarArr = this.f.w1;
        if (!this.d && ioaVarArr[0].c().size() == 0) {
            ioa ioaVar = ioaVarArr[0];
            if (!ioaVar.g && ioaVar.l) {
                return 2;
            }
        }
        ioaVarArr[0].getClass();
        ioaVarArr[0].c().size();
        ioaVarArr[0].getClass();
        return 0;
    }

    @Override // rc9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // rc9
    public void t(od9 od9Var, int i) {
        toa toaVar = this.f;
        int[] iArr = toaVar.p1;
        ioa[] ioaVarArr = toaVar.w1;
        if (od9Var.f == 0) {
            ArrayList c = ioaVarArr[0].c();
            int d = i - ioaVarArr[0].d();
            View view = od9Var.a;
            if (view instanceof xoa) {
                xoa xoaVar = (xoa) view;
                int messageId = xoaVar.getMessageId();
                int i2 = this == toaVar.K ? iArr[0] : toaVar.x1(this) != -1 ? iArr[1] : toaVar.t1;
                if (d < 0 || d >= c.size()) {
                    xoaVar.k(i2, null, false);
                    xoaVar.i(false, false);
                    return;
                }
                s87 s87Var = (s87) c.get(d);
                boolean z = s87Var.e1() == messageId;
                if (toaVar.F1) {
                    xoaVar.i(toaVar.c1[(s87.B0(s87Var.k) > toaVar.m1 ? 1 : (s87.B0(s87Var.k) == toaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(s87Var.e1()) >= 0, z);
                } else {
                    xoaVar.i(false, z);
                }
                xoaVar.k(i2, s87Var, false);
            }
        }
    }

    @Override // rc9
    public od9 x(ViewGroup viewGroup, int i) {
        toa toaVar = this.f;
        rtb rtbVar = toaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            ji G = toa.G(0, toaVar.m1, rtbVar, context);
            G.setLayoutParams(new ad9(-1, -1));
            return new vb9(G);
        }
        if (this.e == null) {
            this.e = new ns2(viewGroup.getContext(), rtbVar);
        }
        xoa xoaVar = new xoa(context, this.e, toaVar.y1.getCurrentAccount());
        if (i == 19) {
            xoaVar.x0 = true;
        }
        xoaVar.setGradientView(toaVar.E);
        if (toaVar.x1(this) != -1) {
            xoaVar.e0 = true;
        }
        xoaVar.setLayoutParams(new ad9(-1, -2));
        return new vb9(xoaVar);
    }
}
