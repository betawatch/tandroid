// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class h42 extends tb9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public h42(oz2 oz2Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = oz2Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((kz2) it2.next());
            }
        }
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        switch (this.c) {
            case 0:
                if (zc9Var.f != 1) {
                }
                break;
        }
        return true;
    }

    public final i42 E(int i) {
        int k;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (i42) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (k = et2.k(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (i42) arrayList.get(k);
    }

    @Override // cc9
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

    @Override // cc9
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

    @Override // cc9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((p42) this.n).l0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                p42 p42Var = (p42) obj;
                int i2 = zc9Var.f;
                View view = zc9Var.a;
                if (i2 == 0) {
                    li5 li5Var = (li5) view;
                    if (!p42Var.q0) {
                        li5Var.setText(ue6.M0(2131746082, null));
                        break;
                    } else {
                        li5Var.setText(ue6.M0(2131746081, null));
                        break;
                    }
                } else if (i2 == 1) {
                    i42 E = E(i);
                    yja yjaVar = (yja) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        yjaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        yjaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        yjaVar.b(false, !p42Var.j0);
                        break;
                    } else {
                        yjaVar.b(p42Var.g0.containsKey(file.toString()), !p42Var.j0);
                        break;
                    }
                }
                break;
            default:
                kz2 kz2Var = (kz2) this.e.get(i);
                vrb vrbVar = (vrb) zc9Var.a;
                CharSequence m = yw3.m(oz2.a0(kz2Var), vrbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((oz2) obj).h) {
                    str = "+" + kz2Var.c;
                }
                vrbVar.c(m, str, false, false);
                break;
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View li5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                atb atbVar = ((p42) this.n).c;
                if (i == 0) {
                    li5Var = new li5(context, atbVar);
                } else if (i == 1) {
                    li5Var = new yja(1, atbVar, context);
                } else if (i != 2) {
                    li5Var = new View(context);
                    li5Var.setTag(-33024);
                } else {
                    li5Var = new pha(context, (nm9) null);
                }
                return new eb9(li5Var);
            default:
                return new eb9(oz2.Z(context));
        }
    }

    public h42(p42 p42Var, Context context) {
        this.c = (byte) 0;
        this.n = p42Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
