// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class n0b extends xm9 {
    public final Context c;
    public boolean d;
    public hv2 e;
    public final /* synthetic */ t0b f;

    public n0b(t0b t0bVar, Context context) {
        this.f = t0bVar;
        this.c = context;
    }

    @Override // on9
    public boolean D(qo9 qo9Var) {
        return false;
    }

    @Override // xm9
    public final boolean E(pn9 pn9Var) {
        t0b t0bVar = this.f;
        if (!t0bVar.w0()) {
            int C1 = t0bVar.C1(this);
            int[] iArr = t0bVar.f1;
            int ceil = (int) Math.ceil(e() / (C1 != -1 ? iArr[1] : iArr[0]));
            if (pn9Var.getChildCount() != 0 && t0b.k1(pn9Var) * ceil > pn9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // xm9
    public String F(int i) {
        ArrayList arrayList = this.f.i1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((tza) arrayList.get(i2)).b) {
                return ((tza) arrayList.get(i2)).a;
            }
        }
        return ((tza) w50.g(1, arrayList)).a;
    }

    @Override // xm9
    public final void G(pn9 pn9Var, float f, int[] iArr) {
        int k1 = t0b.k1(pn9Var);
        t0b t0bVar = this.f;
        int C1 = t0bVar.C1(this);
        int[] iArr2 = t0bVar.f1;
        int i = C1 != -1 ? iArr2[1] : iArr2[0];
        int ceil = (int) (Math.ceil(e() / i) * k1);
        int measuredHeight = pn9Var.getMeasuredHeight() - pn9Var.getPaddingTop();
        if (k1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight);
            iArr[0] = ((int) (f2 / k1)) * i;
            iArr[1] = ((int) f2) % k1;
        }
    }

    @Override // xm9
    public final float H(pn9 pn9Var) {
        t0b t0bVar = this.f;
        int C1 = t0bVar.C1(this);
        int[] iArr = t0bVar.f1;
        int i = C1 != -1 ? iArr[1] : iArr[0];
        int ceil = (int) Math.ceil(e() / i);
        if (pn9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int k1 = t0b.k1(pn9Var);
        if (RecyclerView.U(pn9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * k1) - (r2.getTop() - pn9Var.getPaddingTop())) / ((ceil * k1) - (pn9Var.getMeasuredHeight() - pn9Var.getPaddingTop()));
    }

    @Override // xm9
    public void I() {
        this.f.t1(0, true);
    }

    @Override // xm9
    public final void J(pn9 pn9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < pn9Var.getChildCount(); i2++) {
                View childAt = pn9Var.getChildAt(i2);
                if (childAt instanceof w0b) {
                    i = ((w0b) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, pn9Var, true);
            }
        }
    }

    @Override // xm9
    public final void K() {
        this.d = true;
        pza Q = this.f.Q(0);
        if (Q != null) {
            t0b.s1(Q, null, false);
        }
    }

    public int L(int i) {
        return this.f.i1[0].m + i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r0[1] != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r5[1] != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007c, code lost:
    
        if (r3[1] != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
    
        if (r0.l == false) goto L39;
     */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        t0b t0bVar = this.f;
        boolean B = cm3.B(t0bVar.c1);
        i0b[] i0bVarArr = t0bVar.i1;
        if (B) {
            if (i0bVarArr[0].a.size() != 0 || i0bVarArr[0].g) {
                if (i0bVarArr[0].a.size() == 0) {
                    boolean[] zArr = i0bVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                i0b i0bVar = i0bVarArr[0];
                size = i0bVar.a.size() + i0bVar.m;
                if (size != 0) {
                    boolean[] zArr2 = i0bVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        i0b i0bVar2 = i0bVarArr[0];
        if (i0bVar2.o) {
            return i0bVar2.c();
        }
        if (i0bVar2.a.size() != 0 || i0bVarArr[0].g) {
            if (i0bVarArr[0].a.size() == 0) {
                i0b i0bVar3 = i0bVarArr[0];
                boolean[] zArr3 = i0bVar3.i;
                if (zArr3[0]) {
                }
            }
            if (i0bVarArr[0].c() != 0) {
                int c = i0bVarArr[0].c();
                i0b i0bVar4 = i0bVarArr[0];
                return Math.max(c, i0bVar4.a.size() + i0bVar4.m);
            }
            i0b i0bVar5 = i0bVarArr[0];
            size = i0bVar5.a.size() + i0bVar5.m;
            if (size == 0) {
                return size;
            }
            i0b i0bVar6 = i0bVarArr[0];
            boolean[] zArr4 = i0bVar6.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            int i = i0bVar6.n;
            if (i != 0) {
                return size + i;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // un9
    public int d(int i) {
        i0b[] i0bVarArr = this.f.i1;
        if (!this.d && i0bVarArr[0].a.size() == 0) {
            i0b i0bVar = i0bVarArr[0];
            if (!i0bVar.g && i0bVar.l) {
                return 2;
            }
        }
        i0b i0bVar2 = i0bVarArr[0];
        int i2 = i0bVar2.m;
        i0bVar2.a.size();
        int i3 = i0bVarArr[0].m;
        return 0;
    }

    @Override // un9
    public int e() {
        return this.f.i1[0].c();
    }

    @Override // un9
    public void t(qo9 qo9Var, int i) {
        if (qo9Var.f == 0) {
            t0b t0bVar = this.f;
            i0b i0bVar = t0bVar.i1[0];
            ArrayList arrayList = i0bVar.a;
            int i2 = i - i0bVar.m;
            View view = qo9Var.a;
            if (view instanceof w0b) {
                w0b w0bVar = (w0b) view;
                int messageId = w0bVar.getMessageId();
                int C1 = t0bVar.C1(this);
                int[] iArr = t0bVar.f1;
                int i3 = C1 != -1 ? iArr[1] : iArr[0];
                if (i2 < 0 || i2 >= arrayList.size()) {
                    w0bVar.k(i3, null, false);
                    w0bVar.j(false, false);
                    return;
                }
                hh7 hh7Var = (hh7) arrayList.get(i2);
                boolean z = hh7Var.i1() == messageId;
                if (t0bVar.r1) {
                    w0bVar.j(t0bVar.S0[(hh7.E0(hh7Var.k) > t0bVar.c1 ? 1 : (hh7.E0(hh7Var.k) == t0bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(hh7Var.i1()) >= 0, z);
                } else {
                    w0bVar.j(false, z);
                }
                w0bVar.k(i3, hh7Var, false);
            }
        }
    }

    @Override // un9
    public qo9 x(ViewGroup viewGroup, int i) {
        t0b t0bVar = this.f;
        bqd bqdVar = t0bVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wj G = t0b.G(0, t0bVar.c1, bqdVar, context);
            G.setLayoutParams(new co9(-1, -1));
            return new zm9(G);
        }
        if (this.e == null) {
            this.e = new hv2(viewGroup.getContext(), bqdVar);
        }
        w0b w0bVar = new w0b(context, this.e, t0bVar.k1.getCurrentAccount());
        w0bVar.setSpaced(true);
        if (i == 19) {
            w0bVar.A0 = true;
        }
        w0bVar.setGradientView(t0bVar.b);
        if (t0bVar.C1(this) != -1) {
            w0bVar.h0 = true;
        }
        w0bVar.setLayoutParams(new co9(-1, -2));
        return new zm9(w0bVar);
    }
}
