// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class m1b extends wn9 {
    public final Context c;
    public boolean d;
    public iv2 e;
    public final /* synthetic */ s1b f;

    public m1b(s1b s1bVar, Context context) {
        this.f = s1bVar;
        this.c = context;
    }

    @Override // no9
    public boolean D(pp9 pp9Var) {
        return false;
    }

    @Override // wn9
    public final boolean E(oo9 oo9Var) {
        s1b s1bVar = this.f;
        if (!s1bVar.w0()) {
            int C1 = s1bVar.C1(this);
            int[] iArr = s1bVar.f1;
            int ceil = (int) Math.ceil(e() / (C1 != -1 ? iArr[1] : iArr[0]));
            if (oo9Var.getChildCount() != 0 && s1b.k1(oo9Var) * ceil > oo9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // wn9
    public String F(int i) {
        ArrayList arrayList = this.f.i1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((s0b) arrayList.get(i2)).b) {
                return ((s0b) arrayList.get(i2)).a;
            }
        }
        return ((s0b) w50.g(1, arrayList)).a;
    }

    @Override // wn9
    public final void G(oo9 oo9Var, float f, int[] iArr) {
        int k1 = s1b.k1(oo9Var);
        s1b s1bVar = this.f;
        int C1 = s1bVar.C1(this);
        int[] iArr2 = s1bVar.f1;
        int i = C1 != -1 ? iArr2[1] : iArr2[0];
        int ceil = (int) (Math.ceil(e() / i) * k1);
        int measuredHeight = oo9Var.getMeasuredHeight() - oo9Var.getPaddingTop();
        if (k1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight);
            iArr[0] = ((int) (f2 / k1)) * i;
            iArr[1] = ((int) f2) % k1;
        }
    }

    @Override // wn9
    public final float H(oo9 oo9Var) {
        s1b s1bVar = this.f;
        int C1 = s1bVar.C1(this);
        int[] iArr = s1bVar.f1;
        int i = C1 != -1 ? iArr[1] : iArr[0];
        int ceil = (int) Math.ceil(e() / i);
        if (oo9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int k1 = s1b.k1(oo9Var);
        if (RecyclerView.U(oo9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * k1) - (r2.getTop() - oo9Var.getPaddingTop())) / ((ceil * k1) - (oo9Var.getMeasuredHeight() - oo9Var.getPaddingTop()));
    }

    @Override // wn9
    public void I() {
        this.f.t1(0, true);
    }

    @Override // wn9
    public final void J(oo9 oo9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < oo9Var.getChildCount(); i2++) {
                View childAt = oo9Var.getChildAt(i2);
                if (childAt instanceof v1b) {
                    i = ((v1b) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, oo9Var, true);
            }
        }
    }

    @Override // wn9
    public final void K() {
        this.d = true;
        o0b Q = this.f.Q(0);
        if (Q != null) {
            s1b.s1(Q, null, false);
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
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        s1b s1bVar = this.f;
        boolean B = dm3.B(s1bVar.c1);
        h1b[] h1bVarArr = s1bVar.i1;
        if (B) {
            if (h1bVarArr[0].a.size() != 0 || h1bVarArr[0].g) {
                if (h1bVarArr[0].a.size() == 0) {
                    boolean[] zArr = h1bVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                h1b h1bVar = h1bVarArr[0];
                size = h1bVar.a.size() + h1bVar.m;
                if (size != 0) {
                    boolean[] zArr2 = h1bVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        h1b h1bVar2 = h1bVarArr[0];
        if (h1bVar2.o) {
            return h1bVar2.c();
        }
        if (h1bVar2.a.size() != 0 || h1bVarArr[0].g) {
            if (h1bVarArr[0].a.size() == 0) {
                h1b h1bVar3 = h1bVarArr[0];
                boolean[] zArr3 = h1bVar3.i;
                if (zArr3[0]) {
                }
            }
            if (h1bVarArr[0].c() != 0) {
                int c = h1bVarArr[0].c();
                h1b h1bVar4 = h1bVarArr[0];
                return Math.max(c, h1bVar4.a.size() + h1bVar4.m);
            }
            h1b h1bVar5 = h1bVarArr[0];
            size = h1bVar5.a.size() + h1bVar5.m;
            if (size == 0) {
                return size;
            }
            h1b h1bVar6 = h1bVarArr[0];
            boolean[] zArr4 = h1bVar6.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            int i = h1bVar6.n;
            if (i != 0) {
                return size + i;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // to9
    public int d(int i) {
        h1b[] h1bVarArr = this.f.i1;
        if (!this.d && h1bVarArr[0].a.size() == 0) {
            h1b h1bVar = h1bVarArr[0];
            if (!h1bVar.g && h1bVar.l) {
                return 2;
            }
        }
        h1b h1bVar2 = h1bVarArr[0];
        int i2 = h1bVar2.m;
        h1bVar2.a.size();
        int i3 = h1bVarArr[0].m;
        return 0;
    }

    @Override // to9
    public int e() {
        return this.f.i1[0].c();
    }

    @Override // to9
    public void t(pp9 pp9Var, int i) {
        if (pp9Var.f == 0) {
            s1b s1bVar = this.f;
            h1b h1bVar = s1bVar.i1[0];
            ArrayList arrayList = h1bVar.a;
            int i2 = i - h1bVar.m;
            View view = pp9Var.a;
            if (view instanceof v1b) {
                v1b v1bVar = (v1b) view;
                int messageId = v1bVar.getMessageId();
                int C1 = s1bVar.C1(this);
                int[] iArr = s1bVar.f1;
                int i3 = C1 != -1 ? iArr[1] : iArr[0];
                if (i2 < 0 || i2 >= arrayList.size()) {
                    v1bVar.k(i3, null, false);
                    v1bVar.j(false, false);
                    return;
                }
                vh7 vh7Var = (vh7) arrayList.get(i2);
                boolean z = vh7Var.i1() == messageId;
                if (s1bVar.r1) {
                    v1bVar.j(s1bVar.S0[(vh7.E0(vh7Var.k) > s1bVar.c1 ? 1 : (vh7.E0(vh7Var.k) == s1bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(vh7Var.i1()) >= 0, z);
                } else {
                    v1bVar.j(false, z);
                }
                v1bVar.k(i3, vh7Var, false);
            }
        }
    }

    @Override // to9
    public pp9 x(ViewGroup viewGroup, int i) {
        s1b s1bVar = this.f;
        krd krdVar = s1bVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wj G = s1b.G(0, s1bVar.c1, krdVar, context);
            G.setLayoutParams(new bp9(-1, -1));
            return new yn9(G);
        }
        if (this.e == null) {
            this.e = new iv2(viewGroup.getContext(), krdVar);
        }
        v1b v1bVar = new v1b(context, this.e, s1bVar.k1.getCurrentAccount());
        v1bVar.setSpaced(true);
        if (i == 19) {
            v1bVar.A0 = true;
        }
        v1bVar.setGradientView(s1bVar.b);
        if (s1bVar.C1(this) != -1) {
            v1bVar.h0 = true;
        }
        v1bVar.setLayoutParams(new bp9(-1, -2));
        return new yn9(v1bVar);
    }
}
