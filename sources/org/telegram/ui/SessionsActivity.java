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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements kp7 {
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
    public cq8 Y;
    public qda a;
    public az9 b;
    public g44 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public mda r;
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
        hashSet.add(Integer.valueOf(brb.yj));
        hashSet.add(Integer.valueOf(brb.p7));
        hashSet.add(Integer.valueOf(brb.wj));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new xl4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        eoa eoaVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            eoaVar.setTitle(nd6.M0(2131742510, null));
        } else {
            eoaVar.setTitle(nd6.M0(2131751388, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 14));
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new qda(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g44 g44Var = new g44(context, null);
        this.c = g44Var;
        g44Var.b();
        az9 az9Var = new az9((byte) 2, context, this);
        this.b = az9Var;
        az9Var.t1();
        this.b.setLayoutManager(new zs((byte) 16, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        az9 az9Var2 = this.b;
        az9Var2.X1 = true;
        az9Var2.Y1 = false;
        frameLayout.addView(az9Var2, dve.c(-1.0f, -1));
        frameLayout.addView(this.c, dve.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        this.b.setItemAnimator(hd3Var);
        this.b.setOnItemClickListener(new u59(this, (byte) 8));
        if (!z) {
            mda mdaVar = new mda(this, context);
            this.r = mdaVar;
            frameLayout.addView(mdaVar, dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        r0();
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.u0) {
            p0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.b, 16, new Class[]{rpb.class, fh5.class, zba.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        arrayList.add(new csb(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h6));
        int i = brb.p7;
        arrayList.add(new csb(this.b, 262148, new Class[]{rpb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.b, 262148, new Class[]{rpb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.q6));
        arrayList.add(new csb(this.b, 262144, new Class[]{zba.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (bsb) null, brb.I6));
        arrayList.add(new csb(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (bsb) null, i));
        return arrayList;
    }

    public final int i0() {
        ArrayList arrayList = this.d;
        if (arrayList.size() == 0 && this.n) {
            return 0;
        }
        return arrayList.size() + (!this.w ? 1 : 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new hda(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWebAuthorizations(), new hda(this, (byte) 3));
        }
    }

    public final void k0(int i, boolean[] zArr) {
        TLRPC.TL_authorization tL_authorization;
        if (getParentActivity() != null) {
            ie ieVar = new ie(3, null, getParentActivity());
            ieVar.j0 = false;
            ieVar.show();
            int i2 = this.K;
            ArrayList arrayList = this.d;
            if (this.w) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList.get(i - i2);
                TL_account.resetWebAuthorization resetwebauthorization = new TL_account.resetWebAuthorization();
                resetwebauthorization.hash = tL_webAuthorization.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetwebauthorization, new dq8((Object) this, (Object) ieVar, (Object) tL_webAuthorization, (byte) 12));
                if (zArr[0]) {
                    ye7.t1(this.currentAccount).u(tL_webAuthorization.bot_id);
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetauthorization, new dq8((Object) this, (Object) ieVar, (Object) tL_authorization, (byte) 11));
        }
    }

    public final void l0(int i) {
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
                String M02 = nd6.M0(2131745249, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M02;
                String[] strArr = {nd6.G(1, "Weeks", new Object[0]), nd6.G(3, "Months", new Object[0]), nd6.G(6, "Months", new Object[0]), nd6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i6 = 0;
                while (i6 < 4) {
                    y49 y49Var = new y49(getParentActivity(), null);
                    float f2 = f;
                    y49Var.setPadding(hm.L(f), 0, hm.L(f2), 0);
                    y49Var.setTag(Integer.valueOf(i6));
                    y49Var.a(brb.w0(null, brb.g7, false), brb.w0(null, brb.E5, false));
                    y49Var.b(strArr[i6], i5 == i6);
                    linearLayout.addView(y49Var);
                    y49Var.setBackground(brb.f0(brb.w0(null, brb.i6, false), 2, -1));
                    y49Var.setOnClickListener(new y09(this, alertDialog$Builder, (byte) 11));
                    i6++;
                    f = f2;
                }
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                showDialog(ieVar);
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
                    ie ieVar2 = alertDialog$Builder2.a;
                    if (z3) {
                        ieVar2.U = nd6.M0(2131754023, null);
                        ieVar2.S = nd6.M0(2131743820, null);
                        M0 = nd6.M0(2131751324, null);
                    } else {
                        ieVar2.U = nd6.M0(2131754033, null);
                        ieVar2.S = nd6.M0(2131754032, null);
                        M0 = nd6.M0(2131743830, null);
                    }
                    alertDialog$Builder2.j(M0, new kda(this, b));
                    alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                    showDialog(ieVar2);
                    TextView textView = (TextView) ieVar2.c(-1);
                    if (textView != null) {
                        asb.X(textView, brb.q7, null);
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
                    TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                    if (Y1 != null) {
                        String p = nec.p(Y1);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) nec.r(Y1));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new ibc(b10.i("https://t.me/", p), (spb) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                jk.f0(getParentActivity(), nd6.M0(2131754032, null), nd6.M0(2131754033, null), nd6.V(null, null, 2131754232, spannableStringBuilder), nd6.M0(2131743830, null), new fda(this, b), this.resourceProvider, false);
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
            new jh2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i9), new rg7(this, i9, b2), this.resourceProvider).show();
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
            ie ieVar3 = alertDialog$Builder3.a;
            if (z3) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList4.get(i - this.K);
                ieVar3.U = nd6.a0("TerminateWebSessionText", null, 2131743822, tL_webAuthorization.domain);
                ieVar3.S = nd6.M0(2131743821, null);
                CharSequence M03 = nd6.M0(2131751324, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User Y12 = ye7.t1(this.currentAccount).Y1(Long.valueOf(tL_webAuthorization.bot_id));
                String k = Y12 != null ? nec.k(Y12, true) : "";
                ai2 ai2Var = new ai2(getParentActivity(), 1);
                ai2Var.setBackgroundDrawable(brb.L0(false));
                ai2Var.e(nd6.a0("TerminateWebSessionStop", null, 2131743823, k), "", false, false, false);
                ai2Var.setPadding(nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), 0, nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), 0);
                frameLayout.addView(ai2Var, dve.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ai2Var.setOnClickListener(new df(zArr, (byte) 13));
                ieVar3.H = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                ieVar3.U = nd6.M0(2131743825, null);
                ieVar3.S = nd6.M0(2131754034, null);
                charSequence = nd6.M0(2131743830, null);
            }
            alertDialog$Builder3.j(charSequence, new cg(this, i, zArr, b3));
            alertDialog$Builder3.g(nd6.M0(2131752538, null), null);
            showDialog(ieVar3);
            TextView textView2 = (TextView) ieVar3.c(-1);
            if (textView2 != null) {
                asb.X(textView2, brb.q7, null);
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
            nda ndaVar = new nda(this);
            yba ybaVar = new yba(getParentActivity(), false);
            ybaVar.S0 = true;
            Activity parentActivity = getParentActivity();
            ybaVar.l1 = tL_authorization;
            ybaVar.m1 = this;
            ybaVar.J();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
            t49 t49Var = new t49(parentActivity);
            ybaVar.n1 = t49Var;
            t49Var.setOnClickListener(new qba(ybaVar));
            t49Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(t49Var, dve.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            ht2.t(textView3, 2, 20.0f);
            asb.X(textView3, brb.G6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, dve.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            asb.X(textView4, brb.y6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, dve.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((tL_authorization.flags & 1) != 0 ? nd6.M0(2131747521, null) : nd6.x(tL_authorization.date_active, true));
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
                i3 = brb.U7;
                i2 = R.raw.safari_30;
            } else if (lowerCase2.contains("edge")) {
                i3 = brb.U7;
                i2 = R.raw.edge_30;
            } else if (lowerCase2.contains("chrome")) {
                i3 = brb.U7;
                i2 = R.raw.chrome_30;
            } else if (lowerCase2.contains("firefox")) {
                i3 = brb.O7;
                i2 = R.raw.firefox_30;
            } else if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                i2 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                i3 = brb.U7;
                b = 0;
            } else {
                if (lowerCase.contains("ubuntu")) {
                    i3 = brb.T7;
                    i2 = R.raw.ubuntu_30;
                } else if (lowerCase.contains("linux")) {
                    i3 = brb.T7;
                    i2 = R.raw.linux_30;
                } else if (lowerCase.contains("ios")) {
                    i2 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                    i3 = brb.T7;
                } else {
                    if (lowerCase.contains("windows")) {
                        i3 = brb.S7;
                    } else if (lowerCase.contains("macos")) {
                        i3 = brb.S7;
                        i2 = R.raw.mac_30;
                    } else if (lowerCase.contains("android")) {
                        i3 = brb.R7;
                        i2 = R.raw.android_30;
                    } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                        i3 = brb.S7;
                    } else {
                        i3 = brb.U7;
                        i2 = R.raw.chrome_30;
                    }
                    i2 = R.raw.windows_30;
                }
                b = 1;
            }
            ShapeDrawable K = brb.K(hm.L(42.0f), brb.w0(null, i3, false));
            wrb M = asb.M(i3);
            t49Var.setBackground(K);
            asb.j(t49Var, K, M, null, null);
            if (b != 0) {
                t49Var.f(i2, 50, 50, new int[]{0, brb.w0(null, i3, false)});
            } else {
                t49Var.setImageDrawable(ybaVar.getContext().getDrawable(i2));
            }
            b02 b02Var = new b02(parentActivity, false);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_authorization.app_name);
            sb2.append(" ");
            sb2.append(tL_authorization.app_version);
            ((TextView) b02Var.d).setText(sb2);
            Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view = b02Var.c;
            int i11 = brb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            asb.x((ImageView) view, mutate, i11, null, mode);
            ((ImageView) view).setImageDrawable(mutate);
            ((TextView) b02Var.e).setText(nd6.M0(2131754183, null));
            linearLayout2.addView(b02Var);
            if (tL_authorization.country.length() != 0) {
                b02 b02Var2 = new b02(parentActivity, false);
                ((TextView) b02Var2.d).setText(tL_authorization.country);
                Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                View view2 = b02Var2.c;
                asb.x((ImageView) view2, mutate2, i11, null, mode);
                ((ImageView) view2).setImageDrawable(mutate2);
                ((TextView) b02Var2.e).setText(nd6.M0(2131748479, null));
                b02Var2.setOnClickListener(new rba(ybaVar, tL_authorization));
                b02Var2.setOnLongClickListener(new sba(ybaVar, tL_authorization));
                int i12 = brb.i6;
                hg0 f0 = brb.f0(brb.w0(null, i12, false), 2, -1);
                wrb M2 = asb.M(i12);
                b02Var2.setBackground(f0);
                asb.j(b02Var2, f0, null, M2, null);
                linearLayout2.addView(b02Var2);
                b02Var.b = true;
                b02Var = b02Var2;
            }
            if (tL_authorization.ip.length() != 0) {
                b02 b02Var3 = new b02(parentActivity, false);
                ((TextView) b02Var3.d).setText(tL_authorization.ip);
                Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                View view3 = b02Var3.c;
                asb.x((ImageView) view3, mutate3, i11, null, mode);
                ((ImageView) view3).setImageDrawable(mutate3);
                ((TextView) b02Var3.e).setText(nd6.M0(2131748824, null));
                b02Var3.setOnClickListener(new tba(ybaVar, tL_authorization));
                b02Var3.setOnLongClickListener(new uba(ybaVar, tL_authorization));
                int i13 = brb.i6;
                hg0 f02 = brb.f0(brb.w0(null, i13, false), 2, -1);
                wrb M3 = asb.M(i13);
                b02Var3.setBackground(f02);
                asb.j(b02Var3, f02, null, M3, null);
                linearLayout2.addView(b02Var3);
                z2 = true;
                b02Var.b = true;
                b02Var = b02Var3;
            } else {
                z2 = true;
            }
            int i14 = tL_authorization.api_id;
            if (i14 != 2040 && i14 != 2496) {
                b02 b02Var4 = new b02(parentActivity, z2);
                ((TextView) b02Var4.d).setText(nd6.M0(2131754708, null));
                Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                View view4 = b02Var4.c;
                asb.x((ImageView) view4, mutate4, i11, null, mode);
                ((ImageView) view4).setImageDrawable(mutate4);
                ((Switch) b02Var4.f).c(!tL_authorization.encrypted_requests_disabled, false);
                int i15 = brb.i6;
                hg0 f03 = brb.f0(brb.w0(null, i15, false), 7, -1);
                wrb M4 = asb.M(i15);
                b02Var4.setBackground(f03);
                asb.j(b02Var4, f03, null, M4, null);
                b02Var4.setOnClickListener(new vba(ybaVar, b02Var4, tL_authorization));
                b02Var.b = true;
                ((TextView) b02Var4.e).setText(nd6.M0(2131754707, null));
                linearLayout2.addView(b02Var4);
                b02Var = b02Var4;
            }
            if (tL_authorization.api_id != 22) {
                b02 b02Var5 = new b02(parentActivity, true);
                ((TextView) b02Var5.d).setText(nd6.M0(2131754710, null));
                Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                View view5 = b02Var5.c;
                asb.x((ImageView) view5, mutate5, i11, null, mode);
                ((ImageView) view5).setImageDrawable(mutate5);
                ((Switch) b02Var5.f).c(!tL_authorization.call_requests_disabled, false);
                int i16 = brb.i6;
                hg0 f04 = brb.f0(brb.w0(null, i16, false), 7, -1);
                wrb M5 = asb.M(i16);
                b02Var5.setBackground(f04);
                asb.j(b02Var5, f04, null, M5, null);
                b02Var5.setOnClickListener(new wba(ybaVar, b02Var5, tL_authorization));
                b02Var.b = true;
                ((TextView) b02Var5.e).setText(nd6.M0(2131754709, null));
                linearLayout2.addView(b02Var5);
            }
            if (!z) {
                TextView textView5 = new TextView(parentActivity);
                textView5.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                textView5.setGravity(17);
                textView5.setTextSize(1, 14.0f);
                textView5.setTypeface(hm.o());
                textView5.setText(nd6.M0(2131743826, null));
                asb.X(textView5, brb.Ji, null);
                int L = hm.L(24.0f);
                int i17 = brb.ka;
                int w0 = brb.w0(null, i17, false);
                int i18 = brb.d6;
                int p2 = co2.p(brb.w0(null, i18, false), op7.E1);
                hg0 i0 = brb.i0(L, L, L, L, w0, p2, p2);
                wrb M6 = asb.M(i17);
                wrb g = asb.g(i18, op7.E1);
                textView5.setBackground(i0);
                asb.j(textView5, i0, M6, g, null);
                linearLayout2.addView(textView5, dve.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                textView5.setOnClickListener(new xba(ybaVar, ndaVar, tL_authorization, this));
            }
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.addView(linearLayout2);
            ybaVar.O = scrollView;
            ybaVar.show();
        }
    }

    public final /* synthetic */ void m0() {
        y41.a(this.currentAccount).b();
    }

    public final /* synthetic */ void n0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
            updateconnectedbot.bot = ye7.t1(this.currentAccount).p1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            updateconnectedbot.deleted = true;
            updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateconnectedbot, new hda(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new hda(this, b));
    }

    public final /* synthetic */ void o0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            TL_account.webAuthorizations webauthorizations = (TL_account.webAuthorizations) tLObject;
            ye7.t1(this.currentAccount).k4(webauthorizations.users, false);
            arrayList.addAll(webauthorizations.authorizations);
            r0();
        }
        qda qdaVar = this.a;
        if (qdaVar != null) {
            qdaVar.f();
        }
        cq8 cq8Var = this.Y;
        if (cq8Var != null) {
            cq8Var.a();
        }
        int i = this.V;
        if (i > 0) {
            int i2 = i - 1;
            this.V = i2;
            if (i2 > 0) {
                hm.d3(new ida(this, z, (byte) 0), 2500L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        mda mdaVar = this.r;
        if (mdaVar != null) {
            mdaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        r0();
        byte b = 0;
        p0(false);
        if (!this.w) {
            y41.a(this.currentAccount).c(new fda(this, b));
        }
        op7.f(this.currentAccount).b(this, op7.u0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.u0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        mda mdaVar = this.r;
        if (mdaVar != null) {
            mdaVar.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        mda mdaVar = this.r;
        if (mdaVar != null) {
            mdaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            nb1.j0(getParentActivity(), 2, new pda(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = hm.S2(nd6.M0(2131746198, null));
        alertDialog$Builder.j(nd6.M0(2131746995, null), new kda(this, b));
        alertDialog$Builder.g(nd6.M0(2131751705, null), null);
        int i2 = brb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, brb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qda qdaVar = this.a;
        if (qdaVar != null) {
            qdaVar.f();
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
            if (childAt instanceof rda) {
                ((rda) childAt).b.invalidate();
            }
        }
    }

    public final void p0(final boolean z) {
        if (this.n) {
            return;
        }
        if (!z) {
            this.n = true;
        }
        if (this.w) {
            final byte b = 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getWebAuthorizations(), new RequestDelegate(this) { // from class: lda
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
                            hm.c3(new Runnable() { // from class: gda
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
                                                sessionsActivity2.r0();
                                                cq8 cq8Var = sessionsActivity2.Y;
                                                if (cq8Var != null) {
                                                    cq8Var.a();
                                                }
                                            }
                                            qda qdaVar = sessionsActivity2.a;
                                            if (qdaVar != null) {
                                                qdaVar.f();
                                            }
                                            cq8 cq8Var2 = sessionsActivity2.Y;
                                            if (cq8Var2 != null) {
                                                cq8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.V = i3;
                                                if (i3 > 0) {
                                                    hm.d3(new ida(sessionsActivity2, z3, (byte) 1), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity2.o0(tLObject2, tL_error2, z3);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b3 = 1;
                            final SessionsActivity sessionsActivity2 = this.b;
                            final boolean z3 = z;
                            hm.c3(new Runnable() { // from class: gda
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
                                                sessionsActivity22.r0();
                                                cq8 cq8Var = sessionsActivity22.Y;
                                                if (cq8Var != null) {
                                                    cq8Var.a();
                                                }
                                            }
                                            qda qdaVar = sessionsActivity22.a;
                                            if (qdaVar != null) {
                                                qdaVar.f();
                                            }
                                            cq8 cq8Var2 = sessionsActivity22.Y;
                                            if (cq8Var2 != null) {
                                                cq8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.V = i3;
                                                if (i3 > 0) {
                                                    hm.d3(new ida(sessionsActivity22, z32, (byte) 1), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity22.o0(tLObject2, tL_error2, z32);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getAuthorizations(), new RequestDelegate(this) { // from class: lda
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
                        hm.c3(new Runnable() { // from class: gda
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
                                            sessionsActivity22.r0();
                                            cq8 cq8Var = sessionsActivity22.Y;
                                            if (cq8Var != null) {
                                                cq8Var.a();
                                            }
                                        }
                                        qda qdaVar = sessionsActivity22.a;
                                        if (qdaVar != null) {
                                            qdaVar.f();
                                        }
                                        cq8 cq8Var2 = sessionsActivity22.Y;
                                        if (cq8Var2 != null) {
                                            cq8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                hm.d3(new ida(sessionsActivity22, z32, (byte) 1), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.o0(tLObject2, tL_error2, z32);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b3 = 1;
                        final SessionsActivity sessionsActivity2 = this.b;
                        final boolean z3 = z;
                        hm.c3(new Runnable() { // from class: gda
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
                                            sessionsActivity22.r0();
                                            cq8 cq8Var = sessionsActivity22.Y;
                                            if (cq8Var != null) {
                                                cq8Var.a();
                                            }
                                        }
                                        qda qdaVar = sessionsActivity22.a;
                                        if (qdaVar != null) {
                                            qdaVar.f();
                                        }
                                        cq8 cq8Var2 = sessionsActivity22.Y;
                                        if (cq8Var2 != null) {
                                            cq8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                hm.d3(new ida(sessionsActivity22, z32, (byte) 1), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.o0(tLObject2, tL_error2, z32);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        }), this.classGuid);
    }

    public final void q0() {
        this.W = true;
    }

    public final void r0() {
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
        if (!this.w && getMessagesController().m4.R0.f) {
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
