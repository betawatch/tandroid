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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements uv7 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public m82 a;
    public kf9 b;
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
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setTitle(ki6.M0(2131746165, null));
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 6));
        this.a = new m82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        ((qe3) this.b.getItemAnimator()).C = false;
        ((qe3) this.b.getItemAnimator()).o = h63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new tb6(1, false));
        frameLayout.addView(this.b, nqh.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new dl4(this, (byte) 29));
        this.b.setOnItemLongClickListener(new s59(this));
        sta B = this.simpleActionBar.B();
        B.b(1, R.drawable.msg_share, null, null, nm.M(54.0f), null).setContentDescription(ki6.M0(2131744299, null));
        B.b(0, R.drawable.msg_delete, null, null, nm.M(54.0f), null).setContentDescription(ki6.M0(2131751521, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gb2(this, context, (byte) 3));
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ue9 ue9Var;
        ena enaVar;
        ue9 ue9Var2;
        boolean z = false;
        if (i == yv7.L4) {
            this.b.P(new px(this, (byte) 15));
            p0(false);
            return;
        }
        if (i == yv7.J4) {
            p0(true);
            return;
        }
        int i3 = yv7.V1;
        ArrayList arrayList = this.J;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (enaVar = fna.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(enaVar);
                if (indexOf >= 0 && (ue9Var2 = (ue9) this.b.N(indexOf + this.n)) != null) {
                    ((w59) ue9Var2.a).b();
                }
                if (this.c == 3) {
                    p0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != yv7.K4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((ena) objArr[0]);
        if (indexOf2 >= 0 && (ue9Var = (ue9) this.b.N(indexOf2 + this.n)) != null) {
            ((w59) ue9Var.a).b();
        }
        if (!this.K) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                ena enaVar2 = (ena) obj;
                if (enaVar2.c || enaVar2.e == 0) {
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
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 262156, new Class[]{w59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dke) null, aje.m6));
        arrayList.add(new eke(this.b, 262156, new Class[]{w59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dke) null, aje.t6));
        arrayList.add(new eke(this.b, 262156, new Class[]{w59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dke) null, aje.q6));
        arrayList.add(new eke(this.b, 262156, new Class[]{w59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (dke) null, aje.j7));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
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
            fna.i((ena) obj);
        }
        this.d = false;
        yv7 e = yv7.e();
        int i2 = yv7.J4;
        e.n(this, i2);
        yv7.e().k(i2, new Object[0]);
        yv7.e().b(this, i2);
        p0(true);
        m82 m82Var = this.a;
        if (m82Var != null) {
            m82Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void o0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (fna.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new d69());
                    return;
                }
                fna.x1 = (ena) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = gj7.g1().edit();
                    fna.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            p0(true);
            gj7.g1();
            ((xfe) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = gj7.g1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, fna.x1.a);
            yv7 e = yv7.e();
            int i3 = yv7.J4;
            e.n(this, i3);
            yv7.e().k(i3, new Object[0]);
            yv7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                ue9 ue9Var = (ue9) this.b.N(i4);
                if (ue9Var != null) {
                    ((w59) ue9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !fna.W0;
            fna.W0 = z;
            ((xfe) view).setChecked(z);
            fna.z();
            p0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new d69());
                return;
            }
            if (i == this.H) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ki6.M0(2131751502, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.X = M0;
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                zeVar.V = ki6.M0(2131751432, null);
                alertDialog$Builder.j(ki6.M0(2131751521, null), new s59(this));
                showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.I.isEmpty()) {
            this.a.b0(i);
            return;
        }
        ena enaVar = (ena) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = gj7.g1().edit();
        enaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        fna.x1 = enaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            ue9 ue9Var2 = (ue9) this.b.N(i5);
            if (ue9Var2 != null) {
                w59 w59Var = (w59) ue9Var2.a;
                w59Var.setChecked(w59Var.d == enaVar);
                w59Var.b();
            }
        }
        p0(false);
        ue9 ue9Var3 = (ue9) this.b.N(this.useProxyRow);
        if (ue9Var3 != null) {
            ((xfe) ue9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, fna.x1.a);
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
        au3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        fna.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        yv7.e().b(this, yv7.L4);
        yv7.e().b(this, yv7.J4);
        yv7.e().b(this, yv7.K4);
        yv7.f(this.currentAccount).b(this, yv7.V1);
        boolean z = false;
        if (gj7.g1().getBoolean("proxy_enabled", false) && !fna.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        p0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.e().n(this, yv7.L4);
        yv7.e().n(this, yv7.J4);
        yv7.e().n(this, yv7.K4);
        yv7.f(this.currentAccount).n(this, yv7.V1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.a;
        if (m82Var != null) {
            m82Var.f();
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
        m82 m82Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || fna.x1 == null || fna.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (fna.W0) {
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
                    arrayList.addAll(fna.v1);
                    if (this.K) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            ena enaVar = (ena) obj;
                            if (enaVar.c || enaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.K = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: t59
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            ena enaVar2 = (ena) obj2;
                            ena enaVar3 = (ena) obj3;
                            ena enaVar4 = fna.x1;
                            long j = enaVar4 == enaVar2 ? -200000L : 0L;
                            if (!enaVar2.d) {
                                j += 100000;
                            }
                            long j2 = enaVar4 == enaVar3 ? -200000L : 0L;
                            if (!enaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || enaVar2 == enaVar4) ? j + enaVar2.b : fna.v1.indexOf(enaVar2) * 10000, (!z3 || enaVar3 == fna.x1) ? enaVar3.b + j2 : fna.v1.indexOf(enaVar3) * 10000);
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
                    ena enaVar2 = (ena) arrayList.get(i2);
                    if (!enaVar2.c && SystemClock.elapsedRealtime() - enaVar2.e >= 120000) {
                        enaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(enaVar2.a, new u59(enaVar2, b));
                    }
                }
                if (z || (m82Var = this.a) == null) {
                }
                m82Var.f();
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
