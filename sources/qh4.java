// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qh4 extends g99 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ vh4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public qh4(vh4 vh4Var, Context context, int i) {
        this.w = vh4Var;
        this.r = context;
        this.s = i;
    }

    @Override // t89
    public final String F(int i) {
        return null;
    }

    @Override // t89
    public final void G(l99 l99Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // g99
    public final int M(int i) {
        vh4 vh4Var = this.w;
        ArrayList arrayList = vh4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) vh4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // g99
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

    @Override // g99
    public final int R() {
        vh4 vh4Var = this.w;
        ArrayList arrayList = vh4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !vh4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // g99
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new m65(this.r, null);
            view.setBackgroundColor(pqb.w0(null, pqb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((m65) view).setText(sc6.e0(((y57) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // g99
    public final boolean V(int i, int i2, na9 na9Var) {
        return i == 0 || i2 != 0;
    }

    @Override // g99
    public final void W(int i, int i2, na9 na9Var) {
        boolean z;
        vh4 vh4Var = this.w;
        ArrayList arrayList = vh4Var.n;
        int i3 = na9Var.f;
        View view = na9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) vh4Var.r.get((String) arrayList.get(i));
            int i4 = na9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((m65) view).setText(sc6.e0(((y57) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    iha ihaVar = (iha) view;
                    y57 y57Var = (y57) arrayList2.get(i2);
                    boolean z3 = ihaVar.getMessage() != null && ihaVar.getMessage().e1() == y57Var.e1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vh4Var.N)) {
                        z2 = true;
                    }
                    ihaVar.f(y57Var, z2);
                    ihaVar.getViewTreeObserver().addOnPreDrawListener(new x32(this, ihaVar, y57Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            mha mhaVar = (mha) view;
            y57 y57Var2 = (y57) arrayList2.get(i2);
            if (mhaVar.getMessage() == null || mhaVar.getMessage().e1() != y57Var2.e1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vh4Var.N)) {
                z = true;
            }
            mhaVar.c(y57Var2, z);
            mhaVar.getViewTreeObserver().addOnPreDrawListener(new x32(this, mhaVar, y57Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout m65Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            m65Var = new m65(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ph4(this, context);
                } else {
                    pl4 pl4Var = new pl4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        pl4Var.setViewType(4);
                    } else {
                        pl4Var.setViewType(3);
                    }
                    pl4Var.setIsSingleCell(true);
                    frameLayout = pl4Var;
                }
                return uv6.h(frameLayout, frameLayout, -1, -2);
            }
            m65Var = new mha(2, null, context);
        }
        frameLayout = m65Var;
        return uv6.h(frameLayout, frameLayout, -1, -2);
    }
}
