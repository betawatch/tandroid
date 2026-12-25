// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class u0b extends cn9 {
    public final Context c;
    public boolean d;
    public ov2 e;
    public final /* synthetic */ a1b f;

    public u0b(a1b a1bVar, Context context) {
        this.f = a1bVar;
        this.c = context;
    }

    @Override // tn9
    public boolean D(vo9 vo9Var) {
        return false;
    }

    @Override // cn9
    public final boolean E(un9 un9Var) {
        a1b a1bVar = this.f;
        if (!a1bVar.w0()) {
            int C1 = a1bVar.C1(this);
            int[] iArr = a1bVar.f1;
            int ceil = (int) Math.ceil(e() / (C1 != -1 ? iArr[1] : iArr[0]));
            if (un9Var.getChildCount() != 0 && a1b.k1(un9Var) * ceil > un9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // cn9
    public String F(int i) {
        ArrayList arrayList = this.f.i1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((a0b) arrayList.get(i2)).b) {
                return ((a0b) arrayList.get(i2)).a;
            }
        }
        return ((a0b) y50.g(1, arrayList)).a;
    }

    @Override // cn9
    public final void G(un9 un9Var, float f, int[] iArr) {
        int k1 = a1b.k1(un9Var);
        a1b a1bVar = this.f;
        int C1 = a1bVar.C1(this);
        int[] iArr2 = a1bVar.f1;
        int i = C1 != -1 ? iArr2[1] : iArr2[0];
        int ceil = (int) (Math.ceil(e() / i) * k1);
        int measuredHeight = un9Var.getMeasuredHeight() - un9Var.getPaddingTop();
        if (k1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight);
            iArr[0] = ((int) (f2 / k1)) * i;
            iArr[1] = ((int) f2) % k1;
        }
    }

    @Override // cn9
    public final float H(un9 un9Var) {
        a1b a1bVar = this.f;
        int C1 = a1bVar.C1(this);
        int[] iArr = a1bVar.f1;
        int i = C1 != -1 ? iArr[1] : iArr[0];
        int ceil = (int) Math.ceil(e() / i);
        if (un9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int k1 = a1b.k1(un9Var);
        if (RecyclerView.U(un9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * k1) - (r2.getTop() - un9Var.getPaddingTop())) / ((ceil * k1) - (un9Var.getMeasuredHeight() - un9Var.getPaddingTop()));
    }

    @Override // cn9
    public void I() {
        this.f.t1(0, true);
    }

    @Override // cn9
    public final void J(un9 un9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < un9Var.getChildCount(); i2++) {
                View childAt = un9Var.getChildAt(i2);
                if (childAt instanceof d1b) {
                    i = ((d1b) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, un9Var, true);
            }
        }
    }

    @Override // cn9
    public final void K() {
        this.d = true;
        wza Q = this.f.Q(0);
        if (Q != null) {
            a1b.s1(Q, null, false);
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        a1b a1bVar = this.f;
        boolean B = im3.B(a1bVar.c1);
        p0b[] p0bVarArr = a1bVar.i1;
        if (B) {
            if (p0bVarArr[0].a.size() != 0 || p0bVarArr[0].g) {
                if (p0bVarArr[0].a.size() == 0) {
                    boolean[] zArr = p0bVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                p0b p0bVar = p0bVarArr[0];
                size = p0bVar.a.size() + p0bVar.m;
                if (size != 0) {
                    boolean[] zArr2 = p0bVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        p0b p0bVar2 = p0bVarArr[0];
        if (p0bVar2.o) {
            return p0bVar2.c();
        }
        if (p0bVar2.a.size() != 0 || p0bVarArr[0].g) {
            if (p0bVarArr[0].a.size() == 0) {
                p0b p0bVar3 = p0bVarArr[0];
                boolean[] zArr3 = p0bVar3.i;
                if (zArr3[0]) {
                }
            }
            if (p0bVarArr[0].c() != 0) {
                int c = p0bVarArr[0].c();
                p0b p0bVar4 = p0bVarArr[0];
                return Math.max(c, p0bVar4.a.size() + p0bVar4.m);
            }
            p0b p0bVar5 = p0bVarArr[0];
            size = p0bVar5.a.size() + p0bVar5.m;
            if (size == 0) {
                return size;
            }
            p0b p0bVar6 = p0bVarArr[0];
            boolean[] zArr4 = p0bVar6.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            int i = p0bVar6.n;
            if (i != 0) {
                return size + i;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // zn9
    public int d(int i) {
        p0b[] p0bVarArr = this.f.i1;
        if (!this.d && p0bVarArr[0].a.size() == 0) {
            p0b p0bVar = p0bVarArr[0];
            if (!p0bVar.g && p0bVar.l) {
                return 2;
            }
        }
        p0b p0bVar2 = p0bVarArr[0];
        int i2 = p0bVar2.m;
        p0bVar2.a.size();
        int i3 = p0bVarArr[0].m;
        return 0;
    }

    @Override // zn9
    public int e() {
        return this.f.i1[0].c();
    }

    @Override // zn9
    public void t(vo9 vo9Var, int i) {
        if (vo9Var.f == 0) {
            a1b a1bVar = this.f;
            p0b p0bVar = a1bVar.i1[0];
            ArrayList arrayList = p0bVar.a;
            int i2 = i - p0bVar.m;
            View view = vo9Var.a;
            if (view instanceof d1b) {
                d1b d1bVar = (d1b) view;
                int messageId = d1bVar.getMessageId();
                int C1 = a1bVar.C1(this);
                int[] iArr = a1bVar.f1;
                int i3 = C1 != -1 ? iArr[1] : iArr[0];
                if (i2 < 0 || i2 >= arrayList.size()) {
                    d1bVar.k(i3, null, false);
                    d1bVar.j(false, false);
                    return;
                }
                qh7 qh7Var = (qh7) arrayList.get(i2);
                boolean z = qh7Var.i1() == messageId;
                if (a1bVar.r1) {
                    d1bVar.j(a1bVar.S0[(qh7.E0(qh7Var.k) > a1bVar.c1 ? 1 : (qh7.E0(qh7Var.k) == a1bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(qh7Var.i1()) >= 0, z);
                } else {
                    d1bVar.j(false, z);
                }
                d1bVar.k(i3, qh7Var, false);
            }
        }
    }

    @Override // zn9
    public vo9 x(ViewGroup viewGroup, int i) {
        a1b a1bVar = this.f;
        z6c z6cVar = a1bVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            xj G = a1b.G(0, a1bVar.c1, z6cVar, context);
            G.setLayoutParams(new ho9(-1, -1));
            return new en9(G);
        }
        if (this.e == null) {
            this.e = new ov2(viewGroup.getContext(), z6cVar);
        }
        d1b d1bVar = new d1b(context, this.e, a1bVar.k1.getCurrentAccount());
        d1bVar.setSpaced(true);
        if (i == 19) {
            d1bVar.A0 = true;
        }
        d1bVar.setGradientView(a1bVar.b);
        if (a1bVar.C1(this) != -1) {
            d1bVar.h0 = true;
        }
        d1bVar.setLayoutParams(new ho9(-1, -2));
        return new en9(d1bVar);
    }
}
