// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q62 extends on9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public q62(z23 z23Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = z23Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((v23) it2.next());
            }
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        switch (this.c) {
            case 0:
                if (qo9Var.f != 1) {
                }
                break;
        }
        return true;
    }

    public final r62 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (r62) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (l = rw2.l(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (r62) arrayList.get(l);
    }

    @Override // un9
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

    @Override // un9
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

    @Override // un9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((y62) this.n).m0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                y62 y62Var = (y62) obj;
                int i2 = qo9Var.f;
                View view = qo9Var.a;
                if (i2 == 0) {
                    mr5 mr5Var = (mr5) view;
                    if (!y62Var.t0) {
                        mr5Var.setText(oo6.M0(2131745932, null));
                        break;
                    } else {
                        mr5Var.setText(oo6.M0(2131745931, null));
                        break;
                    }
                } else if (i2 == 1) {
                    r62 E = E(i);
                    rwa rwaVar = (rwa) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        rwaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        rwaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        rwaVar.b(false, !y62Var.m0);
                        break;
                    } else {
                        rwaVar.b(y62Var.j0.containsKey(file.toString()), !y62Var.m0);
                        break;
                    }
                }
                break;
            default:
                v23 v23Var = (v23) this.e.get(i);
                wod wodVar = (wod) qo9Var.a;
                CharSequence m = o24.m(z23.i0(v23Var), wodVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((z23) obj).h) {
                    str = "+" + v23Var.c;
                }
                wodVar.c(m, str, false, false);
                break;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View mr5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                bqd bqdVar = ((y62) this.n).c;
                if (i == 0) {
                    mr5Var = new mr5(context, bqdVar);
                } else if (i == 1) {
                    mr5Var = new rwa(1, bqdVar, context);
                } else if (i != 2) {
                    mr5Var = new View(context);
                    mr5Var.setTag(-33024);
                } else {
                    mr5Var = new iua(context, (dd9) null);
                }
                return new zm9(mr5Var);
            default:
                return new zm9(z23.h0(context));
        }
    }

    public q62(y62 y62Var, Context context) {
        this.c = (byte) 0;
        this.n = y62Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
