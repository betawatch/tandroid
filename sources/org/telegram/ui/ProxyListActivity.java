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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements kp7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public s30 a;
    public u99 b;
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
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        this.simpleActionBar.setTitle(nd6.M0(2131746296, null));
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 5));
        this.a = new s30(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        ((hd3) this.b.getItemAnimator()).C = false;
        ((hd3) this.b.getItemAnimator()).o = r53.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new v66(1, false));
        frameLayout.addView(this.b, dve.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new mh4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new sz8(this));
        loa s = this.simpleActionBar.s();
        s.b(1, R.drawable.msg_share, null, null, hm.L(54.0f), null).setContentDescription(nd6.M0(2131744471, null));
        s.b(0, R.drawable.msg_delete, null, null, hm.L(54.0f), null).setContentDescription(nd6.M0(2131751531, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y08(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e99 e99Var;
        qha qhaVar;
        e99 e99Var2;
        boolean z = false;
        if (i == op7.F4) {
            this.b.N(new gx(this, (byte) 15));
            h0(false);
            return;
        }
        if (i == op7.D4) {
            h0(true);
            return;
        }
        int i3 = op7.T1;
        ArrayList arrayList = this.G;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (qhaVar = rha.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(qhaVar);
                if (indexOf >= 0 && (e99Var2 = (e99) this.b.L(indexOf + this.n)) != null) {
                    ((wz8) e99Var2.a).b();
                }
                if (this.c == 3) {
                    h0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != op7.E4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((qha) objArr[0]);
        if (indexOf2 >= 0 && (e99Var = (e99) this.b.L(indexOf2 + this.n)) != null) {
            ((wz8) e99Var.a).b();
        }
        if (!this.H) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                qha qhaVar2 = (qha) obj;
                if (qhaVar2.c || qhaVar2.e == 0) {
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
            rha.i((qha) obj);
        }
        this.d = false;
        op7 e = op7.e();
        int i2 = op7.D4;
        e.n(this, i2);
        op7.e().k(i2, new Object[0]);
        op7.e().b(this, i2);
        h0(true);
        s30 s30Var = this.a;
        if (s30Var != null) {
            s30Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void g0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (rha.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new d09());
                    return;
                }
                rha.x1 = (qha) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    rha.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            h0(true);
            ye7.f1();
            ((xnb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = ye7.f1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, rha.x1.a);
            op7 e = op7.e();
            int i3 = op7.D4;
            e.n(this, i3);
            op7.e().k(i3, new Object[0]);
            op7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                e99 e99Var = (e99) this.b.L(i4);
                if (e99Var != null) {
                    ((wz8) e99Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !rha.W0;
            rha.W0 = z;
            ((xnb) view).setChecked(z);
            rha.x();
            h0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new d09());
                return;
            }
            if (i == this.E) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = nd6.M0(2131751512, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.U = M0;
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                ieVar.S = nd6.M0(2131751442, null);
                alertDialog$Builder.j(nd6.M0(2131751531, null), new sz8(this));
                showDialog(ieVar);
                TextView textView = (TextView) ieVar.c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, null);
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
        qha qhaVar = (qha) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = ye7.f1().edit();
        qhaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        rha.x1 = qhaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            e99 e99Var2 = (e99) this.b.L(i5);
            if (e99Var2 != null) {
                wz8 wz8Var = (wz8) e99Var2.a;
                wz8Var.setChecked(wz8Var.d == qhaVar);
                wz8Var.b();
            }
        }
        h0(false);
        e99 e99Var3 = (e99) this.b.L(this.useProxyRow);
        if (e99Var3 != null) {
            ((xnb) e99Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, rha.x1.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.b, 262156, new Class[]{wz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bsb) null, brb.s6));
        arrayList.add(new csb(this.b, 262156, new Class[]{wz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bsb) null, brb.z6));
        arrayList.add(new csb(this.b, 262156, new Class[]{wz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bsb) null, brb.w6));
        arrayList.add(new csb(this.b, 262156, new Class[]{wz8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bsb) null, brb.p7));
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.M6));
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.N6));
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
        s30 s30Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || rha.x1 == null || rha.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (rha.W0) {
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
                    arrayList.addAll(rha.v1);
                    if (this.H) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            qha qhaVar = (qha) obj;
                            if (qhaVar.c || qhaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.H = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: tz8
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            qha qhaVar2 = (qha) obj2;
                            qha qhaVar3 = (qha) obj3;
                            qha qhaVar4 = rha.x1;
                            long j = qhaVar4 == qhaVar2 ? -200000L : 0L;
                            if (!qhaVar2.d) {
                                j += 100000;
                            }
                            long j2 = qhaVar4 == qhaVar3 ? -200000L : 0L;
                            if (!qhaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || qhaVar2 == qhaVar4) ? j + qhaVar2.b : rha.v1.indexOf(qhaVar2) * 10000, (!z3 || qhaVar3 == rha.x1) ? qhaVar3.b + j2 : rha.v1.indexOf(qhaVar3) * 10000);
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
                    qha qhaVar2 = (qha) arrayList.get(i2);
                    if (!qhaVar2.c && SystemClock.elapsedRealtime() - qhaVar2.e >= 120000) {
                        qhaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(qhaVar2.a, new uz8(qhaVar2, b));
                    }
                }
                if (z || (s30Var = this.a) == null) {
                }
                s30Var.f();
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
        rha.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        op7.e().b(this, op7.F4);
        op7.e().b(this, op7.D4);
        op7.e().b(this, op7.E4);
        op7.f(this.currentAccount).b(this, op7.T1);
        boolean z = false;
        if (ye7.f1().getBoolean("proxy_enabled", false) && !rha.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        h0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.e().n(this, op7.F4);
        op7.e().n(this, op7.D4);
        op7.e().n(this, op7.E4);
        op7.f(this.currentAccount).n(this, op7.T1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        s30 s30Var = this.a;
        if (s30Var != null) {
            s30Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
