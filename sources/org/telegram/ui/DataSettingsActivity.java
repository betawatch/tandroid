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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
    public bv b;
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
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(jh6.M0(2131751636, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 10));
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new t82(this, context, (byte) 2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bv bvVar = new bv((byte) 14, context, (Object) this);
        this.b = bvVar;
        bvVar.y1();
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutManager(new pa6(1, false));
        frameLayout.addView(this.b, b1f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setSectionsDrawBackground(true);
        this.b.setOnItemClickListener(new l92((Object) this, (Object) context, (byte) 18));
        he3 he3Var = new he3();
        he3Var.n(350L);
        he3Var.o(r63.h);
        he3Var.C = false;
        he3Var.m = false;
        this.b.setItemAnimator(he3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.b, 16, new Class[]{avb.class, ftb.class, yk5.class, cw7.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        int i = jwb.M6;
        arrayList.add(new jxb(this.b, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i));
        int i2 = jwb.N6;
        arrayList.add(new jxb(this.b, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        us3.q(this.currentAccount).g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        us3.q(this.currentAccount).s(true);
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
        i93 i93Var = new i93(this, (byte) 1);
        am.g3(i93Var, 100L);
        i81.e0(new vcc((Object) this, (Object) i93Var, System.currentTimeMillis(), (byte) 1));
        if (this.b != null && this.a != null) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                zf9 U = this.b.U(childAt);
                if (U != null) {
                    t82 t82Var = this.a;
                    this.b.getClass();
                    t82Var.t(U, RecyclerView.S(childAt));
                }
            }
        }
        u0(false);
    }

    public final void r0() {
        ts3 ts3Var;
        ts3 ts3Var2;
        String str;
        SharedPreferences.Editor edit = li7.s1(this.currentAccount).a4.edit();
        for (int i = 0; i < 3; i++) {
            int i2 = this.currentAccount;
            if (i == 0) {
                ts3Var = us3.q(i2).N;
                ts3Var2 = us3.q(this.currentAccount).L;
                str = "mobilePreset";
            } else if (i == 1) {
                ts3Var = us3.q(i2).O;
                ts3Var2 = us3.q(this.currentAccount).M;
                str = "wifiPreset";
            } else {
                ts3Var = us3.q(i2).P;
                ts3Var2 = us3.q(this.currentAccount).K;
                str = "roamingPreset";
            }
            ts3Var.c(ts3Var2);
            ts3Var.g = ts3Var2.b();
            us3.q(this.currentAccount).Q = 3;
            edit.putInt("currentMobilePreset", 3);
            us3.q(this.currentAccount).R = 3;
            edit.putInt("currentWifiPreset", 3);
            us3.q(this.currentAccount).S = 3;
            edit.putInt("currentRoamingPreset", 3);
            edit.putString(str, ts3Var.toString());
        }
        edit.commit();
        us3.q(this.currentAccount).g();
        for (int i3 = 0; i3 < 3; i3++) {
            us3.q(this.currentAccount).w(i3);
        }
        this.a.m(this.e, 4);
        u0(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String, ud] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean[], gh6, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Object, org.telegram.ui.ActionBar.e, org.telegram.ui.DataSettingsActivity] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(Context context, View view, int i, float f) {
        ts3 ts3Var;
        ts3 ts3Var2;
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
            if ((!jh6.a0 || f > am.M(76.0f)) && (jh6.a0 || f < view.getMeasuredWidth() - am.M(76.0f))) {
                presentFragment(new SaveToGallerySettingsActivity(xz6.j(i7, TeXSymbolParser.TYPE_ATTR)));
                return;
            } else {
                k7f.a(i7).b();
                am.Y3(this.b);
                return;
            }
        }
        final byte b = 0;
        if (i == this.e || i == this.f || i == this.h) {
            int i8 = 2;
            if ((!jh6.a0 || f > am.M(76.0f)) && (jh6.a0 || f < view.getMeasuredWidth() - am.M(76.0f))) {
                presentFragment(new DataAutoDownloadActivity(i == this.e ? 0 : i == this.h ? 1 : 2));
                return;
            }
            this.a.getClass();
            cw7 cw7Var = (cw7) view;
            boolean z3 = cw7Var.e.h;
            if (i == this.e) {
                ts3Var = us3.q(this.currentAccount).N;
                ts3Var2 = us3.q(this.currentAccount).L;
                str = "mobilePreset";
                str2 = "currentMobilePreset";
                i8 = 0;
            } else {
                int i9 = this.h;
                int i10 = this.currentAccount;
                if (i == i9) {
                    ts3Var = us3.q(i10).O;
                    ts3Var2 = us3.q(this.currentAccount).M;
                    str = "wifiPreset";
                    str2 = "currentWifiPreset";
                    i8 = 1;
                } else {
                    ts3Var = us3.q(i10).P;
                    ts3Var2 = us3.q(this.currentAccount).K;
                    str = "roamingPreset";
                    str2 = "currentRoamingPreset";
                }
            }
            if (z3 || !ts3Var.g) {
                ts3Var.g = !ts3Var.g;
            } else {
                ts3Var.c(ts3Var2);
            }
            SharedPreferences.Editor edit = li7.s1(this.currentAccount).a4.edit();
            edit.putString(str, ts3Var.toString());
            edit.putInt(str2, 3);
            edit.commit();
            cw7Var.setChecked(!z3);
            zf9 H = this.b.H(view);
            if (H != null) {
                this.a.t(H, i);
            }
            us3.q(this.currentAccount).g();
            us3.q(this.currentAccount).w(i8);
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
            String M0 = jh6.M0(2131745764, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131745765, null);
            alertDialog$Builder.j(jh6.M0(2131745773, null), new ud(this) { // from class: j93
                public final /* synthetic */ DataSettingsActivity b;

                {
                    this.b = this;
                }

                @Override // ud
                public final void p(ce ceVar2, int i12) {
                    byte b2 = b;
                    DataSettingsActivity dataSettingsActivity = this.b;
                    switch (b2) {
                        case 0:
                            dataSettingsActivity.r0();
                            break;
                        default:
                            dataSettingsActivity.getClass();
                            dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new sf(dataSettingsActivity, (byte) 17));
                            break;
                    }
                }
            });
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            showDialog(ceVar);
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, null);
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
            SharedPreferences e1 = li7.e1();
            int i12 = e1.getInt("VoipDataSaving", gtc.c());
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        i5 = 3;
                    } else if (i12 == 3) {
                        i5 = 1;
                    }
                }
                Activity parentActivity = getParentActivity();
                String[] strArr = {jh6.M0(2131743369, null), jh6.M0(2131743367, null), jh6.M0(2131743368, null), jh6.M0(2131743370, null)};
                String M02 = jh6.M0(2131742800, null);
                k93 k93Var = new k93(this, e1, i);
                Pattern pattern = ck.a;
                LinearLayout l = ku2.l(parentActivity, 1);
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity);
                i3 = 0;
                for (int i13 = 4; i3 < i13; i13 = 4) {
                    ha9 ha9Var = new ha9(parentActivity, null);
                    float f3 = f2;
                    ha9Var.setPadding(am.M(f2), 0, am.M(f3), 0);
                    ha9Var.setTag(Integer.valueOf(i3));
                    ck.a(ha9Var, jwb.g7, jwb.E5, null);
                    ha9Var.b(strArr[i3], i5 == i3);
                    l.addView(ha9Var);
                    ha9Var.setOnClickListener(new t(alertDialog$Builder2, k93Var, (byte) 14));
                    i3++;
                    f2 = f3;
                }
                ce ceVar2 = alertDialog$Builder2.a;
                ceVar2.S = M02;
                alertDialog$Builder2.n(l);
                alertDialog$Builder2.j(jh6.M0(2131752564, null), null);
                setVisibleDialog(ceVar2);
                ceVar2.show();
                return;
            }
            i5 = 0;
            Activity parentActivity2 = getParentActivity();
            String[] strArr2 = {jh6.M0(2131743369, null), jh6.M0(2131743367, null), jh6.M0(2131743368, null), jh6.M0(2131743370, null)};
            String M022 = jh6.M0(2131742800, null);
            k93 k93Var2 = new k93(this, e1, i);
            Pattern pattern2 = ck.a;
            LinearLayout l2 = ku2.l(parentActivity2, 1);
            AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(parentActivity2);
            i3 = 0;
            while (i3 < i13) {
            }
            ce ceVar22 = alertDialog$Builder22.a;
            ceVar22.S = M022;
            alertDialog$Builder22.n(l2);
            alertDialog$Builder22.j(jh6.M0(2131752564, null), null);
            setVisibleDialog(ceVar22);
            ceVar22.show();
            return;
        }
        if (i == this.w) {
            presentFragment(new hb3());
            return;
        }
        if (i != this.n) {
            if (i == this.proxyRow) {
                presentFragment(new ProxyListActivity());
                return;
            }
            if (i == this.E) {
                uma.w0 = !uma.w0;
                SharedPreferences.Editor edit2 = li7.e1().edit();
                edit2.putBoolean("streamMedia", uma.w0);
                edit2.apply();
                ((ftb) view).setChecked(uma.w0);
                return;
            }
            if (i == this.G) {
                uma.x0 = !uma.x0;
                SharedPreferences.Editor edit3 = li7.e1().edit();
                edit3.putBoolean("streamAllVideo", uma.x0);
                edit3.apply();
                ((ftb) view).setChecked(uma.x0);
                return;
            }
            if (i == this.H) {
                uma.y0 = !uma.y0;
                SharedPreferences.Editor edit4 = li7.e1().edit();
                edit4.putBoolean("streamMkv", uma.y0);
                edit4.apply();
                ((ftb) view).setChecked(uma.y0);
                return;
            }
            if (i == this.F) {
                uma.z0 = !uma.z0;
                SharedPreferences.Editor edit5 = li7.e1().edit();
                edit5.putBoolean("saveStreamMedia", uma.z0);
                edit5.apply();
                ((ftb) view).setChecked(uma.z0);
                return;
            }
            if (i == this.K) {
                boolean z4 = uma.a;
                ae6.i = !ae6.e(2048) ? ae6.d(true) | 2048 : ae6.d(true) & (-2049);
                ae6.k();
                if (view instanceof ftb) {
                    ((ftb) view).setChecked(ae6.e(2048));
                    return;
                }
                return;
            }
            if (i == this.L) {
                boolean z5 = uma.a;
                ae6.i = !ae6.e(1024) ? ae6.d(true) | 1024 : ae6.d(true) & (-1025);
                ae6.k();
                if (view instanceof ftb) {
                    ((ftb) view).setChecked(ae6.e(1024));
                    return;
                }
                return;
            }
            if (i == this.clearDraftsRow) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                String M03 = jh6.M0(2131754102, null);
                ce ceVar3 = alertDialog$Builder3.a;
                ceVar3.S = M03;
                ceVar3.U = jh6.M0(2131754103, null);
                final byte b2 = 1;
                alertDialog$Builder3.j(jh6.M0(2131751557, null), new ud(this) { // from class: j93
                    public final /* synthetic */ DataSettingsActivity b;

                    {
                        this.b = this;
                    }

                    @Override // ud
                    public final void p(ce ceVar23, int i122) {
                        byte b22 = b2;
                        DataSettingsActivity dataSettingsActivity = this.b;
                        switch (b22) {
                            case 0:
                                dataSettingsActivity.r0();
                                break;
                            default:
                                dataSettingsActivity.getClass();
                                dataSettingsActivity.getConnectionsManager().sendRequest(new TLRPC.TL_messages_clearAllDrafts(), new sf(dataSettingsActivity, (byte) 17));
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(jh6.M0(2131752564, null), null);
                showDialog(ceVar3);
                TextView textView2 = (TextView) ceVar3.d(-1);
                if (textView2 != null) {
                    hxb.X(textView2, jwb.q7, null);
                    return;
                }
                return;
            }
            return;
        }
        ?? alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
        String M04 = jh6.M0(2131744396, null);
        ce ceVar4 = alertDialog$Builder4.a;
        ceVar4.S = M04;
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        linearLayout2.setOrientation(1);
        alertDialog$Builder4.n(linearLayout2);
        String absolutePath = ((File) this.c.get(0)).getAbsolutePath();
        if (!TextUtils.isEmpty(uma.d0)) {
            int size2 = this.c.size();
            for (int i14 = 0; i14 < size2; i14++) {
                String absolutePath2 = ((File) this.c.get(i14)).getAbsolutePath();
                if (absolutePath2.startsWith(uma.d0)) {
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
                    r46 r46Var = new r46(context);
                    int i16 = i6;
                    r46Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
                    r46Var.setTag(Integer.valueOf(i15));
                    boolean contains = absolutePath3.contains("/storage/emulated/");
                    if (!z || contains) {
                        ?? r112 = obj;
                        linearLayout = linearLayout2;
                        if (contains) {
                            Object[] objArr = new Object[i16];
                            objArr[0] = am.j0(file.getFreeSpace(), false, false);
                            a0 = jh6.a0(r112, r112, 2131744394, objArr);
                            r11 = r112;
                        } else {
                            Object[] objArr2 = new Object[i16];
                            objArr2[0] = am.j0(file.getFreeSpace(), false, false);
                            a0 = jh6.a0(r112, r112, 2131744395, objArr2);
                            r11 = r112;
                        }
                    } else {
                        linearLayout = linearLayout2;
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = am.j0(file.getFreeSpace(), false, false);
                        objArr3[i16] = absolutePath3;
                        r11 = 0;
                        a0 = jh6.a0(null, null, 2131744393, objArr3);
                    }
                    r46Var.b.setText(jh6.M0(contains ? 2131748918 : 2131745496, r11));
                    r46Var.c.setText(a0);
                    RadioButton radioButton = r46Var.a;
                    radioButton.a(false, false);
                    r46Var.e = r11;
                    r46Var.d = false;
                    radioButton.a(absolutePath3.startsWith(str3), false);
                    r46Var.setBackground(jwb.f0(jwb.x0(r11, jwb.I5, false), 2, -1));
                    ?? r7 = linearLayout;
                    r7.addView(r46Var);
                    r46Var.setOnClickListener(new l93(this, absolutePath3, contains, alertDialog$Builder4, (byte) 0));
                    i2 = i15 + 1;
                    linearLayout2 = r7;
                    i5 = 2;
                    size = size;
                    obj = r11;
                    i6 = 1;
                    i11 = 2131752564;
                }
                ?? r113 = obj;
                alertDialog$Builder4.g(jh6.M0(i11, r113), r113);
                showDialog(ceVar4);
            }
        }
        z2 = true;
        z = z2;
        size = this.c.size();
        i2 = 0;
        while (i2 < size) {
        }
        ?? r1132 = obj;
        alertDialog$Builder4.g(jh6.M0(i11, r1132), r1132);
        showDialog(ceVar4);
    }

    public final void t0(int i) {
        if (this.b == null || this.a == null) {
            return;
        }
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            zf9 U = this.b.U(this.b.getChildAt(i2));
            if (U != null && U.b() == i) {
                this.a.t(U, i);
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
        ArrayList f1 = am.f1();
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
        us3 downloadController = getDownloadController();
        ts3 ts3Var = downloadController.K;
        ts3 ts3Var2 = downloadController.M;
        ts3 ts3Var3 = downloadController.L;
        boolean z2 = ts3Var.a(downloadController.o()) && downloadController.K.b() == downloadController.P.g && ts3Var3.a(downloadController.n()) && ts3Var3.b() == downloadController.N.g && ts3Var2.a(downloadController.p()) && ts3Var2.b() == downloadController.O.g;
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
