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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements m28 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public la2 a;
    public pn9 b;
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
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.C6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setTitle(oo6.M0(2131746165, null));
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 4));
        this.a = new la2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        pn9 pn9Var = new pn9(context, null);
        this.b = pn9Var;
        pn9Var.z1();
        ((kh3) this.b.getItemAnimator()).C = false;
        ((kh3) this.b.getItemAnimator()).o = c93.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new vh6(1, false));
        frameLayout.addView(this.b, hyg.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new to4(this, (byte) 29));
        this.b.setOnItemLongClickListener(new sd9(this));
        u3b B = this.simpleActionBar.B();
        B.b(1, R.drawable.msg_share, null, null, an.M(54.0f), null).setContentDescription(oo6.M0(2131744299, null));
        B.b(0, R.drawable.msg_delete, null, null, an.M(54.0f), null).setContentDescription(oo6.M0(2131751521, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ee8(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zm9 zm9Var;
        owa owaVar;
        zm9 zm9Var2;
        boolean z = false;
        if (i == q28.L4) {
            this.b.P(new ey(this, (byte) 15));
            p0(false);
            return;
        }
        if (i == q28.J4) {
            p0(true);
            return;
        }
        int i3 = q28.V1;
        ArrayList arrayList = this.J;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (owaVar = pwa.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(owaVar);
                if (indexOf >= 0 && (zm9Var2 = (zm9) this.b.N(indexOf + this.n)) != null) {
                    ((wd9) zm9Var2.a).b();
                }
                if (this.c == 3) {
                    p0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != q28.K4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((owa) objArr[0]);
        if (indexOf2 >= 0 && (zm9Var = (zm9) this.b.N(indexOf2 + this.n)) != null) {
            ((wd9) zm9Var.a).b();
        }
        if (!this.K) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                owa owaVar2 = (owa) obj;
                if (owaVar2.c || owaVar2.e == 0) {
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
        p0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.b, 262156, new Class[]{wd9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ird) null, fqd.m6));
        arrayList.add(new jrd(this.b, 262156, new Class[]{wd9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ird) null, fqd.t6));
        arrayList.add(new jrd(this.b, 262156, new Class[]{wd9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ird) null, fqd.q6));
        arrayList.add(new jrd(this.b, 262156, new Class[]{wd9.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ird) null, fqd.j7));
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.G6));
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.H6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pwa.i((owa) obj);
        }
        this.d = false;
        q28 e = q28.e();
        int i2 = q28.J4;
        e.n(this, i2);
        q28.e().k(i2, new Object[0]);
        q28.e().b(this, i2);
        p0(true);
        la2 la2Var = this.a;
        if (la2Var != null) {
            la2Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void o0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (pwa.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new de9());
                    return;
                }
                pwa.x1 = (owa) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = wp7.g1().edit();
                    pwa.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            p0(true);
            wp7.g1();
            ((cnd) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = wp7.g1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, pwa.x1.a);
            q28 e = q28.e();
            int i3 = q28.J4;
            e.n(this, i3);
            q28.e().k(i3, new Object[0]);
            q28.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                zm9 zm9Var = (zm9) this.b.N(i4);
                if (zm9Var != null) {
                    ((wd9) zm9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !pwa.W0;
            pwa.W0 = z;
            ((cnd) view).setChecked(z);
            pwa.z();
            p0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new de9());
                return;
            }
            if (i == this.H) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = oo6.M0(2131751502, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.X = M0;
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                dfVar.V = oo6.M0(2131751432, null);
                alertDialog$Builder.j(oo6.M0(2131751521, null), new sd9(this));
                showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    hrd.X(textView, fqd.k7, null);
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
        owa owaVar = (owa) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = wp7.g1().edit();
        owaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        pwa.x1 = owaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            zm9 zm9Var2 = (zm9) this.b.N(i5);
            if (zm9Var2 != null) {
                wd9 wd9Var = (wd9) zm9Var2.a;
                wd9Var.setChecked(wd9Var.d == owaVar);
                wd9Var.b();
            }
        }
        p0(false);
        zm9 zm9Var3 = (zm9) this.b.N(this.useProxyRow);
        if (zm9Var3 != null) {
            ((cnd) zm9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, pwa.x1.a);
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
        bx3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        pwa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        q28.e().b(this, q28.L4);
        q28.e().b(this, q28.J4);
        q28.e().b(this, q28.K4);
        q28.f(this.currentAccount).b(this, q28.V1);
        boolean z = false;
        if (wp7.g1().getBoolean("proxy_enabled", false) && !pwa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        p0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.e().n(this, q28.L4);
        q28.e().n(this, q28.J4);
        q28.e().n(this, q28.K4);
        q28.f(this.currentAccount).n(this, q28.V1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        la2 la2Var = this.a;
        if (la2Var != null) {
            la2Var.f();
        }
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
    public final void p0(boolean z) {
        int i;
        ArrayList arrayList;
        int size;
        int i2;
        la2 la2Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || pwa.x1 == null || pwa.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (pwa.W0) {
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
                    arrayList.addAll(pwa.v1);
                    if (this.K) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            owa owaVar = (owa) obj;
                            if (owaVar.c || owaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.K = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: td9
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            owa owaVar2 = (owa) obj2;
                            owa owaVar3 = (owa) obj3;
                            owa owaVar4 = pwa.x1;
                            long j = owaVar4 == owaVar2 ? -200000L : 0L;
                            if (!owaVar2.d) {
                                j += 100000;
                            }
                            long j2 = owaVar4 == owaVar3 ? -200000L : 0L;
                            if (!owaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || owaVar2 == owaVar4) ? j + owaVar2.b : pwa.v1.indexOf(owaVar2) * 10000, (!z3 || owaVar3 == pwa.x1) ? owaVar3.b + j2 : pwa.v1.indexOf(owaVar3) * 10000);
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
                    owa owaVar2 = (owa) arrayList.get(i2);
                    if (!owaVar2.c && SystemClock.elapsedRealtime() - owaVar2.e >= 120000) {
                        owaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(owaVar2.a, new ud9(owaVar2, b));
                    }
                }
                if (z || (la2Var = this.a) == null) {
                }
                la2Var.f();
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
    public final boolean useSimpleActionBar() {
        return true;
    }
}
