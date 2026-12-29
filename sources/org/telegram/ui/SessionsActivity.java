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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements ax7 {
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
    public n82 a;
    public boolean a0;
    public le8 b;
    public vx8 b0;
    public h64 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public isb h;
    public boolean n;
    public tka r;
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
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.j7));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new lp4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        gva gvaVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            gvaVar.setTitle(fj6.M0(2131742222, null));
        } else {
            gvaVar.setTitle(fj6.M0(2131751378, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 17));
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new n82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        h64 h64Var = new h64(context, null);
        this.c = h64Var;
        h64Var.b();
        le8 le8Var = new le8((byte) 5, context, this);
        this.b = le8Var;
        le8Var.z1();
        this.b.setLayoutManager(new lt((byte) 16, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        le8 le8Var2 = this.b;
        le8Var2.a2 = true;
        le8Var2.b2 = false;
        frameLayout.addView(le8Var2, euh.c(-1.0f, -1));
        frameLayout.addView(this.c, euh.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        this.b.setItemAnimator(re3Var);
        this.b.setOnItemClickListener(new c99(this, (byte) 9));
        if (!z) {
            tka tkaVar = new tka(this, context);
            this.r = tkaVar;
            frameLayout.addView(tkaVar, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        z0();
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.w0) {
            x0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 16, new Class[]{nke.class, bm5.class, gja.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        int i = yle.j7;
        arrayList.add(new cne(this.b, 262148, new Class[]{nke.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.b, 262148, new Class[]{nke.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.k6));
        arrayList.add(new cne(this.b, 262144, new Class[]{gja.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (bne) null, yle.C6));
        arrayList.add(new cne(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (bne) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        tka tkaVar = this.r;
        if (tkaVar != null) {
            tkaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        byte b = 0;
        x0(false);
        if (!this.w) {
            q51.a(this.currentAccount).c(new mka(this, b));
        }
        ex7.f(this.currentAccount).b(this, ex7.w0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.w0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        tka tkaVar = this.r;
        if (tkaVar != null) {
            tkaVar.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        tka tkaVar = this.r;
        if (tkaVar != null) {
            tkaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            cc1.r0(getParentActivity(), 2, new xka(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = nm.X2(fj6.M0(2131746034, null));
        alertDialog$Builder.j(fj6.M0(2131746832, null), new rka(this, b));
        alertDialog$Builder.g(fj6.M0(2131751695, null), null);
        int i2 = yle.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, yle.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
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
            if (childAt instanceof zka) {
                ((zka) childAt).b.invalidate();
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new srd(), new oka(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new tod(), new oka(this, (byte) 3));
        }
    }

    public final void s0(int i, boolean[] zArr) {
        isb isbVar;
        if (getParentActivity() != null) {
            ze zeVar = new ze(3, null, getParentActivity());
            zeVar.m0 = false;
            zeVar.show();
            int i2 = this.N;
            ArrayList arrayList = this.d;
            if (this.w) {
                y4d y4dVar = (y4d) arrayList.get(i - i2);
                sod sodVar = new sod();
                sodVar.hash = y4dVar.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(sodVar, new pc8((Object) this, (Object) zeVar, (Object) y4dVar, (byte) 16));
                if (zArr[0]) {
                    mk7.w1(this.currentAccount).u(y4dVar.bot_id);
                    return;
                }
                return;
            }
            if (i < i2 || i >= this.O) {
                isbVar = (isb) this.e.get(i - this.J);
            } else {
                isbVar = (isb) arrayList.get(i - i2);
            }
            pod podVar = new pod();
            podVar.hash = isbVar.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(podVar, new pc8((Object) this, (Object) zeVar, (Object) isbVar, (byte) 15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0(int i) {
        CharSequence charSequence;
        isb isbVar;
        boolean z;
        String str;
        int i2;
        int i3;
        boolean z2;
        g02 g02Var;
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
                String M02 = fj6.M0(2131745076, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M02;
                String[] strArr = {fj6.G(1, "Weeks", new Object[0]), fj6.G(3, "Months", new Object[0]), fj6.G(6, "Months", new Object[0]), fj6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i8 = 0;
                while (i8 < 4) {
                    qc9 qc9Var = new qc9(getParentActivity(), null);
                    float f2 = f;
                    qc9Var.setPadding(nm.M(f), 0, nm.M(f2), 0);
                    qc9Var.setTag(Integer.valueOf(i8));
                    qc9Var.a(yle.v0(null, yle.a7, false), yle.v0(null, yle.y5, false));
                    qc9Var.b(strArr[i8], i7 == i8);
                    linearLayout.addView(qc9Var);
                    qc9Var.setBackground(yle.d0(yle.v0(null, yle.c6, false), 2, -1));
                    qc9Var.setOnClickListener(new rz8(this, alertDialog$Builder, (byte) 14));
                    i8++;
                    f = f2;
                }
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                showDialog(zeVar);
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
                    ze zeVar2 = alertDialog$Builder2.a;
                    if (z4) {
                        zeVar2.X = fj6.M0(2131754015, null);
                        zeVar2.V = fj6.M0(2131743614, null);
                        M0 = fj6.M0(2131751314, null);
                    } else {
                        zeVar2.X = fj6.M0(2131754025, null);
                        zeVar2.V = fj6.M0(2131754024, null);
                        M0 = fj6.M0(2131743624, null);
                    }
                    alertDialog$Builder2.j(M0, new rka(this, b));
                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                    showDialog(zeVar2);
                    TextView textView = (TextView) zeVar2.d(-1);
                    if (textView != null) {
                        ane.X(textView, yle.k7, null);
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
                    k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(((xzb) obj).bot_id));
                    if (b2 != null) {
                        String p = faf.p(b2);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) faf.r(b2));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new z6f(h50.i("https://t.me/", p), (oke) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                qk.f0(getParentActivity(), fj6.M0(2131754024, null), fj6.M0(2131754025, null), fj6.V(null, null, 2131754224, spannableStringBuilder), fj6.M0(2131743624, null), new mka(this, b), this.resourceProvider, false);
                return;
            }
            return;
        }
        if (i >= this.P && i < this.Q) {
            if (getParentActivity() == null || (arrayList = this.f) == null || arrayList.isEmpty()) {
                return;
            }
            int i11 = i - this.P;
            new zh2(getParentActivity(), (xzb) this.f.get(i11), new yl7((Object) this, i11, (byte) 21), this.resourceProvider).show();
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
            ze zeVar3 = alertDialog$Builder3.a;
            if (z4) {
                y4d y4dVar = (y4d) arrayList4.get(i - this.N);
                zeVar3.X = fj6.a0("TerminateWebSessionText", null, 2131743616, y4dVar.domain);
                zeVar3.V = fj6.M0(2131743615, null);
                CharSequence M03 = fj6.M0(2131751314, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                k2d b22 = mk7.w1(this.currentAccount).b2(Long.valueOf(y4dVar.bot_id));
                String k = b22 != null ? faf.k(b22, true) : "";
                oi2 oi2Var = new oi2(getParentActivity(), 1);
                oi2Var.setBackgroundDrawable(yle.L0(false));
                oi2Var.e(fj6.a0("TerminateWebSessionStop", null, 2131743617, k), "", false, false, false);
                oi2Var.setPadding(fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                frameLayout.addView(oi2Var, euh.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                oi2Var.setOnClickListener(new kf(zArr, (byte) 13));
                zeVar3.K = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                zeVar3.X = fj6.M0(2131743619, null);
                zeVar3.V = fj6.M0(2131754026, null);
                charSequence = fj6.M0(2131743624, null);
            }
            alertDialog$Builder3.j(charSequence, new tg(this, i, zArr, b3));
            alertDialog$Builder3.g(fj6.M0(2131752532, null), null);
            showDialog(zeVar3);
            TextView textView2 = (TextView) zeVar3.d(-1);
            if (textView2 != null) {
                ane.X(textView2, yle.k7, null);
                return;
            }
            return;
        }
        if (i == this.y) {
            isbVar = this.h;
            z = true;
        } else {
            int i12 = this.N;
            isbVar = (i < i12 || i >= this.O) ? (isb) this.e.get(i - this.J) : (isb) arrayList4.get(i - i12);
            z = false;
        }
        if (isbVar != null) {
            vka vkaVar = new vka(this);
            fja fjaVar = new fja(getParentActivity(), false);
            fjaVar.T0 = true;
            Activity parentActivity = getParentActivity();
            fjaVar.k1 = isbVar;
            fjaVar.l1 = this;
            fjaVar.D();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            lc9 lc9Var = new lc9(parentActivity);
            fjaVar.m1 = lc9Var;
            lc9Var.setOnClickListener(new g6(fjaVar, (byte) 15));
            lc9Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(lc9Var, euh.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            eu2.t(textView3, 2, 20.0f);
            ane.X(textView3, yle.A6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, euh.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            ane.X(textView4, yle.s6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, euh.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((isbVar.flags & 1) != 0 ? fj6.M0(2131747358, null) : fj6.x(isbVar.date_active, true));
            StringBuilder sb = new StringBuilder();
            if (isbVar.device_model.length() != 0) {
                sb.append(isbVar.device_model);
            }
            if (sb.length() == 0) {
                if (isbVar.platform.length() != 0) {
                    sb.append(isbVar.platform);
                }
                if (isbVar.system_version.length() != 0) {
                    if (isbVar.platform.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append(isbVar.system_version);
                }
            }
            textView3.setText(sb);
            String lowerCase = isbVar.platform.toLowerCase();
            if (lowerCase.isEmpty()) {
                lowerCase = isbVar.system_version.toLowerCase();
            }
            String lowerCase2 = isbVar.device_model.toLowerCase();
            boolean contains = lowerCase.contains("android");
            int i13 = R.raw.chrome_30;
            if ((!contains && !lowerCase.contains("ios")) || ((str = isbVar.app_name) != null && str.toLowerCase().contains("web"))) {
                if (lowerCase2.contains("safari")) {
                    i3 = yle.O7;
                    i13 = R.raw.safari_30;
                } else if (lowerCase2.contains("edge")) {
                    i3 = yle.O7;
                    i13 = R.raw.edge_30;
                } else if (lowerCase2.contains("chrome")) {
                    i3 = yle.O7;
                } else if (lowerCase2.contains("firefox")) {
                    i3 = yle.I7;
                    i13 = R.raw.firefox_30;
                } else if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                    int i14 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                    i3 = yle.O7;
                    i2 = i14;
                    z2 = false;
                    ShapeDrawable I = yle.I(nm.M(42.0f), yle.v0(null, i3, false));
                    wme M = ane.M(i3);
                    lc9Var.setBackground(I);
                    ane.j(lc9Var, I, M, null, null);
                    if (z2) {
                        lc9Var.setImageDrawable(fjaVar.getContext().getDrawable(i2));
                    } else {
                        lc9Var.f(i2, 50, 50, new int[]{0, yle.v0(null, i3, false)});
                    }
                    g02Var = new g02(parentActivity, false);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(isbVar.app_name);
                    sb2.append(" ");
                    sb2.append(isbVar.app_version);
                    ((TextView) g02Var.d).setText(sb2);
                    Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                    View view = g02Var.c;
                    i4 = yle.g6;
                    mode = PorterDuff.Mode.SRC_IN;
                    ane.x((ImageView) view, mutate, i4, null, mode);
                    ((ImageView) view).setImageDrawable(mutate);
                    ((TextView) g02Var.e).setText(fj6.M0(2131754175, null));
                    linearLayout2.addView(g02Var);
                    if (isbVar.sim_bind_primary) {
                        g02 g02Var2 = new g02(parentActivity, false);
                        ((TextView) g02Var2.d).setText(fj6.M0(2131744827, null));
                        Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_policy).mutate();
                        View view2 = g02Var2.c;
                        ane.x((ImageView) view2, mutate2, i4, null, mode);
                        ((ImageView) view2).setImageDrawable(mutate2);
                        ((TextView) g02Var2.e).setText(fj6.M0(2131744826, null));
                        linearLayout2.addView(g02Var2);
                        g02Var.b = true;
                        g02Var = g02Var2;
                    }
                    if (isbVar.country.length() != 0) {
                        g02 g02Var3 = new g02(parentActivity, false);
                        ((TextView) g02Var3.d).setText(isbVar.country);
                        Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                        View view3 = g02Var3.c;
                        ane.x((ImageView) view3, mutate3, i4, null, mode);
                        ((ImageView) view3).setImageDrawable(mutate3);
                        ((TextView) g02Var3.e).setText(fj6.M0(2131748363, null));
                        byte b4 = 0;
                        g02Var3.setOnClickListener(new cja(fjaVar, isbVar, b4));
                        g02Var3.setOnLongClickListener(new dja(fjaVar, isbVar, b4));
                        int i15 = yle.c6;
                        qw9 d0 = yle.d0(yle.v0(null, i15, false), 2, -1);
                        wme M2 = ane.M(i15);
                        g02Var3.setBackground(d0);
                        ane.j(g02Var3, d0, null, M2, null);
                        linearLayout2.addView(g02Var3);
                        g02Var.b = true;
                        g02Var = g02Var3;
                    }
                    if (isbVar.ip.length() == 0) {
                        g02 g02Var4 = new g02(parentActivity, false);
                        ((TextView) g02Var4.d).setText(isbVar.ip);
                        Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                        View view4 = g02Var4.c;
                        ane.x((ImageView) view4, mutate4, i4, null, mode);
                        ((ImageView) view4).setImageDrawable(mutate4);
                        ((TextView) g02Var4.e).setText(fj6.M0(2131748744, null));
                        byte b5 = 1;
                        g02Var4.setOnClickListener(new cja(fjaVar, isbVar, b5));
                        g02Var4.setOnLongClickListener(new dja(fjaVar, isbVar, b5));
                        int i16 = yle.c6;
                        qw9 d02 = yle.d0(yle.v0(null, i16, false), 2, -1);
                        wme M3 = ane.M(i16);
                        g02Var4.setBackground(d02);
                        ane.j(g02Var4, d02, null, M3, null);
                        linearLayout2.addView(g02Var4);
                        z3 = true;
                        g02Var.b = true;
                        g02Var = g02Var4;
                    } else {
                        z3 = true;
                    }
                    i5 = isbVar.api_id;
                    if (i5 != 2040 && i5 != 2496) {
                        g02 g02Var5 = new g02(parentActivity, z3);
                        ((TextView) g02Var5.d).setText(fj6.M0(2131754708, null));
                        Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                        View view5 = g02Var5.c;
                        ane.x((ImageView) view5, mutate5, i4, null, mode);
                        ((ImageView) view5).setImageDrawable(mutate5);
                        ((Switch) g02Var5.f).c(!isbVar.encrypted_requests_disabled, false);
                        int i17 = yle.c6;
                        qw9 d03 = yle.d0(yle.v0(null, i17, false), 7, -1);
                        wme M4 = ane.M(i17);
                        g02Var5.setBackground(d03);
                        ane.j(g02Var5, d03, null, M4, null);
                        g02Var5.setOnClickListener(new eja(fjaVar, g02Var5, isbVar, (byte) 0));
                        g02Var.b = true;
                        ((TextView) g02Var5.e).setText(fj6.M0(2131754707, null));
                        linearLayout2.addView(g02Var5);
                        g02Var = g02Var5;
                    }
                    if (isbVar.api_id != 22) {
                        g02 g02Var6 = new g02(parentActivity, true);
                        ((TextView) g02Var6.d).setText(fj6.M0(2131754710, null));
                        Drawable mutate6 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                        View view6 = g02Var6.c;
                        ane.x((ImageView) view6, mutate6, i4, null, mode);
                        ((ImageView) view6).setImageDrawable(mutate6);
                        ((Switch) g02Var6.f).c(!isbVar.call_requests_disabled, false);
                        int i18 = yle.c6;
                        qw9 d04 = yle.d0(yle.v0(null, i18, false), 7, -1);
                        wme M5 = ane.M(i18);
                        g02Var6.setBackground(d04);
                        ane.j(g02Var6, d04, null, M5, null);
                        g02Var6.setOnClickListener(new eja(fjaVar, g02Var6, isbVar, (byte) 1));
                        g02Var.b = true;
                        ((TextView) g02Var6.e).setText(fj6.M0(2131754709, null));
                        linearLayout2.addView(g02Var6);
                    }
                    if (!z) {
                        TextView textView5 = new TextView(parentActivity);
                        textView5.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                        textView5.setGravity(17);
                        textView5.setTextSize(1, 14.0f);
                        textView5.setTypeface(nm.o());
                        textView5.setText(fj6.M0(2131743620, null));
                        ane.X(textView5, yle.Bi, null);
                        int M6 = nm.M(24.0f);
                        int i19 = yle.ea;
                        int v0 = yle.v0(null, i19, false);
                        int i20 = yle.X5;
                        int p2 = so2.p(yle.v0(null, i20, false), ex7.E1);
                        qw9 h0 = yle.h0(M6, M6, M6, M6, v0, p2, p2);
                        wme M7 = ane.M(i19);
                        wme g = ane.g(i20, ex7.E1);
                        textView5.setBackground(h0);
                        ane.j(textView5, h0, M7, g, null);
                        linearLayout2.addView(textView5, euh.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                        textView5.setOnClickListener(new ns(fjaVar, vkaVar, isbVar, this));
                    }
                    ScrollView scrollView = new ScrollView(parentActivity);
                    scrollView.addView(linearLayout2);
                    fjaVar.Q = scrollView;
                    fjaVar.show();
                }
                i2 = i13;
                z2 = true;
                ShapeDrawable I2 = yle.I(nm.M(42.0f), yle.v0(null, i3, false));
                wme M8 = ane.M(i3);
                lc9Var.setBackground(I2);
                ane.j(lc9Var, I2, M8, null, null);
                if (z2) {
                }
                g02Var = new g02(parentActivity, false);
                StringBuilder sb22 = new StringBuilder();
                sb22.append(isbVar.app_name);
                sb22.append(" ");
                sb22.append(isbVar.app_version);
                ((TextView) g02Var.d).setText(sb22);
                Drawable mutate7 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                View view7 = g02Var.c;
                i4 = yle.g6;
                mode = PorterDuff.Mode.SRC_IN;
                ane.x((ImageView) view7, mutate7, i4, null, mode);
                ((ImageView) view7).setImageDrawable(mutate7);
                ((TextView) g02Var.e).setText(fj6.M0(2131754175, null));
                linearLayout2.addView(g02Var);
                if (isbVar.sim_bind_primary) {
                }
                if (isbVar.country.length() != 0) {
                }
                if (isbVar.ip.length() == 0) {
                }
                i5 = isbVar.api_id;
                if (i5 != 2040) {
                    g02 g02Var52 = new g02(parentActivity, z3);
                    ((TextView) g02Var52.d).setText(fj6.M0(2131754708, null));
                    Drawable mutate52 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                    View view52 = g02Var52.c;
                    ane.x((ImageView) view52, mutate52, i4, null, mode);
                    ((ImageView) view52).setImageDrawable(mutate52);
                    ((Switch) g02Var52.f).c(!isbVar.encrypted_requests_disabled, false);
                    int i172 = yle.c6;
                    qw9 d032 = yle.d0(yle.v0(null, i172, false), 7, -1);
                    wme M42 = ane.M(i172);
                    g02Var52.setBackground(d032);
                    ane.j(g02Var52, d032, null, M42, null);
                    g02Var52.setOnClickListener(new eja(fjaVar, g02Var52, isbVar, (byte) 0));
                    g02Var.b = true;
                    ((TextView) g02Var52.e).setText(fj6.M0(2131754707, null));
                    linearLayout2.addView(g02Var52);
                    g02Var = g02Var52;
                }
                if (isbVar.api_id != 22) {
                }
                if (!z) {
                }
                ScrollView scrollView2 = new ScrollView(parentActivity);
                scrollView2.addView(linearLayout2);
                fjaVar.Q = scrollView2;
                fjaVar.show();
            }
            if (lowerCase.contains("ubuntu")) {
                i3 = yle.N7;
                i13 = R.raw.ubuntu_30;
            } else if (lowerCase.contains("linux")) {
                i3 = yle.N7;
                i13 = R.raw.linux_30;
            } else {
                if (!lowerCase.contains("ios")) {
                    boolean contains2 = lowerCase.contains("windows");
                    i2 = R.raw.windows_30;
                    if (contains2) {
                        i3 = yle.M7;
                    } else if (lowerCase.contains("macos")) {
                        i3 = yle.M7;
                        i13 = R.raw.mac_30;
                    } else if (lowerCase.contains("android")) {
                        i3 = yle.L7;
                        i13 = R.raw.android_30;
                    } else if (isbVar.app_name.toLowerCase().contains("desktop")) {
                        i3 = yle.M7;
                    } else {
                        i3 = yle.O7;
                    }
                    z2 = true;
                    ShapeDrawable I22 = yle.I(nm.M(42.0f), yle.v0(null, i3, false));
                    wme M82 = ane.M(i3);
                    lc9Var.setBackground(I22);
                    ane.j(lc9Var, I22, M82, null, null);
                    if (z2) {
                    }
                    g02Var = new g02(parentActivity, false);
                    StringBuilder sb222 = new StringBuilder();
                    sb222.append(isbVar.app_name);
                    sb222.append(" ");
                    sb222.append(isbVar.app_version);
                    ((TextView) g02Var.d).setText(sb222);
                    Drawable mutate72 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                    View view72 = g02Var.c;
                    i4 = yle.g6;
                    mode = PorterDuff.Mode.SRC_IN;
                    ane.x((ImageView) view72, mutate72, i4, null, mode);
                    ((ImageView) view72).setImageDrawable(mutate72);
                    ((TextView) g02Var.e).setText(fj6.M0(2131754175, null));
                    linearLayout2.addView(g02Var);
                    if (isbVar.sim_bind_primary) {
                    }
                    if (isbVar.country.length() != 0) {
                    }
                    if (isbVar.ip.length() == 0) {
                    }
                    i5 = isbVar.api_id;
                    if (i5 != 2040) {
                    }
                    if (isbVar.api_id != 22) {
                    }
                    if (!z) {
                    }
                    ScrollView scrollView22 = new ScrollView(parentActivity);
                    scrollView22.addView(linearLayout2);
                    fjaVar.Q = scrollView22;
                    fjaVar.show();
                }
                i13 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                i3 = yle.N7;
            }
            i2 = i13;
            z2 = true;
            ShapeDrawable I222 = yle.I(nm.M(42.0f), yle.v0(null, i3, false));
            wme M822 = ane.M(i3);
            lc9Var.setBackground(I222);
            ane.j(lc9Var, I222, M822, null, null);
            if (z2) {
            }
            g02Var = new g02(parentActivity, false);
            StringBuilder sb2222 = new StringBuilder();
            sb2222.append(isbVar.app_name);
            sb2222.append(" ");
            sb2222.append(isbVar.app_version);
            ((TextView) g02Var.d).setText(sb2222);
            Drawable mutate722 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view722 = g02Var.c;
            i4 = yle.g6;
            mode = PorterDuff.Mode.SRC_IN;
            ane.x((ImageView) view722, mutate722, i4, null, mode);
            ((ImageView) view722).setImageDrawable(mutate722);
            ((TextView) g02Var.e).setText(fj6.M0(2131754175, null));
            linearLayout2.addView(g02Var);
            if (isbVar.sim_bind_primary) {
            }
            if (isbVar.country.length() != 0) {
            }
            if (isbVar.ip.length() == 0) {
            }
            i5 = isbVar.api_id;
            if (i5 != 2040) {
            }
            if (isbVar.api_id != 22) {
            }
            if (!z) {
            }
            ScrollView scrollView222 = new ScrollView(parentActivity);
            scrollView222.addView(linearLayout2);
            fjaVar.Q = scrollView222;
            fjaVar.show();
        }
    }

    public final /* synthetic */ void u0() {
        q51.a(this.currentAccount).b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            aqd aqdVar = new aqd();
            aqdVar.bot = mk7.w1(this.currentAccount).s1(((xzb) this.f.get(0)).bot_id);
            aqdVar.deleted = true;
            aqdVar.recipients = new t4c();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(aqdVar, new oka(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new srd(), new oka(this, b));
    }

    public final /* synthetic */ void w0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            n7d n7dVar = (n7d) tLObject;
            mk7.w1(this.currentAccount).o4(n7dVar.users, false);
            arrayList.addAll(n7dVar.authorizations);
            z0();
        }
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
        vx8 vx8Var = this.b0;
        if (vx8Var != null) {
            vx8Var.a();
        }
        int i = this.Y;
        if (i > 0) {
            int i2 = i - 1;
            this.Y = i2;
            if (i2 > 0) {
                nm.i3(new pka(this, z, (byte) 0), 2500L);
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
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new cnd((byte) 11), new RequestDelegate(this) { // from class: ska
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
                            nm.h3(new Runnable() { // from class: nka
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
                                                s5d s5dVar = (s5d) tLObject2;
                                                int size = s5dVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    isb isbVar = s5dVar.authorizations.get(i);
                                                    if ((isbVar.flags & 1) != 0) {
                                                        sessionsActivity2.h = isbVar;
                                                    } else if (isbVar.password_pending) {
                                                        arrayList.add(isbVar);
                                                    } else {
                                                        arrayList2.add(isbVar);
                                                    }
                                                }
                                                sessionsActivity2.s = s5dVar.authorization_ttl_days;
                                                sessionsActivity2.z0();
                                                vx8 vx8Var = sessionsActivity2.b0;
                                                if (vx8Var != null) {
                                                    vx8Var.a();
                                                }
                                            }
                                            n82 n82Var = sessionsActivity2.a;
                                            if (n82Var != null) {
                                                n82Var.f();
                                            }
                                            vx8 vx8Var2 = sessionsActivity2.b0;
                                            if (vx8Var2 != null) {
                                                vx8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.Y = i3;
                                                if (i3 > 0) {
                                                    nm.i3(new pka(sessionsActivity2, z3, (byte) 1), 2500L);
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
                            nm.h3(new Runnable() { // from class: nka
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
                                                s5d s5dVar = (s5d) tLObject2;
                                                int size = s5dVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    isb isbVar = s5dVar.authorizations.get(i);
                                                    if ((isbVar.flags & 1) != 0) {
                                                        sessionsActivity22.h = isbVar;
                                                    } else if (isbVar.password_pending) {
                                                        arrayList.add(isbVar);
                                                    } else {
                                                        arrayList2.add(isbVar);
                                                    }
                                                }
                                                sessionsActivity22.s = s5dVar.authorization_ttl_days;
                                                sessionsActivity22.z0();
                                                vx8 vx8Var = sessionsActivity22.b0;
                                                if (vx8Var != null) {
                                                    vx8Var.a();
                                                }
                                            }
                                            n82 n82Var = sessionsActivity22.a;
                                            if (n82Var != null) {
                                                n82Var.f();
                                            }
                                            vx8 vx8Var2 = sessionsActivity22.b0;
                                            if (vx8Var2 != null) {
                                                vx8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.Y = i3;
                                                if (i3 > 0) {
                                                    nm.i3(new pka(sessionsActivity22, z32, (byte) 1), 2500L);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new cnd((byte) 2), new RequestDelegate(this) { // from class: ska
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
                        nm.h3(new Runnable() { // from class: nka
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
                                            s5d s5dVar = (s5d) tLObject2;
                                            int size = s5dVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                isb isbVar = s5dVar.authorizations.get(i);
                                                if ((isbVar.flags & 1) != 0) {
                                                    sessionsActivity22.h = isbVar;
                                                } else if (isbVar.password_pending) {
                                                    arrayList.add(isbVar);
                                                } else {
                                                    arrayList2.add(isbVar);
                                                }
                                            }
                                            sessionsActivity22.s = s5dVar.authorization_ttl_days;
                                            sessionsActivity22.z0();
                                            vx8 vx8Var = sessionsActivity22.b0;
                                            if (vx8Var != null) {
                                                vx8Var.a();
                                            }
                                        }
                                        n82 n82Var = sessionsActivity22.a;
                                        if (n82Var != null) {
                                            n82Var.f();
                                        }
                                        vx8 vx8Var2 = sessionsActivity22.b0;
                                        if (vx8Var2 != null) {
                                            vx8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                nm.i3(new pka(sessionsActivity22, z32, (byte) 1), 2500L);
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
                        nm.h3(new Runnable() { // from class: nka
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
                                            s5d s5dVar = (s5d) tLObject2;
                                            int size = s5dVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                isb isbVar = s5dVar.authorizations.get(i);
                                                if ((isbVar.flags & 1) != 0) {
                                                    sessionsActivity22.h = isbVar;
                                                } else if (isbVar.password_pending) {
                                                    arrayList.add(isbVar);
                                                } else {
                                                    arrayList2.add(isbVar);
                                                }
                                            }
                                            sessionsActivity22.s = s5dVar.authorization_ttl_days;
                                            sessionsActivity22.z0();
                                            vx8 vx8Var = sessionsActivity22.b0;
                                            if (vx8Var != null) {
                                                vx8Var.a();
                                            }
                                        }
                                        n82 n82Var = sessionsActivity22.a;
                                        if (n82Var != null) {
                                            n82Var.f();
                                        }
                                        vx8 vx8Var2 = sessionsActivity22.b0;
                                        if (vx8Var2 != null) {
                                            vx8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                nm.i3(new pka(sessionsActivity22, z32, (byte) 1), 2500L);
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
        if (!this.w && getMessagesController().r4.b1.f) {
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
