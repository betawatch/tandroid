// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ui4 extends pb9 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ zi4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public ui4(zi4 zi4Var, Context context, int i) {
        this.w = zi4Var;
        this.r = context;
        this.s = i;
    }

    @Override // cb9
    public final String F(int i) {
        return null;
    }

    @Override // cb9
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // pb9
    public final int M(int i) {
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) zi4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // pb9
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

    @Override // pb9
    public final int R() {
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !zi4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // pb9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new m85(this.r, null);
            view.setBackgroundColor(etb.w0(null, etb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((m85) view).setText(ue6.e0(((z77) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // pb9
    public final boolean V(int i, int i2, zc9 zc9Var) {
        return i == 0 || i2 != 0;
    }

    @Override // pb9
    public final void W(int i, int i2, zc9 zc9Var) {
        boolean z;
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) zi4Var.r.get((String) arrayList.get(i));
            int i4 = zc9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((m85) view).setText(ue6.e0(((z77) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    uja ujaVar = (uja) view;
                    z77 z77Var = (z77) arrayList2.get(i2);
                    boolean z3 = ujaVar.getMessage() != null && ujaVar.getMessage().e1() == z77Var.e1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zi4Var.N)) {
                        z2 = true;
                    }
                    ujaVar.f(z77Var, z2);
                    ujaVar.getViewTreeObserver().addOnPreDrawListener(new n42(this, ujaVar, z77Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            yja yjaVar = (yja) view;
            z77 z77Var2 = (z77) arrayList2.get(i2);
            if (yjaVar.getMessage() == null || yjaVar.getMessage().e1() != z77Var2.e1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zi4Var.N)) {
                z = true;
            }
            yjaVar.c(z77Var2, z);
            yjaVar.getViewTreeObserver().addOnPreDrawListener(new n42(this, yjaVar, z77Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout m85Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            m85Var = new m85(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ti4(this, context);
                } else {
                    rm4 rm4Var = new rm4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        rm4Var.setViewType(4);
                    } else {
                        rm4Var.setViewType(3);
                    }
                    rm4Var.setIsSingleCell(true);
                    frameLayout = rm4Var;
                }
                return rw6.h(frameLayout, frameLayout, -1, -2);
            }
            m85Var = new yja(2, null, context);
        }
        frameLayout = m85Var;
        return rw6.h(frameLayout, frameLayout, -1, -2);
    }
}
