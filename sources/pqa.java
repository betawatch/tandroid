// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class pqa extends se9 {
    public final Context c;
    public boolean d;
    public ts2 e;
    public final /* synthetic */ uqa f;

    public pqa(uqa uqaVar, Context context) {
        this.f = uqaVar;
        this.c = context;
    }

    @Override // jf9
    public boolean D(kg9 kg9Var) {
        return false;
    }

    @Override // se9
    public final boolean E(kf9 kf9Var) {
        uqa uqaVar = this.f;
        if (!uqaVar.x0()) {
            int D1 = uqaVar.D1(this);
            int[] iArr = uqaVar.f1;
            int ceil = (int) Math.ceil(e() / (D1 != -1 ? iArr[1] : iArr[0]));
            if (kf9Var.getChildCount() != 0 && uqa.l1(kf9Var) * ceil > kf9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // se9
    public String F(int i) {
        ArrayList arrayList = this.f.i1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((wpa) arrayList.get(i2)).b) {
                return ((wpa) arrayList.get(i2)).a;
            }
        }
        return ((wpa) h50.g(1, arrayList)).a;
    }

    @Override // se9
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        int l1 = uqa.l1(kf9Var);
        uqa uqaVar = this.f;
        int D1 = uqaVar.D1(this);
        int[] iArr2 = uqaVar.f1;
        int i = D1 != -1 ? iArr2[1] : iArr2[0];
        int ceil = (int) (Math.ceil(e() / i) * l1);
        int measuredHeight = kf9Var.getMeasuredHeight() - kf9Var.getPaddingTop();
        if (l1 == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight);
            iArr[0] = ((int) (f2 / l1)) * i;
            iArr[1] = ((int) f2) % l1;
        }
    }

    @Override // se9
    public final float H(kf9 kf9Var) {
        uqa uqaVar = this.f;
        int D1 = uqaVar.D1(this);
        int[] iArr = uqaVar.f1;
        int i = D1 != -1 ? iArr[1] : iArr[0];
        int ceil = (int) Math.ceil(e() / i);
        if (kf9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int l1 = uqa.l1(kf9Var);
        if (RecyclerView.U(kf9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * l1) - (r2.getTop() - kf9Var.getPaddingTop())) / ((ceil * l1) - (kf9Var.getMeasuredHeight() - kf9Var.getPaddingTop()));
    }

    @Override // se9
    public void I() {
        this.f.u1(0, true);
    }

    @Override // se9
    public final void J(kf9 kf9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < kf9Var.getChildCount(); i2++) {
                View childAt = kf9Var.getChildAt(i2);
                if (childAt instanceof xqa) {
                    i = ((xqa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, kf9Var, true);
            }
        }
    }

    @Override // se9
    public final void K() {
        this.d = true;
        spa R = this.f.R(0);
        if (R != null) {
            uqa.t1(R, null, false);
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        uqa uqaVar = this.f;
        boolean B = fj3.B(uqaVar.c1);
        kqa[] kqaVarArr = uqaVar.i1;
        if (B) {
            if (kqaVarArr[0].a.size() != 0 || kqaVarArr[0].g) {
                if (kqaVarArr[0].a.size() == 0) {
                    boolean[] zArr = kqaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                kqa kqaVar = kqaVarArr[0];
                size = kqaVar.a.size() + kqaVar.m;
                if (size != 0) {
                    boolean[] zArr2 = kqaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        kqa kqaVar2 = kqaVarArr[0];
        if (kqaVar2.o) {
            return kqaVar2.c();
        }
        if (kqaVar2.a.size() != 0 || kqaVarArr[0].g) {
            if (kqaVarArr[0].a.size() == 0) {
                kqa kqaVar3 = kqaVarArr[0];
                boolean[] zArr3 = kqaVar3.i;
                if (zArr3[0]) {
                }
            }
            if (kqaVarArr[0].c() != 0) {
                int c = kqaVarArr[0].c();
                kqa kqaVar4 = kqaVarArr[0];
                return Math.max(c, kqaVar4.a.size() + kqaVar4.m);
            }
            kqa kqaVar5 = kqaVarArr[0];
            size = kqaVar5.a.size() + kqaVar5.m;
            if (size == 0) {
                return size;
            }
            kqa kqaVar6 = kqaVarArr[0];
            boolean[] zArr4 = kqaVar6.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            int i = kqaVar6.n;
            if (i != 0) {
                return size + i;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // of9
    public int d(int i) {
        kqa[] kqaVarArr = this.f.i1;
        if (!this.d && kqaVarArr[0].a.size() == 0) {
            kqa kqaVar = kqaVarArr[0];
            if (!kqaVar.g && kqaVar.l) {
                return 2;
            }
        }
        kqa kqaVar2 = kqaVarArr[0];
        int i2 = kqaVar2.m;
        kqaVar2.a.size();
        int i3 = kqaVarArr[0].m;
        return 0;
    }

    @Override // of9
    public int e() {
        return this.f.i1[0].c();
    }

    @Override // of9
    public void t(kg9 kg9Var, int i) {
        if (kg9Var.f == 0) {
            uqa uqaVar = this.f;
            kqa kqaVar = uqaVar.i1[0];
            ArrayList arrayList = kqaVar.a;
            int i2 = i - kqaVar.m;
            View view = kg9Var.a;
            if (view instanceof xqa) {
                xqa xqaVar = (xqa) view;
                int messageId = xqaVar.getMessageId();
                int D1 = uqaVar.D1(this);
                int[] iArr = uqaVar.f1;
                int i3 = D1 != -1 ? iArr[1] : iArr[0];
                if (i2 < 0 || i2 >= arrayList.size()) {
                    xqaVar.k(i3, null, false);
                    xqaVar.j(false, false);
                    return;
                }
                xa7 xa7Var = (xa7) arrayList.get(i2);
                boolean z = xa7Var.j1() == messageId;
                if (uqaVar.r1) {
                    xqaVar.j(uqaVar.S0[(xa7.E0(xa7Var.k) > uqaVar.c1 ? 1 : (xa7.E0(xa7Var.k) == uqaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var.j1()) >= 0, z);
                } else {
                    xqaVar.j(false, z);
                }
                xqaVar.k(i3, xa7Var, false);
            }
        }
    }

    @Override // of9
    public kg9 x(ViewGroup viewGroup, int i) {
        uqa uqaVar = this.f;
        wie wieVar = uqaVar.u1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            nj G = uqa.G(0, uqaVar.c1, wieVar, context);
            G.setLayoutParams(new wf9(-1, -1));
            return new ue9(G);
        }
        if (this.e == null) {
            this.e = new ts2(viewGroup.getContext(), wieVar);
        }
        xqa xqaVar = new xqa(context, this.e, uqaVar.k1.getCurrentAccount());
        xqaVar.setSpaced(true);
        if (i == 19) {
            xqaVar.A0 = true;
        }
        xqaVar.setGradientView(uqaVar.b);
        if (uqaVar.D1(this) != -1) {
            xqaVar.h0 = true;
        }
        xqaVar.setLayoutParams(new wf9(-1, -2));
        return new ue9(xqaVar);
    }
}
