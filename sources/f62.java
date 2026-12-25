// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f62 extends pn9 {
    public final int r = yuc.w0;
    public final Context s;
    public final /* synthetic */ l62 w;

    public f62(l62 l62Var, Context context) {
        this.w = l62Var;
        this.s = context;
    }

    @Override // pn9
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = h03.r(i3).f0;
        ArrayList arrayList = h03.r(i3).g0;
        if (i2 < arrayList.size()) {
            return ((ArrayList) hashMap.get(arrayList.get(i2))).size();
        }
        return 0;
    }

    @Override // pn9
    public final Object O(int i, int i2) {
        if (i == 0) {
            return null;
        }
        int i3 = i - 1;
        int i4 = this.r;
        HashMap hashMap = h03.r(i4).f0;
        ArrayList arrayList = h03.r(i4).g0;
        if (i3 < arrayList.size()) {
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i3));
            if (i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
        }
        return null;
    }

    @Override // pn9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        return i == R() - 1 ? 2 : 0;
    }

    @Override // pn9
    public final int R() {
        return h03.r(this.r).g0.size() + 2;
    }

    @Override // pn9
    public final boolean V(int i, int i2, vo9 vo9Var) {
        if (i == 0 || i == R() - 1) {
            return false;
        }
        int i3 = this.r;
        return i2 < ((ArrayList) h03.r(i3).f0.get(h03.r(i3).g0.get(i + (-1)))).size();
    }

    @Override // pn9
    public final void W(int i, int i2, vo9 vo9Var) {
        TLRPC.User user;
        if (vo9Var.f == 0) {
            k62 k62Var = (k62) vo9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof e03) {
                e03 e03Var = (e03) O;
                user = e03Var.m;
                if (user == null) {
                    k62Var.setCurrentId(e03Var.a);
                    k62Var.a(null, h03.m(0, e03Var.i, e03Var.j), new d62(e03Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                k62Var.a(user, null, new e62(user, (byte) 0), z);
            }
            boolean containsKey = this.w.Q.containsKey(b62.a(O));
            dl2 dl2Var = k62Var.d;
            if (dl2Var.getVisibility() != 0) {
                dl2Var.setVisibility(0);
            }
            dl2Var.a(containsKey, false);
        }
    }

    @Override // pn9, zn9
    public final void f() {
        X(false);
        this.w.f0();
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View k62Var;
        Context context = this.s;
        if (i == 0) {
            k62Var = new k62(context, this.w.c);
        } else if (i != 1) {
            k62Var = new View(context);
            k62Var.setTag(-33024);
        } else {
            k62Var = new View(context);
            k62Var.setLayoutParams(new ho9(-1, cn.M(56.0f)));
            k62Var.setTag(-33024);
        }
        return new en9(k62Var);
    }
}
