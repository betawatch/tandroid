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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
    public p30 a;
    public ru b;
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
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(of6.M0(2131751634, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 9));
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new p30(this, context, (byte) 3);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ru ruVar = new ru((byte) 14, context, (Object) this);
        this.b = ruVar;
        ruVar.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new u86(1, false));
        frameLayout.addView(this.b, sye.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new e92((Object) this, (Object) context, (byte) 18));
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.b.setItemAnimator(yd3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 16, new Class[]{nsb.class, tqb.class, fj5.class, pt7.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        int i = wtb.M6;
        arrayList.add(new wub(this.b, 0, new Class[]{pt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i));
        int i2 = wtb.N6;
        arrayList.add(new wub(this.b, 0, new Class[]{pt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.b, 0, new Class[]{tqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        ms3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ms3.q(this.currentAccount).s(true);
        t0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        x71.i0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        a93 a93Var = new a93(this, (byte) 1);
        ol.e3(a93Var, 100L);
        x71.d0(new nac((Object) this, (Object) a93Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                od9 U = this.b.U(childAt);
                if (U != null) {
                    p30 p30Var = this.a;
                    this.b.getClass();
                    p30Var.t(U, RecyclerView.S(childAt));
                }
            }
        }
        t0(false);
    }

    public final void q0() {
        ls3 ls3Var;
        ls3 ls3Var2;
        String str;
        SharedPreferences.Editor edit = yg7.s1(this.currentAccount).Y3.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                ls3Var = ms3.q(i2).N;
                ls3Var2 = ms3.q(this.currentAccount).L;
                str = "mobilePreset";
            } else if (i == 1) {
                ls3Var = ms3.q(i2).O;
                ls3Var2 = ms3.q(this.currentAccount).M;
                str = "wifiPreset";
            } else {
                ls3Var = ms3.q(i2).P;
                ls3Var2 = ms3.q(this.currentAccount).K;
                str = "roamingPreset";
            }
            ls3Var.c(ls3Var2);
            ls3Var.g = ls3Var2.b();
            ms3.q(this.currentAccount).Q = 3;
            edit.putInt("currentMobilePreset", 3);
            ms3.q(this.currentAccount).R = 3;
            edit.putInt("currentWifiPreset", 3);
            ms3.q(this.currentAccount).S = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, ls3Var.toString());
        }
        edit.commit();
        ms3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            ms3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        t0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String, md] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], java.lang.String, lf6] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(Context context, View view, int i, float f) {
        ls3 ls3Var;
        ls3 ls3Var2;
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
            if ((!of6.a0 || f > ol.M(76.0f)) && (of6.a0 || f < view.getMeasuredWidth() - ol.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(my6.j(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                z4f.a(i7).b();
                ol.W3(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!of6.a0 || f > ol.M(76.0f)) && (of6.a0 || f < view.getMeasuredWidth() - ol.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            pt7 pt7Var = (pt7) view;
            boolean z3 = pt7Var.e.h;
            if (i == this.e) {
                ls3Var = ms3.q(this.currentAccount).N;
                ls3Var2 = ms3.q(this.currentAccount).L;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    ls3Var = ms3.q(i10).O;
                    ls3Var2 = ms3.q(this.currentAccount).M;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    ls3Var = ms3.q(i10).P;
                    ls3Var2 = ms3.q(this.currentAccount).K;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !ls3Var.g) {
                ls3Var.g = !ls3Var.g;
            } else {
                ls3Var.c(ls3Var2);
            }
            SharedPreferences.Editor edit = yg7.s1(this.currentAccount).Y3.edit();
            edit.putString(str, ls3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            pt7Var.setChecked(!z3);
            od9 H = this.b.H(view);
            if (H != null) {
                this.a.t(H, i);
            }
            ms3.q(this.currentAccount).g();
            ms3.q(this.currentAccount).w(i8);
            t0(false);
            return;
        }
        int i11 = 2131752562;
        Object obj = null;
        if (i == this.resetDownloadRow) {
            if (getParentActivity() == null || !view.isEnabled()) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = of6.M0(2131745823, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131745824, null);
            alertDialog$Builder.j(of6.M0(2131745832, null), new md(this) { // from class: b93
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // md
                public final void n(pd pdVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.q0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new ff(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
                return;
            }
            return;
        }
        if (i == this.s) {
            presentFragment(new x71());
            return;
        }
        float f2 = 4.0f;
        if (i == this.useLessDataForCallsRow) {
            SharedPreferences e1 = yg7.e1();
            int i12 = e1.getInt("VoipDataSaving", arc.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {of6.M0(2131743436, null), of6.M0(2131743434, null), of6.M0(2131743435, null), of6.M0(2131743437, null)};
                String M02 = of6.M0(2131742867, null);
                c93 c93Var = new c93(this, e1, i);
                Pattern pattern = qj.a;
                LinearLayout m = wt2.m(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    s79 s79Var = new s79(parentActivity, null);
                    float f3 = f2;
                    s79Var.setPadding(ol.M(f2), 0, ol.M(f3), 0);
                    s79Var.setTag(Integer.valueOf(i3));
                    qj.a(s79Var, wtb.g7, wtb.E5, null);
                    s79Var.b(strArr[i3], i5 == i3);
                    m.addView(s79Var);
                    s79Var.setOnClickListener(new t(alertDialog$Builder2, c93Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                pd pdVar2 = alertDialog$Builder2.a;
                pdVar2.S = M02;
                alertDialog$Builder2.n(m);
                alertDialog$Builder2.j(of6.M0(2131752562, null), null);
                setVisibleDialog(pdVar2);
                pdVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {of6.M0(2131743436, null), of6.M0(2131743434, null), of6.M0(2131743435, null), of6.M0(2131743437, null)};
            String M022 = of6.M0(2131742867, null);
            c93 c93Var2 = new c93(this, e1, i);
            Pattern pattern2 = qj.a;
            LinearLayout m2 = wt2.m(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            pd pdVar22 = alertDialog$Builder22.a;
            pdVar22.S = M022;
            alertDialog$Builder22.n(m2);
            alertDialog$Builder22.j(of6.M0(2131752562, null), null);
            setVisibleDialog(pdVar22);
            pdVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new za3());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.E) {
                lka.w0 = !lka.w0;
                SharedPreferences.Editor edit2 = yg7.e1().edit();
                edit2.putBoolean("streamMedia", lka.w0);
                edit2.apply();
                ((tqb) view).setChecked(lka.w0);
                return;
            }
            if (i == this.G) {
                lka.x0 = !lka.x0;
                SharedPreferences.Editor edit3 = yg7.e1().edit();
                edit3.putBoolean("streamAllVideo", lka.x0);
                edit3.apply();
                ((tqb) view).setChecked(lka.x0);
                return;
            }
            if (i == this.H) {
                lka.y0 = !lka.y0;
                SharedPreferences.Editor edit4 = yg7.e1().edit();
                edit4.putBoolean("streamMkv", lka.y0);
                edit4.apply();
                ((tqb) view).setChecked(lka.y0);
                return;
            }
            if (i == this.F) {
                lka.z0 = !lka.z0;
                SharedPreferences.Editor edit5 = yg7.e1().edit();
                edit5.putBoolean("saveStreamMedia", lka.z0);
                edit5.apply();
                ((tqb) view).setChecked(lka.z0);
                return;
            }
            if (i == this.K) {
                boolean z4 = lka.a;
                fc6.i = !fc6.e(2048) ? fc6.d(true) | 2048 : fc6.d(true) & (-2049);
                fc6.k();
                if (view instanceof tqb) {
                    ((tqb) view).setChecked(fc6.e(2048));
                    return;
                }
                return;
            }
            if (i == this.L) {
                boolean z5 = lka.a;
                fc6.i = !fc6.e(1024) ? fc6.d(true) | 1024 : fc6.d(true) & (-1025);
                fc6.k();
                if (view instanceof tqb) {
                    ((tqb) view).setChecked(fc6.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = of6.M0(2131754102, null);
                pd pdVar3 = alertDialog$Builder3.a;
                pdVar3.S = M03;
                pdVar3.U = of6.M0(2131754103, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(of6.M0(2131751555, null), new md(this) { // from class: b93
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // md
                    public final void n(pd pdVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.q0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new ff(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(of6.M0(2131752562, null), null);
                showDialog(pdVar3);
                TextView textView2 = (TextView) pdVar3.c(-1);
                if (textView2 != null) {
                    uub.X(textView2, wtb.q7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = of6.M0(2131744463, null);
        pd pdVar4 = alertDialog$Builder4.a;
        pdVar4.S = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(lka.d0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(lka.d0)) {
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
                    y26 y26Var = new y26(context);
                    int i16 = i6;
                    y26Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                    y26Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = ol.j0(file.getFreeSpace(), false, false);
                            a0 = of6.a0(r112, r112, 2131744461, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = ol.j0(file.getFreeSpace(), false, false);
                            a0 = of6.a0(r112, r112, 2131744462, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = ol.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = of6.a0(null, null, 2131744460, objArr3);
                    }
                    y26Var.b.setText(of6.M0(contains ? 2131748934 : 2131745555, r11));
                    y26Var.c.setText(a0);
                    RadioButton radioButton = y26Var.a;
                    radioButton.a(false, false);
                    y26Var.e = r11;
                    y26Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    y26Var.setBackground(wtb.f0(wtb.w0(r11, wtb.I5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(y26Var);
                    y26Var.setOnClickListener(new d93(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752562;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(of6.M0(i11, r113), r113);
                showDialog(pdVar4);
            }
        }
        z2 = true;
        z = z2;
        size = this.c.size();
        i2 = 0;
        while (i2 < size) {
        }
        ?? r1132 = obj;
        alertDialog$Builder4.g(of6.M0(i11, r1132), r1132);
        showDialog(pdVar4);
    }

    public final void s0(int i) {
        if (this.b == null || this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            od9 U = this.b.U(this.b.getChildAt(i2));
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
        ArrayList d1 = ol.d1();
        this.c = d1;
        if (d1.size() > 1) {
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
        ms3 downloadController = getDownloadController();
        ls3 ls3Var = downloadController.K;
        ls3 ls3Var2 = downloadController.M;
        ls3 ls3Var3 = downloadController.L;
        boolean z2 = ls3Var.a(downloadController.o()) && downloadController.K.b() == downloadController.P.g && ls3Var3.a(downloadController.n()) && ls3Var3.b() == downloadController.N.g && ls3Var2.a(downloadController.p()) && ls3Var2.b() == downloadController.O.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.U;
            this.U = i + 1;
        }
        this.resetDownloadRow = i;
        p30 p30Var = this.a;
        if (p30Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    p30Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    p30Var.g(this.f);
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
        boolean z3 = d21.a;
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
        p30 p30Var2 = this.a;
        if (p30Var2 == null || !z) {
            return;
        }
        p30Var2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
