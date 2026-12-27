package org.telegram.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements a38 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public ma2 a;
    public oo9 b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public int n;
    private int proxyAddRow;
    public int r;
    public int s;
    private int useProxyRow;
    public int w;
    public int x;
    public int y;

    public ProxyListActivity() {
        super(null);
        this.I = new ArrayList();
        this.J = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setTitle(qo6.M0(2131746165, null));
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 5));
        this.a = new ma2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        ((lh3) this.b.getItemAnimator()).C = false;
        ((lh3) this.b.getItemAnimator()).o = d93.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new xh6(1, false));
        frameLayout.addView(this.b, tzg.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new uo4(this, (byte) 29));
        this.b.setOnItemLongClickListener(new se9(this));
        t4b B = this.simpleActionBar.B();
        B.b(1, R.drawable.msg_share, null, null, an.M(54.0f), null).setContentDescription(qo6.M0(2131744299, null));
        B.b(0, R.drawable.msg_delete, null, null, an.M(54.0f), null).setContentDescription(qo6.M0(2131751521, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ef8(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yn9 yn9Var;
        oxa oxaVar;
        yn9 yn9Var2;
        boolean z = false;
        if (i == e38.L4) {
            this.b.P(new ey(this, (byte) 15));
            p0(false);
            return;
        }
        if (i == e38.J4) {
            p0(true);
            return;
        }
        int i3 = e38.V1;
        ArrayList arrayList = this.J;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (oxaVar = pxa.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(oxaVar);
                if (indexOf >= 0 && (yn9Var2 = (yn9) this.b.N(indexOf + this.n)) != null) {
                    ((we9) yn9Var2.a).b();
                }
                if (this.c == 3) {
                    p0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != e38.K4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((oxa) objArr[0]);
        if (indexOf2 >= 0 && (yn9Var = (yn9) this.b.N(indexOf2 + this.n)) != null) {
            ((we9) yn9Var.a).b();
        }
        if (!this.K) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                oxa oxaVar2 = (oxa) obj;
                if (oxaVar2.c || oxaVar2.e == 0) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                this.K = true;
            }
        }
        if (z) {
            return;
        }
        p0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.b, 262156, new Class[]{we9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rsd) null, ord.m6));
        arrayList.add(new ssd(this.b, 262156, new Class[]{we9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rsd) null, ord.t6));
        arrayList.add(new ssd(this.b, 262156, new Class[]{we9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rsd) null, ord.q6));
        arrayList.add(new ssd(this.b, 262156, new Class[]{we9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rsd) null, ord.j7));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.G6));
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.H6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pxa.i((oxa) obj);
        }
        this.d = false;
        e38 e = e38.e();
        int i2 = e38.J4;
        e.n(this, i2);
        e38.e().k(i2, new Object[0]);
        e38.e().b(this, i2);
        p0(true);
        ma2 ma2Var = this.a;
        if (ma2Var != null) {
            ma2Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void o0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (pxa.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new df9());
                    return;
                }
                pxa.x1 = (oxa) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    pxa.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            p0(true);
            kq7.g1();
            ((lod) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = kq7.g1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, pxa.x1.a);
            e38 e = e38.e();
            int i3 = e38.J4;
            e.n(this, i3);
            e38.e().k(i3, new Object[0]);
            e38.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                yn9 yn9Var = (yn9) this.b.N(i4);
                if (yn9Var != null) {
                    ((we9) yn9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !pxa.W0;
            pxa.W0 = z;
            ((lod) view).setChecked(z);
            pxa.z();
            p0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new df9());
                return;
            }
            if (i == this.H) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = qo6.M0(2131751502, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.X = M0;
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                dfVar.V = qo6.M0(2131751432, null);
                alertDialog$Builder.j(qo6.M0(2131751521, null), new se9(this));
                showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.I.isEmpty()) {
            this.a.N(i);
            return;
        }
        oxa oxaVar = (oxa) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = kq7.g1().edit();
        oxaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        pxa.x1 = oxaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            yn9 yn9Var2 = (yn9) this.b.N(i5);
            if (yn9Var2 != null) {
                we9 we9Var = (we9) yn9Var2.a;
                we9Var.setChecked(we9Var.d == oxaVar);
                we9Var.b();
            }
        }
        p0(false);
        yn9 yn9Var3 = (yn9) this.b.N(this.useProxyRow);
        if (yn9Var3 != null) {
            ((lod) yn9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, pxa.x1.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.I.isEmpty()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        this.a.F();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        cx3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        pxa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        e38.e().b(this, e38.L4);
        e38.e().b(this, e38.J4);
        e38.e().b(this, e38.K4);
        e38.f(this.currentAccount).b(this, e38.V1);
        boolean z = false;
        if (kq7.g1().getBoolean("proxy_enabled", false) && !pxa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        p0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.e().n(this, e38.L4);
        e38.e().n(this, e38.J4);
        e38.e().n(this, e38.K4);
        e38.f(this.currentAccount).n(this, e38.V1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ma2 ma2Var = this.a;
        if (ma2Var != null) {
            ma2Var.f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0(boolean z) {
        int i;
        ArrayList arrayList;
        int size;
        int i2;
        ma2 ma2Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || pxa.x1 == null || pxa.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (pxa.W0) {
                i = i3 + 2;
                this.x = i4;
                this.e = i3 + 3;
                this.y = i;
                if (i != -1) {
                    int i5 = this.e;
                    this.e = i5 + 1;
                    this.f = i5;
                } else {
                    this.f = -1;
                }
                int i6 = this.e;
                this.e = i6 + 1;
                this.h = i6;
                arrayList = this.J;
                if (z) {
                    arrayList.clear();
                    arrayList.addAll(pxa.v1);
                    if (this.K) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            oxa oxaVar = (oxa) obj;
                            if (oxaVar.c || oxaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.K = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: te9
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            oxa oxaVar2 = (oxa) obj2;
                            oxa oxaVar3 = (oxa) obj3;
                            oxa oxaVar4 = pxa.x1;
                            long j = oxaVar4 == oxaVar2 ? -200000L : 0L;
                            if (!oxaVar2.d) {
                                j += 100000;
                            }
                            long j2 = oxaVar4 == oxaVar3 ? -200000L : 0L;
                            if (!oxaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || oxaVar2 == oxaVar4) ? j + oxaVar2.b : pxa.v1.indexOf(oxaVar2) * 10000, (!z3 || oxaVar3 == pxa.x1) ? oxaVar3.b + j2 : pxa.v1.indexOf(oxaVar3) * 10000);
                        }
                    });
                }
                if (arrayList.isEmpty()) {
                    int i8 = this.e;
                    this.n = i8;
                    int size3 = arrayList.size() + i8;
                    this.e = size3;
                    this.r = size3;
                } else {
                    this.n = -1;
                    this.r = -1;
                }
                int i9 = this.e;
                this.proxyAddRow = i9;
                this.e = i9 + 2;
                this.s = i9 + 1;
                if (arrayList.size() < 10) {
                    int i10 = this.e;
                    this.e = i10 + 1;
                    this.H = i10;
                } else {
                    this.H = -1;
                }
                size = arrayList.size();
                for (i2 = 0; i2 < size; i2++) {
                    oxa oxaVar2 = (oxa) arrayList.get(i2);
                    if (!oxaVar2.c && SystemClock.elapsedRealtime() - oxaVar2.e >= 120000) {
                        oxaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(oxaVar2.a, new ue9(oxaVar2, b));
                    }
                }
                if (z || (ma2Var = this.a) == null) {
                }
                ma2Var.f();
                return;
            }
            this.x = -1;
            this.y = -1;
        }
        i = -1;
        if (i != -1) {
        }
        int i62 = this.e;
        this.e = i62 + 1;
        this.h = i62;
        arrayList = this.J;
        if (z) {
        }
        if (arrayList.isEmpty()) {
        }
        int i92 = this.e;
        this.proxyAddRow = i92;
        this.e = i92 + 2;
        this.s = i92 + 1;
        if (arrayList.size() < 10) {
        }
        size = arrayList.size();
        while (i2 < size) {
        }
        if (z) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
