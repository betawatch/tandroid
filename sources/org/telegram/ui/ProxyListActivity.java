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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements r18 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public w92 a;
    public bn9 b;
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
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new af0(false));
        this.simpleActionBar.setTitle(on6.M0(2131746207, null));
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 5));
        this.a = new w92(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        ((pg3) this.b.getItemAnimator()).C = false;
        ((pg3) this.b.getItemAnimator()).o = i83.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new ug6(1, false));
        frameLayout.addView(this.b, zdf.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new qo4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new dd9(this));
        f3b z = this.simpleActionBar.z();
        z.b(1, R.drawable.msg_share, null, null, cm.M(54.0f), null).setContentDescription(on6.M0(2131744370, null));
        z.b(0, R.drawable.msg_delete, null, null, cm.M(54.0f), null).setContentDescription(on6.M0(2131751557, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new vd8(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lm9 lm9Var;
        gwa gwaVar;
        lm9 lm9Var2;
        boolean z = false;
        if (i == v18.H4) {
            this.b.P(new fx(this, (byte) 15));
            o0(false);
            return;
        }
        if (i == v18.F4) {
            o0(true);
            return;
        }
        int i3 = v18.V1;
        ArrayList arrayList = this.J;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (gwaVar = hwa.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(gwaVar);
                if (indexOf >= 0 && (lm9Var2 = (lm9) this.b.N(indexOf + this.n)) != null) {
                    ((hd9) lm9Var2.a).b();
                }
                if (this.c == 3) {
                    o0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != v18.G4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((gwa) objArr[0]);
        if (indexOf2 >= 0 && (lm9Var = (lm9) this.b.N(indexOf2 + this.n)) != null) {
            ((hd9) lm9Var.a).b();
        }
        if (!this.K) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                gwa gwaVar2 = (gwa) obj;
                if (gwaVar2.c || gwaVar2.e == 0) {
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
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 262156, new Class[]{hd9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (n7c) null, j6c.m6));
        arrayList.add(new o7c(this.b, 262156, new Class[]{hd9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (n7c) null, j6c.t6));
        arrayList.add(new o7c(this.b, 262156, new Class[]{hd9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (n7c) null, j6c.q6));
        arrayList.add(new o7c(this.b, 262156, new Class[]{hd9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (n7c) null, j6c.j7));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.H6));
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
            hwa.i((gwa) obj);
        }
        this.d = false;
        v18 e = v18.e();
        int i2 = v18.F4;
        e.n(this, i2);
        v18.e().k(i2, new Object[0]);
        v18.e().b(this, i2);
        o0(true);
        w92 w92Var = this.a;
        if (w92Var != null) {
            w92Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void n0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (hwa.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new od9());
                    return;
                }
                hwa.x1 = (gwa) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    hwa.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            o0(true);
            ep7.e1();
            ((f3c) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = ep7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, hwa.x1.a);
            v18 e = v18.e();
            int i3 = v18.F4;
            e.n(this, i3);
            v18.e().k(i3, new Object[0]);
            v18.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                lm9 lm9Var = (lm9) this.b.N(i4);
                if (lm9Var != null) {
                    ((hd9) lm9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !hwa.W0;
            hwa.W0 = z;
            ((f3c) view).setChecked(z);
            hwa.x();
            o0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new od9());
                return;
            }
            if (i == this.H) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = on6.M0(2131751538, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.X = M0;
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                eeVar.V = on6.M0(2131751468, null);
                alertDialog$Builder.j(on6.M0(2131751557, null), new dd9(this));
                showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.I.isEmpty()) {
            this.a.N(i);
            return;
        }
        gwa gwaVar = (gwa) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = ep7.e1().edit();
        gwaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        hwa.x1 = gwaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            lm9 lm9Var2 = (lm9) this.b.N(i5);
            if (lm9Var2 != null) {
                hd9 hd9Var = (hd9) lm9Var2.a;
                hd9Var.setChecked(hd9Var.d == gwaVar);
                hd9Var.b();
            }
        }
        o0(false);
        lm9 lm9Var3 = (lm9) this.b.N(this.useProxyRow);
        if (lm9Var3 != null) {
            ((f3c) lm9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, hwa.x1.a);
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
        w92 w92Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || hwa.x1 == null || hwa.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (hwa.W0) {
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
                    arrayList.addAll(hwa.v1);
                    if (this.K) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            gwa gwaVar = (gwa) obj;
                            if (gwaVar.c || gwaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.K = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: ed9
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            gwa gwaVar2 = (gwa) obj2;
                            gwa gwaVar3 = (gwa) obj3;
                            gwa gwaVar4 = hwa.x1;
                            long j = gwaVar4 == gwaVar2 ? -200000L : 0L;
                            if (!gwaVar2.d) {
                                j += 100000;
                            }
                            long j2 = gwaVar4 == gwaVar3 ? -200000L : 0L;
                            if (!gwaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || gwaVar2 == gwaVar4) ? j + gwaVar2.b : hwa.v1.indexOf(gwaVar2) * 10000, (!z3 || gwaVar3 == hwa.x1) ? gwaVar3.b + j2 : hwa.v1.indexOf(gwaVar3) * 10000);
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
                    gwa gwaVar2 = (gwa) arrayList.get(i2);
                    if (!gwaVar2.c && SystemClock.elapsedRealtime() - gwaVar2.e >= 120000) {
                        gwaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(gwaVar2.a, new fd9(gwaVar2, b));
                    }
                }
                if (z || (w92Var = this.a) == null) {
                }
                w92Var.f();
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
        bw3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        hwa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        v18.e().b(this, v18.H4);
        v18.e().b(this, v18.F4);
        v18.e().b(this, v18.G4);
        v18.f(this.currentAccount).b(this, v18.V1);
        boolean z = false;
        if (ep7.e1().getBoolean("proxy_enabled", false) && !hwa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        o0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.e().n(this, v18.H4);
        v18.e().n(this, v18.F4);
        v18.e().n(this, v18.G4);
        v18.f(this.currentAccount).n(this, v18.V1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        w92 w92Var = this.a;
        if (w92Var != null) {
            w92Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
