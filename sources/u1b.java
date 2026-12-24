// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class u1b extends co9 {
    public final Context c;
    public boolean d;
    public qv2 e;
    public final /* synthetic */ a2b f;

    public u1b(a2b a2bVar, Context context) {
        this.f = a2bVar;
        this.c = context;
    }

    @Override // to9
    public boolean D(vp9 vp9Var) {
        return false;
    }

    @Override // co9
    public final boolean E(uo9 uo9Var) {
        a2b a2bVar = this.f;
        if (!a2bVar.w0()) {
            int C1 = a2bVar.C1(this);
            int[] iArr = a2bVar.f1;
            int ceil = (int) Math.ceil(e() / (C1 != -1 ? iArr[1] : iArr[0]));
            if (uo9Var.getChildCount() != 0 && a2b.k1(uo9Var) * ceil > uo9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // co9
    public String F(int i) {
        ArrayList arrayList = this.f.i1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((a1b) arrayList.get(i2)).b) {
                return ((a1b) arrayList.get(i2)).a;
            }
        }
        return ((a1b) y50.g(1, arrayList)).a;
    }

    @Override // co9
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        int k1 = a2b.k1(uo9Var);
        a2b a2bVar = this.f;
        int C1 = a2bVar.C1(this);
        int[] iArr2 = a2bVar.f1;
        int i = C1 != -1 ? iArr2[1] : iArr2[0];
        int ceil = (int) (Math.ceil(e() / i) * k1);
        int measuredHeight = uo9Var.getMeasuredHeight() - uo9Var.getPaddingTop();
        if (k1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight);
            iArr[0] = ((int) (f2 / k1)) * i;
            iArr[1] = ((int) f2) % k1;
        }
    }

    @Override // co9
    public final float H(uo9 uo9Var) {
        a2b a2bVar = this.f;
        int C1 = a2bVar.C1(this);
        int[] iArr = a2bVar.f1;
        int i = C1 != -1 ? iArr[1] : iArr[0];
        int ceil = (int) Math.ceil(e() / i);
        if (uo9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int k1 = a2b.k1(uo9Var);
        if (RecyclerView.U(uo9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * k1) - (r2.getTop() - uo9Var.getPaddingTop())) / ((ceil * k1) - (uo9Var.getMeasuredHeight() - uo9Var.getPaddingTop()));
    }

    @Override // co9
    public void I() {
        this.f.t1(0, true);
    }

    @Override // co9
    public final void J(uo9 uo9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < uo9Var.getChildCount(); i2++) {
                View childAt = uo9Var.getChildAt(i2);
                if (childAt instanceof d2b) {
                    i = ((d2b) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, uo9Var, true);
            }
        }
    }

    @Override // co9
    public final void K() {
        this.d = true;
        w0b Q = this.f.Q(0);
        if (Q != null) {
            a2b.s1(Q, null, false);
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        a2b a2bVar = this.f;
        boolean B = km3.B(a2bVar.c1);
        p1b[] p1bVarArr = a2bVar.i1;
        if (B) {
            if (p1bVarArr[0].a.size() != 0 || p1bVarArr[0].g) {
                if (p1bVarArr[0].a.size() == 0) {
                    boolean[] zArr = p1bVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                p1b p1bVar = p1bVarArr[0];
                size = p1bVar.a.size() + p1bVar.m;
                if (size != 0) {
                    boolean[] zArr2 = p1bVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        p1b p1bVar2 = p1bVarArr[0];
        if (p1bVar2.o) {
            return p1bVar2.c();
        }
        if (p1bVar2.a.size() != 0 || p1bVarArr[0].g) {
            if (p1bVarArr[0].a.size() == 0) {
                p1b p1bVar3 = p1bVarArr[0];
                boolean[] zArr3 = p1bVar3.i;
                if (zArr3[0]) {
                }
            }
            if (p1bVarArr[0].c() != 0) {
                int c = p1bVarArr[0].c();
                p1b p1bVar4 = p1bVarArr[0];
                return Math.max(c, p1bVar4.a.size() + p1bVar4.m);
            }
            p1b p1bVar5 = p1bVarArr[0];
            size = p1bVar5.a.size() + p1bVar5.m;
            if (size == 0) {
                return size;
            }
            p1b p1bVar6 = p1bVarArr[0];
            boolean[] zArr4 = p1bVar6.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            int i = p1bVar6.n;
            if (i != 0) {
                return size + i;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // zo9
    public int d(int i) {
        p1b[] p1bVarArr = this.f.i1;
        if (!this.d && p1bVarArr[0].a.size() == 0) {
            p1b p1bVar = p1bVarArr[0];
            if (!p1bVar.g && p1bVar.l) {
                return 2;
            }
        }
        p1b p1bVar2 = p1bVarArr[0];
        int i2 = p1bVar2.m;
        p1bVar2.a.size();
        int i3 = p1bVarArr[0].m;
        return 0;
    }

    @Override // zo9
    public int e() {
        return this.f.i1[0].c();
    }

    @Override // zo9
    public void t(vp9 vp9Var, int i) {
        if (vp9Var.f == 0) {
            a2b a2bVar = this.f;
            p1b p1bVar = a2bVar.i1[0];
            ArrayList arrayList = p1bVar.a;
            int i2 = i - p1bVar.m;
            View view = vp9Var.a;
            if (view instanceof d2b) {
                d2b d2bVar = (d2b) view;
                int messageId = d2bVar.getMessageId();
                int C1 = a2bVar.C1(this);
                int[] iArr = a2bVar.f1;
                int i3 = C1 != -1 ? iArr[1] : iArr[0];
                if (i2 < 0 || i2 >= arrayList.size()) {
                    d2bVar.k(i3, null, false);
                    d2bVar.j(false, false);
                    return;
                }
                fi7 fi7Var = (fi7) arrayList.get(i2);
                boolean z = fi7Var.i1() == messageId;
                if (a2bVar.r1) {
                    d2bVar.j(a2bVar.S0[(fi7.E0(fi7Var.k) > a2bVar.c1 ? 1 : (fi7.E0(fi7Var.k) == a2bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(fi7Var.i1()) >= 0, z);
                } else {
                    d2bVar.j(false, z);
                }
                d2bVar.k(i3, fi7Var, false);
            }
        }
    }

    @Override // zo9
    public vp9 x(ViewGroup viewGroup, int i) {
        a2b a2bVar = this.f;
        h8c h8cVar = a2bVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            xj G = a2b.G(0, a2bVar.c1, h8cVar, context);
            G.setLayoutParams(new hp9(-1, -1));
            return new eo9(G);
        }
        if (this.e == null) {
            this.e = new qv2(viewGroup.getContext(), h8cVar);
        }
        d2b d2bVar = new d2b(context, this.e, a2bVar.k1.getCurrentAccount());
        d2bVar.setSpaced(true);
        if (i == 19) {
            d2bVar.A0 = true;
        }
        d2bVar.setGradientView(a2bVar.b);
        if (a2bVar.C1(this) != -1) {
            d2bVar.h0 = true;
        }
        d2bVar.setLayoutParams(new hp9(-1, -2));
        return new eo9(d2bVar);
    }
}
