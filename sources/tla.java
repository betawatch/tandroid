// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class tla extends c99 {
    public final Context c;
    public boolean d;
    public je4 e;
    public final /* synthetic */ zla f;

    public tla(zla zlaVar, Context context) {
        this.f = zlaVar;
        this.c = context;
    }

    @Override // t99
    public boolean D(xa9 xa9Var) {
        return false;
    }

    @Override // c99
    public final boolean E(u99 u99Var) {
        zla zlaVar = this.f;
        if (!zlaVar.q0()) {
            int ceil = (int) Math.ceil(e() / ((this == zlaVar.K || zlaVar.x1(this) != -1) ? zlaVar.p1[0] : zlaVar.t1));
            if (u99Var.getChildCount() != 0 && u99Var.getChildAt(0).getMeasuredHeight() * ceil > u99Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // c99
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((zka) arrayList.get(i2)).b) {
                return ((zka) arrayList.get(i2)).a;
            }
        }
        return ((zka) b10.g(1, arrayList)).a;
    }

    @Override // c99
    public final void G(u99 u99Var, float f, int[] iArr) {
        int i;
        int measuredHeight = u99Var.getChildAt(0).getMeasuredHeight();
        zla zlaVar = this.f;
        if (zlaVar.y1(this) != -1 || this == zlaVar.L) {
            i = zlaVar.t1;
        } else {
            int x1 = zlaVar.x1(this);
            int[] iArr2 = zlaVar.p1;
            i = x1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = u99Var.getMeasuredHeight() - u99Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // c99
    public final float H(u99 u99Var) {
        int i;
        zla zlaVar = this.f;
        if (this == zlaVar.L || zlaVar.y1(this) != -1) {
            i = zlaVar.t1;
        } else {
            int x1 = zlaVar.x1(this);
            int[] iArr = zlaVar.p1;
            i = x1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (u99Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = u99Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.S(u99Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - u99Var.getPaddingTop())) / ((ceil * measuredHeight) - (u99Var.getMeasuredHeight() - u99Var.getPaddingTop()));
    }

    @Override // c99
    public void I() {
        this.f.n1(0, true);
    }

    @Override // c99
    public final void J(u99 u99Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < u99Var.getChildCount(); i2++) {
                View childAt = u99Var.getChildAt(i2);
                if (childAt instanceof dma) {
                    i = ((dma) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, u99Var, true);
            }
        }
    }

    @Override // c99
    public final void K() {
        this.d = true;
        uka P = this.f.P(0);
        if (P != null) {
            zla.m1(P, null, false);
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
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        zla zlaVar = this.f;
        boolean B = fh3.B(zlaVar.m1);
        ola[] olaVarArr = zlaVar.w1;
        if (B) {
            if (olaVarArr[0].a.size() != 0 || olaVarArr[0].g) {
                if (olaVarArr[0].a.size() == 0) {
                    boolean[] zArr = olaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = olaVarArr[0].c().size() + olaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = olaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        ola olaVar = olaVarArr[0];
        if (olaVar.o) {
            return olaVar.e();
        }
        if (olaVar.a.size() != 0 || olaVarArr[0].g) {
            if (olaVarArr[0].a.size() == 0) {
                ola olaVar2 = olaVarArr[0];
                boolean[] zArr3 = olaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (olaVarArr[0].e() != 0) {
                return Math.max(olaVarArr[0].e(), olaVarArr[0].c().size() + olaVarArr[0].d());
            }
            size = olaVarArr[0].c().size() + olaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            ola olaVar3 = olaVarArr[0];
            boolean[] zArr4 = olaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = olaVar3.r;
            if ((z ? olaVar3.u : olaVar3.n) != 0) {
                return (z ? olaVar3.u : olaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // aa9
    public int d(int i) {
        ola[] olaVarArr = this.f.w1;
        if (!this.d && olaVarArr[0].c().size() == 0) {
            ola olaVar = olaVarArr[0];
            if (!olaVar.g && olaVar.l) {
                return 2;
            }
        }
        olaVarArr[0].getClass();
        olaVarArr[0].c().size();
        olaVarArr[0].getClass();
        return 0;
    }

    @Override // aa9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // aa9
    public void t(xa9 xa9Var, int i) {
        zla zlaVar = this.f;
        int[] iArr = zlaVar.p1;
        ola[] olaVarArr = zlaVar.w1;
        if (xa9Var.f == 0) {
            ArrayList c = olaVarArr[0].c();
            int d = i - olaVarArr[0].d();
            View view = xa9Var.a;
            if (view instanceof dma) {
                dma dmaVar = (dma) view;
                int messageId = dmaVar.getMessageId();
                int i2 = this == zlaVar.K ? iArr[0] : zlaVar.x1(this) != -1 ? iArr[1] : zlaVar.t1;
                if (d < 0 || d >= c.size()) {
                    dmaVar.k(i2, null, false);
                    dmaVar.i(false, false);
                    return;
                }
                s67 s67Var = (s67) c.get(d);
                boolean z = s67Var.e1() == messageId;
                if (zlaVar.F1) {
                    dmaVar.i(zlaVar.c1[(s67.B0(s67Var.k) > zlaVar.m1 ? 1 : (s67.B0(s67Var.k) == zlaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(s67Var.e1()) >= 0, z);
                } else {
                    dmaVar.i(false, z);
                }
                dmaVar.k(i2, s67Var, false);
            }
        }
    }

    @Override // aa9
    public xa9 x(ViewGroup viewGroup, int i) {
        zla zlaVar = this.f;
        wqb wqbVar = zlaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            cj G = zla.G(0, zlaVar.m1, wqbVar, context);
            G.setLayoutParams(new ja9(-1, -1));
            return new e99(G);
        }
        if (this.e == null) {
            this.e = new je4(viewGroup.getContext(), wqbVar);
        }
        dma dmaVar = new dma(context, this.e, zlaVar.y1.getCurrentAccount());
        if (i == 19) {
            dmaVar.x0 = true;
        }
        dmaVar.setGradientView(zlaVar.E);
        if (zlaVar.x1(this) != -1) {
            dmaVar.e0 = true;
        }
        dmaVar.setLayoutParams(new ja9(-1, -2));
        return new e99(dmaVar);
    }
}
