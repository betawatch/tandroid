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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.DataSettingsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class DataSettingsActivity extends org.telegram.ui.ActionBar.e {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public boolean Y;
    public boolean Z;
    public st a;
    public boolean a0;
    public pv b;
    public long b0;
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
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
    }

    public final void A0(boolean z) {
        int i;
        this.s = true;
        this.X = 3;
        this.w = 2;
        this.n = -1;
        ArrayList g1 = pm.g1();
        this.c = g1;
        if (g1.size() > 1) {
            int i2 = this.X;
            this.X = i2 + 1;
            this.n = i2;
        }
        int i3 = this.X;
        this.x = i3;
        this.d = i3 + 1;
        this.e = i3 + 2;
        this.h = i3 + 3;
        this.X = i3 + 5;
        this.f = i3 + 4;
        ls3 downloadController = getDownloadController();
        ks3 ks3Var = downloadController.N;
        ks3 ks3Var2 = downloadController.P;
        ks3 ks3Var3 = downloadController.O;
        boolean z2 = ks3Var.a(downloadController.o()) && downloadController.N.b() == downloadController.S.g && ks3Var3.a(downloadController.n()) && ks3Var3.b() == downloadController.Q.g && ks3Var2.a(downloadController.p()) && ks3Var2.b() == downloadController.R.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.X;
            this.X = i + 1;
        }
        this.resetDownloadRow = i;
        st stVar = this.a;
        if (stVar != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    stVar.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    stVar.g(this.f);
                    this.a.s(i4);
                }
                z = true;
            }
        }
        int i5 = this.X;
        this.r = i5;
        this.V = i5 + 1;
        this.saveToGalleryPeerRow = i5 + 2;
        this.saveToGalleryGroupsRow = i5 + 3;
        this.saveToGalleryChannelsRow = i5 + 4;
        this.W = i5 + 5;
        this.y = i5 + 6;
        int i6 = i5 + 8;
        this.X = i6;
        this.H = i5 + 7;
        boolean z3 = n21.a;
        this.K = i6;
        this.J = i5 + 9;
        this.L = i5 + 10;
        this.I = -1;
        this.Q = i5 + 11;
        this.useLessDataForCallsRow = i5 + 12;
        this.R = i5 + 13;
        this.S = i5 + 14;
        this.proxyRow = i5 + 15;
        this.T = i5 + 16;
        this.clearDraftsRow = i5 + 17;
        this.X = i5 + 19;
        this.U = i5 + 18;
        st stVar2 = this.a;
        if (stVar2 == null || !z) {
            return;
        }
        stVar2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(2131751600, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 10));
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new st((byte) 5, context, (Object) this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        pv pvVar = new pv((byte) 14, context, (Object) this);
        this.b = pvVar;
        pvVar.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new l86(1, false));
        frameLayout.addView(this.b, g2i.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new y72((Object) this, (Object) context, (byte) 18));
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.b.setItemAnimator(ad3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 16, new Class[]{pte.class, vre.class, xi5.class, iu7.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        int i = ave.G6;
        arrayList.add(new dwe(this.b, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        int i2 = ave.H6;
        arrayList.add(new dwe(this.b, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        ls3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ls3.q(this.currentAccount).s(true);
        A0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        h81.l0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n73 n73Var = new n73(this, (byte) 1);
        pm.i3(n73Var, 100L);
        h81.k0(new qbf((Object) this, (Object) n73Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                rc9 W = this.b.W(childAt);
                if (W != null) {
                    st stVar = this.a;
                    this.b.getClass();
                    stVar.t(W, RecyclerView.U(childAt));
                }
            }
        }
        A0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0() {
        ks3 ks3Var;
        ks3 ks3Var2;
        String str;
        SharedPreferences.Editor edit = gg7.w1(this.currentAccount).d4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                ks3Var = ls3.q(i2).Q;
                ks3Var2 = ls3.q(this.currentAccount).O;
                str = "mobilePreset";
            } else if (i == 1) {
                ks3Var = ls3.q(i2).R;
                ks3Var2 = ls3.q(this.currentAccount).P;
                str = "wifiPreset";
            } else {
                ks3Var = ls3.q(i2).S;
                ks3Var2 = ls3.q(this.currentAccount).N;
                str = "roamingPreset";
            }
            ks3Var.c(ks3Var2);
            ks3Var.g = ks3Var2.b();
            ls3.q(this.currentAccount).T = 3;
            edit.putInt("currentMobilePreset", 3);
            ls3.q(this.currentAccount).U = 3;
            edit.putInt("currentWifiPreset", 3);
            ls3.q(this.currentAccount).V = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, ks3Var.toString());
        }
        edit.commit();
        ls3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            ls3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        A0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String, te] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], java.lang.String, of6] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(Context context, View view, int i, float f) {
        ks3 ks3Var;
        ks3 ks3Var2;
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
            if ((!rf6.a0 || f > pm.M(76.0f)) && (rf6.a0 || f < view.getMeasuredWidth() - pm.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(dd8.h(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                r8i.a(i7).b();
                pm.a4(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!rf6.a0 || f > pm.M(76.0f)) && (rf6.a0 || f < view.getMeasuredWidth() - pm.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            iu7 iu7Var = (iu7) view;
            boolean z3 = iu7Var.e.h;
            if (i == this.e) {
                ks3Var = ls3.q(this.currentAccount).Q;
                ks3Var2 = ls3.q(this.currentAccount).O;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    ks3Var = ls3.q(i10).R;
                    ks3Var2 = ls3.q(this.currentAccount).P;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    ks3Var = ls3.q(i10).S;
                    ks3Var2 = ls3.q(this.currentAccount).N;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !ks3Var.g) {
                ks3Var.g = !ks3Var.g;
            } else {
                ks3Var.c(ks3Var2);
            }
            SharedPreferences.Editor edit = gg7.w1(this.currentAccount).d4.edit();
            edit.putString(str, ks3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            iu7Var.setChecked(!z3);
            rc9 J = this.b.J(view);
            if (J != null) {
                this.a.t(J, i);
            }
            ls3.q(this.currentAccount).g();
            ls3.q(this.currentAccount).w(i8);
            A0(false);
            return;
        }
        int i11 = 2131752532;
        Object obj = null;
        if (i == this.resetDownloadRow) {
            if (getParentActivity() == null || !view.isEnabled()) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131745637, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131745638, null);
            alertDialog$Builder.j(rf6.M0(2131745646, null), new te(this) { // from class: o73
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.x0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new q7e(), new hg(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                bwe.X(textView, ave.k7, null);
                return;
            }
            return;
        }
        if (i == this.s) {
            presentFragment(new h81());
            return;
        }
        float f2 = 4.0f;
        if (i == this.useLessDataForCallsRow) {
            SharedPreferences g1 = gg7.g1();
            int i12 = g1.getInt("VoipDataSaving", pei.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {rf6.M0(2131743208, null), rf6.M0(2131743206, null), rf6.M0(2131743207, null), rf6.M0(2131743209, null)};
                String M02 = rf6.M0(2131742637, null);
                p73 p73Var = new p73(this, g1, i);
                Pattern pattern = sk.a;
                LinearLayout n = of4.n(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    i79 i79Var = new i79(parentActivity, null);
                    float f3 = f2;
                    i79Var.setPadding(pm.M(f2), 0, pm.M(f3), 0);
                    i79Var.setTag(Integer.valueOf(i3));
                    sk.a(i79Var, ave.a7, ave.y5, null);
                    i79Var.b(strArr[i3], i5 == i3);
                    n.addView(i79Var);
                    i79Var.setOnClickListener(new s(alertDialog$Builder2, p73Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = M02;
                alertDialog$Builder2.n(n);
                alertDialog$Builder2.j(rf6.M0(2131752532, null), null);
                setVisibleDialog(bfVar2);
                bfVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {rf6.M0(2131743208, null), rf6.M0(2131743206, null), rf6.M0(2131743207, null), rf6.M0(2131743209, null)};
            String M022 = rf6.M0(2131742637, null);
            p73 p73Var2 = new p73(this, g1, i);
            Pattern pattern2 = sk.a;
            LinearLayout n2 = of4.n(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            bf bfVar22 = alertDialog$Builder22.a;
            bfVar22.V = M022;
            alertDialog$Builder22.n(n2);
            alertDialog$Builder22.j(rf6.M0(2131752532, null), null);
            setVisibleDialog(bfVar22);
            bfVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new n93());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.H) {
                oia.v0 = !oia.v0;
                SharedPreferences.Editor edit2 = gg7.g1().edit();
                edit2.putBoolean("streamMedia", oia.v0);
                edit2.apply();
                ((vre) view).setChecked(oia.v0);
                return;
            }
            if (i == this.J) {
                oia.w0 = !oia.w0;
                SharedPreferences.Editor edit3 = gg7.g1().edit();
                edit3.putBoolean("streamAllVideo", oia.w0);
                edit3.apply();
                ((vre) view).setChecked(oia.w0);
                return;
            }
            if (i == this.K) {
                oia.x0 = !oia.x0;
                SharedPreferences.Editor edit4 = gg7.g1().edit();
                edit4.putBoolean("streamMkv", oia.x0);
                edit4.apply();
                ((vre) view).setChecked(oia.x0);
                return;
            }
            if (i == this.I) {
                oia.y0 = !oia.y0;
                SharedPreferences.Editor edit5 = gg7.g1().edit();
                edit5.putBoolean("saveStreamMedia", oia.y0);
                edit5.apply();
                ((vre) view).setChecked(oia.y0);
                return;
            }
            if (i == this.N) {
                boolean z4 = oia.a;
                a3i.i = !a3i.e(2048) ? a3i.d(true) | 2048 : a3i.d(true) & (-2049);
                a3i.k();
                if (view instanceof vre) {
                    ((vre) view).setChecked(a3i.e(2048));
                    return;
                }
                return;
            }
            if (i == this.O) {
                boolean z5 = oia.a;
                a3i.i = !a3i.e(1024) ? a3i.d(true) | 1024 : a3i.d(true) & (-1025);
                a3i.k();
                if (view instanceof vre) {
                    ((vre) view).setChecked(a3i.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = rf6.M0(2131754070, null);
                bf bfVar3 = alertDialog$Builder3.a;
                bfVar3.V = M03;
                bfVar3.X = rf6.M0(2131754071, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(rf6.M0(2131751521, null), new te(this) { // from class: o73
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // te
                    public final void q(bf bfVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.x0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new q7e(), new hg(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar3);
                TextView textView2 = (TextView) bfVar3.d(-1);
                if (textView2 != null) {
                    bwe.X(textView2, ave.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = rf6.M0(2131744238, null);
        bf bfVar4 = alertDialog$Builder4.a;
        bfVar4.V = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(oia.c0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(oia.c0)) {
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
                    p26 p26Var = new p26(context);
                    int i16 = i6;
                    p26Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                    p26Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = pm.j0(file.getFreeSpace(), false, false);
                            a0 = rf6.a0(r112, r112, 2131744236, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = pm.j0(file.getFreeSpace(), false, false);
                            a0 = rf6.a0(r112, r112, 2131744237, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = pm.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = rf6.a0(null, null, 2131744235, objArr3);
                    }
                    p26Var.b.setText(rf6.M0(contains ? 2131748830 : 2131745369, r11));
                    p26Var.c.setText(a0);
                    RadioButton radioButton = p26Var.a;
                    radioButton.a(false, false);
                    p26Var.e = r11;
                    p26Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    p26Var.setBackground(ave.d0(ave.v0(r11, ave.C5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(p26Var);
                    p26Var.setOnClickListener(new q73(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752532;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(rf6.M0(i11, r113), r113);
                showDialog(bfVar4);
            }
        }
        z2 = true;
        z = z2;
        size = this.c.size();
        i2 = 0;
        while (i2 < size) {
        }
        ?? r1132 = obj;
        alertDialog$Builder4.g(rf6.M0(i11, r1132), r1132);
        showDialog(bfVar4);
    }

    public final void z0(int i) {
        if (this.b == null || this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            rc9 W = this.b.W(this.b.getChildAt(i2));
            if (W != null && W.b() == i) {
                this.a.t(W, i);
                return;
            }
        }
    }
}
