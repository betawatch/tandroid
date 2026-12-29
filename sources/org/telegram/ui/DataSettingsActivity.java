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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
    public n82 a;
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
            ci9 W = this.b.W(this.b.getChildAt(i2));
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
        bu3 downloadController = getDownloadController();
        au3 au3Var = downloadController.N;
        au3 au3Var2 = downloadController.P;
        au3 au3Var3 = downloadController.O;
        boolean z2 = au3Var.a(downloadController.o()) && downloadController.N.b() == downloadController.S.g && au3Var3.a(downloadController.n()) && au3Var3.b() == downloadController.Q.g && au3Var2.a(downloadController.p()) && au3Var2.b() == downloadController.R.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.X;
            this.X = i + 1;
        }
        this.resetDownloadRow = i;
        n82 n82Var = this.a;
        if (n82Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    n82Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    n82Var.g(this.f);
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
        boolean z3 = z21.a;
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
        n82 n82Var2 = this.a;
        if (n82Var2 == null || !z) {
            return;
        }
        n82Var2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131751600, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 10));
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new n82(this, context, (byte) 4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ov ovVar = new ov((byte) 14, context, (Object) this);
        this.b = ovVar;
        ovVar.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new xb6(1, false));
        frameLayout.addView(this.b, euh.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new f92((Object) this, (Object) context, (byte) 18));
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        this.b.setItemAnimator(re3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 16, new Class[]{nke.class, tie.class, bm5.class, qy7.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        int i = yle.G6;
        arrayList.add(new cne(this.b, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        int i2 = yle.H6;
        arrayList.add(new cne(this.b, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        bu3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        bu3.q(this.currentAccount).s(true);
        B0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        t81.l0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        c93 c93Var = new c93(this, (byte) 1);
        nm.i3(c93Var, 100L);
        t81.l0(new i3f((Object) this, (Object) c93Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                ci9 W = this.b.W(childAt);
                if (W != null) {
                    n82 n82Var = this.a;
                    this.b.getClass();
                    n82Var.t(W, RecyclerView.U(childAt));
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
        au3 au3Var;
        au3 au3Var2;
        String str;
        SharedPreferences.Editor edit = mk7.w1(this.currentAccount).d4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                au3Var = bu3.q(i2).Q;
                au3Var2 = bu3.q(this.currentAccount).O;
                str = "mobilePreset";
            } else if (i == 1) {
                au3Var = bu3.q(i2).R;
                au3Var2 = bu3.q(this.currentAccount).P;
                str = "wifiPreset";
            } else {
                au3Var = bu3.q(i2).S;
                au3Var2 = bu3.q(this.currentAccount).N;
                str = "roamingPreset";
            }
            au3Var.c(au3Var2);
            au3Var.g = au3Var2.b();
            bu3.q(this.currentAccount).T = 3;
            edit.putInt("currentMobilePreset", 3);
            bu3.q(this.currentAccount).U = 3;
            edit.putInt("currentWifiPreset", 3);
            bu3.q(this.currentAccount).V = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, au3Var.toString());
        }
        edit.commit();
        bu3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            bu3.q(this.currentAccount).w(i3);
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
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], cj6, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(Context context, View view, int i, float f) {
        au3 au3Var;
        au3 au3Var2;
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
            if ((!fj6.a0 || f > nm.M(76.0f)) && (fj6.a0 || f < view.getMeasuredWidth() - nm.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(y69.i(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                q0i.a(i7).b();
                nm.a4(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!fj6.a0 || f > nm.M(76.0f)) && (fj6.a0 || f < view.getMeasuredWidth() - nm.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            qy7 qy7Var = (qy7) view;
            boolean z3 = qy7Var.e.h;
            if (i == this.e) {
                au3Var = bu3.q(this.currentAccount).Q;
                au3Var2 = bu3.q(this.currentAccount).O;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    au3Var = bu3.q(i10).R;
                    au3Var2 = bu3.q(this.currentAccount).P;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    au3Var = bu3.q(i10).S;
                    au3Var2 = bu3.q(this.currentAccount).N;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !au3Var.g) {
                au3Var.g = !au3Var.g;
            } else {
                au3Var.c(au3Var2);
            }
            SharedPreferences.Editor edit = mk7.w1(this.currentAccount).d4.edit();
            edit.putString(str, au3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            qy7Var.setChecked(!z3);
            ci9 J = this.b.J(view);
            if (J != null) {
                this.a.t(J, i);
            }
            bu3.q(this.currentAccount).g();
            bu3.q(this.currentAccount).w(i8);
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
            String M0 = fj6.M0(2131745637, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131745638, null);
            alertDialog$Builder.j(fj6.M0(2131745646, null), new re(this) { // from class: d93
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
                            dataSettingsActivity.getConnectionsManager().sendRequest(new pyd(), new fg(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, null);
                return;
            }
            return;
        }
        if (i == this.s) {
            presentFragment(new t81());
            return;
        }
        float f2 = 4.0f;
        if (i == this.useLessDataForCallsRow) {
            SharedPreferences g1 = mk7.g1();
            int i12 = g1.getInt("VoipDataSaving", ulf.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {fj6.M0(2131743210, null), fj6.M0(2131743208, null), fj6.M0(2131743209, null), fj6.M0(2131743211, null)};
                String M02 = fj6.M0(2131742639, null);
                e93 e93Var = new e93(this, g1, i);
                Pattern pattern = qk.a;
                LinearLayout m = sh4.m(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    qc9 qc9Var = new qc9(parentActivity, null);
                    float f3 = f2;
                    qc9Var.setPadding(nm.M(f2), 0, nm.M(f3), 0);
                    qc9Var.setTag(Integer.valueOf(i3));
                    qk.a(qc9Var, yle.a7, yle.y5, null);
                    qc9Var.b(strArr[i3], i5 == i3);
                    m.addView(qc9Var);
                    qc9Var.setOnClickListener(new s(alertDialog$Builder2, e93Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M02;
                alertDialog$Builder2.n(m);
                alertDialog$Builder2.j(fj6.M0(2131752532, null), null);
                setVisibleDialog(zeVar2);
                zeVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {fj6.M0(2131743210, null), fj6.M0(2131743208, null), fj6.M0(2131743209, null), fj6.M0(2131743211, null)};
            String M022 = fj6.M0(2131742639, null);
            e93 e93Var2 = new e93(this, g1, i);
            Pattern pattern2 = qk.a;
            LinearLayout m2 = sh4.m(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            ze zeVar22 = alertDialog$Builder22.a;
            zeVar22.V = M022;
            alertDialog$Builder22.n(m2);
            alertDialog$Builder22.j(fj6.M0(2131752532, null), null);
            setVisibleDialog(zeVar22);
            zeVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new bb3());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.H) {
                apa.v0 = !apa.v0;
                SharedPreferences.Editor edit2 = mk7.g1().edit();
                edit2.putBoolean("streamMedia", apa.v0);
                edit2.apply();
                ((tie) view).setChecked(apa.v0);
                return;
            }
            if (i == this.J) {
                apa.w0 = !apa.w0;
                SharedPreferences.Editor edit3 = mk7.g1().edit();
                edit3.putBoolean("streamAllVideo", apa.w0);
                edit3.apply();
                ((tie) view).setChecked(apa.w0);
                return;
            }
            if (i == this.K) {
                apa.x0 = !apa.x0;
                SharedPreferences.Editor edit4 = mk7.g1().edit();
                edit4.putBoolean("streamMkv", apa.x0);
                edit4.apply();
                ((tie) view).setChecked(apa.x0);
                return;
            }
            if (i == this.I) {
                apa.y0 = !apa.y0;
                SharedPreferences.Editor edit5 = mk7.g1().edit();
                edit5.putBoolean("saveStreamMedia", apa.y0);
                edit5.apply();
                ((tie) view).setChecked(apa.y0);
                return;
            }
            if (i == this.N) {
                boolean z4 = apa.a;
                tuh.i = !tuh.e(2048) ? tuh.d(true) | 2048 : tuh.d(true) & (-2049);
                tuh.k();
                if (view instanceof tie) {
                    ((tie) view).setChecked(tuh.e(2048));
                    return;
                }
                return;
            }
            if (i == this.O) {
                boolean z5 = apa.a;
                tuh.i = !tuh.e(1024) ? tuh.d(true) | 1024 : tuh.d(true) & (-1025);
                tuh.k();
                if (view instanceof tie) {
                    ((tie) view).setChecked(tuh.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = fj6.M0(2131754070, null);
                ze zeVar3 = alertDialog$Builder3.a;
                zeVar3.V = M03;
                zeVar3.X = fj6.M0(2131754071, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(fj6.M0(2131751521, null), new re(this) { // from class: d93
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
                                dataSettingsActivity.getConnectionsManager().sendRequest(new pyd(), new fg(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(fj6.M0(2131752532, null), null);
                showDialog(zeVar3);
                TextView textView2 = (TextView) zeVar3.d(-1);
                if (textView2 != null) {
                    ane.X(textView2, yle.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = fj6.M0(2131744240, null);
        ze zeVar4 = alertDialog$Builder4.a;
        zeVar4.V = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(apa.c0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(apa.c0)) {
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
                    a66 a66Var = new a66(context);
                    int i16 = i6;
                    a66Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                    a66Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = nm.j0(file.getFreeSpace(), false, false);
                            a0 = fj6.a0(r112, r112, 2131744238, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = nm.j0(file.getFreeSpace(), false, false);
                            a0 = fj6.a0(r112, r112, 2131744239, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = nm.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = fj6.a0(null, null, 2131744237, objArr3);
                    }
                    a66Var.b.setText(fj6.M0(contains ? 2131748830 : 2131745369, r11));
                    a66Var.c.setText(a0);
                    RadioButton radioButton = a66Var.a;
                    radioButton.a(false, false);
                    a66Var.e = r11;
                    a66Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    a66Var.setBackground(yle.d0(yle.v0(r11, yle.C5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(a66Var);
                    a66Var.setOnClickListener(new f93(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752532;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(fj6.M0(i11, r113), r113);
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
        alertDialog$Builder4.g(fj6.M0(i11, r1132), r1132);
        showDialog(zeVar4);
    }
}
