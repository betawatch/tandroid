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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements zu7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public a40 a;
    public hf9 b;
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
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setTitle(kh6.M0(2131746267, null));
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 4));
        this.a = new a40(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        hf9 hf9Var = new hf9(context, null);
        this.b = hf9Var;
        hf9Var.y1();
        ((je3) this.b.getItemAnimator()).C = false;
        ((je3) this.b.getItemAnimator()).o = t63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new ra6(1, false));
        frameLayout.addView(this.b, k1f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new lk4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new o59(this));
        dua A = this.simpleActionBar.A();
        A.b(1, R.drawable.msg_share, null, null, bm.M(54.0f), null).setContentDescription(kh6.M0(2131744436, null));
        A.b(0, R.drawable.msg_delete, null, null, bm.M(54.0f), null).setContentDescription(kh6.M0(2131751556, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new k68(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        re9 re9Var;
        ana anaVar;
        re9 re9Var2;
        boolean z = false;
        if (i == dv7.H4) {
            this.b.N(new dx(this, (byte) 15));
            h0(false);
            return;
        }
        if (i == dv7.F4) {
            h0(true);
            return;
        }
        int i3 = dv7.V1;
        ArrayList arrayList = this.G;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (anaVar = bna.w1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(anaVar);
                if (indexOf >= 0 && (re9Var2 = (re9) this.b.L(indexOf + this.n)) != null) {
                    ((s59) re9Var2.a).b();
                }
                if (this.c == 3) {
                    h0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != dv7.G4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((ana) objArr[0]);
        if (indexOf2 >= 0 && (re9Var = (re9) this.b.L(indexOf2 + this.n)) != null) {
            ((s59) re9Var.a).b();
        }
        if (!this.H) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                ana anaVar2 = (ana) obj;
                if (anaVar2.c || anaVar2.e == 0) {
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
            bna.i((ana) obj);
        }
        this.d = false;
        dv7 e = dv7.e();
        int i2 = dv7.F4;
        e.n(this, i2);
        dv7.e().k(i2, new Object[0]);
        dv7.e().b(this, i2);
        h0(true);
        a40 a40Var = this.a;
        if (a40Var != null) {
            a40Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void g0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (bna.w1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new z59());
                    return;
                }
                bna.w1 = (ana) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = xi7.e1().edit();
                    bna.w1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            h0(true);
            xi7.e1();
            ((ktb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = xi7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, bna.w1.a);
            dv7 e = dv7.e();
            int i3 = dv7.F4;
            e.n(this, i3);
            dv7.e().k(i3, new Object[0]);
            dv7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                re9 re9Var = (re9) this.b.L(i4);
                if (re9Var != null) {
                    ((s59) re9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !bna.V0;
            bna.V0 = z;
            ((ktb) view).setChecked(z);
            bna.x();
            h0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new z59());
                return;
            }
            if (i == this.E) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = kh6.M0(2131751537, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                deVar.S = kh6.M0(2131751467, null);
                alertDialog$Builder.j(kh6.M0(2131751556, null), new o59(this));
                showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    lxb.X(textView, nwb.q7, null);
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
        ana anaVar = (ana) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = xi7.e1().edit();
        anaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        bna.w1 = anaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            re9 re9Var2 = (re9) this.b.L(i5);
            if (re9Var2 != null) {
                s59 s59Var = (s59) re9Var2.a;
                s59Var.setChecked(s59Var.d == anaVar);
                s59Var.b();
            }
        }
        h0(false);
        re9 re9Var3 = (re9) this.b.L(this.useProxyRow);
        if (re9Var3 != null) {
            ((ktb) re9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, bna.w1.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.b, 262156, new Class[]{s59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (mxb) null, nwb.s6));
        arrayList.add(new nxb(this.b, 262156, new Class[]{s59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (mxb) null, nwb.z6));
        arrayList.add(new nxb(this.b, 262156, new Class[]{s59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (mxb) null, nwb.w6));
        arrayList.add(new nxb(this.b, 262156, new Class[]{s59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (mxb) null, nwb.p7));
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.M6));
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.N6));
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
        a40 a40Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || bna.w1 == null || bna.u1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (bna.V0) {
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
                    arrayList.addAll(bna.u1);
                    if (this.H) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            ana anaVar = (ana) obj;
                            if (anaVar.c || anaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.H = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: p59
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            ana anaVar2 = (ana) obj2;
                            ana anaVar3 = (ana) obj3;
                            ana anaVar4 = bna.w1;
                            long j = anaVar4 == anaVar2 ? -200000L : 0L;
                            if (!anaVar2.d) {
                                j += 100000;
                            }
                            long j2 = anaVar4 == anaVar3 ? -200000L : 0L;
                            if (!anaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || anaVar2 == anaVar4) ? j + anaVar2.b : bna.u1.indexOf(anaVar2) * 10000, (!z3 || anaVar3 == bna.w1) ? anaVar3.b + j2 : bna.u1.indexOf(anaVar3) * 10000);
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
                    ana anaVar2 = (ana) arrayList.get(i2);
                    if (!anaVar2.c && SystemClock.elapsedRealtime() - anaVar2.e >= 120000) {
                        anaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(anaVar2.a, new q59(anaVar2, b));
                    }
                }
                if (z || (a40Var = this.a) == null) {
                }
                a40Var.f();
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
        ws3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        bna.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        dv7.e().b(this, dv7.H4);
        dv7.e().b(this, dv7.F4);
        dv7.e().b(this, dv7.G4);
        dv7.f(this.currentAccount).b(this, dv7.V1);
        boolean z = false;
        if (xi7.e1().getBoolean("proxy_enabled", false) && !bna.u1.isEmpty()) {
            z = true;
        }
        this.d = z;
        h0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.e().n(this, dv7.H4);
        dv7.e().n(this, dv7.F4);
        dv7.e().n(this, dv7.G4);
        dv7.f(this.currentAccount).n(this, dv7.V1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        a40 a40Var = this.a;
        if (a40Var != null) {
            a40Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
