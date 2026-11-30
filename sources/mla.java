// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class mla extends t89 {
    public final Context c;
    public boolean d;
    public ce4 e;
    public final /* synthetic */ sla f;

    public mla(sla slaVar, Context context) {
        this.f = slaVar;
        this.c = context;
    }

    @Override // k99
    public boolean D(na9 na9Var) {
        return false;
    }

    @Override // t89
    public final boolean E(l99 l99Var) {
        sla slaVar = this.f;
        if (!slaVar.q0()) {
            int ceil = (int) Math.ceil(e() / ((this == slaVar.K || slaVar.x1(this) != -1) ? slaVar.p1[0] : slaVar.t1));
            if (l99Var.getChildCount() != 0 && l99Var.getChildAt(0).getMeasuredHeight() * ceil > l99Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // t89
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((ska) arrayList.get(i2)).b) {
                return ((ska) arrayList.get(i2)).a;
            }
        }
        return ((ska) b00.g(1, arrayList)).a;
    }

    @Override // t89
    public final void G(l99 l99Var, float f, int[] iArr) {
        int i;
        int measuredHeight = l99Var.getChildAt(0).getMeasuredHeight();
        sla slaVar = this.f;
        if (slaVar.y1(this) != -1 || this == slaVar.L) {
            i = slaVar.t1;
        } else {
            int x1 = slaVar.x1(this);
            int[] iArr2 = slaVar.p1;
            i = x1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = l99Var.getMeasuredHeight() - l99Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // t89
    public final float H(l99 l99Var) {
        int i;
        sla slaVar = this.f;
        if (this == slaVar.L || slaVar.y1(this) != -1) {
            i = slaVar.t1;
        } else {
            int x1 = slaVar.x1(this);
            int[] iArr = slaVar.p1;
            i = x1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (l99Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = l99Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.S(l99Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - l99Var.getPaddingTop())) / ((ceil * measuredHeight) - (l99Var.getMeasuredHeight() - l99Var.getPaddingTop()));
    }

    @Override // t89
    public void I() {
        this.f.n1(0, true);
    }

    @Override // t89
    public final void J(l99 l99Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < l99Var.getChildCount(); i2++) {
                View childAt = l99Var.getChildAt(i2);
                if (childAt instanceof vla) {
                    i = ((vla) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, l99Var, true);
            }
        }
    }

    @Override // t89
    public final void K() {
        this.d = true;
        nka P = this.f.P(0);
        if (P != null) {
            sla.m1(P, null, false);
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
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        sla slaVar = this.f;
        boolean B = fg3.B(slaVar.m1);
        hla[] hlaVarArr = slaVar.w1;
        if (B) {
            if (hlaVarArr[0].a.size() != 0 || hlaVarArr[0].g) {
                if (hlaVarArr[0].a.size() == 0) {
                    boolean[] zArr = hlaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = hlaVarArr[0].c().size() + hlaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = hlaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        hla hlaVar = hlaVarArr[0];
        if (hlaVar.o) {
            return hlaVar.e();
        }
        if (hlaVar.a.size() != 0 || hlaVarArr[0].g) {
            if (hlaVarArr[0].a.size() == 0) {
                hla hlaVar2 = hlaVarArr[0];
                boolean[] zArr3 = hlaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (hlaVarArr[0].e() != 0) {
                return Math.max(hlaVarArr[0].e(), hlaVarArr[0].c().size() + hlaVarArr[0].d());
            }
            size = hlaVarArr[0].c().size() + hlaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            hla hlaVar3 = hlaVarArr[0];
            boolean[] zArr4 = hlaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = hlaVar3.r;
            if ((z ? hlaVar3.u : hlaVar3.n) != 0) {
                return (z ? hlaVar3.u : hlaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // r99
    public int d(int i) {
        hla[] hlaVarArr = this.f.w1;
        if (!this.d && hlaVarArr[0].c().size() == 0) {
            hla hlaVar = hlaVarArr[0];
            if (!hlaVar.g && hlaVar.l) {
                return 2;
            }
        }
        hlaVarArr[0].getClass();
        hlaVarArr[0].c().size();
        hlaVarArr[0].getClass();
        return 0;
    }

    @Override // r99
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // r99
    public void t(na9 na9Var, int i) {
        sla slaVar = this.f;
        int[] iArr = slaVar.p1;
        hla[] hlaVarArr = slaVar.w1;
        if (na9Var.f == 0) {
            ArrayList c = hlaVarArr[0].c();
            int d = i - hlaVarArr[0].d();
            View view = na9Var.a;
            if (view instanceof vla) {
                vla vlaVar = (vla) view;
                int messageId = vlaVar.getMessageId();
                int i2 = this == slaVar.K ? iArr[0] : slaVar.x1(this) != -1 ? iArr[1] : slaVar.t1;
                if (d < 0 || d >= c.size()) {
                    vlaVar.k(i2, null, false);
                    vlaVar.i(false, false);
                    return;
                }
                y57 y57Var = (y57) c.get(d);
                boolean z = y57Var.e1() == messageId;
                if (slaVar.F1) {
                    vlaVar.i(slaVar.c1[(y57.B0(y57Var.k) > slaVar.m1 ? 1 : (y57.B0(y57Var.k) == slaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(y57Var.e1()) >= 0, z);
                } else {
                    vlaVar.i(false, z);
                }
                vlaVar.k(i2, y57Var, false);
            }
        }
    }

    @Override // r99
    public na9 x(ViewGroup viewGroup, int i) {
        sla slaVar = this.f;
        kqb kqbVar = slaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            bi G = sla.G(0, slaVar.m1, kqbVar, context);
            G.setLayoutParams(new z99(-1, -1));
            return new v89(G);
        }
        if (this.e == null) {
            this.e = new ce4(viewGroup.getContext(), kqbVar);
        }
        vla vlaVar = new vla(context, this.e, slaVar.y1.getCurrentAccount());
        if (i == 19) {
            vlaVar.x0 = true;
        }
        vlaVar.setGradientView(slaVar.E);
        if (slaVar.x1(this) != -1) {
            vlaVar.e0 = true;
        }
        vlaVar.setLayoutParams(new z99(-1, -2));
        return new v89(vlaVar);
    }
}
