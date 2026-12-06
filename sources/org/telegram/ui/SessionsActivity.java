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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements ut7 {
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
    public nu8 Y;
    public cia a;
    public j3a b;
    public j54 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public yha r;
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
        hashSet.add(Integer.valueOf(svb.wj));
        hashSet.add(Integer.valueOf(svb.p7));
        hashSet.add(Integer.valueOf(svb.uj));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new wn4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ata ataVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            ataVar.setTitle(fg6.M0(2131742411, null));
        } else {
            ataVar.setTitle(fg6.M0(2131751413, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 13));
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new cia(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j54 j54Var = new j54(context, null);
        this.c = j54Var;
        j54Var.b();
        j3a j3aVar = new j3a((byte) 2, context, this);
        this.b = j3aVar;
        j3aVar.y1();
        this.b.setLayoutManager(new rs((byte) 16, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        j3a j3aVar2 = this.b;
        j3aVar2.X1 = true;
        j3aVar2.Y1 = false;
        frameLayout.addView(j3aVar2, n0f.c(-1.0f, -1));
        frameLayout.addView(this.c, n0f.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        ee3 ee3Var = new ee3();
        ee3Var.n(350L);
        ee3Var.o(n63.h);
        ee3Var.C = false;
        this.b.setItemAnimator(ee3Var);
        this.b.setOnItemClickListener(new ua9(this, (byte) 7));
        if (!z) {
            yha yhaVar = new yha(this, context);
            this.r = yhaVar;
            frameLayout.addView(yhaVar, n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        r0();
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.w0) {
            p0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.b, 16, new Class[]{iub.class, vj5.class, lga.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h6));
        int i = svb.p7;
        arrayList.add(new swb(this.b, 262148, new Class[]{iub.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.b, 262148, new Class[]{iub.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.q6));
        arrayList.add(new swb(this.b, 262144, new Class[]{lga.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (rwb) null, svb.I6));
        arrayList.add(new swb(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (rwb) null, i));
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new tha(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWebAuthorizations(), new tha(this, (byte) 3));
        }
    }

    public final void k0(int i, boolean[] zArr) {
        TLRPC.TL_authorization tL_authorization;
        if (getParentActivity() != null) {
            wd wdVar = new wd(3, null, getParentActivity());
            wdVar.j0 = false;
            wdVar.show();
            int i2 = this.K;
            ArrayList arrayList = this.d;
            if (this.w) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList.get(i - i2);
                TL_account.resetWebAuthorization resetwebauthorization = new TL_account.resetWebAuthorization();
                resetwebauthorization.hash = tL_webAuthorization.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetwebauthorization, new ju8(this, wdVar, tL_webAuthorization, (byte) 13));
                if (zArr[0]) {
                    qh7.s1(this.currentAccount).u(tL_webAuthorization.bot_id);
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetauthorization, new ju8(this, wdVar, tL_authorization, (byte) 12));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x047a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(int i) {
        CharSequence charSequence;
        TLRPC.TL_authorization tL_authorization;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        i02 i02Var;
        int i4;
        PorterDuff.Mode mode;
        boolean z3;
        int i5;
        ArrayList arrayList;
        String M0;
        byte b = 13;
        if (i == this.ttlRow) {
            if (getParentActivity() != null) {
                int i6 = this.s;
                int i7 = i6 <= 7 ? 0 : i6 <= 93 ? 1 : i6 <= 183 ? 2 : 3;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M02 = fg6.M0(2131745226, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M02;
                String[] strArr = {fg6.G(1, "Weeks", new Object[0]), fg6.G(3, "Months", new Object[0]), fg6.G(6, "Months", new Object[0]), fg6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i8 = 0;
                while (i8 < 4) {
                    l99 l99Var = new l99(getParentActivity(), null);
                    l99Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                    l99Var.setTag(Integer.valueOf(i8));
                    l99Var.a(svb.x0(null, svb.g7, false), svb.x0(null, svb.E5, false));
                    l99Var.b(strArr[i8], i7 == i8);
                    linearLayout.addView(l99Var);
                    l99Var.setBackground(svb.f0(svb.x0(null, svb.i6, false), 2, -1));
                    l99Var.setOnClickListener(new x39(this, alertDialog$Builder, b));
                    i8++;
                }
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                showDialog(wdVar);
                return;
            }
            return;
        }
        int i9 = this.terminateAllSessionsRow;
        boolean z4 = this.w;
        if (i == i9) {
            if (getParentActivity() != null) {
                ArrayList arrayList2 = this.f;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    wd wdVar2 = alertDialog$Builder2.a;
                    if (z4) {
                        wdVar2.U = fg6.M0(2131754047, null);
                        wdVar2.S = fg6.M0(2131743794, null);
                        M0 = fg6.M0(2131751349, null);
                    } else {
                        wdVar2.U = fg6.M0(2131754057, null);
                        wdVar2.S = fg6.M0(2131754056, null);
                        M0 = fg6.M0(2131743804, null);
                    }
                    alertDialog$Builder2.j(M0, new wha(this, (byte) 1));
                    alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                    showDialog(wdVar2);
                    TextView textView = (TextView) wdVar2.f(-1);
                    if (textView != null) {
                        qwb.X(textView, svb.q7, null);
                        return;
                    }
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                ArrayList arrayList3 = this.f;
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList3.get(i10);
                    i10++;
                    TLRPC.User X1 = qh7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                    if (X1 != null) {
                        String p = ijc.p(X1);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) ijc.r(X1));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new cgc(f10.i("https://t.me/", p), (jub) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                xj.f0(getParentActivity(), fg6.M0(2131754056, null), fg6.M0(2131754057, null), fg6.V(null, null, 2131754256, spannableStringBuilder), fg6.M0(2131743804, null), new rha(this, (byte) 1), this.resourceProvider, false);
                return;
            }
            return;
        }
        if (i >= this.M && i < this.N) {
            if (getParentActivity() == null || (arrayList = this.f) == null || arrayList.isEmpty()) {
                return;
            }
            int i11 = i - this.M;
            new yh2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i11), new ej7((Object) this, i11, (byte) 20), this.resourceProvider).show();
            return;
        }
        if (((i < this.K || i >= this.L) && ((i < this.G || i >= this.H) && i != this.y)) || getParentActivity() == null) {
            return;
        }
        ArrayList arrayList4 = this.d;
        if (z4) {
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
            boolean[] zArr = new boolean[1];
            byte b2 = 16;
            wd wdVar3 = alertDialog$Builder3.a;
            if (z4) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList4.get(i - this.K);
                wdVar3.U = fg6.a0("TerminateWebSessionText", null, 2131743796, tL_webAuthorization.domain);
                wdVar3.S = fg6.M0(2131743795, null);
                CharSequence M03 = fg6.M0(2131751349, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User X12 = qh7.s1(this.currentAccount).X1(Long.valueOf(tL_webAuthorization.bot_id));
                String k = X12 != null ? ijc.k(X12, true) : "";
                ni2 ni2Var = new ni2(getParentActivity(), 1);
                ni2Var.setBackgroundDrawable(svb.M0(false));
                ni2Var.e(fg6.a0("TerminateWebSessionStop", null, 2131743797, k), "", false, false, false);
                ni2Var.setPadding(fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), 0, fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), 0);
                frameLayout.addView(ni2Var, n0f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ni2Var.setOnClickListener(new re(zArr, b));
                wdVar3.H = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                wdVar3.U = fg6.M0(2131743799, null);
                wdVar3.S = fg6.M0(2131754058, null);
                charSequence = fg6.M0(2131743804, null);
            }
            alertDialog$Builder3.j(charSequence, new qf(this, i, zArr, b2));
            alertDialog$Builder3.g(fg6.M0(2131752563, null), null);
            showDialog(wdVar3);
            TextView textView2 = (TextView) wdVar3.f(-1);
            if (textView2 != null) {
                qwb.X(textView2, svb.q7, null);
                return;
            }
            return;
        }
        if (i == this.y) {
            tL_authorization = this.h;
            z = true;
        } else {
            int i12 = this.K;
            tL_authorization = (i < i12 || i >= this.L) ? (TLRPC.TL_authorization) this.e.get(i - this.G) : (TLRPC.TL_authorization) arrayList4.get(i - i12);
            z = false;
        }
        if (tL_authorization != null) {
            zha zhaVar = new zha(this);
            kga kgaVar = new kga(getParentActivity(), false);
            kgaVar.Q0 = true;
            Activity parentActivity = getParentActivity();
            kgaVar.h1 = tL_authorization;
            kgaVar.i1 = this;
            kgaVar.F();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
            g99 g99Var = new g99(parentActivity);
            kgaVar.j1 = g99Var;
            g99Var.setOnClickListener(new cga(kgaVar));
            g99Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(g99Var, n0f.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            gu2.s(textView3, 2, 20.0f);
            qwb.X(textView3, svb.G6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, n0f.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            qwb.X(textView4, svb.y6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, n0f.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((tL_authorization.flags & 1) != 0 ? fg6.M0(2131747501, null) : fg6.x(tL_authorization.date_active, true));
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
                i3 = svb.U7;
                i2 = R.raw.safari_30;
            } else if (lowerCase2.contains("edge")) {
                i3 = svb.U7;
                i2 = R.raw.edge_30;
            } else {
                if (lowerCase2.contains("chrome")) {
                    i3 = svb.U7;
                } else if (lowerCase2.contains("firefox")) {
                    i3 = svb.O7;
                    i2 = R.raw.firefox_30;
                } else {
                    if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                        i2 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                        i3 = svb.U7;
                        z2 = false;
                        ShapeDrawable K = svb.K(ul.M(42.0f), svb.x0(null, i3, false));
                        mwb M = qwb.M(i3);
                        g99Var.setBackground(K);
                        qwb.j(g99Var, K, M, null, null);
                        if (z2) {
                            g99Var.setImageDrawable(kgaVar.getContext().getDrawable(i2));
                        } else {
                            g99Var.f(i2, 50, 50, new int[]{0, svb.x0(null, i3, false)});
                        }
                        i02Var = new i02(parentActivity, false);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(tL_authorization.app_name);
                        sb2.append(" ");
                        sb2.append(tL_authorization.app_version);
                        ((TextView) i02Var.d).setText(sb2);
                        Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                        View view = i02Var.c;
                        i4 = svb.m6;
                        mode = PorterDuff.Mode.SRC_IN;
                        qwb.x((ImageView) view, mutate, i4, null, mode);
                        ((ImageView) view).setImageDrawable(mutate);
                        ((TextView) i02Var.e).setText(fg6.M0(2131754207, null));
                        linearLayout2.addView(i02Var);
                        if (tL_authorization.country.length() != 0) {
                            i02 i02Var2 = new i02(parentActivity, false);
                            ((TextView) i02Var2.d).setText(tL_authorization.country);
                            Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                            View view2 = i02Var2.c;
                            qwb.x((ImageView) view2, mutate2, i4, null, mode);
                            ((ImageView) view2).setImageDrawable(mutate2);
                            ((TextView) i02Var2.e).setText(fg6.M0(2131748501, null));
                            i02Var2.setOnClickListener(new dga(kgaVar, tL_authorization));
                            i02Var2.setOnLongClickListener(new ega(kgaVar, tL_authorization));
                            int i13 = svb.i6;
                            kg0 f0 = svb.f0(svb.x0(null, i13, false), 2, -1);
                            mwb M2 = qwb.M(i13);
                            i02Var2.setBackground(f0);
                            qwb.j(i02Var2, f0, null, M2, null);
                            linearLayout2.addView(i02Var2);
                            i02Var.b = true;
                            i02Var = i02Var2;
                        }
                        if (tL_authorization.ip.length() == 0) {
                            i02 i02Var3 = new i02(parentActivity, false);
                            ((TextView) i02Var3.d).setText(tL_authorization.ip);
                            Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                            View view3 = i02Var3.c;
                            qwb.x((ImageView) view3, mutate3, i4, null, mode);
                            ((ImageView) view3).setImageDrawable(mutate3);
                            ((TextView) i02Var3.e).setText(fg6.M0(2131748849, null));
                            i02Var3.setOnClickListener(new fga(kgaVar, tL_authorization));
                            i02Var3.setOnLongClickListener(new gga(kgaVar, tL_authorization));
                            int i14 = svb.i6;
                            kg0 f02 = svb.f0(svb.x0(null, i14, false), 2, -1);
                            mwb M3 = qwb.M(i14);
                            i02Var3.setBackground(f02);
                            qwb.j(i02Var3, f02, null, M3, null);
                            linearLayout2.addView(i02Var3);
                            z3 = true;
                            i02Var.b = true;
                            i02Var = i02Var3;
                        } else {
                            z3 = true;
                        }
                        i5 = tL_authorization.api_id;
                        if (i5 != 2040 && i5 != 2496) {
                            i02 i02Var4 = new i02(parentActivity, z3);
                            ((TextView) i02Var4.d).setText(fg6.M0(2131754708, null));
                            Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                            View view4 = i02Var4.c;
                            qwb.x((ImageView) view4, mutate4, i4, null, mode);
                            ((ImageView) view4).setImageDrawable(mutate4);
                            ((Switch) i02Var4.f).c(!tL_authorization.encrypted_requests_disabled, false);
                            int i15 = svb.i6;
                            kg0 f03 = svb.f0(svb.x0(null, i15, false), 7, -1);
                            mwb M4 = qwb.M(i15);
                            i02Var4.setBackground(f03);
                            qwb.j(i02Var4, f03, null, M4, null);
                            i02Var4.setOnClickListener(new hga(kgaVar, i02Var4, tL_authorization));
                            i02Var.b = true;
                            ((TextView) i02Var4.e).setText(fg6.M0(2131754707, null));
                            linearLayout2.addView(i02Var4);
                            i02Var = i02Var4;
                        }
                        if (tL_authorization.api_id != 22) {
                            i02 i02Var5 = new i02(parentActivity, true);
                            ((TextView) i02Var5.d).setText(fg6.M0(2131754710, null));
                            Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                            View view5 = i02Var5.c;
                            qwb.x((ImageView) view5, mutate5, i4, null, mode);
                            ((ImageView) view5).setImageDrawable(mutate5);
                            ((Switch) i02Var5.f).c(!tL_authorization.call_requests_disabled, false);
                            int i16 = svb.i6;
                            kg0 f04 = svb.f0(svb.x0(null, i16, false), 7, -1);
                            mwb M5 = qwb.M(i16);
                            i02Var5.setBackground(f04);
                            qwb.j(i02Var5, f04, null, M5, null);
                            i02Var5.setOnClickListener(new iga(kgaVar, i02Var5, tL_authorization));
                            i02Var.b = true;
                            ((TextView) i02Var5.e).setText(fg6.M0(2131754709, null));
                            linearLayout2.addView(i02Var5);
                        }
                        if (!z) {
                            TextView textView5 = new TextView(parentActivity);
                            textView5.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                            textView5.setGravity(17);
                            textView5.setTextSize(1, 14.0f);
                            textView5.setTypeface(ul.o());
                            textView5.setText(fg6.M0(2131743800, null));
                            qwb.X(textView5, svb.Hi, null);
                            int M6 = ul.M(24.0f);
                            int i17 = svb.ka;
                            int x0 = svb.x0(null, i17, false);
                            int i18 = svb.d6;
                            int o = qo2.o(svb.x0(null, i18, false), yt7.E1);
                            kg0 i0 = svb.i0(M6, M6, M6, M6, x0, o, o);
                            mwb M7 = qwb.M(i17);
                            mwb g = qwb.g(i18, yt7.E1);
                            textView5.setBackground(i0);
                            qwb.j(textView5, i0, M7, g, null);
                            linearLayout2.addView(textView5, n0f.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                            textView5.setOnClickListener(new jga(kgaVar, zhaVar, tL_authorization, this));
                        }
                        ScrollView scrollView = new ScrollView(parentActivity);
                        scrollView.addView(linearLayout2);
                        kgaVar.N = scrollView;
                        kgaVar.show();
                    }
                    if (lowerCase.contains("ubuntu")) {
                        i3 = svb.T7;
                        i2 = R.raw.ubuntu_30;
                    } else if (lowerCase.contains("linux")) {
                        i3 = svb.T7;
                        i2 = R.raw.linux_30;
                    } else if (lowerCase.contains("ios")) {
                        i2 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                        i3 = svb.T7;
                    } else {
                        if (lowerCase.contains("windows")) {
                            i3 = svb.S7;
                        } else if (lowerCase.contains("macos")) {
                            i3 = svb.S7;
                            i2 = R.raw.mac_30;
                        } else if (lowerCase.contains("android")) {
                            i3 = svb.R7;
                            i2 = R.raw.android_30;
                        } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                            i3 = svb.S7;
                        } else {
                            i3 = svb.U7;
                        }
                        i2 = R.raw.windows_30;
                    }
                }
                i2 = R.raw.chrome_30;
            }
            z2 = true;
            ShapeDrawable K2 = svb.K(ul.M(42.0f), svb.x0(null, i3, false));
            mwb M8 = qwb.M(i3);
            g99Var.setBackground(K2);
            qwb.j(g99Var, K2, M8, null, null);
            if (z2) {
            }
            i02Var = new i02(parentActivity, false);
            StringBuilder sb22 = new StringBuilder();
            sb22.append(tL_authorization.app_name);
            sb22.append(" ");
            sb22.append(tL_authorization.app_version);
            ((TextView) i02Var.d).setText(sb22);
            Drawable mutate6 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view6 = i02Var.c;
            i4 = svb.m6;
            mode = PorterDuff.Mode.SRC_IN;
            qwb.x((ImageView) view6, mutate6, i4, null, mode);
            ((ImageView) view6).setImageDrawable(mutate6);
            ((TextView) i02Var.e).setText(fg6.M0(2131754207, null));
            linearLayout2.addView(i02Var);
            if (tL_authorization.country.length() != 0) {
            }
            if (tL_authorization.ip.length() == 0) {
            }
            i5 = tL_authorization.api_id;
            if (i5 != 2040) {
                i02 i02Var42 = new i02(parentActivity, z3);
                ((TextView) i02Var42.d).setText(fg6.M0(2131754708, null));
                Drawable mutate42 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                View view42 = i02Var42.c;
                qwb.x((ImageView) view42, mutate42, i4, null, mode);
                ((ImageView) view42).setImageDrawable(mutate42);
                ((Switch) i02Var42.f).c(!tL_authorization.encrypted_requests_disabled, false);
                int i152 = svb.i6;
                kg0 f032 = svb.f0(svb.x0(null, i152, false), 7, -1);
                mwb M42 = qwb.M(i152);
                i02Var42.setBackground(f032);
                qwb.j(i02Var42, f032, null, M42, null);
                i02Var42.setOnClickListener(new hga(kgaVar, i02Var42, tL_authorization));
                i02Var.b = true;
                ((TextView) i02Var42.e).setText(fg6.M0(2131754707, null));
                linearLayout2.addView(i02Var42);
                i02Var = i02Var42;
            }
            if (tL_authorization.api_id != 22) {
            }
            if (!z) {
            }
            ScrollView scrollView2 = new ScrollView(parentActivity);
            scrollView2.addView(linearLayout2);
            kgaVar.N = scrollView2;
            kgaVar.show();
        }
    }

    public final /* synthetic */ void m0() {
        c51.a(this.currentAccount).b();
    }

    public final /* synthetic */ void n0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
            updateconnectedbot.bot = qh7.s1(this.currentAccount).o1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            updateconnectedbot.deleted = true;
            updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateconnectedbot, new tha(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new tha(this, b));
    }

    public final /* synthetic */ void o0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            TL_account.webAuthorizations webauthorizations = (TL_account.webAuthorizations) tLObject;
            qh7.s1(this.currentAccount).k4(webauthorizations.users, false);
            arrayList.addAll(webauthorizations.authorizations);
            r0();
        }
        cia ciaVar = this.a;
        if (ciaVar != null) {
            ciaVar.f();
        }
        nu8 nu8Var = this.Y;
        if (nu8Var != null) {
            nu8Var.a();
        }
        int i = this.V;
        if (i > 0) {
            int i2 = i - 1;
            this.V = i2;
            if (i2 > 0) {
                ul.f3(new uha(this, z, (byte) 0), 2500L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        yha yhaVar = this.r;
        if (yhaVar != null) {
            yhaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        r0();
        byte b = 0;
        p0(false);
        if (!this.w) {
            c51.a(this.currentAccount).c(new rha(this, b));
        }
        yt7.f(this.currentAccount).b(this, yt7.w0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.w0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        yha yhaVar = this.r;
        if (yhaVar != null) {
            yhaVar.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        yha yhaVar = this.r;
        if (yhaVar != null) {
            yhaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            rb1.j0(getParentActivity(), 2, new bia(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = ul.U2(fg6.M0(2131746178, null));
        alertDialog$Builder.j(fg6.M0(2131746975, null), new wha(this, b));
        alertDialog$Builder.g(fg6.M0(2131751730, null), null);
        int i2 = svb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, svb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        cia ciaVar = this.a;
        if (ciaVar != null) {
            ciaVar.f();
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
            if (childAt instanceof dia) {
                ((dia) childAt).b.invalidate();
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
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getWebAuthorizations(), new RequestDelegate(this) { // from class: xha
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
                            ul.e3(new Runnable() { // from class: sha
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
                                                nu8 nu8Var = sessionsActivity2.Y;
                                                if (nu8Var != null) {
                                                    nu8Var.a();
                                                }
                                            }
                                            cia ciaVar = sessionsActivity2.a;
                                            if (ciaVar != null) {
                                                ciaVar.f();
                                            }
                                            nu8 nu8Var2 = sessionsActivity2.Y;
                                            if (nu8Var2 != null) {
                                                nu8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.V = i3;
                                                if (i3 > 0) {
                                                    ul.f3(new uha(sessionsActivity2, z3, (byte) 1), 2500L);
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
                            ul.e3(new Runnable() { // from class: sha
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
                                                nu8 nu8Var = sessionsActivity22.Y;
                                                if (nu8Var != null) {
                                                    nu8Var.a();
                                                }
                                            }
                                            cia ciaVar = sessionsActivity22.a;
                                            if (ciaVar != null) {
                                                ciaVar.f();
                                            }
                                            nu8 nu8Var2 = sessionsActivity22.Y;
                                            if (nu8Var2 != null) {
                                                nu8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.V = i3;
                                                if (i3 > 0) {
                                                    ul.f3(new uha(sessionsActivity22, z32, (byte) 1), 2500L);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getAuthorizations(), new RequestDelegate(this) { // from class: xha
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
                        ul.e3(new Runnable() { // from class: sha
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
                                            nu8 nu8Var = sessionsActivity22.Y;
                                            if (nu8Var != null) {
                                                nu8Var.a();
                                            }
                                        }
                                        cia ciaVar = sessionsActivity22.a;
                                        if (ciaVar != null) {
                                            ciaVar.f();
                                        }
                                        nu8 nu8Var2 = sessionsActivity22.Y;
                                        if (nu8Var2 != null) {
                                            nu8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                ul.f3(new uha(sessionsActivity22, z32, (byte) 1), 2500L);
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
                        ul.e3(new Runnable() { // from class: sha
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
                                            nu8 nu8Var = sessionsActivity22.Y;
                                            if (nu8Var != null) {
                                                nu8Var.a();
                                            }
                                        }
                                        cia ciaVar = sessionsActivity22.a;
                                        if (ciaVar != null) {
                                            ciaVar.f();
                                        }
                                        nu8 nu8Var2 = sessionsActivity22.Y;
                                        if (nu8Var2 != null) {
                                            nu8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                ul.f3(new uha(sessionsActivity22, z32, (byte) 1), 2500L);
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
        if (!this.w && getMessagesController().n4.U0.f) {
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
