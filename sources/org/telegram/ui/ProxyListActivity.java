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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements kr7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public c30 a;
    public ub9 b;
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
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.A6));
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setTitle(ue6.M0(2131746318, null));
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 4));
        this.a = new c30(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ub9 ub9Var = new ub9(context, null);
        this.b = ub9Var;
        ub9Var.x1();
        ((fd3) this.b.getItemAnimator()).C = false;
        ((fd3) this.b.getItemAnimator()).o = q53.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new a86(1, false));
        frameLayout.addView(this.b, vxe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new aj4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new w19(this));
        rqa A = this.simpleActionBar.A();
        A.b(1, R.drawable.msg_share, null, null, gl.M(54.0f), null).setContentDescription(ue6.M0(2131744493, null));
        A.b(0, R.drawable.msg_delete, null, null, gl.M(54.0f), null).setContentDescription(ue6.M0(2131751555, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y28(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        eb9 eb9Var;
        vja vjaVar;
        eb9 eb9Var2;
        boolean z = false;
        if (i == or7.F4) {
            this.b.N(new fw(this, (byte) 15));
            h0(false);
            return;
        }
        if (i == or7.D4) {
            h0(true);
            return;
        }
        int i3 = or7.T1;
        ArrayList arrayList = this.G;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (vjaVar = wja.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(vjaVar);
                if (indexOf >= 0 && (eb9Var2 = (eb9) this.b.L(indexOf + this.n)) != null) {
                    ((a29) eb9Var2.a).b();
                }
                if (this.c == 3) {
                    h0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != or7.E4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((vja) objArr[0]);
        if (indexOf2 >= 0 && (eb9Var = (eb9) this.b.L(indexOf2 + this.n)) != null) {
            ((a29) eb9Var.a).b();
        }
        if (!this.H) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                vja vjaVar2 = (vja) obj;
                if (vjaVar2.c || vjaVar2.e == 0) {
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
            wja.i((vja) obj);
        }
        this.d = false;
        or7 e = or7.e();
        int i2 = or7.D4;
        e.n(this, i2);
        or7.e().k(i2, new Object[0]);
        or7.e().b(this, i2);
        h0(true);
        c30 c30Var = this.a;
        if (c30Var != null) {
            c30Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void g0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (wja.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new i29());
                    return;
                }
                wja.x1 = (vja) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    wja.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            h0(true);
            fg7.e1();
            ((bqb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = fg7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, wja.x1.a);
            or7 e = or7.e();
            int i3 = or7.D4;
            e.n(this, i3);
            or7.e().k(i3, new Object[0]);
            or7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                eb9 eb9Var = (eb9) this.b.L(i4);
                if (eb9Var != null) {
                    ((a29) eb9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !wja.W0;
            wja.W0 = z;
            ((bqb) view).setChecked(z);
            wja.x();
            h0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new i29());
                return;
            }
            if (i == this.E) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ue6.M0(2131751536, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                hdVar.S = ue6.M0(2131751466, null);
                alertDialog$Builder.j(ue6.M0(2131751555, null), new w19(this));
                showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    cub.X(textView, etb.q7, null);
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
        vja vjaVar = (vja) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = fg7.e1().edit();
        vjaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        wja.x1 = vjaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            eb9 eb9Var2 = (eb9) this.b.L(i5);
            if (eb9Var2 != null) {
                a29 a29Var = (a29) eb9Var2.a;
                a29Var.setChecked(a29Var.d == vjaVar);
                a29Var.b();
            }
        }
        h0(false);
        eb9 eb9Var3 = (eb9) this.b.L(this.useProxyRow);
        if (eb9Var3 != null) {
            ((bqb) eb9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, wja.x1.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.b, 262156, new Class[]{a29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dub) null, etb.s6));
        arrayList.add(new eub(this.b, 262156, new Class[]{a29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dub) null, etb.z6));
        arrayList.add(new eub(this.b, 262156, new Class[]{a29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dub) null, etb.w6));
        arrayList.add(new eub(this.b, 262156, new Class[]{a29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dub) null, etb.p7));
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.M6));
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.N6));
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
        c30 c30Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || wja.x1 == null || wja.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (wja.W0) {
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
                    arrayList.addAll(wja.v1);
                    if (this.H) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            vja vjaVar = (vja) obj;
                            if (vjaVar.c || vjaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.H = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: x19
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            vja vjaVar2 = (vja) obj2;
                            vja vjaVar3 = (vja) obj3;
                            vja vjaVar4 = wja.x1;
                            long j = vjaVar4 == vjaVar2 ? -200000L : 0L;
                            if (!vjaVar2.d) {
                                j += 100000;
                            }
                            long j2 = vjaVar4 == vjaVar3 ? -200000L : 0L;
                            if (!vjaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || vjaVar2 == vjaVar4) ? j + vjaVar2.b : wja.v1.indexOf(vjaVar2) * 10000, (!z3 || vjaVar3 == wja.x1) ? vjaVar3.b + j2 : wja.v1.indexOf(vjaVar3) * 10000);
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
                    vja vjaVar2 = (vja) arrayList.get(i2);
                    if (!vjaVar2.c && SystemClock.elapsedRealtime() - vjaVar2.e >= 120000) {
                        vjaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(vjaVar2.a, new y19(vjaVar2, b));
                    }
                }
                if (z || (c30Var = this.a) == null) {
                }
                c30Var.f();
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
        sr3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        wja.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        or7.e().b(this, or7.F4);
        or7.e().b(this, or7.D4);
        or7.e().b(this, or7.E4);
        or7.f(this.currentAccount).b(this, or7.T1);
        boolean z = false;
        if (fg7.e1().getBoolean("proxy_enabled", false) && !wja.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        h0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.e().n(this, or7.F4);
        or7.e().n(this, or7.D4);
        or7.e().n(this, or7.E4);
        or7.f(this.currentAccount).n(this, or7.T1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        c30 c30Var = this.a;
        if (c30Var != null) {
            c30Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
