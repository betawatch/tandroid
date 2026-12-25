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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
    public ra2 a;
    public boolean a0;
    public ew b;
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
            vo9 W = this.b.W(this.b.getChildAt(i2));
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
        ArrayList g1 = cn.g1();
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
        gx3 downloadController = getDownloadController();
        fx3 fx3Var = downloadController.N;
        fx3 fx3Var2 = downloadController.P;
        fx3 fx3Var3 = downloadController.O;
        boolean z2 = fx3Var.a(downloadController.o()) && downloadController.N.b() == downloadController.S.g && fx3Var3.a(downloadController.n()) && fx3Var3.b() == downloadController.Q.g && fx3Var2.a(downloadController.p()) && fx3Var2.b() == downloadController.R.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.X;
            this.X = i + 1;
        }
        this.resetDownloadRow = i;
        ra2 ra2Var = this.a;
        if (ra2Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    ra2Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    ra2Var.g(this.f);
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
        boolean z3 = e41.a;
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
        ra2 ra2Var2 = this.a;
        if (ra2Var2 == null || !z) {
            return;
        }
        ra2Var2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(uo6.M0(2131751600, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 10));
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new ra2(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ew ewVar = new ew((byte) 14, context, (Object) this);
        this.b = ewVar;
        ewVar.z1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new bi6(1, false));
        frameLayout.addView(this.b, eff.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new jb2((Object) this, (Object) context, (byte) 18));
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        this.b.setItemAnimator(rh3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 16, new Class[]{u5c.class, a4c.class, tr5.class, g48.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        int i = d7c.G6;
        arrayList.add(new h8c(this.b, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i));
        int i2 = d7c.H6;
        arrayList.add(new h8c(this.b, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        gx3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        gx3.q(this.currentAccount).s(true);
        B0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ba1.l0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ec3 ec3Var = new ec3(this, (byte) 1);
        cn.h3(ec3Var, 100L);
        ba1.k0(new moc((Object) this, (Object) ec3Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                vo9 W = this.b.W(childAt);
                if (W != null) {
                    ra2 ra2Var = this.a;
                    this.b.getClass();
                    ra2Var.t(W, RecyclerView.U(childAt));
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
        fx3 fx3Var;
        fx3 fx3Var2;
        String str;
        SharedPreferences.Editor edit = cq7.w1(this.currentAccount).d4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                fx3Var = gx3.q(i2).Q;
                fx3Var2 = gx3.q(this.currentAccount).O;
                str = "mobilePreset";
            } else if (i == 1) {
                fx3Var = gx3.q(i2).R;
                fx3Var2 = gx3.q(this.currentAccount).P;
                str = "wifiPreset";
            } else {
                fx3Var = gx3.q(i2).S;
                fx3Var2 = gx3.q(this.currentAccount).N;
                str = "roamingPreset";
            }
            fx3Var.c(fx3Var2);
            fx3Var.g = fx3Var2.b();
            gx3.q(this.currentAccount).T = 3;
            edit.putInt("currentMobilePreset", 3);
            gx3.q(this.currentAccount).U = 3;
            edit.putInt("currentWifiPreset", 3);
            gx3.q(this.currentAccount).V = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, fx3Var.toString());
        }
        edit.commit();
        gx3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            gx3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        B0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String, we] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], java.lang.String, ro6] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(Context context, View view, int i, float f) {
        fx3 fx3Var;
        fx3 fx3Var2;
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
            if ((!uo6.a0 || f > cn.M(76.0f)) && (uo6.a0 || f < view.getMeasuredWidth() - cn.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(hd9.i(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                plf.a(i7).b();
                cn.Z3(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!uo6.a0 || f > cn.M(76.0f)) && (uo6.a0 || f < view.getMeasuredWidth() - cn.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            g48 g48Var = (g48) view;
            boolean z3 = g48Var.e.h;
            if (i == this.e) {
                fx3Var = gx3.q(this.currentAccount).Q;
                fx3Var2 = gx3.q(this.currentAccount).O;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    fx3Var = gx3.q(i10).R;
                    fx3Var2 = gx3.q(this.currentAccount).P;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    fx3Var = gx3.q(i10).S;
                    fx3Var2 = gx3.q(this.currentAccount).N;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !fx3Var.g) {
                fx3Var.g = !fx3Var.g;
            } else {
                fx3Var.c(fx3Var2);
            }
            SharedPreferences.Editor edit = cq7.w1(this.currentAccount).d4.edit();
            edit.putString(str, fx3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            g48Var.setChecked(!z3);
            vo9 J = this.b.J(view);
            if (J != null) {
                this.a.t(J, i);
            }
            gx3.q(this.currentAccount).g();
            gx3.q(this.currentAccount).w(i8);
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
            String M0 = uo6.M0(2131745670, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131745671, null);
            alertDialog$Builder.j(uo6.M0(2131745679, null), new we(this) { // from class: fc3
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // we
                public final void y(ef efVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.y0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new TLMethod_messages_clearAllDrafts(), new ug(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, null);
                return;
            }
            return;
        }
        if (i == this.s) {
            presentFragment(new ba1());
            return;
        }
        float f2 = 4.0f;
        if (i == this.useLessDataForCallsRow) {
            SharedPreferences g1 = cq7.g1();
            int i12 = g1.getInt("VoipDataSaving", t6d.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {uo6.M0(2131743244, null), uo6.M0(2131743242, null), uo6.M0(2131743243, null), uo6.M0(2131743245, null)};
                String M02 = uo6.M0(2131742674, null);
                gc3 gc3Var = new gc3(this, g1, i);
                Pattern pattern = el.a;
                LinearLayout m = pl4.m(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    dj9 dj9Var = new dj9(parentActivity, null);
                    float f3 = f2;
                    dj9Var.setPadding(cn.M(f2), 0, cn.M(f3), 0);
                    dj9Var.setTag(Integer.valueOf(i3));
                    el.a(dj9Var, d7c.a7, d7c.y5, null);
                    dj9Var.b(strArr[i3], i5 == i3);
                    m.addView(dj9Var);
                    dj9Var.setOnClickListener(new s(alertDialog$Builder2, gc3Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = M02;
                alertDialog$Builder2.n(m);
                alertDialog$Builder2.j(uo6.M0(2131752532, null), null);
                setVisibleDialog(efVar2);
                efVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {uo6.M0(2131743244, null), uo6.M0(2131743242, null), uo6.M0(2131743243, null), uo6.M0(2131743245, null)};
            String M022 = uo6.M0(2131742674, null);
            gc3 gc3Var2 = new gc3(this, g1, i);
            Pattern pattern2 = el.a;
            LinearLayout m2 = pl4.m(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            ef efVar22 = alertDialog$Builder22.a;
            efVar22.V = M022;
            alertDialog$Builder22.n(m2);
            alertDialog$Builder22.j(uo6.M0(2131752532, null), null);
            setVisibleDialog(efVar22);
            efVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new de3());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.H) {
                xwa.v0 = !xwa.v0;
                SharedPreferences.Editor edit2 = cq7.g1().edit();
                edit2.putBoolean("streamMedia", xwa.v0);
                edit2.apply();
                ((a4c) view).setChecked(xwa.v0);
                return;
            }
            if (i == this.J) {
                xwa.w0 = !xwa.w0;
                SharedPreferences.Editor edit3 = cq7.g1().edit();
                edit3.putBoolean("streamAllVideo", xwa.w0);
                edit3.apply();
                ((a4c) view).setChecked(xwa.w0);
                return;
            }
            if (i == this.K) {
                xwa.x0 = !xwa.x0;
                SharedPreferences.Editor edit4 = cq7.g1().edit();
                edit4.putBoolean("streamMkv", xwa.x0);
                edit4.apply();
                ((a4c) view).setChecked(xwa.x0);
                return;
            }
            if (i == this.I) {
                xwa.y0 = !xwa.y0;
                SharedPreferences.Editor edit5 = cq7.g1().edit();
                edit5.putBoolean("saveStreamMedia", xwa.y0);
                edit5.apply();
                ((a4c) view).setChecked(xwa.y0);
                return;
            }
            if (i == this.N) {
                boolean z4 = xwa.a;
                ml6.i = !ml6.e(2048) ? ml6.d(true) | 2048 : ml6.d(true) & (-2049);
                ml6.k();
                if (view instanceof a4c) {
                    ((a4c) view).setChecked(ml6.e(2048));
                    return;
                }
                return;
            }
            if (i == this.O) {
                boolean z5 = xwa.a;
                ml6.i = !ml6.e(1024) ? ml6.d(true) | 1024 : ml6.d(true) & (-1025);
                ml6.k();
                if (view instanceof a4c) {
                    ((a4c) view).setChecked(ml6.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = uo6.M0(2131754070, null);
                ef efVar3 = alertDialog$Builder3.a;
                efVar3.V = M03;
                efVar3.X = uo6.M0(2131754071, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(uo6.M0(2131751521, null), new we(this) { // from class: fc3
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // we
                    public final void y(ef efVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.y0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new TLMethod_messages_clearAllDrafts(), new ug(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(uo6.M0(2131752532, null), null);
                showDialog(efVar3);
                TextView textView2 = (TextView) efVar3.d(-1);
                if (textView2 != null) {
                    f8c.X(textView2, d7c.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = uo6.M0(2131744273, null);
        ef efVar4 = alertDialog$Builder4.a;
        efVar4.V = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(xwa.c0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(xwa.c0)) {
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
                    cc6 cc6Var = new cc6(context);
                    int i16 = i6;
                    cc6Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                    cc6Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = cn.j0(file.getFreeSpace(), false, false);
                            a0 = uo6.a0(r112, r112, 2131744271, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = cn.j0(file.getFreeSpace(), false, false);
                            a0 = uo6.a0(r112, r112, 2131744272, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = cn.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = uo6.a0(null, null, 2131744270, objArr3);
                    }
                    cc6Var.b.setText(uo6.M0(contains ? 2131748830 : 2131745402, r11));
                    cc6Var.c.setText(a0);
                    RadioButton radioButton = cc6Var.a;
                    radioButton.a(false, false);
                    cc6Var.e = r11;
                    cc6Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    cc6Var.setBackground(d7c.d0(d7c.v0(r11, d7c.C5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(cc6Var);
                    cc6Var.setOnClickListener(new hc3(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752532;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(uo6.M0(i11, r113), r113);
                showDialog(efVar4);
            }
        }
        z2 = true;
        z = z2;
        size = this.c.size();
        i2 = 0;
        while (i2 < size) {
        }
        ?? r1132 = obj;
        alertDialog$Builder4.g(uo6.M0(i11, r1132), r1132);
        showDialog(efVar4);
    }
}
