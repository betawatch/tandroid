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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements fq7 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public st a;
    public a89 b;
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
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ye0(false));
        this.simpleActionBar.setTitle(md6.M0(2131746132, null));
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 11));
        this.a = new st(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.z1();
        ((wb3) this.b.getItemAnimator()).C = false;
        ((wb3) this.b.getItemAnimator()).o = q33.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new h66(1, false));
        frameLayout.addView(this.b, f2i.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new ah4(this, (byte) 29));
        this.b.setOnItemLongClickListener(new ty8(this));
        yja B = this.simpleActionBar.B();
        B.b(1, R.drawable.msg_share, null, null, pm.M(54.0f), null).setContentDescription(md6.M0(2131744229, null));
        B.b(0, R.drawable.msg_delete, null, null, pm.M(54.0f), null).setContentDescription(md6.M0(2131751521, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new wq1(this, context, (byte) 6));
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k79 k79Var;
        xda xdaVar;
        k79 k79Var2;
        boolean z = false;
        if (i == jq7.L4) {
            this.b.P(new lx(this, (byte) 15));
            n0(false);
            return;
        }
        if (i == jq7.J4) {
            n0(true);
            return;
        }
        int i3 = jq7.V1;
        ArrayList arrayList = this.J;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (xdaVar = yda.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(xdaVar);
                if (indexOf >= 0 && (k79Var2 = (k79) this.b.N(indexOf + this.n)) != null) {
                    ((xy8) k79Var2.a).b();
                }
                if (this.c == 3) {
                    n0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != jq7.K4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((xda) objArr[0]);
        if (indexOf2 >= 0 && (k79Var = (k79) this.b.N(indexOf2 + this.n)) != null) {
            ((xy8) k79Var.a).b();
        }
        if (!this.K) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                xda xdaVar2 = (xda) obj;
                if (xdaVar2.c || xdaVar2.e == 0) {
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
        n0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.b, 262156, new Class[]{xy8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (gwe) null, eve.m6));
        arrayList.add(new hwe(this.b, 262156, new Class[]{xy8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (gwe) null, eve.t6));
        arrayList.add(new hwe(this.b, 262156, new Class[]{xy8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (gwe) null, eve.q6));
        arrayList.add(new hwe(this.b, 262156, new Class[]{xy8.class}, new String[]{"valueTextView"}, (Drawable[]) null, (gwe) null, eve.j7));
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.G6));
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.H6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yda.i((xda) obj);
        }
        this.d = false;
        jq7 e = jq7.e();
        int i2 = jq7.J4;
        e.n(this, i2);
        jq7.e().k(i2, new Object[0]);
        jq7.e().b(this, i2);
        n0(true);
        st stVar = this.a;
        if (stVar != null) {
            stVar.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void m0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (yda.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new ez8());
                    return;
                }
                yda.x1 = (xda) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = rd7.g1().edit();
                    yda.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            n0(true);
            rd7.g1();
            ((ase) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = rd7.g1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, yda.x1.a);
            jq7 e = jq7.e();
            int i3 = jq7.J4;
            e.n(this, i3);
            jq7.e().k(i3, new Object[0]);
            jq7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                k79 k79Var = (k79) this.b.N(i4);
                if (k79Var != null) {
                    ((xy8) k79Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !yda.W0;
            yda.W0 = z;
            ((ase) view).setChecked(z);
            yda.z();
            n0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new ez8());
                return;
            }
            if (i == this.H) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = md6.M0(2131751502, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.X = M0;
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                bfVar.V = md6.M0(2131751432, null);
                alertDialog$Builder.j(md6.M0(2131751521, null), new ty8(this));
                showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    fwe.X(textView, eve.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.I.isEmpty()) {
            this.a.g0(i);
            return;
        }
        xda xdaVar = (xda) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = rd7.g1().edit();
        xdaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        yda.x1 = xdaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            k79 k79Var2 = (k79) this.b.N(i5);
            if (k79Var2 != null) {
                xy8 xy8Var = (xy8) k79Var2.a;
                xy8Var.setChecked(xy8Var.d == xdaVar);
                xy8Var.b();
            }
        }
        n0(false);
        k79 k79Var3 = (k79) this.b.N(this.useProxyRow);
        if (k79Var3 != null) {
            ((ase) k79Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, yda.x1.a);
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
    public final void n0(boolean z) {
        int i;
        ArrayList arrayList;
        int size;
        int i2;
        st stVar;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || yda.x1 == null || yda.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (yda.W0) {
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
                    arrayList.addAll(yda.v1);
                    if (this.K) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            xda xdaVar = (xda) obj;
                            if (xdaVar.c || xdaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.K = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: uy8
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            xda xdaVar2 = (xda) obj2;
                            xda xdaVar3 = (xda) obj3;
                            xda xdaVar4 = yda.x1;
                            long j = xdaVar4 == xdaVar2 ? -200000L : 0L;
                            if (!xdaVar2.d) {
                                j += 100000;
                            }
                            long j2 = xdaVar4 == xdaVar3 ? -200000L : 0L;
                            if (!xdaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || xdaVar2 == xdaVar4) ? j + xdaVar2.b : yda.v1.indexOf(xdaVar2) * 10000, (!z3 || xdaVar3 == yda.x1) ? xdaVar3.b + j2 : yda.v1.indexOf(xdaVar3) * 10000);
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
                    xda xdaVar2 = (xda) arrayList.get(i2);
                    if (!xdaVar2.c && SystemClock.elapsedRealtime() - xdaVar2.e >= 120000) {
                        xdaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(xdaVar2.a, new vy8(xdaVar2, b));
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
        cr3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        yda.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        jq7.e().b(this, jq7.L4);
        jq7.e().b(this, jq7.J4);
        jq7.e().b(this, jq7.K4);
        jq7.f(this.currentAccount).b(this, jq7.V1);
        boolean z = false;
        if (rd7.g1().getBoolean("proxy_enabled", false) && !yda.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        n0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.e().n(this, jq7.L4);
        jq7.e().n(this, jq7.J4);
        jq7.e().n(this, jq7.K4);
        jq7.f(this.currentAccount).n(this, jq7.V1);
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
