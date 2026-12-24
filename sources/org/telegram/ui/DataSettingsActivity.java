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
import org.telegram.tlgen.TLMethod_messages_clearAllDrafts;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.DataSettingsActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
    public o82 a;
    public cv b;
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
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(wi6.M0(2131751633, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 10));
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new o82(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cv cvVar = new cv((byte) 14, context, (Object) this);
        this.b = cvVar;
        cvVar.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new cc6(1, false));
        frameLayout.addView(this.b, o6f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new g92((Object) this, (Object) context, (byte) 18));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.b.setItemAnimator(qe3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.b, 16, new Class[]{fzb.class, kxb.class, jm5.class, iy7.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        int i = p0c.G6;
        arrayList.add(new t1c(this.b, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        int i2 = p0c.H6;
        arrayList.add(new t1c(this.b, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        ot3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ot3.q(this.currentAccount).s(true);
        u0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        i81.i0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        r93 r93Var = new r93(this, (byte) 1);
        bm.h3(r93Var, 100L);
        i81.d0(new ohc((Object) this, (Object) r93Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                cj9 W = this.b.W(childAt);
                if (W != null) {
                    o82 o82Var = this.a;
                    this.b.getClass();
                    o82Var.t(W, RecyclerView.U(childAt));
                }
            }
        }
        u0(false);
    }

    public final void r0() {
        nt3 nt3Var;
        nt3 nt3Var2;
        String str;
        SharedPreferences.Editor edit = pk7.u1(this.currentAccount).a4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                nt3Var = ot3.q(i2).N;
                nt3Var2 = ot3.q(this.currentAccount).L;
                str = "mobilePreset";
            } else if (i == 1) {
                nt3Var = ot3.q(i2).O;
                nt3Var2 = ot3.q(this.currentAccount).M;
                str = "wifiPreset";
            } else {
                nt3Var = ot3.q(i2).P;
                nt3Var2 = ot3.q(this.currentAccount).K;
                str = "roamingPreset";
            }
            nt3Var.c(nt3Var2);
            nt3Var.g = nt3Var2.b();
            ot3.q(this.currentAccount).Q = 3;
            edit.putInt("currentMobilePreset", 3);
            ot3.q(this.currentAccount).R = 3;
            edit.putInt("currentWifiPreset", 3);
            ot3.q(this.currentAccount).S = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, nt3Var.toString());
        }
        edit.commit();
        ot3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            ot3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        u0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String, vd] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], java.lang.String, ti6] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(Context context, View view, int i, float f) {
        nt3 nt3Var;
        nt3 nt3Var2;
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
            if ((!wi6.a0 || f > bm.M(76.0f)) && (wi6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(j47.j(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                zcf.a(i7).b();
                bm.Z3(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!wi6.a0 || f > bm.M(76.0f)) && (wi6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            iy7 iy7Var = (iy7) view;
            boolean z3 = iy7Var.e.h;
            if (i == this.e) {
                nt3Var = ot3.q(this.currentAccount).N;
                nt3Var2 = ot3.q(this.currentAccount).L;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    nt3Var = ot3.q(i10).O;
                    nt3Var2 = ot3.q(this.currentAccount).M;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    nt3Var = ot3.q(i10).P;
                    nt3Var2 = ot3.q(this.currentAccount).K;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !nt3Var.g) {
                nt3Var.g = !nt3Var.g;
            } else {
                nt3Var.c(nt3Var2);
            }
            SharedPreferences.Editor edit = pk7.u1(this.currentAccount).a4.edit();
            edit.putString(str, nt3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            iy7Var.setChecked(!z3);
            cj9 J = this.b.J(view);
            if (J != null) {
                this.a.t(J, i);
            }
            ot3.q(this.currentAccount).g();
            ot3.q(this.currentAccount).w(i8);
            u0(false);
            return;
        }
        int i11 = 2131752564;
        Object obj = null;
        if (i == this.resetDownloadRow) {
            if (getParentActivity() == null || !view.isEnabled()) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = wi6.M0(2131745698, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131745699, null);
            alertDialog$Builder.j(wi6.M0(2131745707, null), new vd(this) { // from class: s93
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void u(de deVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.r0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new TLMethod_messages_clearAllDrafts(), new tf(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.k7, null);
                return;
            }
            return;
        }
        if (i == this.s) {
            presentFragment(new i81());
            return;
        }
        float f2 = 4.0f;
        if (i == this.useLessDataForCallsRow) {
            SharedPreferences e1 = pk7.e1();
            int i12 = e1.getInt("VoipDataSaving", syc.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {wi6.M0(2131743272, null), wi6.M0(2131743270, null), wi6.M0(2131743271, null), wi6.M0(2131743273, null)};
                String M02 = wi6.M0(2131742702, null);
                t93 t93Var = new t93(this, e1, i);
                Pattern pattern = dk.a;
                LinearLayout k = xu2.k(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    kd9 kd9Var = new kd9(parentActivity, null);
                    float f3 = f2;
                    kd9Var.setPadding(bm.M(f2), 0, bm.M(f3), 0);
                    kd9Var.setTag(Integer.valueOf(i3));
                    dk.a(kd9Var, p0c.a7, p0c.y5, null);
                    kd9Var.b(strArr[i3], i5 == i3);
                    k.addView(kd9Var);
                    kd9Var.setOnClickListener(new t(alertDialog$Builder2, t93Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                alertDialog$Builder2.n(k);
                alertDialog$Builder2.j(wi6.M0(2131752564, null), null);
                setVisibleDialog(deVar2);
                deVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {wi6.M0(2131743272, null), wi6.M0(2131743270, null), wi6.M0(2131743271, null), wi6.M0(2131743273, null)};
            String M022 = wi6.M0(2131742702, null);
            t93 t93Var2 = new t93(this, e1, i);
            Pattern pattern2 = dk.a;
            LinearLayout k2 = xu2.k(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            de deVar22 = alertDialog$Builder22.a;
            deVar22.S = M022;
            alertDialog$Builder22.n(k2);
            alertDialog$Builder22.j(wi6.M0(2131752564, null), null);
            setVisibleDialog(deVar22);
            deVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new qb3());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.E) {
                hqa.v0 = !hqa.v0;
                SharedPreferences.Editor edit2 = pk7.e1().edit();
                edit2.putBoolean("streamMedia", hqa.v0);
                edit2.apply();
                ((kxb) view).setChecked(hqa.v0);
                return;
            }
            if (i == this.G) {
                hqa.w0 = !hqa.w0;
                SharedPreferences.Editor edit3 = pk7.e1().edit();
                edit3.putBoolean("streamAllVideo", hqa.w0);
                edit3.apply();
                ((kxb) view).setChecked(hqa.w0);
                return;
            }
            if (i == this.H) {
                hqa.x0 = !hqa.x0;
                SharedPreferences.Editor edit4 = pk7.e1().edit();
                edit4.putBoolean("streamMkv", hqa.x0);
                edit4.apply();
                ((kxb) view).setChecked(hqa.x0);
                return;
            }
            if (i == this.F) {
                hqa.y0 = !hqa.y0;
                SharedPreferences.Editor edit5 = pk7.e1().edit();
                edit5.putBoolean("saveStreamMedia", hqa.y0);
                edit5.apply();
                ((kxb) view).setChecked(hqa.y0);
                return;
            }
            if (i == this.K) {
                boolean z4 = hqa.a;
                nf6.i = !nf6.e(2048) ? nf6.d(true) | 2048 : nf6.d(true) & (-2049);
                nf6.k();
                if (view instanceof kxb) {
                    ((kxb) view).setChecked(nf6.e(2048));
                    return;
                }
                return;
            }
            if (i == this.L) {
                boolean z5 = hqa.a;
                nf6.i = !nf6.e(1024) ? nf6.d(true) | 1024 : nf6.d(true) & (-1025);
                nf6.k();
                if (view instanceof kxb) {
                    ((kxb) view).setChecked(nf6.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = wi6.M0(2131754102, null);
                de deVar3 = alertDialog$Builder3.a;
                deVar3.S = M03;
                deVar3.U = wi6.M0(2131754103, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(wi6.M0(2131751554, null), new vd(this) { // from class: s93
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // vd
                    public final void u(de deVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.r0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new TLMethod_messages_clearAllDrafts(), new tf(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(wi6.M0(2131752564, null), null);
                showDialog(deVar3);
                TextView textView2 = (TextView) deVar3.d(-1);
                if (textView2 != null) {
                    r1c.X(textView2, p0c.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = wi6.M0(2131744301, null);
        de deVar4 = alertDialog$Builder4.a;
        deVar4.S = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(hqa.c0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(hqa.c0)) {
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
                    e66 e66Var = new e66(context);
                    int i16 = i6;
                    e66Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    e66Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = bm.j0(file.getFreeSpace(), false, false);
                            a0 = wi6.a0(r112, r112, 2131744299, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = bm.j0(file.getFreeSpace(), false, false);
                            a0 = wi6.a0(r112, r112, 2131744300, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = bm.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = wi6.a0(null, null, 2131744298, objArr3);
                    }
                    e66Var.b.setText(wi6.M0(contains ? 2131748860 : 2131745430, r11));
                    e66Var.c.setText(a0);
                    RadioButton radioButton = e66Var.a;
                    radioButton.a(false, false);
                    e66Var.e = r11;
                    e66Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    e66Var.setBackground(p0c.d0(p0c.v0(r11, p0c.C5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(e66Var);
                    e66Var.setOnClickListener(new u93(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752564;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(wi6.M0(i11, r113), r113);
                showDialog(deVar4);
            }
        }
        z2 = true;
        z = z2;
        size = this.c.size();
        i2 = 0;
        while (i2 < size) {
        }
        ?? r1132 = obj;
        alertDialog$Builder4.g(wi6.M0(i11, r1132), r1132);
        showDialog(deVar4);
    }

    public final void t0(int i) {
        if (this.b == null || this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            cj9 W = this.b.W(this.b.getChildAt(i2));
            if (W != null && W.b() == i) {
                this.a.t(W, i);
                return;
            }
        }
    }

    public final void u0(boolean z) {
        int i;
        this.s = true;
        this.U = 3;
        this.w = 2;
        this.n = -1;
        ArrayList g1 = bm.g1();
        this.c = g1;
        if (g1.size() > 1) {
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
        ot3 downloadController = getDownloadController();
        nt3 nt3Var = downloadController.K;
        nt3 nt3Var2 = downloadController.M;
        nt3 nt3Var3 = downloadController.L;
        boolean z2 = nt3Var.a(downloadController.o()) && downloadController.K.b() == downloadController.P.g && nt3Var3.a(downloadController.n()) && nt3Var3.b() == downloadController.N.g && nt3Var2.a(downloadController.p()) && nt3Var2.b() == downloadController.O.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.U;
            this.U = i + 1;
        }
        this.resetDownloadRow = i;
        o82 o82Var = this.a;
        if (o82Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    o82Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    o82Var.g(this.f);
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
        boolean z3 = l21.a;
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
        o82 o82Var2 = this.a;
        if (o82Var2 == null || !z) {
            return;
        }
        o82Var2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
