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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
    public a40 a;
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
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(kh6.M0(2131751635, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 9));
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new a40(this, context, (byte) 3);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cv cvVar = new cv((byte) 14, context, (Object) this);
        this.b = cvVar;
        cvVar.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new ra6(1, false));
        frameLayout.addView(this.b, k1f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new n92((Object) this, (Object) context, (byte) 18));
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        this.b.setItemAnimator(je3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.b, 16, new Class[]{evb.class, ktb.class, zk5.class, ow7.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        int i = nwb.M6;
        arrayList.add(new nxb(this.b, 0, new Class[]{ow7.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i));
        int i2 = nwb.N6;
        arrayList.add(new nxb(this.b, 0, new Class[]{ow7.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        ws3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ws3.q(this.currentAccount).s(true);
        t0(true);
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
        k93 k93Var = new k93(this, (byte) 1);
        bm.g3(k93Var, 100L);
        i81.d0(new bdc((Object) this, (Object) k93Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                ig9 U = this.b.U(childAt);
                if (U != null) {
                    a40 a40Var = this.a;
                    this.b.getClass();
                    a40Var.t(U, RecyclerView.S(childAt));
                }
            }
        }
        t0(false);
    }

    public final void q0() {
        vs3 vs3Var;
        vs3 vs3Var2;
        String str;
        SharedPreferences.Editor edit = xi7.s1(this.currentAccount).a4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                vs3Var = ws3.q(i2).N;
                vs3Var2 = ws3.q(this.currentAccount).L;
                str = "mobilePreset";
            } else if (i == 1) {
                vs3Var = ws3.q(i2).O;
                vs3Var2 = ws3.q(this.currentAccount).M;
                str = "wifiPreset";
            } else {
                vs3Var = ws3.q(i2).P;
                vs3Var2 = ws3.q(this.currentAccount).K;
                str = "roamingPreset";
            }
            vs3Var.c(vs3Var2);
            vs3Var.g = vs3Var2.b();
            ws3.q(this.currentAccount).Q = 3;
            edit.putInt("currentMobilePreset", 3);
            ws3.q(this.currentAccount).R = 3;
            edit.putInt("currentWifiPreset", 3);
            ws3.q(this.currentAccount).S = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, vs3Var.toString());
        }
        edit.commit();
        ws3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            ws3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        t0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String, vd] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], hh6, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(Context context, View view, int i, float f) {
        vs3 vs3Var;
        vs3 vs3Var2;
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
            if ((!kh6.a0 || f > bm.M(76.0f)) && (kh6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(j07.j(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                t7f.a(i7).b();
                bm.Y3(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!kh6.a0 || f > bm.M(76.0f)) && (kh6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            ow7 ow7Var = (ow7) view;
            boolean z3 = ow7Var.e.h;
            if (i == this.e) {
                vs3Var = ws3.q(this.currentAccount).N;
                vs3Var2 = ws3.q(this.currentAccount).L;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    vs3Var = ws3.q(i10).O;
                    vs3Var2 = ws3.q(this.currentAccount).M;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    vs3Var = ws3.q(i10).P;
                    vs3Var2 = ws3.q(this.currentAccount).K;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !vs3Var.g) {
                vs3Var.g = !vs3Var.g;
            } else {
                vs3Var.c(vs3Var2);
            }
            SharedPreferences.Editor edit = xi7.s1(this.currentAccount).a4.edit();
            edit.putString(str, vs3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            ow7Var.setChecked(!z3);
            ig9 H = this.b.H(view);
            if (H != null) {
                this.a.t(H, i);
            }
            ws3.q(this.currentAccount).g();
            ws3.q(this.currentAccount).w(i8);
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
            String M0 = kh6.M0(2131745772, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131745773, null);
            alertDialog$Builder.j(kh6.M0(2131745781, null), new vd(this) { // from class: l93
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void m(de deVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.q0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new tf(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, null);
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
            SharedPreferences e1 = xi7.e1();
            int i12 = e1.getInt("VoipDataSaving", ptc.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {kh6.M0(2131743383, null), kh6.M0(2131743381, null), kh6.M0(2131743382, null), kh6.M0(2131743384, null)};
                String M02 = kh6.M0(2131742814, null);
                m93 m93Var = new m93(this, e1, i);
                Pattern pattern = dk.a;
                LinearLayout l = lu2.l(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    qa9 qa9Var = new qa9(parentActivity, null);
                    float f3 = f2;
                    qa9Var.setPadding(bm.M(f2), 0, bm.M(f3), 0);
                    qa9Var.setTag(Integer.valueOf(i3));
                    dk.a(qa9Var, nwb.g7, nwb.E5, null);
                    qa9Var.b(strArr[i3], i5 == i3);
                    l.addView(qa9Var);
                    qa9Var.setOnClickListener(new t(alertDialog$Builder2, m93Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                alertDialog$Builder2.n(l);
                alertDialog$Builder2.j(kh6.M0(2131752563, null), null);
                setVisibleDialog(deVar2);
                deVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {kh6.M0(2131743383, null), kh6.M0(2131743381, null), kh6.M0(2131743382, null), kh6.M0(2131743384, null)};
            String M022 = kh6.M0(2131742814, null);
            m93 m93Var2 = new m93(this, e1, i);
            Pattern pattern2 = dk.a;
            LinearLayout l2 = lu2.l(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            de deVar22 = alertDialog$Builder22.a;
            deVar22.S = M022;
            alertDialog$Builder22.n(l2);
            alertDialog$Builder22.j(kh6.M0(2131752563, null), null);
            setVisibleDialog(deVar22);
            deVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new jb3());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.E) {
                bna.w0 = !bna.w0;
                SharedPreferences.Editor edit2 = xi7.e1().edit();
                edit2.putBoolean("streamMedia", bna.w0);
                edit2.apply();
                ((ktb) view).setChecked(bna.w0);
                return;
            }
            if (i == this.G) {
                bna.x0 = !bna.x0;
                SharedPreferences.Editor edit3 = xi7.e1().edit();
                edit3.putBoolean("streamAllVideo", bna.x0);
                edit3.apply();
                ((ktb) view).setChecked(bna.x0);
                return;
            }
            if (i == this.H) {
                bna.y0 = !bna.y0;
                SharedPreferences.Editor edit4 = xi7.e1().edit();
                edit4.putBoolean("streamMkv", bna.y0);
                edit4.apply();
                ((ktb) view).setChecked(bna.y0);
                return;
            }
            if (i == this.F) {
                bna.z0 = !bna.z0;
                SharedPreferences.Editor edit5 = xi7.e1().edit();
                edit5.putBoolean("saveStreamMedia", bna.z0);
                edit5.apply();
                ((ktb) view).setChecked(bna.z0);
                return;
            }
            if (i == this.K) {
                boolean z4 = bna.a;
                be6.i = !be6.e(2048) ? be6.d(true) | 2048 : be6.d(true) & (-2049);
                be6.k();
                if (view instanceof ktb) {
                    ((ktb) view).setChecked(be6.e(2048));
                    return;
                }
                return;
            }
            if (i == this.L) {
                boolean z5 = bna.a;
                be6.i = !be6.e(1024) ? be6.d(true) | 1024 : be6.d(true) & (-1025);
                be6.k();
                if (view instanceof ktb) {
                    ((ktb) view).setChecked(be6.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = kh6.M0(2131754102, null);
                de deVar3 = alertDialog$Builder3.a;
                deVar3.S = M03;
                deVar3.U = kh6.M0(2131754103, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(kh6.M0(2131751556, null), new vd(this) { // from class: l93
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // vd
                    public final void m(de deVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.q0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new tf(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(kh6.M0(2131752563, null), null);
                showDialog(deVar3);
                TextView textView2 = (TextView) deVar3.d(-1);
                if (textView2 != null) {
                    lxb.X(textView2, nwb.q7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = kh6.M0(2131744410, null);
        de deVar4 = alertDialog$Builder4.a;
        deVar4.S = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(bna.d0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(bna.d0)) {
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
                    u46 u46Var = new u46(context);
                    int i16 = i6;
                    u46Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    u46Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = bm.j0(file.getFreeSpace(), false, false);
                            a0 = kh6.a0(r112, r112, 2131744408, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = bm.j0(file.getFreeSpace(), false, false);
                            a0 = kh6.a0(r112, r112, 2131744409, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = bm.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = kh6.a0(null, null, 2131744407, objArr3);
                    }
                    u46Var.b.setText(kh6.M0(contains ? 2131748926 : 2131745504, r11));
                    u46Var.c.setText(a0);
                    RadioButton radioButton = u46Var.a;
                    radioButton.a(false, false);
                    u46Var.e = r11;
                    u46Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    u46Var.setBackground(nwb.f0(nwb.x0(r11, nwb.I5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(u46Var);
                    u46Var.setOnClickListener(new n93(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752563;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(kh6.M0(i11, r113), r113);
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
        alertDialog$Builder4.g(kh6.M0(i11, r1132), r1132);
        showDialog(deVar4);
    }

    public final void s0(int i) {
        if (this.b == null || this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            ig9 U = this.b.U(this.b.getChildAt(i2));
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
        ws3 downloadController = getDownloadController();
        vs3 vs3Var = downloadController.K;
        vs3 vs3Var2 = downloadController.M;
        vs3 vs3Var3 = downloadController.L;
        boolean z2 = vs3Var.a(downloadController.o()) && downloadController.K.b() == downloadController.P.g && vs3Var3.a(downloadController.n()) && vs3Var3.b() == downloadController.N.g && vs3Var2.a(downloadController.p()) && vs3Var2.b() == downloadController.O.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.U;
            this.U = i + 1;
        }
        this.resetDownloadRow = i;
        a40 a40Var = this.a;
        if (a40Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    a40Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    a40Var.g(this.f);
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
        a40 a40Var2 = this.a;
        if (a40Var2 == null || !z) {
            return;
        }
        a40Var2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
