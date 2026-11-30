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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements hq7 {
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
    public dr8 Y;
    public qea a;
    public yz9 b;
    public n34 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public mea r;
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
        hashSet.add(Integer.valueOf(xrb.yj));
        hashSet.add(Integer.valueOf(xrb.p7));
        hashSet.add(Integer.valueOf(xrb.wj));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new ul4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        cpa cpaVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            cpaVar.setTitle(xd6.M0(2131742461, null));
        } else {
            cpaVar.setTitle(xd6.M0(2131751412, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 14));
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new qea(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n34 n34Var = new n34(context, null);
        this.c = n34Var;
        n34Var.b();
        yz9 yz9Var = new yz9((byte) 2, context, this);
        this.b = yz9Var;
        yz9Var.u1();
        this.b.setLayoutManager(new zr((byte) 16, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        yz9 yz9Var2 = this.b;
        yz9Var2.X1 = true;
        yz9Var2.Y1 = false;
        frameLayout.addView(yz9Var2, rwe.c(-1.0f, -1));
        frameLayout.addView(this.c, rwe.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        lc3 lc3Var = new lc3();
        lc3Var.n(350L);
        lc3Var.o(v43.h);
        lc3Var.C = false;
        this.b.setItemAnimator(lc3Var);
        this.b.setOnItemClickListener(new h79(this, (byte) 7));
        if (!z) {
            mea meaVar = new mea(this, context);
            this.r = meaVar;
            frameLayout.addView(meaVar, rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        q0();
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.u0) {
            o0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.b, 16, new Class[]{oqb.class, oh5.class, zca.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        arrayList.add(new xsb(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h6));
        int i = xrb.p7;
        arrayList.add(new xsb(this.b, 262148, new Class[]{oqb.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.b, 262148, new Class[]{oqb.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.q6));
        arrayList.add(new xsb(this.b, 262144, new Class[]{zca.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (wsb) null, xrb.I6));
        arrayList.add(new xsb(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (wsb) null, i));
        return arrayList;
    }

    public final int h0() {
        ArrayList arrayList = this.d;
        if (arrayList.size() == 0 && this.n) {
            return 0;
        }
        return arrayList.size() + (!this.w ? 1 : 0);
    }

    public final /* synthetic */ void i0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new hea(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWebAuthorizations(), new hea(this, (byte) 3));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i, boolean[] zArr) {
        TLRPC.TL_authorization tL_authorization;
        if (getParentActivity() != null) {
            id idVar = new id(3, null, getParentActivity());
            idVar.j0 = false;
            idVar.show();
            int i2 = this.K;
            ArrayList arrayList = this.d;
            if (this.w) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList.get(i - i2);
                TL_account.resetWebAuthorization resetwebauthorization = new TL_account.resetWebAuthorization();
                resetwebauthorization.hash = tL_webAuthorization.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetwebauthorization, new yq8(this, idVar, tL_webAuthorization, (byte) 13));
                if (zArr[0]) {
                    ef7.s1(this.currentAccount).u(tL_webAuthorization.bot_id);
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetauthorization, new yq8(this, idVar, tL_authorization, (byte) 12));
        }
    }

    public final void k0(int i) {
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
                String M02 = xd6.M0(2131745273, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M02;
                String[] strArr = {xd6.G(1, "Weeks", new Object[0]), xd6.G(3, "Months", new Object[0]), xd6.G(6, "Months", new Object[0]), xd6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i6 = 0;
                while (i6 < 4) {
                    x59 x59Var = new x59(getParentActivity(), null);
                    float f2 = f;
                    x59Var.setPadding(hl.M(f), 0, hl.M(f2), 0);
                    x59Var.setTag(Integer.valueOf(i6));
                    x59Var.a(xrb.w0(null, xrb.g7, false), xrb.w0(null, xrb.E5, false));
                    x59Var.b(strArr[i6], i5 == i6);
                    linearLayout.addView(x59Var);
                    x59Var.setBackground(xrb.f0(xrb.w0(null, xrb.i6, false), 2, -1));
                    x59Var.setOnClickListener(new b19(this, alertDialog$Builder, (byte) 12));
                    i6++;
                    f = f2;
                }
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                showDialog(idVar);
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
                    id idVar2 = alertDialog$Builder2.a;
                    if (z3) {
                        idVar2.U = xd6.M0(2131754047, null);
                        idVar2.S = xd6.M0(2131743844, null);
                        M0 = xd6.M0(2131751348, null);
                    } else {
                        idVar2.U = xd6.M0(2131754057, null);
                        idVar2.S = xd6.M0(2131754056, null);
                        M0 = xd6.M0(2131743854, null);
                    }
                    alertDialog$Builder2.j(M0, new kea(this, b));
                    alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                    showDialog(idVar2);
                    TextView textView = (TextView) idVar2.c(-1);
                    if (textView != null) {
                        vsb.X(textView, xrb.q7, null);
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
                    TLRPC.User X1 = ef7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                    if (X1 != null) {
                        String p = jfc.p(X1);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) jfc.r(X1));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new ecc(b00.i("https://t.me/", p), (pqb) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                jj.f0(getParentActivity(), xd6.M0(2131754056, null), xd6.M0(2131754057, null), xd6.V(null, null, 2131754256, spannableStringBuilder), xd6.M0(2131743854, null), new fea(this, b), this.resourceProvider, false);
                return;
            }
            return;
        }
        byte b2 = 17;
        if (i >= this.M && i < this.N) {
            if (getParentActivity() == null || (arrayList = this.f) == null || arrayList.isEmpty()) {
                return;
            }
            int i9 = i - this.M;
            new ng2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i9), new yg7(this, i9, b2), this.resourceProvider).show();
            return;
        }
        if (((i < this.K || i >= this.L) && ((i < this.G || i >= this.H) && i != this.y)) || getParentActivity() == null) {
            return;
        }
        ArrayList arrayList4 = this.d;
        if (z3) {
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
            boolean[] zArr = new boolean[1];
            byte b3 = 16;
            id idVar3 = alertDialog$Builder3.a;
            if (z3) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList4.get(i - this.K);
                idVar3.U = xd6.a0("TerminateWebSessionText", null, 2131743846, tL_webAuthorization.domain);
                idVar3.S = xd6.M0(2131743845, null);
                CharSequence M03 = xd6.M0(2131751348, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User X12 = ef7.s1(this.currentAccount).X1(Long.valueOf(tL_webAuthorization.bot_id));
                String k = X12 != null ? jfc.k(X12, true) : "";
                ch2 ch2Var = new ch2(getParentActivity(), 1);
                ch2Var.setBackgroundDrawable(xrb.L0(false));
                ch2Var.e(xd6.a0("TerminateWebSessionStop", null, 2131743847, k), "", false, false, false);
                ch2Var.setPadding(xd6.a0 ? hl.M(16.0f) : hl.M(8.0f), 0, xd6.a0 ? hl.M(8.0f) : hl.M(16.0f), 0);
                frameLayout.addView(ch2Var, rwe.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ch2Var.setOnClickListener(new de(zArr, (byte) 13));
                idVar3.H = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                idVar3.U = xd6.M0(2131743849, null);
                idVar3.S = xd6.M0(2131754058, null);
                charSequence = xd6.M0(2131743854, null);
            }
            alertDialog$Builder3.j(charSequence, new bf(this, i, zArr, b3));
            alertDialog$Builder3.g(xd6.M0(2131752562, null), null);
            showDialog(idVar3);
            TextView textView2 = (TextView) idVar3.c(-1);
            if (textView2 != null) {
                vsb.X(textView2, xrb.q7, null);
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
            nea neaVar = new nea(this);
            yca ycaVar = new yca(getParentActivity(), false);
            ycaVar.S0 = true;
            Activity parentActivity = getParentActivity();
            ycaVar.l1 = tL_authorization;
            ycaVar.m1 = this;
            ycaVar.J();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
            s59 s59Var = new s59(parentActivity);
            ycaVar.n1 = s59Var;
            s59Var.setOnClickListener(new qca(ycaVar));
            s59Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(s59Var, rwe.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            ls2.s(textView3, 2, 20.0f);
            vsb.X(textView3, xrb.G6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, rwe.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            vsb.X(textView4, xrb.y6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, rwe.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((tL_authorization.flags & 1) != 0 ? xd6.M0(2131747545, null) : xd6.x(tL_authorization.date_active, true));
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
                i3 = xrb.U7;
                i2 = R.raw.safari_30;
            } else if (lowerCase2.contains("edge")) {
                i3 = xrb.U7;
                i2 = R.raw.edge_30;
            } else if (lowerCase2.contains("chrome")) {
                i3 = xrb.U7;
                i2 = R.raw.chrome_30;
            } else if (lowerCase2.contains("firefox")) {
                i3 = xrb.O7;
                i2 = R.raw.firefox_30;
            } else if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                i2 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                i3 = xrb.U7;
                b = 0;
            } else {
                if (lowerCase.contains("ubuntu")) {
                    i3 = xrb.T7;
                    i2 = R.raw.ubuntu_30;
                } else if (lowerCase.contains("linux")) {
                    i3 = xrb.T7;
                    i2 = R.raw.linux_30;
                } else if (lowerCase.contains("ios")) {
                    i2 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                    i3 = xrb.T7;
                } else {
                    if (lowerCase.contains("windows")) {
                        i3 = xrb.S7;
                    } else if (lowerCase.contains("macos")) {
                        i3 = xrb.S7;
                        i2 = R.raw.mac_30;
                    } else if (lowerCase.contains("android")) {
                        i3 = xrb.R7;
                        i2 = R.raw.android_30;
                    } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                        i3 = xrb.S7;
                    } else {
                        i3 = xrb.U7;
                        i2 = R.raw.chrome_30;
                    }
                    i2 = R.raw.windows_30;
                }
                b = 1;
            }
            ShapeDrawable K = xrb.K(hl.M(42.0f), xrb.w0(null, i3, false));
            rsb M = vsb.M(i3);
            s59Var.setBackground(K);
            vsb.j(s59Var, K, M, null, null);
            if (b != 0) {
                s59Var.f(i2, 50, 50, new int[]{0, xrb.w0(null, i3, false)});
            } else {
                s59Var.setImageDrawable(ycaVar.getContext().getDrawable(i2));
            }
            fz1 fz1Var = new fz1(parentActivity, false);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_authorization.app_name);
            sb2.append(" ");
            sb2.append(tL_authorization.app_version);
            ((TextView) fz1Var.d).setText(sb2);
            Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view = fz1Var.c;
            int i11 = xrb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            vsb.x((ImageView) view, mutate, i11, null, mode);
            ((ImageView) view).setImageDrawable(mutate);
            ((TextView) fz1Var.e).setText(xd6.M0(2131754207, null));
            linearLayout2.addView(fz1Var);
            if (tL_authorization.country.length() != 0) {
                fz1 fz1Var2 = new fz1(parentActivity, false);
                ((TextView) fz1Var2.d).setText(tL_authorization.country);
                Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                View view2 = fz1Var2.c;
                vsb.x((ImageView) view2, mutate2, i11, null, mode);
                ((ImageView) view2).setImageDrawable(mutate2);
                ((TextView) fz1Var2.e).setText(xd6.M0(2131748503, null));
                fz1Var2.setOnClickListener(new rca(ycaVar, tL_authorization));
                fz1Var2.setOnLongClickListener(new sca(ycaVar, tL_authorization));
                int i12 = xrb.i6;
                hf0 f0 = xrb.f0(xrb.w0(null, i12, false), 2, -1);
                rsb M2 = vsb.M(i12);
                fz1Var2.setBackground(f0);
                vsb.j(fz1Var2, f0, null, M2, null);
                linearLayout2.addView(fz1Var2);
                fz1Var.b = true;
                fz1Var = fz1Var2;
            }
            if (tL_authorization.ip.length() != 0) {
                fz1 fz1Var3 = new fz1(parentActivity, false);
                ((TextView) fz1Var3.d).setText(tL_authorization.ip);
                Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                View view3 = fz1Var3.c;
                vsb.x((ImageView) view3, mutate3, i11, null, mode);
                ((ImageView) view3).setImageDrawable(mutate3);
                ((TextView) fz1Var3.e).setText(xd6.M0(2131748848, null));
                fz1Var3.setOnClickListener(new tca(ycaVar, tL_authorization));
                fz1Var3.setOnLongClickListener(new uca(ycaVar, tL_authorization));
                int i13 = xrb.i6;
                hf0 f02 = xrb.f0(xrb.w0(null, i13, false), 2, -1);
                rsb M3 = vsb.M(i13);
                fz1Var3.setBackground(f02);
                vsb.j(fz1Var3, f02, null, M3, null);
                linearLayout2.addView(fz1Var3);
                z2 = true;
                fz1Var.b = true;
                fz1Var = fz1Var3;
            } else {
                z2 = true;
            }
            int i14 = tL_authorization.api_id;
            if (i14 != 2040 && i14 != 2496) {
                fz1 fz1Var4 = new fz1(parentActivity, z2);
                ((TextView) fz1Var4.d).setText(xd6.M0(2131754708, null));
                Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                View view4 = fz1Var4.c;
                vsb.x((ImageView) view4, mutate4, i11, null, mode);
                ((ImageView) view4).setImageDrawable(mutate4);
                ((Switch) fz1Var4.f).c(!tL_authorization.encrypted_requests_disabled, false);
                int i15 = xrb.i6;
                hf0 f03 = xrb.f0(xrb.w0(null, i15, false), 7, -1);
                rsb M4 = vsb.M(i15);
                fz1Var4.setBackground(f03);
                vsb.j(fz1Var4, f03, null, M4, null);
                fz1Var4.setOnClickListener(new vca(ycaVar, fz1Var4, tL_authorization));
                fz1Var.b = true;
                ((TextView) fz1Var4.e).setText(xd6.M0(2131754707, null));
                linearLayout2.addView(fz1Var4);
                fz1Var = fz1Var4;
            }
            if (tL_authorization.api_id != 22) {
                fz1 fz1Var5 = new fz1(parentActivity, true);
                ((TextView) fz1Var5.d).setText(xd6.M0(2131754710, null));
                Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                View view5 = fz1Var5.c;
                vsb.x((ImageView) view5, mutate5, i11, null, mode);
                ((ImageView) view5).setImageDrawable(mutate5);
                ((Switch) fz1Var5.f).c(!tL_authorization.call_requests_disabled, false);
                int i16 = xrb.i6;
                hf0 f04 = xrb.f0(xrb.w0(null, i16, false), 7, -1);
                rsb M5 = vsb.M(i16);
                fz1Var5.setBackground(f04);
                vsb.j(fz1Var5, f04, null, M5, null);
                fz1Var5.setOnClickListener(new wca(ycaVar, fz1Var5, tL_authorization));
                fz1Var.b = true;
                ((TextView) fz1Var5.e).setText(xd6.M0(2131754709, null));
                linearLayout2.addView(fz1Var5);
            }
            if (!z) {
                TextView textView5 = new TextView(parentActivity);
                textView5.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                textView5.setGravity(17);
                textView5.setTextSize(1, 14.0f);
                textView5.setTypeface(hl.o());
                textView5.setText(xd6.M0(2131743850, null));
                vsb.X(textView5, xrb.Ji, null);
                int M6 = hl.M(24.0f);
                int i17 = xrb.ka;
                int w0 = xrb.w0(null, i17, false);
                int i18 = xrb.d6;
                int o = fn2.o(xrb.w0(null, i18, false), lq7.E1);
                hf0 i0 = xrb.i0(M6, M6, M6, M6, w0, o, o);
                rsb M7 = vsb.M(i17);
                rsb g = vsb.g(i18, lq7.E1);
                textView5.setBackground(i0);
                vsb.j(textView5, i0, M7, g, null);
                linearLayout2.addView(textView5, rwe.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                textView5.setOnClickListener(new xca(ycaVar, neaVar, tL_authorization, this));
            }
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.addView(linearLayout2);
            ycaVar.O = scrollView;
            ycaVar.show();
        }
    }

    public final /* synthetic */ void l0() {
        z31.a(this.currentAccount).b();
    }

    public final /* synthetic */ void m0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
            updateconnectedbot.bot = ef7.s1(this.currentAccount).o1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            updateconnectedbot.deleted = true;
            updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateconnectedbot, new hea(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new hea(this, b));
    }

    public final /* synthetic */ void n0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            TL_account.webAuthorizations webauthorizations = (TL_account.webAuthorizations) tLObject;
            ef7.s1(this.currentAccount).j4(webauthorizations.users, false);
            arrayList.addAll(webauthorizations.authorizations);
            q0();
        }
        qea qeaVar = this.a;
        if (qeaVar != null) {
            qeaVar.f();
        }
        dr8 dr8Var = this.Y;
        if (dr8Var != null) {
            dr8Var.a();
        }
        int i = this.V;
        if (i > 0) {
            int i2 = i - 1;
            this.V = i2;
            if (i2 > 0) {
                hl.e3(new iea(this, z, (byte) 0), 2500L);
            }
        }
    }

    public final void o0(final boolean z) {
        if (this.n) {
            return;
        }
        if (!z) {
            this.n = true;
        }
        if (this.w) {
            final byte b = 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getWebAuthorizations(), new RequestDelegate(this) { // from class: lea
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
                            hl.d3(new Runnable() { // from class: gea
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
                                                sessionsActivity2.q0();
                                                dr8 dr8Var = sessionsActivity2.Y;
                                                if (dr8Var != null) {
                                                    dr8Var.a();
                                                }
                                            }
                                            qea qeaVar = sessionsActivity2.a;
                                            if (qeaVar != null) {
                                                qeaVar.f();
                                            }
                                            dr8 dr8Var2 = sessionsActivity2.Y;
                                            if (dr8Var2 != null) {
                                                dr8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.V = i3;
                                                if (i3 > 0) {
                                                    hl.e3(new iea(sessionsActivity2, z3, (byte) 1), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity2.n0(tLObject2, tL_error2, z3);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b3 = 1;
                            final SessionsActivity sessionsActivity2 = this.b;
                            final boolean z3 = z;
                            hl.d3(new Runnable() { // from class: gea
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
                                                sessionsActivity22.q0();
                                                dr8 dr8Var = sessionsActivity22.Y;
                                                if (dr8Var != null) {
                                                    dr8Var.a();
                                                }
                                            }
                                            qea qeaVar = sessionsActivity22.a;
                                            if (qeaVar != null) {
                                                qeaVar.f();
                                            }
                                            dr8 dr8Var2 = sessionsActivity22.Y;
                                            if (dr8Var2 != null) {
                                                dr8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.V = i3;
                                                if (i3 > 0) {
                                                    hl.e3(new iea(sessionsActivity22, z32, (byte) 1), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity22.n0(tLObject2, tL_error2, z32);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getAuthorizations(), new RequestDelegate(this) { // from class: lea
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
                        hl.d3(new Runnable() { // from class: gea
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
                                            sessionsActivity22.q0();
                                            dr8 dr8Var = sessionsActivity22.Y;
                                            if (dr8Var != null) {
                                                dr8Var.a();
                                            }
                                        }
                                        qea qeaVar = sessionsActivity22.a;
                                        if (qeaVar != null) {
                                            qeaVar.f();
                                        }
                                        dr8 dr8Var2 = sessionsActivity22.Y;
                                        if (dr8Var2 != null) {
                                            dr8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                hl.e3(new iea(sessionsActivity22, z32, (byte) 1), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.n0(tLObject2, tL_error2, z32);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b3 = 1;
                        final SessionsActivity sessionsActivity2 = this.b;
                        final boolean z3 = z;
                        hl.d3(new Runnable() { // from class: gea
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
                                            sessionsActivity22.q0();
                                            dr8 dr8Var = sessionsActivity22.Y;
                                            if (dr8Var != null) {
                                                dr8Var.a();
                                            }
                                        }
                                        qea qeaVar = sessionsActivity22.a;
                                        if (qeaVar != null) {
                                            qeaVar.f();
                                        }
                                        dr8 dr8Var2 = sessionsActivity22.Y;
                                        if (dr8Var2 != null) {
                                            dr8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                hl.e3(new iea(sessionsActivity22, z32, (byte) 1), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.n0(tLObject2, tL_error2, z32);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        }), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        mea meaVar = this.r;
        if (meaVar != null) {
            meaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        q0();
        byte b = 0;
        o0(false);
        if (!this.w) {
            z31.a(this.currentAccount).c(new fea(this, b));
        }
        lq7.f(this.currentAccount).b(this, lq7.u0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, lq7.u0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        mea meaVar = this.r;
        if (meaVar != null) {
            meaVar.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        mea meaVar = this.r;
        if (meaVar != null) {
            meaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            na1.i0(getParentActivity(), 2, new pea(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = hl.T2(xd6.M0(2131746222, null));
        alertDialog$Builder.j(xd6.M0(2131747019, null), new kea(this, b));
        alertDialog$Builder.g(xd6.M0(2131751729, null), null);
        int i2 = xrb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, xrb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qea qeaVar = this.a;
        if (qeaVar != null) {
            qeaVar.f();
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
            if (childAt instanceof rea) {
                ((rea) childAt).b.invalidate();
            }
        }
    }

    public final void p0() {
        this.W = true;
    }

    public final void q0() {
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
        if (!this.w && getMessagesController().l4.S0.f) {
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
