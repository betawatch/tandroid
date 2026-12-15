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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements nv7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public t82 a;
    public dg9 b;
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
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.V6));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.u6));
        hashSet.add(Integer.valueOf(cyb.C6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setTitle(hi6.M0(2131746243, null));
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 4));
        this.a = new t82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        dg9 dg9Var = new dg9(context, null);
        this.b = dg9Var;
        dg9Var.y1();
        ((ve3) this.b.getItemAnimator()).C = false;
        ((ve3) this.b.getItemAnimator()).o = f73.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new nb6(1, false));
        frameLayout.addView(this.b, h3f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new zk4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new i69(this));
        hva A = this.simpleActionBar.A();
        A.b(1, R.drawable.msg_share, null, null, bm.M(54.0f), null).setContentDescription(hi6.M0(2131744406, null));
        A.b(0, R.drawable.msg_delete, null, null, bm.M(54.0f), null).setContentDescription(hi6.M0(2131751557, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new d78(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nf9 nf9Var;
        foa foaVar;
        nf9 nf9Var2;
        boolean z = false;
        if (i == rv7.H4) {
            this.b.O(new dx(this, (byte) 15));
            i0(false);
            return;
        }
        if (i == rv7.F4) {
            i0(true);
            return;
        }
        int i3 = rv7.V1;
        ArrayList arrayList = this.G;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (foaVar = goa.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(foaVar);
                if (indexOf >= 0 && (nf9Var2 = (nf9) this.b.M(indexOf + this.n)) != null) {
                    ((m69) nf9Var2.a).b();
                }
                if (this.c == 3) {
                    i0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != rv7.G4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((foa) objArr[0]);
        if (indexOf2 >= 0 && (nf9Var = (nf9) this.b.M(indexOf2 + this.n)) != null) {
            ((m69) nf9Var.a).b();
        }
        if (!this.H) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                foa foaVar2 = (foa) obj;
                if (foaVar2.c || foaVar2.e == 0) {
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
        i0(true);
    }

    public final void g0() {
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            goa.i((foa) obj);
        }
        this.d = false;
        rv7 e = rv7.e();
        int i2 = rv7.F4;
        e.n(this, i2);
        rv7.e().k(i2, new Object[0]);
        rv7.e().b(this, i2);
        i0(true);
        t82 t82Var = this.a;
        if (t82Var != null) {
            t82Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.b, 262156, new Class[]{m69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (fzb) null, cyb.m6));
        arrayList.add(new gzb(this.b, 262156, new Class[]{m69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (fzb) null, cyb.t6));
        arrayList.add(new gzb(this.b, 262156, new Class[]{m69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (fzb) null, cyb.q6));
        arrayList.add(new gzb(this.b, 262156, new Class[]{m69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (fzb) null, cyb.j7));
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.G6));
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, cyb.H6));
        return arrayList;
    }

    public final void h0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (goa.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new t69());
                    return;
                }
                goa.x1 = (foa) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = lj7.e1().edit();
                    goa.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            i0(true);
            lj7.e1();
            ((avb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = lj7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, goa.x1.a);
            rv7 e = rv7.e();
            int i3 = rv7.F4;
            e.n(this, i3);
            rv7.e().k(i3, new Object[0]);
            rv7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                nf9 nf9Var = (nf9) this.b.M(i4);
                if (nf9Var != null) {
                    ((m69) nf9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !goa.W0;
            goa.W0 = z;
            ((avb) view).setChecked(z);
            goa.x();
            i0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new t69());
                return;
            }
            if (i == this.E) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = hi6.M0(2131751538, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                deVar.S = hi6.M0(2131751468, null);
                alertDialog$Builder.j(hi6.M0(2131751557, null), new i69(this));
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    ezb.X(textView, cyb.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.F.isEmpty()) {
            this.a.N(i);
            return;
        }
        foa foaVar = (foa) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = lj7.e1().edit();
        foaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        goa.x1 = foaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            nf9 nf9Var2 = (nf9) this.b.M(i5);
            if (nf9Var2 != null) {
                m69 m69Var = (m69) nf9Var2.a;
                m69Var.setChecked(m69Var.d == foaVar);
                m69Var.b();
            }
        }
        i0(false);
        nf9 nf9Var3 = (nf9) this.b.M(this.useProxyRow);
        if (nf9Var3 != null) {
            ((avb) nf9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, goa.x1.a);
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
    public final void i0(boolean z) {
        int i;
        ArrayList arrayList;
        int size;
        int i2;
        t82 t82Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || goa.x1 == null || goa.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (goa.W0) {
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
                    arrayList.addAll(goa.v1);
                    if (this.H) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            foa foaVar = (foa) obj;
                            if (foaVar.c || foaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.H = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: j69
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            foa foaVar2 = (foa) obj2;
                            foa foaVar3 = (foa) obj3;
                            foa foaVar4 = goa.x1;
                            long j = foaVar4 == foaVar2 ? -200000L : 0L;
                            if (!foaVar2.d) {
                                j += 100000;
                            }
                            long j2 = foaVar4 == foaVar3 ? -200000L : 0L;
                            if (!foaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || foaVar2 == foaVar4) ? j + foaVar2.b : goa.v1.indexOf(foaVar2) * 10000, (!z3 || foaVar3 == goa.x1) ? foaVar3.b + j2 : goa.v1.indexOf(foaVar3) * 10000);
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
                    foa foaVar2 = (foa) arrayList.get(i2);
                    if (!foaVar2.c && SystemClock.elapsedRealtime() - foaVar2.e >= 120000) {
                        foaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(foaVar2.a, new k69(foaVar2, b));
                    }
                }
                if (z || (t82Var = this.a) == null) {
                }
                t82Var.f();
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
        kt3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        goa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        rv7.e().b(this, rv7.H4);
        rv7.e().b(this, rv7.F4);
        rv7.e().b(this, rv7.G4);
        rv7.f(this.currentAccount).b(this, rv7.V1);
        boolean z = false;
        if (lj7.e1().getBoolean("proxy_enabled", false) && !goa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        i0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rv7.e().n(this, rv7.H4);
        rv7.e().n(this, rv7.F4);
        rv7.e().n(this, rv7.G4);
        rv7.f(this.currentAccount).n(this, rv7.V1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.a;
        if (t82Var != null) {
            t82Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
