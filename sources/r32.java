// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r32 extends k99 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public r32(ty2 ty2Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = ty2Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((py2) it2.next());
            }
        }
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        switch (this.c) {
            case 0:
                if (na9Var.f != 1) {
                }
                break;
        }
        return true;
    }

    public final s32 E(int i) {
        int k;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (s32) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (k = ks2.k(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (s32) arrayList.get(k);
    }

    @Override // r99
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

    @Override // r99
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

    @Override // r99
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((z32) this.n).X();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                z32 z32Var = (z32) obj;
                int i2 = na9Var.f;
                View view = na9Var.a;
                if (i2 == 0) {
                    kg5 kg5Var = (kg5) view;
                    if (!z32Var.d0) {
                        kg5Var.setText(sc6.M0(2131746087, null));
                        break;
                    } else {
                        kg5Var.setText(sc6.M0(2131746086, null));
                        break;
                    }
                } else if (i2 == 1) {
                    s32 E = E(i);
                    mha mhaVar = (mha) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        mhaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        mhaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        mhaVar.b(false, !z32Var.V);
                        break;
                    } else {
                        mhaVar.b(z32Var.S.containsKey(file.toString()), !z32Var.V);
                        break;
                    }
                }
                break;
            default:
                py2 py2Var = (py2) this.e.get(i);
                gpb gpbVar = (gpb) na9Var.a;
                CharSequence m = yv3.m(ty2.Y(py2Var), gpbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((ty2) obj).h) {
                    str = "+" + py2Var.c;
                }
                gpbVar.c(m, str, false, false);
                break;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View kg5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                kqb kqbVar = ((z32) this.n).a;
                if (i == 0) {
                    kg5Var = new kg5(context, kqbVar);
                } else if (i == 1) {
                    kg5Var = new mha(1, kqbVar, context);
                } else if (i != 2) {
                    kg5Var = new View(context);
                    kg5Var.setTag(-33024);
                } else {
                    kg5Var = new efa(context, (ck9) null);
                }
                return new v89(kg5Var);
            default:
                return new v89(ty2.X(context));
        }
    }

    public r32(z32 z32Var, Context context) {
        this.c = (byte) 0;
        this.n = z32Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
