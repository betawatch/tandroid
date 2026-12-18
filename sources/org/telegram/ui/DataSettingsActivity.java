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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
    public w92 a;
    public boolean a0;
    public ev b;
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
            co9 W = this.b.W(this.b.getChildAt(i2));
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
        ArrayList f1 = cm.f1();
        this.c = f1;
        if (f1.size() > 1) {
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
        bw3 downloadController = getDownloadController();
        aw3 aw3Var = downloadController.N;
        aw3 aw3Var2 = downloadController.P;
        aw3 aw3Var3 = downloadController.O;
        boolean z2 = aw3Var.a(downloadController.o()) && downloadController.N.b() == downloadController.S.g && aw3Var3.a(downloadController.n()) && aw3Var3.b() == downloadController.Q.g && aw3Var2.a(downloadController.p()) && aw3Var2.b() == downloadController.R.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.X;
            this.X = i + 1;
        }
        this.resetDownloadRow = i;
        w92 w92Var = this.a;
        if (w92Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    w92Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    w92Var.g(this.f);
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
        boolean z3 = g31.a;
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
        w92 w92Var2 = this.a;
        if (w92Var2 == null || !z) {
            return;
        }
        w92Var2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(on6.M0(2131751636, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 10));
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new w92(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ev evVar = new ev((byte) 14, context, (Object) this);
        this.b = evVar;
        evVar.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new ug6(1, false));
        frameLayout.addView(this.b, zdf.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new oa2((Object) this, (Object) context, (byte) 18));
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        this.b.setItemAnimator(pg3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 16, new Class[]{z4c.class, f3c.class, qq5.class, g38.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        int i = j6c.G6;
        arrayList.add(new o7c(this.b, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.H6;
        arrayList.add(new o7c(this.b, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        bw3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        bw3.q(this.currentAccount).s(true);
        B0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        c91.l0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        cb3 cb3Var = new cb3(this, (byte) 1);
        cm.g3(cb3Var, 100L);
        c91.k0(new pnc((Object) this, (Object) cb3Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                co9 W = this.b.W(childAt);
                if (W != null) {
                    w92 w92Var = this.a;
                    this.b.getClass();
                    w92Var.t(W, RecyclerView.U(childAt));
                }
            }
        }
        B0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0() {
        aw3 aw3Var;
        aw3 aw3Var2;
        String str;
        SharedPreferences.Editor edit = ep7.s1(this.currentAccount).d4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                aw3Var = bw3.q(i2).Q;
                aw3Var2 = bw3.q(this.currentAccount).O;
                str = "mobilePreset";
            } else if (i == 1) {
                aw3Var = bw3.q(i2).R;
                aw3Var2 = bw3.q(this.currentAccount).P;
                str = "wifiPreset";
            } else {
                aw3Var = bw3.q(i2).S;
                aw3Var2 = bw3.q(this.currentAccount).N;
                str = "roamingPreset";
            }
            aw3Var.c(aw3Var2);
            aw3Var.g = aw3Var2.b();
            bw3.q(this.currentAccount).T = 3;
            edit.putInt("currentMobilePreset", 3);
            bw3.q(this.currentAccount).U = 3;
            edit.putInt("currentWifiPreset", 3);
            bw3.q(this.currentAccount).V = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, aw3Var.toString());
        }
        edit.commit();
        bw3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            bw3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        B0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String, wd] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], java.lang.String, ln6] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(Context context, View view, int i, float f) {
        aw3 aw3Var;
        aw3 aw3Var2;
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
            if ((!on6.a0 || f > cm.M(76.0f)) && (on6.a0 || f < view.getMeasuredWidth() - cm.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(le9.j(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                kkf.a(i7).b();
                cm.Y3(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!on6.a0 || f > cm.M(76.0f)) && (on6.a0 || f < view.getMeasuredWidth() - cm.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            g38 g38Var = (g38) view;
            boolean z3 = g38Var.e.h;
            if (i == this.e) {
                aw3Var = bw3.q(this.currentAccount).Q;
                aw3Var2 = bw3.q(this.currentAccount).O;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    aw3Var = bw3.q(i10).R;
                    aw3Var2 = bw3.q(this.currentAccount).P;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    aw3Var = bw3.q(i10).S;
                    aw3Var2 = bw3.q(this.currentAccount).N;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !aw3Var.g) {
                aw3Var.g = !aw3Var.g;
            } else {
                aw3Var.c(aw3Var2);
            }
            SharedPreferences.Editor edit = ep7.s1(this.currentAccount).d4.edit();
            edit.putString(str, aw3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            g38Var.setChecked(!z3);
            co9 J = this.b.J(view);
            if (J != null) {
                this.a.t(J, i);
            }
            bw3.q(this.currentAccount).g();
            bw3.q(this.currentAccount).w(i8);
            B0(false);
            return;
        }
        int i11 = 2131752564;
        Object obj = null;
        if (i == this.resetDownloadRow) {
            if (getParentActivity() == null || !view.isEnabled()) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = on6.M0(2131745712, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131745713, null);
            alertDialog$Builder.j(on6.M0(2131745721, null), new wd(this) { // from class: db3
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // wd
                public final void p(ee eeVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.x0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new uf(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            showDialog(eeVar);
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, null);
                return;
            }
            return;
        }
        if (i == this.s) {
            presentFragment(new c91());
            return;
        }
        float f2 = 4.0f;
        if (i == this.useLessDataForCallsRow) {
            SharedPreferences e1 = ep7.e1();
            int i12 = e1.getInt("VoipDataSaving", u5d.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {on6.M0(2131743317, null), on6.M0(2131743315, null), on6.M0(2131743316, null), on6.M0(2131743318, null)};
                String M02 = on6.M0(2131742747, null);
                eb3 eb3Var = new eb3(this, e1, i);
                Pattern pattern = ek.a;
                LinearLayout m = nk4.m(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    ji9 ji9Var = new ji9(parentActivity, null);
                    float f3 = f2;
                    ji9Var.setPadding(cm.M(f2), 0, cm.M(f3), 0);
                    ji9Var.setTag(Integer.valueOf(i3));
                    ek.a(ji9Var, j6c.a7, j6c.y5, null);
                    ji9Var.b(strArr[i3], i5 == i3);
                    m.addView(ji9Var);
                    ji9Var.setOnClickListener(new s(alertDialog$Builder2, eb3Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                ee eeVar2 = alertDialog$Builder2.a;
                eeVar2.V = M02;
                alertDialog$Builder2.n(m);
                alertDialog$Builder2.j(on6.M0(2131752564, null), null);
                setVisibleDialog(eeVar2);
                eeVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {on6.M0(2131743317, null), on6.M0(2131743315, null), on6.M0(2131743316, null), on6.M0(2131743318, null)};
            String M022 = on6.M0(2131742747, null);
            eb3 eb3Var2 = new eb3(this, e1, i);
            Pattern pattern2 = ek.a;
            LinearLayout m2 = nk4.m(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            ee eeVar22 = alertDialog$Builder22.a;
            eeVar22.V = M022;
            alertDialog$Builder22.n(m2);
            alertDialog$Builder22.j(on6.M0(2131752564, null), null);
            setVisibleDialog(eeVar22);
            eeVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new bd3());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.H) {
                hwa.w0 = !hwa.w0;
                SharedPreferences.Editor edit2 = ep7.e1().edit();
                edit2.putBoolean("streamMedia", hwa.w0);
                edit2.apply();
                ((f3c) view).setChecked(hwa.w0);
                return;
            }
            if (i == this.J) {
                hwa.x0 = !hwa.x0;
                SharedPreferences.Editor edit3 = ep7.e1().edit();
                edit3.putBoolean("streamAllVideo", hwa.x0);
                edit3.apply();
                ((f3c) view).setChecked(hwa.x0);
                return;
            }
            if (i == this.K) {
                hwa.y0 = !hwa.y0;
                SharedPreferences.Editor edit4 = ep7.e1().edit();
                edit4.putBoolean("streamMkv", hwa.y0);
                edit4.apply();
                ((f3c) view).setChecked(hwa.y0);
                return;
            }
            if (i == this.I) {
                hwa.z0 = !hwa.z0;
                SharedPreferences.Editor edit5 = ep7.e1().edit();
                edit5.putBoolean("saveStreamMedia", hwa.z0);
                edit5.apply();
                ((f3c) view).setChecked(hwa.z0);
                return;
            }
            if (i == this.N) {
                boolean z4 = hwa.a;
                fk6.i = !fk6.e(2048) ? fk6.d(true) | 2048 : fk6.d(true) & (-2049);
                fk6.k();
                if (view instanceof f3c) {
                    ((f3c) view).setChecked(fk6.e(2048));
                    return;
                }
                return;
            }
            if (i == this.O) {
                boolean z5 = hwa.a;
                fk6.i = !fk6.e(1024) ? fk6.d(true) | 1024 : fk6.d(true) & (-1025);
                fk6.k();
                if (view instanceof f3c) {
                    ((f3c) view).setChecked(fk6.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = on6.M0(2131754102, null);
                ee eeVar3 = alertDialog$Builder3.a;
                eeVar3.V = M03;
                eeVar3.X = on6.M0(2131754103, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(on6.M0(2131751557, null), new wd(this) { // from class: db3
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // wd
                    public final void p(ee eeVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.x0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new uf(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(on6.M0(2131752564, null), null);
                showDialog(eeVar3);
                TextView textView2 = (TextView) eeVar3.d(-1);
                if (textView2 != null) {
                    m7c.X(textView2, j6c.k7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = on6.M0(2131744344, null);
        ee eeVar4 = alertDialog$Builder4.a;
        eeVar4.V = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(hwa.d0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(hwa.d0)) {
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
                    xa6 xa6Var = new xa6(context);
                    int i16 = i6;
                    xa6Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                    xa6Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = cm.j0(file.getFreeSpace(), false, false);
                            a0 = on6.a0(r112, r112, 2131744342, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = cm.j0(file.getFreeSpace(), false, false);
                            a0 = on6.a0(r112, r112, 2131744343, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = cm.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = on6.a0(null, null, 2131744341, objArr3);
                    }
                    xa6Var.b.setText(on6.M0(contains ? 2131748873 : 2131745444, r11));
                    xa6Var.c.setText(a0);
                    RadioButton radioButton = xa6Var.a;
                    radioButton.a(false, false);
                    xa6Var.e = r11;
                    xa6Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    xa6Var.setBackground(j6c.c0(j6c.v0(r11, j6c.C5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(xa6Var);
                    xa6Var.setOnClickListener(new fb3(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752564;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(on6.M0(i11, r113), r113);
                showDialog(eeVar4);
            }
        }
        z2 = true;
        z = z2;
        size = this.c.size();
        i2 = 0;
        while (i2 < size) {
        }
        ?? r1132 = obj;
        alertDialog$Builder4.g(on6.M0(i11, r1132), r1132);
        showDialog(eeVar4);
    }
}
