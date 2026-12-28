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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
    public m82 a;
    public boolean a0;
    public ov b;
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
            kg9 W = this.b.W(this.b.getChildAt(i2));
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
        ArrayList g1 = nm.g1();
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
        au3 downloadController = getDownloadController();
        zt3 zt3Var = downloadController.N;
        zt3 zt3Var2 = downloadController.P;
        zt3 zt3Var3 = downloadController.O;
        boolean z2 = zt3Var.a(downloadController.o()) && downloadController.N.b() == downloadController.S.g && zt3Var3.a(downloadController.n()) && zt3Var3.b() == downloadController.Q.g && zt3Var2.a(downloadController.p()) && zt3Var2.b() == downloadController.R.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.X;
            this.X = i + 1;
        }
        this.resetDownloadRow = i;
        m82 m82Var = this.a;
        if (m82Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    m82Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    m82Var.g(this.f);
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
        boolean z3 = y21.a;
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
        m82 m82Var2 = this.a;
        if (m82Var2 == null || !z) {
            return;
        }
        m82Var2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131751600, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 10));
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new m82(this, context, (byte) 4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ov ovVar = new ov((byte) 14, context, (Object) this);
        this.b = ovVar;
        ovVar.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new tb6(1, false));
        frameLayout.addView(this.b, nqh.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new e92((Object) this, (Object) context, (byte) 18));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.b.setItemAnimator(qe3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 16, new Class[]{rhe.class, xfe.class, zl5.class, kx7.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        int i = aje.G6;
        arrayList.add(new eke(this.b, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        int i2 = aje.H6;
        arrayList.add(new eke(this.b, 0, new Class[]{kx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        au3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        au3.q(this.currentAccount).s(true);
        B0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        s81.l0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        b93 b93Var = new b93(this, (byte) 1);
        nm.i3(b93Var, 100L);
        s81.l0(new wze((Object) this, (Object) b93Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                kg9 W = this.b.W(childAt);
                if (W != null) {
                    m82 m82Var = this.a;
                    this.b.getClass();
                    m82Var.t(W, RecyclerView.U(childAt));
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
        zt3 zt3Var;
        zt3 zt3Var2;
        String str;
        SharedPreferences.Editor edit = gj7.w1(this.currentAccount).d4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                zt3Var = au3.q(i2).Q;
                zt3Var2 = au3.q(this.currentAccount).O;
                str = "mobilePreset";
            } else if (i == 1) {
                zt3Var = au3.q(i2).R;
                zt3Var2 = au3.q(this.currentAccount).P;
                str = "wifiPreset";
            } else {
                zt3Var = au3.q(i2).S;
                zt3Var2 = au3.q(this.currentAccount).N;
                str = "roamingPreset";
            }
            zt3Var.c(zt3Var2);
            zt3Var.g = zt3Var2.b();
            au3.q(this.currentAccount).T = 3;
            edit.putInt("currentMobilePreset", 3);
            au3.q(this.currentAccount).U = 3;
            edit.putInt("currentWifiPreset", 3);
            au3.q(this.currentAccount).V = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, zt3Var.toString());
        }
        edit.commit();
        au3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            au3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        B0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String, re] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], hi6, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(Context context, View view, int i, float f) {
        zt3 zt3Var;
        zt3 zt3Var2;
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
            if ((!ki6.a0 || f > nm.M(76.0f)) && (ki6.a0 || f < view.getMeasuredWidth() - nm.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(g59.i(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                ywh.a(i7).b();
                nm.a4(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!ki6.a0 || f > nm.M(76.0f)) && (ki6.a0 || f < view.getMeasuredWidth() - nm.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            kx7 kx7Var = (kx7) view;
            boolean z3 = kx7Var.e.h;
            if (i == this.e) {
                zt3Var = au3.q(this.currentAccount).Q;
                zt3Var2 = au3.q(this.currentAccount).O;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    zt3Var = au3.q(i10).R;
                    zt3Var2 = au3.q(this.currentAccount).P;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    zt3Var = au3.q(i10).S;
                    zt3Var2 = au3.q(this.currentAccount).N;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !zt3Var.g) {
                zt3Var.g = !zt3Var.g;
            } else {
                zt3Var.c(zt3Var2);
            }
            SharedPreferences.Editor edit = gj7.w1(this.currentAccount).d4.edit();
            edit.putString(str, zt3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            kx7Var.setChecked(!z3);
            kg9 J = this.b.J(view);
            if (J != null) {
                this.a.t(J, i);
            }
            au3.q(this.currentAccount).g();
            au3.q(this.currentAccount).w(i8);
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
            String M0 = ki6.M0(2131745670, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131745671, null);
            alertDialog$Builder.j(ki6.M0(2131745679, null), new re(this) { // from class: c93
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.y0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new uvd(), new fg(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, null);
                return;
            }
            return;
        }
        if (i == this.s) {
            presentFragment(new s81());
            return;
        }
        float f2 = 4.0f;
        if (i == this.useLessDataForCallsRow) {
            SharedPreferences g1 = gj7.g1();
            int i12 = g1.getInt("VoipDataSaving", yhf.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {ki6.M0(2131743244, null), ki6.M0(2131743242, null), ki6.M0(2131743243, null), ki6.M0(2131743245, null)};
                String M02 = ki6.M0(2131742674, null);
                d93 d93Var = new d93(this, g1, i);
                Pattern pattern = qk.a;
                LinearLayout m = rh4.m(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    xa9 xa9Var = new xa9(parentActivity, null);
                    float f3 = f2;
                    xa9Var.setPadding(nm.M(f2), 0, nm.M(f3), 0);
                    xa9Var.setTag(Integer.valueOf(i3));
                    qk.a(xa9Var, aje.a7, aje.y5, null);
                    xa9Var.b(strArr[i3], i5 == i3);
                    m.addView(xa9Var);
                    xa9Var.setOnClickListener(new s(alertDialog$Builder2, d93Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M02;
                alertDialog$Builder2.n(m);
                alertDialog$Builder2.j(ki6.M0(2131752532, null), null);
                setVisibleDialog(zeVar2);
                zeVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {ki6.M0(2131743244, null), ki6.M0(2131743242, null), ki6.M0(2131743243, null), ki6.M0(2131743245, null)};
            String M022 = ki6.M0(2131742674, null);
            d93 d93Var2 = new d93(this, g1, i);
            Pattern pattern2 = qk.a;
            LinearLayout m2 = rh4.m(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            ze zeVar22 = alertDialog$Builder22.a;
            zeVar22.V = M022;
            alertDialog$Builder22.n(m2);
            alertDialog$Builder22.j(ki6.M0(2131752532, null), null);
            setVisibleDialog(zeVar22);
            zeVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new ab3());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.H) {
                fna.v0 = !fna.v0;
                SharedPreferences.Editor edit2 = gj7.g1().edit();
                edit2.putBoolean("streamMedia", fna.v0);
                edit2.apply();
                ((xfe) view).setChecked(fna.v0);
                return;
            }
            if (i == this.J) {
                fna.w0 = !fna.w0;
                SharedPreferences.Editor edit3 = gj7.g1().edit();
                edit3.putBoolean("streamAllVideo", fna.w0);
                edit3.apply();
                ((xfe) view).setChecked(fna.w0);
                return;
            }
            if (i == this.K) {
                fna.x0 = !fna.x0;
                SharedPreferences.Editor edit4 = gj7.g1().edit();
                edit4.putBoolean("streamMkv", fna.x0);
                edit4.apply();
                ((xfe) view).setChecked(fna.x0);
                return;
            }
            if (i == this.I) {
                fna.y0 = !fna.y0;
                SharedPreferences.Editor edit5 = gj7.g1().edit();
                edit5.putBoolean("saveStreamMedia", fna.y0);
                edit5.apply();
                ((xfe) view).setChecked(fna.y0);
                return;
            }
            if (i == this.N) {
                boolean z4 = fna.a;
                crh.i = !crh.e(2048) ? crh.d(true) | 2048 : crh.d(true) & (-2049);
                crh.k();
                if (view instanceof xfe) {
                    ((xfe) view).setChecked(crh.e(2048));
                    return;
                }
                return;
            }
            if (i == this.O) {
                boolean z5 = fna.a;
                crh.i = !crh.e(1024) ? crh.d(true) | 1024 : crh.d(true) & (-1025);
                crh.k();
                if (view instanceof xfe) {
                    ((xfe) view).setChecked(crh.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = ki6.M0(2131754070, null);
                ze zeVar3 = alertDialog$Builder3.a;
                zeVar3.V = M03;
                zeVar3.X = ki6.M0(2131754071, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(ki6.M0(2131751521, null), new re(this) { // from class: c93
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // re
                    public final void u(ze zeVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.y0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new uvd(), new fg(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(ki6.M0(2131752532, null), null);
                showDialog(zeVar3);
                TextView textView2 = (TextView) zeVar3.d(-1);
                if (textView2 != null) {
                    cke.X(textView2, aje.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = ki6.M0(2131744273, null);
        ze zeVar4 = alertDialog$Builder4.a;
        zeVar4.V = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(fna.c0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(fna.c0)) {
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
                    z56 z56Var = new z56(context);
                    int i16 = i6;
                    z56Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                    z56Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = nm.j0(file.getFreeSpace(), false, false);
                            a0 = ki6.a0(r112, r112, 2131744271, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = nm.j0(file.getFreeSpace(), false, false);
                            a0 = ki6.a0(r112, r112, 2131744272, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = nm.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = ki6.a0(null, null, 2131744270, objArr3);
                    }
                    z56Var.b.setText(ki6.M0(contains ? 2131748830 : 2131745402, r11));
                    z56Var.c.setText(a0);
                    RadioButton radioButton = z56Var.a;
                    radioButton.a(false, false);
                    z56Var.e = r11;
                    z56Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    z56Var.setBackground(aje.d0(aje.v0(r11, aje.C5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(z56Var);
                    z56Var.setOnClickListener(new e93(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752532;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(ki6.M0(i11, r113), r113);
                showDialog(zeVar4);
            }
        }
        z2 = true;
        z = z2;
        size = this.c.size();
        i2 = 0;
        while (i2 < size) {
        }
        ?? r1132 = obj;
        alertDialog$Builder4.g(ki6.M0(i11, r1132), r1132);
        showDialog(zeVar4);
    }
}
