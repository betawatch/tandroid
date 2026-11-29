package org.telegram.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.DataSettingsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class DataSettingsActivity extends org.telegram.ui.ActionBar.e {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public boolean W;
    public boolean X;
    public long Y;
    public s30 a;
    public fv b;
    public ArrayList c;
    private int clearDraftsRow;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    private int proxyRow;
    public int r;
    private int resetDownloadRow;
    public boolean s;
    private int saveToGalleryChannelsRow;
    private int saveToGalleryGroupsRow;
    private int saveToGalleryPeerRow;
    private int useLessDataForCallsRow;
    public int w;
    public int x;
    public int y;

    public DataSettingsActivity() {
        super(null);
        this.resetDownloadRow = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(nd6.M0(2131751610, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 10));
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new s30(this, context, (byte) 3);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        fv fvVar = new fv((byte) 14, context, (Object) this);
        this.b = fvVar;
        fvVar.t1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new v66(1, false));
        frameLayout.addView(this.b, dve.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new t82((Object) this, (Object) context, (byte) 18));
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        this.b.setItemAnimator(hd3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.b, 16, new Class[]{rpb.class, xnb.class, fh5.class, zq7.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        int i = brb.M6;
        arrayList.add(new csb(this.b, 0, new Class[]{zq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i));
        int i2 = brb.N6;
        arrayList.add(new csb(this.b, 0, new Class[]{zq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        sr3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        sr3.q(this.currentAccount).s(true);
        t0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        z71.i0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        j83 j83Var = new j83(this, (byte) 1);
        hm.d3(j83Var, 100L);
        z71.d0(new q7c((Object) this, (Object) j83Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                xa9 U = this.b.U(childAt);
                if (U != null) {
                    s30 s30Var = this.a;
                    this.b.getClass();
                    s30Var.t(U, RecyclerView.S(childAt));
                }
            }
        }
        t0(false);
    }

    public final void q0() {
        rr3 rr3Var;
        rr3 rr3Var2;
        String str;
        SharedPreferences.Editor edit = ye7.t1(this.currentAccount).Y3.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                rr3Var = sr3.q(i2).N;
                rr3Var2 = sr3.q(this.currentAccount).L;
                str = "mobilePreset";
            } else if (i == 1) {
                rr3Var = sr3.q(i2).O;
                rr3Var2 = sr3.q(this.currentAccount).M;
                str = "wifiPreset";
            } else {
                rr3Var = sr3.q(i2).P;
                rr3Var2 = sr3.q(this.currentAccount).K;
                str = "roamingPreset";
            }
            rr3Var.c(rr3Var2);
            rr3Var.g = rr3Var2.b();
            sr3.q(this.currentAccount).Q = 3;
            edit.putInt("currentMobilePreset", 3);
            sr3.q(this.currentAccount).R = 3;
            edit.putInt("currentWifiPreset", 3);
            sr3.q(this.currentAccount).S = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, rr3Var.toString());
        }
        edit.commit();
        sr3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            sr3.q(this.currentAccount).w(i3);
        }
        this.a.l(this.e, 4);
        t0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3, types: [fe, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], java.lang.String, ld6] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(Context context, View view, int i, float f) {
        rr3 rr3Var;
        rr3 rr3Var2;
        String str;
        String str2;
        String str3;
        boolean z;
        int size;
        int i2;
        LinearLayout linearLayout;
        String a0;
        ?? r11;
        boolean z2;
        int i3;
        int i4 = this.saveToGalleryGroupsRow;
        int i5 = 2;
        int i6 = 1;
        if (i == i4 || i == this.saveToGalleryChannelsRow || i == this.saveToGalleryPeerRow) {
            int i7 = i == i4 ? 2 : i == this.saveToGalleryChannelsRow ? 4 : 1;
            if ((!nd6.a0 || f > hm.L(76.0f)) && (nd6.a0 || f < view.getMeasuredWidth() - hm.L(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(ow6.j(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                o1f.a(i7).b();
                hm.V3(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!nd6.a0 || f > hm.L(76.0f)) && (nd6.a0 || f < view.getMeasuredWidth() - hm.L(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            zq7 zq7Var = (zq7) view;
            boolean z3 = zq7Var.e.h;
            if (i == this.e) {
                rr3Var = sr3.q(this.currentAccount).N;
                rr3Var2 = sr3.q(this.currentAccount).L;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    rr3Var = sr3.q(i10).O;
                    rr3Var2 = sr3.q(this.currentAccount).M;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    rr3Var = sr3.q(i10).P;
                    rr3Var2 = sr3.q(this.currentAccount).K;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !rr3Var.g) {
                rr3Var.g = !rr3Var.g;
            } else {
                rr3Var.c(rr3Var2);
            }
            SharedPreferences.Editor edit = ye7.t1(this.currentAccount).Y3.edit();
            edit.putString(str, rr3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            zq7Var.setChecked(!z3);
            xa9 H = this.b.H(view);
            if (H != null) {
                this.a.t(H, i);
            }
            sr3.q(this.currentAccount).g();
            sr3.q(this.currentAccount).w(i8);
            t0(false);
            return;
        }
        int i11 = 2131752538;
        Object obj = null;
        if (i == this.resetDownloadRow) {
            if (getParentActivity() == null || !view.isEnabled()) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = nd6.M0(2131745804, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131745805, null);
            alertDialog$Builder.j(nd6.M0(2131745813, null), new fe(this) { // from class: k83
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // fe
                public final void v(ie ieVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.q0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new zf(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            showDialog(ieVar);
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, null);
                return;
            }
            return;
        }
        if (i == this.s) {
            presentFragment(new z71());
            return;
        }
        float f2 = 4.0f;
        if (i == this.useLessDataForCallsRow) {
            SharedPreferences f1 = ye7.f1();
            int i12 = f1.getInt("VoipDataSaving", aoc.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {nd6.M0(2131743418, null), nd6.M0(2131743416, null), nd6.M0(2131743417, null), nd6.M0(2131743419, null)};
                String M02 = nd6.M0(2131742849, null);
                l83 l83Var = new l83(this, f1, i);
                Pattern pattern = jk.a;
                LinearLayout m = ht2.m(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    y49 y49Var = new y49(parentActivity, null);
                    float f3 = f2;
                    y49Var.setPadding(hm.L(f2), 0, hm.L(f3), 0);
                    y49Var.setTag(Integer.valueOf(i3));
                    jk.a(y49Var, brb.g7, brb.E5, null);
                    y49Var.b(strArr[i3], i5 == i3);
                    m.addView(y49Var);
                    y49Var.setOnClickListener(new t(alertDialog$Builder2, l83Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                ie ieVar2 = alertDialog$Builder2.a;
                ieVar2.S = M02;
                alertDialog$Builder2.n(m);
                alertDialog$Builder2.j(nd6.M0(2131752538, null), null);
                setVisibleDialog(ieVar2);
                ieVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {nd6.M0(2131743418, null), nd6.M0(2131743416, null), nd6.M0(2131743417, null), nd6.M0(2131743419, null)};
            String M022 = nd6.M0(2131742849, null);
            l83 l83Var2 = new l83(this, f1, i);
            Pattern pattern2 = jk.a;
            LinearLayout m2 = ht2.m(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            ie ieVar22 = alertDialog$Builder22.a;
            ieVar22.S = M022;
            alertDialog$Builder22.n(m2);
            alertDialog$Builder22.j(nd6.M0(2131752538, null), null);
            setVisibleDialog(ieVar22);
            ieVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new ia3());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.E) {
                rha.x0 = !rha.x0;
                SharedPreferences.Editor edit2 = ye7.f1().edit();
                edit2.putBoolean("streamMedia", rha.x0);
                edit2.apply();
                ((xnb) view).setChecked(rha.x0);
                return;
            }
            if (i == this.G) {
                rha.y0 = !rha.y0;
                SharedPreferences.Editor edit3 = ye7.f1().edit();
                edit3.putBoolean("streamAllVideo", rha.y0);
                edit3.apply();
                ((xnb) view).setChecked(rha.y0);
                return;
            }
            if (i == this.H) {
                rha.z0 = !rha.z0;
                SharedPreferences.Editor edit4 = ye7.f1().edit();
                edit4.putBoolean("streamMkv", rha.z0);
                edit4.apply();
                ((xnb) view).setChecked(rha.z0);
                return;
            }
            if (i == this.F) {
                rha.A0 = !rha.A0;
                SharedPreferences.Editor edit5 = ye7.f1().edit();
                edit5.putBoolean("saveStreamMedia", rha.A0);
                edit5.apply();
                ((xnb) view).setChecked(rha.A0);
                return;
            }
            if (i == this.K) {
                boolean z4 = rha.a;
                ga6.i = !ga6.e(2048) ? ga6.d(true) | 2048 : ga6.d(true) & (-2049);
                ga6.k();
                if (view instanceof xnb) {
                    ((xnb) view).setChecked(ga6.e(2048));
                    return;
                }
                return;
            }
            if (i == this.L) {
                boolean z5 = rha.a;
                ga6.i = !ga6.e(1024) ? ga6.d(true) | 1024 : ga6.d(true) & (-1025);
                ga6.k();
                if (view instanceof xnb) {
                    ((xnb) view).setChecked(ga6.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = nd6.M0(2131754078, null);
                ie ieVar3 = alertDialog$Builder3.a;
                ieVar3.S = M03;
                ieVar3.U = nd6.M0(2131754079, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(nd6.M0(2131751531, null), new fe(this) { // from class: k83
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // fe
                    public final void v(ie ieVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.q0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new zf(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(nd6.M0(2131752538, null), null);
                showDialog(ieVar3);
                TextView textView2 = (TextView) ieVar3.c(-1);
                if (textView2 != null) {
                    asb.X(textView2, brb.q7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = nd6.M0(2131744445, null);
        ie ieVar4 = alertDialog$Builder4.a;
        ieVar4.S = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(rha.e0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(rha.e0)) {
                    str3 = absolutePath2;
                    break;
                }
            }
        }
        str3 = absolutePath;
        try {
        } catch (Exception unused) {
            z = true;
        }
        if (this.c.size() == 2) {
            if (((File) this.c.get(0)).getAbsolutePath().contains("/storage/emulated/") != ((File) this.c.get(1)).getAbsolutePath().contains("/storage/emulated/")) {
                z2 = false;
                z = z2;
                size = this.c.size();
                i2 = 0;
                while (i2 < size) {
                    File file = (File) this.c.get(i2);
                    int i15 = i2;
                    String absolutePath3 = file.getAbsolutePath();
                    z06 z06Var = new z06(context);
                    int i16 = i6;
                    z06Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                    z06Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = hm.i0(file.getFreeSpace(), false, false);
                            a0 = nd6.a0(r112, r112, 2131744443, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = hm.i0(file.getFreeSpace(), false, false);
                            a0 = nd6.a0(r112, r112, 2131744444, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = hm.i0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = nd6.a0(null, null, 2131744442, objArr3);
                    }
                    z06Var.b.setText(nd6.M0(contains ? 2131748910 : 2131745536, r11));
                    z06Var.c.setText(a0);
                    RadioButton radioButton = z06Var.a;
                    radioButton.a(false, false);
                    z06Var.e = r11;
                    z06Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    z06Var.setBackground(brb.f0(brb.w0(r11, brb.I5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(z06Var);
                    z06Var.setOnClickListener(new m83(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752538;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(nd6.M0(i11, r113), r113);
                showDialog(ieVar4);
            }
        }
        z2 = true;
        z = z2;
        size = this.c.size();
        i2 = 0;
        while (i2 < size) {
        }
        ?? r1132 = obj;
        alertDialog$Builder4.g(nd6.M0(i11, r1132), r1132);
        showDialog(ieVar4);
    }

    public final void s0(int i) {
        if (this.b == null || this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            xa9 U = this.b.U(this.b.getChildAt(i2));
            if (U != null && U.b() == i) {
                this.a.t(U, i);
                return;
            }
        }
    }

    public final void t0(boolean z) {
        int i;
        this.s = true;
        this.U = 3;
        this.w = 2;
        this.n = -1;
        ArrayList c1 = hm.c1();
        this.c = c1;
        if (c1.size() > 1) {
            int i2 = this.U;
            this.U = i2 + 1;
            this.n = i2;
        }
        int i3 = this.U;
        this.x = i3;
        this.d = i3 + 1;
        this.e = i3 + 2;
        this.h = i3 + 3;
        this.U = i3 + 5;
        this.f = i3 + 4;
        sr3 downloadController = getDownloadController();
        rr3 rr3Var = downloadController.K;
        rr3 rr3Var2 = downloadController.M;
        rr3 rr3Var3 = downloadController.L;
        boolean z2 = rr3Var.a(downloadController.o()) && downloadController.K.b() == downloadController.P.g && rr3Var3.a(downloadController.n()) && rr3Var3.b() == downloadController.N.g && rr3Var2.a(downloadController.p()) && rr3Var2.b() == downloadController.O.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.U;
            this.U = i + 1;
        }
        this.resetDownloadRow = i;
        s30 s30Var = this.a;
        if (s30Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    s30Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    s30Var.g(this.f);
                    this.a.s(i4);
                }
                z = true;
            }
        }
        int i5 = this.U;
        this.r = i5;
        this.S = i5 + 1;
        this.saveToGalleryPeerRow = i5 + 2;
        this.saveToGalleryGroupsRow = i5 + 3;
        this.saveToGalleryChannelsRow = i5 + 4;
        this.T = i5 + 5;
        this.y = i5 + 6;
        int i6 = i5 + 8;
        this.U = i6;
        this.E = i5 + 7;
        boolean z3 = f21.a;
        this.H = i6;
        this.G = i5 + 9;
        this.I = i5 + 10;
        this.F = -1;
        this.N = i5 + 11;
        this.useLessDataForCallsRow = i5 + 12;
        this.O = i5 + 13;
        this.P = i5 + 14;
        this.proxyRow = i5 + 15;
        this.Q = i5 + 16;
        this.clearDraftsRow = i5 + 17;
        this.U = i5 + 19;
        this.R = i5 + 18;
        s30 s30Var2 = this.a;
        if (s30Var2 == null || !z) {
            return;
        }
        s30Var2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
