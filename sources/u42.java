// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u42 extends sd9 {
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

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        switch (this.c) {
            case 0:
                if (ue9Var.f != 1) {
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
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (k = zt2.k(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (v42) arrayList.get(k);
    }

    @Override // yd9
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

    @Override // yd9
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

    @Override // yd9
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

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                c52 c52Var = (c52) obj;
                int i2 = ue9Var.f;
                View view = ue9Var.a;
                if (i2 == 0) {
                    pj5 pj5Var = (pj5) view;
                    if (!c52Var.q0) {
                        pj5Var.setText(ag6.M0(2131746042, null));
                        break;
                    } else {
                        pj5Var.setText(ag6.M0(2131746041, null));
                        break;
                    }
                } else if (i2 == 1) {
                    v42 E = E(i);
                    vla vlaVar = (vla) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        vlaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        vlaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        vlaVar.b(false, !c52Var.j0);
                        break;
                    } else {
                        vlaVar.b(c52Var.g0.containsKey(file.toString()), !c52Var.j0);
                        break;
                    }
                }
                break;
            default:
                d03 d03Var = (d03) this.e.get(i);
                bub bubVar = (bub) ue9Var.a;
                CharSequence m = ux3.m(h03.a0(d03Var), bubVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((h03) obj).h) {
                    str = "+" + d03Var.c;
                }
                bubVar.c(m, str, false, false);
                break;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View pj5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                hvb hvbVar = ((c52) this.n).c;
                if (i == 0) {
                    pj5Var = new pj5(context, hvbVar);
                } else if (i == 1) {
                    pj5Var = new vla(1, hvbVar, context);
                } else if (i != 2) {
                    pj5Var = new View(context);
                    pj5Var.setTag(-33024);
                } else {
                    pj5Var = new mja(context, (io9) null);
                }
                return new dd9(pj5Var);
            default:
                return new dd9(h03.Z(context));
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
