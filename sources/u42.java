// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u42 extends kc9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public u42(h03 h03Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = h03Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((d03) it2.next());
            }
        }
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        switch (this.c) {
            case 0:
                if (od9Var.f != 1) {
                }
                break;
        }
        return true;
    }

    public final v42 E(int i) {
        int k;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (v42) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (k = wt2.k(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (v42) arrayList.get(k);
    }

    @Override // rc9
    public final int b() {
        switch (this.c) {
            case 0:
                ArrayList arrayList = (ArrayList) this.h;
                int size = this.e.size();
                if (this.f.isEmpty() && !arrayList.isEmpty()) {
                    size += arrayList.size() + 2;
                }
                return size + 1;
            default:
                ArrayList arrayList2 = this.e;
                if (arrayList2 == null) {
                    return 0;
                }
                return arrayList2.size();
        }
    }

    @Override // rc9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == b() - 1) {
                    return 3;
                }
                int size = this.e.size();
                if (i == size) {
                    return 2;
                }
                return i != size + 1 ? 1 : 0;
            default:
                return 0;
        }
    }

    @Override // rc9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((c52) this.n).l0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                c52 c52Var = (c52) obj;
                int i2 = od9Var.f;
                View view = od9Var.a;
                if (i2 == 0) {
                    fj5 fj5Var = (fj5) view;
                    if (!c52Var.q0) {
                        fj5Var.setText(of6.M0(2131746082, null));
                        break;
                    } else {
                        fj5Var.setText(of6.M0(2131746081, null));
                        break;
                    }
                } else if (i2 == 1) {
                    v42 E = E(i);
                    nka nkaVar = (nka) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        nkaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        nkaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        nkaVar.b(false, !c52Var.j0);
                        break;
                    } else {
                        nkaVar.b(c52Var.g0.containsKey(file.toString()), !c52Var.j0);
                        break;
                    }
                }
                break;
            default:
                d03 d03Var = (d03) this.e.get(i);
                nsb nsbVar = (nsb) od9Var.a;
                CharSequence m = sx3.m(h03.a0(d03Var), nsbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((h03) obj).h) {
                    str = "+" + d03Var.c;
                }
                nsbVar.c(m, str, false, false);
                break;
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View fj5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                rtb rtbVar = ((c52) this.n).c;
                if (i == 0) {
                    fj5Var = new fj5(context, rtbVar);
                } else if (i == 1) {
                    fj5Var = new nka(1, rtbVar, context);
                } else if (i != 2) {
                    fj5Var = new View(context);
                    fj5Var.setTag(-33024);
                } else {
                    fj5Var = new eia(context, (cn9) null);
                }
                return new vb9(fj5Var);
            default:
                return new vb9(h03.Z(context));
        }
    }

    public u42(c52 c52Var, Context context) {
        this.c = (byte) 0;
        this.n = c52Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
