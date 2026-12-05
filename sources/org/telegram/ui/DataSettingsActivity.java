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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
    public q30 a;
    public su b;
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
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.I6));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ag6.M0(2131751634, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 9));
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new q30(this, context, (byte) 3);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        su suVar = new su((byte) 14, context, (Object) this);
        this.b = suVar;
        suVar.x1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new g96(1, false));
        frameLayout.addView(this.b, j0f.e(-1, -1, 51));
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
    public final td9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.b, 16, new Class[]{bub.class, hsb.class, pj5.class, cv7.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        int i = lvb.M6;
        arrayList.add(new lwb(this.b, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i));
        int i2 = lvb.N6;
        arrayList.add(new lwb(this.b, 0, new Class[]{cv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.b, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        os3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        os3.q(this.currentAccount).s(true);
        t0(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        y71.i0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        a93 a93Var = new a93(this, (byte) 1);
        pl.f3(a93Var, 100L);
        y71.d0(new bcc((Object) this, (Object) a93Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                ue9 U = this.b.U(childAt);
                if (U != null) {
                    q30 q30Var = this.a;
                    this.b.getClass();
                    q30Var.t(U, RecyclerView.S(childAt));
                }
            }
        }
        t0(false);
    }

    public final void q0() {
        ns3 ns3Var;
        ns3 ns3Var2;
        String str;
        SharedPreferences.Editor edit = kh7.s1(this.currentAccount).a4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                ns3Var = os3.q(i2).N;
                ns3Var2 = os3.q(this.currentAccount).L;
                str = "mobilePreset";
            } else if (i == 1) {
                ns3Var = os3.q(i2).O;
                ns3Var2 = os3.q(this.currentAccount).M;
                str = "wifiPreset";
            } else {
                ns3Var = os3.q(i2).P;
                ns3Var2 = os3.q(this.currentAccount).K;
                str = "roamingPreset";
            }
            ns3Var.c(ns3Var2);
            ns3Var.g = ns3Var2.b();
            os3.q(this.currentAccount).Q = 3;
            edit.putInt("currentMobilePreset", 3);
            os3.q(this.currentAccount).R = 3;
            edit.putInt("currentWifiPreset", 3);
            os3.q(this.currentAccount).S = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, ns3Var.toString());
        }
        edit.commit();
        os3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            os3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        t0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String, nd] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], java.lang.String, xf6] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(Context context, View view, int i, float f) {
        ns3 ns3Var;
        ns3 ns3Var2;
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
            if ((!ag6.a0 || f > pl.M(76.0f)) && (ag6.a0 || f < view.getMeasuredWidth() - pl.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(wx6.j(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                u6f.a(i7).b();
                pl.X3(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!ag6.a0 || f > pl.M(76.0f)) && (ag6.a0 || f < view.getMeasuredWidth() - pl.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            cv7 cv7Var = (cv7) view;
            boolean z3 = cv7Var.e.h;
            if (i == this.e) {
                ns3Var = os3.q(this.currentAccount).N;
                ns3Var2 = os3.q(this.currentAccount).L;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    ns3Var = os3.q(i10).O;
                    ns3Var2 = os3.q(this.currentAccount).M;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    ns3Var = os3.q(i10).P;
                    ns3Var2 = os3.q(this.currentAccount).K;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !ns3Var.g) {
                ns3Var.g = !ns3Var.g;
            } else {
                ns3Var.c(ns3Var2);
            }
            SharedPreferences.Editor edit = kh7.s1(this.currentAccount).a4.edit();
            edit.putString(str, ns3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            cv7Var.setChecked(!z3);
            ue9 H = this.b.H(view);
            if (H != null) {
                this.a.t(H, i);
            }
            os3.q(this.currentAccount).g();
            os3.q(this.currentAccount).w(i8);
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
            String M0 = ag6.M0(2131745780, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131745781, null);
            alertDialog$Builder.j(ag6.M0(2131745789, null), new nd(this) { // from class: b93
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // nd
                public final void n(qd qdVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.q0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new gf(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.q7, null);
                return;
            }
            return;
        }
        if (i == this.s) {
            presentFragment(new y71());
            return;
        }
        float f2 = 4.0f;
        if (i == this.useLessDataForCallsRow) {
            SharedPreferences e1 = kh7.e1();
            int i12 = e1.getInt("VoipDataSaving", psc.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {ag6.M0(2131743391, null), ag6.M0(2131743389, null), ag6.M0(2131743390, null), ag6.M0(2131743392, null)};
                String M02 = ag6.M0(2131742822, null);
                c93 c93Var = new c93(this, e1, i);
                Pattern pattern = rj.a;
                LinearLayout l = tg4.l(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    c99 c99Var = new c99(parentActivity, null);
                    float f3 = f2;
                    c99Var.setPadding(pl.M(f2), 0, pl.M(f3), 0);
                    c99Var.setTag(Integer.valueOf(i3));
                    rj.a(c99Var, lvb.g7, lvb.E5, null);
                    c99Var.b(strArr[i3], i5 == i3);
                    l.addView(c99Var);
                    c99Var.setOnClickListener(new t(alertDialog$Builder2, c93Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.S = M02;
                alertDialog$Builder2.n(l);
                alertDialog$Builder2.j(ag6.M0(2131752562, null), null);
                setVisibleDialog(qdVar2);
                qdVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {ag6.M0(2131743391, null), ag6.M0(2131743389, null), ag6.M0(2131743390, null), ag6.M0(2131743392, null)};
            String M022 = ag6.M0(2131742822, null);
            c93 c93Var2 = new c93(this, e1, i);
            Pattern pattern2 = rj.a;
            LinearLayout l2 = tg4.l(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            qd qdVar22 = alertDialog$Builder22.a;
            qdVar22.S = M022;
            alertDialog$Builder22.n(l2);
            alertDialog$Builder22.j(ag6.M0(2131752562, null), null);
            setVisibleDialog(qdVar22);
            qdVar22.show();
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
                tla.w0 = !tla.w0;
                SharedPreferences.Editor edit2 = kh7.e1().edit();
                edit2.putBoolean("streamMedia", tla.w0);
                edit2.apply();
                ((hsb) view).setChecked(tla.w0);
                return;
            }
            if (i == this.G) {
                tla.x0 = !tla.x0;
                SharedPreferences.Editor edit3 = kh7.e1().edit();
                edit3.putBoolean("streamAllVideo", tla.x0);
                edit3.apply();
                ((hsb) view).setChecked(tla.x0);
                return;
            }
            if (i == this.H) {
                tla.y0 = !tla.y0;
                SharedPreferences.Editor edit4 = kh7.e1().edit();
                edit4.putBoolean("streamMkv", tla.y0);
                edit4.apply();
                ((hsb) view).setChecked(tla.y0);
                return;
            }
            if (i == this.F) {
                tla.z0 = !tla.z0;
                SharedPreferences.Editor edit5 = kh7.e1().edit();
                edit5.putBoolean("saveStreamMedia", tla.z0);
                edit5.apply();
                ((hsb) view).setChecked(tla.z0);
                return;
            }
            if (i == this.K) {
                boolean z4 = tla.a;
                rc6.i = !rc6.e(2048) ? rc6.d(true) | 2048 : rc6.d(true) & (-2049);
                rc6.k();
                if (view instanceof hsb) {
                    ((hsb) view).setChecked(rc6.e(2048));
                    return;
                }
                return;
            }
            if (i == this.L) {
                boolean z5 = tla.a;
                rc6.i = !rc6.e(1024) ? rc6.d(true) | 1024 : rc6.d(true) & (-1025);
                rc6.k();
                if (view instanceof hsb) {
                    ((hsb) view).setChecked(rc6.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = ag6.M0(2131754102, null);
                qd qdVar3 = alertDialog$Builder3.a;
                qdVar3.S = M03;
                qdVar3.U = ag6.M0(2131754103, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(ag6.M0(2131751555, null), new nd(this) { // from class: b93
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // nd
                    public final void n(qd qdVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.q0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new gf(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(ag6.M0(2131752562, null), null);
                showDialog(qdVar3);
                TextView textView2 = (TextView) qdVar3.c(-1);
                if (textView2 != null) {
                    jwb.X(textView2, lvb.q7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = ag6.M0(2131744418, null);
        qd qdVar4 = alertDialog$Builder4.a;
        qdVar4.S = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(tla.d0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(tla.d0)) {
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
                    j36 j36Var = new j36(context);
                    int i16 = i6;
                    j36Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                    j36Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = pl.j0(file.getFreeSpace(), false, false);
                            a0 = ag6.a0(r112, r112, 2131744416, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = pl.j0(file.getFreeSpace(), false, false);
                            a0 = ag6.a0(r112, r112, 2131744417, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = pl.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = ag6.a0(null, null, 2131744415, objArr3);
                    }
                    j36Var.b.setText(ag6.M0(contains ? 2131748934 : 2131745512, r11));
                    j36Var.c.setText(a0);
                    RadioButton radioButton = j36Var.a;
                    radioButton.a(false, false);
                    j36Var.e = r11;
                    j36Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    j36Var.setBackground(lvb.f0(lvb.w0(r11, lvb.I5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(j36Var);
                    j36Var.setOnClickListener(new d93(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752562;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(ag6.M0(i11, r113), r113);
                showDialog(qdVar4);
            }
        }
        z2 = true;
        z = z2;
        size = this.c.size();
        i2 = 0;
        while (i2 < size) {
        }
        ?? r1132 = obj;
        alertDialog$Builder4.g(ag6.M0(i11, r1132), r1132);
        showDialog(qdVar4);
    }

    public final void s0(int i) {
        if (this.b == null || this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            ue9 U = this.b.U(this.b.getChildAt(i2));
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
        ArrayList e1 = pl.e1();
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
        os3 downloadController = getDownloadController();
        ns3 ns3Var = downloadController.K;
        ns3 ns3Var2 = downloadController.M;
        ns3 ns3Var3 = downloadController.L;
        boolean z2 = ns3Var.a(downloadController.o()) && downloadController.K.b() == downloadController.P.g && ns3Var3.a(downloadController.n()) && ns3Var3.b() == downloadController.N.g && ns3Var2.a(downloadController.p()) && ns3Var2.b() == downloadController.O.g;
        int i4 = this.resetDownloadRow;
        if (z2) {
            i = -1;
        } else {
            i = this.U;
            this.U = i + 1;
        }
        this.resetDownloadRow = i;
        q30 q30Var = this.a;
        if (q30Var != null && !z) {
            if (i4 < 0) {
                if (i >= 0) {
                    q30Var.g(this.f);
                    this.a.i(this.resetDownloadRow);
                }
                z = true;
            } else {
                if (i < 0) {
                    q30Var.g(this.f);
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
        boolean z3 = e21.a;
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
        q30 q30Var2 = this.a;
        if (q30Var2 == null || !z) {
            return;
        }
        q30Var2.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
