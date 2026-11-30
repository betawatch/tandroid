// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class sma extends z99 {
    public final Context c;
    public boolean d;
    public hr2 e;
    public final /* synthetic */ yma f;

    public sma(yma ymaVar, Context context) {
        this.f = ymaVar;
        this.c = context;
    }

    @Override // qa9
    public boolean D(ub9 ub9Var) {
        return false;
    }

    @Override // z99
    public final boolean E(ra9 ra9Var) {
        yma ymaVar = this.f;
        if (!ymaVar.q0()) {
            int ceil = (int) Math.ceil(e() / ((this == ymaVar.K || ymaVar.x1(this) != -1) ? ymaVar.p1[0] : ymaVar.t1));
            if (ra9Var.getChildCount() != 0 && ra9Var.getChildAt(0).getMeasuredHeight() * ceil > ra9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // z99
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((yla) arrayList.get(i2)).b) {
                return ((yla) arrayList.get(i2)).a;
            }
        }
        return ((yla) b00.g(1, arrayList)).a;
    }

    @Override // z99
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ra9Var.getChildAt(0).getMeasuredHeight();
        yma ymaVar = this.f;
        if (ymaVar.y1(this) != -1 || this == ymaVar.L) {
            i = ymaVar.t1;
        } else {
            int x1 = ymaVar.x1(this);
            int[] iArr2 = ymaVar.p1;
            i = x1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = ra9Var.getMeasuredHeight() - ra9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // z99
    public final float H(ra9 ra9Var) {
        int i;
        yma ymaVar = this.f;
        if (this == ymaVar.L || ymaVar.y1(this) != -1) {
            i = ymaVar.t1;
        } else {
            int x1 = ymaVar.x1(this);
            int[] iArr = ymaVar.p1;
            i = x1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (ra9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = ra9Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.S(ra9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - ra9Var.getPaddingTop())) / ((ceil * measuredHeight) - (ra9Var.getMeasuredHeight() - ra9Var.getPaddingTop()));
    }

    @Override // z99
    public void I() {
        this.f.n1(0, true);
    }

    @Override // z99
    public final void J(ra9 ra9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < ra9Var.getChildCount(); i2++) {
                View childAt = ra9Var.getChildAt(i2);
                if (childAt instanceof cna) {
                    i = ((cna) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, ra9Var, true);
            }
        }
    }

    @Override // z99
    public final void K() {
        this.d = true;
        tla P = this.f.P(0);
        if (P != null) {
            yma.m1(P, null, false);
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
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        yma ymaVar = this.f;
        boolean B = ig3.B(ymaVar.m1);
        nma[] nmaVarArr = ymaVar.w1;
        if (B) {
            if (nmaVarArr[0].a.size() != 0 || nmaVarArr[0].g) {
                if (nmaVarArr[0].a.size() == 0) {
                    boolean[] zArr = nmaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = nmaVarArr[0].c().size() + nmaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = nmaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        nma nmaVar = nmaVarArr[0];
        if (nmaVar.o) {
            return nmaVar.e();
        }
        if (nmaVar.a.size() != 0 || nmaVarArr[0].g) {
            if (nmaVarArr[0].a.size() == 0) {
                nma nmaVar2 = nmaVarArr[0];
                boolean[] zArr3 = nmaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (nmaVarArr[0].e() != 0) {
                return Math.max(nmaVarArr[0].e(), nmaVarArr[0].c().size() + nmaVarArr[0].d());
            }
            size = nmaVarArr[0].c().size() + nmaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            nma nmaVar3 = nmaVarArr[0];
            boolean[] zArr4 = nmaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = nmaVar3.r;
            if ((z ? nmaVar3.u : nmaVar3.n) != 0) {
                return (z ? nmaVar3.u : nmaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // xa9
    public int d(int i) {
        nma[] nmaVarArr = this.f.w1;
        if (!this.d && nmaVarArr[0].c().size() == 0) {
            nma nmaVar = nmaVarArr[0];
            if (!nmaVar.g && nmaVar.l) {
                return 2;
            }
        }
        nmaVarArr[0].getClass();
        nmaVarArr[0].c().size();
        nmaVarArr[0].getClass();
        return 0;
    }

    @Override // xa9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // xa9
    public void t(ub9 ub9Var, int i) {
        yma ymaVar = this.f;
        int[] iArr = ymaVar.p1;
        nma[] nmaVarArr = ymaVar.w1;
        if (ub9Var.f == 0) {
            ArrayList c = nmaVarArr[0].c();
            int d = i - nmaVarArr[0].d();
            View view = ub9Var.a;
            if (view instanceof cna) {
                cna cnaVar = (cna) view;
                int messageId = cnaVar.getMessageId();
                int i2 = this == ymaVar.K ? iArr[0] : ymaVar.x1(this) != -1 ? iArr[1] : ymaVar.t1;
                if (d < 0 || d >= c.size()) {
                    cnaVar.k(i2, null, false);
                    cnaVar.i(false, false);
                    return;
                }
                a77 a77Var = (a77) c.get(d);
                boolean z = a77Var.e1() == messageId;
                if (ymaVar.F1) {
                    cnaVar.i(ymaVar.c1[(a77.B0(a77Var.k) > ymaVar.m1 ? 1 : (a77.B0(a77Var.k) == ymaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a77Var.e1()) >= 0, z);
                } else {
                    cnaVar.i(false, z);
                }
                cnaVar.k(i2, a77Var, false);
            }
        }
    }

    @Override // xa9
    public ub9 x(ViewGroup viewGroup, int i) {
        yma ymaVar = this.f;
        trb trbVar = ymaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            ci G = yma.G(0, ymaVar.m1, trbVar, context);
            G.setLayoutParams(new gb9(-1, -1));
            return new ba9(G);
        }
        if (this.e == null) {
            this.e = new hr2(viewGroup.getContext(), trbVar);
        }
        cna cnaVar = new cna(context, this.e, ymaVar.y1.getCurrentAccount());
        if (i == 19) {
            cnaVar.x0 = true;
        }
        cnaVar.setGradientView(ymaVar.E);
        if (ymaVar.x1(this) != -1) {
            cnaVar.e0 = true;
        }
        cnaVar.setLayoutParams(new gb9(-1, -2));
        return new ba9(cnaVar);
    }
}
