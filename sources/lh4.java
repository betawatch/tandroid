// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lh4 extends v79 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ oh4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public lh4(oh4 oh4Var, Context context, int i) {
        this.w = oh4Var;
        this.r = context;
        this.s = i;
    }

    @Override // i79
    public final String F(int i) {
        return null;
    }

    @Override // i79
    public final void G(a89 a89Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // v79
    public final int M(int i) {
        oh4 oh4Var = this.w;
        ArrayList arrayList = oh4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) oh4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // v79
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

    @Override // v79
    public final int R() {
        oh4 oh4Var = this.w;
        ArrayList arrayList = oh4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !oh4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override // v79
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new u85(this.r, null);
            view.setBackgroundColor(eve.v0(null, eve.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((u85) view).setText(md6.e0(((n57) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // v79
    public final boolean V(int i, int i2, z89 z89Var) {
        return i == 0 || i2 != 0;
    }

    @Override // v79
    public final void W(int i, int i2, z89 z89Var) {
        boolean z;
        oh4 oh4Var = this.w;
        ArrayList arrayList = oh4Var.n;
        int i3 = z89Var.f;
        View view = z89Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) oh4Var.r.get((String) arrayList.get(i));
            int i4 = z89Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((u85) view).setText(md6.e0(((n57) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    wda wdaVar = (wda) view;
                    n57 n57Var = (n57) arrayList2.get(i2);
                    boolean z3 = wdaVar.getMessage() != null && wdaVar.getMessage().j1() == n57Var.j1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && oh4Var.Q)) {
                        z2 = true;
                    }
                    wdaVar.g(n57Var, z2);
                    wdaVar.getViewTreeObserver().addOnPreDrawListener(new j32(this, wdaVar, n57Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            aea aeaVar = (aea) view;
            n57 n57Var2 = (n57) arrayList2.get(i2);
            if (aeaVar.getMessage() == null || aeaVar.getMessage().j1() != n57Var2.j1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && oh4Var.Q)) {
                z = true;
            }
            aeaVar.c(n57Var2, z);
            aeaVar.getViewTreeObserver().addOnPreDrawListener(new j32(this, aeaVar, n57Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        FrameLayout u85Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            u85Var = new u85(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new kh4(this, context);
                } else {
                    fl4 fl4Var = new fl4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        fl4Var.setViewType(4);
                    } else {
                        fl4Var.setViewType(3);
                    }
                    fl4Var.setIsSingleCell(true);
                    frameLayout = fl4Var;
                }
                return tm6.k(frameLayout, frameLayout, -1, -2);
            }
            u85Var = new aea(2, null, context);
        }
        frameLayout = u85Var;
        return tm6.k(frameLayout, frameLayout, -1, -2);
    }
}
