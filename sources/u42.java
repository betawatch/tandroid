// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class u42 extends lc9 {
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

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        switch (this.c) {
            case 0:
                if (pd9Var.f != 1) {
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

    @Override // sc9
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

    @Override // sc9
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

    @Override // sc9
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

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                c52 c52Var = (c52) obj;
                int i2 = pd9Var.f;
                View view = pd9Var.a;
                if (i2 == 0) {
                    gj5 gj5Var = (gj5) view;
                    if (!c52Var.q0) {
                        gj5Var.setText(pf6.M0(2131746082, null));
                        break;
                    } else {
                        gj5Var.setText(pf6.M0(2131746081, null));
                        break;
                    }
                } else if (i2 == 1) {
                    v42 E = E(i);
                    oka okaVar = (oka) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        okaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        okaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        okaVar.b(false, !c52Var.j0);
                        break;
                    } else {
                        okaVar.b(c52Var.g0.containsKey(file.toString()), !c52Var.j0);
                        break;
                    }
                }
                break;
            default:
                d03 d03Var = (d03) this.e.get(i);
                osb osbVar = (osb) pd9Var.a;
                CharSequence m = sx3.m(h03.a0(d03Var), osbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((h03) obj).h) {
                    str = "+" + d03Var.c;
                }
                osbVar.c(m, str, false, false);
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View gj5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                stb stbVar = ((c52) this.n).c;
                if (i == 0) {
                    gj5Var = new gj5(context, stbVar);
                } else if (i == 1) {
                    gj5Var = new oka(1, stbVar, context);
                } else if (i != 2) {
                    gj5Var = new View(context);
                    gj5Var.setTag(-33024);
                } else {
                    gj5Var = new fia(context, (dn9) null);
                }
                return new wb9(gj5Var);
            default:
                return new wb9(h03.Z(context));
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
