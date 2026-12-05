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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements nt7 {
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
    public hu8 Y;
    public rha a;
    public y2a b;
    public f54 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public nha r;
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
        hashSet.add(Integer.valueOf(lvb.yj));
        hashSet.add(Integer.valueOf(lvb.p7));
        hashSet.add(Integer.valueOf(lvb.wj));
        hashSet.add(Integer.valueOf(lvb.A6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new vn4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        nsa nsaVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            nsaVar.setTitle(ag6.M0(2131742410, null));
        } else {
            nsaVar.setTitle(ag6.M0(2131751412, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 13));
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new rha(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        f54 f54Var = new f54(context, null);
        this.c = f54Var;
        f54Var.b();
        y2a y2aVar = new y2a((byte) 2, context, this);
        this.b = y2aVar;
        y2aVar.x1();
        this.b.setLayoutManager(new ms((byte) 16, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        y2a y2aVar2 = this.b;
        y2aVar2.X1 = true;
        y2aVar2.Y1 = false;
        frameLayout.addView(y2aVar2, j0f.c(-1.0f, -1));
        frameLayout.addView(this.c, j0f.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        this.b.setItemAnimator(yd3Var);
        this.b.setOnItemClickListener(new la9(this, (byte) 7));
        if (!z) {
            nha nhaVar = new nha(this, context);
            this.r = nhaVar;
            frameLayout.addView(nhaVar, j0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        r0();
        return this.fragmentView;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.w0) {
            p0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.b, 16, new Class[]{bub.class, pj5.class, aga.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        arrayList.add(new lwb(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h6));
        int i = lvb.p7;
        arrayList.add(new lwb(this.b, 262148, new Class[]{bub.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.b, 262148, new Class[]{bub.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.q6));
        arrayList.add(new lwb(this.b, 262144, new Class[]{aga.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (kwb) null, lvb.I6));
        arrayList.add(new lwb(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (kwb) null, i));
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new iha(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWebAuthorizations(), new iha(this, (byte) 3));
        }
    }

    public final void k0(int i, boolean[] zArr) {
        TLRPC.TL_authorization tL_authorization;
        if (getParentActivity() != null) {
            qd qdVar = new qd(3, null, getParentActivity());
            qdVar.j0 = false;
            qdVar.show();
            int i2 = this.K;
            ArrayList arrayList = this.d;
            if (this.w) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList.get(i - i2);
                TL_account.resetWebAuthorization resetwebauthorization = new TL_account.resetWebAuthorization();
                resetwebauthorization.hash = tL_webAuthorization.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetwebauthorization, new du8(this, qdVar, tL_webAuthorization, (byte) 13));
                if (zArr[0]) {
                    kh7.s1(this.currentAccount).u(tL_webAuthorization.bot_id);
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetauthorization, new du8(this, qdVar, tL_authorization, (byte) 12));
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
        d02 d02Var;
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
                String M02 = ag6.M0(2131745225, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M02;
                String[] strArr = {ag6.G(1, "Weeks", new Object[0]), ag6.G(3, "Months", new Object[0]), ag6.G(6, "Months", new Object[0]), ag6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i8 = 0;
                while (i8 < 4) {
                    c99 c99Var = new c99(getParentActivity(), null);
                    c99Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                    c99Var.setTag(Integer.valueOf(i8));
                    c99Var.a(lvb.w0(null, lvb.g7, false), lvb.w0(null, lvb.E5, false));
                    c99Var.b(strArr[i8], i7 == i8);
                    linearLayout.addView(c99Var);
                    c99Var.setBackground(lvb.f0(lvb.w0(null, lvb.i6, false), 2, -1));
                    c99Var.setOnClickListener(new o39(this, alertDialog$Builder, b));
                    i8++;
                }
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                showDialog(qdVar);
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
                    qd qdVar2 = alertDialog$Builder2.a;
                    if (z4) {
                        qdVar2.U = ag6.M0(2131754047, null);
                        qdVar2.S = ag6.M0(2131743793, null);
                        M0 = ag6.M0(2131751348, null);
                    } else {
                        qdVar2.U = ag6.M0(2131754057, null);
                        qdVar2.S = ag6.M0(2131754056, null);
                        M0 = ag6.M0(2131743803, null);
                    }
                    alertDialog$Builder2.j(M0, new lha(this, (byte) 1));
                    alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                    showDialog(qdVar2);
                    TextView textView = (TextView) qdVar2.c(-1);
                    if (textView != null) {
                        jwb.X(textView, lvb.q7, null);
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
                    TLRPC.User X1 = kh7.s1(this.currentAccount).X1(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                    if (X1 != null) {
                        String p = bjc.p(X1);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) bjc.r(X1));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new vfc(a10.i("https://t.me/", p), (cub) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                rj.f0(getParentActivity(), ag6.M0(2131754056, null), ag6.M0(2131754057, null), ag6.V(null, null, 2131754256, spannableStringBuilder), ag6.M0(2131743803, null), new gha(this, (byte) 1), this.resourceProvider, false);
                return;
            }
            return;
        }
        if (i >= this.M && i < this.N) {
            if (getParentActivity() == null || (arrayList = this.f) == null || arrayList.isEmpty()) {
                return;
            }
            int i11 = i - this.M;
            new th2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i11), new yi7((Object) this, i11, (byte) 20), this.resourceProvider).show();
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
            qd qdVar3 = alertDialog$Builder3.a;
            if (z4) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList4.get(i - this.K);
                qdVar3.U = ag6.a0("TerminateWebSessionText", null, 2131743795, tL_webAuthorization.domain);
                qdVar3.S = ag6.M0(2131743794, null);
                CharSequence M03 = ag6.M0(2131751348, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User X12 = kh7.s1(this.currentAccount).X1(Long.valueOf(tL_webAuthorization.bot_id));
                String k = X12 != null ? bjc.k(X12, true) : "";
                ii2 ii2Var = new ii2(getParentActivity(), 1);
                ii2Var.setBackgroundDrawable(lvb.L0(false));
                ii2Var.e(ag6.a0("TerminateWebSessionStop", null, 2131743796, k), "", false, false, false);
                ii2Var.setPadding(ag6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, ag6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                frameLayout.addView(ii2Var, j0f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ii2Var.setOnClickListener(new le(zArr, b));
                qdVar3.H = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                qdVar3.U = ag6.M0(2131743798, null);
                qdVar3.S = ag6.M0(2131754058, null);
                charSequence = ag6.M0(2131743803, null);
            }
            alertDialog$Builder3.j(charSequence, new kf(this, i, zArr, b2));
            alertDialog$Builder3.g(ag6.M0(2131752562, null), null);
            showDialog(qdVar3);
            TextView textView2 = (TextView) qdVar3.c(-1);
            if (textView2 != null) {
                jwb.X(textView2, lvb.q7, null);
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
            oha ohaVar = new oha(this);
            zfa zfaVar = new zfa(getParentActivity(), false);
            zfaVar.Q0 = true;
            Activity parentActivity = getParentActivity();
            zfaVar.h1 = tL_authorization;
            zfaVar.i1 = this;
            zfaVar.F();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
            x89 x89Var = new x89(parentActivity);
            zfaVar.j1 = x89Var;
            x89Var.setOnClickListener(new rfa(zfaVar));
            x89Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(x89Var, j0f.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            zt2.s(textView3, 2, 20.0f);
            jwb.X(textView3, lvb.G6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, j0f.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            jwb.X(textView4, lvb.y6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, j0f.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((tL_authorization.flags & 1) != 0 ? ag6.M0(2131747500, null) : ag6.x(tL_authorization.date_active, true));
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
                i3 = lvb.U7;
                i2 = R.raw.safari_30;
            } else if (lowerCase2.contains("edge")) {
                i3 = lvb.U7;
                i2 = R.raw.edge_30;
            } else {
                if (lowerCase2.contains("chrome")) {
                    i3 = lvb.U7;
                } else if (lowerCase2.contains("firefox")) {
                    i3 = lvb.O7;
                    i2 = R.raw.firefox_30;
                } else {
                    if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                        i2 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                        i3 = lvb.U7;
                        z2 = false;
                        ShapeDrawable K = lvb.K(pl.M(42.0f), lvb.w0(null, i3, false));
                        fwb M = jwb.M(i3);
                        x89Var.setBackground(K);
                        jwb.j(x89Var, K, M, null, null);
                        if (z2) {
                            x89Var.setImageDrawable(zfaVar.getContext().getDrawable(i2));
                        } else {
                            x89Var.f(i2, 50, 50, new int[]{0, lvb.w0(null, i3, false)});
                        }
                        d02Var = new d02(parentActivity, false);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(tL_authorization.app_name);
                        sb2.append(" ");
                        sb2.append(tL_authorization.app_version);
                        ((TextView) d02Var.d).setText(sb2);
                        Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                        View view = d02Var.c;
                        i4 = lvb.m6;
                        mode = PorterDuff.Mode.SRC_IN;
                        jwb.x((ImageView) view, mutate, i4, null, mode);
                        ((ImageView) view).setImageDrawable(mutate);
                        ((TextView) d02Var.e).setText(ag6.M0(2131754207, null));
                        linearLayout2.addView(d02Var);
                        if (tL_authorization.country.length() != 0) {
                            d02 d02Var2 = new d02(parentActivity, false);
                            ((TextView) d02Var2.d).setText(tL_authorization.country);
                            Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                            View view2 = d02Var2.c;
                            jwb.x((ImageView) view2, mutate2, i4, null, mode);
                            ((ImageView) view2).setImageDrawable(mutate2);
                            ((TextView) d02Var2.e).setText(ag6.M0(2131748500, null));
                            d02Var2.setOnClickListener(new sfa(zfaVar, tL_authorization));
                            d02Var2.setOnLongClickListener(new tfa(zfaVar, tL_authorization));
                            int i13 = lvb.i6;
                            fg0 f0 = lvb.f0(lvb.w0(null, i13, false), 2, -1);
                            fwb M2 = jwb.M(i13);
                            d02Var2.setBackground(f0);
                            jwb.j(d02Var2, f0, null, M2, null);
                            linearLayout2.addView(d02Var2);
                            d02Var.b = true;
                            d02Var = d02Var2;
                        }
                        if (tL_authorization.ip.length() == 0) {
                            d02 d02Var3 = new d02(parentActivity, false);
                            ((TextView) d02Var3.d).setText(tL_authorization.ip);
                            Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                            View view3 = d02Var3.c;
                            jwb.x((ImageView) view3, mutate3, i4, null, mode);
                            ((ImageView) view3).setImageDrawable(mutate3);
                            ((TextView) d02Var3.e).setText(ag6.M0(2131748848, null));
                            d02Var3.setOnClickListener(new ufa(zfaVar, tL_authorization));
                            d02Var3.setOnLongClickListener(new vfa(zfaVar, tL_authorization));
                            int i14 = lvb.i6;
                            fg0 f02 = lvb.f0(lvb.w0(null, i14, false), 2, -1);
                            fwb M3 = jwb.M(i14);
                            d02Var3.setBackground(f02);
                            jwb.j(d02Var3, f02, null, M3, null);
                            linearLayout2.addView(d02Var3);
                            z3 = true;
                            d02Var.b = true;
                            d02Var = d02Var3;
                        } else {
                            z3 = true;
                        }
                        i5 = tL_authorization.api_id;
                        if (i5 != 2040 && i5 != 2496) {
                            d02 d02Var4 = new d02(parentActivity, z3);
                            ((TextView) d02Var4.d).setText(ag6.M0(2131754708, null));
                            Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                            View view4 = d02Var4.c;
                            jwb.x((ImageView) view4, mutate4, i4, null, mode);
                            ((ImageView) view4).setImageDrawable(mutate4);
                            ((Switch) d02Var4.f).c(!tL_authorization.encrypted_requests_disabled, false);
                            int i15 = lvb.i6;
                            fg0 f03 = lvb.f0(lvb.w0(null, i15, false), 7, -1);
                            fwb M4 = jwb.M(i15);
                            d02Var4.setBackground(f03);
                            jwb.j(d02Var4, f03, null, M4, null);
                            d02Var4.setOnClickListener(new wfa(zfaVar, d02Var4, tL_authorization));
                            d02Var.b = true;
                            ((TextView) d02Var4.e).setText(ag6.M0(2131754707, null));
                            linearLayout2.addView(d02Var4);
                            d02Var = d02Var4;
                        }
                        if (tL_authorization.api_id != 22) {
                            d02 d02Var5 = new d02(parentActivity, true);
                            ((TextView) d02Var5.d).setText(ag6.M0(2131754710, null));
                            Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                            View view5 = d02Var5.c;
                            jwb.x((ImageView) view5, mutate5, i4, null, mode);
                            ((ImageView) view5).setImageDrawable(mutate5);
                            ((Switch) d02Var5.f).c(!tL_authorization.call_requests_disabled, false);
                            int i16 = lvb.i6;
                            fg0 f04 = lvb.f0(lvb.w0(null, i16, false), 7, -1);
                            fwb M5 = jwb.M(i16);
                            d02Var5.setBackground(f04);
                            jwb.j(d02Var5, f04, null, M5, null);
                            d02Var5.setOnClickListener(new xfa(zfaVar, d02Var5, tL_authorization));
                            d02Var.b = true;
                            ((TextView) d02Var5.e).setText(ag6.M0(2131754709, null));
                            linearLayout2.addView(d02Var5);
                        }
                        if (!z) {
                            TextView textView5 = new TextView(parentActivity);
                            textView5.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                            textView5.setGravity(17);
                            textView5.setTextSize(1, 14.0f);
                            textView5.setTypeface(pl.o());
                            textView5.setText(ag6.M0(2131743799, null));
                            jwb.X(textView5, lvb.Ji, null);
                            int M6 = pl.M(24.0f);
                            int i17 = lvb.ka;
                            int w0 = lvb.w0(null, i17, false);
                            int i18 = lvb.d6;
                            int o = mo2.o(lvb.w0(null, i18, false), rt7.E1);
                            fg0 i0 = lvb.i0(M6, M6, M6, M6, w0, o, o);
                            fwb M7 = jwb.M(i17);
                            fwb g = jwb.g(i18, rt7.E1);
                            textView5.setBackground(i0);
                            jwb.j(textView5, i0, M7, g, null);
                            linearLayout2.addView(textView5, j0f.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                            textView5.setOnClickListener(new yfa(zfaVar, ohaVar, tL_authorization, this));
                        }
                        ScrollView scrollView = new ScrollView(parentActivity);
                        scrollView.addView(linearLayout2);
                        zfaVar.N = scrollView;
                        zfaVar.show();
                    }
                    if (lowerCase.contains("ubuntu")) {
                        i3 = lvb.T7;
                        i2 = R.raw.ubuntu_30;
                    } else if (lowerCase.contains("linux")) {
                        i3 = lvb.T7;
                        i2 = R.raw.linux_30;
                    } else if (lowerCase.contains("ios")) {
                        i2 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                        i3 = lvb.T7;
                    } else {
                        if (lowerCase.contains("windows")) {
                            i3 = lvb.S7;
                        } else if (lowerCase.contains("macos")) {
                            i3 = lvb.S7;
                            i2 = R.raw.mac_30;
                        } else if (lowerCase.contains("android")) {
                            i3 = lvb.R7;
                            i2 = R.raw.android_30;
                        } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                            i3 = lvb.S7;
                        } else {
                            i3 = lvb.U7;
                        }
                        i2 = R.raw.windows_30;
                    }
                }
                i2 = R.raw.chrome_30;
            }
            z2 = true;
            ShapeDrawable K2 = lvb.K(pl.M(42.0f), lvb.w0(null, i3, false));
            fwb M8 = jwb.M(i3);
            x89Var.setBackground(K2);
            jwb.j(x89Var, K2, M8, null, null);
            if (z2) {
            }
            d02Var = new d02(parentActivity, false);
            StringBuilder sb22 = new StringBuilder();
            sb22.append(tL_authorization.app_name);
            sb22.append(" ");
            sb22.append(tL_authorization.app_version);
            ((TextView) d02Var.d).setText(sb22);
            Drawable mutate6 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view6 = d02Var.c;
            i4 = lvb.m6;
            mode = PorterDuff.Mode.SRC_IN;
            jwb.x((ImageView) view6, mutate6, i4, null, mode);
            ((ImageView) view6).setImageDrawable(mutate6);
            ((TextView) d02Var.e).setText(ag6.M0(2131754207, null));
            linearLayout2.addView(d02Var);
            if (tL_authorization.country.length() != 0) {
            }
            if (tL_authorization.ip.length() == 0) {
            }
            i5 = tL_authorization.api_id;
            if (i5 != 2040) {
                d02 d02Var42 = new d02(parentActivity, z3);
                ((TextView) d02Var42.d).setText(ag6.M0(2131754708, null));
                Drawable mutate42 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                View view42 = d02Var42.c;
                jwb.x((ImageView) view42, mutate42, i4, null, mode);
                ((ImageView) view42).setImageDrawable(mutate42);
                ((Switch) d02Var42.f).c(!tL_authorization.encrypted_requests_disabled, false);
                int i152 = lvb.i6;
                fg0 f032 = lvb.f0(lvb.w0(null, i152, false), 7, -1);
                fwb M42 = jwb.M(i152);
                d02Var42.setBackground(f032);
                jwb.j(d02Var42, f032, null, M42, null);
                d02Var42.setOnClickListener(new wfa(zfaVar, d02Var42, tL_authorization));
                d02Var.b = true;
                ((TextView) d02Var42.e).setText(ag6.M0(2131754707, null));
                linearLayout2.addView(d02Var42);
                d02Var = d02Var42;
            }
            if (tL_authorization.api_id != 22) {
            }
            if (!z) {
            }
            ScrollView scrollView2 = new ScrollView(parentActivity);
            scrollView2.addView(linearLayout2);
            zfaVar.N = scrollView2;
            zfaVar.show();
        }
    }

    public final /* synthetic */ void m0() {
        x41.a(this.currentAccount).b();
    }

    public final /* synthetic */ void n0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
            updateconnectedbot.bot = kh7.s1(this.currentAccount).o1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            updateconnectedbot.deleted = true;
            updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateconnectedbot, new iha(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new iha(this, b));
    }

    public final /* synthetic */ void o0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            TL_account.webAuthorizations webauthorizations = (TL_account.webAuthorizations) tLObject;
            kh7.s1(this.currentAccount).k4(webauthorizations.users, false);
            arrayList.addAll(webauthorizations.authorizations);
            r0();
        }
        rha rhaVar = this.a;
        if (rhaVar != null) {
            rhaVar.f();
        }
        hu8 hu8Var = this.Y;
        if (hu8Var != null) {
            hu8Var.a();
        }
        int i = this.V;
        if (i > 0) {
            int i2 = i - 1;
            this.V = i2;
            if (i2 > 0) {
                pl.f3(new jha(this, z, (byte) 0), 2500L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        nha nhaVar = this.r;
        if (nhaVar != null) {
            nhaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        r0();
        byte b = 0;
        p0(false);
        if (!this.w) {
            x41.a(this.currentAccount).c(new gha(this, b));
        }
        rt7.f(this.currentAccount).b(this, rt7.w0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, rt7.w0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        nha nhaVar = this.r;
        if (nhaVar != null) {
            nhaVar.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        nha nhaVar = this.r;
        if (nhaVar != null) {
            nhaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            mb1.j0(getParentActivity(), 2, new qha(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = pl.U2(ag6.M0(2131746177, null));
        alertDialog$Builder.j(ag6.M0(2131746974, null), new lha(this, b));
        alertDialog$Builder.g(ag6.M0(2131751729, null), null);
        int i2 = lvb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, lvb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        rha rhaVar = this.a;
        if (rhaVar != null) {
            rhaVar.f();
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
            if (childAt instanceof sha) {
                ((sha) childAt).b.invalidate();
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
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getWebAuthorizations(), new RequestDelegate(this) { // from class: mha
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
                            pl.e3(new Runnable() { // from class: hha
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
                                                hu8 hu8Var = sessionsActivity2.Y;
                                                if (hu8Var != null) {
                                                    hu8Var.a();
                                                }
                                            }
                                            rha rhaVar = sessionsActivity2.a;
                                            if (rhaVar != null) {
                                                rhaVar.f();
                                            }
                                            hu8 hu8Var2 = sessionsActivity2.Y;
                                            if (hu8Var2 != null) {
                                                hu8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.V = i3;
                                                if (i3 > 0) {
                                                    pl.f3(new jha(sessionsActivity2, z3, (byte) 1), 2500L);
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
                            pl.e3(new Runnable() { // from class: hha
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
                                                hu8 hu8Var = sessionsActivity22.Y;
                                                if (hu8Var != null) {
                                                    hu8Var.a();
                                                }
                                            }
                                            rha rhaVar = sessionsActivity22.a;
                                            if (rhaVar != null) {
                                                rhaVar.f();
                                            }
                                            hu8 hu8Var2 = sessionsActivity22.Y;
                                            if (hu8Var2 != null) {
                                                hu8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.V = i3;
                                                if (i3 > 0) {
                                                    pl.f3(new jha(sessionsActivity22, z32, (byte) 1), 2500L);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getAuthorizations(), new RequestDelegate(this) { // from class: mha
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
                        pl.e3(new Runnable() { // from class: hha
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
                                            hu8 hu8Var = sessionsActivity22.Y;
                                            if (hu8Var != null) {
                                                hu8Var.a();
                                            }
                                        }
                                        rha rhaVar = sessionsActivity22.a;
                                        if (rhaVar != null) {
                                            rhaVar.f();
                                        }
                                        hu8 hu8Var2 = sessionsActivity22.Y;
                                        if (hu8Var2 != null) {
                                            hu8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                pl.f3(new jha(sessionsActivity22, z32, (byte) 1), 2500L);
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
                        pl.e3(new Runnable() { // from class: hha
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
                                            hu8 hu8Var = sessionsActivity22.Y;
                                            if (hu8Var != null) {
                                                hu8Var.a();
                                            }
                                        }
                                        rha rhaVar = sessionsActivity22.a;
                                        if (rhaVar != null) {
                                            rhaVar.f();
                                        }
                                        hu8 hu8Var2 = sessionsActivity22.Y;
                                        if (hu8Var2 != null) {
                                            hu8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                pl.f3(new jha(sessionsActivity22, z32, (byte) 1), 2500L);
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
