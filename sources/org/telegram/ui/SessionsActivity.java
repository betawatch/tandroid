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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements m28 {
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
    public msa a;
    public boolean a0;
    public uca b;
    public p39 b0;
    public v94 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public isa r;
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
        hashSet.add(Integer.valueOf(fqd.qj));
        hashSet.add(Integer.valueOf(fqd.j7));
        hashSet.add(Integer.valueOf(fqd.oj));
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new ht4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        o3b o3bVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            o3bVar.setTitle(oo6.M0(2131742257, null));
        } else {
            o3bVar.setTitle(oo6.M0(2131751378, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 13));
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new msa(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v94 v94Var = new v94(context, null);
        this.c = v94Var;
        v94Var.b();
        uca ucaVar = new uca((byte) 3, context, this);
        this.b = ucaVar;
        ucaVar.z1();
        this.b.setLayoutManager(new yt((byte) 16, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        uca ucaVar2 = this.b;
        ucaVar2.a2 = true;
        ucaVar2.b2 = false;
        frameLayout.addView(ucaVar2, hyg.c(-1.0f, -1));
        frameLayout.addView(this.c, hyg.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        kh3 kh3Var = new kh3();
        kh3Var.n(350L);
        kh3Var.o(c93.h);
        kh3Var.C = false;
        this.b.setItemAnimator(kh3Var);
        this.b.setOnItemClickListener(new if9(this, (byte) 9));
        if (!z) {
            isa isaVar = new isa(this, context);
            this.r = isaVar;
            frameLayout.addView(isaVar, hyg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        z0();
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.w0) {
            x0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.b, 16, new Class[]{wod.class, mr5.class, vqa.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
        arrayList.add(new jrd(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b6));
        int i = fqd.j7;
        arrayList.add(new jrd(this.b, 262148, new Class[]{wod.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.b, 262148, new Class[]{wod.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.k6));
        arrayList.add(new jrd(this.b, 262144, new Class[]{vqa.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (ird) null, fqd.C6));
        arrayList.add(new jrd(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (ird) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        isa isaVar = this.r;
        if (isaVar != null) {
            isaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        byte b = 0;
        x0(false);
        if (!this.w) {
            r61.a(this.currentAccount).c(new bsa(this, b));
        }
        q28.f(this.currentAccount).b(this, q28.w0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.f(this.currentAccount).n(this, q28.w0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        isa isaVar = this.r;
        if (isaVar != null) {
            isaVar.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        isa isaVar = this.r;
        if (isaVar != null) {
            isaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            id1.r0(getParentActivity(), 2, new lsa(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = an.X2(oo6.M0(2131746067, null));
        alertDialog$Builder.j(oo6.M0(2131746865, null), new gsa(this, b));
        alertDialog$Builder.g(oo6.M0(2131751695, null), null);
        int i2 = fqd.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, fqd.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        msa msaVar = this.a;
        if (msaVar != null) {
            msaVar.f();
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
            if (childAt instanceof osa) {
                ((osa) childAt).b.invalidate();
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new mvc(), new dsa(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new lsc(), new dsa(this, (byte) 3));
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
                ksc kscVar = new ksc();
                kscVar.hash = tL_webAuthorization.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(kscVar, new l39(this, dfVar, tL_webAuthorization, (byte) 13));
                if (zArr[0]) {
                    wp7.w1(this.currentAccount).u(tL_webAuthorization.bot_id);
                    return;
                }
                return;
            }
            if (i < i2 || i >= this.O) {
                tL_authorization = (TLRPC.TL_authorization) this.e.get(i - this.J);
            } else {
                tL_authorization = (TLRPC.TL_authorization) arrayList.get(i - i2);
            }
            hsc hscVar = new hsc();
            hscVar.hash = tL_authorization.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(hscVar, new l39(this, dfVar, tL_authorization, (byte) 12));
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
        z12 z12Var;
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
                String M02 = oo6.M0(2131745109, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M02;
                String[] strArr = {oo6.G(1, "Weeks", new Object[0]), oo6.G(3, "Months", new Object[0]), oo6.G(6, "Months", new Object[0]), oo6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i8 = 0;
                while (i8 < 4) {
                    yi9 yi9Var = new yi9(getParentActivity(), null);
                    float f2 = f;
                    yi9Var.setPadding(an.M(f), 0, an.M(f2), 0);
                    yi9Var.setTag(Integer.valueOf(i8));
                    yi9Var.a(fqd.v0(null, fqd.a7, false), fqd.v0(null, fqd.y5, false));
                    yi9Var.b(strArr[i8], i7 == i8);
                    linearLayout.addView(yi9Var);
                    yi9Var.setBackground(fqd.d0(fqd.v0(null, fqd.c6, false), 2, -1));
                    yi9Var.setOnClickListener(new o59(this, alertDialog$Builder, (byte) 14));
                    i8++;
                    f = f2;
                }
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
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
                        dfVar2.X = oo6.M0(2131754015, null);
                        dfVar2.V = oo6.M0(2131743648, null);
                        M0 = oo6.M0(2131751314, null);
                    } else {
                        dfVar2.X = oo6.M0(2131754025, null);
                        dfVar2.V = oo6.M0(2131754024, null);
                        M0 = oo6.M0(2131743658, null);
                    }
                    alertDialog$Builder2.j(M0, new gsa(this, b));
                    alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                    showDialog(dfVar2);
                    TextView textView = (TextView) dfVar2.d(-1);
                    if (textView != null) {
                        hrd.X(textView, fqd.k7, null);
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
                    TLRPC.User b2 = wp7.w1(this.currentAccount).b2(Long.valueOf(((TL_account.TL_connectedBot) obj).bot_id));
                    if (b2 != null) {
                        String p = nee.p(b2);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) nee.r(b2));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new dbe(w50.i("https://t.me/", p), (xod) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                dl.f0(getParentActivity(), oo6.M0(2131754024, null), oo6.M0(2131754025, null), oo6.V(null, null, 2131754224, spannableStringBuilder), oo6.M0(2131743658, null), new bsa(this, b), this.resourceProvider, false);
                return;
            }
            return;
        }
        if (i >= this.P && i < this.Q) {
            if (getParentActivity() == null || (arrayList = this.f) == null || arrayList.isEmpty()) {
                return;
            }
            int i11 = i - this.P;
            new kk2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i11), new jr7((Object) this, i11, (byte) 21), this.resourceProvider).show();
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
                dfVar3.X = oo6.a0("TerminateWebSessionText", null, 2131743650, tL_webAuthorization.domain);
                dfVar3.V = oo6.M0(2131743649, null);
                CharSequence M03 = oo6.M0(2131751314, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User b22 = wp7.w1(this.currentAccount).b2(Long.valueOf(tL_webAuthorization.bot_id));
                String k = b22 != null ? nee.k(b22, true) : "";
                zk2 zk2Var = new zk2(getParentActivity(), 1);
                zk2Var.setBackgroundDrawable(fqd.L0(false));
                zk2Var.e(oo6.a0("TerminateWebSessionStop", null, 2131743651, k), "", false, false, false);
                zk2Var.setPadding(oo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, oo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                frameLayout.addView(zk2Var, hyg.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                zk2Var.setOnClickListener(new yf(zArr, (byte) 13));
                dfVar3.K = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                dfVar3.X = oo6.M0(2131743653, null);
                dfVar3.V = oo6.M0(2131754026, null);
                charSequence = oo6.M0(2131743658, null);
            }
            alertDialog$Builder3.j(charSequence, new wg(this, i, zArr, b3));
            alertDialog$Builder3.g(oo6.M0(2131752532, null), null);
            showDialog(dfVar3);
            TextView textView2 = (TextView) dfVar3.d(-1);
            if (textView2 != null) {
                hrd.X(textView2, fqd.k7, null);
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
            jsa jsaVar = new jsa(this);
            uqa uqaVar = new uqa(getParentActivity(), false);
            uqaVar.T0 = true;
            Activity parentActivity = getParentActivity();
            uqaVar.k1 = tL_authorization;
            uqaVar.l1 = this;
            uqaVar.D();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
            ti9 ti9Var = new ti9(parentActivity);
            uqaVar.m1 = ti9Var;
            ti9Var.setOnClickListener(new mqa(uqaVar));
            ti9Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(ti9Var, hyg.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            rw2.t(textView3, 2, 20.0f);
            hrd.X(textView3, fqd.A6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, hyg.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            hrd.X(textView4, fqd.s6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, hyg.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((tL_authorization.flags & 1) != 0 ? oo6.M0(2131747391, null) : oo6.x(tL_authorization.date_active, true));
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
                    i3 = fqd.O7;
                    i13 = R.raw.safari_30;
                } else if (lowerCase2.contains("edge")) {
                    i3 = fqd.O7;
                    i13 = R.raw.edge_30;
                } else if (lowerCase2.contains("chrome")) {
                    i3 = fqd.O7;
                } else if (lowerCase2.contains("firefox")) {
                    i3 = fqd.I7;
                    i13 = R.raw.firefox_30;
                } else if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                    int i14 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                    i3 = fqd.O7;
                    i2 = i14;
                    z2 = false;
                    ShapeDrawable I = fqd.I(an.M(42.0f), fqd.v0(null, i3, false));
                    drd M = hrd.M(i3);
                    ti9Var.setBackground(I);
                    hrd.j(ti9Var, I, M, null, null);
                    if (z2) {
                        ti9Var.setImageDrawable(uqaVar.getContext().getDrawable(i2));
                    } else {
                        ti9Var.f(i2, 50, 50, new int[]{0, fqd.v0(null, i3, false)});
                    }
                    z12Var = new z12(parentActivity, false);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tL_authorization.app_name);
                    sb2.append(" ");
                    sb2.append(tL_authorization.app_version);
                    ((TextView) z12Var.d).setText(sb2);
                    Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                    View view = z12Var.c;
                    i4 = fqd.g6;
                    mode = PorterDuff.Mode.SRC_IN;
                    hrd.x((ImageView) view, mutate, i4, null, mode);
                    ((ImageView) view).setImageDrawable(mutate);
                    ((TextView) z12Var.e).setText(oo6.M0(2131754175, null));
                    linearLayout2.addView(z12Var);
                    if (tL_authorization.sim_bind_primary) {
                        z12 z12Var2 = new z12(parentActivity, false);
                        ((TextView) z12Var2.d).setText(oo6.M0(2131744860, null));
                        Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_policy).mutate();
                        View view2 = z12Var2.c;
                        hrd.x((ImageView) view2, mutate2, i4, null, mode);
                        ((ImageView) view2).setImageDrawable(mutate2);
                        ((TextView) z12Var2.e).setText(oo6.M0(2131744859, null));
                        linearLayout2.addView(z12Var2);
                        z12Var.b = true;
                        z12Var = z12Var2;
                    }
                    if (tL_authorization.country.length() != 0) {
                        z12 z12Var3 = new z12(parentActivity, false);
                        ((TextView) z12Var3.d).setText(tL_authorization.country);
                        Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                        View view3 = z12Var3.c;
                        hrd.x((ImageView) view3, mutate3, i4, null, mode);
                        ((ImageView) view3).setImageDrawable(mutate3);
                        ((TextView) z12Var3.e).setText(oo6.M0(2131748396, null));
                        z12Var3.setOnClickListener(new nqa(uqaVar, tL_authorization));
                        z12Var3.setOnLongClickListener(new oqa(uqaVar, tL_authorization));
                        int i15 = fqd.c6;
                        f3a d0 = fqd.d0(fqd.v0(null, i15, false), 2, -1);
                        drd M2 = hrd.M(i15);
                        z12Var3.setBackground(d0);
                        hrd.j(z12Var3, d0, null, M2, null);
                        linearLayout2.addView(z12Var3);
                        z12Var.b = true;
                        z12Var = z12Var3;
                    }
                    if (tL_authorization.ip.length() == 0) {
                        z12 z12Var4 = new z12(parentActivity, false);
                        ((TextView) z12Var4.d).setText(tL_authorization.ip);
                        Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                        View view4 = z12Var4.c;
                        hrd.x((ImageView) view4, mutate4, i4, null, mode);
                        ((ImageView) view4).setImageDrawable(mutate4);
                        ((TextView) z12Var4.e).setText(oo6.M0(2131748744, null));
                        z12Var4.setOnClickListener(new pqa(uqaVar, tL_authorization));
                        z12Var4.setOnLongClickListener(new qqa(uqaVar, tL_authorization));
                        int i16 = fqd.c6;
                        f3a d02 = fqd.d0(fqd.v0(null, i16, false), 2, -1);
                        drd M3 = hrd.M(i16);
                        z12Var4.setBackground(d02);
                        hrd.j(z12Var4, d02, null, M3, null);
                        linearLayout2.addView(z12Var4);
                        z3 = true;
                        z12Var.b = true;
                        z12Var = z12Var4;
                    } else {
                        z3 = true;
                    }
                    i5 = tL_authorization.api_id;
                    if (i5 != 2040 && i5 != 2496) {
                        z12 z12Var5 = new z12(parentActivity, z3);
                        ((TextView) z12Var5.d).setText(oo6.M0(2131754708, null));
                        Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                        View view5 = z12Var5.c;
                        hrd.x((ImageView) view5, mutate5, i4, null, mode);
                        ((ImageView) view5).setImageDrawable(mutate5);
                        ((Switch) z12Var5.f).c(!tL_authorization.encrypted_requests_disabled, false);
                        int i17 = fqd.c6;
                        f3a d03 = fqd.d0(fqd.v0(null, i17, false), 7, -1);
                        drd M4 = hrd.M(i17);
                        z12Var5.setBackground(d03);
                        hrd.j(z12Var5, d03, null, M4, null);
                        z12Var5.setOnClickListener(new rqa(uqaVar, z12Var5, tL_authorization));
                        z12Var.b = true;
                        ((TextView) z12Var5.e).setText(oo6.M0(2131754707, null));
                        linearLayout2.addView(z12Var5);
                        z12Var = z12Var5;
                    }
                    if (tL_authorization.api_id != 22) {
                        z12 z12Var6 = new z12(parentActivity, true);
                        ((TextView) z12Var6.d).setText(oo6.M0(2131754710, null));
                        Drawable mutate6 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                        View view6 = z12Var6.c;
                        hrd.x((ImageView) view6, mutate6, i4, null, mode);
                        ((ImageView) view6).setImageDrawable(mutate6);
                        ((Switch) z12Var6.f).c(!tL_authorization.call_requests_disabled, false);
                        int i18 = fqd.c6;
                        f3a d04 = fqd.d0(fqd.v0(null, i18, false), 7, -1);
                        drd M5 = hrd.M(i18);
                        z12Var6.setBackground(d04);
                        hrd.j(z12Var6, d04, null, M5, null);
                        z12Var6.setOnClickListener(new sqa(uqaVar, z12Var6, tL_authorization));
                        z12Var.b = true;
                        ((TextView) z12Var6.e).setText(oo6.M0(2131754709, null));
                        linearLayout2.addView(z12Var6);
                    }
                    if (!z) {
                        TextView textView5 = new TextView(parentActivity);
                        textView5.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                        textView5.setGravity(17);
                        textView5.setTextSize(1, 14.0f);
                        textView5.setTypeface(an.o());
                        textView5.setText(oo6.M0(2131743654, null));
                        hrd.X(textView5, fqd.Bi, null);
                        int M6 = an.M(24.0f);
                        int i19 = fqd.ea;
                        int v0 = fqd.v0(null, i19, false);
                        int i20 = fqd.X5;
                        int p2 = fr2.p(fqd.v0(null, i20, false), q28.E1);
                        f3a h0 = fqd.h0(M6, M6, M6, M6, v0, p2, p2);
                        drd M7 = hrd.M(i19);
                        drd g = hrd.g(i20, q28.E1);
                        textView5.setBackground(h0);
                        hrd.j(textView5, h0, M7, g, null);
                        linearLayout2.addView(textView5, hyg.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                        textView5.setOnClickListener(new tqa(uqaVar, jsaVar, tL_authorization, this));
                    }
                    ScrollView scrollView = new ScrollView(parentActivity);
                    scrollView.addView(linearLayout2);
                    uqaVar.Q = scrollView;
                    uqaVar.show();
                }
                i2 = i13;
                z2 = true;
                ShapeDrawable I2 = fqd.I(an.M(42.0f), fqd.v0(null, i3, false));
                drd M8 = hrd.M(i3);
                ti9Var.setBackground(I2);
                hrd.j(ti9Var, I2, M8, null, null);
                if (z2) {
                }
                z12Var = new z12(parentActivity, false);
                StringBuilder sb22 = new StringBuilder();
                sb22.append(tL_authorization.app_name);
                sb22.append(" ");
                sb22.append(tL_authorization.app_version);
                ((TextView) z12Var.d).setText(sb22);
                Drawable mutate7 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                View view7 = z12Var.c;
                i4 = fqd.g6;
                mode = PorterDuff.Mode.SRC_IN;
                hrd.x((ImageView) view7, mutate7, i4, null, mode);
                ((ImageView) view7).setImageDrawable(mutate7);
                ((TextView) z12Var.e).setText(oo6.M0(2131754175, null));
                linearLayout2.addView(z12Var);
                if (tL_authorization.sim_bind_primary) {
                }
                if (tL_authorization.country.length() != 0) {
                }
                if (tL_authorization.ip.length() == 0) {
                }
                i5 = tL_authorization.api_id;
                if (i5 != 2040) {
                    z12 z12Var52 = new z12(parentActivity, z3);
                    ((TextView) z12Var52.d).setText(oo6.M0(2131754708, null));
                    Drawable mutate52 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                    View view52 = z12Var52.c;
                    hrd.x((ImageView) view52, mutate52, i4, null, mode);
                    ((ImageView) view52).setImageDrawable(mutate52);
                    ((Switch) z12Var52.f).c(!tL_authorization.encrypted_requests_disabled, false);
                    int i172 = fqd.c6;
                    f3a d032 = fqd.d0(fqd.v0(null, i172, false), 7, -1);
                    drd M42 = hrd.M(i172);
                    z12Var52.setBackground(d032);
                    hrd.j(z12Var52, d032, null, M42, null);
                    z12Var52.setOnClickListener(new rqa(uqaVar, z12Var52, tL_authorization));
                    z12Var.b = true;
                    ((TextView) z12Var52.e).setText(oo6.M0(2131754707, null));
                    linearLayout2.addView(z12Var52);
                    z12Var = z12Var52;
                }
                if (tL_authorization.api_id != 22) {
                }
                if (!z) {
                }
                ScrollView scrollView2 = new ScrollView(parentActivity);
                scrollView2.addView(linearLayout2);
                uqaVar.Q = scrollView2;
                uqaVar.show();
            }
            if (lowerCase.contains("ubuntu")) {
                i3 = fqd.N7;
                i13 = R.raw.ubuntu_30;
            } else if (lowerCase.contains("linux")) {
                i3 = fqd.N7;
                i13 = R.raw.linux_30;
            } else {
                if (!lowerCase.contains("ios")) {
                    boolean contains2 = lowerCase.contains("windows");
                    i2 = R.raw.windows_30;
                    if (contains2) {
                        i3 = fqd.M7;
                    } else if (lowerCase.contains("macos")) {
                        i3 = fqd.M7;
                        i13 = R.raw.mac_30;
                    } else if (lowerCase.contains("android")) {
                        i3 = fqd.L7;
                        i13 = R.raw.android_30;
                    } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                        i3 = fqd.M7;
                    } else {
                        i3 = fqd.O7;
                    }
                    z2 = true;
                    ShapeDrawable I22 = fqd.I(an.M(42.0f), fqd.v0(null, i3, false));
                    drd M82 = hrd.M(i3);
                    ti9Var.setBackground(I22);
                    hrd.j(ti9Var, I22, M82, null, null);
                    if (z2) {
                    }
                    z12Var = new z12(parentActivity, false);
                    StringBuilder sb222 = new StringBuilder();
                    sb222.append(tL_authorization.app_name);
                    sb222.append(" ");
                    sb222.append(tL_authorization.app_version);
                    ((TextView) z12Var.d).setText(sb222);
                    Drawable mutate72 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                    View view72 = z12Var.c;
                    i4 = fqd.g6;
                    mode = PorterDuff.Mode.SRC_IN;
                    hrd.x((ImageView) view72, mutate72, i4, null, mode);
                    ((ImageView) view72).setImageDrawable(mutate72);
                    ((TextView) z12Var.e).setText(oo6.M0(2131754175, null));
                    linearLayout2.addView(z12Var);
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
                    uqaVar.Q = scrollView22;
                    uqaVar.show();
                }
                i13 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                i3 = fqd.N7;
            }
            i2 = i13;
            z2 = true;
            ShapeDrawable I222 = fqd.I(an.M(42.0f), fqd.v0(null, i3, false));
            drd M822 = hrd.M(i3);
            ti9Var.setBackground(I222);
            hrd.j(ti9Var, I222, M822, null, null);
            if (z2) {
            }
            z12Var = new z12(parentActivity, false);
            StringBuilder sb2222 = new StringBuilder();
            sb2222.append(tL_authorization.app_name);
            sb2222.append(" ");
            sb2222.append(tL_authorization.app_version);
            ((TextView) z12Var.d).setText(sb2222);
            Drawable mutate722 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view722 = z12Var.c;
            i4 = fqd.g6;
            mode = PorterDuff.Mode.SRC_IN;
            hrd.x((ImageView) view722, mutate722, i4, null, mode);
            ((ImageView) view722).setImageDrawable(mutate722);
            ((TextView) z12Var.e).setText(oo6.M0(2131754175, null));
            linearLayout2.addView(z12Var);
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
            uqaVar.Q = scrollView222;
            uqaVar.show();
        }
    }

    public final /* synthetic */ void u0() {
        r61.a(this.currentAccount).b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            stc stcVar = new stc();
            stcVar.bot = wp7.w1(this.currentAccount).s1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            stcVar.deleted = true;
            stcVar.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(stcVar, new dsa(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new mvc(), new dsa(this, b));
    }

    public final /* synthetic */ void w0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            sgc sgcVar = (sgc) tLObject;
            wp7.w1(this.currentAccount).q4(sgcVar.users, false);
            arrayList.addAll(sgcVar.authorizations);
            z0();
        }
        msa msaVar = this.a;
        if (msaVar != null) {
            msaVar.f();
        }
        p39 p39Var = this.b0;
        if (p39Var != null) {
            p39Var.a();
        }
        int i = this.Y;
        if (i > 0) {
            int i2 = i - 1;
            this.Y = i2;
            if (i2 > 0) {
                an.i3(new esa(this, z, (byte) 0), 2500L);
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
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new sqc((byte) 6), new RequestDelegate(this) { // from class: hsa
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
                            an.h3(new Runnable() { // from class: csa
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
                                                p39 p39Var = sessionsActivity2.b0;
                                                if (p39Var != null) {
                                                    p39Var.a();
                                                }
                                            }
                                            msa msaVar = sessionsActivity2.a;
                                            if (msaVar != null) {
                                                msaVar.f();
                                            }
                                            p39 p39Var2 = sessionsActivity2.b0;
                                            if (p39Var2 != null) {
                                                p39Var2.a();
                                            }
                                            int i2 = sessionsActivity2.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.Y = i3;
                                                if (i3 > 0) {
                                                    an.i3(new esa(sessionsActivity2, z3, (byte) 1), 2500L);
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
                            an.h3(new Runnable() { // from class: csa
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
                                                p39 p39Var = sessionsActivity22.b0;
                                                if (p39Var != null) {
                                                    p39Var.a();
                                                }
                                            }
                                            msa msaVar = sessionsActivity22.a;
                                            if (msaVar != null) {
                                                msaVar.f();
                                            }
                                            p39 p39Var2 = sessionsActivity22.b0;
                                            if (p39Var2 != null) {
                                                p39Var2.a();
                                            }
                                            int i2 = sessionsActivity22.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.Y = i3;
                                                if (i3 > 0) {
                                                    an.i3(new esa(sessionsActivity22, z32, (byte) 1), 2500L);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new vqc(), new RequestDelegate(this) { // from class: hsa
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
                        an.h3(new Runnable() { // from class: csa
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
                                            p39 p39Var = sessionsActivity22.b0;
                                            if (p39Var != null) {
                                                p39Var.a();
                                            }
                                        }
                                        msa msaVar = sessionsActivity22.a;
                                        if (msaVar != null) {
                                            msaVar.f();
                                        }
                                        p39 p39Var2 = sessionsActivity22.b0;
                                        if (p39Var2 != null) {
                                            p39Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                an.i3(new esa(sessionsActivity22, z32, (byte) 1), 2500L);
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
                        an.h3(new Runnable() { // from class: csa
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
                                            p39 p39Var = sessionsActivity22.b0;
                                            if (p39Var != null) {
                                                p39Var.a();
                                            }
                                        }
                                        msa msaVar = sessionsActivity22.a;
                                        if (msaVar != null) {
                                            msaVar.f();
                                        }
                                        p39 p39Var2 = sessionsActivity22.b0;
                                        if (p39Var2 != null) {
                                            p39Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                an.i3(new esa(sessionsActivity22, z32, (byte) 1), 2500L);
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
        if (!this.w && getMessagesController().r4.Z0.f) {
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
