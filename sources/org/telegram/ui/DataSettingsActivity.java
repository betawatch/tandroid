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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
    public t82 a;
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
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.C6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fi6.M0(2131751636, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 10));
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new t82(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cv cvVar = new cv((byte) 15, context, (Object) this);
        this.b = cvVar;
        cvVar.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new lb6(1, false));
        frameLayout.addView(this.b, x2f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new l92((Object) this, (Object) context, (byte) 18));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.b.setItemAnimator(ve3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.b, 16, new Class[]{nwb.class, tub.class, tl5.class, zw7.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        int i = vxb.G6;
        arrayList.add(new zyb(this.b, 0, new Class[]{zw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i));
        int i2 = vxb.H6;
        arrayList.add(new zyb(this.b, 0, new Class[]{zw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        it3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        it3.q(this.currentAccount).s(true);
        u0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        l81.i0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        w93 w93Var = new w93(this, (byte) 1);
        bm.g3(w93Var, 100L);
        l81.e0(new oec((Object) this, (Object) w93Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                bh9 V = this.b.V(childAt);
                if (V != null) {
                    t82 t82Var = this.a;
                    this.b.getClass();
                    t82Var.t(V, RecyclerView.T(childAt));
                }
            }
        }
        u0(false);
    }

    public final void r0() {
        ht3 ht3Var;
        ht3 ht3Var2;
        String str;
        SharedPreferences.Editor edit = ij7.s1(this.currentAccount).a4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                ht3Var = it3.q(i2).N;
                ht3Var2 = it3.q(this.currentAccount).L;
                str = "mobilePreset";
            } else if (i == 1) {
                ht3Var = it3.q(i2).O;
                ht3Var2 = it3.q(this.currentAccount).M;
                str = "wifiPreset";
            } else {
                ht3Var = it3.q(i2).P;
                ht3Var2 = it3.q(this.currentAccount).K;
                str = "roamingPreset";
            }
            ht3Var.c(ht3Var2);
            ht3Var.g = ht3Var2.b();
            it3.q(this.currentAccount).Q = 3;
            edit.putInt("currentMobilePreset", 3);
            it3.q(this.currentAccount).R = 3;
            edit.putInt("currentWifiPreset", 3);
            it3.q(this.currentAccount).S = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, ht3Var.toString());
        }
        edit.commit();
        it3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            it3.q(this.currentAccount).w(i3);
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
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], ci6, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(Context context, View view, int i, float f) {
        ht3 ht3Var;
        ht3 ht3Var2;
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
            if ((!fi6.a0 || f > bm.M(76.0f)) && (fi6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(a37.j(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                f9f.a(i7).b();
                bm.Y3(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!fi6.a0 || f > bm.M(76.0f)) && (fi6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            zw7 zw7Var = (zw7) view;
            boolean z3 = zw7Var.e.h;
            if (i == this.e) {
                ht3Var = it3.q(this.currentAccount).N;
                ht3Var2 = it3.q(this.currentAccount).L;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    ht3Var = it3.q(i10).O;
                    ht3Var2 = it3.q(this.currentAccount).M;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    ht3Var = it3.q(i10).P;
                    ht3Var2 = it3.q(this.currentAccount).K;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !ht3Var.g) {
                ht3Var.g = !ht3Var.g;
            } else {
                ht3Var.c(ht3Var2);
            }
            SharedPreferences.Editor edit = ij7.s1(this.currentAccount).a4.edit();
            edit.putString(str, ht3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            zw7Var.setChecked(!z3);
            bh9 I = this.b.I(view);
            if (I != null) {
                this.a.t(I, i);
            }
            it3.q(this.currentAccount).g();
            it3.q(this.currentAccount).w(i8);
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
            String M0 = fi6.M0(2131745748, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131745749, null);
            alertDialog$Builder.j(fi6.M0(2131745757, null), new vd(this) { // from class: x93
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void o(de deVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.r0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new tf(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, null);
                return;
            }
            return;
        }
        if (i == this.s) {
            presentFragment(new l81());
            return;
        }
        float f2 = 4.0f;
        if (i == this.useLessDataForCallsRow) {
            SharedPreferences e1 = ij7.e1();
            int i12 = e1.getInt("VoipDataSaving", zuc.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {fi6.M0(2131743353, null), fi6.M0(2131743351, null), fi6.M0(2131743352, null), fi6.M0(2131743354, null)};
                String M02 = fi6.M0(2131742783, null);
                y93 y93Var = new y93(this, e1, i);
                Pattern pattern = dk.a;
                LinearLayout k = zu2.k(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    ib9 ib9Var = new ib9(parentActivity, null);
                    float f3 = f2;
                    ib9Var.setPadding(bm.M(f2), 0, bm.M(f3), 0);
                    ib9Var.setTag(Integer.valueOf(i3));
                    dk.a(ib9Var, vxb.a7, vxb.y5, null);
                    ib9Var.b(strArr[i3], i5 == i3);
                    k.addView(ib9Var);
                    ib9Var.setOnClickListener(new t(alertDialog$Builder2, y93Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                alertDialog$Builder2.n(k);
                alertDialog$Builder2.j(fi6.M0(2131752564, null), null);
                setVisibleDialog(deVar2);
                deVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {fi6.M0(2131743353, null), fi6.M0(2131743351, null), fi6.M0(2131743352, null), fi6.M0(2131743354, null)};
            String M022 = fi6.M0(2131742783, null);
            y93 y93Var2 = new y93(this, e1, i);
            Pattern pattern2 = dk.a;
            LinearLayout k2 = zu2.k(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            de deVar22 = alertDialog$Builder22.a;
            deVar22.S = M022;
            alertDialog$Builder22.n(k2);
            alertDialog$Builder22.j(fi6.M0(2131752564, null), null);
            setVisibleDialog(deVar22);
            deVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new vb3());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.E) {
                doa.w0 = !doa.w0;
                SharedPreferences.Editor edit2 = ij7.e1().edit();
                edit2.putBoolean("streamMedia", doa.w0);
                edit2.apply();
                ((tub) view).setChecked(doa.w0);
                return;
            }
            if (i == this.G) {
                doa.x0 = !doa.x0;
                SharedPreferences.Editor edit3 = ij7.e1().edit();
                edit3.putBoolean("streamAllVideo", doa.x0);
                edit3.apply();
                ((tub) view).setChecked(doa.x0);
                return;
            }
            if (i == this.H) {
                doa.y0 = !doa.y0;
                SharedPreferences.Editor edit4 = ij7.e1().edit();
                edit4.putBoolean("streamMkv", doa.y0);
                edit4.apply();
                ((tub) view).setChecked(doa.y0);
                return;
            }
            if (i == this.F) {
                doa.z0 = !doa.z0;
                SharedPreferences.Editor edit5 = ij7.e1().edit();
                edit5.putBoolean("saveStreamMedia", doa.z0);
                edit5.apply();
                ((tub) view).setChecked(doa.z0);
                return;
            }
            if (i == this.K) {
                boolean z4 = doa.a;
                we6.i = !we6.e(2048) ? we6.d(true) | 2048 : we6.d(true) & (-2049);
                we6.k();
                if (view instanceof tub) {
                    ((tub) view).setChecked(we6.e(2048));
                    return;
                }
                return;
            }
            if (i == this.L) {
                boolean z5 = doa.a;
                we6.i = !we6.e(1024) ? we6.d(true) | 1024 : we6.d(true) & (-1025);
                we6.k();
                if (view instanceof tub) {
                    ((tub) view).setChecked(we6.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = fi6.M0(2131754102, null);
                de deVar3 = alertDialog$Builder3.a;
                deVar3.S = M03;
                deVar3.U = fi6.M0(2131754103, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(fi6.M0(2131751557, null), new vd(this) { // from class: x93
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // vd
                    public final void o(de deVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.r0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new tf(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(fi6.M0(2131752564, null), null);
                showDialog(deVar3);
                TextView textView2 = (TextView) deVar3.d(-1);
                if (textView2 != null) {
                    xyb.X(textView2, vxb.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = fi6.M0(2131744380, null);
        de deVar4 = alertDialog$Builder4.a;
        deVar4.S = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(doa.d0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(doa.d0)) {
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
                    n56 n56Var = new n56(context);
                    int i16 = i6;
                    n56Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    n56Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = bm.j0(file.getFreeSpace(), false, false);
                            a0 = fi6.a0(r112, r112, 2131744378, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = bm.j0(file.getFreeSpace(), false, false);
                            a0 = fi6.a0(r112, r112, 2131744379, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = bm.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = fi6.a0(null, null, 2131744377, objArr3);
                    }
                    n56Var.b.setText(fi6.M0(contains ? 2131748909 : 2131745480, r11));
                    n56Var.c.setText(a0);
                    RadioButton radioButton = n56Var.a;
                    radioButton.a(false, false);
                    n56Var.e = r11;
                    n56Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    n56Var.setBackground(vxb.c0(vxb.v0(r11, vxb.C5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(n56Var);
                    n56Var.setOnClickListener(new z93(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752564;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(fi6.M0(i11, r113), r113);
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
        alertDialog$Builder4.g(fi6.M0(i11, r1132), r1132);
        showDialog(deVar4);
    }

    public final void t0(int i) {
        if (this.b == null || this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            bh9 V = this.b.V(this.b.getChildAt(i2));
            if (V != null && V.b() == i) {
                this.a.t(V, i);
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
        ArrayList f1 = bm.f1();
        this.c = f1;
        if (f1.size() > 1) {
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
        it3 downloadController = getDownloadController();
        ht3 ht3Var = downloadController.K;
        ht3 ht3Var2 = downloadController.M;
        ht3 ht3Var3 = downloadController.L;
        boolean z2 = ht3Var.a(downloadController.o()) && downloadController.K.b() == downloadController.P.g && ht3Var3.a(downloadController.n()) && ht3Var3.b() == downloadController.N.g && ht3Var2.a(downloadController.p()) && ht3Var2.b() == downloadController.O.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.U;
            this.U = i + 1;
        }
        this.resetDownloadRow = i;
        t82 t82Var = this.a;
        if (t82Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    t82Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    t82Var.g(this.f);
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
        boolean z3 = o21.a;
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
        t82 t82Var2 = this.a;
        if (t82Var2 == null || !z) {
            return;
        }
        t82Var2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
