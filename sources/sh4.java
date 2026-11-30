// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sh4 extends g99 {
    public final Context r;
    public final rh4 s = new rh4(this);
    public final /* synthetic */ vh4 w;

    public sh4(vh4 vh4Var, Context context) {
        this.w = vh4Var;
        this.r = context;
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
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // g99
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // g99
    public final int R() {
        vh4 vh4Var = this.w;
        ArrayList arrayList = vh4Var.n;
        int i = 0;
        if (vh4Var.f.isEmpty() || (arrayList.isEmpty() && vh4Var.N)) {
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
        return true;
    }

    @Override // g99
    public final void W(int i, int i2, na9 na9Var) {
        vh4 vh4Var = this.w;
        ArrayList arrayList = vh4Var.n;
        int i3 = na9Var.f;
        View view = na9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) vh4Var.r.get((String) arrayList.get(i));
            int i4 = na9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((m65) view).setText(sc6.e0(((y57) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                pha phaVar = (pha) view;
                y57 y57Var = (y57) arrayList2.get(i2);
                boolean z2 = phaVar.getMessage() != null && phaVar.getMessage().e1() == y57Var.e1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vh4Var.N)) {
                    z = true;
                }
                phaVar.E = z;
                phaVar.e();
                phaVar.c0 = y57Var;
                phaVar.requestLayout();
                phaVar.getViewTreeObserver().addOnPreDrawListener(new x32(this, phaVar, y57Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        m65 m65Var;
        Context context = this.r;
        if (i == 0) {
            m65Var = new m65(context, null);
        } else if (i != 1) {
            pl4 pl4Var = new pl4(context, null);
            pl4Var.setViewType(5);
            pl4Var.setIsSingleCell(true);
            m65Var = pl4Var;
        } else {
            pha phaVar = new pha(1, null, context);
            phaVar.setDelegate(this.s);
            m65Var = phaVar;
        }
        return uv6.h(m65Var, m65Var, -1, -2);
    }
}
