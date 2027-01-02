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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nga extends z79 {
    public int I;
    public final /* synthetic */ yga K;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public a69 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int H = -1;
    public final j1a J = new j1a(this, (byte) 22);

    public nga(yga ygaVar, Context context) {
        this.K = ygaVar;
        this.c = context;
        this.d = ygaVar.k1.getCurrentAccount();
        C(true);
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    public final void E(a69 a69Var, String str) {
        String str2;
        if (TextUtils.equals(str, this.x)) {
            a69 a69Var2 = this.y;
            if (a69Var2 == null) {
                if (a69Var == null) {
                    return;
                }
            } else if (a69Var2.equals(a69Var)) {
                return;
            }
        }
        this.x = str;
        this.y = a69Var;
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
            ht9 J1 = rd7.w1(i2).J1();
            int i4 = J1.a;
            ArrayList arrayList2 = J1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String N3 = pm.N3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    gt9 gt9Var = (gt9) arrayList2.get(i5);
                    long j = gt9Var.a;
                    String str3 = null;
                    if (j == 2666000) {
                        str2 = md6.M0(2131754205, null);
                    } else if (j == yhf.h(i4).e()) {
                        str2 = md6.M0(2131747904, null);
                        str3 = md6.M0(2131745430, null);
                    } else if (gt9Var.a >= 0) {
                        str2 = hif.r(rd7.w1(i4).b2(Long.valueOf(gt9Var.a)));
                    } else {
                        jlb O0 = rd7.w1(i4).O0(Long.valueOf(-gt9Var.a));
                        str2 = O0 != null ? O0.title : "";
                    }
                    if (str2 != null) {
                        String N32 = pm.N3(str2.toLowerCase());
                        if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                            arrayList3.add(gt9Var);
                        } else if (str3 != null) {
                            String N33 = pm.N3(str3.toLowerCase());
                            if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                arrayList3.add(gt9Var);
                            }
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            ega[] egaVarArr = this.K.b0;
            if (i3 >= egaVarArr.length) {
                break;
            }
            ega egaVar = egaVarArr[i3];
            if (egaVar.y == 11) {
                egaVar.r.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        j1a j1aVar = this.J;
        pm.r(j1aVar);
        pm.i3(j1aVar, this.y != null ? 60L : 600L);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        ree reeVar = new ree();
        int i = this.d;
        reeVar.peer = rd7.w1(i).n1(yhf.h(i).e());
        byte b = 2;
        reeVar.filter = new jhc((byte) 2);
        reeVar.q = this.x;
        a69 a69Var = this.y;
        if (a69Var != null) {
            reeVar.saved_reaction.add(a69Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            reeVar.offset_id = ((n57) b50.g(1, arrayList)).j1();
        }
        reeVar.limit = 10;
        this.s = false;
        int i2 = this.I + 1;
        this.I = i2;
        ft8 ft8Var = new ft8(this, i2, reeVar, (byte) 12);
        if (this.y == null) {
            ft8Var.run();
            return;
        }
        hg7 c0 = hg7.c0(i);
        zpc g = this.y.g();
        c0.a.b(new uf7(c0, this.x, 0L, g, 100, this.n.size(), false, new f55(this, ft8Var, b)));
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        ega[] egaVarArr = this.K.b0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            n57 n57Var = (n57) arrayList3.get(i);
            if (n57Var != null && !hashSet.contains(Integer.valueOf(n57Var.j1()))) {
                hashSet.add(Integer.valueOf(n57Var.j1()));
                arrayList2.add(n57Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            n57 n57Var2 = (n57) arrayList.get(i2);
            if (n57Var2 != null && !hashSet.contains(Integer.valueOf(n57Var2.j1()))) {
                hashSet.add(Integer.valueOf(n57Var2.j1()));
                arrayList2.add(n57Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < egaVarArr.length; i3++) {
                if (egaVarArr[i3].y == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    coa coaVar = egaVarArr[i3].r.d;
                    if (this.y == null || !TextUtils.isEmpty(this.x)) {
                        a0 = md6.a0(null, null, 2131747702, this.x);
                    } else {
                        String M0 = md6.M0(2131747700, null);
                        a69 a69Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = egaVarArr[i3].r.d.getPaint().getFontMetricsInt();
                        if (TextUtils.isEmpty(a69Var.f)) {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new pn(a69Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        } else {
                            charSequence = a69Var.f;
                        }
                        a0 = pm.L2(M0, charSequence, "%s");
                    }
                    coaVar.setText(a0);
                    egaVarArr[i3].r.f.setVisibility(8);
                    egaVarArr[i3].r.e(false, true);
                }
            }
        }
        f();
    }

    @Override // d89
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override // d89
    public final long c(int i) {
        int hash;
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                hash = Objects.hash(1, Long.valueOf(((gt9) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((n57) arrayList2.get(i)).X1()), Integer.valueOf(((n57) arrayList2.get(i)).j1()));
                }
            }
            return hash;
        }
        return i;
    }

    @Override // d89
    public final int d(int i) {
        return 23;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        if (i >= 0) {
            View view = z89Var.a;
            if (view instanceof fg3) {
                fg3 fg3Var = (fg3) view;
                fg3Var.w2 = i + 1 < b();
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    gt9 gt9Var = (gt9) arrayList.get(i);
                    fg3Var.Z(gt9Var.a, gt9Var.d, gt9Var.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    n57 n57Var = (n57) arrayList2.get(size);
                    fg3Var.Z(n57Var.X1(), n57Var, n57Var.k.date, false, false);
                }
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        yga ygaVar = this.K;
        vl3 vl3Var = new vl3(null, this.c, true, ygaVar.k1.getCurrentAccount(), ygaVar.u1);
        vl3Var.setDialogCellDelegate(ygaVar);
        vl3Var.u0 = true;
        fwe.h(eve.X5, ygaVar.u1, vl3Var);
        return new k79(vl3Var);
    }
}
