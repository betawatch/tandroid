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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements zr7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public p30 a;
    public lc9 b;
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
        this.F = new ArrayList();
        this.G = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new de0(false));
        this.simpleActionBar.setTitle(of6.M0(2131746315, null));
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 4));
        this.a = new p30(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        lc9 lc9Var = new lc9(context, null);
        this.b = lc9Var;
        lc9Var.y1();
        ((yd3) this.b.getItemAnimator()).C = false;
        ((yd3) this.b.getItemAnimator()).o = j63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new u86(1, false));
        frameLayout.addView(this.b, sye.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new uj4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new m29(this));
        gra z = this.simpleActionBar.z();
        z.b(1, R.drawable.msg_share, null, null, ol.M(54.0f), null).setContentDescription(of6.M0(2131744489, null));
        z.b(0, R.drawable.msg_delete, null, null, ol.M(54.0f), null).setContentDescription(of6.M0(2131751555, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new n38(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vb9 vb9Var;
        kka kkaVar;
        vb9 vb9Var2;
        boolean z = false;
        if (i == ds7.F4) {
            this.b.N(new sw(this, (byte) 15));
            h0(false);
            return;
        }
        if (i == ds7.D4) {
            h0(true);
            return;
        }
        int i3 = ds7.T1;
        ArrayList arrayList = this.G;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (kkaVar = lka.w1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(kkaVar);
                if (indexOf >= 0 && (vb9Var2 = (vb9) this.b.L(indexOf + this.n)) != null) {
                    ((q29) vb9Var2.a).b();
                }
                if (this.c == 3) {
                    h0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != ds7.E4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((kka) objArr[0]);
        if (indexOf2 >= 0 && (vb9Var = (vb9) this.b.L(indexOf2 + this.n)) != null) {
            ((q29) vb9Var.a).b();
        }
        if (!this.H) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                kka kkaVar2 = (kka) obj;
                if (kkaVar2.c || kkaVar2.e == 0) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                this.H = true;
            }
        }
        if (z) {
            return;
        }
        h0(true);
    }

    public final void f0() {
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            lka.i((kka) obj);
        }
        this.d = false;
        ds7 e = ds7.e();
        int i2 = ds7.D4;
        e.n(this, i2);
        ds7.e().k(i2, new Object[0]);
        ds7.e().b(this, i2);
        h0(true);
        p30 p30Var = this.a;
        if (p30Var != null) {
            p30Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void g0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (lka.w1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new y29());
                    return;
                }
                lka.w1 = (kka) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = yg7.e1().edit();
                    lka.w1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            h0(true);
            yg7.e1();
            ((tqb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = yg7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, lka.w1.a);
            ds7 e = ds7.e();
            int i3 = ds7.D4;
            e.n(this, i3);
            ds7.e().k(i3, new Object[0]);
            ds7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                vb9 vb9Var = (vb9) this.b.L(i4);
                if (vb9Var != null) {
                    ((q29) vb9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !lka.V0;
            lka.V0 = z;
            ((tqb) view).setChecked(z);
            lka.x();
            h0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new y29());
                return;
            }
            if (i == this.E) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = of6.M0(2131751536, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.U = M0;
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                pdVar.S = of6.M0(2131751466, null);
                alertDialog$Builder.j(of6.M0(2131751555, null), new m29(this));
                showDialog(pdVar);
                TextView textView = (TextView) pdVar.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.F.isEmpty()) {
            this.a.P(i);
            return;
        }
        kka kkaVar = (kka) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = yg7.e1().edit();
        kkaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        lka.w1 = kkaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            vb9 vb9Var2 = (vb9) this.b.L(i5);
            if (vb9Var2 != null) {
                q29 q29Var = (q29) vb9Var2.a;
                q29Var.setChecked(q29Var.d == kkaVar);
                q29Var.b();
            }
        }
        h0(false);
        vb9 vb9Var3 = (vb9) this.b.L(this.useProxyRow);
        if (vb9Var3 != null) {
            ((tqb) vb9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, lka.w1.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 262156, new Class[]{q29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (vub) null, wtb.s6));
        arrayList.add(new wub(this.b, 262156, new Class[]{q29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (vub) null, wtb.z6));
        arrayList.add(new wub(this.b, 262156, new Class[]{q29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (vub) null, wtb.w6));
        arrayList.add(new wub(this.b, 262156, new Class[]{q29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
        return arrayList;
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
    public final void h0(boolean z) {
        int i;
        ArrayList arrayList;
        int size;
        int i2;
        p30 p30Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || lka.w1 == null || lka.u1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (lka.V0) {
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
                arrayList = this.G;
                if (z) {
                    arrayList.clear();
                    arrayList.addAll(lka.u1);
                    if (this.H) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            kka kkaVar = (kka) obj;
                            if (kkaVar.c || kkaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.H = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: n29
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            kka kkaVar2 = (kka) obj2;
                            kka kkaVar3 = (kka) obj3;
                            kka kkaVar4 = lka.w1;
                            long j = kkaVar4 == kkaVar2 ? -200000L : 0L;
                            if (!kkaVar2.d) {
                                j += 100000;
                            }
                            long j2 = kkaVar4 == kkaVar3 ? -200000L : 0L;
                            if (!kkaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || kkaVar2 == kkaVar4) ? j + kkaVar2.b : lka.u1.indexOf(kkaVar2) * 10000, (!z3 || kkaVar3 == lka.w1) ? kkaVar3.b + j2 : lka.u1.indexOf(kkaVar3) * 10000);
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
                    this.E = i10;
                } else {
                    this.E = -1;
                }
                size = arrayList.size();
                for (i2 = 0; i2 < size; i2++) {
                    kka kkaVar2 = (kka) arrayList.get(i2);
                    if (!kkaVar2.c && SystemClock.elapsedRealtime() - kkaVar2.e >= 120000) {
                        kkaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(kkaVar2.a, new o29(kkaVar2, b));
                    }
                }
                if (z || (p30Var = this.a) == null) {
                }
                p30Var.f();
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
        arrayList = this.G;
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
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.F.isEmpty()) {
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
        ms3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        lka.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        ds7.e().b(this, ds7.F4);
        ds7.e().b(this, ds7.D4);
        ds7.e().b(this, ds7.E4);
        ds7.f(this.currentAccount).b(this, ds7.T1);
        boolean z = false;
        if (yg7.e1().getBoolean("proxy_enabled", false) && !lka.u1.isEmpty()) {
            z = true;
        }
        this.d = z;
        h0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.e().n(this, ds7.F4);
        ds7.e().n(this, ds7.D4);
        ds7.e().n(this, ds7.E4);
        ds7.f(this.currentAccount).n(this, ds7.T1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        p30 p30Var = this.a;
        if (p30Var != null) {
            p30Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
