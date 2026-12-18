// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class g0b extends jm9 {
    public final Context c;
    public boolean d;
    public nu2 e;
    public final /* synthetic */ m0b f;

    public g0b(m0b m0bVar, Context context) {
        this.f = m0bVar;
        this.c = context;
    }

    @Override // an9
    public boolean D(co9 co9Var) {
        return false;
    }

    @Override // jm9
    public final boolean E(bn9 bn9Var) {
        m0b m0bVar = this.f;
        if (!m0bVar.v0()) {
            int B1 = m0bVar.B1(this);
            int[] iArr = m0bVar.d1;
            int ceil = (int) Math.ceil(e() / (B1 != -1 ? iArr[1] : iArr[0]));
            if (bn9Var.getChildCount() != 0 && m0b.j1(bn9Var) * ceil > bn9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // jm9
    public String F(int i) {
        ArrayList arrayList = this.f.g1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((mza) arrayList.get(i2)).b) {
                return ((mza) arrayList.get(i2)).a;
            }
        }
        return ((mza) y40.g(1, arrayList)).a;
    }

    @Override // jm9
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        int j1 = m0b.j1(bn9Var);
        m0b m0bVar = this.f;
        int B1 = m0bVar.B1(this);
        int[] iArr2 = m0bVar.d1;
        int i = B1 != -1 ? iArr2[1] : iArr2[0];
        int ceil = (int) (Math.ceil(e() / i) * j1);
        int measuredHeight = bn9Var.getMeasuredHeight() - bn9Var.getPaddingTop();
        if (j1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight);
            iArr[0] = ((int) (f2 / j1)) * i;
            iArr[1] = ((int) f2) % j1;
        }
    }

    @Override // jm9
    public final float H(bn9 bn9Var) {
        m0b m0bVar = this.f;
        int B1 = m0bVar.B1(this);
        int[] iArr = m0bVar.d1;
        int i = B1 != -1 ? iArr[1] : iArr[0];
        int ceil = (int) Math.ceil(e() / i);
        if (bn9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int j1 = m0b.j1(bn9Var);
        if (RecyclerView.U(bn9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * j1) - (r2.getTop() - bn9Var.getPaddingTop())) / ((ceil * j1) - (bn9Var.getMeasuredHeight() - bn9Var.getPaddingTop()));
    }

    @Override // jm9
    public void I() {
        this.f.s1(0, true);
    }

    @Override // jm9
    public final void J(bn9 bn9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < bn9Var.getChildCount(); i2++) {
                View childAt = bn9Var.getChildAt(i2);
                if (childAt instanceof p0b) {
                    i = ((p0b) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.M(0, bn9Var, true);
            }
        }
    }

    @Override // jm9
    public final void K() {
        this.d = true;
        hza P = this.f.P(0);
        if (P != null) {
            m0b.r1(P, null, false);
        }
    }

    public int L(int i) {
        return this.f.g1[0].m + i;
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
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        m0b m0bVar = this.f;
        boolean B = gl3.B(m0bVar.a1);
        b0b[] b0bVarArr = m0bVar.g1;
        if (B) {
            if (b0bVarArr[0].a.size() != 0 || b0bVarArr[0].g) {
                if (b0bVarArr[0].a.size() == 0) {
                    boolean[] zArr = b0bVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                b0b b0bVar = b0bVarArr[0];
                size = b0bVar.a.size() + b0bVar.m;
                if (size != 0) {
                    boolean[] zArr2 = b0bVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        b0b b0bVar2 = b0bVarArr[0];
        if (b0bVar2.o) {
            return b0bVar2.c();
        }
        if (b0bVar2.a.size() != 0 || b0bVarArr[0].g) {
            if (b0bVarArr[0].a.size() == 0) {
                b0b b0bVar3 = b0bVarArr[0];
                boolean[] zArr3 = b0bVar3.i;
                if (zArr3[0]) {
                }
            }
            if (b0bVarArr[0].c() != 0) {
                int c = b0bVarArr[0].c();
                b0b b0bVar4 = b0bVarArr[0];
                return Math.max(c, b0bVar4.a.size() + b0bVar4.m);
            }
            b0b b0bVar5 = b0bVarArr[0];
            size = b0bVar5.a.size() + b0bVar5.m;
            if (size == 0) {
                return size;
            }
            b0b b0bVar6 = b0bVarArr[0];
            boolean[] zArr4 = b0bVar6.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            int i = b0bVar6.n;
            if (i != 0) {
                return size + i;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // gn9
    public int d(int i) {
        b0b[] b0bVarArr = this.f.g1;
        if (!this.d && b0bVarArr[0].a.size() == 0) {
            b0b b0bVar = b0bVarArr[0];
            if (!b0bVar.g && b0bVar.l) {
                return 2;
            }
        }
        b0b b0bVar2 = b0bVarArr[0];
        int i2 = b0bVar2.m;
        b0bVar2.a.size();
        int i3 = b0bVarArr[0].m;
        return 0;
    }

    @Override // gn9
    public int e() {
        return this.f.g1[0].c();
    }

    @Override // gn9
    public void t(co9 co9Var, int i) {
        if (co9Var.f == 0) {
            m0b m0bVar = this.f;
            b0b b0bVar = m0bVar.g1[0];
            ArrayList arrayList = b0bVar.a;
            int i2 = i - b0bVar.m;
            View view = co9Var.a;
            if (view instanceof p0b) {
                p0b p0bVar = (p0b) view;
                int messageId = p0bVar.getMessageId();
                int B1 = m0bVar.B1(this);
                int[] iArr = m0bVar.d1;
                int i3 = B1 != -1 ? iArr[1] : iArr[0];
                if (i2 < 0 || i2 >= arrayList.size()) {
                    p0bVar.k(i3, null, false);
                    p0bVar.j(false, false);
                    return;
                }
                ug7 ug7Var = (ug7) arrayList.get(i2);
                boolean z = ug7Var.f1() == messageId;
                if (m0bVar.p1) {
                    p0bVar.j(m0bVar.Q0[(ug7.B0(ug7Var.k) > m0bVar.a1 ? 1 : (ug7.B0(ug7Var.k) == m0bVar.a1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ug7Var.f1()) >= 0, z);
                } else {
                    p0bVar.j(false, z);
                }
                p0bVar.k(i3, ug7Var, false);
            }
        }
    }

    @Override // gn9
    public co9 x(ViewGroup viewGroup, int i) {
        m0b m0bVar = this.f;
        f6c f6cVar = m0bVar.s1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            xi G = m0b.G(0, m0bVar.a1, f6cVar, context);
            G.setLayoutParams(new on9(-1, -1));
            return new lm9(G);
        }
        if (this.e == null) {
            this.e = new nu2(viewGroup.getContext(), f6cVar);
        }
        p0b p0bVar = new p0b(context, this.e, m0bVar.i1.getCurrentAccount());
        p0bVar.setSpaced(true);
        if (i == 19) {
            p0bVar.A0 = true;
        }
        p0bVar.setGradientView(m0bVar.b);
        if (m0bVar.B1(this) != -1) {
            p0bVar.h0 = true;
        }
        p0bVar.setLayoutParams(new on9(-1, -2));
        return new lm9(p0bVar);
    }
}
