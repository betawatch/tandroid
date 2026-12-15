// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class nsa extends of9 {
    public final Context c;
    public boolean d;
    public it2 e;
    public final /* synthetic */ tsa f;

    public nsa(tsa tsaVar, Context context) {
        this.f = tsaVar;
        this.c = context;
    }

    @Override // fg9
    public boolean D(hh9 hh9Var) {
        return false;
    }

    @Override // of9
    public final boolean E(gg9 gg9Var) {
        tsa tsaVar = this.f;
        if (!tsaVar.u0()) {
            int ceil = (int) Math.ceil(e() / ((this == tsaVar.K || tsaVar.C1(this) != -1) ? tsaVar.p1[0] : tsaVar.t1));
            if (gg9Var.getChildCount() != 0 && gg9Var.getChildAt(0).getMeasuredHeight() * ceil > gg9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // of9
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((tra) arrayList.get(i2)).b) {
                return ((tra) arrayList.get(i2)).a;
            }
        }
        return ((tra) o40.h(1, arrayList)).a;
    }

    @Override // of9
    public final void G(gg9 gg9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = gg9Var.getChildAt(0).getMeasuredHeight();
        tsa tsaVar = this.f;
        if (tsaVar.D1(this) != -1 || this == tsaVar.L) {
            i = tsaVar.t1;
        } else {
            int C1 = tsaVar.C1(this);
            int[] iArr2 = tsaVar.p1;
            i = C1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = gg9Var.getMeasuredHeight() - gg9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // of9
    public final float H(gg9 gg9Var) {
        int i;
        tsa tsaVar = this.f;
        if (this == tsaVar.L || tsaVar.D1(this) != -1) {
            i = tsaVar.t1;
        } else {
            int C1 = tsaVar.C1(this);
            int[] iArr = tsaVar.p1;
            i = C1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (gg9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = gg9Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.T(gg9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - gg9Var.getPaddingTop())) / ((ceil * measuredHeight) - (gg9Var.getMeasuredHeight() - gg9Var.getPaddingTop()));
    }

    @Override // of9
    public void I() {
        this.f.r1(0, true);
    }

    @Override // of9
    public final void J(gg9 gg9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < gg9Var.getChildCount(); i2++) {
                View childAt = gg9Var.getChildAt(i2);
                if (childAt instanceof wsa) {
                    i = ((wsa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, gg9Var, true);
            }
        }
    }

    @Override // of9
    public final void K() {
        this.d = true;
        nra R = this.f.R(0);
        if (R != null) {
            tsa.q1(R, null, false);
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
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        tsa tsaVar = this.f;
        boolean B = si3.B(tsaVar.m1);
        isa[] isaVarArr = tsaVar.w1;
        if (B) {
            if (isaVarArr[0].a.size() != 0 || isaVarArr[0].g) {
                if (isaVarArr[0].a.size() == 0) {
                    boolean[] zArr = isaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = isaVarArr[0].c().size() + isaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = isaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        isa isaVar = isaVarArr[0];
        if (isaVar.o) {
            return isaVar.e();
        }
        if (isaVar.a.size() != 0 || isaVarArr[0].g) {
            if (isaVarArr[0].a.size() == 0) {
                isa isaVar2 = isaVarArr[0];
                boolean[] zArr3 = isaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (isaVarArr[0].e() != 0) {
                return Math.max(isaVarArr[0].e(), isaVarArr[0].c().size() + isaVarArr[0].d());
            }
            size = isaVarArr[0].c().size() + isaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            isa isaVar3 = isaVarArr[0];
            boolean[] zArr4 = isaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = isaVar3.r;
            if ((z ? isaVar3.u : isaVar3.n) != 0) {
                return (z ? isaVar3.u : isaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // lg9
    public int d(int i) {
        isa[] isaVarArr = this.f.w1;
        if (!this.d && isaVarArr[0].c().size() == 0) {
            isa isaVar = isaVarArr[0];
            if (!isaVar.g && isaVar.l) {
                return 2;
            }
        }
        isaVarArr[0].getClass();
        isaVarArr[0].c().size();
        isaVarArr[0].getClass();
        return 0;
    }

    @Override // lg9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // lg9
    public void t(hh9 hh9Var, int i) {
        tsa tsaVar = this.f;
        int[] iArr = tsaVar.p1;
        isa[] isaVarArr = tsaVar.w1;
        if (hh9Var.f == 0) {
            ArrayList c = isaVarArr[0].c();
            int d = i - isaVarArr[0].d();
            View view = hh9Var.a;
            if (view instanceof wsa) {
                wsa wsaVar = (wsa) view;
                int messageId = wsaVar.getMessageId();
                int i2 = this == tsaVar.K ? iArr[0] : tsaVar.C1(this) != -1 ? iArr[1] : tsaVar.t1;
                if (d < 0 || d >= c.size()) {
                    wsaVar.k(i2, null, false);
                    wsaVar.i(false, false);
                    return;
                }
                db7 db7Var = (db7) c.get(d);
                boolean z = db7Var.f1() == messageId;
                if (tsaVar.F1) {
                    wsaVar.i(tsaVar.c1[(db7.B0(db7Var.k) > tsaVar.m1 ? 1 : (db7.B0(db7Var.k) == tsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(db7Var.f1()) >= 0, z);
                } else {
                    wsaVar.i(false, z);
                }
                wsaVar.k(i2, db7Var, false);
            }
        }
    }

    @Override // lg9
    public hh9 x(ViewGroup viewGroup, int i) {
        tsa tsaVar = this.f;
        cyb cybVar = tsaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            wi H = tsa.H(0, tsaVar.m1, cybVar, context);
            H.setLayoutParams(new tg9(-1, -1));
            return new qf9(H);
        }
        if (this.e == null) {
            this.e = new it2(viewGroup.getContext(), cybVar);
        }
        wsa wsaVar = new wsa(context, this.e, tsaVar.y1.getCurrentAccount());
        if (i == 19) {
            wsaVar.x0 = true;
        }
        wsaVar.setGradientView(tsaVar.E);
        if (tsaVar.C1(this) != -1) {
            wsaVar.e0 = true;
        }
        wsaVar.setLayoutParams(new tg9(-1, -2));
        return new qf9(wsaVar);
    }
}
