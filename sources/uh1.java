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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uh1 extends e {
    public static final Paint L = new Paint(1);
    public static final Paint M = new Paint(1);
    public static final Paint N = new Paint(1);
    public oh1 H;
    public qh1 I;
    public th1 J;
    public sh1 K;
    public q4b a;
    public oo9 b;
    public zc c;
    public boolean d;
    public int e;
    public String f;
    public b31 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public uh1(Bundle bundle) {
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
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qo6.M0(2131743123, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 20));
        this.a = this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(n0()));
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
                    cgc cgcVar = b2.usernames.get(i);
                    if (cgcVar != null && cgcVar.editable) {
                        this.r = cgcVar.username;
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
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setLayoutManager(new xh6());
        oo9 oo9Var2 = this.b;
        byte b = 2;
        zc zcVar = new zc(this, b);
        this.c = zcVar;
        oo9Var2.setAdapter(zcVar);
        qsd.J(this.b, ord.c6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new e76(new i40(this, b)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, tzg.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new s8((byte) 21));
        this.b.setOnItemClickListener(new mh1(this));
        an.i3(new lu0(this, (byte) 26), 40L);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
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
        sh1 sh1Var = this.K;
        if (sh1Var != null) {
            sh1Var.setVisibility(!TextUtils.isEmpty(str) ? 0 : 8);
            th1 th1Var = this.J;
            if (th1Var != null) {
                int i = th1.f;
                th1Var.a();
            }
        }
        b31 b31Var = this.h;
        if (b31Var != null) {
            an.r(b31Var);
            this.h = null;
            this.f = null;
            if (this.e != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.e, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                sh1 sh1Var2 = this.K;
                if (sh1Var2 != null) {
                    sh1Var2.setText(qo6.M0(2131743105, null));
                    sh1 sh1Var3 = this.K;
                    int i2 = ord.j7;
                    sh1Var3.setTag(Integer.valueOf(i2));
                    qsd.X(this.K, i2, null);
                    th1 th1Var2 = this.J;
                    if (th1Var2 != null) {
                        int i3 = th1.f;
                        th1Var2.a();
                        return false;
                    }
                }
            } else {
                for (int i4 = 0; i4 < str.length(); i4++) {
                    char charAt = str.charAt(i4);
                    if (i4 == 0 && charAt >= '0' && charAt <= '9') {
                        sh1 sh1Var4 = this.K;
                        if (sh1Var4 != null) {
                            sh1Var4.setText(qo6.M0(2131743101, null));
                            sh1 sh1Var5 = this.K;
                            int i5 = ord.j7;
                            sh1Var5.setTag(Integer.valueOf(i5));
                            qsd.X(this.K, i5, null);
                            th1 th1Var3 = this.J;
                            if (th1Var3 != null) {
                                int i6 = th1.f;
                                th1Var3.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        sh1 sh1Var6 = this.K;
                        if (sh1Var6 != null) {
                            sh1Var6.setText(qo6.M0(2131743105, null));
                            sh1 sh1Var7 = this.K;
                            int i7 = ord.j7;
                            sh1Var7.setTag(Integer.valueOf(i7));
                            qsd.X(this.K, i7, null);
                            th1 th1Var4 = this.J;
                            if (th1Var4 != null) {
                                int i8 = th1.f;
                                th1Var4.a();
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (str == null || str.length() < 4) {
            sh1 sh1Var8 = this.K;
            if (sh1Var8 != null) {
                sh1Var8.setText(qo6.M0(2131743103, null));
                sh1 sh1Var9 = this.K;
                int i9 = ord.j7;
                sh1Var9.setTag(Integer.valueOf(i9));
                qsd.X(this.K, i9, null);
                th1 th1Var5 = this.J;
                if (th1Var5 != null) {
                    int i10 = th1.f;
                    th1Var5.a();
                }
            }
        } else {
            if (str.length() <= 32) {
                String str2 = m0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                sh1 sh1Var10 = this.K;
                if (equals) {
                    if (sh1Var10 != null) {
                        sh1Var10.setText(qo6.a0("UsernameAvailable", null, 2131743116, str));
                        sh1 sh1Var11 = this.K;
                        int i11 = ord.q6;
                        sh1Var11.setTag(Integer.valueOf(i11));
                        qsd.X(this.K, i11, null);
                        th1 th1Var6 = this.J;
                        if (th1Var6 != null) {
                            int i12 = th1.f;
                            th1Var6.a();
                        }
                    }
                    return true;
                }
                if (sh1Var10 != null) {
                    sh1Var10.setText(qo6.M0(2131743115, null));
                    sh1 sh1Var12 = this.K;
                    int i13 = ord.z6;
                    sh1Var12.setTag(Integer.valueOf(i13));
                    qsd.X(this.K, i13, null);
                    th1 th1Var7 = this.J;
                    if (th1Var7 != null) {
                        int i14 = th1.f;
                        th1Var7.a();
                    }
                }
                this.f = str;
                b31 b31Var2 = new b31(this, str, (byte) 20);
                this.h = b31Var2;
                an.i3(b31Var2, 300L);
                return true;
            }
            sh1 sh1Var13 = this.K;
            if (sh1Var13 != null) {
                sh1Var13.setText(qo6.M0(2131743104, null));
                sh1 sh1Var14 = this.K;
                int i15 = ord.j7;
                sh1Var14.setTag(Integer.valueOf(i15));
                qsd.X(this.K, i15, null);
                th1 th1Var8 = this.J;
                if (th1Var8 != null) {
                    int i16 = th1.f;
                    th1Var8.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void l0(boolean z) {
        oh1 oh1Var = this.H;
        if (oh1Var != null) {
            if (!oh1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.H.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.H.a.requestFocus();
            if (z) {
                an.J3(this.H.a);
            }
        }
    }

    public final TLRPC.User m0() {
        long j = this.y;
        int i = this.currentAccount;
        return j != 0 ? kq7.w1(i).b2(Long.valueOf(j)) : mfe.h(i).f();
    }

    public final long n0() {
        long j = this.y;
        return j != 0 ? j : mfe.h(this.currentAccount).e();
    }

    public final void o0(String str) {
        jrc jrcVar = new jrc();
        jrcVar.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(jrcVar, new aq0((Object) this, (Object) str, (Object) jrcVar, (byte) 11), 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (kq7.g1().getBoolean("view_animations", true)) {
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

    public final void q0(df dfVar, TLRPC.User user) {
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        kq7.w1(this.currentAccount).q4(arrayList, false);
        at7.b0(this.currentAccount).r1(arrayList, null, false, true);
        mfe.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void r0(df dfVar, TLRPC.TL_error tL_error, ivc ivcVar) {
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        dl.c0(this.currentAccount, tL_error, this, ivcVar, new Object[0]);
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
        TLRPC.User m0 = m0();
        if (getParentActivity() == null || m0 == null) {
            return;
        }
        String p = zfe.p(m0);
        if (p == null) {
            p = "";
        }
        if (p.equals(this.r)) {
            finishFragment();
            return;
        }
        df dfVar = new df(3, null, getParentActivity());
        ivc ivcVar = new ivc();
        ivcVar.username = this.r;
        e38 f = e38.f(this.currentAccount);
        int i = kq7.A5;
        f.k(2, 1);
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(ivcVar, new aq0((Object) this, (Object) dfVar, (Object) ivcVar, (byte) 10), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        dfVar.setOnCancelListener(new xv0(this, sendRequest, b));
        dfVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        rxc rxcVar;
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
                if (((cgc) arrayList.get(i)).active) {
                    arrayList3.add(((cgc) arrayList.get(i)).username);
                }
                i++;
            }
            int i2 = 0;
            while (true) {
                arrayList2 = this.w;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (((cgc) arrayList2.get(i2)).active) {
                    arrayList3.add(((cgc) arrayList2.get(i2)).username);
                }
                i2++;
            }
            long j = this.y;
            if (j == 0) {
                itc itcVar = new itc();
                itcVar.order = new ArrayList<>();
                itcVar.order = arrayList3;
                rxcVar = itcVar;
            } else {
                rxc rxcVar2 = new rxc();
                rxcVar2.order = new ArrayList<>();
                rxcVar2.bot = kq7.w1(this.currentAccount).s1(j);
                rxcVar2.order = arrayList3;
                rxcVar = rxcVar2;
            }
            getConnectionsManager().sendRequest(rxcVar, new cj2(b));
            ArrayList<cgc> arrayList4 = new ArrayList<>();
            arrayList4.addAll(arrayList);
            arrayList4.addAll(arrayList2);
            TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(n0()));
            b2.usernames = arrayList4;
            kq7.w1(this.currentAccount).p4(b2, false, true);
        }
    }

    public final void u0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof or5) && i == 0) {
                an.G3(((or5) childAt).getTextView());
            } else if (childAt instanceof th1) {
                an.G3(childAt);
            } else if (childAt instanceof oh1) {
                oh1 oh1Var = (oh1) childAt;
                an.G3(oh1Var.a);
                an.G3(oh1Var.b);
            }
        }
        oz0.H.a();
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
        cgc cgcVar;
        int min;
        int i2 = i - 4;
        if (i2 >= 0) {
            ArrayList arrayList = this.w;
            if (i2 >= arrayList.size() || (cgcVar = (cgc) arrayList.get(i2)) == null) {
                return;
            }
            cgcVar.active = z;
            int i3 = -1;
            if (!z) {
                int i4 = -1;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    if (((cgc) arrayList.get(i5)).active) {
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
                } else if (!((cgc) arrayList.get(i6)).active) {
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
                            an.E3(childAt);
                        }
                        if (childAt instanceof qh1) {
                            qh1 qh1Var = (qh1) childAt;
                            qh1Var.setLoading(this.x.contains(cgcVar.username));
                            cgc cgcVar2 = qh1Var.w;
                            if (cgcVar2 != null) {
                                qh1Var.a(cgcVar2, qh1Var.x, true, qh1Var.y);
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
            zc zcVar = this.c;
            int i8 = i3 - 4;
            ArrayList arrayList2 = ((uh1) zcVar.d).w;
            if (i2 >= arrayList2.size() || i8 >= arrayList2.size()) {
                return;
            }
            arrayList2.add(i8, (cgc) arrayList2.remove(i2));
            zcVar.j(i, i3);
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                zcVar.g(i9 + 4);
            }
        }
    }

    public final void w0(cgc cgcVar, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i) == cgcVar) {
                v0(i + 4, z, z2);
                return;
            }
            i++;
        }
    }
}
