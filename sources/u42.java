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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class u42 extends bh9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public u42(h03 h03Var, Context context, HashMap hashMap) {
        this.c = (byte) 2;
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

    @Override // gh9
    public final void A(ci9 ci9Var) {
        switch (this.c) {
            case 1:
                View view = ci9Var.a;
                if (view instanceof fr6) {
                    ((fr6) view).a();
                    break;
                }
                break;
        }
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                if (ci9Var.f == 1) {
                    break;
                }
                break;
            case 1:
                if (ci9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final v42 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (v42) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (l = eu2.l(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (v42) arrayList.get(l);
    }

    public final void F(ArrayList arrayList, ArrayList arrayList2) {
        ec2 ec2Var = (ec2) this.n;
        if (ec2Var.R) {
            this.e = arrayList;
            this.f = arrayList2;
            if (ec2Var.b.getAdapter() == ec2Var.e) {
                ec2Var.d.c();
            }
            super.f();
        }
    }

    public final void G(String str) {
        if (((dc2) this.h) != null) {
            Utilities.g.a((dc2) this.h);
            this.h = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.e.clear();
            this.f.clear();
            super.f();
        } else {
            js3 js3Var = Utilities.g;
            dc2 dc2Var = new dc2(this, str, (byte) 0);
            this.h = dc2Var;
            js3Var.c(dc2Var, 300L);
        }
    }

    @Override // gh9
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

    @Override // gh9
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

    @Override // gh9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((c52) this.n).m0();
                break;
            default:
                super.f();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0075, code lost:
    
        if (r4.startsWith("@" + r1) == false) goto L15;
     */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        CharSequence charSequence;
        byte b = this.c;
        Object obj = this.n;
        CharSequence charSequence2 = null;
        switch (b) {
            case 0:
                c52 c52Var = (c52) obj;
                int i2 = ci9Var.f;
                View view = ci9Var.a;
                if (i2 == 0) {
                    bm5 bm5Var = (bm5) view;
                    if (!c52Var.t0) {
                        bm5Var.setText(fj6.M0(2131745899, null));
                        break;
                    } else {
                        bm5Var.setText(fj6.M0(2131745898, null));
                        break;
                    }
                } else if (i2 == 1) {
                    v42 E = E(i);
                    cpa cpaVar = (cpa) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        cpaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        cpaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        cpaVar.b(false, !c52Var.m0);
                        break;
                    } else {
                        cpaVar.b(c52Var.j0.containsKey(file.toString()), !c52Var.m0);
                        break;
                    }
                }
                break;
            case 1:
                bxb bxbVar = (bxb) this.e.get(i);
                String K = qe2.K(bxbVar, false);
                CharSequence charSequence3 = (CharSequence) this.f.get(i);
                if (charSequence3 != null && !TextUtils.isEmpty(K)) {
                    String charSequence4 = charSequence3.toString();
                    charSequence = charSequence3;
                    break;
                }
                charSequence2 = charSequence3;
                charSequence = null;
                fr6 fr6Var = (fr6) ci9Var.a;
                fr6Var.setTag(Integer.valueOf(i));
                fr6Var.c(bxbVar, charSequence2, charSequence, false);
                break;
            default:
                d03 d03Var = (d03) this.e.get(i);
                nke nkeVar = (nke) ci9Var.a;
                CharSequence m = oz3.m(h03.i0(d03Var), nkeVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((h03) obj).h) {
                    charSequence2 = "+" + d03Var.c;
                }
                nkeVar.c(m, charSequence2, false, false);
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View bm5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                ule uleVar = ((c52) this.n).c;
                if (i == 0) {
                    bm5Var = new bm5(context, uleVar);
                } else if (i == 1) {
                    bm5Var = new cpa(1, uleVar, context);
                } else if (i != 2) {
                    bm5Var = new View(context);
                    bm5Var.setTag(-33024);
                } else {
                    bm5Var = new tma(context, (y69) null);
                }
                return new mg9(bm5Var);
            case 1:
                fr6 fr6Var = new fr6(6, 2, null, this.d, false);
                ane.h(yle.X5, null, fr6Var);
                return new mg9(fr6Var);
            default:
                return new mg9(h03.h0(context));
        }
    }

    public u42(ec2 ec2Var, Context context) {
        this.c = (byte) 1;
        this.n = ec2Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.d = context;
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
