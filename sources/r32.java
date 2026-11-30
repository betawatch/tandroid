// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r32 extends qa9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public final ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public r32(vy2 vy2Var, Context context, HashMap hashMap) {
        this.c = (byte) 1;
        this.n = vy2Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((ry2) it2.next());
            }
        }
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        switch (this.c) {
            case 0:
                if (ub9Var.f != 1) {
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
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (k = ls2.k(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (s32) arrayList.get(k);
    }

    @Override // xa9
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

    @Override // xa9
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

    @Override // xa9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((z32) this.n).Y();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        byte b = this.c;
        Object obj = this.n;
        String str = null;
        switch (b) {
            case 0:
                z32 z32Var = (z32) obj;
                int i2 = ub9Var.f;
                View view = ub9Var.a;
                if (i2 == 0) {
                    oh5 oh5Var = (oh5) view;
                    if (!z32Var.d0) {
                        oh5Var.setText(xd6.M0(2131746087, null));
                        break;
                    } else {
                        oh5Var.setText(xd6.M0(2131746086, null));
                        break;
                    }
                } else if (i2 == 1) {
                    s32 E = E(i);
                    sia siaVar = (sia) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        siaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        siaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        siaVar.b(false, !z32Var.V);
                        break;
                    } else {
                        siaVar.b(z32Var.S.containsKey(file.toString()), !z32Var.V);
                        break;
                    }
                }
                break;
            default:
                ry2 ry2Var = (ry2) this.e.get(i);
                oqb oqbVar = (oqb) ub9Var.a;
                CharSequence m = bw3.m(vy2.Z(ry2Var), oqbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((vy2) obj).h) {
                    str = "+" + ry2Var.c;
                }
                oqbVar.c(m, str, false, false);
                break;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View oh5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                trb trbVar = ((z32) this.n).a;
                if (i == 0) {
                    oh5Var = new oh5(context, trbVar);
                } else if (i == 1) {
                    oh5Var = new sia(1, trbVar, context);
                } else if (i != 2) {
                    oh5Var = new View(context);
                    oh5Var.setTag(-33024);
                } else {
                    oh5Var = new kga(context, (jl9) null);
                }
                return new ba9(oh5Var);
            default:
                return new ba9(vy2.Y(context));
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
