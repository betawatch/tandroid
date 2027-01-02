// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cp7 extends lgf implements fq7 {
    public bp7 I;
    public int K;
    public final se3 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean x;
    public final ArrayList r = new ArrayList();
    public final HashSet s = new HashSet();
    public final HashSet w = new HashSet();
    public final ArrayList y = new ArrayList();
    public final HashSet H = new HashSet();
    public final HashSet J = new HashSet();
    public int L = -1;

    public cp7(se3 se3Var) {
        this.e = se3Var;
    }

    public static ra4 k0(String str) {
        ra4 ra4Var = new ra4("settings_".concat(str), str);
        ra4Var.d = true;
        return ra4Var;
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        ap7 ap7Var = new ap7(this);
        ap7Var.m = false;
        ap7Var.C = true;
        ap7Var.o(q33.h);
        ap7Var.n(350L);
        zaVar.setItemAnimator(ap7Var);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.W3) {
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.j3.O(true);
                return;
            }
            return;
        }
        if (i == jq7.R) {
            if (!this.h) {
                HashSet hashSet = this.H;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(vo7.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    xc7 xc7Var = (xc7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(xc7Var.a))) {
                        hashSet.add(Integer.valueOf(xc7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.J;
                hashSet3.clear();
                HashSet g = vo7.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(vo7.c(this.currentAccount));
                }
            }
            za zaVar2 = this.a;
            if (zaVar2 != null) {
                zaVar2.j3.O(true);
            }
        }
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        int i = 0;
        arrayList.add(zef.G(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(zef.v(md6.M0(2131747816, null)));
                ra4 k0 = k0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    gjd gjdVar = (gjd) obj;
                    String valueOf = String.valueOf(gjdVar.id);
                    pa4 pa4Var = new pa4(gjdVar.title, valueOf, gjdVar.emoji);
                    pa4Var.d = gjdVar.emoji_document_id;
                    k0.i.add(pa4Var);
                    if (this.s.contains(Integer.valueOf(gjdVar.id))) {
                        k0.j.add(valueOf);
                    }
                }
                k0.k = new yo7(this, (byte) 2);
                arrayList.add(qa4.i(k0));
                arrayList.add(zef.E(md6.M0(2131747815, null)));
            }
        }
        boolean J3 = getMessagesController().J3();
        boolean z = J3 && vo7.e(this.currentAccount).d;
        if (J3) {
            if (this.I == null) {
                bp7 bp7Var = new bp7(this, getParentActivity(), getResourceProvider());
                this.I = bp7Var;
                TextView[] textViewArr = {bp7Var.c, bp7Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(pm.o());
                }
                this.I.setPadding(pm.M(20.0f), pm.M(15.0f), pm.M(21.0f), pm.M(4.0f));
                this.I.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = jp7.l(this.currentAccount);
            String I0 = qaf.I0(l);
            this.I.a(md6.M0(2131747809, null).concat(" "), I0 == null ? l : I0, null, new gl6(this, (byte) 6), false, null, null);
            this.I.updateColors();
            arrayList.add(zef.j(10, this.I));
            zef i4 = zef.i(2, md6.M0(2131747810, null));
            i4.N(z);
            arrayList.add(i4);
            arrayList.add(zef.G(11, pm.M(14.0f)));
        }
        if (z) {
            arrayList.add(zef.v(md6.M0(2131747793, null)));
            ra4 k02 = k0("languages");
            eo7.n0(k02, this.currentAccount, this.J);
            k02.k = new yo7(this, (byte) 3);
            arrayList.add(qa4.i(k02));
            arrayList.add(zef.G(12, pm.M(14.0f)));
        }
        zef i5 = zef.i(1, md6.M0(2131747818, null));
        i5.N(vo7.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(zef.E(md6.M0(2131747817, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(zef.v(md6.M0(2131747823, null)));
            ra4 k03 = k0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                xc7 xc7Var = (xc7) obj2;
                k03.i.add(new pa4(xc7Var.b, String.valueOf(xc7Var.a), null));
                if (this.H.contains(Integer.valueOf(xc7Var.a))) {
                    k03.j.add(String.valueOf(xc7Var.a));
                }
            }
            k03.k = new yo7(this, (byte) 4);
            arrayList.add(qa4.i(k03));
            arrayList.add(zef.E(md6.M0(2131747822, null)));
        }
        if (this.K > 0) {
            String M0 = md6.M0(2131747821, null);
            String valueOf2 = String.valueOf(this.K);
            zef zefVar = new zef(43);
            zefVar.d = 3;
            zefVar.m = M0;
            zefVar.n = valueOf2;
            arrayList.add(zefVar);
            arrayList.add(zef.E(md6.M0(2131747819, null)));
        }
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131747824, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        int i = zefVar.d;
        if (i == 3) {
            presentFragment(new jo7(new yo7(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !vo7.e(i2).a;
            if (!rd7.w1(i2).d4.getBoolean("news_src_archive_answered", false)) {
                rd7.w1(i2).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            vo7 e = vo7.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else {
            if (i != 2) {
                return;
            }
            boolean z2 = vo7.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && vo7.g(this.currentAccount) == null) {
                HashSet hashSet = this.J;
                hashSet.clear();
                hashSet.addAll(vo7.c(this.currentAccount));
                vo7.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!rd7.w1(i3).d4.getBoolean("news_tr_answered", false)) {
                rd7.w1(i3).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            vo7 e2 = vo7.e(i3);
            e2.d = z3;
            e2.q(i3);
            this.n = true;
        }
        this.f = true;
        this.a.j3.O(true);
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.f = true;
        this.a.j3.O(true);
    }

    public final /* synthetic */ void l0(HashSet hashSet) {
        HashSet hashSet2 = this.J;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        vo7.o(this.currentAccount, hashSet2);
        this.n = true;
        j0();
    }

    public final void m0(String str) {
        if (str.equals(jp7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.J;
        if (equals) {
            m5i.b(this, ta4.S, jp7.l(this.currentAccount), new HashSet(hashSet), null, new yo7(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        vo7.o(this.currentAccount, hashSet);
        this.n = true;
        j0();
    }

    public final void n0(String str) {
        int parseInt = Integer.parseInt(str);
        Integer valueOf = Integer.valueOf(parseInt);
        HashSet hashSet = this.H;
        if (hashSet.contains(valueOf) && hashSet.size() == 1) {
            return;
        }
        if (!hashSet.remove(Integer.valueOf(parseInt))) {
            hashSet.add(Integer.valueOf(parseInt));
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hashSet2.add(Integer.valueOf(((xc7) obj).a));
        }
        vo7.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList d = vo7.d(this.currentAccount);
        ArrayList arrayList = this.y;
        arrayList.addAll(d);
        final byte b = 0;
        if (arrayList.isEmpty()) {
            ArrayList V0 = getMessagesController().V0();
            int size = V0.size();
            int i = 0;
            while (i < size) {
                Object obj = V0.get(i);
                i++;
                xc7 xc7Var = (xc7) obj;
                if (vo7.i(xc7Var)) {
                    arrayList.add(xc7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(vo7.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            xc7 xc7Var2 = (xc7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(xc7Var2.a))) {
                this.H.add(Integer.valueOf(xc7Var2.a));
            }
        }
        HashSet g = vo7.g(this.currentAccount);
        HashSet hashSet2 = this.J;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(vo7.c(this.currentAccount));
        }
        h6e h6eVar = new h6e();
        h6eVar.offset = "";
        final byte b2 = 1;
        h6eVar.limit = 1;
        getConnectionsManager().sendRequest(h6eVar, new RequestDelegate(this) { // from class: wo7
            public final /* synthetic */ cp7 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, bvb bvbVar) {
                byte b3 = b2;
                final cp7 cp7Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 1;
                        pm.h3(new Runnable() { // from class: xo7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                TLObject tLObject2 = tLObject;
                                cp7 cp7Var2 = cp7Var;
                                switch (b5) {
                                    case 0:
                                        cp7Var2.r0(tLObject2);
                                        break;
                                    default:
                                        cp7Var2.p0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 0;
                        pm.h3(new Runnable() { // from class: xo7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                TLObject tLObject2 = tLObject;
                                cp7 cp7Var2 = cp7Var;
                                switch (b52) {
                                    case 0:
                                        cp7Var2.r0(tLObject2);
                                        break;
                                    default:
                                        cp7Var2.p0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        ejd f = vo7.f(this.currentAccount);
        if (f != null) {
            u0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new jwd((byte) 23), new gx0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new i6e(), new RequestDelegate(this) { // from class: wo7
            public final /* synthetic */ cp7 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, bvb bvbVar) {
                byte b3 = b;
                final cp7 cp7Var = this.b;
                switch (b3) {
                    case 0:
                        final byte b4 = 1;
                        pm.h3(new Runnable() { // from class: xo7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                TLObject tLObject2 = tLObject;
                                cp7 cp7Var2 = cp7Var;
                                switch (b52) {
                                    case 0:
                                        cp7Var2.r0(tLObject2);
                                        break;
                                    default:
                                        cp7Var2.p0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 0;
                        pm.h3(new Runnable() { // from class: xo7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                TLObject tLObject2 = tLObject;
                                cp7 cp7Var2 = cp7Var;
                                switch (b52) {
                                    case 0:
                                        cp7Var2.r0(tLObject2);
                                        break;
                                    default:
                                        cp7Var2.p0(tLObject2);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        getNotificationCenter().a(this, jq7.R);
        getNotificationCenter().a(this, jq7.W3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        se3 se3Var;
        getNotificationCenter().n(this, jq7.R);
        getNotificationCenter().n(this, jq7.W3);
        super.onFragmentDestroy();
        boolean z = this.x;
        HashSet hashSet = this.s;
        boolean z2 = (!z || hashSet.isEmpty() || hashSet.equals(this.w)) ? false : true;
        boolean z3 = this.h;
        boolean z4 = this.f;
        boolean z5 = z4 || z2;
        if (z4 && (se3Var = this.e) != null) {
            eo7 eo7Var = (eo7) se3Var.b;
            eo7Var.s0 = null;
            ao7[] ao7VarArr = eo7Var.b;
            eo7Var.g2(ao7VarArr[0]);
            eo7Var.g2(ao7VarArr[1]);
            eo7Var.v0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        zo7 zo7Var = new zo7(new boolean[]{false}, iArr, z5, this.e, z3);
        if (z2) {
            iArr[0] = 2;
            o6e o6eVar = new o6e();
            o6eVar.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(o6eVar, new gc7(i, (Object) o6eVar, (Object) zo7Var, (byte) 11));
        }
        if (z3) {
            iArr[0] = iArr[0] + 1;
            vo7.l(i, zo7Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            vo7.k(i, zo7Var);
        }
        zo7Var.a(Boolean.TRUE);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        int i = this.L;
        this.L = -1;
        if (i < 0 || i == this.K) {
            return;
        }
        pm.i3(new ff7((Object) this, i, (byte) 4), i == 0 ? 320L : 0L);
    }

    public final void p0(TLObject tLObject) {
        za zaVar;
        if (tLObject instanceof ejd) {
            ejd ejdVar = (ejd) tLObject;
            int i = this.currentAccount;
            vo7 e = vo7.e(i);
            e.i = true;
            e.h = ejdVar;
            e.r(i);
            if (!u0(ejdVar) || (zaVar = this.a) == null) {
                return;
            }
            zaVar.j3.O(true);
        }
    }

    public final void r0(TLObject tLObject) {
        if (tLObject instanceof cjd) {
            int i = ((cjd) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = vo7.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.K) {
                this.K = i;
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
            }
        }
    }

    public final void s0() {
        m5i.b(this, this.I.b, jp7.l(this.currentAccount), null, new yo7(this, (byte) 1), null);
    }

    public final void t0(String str) {
        int i = this.currentAccount;
        vo7 e = vo7.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        j0();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u0(ejd ejdVar) {
        boolean z;
        HashSet hashSet;
        boolean equals;
        ArrayList j = vo7.j(ejdVar.categories);
        HashSet hashSet2 = new HashSet(ejdVar.selected);
        int size = j.size();
        ArrayList arrayList = this.r;
        if (size == arrayList.size()) {
            for (int i = 0; i < j.size(); i++) {
                gjd gjdVar = (gjd) j.get(i);
                gjd gjdVar2 = (gjd) arrayList.get(i);
                if (gjdVar.id == gjdVar2.id && TextUtils.equals(gjdVar.title, gjdVar2.title) && TextUtils.equals(gjdVar.emoji, gjdVar2.emoji) && gjdVar.emoji_document_id == gjdVar2.emoji_document_id) {
                }
            }
            z = true;
            HashSet hashSet3 = this.s;
            hashSet = this.w;
            equals = hashSet3.equals(hashSet);
            if (!z && this.x && (!equals || hashSet2.equals(hashSet))) {
                return false;
            }
            arrayList.clear();
            arrayList.addAll(j);
            if (equals) {
                hashSet3.clear();
                hashSet3.addAll(hashSet2);
            }
            hashSet.clear();
            hashSet.addAll(hashSet2);
            this.x = true;
            return true;
        }
        z = false;
        HashSet hashSet32 = this.s;
        hashSet = this.w;
        equals = hashSet32.equals(hashSet);
        if (!z) {
        }
        arrayList.clear();
        arrayList.addAll(j);
        if (equals) {
        }
        hashSet.clear();
        hashSet.addAll(hashSet2);
        this.x = true;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
