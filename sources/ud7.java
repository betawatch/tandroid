// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ud7 implements gd7 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final jd7 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public ilb n;
    public ilb o;
    public pn9 p;
    public ht4 q;
    public TLRPC.TL_chatInviteImporter r;
    public td7 s;
    public String t;
    public kd7 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final nd7 f = new nd7(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final kd7 C = new kd7(this, (byte) 0);
    public final ss2 D = new ss2(this, 26);

    public ud7(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = xg2.U(currentAccount, j);
        this.l = z;
        this.i = jd7.a(currentAccount);
    }

    public static void k(View view, boolean z, boolean z2) {
        if (view != null) {
            boolean z3 = view.getVisibility() == 0;
            float f = z ? 1.0f : 0.0f;
            if (z == z3 && f == view.getAlpha()) {
                return;
            }
            if (!z2) {
                view.setVisibility(z ? 0 : 4);
                return;
            }
            if (z) {
                view.setAlpha(0.0f);
            }
            view.setVisibility(0);
            view.animate().alpha(f).setDuration(150L).start();
        }
    }

    public final ilb a() {
        if (this.n == null) {
            e eVar = this.g;
            ilb ilbVar = new ilb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = ilbVar;
            boolean z = this.a;
            ilbVar.d.setText(oo6.M0(z ? 2131747715 : 2131747764, null));
            this.n.e.setText(oo6.M0(z ? 2131747714 : 2131747763, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final ht4 b() {
        if (this.q == null) {
            e eVar = this.g;
            ht4 ht4Var = new ht4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = ht4Var;
            ht4Var.setAlpha(0.0f);
            if (this.B) {
                hrd.h(fqd.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(fqd.X5, fqd.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final ilb c() {
        if (this.o == null) {
            e eVar = this.g;
            ilb ilbVar = new ilb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = ilbVar;
            if (this.B) {
                hrd.h(fqd.X5, eVar.getResourceProvider(), ilbVar);
            }
            this.o.d.setText(oo6.M0(2131747736, null));
            this.o.e.setText(oo6.M0(2131745369, null));
            this.o.setAnimateLayoutChange(true);
            this.o.setVisibility(8);
        }
        return this.o;
    }

    public final void d(TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z) {
        TLRPC.User user = (TLRPC.User) this.d.get(tL_chatInviteImporter.user_id);
        if (user == null) {
            return;
        }
        l7d l7dVar = new l7d();
        l7dVar.approved = z;
        int i = this.k;
        l7dVar.peer = wp7.w1(i).n1(-this.j);
        l7dVar.user_id = wp7.w1(i).u1(user);
        ConnectionsManager.getInstance(i).sendRequest(l7dVar, new nk2(this, tL_chatInviteImporter, z, user, l7dVar));
    }

    public final void e() {
        boolean z = true;
        if (this.A) {
            ujc ujcVar = (ujc) this.i.a.get(this.j);
            if (ujcVar != null) {
                this.z = true;
                g(ujcVar, null, true, true);
                z = false;
            }
        }
        an.h3(new zde((byte) 27, this, z));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            ilb ilbVar = this.n;
            if (ilbVar != null) {
                ilbVar.setVisibility(z3 ? 4 : 0);
            }
            ilb ilbVar2 = this.o;
            if (ilbVar2 != null) {
                ilbVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            ilb ilbVar3 = this.n;
            if (ilbVar3 != null) {
                ilbVar3.setVisibility(4);
            }
            ilb ilbVar4 = this.o;
            if (ilbVar4 != null) {
                ilbVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            ilb ilbVar5 = this.n;
            if (ilbVar5 != null) {
                ilbVar5.setVisibility(0);
            }
            ilb ilbVar6 = this.o;
            if (ilbVar6 != null) {
                ilbVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().y().h(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(ujc ujcVar, String str, boolean z, boolean z2) {
        boolean z3;
        ArrayList<TLRPC.TL_chatInviteImporter> arrayList;
        int i;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        ArrayList arrayList2 = this.c;
        boolean z8 = false;
        boolean z9 = true;
        boolean z10 = !arrayList2.isEmpty() && this.x;
        for (int i2 = 0; i2 < ujcVar.users.size(); i2++) {
            TLRPC.User user = ujcVar.users.get(i2);
            this.d.put(user.id, user);
        }
        ArrayList<TLRPC.TL_chatInviteImporter> arrayList3 = ujcVar.importers;
        nd7 nd7Var = this.f;
        if (z) {
            nd7Var.E(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (ujcVar.importers.size() + arrayList2.size() < ujcVar.count) {
                    z3 = true;
                    if (z3) {
                        nd7Var.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = ujcVar.importers;
                    ud7 ud7Var = nd7Var.c;
                    ArrayList arrayList4 = ud7Var.c;
                    i = 0;
                    boolean z11 = z3;
                    while (i < arrayList.size()) {
                        long j = arrayList.get(i).user_id;
                        int i3 = 0;
                        boolean z12 = z11;
                        while (true) {
                            if (i3 >= arrayList4.size()) {
                                z6 = z9;
                                z7 = z12;
                                break;
                            }
                            z6 = z9;
                            z7 = z12;
                            if (((TLRPC.TL_chatInviteImporter) arrayList4.get(i3)).user_id == j) {
                                arrayList.remove(i);
                                i--;
                                break;
                            } else {
                                i3++;
                                z9 = z6;
                                z12 = z7;
                            }
                        }
                        i++;
                        z9 = z6;
                        z11 = z7;
                    }
                    z4 = z9;
                    z5 = z11;
                    arrayList4.addAll(arrayList);
                    nd7Var.p((arrayList4.size() + (!ud7Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        nd7Var.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = ujcVar.importers;
            ud7 ud7Var2 = nd7Var.c;
            ArrayList arrayList42 = ud7Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            nd7Var.p((arrayList42.size() + (!ud7Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
            if (z5) {
            }
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList5 = this.e;
            if (z) {
                arrayList5.clear();
            }
            arrayList5.addAll(ujcVar.importers);
            if (this.l) {
                this.g.getActionBar().y().i(0).setVisibility(arrayList5.isEmpty() ? 8 : 0);
            }
        }
        f(str, z2, false);
        this.x = arrayList2.size() < ujcVar.count ? z4 : false;
        if (!arrayList2.isEmpty() && this.x) {
            z8 = z4;
        }
        if (z10 != z8) {
            if (this.x) {
                nd7Var.i(nd7Var.b() - 1);
            } else {
                nd7Var.s(nd7Var.b());
            }
        }
    }

    public final void h(View view) {
        if (view instanceof hd7) {
            if (this.y) {
                an.x1(this.g.getParentActivity().getCurrentFocus());
            }
            an.i3(new md7(this, (hd7) view, (byte) 0), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        pn9 pn9Var = this.p;
        if (pn9Var == null || (i = !this.f.c.B ? 1 : 0) < 0 || i >= pn9Var.getChildCount()) {
            return;
        }
        this.p.getChildAt(i).setEnabled(z);
    }

    public final void j(String str) {
        if (this.u != null) {
            Utilities.g.a(this.u);
            this.u = null;
        }
        if (this.v != 0) {
            ConnectionsManager.getInstance(this.k).cancelRequest(this.v, false);
            this.v = 0;
        }
        this.t = str;
        if (this.z && this.e.isEmpty()) {
            k(this.q, false, false);
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        nd7 nd7Var = this.f;
        if (isEmpty) {
            nd7Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            ilb ilbVar = this.o;
            if (ilbVar != null) {
                ilbVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().y().i(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            nd7Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            iv3 iv3Var = Utilities.g;
            kd7 kd7Var = new kd7(this, (byte) 2);
            this.u = kd7Var;
            iv3Var.c(kd7Var, 300L);
        }
        if (str != null) {
            ilb ilbVar2 = this.n;
            if (ilbVar2 != null) {
                ilbVar2.setVisibility(4);
            }
            ilb ilbVar3 = this.o;
            if (ilbVar3 != null) {
                ilbVar3.setVisibility(4);
            }
        }
    }
}
