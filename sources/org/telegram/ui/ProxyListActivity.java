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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements ap7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public s20 a;
    public l99 b;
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
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setTitle(sc6.M0(2131746320, null));
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 5));
        this.a = new s20(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.u1();
        ((ic3) this.b.getItemAnimator()).C = false;
        ((ic3) this.b.getItemAnimator()).o = t43.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new a66(1, false));
        frameLayout.addView(this.b, que.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new wh4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new jz8(this));
        coa r = this.simpleActionBar.r();
        r.b(1, R.drawable.msg_share, null, null, gl.M(54.0f), null).setContentDescription(sc6.M0(2131744495, null));
        r.b(0, R.drawable.msg_delete, null, null, gl.M(54.0f), null).setContentDescription(sc6.M0(2131751555, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new n08(this, context, (byte) 1));
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            kha.i((jha) obj);
        }
        this.d = false;
        ep7 e = ep7.e();
        int i2 = ep7.D4;
        e.n(this, i2);
        ep7.e().k(i2, new Object[0]);
        ep7.e().b(this, i2);
        f0(true);
        s20 s20Var = this.a;
        if (s20Var != null) {
            s20Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        v89 v89Var;
        jha jhaVar;
        v89 v89Var2;
        boolean z = false;
        if (i == ep7.F4) {
            this.b.N(new gw(this, (byte) 15));
            f0(false);
            return;
        }
        if (i == ep7.D4) {
            f0(true);
            return;
        }
        int i3 = ep7.T1;
        ArrayList arrayList = this.G;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (jhaVar = kha.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(jhaVar);
                if (indexOf >= 0 && (v89Var2 = (v89) this.b.L(indexOf + this.n)) != null) {
                    ((nz8) v89Var2.a).b();
                }
                if (this.c == 3) {
                    f0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != ep7.E4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((jha) objArr[0]);
        if (indexOf2 >= 0 && (v89Var = (v89) this.b.L(indexOf2 + this.n)) != null) {
            ((nz8) v89Var.a).b();
        }
        if (!this.H) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                jha jhaVar2 = (jha) obj;
                if (jhaVar2.c || jhaVar2.e == 0) {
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
        f0(true);
    }

    public final void e0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (kha.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new vz8());
                    return;
                }
                kha.x1 = (jha) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = ce7.e1().edit();
                    kha.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            f0(true);
            ce7.e1();
            ((lnb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = ce7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, kha.x1.a);
            ep7 e = ep7.e();
            int i3 = ep7.D4;
            e.n(this, i3);
            ep7.e().k(i3, new Object[0]);
            ep7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                v89 v89Var = (v89) this.b.L(i4);
                if (v89Var != null) {
                    ((nz8) v89Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !kha.W0;
            kha.W0 = z;
            ((lnb) view).setChecked(z);
            kha.x();
            f0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new vz8());
                return;
            }
            if (i == this.E) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = sc6.M0(2131751536, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                hdVar.S = sc6.M0(2131751466, null);
                alertDialog$Builder.j(sc6.M0(2131751555, null), new jz8(this));
                showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, null);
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
        jha jhaVar = (jha) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = ce7.e1().edit();
        jhaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        kha.x1 = jhaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            v89 v89Var2 = (v89) this.b.L(i5);
            if (v89Var2 != null) {
                nz8 nz8Var = (nz8) v89Var2.a;
                nz8Var.setChecked(nz8Var.d == jhaVar);
                nz8Var.b();
            }
        }
        f0(false);
        v89 v89Var3 = (v89) this.b.L(this.useProxyRow);
        if (v89Var3 != null) {
            ((lnb) v89Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, kha.x1.a);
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
    public final void f0(boolean z) {
        int i;
        ArrayList arrayList;
        int size;
        int i2;
        s20 s20Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || kha.x1 == null || kha.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (kha.W0) {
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
                    arrayList.addAll(kha.v1);
                    if (this.H) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            jha jhaVar = (jha) obj;
                            if (jhaVar.c || jhaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.H = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: kz8
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            jha jhaVar2 = (jha) obj2;
                            jha jhaVar3 = (jha) obj3;
                            jha jhaVar4 = kha.x1;
                            long j = jhaVar4 == jhaVar2 ? -200000L : 0L;
                            if (!jhaVar2.d) {
                                j += 100000;
                            }
                            long j2 = jhaVar4 == jhaVar3 ? -200000L : 0L;
                            if (!jhaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || jhaVar2 == jhaVar4) ? j + jhaVar2.b : kha.v1.indexOf(jhaVar2) * 10000, (!z3 || jhaVar3 == kha.x1) ? jhaVar3.b + j2 : kha.v1.indexOf(jhaVar3) * 10000);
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
                    jha jhaVar2 = (jha) arrayList.get(i2);
                    if (!jhaVar2.c && SystemClock.elapsedRealtime() - jhaVar2.e >= 120000) {
                        jhaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(jhaVar2.a, new lz8(jhaVar2, b));
                    }
                }
                if (z || (s20Var = this.a) == null) {
                }
                s20Var.f();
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
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.b, 262156, new Class[]{nz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (orb) null, pqb.s6));
        arrayList.add(new prb(this.b, 262156, new Class[]{nz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (orb) null, pqb.z6));
        arrayList.add(new prb(this.b, 262156, new Class[]{nz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (orb) null, pqb.w6));
        arrayList.add(new prb(this.b, 262156, new Class[]{nz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (orb) null, pqb.p7));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.M6));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.N6));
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
        vq3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        kha.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        ep7.e().b(this, ep7.F4);
        ep7.e().b(this, ep7.D4);
        ep7.e().b(this, ep7.E4);
        ep7.f(this.currentAccount).b(this, ep7.T1);
        boolean z = false;
        if (ce7.e1().getBoolean("proxy_enabled", false) && !kha.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        f0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.e().n(this, ep7.F4);
        ep7.e().n(this, ep7.D4);
        ep7.e().n(this, ep7.E4);
        ep7.f(this.currentAccount).n(this, ep7.T1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.a;
        if (s20Var != null) {
            s20Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
