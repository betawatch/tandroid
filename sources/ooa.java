// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class ooa extends ub9 {
    public final Context c;
    public boolean d;
    public ns2 e;
    public final /* synthetic */ uoa f;

    public ooa(uoa uoaVar, Context context) {
        this.f = uoaVar;
        this.c = context;
    }

    @Override // lc9
    public boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // ub9
    public final boolean E(mc9 mc9Var) {
        uoa uoaVar = this.f;
        if (!uoaVar.q0()) {
            int ceil = (int) Math.ceil(e() / ((this == uoaVar.K || uoaVar.x1(this) != -1) ? uoaVar.p1[0] : uoaVar.t1));
            if (mc9Var.getChildCount() != 0 && mc9Var.getChildAt(0).getMeasuredHeight() * ceil > mc9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // ub9
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((tna) arrayList.get(i2)).b) {
                return ((tna) arrayList.get(i2)).a;
            }
        }
        return ((tna) z00.g(1, arrayList)).a;
    }

    @Override // ub9
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = mc9Var.getChildAt(0).getMeasuredHeight();
        uoa uoaVar = this.f;
        if (uoaVar.y1(this) != -1 || this == uoaVar.L) {
            i = uoaVar.t1;
        } else {
            int x1 = uoaVar.x1(this);
            int[] iArr2 = uoaVar.p1;
            i = x1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = mc9Var.getMeasuredHeight() - mc9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // ub9
    public final float H(mc9 mc9Var) {
        int i;
        uoa uoaVar = this.f;
        if (this == uoaVar.L || uoaVar.y1(this) != -1) {
            i = uoaVar.t1;
        } else {
            int x1 = uoaVar.x1(this);
            int[] iArr = uoaVar.p1;
            i = x1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (mc9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = mc9Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.S(mc9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - mc9Var.getPaddingTop())) / ((ceil * measuredHeight) - (mc9Var.getMeasuredHeight() - mc9Var.getPaddingTop()));
    }

    @Override // ub9
    public void I() {
        this.f.n1(0, true);
    }

    @Override // ub9
    public final void J(mc9 mc9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < mc9Var.getChildCount(); i2++) {
                View childAt = mc9Var.getChildAt(i2);
                if (childAt instanceof yoa) {
                    i = ((yoa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, mc9Var, true);
            }
        }
    }

    @Override // ub9
    public final void K() {
        this.d = true;
        ona P = this.f.P(0);
        if (P != null) {
            uoa.m1(P, null, false);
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
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        uoa uoaVar = this.f;
        boolean B = uh3.B(uoaVar.m1);
        joa[] joaVarArr = uoaVar.w1;
        if (B) {
            if (joaVarArr[0].a.size() != 0 || joaVarArr[0].g) {
                if (joaVarArr[0].a.size() == 0) {
                    boolean[] zArr = joaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = joaVarArr[0].c().size() + joaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = joaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        joa joaVar = joaVarArr[0];
        if (joaVar.o) {
            return joaVar.e();
        }
        if (joaVar.a.size() != 0 || joaVarArr[0].g) {
            if (joaVarArr[0].a.size() == 0) {
                joa joaVar2 = joaVarArr[0];
                boolean[] zArr3 = joaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (joaVarArr[0].e() != 0) {
                return Math.max(joaVarArr[0].e(), joaVarArr[0].c().size() + joaVarArr[0].d());
            }
            size = joaVarArr[0].c().size() + joaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            joa joaVar3 = joaVarArr[0];
            boolean[] zArr4 = joaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = joaVar3.r;
            if ((z ? joaVar3.u : joaVar3.n) != 0) {
                return (z ? joaVar3.u : joaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // sc9
    public int d(int i) {
        joa[] joaVarArr = this.f.w1;
        if (!this.d && joaVarArr[0].c().size() == 0) {
            joa joaVar = joaVarArr[0];
            if (!joaVar.g && joaVar.l) {
                return 2;
            }
        }
        joaVarArr[0].getClass();
        joaVarArr[0].c().size();
        joaVarArr[0].getClass();
        return 0;
    }

    @Override // sc9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // sc9
    public void t(pd9 pd9Var, int i) {
        uoa uoaVar = this.f;
        int[] iArr = uoaVar.p1;
        joa[] joaVarArr = uoaVar.w1;
        if (pd9Var.f == 0) {
            ArrayList c = joaVarArr[0].c();
            int d = i - joaVarArr[0].d();
            View view = pd9Var.a;
            if (view instanceof yoa) {
                yoa yoaVar = (yoa) view;
                int messageId = yoaVar.getMessageId();
                int i2 = this == uoaVar.K ? iArr[0] : uoaVar.x1(this) != -1 ? iArr[1] : uoaVar.t1;
                if (d < 0 || d >= c.size()) {
                    yoaVar.k(i2, null, false);
                    yoaVar.i(false, false);
                    return;
                }
                t87 t87Var = (t87) c.get(d);
                boolean z = t87Var.e1() == messageId;
                if (uoaVar.F1) {
                    yoaVar.i(uoaVar.c1[(t87.B0(t87Var.k) > uoaVar.m1 ? 1 : (t87.B0(t87Var.k) == uoaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(t87Var.e1()) >= 0, z);
                } else {
                    yoaVar.i(false, z);
                }
                yoaVar.k(i2, t87Var, false);
            }
        }
    }

    @Override // sc9
    public pd9 x(ViewGroup viewGroup, int i) {
        uoa uoaVar = this.f;
        stb stbVar = uoaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            ji G = uoa.G(0, uoaVar.m1, stbVar, context);
            G.setLayoutParams(new bd9(-1, -1));
            return new wb9(G);
        }
        if (this.e == null) {
            this.e = new ns2(viewGroup.getContext(), stbVar);
        }
        yoa yoaVar = new yoa(context, this.e, uoaVar.y1.getCurrentAccount());
        if (i == 19) {
            yoaVar.x0 = true;
        }
        yoaVar.setGradientView(uoaVar.E);
        if (uoaVar.x1(this) != -1) {
            yoaVar.e0 = true;
        }
        yoaVar.setLayoutParams(new bd9(-1, -2));
        return new wb9(yoaVar);
    }
}
