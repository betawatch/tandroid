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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements ut7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public v30 a;
    public ce9 b;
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
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new je0(false));
        this.simpleActionBar.setTitle(fg6.M0(2131746276, null));
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 4));
        this.a = new v30(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        ((ee3) this.b.getItemAnimator()).C = false;
        ((ee3) this.b.getItemAnimator()).o = n63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new l96(1, false));
        frameLayout.addView(this.b, n0f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new hk4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new e49(this));
        gta A = this.simpleActionBar.A();
        A.b(1, R.drawable.msg_share, null, null, ul.M(54.0f), null).setContentDescription(fg6.M0(2131744445, null));
        A.b(0, R.drawable.msg_delete, null, null, ul.M(54.0f), null).setContentDescription(fg6.M0(2131751556, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new d58(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        md9 md9Var;
        ema emaVar;
        md9 md9Var2;
        boolean z = false;
        if (i == yt7.H4) {
            this.b.N(new yw(this, (byte) 15));
            h0(false);
            return;
        }
        if (i == yt7.F4) {
            h0(true);
            return;
        }
        int i3 = yt7.V1;
        ArrayList arrayList = this.G;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (emaVar = fma.w1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(emaVar);
                if (indexOf >= 0 && (md9Var2 = (md9) this.b.L(indexOf + this.n)) != null) {
                    ((i49) md9Var2.a).b();
                }
                if (this.c == 3) {
                    h0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != yt7.G4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((ema) objArr[0]);
        if (indexOf2 >= 0 && (md9Var = (md9) this.b.L(indexOf2 + this.n)) != null) {
            ((i49) md9Var.a).b();
        }
        if (!this.H) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                ema emaVar2 = (ema) obj;
                if (emaVar2.c || emaVar2.e == 0) {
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
            fma.i((ema) obj);
        }
        this.d = false;
        yt7 e = yt7.e();
        int i2 = yt7.F4;
        e.n(this, i2);
        yt7.e().k(i2, new Object[0]);
        yt7.e().b(this, i2);
        h0(true);
        v30 v30Var = this.a;
        if (v30Var != null) {
            v30Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void g0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (fma.w1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new q49());
                    return;
                }
                fma.w1 = (ema) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    fma.w1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            h0(true);
            qh7.e1();
            ((osb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = qh7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, fma.w1.a);
            yt7 e = yt7.e();
            int i3 = yt7.F4;
            e.n(this, i3);
            yt7.e().k(i3, new Object[0]);
            yt7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                md9 md9Var = (md9) this.b.L(i4);
                if (md9Var != null) {
                    ((i49) md9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !fma.V0;
            fma.V0 = z;
            ((osb) view).setChecked(z);
            fma.x();
            h0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new q49());
                return;
            }
            if (i == this.E) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fg6.M0(2131751537, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.U = M0;
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                wdVar.S = fg6.M0(2131751467, null);
                alertDialog$Builder.j(fg6.M0(2131751556, null), new e49(this));
                showDialog(wdVar);
                TextView textView = (TextView) wdVar.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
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
        ema emaVar = (ema) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = qh7.e1().edit();
        emaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        fma.w1 = emaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            md9 md9Var2 = (md9) this.b.L(i5);
            if (md9Var2 != null) {
                i49 i49Var = (i49) md9Var2.a;
                i49Var.setChecked(i49Var.d == emaVar);
                i49Var.b();
            }
        }
        h0(false);
        md9 md9Var3 = (md9) this.b.L(this.useProxyRow);
        if (md9Var3 != null) {
            ((osb) md9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, fma.w1.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.b, 262156, new Class[]{i49.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rwb) null, svb.s6));
        arrayList.add(new swb(this.b, 262156, new Class[]{i49.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rwb) null, svb.z6));
        arrayList.add(new swb(this.b, 262156, new Class[]{i49.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rwb) null, svb.w6));
        arrayList.add(new swb(this.b, 262156, new Class[]{i49.class}, new String[]{"valueTextView"}, (Drawable[]) null, (rwb) null, svb.p7));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.M6));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.N6));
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
        v30 v30Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || fma.w1 == null || fma.u1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (fma.V0) {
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
                    arrayList.addAll(fma.u1);
                    if (this.H) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            ema emaVar = (ema) obj;
                            if (emaVar.c || emaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.H = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: f49
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            ema emaVar2 = (ema) obj2;
                            ema emaVar3 = (ema) obj3;
                            ema emaVar4 = fma.w1;
                            long j = emaVar4 == emaVar2 ? -200000L : 0L;
                            if (!emaVar2.d) {
                                j += 100000;
                            }
                            long j2 = emaVar4 == emaVar3 ? -200000L : 0L;
                            if (!emaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || emaVar2 == emaVar4) ? j + emaVar2.b : fma.u1.indexOf(emaVar2) * 10000, (!z3 || emaVar3 == fma.w1) ? emaVar3.b + j2 : fma.u1.indexOf(emaVar3) * 10000);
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
                    ema emaVar2 = (ema) arrayList.get(i2);
                    if (!emaVar2.c && SystemClock.elapsedRealtime() - emaVar2.e >= 120000) {
                        emaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(emaVar2.a, new g49(emaVar2, b));
                    }
                }
                if (z || (v30Var = this.a) == null) {
                }
                v30Var.f();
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
        ss3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        fma.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        yt7.e().b(this, yt7.H4);
        yt7.e().b(this, yt7.F4);
        yt7.e().b(this, yt7.G4);
        yt7.f(this.currentAccount).b(this, yt7.V1);
        boolean z = false;
        if (qh7.e1().getBoolean("proxy_enabled", false) && !fma.u1.isEmpty()) {
            z = true;
        }
        this.d = z;
        h0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.e().n(this, yt7.H4);
        yt7.e().n(this, yt7.F4);
        yt7.e().n(this, yt7.G4);
        yt7.f(this.currentAccount).n(this, yt7.V1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        v30 v30Var = this.a;
        if (v30Var != null) {
            v30Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
