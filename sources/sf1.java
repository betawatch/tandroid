// default package

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sf1 extends e {
    public static final Paint L = new Paint(1);
    public static final Paint M = new Paint(1);
    public static final Paint N = new Paint(1);
    public mf1 H;
    public of1 I;
    public rf1 J;
    public qf1 K;
    public vja a;
    public a89 b;
    public xc c;
    public boolean d;
    public int e;
    public String f;
    public k11 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public sf1(Bundle bundle) {
        super(bundle);
        this.r = "";
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        if (bundle != null) {
            this.y = bundle.getLong("bot_id");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131743025, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 20));
        this.a = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        w8d b2 = rd7.w1(this.currentAccount).b2(Long.valueOf(l0()));
        if (b2 == null) {
            b2 = k0();
        }
        byte b = 0;
        if (b2 != null) {
            this.r = null;
            if (b2.usernames != null) {
                int i = 0;
                while (true) {
                    if (i >= b2.usernames.size()) {
                        break;
                    }
                    wad wadVar = b2.usernames.get(i);
                    if (wadVar != null && wadVar.editable) {
                        this.r = wadVar.username;
                        break;
                    }
                    i++;
                }
            }
            String str2 = this.r;
            if (str2 == null && (str = b2.username) != null) {
                this.r = str;
                str2 = str;
            }
            if (str2 == null) {
                this.r = "";
            }
            this.s.clear();
            ArrayList arrayList = this.w;
            arrayList.clear();
            for (int i2 = 0; i2 < b2.usernames.size(); i2++) {
                if (b2.usernames.get(i2).active) {
                    arrayList.add(b2.usernames.get(i2));
                }
            }
            for (int i3 = 0; i3 < b2.usernames.size(); i3++) {
                if (!b2.usernames.get(i3).active) {
                    arrayList.add(b2.usernames.get(i3));
                }
            }
        }
        this.fragmentView = new FrameLayout(context);
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.z1();
        this.b.setLayoutManager(new h66());
        a89 a89Var2 = this.b;
        byte b3 = 2;
        xc xcVar = new xc(this, b3);
        this.c = xcVar;
        a89Var2.setAdapter(xcVar);
        fwe.J(this.b, eve.c6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new zv5(new n30(this, b3)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, f2i.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new s8((byte) 21));
        this.b.setOnItemClickListener(new kf1(this, b));
        pm.i3(new zs0(this, (byte) 26), 40L);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final boolean i0(String str) {
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        qf1 qf1Var = this.K;
        if (qf1Var != null) {
            qf1Var.setVisibility(!TextUtils.isEmpty(str) ? 0 : 8);
            rf1 rf1Var = this.J;
            if (rf1Var != null) {
                int i = rf1.f;
                rf1Var.a();
            }
        }
        k11 k11Var = this.h;
        if (k11Var != null) {
            pm.r(k11Var);
            this.h = null;
            this.f = null;
            if (this.e != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.e, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                qf1 qf1Var2 = this.K;
                if (qf1Var2 != null) {
                    qf1Var2.setText(md6.M0(2131743007, null));
                    qf1 qf1Var3 = this.K;
                    int i2 = eve.j7;
                    qf1Var3.setTag(Integer.valueOf(i2));
                    fwe.X(this.K, i2, null);
                    rf1 rf1Var2 = this.J;
                    if (rf1Var2 != null) {
                        int i3 = rf1.f;
                        rf1Var2.a();
                        return false;
                    }
                }
            } else {
                for (int i4 = 0; i4 < str.length(); i4++) {
                    char charAt = str.charAt(i4);
                    if (i4 == 0 && charAt >= '0' && charAt <= '9') {
                        qf1 qf1Var4 = this.K;
                        if (qf1Var4 != null) {
                            qf1Var4.setText(md6.M0(2131743003, null));
                            qf1 qf1Var5 = this.K;
                            int i5 = eve.j7;
                            qf1Var5.setTag(Integer.valueOf(i5));
                            fwe.X(this.K, i5, null);
                            rf1 rf1Var3 = this.J;
                            if (rf1Var3 != null) {
                                int i6 = rf1.f;
                                rf1Var3.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        qf1 qf1Var6 = this.K;
                        if (qf1Var6 != null) {
                            qf1Var6.setText(md6.M0(2131743007, null));
                            qf1 qf1Var7 = this.K;
                            int i7 = eve.j7;
                            qf1Var7.setTag(Integer.valueOf(i7));
                            fwe.X(this.K, i7, null);
                            rf1 rf1Var4 = this.J;
                            if (rf1Var4 != null) {
                                int i8 = rf1.f;
                                rf1Var4.a();
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (str == null || str.length() < 4) {
            qf1 qf1Var8 = this.K;
            if (qf1Var8 != null) {
                qf1Var8.setText(md6.M0(2131743005, null));
                qf1 qf1Var9 = this.K;
                int i9 = eve.j7;
                qf1Var9.setTag(Integer.valueOf(i9));
                fwe.X(this.K, i9, null);
                rf1 rf1Var5 = this.J;
                if (rf1Var5 != null) {
                    int i10 = rf1.f;
                    rf1Var5.a();
                }
            }
        } else {
            if (str.length() <= 32) {
                String str2 = k0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                qf1 qf1Var10 = this.K;
                if (equals) {
                    if (qf1Var10 != null) {
                        qf1Var10.setText(md6.a0("UsernameAvailable", null, 2131743018, str));
                        qf1 qf1Var11 = this.K;
                        int i11 = eve.q6;
                        qf1Var11.setTag(Integer.valueOf(i11));
                        fwe.X(this.K, i11, null);
                        rf1 rf1Var6 = this.J;
                        if (rf1Var6 != null) {
                            int i12 = rf1.f;
                            rf1Var6.a();
                        }
                    }
                    return true;
                }
                if (qf1Var10 != null) {
                    qf1Var10.setText(md6.M0(2131743017, null));
                    qf1 qf1Var12 = this.K;
                    int i13 = eve.z6;
                    qf1Var12.setTag(Integer.valueOf(i13));
                    fwe.X(this.K, i13, null);
                    rf1 rf1Var7 = this.J;
                    if (rf1Var7 != null) {
                        int i14 = rf1.f;
                        rf1Var7.a();
                    }
                }
                this.f = str;
                k11 k11Var2 = new k11(this, str, (byte) 20);
                this.h = k11Var2;
                pm.i3(k11Var2, 300L);
                return true;
            }
            qf1 qf1Var13 = this.K;
            if (qf1Var13 != null) {
                qf1Var13.setText(md6.M0(2131743006, null));
                qf1 qf1Var14 = this.K;
                int i15 = eve.j7;
                qf1Var14.setTag(Integer.valueOf(i15));
                fwe.X(this.K, i15, null);
                rf1 rf1Var8 = this.J;
                if (rf1Var8 != null) {
                    int i16 = rf1.f;
                    rf1Var8.a();
                    return false;
                }
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        mf1 mf1Var = this.H;
        if (mf1Var != null) {
            if (!mf1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.H.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.H.a.requestFocus();
            if (z) {
                pm.J3(this.H.a);
            }
        }
    }

    public final w8d k0() {
        long j = this.y;
        int i = this.currentAccount;
        return j != 0 ? rd7.w1(i).b2(Long.valueOf(j)) : yhf.h(i).f();
    }

    public final long l0() {
        long j = this.y;
        return j != 0 ? j : yhf.h(this.currentAccount).e();
    }

    public final void m0(String str) {
        vvd vvdVar = new vvd();
        vvdVar.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(vvdVar, new to0((Object) this, (Object) str, (Object) vvdVar, (byte) 10), 2);
    }

    public final /* synthetic */ void n0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (rd7.g1().getBoolean("view_animations", true)) {
            return;
        }
        j0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            j0(false);
        }
    }

    public final void p0(bf bfVar, w8d w8dVar) {
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(w8dVar);
        rd7.w1(this.currentAccount).o4(arrayList, false);
        hg7.c0(this.currentAccount).s1(arrayList, null, false, true);
        yhf.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void r0(bf bfVar, bvb bvbVar, pzd pzdVar) {
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        sk.c0(this.currentAccount, bvbVar, this, pzdVar, new Object[0]);
        u0();
    }

    public final void s0() {
        if (this.y != 0) {
            finishFragment();
            return;
        }
        byte b = 1;
        if (this.r.startsWith("@")) {
            this.r = this.r.substring(1);
        }
        if (!this.r.isEmpty() && !i0(this.r)) {
            u0();
            return;
        }
        w8d k0 = k0();
        if (getParentActivity() == null || k0 == null) {
            return;
        }
        String p = hif.p(k0);
        if (p == null) {
            p = "";
        }
        if (p.equals(this.r)) {
            finishFragment();
            return;
        }
        bf bfVar = new bf(3, null, getParentActivity());
        pzd pzdVar = new pzd();
        pzdVar.username = this.r;
        jq7 f = jq7.f(this.currentAccount);
        int i = rd7.A5;
        f.k(2, 1);
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(pzdVar, new to0((Object) this, (Object) bfVar, (Object) pzdVar, (byte) 11), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        bfVar.setOnCancelListener(new ju0(this, sendRequest, b));
        bfVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        w1e w1eVar;
        if (this.d) {
            byte b = 0;
            this.d = false;
            ArrayList<String> arrayList3 = new ArrayList<>();
            int i = 0;
            while (true) {
                arrayList = this.s;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((wad) arrayList.get(i)).active) {
                    arrayList3.add(((wad) arrayList.get(i)).username);
                }
                i++;
            }
            int i2 = 0;
            while (true) {
                arrayList2 = this.w;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (((wad) arrayList2.get(i2)).active) {
                    arrayList3.add(((wad) arrayList2.get(i2)).username);
                }
                i2++;
            }
            long j = this.y;
            if (j == 0) {
                pxd pxdVar = new pxd();
                pxdVar.order = new ArrayList<>();
                pxdVar.order = arrayList3;
                w1eVar = pxdVar;
            } else {
                w1e w1eVar2 = new w1e();
                w1eVar2.order = new ArrayList<>();
                w1eVar2.bot = rd7.w1(this.currentAccount).s1(j);
                w1eVar2.order = arrayList3;
                w1eVar = w1eVar2;
            }
            getConnectionsManager().sendRequest(w1eVar, new gf1(b));
            ArrayList<wad> arrayList4 = new ArrayList<>();
            arrayList4.addAll(arrayList);
            arrayList4.addAll(arrayList2);
            w8d b2 = rd7.w1(this.currentAccount).b2(Long.valueOf(l0()));
            b2.usernames = arrayList4;
            rd7.w1(this.currentAccount).n4(b2, false, true);
        }
    }

    public final void u0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof bh5) && i == 0) {
                pm.G3(((bh5) childAt).getTextView());
            } else if (childAt instanceof rf1) {
                pm.G3(childAt);
            } else if (childAt instanceof mf1) {
                mf1 mf1Var = (mf1) childAt;
                pm.G3(mf1Var.a);
                pm.G3(mf1Var.b);
            }
        }
        yx0.H.a();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(int i, boolean z, boolean z2) {
        wad wadVar;
        int min;
        int i2 = i - 4;
        if (i2 >= 0) {
            ArrayList arrayList = this.w;
            if (i2 >= arrayList.size() || (wadVar = (wad) arrayList.get(i2)) == null) {
                return;
            }
            wadVar.active = z;
            int i3 = -1;
            if (!z) {
                int i4 = -1;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    if (((wad) arrayList.get(i5)).active) {
                        i4 = i5;
                    }
                }
                if (i4 >= 0) {
                    min = Math.min(arrayList.size() - 1, i4 + 1);
                    i3 = min + 4;
                }
                if (this.b != null) {
                }
                if (i3 >= 0) {
                    return;
                } else {
                    return;
                }
            }
            int i6 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    i6 = -1;
                    break;
                } else if (!((wad) arrayList.get(i6)).active) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 >= 0) {
                min = Math.max(0, i6 - 1);
                i3 = min + 4;
            }
            if (this.b != null) {
                int i7 = 0;
                while (true) {
                    if (i7 >= this.b.getChildCount()) {
                        break;
                    }
                    View childAt = this.b.getChildAt(i7);
                    this.b.getClass();
                    if (RecyclerView.U(childAt) == i) {
                        if (z2) {
                            pm.E3(childAt);
                        }
                        if (childAt instanceof of1) {
                            of1 of1Var = (of1) childAt;
                            of1Var.setLoading(this.x.contains(wadVar.username));
                            wad wadVar2 = of1Var.w;
                            if (wadVar2 != null) {
                                of1Var.a(wadVar2, of1Var.x, true, of1Var.y);
                            }
                        }
                    } else {
                        i7++;
                    }
                }
            }
            if (i3 >= 0 || i == i3) {
                return;
            }
            xc xcVar = this.c;
            int i8 = i3 - 4;
            ArrayList arrayList2 = ((sf1) xcVar.d).w;
            if (i2 >= arrayList2.size() || i8 >= arrayList2.size()) {
                return;
            }
            arrayList2.add(i8, (wad) arrayList2.remove(i2));
            xcVar.j(i, i3);
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                xcVar.g(i9 + 4);
            }
        }
    }

    public final void w0(wad wadVar, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i) == wadVar) {
                v0(i + 4, z, z2);
                return;
            }
            i++;
        }
    }
}
