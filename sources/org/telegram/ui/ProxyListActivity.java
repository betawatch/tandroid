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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements ax7 {
    public int H;
    public final ArrayList I;
    public final ArrayList J;
    public boolean K;
    public n82 a;
    public ch9 b;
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
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setTitle(fj6.M0(2131746132, null));
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 7));
        this.a = new n82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        ((re3) this.b.getItemAnimator()).C = false;
        ((re3) this.b.getItemAnimator()).o = i63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new xb6(1, false));
        frameLayout.addView(this.b, euh.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new el4(this, (byte) 29));
        this.b.setOnItemLongClickListener(new k79(this));
        mva B = this.simpleActionBar.B();
        B.b(1, R.drawable.msg_share, null, null, nm.M(54.0f), null).setContentDescription(fj6.M0(2131744266, null));
        B.b(0, R.drawable.msg_delete, null, null, nm.M(54.0f), null).setContentDescription(fj6.M0(2131751521, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new hb2(this, context, (byte) 3));
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mg9 mg9Var;
        zoa zoaVar;
        mg9 mg9Var2;
        boolean z = false;
        if (i == ex7.L4) {
            this.b.P(new px(this, (byte) 15));
            p0(false);
            return;
        }
        if (i == ex7.J4) {
            p0(true);
            return;
        }
        int i3 = ex7.V1;
        ArrayList arrayList = this.J;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (zoaVar = apa.x1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(zoaVar);
                if (indexOf >= 0 && (mg9Var2 = (mg9) this.b.N(indexOf + this.n)) != null) {
                    ((p79) mg9Var2.a).b();
                }
                if (this.c == 3) {
                    p0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != ex7.K4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((zoa) objArr[0]);
        if (indexOf2 >= 0 && (mg9Var = (mg9) this.b.N(indexOf2 + this.n)) != null) {
            ((p79) mg9Var.a).b();
        }
        if (!this.K) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                zoa zoaVar2 = (zoa) obj;
                if (zoaVar2.c || zoaVar2.e == 0) {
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
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 262156, new Class[]{p79.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bne) null, yle.m6));
        arrayList.add(new cne(this.b, 262156, new Class[]{p79.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bne) null, yle.t6));
        arrayList.add(new cne(this.b, 262156, new Class[]{p79.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bne) null, yle.q6));
        arrayList.add(new cne(this.b, 262156, new Class[]{p79.class}, new String[]{"valueTextView"}, (Drawable[]) null, (bne) null, yle.j7));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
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
            apa.i((zoa) obj);
        }
        this.d = false;
        ex7 e = ex7.e();
        int i2 = ex7.J4;
        e.n(this, i2);
        ex7.e().k(i2, new Object[0]);
        ex7.e().b(this, i2);
        p0(true);
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    public final void o0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.J;
        if (i == i2) {
            if (apa.x1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new w79());
                    return;
                }
                apa.x1 = (zoa) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = mk7.g1().edit();
                    apa.x1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            p0(true);
            mk7.g1();
            ((tie) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = mk7.g1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, apa.x1.a);
            ex7 e = ex7.e();
            int i3 = ex7.J4;
            e.n(this, i3);
            ex7.e().k(i3, new Object[0]);
            ex7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                mg9 mg9Var = (mg9) this.b.N(i4);
                if (mg9Var != null) {
                    ((p79) mg9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !apa.W0;
            apa.W0 = z;
            ((tie) view).setChecked(z);
            apa.z();
            p0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new w79());
                return;
            }
            if (i == this.H) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fj6.M0(2131751502, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.X = M0;
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                zeVar.V = fj6.M0(2131751432, null);
                alertDialog$Builder.j(fj6.M0(2131751521, null), new k79(this));
                showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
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
        zoa zoaVar = (zoa) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = mk7.g1().edit();
        zoaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        apa.x1 = zoaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            mg9 mg9Var2 = (mg9) this.b.N(i5);
            if (mg9Var2 != null) {
                p79 p79Var = (p79) mg9Var2.a;
                p79Var.setChecked(p79Var.d == zoaVar);
                p79Var.b();
            }
        }
        p0(false);
        mg9 mg9Var3 = (mg9) this.b.N(this.useProxyRow);
        if (mg9Var3 != null) {
            ((tie) mg9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, apa.x1.a);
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
        bu3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        apa.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        ex7.e().b(this, ex7.L4);
        ex7.e().b(this, ex7.J4);
        ex7.e().b(this, ex7.K4);
        ex7.f(this.currentAccount).b(this, ex7.V1);
        boolean z = false;
        if (mk7.g1().getBoolean("proxy_enabled", false) && !apa.v1.isEmpty()) {
            z = true;
        }
        this.d = z;
        p0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.e().n(this, ex7.L4);
        ex7.e().n(this, ex7.J4);
        ex7.e().n(this, ex7.K4);
        ex7.f(this.currentAccount).n(this, ex7.V1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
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
        n82 n82Var;
        final boolean z2;
        this.e = 1;
        byte b = 0;
        this.useProxyRow = 0;
        if (!this.d || apa.x1 == null || apa.v1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (apa.W0) {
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
                    arrayList.addAll(apa.v1);
                    if (this.K) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            zoa zoaVar = (zoa) obj;
                            if (zoaVar.c || zoaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.K = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: l79
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            zoa zoaVar2 = (zoa) obj2;
                            zoa zoaVar3 = (zoa) obj3;
                            zoa zoaVar4 = apa.x1;
                            long j = zoaVar4 == zoaVar2 ? -200000L : 0L;
                            if (!zoaVar2.d) {
                                j += 100000;
                            }
                            long j2 = zoaVar4 == zoaVar3 ? -200000L : 0L;
                            if (!zoaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || zoaVar2 == zoaVar4) ? j + zoaVar2.b : apa.v1.indexOf(zoaVar2) * 10000, (!z3 || zoaVar3 == apa.x1) ? zoaVar3.b + j2 : apa.v1.indexOf(zoaVar3) * 10000);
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
                    zoa zoaVar2 = (zoa) arrayList.get(i2);
                    if (!zoaVar2.c && SystemClock.elapsedRealtime() - zoaVar2.e >= 120000) {
                        zoaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(zoaVar2.a, new m79(zoaVar2, b));
                    }
                }
                if (z || (n82Var = this.a) == null) {
                }
                n82Var.f();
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
