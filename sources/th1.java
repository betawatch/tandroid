// default package

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class th1 extends e {
    public static final Paint L = new Paint(1);
    public static final Paint M = new Paint(1);
    public static final Paint N = new Paint(1);
    public nh1 H;
    public ph1 I;
    public sh1 J;
    public rh1 K;
    public r3b a;
    public pn9 b;
    public zc c;
    public boolean d;
    public int e;
    public String f;
    public a31 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public th1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131743123, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 20));
        this.a = this.simpleActionBar.D(1, oo6.M0(2131745508, null), null, null);
        TLRPC.User b2 = wp7.w1(this.currentAccount).b2(Long.valueOf(n0()));
        if (b2 == null) {
            b2 = m0();
        }
        if (b2 != null) {
            this.r = null;
            if (b2.usernames != null) {
                int i = 0;
                while (true) {
                    if (i >= b2.usernames.size()) {
                        break;
                    }
                    uec uecVar = b2.usernames.get(i);
                    if (uecVar != null && uecVar.editable) {
                        this.r = uecVar.username;
                        break;
                    }
                    i++;
                }
            }
            String str2 = this.r;
            if (str2 == null && (str = b2.username) != null) {
                this.r = str;
                str2 = str;
            }
            if (str2 == null) {
                this.r = "";
            }
            this.s.clear();
            ArrayList arrayList = this.w;
            arrayList.clear();
            for (int i2 = 0; i2 < b2.usernames.size(); i2++) {
                if (b2.usernames.get(i2).active) {
                    arrayList.add(b2.usernames.get(i2));
                }
            }
            for (int i3 = 0; i3 < b2.usernames.size(); i3++) {
                if (!b2.usernames.get(i3).active) {
                    arrayList.add(b2.usernames.get(i3));
                }
            }
        }
        this.fragmentView = new FrameLayout(context);
        pn9 pn9Var = new pn9(context, null);
        this.b = pn9Var;
        pn9Var.z1();
        this.b.setLayoutManager(new vh6());
        pn9 pn9Var2 = this.b;
        byte b = 2;
        zc zcVar = new zc(this, b);
        this.c = zcVar;
        pn9Var2.setAdapter(zcVar);
        hrd.J(this.b, fqd.c6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new c76(new i40(this, b)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, hyg.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new s8((byte) 21));
        this.b.setOnItemClickListener(new lh1(this));
        an.i3(new lu0(this, (byte) 26), 40L);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(String str) {
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        rh1 rh1Var = this.K;
        if (rh1Var != null) {
            rh1Var.setVisibility(!TextUtils.isEmpty(str) ? 0 : 8);
            sh1 sh1Var = this.J;
            if (sh1Var != null) {
                int i = sh1.f;
                sh1Var.a();
            }
        }
        a31 a31Var = this.h;
        if (a31Var != null) {
            an.r(a31Var);
            this.h = null;
            this.f = null;
            if (this.e != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.e, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                rh1 rh1Var2 = this.K;
                if (rh1Var2 != null) {
                    rh1Var2.setText(oo6.M0(2131743105, null));
                    rh1 rh1Var3 = this.K;
                    int i2 = fqd.j7;
                    rh1Var3.setTag(Integer.valueOf(i2));
                    hrd.X(this.K, i2, null);
                    sh1 sh1Var2 = this.J;
                    if (sh1Var2 != null) {
                        int i3 = sh1.f;
                        sh1Var2.a();
                        return false;
                    }
                }
            } else {
                for (int i4 = 0; i4 < str.length(); i4++) {
                    char charAt = str.charAt(i4);
                    if (i4 == 0 && charAt >= '0' && charAt <= '9') {
                        rh1 rh1Var4 = this.K;
                        if (rh1Var4 != null) {
                            rh1Var4.setText(oo6.M0(2131743101, null));
                            rh1 rh1Var5 = this.K;
                            int i5 = fqd.j7;
                            rh1Var5.setTag(Integer.valueOf(i5));
                            hrd.X(this.K, i5, null);
                            sh1 sh1Var3 = this.J;
                            if (sh1Var3 != null) {
                                int i6 = sh1.f;
                                sh1Var3.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        rh1 rh1Var6 = this.K;
                        if (rh1Var6 != null) {
                            rh1Var6.setText(oo6.M0(2131743105, null));
                            rh1 rh1Var7 = this.K;
                            int i7 = fqd.j7;
                            rh1Var7.setTag(Integer.valueOf(i7));
                            hrd.X(this.K, i7, null);
                            sh1 sh1Var4 = this.J;
                            if (sh1Var4 != null) {
                                int i8 = sh1.f;
                                sh1Var4.a();
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (str == null || str.length() < 4) {
            rh1 rh1Var8 = this.K;
            if (rh1Var8 != null) {
                rh1Var8.setText(oo6.M0(2131743103, null));
                rh1 rh1Var9 = this.K;
                int i9 = fqd.j7;
                rh1Var9.setTag(Integer.valueOf(i9));
                hrd.X(this.K, i9, null);
                sh1 sh1Var5 = this.J;
                if (sh1Var5 != null) {
                    int i10 = sh1.f;
                    sh1Var5.a();
                }
            }
        } else {
            if (str.length() <= 32) {
                String str2 = m0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                rh1 rh1Var10 = this.K;
                if (equals) {
                    if (rh1Var10 != null) {
                        rh1Var10.setText(oo6.a0("UsernameAvailable", null, 2131743116, str));
                        rh1 rh1Var11 = this.K;
                        int i11 = fqd.q6;
                        rh1Var11.setTag(Integer.valueOf(i11));
                        hrd.X(this.K, i11, null);
                        sh1 sh1Var6 = this.J;
                        if (sh1Var6 != null) {
                            int i12 = sh1.f;
                            sh1Var6.a();
                        }
                    }
                    return true;
                }
                if (rh1Var10 != null) {
                    rh1Var10.setText(oo6.M0(2131743115, null));
                    rh1 rh1Var12 = this.K;
                    int i13 = fqd.z6;
                    rh1Var12.setTag(Integer.valueOf(i13));
                    hrd.X(this.K, i13, null);
                    sh1 sh1Var7 = this.J;
                    if (sh1Var7 != null) {
                        int i14 = sh1.f;
                        sh1Var7.a();
                    }
                }
                this.f = str;
                a31 a31Var2 = new a31(this, str, (byte) 20);
                this.h = a31Var2;
                an.i3(a31Var2, 300L);
                return true;
            }
            rh1 rh1Var13 = this.K;
            if (rh1Var13 != null) {
                rh1Var13.setText(oo6.M0(2131743104, null));
                rh1 rh1Var14 = this.K;
                int i15 = fqd.j7;
                rh1Var14.setTag(Integer.valueOf(i15));
                hrd.X(this.K, i15, null);
                sh1 sh1Var8 = this.J;
                if (sh1Var8 != null) {
                    int i16 = sh1.f;
                    sh1Var8.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void l0(boolean z) {
        nh1 nh1Var = this.H;
        if (nh1Var != null) {
            if (!nh1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.H.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.H.a.requestFocus();
            if (z) {
                an.J3(this.H.a);
            }
        }
    }

    public final TLRPC.User m0() {
        long j = this.y;
        int i = this.currentAccount;
        return j != 0 ? wp7.w1(i).b2(Long.valueOf(j)) : aee.h(i).f();
    }

    public final long n0() {
        long j = this.y;
        return j != 0 ? j : aee.h(this.currentAccount).e();
    }

    public final void o0(String str) {
        bqc bqcVar = new bqc();
        bqcVar.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(bqcVar, new aq0((Object) this, (Object) str, (Object) bqcVar, (byte) 11), 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (wp7.g1().getBoolean("view_animations", true)) {
            return;
        }
        l0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            l0(false);
        }
    }

    public final /* synthetic */ void p0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void q0(df dfVar, TLRPC.User user) {
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        wp7.w1(this.currentAccount).q4(arrayList, false);
        ms7.b0(this.currentAccount).r1(arrayList, null, false, true);
        aee.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void r0(df dfVar, TLRPC.TL_error tL_error, auc aucVar) {
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        dl.c0(this.currentAccount, tL_error, this, aucVar, new Object[0]);
        u0();
    }

    public final void s0() {
        if (this.y != 0) {
            finishFragment();
            return;
        }
        byte b = 1;
        if (this.r.startsWith("@")) {
            this.r = this.r.substring(1);
        }
        if (!this.r.isEmpty() && !k0(this.r)) {
            u0();
            return;
        }
        TLRPC.User m0 = m0();
        if (getParentActivity() == null || m0 == null) {
            return;
        }
        String p = nee.p(m0);
        if (p == null) {
            p = "";
        }
        if (p.equals(this.r)) {
            finishFragment();
            return;
        }
        df dfVar = new df(3, null, getParentActivity());
        auc aucVar = new auc();
        aucVar.username = this.r;
        q28 f = q28.f(this.currentAccount);
        int i = wp7.A5;
        f.k(2, 1);
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(aucVar, new aq0((Object) this, (Object) dfVar, (Object) aucVar, (byte) 10), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        dfVar.setOnCancelListener(new xv0(this, sendRequest, b));
        dfVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        jwc jwcVar;
        if (this.d) {
            byte b = 0;
            this.d = false;
            ArrayList<String> arrayList3 = new ArrayList<>();
            int i = 0;
            while (true) {
                arrayList = this.s;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((uec) arrayList.get(i)).active) {
                    arrayList3.add(((uec) arrayList.get(i)).username);
                }
                i++;
            }
            int i2 = 0;
            while (true) {
                arrayList2 = this.w;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (((uec) arrayList2.get(i2)).active) {
                    arrayList3.add(((uec) arrayList2.get(i2)).username);
                }
                i2++;
            }
            long j = this.y;
            if (j == 0) {
                asc ascVar = new asc();
                ascVar.order = new ArrayList<>();
                ascVar.order = arrayList3;
                jwcVar = ascVar;
            } else {
                jwc jwcVar2 = new jwc();
                jwcVar2.order = new ArrayList<>();
                jwcVar2.bot = wp7.w1(this.currentAccount).s1(j);
                jwcVar2.order = arrayList3;
                jwcVar = jwcVar2;
            }
            getConnectionsManager().sendRequest(jwcVar, new bj2(b));
            ArrayList<uec> arrayList4 = new ArrayList<>();
            arrayList4.addAll(arrayList);
            arrayList4.addAll(arrayList2);
            TLRPC.User b2 = wp7.w1(this.currentAccount).b2(Long.valueOf(n0()));
            b2.usernames = arrayList4;
            wp7.w1(this.currentAccount).p4(b2, false, true);
        }
    }

    public final void u0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof mr5) && i == 0) {
                an.G3(((mr5) childAt).getTextView());
            } else if (childAt instanceof sh1) {
                an.G3(childAt);
            } else if (childAt instanceof nh1) {
                nh1 nh1Var = (nh1) childAt;
                an.G3(nh1Var.a);
                an.G3(nh1Var.b);
            }
        }
        oz0.H.a();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(int i, boolean z, boolean z2) {
        uec uecVar;
        int min;
        int i2 = i - 4;
        if (i2 >= 0) {
            ArrayList arrayList = this.w;
            if (i2 >= arrayList.size() || (uecVar = (uec) arrayList.get(i2)) == null) {
                return;
            }
            uecVar.active = z;
            int i3 = -1;
            if (!z) {
                int i4 = -1;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    if (((uec) arrayList.get(i5)).active) {
                        i4 = i5;
                    }
                }
                if (i4 >= 0) {
                    min = Math.min(arrayList.size() - 1, i4 + 1);
                    i3 = min + 4;
                }
                if (this.b != null) {
                }
                if (i3 >= 0) {
                    return;
                } else {
                    return;
                }
            }
            int i6 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    i6 = -1;
                    break;
                } else if (!((uec) arrayList.get(i6)).active) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 >= 0) {
                min = Math.max(0, i6 - 1);
                i3 = min + 4;
            }
            if (this.b != null) {
                int i7 = 0;
                while (true) {
                    if (i7 >= this.b.getChildCount()) {
                        break;
                    }
                    View childAt = this.b.getChildAt(i7);
                    this.b.getClass();
                    if (RecyclerView.U(childAt) == i) {
                        if (z2) {
                            an.E3(childAt);
                        }
                        if (childAt instanceof ph1) {
                            ph1 ph1Var = (ph1) childAt;
                            ph1Var.setLoading(this.x.contains(uecVar.username));
                            uec uecVar2 = ph1Var.w;
                            if (uecVar2 != null) {
                                ph1Var.a(uecVar2, ph1Var.x, true, ph1Var.y);
                            }
                        }
                    } else {
                        i7++;
                    }
                }
            }
            if (i3 >= 0 || i == i3) {
                return;
            }
            zc zcVar = this.c;
            int i8 = i3 - 4;
            ArrayList arrayList2 = ((th1) zcVar.d).w;
            if (i2 >= arrayList2.size() || i8 >= arrayList2.size()) {
                return;
            }
            arrayList2.add(i8, (uec) arrayList2.remove(i2));
            zcVar.j(i, i3);
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                zcVar.g(i9 + 4);
            }
        }
    }

    public final void w0(uec uecVar, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i) == uecVar) {
                v0(i + 4, z, z2);
                return;
            }
            i++;
        }
    }
}
