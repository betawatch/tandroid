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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class ProxyListActivity extends org.telegram.ui.ActionBar.e implements nu7 {
    public int E;
    public final ArrayList F;
    public final ArrayList G;
    public boolean H;
    public t82 a;
    public ye9 b;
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
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setTitle(jh6.M0(2131746259, null));
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 4));
        this.a = new t82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        ((he3) this.b.getItemAnimator()).C = false;
        ((he3) this.b.getItemAnimator()).o = r63.f;
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new pa6(1, false));
        frameLayout.addView(this.b, b1f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new lk4(this, (byte) 28));
        this.b.setOnItemLongClickListener(new e59(this));
        wta A = this.simpleActionBar.A();
        A.b(1, R.drawable.msg_share, null, null, am.M(54.0f), null).setContentDescription(jh6.M0(2131744422, null));
        A.b(0, R.drawable.msg_delete, null, null, am.M(54.0f), null).setContentDescription(jh6.M0(2131751557, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new z58(this, context, (byte) 1));
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ie9 ie9Var;
        tma tmaVar;
        ie9 ie9Var2;
        boolean z = false;
        if (i == ru7.H4) {
            this.b.N(new cx(this, (byte) 15));
            i0(false);
            return;
        }
        if (i == ru7.F4) {
            i0(true);
            return;
        }
        int i3 = ru7.V1;
        ArrayList arrayList = this.G;
        if (i == i3) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.c != connectionState) {
                this.c = connectionState;
                if (this.b == null || (tmaVar = uma.w1) == null) {
                    return;
                }
                int indexOf = arrayList.indexOf(tmaVar);
                if (indexOf >= 0 && (ie9Var2 = (ie9) this.b.L(indexOf + this.n)) != null) {
                    ((i59) ie9Var2.a).b();
                }
                if (this.c == 3) {
                    i0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != ru7.G4 || this.b == null) {
            return;
        }
        int indexOf2 = arrayList.indexOf((tma) objArr[0]);
        if (indexOf2 >= 0 && (ie9Var = (ie9) this.b.L(indexOf2 + this.n)) != null) {
            ((i59) ie9Var.a).b();
        }
        if (!this.H) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                tma tmaVar2 = (tma) obj;
                if (tmaVar2.c || tmaVar2.e == 0) {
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
            uma.i((tma) obj);
        }
        this.d = false;
        ru7 e = ru7.e();
        int i2 = ru7.F4;
        e.n(this, i2);
        ru7.e().k(i2, new Object[0]);
        ru7.e().b(this, i2);
        i0(true);
        t82 t82Var = this.a;
        if (t82Var != null) {
            t82Var.h(this.useProxyRow, 0);
            this.a.F();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.b, 262156, new Class[]{i59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ixb) null, jwb.s6));
        arrayList.add(new jxb(this.b, 262156, new Class[]{i59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ixb) null, jwb.z6));
        arrayList.add(new jxb(this.b, 262156, new Class[]{i59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ixb) null, jwb.w6));
        arrayList.add(new jxb(this.b, 262156, new Class[]{i59.class}, new String[]{"valueTextView"}, (Drawable[]) null, (ixb) null, jwb.p7));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.M6));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.N6));
        return arrayList;
    }

    public final void h0(int i, View view) {
        int i2 = this.useProxyRow;
        ArrayList arrayList = this.G;
        if (i == i2) {
            if (uma.w1 == null) {
                if (arrayList.isEmpty()) {
                    presentFragment(new p59());
                    return;
                }
                uma.w1 = (tma) arrayList.get(0);
                if (!this.d) {
                    SharedPreferences.Editor edit = li7.e1().edit();
                    uma.w1.a.i(edit);
                    edit.commit();
                }
            }
            this.d = !this.d;
            i0(true);
            li7.e1();
            ((ftb) view).setChecked(this.d);
            SharedPreferences.Editor edit2 = li7.e1().edit();
            edit2.putBoolean("proxy_enabled", this.d);
            edit2.commit();
            ConnectionsManager.setProxySettings(this.d, uma.w1.a);
            ru7 e = ru7.e();
            int i3 = ru7.F4;
            e.n(this, i3);
            ru7.e().k(i3, new Object[0]);
            ru7.e().b(this, i3);
            for (int i4 = this.n; i4 < this.r; i4++) {
                ie9 ie9Var = (ie9) this.b.L(i4);
                if (ie9Var != null) {
                    ((i59) ie9Var.a).b();
                }
            }
            return;
        }
        if (i == this.w) {
            boolean z = !uma.V0;
            uma.V0 = z;
            ((ftb) view).setChecked(z);
            uma.x();
            i0(true);
            return;
        }
        if (i < this.n || i >= this.r) {
            if (i == this.proxyAddRow) {
                presentFragment(new p59());
                return;
            }
            if (i == this.E) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = jh6.M0(2131751538, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.U = M0;
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                ceVar.S = jh6.M0(2131751468, null);
                alertDialog$Builder.j(jh6.M0(2131751557, null), new e59(this));
                showDialog(ceVar);
                TextView textView = (TextView) ceVar.d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, null);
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
        tma tmaVar = (tma) arrayList.get(i - this.n);
        this.d = true;
        SharedPreferences.Editor edit3 = li7.e1().edit();
        tmaVar.a.i(edit3);
        edit3.putBoolean("proxy_enabled", this.d);
        edit3.commit();
        uma.w1 = tmaVar;
        for (int i5 = this.n; i5 < this.r; i5++) {
            ie9 ie9Var2 = (ie9) this.b.L(i5);
            if (ie9Var2 != null) {
                i59 i59Var = (i59) ie9Var2.a;
                i59Var.setChecked(i59Var.d == tmaVar);
                i59Var.b();
            }
        }
        i0(false);
        ie9 ie9Var3 = (ie9) this.b.L(this.useProxyRow);
        if (ie9Var3 != null) {
            ((ftb) ie9Var3.a).setChecked(true);
        }
        ConnectionsManager.setProxySettings(this.d, uma.w1.a);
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
        if (!this.d || uma.w1 == null || uma.u1.size() <= 1) {
            this.w = -1;
            this.x = -1;
            this.y = -1;
        } else {
            int i3 = this.e;
            int i4 = i3 + 1;
            this.e = i4;
            this.w = i3;
            if (uma.V0) {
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
                    arrayList.addAll(uma.u1);
                    if (this.H) {
                        z2 = false;
                    } else {
                        int size2 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList.get(i7);
                            i7++;
                            tma tmaVar = (tma) obj;
                            if (tmaVar.c || tmaVar.e == 0) {
                                z2 = true;
                                break;
                            }
                        }
                        z2 = false;
                        if (!z2) {
                            this.H = true;
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: f59
                        @Override // java.util.Comparator
                        public final int compare(Object obj2, Object obj3) {
                            tma tmaVar2 = (tma) obj2;
                            tma tmaVar3 = (tma) obj3;
                            tma tmaVar4 = uma.w1;
                            long j = tmaVar4 == tmaVar2 ? -200000L : 0L;
                            if (!tmaVar2.d) {
                                j += 100000;
                            }
                            long j2 = tmaVar4 == tmaVar3 ? -200000L : 0L;
                            if (!tmaVar3.d) {
                                j2 += 100000;
                            }
                            boolean z3 = z2;
                            return Long.compare((!z3 || tmaVar2 == tmaVar4) ? j + tmaVar2.b : uma.u1.indexOf(tmaVar2) * 10000, (!z3 || tmaVar3 == uma.w1) ? tmaVar3.b + j2 : uma.u1.indexOf(tmaVar3) * 10000);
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
                    tma tmaVar2 = (tma) arrayList.get(i2);
                    if (!tmaVar2.c && SystemClock.elapsedRealtime() - tmaVar2.e >= 120000) {
                        tmaVar2.c = true;
                        ConnectionsManager.getInstance(this.currentAccount).checkProxy(tmaVar2.a, new g59(tmaVar2, b));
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
        us3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        uma.t();
        this.c = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        ru7.e().b(this, ru7.H4);
        ru7.e().b(this, ru7.F4);
        ru7.e().b(this, ru7.G4);
        ru7.f(this.currentAccount).b(this, ru7.V1);
        boolean z = false;
        if (li7.e1().getBoolean("proxy_enabled", false) && !uma.u1.isEmpty()) {
            z = true;
        }
        this.d = z;
        i0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.e().n(this, ru7.H4);
        ru7.e().n(this, ru7.F4);
        ru7.e().n(this, ru7.G4);
        ru7.f(this.currentAccount).n(this, ru7.V1);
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
