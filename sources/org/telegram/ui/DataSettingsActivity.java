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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
    public s20 a;
    public fu b;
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
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(sc6.M0(2131751634, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 10));
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new s20(this, context, (byte) 3);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        fu fuVar = new fu((byte) 14, context, (Object) this);
        this.b = fuVar;
        fuVar.u1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new a66(1, false));
        frameLayout.addView(this.b, que.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new w72((Object) this, (Object) context, (byte) 18));
        ic3 ic3Var = new ic3();
        ic3Var.n(350L);
        ic3Var.o(t43.h);
        ic3Var.C = false;
        ic3Var.m = false;
        this.b.setItemAnimator(ic3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.b, 16, new Class[]{gpb.class, lnb.class, kg5.class, pq7.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        int i = pqb.M6;
        arrayList.add(new prb(this.b, 0, new Class[]{pq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i));
        int i2 = pqb.N6;
        arrayList.add(new prb(this.b, 0, new Class[]{pq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0() {
        uq3 uq3Var;
        uq3 uq3Var2;
        String str;
        SharedPreferences.Editor edit = ce7.s1(this.currentAccount).Y3.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                uq3Var = vq3.q(i2).N;
                uq3Var2 = vq3.q(this.currentAccount).L;
                str = "mobilePreset";
            } else if (i == 1) {
                uq3Var = vq3.q(i2).O;
                uq3Var2 = vq3.q(this.currentAccount).M;
                str = "wifiPreset";
            } else {
                uq3Var = vq3.q(i2).P;
                uq3Var2 = vq3.q(this.currentAccount).K;
                str = "roamingPreset";
            }
            uq3Var.c(uq3Var2);
            uq3Var.g = uq3Var2.b();
            vq3.q(this.currentAccount).Q = 3;
            edit.putInt("currentMobilePreset", 3);
            vq3.q(this.currentAccount).R = 3;
            edit.putInt("currentWifiPreset", 3);
            vq3.q(this.currentAccount).S = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, uq3Var.toString());
        }
        edit.commit();
        vq3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            vq3.q(this.currentAccount).w(i3);
        }
        this.a.l(this.e, 4);
        r0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        vq3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        vq3.q(this.currentAccount).s(true);
        r0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        a71.i0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        k73 k73Var = new k73(this, (byte) 1);
        gl.e3(k73Var, 100L);
        a71.b0(new g7c((Object) this, (Object) k73Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                na9 U = this.b.U(childAt);
                if (U != null) {
                    s20 s20Var = this.a;
                    this.b.getClass();
                    s20Var.t(U, RecyclerView.S(childAt));
                }
            }
        }
        r0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3, types: [ed, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], java.lang.String, qc6] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0(Context context, View view, int i, float f) {
        uq3 uq3Var;
        uq3 uq3Var2;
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
            if ((!sc6.a0 || f > gl.M(76.0f)) && (sc6.a0 || f < view.getMeasuredWidth() - gl.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(uv6.j(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                c1f.a(i7).b();
                gl.W3(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!sc6.a0 || f > gl.M(76.0f)) && (sc6.a0 || f < view.getMeasuredWidth() - gl.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            pq7 pq7Var = (pq7) view;
            boolean z3 = pq7Var.e.h;
            if (i == this.e) {
                uq3Var = vq3.q(this.currentAccount).N;
                uq3Var2 = vq3.q(this.currentAccount).L;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    uq3Var = vq3.q(i10).O;
                    uq3Var2 = vq3.q(this.currentAccount).M;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    uq3Var = vq3.q(i10).P;
                    uq3Var2 = vq3.q(this.currentAccount).K;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !uq3Var.g) {
                uq3Var.g = !uq3Var.g;
            } else {
                uq3Var.c(uq3Var2);
            }
            SharedPreferences.Editor edit = ce7.s1(this.currentAccount).Y3.edit();
            edit.putString(str, uq3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            pq7Var.setChecked(!z3);
            na9 H = this.b.H(view);
            if (H != null) {
                this.a.t(H, i);
            }
            vq3.q(this.currentAccount).g();
            vq3.q(this.currentAccount).w(i8);
            r0(false);
            return;
        }
        int i11 = 2131752562;
        Object obj = null;
        if (i == this.resetDownloadRow) {
            if (getParentActivity() == null || !view.isEnabled()) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = sc6.M0(2131745828, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131745829, null);
            alertDialog$Builder.j(sc6.M0(2131745837, null), new ed(this) { // from class: l73
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void w(hd hdVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.o0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new xe(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, null);
                return;
            }
            return;
        }
        if (i == this.s) {
            presentFragment(new a71());
            return;
        }
        float f2 = 4.0f;
        if (i == this.useLessDataForCallsRow) {
            SharedPreferences e1 = ce7.e1();
            int i12 = e1.getInt("VoipDataSaving", pnc.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {sc6.M0(2131743442, null), sc6.M0(2131743440, null), sc6.M0(2131743441, null), sc6.M0(2131743443, null)};
                String M02 = sc6.M0(2131742873, null);
                m73 m73Var = new m73(this, e1, i);
                Pattern pattern = ij.a;
                LinearLayout m = ks2.m(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    r49 r49Var = new r49(parentActivity, null);
                    float f3 = f2;
                    r49Var.setPadding(gl.M(f2), 0, gl.M(f3), 0);
                    r49Var.setTag(Integer.valueOf(i3));
                    ij.a(r49Var, pqb.g7, pqb.E5, null);
                    r49Var.b(strArr[i3], i5 == i3);
                    m.addView(r49Var);
                    r49Var.setOnClickListener(new t(alertDialog$Builder2, m73Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                alertDialog$Builder2.n(m);
                alertDialog$Builder2.j(sc6.M0(2131752562, null), null);
                setVisibleDialog(hdVar2);
                hdVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {sc6.M0(2131743442, null), sc6.M0(2131743440, null), sc6.M0(2131743441, null), sc6.M0(2131743443, null)};
            String M022 = sc6.M0(2131742873, null);
            m73 m73Var2 = new m73(this, e1, i);
            Pattern pattern2 = ij.a;
            LinearLayout m2 = ks2.m(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            hd hdVar22 = alertDialog$Builder22.a;
            hdVar22.S = M022;
            alertDialog$Builder22.n(m2);
            alertDialog$Builder22.j(sc6.M0(2131752562, null), null);
            setVisibleDialog(hdVar22);
            hdVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new j93());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.E) {
                kha.x0 = !kha.x0;
                SharedPreferences.Editor edit2 = ce7.e1().edit();
                edit2.putBoolean("streamMedia", kha.x0);
                edit2.apply();
                ((lnb) view).setChecked(kha.x0);
                return;
            }
            if (i == this.G) {
                kha.y0 = !kha.y0;
                SharedPreferences.Editor edit3 = ce7.e1().edit();
                edit3.putBoolean("streamAllVideo", kha.y0);
                edit3.apply();
                ((lnb) view).setChecked(kha.y0);
                return;
            }
            if (i == this.H) {
                kha.z0 = !kha.z0;
                SharedPreferences.Editor edit4 = ce7.e1().edit();
                edit4.putBoolean("streamMkv", kha.z0);
                edit4.apply();
                ((lnb) view).setChecked(kha.z0);
                return;
            }
            if (i == this.F) {
                kha.A0 = !kha.A0;
                SharedPreferences.Editor edit5 = ce7.e1().edit();
                edit5.putBoolean("saveStreamMedia", kha.A0);
                edit5.apply();
                ((lnb) view).setChecked(kha.A0);
                return;
            }
            if (i == this.K) {
                boolean z4 = kha.a;
                l96.i = !l96.e(2048) ? l96.d(true) | 2048 : l96.d(true) & (-2049);
                l96.k();
                if (view instanceof lnb) {
                    ((lnb) view).setChecked(l96.e(2048));
                    return;
                }
                return;
            }
            if (i == this.L) {
                boolean z5 = kha.a;
                l96.i = !l96.e(1024) ? l96.d(true) | 1024 : l96.d(true) & (-1025);
                l96.k();
                if (view instanceof lnb) {
                    ((lnb) view).setChecked(l96.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = sc6.M0(2131754102, null);
                hd hdVar3 = alertDialog$Builder3.a;
                hdVar3.S = M03;
                hdVar3.U = sc6.M0(2131754103, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(sc6.M0(2131751555, null), new ed(this) { // from class: l73
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // ed
                    public final void w(hd hdVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.o0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new xe(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(sc6.M0(2131752562, null), null);
                showDialog(hdVar3);
                TextView textView2 = (TextView) hdVar3.c(-1);
                if (textView2 != null) {
                    nrb.X(textView2, pqb.q7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = sc6.M0(2131744469, null);
        hd hdVar4 = alertDialog$Builder4.a;
        hdVar4.S = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(kha.e0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(kha.e0)) {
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
                    e06 e06Var = new e06(context);
                    int i16 = i6;
                    e06Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                    e06Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = gl.j0(file.getFreeSpace(), false, false);
                            a0 = sc6.a0(r112, r112, 2131744467, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = gl.j0(file.getFreeSpace(), false, false);
                            a0 = sc6.a0(r112, r112, 2131744468, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = gl.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = sc6.a0(null, null, 2131744466, objArr3);
                    }
                    e06Var.b.setText(sc6.M0(contains ? 2131748934 : 2131745560, r11));
                    e06Var.c.setText(a0);
                    RadioButton radioButton = e06Var.a;
                    radioButton.a(false, false);
                    e06Var.e = r11;
                    e06Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    e06Var.setBackground(pqb.f0(pqb.w0(r11, pqb.I5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(e06Var);
                    e06Var.setOnClickListener(new n73(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752562;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(sc6.M0(i11, r113), r113);
                showDialog(hdVar4);
            }
        }
        z2 = true;
        z = z2;
        size = this.c.size();
        i2 = 0;
        while (i2 < size) {
        }
        ?? r1132 = obj;
        alertDialog$Builder4.g(sc6.M0(i11, r1132), r1132);
        showDialog(hdVar4);
    }

    public final void q0(int i) {
        if (this.b == null || this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            na9 U = this.b.U(this.b.getChildAt(i2));
            if (U != null && U.b() == i) {
                this.a.t(U, i);
                return;
            }
        }
    }

    public final void r0(boolean z) {
        int i;
        this.s = true;
        this.U = 3;
        this.w = 2;
        this.n = -1;
        ArrayList d1 = gl.d1();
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
        vq3 downloadController = getDownloadController();
        uq3 uq3Var = downloadController.K;
        uq3 uq3Var2 = downloadController.M;
        uq3 uq3Var3 = downloadController.L;
        boolean z2 = uq3Var.a(downloadController.o()) && downloadController.K.b() == downloadController.P.g && uq3Var3.a(downloadController.n()) && uq3Var3.b() == downloadController.N.g && uq3Var2.a(downloadController.p()) && uq3Var2.b() == downloadController.O.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.U;
            this.U = i + 1;
        }
        this.resetDownloadRow = i;
        s20 s20Var = this.a;
        if (s20Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    s20Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    s20Var.g(this.f);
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
        boolean z3 = g11.a;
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
        s20 s20Var2 = this.a;
        if (s20Var2 == null || !z) {
            return;
        }
        s20Var2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
