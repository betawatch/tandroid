// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b62 extends an9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public b62(g23 g23Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = g23Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((c23) it2.next());
            }
        }
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        switch (this.c) {
            case 0:
                if (co9Var.f != 1) {
                }
                break;
        }
        return true;
    }

    public final c62 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (c62) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (l = xv2.l(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (c62) arrayList.get(l);
    }

    @Override // gn9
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

    @Override // gn9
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

    @Override // gn9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((j62) this.n).l0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                j62 j62Var = (j62) obj;
                int i2 = co9Var.f;
                View view = co9Var.a;
                if (i2 == 0) {
                    qq5 qq5Var = (qq5) view;
                    if (!j62Var.t0) {
                        qq5Var.setText(on6.M0(2131745974, null));
                        break;
                    } else {
                        qq5Var.setText(on6.M0(2131745973, null));
                        break;
                    }
                } else if (i2 == 1) {
                    c62 E = E(i);
                    jwa jwaVar = (jwa) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        jwaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        jwaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        jwaVar.b(false, !j62Var.m0);
                        break;
                    } else {
                        jwaVar.b(j62Var.j0.containsKey(file.toString()), !j62Var.m0);
                        break;
                    }
                }
                break;
            default:
                c23 c23Var = (c23) this.e.get(i);
                z4c z4cVar = (z4c) co9Var.a;
                CharSequence m = m14.m(g23.h0(c23Var), z4cVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((g23) obj).h) {
                    str = "+" + c23Var.c;
                }
                z4cVar.c(m, str, false, false);
                break;
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View qq5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                f6c f6cVar = ((j62) this.n).c;
                if (i == 0) {
                    qq5Var = new qq5(context, f6cVar);
                } else if (i == 1) {
                    qq5Var = new jwa(1, f6cVar, context);
                } else if (i != 2) {
                    qq5Var = new View(context);
                    qq5Var.setTag(-33024);
                } else {
                    qq5Var = new aua(context, (le9) null);
                }
                return new lm9(qq5Var);
            default:
                return new lm9(g23.g0(context));
        }
    }

    public b62(j62 j62Var, Context context) {
        this.c = (byte) 0;
        this.n = j62Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
