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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements a38 {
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
    public mta a;
    public boolean a0;
    public tda b;
    public p49 b0;
    public w94 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public hta r;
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
        hashSet.add(Integer.valueOf(ord.qj));
        hashSet.add(Integer.valueOf(ord.j7));
        hashSet.add(Integer.valueOf(ord.oj));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new it4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        n4b n4bVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            n4bVar.setTitle(qo6.M0(2131742257, null));
        } else {
            n4bVar.setTitle(qo6.M0(2131751378, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 14));
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new mta(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        w94 w94Var = new w94(context, null);
        this.c = w94Var;
        w94Var.b();
        tda tdaVar = new tda((byte) 3, context, this);
        this.b = tdaVar;
        tdaVar.z1();
        this.b.setLayoutManager(new yt((byte) 16, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        tda tdaVar2 = this.b;
        tdaVar2.a2 = true;
        tdaVar2.b2 = false;
        frameLayout.addView(tdaVar2, tzg.c(-1.0f, -1));
        frameLayout.addView(this.c, tzg.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        this.b.setItemAnimator(lh3Var);
        this.b.setOnItemClickListener(new ig9(this, (byte) 9));
        if (!z) {
            hta htaVar = new hta(this, context);
            this.r = htaVar;
            frameLayout.addView(htaVar, tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        z0();
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.w0) {
            x0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.b, 16, new Class[]{fqd.class, or5.class, ura.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b6));
        int i = ord.j7;
        arrayList.add(new ssd(this.b, 262148, new Class[]{fqd.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.b, 262148, new Class[]{fqd.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.k6));
        arrayList.add(new ssd(this.b, 262144, new Class[]{ura.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (rsd) null, ord.C6));
        arrayList.add(new ssd(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (rsd) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        hta htaVar = this.r;
        if (htaVar != null) {
            htaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        byte b = 0;
        x0(false);
        if (!this.w) {
            s61.a(this.currentAccount).c(new ata(this, b));
        }
        e38.f(this.currentAccount).b(this, e38.w0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.w0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        hta htaVar = this.r;
        if (htaVar != null) {
            htaVar.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hta htaVar = this.r;
        if (htaVar != null) {
            htaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            jd1.r0(getParentActivity(), 2, new lta(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = an.X2(qo6.M0(2131746067, null));
        alertDialog$Builder.j(qo6.M0(2131746865, null), new fta(this, b));
        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
        int i2 = ord.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ord.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        mta mtaVar = this.a;
        if (mtaVar != null) {
            mtaVar.f();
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
            if (childAt instanceof ota) {
                ((ota) childAt).b.invalidate();
            }
        }
    }

    public final int q0() {
        ArrayList arrayList = this.d;
        if (arrayList.size() == 0 && this.n) {
            return 0;
        }
        return arrayList.size() + (!this.w ? 1 : 0);
    }

    public final void r0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new uwc(), new cta(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ttc(), new cta(this, (byte) 3));
        }
    }

    public final void s0(int i, boolean[] zArr) {
        TLRPC.TL_authorization tL_authorization;
        if (getParentActivity() != null) {
            df dfVar = new df(3, null, getParentActivity());
            dfVar.m0 = false;
            dfVar.show();
            int i2 = this.N;
            ArrayList arrayList = this.d;
            if (this.w) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList.get(i - i2);
                stc stcVar = new stc();
                stcVar.hash = tL_webAuthorization.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(stcVar, new ui8((Object) this, (Object) dfVar, (Object) tL_webAuthorization, (byte) 16));
                if (zArr[0]) {
                    kq7.w1(this.currentAccount).u(tL_webAuthorization.bot_id);
                    return;
                }
                return;
            }
            if (i < i2 || i >= this.O) {
                tL_authorization = (TLRPC.TL_authorization) this.e.get(i - this.J);
            } else {
                tL_authorization = (TLRPC.TL_authorization) arrayList.get(i - i2);
            }
            ptc ptcVar = new ptc();
            ptcVar.hash = tL_authorization.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(ptcVar, new ui8((Object) this, (Object) dfVar, (Object) tL_authorization, (byte) 15));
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
    public final void t0(int i) {
        CharSequence charSequence;
        TLRPC.TL_authorization tL_authorization;
        boolean z;
        String str;
        int i2;
        int i3;
        boolean z2;
        a22 a22Var;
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
                String M02 = qo6.M0(2131745109, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M02;
                String[] strArr = {qo6.G(1, "Weeks", new Object[0]), qo6.G(3, "Months", new Object[0]), qo6.G(6, "Months", new Object[0]), qo6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i8 = 0;
                while (i8 < 4) {
                    yj9 yj9Var = new yj9(getParentActivity(), null);
                    float f2 = f;
                    yj9Var.setPadding(an.M(f), 0, an.M(f2), 0);
                    yj9Var.setTag(Integer.valueOf(i8));
                    yj9Var.a(ord.v0(null, ord.a7, false), ord.v0(null, ord.y5, false));
                    yj9Var.b(strArr[i8], i7 == i8);
                    linearLayout.addView(yj9Var);
                    yj9Var.setBackground(ord.d0(ord.v0(null, ord.c6, false), 2, -1));
                    yj9Var.setOnClickListener(new n69(this, alertDialog$Builder, (byte) 14));
                    i8++;
                    f = f2;
                }
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                showDialog(dfVar);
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
                    df dfVar2 = alertDialog$Builder2.a;
                    if (z4) {
                        dfVar2.X = qo6.M0(2131754015, null);
                        dfVar2.V = qo6.M0(2131743648, null);
                        M0 = qo6.M0(2131751314, null);
                    } else {
                        dfVar2.X = qo6.M0(2131754025, null);
                        dfVar2.V = qo6.M0(2131754024, null);
                        M0 = qo6.M0(2131743658, null);
                    }
                    alertDialog$Builder2.j(M0, new fta(this, b));
                    alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                    showDialog(dfVar2);
                    TextView textView = (TextView) dfVar2.d(-1);
                    if (textView != null) {
                        qsd.X(textView, ord.k7, null);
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
                    TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                    if (b2 != null) {
                        String p = zfe.p(b2);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) zfe.r(b2));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new pce(w50.i("https://t.me/", p), (gqd) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                dl.f0(getParentActivity(), qo6.M0(2131754024, null), qo6.M0(2131754025, null), qo6.V(null, null, 2131754224, spannableStringBuilder), qo6.M0(2131743658, null), new ata(this, b), this.resourceProvider, false);
                return;
            }
            return;
        }
        if (i >= this.P && i < this.Q) {
            if (getParentActivity() == null || (arrayList = this.f) == null || arrayList.isEmpty()) {
                return;
            }
            int i11 = i - this.P;
            new lk2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i11), new xr7((Object) this, i11, (byte) 21), this.resourceProvider).show();
            return;
        }
        if (((i < this.N || i >= this.O) && ((i < this.J || i >= this.K) && i != this.y)) || getParentActivity() == null) {
            return;
        }
        ArrayList arrayList4 = this.d;
        if (z4) {
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
            boolean[] zArr = new boolean[1];
            byte b3 = 16;
            df dfVar3 = alertDialog$Builder3.a;
            if (z4) {
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) arrayList4.get(i - this.N);
                dfVar3.X = qo6.a0("TerminateWebSessionText", null, 2131743650, tL_webAuthorization.domain);
                dfVar3.V = qo6.M0(2131743649, null);
                CharSequence M03 = qo6.M0(2131751314, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User b22 = kq7.w1(this.currentAccount).b2(Long.valueOf(tL_webAuthorization.bot_id));
                String k = b22 != null ? zfe.k(b22, true) : "";
                al2 al2Var = new al2(getParentActivity(), 1);
                al2Var.setBackgroundDrawable(ord.L0(false));
                al2Var.e(qo6.a0("TerminateWebSessionStop", null, 2131743651, k), "", false, false, false);
                al2Var.setPadding(qo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, qo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                frameLayout.addView(al2Var, tzg.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                al2Var.setOnClickListener(new yf(zArr, (byte) 13));
                dfVar3.K = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                dfVar3.X = qo6.M0(2131743653, null);
                dfVar3.V = qo6.M0(2131754026, null);
                charSequence = qo6.M0(2131743658, null);
            }
            alertDialog$Builder3.j(charSequence, new wg(this, i, zArr, b3));
            alertDialog$Builder3.g(qo6.M0(2131752532, null), null);
            showDialog(dfVar3);
            TextView textView2 = (TextView) dfVar3.d(-1);
            if (textView2 != null) {
                qsd.X(textView2, ord.k7, null);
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
            ita itaVar = new ita(this);
            tra traVar = new tra(getParentActivity(), false);
            traVar.T0 = true;
            Activity parentActivity = getParentActivity();
            traVar.k1 = tL_authorization;
            traVar.l1 = this;
            traVar.D();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            tj9 tj9Var = new tj9(parentActivity);
            traVar.m1 = tj9Var;
            tj9Var.setOnClickListener(new lra(traVar));
            tj9Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(tj9Var, tzg.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            sw2.t(textView3, 2, 20.0f);
            qsd.X(textView3, ord.A6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, tzg.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            qsd.X(textView4, ord.s6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, tzg.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((tL_authorization.flags & 1) != 0 ? qo6.M0(2131747391, null) : qo6.x(tL_authorization.date_active, true));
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
                    i3 = ord.O7;
                    i13 = R.raw.safari_30;
                } else if (lowerCase2.contains("edge")) {
                    i3 = ord.O7;
                    i13 = R.raw.edge_30;
                } else if (lowerCase2.contains("chrome")) {
                    i3 = ord.O7;
                } else if (lowerCase2.contains("firefox")) {
                    i3 = ord.I7;
                    i13 = R.raw.firefox_30;
                } else if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                    int i14 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                    i3 = ord.O7;
                    i2 = i14;
                    z2 = false;
                    ShapeDrawable I = ord.I(an.M(42.0f), ord.v0(null, i3, false));
                    msd M = qsd.M(i3);
                    tj9Var.setBackground(I);
                    qsd.j(tj9Var, I, M, null, null);
                    if (z2) {
                        tj9Var.setImageDrawable(traVar.getContext().getDrawable(i2));
                    } else {
                        tj9Var.f(i2, 50, 50, new int[]{0, ord.v0(null, i3, false)});
                    }
                    a22Var = new a22(parentActivity, false);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tL_authorization.app_name);
                    sb2.append(" ");
                    sb2.append(tL_authorization.app_version);
                    ((TextView) a22Var.d).setText(sb2);
                    Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                    View view = a22Var.c;
                    i4 = ord.g6;
                    mode = PorterDuff.Mode.SRC_IN;
                    qsd.x((ImageView) view, mutate, i4, null, mode);
                    ((ImageView) view).setImageDrawable(mutate);
                    ((TextView) a22Var.e).setText(qo6.M0(2131754175, null));
                    linearLayout2.addView(a22Var);
                    if (tL_authorization.sim_bind_primary) {
                        a22 a22Var2 = new a22(parentActivity, false);
                        ((TextView) a22Var2.d).setText(qo6.M0(2131744860, null));
                        Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_policy).mutate();
                        View view2 = a22Var2.c;
                        qsd.x((ImageView) view2, mutate2, i4, null, mode);
                        ((ImageView) view2).setImageDrawable(mutate2);
                        ((TextView) a22Var2.e).setText(qo6.M0(2131744859, null));
                        linearLayout2.addView(a22Var2);
                        a22Var.b = true;
                        a22Var = a22Var2;
                    }
                    if (tL_authorization.country.length() != 0) {
                        a22 a22Var3 = new a22(parentActivity, false);
                        ((TextView) a22Var3.d).setText(tL_authorization.country);
                        Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                        View view3 = a22Var3.c;
                        qsd.x((ImageView) view3, mutate3, i4, null, mode);
                        ((ImageView) view3).setImageDrawable(mutate3);
                        ((TextView) a22Var3.e).setText(qo6.M0(2131748396, null));
                        a22Var3.setOnClickListener(new mra(traVar, tL_authorization));
                        a22Var3.setOnLongClickListener(new nra(traVar, tL_authorization));
                        int i15 = ord.c6;
                        e4a d0 = ord.d0(ord.v0(null, i15, false), 2, -1);
                        msd M2 = qsd.M(i15);
                        a22Var3.setBackground(d0);
                        qsd.j(a22Var3, d0, null, M2, null);
                        linearLayout2.addView(a22Var3);
                        a22Var.b = true;
                        a22Var = a22Var3;
                    }
                    if (tL_authorization.ip.length() == 0) {
                        a22 a22Var4 = new a22(parentActivity, false);
                        ((TextView) a22Var4.d).setText(tL_authorization.ip);
                        Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                        View view4 = a22Var4.c;
                        qsd.x((ImageView) view4, mutate4, i4, null, mode);
                        ((ImageView) view4).setImageDrawable(mutate4);
                        ((TextView) a22Var4.e).setText(qo6.M0(2131748744, null));
                        a22Var4.setOnClickListener(new ora(traVar, tL_authorization));
                        a22Var4.setOnLongClickListener(new pra(traVar, tL_authorization));
                        int i16 = ord.c6;
                        e4a d02 = ord.d0(ord.v0(null, i16, false), 2, -1);
                        msd M3 = qsd.M(i16);
                        a22Var4.setBackground(d02);
                        qsd.j(a22Var4, d02, null, M3, null);
                        linearLayout2.addView(a22Var4);
                        z3 = true;
                        a22Var.b = true;
                        a22Var = a22Var4;
                    } else {
                        z3 = true;
                    }
                    i5 = tL_authorization.api_id;
                    if (i5 != 2040 && i5 != 2496) {
                        a22 a22Var5 = new a22(parentActivity, z3);
                        ((TextView) a22Var5.d).setText(qo6.M0(2131754708, null));
                        Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                        View view5 = a22Var5.c;
                        qsd.x((ImageView) view5, mutate5, i4, null, mode);
                        ((ImageView) view5).setImageDrawable(mutate5);
                        ((Switch) a22Var5.f).c(!tL_authorization.encrypted_requests_disabled, false);
                        int i17 = ord.c6;
                        e4a d03 = ord.d0(ord.v0(null, i17, false), 7, -1);
                        msd M4 = qsd.M(i17);
                        a22Var5.setBackground(d03);
                        qsd.j(a22Var5, d03, null, M4, null);
                        a22Var5.setOnClickListener(new qra(traVar, a22Var5, tL_authorization));
                        a22Var.b = true;
                        ((TextView) a22Var5.e).setText(qo6.M0(2131754707, null));
                        linearLayout2.addView(a22Var5);
                        a22Var = a22Var5;
                    }
                    if (tL_authorization.api_id != 22) {
                        a22 a22Var6 = new a22(parentActivity, true);
                        ((TextView) a22Var6.d).setText(qo6.M0(2131754710, null));
                        Drawable mutate6 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                        View view6 = a22Var6.c;
                        qsd.x((ImageView) view6, mutate6, i4, null, mode);
                        ((ImageView) view6).setImageDrawable(mutate6);
                        ((Switch) a22Var6.f).c(!tL_authorization.call_requests_disabled, false);
                        int i18 = ord.c6;
                        e4a d04 = ord.d0(ord.v0(null, i18, false), 7, -1);
                        msd M5 = qsd.M(i18);
                        a22Var6.setBackground(d04);
                        qsd.j(a22Var6, d04, null, M5, null);
                        a22Var6.setOnClickListener(new rra(traVar, a22Var6, tL_authorization));
                        a22Var.b = true;
                        ((TextView) a22Var6.e).setText(qo6.M0(2131754709, null));
                        linearLayout2.addView(a22Var6);
                    }
                    if (!z) {
                        TextView textView5 = new TextView(parentActivity);
                        textView5.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                        textView5.setGravity(17);
                        textView5.setTextSize(1, 14.0f);
                        textView5.setTypeface(an.o());
                        textView5.setText(qo6.M0(2131743654, null));
                        qsd.X(textView5, ord.Bi, null);
                        int M6 = an.M(24.0f);
                        int i19 = ord.ea;
                        int v0 = ord.v0(null, i19, false);
                        int i20 = ord.X5;
                        int p2 = gr2.p(ord.v0(null, i20, false), e38.E1);
                        e4a h0 = ord.h0(M6, M6, M6, M6, v0, p2, p2);
                        msd M7 = qsd.M(i19);
                        msd g = qsd.g(i20, e38.E1);
                        textView5.setBackground(h0);
                        qsd.j(textView5, h0, M7, g, null);
                        linearLayout2.addView(textView5, tzg.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                        textView5.setOnClickListener(new sra(traVar, itaVar, tL_authorization, this));
                    }
                    ScrollView scrollView = new ScrollView(parentActivity);
                    scrollView.addView(linearLayout2);
                    traVar.Q = scrollView;
                    traVar.show();
                }
                i2 = i13;
                z2 = true;
                ShapeDrawable I2 = ord.I(an.M(42.0f), ord.v0(null, i3, false));
                msd M8 = qsd.M(i3);
                tj9Var.setBackground(I2);
                qsd.j(tj9Var, I2, M8, null, null);
                if (z2) {
                }
                a22Var = new a22(parentActivity, false);
                StringBuilder sb22 = new StringBuilder();
                sb22.append(tL_authorization.app_name);
                sb22.append(" ");
                sb22.append(tL_authorization.app_version);
                ((TextView) a22Var.d).setText(sb22);
                Drawable mutate7 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                View view7 = a22Var.c;
                i4 = ord.g6;
                mode = PorterDuff.Mode.SRC_IN;
                qsd.x((ImageView) view7, mutate7, i4, null, mode);
                ((ImageView) view7).setImageDrawable(mutate7);
                ((TextView) a22Var.e).setText(qo6.M0(2131754175, null));
                linearLayout2.addView(a22Var);
                if (tL_authorization.sim_bind_primary) {
                }
                if (tL_authorization.country.length() != 0) {
                }
                if (tL_authorization.ip.length() == 0) {
                }
                i5 = tL_authorization.api_id;
                if (i5 != 2040) {
                    a22 a22Var52 = new a22(parentActivity, z3);
                    ((TextView) a22Var52.d).setText(qo6.M0(2131754708, null));
                    Drawable mutate52 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                    View view52 = a22Var52.c;
                    qsd.x((ImageView) view52, mutate52, i4, null, mode);
                    ((ImageView) view52).setImageDrawable(mutate52);
                    ((Switch) a22Var52.f).c(!tL_authorization.encrypted_requests_disabled, false);
                    int i172 = ord.c6;
                    e4a d032 = ord.d0(ord.v0(null, i172, false), 7, -1);
                    msd M42 = qsd.M(i172);
                    a22Var52.setBackground(d032);
                    qsd.j(a22Var52, d032, null, M42, null);
                    a22Var52.setOnClickListener(new qra(traVar, a22Var52, tL_authorization));
                    a22Var.b = true;
                    ((TextView) a22Var52.e).setText(qo6.M0(2131754707, null));
                    linearLayout2.addView(a22Var52);
                    a22Var = a22Var52;
                }
                if (tL_authorization.api_id != 22) {
                }
                if (!z) {
                }
                ScrollView scrollView2 = new ScrollView(parentActivity);
                scrollView2.addView(linearLayout2);
                traVar.Q = scrollView2;
                traVar.show();
            }
            if (lowerCase.contains("ubuntu")) {
                i3 = ord.N7;
                i13 = R.raw.ubuntu_30;
            } else if (lowerCase.contains("linux")) {
                i3 = ord.N7;
                i13 = R.raw.linux_30;
            } else {
                if (!lowerCase.contains("ios")) {
                    boolean contains2 = lowerCase.contains("windows");
                    i2 = R.raw.windows_30;
                    if (contains2) {
                        i3 = ord.M7;
                    } else if (lowerCase.contains("macos")) {
                        i3 = ord.M7;
                        i13 = R.raw.mac_30;
                    } else if (lowerCase.contains("android")) {
                        i3 = ord.L7;
                        i13 = R.raw.android_30;
                    } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                        i3 = ord.M7;
                    } else {
                        i3 = ord.O7;
                    }
                    z2 = true;
                    ShapeDrawable I22 = ord.I(an.M(42.0f), ord.v0(null, i3, false));
                    msd M82 = qsd.M(i3);
                    tj9Var.setBackground(I22);
                    qsd.j(tj9Var, I22, M82, null, null);
                    if (z2) {
                    }
                    a22Var = new a22(parentActivity, false);
                    StringBuilder sb222 = new StringBuilder();
                    sb222.append(tL_authorization.app_name);
                    sb222.append(" ");
                    sb222.append(tL_authorization.app_version);
                    ((TextView) a22Var.d).setText(sb222);
                    Drawable mutate72 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                    View view72 = a22Var.c;
                    i4 = ord.g6;
                    mode = PorterDuff.Mode.SRC_IN;
                    qsd.x((ImageView) view72, mutate72, i4, null, mode);
                    ((ImageView) view72).setImageDrawable(mutate72);
                    ((TextView) a22Var.e).setText(qo6.M0(2131754175, null));
                    linearLayout2.addView(a22Var);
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
                    traVar.Q = scrollView22;
                    traVar.show();
                }
                i13 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                i3 = ord.N7;
            }
            i2 = i13;
            z2 = true;
            ShapeDrawable I222 = ord.I(an.M(42.0f), ord.v0(null, i3, false));
            msd M822 = qsd.M(i3);
            tj9Var.setBackground(I222);
            qsd.j(tj9Var, I222, M822, null, null);
            if (z2) {
            }
            a22Var = new a22(parentActivity, false);
            StringBuilder sb2222 = new StringBuilder();
            sb2222.append(tL_authorization.app_name);
            sb2222.append(" ");
            sb2222.append(tL_authorization.app_version);
            ((TextView) a22Var.d).setText(sb2222);
            Drawable mutate722 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view722 = a22Var.c;
            i4 = ord.g6;
            mode = PorterDuff.Mode.SRC_IN;
            qsd.x((ImageView) view722, mutate722, i4, null, mode);
            ((ImageView) view722).setImageDrawable(mutate722);
            ((TextView) a22Var.e).setText(qo6.M0(2131754175, null));
            linearLayout2.addView(a22Var);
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
            traVar.Q = scrollView222;
            traVar.show();
        }
    }

    public final /* synthetic */ void u0() {
        s61.a(this.currentAccount).b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            avc avcVar = new avc();
            avcVar.bot = kq7.w1(this.currentAccount).s1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            avcVar.deleted = true;
            avcVar.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(avcVar, new cta(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new uwc(), new cta(this, b));
    }

    public final /* synthetic */ void w0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            aic aicVar = (aic) tLObject;
            kq7.w1(this.currentAccount).q4(aicVar.users, false);
            arrayList.addAll(aicVar.authorizations);
            z0();
        }
        mta mtaVar = this.a;
        if (mtaVar != null) {
            mtaVar.f();
        }
        p49 p49Var = this.b0;
        if (p49Var != null) {
            p49Var.a();
        }
        int i = this.Y;
        if (i > 0) {
            int i2 = i - 1;
            this.Y = i2;
            if (i2 > 0) {
                an.i3(new dta(this, z, (byte) 0), 2500L);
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
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new asc((byte) 6), new RequestDelegate(this) { // from class: gta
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
                            an.h3(new Runnable() { // from class: bta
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
                                                p49 p49Var = sessionsActivity2.b0;
                                                if (p49Var != null) {
                                                    p49Var.a();
                                                }
                                            }
                                            mta mtaVar = sessionsActivity2.a;
                                            if (mtaVar != null) {
                                                mtaVar.f();
                                            }
                                            p49 p49Var2 = sessionsActivity2.b0;
                                            if (p49Var2 != null) {
                                                p49Var2.a();
                                            }
                                            int i2 = sessionsActivity2.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.Y = i3;
                                                if (i3 > 0) {
                                                    an.i3(new dta(sessionsActivity2, z3, (byte) 1), 2500L);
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
                            an.h3(new Runnable() { // from class: bta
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
                                                p49 p49Var = sessionsActivity22.b0;
                                                if (p49Var != null) {
                                                    p49Var.a();
                                                }
                                            }
                                            mta mtaVar = sessionsActivity22.a;
                                            if (mtaVar != null) {
                                                mtaVar.f();
                                            }
                                            p49 p49Var2 = sessionsActivity22.b0;
                                            if (p49Var2 != null) {
                                                p49Var2.a();
                                            }
                                            int i2 = sessionsActivity22.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.Y = i3;
                                                if (i3 > 0) {
                                                    an.i3(new dta(sessionsActivity22, z32, (byte) 1), 2500L);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new dsc(), new RequestDelegate(this) { // from class: gta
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
                        an.h3(new Runnable() { // from class: bta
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
                                            p49 p49Var = sessionsActivity22.b0;
                                            if (p49Var != null) {
                                                p49Var.a();
                                            }
                                        }
                                        mta mtaVar = sessionsActivity22.a;
                                        if (mtaVar != null) {
                                            mtaVar.f();
                                        }
                                        p49 p49Var2 = sessionsActivity22.b0;
                                        if (p49Var2 != null) {
                                            p49Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                an.i3(new dta(sessionsActivity22, z32, (byte) 1), 2500L);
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
                        an.h3(new Runnable() { // from class: bta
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
                                            p49 p49Var = sessionsActivity22.b0;
                                            if (p49Var != null) {
                                                p49Var.a();
                                            }
                                        }
                                        mta mtaVar = sessionsActivity22.a;
                                        if (mtaVar != null) {
                                            mtaVar.f();
                                        }
                                        p49 p49Var2 = sessionsActivity22.b0;
                                        if (p49Var2 != null) {
                                            p49Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                an.i3(new dta(sessionsActivity22, z32, (byte) 1), 2500L);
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
        if (!this.w && getMessagesController().r4.a1.f) {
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
