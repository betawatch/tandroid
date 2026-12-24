// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qk4 extends wh9 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ vk4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public qk4(vk4 vk4Var, Context context, int i) {
        this.w = vk4Var;
        this.r = context;
        this.s = i;
    }

    @Override // jh9
    public final String F(int i) {
        return null;
    }

    @Override // jh9
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // wh9
    public final int M(int i) {
        vk4 vk4Var = this.w;
        ArrayList arrayList = vk4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) vk4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // wh9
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

    @Override // wh9
    public final int R() {
        vk4 vk4Var = this.w;
        ArrayList arrayList = vk4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !vk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // wh9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new ec5(this.r, null);
            view.setBackgroundColor(p0c.v0(null, p0c.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((ec5) view).setText(wi6.e0(((fc7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // wh9
    public final boolean V(int i, int i2, cj9 cj9Var) {
        return i == 0 || i2 != 0;
    }

    @Override // wh9
    public final void W(int i, int i2, cj9 cj9Var) {
        boolean z;
        vk4 vk4Var = this.w;
        ArrayList arrayList = vk4Var.n;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) vk4Var.r.get((String) arrayList.get(i));
            int i4 = cj9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((ec5) view).setText(wi6.e0(((fc7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    fqa fqaVar = (fqa) view;
                    fc7 fc7Var = (fc7) arrayList2.get(i2);
                    boolean z3 = fqaVar.getMessage() != null && fqaVar.getMessage().i1() == fc7Var.i1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vk4Var.N)) {
                        z2 = true;
                    }
                    fqaVar.f(fc7Var, z2);
                    fqaVar.getViewTreeObserver().addOnPreDrawListener(new z42(this, fqaVar, fc7Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            jqa jqaVar = (jqa) view;
            fc7 fc7Var2 = (fc7) arrayList2.get(i2);
            if (jqaVar.getMessage() == null || jqaVar.getMessage().i1() != fc7Var2.i1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vk4Var.N)) {
                z = true;
            }
            jqaVar.c(fc7Var2, z);
            jqaVar.getViewTreeObserver().addOnPreDrawListener(new z42(this, jqaVar, fc7Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout ec5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            ec5Var = new ec5(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new pk4(this, context);
                } else {
                    po4 po4Var = new po4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        po4Var.setViewType(4);
                    } else {
                        po4Var.setViewType(3);
                    }
                    po4Var.setIsSingleCell(true);
                    frameLayout = po4Var;
                }
                return j47.h(frameLayout, frameLayout, -1, -2);
            }
            ec5Var = new jqa(2, null, context);
        }
        frameLayout = ec5Var;
        return j47.h(frameLayout, frameLayout, -1, -2);
    }
}
