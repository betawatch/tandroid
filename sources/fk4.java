// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fk4 extends te9 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ kk4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public fk4(kk4 kk4Var, Context context, int i) {
        this.w = kk4Var;
        this.r = context;
        this.s = i;
    }

    @Override // ge9
    public final String F(int i) {
        return null;
    }

    @Override // ge9
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // te9
    public final int M(int i) {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) kk4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // te9
    public final int P(int i, int i2) {
        if (i >= this.w.n.size()) {
            return 2;
        }
        if (i != 0 && i2 == 0) {
            return 0;
        }
        byte b = this.s;
        return (b == 2 || b == 4) ? 3 : 1;
    }

    @Override // te9
    public final int R() {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !kk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // te9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new ab5(this.r, null);
            view.setBackgroundColor(jwb.x0(null, jwb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((ab5) view).setText(jh6.e0(((ca7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // te9
    public final boolean V(int i, int i2, zf9 zf9Var) {
        return i == 0 || i2 != 0;
    }

    @Override // te9
    public final void W(int i, int i2, zf9 zf9Var) {
        boolean z;
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) kk4Var.r.get((String) arrayList.get(i));
            int i4 = zf9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((ab5) view).setText(jh6.e0(((ca7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    rma rmaVar = (rma) view;
                    ca7 ca7Var = (ca7) arrayList2.get(i2);
                    boolean z3 = rmaVar.getMessage() != null && rmaVar.getMessage().f1() == ca7Var.f1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && kk4Var.N)) {
                        z2 = true;
                    }
                    rmaVar.f(ca7Var, z2);
                    rmaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, rmaVar, ca7Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            wma wmaVar = (wma) view;
            ca7 ca7Var2 = (ca7) arrayList2.get(i2);
            if (wmaVar.getMessage() == null || wmaVar.getMessage().f1() != ca7Var2.f1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && kk4Var.N)) {
                z = true;
            }
            wmaVar.c(ca7Var2, z);
            wmaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, wmaVar, ca7Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout ab5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            ab5Var = new ab5(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ek4(this, context);
                } else {
                    ao4 ao4Var = new ao4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        ao4Var.setViewType(4);
                    } else {
                        ao4Var.setViewType(3);
                    }
                    ao4Var.setIsSingleCell(true);
                    frameLayout = ao4Var;
                }
                return xz6.h(frameLayout, frameLayout, -1, -2);
            }
            ab5Var = new wma(2, null, context);
        }
        frameLayout = ab5Var;
        return xz6.h(frameLayout, frameLayout, -1, -2);
    }
}
