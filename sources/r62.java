// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r62 extends no9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public r62(a33 a33Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = a33Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((w23) it2.next());
            }
        }
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        switch (this.c) {
            case 0:
                if (pp9Var.f != 1) {
                }
                break;
        }
        return true;
    }

    public final s62 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (s62) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (l = sw2.l(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (s62) arrayList.get(l);
    }

    @Override // to9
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

    @Override // to9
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

    @Override // to9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((z62) this.n).m0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                z62 z62Var = (z62) obj;
                int i2 = pp9Var.f;
                View view = pp9Var.a;
                if (i2 == 0) {
                    or5 or5Var = (or5) view;
                    if (!z62Var.t0) {
                        or5Var.setText(qo6.M0(2131745932, null));
                        break;
                    } else {
                        or5Var.setText(qo6.M0(2131745931, null));
                        break;
                    }
                } else if (i2 == 1) {
                    s62 E = E(i);
                    rxa rxaVar = (rxa) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        rxaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        rxaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        rxaVar.b(false, !z62Var.m0);
                        break;
                    } else {
                        rxaVar.b(z62Var.j0.containsKey(file.toString()), !z62Var.m0);
                        break;
                    }
                }
                break;
            default:
                w23 w23Var = (w23) this.e.get(i);
                fqd fqdVar = (fqd) pp9Var.a;
                CharSequence m = p24.m(a33.i0(w23Var), fqdVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((a33) obj).h) {
                    str = "+" + w23Var.c;
                }
                fqdVar.c(m, str, false, false);
                break;
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View or5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                krd krdVar = ((z62) this.n).c;
                if (i == 0) {
                    or5Var = new or5(context, krdVar);
                } else if (i == 1) {
                    or5Var = new rxa(1, krdVar, context);
                } else if (i != 2) {
                    or5Var = new View(context);
                    or5Var.setTag(-33024);
                } else {
                    or5Var = new iva(context, (de9) null);
                }
                return new yn9(or5Var);
            default:
                return new yn9(a33.h0(context));
        }
    }

    public r62(z62 z62Var, Context context) {
        this.c = (byte) 0;
        this.n = z62Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
