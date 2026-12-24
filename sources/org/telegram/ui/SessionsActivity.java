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
import org.telegram.tlgen.TLMethod_account_getAuthorizations;
import org.telegram.tlgen.TLMethod_account_getWebAuthorizations;
import org.telegram.tlgen.TLMethod_account_resetAuthorization;
import org.telegram.tlgen.TLMethod_account_resetWebAuthorization;
import org.telegram.tlgen.TLMethod_account_resetWebAuthorizations;
import org.telegram.tlgen.TLMethod_account_updateConnectedBot;
import org.telegram.tlgen.TLMethod_auth_resetAuthorizations;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements f38 {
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
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public uta a;
    public boolean a0;
    public bea b;
    public u49 b0;
    public ca4 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public pta r;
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
        this.Y = 0;
        this.w = i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.qj));
        hashSet.add(Integer.valueOf(l8c.j7));
        hashSet.add(Integer.valueOf(l8c.oj));
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new pt4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        v4b v4bVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            v4bVar.setTitle(xo6.M0(2131742254, null));
        } else {
            v4bVar.setTitle(xo6.M0(2131751378, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 14));
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new uta(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ca4 ca4Var = new ca4(context, null);
        this.c = ca4Var;
        ca4Var.b();
        bea beaVar = new bea((byte) 3, context, this);
        this.b = beaVar;
        beaVar.z1();
        this.b.setLayoutManager(new au((byte) 16, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        bea beaVar2 = this.b;
        beaVar2.a2 = true;
        beaVar2.b2 = false;
        frameLayout.addView(beaVar2, mgf.c(-1.0f, -1));
        frameLayout.addView(this.c, mgf.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93.h);
        th3Var.C = false;
        this.b.setItemAnimator(th3Var);
        this.b.setOnItemClickListener(new ng9(this, (byte) 9));
        if (!z) {
            pta ptaVar = new pta(this, context);
            this.r = ptaVar;
            frameLayout.addView(ptaVar, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        z0();
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.w0) {
            x0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.b, 16, new Class[]{b7c.class, xr5.class, csa.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b6));
        int i = l8c.j7;
        arrayList.add(new p9c(this.b, 262148, new Class[]{b7c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.b, 262148, new Class[]{b7c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.k6));
        arrayList.add(new p9c(this.b, 262144, new Class[]{csa.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (o9c) null, l8c.C6));
        arrayList.add(new p9c(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (o9c) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        pta ptaVar = this.r;
        if (ptaVar != null) {
            ptaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        byte b = 0;
        x0(false);
        if (!this.w) {
            y61.a(this.currentAccount).c(new ita(this, b));
        }
        j38.f(this.currentAccount).b(this, j38.w0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, j38.w0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        pta ptaVar = this.r;
        if (ptaVar != null) {
            ptaVar.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        pta ptaVar = this.r;
        if (ptaVar != null) {
            ptaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            pd1.q0(getParentActivity(), 2, new tta(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = cn.W2(xo6.M0(2131746064, null));
        alertDialog$Builder.j(xo6.M0(2131746862, null), new nta(this, b));
        alertDialog$Builder.g(xo6.M0(2131751695, null), null);
        int i2 = l8c.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, l8c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        uta utaVar = this.a;
        if (utaVar != null) {
            utaVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z || z2) {
            return;
        }
        this.a0 = true;
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            if (childAt instanceof vta) {
                ((vta) childAt).b.invalidate();
            }
        }
    }

    public final int p0() {
        ArrayList arrayList = this.d;
        if (arrayList.size() == 0 && this.n) {
            return 0;
        }
        return arrayList.size() + (!this.w ? 1 : 0);
    }

    public final /* synthetic */ void q0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_auth_resetAuthorizations(), new kta(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_resetWebAuthorizations(), new kta(this, (byte) 3));
        }
    }

    public final void r0(int i, boolean[] zArr) {
        TLRPC.TL_authorization tL_authorization;
        if (getParentActivity() != null) {
            ef efVar = new ef(3, null, getParentActivity());
            efVar.m0 = false;
            efVar.show();
            int i2 = this.N;
            ArrayList arrayList = this.d;
            if (this.w) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList.get(i - i2);
                TLMethod_account_resetWebAuthorization tLMethod_account_resetWebAuthorization = new TLMethod_account_resetWebAuthorization();
                tLMethod_account_resetWebAuthorization.hash = tL_webAuthorization.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_resetWebAuthorization, new zi8((Object) this, (Object) efVar, (Object) tL_webAuthorization, (byte) 17));
                if (zArr[0]) {
                    pq7.v1(this.currentAccount).u(tL_webAuthorization.bot_id);
                    return;
                }
                return;
            }
            if (i < i2 || i >= this.O) {
                tL_authorization = (TLRPC.TL_authorization) this.e.get(i - this.J);
            } else {
                tL_authorization = (TLRPC.TL_authorization) arrayList.get(i - i2);
            }
            TLMethod_account_resetAuthorization tLMethod_account_resetAuthorization = new TLMethod_account_resetAuthorization();
            tLMethod_account_resetAuthorization.hash = tL_authorization.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_resetAuthorization, new zi8((Object) this, (Object) efVar, (Object) tL_authorization, (byte) 16));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(int i) {
        CharSequence charSequence;
        TLRPC.TL_authorization tL_authorization;
        boolean z;
        String str;
        int i2;
        int i3;
        boolean z2;
        h22 h22Var;
        int i4;
        PorterDuff.Mode mode;
        boolean z3;
        int i5;
        ArrayList arrayList;
        String M0;
        float f = 4.0f;
        byte b = 1;
        if (i == this.ttlRow) {
            if (getParentActivity() != null) {
                int i6 = this.s;
                int i7 = i6 <= 7 ? 0 : i6 <= 93 ? 1 : i6 <= 183 ? 2 : 3;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M02 = xo6.M0(2131745106, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M02;
                String[] strArr = {xo6.G(1, "Weeks", new Object[0]), xo6.G(3, "Months", new Object[0]), xo6.G(6, "Months", new Object[0]), xo6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i8 = 0;
                while (i8 < 4) {
                    dk9 dk9Var = new dk9(getParentActivity(), null);
                    float f2 = f;
                    dk9Var.setPadding(cn.M(f), 0, cn.M(f2), 0);
                    dk9Var.setTag(Integer.valueOf(i8));
                    dk9Var.a(l8c.v0(null, l8c.a7, false), l8c.v0(null, l8c.y5, false));
                    dk9Var.b(strArr[i8], i7 == i8);
                    linearLayout.addView(dk9Var);
                    dk9Var.setBackground(l8c.d0(l8c.v0(null, l8c.c6, false), 2, -1));
                    dk9Var.setOnClickListener(new s69(this, alertDialog$Builder, (byte) 14));
                    i8++;
                    f = f2;
                }
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                showDialog(efVar);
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
                    ef efVar2 = alertDialog$Builder2.a;
                    if (z4) {
                        efVar2.X = xo6.M0(2131754015, null);
                        efVar2.V = xo6.M0(2131743645, null);
                        M0 = xo6.M0(2131751314, null);
                    } else {
                        efVar2.X = xo6.M0(2131754025, null);
                        efVar2.V = xo6.M0(2131754024, null);
                        M0 = xo6.M0(2131743655, null);
                    }
                    alertDialog$Builder2.j(M0, new nta(this, b));
                    alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                    showDialog(efVar2);
                    TextView textView = (TextView) efVar2.d(-1);
                    if (textView != null) {
                        n9c.X(textView, l8c.k7, null);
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
                    TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                    if (a2 != null) {
                        String p = uwc.p(a2);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) uwc.r(a2));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new ltc(y50.i("https://t.me/", p), (c7c) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                el.f0(getParentActivity(), xo6.M0(2131754024, null), xo6.M0(2131754025, null), xo6.V(null, null, 2131754224, spannableStringBuilder), xo6.M0(2131743655, null), new ita(this, b), this.resourceProvider, false);
                return;
            }
            return;
        }
        if (i >= this.P && i < this.Q) {
            if (getParentActivity() == null || (arrayList = this.f) == null || arrayList.isEmpty()) {
                return;
            }
            int i11 = i - this.P;
            new uk2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i11), new ds7((Object) this, i11, (byte) 21), this.resourceProvider).show();
            return;
        }
        if (((i < this.N || i >= this.O) && ((i < this.J || i >= this.K) && i != this.y)) || getParentActivity() == null) {
            return;
        }
        ArrayList arrayList4 = this.d;
        if (z4) {
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
            boolean[] zArr = new boolean[1];
            byte b2 = 16;
            ef efVar3 = alertDialog$Builder3.a;
            if (z4) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList4.get(i - this.N);
                efVar3.X = xo6.a0("TerminateWebSessionText", null, 2131743647, tL_webAuthorization.domain);
                efVar3.V = xo6.M0(2131743646, null);
                CharSequence M03 = xo6.M0(2131751314, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User a22 = pq7.v1(this.currentAccount).a2(Long.valueOf(tL_webAuthorization.bot_id));
                String k = a22 != null ? uwc.k(a22, true) : "";
                jl2 jl2Var = new jl2(getParentActivity(), 1);
                jl2Var.setBackgroundDrawable(l8c.L0(false));
                jl2Var.e(xo6.a0("TerminateWebSessionStop", null, 2131743648, k), "", false, false, false);
                jl2Var.setPadding(xo6.a0 ? cn.M(16.0f) : cn.M(8.0f), 0, xo6.a0 ? cn.M(8.0f) : cn.M(16.0f), 0);
                frameLayout.addView(jl2Var, mgf.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                jl2Var.setOnClickListener(new zf(zArr, (byte) 13));
                efVar3.K = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                efVar3.X = xo6.M0(2131743650, null);
                efVar3.V = xo6.M0(2131754026, null);
                charSequence = xo6.M0(2131743655, null);
            }
            alertDialog$Builder3.j(charSequence, new xg(this, i, zArr, b2));
            alertDialog$Builder3.g(xo6.M0(2131752532, null), null);
            showDialog(efVar3);
            TextView textView2 = (TextView) efVar3.d(-1);
            if (textView2 != null) {
                n9c.X(textView2, l8c.k7, null);
                return;
            }
            return;
        }
        if (i == this.y) {
            tL_authorization = this.h;
            z = true;
        } else {
            int i12 = this.N;
            tL_authorization = (i < i12 || i >= this.O) ? (TLRPC.TL_authorization) this.e.get(i - this.J) : (TLRPC.TL_authorization) arrayList4.get(i - i12);
            z = false;
        }
        if (tL_authorization != null) {
            qta qtaVar = new qta(this);
            bsa bsaVar = new bsa(getParentActivity(), false);
            bsaVar.T0 = true;
            Activity parentActivity = getParentActivity();
            bsaVar.k1 = tL_authorization;
            bsaVar.l1 = this;
            bsaVar.E();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            yj9 yj9Var = new yj9(parentActivity);
            bsaVar.m1 = yj9Var;
            yj9Var.setOnClickListener(new tra(bsaVar));
            yj9Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(yj9Var, mgf.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            ax2.t(textView3, 2, 20.0f);
            n9c.X(textView3, l8c.A6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, mgf.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            n9c.X(textView4, l8c.s6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, mgf.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((tL_authorization.flags & 1) != 0 ? xo6.M0(2131747388, null) : xo6.x(tL_authorization.date_active, true));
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
            boolean contains = lowerCase.contains("android");
            int i13 = R.raw.chrome_30;
            if ((!contains && !lowerCase.contains("ios")) || ((str = tL_authorization.app_name) != null && str.toLowerCase().contains("web"))) {
                if (lowerCase2.contains("safari")) {
                    i3 = l8c.O7;
                    i13 = R.raw.safari_30;
                } else if (lowerCase2.contains("edge")) {
                    i3 = l8c.O7;
                    i13 = R.raw.edge_30;
                } else if (lowerCase2.contains("chrome")) {
                    i3 = l8c.O7;
                } else if (lowerCase2.contains("firefox")) {
                    i3 = l8c.I7;
                    i13 = R.raw.firefox_30;
                } else if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                    int i14 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                    i3 = l8c.O7;
                    i2 = i14;
                    z2 = false;
                    ShapeDrawable I = l8c.I(cn.M(42.0f), l8c.v0(null, i3, false));
                    j9c M = n9c.M(i3);
                    yj9Var.setBackground(I);
                    n9c.j(yj9Var, I, M, null, null);
                    if (z2) {
                        yj9Var.setImageDrawable(bsaVar.getContext().getDrawable(i2));
                    } else {
                        yj9Var.f(i2, 50, 50, new int[]{0, l8c.v0(null, i3, false)});
                    }
                    h22Var = new h22(parentActivity, false);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tL_authorization.app_name);
                    sb2.append(" ");
                    sb2.append(tL_authorization.app_version);
                    ((TextView) h22Var.d).setText(sb2);
                    Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                    View view = h22Var.c;
                    i4 = l8c.g6;
                    mode = PorterDuff.Mode.SRC_IN;
                    n9c.x((ImageView) view, mutate, i4, null, mode);
                    ((ImageView) view).setImageDrawable(mutate);
                    ((TextView) h22Var.e).setText(xo6.M0(2131754175, null));
                    linearLayout2.addView(h22Var);
                    if (tL_authorization.sim_bind_primary) {
                        h22 h22Var2 = new h22(parentActivity, false);
                        ((TextView) h22Var2.d).setText(xo6.M0(2131744857, null));
                        Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_policy).mutate();
                        View view2 = h22Var2.c;
                        n9c.x((ImageView) view2, mutate2, i4, null, mode);
                        ((ImageView) view2).setImageDrawable(mutate2);
                        ((TextView) h22Var2.e).setText(xo6.M0(2131744856, null));
                        linearLayout2.addView(h22Var2);
                        h22Var.b = true;
                        h22Var = h22Var2;
                    }
                    if (tL_authorization.country.length() != 0) {
                        h22 h22Var3 = new h22(parentActivity, false);
                        ((TextView) h22Var3.d).setText(tL_authorization.country);
                        Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                        View view3 = h22Var3.c;
                        n9c.x((ImageView) view3, mutate3, i4, null, mode);
                        ((ImageView) view3).setImageDrawable(mutate3);
                        ((TextView) h22Var3.e).setText(xo6.M0(2131748393, null));
                        h22Var3.setOnClickListener(new ura(bsaVar, tL_authorization));
                        h22Var3.setOnLongClickListener(new vra(bsaVar, tL_authorization));
                        int i15 = l8c.c6;
                        l4a d0 = l8c.d0(l8c.v0(null, i15, false), 2, -1);
                        j9c M2 = n9c.M(i15);
                        h22Var3.setBackground(d0);
                        n9c.j(h22Var3, d0, null, M2, null);
                        linearLayout2.addView(h22Var3);
                        h22Var.b = true;
                        h22Var = h22Var3;
                    }
                    if (tL_authorization.ip.length() == 0) {
                        h22 h22Var4 = new h22(parentActivity, false);
                        ((TextView) h22Var4.d).setText(tL_authorization.ip);
                        Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                        View view4 = h22Var4.c;
                        n9c.x((ImageView) view4, mutate4, i4, null, mode);
                        ((ImageView) view4).setImageDrawable(mutate4);
                        ((TextView) h22Var4.e).setText(xo6.M0(2131748741, null));
                        h22Var4.setOnClickListener(new wra(bsaVar, tL_authorization));
                        h22Var4.setOnLongClickListener(new xra(bsaVar, tL_authorization));
                        int i16 = l8c.c6;
                        l4a d02 = l8c.d0(l8c.v0(null, i16, false), 2, -1);
                        j9c M3 = n9c.M(i16);
                        h22Var4.setBackground(d02);
                        n9c.j(h22Var4, d02, null, M3, null);
                        linearLayout2.addView(h22Var4);
                        z3 = true;
                        h22Var.b = true;
                        h22Var = h22Var4;
                    } else {
                        z3 = true;
                    }
                    i5 = tL_authorization.api_id;
                    if (i5 != 2040 && i5 != 2496) {
                        h22 h22Var5 = new h22(parentActivity, z3);
                        ((TextView) h22Var5.d).setText(xo6.M0(2131754708, null));
                        Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                        View view5 = h22Var5.c;
                        n9c.x((ImageView) view5, mutate5, i4, null, mode);
                        ((ImageView) view5).setImageDrawable(mutate5);
                        ((Switch) h22Var5.f).c(!tL_authorization.encrypted_requests_disabled, false);
                        int i17 = l8c.c6;
                        l4a d03 = l8c.d0(l8c.v0(null, i17, false), 7, -1);
                        j9c M4 = n9c.M(i17);
                        h22Var5.setBackground(d03);
                        n9c.j(h22Var5, d03, null, M4, null);
                        h22Var5.setOnClickListener(new yra(bsaVar, h22Var5, tL_authorization));
                        h22Var.b = true;
                        ((TextView) h22Var5.e).setText(xo6.M0(2131754707, null));
                        linearLayout2.addView(h22Var5);
                        h22Var = h22Var5;
                    }
                    if (tL_authorization.api_id != 22) {
                        h22 h22Var6 = new h22(parentActivity, true);
                        ((TextView) h22Var6.d).setText(xo6.M0(2131754710, null));
                        Drawable mutate6 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                        View view6 = h22Var6.c;
                        n9c.x((ImageView) view6, mutate6, i4, null, mode);
                        ((ImageView) view6).setImageDrawable(mutate6);
                        ((Switch) h22Var6.f).c(!tL_authorization.call_requests_disabled, false);
                        int i18 = l8c.c6;
                        l4a d04 = l8c.d0(l8c.v0(null, i18, false), 7, -1);
                        j9c M5 = n9c.M(i18);
                        h22Var6.setBackground(d04);
                        n9c.j(h22Var6, d04, null, M5, null);
                        h22Var6.setOnClickListener(new zra(bsaVar, h22Var6, tL_authorization));
                        h22Var.b = true;
                        ((TextView) h22Var6.e).setText(xo6.M0(2131754709, null));
                        linearLayout2.addView(h22Var6);
                    }
                    if (!z) {
                        TextView textView5 = new TextView(parentActivity);
                        textView5.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                        textView5.setGravity(17);
                        textView5.setTextSize(1, 14.0f);
                        textView5.setTypeface(cn.o());
                        textView5.setText(xo6.M0(2131743651, null));
                        n9c.X(textView5, l8c.Bi, null);
                        int M6 = cn.M(24.0f);
                        int i19 = l8c.ea;
                        int v0 = l8c.v0(null, i19, false);
                        int i20 = l8c.X5;
                        int p2 = or2.p(l8c.v0(null, i20, false), j38.E1);
                        l4a h0 = l8c.h0(M6, M6, M6, M6, v0, p2, p2);
                        j9c M7 = n9c.M(i19);
                        j9c g = n9c.g(i20, j38.E1);
                        textView5.setBackground(h0);
                        n9c.j(textView5, h0, M7, g, null);
                        linearLayout2.addView(textView5, mgf.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                        textView5.setOnClickListener(new asa(bsaVar, qtaVar, tL_authorization, this));
                    }
                    ScrollView scrollView = new ScrollView(parentActivity);
                    scrollView.addView(linearLayout2);
                    bsaVar.Q = scrollView;
                    bsaVar.show();
                }
                i2 = i13;
                z2 = true;
                ShapeDrawable I2 = l8c.I(cn.M(42.0f), l8c.v0(null, i3, false));
                j9c M8 = n9c.M(i3);
                yj9Var.setBackground(I2);
                n9c.j(yj9Var, I2, M8, null, null);
                if (z2) {
                }
                h22Var = new h22(parentActivity, false);
                StringBuilder sb22 = new StringBuilder();
                sb22.append(tL_authorization.app_name);
                sb22.append(" ");
                sb22.append(tL_authorization.app_version);
                ((TextView) h22Var.d).setText(sb22);
                Drawable mutate7 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                View view7 = h22Var.c;
                i4 = l8c.g6;
                mode = PorterDuff.Mode.SRC_IN;
                n9c.x((ImageView) view7, mutate7, i4, null, mode);
                ((ImageView) view7).setImageDrawable(mutate7);
                ((TextView) h22Var.e).setText(xo6.M0(2131754175, null));
                linearLayout2.addView(h22Var);
                if (tL_authorization.sim_bind_primary) {
                }
                if (tL_authorization.country.length() != 0) {
                }
                if (tL_authorization.ip.length() == 0) {
                }
                i5 = tL_authorization.api_id;
                if (i5 != 2040) {
                    h22 h22Var52 = new h22(parentActivity, z3);
                    ((TextView) h22Var52.d).setText(xo6.M0(2131754708, null));
                    Drawable mutate52 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                    View view52 = h22Var52.c;
                    n9c.x((ImageView) view52, mutate52, i4, null, mode);
                    ((ImageView) view52).setImageDrawable(mutate52);
                    ((Switch) h22Var52.f).c(!tL_authorization.encrypted_requests_disabled, false);
                    int i172 = l8c.c6;
                    l4a d032 = l8c.d0(l8c.v0(null, i172, false), 7, -1);
                    j9c M42 = n9c.M(i172);
                    h22Var52.setBackground(d032);
                    n9c.j(h22Var52, d032, null, M42, null);
                    h22Var52.setOnClickListener(new yra(bsaVar, h22Var52, tL_authorization));
                    h22Var.b = true;
                    ((TextView) h22Var52.e).setText(xo6.M0(2131754707, null));
                    linearLayout2.addView(h22Var52);
                    h22Var = h22Var52;
                }
                if (tL_authorization.api_id != 22) {
                }
                if (!z) {
                }
                ScrollView scrollView2 = new ScrollView(parentActivity);
                scrollView2.addView(linearLayout2);
                bsaVar.Q = scrollView2;
                bsaVar.show();
            }
            if (lowerCase.contains("ubuntu")) {
                i3 = l8c.N7;
                i13 = R.raw.ubuntu_30;
            } else if (lowerCase.contains("linux")) {
                i3 = l8c.N7;
                i13 = R.raw.linux_30;
            } else {
                if (!lowerCase.contains("ios")) {
                    boolean contains2 = lowerCase.contains("windows");
                    i2 = R.raw.windows_30;
                    if (contains2) {
                        i3 = l8c.M7;
                    } else if (lowerCase.contains("macos")) {
                        i3 = l8c.M7;
                        i13 = R.raw.mac_30;
                    } else if (lowerCase.contains("android")) {
                        i3 = l8c.L7;
                        i13 = R.raw.android_30;
                    } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                        i3 = l8c.M7;
                    } else {
                        i3 = l8c.O7;
                    }
                    z2 = true;
                    ShapeDrawable I22 = l8c.I(cn.M(42.0f), l8c.v0(null, i3, false));
                    j9c M82 = n9c.M(i3);
                    yj9Var.setBackground(I22);
                    n9c.j(yj9Var, I22, M82, null, null);
                    if (z2) {
                    }
                    h22Var = new h22(parentActivity, false);
                    StringBuilder sb222 = new StringBuilder();
                    sb222.append(tL_authorization.app_name);
                    sb222.append(" ");
                    sb222.append(tL_authorization.app_version);
                    ((TextView) h22Var.d).setText(sb222);
                    Drawable mutate72 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                    View view72 = h22Var.c;
                    i4 = l8c.g6;
                    mode = PorterDuff.Mode.SRC_IN;
                    n9c.x((ImageView) view72, mutate72, i4, null, mode);
                    ((ImageView) view72).setImageDrawable(mutate72);
                    ((TextView) h22Var.e).setText(xo6.M0(2131754175, null));
                    linearLayout2.addView(h22Var);
                    if (tL_authorization.sim_bind_primary) {
                    }
                    if (tL_authorization.country.length() != 0) {
                    }
                    if (tL_authorization.ip.length() == 0) {
                    }
                    i5 = tL_authorization.api_id;
                    if (i5 != 2040) {
                    }
                    if (tL_authorization.api_id != 22) {
                    }
                    if (!z) {
                    }
                    ScrollView scrollView22 = new ScrollView(parentActivity);
                    scrollView22.addView(linearLayout2);
                    bsaVar.Q = scrollView22;
                    bsaVar.show();
                }
                i13 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                i3 = l8c.N7;
            }
            i2 = i13;
            z2 = true;
            ShapeDrawable I222 = l8c.I(cn.M(42.0f), l8c.v0(null, i3, false));
            j9c M822 = n9c.M(i3);
            yj9Var.setBackground(I222);
            n9c.j(yj9Var, I222, M822, null, null);
            if (z2) {
            }
            h22Var = new h22(parentActivity, false);
            StringBuilder sb2222 = new StringBuilder();
            sb2222.append(tL_authorization.app_name);
            sb2222.append(" ");
            sb2222.append(tL_authorization.app_version);
            ((TextView) h22Var.d).setText(sb2222);
            Drawable mutate722 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view722 = h22Var.c;
            i4 = l8c.g6;
            mode = PorterDuff.Mode.SRC_IN;
            n9c.x((ImageView) view722, mutate722, i4, null, mode);
            ((ImageView) view722).setImageDrawable(mutate722);
            ((TextView) h22Var.e).setText(xo6.M0(2131754175, null));
            linearLayout2.addView(h22Var);
            if (tL_authorization.sim_bind_primary) {
            }
            if (tL_authorization.country.length() != 0) {
            }
            if (tL_authorization.ip.length() == 0) {
            }
            i5 = tL_authorization.api_id;
            if (i5 != 2040) {
            }
            if (tL_authorization.api_id != 22) {
            }
            if (!z) {
            }
            ScrollView scrollView222 = new ScrollView(parentActivity);
            scrollView222.addView(linearLayout2);
            bsaVar.Q = scrollView222;
            bsaVar.show();
        }
    }

    public final /* synthetic */ void t0() {
        y61.a(this.currentAccount).b();
    }

    public final /* synthetic */ void u0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
            tLMethod_account_updateConnectedBot.bot = pq7.v1(this.currentAccount).r1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            tLMethod_account_updateConnectedBot.deleted = true;
            tLMethod_account_updateConnectedBot.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updateConnectedBot, new kta(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_auth_resetAuthorizations(), new kta(this, b));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final /* synthetic */ void w0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            TL_account.webAuthorizations webauthorizations = (TL_account.webAuthorizations) tLObject;
            pq7.v1(this.currentAccount).o4(webauthorizations.users, false);
            arrayList.addAll(webauthorizations.authorizations);
            z0();
        }
        uta utaVar = this.a;
        if (utaVar != null) {
            utaVar.f();
        }
        u49 u49Var = this.b0;
        if (u49Var != null) {
            u49Var.a();
        }
        int i = this.Y;
        if (i > 0) {
            int i2 = i - 1;
            this.Y = i2;
            if (i2 > 0) {
                cn.h3(new lta(this, z, (byte) 0), 2500L);
            }
        }
    }

    public final void x0(final boolean z) {
        if (this.n) {
            return;
        }
        if (!z) {
            this.n = true;
        }
        if (this.w) {
            final byte b = 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getWebAuthorizations(), new RequestDelegate(this) { // from class: ota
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
                            cn.g3(new Runnable() { // from class: jta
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
                                                sessionsActivity2.z0();
                                                u49 u49Var = sessionsActivity2.b0;
                                                if (u49Var != null) {
                                                    u49Var.a();
                                                }
                                            }
                                            uta utaVar = sessionsActivity2.a;
                                            if (utaVar != null) {
                                                utaVar.f();
                                            }
                                            u49 u49Var2 = sessionsActivity2.b0;
                                            if (u49Var2 != null) {
                                                u49Var2.a();
                                            }
                                            int i2 = sessionsActivity2.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.Y = i3;
                                                if (i3 > 0) {
                                                    cn.h3(new lta(sessionsActivity2, z3, (byte) 1), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity2.w0(tLObject2, tL_error2, z3);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b3 = 1;
                            final SessionsActivity sessionsActivity2 = this.b;
                            final boolean z3 = z;
                            cn.g3(new Runnable() { // from class: jta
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
                                                sessionsActivity22.z0();
                                                u49 u49Var = sessionsActivity22.b0;
                                                if (u49Var != null) {
                                                    u49Var.a();
                                                }
                                            }
                                            uta utaVar = sessionsActivity22.a;
                                            if (utaVar != null) {
                                                utaVar.f();
                                            }
                                            u49 u49Var2 = sessionsActivity22.b0;
                                            if (u49Var2 != null) {
                                                u49Var2.a();
                                            }
                                            int i2 = sessionsActivity22.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.Y = i3;
                                                if (i3 > 0) {
                                                    cn.h3(new lta(sessionsActivity22, z32, (byte) 1), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity22.w0(tLObject2, tL_error2, z32);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getAuthorizations(), new RequestDelegate(this) { // from class: ota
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
                        cn.g3(new Runnable() { // from class: jta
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
                                            sessionsActivity22.z0();
                                            u49 u49Var = sessionsActivity22.b0;
                                            if (u49Var != null) {
                                                u49Var.a();
                                            }
                                        }
                                        uta utaVar = sessionsActivity22.a;
                                        if (utaVar != null) {
                                            utaVar.f();
                                        }
                                        u49 u49Var2 = sessionsActivity22.b0;
                                        if (u49Var2 != null) {
                                            u49Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                cn.h3(new lta(sessionsActivity22, z32, (byte) 1), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.w0(tLObject2, tL_error2, z32);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b3 = 1;
                        final SessionsActivity sessionsActivity2 = this.b;
                        final boolean z3 = z;
                        cn.g3(new Runnable() { // from class: jta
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
                                            sessionsActivity22.z0();
                                            u49 u49Var = sessionsActivity22.b0;
                                            if (u49Var != null) {
                                                u49Var.a();
                                            }
                                        }
                                        uta utaVar = sessionsActivity22.a;
                                        if (utaVar != null) {
                                            utaVar.f();
                                        }
                                        u49 u49Var2 = sessionsActivity22.b0;
                                        if (u49Var2 != null) {
                                            u49Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                cn.h3(new lta(sessionsActivity22, z32, (byte) 1), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.w0(tLObject2, tL_error2, z32);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        }), this.classGuid);
    }

    public final void y0() {
        this.Z = true;
    }

    public final void z0() {
        this.V = 0;
        this.x = -1;
        this.y = -1;
        this.terminateAllSessionsRow = -1;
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
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.W = -1;
        this.ttlRow = -1;
        this.X = -1;
        if (!this.w && getMessagesController().r4.Y0.f) {
            int i = this.V;
            this.T = i;
            this.V = i + 2;
            this.U = i + 1;
        }
        if (this.n) {
            if (this.w) {
                return;
            }
            int i2 = this.V;
            this.x = i2;
            this.V = i2 + 2;
            this.y = i2 + 1;
            return;
        }
        if (this.h != null) {
            int i3 = this.V;
            this.x = i3;
            this.V = i3 + 2;
            this.y = i3 + 1;
        }
        if (this.e.isEmpty() && this.d.isEmpty()) {
            this.terminateAllSessionsRow = -1;
            this.H = -1;
            if (this.w || this.h != null) {
                int i4 = this.V;
                this.V = i4 + 1;
                this.S = i4;
            } else {
                this.S = -1;
            }
        } else {
            int i5 = this.V;
            this.terminateAllSessionsRow = i5;
            this.V = i5 + 2;
            this.H = i5 + 1;
            this.S = -1;
        }
        if (!this.e.isEmpty()) {
            int i6 = this.V;
            int i7 = i6 + 1;
            this.V = i7;
            this.I = i6;
            this.J = i7;
            int size = this.e.size() + i7;
            this.K = size;
            this.V = size + 1;
            this.L = size;
        }
        if (this.d.isEmpty()) {
            ArrayList arrayList = this.f;
            if (arrayList != null && !arrayList.isEmpty()) {
                int i8 = this.V;
                int i9 = i8 + 1;
                this.V = i9;
                this.M = i8;
                this.P = i9;
                int size2 = this.f.size() + i9;
                this.Q = size2;
                this.V = size2 + 1;
                this.R = size2;
            }
        } else {
            int i10 = this.V;
            this.V = i10 + 1;
            this.M = i10;
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                int i11 = this.V;
                this.P = i11;
                int size3 = this.f.size() + i11;
                this.V = size3;
                this.Q = size3;
            }
            int i12 = this.V;
            this.N = i12;
            this.O = this.d.size() + i12;
            int size4 = this.d.size() + this.V;
            this.V = size4 + 1;
            this.R = size4;
        }
        if (this.s > 0) {
            int i13 = this.V;
            this.W = i13;
            this.ttlRow = i13 + 1;
            this.V = i13 + 3;
            this.X = i13 + 2;
        }
    }
}
