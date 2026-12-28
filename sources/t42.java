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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t42 extends jf9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public ArrayList e;
    public ArrayList f;
    public Object h;
    public final /* synthetic */ Object n;

    public t42(f03 f03Var, Context context, HashMap hashMap) {
        this.c = (byte) 2;
        this.n = f03Var;
        this.f = new ArrayList();
        this.d = context;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                this.f.add((b03) it2.next());
            }
        }
    }

    @Override // of9
    public final void A(kg9 kg9Var) {
        switch (this.c) {
            case 1:
                View view = kg9Var.a;
                if (view instanceof kq6) {
                    ((kq6) view).a();
                    break;
                }
                break;
        }
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                if (kg9Var.f == 1) {
                    break;
                }
                break;
            case 1:
                if (kg9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final u42 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (u42) arrayList2.get(i);
        }
        if (!this.f.isEmpty() || arrayList.isEmpty() || i == size || i == size + 1 || (l = du2.l(2, i, arrayList2)) >= arrayList.size()) {
            return null;
        }
        return (u42) arrayList.get(l);
    }

    public final void F(ArrayList arrayList, ArrayList arrayList2) {
        dc2 dc2Var = (dc2) this.n;
        if (dc2Var.R) {
            this.e = arrayList;
            this.f = arrayList2;
            if (dc2Var.b.getAdapter() == dc2Var.e) {
                dc2Var.d.c();
            }
            super.f();
        }
    }

    public final void G(String str) {
        if (((cc2) this.h) != null) {
            Utilities.g.a((cc2) this.h);
            this.h = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.e.clear();
            this.f.clear();
            super.f();
        } else {
            is3 is3Var = Utilities.g;
            cc2 cc2Var = new cc2(this, str, (byte) 0);
            this.h = cc2Var;
            is3Var.c(cc2Var, 300L);
        }
    }

    @Override // of9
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

    @Override // of9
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

    @Override // of9
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((b52) this.n).m0();
                break;
            default:
                super.f();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0075, code lost:
    
        if (r4.startsWith("@" + r1) == false) goto L15;
     */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        CharSequence charSequence;
        byte b = this.c;
        Object obj = this.n;
        CharSequence charSequence2 = null;
        switch (b) {
            case 0:
                b52 b52Var = (b52) obj;
                int i2 = kg9Var.f;
                View view = kg9Var.a;
                if (i2 == 0) {
                    zl5 zl5Var = (zl5) view;
                    if (!b52Var.t0) {
                        zl5Var.setText(ki6.M0(2131745932, null));
                        break;
                    } else {
                        zl5Var.setText(ki6.M0(2131745931, null));
                        break;
                    }
                } else if (i2 == 1) {
                    u42 E = E(i);
                    hna hnaVar = (hna) view;
                    int i3 = E.a;
                    if (i3 != 0) {
                        hnaVar.d(E.b, E.c, null, null, i3, i != this.e.size() - 1);
                    } else {
                        hnaVar.d(E.b, E.c, E.d.toUpperCase().substring(0, Math.min(E.d.length(), 4)), E.e, 0, false);
                    }
                    File file = E.f;
                    if (file == null) {
                        hnaVar.b(false, !b52Var.m0);
                        break;
                    } else {
                        hnaVar.b(b52Var.j0.containsKey(file.toString()), !b52Var.m0);
                        break;
                    }
                }
                break;
            case 1:
                tub tubVar = (tub) this.e.get(i);
                String K = pe2.K(tubVar, false);
                CharSequence charSequence3 = (CharSequence) this.f.get(i);
                if (charSequence3 != null && !TextUtils.isEmpty(K)) {
                    String charSequence4 = charSequence3.toString();
                    charSequence = charSequence3;
                    break;
                }
                charSequence2 = charSequence3;
                charSequence = null;
                kq6 kq6Var = (kq6) kg9Var.a;
                kq6Var.setTag(Integer.valueOf(i));
                kq6Var.c(tubVar, charSequence2, charSequence, false);
                break;
            default:
                b03 b03Var = (b03) this.e.get(i);
                rhe rheVar = (rhe) kg9Var.a;
                CharSequence m = nz3.m(f03.i0(b03Var), rheVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
                if (((f03) obj).h) {
                    charSequence2 = "+" + b03Var.c;
                }
                rheVar.c(m, charSequence2, false, false);
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View zl5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                wie wieVar = ((b52) this.n).c;
                if (i == 0) {
                    zl5Var = new zl5(context, wieVar);
                } else if (i == 1) {
                    zl5Var = new hna(1, wieVar, context);
                } else if (i != 2) {
                    zl5Var = new View(context);
                    zl5Var.setTag(-33024);
                } else {
                    zl5Var = new yka(context, (g59) null);
                }
                return new ue9(zl5Var);
            case 1:
                kq6 kq6Var = new kq6(6, 2, null, this.d, false);
                cke.h(aje.X5, null, kq6Var);
                return new ue9(kq6Var);
            default:
                return new ue9(f03.h0(context));
        }
    }

    public t42(dc2 dc2Var, Context context) {
        this.c = (byte) 1;
        this.n = dc2Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.d = context;
    }

    public t42(b52 b52Var, Context context) {
        this.c = (byte) 0;
        this.n = b52Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
