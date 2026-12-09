// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class era extends pe9 {
    public final Context c;
    public boolean d;
    public xs2 e;
    public final /* synthetic */ kra f;

    public era(kra kraVar, Context context) {
        this.f = kraVar;
        this.c = context;
    }

    @Override // gf9
    public boolean D(ig9 ig9Var) {
        return false;
    }

    @Override // pe9
    public final boolean E(hf9 hf9Var) {
        kra kraVar = this.f;
        if (!kraVar.u0()) {
            int ceil = (int) Math.ceil(e() / ((this == kraVar.K || kraVar.C1(this) != -1) ? kraVar.p1[0] : kraVar.t1));
            if (hf9Var.getChildCount() != 0 && hf9Var.getChildAt(0).getMeasuredHeight() * ceil > hf9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // pe9
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((kqa) arrayList.get(i2)).b) {
                return ((kqa) arrayList.get(i2)).a;
            }
        }
        return ((kqa) k10.g(1, arrayList)).a;
    }

    @Override // pe9
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = hf9Var.getChildAt(0).getMeasuredHeight();
        kra kraVar = this.f;
        if (kraVar.D1(this) != -1 || this == kraVar.L) {
            i = kraVar.t1;
        } else {
            int C1 = kraVar.C1(this);
            int[] iArr2 = kraVar.p1;
            i = C1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = hf9Var.getMeasuredHeight() - hf9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // pe9
    public final float H(hf9 hf9Var) {
        int i;
        kra kraVar = this.f;
        if (this == kraVar.L || kraVar.D1(this) != -1) {
            i = kraVar.t1;
        } else {
            int C1 = kraVar.C1(this);
            int[] iArr = kraVar.p1;
            i = C1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (hf9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = hf9Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.S(hf9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - hf9Var.getPaddingTop())) / ((ceil * measuredHeight) - (hf9Var.getMeasuredHeight() - hf9Var.getPaddingTop()));
    }

    @Override // pe9
    public void I() {
        this.f.r1(0, true);
    }

    @Override // pe9
    public final void J(hf9 hf9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < hf9Var.getChildCount(); i2++) {
                View childAt = hf9Var.getChildAt(i2);
                if (childAt instanceof ora) {
                    i = ((ora) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, hf9Var, true);
            }
        }
    }

    @Override // pe9
    public final void K() {
        this.d = true;
        eqa R = this.f.R(0);
        if (R != null) {
            kra.q1(R, null, false);
        }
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        kra kraVar = this.f;
        boolean B = gi3.B(kraVar.m1);
        zqa[] zqaVarArr = kraVar.w1;
        if (B) {
            if (zqaVarArr[0].a.size() != 0 || zqaVarArr[0].g) {
                if (zqaVarArr[0].a.size() == 0) {
                    boolean[] zArr = zqaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = zqaVarArr[0].c().size() + zqaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = zqaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        zqa zqaVar = zqaVarArr[0];
        if (zqaVar.o) {
            return zqaVar.e();
        }
        if (zqaVar.a.size() != 0 || zqaVarArr[0].g) {
            if (zqaVarArr[0].a.size() == 0) {
                zqa zqaVar2 = zqaVarArr[0];
                boolean[] zArr3 = zqaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (zqaVarArr[0].e() != 0) {
                return Math.max(zqaVarArr[0].e(), zqaVarArr[0].c().size() + zqaVarArr[0].d());
            }
            size = zqaVarArr[0].c().size() + zqaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            zqa zqaVar3 = zqaVarArr[0];
            boolean[] zArr4 = zqaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = zqaVar3.r;
            if ((z ? zqaVar3.u : zqaVar3.n) != 0) {
                return (z ? zqaVar3.u : zqaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // mf9
    public int d(int i) {
        zqa[] zqaVarArr = this.f.w1;
        if (!this.d && zqaVarArr[0].c().size() == 0) {
            zqa zqaVar = zqaVarArr[0];
            if (!zqaVar.g && zqaVar.l) {
                return 2;
            }
        }
        zqaVarArr[0].getClass();
        zqaVarArr[0].c().size();
        zqaVarArr[0].getClass();
        return 0;
    }

    @Override // mf9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // mf9
    public void t(ig9 ig9Var, int i) {
        kra kraVar = this.f;
        int[] iArr = kraVar.p1;
        zqa[] zqaVarArr = kraVar.w1;
        if (ig9Var.f == 0) {
            ArrayList c = zqaVarArr[0].c();
            int d = i - zqaVarArr[0].d();
            View view = ig9Var.a;
            if (view instanceof ora) {
                ora oraVar = (ora) view;
                int messageId = oraVar.getMessageId();
                int i2 = this == kraVar.K ? iArr[0] : kraVar.C1(this) != -1 ? iArr[1] : kraVar.t1;
                if (d < 0 || d >= c.size()) {
                    oraVar.k(i2, null, false);
                    oraVar.i(false, false);
                    return;
                }
                pa7 pa7Var = (pa7) c.get(d);
                boolean z = pa7Var.f1() == messageId;
                if (kraVar.F1) {
                    oraVar.i(kraVar.c1[(pa7.B0(pa7Var.k) > kraVar.m1 ? 1 : (pa7.B0(pa7Var.k) == kraVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(pa7Var.f1()) >= 0, z);
                } else {
                    oraVar.i(false, z);
                }
                oraVar.k(i2, pa7Var, false);
            }
        }
    }

    @Override // mf9
    public ig9 x(ViewGroup viewGroup, int i) {
        kra kraVar = this.f;
        iwb iwbVar = kraVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wi H = kra.H(0, kraVar.m1, iwbVar, context);
            H.setLayoutParams(new uf9(-1, -1));
            return new re9(H);
        }
        if (this.e == null) {
            this.e = new xs2(viewGroup.getContext(), iwbVar);
        }
        ora oraVar = new ora(context, this.e, kraVar.y1.getCurrentAccount());
        if (i == 19) {
            oraVar.x0 = true;
        }
        oraVar.setGradientView(kraVar.E);
        if (kraVar.C1(this) != -1) {
            oraVar.e0 = true;
        }
        oraVar.setLayoutParams(new uf9(-1, -2));
        return new re9(oraVar);
    }
}
