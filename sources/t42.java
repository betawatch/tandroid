// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class t42 extends ai9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public t42(y03 y03Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = y03Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((u03) it2.next());
            }
        }
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                if (cj9Var.f != 1) {
                }
                break;
        }
        return true;
    }

    public final u42 E(int i) {
        int i2;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (u42) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (i2 = xu2.i(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (u42) arrayList.get(i2);
    }

    @Override // gi9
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

    @Override // gi9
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

    @Override // gi9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((b52) this.n).l0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                b52 b52Var = (b52) obj;
                int i2 = cj9Var.f;
                View view = cj9Var.a;
                if (i2 == 0) {
                    jm5 jm5Var = (jm5) view;
                    if (!b52Var.q0) {
                        jm5Var.setText(wi6.M0(2131745960, null));
                        break;
                    } else {
                        jm5Var.setText(wi6.M0(2131745959, null));
                        break;
                    }
                } else if (i2 == 1) {
                    u42 E = E(i);
                    jqa jqaVar = (jqa) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        jqaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        jqaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        jqaVar.b(false, !b52Var.j0);
                        break;
                    } else {
                        jqaVar.b(b52Var.g0.containsKey(file.toString()), !b52Var.j0);
                        break;
                    }
                }
                break;
            default:
                u03 u03Var = (u03) this.e.get(i);
                fzb fzbVar = (fzb) cj9Var.a;
                CharSequence m = sy3.m(y03.a0(u03Var), fzbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((y03) obj).h) {
                    str = "+" + u03Var.c;
                }
                fzbVar.c(m, str, false, false);
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View jm5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                k0c k0cVar = ((b52) this.n).c;
                if (i == 0) {
                    jm5Var = new jm5(context, k0cVar);
                } else if (i == 1) {
                    jm5Var = new jqa(1, k0cVar, context);
                } else if (i != 2) {
                    jm5Var = new View(context);
                    jm5Var.setTag(-33024);
                } else {
                    jm5Var = new aoa(context, (nu9) null);
                }
                return new lh9(jm5Var);
            default:
                return new lh9(y03.Z(context));
        }
    }

    public t42(b52 b52Var, Context context) {
        this.c = (byte) 0;
        this.n = b52Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
