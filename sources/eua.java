// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class eua extends jh9 {
    public final Context c;
    public boolean d;
    public gt2 e;
    public final /* synthetic */ kua f;

    public eua(kua kuaVar, Context context) {
        this.f = kuaVar;
        this.c = context;
    }

    @Override // ai9
    public boolean D(cj9 cj9Var) {
        return false;
    }

    @Override // jh9
    public final boolean E(bi9 bi9Var) {
        kua kuaVar = this.f;
        if (!kuaVar.w0()) {
            int C1 = kuaVar.C1(this);
            int[] iArr = kuaVar.c1;
            int ceil = (int) Math.ceil(e() / (C1 != -1 ? iArr[1] : iArr[0]));
            if (bi9Var.getChildCount() != 0 && kua.k1(bi9Var) * ceil > bi9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // jh9
    public String F(int i) {
        ArrayList arrayList = this.f.f1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((kta) arrayList.get(i2)).b) {
                return ((kta) arrayList.get(i2)).a;
            }
        }
        return ((kta) o40.h(1, arrayList)).a;
    }

    @Override // jh9
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        int k1 = kua.k1(bi9Var);
        kua kuaVar = this.f;
        int C1 = kuaVar.C1(this);
        int[] iArr2 = kuaVar.c1;
        int i = C1 != -1 ? iArr2[1] : iArr2[0];
        int ceil = (int) (Math.ceil(e() / i) * k1);
        int measuredHeight = bi9Var.getMeasuredHeight() - bi9Var.getPaddingTop();
        if (k1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight);
            iArr[0] = ((int) (f2 / k1)) * i;
            iArr[1] = ((int) f2) % k1;
        }
    }

    @Override // jh9
    public final float H(bi9 bi9Var) {
        kua kuaVar = this.f;
        int C1 = kuaVar.C1(this);
        int[] iArr = kuaVar.c1;
        int i = C1 != -1 ? iArr[1] : iArr[0];
        int ceil = (int) Math.ceil(e() / i);
        if (bi9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int k1 = kua.k1(bi9Var);
        if (RecyclerView.U(bi9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * k1) - (r2.getTop() - bi9Var.getPaddingTop())) / ((ceil * k1) - (bi9Var.getMeasuredHeight() - bi9Var.getPaddingTop()));
    }

    @Override // jh9
    public void I() {
        this.f.t1(0, true);
    }

    @Override // jh9
    public final void J(bi9 bi9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < bi9Var.getChildCount(); i2++) {
                View childAt = bi9Var.getChildAt(i2);
                if (childAt instanceof nua) {
                    i = ((nua) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, bi9Var, true);
            }
        }
    }

    @Override // jh9
    public final void K() {
        this.d = true;
        gta Q = this.f.Q(0);
        if (Q != null) {
            kua.s1(Q, null, false);
        }
    }

    public int L(int i) {
        return this.f.f1[0].m + i;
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
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        kua kuaVar = this.f;
        boolean B = qi3.B(kuaVar.Z0);
        zta[] ztaVarArr = kuaVar.f1;
        if (B) {
            if (ztaVarArr[0].a.size() != 0 || ztaVarArr[0].g) {
                if (ztaVarArr[0].a.size() == 0) {
                    boolean[] zArr = ztaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                zta ztaVar = ztaVarArr[0];
                size = ztaVar.a.size() + ztaVar.m;
                if (size != 0) {
                    boolean[] zArr2 = ztaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        zta ztaVar2 = ztaVarArr[0];
        if (ztaVar2.o) {
            return ztaVar2.c();
        }
        if (ztaVar2.a.size() != 0 || ztaVarArr[0].g) {
            if (ztaVarArr[0].a.size() == 0) {
                zta ztaVar3 = ztaVarArr[0];
                boolean[] zArr3 = ztaVar3.i;
                if (zArr3[0]) {
                }
            }
            if (ztaVarArr[0].c() != 0) {
                int c = ztaVarArr[0].c();
                zta ztaVar4 = ztaVarArr[0];
                return Math.max(c, ztaVar4.a.size() + ztaVar4.m);
            }
            zta ztaVar5 = ztaVarArr[0];
            size = ztaVar5.a.size() + ztaVar5.m;
            if (size == 0) {
                return size;
            }
            zta ztaVar6 = ztaVarArr[0];
            boolean[] zArr4 = ztaVar6.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            int i = ztaVar6.n;
            if (i != 0) {
                return size + i;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // gi9
    public int d(int i) {
        zta[] ztaVarArr = this.f.f1;
        if (!this.d && ztaVarArr[0].a.size() == 0) {
            zta ztaVar = ztaVarArr[0];
            if (!ztaVar.g && ztaVar.l) {
                return 2;
            }
        }
        zta ztaVar2 = ztaVarArr[0];
        int i2 = ztaVar2.m;
        ztaVar2.a.size();
        int i3 = ztaVarArr[0].m;
        return 0;
    }

    @Override // gi9
    public int e() {
        return this.f.f1[0].c();
    }

    @Override // gi9
    public void t(cj9 cj9Var, int i) {
        if (cj9Var.f == 0) {
            kua kuaVar = this.f;
            zta ztaVar = kuaVar.f1[0];
            ArrayList arrayList = ztaVar.a;
            int i2 = i - ztaVar.m;
            View view = cj9Var.a;
            if (view instanceof nua) {
                nua nuaVar = (nua) view;
                int messageId = nuaVar.getMessageId();
                int C1 = kuaVar.C1(this);
                int[] iArr = kuaVar.c1;
                int i3 = C1 != -1 ? iArr[1] : iArr[0];
                if (i2 < 0 || i2 >= arrayList.size()) {
                    nuaVar.k(i3, null, false);
                    nuaVar.j(false, false);
                    return;
                }
                fc7 fc7Var = (fc7) arrayList.get(i2);
                boolean z = fc7Var.i1() == messageId;
                if (kuaVar.o1) {
                    nuaVar.j(kuaVar.P0[(fc7.E0(fc7Var.k) > kuaVar.Z0 ? 1 : (fc7.E0(fc7Var.k) == kuaVar.Z0 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(fc7Var.i1()) >= 0, z);
                } else {
                    nuaVar.j(false, z);
                }
                nuaVar.k(i3, fc7Var, false);
            }
        }
    }

    @Override // gi9
    public cj9 x(ViewGroup viewGroup, int i) {
        kua kuaVar = this.f;
        k0c k0cVar = kuaVar.r1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wi G = kua.G(0, kuaVar.Z0, k0cVar, context);
            G.setLayoutParams(new oi9(-1, -1));
            return new lh9(G);
        }
        if (this.e == null) {
            this.e = new gt2(viewGroup.getContext(), k0cVar);
        }
        nua nuaVar = new nua(context, this.e, kuaVar.h1.getCurrentAccount());
        nuaVar.setSpaced(true);
        if (i == 19) {
            nuaVar.x0 = true;
        }
        nuaVar.setGradientView(kuaVar.b);
        if (kuaVar.C1(this) != -1) {
            nuaVar.e0 = true;
        }
        nuaVar.setLayoutParams(new oi9(-1, -2));
        return new lh9(nuaVar);
    }
}
