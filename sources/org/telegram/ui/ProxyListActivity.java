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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public st a;
    public rb9 b;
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
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        this.simpleActionBar.setTitle(rf6.M0(2131746132, null));
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 9));
        this.a = new st(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        ((ad3) this.b.getItemAnimator()).C = false;
        ((ad3) this.b.getItemAnimator()).o = t43.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new l86(1, false));
        frameLayout.addView(this.b, g2i.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new si4(this, (byte) 29));
        this.b.setOnItemLongClickListener(new c29(this));
        voa B = this.simpleActionBar.B();
        B.b(1, R.drawable.msg_share, null, null, pm.M(54.0f), null).setContentDescription(rf6.M0(2131744264, null));
        B.b(0, R.drawable.msg_delete, null, null, pm.M(54.0f), null).setContentDescription(rf6.M0(2131751521, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new aa2(this, context, (byte) 4));
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bb9 bb9Var;
        nia niaVar;
        bb9 bb9Var2;
        boolean z = false;
        if (i == ws7.L4) {
            this.b.P(new lx(this, (byte) 15));
            o0(false);
            return;
        }
        if (i == ws7.J4) {
            o0(true);
            return;
        }
        int i3 = ws7.V1;
        ArrayList arrayList = this.J;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (niaVar = oia.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(niaVar);
                if (indexOf >= 0 && (bb9Var2 = (bb9) this.b.N(indexOf + this.n)) != null) {
                    ((g29) bb9Var2.a).b();
                }
                if (this.c == 3) {
                    o0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != ws7.K4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((nia) objArr[0]);
        if (indexOf2 >= 0 && (bb9Var = (bb9) this.b.N(indexOf2 + this.n)) != null) {
            ((g29) bb9Var.a).b();
        }
        if (!this.K) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                nia niaVar2 = (nia) obj;
                if (niaVar2.c || niaVar2.e == 0) {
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
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 262156, new Class[]{g29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (cwe) null, ave.m6));
        arrayList.add(new dwe(this.b, 262156, new Class[]{g29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (cwe) null, ave.t6));
        arrayList.add(new dwe(this.b, 262156, new Class[]{g29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (cwe) null, ave.q6));
        arrayList.add(new dwe(this.b, 262156, new Class[]{g29.class}, new String[]{"valueTextView"}, (Drawable[]) null, (cwe) null, ave.j7));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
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
            oia.i((nia) obj);
        }
        this.d = false;
        ws7 e = ws7.e();
        int i2 = ws7.J4;
        e.n(this, i2);
        ws7.e().k(i2, new Object[0]);
        ws7.e().b(this, i2);
        o0(true);
        st stVar = this.a;
        if (stVar != null) {
            stVar.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void n0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (oia.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new n29());
                    return;
                }
                oia.x1 = (nia) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    oia.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            o0(true);
            gg7.g1();
            ((vre) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = gg7.g1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, oia.x1.a);
            ws7 e = ws7.e();
            int i3 = ws7.J4;
            e.n(this, i3);
            ws7.e().k(i3, new Object[0]);
            ws7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                bb9 bb9Var = (bb9) this.b.N(i4);
                if (bb9Var != null) {
                    ((g29) bb9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !oia.W0;
            oia.W0 = z;
            ((vre) view).setChecked(z);
            oia.z();
            o0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new n29());
                return;
            }
            if (i == this.H) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131751502, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.X = M0;
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                bfVar.V = rf6.M0(2131751432, null);
                alertDialog$Builder.j(rf6.M0(2131751521, null), new c29(this));
                showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.I.isEmpty()) {
            this.a.i0(i);
            return;
        }
        nia niaVar = (nia) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = gg7.g1().edit();
        niaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        oia.x1 = niaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            bb9 bb9Var2 = (bb9) this.b.N(i5);
            if (bb9Var2 != null) {
                g29 g29Var = (g29) bb9Var2.a;
                g29Var.setChecked(g29Var.d == niaVar);
                g29Var.b();
            }
        }
        o0(false);
        bb9 bb9Var3 = (bb9) this.b.N(this.useProxyRow);
        if (bb9Var3 != null) {
            ((vre) bb9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, oia.x1.a);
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
        st stVar;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || oia.x1 == null || oia.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (oia.W0) {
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
                    arrayList.addAll(oia.v1);
                    if (this.K) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            nia niaVar = (nia) obj;
                            if (niaVar.c || niaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.K = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: d29
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            nia niaVar2 = (nia) obj2;
                            nia niaVar3 = (nia) obj3;
                            nia niaVar4 = oia.x1;
                            long j = niaVar4 == niaVar2 ? -200000L : 0L;
                            if (!niaVar2.d) {
                                j += 100000;
                            }
                            long j2 = niaVar4 == niaVar3 ? -200000L : 0L;
                            if (!niaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || niaVar2 == niaVar4) ? j + niaVar2.b : oia.v1.indexOf(niaVar2) * 10000, (!z3 || niaVar3 == oia.x1) ? niaVar3.b + j2 : oia.v1.indexOf(niaVar3) * 10000);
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
                    nia niaVar2 = (nia) arrayList.get(i2);
                    if (!niaVar2.c && SystemClock.elapsedRealtime() - niaVar2.e >= 120000) {
                        niaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(niaVar2.a, new e29(niaVar2, b));
                    }
                }
                if (z || (stVar = this.a) == null) {
                }
                stVar.f();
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
        ls3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        oia.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        ws7.e().b(this, ws7.L4);
        ws7.e().b(this, ws7.J4);
        ws7.e().b(this, ws7.K4);
        ws7.f(this.currentAccount).b(this, ws7.V1);
        boolean z = false;
        if (gg7.g1().getBoolean("proxy_enabled", false) && !oia.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        o0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.e().n(this, ws7.L4);
        ws7.e().n(this, ws7.J4);
        ws7.e().n(this, ws7.K4);
        ws7.f(this.currentAccount).n(this, ws7.V1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        st stVar = this.a;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
