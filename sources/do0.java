// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class do0 extends q4f {
    public eb f;
    public final ju h;
    public final gu n;
    public tta r;
    public tta s;
    public String w;
    public final eb e = new eb(null, this.currentAccount, new qz(this, 17));
    public final HashSet x = new HashSet();
    public final HashSet y = new HashSet();

    public do0(ju juVar, gu guVar) {
        this.h = juVar;
        this.n = guVar;
    }

    public static boolean s0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !g59.s(" ", lowerCase2, lowerCase) && !g59.s(".", lowerCase2, lowerCase)) {
            String N3 = nm.N3(lowerCase);
            String N32 = nm.N3(lowerCase2);
            if (!N3.startsWith(N32) && !N3.contains(" ".concat(N32)) && !N3.contains(".".concat(N32))) {
                return false;
            }
        }
        return true;
    }

    @Override // q4f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        cke.h(aje.U6, getResourceProvider(), createView);
        this.a.z1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 8));
        sta B = this.simpleActionBar.B();
        this.s = B.b(R.id.menu_link, R.drawable.msg_message, null, null, nm.M(54.0f), ki6.M0(2131754873, null));
        B.c(R.id.menu_delete, R.drawable.msg_delete, nm.M(54.0f), ki6.M0(2131751521, null));
        sta E = this.simpleActionBar.E();
        getResourceProvider();
        tta a = E.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new co0(this);
        this.r = a;
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        this.r.setContentDescription(ki6.M0(2131745398, null));
        this.a.l(new x(this, (byte) 7));
        zab zabVar = new zab(context, null, 1, null);
        zabVar.d.setText(ki6.M0(2131742265, null));
        zabVar.e.setVisibility(8);
        zabVar.e(false, false);
        zabVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(zabVar, nqh.c(-1.0f, -1));
        this.a.setEmptyView(zabVar);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // q4f
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        CharSequence charSequence;
        TLRPC.MessageMedia messageMedia;
        HashSet hashSet = this.y;
        hashSet.clear();
        boolean isEmpty = TextUtils.isEmpty(this.w);
        eb ebVar = this.e;
        if (isEmpty) {
            ArrayList arrayList2 = ebVar.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                xa7 xa7Var = (xa7) obj;
                String a = gb.a(xa7Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = cb.b;
                    d3f M = d3f.M(cb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = xa7Var;
                    M.N(q0(xa7Var));
                    arrayList.add(M);
                }
            }
            charSequence = null;
            if (!ebVar.f) {
                arrayList.add(d3f.q(arrayList.size(), 32));
                arrayList.add(d3f.q(arrayList.size(), 32));
                arrayList.add(d3f.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = ebVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                xa7 xa7Var2 = (xa7) obj2;
                String a2 = gb.a(xa7Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String L0 = nm.L0(a2, true);
                    ovf b = bc4.c().b(L0);
                    TLRPC.Message message = xa7Var2.k;
                    j2d j2dVar = (message == null || (messageMedia = message.media) == null) ? null : messageMedia.webpage;
                    String str = (j2dVar == null || TextUtils.isEmpty(j2dVar.site_name)) ? (b == null || TextUtils.isEmpty(b.d)) ? null : b.d : j2dVar.site_name;
                    String str2 = (j2dVar == null || TextUtils.isEmpty(j2dVar.title)) ? null : j2dVar.title;
                    if (s0(L0, this.w) || s0(str, this.w) || s0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = cb.b;
                        d3f M2 = d3f.M(cb.class);
                        M2.A = 3;
                        M2.r = false;
                        M2.I = xa7Var2;
                        M2.n = str3;
                        M2.N(q0(xa7Var2));
                        arrayList.add(M2);
                    }
                }
            }
            ArrayList arrayList4 = this.f.a;
            int size3 = arrayList4.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList4.get(i5);
                i5++;
                xa7 xa7Var3 = (xa7) obj3;
                String a3 = gb.a(xa7Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = cb.b;
                    d3f M3 = d3f.M(cb.class);
                    M3.A = 3;
                    M3.r = false;
                    M3.I = xa7Var3;
                    M3.n = str4;
                    M3.N(q0(xa7Var3));
                    arrayList.add(M3);
                }
            }
            if (!this.f.f) {
                arrayList.add(d3f.q(arrayList.size(), 32));
                arrayList.add(d3f.q(arrayList.size(), 32));
                arrayList.add(d3f.q(arrayList.size(), 32));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.add(d3f.E(charSequence));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // q4f
    public final void j0(d3f d3fVar, View view) {
        if (d3fVar.J(cb.class)) {
            if (this.simpleActionBar.N()) {
                o0(d3fVar, view);
                return;
            }
            finishFragment();
            this.n.a(gb.a((xa7) d3fVar.I));
        }
    }

    @Override // q4f
    public final boolean k0(d3f d3fVar, View view) {
        if (!d3fVar.J(cb.class)) {
            return false;
        }
        o0(d3fVar, view);
        return true;
    }

    public final void n0() {
        this.simpleActionBar.M();
        this.x.clear();
        nm.e0(this.a, new ao0((byte) 0));
    }

    public final void o0(d3f d3fVar, View view) {
        db dbVar = (db) view;
        xa7 xa7Var = (xa7) d3fVar.I;
        boolean q0 = q0(xa7Var);
        HashSet hashSet = this.x;
        if (q0) {
            if (xa7Var != null) {
                hashSet.remove(Integer.valueOf(xa7Var.j1()));
            }
            dbVar.setChecked(false);
        } else {
            if (xa7Var != null) {
                hashSet.add(Integer.valueOf(xa7Var.j1()));
            }
            dbVar.setChecked(true);
        }
        this.simpleActionBar.Z(hashSet.size(), this.simpleActionBar.N());
        boolean isEmpty = hashSet.isEmpty();
        mta mtaVar = this.simpleActionBar;
        if (isEmpty) {
            mtaVar.M();
        } else {
            mtaVar.h0();
        }
        nm.U3(this.s, hashSet.size() == 1, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        mta mtaVar = this.simpleActionBar;
        if (mtaVar == null || !mtaVar.N()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        n0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.e.a();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.e.c();
    }

    public final void p0() {
        HashSet hashSet = this.x;
        if (hashSet.size() != 1) {
            return;
        }
        long e = b6f.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        ju juVar = this.h;
        if (juVar != null) {
            juVar.run();
        }
        nm.i3(new bo0(e, intValue, (byte) 0), 80L);
    }

    public final boolean q0(xa7 xa7Var) {
        if (xa7Var != null) {
            return this.x.contains(Integer.valueOf(xa7Var.j1()));
        }
        return false;
    }

    public final /* synthetic */ void r0(HashSet hashSet) {
        gj7.w1(this.currentAccount).X(new ArrayList(hashSet), null, null, b6f.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        eb ebVar = this.f;
        if (ebVar != null) {
            ebVar.b(new ArrayList(hashSet));
        }
        this.x.clear();
        this.simpleActionBar.M();
        this.a.j3.O(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
