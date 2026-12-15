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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements ov7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public t82 a;
    public eg9 b;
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
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.u6));
        hashSet.add(Integer.valueOf(eyb.C6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setTitle(ii6.M0(2131746243, null));
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 4));
        this.a = new t82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        eg9 eg9Var = new eg9(context, null);
        this.b = eg9Var;
        eg9Var.y1();
        ((ve3) this.b.getItemAnimator()).C = false;
        ((ve3) this.b.getItemAnimator()).o = f73.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new ob6(1, false));
        frameLayout.addView(this.b, j3f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new al4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new j69(this));
        iva A = this.simpleActionBar.A();
        A.b(1, R.drawable.msg_share, null, null, bm.M(54.0f), null).setContentDescription(ii6.M0(2131744406, null));
        A.b(0, R.drawable.msg_delete, null, null, bm.M(54.0f), null).setContentDescription(ii6.M0(2131751557, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new e78(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        of9 of9Var;
        goa goaVar;
        of9 of9Var2;
        boolean z = false;
        if (i == sv7.H4) {
            this.b.O(new dx(this, (byte) 15));
            i0(false);
            return;
        }
        if (i == sv7.F4) {
            i0(true);
            return;
        }
        int i3 = sv7.V1;
        ArrayList arrayList = this.G;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (goaVar = hoa.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(goaVar);
                if (indexOf >= 0 && (of9Var2 = (of9) this.b.M(indexOf + this.n)) != null) {
                    ((n69) of9Var2.a).b();
                }
                if (this.c == 3) {
                    i0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != sv7.G4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((goa) objArr[0]);
        if (indexOf2 >= 0 && (of9Var = (of9) this.b.M(indexOf2 + this.n)) != null) {
            ((n69) of9Var.a).b();
        }
        if (!this.H) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                goa goaVar2 = (goa) obj;
                if (goaVar2.c || goaVar2.e == 0) {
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
            hoa.i((goa) obj);
        }
        this.d = false;
        sv7 e = sv7.e();
        int i2 = sv7.F4;
        e.n(this, i2);
        sv7.e().k(i2, new Object[0]);
        sv7.e().b(this, i2);
        i0(true);
        t82 t82Var = this.a;
        if (t82Var != null) {
            t82Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.b, 262156, new Class[]{n69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (hzb) null, eyb.m6));
        arrayList.add(new izb(this.b, 262156, new Class[]{n69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (hzb) null, eyb.t6));
        arrayList.add(new izb(this.b, 262156, new Class[]{n69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (hzb) null, eyb.q6));
        arrayList.add(new izb(this.b, 262156, new Class[]{n69.class}, new String[]{"valueTextView"}, (Drawable[]) null, (hzb) null, eyb.j7));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.G6));
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.H6));
        return arrayList;
    }

    public final void h0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (hoa.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new u69());
                    return;
                }
                hoa.x1 = (goa) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = mj7.e1().edit();
                    hoa.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            i0(true);
            mj7.e1();
            ((cvb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = mj7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, hoa.x1.a);
            sv7 e = sv7.e();
            int i3 = sv7.F4;
            e.n(this, i3);
            sv7.e().k(i3, new Object[0]);
            sv7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                of9 of9Var = (of9) this.b.M(i4);
                if (of9Var != null) {
                    ((n69) of9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !hoa.W0;
            hoa.W0 = z;
            ((cvb) view).setChecked(z);
            hoa.x();
            i0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new u69());
                return;
            }
            if (i == this.E) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ii6.M0(2131751538, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                deVar.S = ii6.M0(2131751468, null);
                alertDialog$Builder.j(ii6.M0(2131751557, null), new j69(this));
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    gzb.X(textView, eyb.k7, null);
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
        goa goaVar = (goa) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = mj7.e1().edit();
        goaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        hoa.x1 = goaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            of9 of9Var2 = (of9) this.b.M(i5);
            if (of9Var2 != null) {
                n69 n69Var = (n69) of9Var2.a;
                n69Var.setChecked(n69Var.d == goaVar);
                n69Var.b();
            }
        }
        i0(false);
        of9 of9Var3 = (of9) this.b.M(this.useProxyRow);
        if (of9Var3 != null) {
            ((cvb) of9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, hoa.x1.a);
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
        if (!this.d || hoa.x1 == null || hoa.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (hoa.W0) {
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
                    arrayList.addAll(hoa.v1);
                    if (this.H) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            goa goaVar = (goa) obj;
                            if (goaVar.c || goaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.H = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: k69
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            goa goaVar2 = (goa) obj2;
                            goa goaVar3 = (goa) obj3;
                            goa goaVar4 = hoa.x1;
                            long j = goaVar4 == goaVar2 ? -200000L : 0L;
                            if (!goaVar2.d) {
                                j += 100000;
                            }
                            long j2 = goaVar4 == goaVar3 ? -200000L : 0L;
                            if (!goaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || goaVar2 == goaVar4) ? j + goaVar2.b : hoa.v1.indexOf(goaVar2) * 10000, (!z3 || goaVar3 == hoa.x1) ? goaVar3.b + j2 : hoa.v1.indexOf(goaVar3) * 10000);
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
                    goa goaVar2 = (goa) arrayList.get(i2);
                    if (!goaVar2.c && SystemClock.elapsedRealtime() - goaVar2.e >= 120000) {
                        goaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(goaVar2.a, new l69(goaVar2, b));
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
        lt3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        hoa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        sv7.e().b(this, sv7.H4);
        sv7.e().b(this, sv7.F4);
        sv7.e().b(this, sv7.G4);
        sv7.f(this.currentAccount).b(this, sv7.V1);
        boolean z = false;
        if (mj7.e1().getBoolean("proxy_enabled", false) && !hoa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        i0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sv7.e().n(this, sv7.H4);
        sv7.e().n(this, sv7.F4);
        sv7.e().n(this, sv7.G4);
        sv7.f(this.currentAccount).n(this, sv7.V1);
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
