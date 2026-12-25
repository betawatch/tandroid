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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements r28 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public ra2 a;
    public un9 b;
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
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setTitle(uo6.M0(2131746165, null));
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 4));
        this.a = new ra2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        ((rh3) this.b.getItemAnimator()).C = false;
        ((rh3) this.b.getItemAnimator()).o = k93.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new bi6(1, false));
        frameLayout.addView(this.b, eff.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new cp4(this, (byte) 29));
        this.b.setOnItemLongClickListener(new wd9(this));
        b4b C = this.simpleActionBar.C();
        C.b(1, R.drawable.msg_share, null, null, cn.M(54.0f), null).setContentDescription(uo6.M0(2131744299, null));
        C.b(0, R.drawable.msg_delete, null, null, cn.M(54.0f), null).setContentDescription(uo6.M0(2131751521, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new je8(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        en9 en9Var;
        wwa wwaVar;
        en9 en9Var2;
        boolean z = false;
        if (i == v28.L4) {
            this.b.P(new gy(this, (byte) 15));
            o0(false);
            return;
        }
        if (i == v28.J4) {
            o0(true);
            return;
        }
        int i3 = v28.V1;
        ArrayList arrayList = this.J;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (wwaVar = xwa.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(wwaVar);
                if (indexOf >= 0 && (en9Var2 = (en9) this.b.N(indexOf + this.n)) != null) {
                    ((ae9) en9Var2.a).b();
                }
                if (this.c == 3) {
                    o0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != v28.K4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((wwa) objArr[0]);
        if (indexOf2 >= 0 && (en9Var = (en9) this.b.N(indexOf2 + this.n)) != null) {
            ((ae9) en9Var.a).b();
        }
        if (!this.K) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                wwa wwaVar2 = (wwa) obj;
                if (wwaVar2.c || wwaVar2.e == 0) {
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
        o0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 262156, new Class[]{ae9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (g8c) null, d7c.m6));
        arrayList.add(new h8c(this.b, 262156, new Class[]{ae9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (g8c) null, d7c.t6));
        arrayList.add(new h8c(this.b, 262156, new Class[]{ae9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (g8c) null, d7c.q6));
        arrayList.add(new h8c(this.b, 262156, new Class[]{ae9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (g8c) null, d7c.j7));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.H6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xwa.i((wwa) obj);
        }
        this.d = false;
        v28 e = v28.e();
        int i2 = v28.J4;
        e.n(this, i2);
        v28.e().k(i2, new Object[0]);
        v28.e().b(this, i2);
        o0(true);
        ra2 ra2Var = this.a;
        if (ra2Var != null) {
            ra2Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void n0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (xwa.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new he9());
                    return;
                }
                xwa.x1 = (wwa) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = cq7.g1().edit();
                    xwa.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            o0(true);
            cq7.g1();
            ((a4c) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = cq7.g1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, xwa.x1.a);
            v28 e = v28.e();
            int i3 = v28.J4;
            e.n(this, i3);
            v28.e().k(i3, new Object[0]);
            v28.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                en9 en9Var = (en9) this.b.N(i4);
                if (en9Var != null) {
                    ((ae9) en9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !xwa.W0;
            xwa.W0 = z;
            ((a4c) view).setChecked(z);
            xwa.z();
            o0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new he9());
                return;
            }
            if (i == this.H) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = uo6.M0(2131751502, null);
                ef efVar = alertDialog$Builder.a;
                efVar.X = M0;
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                efVar.V = uo6.M0(2131751432, null);
                alertDialog$Builder.j(uo6.M0(2131751521, null), new wd9(this));
                showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, null);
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
        wwa wwaVar = (wwa) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = cq7.g1().edit();
        wwaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        xwa.x1 = wwaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            en9 en9Var2 = (en9) this.b.N(i5);
            if (en9Var2 != null) {
                ae9 ae9Var = (ae9) en9Var2.a;
                ae9Var.setChecked(ae9Var.d == wwaVar);
                ae9Var.b();
            }
        }
        o0(false);
        en9 en9Var3 = (en9) this.b.N(this.useProxyRow);
        if (en9Var3 != null) {
            ((a4c) en9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, xwa.x1.a);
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
    public final void o0(boolean z) {
        int i;
        ArrayList arrayList;
        int size;
        int i2;
        ra2 ra2Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || xwa.x1 == null || xwa.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (xwa.W0) {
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
                    arrayList.addAll(xwa.v1);
                    if (this.K) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            wwa wwaVar = (wwa) obj;
                            if (wwaVar.c || wwaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.K = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: xd9
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            wwa wwaVar2 = (wwa) obj2;
                            wwa wwaVar3 = (wwa) obj3;
                            wwa wwaVar4 = xwa.x1;
                            long j = wwaVar4 == wwaVar2 ? -200000L : 0L;
                            if (!wwaVar2.d) {
                                j += 100000;
                            }
                            long j2 = wwaVar4 == wwaVar3 ? -200000L : 0L;
                            if (!wwaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || wwaVar2 == wwaVar4) ? j + wwaVar2.b : xwa.v1.indexOf(wwaVar2) * 10000, (!z3 || wwaVar3 == xwa.x1) ? wwaVar3.b + j2 : xwa.v1.indexOf(wwaVar3) * 10000);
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
                    wwa wwaVar2 = (wwa) arrayList.get(i2);
                    if (!wwaVar2.c && SystemClock.elapsedRealtime() - wwaVar2.e >= 120000) {
                        wwaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(wwaVar2.a, new yd9(wwaVar2, b));
                    }
                }
                if (z || (ra2Var = this.a) == null) {
                }
                ra2Var.f();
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
        gx3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        xwa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        v28.e().b(this, v28.L4);
        v28.e().b(this, v28.J4);
        v28.e().b(this, v28.K4);
        v28.f(this.currentAccount).b(this, v28.V1);
        boolean z = false;
        if (cq7.g1().getBoolean("proxy_enabled", false) && !xwa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        o0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.e().n(this, v28.L4);
        v28.e().n(this, v28.J4);
        v28.e().n(this, v28.K4);
        v28.f(this.currentAccount).n(this, v28.V1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ra2 ra2Var = this.a;
        if (ra2Var != null) {
            ra2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
