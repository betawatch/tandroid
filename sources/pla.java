// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class pla extends za9 {
    public final Context c;
    public boolean d;
    public er2 e;
    public final /* synthetic */ tla f;

    public pla(tla tlaVar, Context context) {
        this.f = tlaVar;
        this.c = context;
    }

    @Override // qb9
    public boolean D(rc9 rc9Var) {
        return false;
    }

    @Override // za9
    public final boolean E(rb9 rb9Var) {
        tla tlaVar = this.f;
        if (!tlaVar.x0()) {
            int D1 = tlaVar.D1(this);
            int[] iArr = tlaVar.f1;
            int ceil = (int) Math.ceil(e() / (D1 != -1 ? iArr[1] : iArr[0]));
            if (rb9Var.getChildCount() != 0 && tla.l1(rb9Var) * ceil > rb9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // za9
    public String F(int i) {
        ArrayList arrayList = this.f.i1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((ala) arrayList.get(i2)).b) {
                return ((ala) arrayList.get(i2)).a;
            }
        }
        return ((ala) c50.g(1, arrayList)).a;
    }

    @Override // za9
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        int l1 = tla.l1(rb9Var);
        tla tlaVar = this.f;
        int D1 = tlaVar.D1(this);
        int[] iArr2 = tlaVar.f1;
        int i = D1 != -1 ? iArr2[1] : iArr2[0];
        int ceil = (int) (Math.ceil(e() / i) * l1);
        int measuredHeight = rb9Var.getMeasuredHeight() - rb9Var.getPaddingTop();
        if (l1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight);
            iArr[0] = ((int) (f2 / l1)) * i;
            iArr[1] = ((int) f2) % l1;
        }
    }

    @Override // za9
    public final float H(rb9 rb9Var) {
        tla tlaVar = this.f;
        int D1 = tlaVar.D1(this);
        int[] iArr = tlaVar.f1;
        int i = D1 != -1 ? iArr[1] : iArr[0];
        int ceil = (int) Math.ceil(e() / i);
        if (rb9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int l1 = tla.l1(rb9Var);
        if (RecyclerView.U(rb9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * l1) - (r2.getTop() - rb9Var.getPaddingTop())) / ((ceil * l1) - (rb9Var.getMeasuredHeight() - rb9Var.getPaddingTop()));
    }

    @Override // za9
    public void I() {
        this.f.u1(0, true);
    }

    @Override // za9
    public final void J(rb9 rb9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < rb9Var.getChildCount(); i2++) {
                View childAt = rb9Var.getChildAt(i2);
                if (childAt instanceof wla) {
                    i = ((wla) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, rb9Var, true);
            }
        }
    }

    @Override // za9
    public final void K() {
        this.d = true;
        wka R = this.f.R(0);
        if (R != null) {
            tla.t1(R, null, false);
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
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        tla tlaVar = this.f;
        boolean B = nth.B(tlaVar.c1);
        kla[] klaVarArr = tlaVar.i1;
        if (B) {
            if (klaVarArr[0].a.size() != 0 || klaVarArr[0].g) {
                if (klaVarArr[0].a.size() == 0) {
                    boolean[] zArr = klaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                kla klaVar = klaVarArr[0];
                size = klaVar.a.size() + klaVar.m;
                if (size != 0) {
                    boolean[] zArr2 = klaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        kla klaVar2 = klaVarArr[0];
        if (klaVar2.o) {
            return klaVar2.c();
        }
        if (klaVar2.a.size() != 0 || klaVarArr[0].g) {
            if (klaVarArr[0].a.size() == 0) {
                kla klaVar3 = klaVarArr[0];
                boolean[] zArr3 = klaVar3.i;
                if (zArr3[0]) {
                }
            }
            if (klaVarArr[0].c() != 0) {
                int c = klaVarArr[0].c();
                kla klaVar4 = klaVarArr[0];
                return Math.max(c, klaVar4.a.size() + klaVar4.m);
            }
            kla klaVar5 = klaVarArr[0];
            size = klaVar5.a.size() + klaVar5.m;
            if (size == 0) {
                return size;
            }
            kla klaVar6 = klaVarArr[0];
            boolean[] zArr4 = klaVar6.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            int i = klaVar6.n;
            if (i != 0) {
                return size + i;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // vb9
    public int d(int i) {
        kla[] klaVarArr = this.f.i1;
        if (!this.d && klaVarArr[0].a.size() == 0) {
            kla klaVar = klaVarArr[0];
            if (!klaVar.g && klaVar.l) {
                return 2;
            }
        }
        kla klaVar2 = klaVarArr[0];
        int i2 = klaVar2.m;
        klaVar2.a.size();
        int i3 = klaVarArr[0].m;
        return 0;
    }

    @Override // vb9
    public int e() {
        return this.f.i1[0].c();
    }

    @Override // vb9
    public void t(rc9 rc9Var, int i) {
        if (rc9Var.f == 0) {
            tla tlaVar = this.f;
            kla klaVar = tlaVar.i1[0];
            ArrayList arrayList = klaVar.a;
            int i2 = i - klaVar.m;
            View view = rc9Var.a;
            if (view instanceof wla) {
                wla wlaVar = (wla) view;
                int messageId = wlaVar.getMessageId();
                int D1 = tlaVar.D1(this);
                int[] iArr = tlaVar.f1;
                int i3 = D1 != -1 ? iArr[1] : iArr[0];
                if (i2 < 0 || i2 >= arrayList.size()) {
                    wlaVar.k(i3, null, false);
                    wlaVar.j(false, false);
                    return;
                }
                z77 z77Var = (z77) arrayList.get(i2);
                boolean z = z77Var.j1() == messageId;
                if (tlaVar.r1) {
                    wlaVar.j(tlaVar.S0[(z77.E0(z77Var.k) > tlaVar.c1 ? 1 : (z77.E0(z77Var.k) == tlaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(z77Var.j1()) >= 0, z);
                } else {
                    wlaVar.j(false, z);
                }
                wlaVar.k(i3, z77Var, false);
            }
        }
    }

    @Override // vb9
    public rc9 x(ViewGroup viewGroup, int i) {
        tla tlaVar = this.f;
        wue wueVar = tlaVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            pj G = tla.G(0, tlaVar.c1, wueVar, context);
            G.setLayoutParams(new dc9(-1, -1));
            return new bb9(G);
        }
        if (this.e == null) {
            this.e = new er2(viewGroup.getContext(), wueVar);
        }
        wla wlaVar = new wla(context, this.e, tlaVar.k1.getCurrentAccount());
        wlaVar.setSpaced(true);
        if (i == 19) {
            wlaVar.A0 = true;
        }
        wlaVar.setGradientView(tlaVar.b);
        if (tlaVar.D1(this) != -1) {
            wlaVar.h0 = true;
        }
        wlaVar.setLayoutParams(new dc9(-1, -2));
        return new bb9(wlaVar);
    }
}
