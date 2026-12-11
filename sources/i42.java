// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class i42 extends te9 {
    public final int r = djc.t0;
    public final Context s;
    public final /* synthetic */ o42 w;

    public i42(o42 o42Var, Context context) {
        this.w = o42Var;
        this.s = context;
    }

    @Override // te9
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = px2.r(i3).c0;
        ArrayList arrayList = px2.r(i3).d0;
        if (i2 < arrayList.size()) {
            return ((ArrayList) hashMap.get(arrayList.get(i2))).size();
        }
        return 0;
    }

    @Override // te9
    public final Object O(int i, int i2) {
        if (i == 0) {
            return null;
        }
        int i3 = i - 1;
        int i4 = this.r;
        HashMap hashMap = px2.r(i4).c0;
        ArrayList arrayList = px2.r(i4).d0;
        if (i3 < arrayList.size()) {
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i3));
            if (i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
        }
        return null;
    }

    @Override // te9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        return i == R() - 1 ? 2 : 0;
    }

    @Override // te9
    public final int R() {
        return px2.r(this.r).d0.size() + 2;
    }

    @Override // te9
    public final boolean V(int i, int i2, zf9 zf9Var) {
        if (i == 0 || i == R() - 1) {
            return false;
        }
        int i3 = this.r;
        return i2 < ((ArrayList) px2.r(i3).c0.get(px2.r(i3).d0.get(i + (-1)))).size();
    }

    @Override // te9
    public final void W(int i, int i2, zf9 zf9Var) {
        TLRPC.User user;
        if (zf9Var.f == 0) {
            n42 n42Var = (n42) zf9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof mx2) {
                mx2 mx2Var = (mx2) O;
                user = mx2Var.m;
                if (user == null) {
                    n42Var.setCurrentId(mx2Var.a);
                    n42Var.a(null, px2.m(0, mx2Var.i, mx2Var.j), new g42(mx2Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                n42Var.a(user, null, new h42(user, (byte) 0), z);
            }
            boolean containsKey = this.w.N.containsKey(e42.a(O));
            mi2 mi2Var = n42Var.d;
            if (mi2Var.getVisibility() != 0) {
                mi2Var.setVisibility(0);
            }
            mi2Var.a(containsKey, false);
        }
    }

    @Override // te9, df9
    public final void f() {
        X(false);
        this.w.f0();
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View n42Var;
        Context context = this.s;
        if (i == 0) {
            n42Var = new n42(context, this.w.c);
        } else if (i != 1) {
            n42Var = new View(context);
            n42Var.setTag(-33024);
        } else {
            n42Var = new View(context);
            n42Var.setLayoutParams(new lf9(-1, am.M(56.0f)));
            n42Var.setTag(-33024);
        }
        return new ie9(n42Var);
    }
}
