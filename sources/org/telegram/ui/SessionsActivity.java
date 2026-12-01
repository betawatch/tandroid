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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements kr7 {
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
    public js8 Y;
    public vfa a;
    public c1a b;
    public j44 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public rfa r;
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
        hashSet.add(Integer.valueOf(etb.yj));
        hashSet.add(Integer.valueOf(etb.p7));
        hashSet.add(Integer.valueOf(etb.wj));
        hashSet.add(Integer.valueOf(etb.A6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new rm4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        lqa lqaVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            lqaVar.setTitle(ue6.M0(2131742459, null));
        } else {
            lqaVar.setTitle(ue6.M0(2131751412, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 13));
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new vfa(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.c = j44Var;
        j44Var.b();
        c1a c1aVar = new c1a((byte) 2, context, this);
        this.b = c1aVar;
        c1aVar.x1();
        this.b.setLayoutManager(new yr((byte) 16, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        c1a c1aVar2 = this.b;
        c1aVar2.X1 = true;
        c1aVar2.Y1 = false;
        frameLayout.addView(c1aVar2, vxe.c(-1.0f, -1));
        frameLayout.addView(this.c, vxe.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        this.b.setItemAnimator(fd3Var);
        this.b.setOnItemClickListener(new l89(this, (byte) 7));
        if (!z) {
            rfa rfaVar = new rfa(this, context);
            this.r = rfaVar;
            frameLayout.addView(rfaVar, vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        r0();
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.u0) {
            p0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.b, 16, new Class[]{vrb.class, li5.class, eea.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        arrayList.add(new eub(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h6));
        int i = etb.p7;
        arrayList.add(new eub(this.b, 262148, new Class[]{vrb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.b, 262148, new Class[]{vrb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.q6));
        arrayList.add(new eub(this.b, 262144, new Class[]{eea.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (dub) null, etb.I6));
        arrayList.add(new eub(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (dub) null, i));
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new mfa(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWebAuthorizations(), new mfa(this, (byte) 3));
        }
    }

    public final void k0(int i, boolean[] zArr) {
        TLRPC.TL_authorization tL_authorization;
        if (getParentActivity() != null) {
            hd hdVar = new hd(3, null, getParentActivity());
            hdVar.j0 = false;
            hdVar.show();
            int i2 = this.K;
            ArrayList arrayList = this.d;
            if (this.w) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList.get(i - i2);
                TL_account.resetWebAuthorization resetwebauthorization = new TL_account.resetWebAuthorization();
                resetwebauthorization.hash = tL_webAuthorization.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetwebauthorization, new es8(this, hdVar, tL_webAuthorization, (byte) 13));
                if (zArr[0]) {
                    fg7.s1(this.currentAccount).u(tL_webAuthorization.bot_id);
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetauthorization, new es8(this, hdVar, tL_authorization, (byte) 12));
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
                String M02 = ue6.M0(2131745271, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M02;
                String[] strArr = {ue6.G(1, "Weeks", new Object[0]), ue6.G(3, "Months", new Object[0]), ue6.G(6, "Months", new Object[0]), ue6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i6 = 0;
                while (i6 < 4) {
                    b79 b79Var = new b79(getParentActivity(), null);
                    float f2 = f;
                    b79Var.setPadding(gl.M(f), 0, gl.M(f2), 0);
                    b79Var.setTag(Integer.valueOf(i6));
                    b79Var.a(etb.w0(null, etb.g7, false), etb.w0(null, etb.E5, false));
                    b79Var.b(strArr[i6], i5 == i6);
                    linearLayout.addView(b79Var);
                    b79Var.setBackground(etb.f0(etb.w0(null, etb.i6, false), 2, -1));
                    b79Var.setOnClickListener(new f29(this, alertDialog$Builder, (byte) 12));
                    i6++;
                    f = f2;
                }
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                showDialog(hdVar);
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
                    hd hdVar2 = alertDialog$Builder2.a;
                    if (z3) {
                        hdVar2.U = ue6.M0(2131754047, null);
                        hdVar2.S = ue6.M0(2131743842, null);
                        M0 = ue6.M0(2131751348, null);
                    } else {
                        hdVar2.U = ue6.M0(2131754057, null);
                        hdVar2.S = ue6.M0(2131754056, null);
                        M0 = ue6.M0(2131743852, null);
                    }
                    alertDialog$Builder2.j(M0, new pfa(this, b));
                    alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                    showDialog(hdVar2);
                    TextView textView = (TextView) hdVar2.c(-1);
                    if (textView != null) {
                        cub.X(textView, etb.q7, null);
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
                    TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                    if (X1 != null) {
                        String p = rgc.p(X1);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) rgc.r(X1));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new ldc(m00.i("https://t.me/", p), (wrb) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                ij.f0(getParentActivity(), ue6.M0(2131754056, null), ue6.M0(2131754057, null), ue6.V(null, null, 2131754256, spannableStringBuilder), ue6.M0(2131743852, null), new kfa(this, b), this.resourceProvider, false);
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
            new gh2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i9), new xh7(this, i9, b2), this.resourceProvider).show();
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
            hd hdVar3 = alertDialog$Builder3.a;
            if (z3) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList4.get(i - this.K);
                hdVar3.U = ue6.a0("TerminateWebSessionText", null, 2131743844, tL_webAuthorization.domain);
                hdVar3.S = ue6.M0(2131743843, null);
                CharSequence M03 = ue6.M0(2131751348, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User X12 = fg7.s1(this.currentAccount).X1(Long.valueOf(tL_webAuthorization.bot_id));
                String k = X12 != null ? rgc.k(X12, true) : "";
                vh2 vh2Var = new vh2(getParentActivity(), 1);
                vh2Var.setBackgroundDrawable(etb.L0(false));
                vh2Var.e(ue6.a0("TerminateWebSessionStop", null, 2131743845, k), "", false, false, false);
                vh2Var.setPadding(ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                frameLayout.addView(vh2Var, vxe.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                vh2Var.setOnClickListener(new ce(zArr, (byte) 13));
                hdVar3.H = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                hdVar3.U = ue6.M0(2131743847, null);
                hdVar3.S = ue6.M0(2131754058, null);
                charSequence = ue6.M0(2131743852, null);
            }
            alertDialog$Builder3.j(charSequence, new af(this, i, zArr, b3));
            alertDialog$Builder3.g(ue6.M0(2131752562, null), null);
            showDialog(hdVar3);
            TextView textView2 = (TextView) hdVar3.c(-1);
            if (textView2 != null) {
                cub.X(textView2, etb.q7, null);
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
            sfa sfaVar = new sfa(this);
            dea deaVar = new dea(getParentActivity(), false);
            deaVar.Q0 = true;
            Activity parentActivity = getParentActivity();
            deaVar.h1 = tL_authorization;
            deaVar.i1 = this;
            deaVar.G();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            w69 w69Var = new w69(parentActivity);
            deaVar.j1 = w69Var;
            w69Var.setOnClickListener(new vda(deaVar));
            w69Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(w69Var, vxe.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            et2.s(textView3, 2, 20.0f);
            cub.X(textView3, etb.G6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, vxe.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            cub.X(textView4, etb.y6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, vxe.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((tL_authorization.flags & 1) != 0 ? ue6.M0(2131747543, null) : ue6.x(tL_authorization.date_active, true));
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
                i3 = etb.U7;
                i2 = R.raw.safari_30;
            } else if (lowerCase2.contains("edge")) {
                i3 = etb.U7;
                i2 = R.raw.edge_30;
            } else if (lowerCase2.contains("chrome")) {
                i3 = etb.U7;
                i2 = R.raw.chrome_30;
            } else if (lowerCase2.contains("firefox")) {
                i3 = etb.O7;
                i2 = R.raw.firefox_30;
            } else if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                i2 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                i3 = etb.U7;
                b = 0;
            } else {
                if (lowerCase.contains("ubuntu")) {
                    i3 = etb.T7;
                    i2 = R.raw.ubuntu_30;
                } else if (lowerCase.contains("linux")) {
                    i3 = etb.T7;
                    i2 = R.raw.linux_30;
                } else if (lowerCase.contains("ios")) {
                    i2 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                    i3 = etb.T7;
                } else {
                    if (lowerCase.contains("windows")) {
                        i3 = etb.S7;
                    } else if (lowerCase.contains("macos")) {
                        i3 = etb.S7;
                        i2 = R.raw.mac_30;
                    } else if (lowerCase.contains("android")) {
                        i3 = etb.R7;
                        i2 = R.raw.android_30;
                    } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                        i3 = etb.S7;
                    } else {
                        i3 = etb.U7;
                        i2 = R.raw.chrome_30;
                    }
                    i2 = R.raw.windows_30;
                }
                b = 1;
            }
            ShapeDrawable K = etb.K(gl.M(42.0f), etb.w0(null, i3, false));
            ytb M = cub.M(i3);
            w69Var.setBackground(K);
            cub.j(w69Var, K, M, null, null);
            if (b != 0) {
                w69Var.f(i2, 50, 50, new int[]{0, etb.w0(null, i3, false)});
            } else {
                w69Var.setImageDrawable(deaVar.getContext().getDrawable(i2));
            }
            qz1 qz1Var = new qz1(parentActivity, false);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_authorization.app_name);
            sb2.append(" ");
            sb2.append(tL_authorization.app_version);
            ((TextView) qz1Var.d).setText(sb2);
            Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view = qz1Var.c;
            int i11 = etb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            cub.x((ImageView) view, mutate, i11, null, mode);
            ((ImageView) view).setImageDrawable(mutate);
            ((TextView) qz1Var.e).setText(ue6.M0(2131754207, null));
            linearLayout2.addView(qz1Var);
            if (tL_authorization.country.length() != 0) {
                qz1 qz1Var2 = new qz1(parentActivity, false);
                ((TextView) qz1Var2.d).setText(tL_authorization.country);
                Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                View view2 = qz1Var2.c;
                cub.x((ImageView) view2, mutate2, i11, null, mode);
                ((ImageView) view2).setImageDrawable(mutate2);
                ((TextView) qz1Var2.e).setText(ue6.M0(2131748503, null));
                qz1Var2.setOnClickListener(new wda(deaVar, tL_authorization));
                qz1Var2.setOnLongClickListener(new xda(deaVar, tL_authorization));
                int i12 = etb.i6;
                rf0 f0 = etb.f0(etb.w0(null, i12, false), 2, -1);
                ytb M2 = cub.M(i12);
                qz1Var2.setBackground(f0);
                cub.j(qz1Var2, f0, null, M2, null);
                linearLayout2.addView(qz1Var2);
                qz1Var.b = true;
                qz1Var = qz1Var2;
            }
            if (tL_authorization.ip.length() != 0) {
                qz1 qz1Var3 = new qz1(parentActivity, false);
                ((TextView) qz1Var3.d).setText(tL_authorization.ip);
                Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                View view3 = qz1Var3.c;
                cub.x((ImageView) view3, mutate3, i11, null, mode);
                ((ImageView) view3).setImageDrawable(mutate3);
                ((TextView) qz1Var3.e).setText(ue6.M0(2131748848, null));
                qz1Var3.setOnClickListener(new yda(deaVar, tL_authorization));
                qz1Var3.setOnLongClickListener(new zda(deaVar, tL_authorization));
                int i13 = etb.i6;
                rf0 f02 = etb.f0(etb.w0(null, i13, false), 2, -1);
                ytb M3 = cub.M(i13);
                qz1Var3.setBackground(f02);
                cub.j(qz1Var3, f02, null, M3, null);
                linearLayout2.addView(qz1Var3);
                z2 = true;
                qz1Var.b = true;
                qz1Var = qz1Var3;
            } else {
                z2 = true;
            }
            int i14 = tL_authorization.api_id;
            if (i14 != 2040 && i14 != 2496) {
                qz1 qz1Var4 = new qz1(parentActivity, z2);
                ((TextView) qz1Var4.d).setText(ue6.M0(2131754708, null));
                Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                View view4 = qz1Var4.c;
                cub.x((ImageView) view4, mutate4, i11, null, mode);
                ((ImageView) view4).setImageDrawable(mutate4);
                ((Switch) qz1Var4.f).c(!tL_authorization.encrypted_requests_disabled, false);
                int i15 = etb.i6;
                rf0 f03 = etb.f0(etb.w0(null, i15, false), 7, -1);
                ytb M4 = cub.M(i15);
                qz1Var4.setBackground(f03);
                cub.j(qz1Var4, f03, null, M4, null);
                qz1Var4.setOnClickListener(new aea(deaVar, qz1Var4, tL_authorization));
                qz1Var.b = true;
                ((TextView) qz1Var4.e).setText(ue6.M0(2131754707, null));
                linearLayout2.addView(qz1Var4);
                qz1Var = qz1Var4;
            }
            if (tL_authorization.api_id != 22) {
                qz1 qz1Var5 = new qz1(parentActivity, true);
                ((TextView) qz1Var5.d).setText(ue6.M0(2131754710, null));
                Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                View view5 = qz1Var5.c;
                cub.x((ImageView) view5, mutate5, i11, null, mode);
                ((ImageView) view5).setImageDrawable(mutate5);
                ((Switch) qz1Var5.f).c(!tL_authorization.call_requests_disabled, false);
                int i16 = etb.i6;
                rf0 f04 = etb.f0(etb.w0(null, i16, false), 7, -1);
                ytb M5 = cub.M(i16);
                qz1Var5.setBackground(f04);
                cub.j(qz1Var5, f04, null, M5, null);
                qz1Var5.setOnClickListener(new bea(deaVar, qz1Var5, tL_authorization));
                qz1Var.b = true;
                ((TextView) qz1Var5.e).setText(ue6.M0(2131754709, null));
                linearLayout2.addView(qz1Var5);
            }
            if (!z) {
                TextView textView5 = new TextView(parentActivity);
                textView5.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                textView5.setGravity(17);
                textView5.setTextSize(1, 14.0f);
                textView5.setTypeface(gl.o());
                textView5.setText(ue6.M0(2131743848, null));
                cub.X(textView5, etb.Ji, null);
                int M6 = gl.M(24.0f);
                int i17 = etb.ka;
                int w0 = etb.w0(null, i17, false);
                int i18 = etb.d6;
                int o = yn2.o(etb.w0(null, i18, false), or7.E1);
                rf0 i0 = etb.i0(M6, M6, M6, M6, w0, o, o);
                ytb M7 = cub.M(i17);
                ytb g = cub.g(i18, or7.E1);
                textView5.setBackground(i0);
                cub.j(textView5, i0, M7, g, null);
                linearLayout2.addView(textView5, vxe.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                textView5.setOnClickListener(new cea(deaVar, sfaVar, tL_authorization, this));
            }
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.addView(linearLayout2);
            deaVar.N = scrollView;
            deaVar.show();
        }
    }

    public final /* synthetic */ void m0() {
        k41.a(this.currentAccount).b();
    }

    public final /* synthetic */ void n0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
            updateconnectedbot.bot = fg7.s1(this.currentAccount).o1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            updateconnectedbot.deleted = true;
            updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateconnectedbot, new mfa(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new mfa(this, b));
    }

    public final /* synthetic */ void o0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            TL_account.webAuthorizations webauthorizations = (TL_account.webAuthorizations) tLObject;
            fg7.s1(this.currentAccount).j4(webauthorizations.users, false);
            arrayList.addAll(webauthorizations.authorizations);
            r0();
        }
        vfa vfaVar = this.a;
        if (vfaVar != null) {
            vfaVar.f();
        }
        js8 js8Var = this.Y;
        if (js8Var != null) {
            js8Var.a();
        }
        int i = this.V;
        if (i > 0) {
            int i2 = i - 1;
            this.V = i2;
            if (i2 > 0) {
                gl.e3(new nfa(this, z, (byte) 0), 2500L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        rfa rfaVar = this.r;
        if (rfaVar != null) {
            rfaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        r0();
        byte b = 0;
        p0(false);
        if (!this.w) {
            k41.a(this.currentAccount).c(new kfa(this, b));
        }
        or7.f(this.currentAccount).b(this, or7.u0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.f(this.currentAccount).n(this, or7.u0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        rfa rfaVar = this.r;
        if (rfaVar != null) {
            rfaVar.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        rfa rfaVar = this.r;
        if (rfaVar != null) {
            rfaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            za1.j0(getParentActivity(), 2, new ufa(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = gl.T2(ue6.M0(2131746220, null));
        alertDialog$Builder.j(ue6.M0(2131747017, null), new pfa(this, b));
        alertDialog$Builder.g(ue6.M0(2131751729, null), null);
        int i2 = etb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, etb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        vfa vfaVar = this.a;
        if (vfaVar != null) {
            vfaVar.f();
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
            if (childAt instanceof wfa) {
                ((wfa) childAt).b.invalidate();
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
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getWebAuthorizations(), new RequestDelegate(this) { // from class: qfa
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
                            gl.d3(new Runnable() { // from class: lfa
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
                                                js8 js8Var = sessionsActivity2.Y;
                                                if (js8Var != null) {
                                                    js8Var.a();
                                                }
                                            }
                                            vfa vfaVar = sessionsActivity2.a;
                                            if (vfaVar != null) {
                                                vfaVar.f();
                                            }
                                            js8 js8Var2 = sessionsActivity2.Y;
                                            if (js8Var2 != null) {
                                                js8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.V = i3;
                                                if (i3 > 0) {
                                                    gl.e3(new nfa(sessionsActivity2, z3, (byte) 1), 2500L);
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
                            gl.d3(new Runnable() { // from class: lfa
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
                                                js8 js8Var = sessionsActivity22.Y;
                                                if (js8Var != null) {
                                                    js8Var.a();
                                                }
                                            }
                                            vfa vfaVar = sessionsActivity22.a;
                                            if (vfaVar != null) {
                                                vfaVar.f();
                                            }
                                            js8 js8Var2 = sessionsActivity22.Y;
                                            if (js8Var2 != null) {
                                                js8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.V = i3;
                                                if (i3 > 0) {
                                                    gl.e3(new nfa(sessionsActivity22, z32, (byte) 1), 2500L);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getAuthorizations(), new RequestDelegate(this) { // from class: qfa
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
                        gl.d3(new Runnable() { // from class: lfa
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
                                            js8 js8Var = sessionsActivity22.Y;
                                            if (js8Var != null) {
                                                js8Var.a();
                                            }
                                        }
                                        vfa vfaVar = sessionsActivity22.a;
                                        if (vfaVar != null) {
                                            vfaVar.f();
                                        }
                                        js8 js8Var2 = sessionsActivity22.Y;
                                        if (js8Var2 != null) {
                                            js8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                gl.e3(new nfa(sessionsActivity22, z32, (byte) 1), 2500L);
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
                        gl.d3(new Runnable() { // from class: lfa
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
                                            js8 js8Var = sessionsActivity22.Y;
                                            if (js8Var != null) {
                                                js8Var.a();
                                            }
                                        }
                                        vfa vfaVar = sessionsActivity22.a;
                                        if (vfaVar != null) {
                                            vfaVar.f();
                                        }
                                        js8 js8Var2 = sessionsActivity22.Y;
                                        if (js8Var2 != null) {
                                            js8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                gl.e3(new nfa(sessionsActivity22, z32, (byte) 1), 2500L);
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
