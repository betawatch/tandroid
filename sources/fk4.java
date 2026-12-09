// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fk4 extends cf9 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ kk4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public fk4(kk4 kk4Var, Context context, int i) {
        this.w = kk4Var;
        this.r = context;
        this.s = i;
    }

    @Override // pe9
    public final String F(int i) {
        return null;
    }

    @Override // pe9
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // cf9
    public final int M(int i) {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) kk4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // cf9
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

    @Override // cf9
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

    @Override // cf9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new bb5(this.r, null);
            view.setBackgroundColor(nwb.x0(null, nwb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((bb5) view).setText(kh6.e0(((pa7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // cf9
    public final boolean V(int i, int i2, ig9 ig9Var) {
        return i == 0 || i2 != 0;
    }

    @Override // cf9
    public final void W(int i, int i2, ig9 ig9Var) {
        boolean z;
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) kk4Var.r.get((String) arrayList.get(i));
            int i4 = ig9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((bb5) view).setText(kh6.e0(((pa7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    yma ymaVar = (yma) view;
                    pa7 pa7Var = (pa7) arrayList2.get(i2);
                    boolean z3 = ymaVar.getMessage() != null && ymaVar.getMessage().f1() == pa7Var.f1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && kk4Var.N)) {
                        z2 = true;
                    }
                    ymaVar.f(pa7Var, z2);
                    ymaVar.getViewTreeObserver().addOnPreDrawListener(new j52(this, ymaVar, pa7Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            dna dnaVar = (dna) view;
            pa7 pa7Var2 = (pa7) arrayList2.get(i2);
            if (dnaVar.getMessage() == null || dnaVar.getMessage().f1() != pa7Var2.f1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && kk4Var.N)) {
                z = true;
            }
            dnaVar.c(pa7Var2, z);
            dnaVar.getViewTreeObserver().addOnPreDrawListener(new j52(this, dnaVar, pa7Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout bb5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            bb5Var = new bb5(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ek4(this, context);
                } else {
                    bo4 bo4Var = new bo4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        bo4Var.setViewType(4);
                    } else {
                        bo4Var.setViewType(3);
                    }
                    bo4Var.setIsSingleCell(true);
                    frameLayout = bo4Var;
                }
                return j07.h(frameLayout, frameLayout, -1, -2);
            }
            bb5Var = new dna(2, null, context);
        }
        frameLayout = bb5Var;
        return j07.h(frameLayout, frameLayout, -1, -2);
    }
}
