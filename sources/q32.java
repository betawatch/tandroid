// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q32 extends qb9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public q32(sy2 sy2Var, Context context, HashMap hashMap) {
        this.c = (byte) 2;
        this.n = sy2Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((oy2) it2.next());
            }
        }
    }

    @Override // vb9
    public final void A(rc9 rc9Var) {
        switch (this.c) {
            case 1:
                View view = rc9Var.a;
                if (view instanceof nn6) {
                    ((nn6) view).a();
                    break;
                }
                break;
        }
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                if (rc9Var.f == 1) {
                    break;
                }
                break;
            case 1:
                if (rc9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final r32 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (r32) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (l = os2.l(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (r32) arrayList.get(l);
    }

    public final void F(ArrayList arrayList, ArrayList arrayList2) {
        wa2 wa2Var = (wa2) this.n;
        if (wa2Var.R) {
            this.e = arrayList;
            this.f = arrayList2;
            if (wa2Var.b.getAdapter() == wa2Var.e) {
                wa2Var.d.c();
            }
            super.f();
        }
    }

    public final void G(String str) {
        if (((va2) this.h) != null) {
            Utilities.g.a((va2) this.h);
            this.h = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.e.clear();
            this.f.clear();
            super.f();
        } else {
            tq3 tq3Var = Utilities.g;
            va2 va2Var = new va2(this, str, (byte) 0);
            this.h = va2Var;
            tq3Var.c(va2Var, 300L);
        }
    }

    @Override // vb9
    public final int b() {
        switch (this.c) {
            case 0:
                ArrayList arrayList = (ArrayList) this.h;
                int size = this.e.size();
                if (this.f.isEmpty() && !arrayList.isEmpty()) {
                    size += arrayList.size() + 2;
                }
                return size + 1;
            case 1:
                return this.e.size();
            default:
                ArrayList arrayList2 = this.e;
                if (arrayList2 == null) {
                    return 0;
                }
                return arrayList2.size();
        }
    }

    @Override // vb9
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
            case 1:
            default:
                return 0;
        }
    }

    @Override // vb9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((y32) this.n).l0();
                break;
            default:
                super.f();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0075, code lost:
    
        if (r4.startsWith("@" + r1) == false) goto L15;
     */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        CharSequence charSequence;
        byte b = this.c;
        Object obj = this.n;
        CharSequence charSequence2 = null;
        switch (b) {
            case 0:
                y32 y32Var = (y32) obj;
                int i2 = rc9Var.f;
                View view = rc9Var.a;
                if (i2 == 0) {
                    xi5 xi5Var = (xi5) view;
                    if (!y32Var.t0) {
                        xi5Var.setText(rf6.M0(2131745899, null));
                        break;
                    } else {
                        xi5Var.setText(rf6.M0(2131745898, null));
                        break;
                    }
                } else if (i2 == 1) {
                    r32 E = E(i);
                    qia qiaVar = (qia) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        qiaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        qiaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        qiaVar.b(false, !y32Var.m0);
                        break;
                    } else {
                        qiaVar.b(y32Var.j0.containsKey(file.toString()), !y32Var.m0);
                        break;
                    }
                }
                break;
            case 1:
                iqb iqbVar = (iqb) this.e.get(i);
                String K = gd2.K(false, iqbVar);
                CharSequence charSequence3 = (CharSequence) this.f.get(i);
                if (charSequence3 != null && !TextUtils.isEmpty(K)) {
                    String charSequence4 = charSequence3.toString();
                    charSequence = charSequence3;
                    break;
                }
                charSequence2 = charSequence3;
                charSequence = null;
                nn6 nn6Var = (nn6) rc9Var.a;
                nn6Var.setTag(Integer.valueOf(i));
                nn6Var.c(iqbVar, charSequence2, charSequence, false);
                break;
            default:
                oy2 oy2Var = (oy2) this.e.get(i);
                pte pteVar = (pte) rc9Var.a;
                CharSequence m = wx3.m(sy2.f0(oy2Var), pteVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((sy2) obj).h) {
                    charSequence2 = "+" + oy2Var.c;
                }
                pteVar.c(m, charSequence2, false, false);
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View xi5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                wue wueVar = ((y32) this.n).c;
                if (i == 0) {
                    xi5Var = new xi5(context, wueVar);
                } else if (i == 1) {
                    xi5Var = new qia(1, wueVar, context);
                } else if (i != 2) {
                    xi5Var = new View(context);
                    xi5Var.setTag(-33024);
                } else {
                    xi5Var = new iga(context, (dd8) null);
                }
                return new bb9(xi5Var);
            case 1:
                nn6 nn6Var = new nn6(6, 2, null, this.d, false);
                bwe.h(ave.X5, null, nn6Var);
                return new bb9(nn6Var);
            default:
                return new bb9(sy2.e0(context));
        }
    }

    public q32(wa2 wa2Var, Context context) {
        this.c = (byte) 1;
        this.n = wa2Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.d = context;
    }

    public q32(y32 y32Var, Context context) {
        this.c = (byte) 0;
        this.n = y32Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
