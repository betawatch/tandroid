// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d52 extends gf9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public d52(r03 r03Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = r03Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((n03) it2.next());
            }
        }
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        switch (this.c) {
            case 0:
                if (ig9Var.f != 1) {
                }
                break;
        }
        return true;
    }

    public final e52 E(int i) {
        int j;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (e52) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (j = lu2.j(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (e52) arrayList.get(j);
    }

    @Override // mf9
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

    @Override // mf9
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

    @Override // mf9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((l52) this.n).l0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                l52 l52Var = (l52) obj;
                int i2 = ig9Var.f;
                View view = ig9Var.a;
                if (i2 == 0) {
                    zk5 zk5Var = (zk5) view;
                    if (!l52Var.q0) {
                        zk5Var.setText(kh6.M0(2131746034, null));
                        break;
                    } else {
                        zk5Var.setText(kh6.M0(2131746033, null));
                        break;
                    }
                } else if (i2 == 1) {
                    e52 E = E(i);
                    dna dnaVar = (dna) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        dnaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        dnaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        dnaVar.b(false, !l52Var.j0);
                        break;
                    } else {
                        dnaVar.b(l52Var.g0.containsKey(file.toString()), !l52Var.j0);
                        break;
                    }
                }
                break;
            default:
                n03 n03Var = (n03) this.e.get(i);
                evb evbVar = (evb) ig9Var.a;
                CharSequence m = dy3.m(r03.a0(n03Var), evbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((r03) obj).h) {
                    str = "+" + n03Var.c;
                }
                evbVar.c(m, str, false, false);
                break;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View zk5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                iwb iwbVar = ((l52) this.n).c;
                if (i == 0) {
                    zk5Var = new zk5(context, iwbVar);
                } else if (i == 1) {
                    zk5Var = new dna(1, iwbVar, context);
                } else if (i != 2) {
                    zk5Var = new View(context);
                    zk5Var.setTag(-33024);
                } else {
                    zk5Var = new ska(context, (op9) null);
                }
                return new re9(zk5Var);
            default:
                return new re9(r03.Z(context));
        }
    }

    public d52(l52 l52Var, Context context) {
        this.c = (byte) 0;
        this.n = l52Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
