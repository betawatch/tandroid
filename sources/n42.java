// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n42 extends t99 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public n42(qz2 qz2Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = qz2Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((mz2) it2.next());
            }
        }
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        switch (this.c) {
            case 0:
                if (xa9Var.f != 1) {
                }
                break;
        }
        return true;
    }

    public final o42 E(int i) {
        int k;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (o42) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (k = ht2.k(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (o42) arrayList.get(k);
    }

    @Override // aa9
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

    @Override // aa9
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

    @Override // aa9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((v42) this.n).Y();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                v42 v42Var = (v42) obj;
                int i2 = xa9Var.f;
                View view = xa9Var.a;
                if (i2 == 0) {
                    fh5 fh5Var = (fh5) view;
                    if (!v42Var.d0) {
                        fh5Var.setText(nd6.M0(2131746063, null));
                        break;
                    } else {
                        fh5Var.setText(nd6.M0(2131746062, null));
                        break;
                    }
                } else if (i2 == 1) {
                    o42 E = E(i);
                    tha thaVar = (tha) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        thaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        thaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        thaVar.b(false, !v42Var.V);
                        break;
                    } else {
                        thaVar.b(v42Var.S.containsKey(file.toString()), !v42Var.V);
                        break;
                    }
                }
                break;
            default:
                mz2 mz2Var = (mz2) this.e.get(i);
                rpb rpbVar = (rpb) xa9Var.a;
                CharSequence m = uw3.m(qz2.a0(mz2Var), rpbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((qz2) obj).h) {
                    str = "+" + mz2Var.c;
                }
                rpbVar.c(m, str, false, false);
                break;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View fh5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                wqb wqbVar = ((v42) this.n).a;
                if (i == 0) {
                    fh5Var = new fh5(context, wqbVar);
                } else if (i == 1) {
                    fh5Var = new tha(1, wqbVar, context);
                } else if (i != 2) {
                    fh5Var = new View(context);
                    fh5Var.setTag(-33024);
                } else {
                    fh5Var = new kfa(context, (mk9) null);
                }
                return new e99(fh5Var);
            default:
                return new e99(qz2.Z(context));
        }
    }

    public n42(v42 v42Var, Context context) {
        this.c = (byte) 0;
        this.n = v42Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
