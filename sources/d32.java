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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d32 extends z79 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public d32(sx2 sx2Var, Context context, HashMap hashMap) {
        this.c = (byte) 2;
        this.n = sx2Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((ox2) it2.next());
            }
        }
    }

    @Override // d89
    public final void A(z89 z89Var) {
        switch (this.c) {
            case 1:
                View view = z89Var.a;
                if (view instanceof il6) {
                    ((il6) view).a();
                    break;
                }
                break;
        }
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        switch (this.c) {
            case 0:
                if (z89Var.f == 1) {
                    break;
                }
                break;
            case 1:
                if (z89Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final e32 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (e32) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (l = sr2.l(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (e32) arrayList.get(l);
    }

    public final void F(ArrayList arrayList, ArrayList arrayList2) {
        ba2 ba2Var = (ba2) this.n;
        if (ba2Var.R) {
            this.e = arrayList;
            this.f = arrayList2;
            if (ba2Var.b.getAdapter() == ba2Var.e) {
                ba2Var.d.c();
            }
            super.f();
        }
    }

    public final void G(String str) {
        if (((aa2) this.h) != null) {
            Utilities.g.a((aa2) this.h);
            this.h = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.e.clear();
            this.f.clear();
            super.f();
        } else {
            kp3 kp3Var = Utilities.g;
            aa2 aa2Var = new aa2(this, str, (byte) 0);
            this.h = aa2Var;
            kp3Var.c(aa2Var, 300L);
        }
    }

    @Override // d89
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

    @Override // d89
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

    @Override // d89
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((l32) this.n).m0();
                break;
            default:
                super.f();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0075, code lost:
    
        if (r4.startsWith("@" + r1) == false) goto L15;
     */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        CharSequence charSequence;
        byte b = this.c;
        Object obj = this.n;
        CharSequence charSequence2 = null;
        switch (b) {
            case 0:
                l32 l32Var = (l32) obj;
                int i2 = z89Var.f;
                View view = z89Var.a;
                if (i2 == 0) {
                    bh5 bh5Var = (bh5) view;
                    if (!l32Var.t0) {
                        bh5Var.setText(md6.M0(2131745899, null));
                        break;
                    } else {
                        bh5Var.setText(md6.M0(2131745898, null));
                        break;
                    }
                } else if (i2 == 1) {
                    e32 E = E(i);
                    aea aeaVar = (aea) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        aeaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        aeaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        aeaVar.b(false, !l32Var.m0);
                        break;
                    } else {
                        aeaVar.b(l32Var.j0.containsKey(file.toString()), !l32Var.m0);
                        break;
                    }
                }
                break;
            case 1:
                jlb jlbVar = (jlb) this.e.get(i);
                String K = lc2.K(false, jlbVar);
                CharSequence charSequence3 = (CharSequence) this.f.get(i);
                if (charSequence3 != null && !TextUtils.isEmpty(K)) {
                    String charSequence4 = charSequence3.toString();
                    charSequence = charSequence3;
                    break;
                }
                charSequence2 = charSequence3;
                charSequence = null;
                il6 il6Var = (il6) z89Var.a;
                il6Var.setTag(Integer.valueOf(i));
                il6Var.c(jlbVar, charSequence2, charSequence, false);
                break;
            default:
                ox2 ox2Var = (ox2) this.e.get(i);
                tte tteVar = (tte) z89Var.a;
                CharSequence m = lw3.m(sx2.g0(ox2Var), tteVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((sx2) obj).h) {
                    charSequence2 = "+" + ox2Var.c;
                }
                tteVar.c(m, charSequence2, false, false);
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View bh5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                ave aveVar = ((l32) this.n).c;
                if (i == 0) {
                    bh5Var = new bh5(context, aveVar);
                } else if (i == 1) {
                    bh5Var = new aea(1, aveVar, context);
                } else if (i != 2) {
                    bh5Var = new View(context);
                    bh5Var.setTag(-33024);
                } else {
                    bh5Var = new uba(context, (s98) null);
                }
                return new k79(bh5Var);
            case 1:
                il6 il6Var = new il6(6, 2, null, this.d, false);
                fwe.h(eve.X5, null, il6Var);
                return new k79(il6Var);
            default:
                return new k79(sx2.e0(context));
        }
    }

    public d32(ba2 ba2Var, Context context) {
        this.c = (byte) 1;
        this.n = ba2Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.d = context;
    }

    public d32(l32 l32Var, Context context) {
        this.c = (byte) 0;
        this.n = l32Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
