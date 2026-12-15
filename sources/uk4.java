// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uk4 extends zf9 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ zk4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public uk4(zk4 zk4Var, Context context, int i) {
        this.w = zk4Var;
        this.r = context;
        this.s = i;
    }

    @Override // mf9
    public final String F(int i) {
        return null;
    }

    @Override // mf9
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // zf9
    public final int M(int i) {
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) zk4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // zf9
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

    @Override // zf9
    public final int R() {
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !zk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // zf9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new vb5(this.r, null);
            view.setBackgroundColor(eyb.v0(null, eyb.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((vb5) view).setText(ii6.e0(((bb7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // zf9
    public final boolean V(int i, int i2, fh9 fh9Var) {
        return i == 0 || i2 != 0;
    }

    @Override // zf9
    public final void W(int i, int i2, fh9 fh9Var) {
        boolean z;
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) zk4Var.r.get((String) arrayList.get(i));
            int i4 = fh9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((vb5) view).setText(ii6.e0(((bb7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    foa foaVar = (foa) view;
                    bb7 bb7Var = (bb7) arrayList2.get(i2);
                    boolean z3 = foaVar.getMessage() != null && foaVar.getMessage().f1() == bb7Var.f1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zk4Var.N)) {
                        z2 = true;
                    }
                    foaVar.f(bb7Var, z2);
                    foaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, foaVar, bb7Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            joa joaVar = (joa) view;
            bb7 bb7Var2 = (bb7) arrayList2.get(i2);
            if (joaVar.getMessage() == null || joaVar.getMessage().f1() != bb7Var2.f1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zk4Var.N)) {
                z = true;
            }
            joaVar.c(bb7Var2, z);
            joaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, joaVar, bb7Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout vb5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            vb5Var = new vb5(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new tk4(this, context);
                } else {
                    ro4 ro4Var = new ro4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        ro4Var.setViewType(4);
                    } else {
                        ro4Var.setViewType(3);
                    }
                    ro4Var.setIsSingleCell(true);
                    frameLayout = ro4Var;
                }
                return e37.h(frameLayout, frameLayout, -1, -2);
            }
            vb5Var = new joa(2, null, context);
        }
        frameLayout = vb5Var;
        return e37.h(frameLayout, frameLayout, -1, -2);
    }
}
