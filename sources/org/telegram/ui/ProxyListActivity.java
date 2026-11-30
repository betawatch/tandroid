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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements hq7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public s20 a;
    public ra9 b;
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
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setTitle(xd6.M0(2131746320, null));
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 5));
        this.a = new s20(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        ((lc3) this.b.getItemAnimator()).C = false;
        ((lc3) this.b.getItemAnimator()).o = v43.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new e76(1, false));
        frameLayout.addView(this.b, rwe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new di4(this, (byte) 27));
        this.b.setOnItemLongClickListener(new s09(this));
        jpa r = this.simpleActionBar.r();
        r.b(1, R.drawable.msg_share, null, null, hl.M(54.0f), null).setContentDescription(xd6.M0(2131744495, null));
        r.b(0, R.drawable.msg_delete, null, null, hl.M(54.0f), null).setContentDescription(xd6.M0(2131751555, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u18(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ba9 ba9Var;
        pia piaVar;
        ba9 ba9Var2;
        boolean z = false;
        if (i == lq7.F4) {
            this.b.N(new gw(this, (byte) 15));
            g0(false);
            return;
        }
        if (i == lq7.D4) {
            g0(true);
            return;
        }
        int i3 = lq7.T1;
        ArrayList arrayList = this.G;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (piaVar = qia.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(piaVar);
                if (indexOf >= 0 && (ba9Var2 = (ba9) this.b.L(indexOf + this.n)) != null) {
                    ((w09) ba9Var2.a).b();
                }
                if (this.c == 3) {
                    g0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != lq7.E4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((pia) objArr[0]);
        if (indexOf2 >= 0 && (ba9Var = (ba9) this.b.L(indexOf2 + this.n)) != null) {
            ((w09) ba9Var.a).b();
        }
        if (!this.H) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                pia piaVar2 = (pia) obj;
                if (piaVar2.c || piaVar2.e == 0) {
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
            qia.i((pia) obj);
        }
        this.d = false;
        lq7 e = lq7.e();
        int i2 = lq7.D4;
        e.n(this, i2);
        lq7.e().k(i2, new Object[0]);
        lq7.e().b(this, i2);
        g0(true);
        s20 s20Var = this.a;
        if (s20Var != null) {
            s20Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void f0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (qia.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new e19());
                    return;
                }
                qia.x1 = (pia) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = ef7.e1().edit();
                    qia.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            g0(true);
            ef7.e1();
            ((tob) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = ef7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, qia.x1.a);
            lq7 e = lq7.e();
            int i3 = lq7.D4;
            e.n(this, i3);
            lq7.e().k(i3, new Object[0]);
            lq7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                ba9 ba9Var = (ba9) this.b.L(i4);
                if (ba9Var != null) {
                    ((w09) ba9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !qia.W0;
            qia.W0 = z;
            ((tob) view).setChecked(z);
            qia.x();
            g0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new e19());
                return;
            }
            if (i == this.E) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = xd6.M0(2131751536, null);
                id idVar = alertDialog$Builder.a;
                idVar.U = M0;
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                idVar.S = xd6.M0(2131751466, null);
                alertDialog$Builder.j(xd6.M0(2131751555, null), new s09(this));
                showDialog(idVar);
                TextView textView = (TextView) idVar.c(-1);
                if (textView != null) {
                    vsb.X(textView, xrb.q7, null);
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
        pia piaVar = (pia) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = ef7.e1().edit();
        piaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        qia.x1 = piaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            ba9 ba9Var2 = (ba9) this.b.L(i5);
            if (ba9Var2 != null) {
                w09 w09Var = (w09) ba9Var2.a;
                w09Var.setChecked(w09Var.d == piaVar);
                w09Var.b();
            }
        }
        g0(false);
        ba9 ba9Var3 = (ba9) this.b.L(this.useProxyRow);
        if (ba9Var3 != null) {
            ((tob) ba9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, qia.x1.a);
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
        s20 s20Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || qia.x1 == null || qia.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (qia.W0) {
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
                    arrayList.addAll(qia.v1);
                    if (this.H) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            pia piaVar = (pia) obj;
                            if (piaVar.c || piaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.H = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: t09
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            pia piaVar2 = (pia) obj2;
                            pia piaVar3 = (pia) obj3;
                            pia piaVar4 = qia.x1;
                            long j = piaVar4 == piaVar2 ? -200000L : 0L;
                            if (!piaVar2.d) {
                                j += 100000;
                            }
                            long j2 = piaVar4 == piaVar3 ? -200000L : 0L;
                            if (!piaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || piaVar2 == piaVar4) ? j + piaVar2.b : qia.v1.indexOf(piaVar2) * 10000, (!z3 || piaVar3 == qia.x1) ? piaVar3.b + j2 : qia.v1.indexOf(piaVar3) * 10000);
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
                    pia piaVar2 = (pia) arrayList.get(i2);
                    if (!piaVar2.c && SystemClock.elapsedRealtime() - piaVar2.e >= 120000) {
                        piaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(piaVar2.a, new u09(piaVar2, b));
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
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.b, 262156, new Class[]{w09.class}, new String[]{"valueTextView"}, (Drawable[]) null, (wsb) null, xrb.s6));
        arrayList.add(new xsb(this.b, 262156, new Class[]{w09.class}, new String[]{"valueTextView"}, (Drawable[]) null, (wsb) null, xrb.z6));
        arrayList.add(new xsb(this.b, 262156, new Class[]{w09.class}, new String[]{"valueTextView"}, (Drawable[]) null, (wsb) null, xrb.w6));
        arrayList.add(new xsb(this.b, 262156, new Class[]{w09.class}, new String[]{"valueTextView"}, (Drawable[]) null, (wsb) null, xrb.p7));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.M6));
        arrayList.add(new xsb(this.b, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.N6));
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
        yq3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        qia.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        lq7.e().b(this, lq7.F4);
        lq7.e().b(this, lq7.D4);
        lq7.e().b(this, lq7.E4);
        lq7.f(this.currentAccount).b(this, lq7.T1);
        boolean z = false;
        if (ef7.e1().getBoolean("proxy_enabled", false) && !qia.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        g0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.e().n(this, lq7.F4);
        lq7.e().n(this, lq7.D4);
        lq7.e().n(this, lq7.E4);
        lq7.f(this.currentAccount).n(this, lq7.T1);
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
