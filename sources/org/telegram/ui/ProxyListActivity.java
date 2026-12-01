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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements jr7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public c30 a;
    public tb9 b;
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
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.A6));
        hashSet.add(Integer.valueOf(ctb.I6));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setTitle(ve6.M0(2131746320, null));
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 4));
        this.a = new c30(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        tb9 tb9Var = new tb9(context, null);
        this.b = tb9Var;
        tb9Var.x1();
        ((fd3) this.b.getItemAnimator()).C = false;
        ((fd3) this.b.getItemAnimator()).o = q53.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new b86(1, false));
        frameLayout.addView(this.b, uxe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new bj4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new v19(this));
        qqa A = this.simpleActionBar.A();
        A.b(1, R.drawable.msg_share, null, null, gl.M(54.0f), null).setContentDescription(ve6.M0(2131744495, null));
        A.b(0, R.drawable.msg_delete, null, null, gl.M(54.0f), null).setContentDescription(ve6.M0(2131751555, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new x28(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        db9 db9Var;
        uja ujaVar;
        db9 db9Var2;
        boolean z = false;
        if (i == nr7.F4) {
            this.b.N(new fw(this, (byte) 15));
            g0(false);
            return;
        }
        if (i == nr7.D4) {
            g0(true);
            return;
        }
        int i3 = nr7.T1;
        ArrayList arrayList = this.G;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (ujaVar = vja.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(ujaVar);
                if (indexOf >= 0 && (db9Var2 = (db9) this.b.L(indexOf + this.n)) != null) {
                    ((z19) db9Var2.a).b();
                }
                if (this.c == 3) {
                    g0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != nr7.E4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((uja) objArr[0]);
        if (indexOf2 >= 0 && (db9Var = (db9) this.b.L(indexOf2 + this.n)) != null) {
            ((z19) db9Var.a).b();
        }
        if (!this.H) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                uja ujaVar2 = (uja) obj;
                if (ujaVar2.c || ujaVar2.e == 0) {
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
        g0(true);
    }

    public final void e0() {
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vja.i((uja) obj);
        }
        this.d = false;
        nr7 e = nr7.e();
        int i2 = nr7.D4;
        e.n(this, i2);
        nr7.e().k(i2, new Object[0]);
        nr7.e().b(this, i2);
        g0(true);
        c30 c30Var = this.a;
        if (c30Var != null) {
            c30Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void f0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (vja.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new h29());
                    return;
                }
                vja.x1 = (uja) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    vja.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            g0(true);
            fg7.e1();
            ((zpb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = fg7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, vja.x1.a);
            nr7 e = nr7.e();
            int i3 = nr7.D4;
            e.n(this, i3);
            nr7.e().k(i3, new Object[0]);
            nr7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                db9 db9Var = (db9) this.b.L(i4);
                if (db9Var != null) {
                    ((z19) db9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !vja.W0;
            vja.W0 = z;
            ((zpb) view).setChecked(z);
            vja.x();
            g0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new h29());
                return;
            }
            if (i == this.E) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ve6.M0(2131751536, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                hdVar.S = ve6.M0(2131751466, null);
                alertDialog$Builder.j(ve6.M0(2131751555, null), new v19(this));
                showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    aub.X(textView, ctb.q7, null);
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
        uja ujaVar = (uja) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = fg7.e1().edit();
        ujaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        vja.x1 = ujaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            db9 db9Var2 = (db9) this.b.L(i5);
            if (db9Var2 != null) {
                z19 z19Var = (z19) db9Var2.a;
                z19Var.setChecked(z19Var.d == ujaVar);
                z19Var.b();
            }
        }
        g0(false);
        db9 db9Var3 = (db9) this.b.L(this.useProxyRow);
        if (db9Var3 != null) {
            ((zpb) db9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, vja.x1.a);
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
    public final void g0(boolean z) {
        int i;
        ArrayList arrayList;
        int size;
        int i2;
        c30 c30Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || vja.x1 == null || vja.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (vja.W0) {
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
                    arrayList.addAll(vja.v1);
                    if (this.H) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            uja ujaVar = (uja) obj;
                            if (ujaVar.c || ujaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.H = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: w19
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            uja ujaVar2 = (uja) obj2;
                            uja ujaVar3 = (uja) obj3;
                            uja ujaVar4 = vja.x1;
                            long j = ujaVar4 == ujaVar2 ? -200000L : 0L;
                            if (!ujaVar2.d) {
                                j += 100000;
                            }
                            long j2 = ujaVar4 == ujaVar3 ? -200000L : 0L;
                            if (!ujaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || ujaVar2 == ujaVar4) ? j + ujaVar2.b : vja.v1.indexOf(ujaVar2) * 10000, (!z3 || ujaVar3 == vja.x1) ? ujaVar3.b + j2 : vja.v1.indexOf(ujaVar3) * 10000);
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
                    uja ujaVar2 = (uja) arrayList.get(i2);
                    if (!ujaVar2.c && SystemClock.elapsedRealtime() - ujaVar2.e >= 120000) {
                        ujaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(ujaVar2.a, new x19(ujaVar2, b));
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
    public final tb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.b, 262156, new Class[]{z19.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bub) null, ctb.s6));
        arrayList.add(new cub(this.b, 262156, new Class[]{z19.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bub) null, ctb.z6));
        arrayList.add(new cub(this.b, 262156, new Class[]{z19.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bub) null, ctb.w6));
        arrayList.add(new cub(this.b, 262156, new Class[]{z19.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bub) null, ctb.p7));
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.M6));
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.N6));
        return arrayList;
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
        tr3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        vja.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        nr7.e().b(this, nr7.F4);
        nr7.e().b(this, nr7.D4);
        nr7.e().b(this, nr7.E4);
        nr7.f(this.currentAccount).b(this, nr7.T1);
        boolean z = false;
        if (fg7.e1().getBoolean("proxy_enabled", false) && !vja.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        g0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.e().n(this, nr7.F4);
        nr7.e().n(this, nr7.D4);
        nr7.e().n(this, nr7.E4);
        nr7.f(this.currentAccount).n(this, nr7.T1);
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
