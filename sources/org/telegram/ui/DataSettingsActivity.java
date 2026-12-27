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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
    public la2 a;
    public boolean a0;
    public cw b;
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

    public final void A0(int i) {
        if (this.b == null || this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            qo9 W = this.b.W(this.b.getChildAt(i2));
            if (W != null && W.b() == i) {
                this.a.t(W, i);
                return;
            }
        }
    }

    public final void B0(boolean z) {
        int i;
        this.s = true;
        this.X = 3;
        this.w = 2;
        this.n = -1;
        ArrayList g1 = an.g1();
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
        bx3 downloadController = getDownloadController();
        ax3 ax3Var = downloadController.N;
        ax3 ax3Var2 = downloadController.P;
        ax3 ax3Var3 = downloadController.O;
        boolean z2 = ax3Var.a(downloadController.o()) && downloadController.N.b() == downloadController.S.g && ax3Var3.a(downloadController.n()) && ax3Var3.b() == downloadController.Q.g && ax3Var2.a(downloadController.p()) && ax3Var2.b() == downloadController.R.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.X;
            this.X = i + 1;
        }
        this.resetDownloadRow = i;
        la2 la2Var = this.a;
        if (la2Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    la2Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    la2Var.g(this.f);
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
        boolean z3 = z31.a;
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
        la2 la2Var2 = this.a;
        if (la2Var2 == null || !z) {
            return;
        }
        la2Var2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.C6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131751600, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 10));
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new la2(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cw cwVar = new cw((byte) 14, context, (Object) this);
        this.b = cwVar;
        cwVar.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new vh6(1, false));
        frameLayout.addView(this.b, hyg.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new db2((Object) this, (Object) context, (byte) 18));
        kh3 kh3Var = new kh3();
        kh3Var.n(350L);
        kh3Var.o(c93.h);
        kh3Var.C = false;
        kh3Var.m = false;
        this.b.setItemAnimator(kh3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.b, 16, new Class[]{wod.class, cnd.class, mr5.class, b48.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
        int i = fqd.G6;
        arrayList.add(new jrd(this.b, 0, new Class[]{b48.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i));
        int i2 = fqd.H6;
        arrayList.add(new jrd(this.b, 0, new Class[]{b48.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        bx3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        bx3.q(this.currentAccount).s(true);
        B0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        w91.l0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        xb3 xb3Var = new xb3(this, (byte) 1);
        an.i3(xb3Var, 100L);
        w91.l0(new n7e((Object) this, (Object) xb3Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                qo9 W = this.b.W(childAt);
                if (W != null) {
                    la2 la2Var = this.a;
                    this.b.getClass();
                    la2Var.t(W, RecyclerView.U(childAt));
                }
            }
        }
        B0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void y0() {
        ax3 ax3Var;
        ax3 ax3Var2;
        String str;
        SharedPreferences.Editor edit = wp7.w1(this.currentAccount).d4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                ax3Var = bx3.q(i2).Q;
                ax3Var2 = bx3.q(this.currentAccount).O;
                str = "mobilePreset";
            } else if (i == 1) {
                ax3Var = bx3.q(i2).R;
                ax3Var2 = bx3.q(this.currentAccount).P;
                str = "wifiPreset";
            } else {
                ax3Var = bx3.q(i2).S;
                ax3Var2 = bx3.q(this.currentAccount).N;
                str = "roamingPreset";
            }
            ax3Var.c(ax3Var2);
            ax3Var.g = ax3Var2.b();
            bx3.q(this.currentAccount).T = 3;
            edit.putInt("currentMobilePreset", 3);
            bx3.q(this.currentAccount).U = 3;
            edit.putInt("currentWifiPreset", 3);
            bx3.q(this.currentAccount).V = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, ax3Var.toString());
        }
        edit.commit();
        bx3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            bx3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        B0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String, ve] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], java.lang.String, lo6] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(Context context, View view, int i, float f) {
        ax3 ax3Var;
        ax3 ax3Var2;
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
            if ((!oo6.a0 || f > an.M(76.0f)) && (oo6.a0 || f < view.getMeasuredWidth() - an.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(dd9.i(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                u4h.a(i7).b();
                an.a4(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!oo6.a0 || f > an.M(76.0f)) && (oo6.a0 || f < view.getMeasuredWidth() - an.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            b48 b48Var = (b48) view;
            boolean z3 = b48Var.e.h;
            if (i == this.e) {
                ax3Var = bx3.q(this.currentAccount).Q;
                ax3Var2 = bx3.q(this.currentAccount).O;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    ax3Var = bx3.q(i10).R;
                    ax3Var2 = bx3.q(this.currentAccount).P;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    ax3Var = bx3.q(i10).S;
                    ax3Var2 = bx3.q(this.currentAccount).N;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !ax3Var.g) {
                ax3Var.g = !ax3Var.g;
            } else {
                ax3Var.c(ax3Var2);
            }
            SharedPreferences.Editor edit = wp7.w1(this.currentAccount).d4.edit();
            edit.putString(str, ax3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            b48Var.setChecked(!z3);
            qo9 J = this.b.J(view);
            if (J != null) {
                this.a.t(J, i);
            }
            bx3.q(this.currentAccount).g();
            bx3.q(this.currentAccount).w(i8);
            B0(false);
            return;
        }
        int i11 = 2131752532;
        Object obj = null;
        if (i == this.resetDownloadRow) {
            if (getParentActivity() == null || !view.isEnabled()) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = oo6.M0(2131745670, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131745671, null);
            alertDialog$Builder.j(oo6.M0(2131745679, null), new ve(this) { // from class: yb3
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.y0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new k2d(), new sg(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                hrd.X(textView, fqd.k7, null);
                return;
            }
            return;
        }
        if (i == this.s) {
            presentFragment(new w91());
            return;
        }
        float f2 = 4.0f;
        if (i == this.useLessDataForCallsRow) {
            SharedPreferences g1 = wp7.g1();
            int i12 = g1.getInt("VoipDataSaving", wpe.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {oo6.M0(2131743244, null), oo6.M0(2131743242, null), oo6.M0(2131743243, null), oo6.M0(2131743245, null)};
                String M02 = oo6.M0(2131742674, null);
                zb3 zb3Var = new zb3(this, g1, i);
                Pattern pattern = dl.a;
                LinearLayout m = jl4.m(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    yi9 yi9Var = new yi9(parentActivity, null);
                    float f3 = f2;
                    yi9Var.setPadding(an.M(f2), 0, an.M(f3), 0);
                    yi9Var.setTag(Integer.valueOf(i3));
                    dl.a(yi9Var, fqd.a7, fqd.y5, null);
                    yi9Var.b(strArr[i3], i5 == i3);
                    m.addView(yi9Var);
                    yi9Var.setOnClickListener(new s(alertDialog$Builder2, zb3Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                df dfVar2 = alertDialog$Builder2.a;
                dfVar2.V = M02;
                alertDialog$Builder2.n(m);
                alertDialog$Builder2.j(oo6.M0(2131752532, null), null);
                setVisibleDialog(dfVar2);
                dfVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {oo6.M0(2131743244, null), oo6.M0(2131743242, null), oo6.M0(2131743243, null), oo6.M0(2131743245, null)};
            String M022 = oo6.M0(2131742674, null);
            zb3 zb3Var2 = new zb3(this, g1, i);
            Pattern pattern2 = dl.a;
            LinearLayout m2 = jl4.m(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            df dfVar22 = alertDialog$Builder22.a;
            dfVar22.V = M022;
            alertDialog$Builder22.n(m2);
            alertDialog$Builder22.j(oo6.M0(2131752532, null), null);
            setVisibleDialog(dfVar22);
            dfVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new wd3());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.H) {
                pwa.v0 = !pwa.v0;
                SharedPreferences.Editor edit2 = wp7.g1().edit();
                edit2.putBoolean("streamMedia", pwa.v0);
                edit2.apply();
                ((cnd) view).setChecked(pwa.v0);
                return;
            }
            if (i == this.J) {
                pwa.w0 = !pwa.w0;
                SharedPreferences.Editor edit3 = wp7.g1().edit();
                edit3.putBoolean("streamAllVideo", pwa.w0);
                edit3.apply();
                ((cnd) view).setChecked(pwa.w0);
                return;
            }
            if (i == this.K) {
                pwa.x0 = !pwa.x0;
                SharedPreferences.Editor edit4 = wp7.g1().edit();
                edit4.putBoolean("streamMkv", pwa.x0);
                edit4.apply();
                ((cnd) view).setChecked(pwa.x0);
                return;
            }
            if (i == this.I) {
                pwa.y0 = !pwa.y0;
                SharedPreferences.Editor edit5 = wp7.g1().edit();
                edit5.putBoolean("saveStreamMedia", pwa.y0);
                edit5.apply();
                ((cnd) view).setChecked(pwa.y0);
                return;
            }
            if (i == this.N) {
                boolean z4 = pwa.a;
                gl6.i = !gl6.e(2048) ? gl6.d(true) | 2048 : gl6.d(true) & (-2049);
                gl6.k();
                if (view instanceof cnd) {
                    ((cnd) view).setChecked(gl6.e(2048));
                    return;
                }
                return;
            }
            if (i == this.O) {
                boolean z5 = pwa.a;
                gl6.i = !gl6.e(1024) ? gl6.d(true) | 1024 : gl6.d(true) & (-1025);
                gl6.k();
                if (view instanceof cnd) {
                    ((cnd) view).setChecked(gl6.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = oo6.M0(2131754070, null);
                df dfVar3 = alertDialog$Builder3.a;
                dfVar3.V = M03;
                dfVar3.X = oo6.M0(2131754071, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(oo6.M0(2131751521, null), new ve(this) { // from class: yb3
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // ve
                    public final void o(df dfVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.y0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new k2d(), new sg(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(oo6.M0(2131752532, null), null);
                showDialog(dfVar3);
                TextView textView2 = (TextView) dfVar3.d(-1);
                if (textView2 != null) {
                    hrd.X(textView2, fqd.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = oo6.M0(2131744273, null);
        df dfVar4 = alertDialog$Builder4.a;
        dfVar4.V = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(pwa.c0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(pwa.c0)) {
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
                    vb6 vb6Var = new vb6(context);
                    int i16 = i6;
                    vb6Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                    vb6Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = an.j0(file.getFreeSpace(), false, false);
                            a0 = oo6.a0(r112, r112, 2131744271, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = an.j0(file.getFreeSpace(), false, false);
                            a0 = oo6.a0(r112, r112, 2131744272, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = an.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = oo6.a0(null, null, 2131744270, objArr3);
                    }
                    vb6Var.b.setText(oo6.M0(contains ? 2131748830 : 2131745402, r11));
                    vb6Var.c.setText(a0);
                    RadioButton radioButton = vb6Var.a;
                    radioButton.a(false, false);
                    vb6Var.e = r11;
                    vb6Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    vb6Var.setBackground(fqd.d0(fqd.v0(r11, fqd.C5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(vb6Var);
                    vb6Var.setOnClickListener(new ac3(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752532;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(oo6.M0(i11, r113), r113);
                showDialog(dfVar4);
            }
        }
        z2 = true;
        z = z2;
        size = this.c.size();
        i2 = 0;
        while (i2 < size) {
        }
        ?? r1132 = obj;
        alertDialog$Builder4.g(oo6.M0(i11, r1132), r1132);
        showDialog(dfVar4);
    }
}
