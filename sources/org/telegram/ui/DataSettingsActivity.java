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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
    public v30 a;
    public xu b;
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
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fg6.M0(2131751635, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 9));
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new v30(this, context, (byte) 3);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        xu xuVar = new xu((byte) 14, context, (Object) this);
        this.b = xuVar;
        xuVar.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new l96(1, false));
        frameLayout.addView(this.b, n0f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new j92((Object) this, (Object) context, (byte) 18));
        ee3 ee3Var = new ee3();
        ee3Var.n(350L);
        ee3Var.o(n63.h);
        ee3Var.C = false;
        ee3Var.m = false;
        this.b.setItemAnimator(ee3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.b, 16, new Class[]{iub.class, osb.class, vj5.class, jv7.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        int i = svb.M6;
        arrayList.add(new swb(this.b, 0, new Class[]{jv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i));
        int i2 = svb.N6;
        arrayList.add(new swb(this.b, 0, new Class[]{jv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        ss3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ss3.q(this.currentAccount).s(true);
        t0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        d81.i0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        f93 f93Var = new f93(this, (byte) 1);
        ul.f3(f93Var, 100L);
        d81.d0(new hcc((Object) this, (Object) f93Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                ef9 U = this.b.U(childAt);
                if (U != null) {
                    v30 v30Var = this.a;
                    this.b.getClass();
                    v30Var.t(U, RecyclerView.S(childAt));
                }
            }
        }
        t0(false);
    }

    public final void q0() {
        rs3 rs3Var;
        rs3 rs3Var2;
        String str;
        SharedPreferences.Editor edit = qh7.s1(this.currentAccount).a4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                rs3Var = ss3.q(i2).N;
                rs3Var2 = ss3.q(this.currentAccount).L;
                str = "mobilePreset";
            } else if (i == 1) {
                rs3Var = ss3.q(i2).O;
                rs3Var2 = ss3.q(this.currentAccount).M;
                str = "wifiPreset";
            } else {
                rs3Var = ss3.q(i2).P;
                rs3Var2 = ss3.q(this.currentAccount).K;
                str = "roamingPreset";
            }
            rs3Var.c(rs3Var2);
            rs3Var.g = rs3Var2.b();
            ss3.q(this.currentAccount).Q = 3;
            edit.putInt("currentMobilePreset", 3);
            ss3.q(this.currentAccount).R = 3;
            edit.putInt("currentWifiPreset", 3);
            ss3.q(this.currentAccount).S = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, rs3Var.toString());
        }
        edit.commit();
        ss3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            ss3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        t0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String, td] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], cg6, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(Context context, View view, int i, float f) {
        rs3 rs3Var;
        rs3 rs3Var2;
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
            if ((!fg6.a0 || f > ul.M(76.0f)) && (fg6.a0 || f < view.getMeasuredWidth() - ul.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(ez6.j(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                y6f.a(i7).b();
                ul.X3(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!fg6.a0 || f > ul.M(76.0f)) && (fg6.a0 || f < view.getMeasuredWidth() - ul.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            jv7 jv7Var = (jv7) view;
            boolean z3 = jv7Var.e.h;
            if (i == this.e) {
                rs3Var = ss3.q(this.currentAccount).N;
                rs3Var2 = ss3.q(this.currentAccount).L;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    rs3Var = ss3.q(i10).O;
                    rs3Var2 = ss3.q(this.currentAccount).M;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    rs3Var = ss3.q(i10).P;
                    rs3Var2 = ss3.q(this.currentAccount).K;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !rs3Var.g) {
                rs3Var.g = !rs3Var.g;
            } else {
                rs3Var.c(rs3Var2);
            }
            SharedPreferences.Editor edit = qh7.s1(this.currentAccount).a4.edit();
            edit.putString(str, rs3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            jv7Var.setChecked(!z3);
            ef9 H = this.b.H(view);
            if (H != null) {
                this.a.t(H, i);
            }
            ss3.q(this.currentAccount).g();
            ss3.q(this.currentAccount).w(i8);
            t0(false);
            return;
        }
        int i11 = 2131752563;
        Object obj = null;
        if (i == this.resetDownloadRow) {
            if (getParentActivity() == null || !view.isEnabled()) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fg6.M0(2131745781, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131745782, null);
            alertDialog$Builder.j(fg6.M0(2131745790, null), new td(this) { // from class: g93
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // td
                public final void r(wd wdVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.q0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new nf(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            showDialog(wdVar);
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, null);
                return;
            }
            return;
        }
        if (i == this.s) {
            presentFragment(new d81());
            return;
        }
        float f2 = 4.0f;
        if (i == this.useLessDataForCallsRow) {
            SharedPreferences e1 = qh7.e1();
            int i12 = e1.getInt("VoipDataSaving", xsc.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {fg6.M0(2131743392, null), fg6.M0(2131743390, null), fg6.M0(2131743391, null), fg6.M0(2131743393, null)};
                String M02 = fg6.M0(2131742823, null);
                h93 h93Var = new h93(this, e1, i);
                Pattern pattern = xj.a;
                LinearLayout l = gu2.l(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    l99 l99Var = new l99(parentActivity, null);
                    float f3 = f2;
                    l99Var.setPadding(ul.M(f2), 0, ul.M(f3), 0);
                    l99Var.setTag(Integer.valueOf(i3));
                    xj.a(l99Var, svb.g7, svb.E5, null);
                    l99Var.b(strArr[i3], i5 == i3);
                    l.addView(l99Var);
                    l99Var.setOnClickListener(new t(alertDialog$Builder2, h93Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                wd wdVar2 = alertDialog$Builder2.a;
                wdVar2.S = M02;
                alertDialog$Builder2.n(l);
                alertDialog$Builder2.j(fg6.M0(2131752563, null), null);
                setVisibleDialog(wdVar2);
                wdVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {fg6.M0(2131743392, null), fg6.M0(2131743390, null), fg6.M0(2131743391, null), fg6.M0(2131743393, null)};
            String M022 = fg6.M0(2131742823, null);
            h93 h93Var2 = new h93(this, e1, i);
            Pattern pattern2 = xj.a;
            LinearLayout l2 = gu2.l(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            wd wdVar22 = alertDialog$Builder22.a;
            wdVar22.S = M022;
            alertDialog$Builder22.n(l2);
            alertDialog$Builder22.j(fg6.M0(2131752563, null), null);
            setVisibleDialog(wdVar22);
            wdVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new eb3());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.E) {
                fma.w0 = !fma.w0;
                SharedPreferences.Editor edit2 = qh7.e1().edit();
                edit2.putBoolean("streamMedia", fma.w0);
                edit2.apply();
                ((osb) view).setChecked(fma.w0);
                return;
            }
            if (i == this.G) {
                fma.x0 = !fma.x0;
                SharedPreferences.Editor edit3 = qh7.e1().edit();
                edit3.putBoolean("streamAllVideo", fma.x0);
                edit3.apply();
                ((osb) view).setChecked(fma.x0);
                return;
            }
            if (i == this.H) {
                fma.y0 = !fma.y0;
                SharedPreferences.Editor edit4 = qh7.e1().edit();
                edit4.putBoolean("streamMkv", fma.y0);
                edit4.apply();
                ((osb) view).setChecked(fma.y0);
                return;
            }
            if (i == this.F) {
                fma.z0 = !fma.z0;
                SharedPreferences.Editor edit5 = qh7.e1().edit();
                edit5.putBoolean("saveStreamMedia", fma.z0);
                edit5.apply();
                ((osb) view).setChecked(fma.z0);
                return;
            }
            if (i == this.K) {
                boolean z4 = fma.a;
                wc6.i = !wc6.e(2048) ? wc6.d(true) | 2048 : wc6.d(true) & (-2049);
                wc6.k();
                if (view instanceof osb) {
                    ((osb) view).setChecked(wc6.e(2048));
                    return;
                }
                return;
            }
            if (i == this.L) {
                boolean z5 = fma.a;
                wc6.i = !wc6.e(1024) ? wc6.d(true) | 1024 : wc6.d(true) & (-1025);
                wc6.k();
                if (view instanceof osb) {
                    ((osb) view).setChecked(wc6.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = fg6.M0(2131754102, null);
                wd wdVar3 = alertDialog$Builder3.a;
                wdVar3.S = M03;
                wdVar3.U = fg6.M0(2131754103, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(fg6.M0(2131751556, null), new td(this) { // from class: g93
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // td
                    public final void r(wd wdVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.q0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new nf(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(fg6.M0(2131752563, null), null);
                showDialog(wdVar3);
                TextView textView2 = (TextView) wdVar3.f(-1);
                if (textView2 != null) {
                    qwb.X(textView2, svb.q7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = fg6.M0(2131744419, null);
        wd wdVar4 = alertDialog$Builder4.a;
        wdVar4.S = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(fma.d0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(fma.d0)) {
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
                    o36 o36Var = new o36(context);
                    int i16 = i6;
                    o36Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                    o36Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = ul.j0(file.getFreeSpace(), false, false);
                            a0 = fg6.a0(r112, r112, 2131744417, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = ul.j0(file.getFreeSpace(), false, false);
                            a0 = fg6.a0(r112, r112, 2131744418, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = ul.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = fg6.a0(null, null, 2131744416, objArr3);
                    }
                    o36Var.b.setText(fg6.M0(contains ? 2131748935 : 2131745513, r11));
                    o36Var.c.setText(a0);
                    RadioButton radioButton = o36Var.a;
                    radioButton.a(false, false);
                    o36Var.e = r11;
                    o36Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    o36Var.setBackground(svb.f0(svb.x0(r11, svb.I5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(o36Var);
                    o36Var.setOnClickListener(new i93(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752563;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(fg6.M0(i11, r113), r113);
                showDialog(wdVar4);
            }
        }
        z2 = true;
        z = z2;
        size = this.c.size();
        i2 = 0;
        while (i2 < size) {
        }
        ?? r1132 = obj;
        alertDialog$Builder4.g(fg6.M0(i11, r1132), r1132);
        showDialog(wdVar4);
    }

    public final void s0(int i) {
        if (this.b == null || this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            ef9 U = this.b.U(this.b.getChildAt(i2));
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
        ArrayList e1 = ul.e1();
        this.c = e1;
        if (e1.size() > 1) {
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
        ss3 downloadController = getDownloadController();
        rs3 rs3Var = downloadController.K;
        rs3 rs3Var2 = downloadController.M;
        rs3 rs3Var3 = downloadController.L;
        boolean z2 = rs3Var.a(downloadController.o()) && downloadController.K.b() == downloadController.P.g && rs3Var3.a(downloadController.n()) && rs3Var3.b() == downloadController.N.g && rs3Var2.a(downloadController.p()) && rs3Var2.b() == downloadController.O.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.U;
            this.U = i + 1;
        }
        this.resetDownloadRow = i;
        v30 v30Var = this.a;
        if (v30Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    v30Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    v30Var.g(this.f);
                    this.a.r(i4);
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
        boolean z3 = j21.a;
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
        v30 v30Var2 = this.a;
        if (v30Var2 == null || !z) {
            return;
        }
        v30Var2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
