// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class lsa extends mf9 {
    public final Context c;
    public boolean d;
    public it2 e;
    public final /* synthetic */ rsa f;

    public lsa(rsa rsaVar, Context context) {
        this.f = rsaVar;
        this.c = context;
    }

    @Override // dg9
    public boolean D(fh9 fh9Var) {
        return false;
    }

    @Override // mf9
    public final boolean E(eg9 eg9Var) {
        rsa rsaVar = this.f;
        if (!rsaVar.u0()) {
            int ceil = (int) Math.ceil(e() / ((this == rsaVar.K || rsaVar.C1(this) != -1) ? rsaVar.p1[0] : rsaVar.t1));
            if (eg9Var.getChildCount() != 0 && eg9Var.getChildAt(0).getMeasuredHeight() * ceil > eg9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // mf9
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((rra) arrayList.get(i2)).b) {
                return ((rra) arrayList.get(i2)).a;
            }
        }
        return ((rra) o40.h(1, arrayList)).a;
    }

    @Override // mf9
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = eg9Var.getChildAt(0).getMeasuredHeight();
        rsa rsaVar = this.f;
        if (rsaVar.D1(this) != -1 || this == rsaVar.L) {
            i = rsaVar.t1;
        } else {
            int C1 = rsaVar.C1(this);
            int[] iArr2 = rsaVar.p1;
            i = C1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = eg9Var.getMeasuredHeight() - eg9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // mf9
    public final float H(eg9 eg9Var) {
        int i;
        rsa rsaVar = this.f;
        if (this == rsaVar.L || rsaVar.D1(this) != -1) {
            i = rsaVar.t1;
        } else {
            int C1 = rsaVar.C1(this);
            int[] iArr = rsaVar.p1;
            i = C1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (eg9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = eg9Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.T(eg9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - eg9Var.getPaddingTop())) / ((ceil * measuredHeight) - (eg9Var.getMeasuredHeight() - eg9Var.getPaddingTop()));
    }

    @Override // mf9
    public void I() {
        this.f.r1(0, true);
    }

    @Override // mf9
    public final void J(eg9 eg9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < eg9Var.getChildCount(); i2++) {
                View childAt = eg9Var.getChildAt(i2);
                if (childAt instanceof usa) {
                    i = ((usa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, eg9Var, true);
            }
        }
    }

    @Override // mf9
    public final void K() {
        this.d = true;
        lra R = this.f.R(0);
        if (R != null) {
            rsa.q1(R, null, false);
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
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        rsa rsaVar = this.f;
        boolean B = si3.B(rsaVar.m1);
        gsa[] gsaVarArr = rsaVar.w1;
        if (B) {
            if (gsaVarArr[0].a.size() != 0 || gsaVarArr[0].g) {
                if (gsaVarArr[0].a.size() == 0) {
                    boolean[] zArr = gsaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = gsaVarArr[0].c().size() + gsaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = gsaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        gsa gsaVar = gsaVarArr[0];
        if (gsaVar.o) {
            return gsaVar.e();
        }
        if (gsaVar.a.size() != 0 || gsaVarArr[0].g) {
            if (gsaVarArr[0].a.size() == 0) {
                gsa gsaVar2 = gsaVarArr[0];
                boolean[] zArr3 = gsaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (gsaVarArr[0].e() != 0) {
                return Math.max(gsaVarArr[0].e(), gsaVarArr[0].c().size() + gsaVarArr[0].d());
            }
            size = gsaVarArr[0].c().size() + gsaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            gsa gsaVar3 = gsaVarArr[0];
            boolean[] zArr4 = gsaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = gsaVar3.r;
            if ((z ? gsaVar3.u : gsaVar3.n) != 0) {
                return (z ? gsaVar3.u : gsaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // jg9
    public int d(int i) {
        gsa[] gsaVarArr = this.f.w1;
        if (!this.d && gsaVarArr[0].c().size() == 0) {
            gsa gsaVar = gsaVarArr[0];
            if (!gsaVar.g && gsaVar.l) {
                return 2;
            }
        }
        gsaVarArr[0].getClass();
        gsaVarArr[0].c().size();
        gsaVarArr[0].getClass();
        return 0;
    }

    @Override // jg9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // jg9
    public void t(fh9 fh9Var, int i) {
        rsa rsaVar = this.f;
        int[] iArr = rsaVar.p1;
        gsa[] gsaVarArr = rsaVar.w1;
        if (fh9Var.f == 0) {
            ArrayList c = gsaVarArr[0].c();
            int d = i - gsaVarArr[0].d();
            View view = fh9Var.a;
            if (view instanceof usa) {
                usa usaVar = (usa) view;
                int messageId = usaVar.getMessageId();
                int i2 = this == rsaVar.K ? iArr[0] : rsaVar.C1(this) != -1 ? iArr[1] : rsaVar.t1;
                if (d < 0 || d >= c.size()) {
                    usaVar.k(i2, null, false);
                    usaVar.i(false, false);
                    return;
                }
                bb7 bb7Var = (bb7) c.get(d);
                boolean z = bb7Var.f1() == messageId;
                if (rsaVar.F1) {
                    usaVar.i(rsaVar.c1[(bb7.B0(bb7Var.k) > rsaVar.m1 ? 1 : (bb7.B0(bb7Var.k) == rsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(bb7Var.f1()) >= 0, z);
                } else {
                    usaVar.i(false, z);
                }
                usaVar.k(i2, bb7Var, false);
            }
        }
    }

    @Override // jg9
    public fh9 x(ViewGroup viewGroup, int i) {
        rsa rsaVar = this.f;
        ayb aybVar = rsaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wi H = rsa.H(0, rsaVar.m1, aybVar, context);
            H.setLayoutParams(new rg9(-1, -1));
            return new of9(H);
        }
        if (this.e == null) {
            this.e = new it2(viewGroup.getContext(), aybVar);
        }
        usa usaVar = new usa(context, this.e, rsaVar.y1.getCurrentAccount());
        if (i == 19) {
            usaVar.x0 = true;
        }
        usaVar.setGradientView(rsaVar.E);
        if (rsaVar.C1(this) != -1) {
            usaVar.e0 = true;
        }
        usaVar.setLayoutParams(new rg9(-1, -2));
        return new of9(usaVar);
    }
}
