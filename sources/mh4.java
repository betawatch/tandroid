// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mh4 extends v79 {
    public final Context r;
    public final se3 s = new se3(this, (byte) 6);
    public final /* synthetic */ oh4 w;

    public mh4(oh4 oh4Var, Context context) {
        this.w = oh4Var;
        this.r = context;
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
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // v79
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // v79
    public final int R() {
        oh4 oh4Var = this.w;
        ArrayList arrayList = oh4Var.n;
        int i = 0;
        if (oh4Var.f.isEmpty() || (arrayList.isEmpty() && oh4Var.Q)) {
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
        return true;
    }

    @Override // v79
    public final void W(int i, int i2, z89 z89Var) {
        oh4 oh4Var = this.w;
        ArrayList arrayList = oh4Var.n;
        int i3 = z89Var.f;
        View view = z89Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) oh4Var.r.get((String) arrayList.get(i));
            int i4 = z89Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((u85) view).setText(md6.e0(((n57) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                dea deaVar = (dea) view;
                n57 n57Var = (n57) arrayList2.get(i2);
                boolean z2 = deaVar.getMessage() != null && deaVar.getMessage().j1() == n57Var.j1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && oh4Var.Q)) {
                    z = true;
                }
                deaVar.H = z;
                deaVar.e();
                deaVar.f0 = n57Var;
                deaVar.requestLayout();
                deaVar.getViewTreeObserver().addOnPreDrawListener(new j32(this, deaVar, n57Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        u85 u85Var;
        Context context = this.r;
        if (i == 0) {
            u85Var = new u85(context, null);
        } else if (i != 1) {
            fl4 fl4Var = new fl4(context, null);
            fl4Var.setViewType(5);
            fl4Var.setIsSingleCell(true);
            u85Var = fl4Var;
        } else {
            dea deaVar = new dea(1, null, context);
            deaVar.setDelegate(this.s);
            u85Var = deaVar;
        }
        return tm6.k(u85Var, u85Var, -1, -2);
    }
}
