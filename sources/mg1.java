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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mg1 extends e {
    public static final Paint L = new Paint(1);
    public static final Paint M = new Paint(1);
    public static final Paint N = new Paint(1);
    public gg1 H;
    public ig1 I;
    public lg1 J;
    public kg1 K;
    public pta a;
    public kf9 b;
    public vc c;
    public boolean d;
    public int e;
    public String f;
    public z11 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public mg1(Bundle bundle) {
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
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131743123, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 20));
        this.a = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(n0()));
        if (b2 == null) {
            b2 = m0();
        }
        if (b2 != null) {
            this.r = null;
            if (b2.usernames != null) {
                int i = 0;
                while (true) {
                    if (i >= b2.usernames.size()) {
                        break;
                    }
                    g1d g1dVar = b2.usernames.get(i);
                    if (g1dVar != null && g1dVar.editable) {
                        this.r = g1dVar.username;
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
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setLayoutManager(new tb6());
        kf9 kf9Var2 = this.b;
        byte b = 2;
        vc vcVar = new vc(this, b);
        this.c = vcVar;
        kf9Var2.setAdapter(vcVar);
        cke.J(this.b, aje.c6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new m16(new t30(this, b)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, nqh.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new q8((byte) 21));
        this.b.setOnItemClickListener(new eg1(this));
        nm.i3(new nt0(this, (byte) 26), 40L);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(String str) {
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        kg1 kg1Var = this.K;
        if (kg1Var != null) {
            kg1Var.setVisibility(!TextUtils.isEmpty(str) ? 0 : 8);
            lg1 lg1Var = this.J;
            if (lg1Var != null) {
                int i = lg1.f;
                lg1Var.a();
            }
        }
        z11 z11Var = this.h;
        if (z11Var != null) {
            nm.r(z11Var);
            this.h = null;
            this.f = null;
            if (this.e != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.e, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                kg1 kg1Var2 = this.K;
                if (kg1Var2 != null) {
                    kg1Var2.setText(ki6.M0(2131743105, null));
                    kg1 kg1Var3 = this.K;
                    int i2 = aje.j7;
                    kg1Var3.setTag(Integer.valueOf(i2));
                    cke.X(this.K, i2, null);
                    lg1 lg1Var2 = this.J;
                    if (lg1Var2 != null) {
                        int i3 = lg1.f;
                        lg1Var2.a();
                        return false;
                    }
                }
            } else {
                for (int i4 = 0; i4 < str.length(); i4++) {
                    char charAt = str.charAt(i4);
                    if (i4 == 0 && charAt >= '0' && charAt <= '9') {
                        kg1 kg1Var4 = this.K;
                        if (kg1Var4 != null) {
                            kg1Var4.setText(ki6.M0(2131743101, null));
                            kg1 kg1Var5 = this.K;
                            int i5 = aje.j7;
                            kg1Var5.setTag(Integer.valueOf(i5));
                            cke.X(this.K, i5, null);
                            lg1 lg1Var3 = this.J;
                            if (lg1Var3 != null) {
                                int i6 = lg1.f;
                                lg1Var3.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        kg1 kg1Var6 = this.K;
                        if (kg1Var6 != null) {
                            kg1Var6.setText(ki6.M0(2131743105, null));
                            kg1 kg1Var7 = this.K;
                            int i7 = aje.j7;
                            kg1Var7.setTag(Integer.valueOf(i7));
                            cke.X(this.K, i7, null);
                            lg1 lg1Var4 = this.J;
                            if (lg1Var4 != null) {
                                int i8 = lg1.f;
                                lg1Var4.a();
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (str == null || str.length() < 4) {
            kg1 kg1Var8 = this.K;
            if (kg1Var8 != null) {
                kg1Var8.setText(ki6.M0(2131743103, null));
                kg1 kg1Var9 = this.K;
                int i9 = aje.j7;
                kg1Var9.setTag(Integer.valueOf(i9));
                cke.X(this.K, i9, null);
                lg1 lg1Var5 = this.J;
                if (lg1Var5 != null) {
                    int i10 = lg1.f;
                    lg1Var5.a();
                }
            }
        } else {
            if (str.length() <= 32) {
                String str2 = m0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                kg1 kg1Var10 = this.K;
                if (equals) {
                    if (kg1Var10 != null) {
                        kg1Var10.setText(ki6.a0("UsernameAvailable", null, 2131743116, str));
                        kg1 kg1Var11 = this.K;
                        int i11 = aje.q6;
                        kg1Var11.setTag(Integer.valueOf(i11));
                        cke.X(this.K, i11, null);
                        lg1 lg1Var6 = this.J;
                        if (lg1Var6 != null) {
                            int i12 = lg1.f;
                            lg1Var6.a();
                        }
                    }
                    return true;
                }
                if (kg1Var10 != null) {
                    kg1Var10.setText(ki6.M0(2131743115, null));
                    kg1 kg1Var12 = this.K;
                    int i13 = aje.z6;
                    kg1Var12.setTag(Integer.valueOf(i13));
                    cke.X(this.K, i13, null);
                    lg1 lg1Var7 = this.J;
                    if (lg1Var7 != null) {
                        int i14 = lg1.f;
                        lg1Var7.a();
                    }
                }
                this.f = str;
                z11 z11Var2 = new z11(this, str, (byte) 20);
                this.h = z11Var2;
                nm.i3(z11Var2, 300L);
                return true;
            }
            kg1 kg1Var13 = this.K;
            if (kg1Var13 != null) {
                kg1Var13.setText(ki6.M0(2131743104, null));
                kg1 kg1Var14 = this.K;
                int i15 = aje.j7;
                kg1Var14.setTag(Integer.valueOf(i15));
                cke.X(this.K, i15, null);
                lg1 lg1Var8 = this.J;
                if (lg1Var8 != null) {
                    int i16 = lg1.f;
                    lg1Var8.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void l0(boolean z) {
        gg1 gg1Var = this.H;
        if (gg1Var != null) {
            if (!gg1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.H.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.H.a.requestFocus();
            if (z) {
                nm.J3(this.H.a);
            }
        }
    }

    public final qzc m0() {
        long j = this.y;
        int i = this.currentAccount;
        return j != 0 ? gj7.w1(i).b2(Long.valueOf(j)) : b6f.h(i).f();
    }

    public final long n0() {
        long j = this.y;
        return j != 0 ? j : b6f.h(this.currentAccount).e();
    }

    public final void o0(String str) {
        tjd tjdVar = new tjd();
        tjdVar.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tjdVar, new dp0((Object) this, (Object) str, (Object) tjdVar, (byte) 10), 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (gj7.g1().getBoolean("view_animations", true)) {
            return;
        }
        l0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            l0(false);
        }
    }

    public final /* synthetic */ void p0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void q0(ze zeVar, qzc qzcVar) {
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(qzcVar);
        gj7.w1(this.currentAccount).q4(arrayList, false);
        xl7.b0(this.currentAccount).r1(arrayList, null, false, true);
        b6f.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void r0(ze zeVar, TLRPC.TL_error tL_error, nnd nndVar) {
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        qk.c0(this.currentAccount, tL_error, this, nndVar, new Object[0]);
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
        if (!this.r.isEmpty() && !k0(this.r)) {
            u0();
            return;
        }
        qzc m0 = m0();
        if (getParentActivity() == null || m0 == null) {
            return;
        }
        String p = n6f.p(m0);
        if (p == null) {
            p = "";
        }
        if (p.equals(this.r)) {
            finishFragment();
            return;
        }
        ze zeVar = new ze(3, null, getParentActivity());
        nnd nndVar = new nnd();
        nndVar.username = this.r;
        yv7 f = yv7.f(this.currentAccount);
        int i = gj7.A5;
        f.k(2, 1);
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(nndVar, new dp0((Object) this, (Object) zeVar, (Object) nndVar, (byte) 11), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        zeVar.setOnCancelListener(new xu0(this, sendRequest, b));
        zeVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        upd updVar;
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
                if (((g1d) arrayList.get(i)).active) {
                    arrayList3.add(((g1d) arrayList.get(i)).username);
                }
                i++;
            }
            int i2 = 0;
            while (true) {
                arrayList2 = this.w;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (((g1d) arrayList2.get(i2)).active) {
                    arrayList3.add(((g1d) arrayList2.get(i2)).username);
                }
                i2++;
            }
            long j = this.y;
            if (j == 0) {
                nld nldVar = new nld();
                nldVar.order = new ArrayList<>();
                nldVar.order = arrayList3;
                updVar = nldVar;
            } else {
                upd updVar2 = new upd();
                updVar2.order = new ArrayList<>();
                updVar2.bot = gj7.w1(this.currentAccount).s1(j);
                updVar2.order = arrayList3;
                updVar = updVar2;
            }
            getConnectionsManager().sendRequest(updVar, new ag1(b));
            ArrayList<g1d> arrayList4 = new ArrayList<>();
            arrayList4.addAll(arrayList);
            arrayList4.addAll(arrayList2);
            qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(n0()));
            b2.usernames = arrayList4;
            gj7.w1(this.currentAccount).p4(b2, false, true);
        }
    }

    public final void u0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof zl5) && i == 0) {
                nm.G3(((zl5) childAt).getTextView());
            } else if (childAt instanceof lg1) {
                nm.G3(childAt);
            } else if (childAt instanceof gg1) {
                gg1 gg1Var = (gg1) childAt;
                nm.G3(gg1Var.a);
                nm.G3(gg1Var.b);
            }
        }
        oy0.H.a();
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
        g1d g1dVar;
        int min;
        int i2 = i - 4;
        if (i2 >= 0) {
            ArrayList arrayList = this.w;
            if (i2 >= arrayList.size() || (g1dVar = (g1d) arrayList.get(i2)) == null) {
                return;
            }
            g1dVar.active = z;
            int i3 = -1;
            if (!z) {
                int i4 = -1;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    if (((g1d) arrayList.get(i5)).active) {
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
                } else if (!((g1d) arrayList.get(i6)).active) {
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
                            nm.E3(childAt);
                        }
                        if (childAt instanceof ig1) {
                            ig1 ig1Var = (ig1) childAt;
                            ig1Var.setLoading(this.x.contains(g1dVar.username));
                            g1d g1dVar2 = ig1Var.w;
                            if (g1dVar2 != null) {
                                ig1Var.a(g1dVar2, ig1Var.x, true, ig1Var.y);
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
            vc vcVar = this.c;
            int i8 = i3 - 4;
            ArrayList arrayList2 = ((mg1) vcVar.d).w;
            if (i2 >= arrayList2.size() || i8 >= arrayList2.size()) {
                return;
            }
            arrayList2.add(i8, (g1d) arrayList2.remove(i2));
            vcVar.j(i, i3);
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                vcVar.g(i9 + 4);
            }
        }
    }

    public final void w0(g1d g1dVar, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i) == g1dVar) {
                v0(i + 4, z, z2);
                return;
            }
            i++;
        }
    }
}
