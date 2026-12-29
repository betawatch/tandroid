// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class isa extends kg9 {
    public final Context c;
    public boolean d;
    public us2 e;
    public final /* synthetic */ nsa f;

    public isa(nsa nsaVar, Context context) {
        this.f = nsaVar;
        this.c = context;
    }

    @Override // bh9
    public boolean D(ci9 ci9Var) {
        return false;
    }

    @Override // kg9
    public final boolean E(ch9 ch9Var) {
        nsa nsaVar = this.f;
        if (!nsaVar.x0()) {
            int D1 = nsaVar.D1(this);
            int[] iArr = nsaVar.f1;
            int ceil = (int) Math.ceil(e() / (D1 != -1 ? iArr[1] : iArr[0]));
            if (ch9Var.getChildCount() != 0 && nsa.l1(ch9Var) * ceil > ch9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // kg9
    public String F(int i) {
        ArrayList arrayList = this.f.i1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((pra) arrayList.get(i2)).b) {
                return ((pra) arrayList.get(i2)).a;
            }
        }
        return ((pra) h50.g(1, arrayList)).a;
    }

    @Override // kg9
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        int l1 = nsa.l1(ch9Var);
        nsa nsaVar = this.f;
        int D1 = nsaVar.D1(this);
        int[] iArr2 = nsaVar.f1;
        int i = D1 != -1 ? iArr2[1] : iArr2[0];
        int ceil = (int) (Math.ceil(e() / i) * l1);
        int measuredHeight = ch9Var.getMeasuredHeight() - ch9Var.getPaddingTop();
        if (l1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight);
            iArr[0] = ((int) (f2 / l1)) * i;
            iArr[1] = ((int) f2) % l1;
        }
    }

    @Override // kg9
    public final float H(ch9 ch9Var) {
        nsa nsaVar = this.f;
        int D1 = nsaVar.D1(this);
        int[] iArr = nsaVar.f1;
        int i = D1 != -1 ? iArr[1] : iArr[0];
        int ceil = (int) Math.ceil(e() / i);
        if (ch9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int l1 = nsa.l1(ch9Var);
        if (RecyclerView.U(ch9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * l1) - (r2.getTop() - ch9Var.getPaddingTop())) / ((ceil * l1) - (ch9Var.getMeasuredHeight() - ch9Var.getPaddingTop()));
    }

    @Override // kg9
    public void I() {
        this.f.u1(0, true);
    }

    @Override // kg9
    public final void J(ch9 ch9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < ch9Var.getChildCount(); i2++) {
                View childAt = ch9Var.getChildAt(i2);
                if (childAt instanceof qsa) {
                    i = ((qsa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, ch9Var, true);
            }
        }
    }

    @Override // kg9
    public final void K() {
        this.d = true;
        lra R = this.f.R(0);
        if (R != null) {
            nsa.t1(R, null, false);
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
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        nsa nsaVar = this.f;
        boolean B = gj3.B(nsaVar.c1);
        dsa[] dsaVarArr = nsaVar.i1;
        if (B) {
            if (dsaVarArr[0].a.size() != 0 || dsaVarArr[0].g) {
                if (dsaVarArr[0].a.size() == 0) {
                    boolean[] zArr = dsaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                dsa dsaVar = dsaVarArr[0];
                size = dsaVar.a.size() + dsaVar.m;
                if (size != 0) {
                    boolean[] zArr2 = dsaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        dsa dsaVar2 = dsaVarArr[0];
        if (dsaVar2.o) {
            return dsaVar2.c();
        }
        if (dsaVar2.a.size() != 0 || dsaVarArr[0].g) {
            if (dsaVarArr[0].a.size() == 0) {
                dsa dsaVar3 = dsaVarArr[0];
                boolean[] zArr3 = dsaVar3.i;
                if (zArr3[0]) {
                }
            }
            if (dsaVarArr[0].c() != 0) {
                int c = dsaVarArr[0].c();
                dsa dsaVar4 = dsaVarArr[0];
                return Math.max(c, dsaVar4.a.size() + dsaVar4.m);
            }
            dsa dsaVar5 = dsaVarArr[0];
            size = dsaVar5.a.size() + dsaVar5.m;
            if (size == 0) {
                return size;
            }
            dsa dsaVar6 = dsaVarArr[0];
            boolean[] zArr4 = dsaVar6.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            int i = dsaVar6.n;
            if (i != 0) {
                return size + i;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // gh9
    public int d(int i) {
        dsa[] dsaVarArr = this.f.i1;
        if (!this.d && dsaVarArr[0].a.size() == 0) {
            dsa dsaVar = dsaVarArr[0];
            if (!dsaVar.g && dsaVar.l) {
                return 2;
            }
        }
        dsa dsaVar2 = dsaVarArr[0];
        int i2 = dsaVar2.m;
        dsaVar2.a.size();
        int i3 = dsaVarArr[0].m;
        return 0;
    }

    @Override // gh9
    public int e() {
        return this.f.i1[0].c();
    }

    @Override // gh9
    public void t(ci9 ci9Var, int i) {
        if (ci9Var.f == 0) {
            nsa nsaVar = this.f;
            dsa dsaVar = nsaVar.i1[0];
            ArrayList arrayList = dsaVar.a;
            int i2 = i - dsaVar.m;
            View view = ci9Var.a;
            if (view instanceof qsa) {
                qsa qsaVar = (qsa) view;
                int messageId = qsaVar.getMessageId();
                int D1 = nsaVar.D1(this);
                int[] iArr = nsaVar.f1;
                int i3 = D1 != -1 ? iArr[1] : iArr[0];
                if (i2 < 0 || i2 >= arrayList.size()) {
                    qsaVar.k(i3, null, false);
                    qsaVar.j(false, false);
                    return;
                }
                dc7 dc7Var = (dc7) arrayList.get(i2);
                boolean z = dc7Var.j1() == messageId;
                if (nsaVar.r1) {
                    qsaVar.j(nsaVar.S0[(dc7.E0(dc7Var.k) > nsaVar.c1 ? 1 : (dc7.E0(dc7Var.k) == nsaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(dc7Var.j1()) >= 0, z);
                } else {
                    qsaVar.j(false, z);
                }
                qsaVar.k(i3, dc7Var, false);
            }
        }
    }

    @Override // gh9
    public ci9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.f;
        ule uleVar = nsaVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            nj G = nsa.G(0, nsaVar.c1, uleVar, context);
            G.setLayoutParams(new oh9(-1, -1));
            return new mg9(G);
        }
        if (this.e == null) {
            this.e = new us2(viewGroup.getContext(), uleVar);
        }
        qsa qsaVar = new qsa(context, this.e, nsaVar.k1.getCurrentAccount());
        qsaVar.setSpaced(true);
        if (i == 19) {
            qsaVar.A0 = true;
        }
        qsaVar.setGradientView(nsaVar.b);
        if (nsaVar.D1(this) != -1) {
            qsaVar.h0 = true;
        }
        qsaVar.setLayoutParams(new oh9(-1, -2));
        return new mg9(qsaVar);
    }
}
