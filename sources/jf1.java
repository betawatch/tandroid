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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jf1 extends e {
    public static final Paint I = new Paint(1);
    public static final Paint J = new Paint(1);
    public static final Paint K = new Paint(1);
    public df1 E;
    public ff1 F;
    public if1 G;
    public hf1 H;
    public nqa a;
    public tb9 b;
    public cf1 c;
    public boolean d;
    public int e;
    public String f;
    public l31 h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final long y;

    public jf1(Bundle bundle) {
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
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    public final boolean b0(String str) {
        if (str != null && str.startsWith("@")) {
            str = str.substring(1);
        }
        hf1 hf1Var = this.H;
        if (hf1Var != null) {
            hf1Var.setVisibility(!TextUtils.isEmpty(str) ? 0 : 8);
            if1 if1Var = this.G;
            if (if1Var != null) {
                int i = if1.f;
                if1Var.a();
            }
        }
        l31 l31Var = this.h;
        if (l31Var != null) {
            gl.r(l31Var);
            this.h = null;
            this.f = null;
            if (this.e != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.e, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                hf1 hf1Var2 = this.H;
                if (hf1Var2 != null) {
                    hf1Var2.setText(ve6.M0(2131743303, null));
                    hf1 hf1Var3 = this.H;
                    int i2 = ctb.p7;
                    hf1Var3.setTag(Integer.valueOf(i2));
                    aub.X(this.H, i2, null);
                    if1 if1Var2 = this.G;
                    if (if1Var2 != null) {
                        int i3 = if1.f;
                        if1Var2.a();
                        return false;
                    }
                }
            } else {
                for (int i4 = 0; i4 < str.length(); i4++) {
                    char charAt = str.charAt(i4);
                    if (i4 == 0 && charAt >= '0' && charAt <= '9') {
                        hf1 hf1Var4 = this.H;
                        if (hf1Var4 != null) {
                            hf1Var4.setText(ve6.M0(2131743299, null));
                            hf1 hf1Var5 = this.H;
                            int i5 = ctb.p7;
                            hf1Var5.setTag(Integer.valueOf(i5));
                            aub.X(this.H, i5, null);
                            if1 if1Var3 = this.G;
                            if (if1Var3 != null) {
                                int i6 = if1.f;
                                if1Var3.a();
                                return false;
                            }
                        }
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        hf1 hf1Var6 = this.H;
                        if (hf1Var6 != null) {
                            hf1Var6.setText(ve6.M0(2131743303, null));
                            hf1 hf1Var7 = this.H;
                            int i7 = ctb.p7;
                            hf1Var7.setTag(Integer.valueOf(i7));
                            aub.X(this.H, i7, null);
                            if1 if1Var4 = this.G;
                            if (if1Var4 != null) {
                                int i8 = if1.f;
                                if1Var4.a();
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (str == null || str.length() < 4) {
            hf1 hf1Var8 = this.H;
            if (hf1Var8 != null) {
                hf1Var8.setText(ve6.M0(2131743301, null));
                hf1 hf1Var9 = this.H;
                int i9 = ctb.p7;
                hf1Var9.setTag(Integer.valueOf(i9));
                aub.X(this.H, i9, null);
                if1 if1Var5 = this.G;
                if (if1Var5 != null) {
                    int i10 = if1.f;
                    if1Var5.a();
                }
            }
        } else {
            if (str.length() <= 32) {
                String str2 = d0().username;
                if (str2 == null) {
                    str2 = "";
                }
                boolean equals = str.equals(str2);
                hf1 hf1Var10 = this.H;
                if (equals) {
                    if (hf1Var10 != null) {
                        hf1Var10.setText(ve6.a0("UsernameAvailable", null, 2131743314, str));
                        hf1 hf1Var11 = this.H;
                        int i11 = ctb.w6;
                        hf1Var11.setTag(Integer.valueOf(i11));
                        aub.X(this.H, i11, null);
                        if1 if1Var6 = this.G;
                        if (if1Var6 != null) {
                            int i12 = if1.f;
                            if1Var6.a();
                        }
                    }
                    return true;
                }
                if (hf1Var10 != null) {
                    hf1Var10.setText(ve6.M0(2131743313, null));
                    hf1 hf1Var12 = this.H;
                    int i13 = ctb.F6;
                    hf1Var12.setTag(Integer.valueOf(i13));
                    aub.X(this.H, i13, null);
                    if1 if1Var7 = this.G;
                    if (if1Var7 != null) {
                        int i14 = if1.f;
                        if1Var7.a();
                    }
                }
                this.f = str;
                l31 l31Var2 = new l31(this, str, (byte) 17);
                this.h = l31Var2;
                gl.e3(l31Var2, 300L);
                return true;
            }
            hf1 hf1Var13 = this.H;
            if (hf1Var13 != null) {
                hf1Var13.setText(ve6.M0(2131743302, null));
                hf1 hf1Var14 = this.H;
                int i15 = ctb.p7;
                hf1Var14.setTag(Integer.valueOf(i15));
                aub.X(this.H, i15, null);
                if1 if1Var8 = this.G;
                if (if1Var8 != null) {
                    int i16 = if1.f;
                    if1Var8.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void c0(boolean z) {
        df1 df1Var = this.E;
        if (df1Var != null) {
            if (!df1Var.a.isFocused()) {
                EditTextBoldCursor editTextBoldCursor = this.E.a;
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            this.E.a.requestFocus();
            if (z) {
                gl.F3(this.E.a);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String str;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ve6.M0(2131743321, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 19));
        this.a = this.simpleActionBar.C(1, ve6.M0(2131745666, null), null, null);
        TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(e0()));
        if (X1 == null) {
            X1 = d0();
        }
        if (X1 != null) {
            this.r = null;
            if (X1.usernames != null) {
                int i = 0;
                while (true) {
                    if (i >= X1.usernames.size()) {
                        break;
                    }
                    TLRPC.TL_username tL_username = X1.usernames.get(i);
                    if (tL_username != null && tL_username.editable) {
                        this.r = tL_username.username;
                        break;
                    }
                    i++;
                }
            }
            String str2 = this.r;
            if (str2 == null && (str = X1.username) != null) {
                this.r = str;
                str2 = str;
            }
            if (str2 == null) {
                this.r = "";
            }
            this.s.clear();
            ArrayList arrayList = this.w;
            arrayList.clear();
            for (int i2 = 0; i2 < X1.usernames.size(); i2++) {
                if (X1.usernames.get(i2).active) {
                    arrayList.add(X1.usernames.get(i2));
                }
            }
            for (int i3 = 0; i3 < X1.usernames.size(); i3++) {
                if (!X1.usernames.get(i3).active) {
                    arrayList.add(X1.usernames.get(i3));
                }
            }
        }
        this.fragmentView = new FrameLayout(context);
        tb9 tb9Var = new tb9(context, null);
        this.b = tb9Var;
        tb9Var.x1();
        this.b.setLayoutManager(new b86());
        tb9 tb9Var2 = this.b;
        cf1 cf1Var = new cf1(this);
        this.c = cf1Var;
        tb9Var2.setAdapter(cf1Var);
        aub.J(this.b, ctb.i6, getResourceProvider());
        this.b.setSectionsDrawBackground(true);
        new ox5(new c20(this, (byte) 2)).h(this.b);
        ((FrameLayout) this.fragmentView).addView(this.b, uxe.c(-1.0f, -1));
        this.fragmentView.setOnTouchListener(new p8((byte) 23));
        this.b.setOnItemClickListener(new af1(this));
        gl.e3(new gs0(this, (byte) 25), 40L);
        return this.fragmentView;
    }

    public final TLRPC.User d0() {
        long j = this.y;
        int i = this.currentAccount;
        return j != 0 ? fg7.s1(i).X1(Long.valueOf(j)) : bgc.h(i).f();
    }

    public final long e0() {
        long j = this.y;
        return j != 0 ? j : bgc.h(this.currentAccount).e();
    }

    public final /* synthetic */ void f0(String str) {
        TL_account.checkUsername checkusername = new TL_account.checkUsername();
        checkusername.username = str;
        this.e = ConnectionsManager.getInstance(this.currentAccount).sendRequest(checkusername, new qn0((Object) this, (Object) str, (Object) checkusername, (byte) 11), 2);
    }

    public final /* synthetic */ void g0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(hd hdVar, TLRPC.User user) {
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(user);
        fg7.s1(this.currentAccount).j4(arrayList, false);
        vi7.a0(this.currentAccount).n1(arrayList, null, false, true);
        bgc.h(this.currentAccount).u(true);
        finishFragment();
    }

    public final void i0(hd hdVar, TLRPC.TL_error tL_error, TL_account.updateUsername updateusername) {
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        ij.c0(this.currentAccount, tL_error, this, updateusername, new Object[0]);
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.y != 0) {
            finishFragment();
            return;
        }
        byte b = 1;
        if (this.r.startsWith("@")) {
            this.r = this.r.substring(1);
        }
        if (!this.r.isEmpty() && !b0(this.r)) {
            l0();
            return;
        }
        TLRPC.User d0 = d0();
        if (getParentActivity() == null || d0 == null) {
            return;
        }
        String p = ogc.p(d0);
        if (p == null) {
            p = "";
        }
        if (p.equals(this.r)) {
            finishFragment();
            return;
        }
        hd hdVar = new hd(3, null, getParentActivity());
        TL_account.updateUsername updateusername = new TL_account.updateUsername();
        updateusername.username = this.r;
        nr7 f = nr7.f(this.currentAccount);
        int i = fg7.s5;
        f.k(2, 1);
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateusername, new qn0((Object) this, (Object) hdVar, (Object) updateusername, (byte) 10), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        hdVar.setOnCancelListener(new st0(this, sendRequest, b));
        hdVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0() {
        ArrayList arrayList;
        ArrayList arrayList2;
        TL_bots.reorderUsernames reorderusernames;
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
                if (((TLRPC.TL_username) arrayList.get(i)).active) {
                    arrayList3.add(((TLRPC.TL_username) arrayList.get(i)).username);
                }
                i++;
            }
            int i2 = 0;
            while (true) {
                arrayList2 = this.w;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (((TLRPC.TL_username) arrayList2.get(i2)).active) {
                    arrayList3.add(((TLRPC.TL_username) arrayList2.get(i2)).username);
                }
                i2++;
            }
            long j = this.y;
            if (j == 0) {
                TL_account.reorderUsernames reorderusernames2 = new TL_account.reorderUsernames();
                reorderusernames2.order = arrayList3;
                reorderusernames = reorderusernames2;
            } else {
                TL_bots.reorderUsernames reorderusernames3 = new TL_bots.reorderUsernames();
                reorderusernames3.bot = fg7.s1(this.currentAccount).o1(j);
                reorderusernames3.order = arrayList3;
                reorderusernames = reorderusernames3;
            }
            getConnectionsManager().sendRequest(reorderusernames, new ag2(b));
            ArrayList<TLRPC.TL_username> arrayList4 = new ArrayList<>();
            arrayList4.addAll(arrayList);
            arrayList4.addAll(arrayList2);
            TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(e0()));
            X1.usernames = arrayList4;
            fg7.s1(this.currentAccount).i4(X1, false, true);
        }
    }

    public final void l0() {
        if (this.b == null) {
            return;
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if ((childAt instanceof mi5) && i == 0) {
                gl.C3(((mi5) childAt).getTextView());
            } else if (childAt instanceof if1) {
                gl.C3(childAt);
            } else if (childAt instanceof df1) {
                df1 df1Var = (df1) childAt;
                gl.C3(df1Var.a);
                gl.C3(df1Var.b);
            }
        }
        jx0.E.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(int i, boolean z, boolean z2) {
        TLRPC.TL_username tL_username;
        int min;
        int i2 = i - 4;
        if (i2 >= 0) {
            ArrayList arrayList = this.w;
            if (i2 >= arrayList.size() || (tL_username = (TLRPC.TL_username) arrayList.get(i2)) == null) {
                return;
            }
            tL_username.active = z;
            int i3 = -1;
            if (!z) {
                int i4 = -1;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    if (((TLRPC.TL_username) arrayList.get(i5)).active) {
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
                } else if (!((TLRPC.TL_username) arrayList.get(i6)).active) {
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
                    if (RecyclerView.S(childAt) == i) {
                        if (z2) {
                            gl.A3(childAt);
                        }
                        if (childAt instanceof ff1) {
                            ff1 ff1Var = (ff1) childAt;
                            ff1Var.setLoading(this.x.contains(tL_username.username));
                            TLRPC.TL_username tL_username2 = ff1Var.w;
                            if (tL_username2 != null) {
                                ff1Var.a(tL_username2, ff1Var.x, true, ff1Var.y);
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
            cf1 cf1Var = this.c;
            int i8 = i3 - 4;
            ArrayList arrayList2 = cf1Var.c.w;
            if (i2 >= arrayList2.size() || i8 >= arrayList2.size()) {
                return;
            }
            arrayList2.add(i8, (TLRPC.TL_username) arrayList2.remove(i2));
            cf1Var.j(i, i3);
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                cf1Var.g(i9 + 4);
            }
        }
    }

    public final void n0(TLRPC.TL_username tL_username, boolean z, boolean z2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w;
            if (i >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i) == tL_username) {
                m0(i + 4, z, z2);
                return;
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (fg7.e1().getBoolean("view_animations", true)) {
            return;
        }
        c0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            c0(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
