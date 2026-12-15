package org.telegram.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements kv7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public iw8 Y;
    public aka a;
    public tc9 b;
    public z54 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public wja r;
    public int s;
    private int terminateAllSessionsRow;
    private int ttlRow;
    public final boolean w;
    public int x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public SessionsActivity(int i) {
        super(null);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.V = 0;
        this.w = i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.qj));
        hashSet.add(Integer.valueOf(vxb.j7));
        hashSet.add(Integer.valueOf(vxb.oj));
        hashSet.add(Integer.valueOf(vxb.u6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new oo4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        yua yuaVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            yuaVar.setTitle(fi6.M0(2131742368, null));
        } else {
            yuaVar.setTitle(fi6.M0(2131751414, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 13));
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new aka(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        z54 z54Var = new z54(context, null);
        this.c = z54Var;
        z54Var.b();
        tc9 tc9Var = new tc9((byte) 4, context, this);
        this.b = tc9Var;
        tc9Var.y1();
        this.b.setLayoutManager(new ys((byte) 16, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        tc9 tc9Var2 = this.b;
        tc9Var2.X1 = true;
        tc9Var2.Y1 = false;
        frameLayout.addView(tc9Var2, x2f.c(-1.0f, -1));
        frameLayout.addView(this.c, x2f.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        this.b.setItemAnimator(ve3Var);
        this.b.setOnItemClickListener(new dc9(this, (byte) 8));
        if (!z) {
            wja wjaVar = new wja(this, context);
            this.r = wjaVar;
            frameLayout.addView(wjaVar, x2f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        s0();
        return this.fragmentView;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.w0) {
            q0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.b, 16, new Class[]{nwb.class, tl5.class, iia.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        arrayList.add(new zyb(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.b6));
        int i = vxb.j7;
        arrayList.add(new zyb(this.b, 262148, new Class[]{nwb.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.b, 262148, new Class[]{nwb.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.k6));
        arrayList.add(new zyb(this.b, 262144, new Class[]{iia.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (yyb) null, vxb.C6));
        arrayList.add(new zyb(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (yyb) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j0() {
        ArrayList arrayList = this.d;
        if (arrayList.size() == 0 && this.n) {
            return 0;
        }
        return arrayList.size() + (!this.w ? 1 : 0);
    }

    public final /* synthetic */ void k0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new rja(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWebAuthorizations(), new rja(this, (byte) 3));
        }
    }

    public final void l0(int i, boolean[] zArr) {
        TLRPC.TL_authorization tL_authorization;
        if (getParentActivity() != null) {
            de deVar = new de(3, null, getParentActivity());
            deVar.j0 = false;
            deVar.show();
            int i2 = this.K;
            ArrayList arrayList = this.d;
            if (this.w) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList.get(i - i2);
                TL_account.resetWebAuthorization resetwebauthorization = new TL_account.resetWebAuthorization();
                resetwebauthorization.hash = tL_webAuthorization.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetwebauthorization, new ew8(this, deVar, tL_webAuthorization, (byte) 14));
                if (zArr[0]) {
                    ij7.s1(this.currentAccount).u(tL_webAuthorization.bot_id);
                    return;
                }
                return;
            }
            if (i < i2 || i >= this.L) {
                tL_authorization = (TLRPC.TL_authorization) this.e.get(i - this.G);
            } else {
                tL_authorization = (TLRPC.TL_authorization) arrayList.get(i - i2);
            }
            TL_account.resetAuthorization resetauthorization = new TL_account.resetAuthorization();
            resetauthorization.hash = tL_authorization.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetauthorization, new ew8(this, deVar, tL_authorization, (byte) 13));
        }
    }

    public final void m0(int i) {
        CharSequence charSequence;
        TLRPC.TL_authorization tL_authorization;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        ArrayList arrayList;
        String M0;
        float f = 4.0f;
        byte b = 1;
        if (i == this.ttlRow) {
            if (getParentActivity() != null) {
                int i4 = this.s;
                int i5 = i4 <= 7 ? 0 : i4 <= 93 ? 1 : i4 <= 183 ? 2 : 3;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M02 = fi6.M0(2131745187, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                String[] strArr = {fi6.G(1, "Weeks", new Object[0]), fi6.G(3, "Months", new Object[0]), fi6.G(6, "Months", new Object[0]), fi6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i6 = 0;
                while (i6 < 4) {
                    ib9 ib9Var = new ib9(getParentActivity(), null);
                    float f2 = f;
                    ib9Var.setPadding(bm.M(f), 0, bm.M(f2), 0);
                    ib9Var.setTag(Integer.valueOf(i6));
                    ib9Var.a(vxb.v0(null, vxb.a7, false), vxb.v0(null, vxb.y5, false));
                    ib9Var.b(strArr[i6], i5 == i6);
                    linearLayout.addView(ib9Var);
                    ib9Var.setBackground(vxb.c0(vxb.v0(null, vxb.c6, false), 2, -1));
                    ib9Var.setOnClickListener(new gy8(this, alertDialog$Builder, (byte) 14));
                    i6++;
                    f = f2;
                }
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                showDialog(deVar);
                return;
            }
            return;
        }
        int i7 = this.terminateAllSessionsRow;
        boolean z3 = this.w;
        if (i == i7) {
            if (getParentActivity() != null) {
                ArrayList arrayList2 = this.f;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    de deVar2 = alertDialog$Builder2.a;
                    if (z3) {
                        deVar2.U = fi6.M0(2131754047, null);
                        deVar2.S = fi6.M0(2131743755, null);
                        M0 = fi6.M0(2131751350, null);
                    } else {
                        deVar2.U = fi6.M0(2131754057, null);
                        deVar2.S = fi6.M0(2131754056, null);
                        M0 = fi6.M0(2131743765, null);
                    }
                    alertDialog$Builder2.j(M0, new uja(this, b));
                    alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
                    showDialog(deVar2);
                    TextView textView = (TextView) deVar2.d(-1);
                    if (textView != null) {
                        xyb.X(textView, vxb.k7, null);
                        return;
                    }
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                ArrayList arrayList3 = this.f;
                int size = arrayList3.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList3.get(i8);
                    i8++;
                    TLRPC.User X1 = ij7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                    if (X1 != null) {
                        String p = klc.p(X1);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) klc.r(X1));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new dic(o40.j("https://t.me/", p), (owb) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                dk.f0(getParentActivity(), fi6.M0(2131754056, null), fi6.M0(2131754057, null), fi6.V(null, null, 2131754256, spannableStringBuilder), fi6.M0(2131743765, null), new pja(this, b), this.resourceProvider, false);
                return;
            }
            return;
        }
        if (i >= this.M && i < this.N) {
            if (getParentActivity() == null || (arrayList = this.f) == null || arrayList.isEmpty()) {
                return;
            }
            int i9 = i - this.M;
            new ni2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i9), new gi7((Object) this, i9, (byte) 21), this.resourceProvider).show();
            return;
        }
        if (((i < this.K || i >= this.L) && ((i < this.G || i >= this.H) && i != this.y)) || getParentActivity() == null) {
            return;
        }
        ArrayList arrayList4 = this.d;
        if (z3) {
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
            boolean[] zArr = new boolean[1];
            byte b2 = 16;
            de deVar3 = alertDialog$Builder3.a;
            if (z3) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList4.get(i - this.K);
                deVar3.U = fi6.a0("TerminateWebSessionText", null, 2131743757, tL_webAuthorization.domain);
                deVar3.S = fi6.M0(2131743756, null);
                CharSequence M03 = fi6.M0(2131751350, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User X12 = ij7.s1(this.currentAccount).X1(Long.valueOf(tL_webAuthorization.bot_id));
                String k = X12 != null ? klc.k(X12, true) : "";
                dj2 dj2Var = new dj2(getParentActivity(), 1);
                dj2Var.setBackgroundDrawable(vxb.K0(false));
                dj2Var.e(fi6.a0("TerminateWebSessionStop", null, 2131743758, k), "", false, false, false);
                dj2Var.setPadding(fi6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, fi6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                frameLayout.addView(dj2Var, x2f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                dj2Var.setOnClickListener(new xe(zArr, (byte) 13));
                deVar3.H = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                deVar3.U = fi6.M0(2131743760, null);
                deVar3.S = fi6.M0(2131754058, null);
                charSequence = fi6.M0(2131743765, null);
            }
            alertDialog$Builder3.j(charSequence, new wf(this, i, zArr, b2));
            alertDialog$Builder3.g(fi6.M0(2131752564, null), null);
            showDialog(deVar3);
            TextView textView2 = (TextView) deVar3.d(-1);
            if (textView2 != null) {
                xyb.X(textView2, vxb.k7, null);
                return;
            }
            return;
        }
        if (i == this.y) {
            tL_authorization = this.h;
            z = true;
        } else {
            int i10 = this.K;
            tL_authorization = (i < i10 || i >= this.L) ? (TLRPC.TL_authorization) this.e.get(i - this.G) : (TLRPC.TL_authorization) arrayList4.get(i - i10);
            z = false;
        }
        if (tL_authorization != null) {
            xja xjaVar = new xja(this);
            hia hiaVar = new hia(getParentActivity(), false);
            hiaVar.Q0 = true;
            Activity parentActivity = getParentActivity();
            hiaVar.h1 = tL_authorization;
            hiaVar.i1 = this;
            hiaVar.G();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            db9 db9Var = new db9(parentActivity);
            hiaVar.j1 = db9Var;
            db9Var.setOnClickListener(new zha(hiaVar));
            db9Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(db9Var, x2f.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            zu2.r(textView3, 2, 20.0f);
            xyb.X(textView3, vxb.A6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, x2f.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            xyb.X(textView4, vxb.s6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, x2f.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((tL_authorization.flags & 1) != 0 ? fi6.M0(2131747468, null) : fi6.x(tL_authorization.date_active, true));
            StringBuilder sb = new StringBuilder();
            if (tL_authorization.device_model.length() != 0) {
                sb.append(tL_authorization.device_model);
            }
            if (sb.length() == 0) {
                if (tL_authorization.platform.length() != 0) {
                    sb.append(tL_authorization.platform);
                }
                if (tL_authorization.system_version.length() != 0) {
                    if (tL_authorization.platform.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append(tL_authorization.system_version);
                }
            }
            textView3.setText(sb);
            String lowerCase = tL_authorization.platform.toLowerCase();
            if (lowerCase.isEmpty()) {
                lowerCase = tL_authorization.system_version.toLowerCase();
            }
            String lowerCase2 = tL_authorization.device_model.toLowerCase();
            if (lowerCase2.contains("safari")) {
                i3 = vxb.O7;
                i2 = R.raw.safari_30;
            } else if (lowerCase2.contains("edge")) {
                i3 = vxb.O7;
                i2 = R.raw.edge_30;
            } else if (lowerCase2.contains("chrome")) {
                i3 = vxb.O7;
                i2 = R.raw.chrome_30;
            } else if (lowerCase2.contains("firefox")) {
                i3 = vxb.I7;
                i2 = R.raw.firefox_30;
            } else if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                i2 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                i3 = vxb.O7;
                b = 0;
            } else {
                if (lowerCase.contains("ubuntu")) {
                    i3 = vxb.N7;
                    i2 = R.raw.ubuntu_30;
                } else if (lowerCase.contains("linux")) {
                    i3 = vxb.N7;
                    i2 = R.raw.linux_30;
                } else if (lowerCase.contains("ios")) {
                    i2 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                    i3 = vxb.N7;
                } else {
                    if (lowerCase.contains("windows")) {
                        i3 = vxb.M7;
                    } else if (lowerCase.contains("macos")) {
                        i3 = vxb.M7;
                        i2 = R.raw.mac_30;
                    } else if (lowerCase.contains("android")) {
                        i3 = vxb.L7;
                        i2 = R.raw.android_30;
                    } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                        i3 = vxb.M7;
                    } else {
                        i3 = vxb.O7;
                        i2 = R.raw.chrome_30;
                    }
                    i2 = R.raw.windows_30;
                }
                b = 1;
            }
            ShapeDrawable H = vxb.H(bm.M(42.0f), vxb.v0(null, i3, false));
            tyb M = xyb.M(i3);
            db9Var.setBackground(H);
            xyb.j(db9Var, H, M, null, null);
            if (b != 0) {
                db9Var.f(i2, 50, 50, new int[]{0, vxb.v0(null, i3, false)});
            } else {
                db9Var.setImageDrawable(hiaVar.getContext().getDrawable(i2));
            }
            j02 j02Var = new j02(parentActivity, false);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_authorization.app_name);
            sb2.append(" ");
            sb2.append(tL_authorization.app_version);
            ((TextView) j02Var.d).setText(sb2);
            Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view = j02Var.c;
            int i11 = vxb.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            xyb.x((ImageView) view, mutate, i11, null, mode);
            ((ImageView) view).setImageDrawable(mutate);
            ((TextView) j02Var.e).setText(fi6.M0(2131754207, null));
            linearLayout2.addView(j02Var);
            if (tL_authorization.country.length() != 0) {
                j02 j02Var2 = new j02(parentActivity, false);
                ((TextView) j02Var2.d).setText(tL_authorization.country);
                Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                View view2 = j02Var2.c;
                xyb.x((ImageView) view2, mutate2, i11, null, mode);
                ((ImageView) view2).setImageDrawable(mutate2);
                ((TextView) j02Var2.e).setText(fi6.M0(2131748475, null));
                j02Var2.setOnClickListener(new aia(hiaVar, tL_authorization));
                j02Var2.setOnLongClickListener(new bia(hiaVar, tL_authorization));
                int i12 = vxb.c6;
                tv9 c0 = vxb.c0(vxb.v0(null, i12, false), 2, -1);
                tyb M2 = xyb.M(i12);
                j02Var2.setBackground(c0);
                xyb.j(j02Var2, c0, null, M2, null);
                linearLayout2.addView(j02Var2);
                j02Var.b = true;
                j02Var = j02Var2;
            }
            if (tL_authorization.ip.length() != 0) {
                j02 j02Var3 = new j02(parentActivity, false);
                ((TextView) j02Var3.d).setText(tL_authorization.ip);
                Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                View view3 = j02Var3.c;
                xyb.x((ImageView) view3, mutate3, i11, null, mode);
                ((ImageView) view3).setImageDrawable(mutate3);
                ((TextView) j02Var3.e).setText(fi6.M0(2131748823, null));
                j02Var3.setOnClickListener(new cia(hiaVar, tL_authorization));
                j02Var3.setOnLongClickListener(new dia(hiaVar, tL_authorization));
                int i13 = vxb.c6;
                tv9 c02 = vxb.c0(vxb.v0(null, i13, false), 2, -1);
                tyb M3 = xyb.M(i13);
                j02Var3.setBackground(c02);
                xyb.j(j02Var3, c02, null, M3, null);
                linearLayout2.addView(j02Var3);
                z2 = true;
                j02Var.b = true;
                j02Var = j02Var3;
            } else {
                z2 = true;
            }
            int i14 = tL_authorization.api_id;
            if (i14 != 2040 && i14 != 2496) {
                j02 j02Var4 = new j02(parentActivity, z2);
                ((TextView) j02Var4.d).setText(fi6.M0(2131754708, null));
                Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                View view4 = j02Var4.c;
                xyb.x((ImageView) view4, mutate4, i11, null, mode);
                ((ImageView) view4).setImageDrawable(mutate4);
                ((Switch) j02Var4.f).c(!tL_authorization.encrypted_requests_disabled, false);
                int i15 = vxb.c6;
                tv9 c03 = vxb.c0(vxb.v0(null, i15, false), 7, -1);
                tyb M4 = xyb.M(i15);
                j02Var4.setBackground(c03);
                xyb.j(j02Var4, c03, null, M4, null);
                j02Var4.setOnClickListener(new eia(hiaVar, j02Var4, tL_authorization));
                j02Var.b = true;
                ((TextView) j02Var4.e).setText(fi6.M0(2131754707, null));
                linearLayout2.addView(j02Var4);
                j02Var = j02Var4;
            }
            if (tL_authorization.api_id != 22) {
                j02 j02Var5 = new j02(parentActivity, true);
                ((TextView) j02Var5.d).setText(fi6.M0(2131754710, null));
                Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                View view5 = j02Var5.c;
                xyb.x((ImageView) view5, mutate5, i11, null, mode);
                ((ImageView) view5).setImageDrawable(mutate5);
                ((Switch) j02Var5.f).c(!tL_authorization.call_requests_disabled, false);
                int i16 = vxb.c6;
                tv9 c04 = vxb.c0(vxb.v0(null, i16, false), 7, -1);
                tyb M5 = xyb.M(i16);
                j02Var5.setBackground(c04);
                xyb.j(j02Var5, c04, null, M5, null);
                j02Var5.setOnClickListener(new fia(hiaVar, j02Var5, tL_authorization));
                j02Var.b = true;
                ((TextView) j02Var5.e).setText(fi6.M0(2131754709, null));
                linearLayout2.addView(j02Var5);
            }
            if (!z) {
                TextView textView5 = new TextView(parentActivity);
                textView5.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                textView5.setGravity(17);
                textView5.setTextSize(1, 14.0f);
                textView5.setTypeface(bm.o());
                textView5.setText(fi6.M0(2131743761, null));
                xyb.X(textView5, vxb.Bi, null);
                int M6 = bm.M(24.0f);
                int i17 = vxb.ea;
                int v0 = vxb.v0(null, i17, false);
                int i18 = vxb.X5;
                int o = hp2.o(vxb.v0(null, i18, false), ov7.E1);
                tv9 g0 = vxb.g0(M6, M6, M6, M6, v0, o, o);
                tyb M7 = xyb.M(i17);
                tyb g = xyb.g(i18, ov7.E1);
                textView5.setBackground(g0);
                xyb.j(textView5, g0, M7, g, null);
                linearLayout2.addView(textView5, x2f.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                textView5.setOnClickListener(new gia(hiaVar, xjaVar, tL_authorization, this));
            }
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.addView(linearLayout2);
            hiaVar.N = scrollView;
            hiaVar.show();
        }
    }

    public final /* synthetic */ void n0() {
        h51.a(this.currentAccount).b();
    }

    public final /* synthetic */ void o0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
            updateconnectedbot.bot = ij7.s1(this.currentAccount).o1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            updateconnectedbot.deleted = true;
            updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateconnectedbot, new rja(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new rja(this, b));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        wja wjaVar = this.r;
        if (wjaVar != null) {
            wjaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        s0();
        byte b = 0;
        q0(false);
        if (!this.w) {
            h51.a(this.currentAccount).c(new pja(this, b));
        }
        ov7.f(this.currentAccount).b(this, ov7.w0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ov7.f(this.currentAccount).n(this, ov7.w0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        wja wjaVar = this.r;
        if (wjaVar != null) {
            wjaVar.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        wja wjaVar = this.r;
        if (wjaVar != null) {
            wjaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            zb1.k0(getParentActivity(), 2, new zja(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = bm.V2(fi6.M0(2131746145, null));
        alertDialog$Builder.j(fi6.M0(2131746942, null), new uja(this, b));
        alertDialog$Builder.g(fi6.M0(2131751731, null), null);
        int i2 = vxb.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, vxb.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        aka akaVar = this.a;
        if (akaVar != null) {
            akaVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z || z2) {
            return;
        }
        this.X = true;
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if (childAt instanceof bka) {
                ((bka) childAt).b.invalidate();
            }
        }
    }

    public final /* synthetic */ void p0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            TL_account.webAuthorizations webauthorizations = (TL_account.webAuthorizations) tLObject;
            ij7.s1(this.currentAccount).k4(webauthorizations.users, false);
            arrayList.addAll(webauthorizations.authorizations);
            s0();
        }
        aka akaVar = this.a;
        if (akaVar != null) {
            akaVar.f();
        }
        iw8 iw8Var = this.Y;
        if (iw8Var != null) {
            iw8Var.a();
        }
        int i = this.V;
        if (i > 0) {
            int i2 = i - 1;
            this.V = i2;
            if (i2 > 0) {
                bm.g3(new sja(this, z, (byte) 0), 2500L);
            }
        }
    }

    public final void q0(final boolean z) {
        if (this.n) {
            return;
        }
        if (!z) {
            this.n = true;
        }
        if (this.w) {
            final byte b = 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getWebAuthorizations(), new RequestDelegate(this) { // from class: vja
                public final /* synthetic */ SessionsActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    switch (b) {
                        case 0:
                            final byte b2 = 0;
                            final SessionsActivity sessionsActivity = this.b;
                            final boolean z2 = z;
                            bm.f3(new Runnable() { // from class: qja
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    boolean z3 = z2;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    SessionsActivity sessionsActivity2 = sessionsActivity;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity2.e;
                                            ArrayList arrayList2 = sessionsActivity2.d;
                                            sessionsActivity2.n = false;
                                            if (tL_error2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                TL_account.authorizations authorizationsVar = (TL_account.authorizations) tLObject2;
                                                int size = authorizationsVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    TLRPC.TL_authorization tL_authorization = authorizationsVar.authorizations.get(i);
                                                    if ((tL_authorization.flags & 1) != 0) {
                                                        sessionsActivity2.h = tL_authorization;
                                                    } else if (tL_authorization.password_pending) {
                                                        arrayList.add(tL_authorization);
                                                    } else {
                                                        arrayList2.add(tL_authorization);
                                                    }
                                                }
                                                sessionsActivity2.s = authorizationsVar.authorization_ttl_days;
                                                sessionsActivity2.s0();
                                                iw8 iw8Var = sessionsActivity2.Y;
                                                if (iw8Var != null) {
                                                    iw8Var.a();
                                                }
                                            }
                                            aka akaVar = sessionsActivity2.a;
                                            if (akaVar != null) {
                                                akaVar.f();
                                            }
                                            iw8 iw8Var2 = sessionsActivity2.Y;
                                            if (iw8Var2 != null) {
                                                iw8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.V = i3;
                                                if (i3 > 0) {
                                                    bm.g3(new sja(sessionsActivity2, z3, (byte) 1), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity2.p0(tLObject2, tL_error2, z3);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b3 = 1;
                            final SessionsActivity sessionsActivity2 = this.b;
                            final boolean z3 = z;
                            bm.f3(new Runnable() { // from class: qja
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b32 = b3;
                                    boolean z32 = z3;
                                    TLObject tLObject2 = tLObject;
                                    TLRPC.TL_error tL_error2 = tL_error;
                                    SessionsActivity sessionsActivity22 = sessionsActivity2;
                                    switch (b32) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity22.e;
                                            ArrayList arrayList2 = sessionsActivity22.d;
                                            sessionsActivity22.n = false;
                                            if (tL_error2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                TL_account.authorizations authorizationsVar = (TL_account.authorizations) tLObject2;
                                                int size = authorizationsVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    TLRPC.TL_authorization tL_authorization = authorizationsVar.authorizations.get(i);
                                                    if ((tL_authorization.flags & 1) != 0) {
                                                        sessionsActivity22.h = tL_authorization;
                                                    } else if (tL_authorization.password_pending) {
                                                        arrayList.add(tL_authorization);
                                                    } else {
                                                        arrayList2.add(tL_authorization);
                                                    }
                                                }
                                                sessionsActivity22.s = authorizationsVar.authorization_ttl_days;
                                                sessionsActivity22.s0();
                                                iw8 iw8Var = sessionsActivity22.Y;
                                                if (iw8Var != null) {
                                                    iw8Var.a();
                                                }
                                            }
                                            aka akaVar = sessionsActivity22.a;
                                            if (akaVar != null) {
                                                akaVar.f();
                                            }
                                            iw8 iw8Var2 = sessionsActivity22.Y;
                                            if (iw8Var2 != null) {
                                                iw8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.V = i3;
                                                if (i3 > 0) {
                                                    bm.g3(new sja(sessionsActivity22, z32, (byte) 1), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity22.p0(tLObject2, tL_error2, z32);
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            }), this.classGuid);
            return;
        }
        final byte b2 = 0;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getAuthorizations(), new RequestDelegate(this) { // from class: vja
            public final /* synthetic */ SessionsActivity b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                switch (b2) {
                    case 0:
                        final byte b22 = 0;
                        final SessionsActivity sessionsActivity = this.b;
                        final boolean z2 = z;
                        bm.f3(new Runnable() { // from class: qja
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b22;
                                boolean z32 = z2;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                SessionsActivity sessionsActivity22 = sessionsActivity;
                                switch (b32) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (tL_error2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            TL_account.authorizations authorizationsVar = (TL_account.authorizations) tLObject2;
                                            int size = authorizationsVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                TLRPC.TL_authorization tL_authorization = authorizationsVar.authorizations.get(i);
                                                if ((tL_authorization.flags & 1) != 0) {
                                                    sessionsActivity22.h = tL_authorization;
                                                } else if (tL_authorization.password_pending) {
                                                    arrayList.add(tL_authorization);
                                                } else {
                                                    arrayList2.add(tL_authorization);
                                                }
                                            }
                                            sessionsActivity22.s = authorizationsVar.authorization_ttl_days;
                                            sessionsActivity22.s0();
                                            iw8 iw8Var = sessionsActivity22.Y;
                                            if (iw8Var != null) {
                                                iw8Var.a();
                                            }
                                        }
                                        aka akaVar = sessionsActivity22.a;
                                        if (akaVar != null) {
                                            akaVar.f();
                                        }
                                        iw8 iw8Var2 = sessionsActivity22.Y;
                                        if (iw8Var2 != null) {
                                            iw8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                bm.g3(new sja(sessionsActivity22, z32, (byte) 1), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.p0(tLObject2, tL_error2, z32);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b3 = 1;
                        final SessionsActivity sessionsActivity2 = this.b;
                        final boolean z3 = z;
                        bm.f3(new Runnable() { // from class: qja
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                boolean z32 = z3;
                                TLObject tLObject2 = tLObject;
                                TLRPC.TL_error tL_error2 = tL_error;
                                SessionsActivity sessionsActivity22 = sessionsActivity2;
                                switch (b32) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (tL_error2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            TL_account.authorizations authorizationsVar = (TL_account.authorizations) tLObject2;
                                            int size = authorizationsVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                TLRPC.TL_authorization tL_authorization = authorizationsVar.authorizations.get(i);
                                                if ((tL_authorization.flags & 1) != 0) {
                                                    sessionsActivity22.h = tL_authorization;
                                                } else if (tL_authorization.password_pending) {
                                                    arrayList.add(tL_authorization);
                                                } else {
                                                    arrayList2.add(tL_authorization);
                                                }
                                            }
                                            sessionsActivity22.s = authorizationsVar.authorization_ttl_days;
                                            sessionsActivity22.s0();
                                            iw8 iw8Var = sessionsActivity22.Y;
                                            if (iw8Var != null) {
                                                iw8Var.a();
                                            }
                                        }
                                        aka akaVar = sessionsActivity22.a;
                                        if (akaVar != null) {
                                            akaVar.f();
                                        }
                                        iw8 iw8Var2 = sessionsActivity22.Y;
                                        if (iw8Var2 != null) {
                                            iw8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                bm.g3(new sja(sessionsActivity22, z32, (byte) 1), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.p0(tLObject2, tL_error2, z32);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        }), this.classGuid);
    }

    public final void r0() {
        this.W = true;
    }

    public final void s0() {
        this.S = 0;
        this.x = -1;
        this.y = -1;
        this.terminateAllSessionsRow = -1;
        this.E = -1;
        this.F = -1;
        this.G = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.T = -1;
        this.ttlRow = -1;
        this.U = -1;
        if (!this.w && getMessagesController().n4.S0.f) {
            int i = this.S;
            this.Q = i;
            this.S = i + 2;
            this.R = i + 1;
        }
        if (this.n) {
            if (this.w) {
                return;
            }
            int i2 = this.S;
            this.x = i2;
            this.S = i2 + 2;
            this.y = i2 + 1;
            return;
        }
        if (this.h != null) {
            int i3 = this.S;
            this.x = i3;
            this.S = i3 + 2;
            this.y = i3 + 1;
        }
        if (this.e.isEmpty() && this.d.isEmpty()) {
            this.terminateAllSessionsRow = -1;
            this.E = -1;
            if (this.w || this.h != null) {
                int i4 = this.S;
                this.S = i4 + 1;
                this.P = i4;
            } else {
                this.P = -1;
            }
        } else {
            int i5 = this.S;
            this.terminateAllSessionsRow = i5;
            this.S = i5 + 2;
            this.E = i5 + 1;
            this.P = -1;
        }
        if (!this.e.isEmpty()) {
            int i6 = this.S;
            int i7 = i6 + 1;
            this.S = i7;
            this.F = i6;
            this.G = i7;
            int size = this.e.size() + i7;
            this.H = size;
            this.S = size + 1;
            this.I = size;
        }
        if (this.d.isEmpty()) {
            ArrayList arrayList = this.f;
            if (arrayList != null && !arrayList.isEmpty()) {
                int i8 = this.S;
                int i9 = i8 + 1;
                this.S = i9;
                this.J = i8;
                this.M = i9;
                int size2 = this.f.size() + i9;
                this.N = size2;
                this.S = size2 + 1;
                this.O = size2;
            }
        } else {
            int i10 = this.S;
            this.S = i10 + 1;
            this.J = i10;
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                int i11 = this.S;
                this.M = i11;
                int size3 = this.f.size() + i11;
                this.S = size3;
                this.N = size3;
            }
            int i12 = this.S;
            this.K = i12;
            this.L = this.d.size() + i12;
            int size4 = this.d.size() + this.S;
            this.S = size4 + 1;
            this.O = size4;
        }
        if (this.s > 0) {
            int i13 = this.S;
            this.T = i13;
            this.ttlRow = i13 + 1;
            this.S = i13 + 3;
            this.U = i13 + 2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
