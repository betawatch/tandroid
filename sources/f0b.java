// default package

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f0b extends on9 {
    public int I;
    public final /* synthetic */ t0b K;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public kl9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int H = -1;
    public final xia J = new xia(this, (byte) 21);

    public f0b(t0b t0bVar, Context context) {
        this.K = t0bVar;
        this.c = context;
        this.d = t0bVar.k1.getCurrentAccount();
        C(true);
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    public final void E(kl9 kl9Var, String str) {
        String str2;
        if (TextUtils.equals(str, this.x)) {
            kl9 kl9Var2 = this.y;
            if (kl9Var2 == null) {
                if (kl9Var == null) {
                    return;
                }
            } else if (kl9Var2.equals(kl9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = kl9Var;
        int i = this.H;
        int i2 = this.d;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.H, true);
            this.H = -1;
        }
        this.n.clear();
        this.h.clear();
        this.f.clear();
        int i3 = 0;
        this.w = 0;
        this.s = false;
        this.r = true;
        ArrayList arrayList = this.e;
        arrayList.clear();
        if (this.y == null) {
            jaa J1 = wp7.w1(i2).J1();
            int i4 = J1.a;
            ArrayList arrayList2 = J1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String N3 = an.N3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    iaa iaaVar = (iaa) arrayList2.get(i5);
                    long j = iaaVar.a;
                    String str3 = null;
                    if (j == 2666000) {
                        str2 = oo6.M0(2131754205, null);
                    } else if (j == aee.h(i4).e()) {
                        str2 = oo6.M0(2131747937, null);
                        str3 = oo6.M0(2131745463, null);
                    } else if (iaaVar.a >= 0) {
                        str2 = nee.r(wp7.w1(i4).b2(Long.valueOf(iaaVar.a)));
                    } else {
                        TLRPC.Chat O0 = wp7.w1(i4).O0(Long.valueOf(-iaaVar.a));
                        str2 = O0 != null ? O0.title : "";
                    }
                    if (str2 != null) {
                        String N32 = an.N3(str2.toLowerCase());
                        if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                            arrayList3.add(iaaVar);
                        } else if (str3 != null) {
                            String N33 = an.N3(str3.toLowerCase());
                            if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                arrayList3.add(iaaVar);
                            }
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            pza[] pzaVarArr = this.K.b0;
            if (i3 >= pzaVarArr.length) {
                break;
            }
            pza pzaVar = pzaVarArr[i3];
            if (pzaVar.y == 11) {
                pzaVar.r.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        xia xiaVar = this.J;
        an.r(xiaVar);
        an.i3(xiaVar, this.y != null ? 60L : 600L);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        f9d f9dVar = new f9d();
        int i = this.d;
        f9dVar.peer = wp7.w1(i).n1(aee.h(i).e());
        f9dVar.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        f9dVar.q = this.x;
        kl9 kl9Var = this.y;
        if (kl9Var != null) {
            f9dVar.flags |= 8;
            f9dVar.saved_reaction.add(kl9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            f9dVar.offset_id = ((hh7) w50.g(1, arrayList)).i1();
        }
        f9dVar.limit = 10;
        this.s = false;
        int i2 = this.I + 1;
        this.I = i2;
        q79 q79Var = new q79(this, i2, f9dVar, (byte) 14);
        if (this.y == null) {
            q79Var.run();
            return;
        }
        ms7 b0 = ms7.b0(i);
        b0.a.b(new xr7(b0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new yd5(this, q79Var, (byte) 2)));
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        pza[] pzaVarArr = this.K.b0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            hh7 hh7Var = (hh7) arrayList3.get(i);
            if (hh7Var != null && !hashSet.contains(Integer.valueOf(hh7Var.i1()))) {
                hashSet.add(Integer.valueOf(hh7Var.i1()));
                arrayList2.add(hh7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            hh7 hh7Var2 = (hh7) arrayList.get(i2);
            if (hh7Var2 != null && !hashSet.contains(Integer.valueOf(hh7Var2.i1()))) {
                hashSet.add(Integer.valueOf(hh7Var2.i1()));
                arrayList2.add(hh7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < pzaVarArr.length; i3++) {
                if (pzaVarArr[i3].y == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    y7b y7bVar = pzaVarArr[i3].r.d;
                    if (this.y == null || !TextUtils.isEmpty(this.x)) {
                        a0 = oo6.a0(null, null, 2131747735, this.x);
                    } else {
                        String M0 = oo6.M0(2131747733, null);
                        kl9 kl9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = pzaVarArr[i3].r.d.getPaint().getFontMetricsInt();
                        if (TextUtils.isEmpty(kl9Var.f)) {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new ao(kl9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        } else {
                            charSequence = kl9Var.f;
                        }
                        a0 = an.L2(M0, charSequence, "%s");
                    }
                    y7bVar.setText(a0);
                    pzaVarArr[i3].r.f.setVisibility(8);
                    pzaVarArr[i3].r.e(false, true);
                }
            }
        }
        f();
    }

    @Override // un9
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override // un9
    public final long c(int i) {
        int hash;
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                hash = Objects.hash(1, Long.valueOf(((iaa) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((hh7) arrayList2.get(i)).W1()), Integer.valueOf(((hh7) arrayList2.get(i)).i1()));
                }
            }
            return hash;
        }
        return i;
    }

    @Override // un9
    public final int d(int i) {
        return 23;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        if (i >= 0) {
            View view = qo9Var.a;
            if (view instanceof ul3) {
                ul3 ul3Var = (ul3) view;
                ul3Var.w2 = i + 1 < b();
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    iaa iaaVar = (iaa) arrayList.get(i);
                    ul3Var.b0(iaaVar.a, iaaVar.d, iaaVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    hh7 hh7Var = (hh7) arrayList2.get(size);
                    ul3Var.b0(hh7Var.W1(), hh7Var, hh7Var.k.date, false, false);
                }
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        t0b t0bVar = this.K;
        rr3 rr3Var = new rr3(null, this.c, true, t0bVar.k1.getCurrentAccount(), t0bVar.u1);
        rr3Var.setDialogCellDelegate(t0bVar);
        rr3Var.u0 = true;
        hrd.h(fqd.X5, t0bVar.u1, rr3Var);
        return new zm9(rr3Var);
    }
}
