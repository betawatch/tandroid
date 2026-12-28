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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements uv7 {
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
    public m82 a;
    public boolean a0;
    public sc8 b;
    public dw8 b0;
    public g64 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public aqb h;
    public boolean n;
    public zia r;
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
        hashSet.add(Integer.valueOf(aje.qj));
        hashSet.add(Integer.valueOf(aje.j7));
        hashSet.add(Integer.valueOf(aje.oj));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new kp4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        mta mtaVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            mtaVar.setTitle(ki6.M0(2131742257, null));
        } else {
            mtaVar.setTitle(ki6.M0(2131751378, null));
        }
        byte b = 16;
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, b));
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new m82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g64 g64Var = new g64(context, null);
        this.c = g64Var;
        g64Var.b();
        sc8 sc8Var = new sc8((byte) 5, context, this);
        this.b = sc8Var;
        sc8Var.z1();
        this.b.setLayoutManager(new lt(b, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        sc8 sc8Var2 = this.b;
        sc8Var2.a2 = true;
        sc8Var2.b2 = false;
        frameLayout.addView(sc8Var2, nqh.c(-1.0f, -1));
        frameLayout.addView(this.c, nqh.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        this.b.setItemAnimator(qe3Var);
        this.b.setOnItemClickListener(new i79(this, (byte) 9));
        if (!z) {
            zia ziaVar = new zia(this, context);
            this.r = ziaVar;
            frameLayout.addView(ziaVar, nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        z0();
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.w0) {
            x0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 16, new Class[]{rhe.class, zl5.class, mha.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
        int i = aje.j7;
        arrayList.add(new eke(this.b, 262148, new Class[]{rhe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.b, 262148, new Class[]{rhe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.k6));
        arrayList.add(new eke(this.b, 262144, new Class[]{mha.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (dke) null, aje.C6));
        arrayList.add(new eke(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (dke) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        zia ziaVar = this.r;
        if (ziaVar != null) {
            ziaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        byte b = 0;
        x0(false);
        if (!this.w) {
            p51.a(this.currentAccount).c(new sia(this, b));
        }
        yv7.f(this.currentAccount).b(this, yv7.w0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.w0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        zia ziaVar = this.r;
        if (ziaVar != null) {
            ziaVar.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        zia ziaVar = this.r;
        if (ziaVar != null) {
            ziaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            bc1.r0(getParentActivity(), 2, new cja(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = nm.X2(ki6.M0(2131746067, null));
        alertDialog$Builder.j(ki6.M0(2131746865, null), new xia(this, b));
        alertDialog$Builder.g(ki6.M0(2131751695, null), null);
        int i2 = aje.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, aje.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.a;
        if (m82Var != null) {
            m82Var.f();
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
            if (childAt instanceof eja) {
                ((eja) childAt).b.invalidate();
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new xod(), new uia(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new yld(), new uia(this, (byte) 3));
        }
    }

    public final void s0(int i, boolean[] zArr) {
        aqb aqbVar;
        if (getParentActivity() != null) {
            ze zeVar = new ze(3, null, getParentActivity());
            zeVar.m0 = false;
            zeVar.show();
            int i2 = this.N;
            ArrayList arrayList = this.d;
            if (this.w) {
                e2d e2dVar = (e2d) arrayList.get(i - i2);
                xld xldVar = new xld();
                xldVar.hash = e2dVar.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(xldVar, new zv8(this, zeVar, e2dVar, (byte) 13));
                if (zArr[0]) {
                    gj7.w1(this.currentAccount).u(e2dVar.bot_id);
                    return;
                }
                return;
            }
            if (i < i2 || i >= this.O) {
                aqbVar = (aqb) this.e.get(i - this.J);
            } else {
                aqbVar = (aqb) arrayList.get(i - i2);
            }
            uld uldVar = new uld();
            uldVar.hash = aqbVar.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(uldVar, new zv8(this, zeVar, aqbVar, (byte) 12));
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
        aqb aqbVar;
        boolean z;
        String str;
        int i2;
        int i3;
        boolean z2;
        f02 f02Var;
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
                String M02 = ki6.M0(2131745109, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M02;
                String[] strArr = {ki6.G(1, "Weeks", new Object[0]), ki6.G(3, "Months", new Object[0]), ki6.G(6, "Months", new Object[0]), ki6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i8 = 0;
                while (i8 < 4) {
                    xa9 xa9Var = new xa9(getParentActivity(), null);
                    float f2 = f;
                    xa9Var.setPadding(nm.M(f), 0, nm.M(f2), 0);
                    xa9Var.setTag(Integer.valueOf(i8));
                    xa9Var.a(aje.v0(null, aje.a7, false), aje.v0(null, aje.y5, false));
                    xa9Var.b(strArr[i8], i7 == i8);
                    linearLayout.addView(xa9Var);
                    xa9Var.setBackground(aje.d0(aje.v0(null, aje.c6, false), 2, -1));
                    xa9Var.setOnClickListener(new zx8(this, alertDialog$Builder, (byte) 14));
                    i8++;
                    f = f2;
                }
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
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
                        zeVar2.X = ki6.M0(2131754015, null);
                        zeVar2.V = ki6.M0(2131743648, null);
                        M0 = ki6.M0(2131751314, null);
                    } else {
                        zeVar2.X = ki6.M0(2131754025, null);
                        zeVar2.V = ki6.M0(2131754024, null);
                        M0 = ki6.M0(2131743658, null);
                    }
                    alertDialog$Builder2.j(M0, new xia(this, b));
                    alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                    showDialog(zeVar2);
                    TextView textView = (TextView) zeVar2.d(-1);
                    if (textView != null) {
                        cke.X(textView, aje.k7, null);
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
                    qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(((pxb) obj).bot_id));
                    if (b2 != null) {
                        String p = n6f.p(b2);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) n6f.r(b2));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new h3f(h50.i("https://t.me/", p), (she) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                qk.f0(getParentActivity(), ki6.M0(2131754024, null), ki6.M0(2131754025, null), ki6.V(null, null, 2131754224, spannableStringBuilder), ki6.M0(2131743658, null), new sia(this, b), this.resourceProvider, false);
                return;
            }
            return;
        }
        if (i >= this.P && i < this.Q) {
            if (getParentActivity() == null || (arrayList = this.f) == null || arrayList.isEmpty()) {
                return;
            }
            int i11 = i - this.P;
            new yh2(getParentActivity(), (pxb) this.f.get(i11), new sk7((Object) this, i11, (byte) 21), this.resourceProvider).show();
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
                e2d e2dVar = (e2d) arrayList4.get(i - this.N);
                zeVar3.X = ki6.a0("TerminateWebSessionText", null, 2131743650, e2dVar.domain);
                zeVar3.V = ki6.M0(2131743649, null);
                CharSequence M03 = ki6.M0(2131751314, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                qzc b22 = gj7.w1(this.currentAccount).b2(Long.valueOf(e2dVar.bot_id));
                String k = b22 != null ? n6f.k(b22, true) : "";
                ni2 ni2Var = new ni2(getParentActivity(), 1);
                ni2Var.setBackgroundDrawable(aje.L0(false));
                ni2Var.e(ki6.a0("TerminateWebSessionStop", null, 2131743651, k), "", false, false, false);
                ni2Var.setPadding(ki6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, ki6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                frameLayout.addView(ni2Var, nqh.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ni2Var.setOnClickListener(new kf(zArr, (byte) 13));
                zeVar3.K = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                zeVar3.X = ki6.M0(2131743653, null);
                zeVar3.V = ki6.M0(2131754026, null);
                charSequence = ki6.M0(2131743658, null);
            }
            alertDialog$Builder3.j(charSequence, new tg(this, i, zArr, b3));
            alertDialog$Builder3.g(ki6.M0(2131752532, null), null);
            showDialog(zeVar3);
            TextView textView2 = (TextView) zeVar3.d(-1);
            if (textView2 != null) {
                cke.X(textView2, aje.k7, null);
                return;
            }
            return;
        }
        if (i == this.y) {
            aqbVar = this.h;
            z = true;
        } else {
            int i12 = this.N;
            aqbVar = (i < i12 || i >= this.O) ? (aqb) this.e.get(i - this.J) : (aqb) arrayList4.get(i - i12);
            z = false;
        }
        if (aqbVar != null) {
            aja ajaVar = new aja(this);
            lha lhaVar = new lha(getParentActivity(), false);
            lhaVar.T0 = true;
            Activity parentActivity = getParentActivity();
            lhaVar.k1 = aqbVar;
            lhaVar.l1 = this;
            lhaVar.D();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            sa9 sa9Var = new sa9(parentActivity);
            lhaVar.m1 = sa9Var;
            sa9Var.setOnClickListener(new g6(lhaVar, (byte) 15));
            sa9Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(sa9Var, nqh.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            du2.t(textView3, 2, 20.0f);
            cke.X(textView3, aje.A6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, nqh.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            cke.X(textView4, aje.s6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, nqh.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((aqbVar.flags & 1) != 0 ? ki6.M0(2131747391, null) : ki6.x(aqbVar.date_active, true));
            StringBuilder sb = new StringBuilder();
            if (aqbVar.device_model.length() != 0) {
                sb.append(aqbVar.device_model);
            }
            if (sb.length() == 0) {
                if (aqbVar.platform.length() != 0) {
                    sb.append(aqbVar.platform);
                }
                if (aqbVar.system_version.length() != 0) {
                    if (aqbVar.platform.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append(aqbVar.system_version);
                }
            }
            textView3.setText(sb);
            String lowerCase = aqbVar.platform.toLowerCase();
            if (lowerCase.isEmpty()) {
                lowerCase = aqbVar.system_version.toLowerCase();
            }
            String lowerCase2 = aqbVar.device_model.toLowerCase();
            boolean contains = lowerCase.contains("android");
            int i13 = R.raw.chrome_30;
            if ((!contains && !lowerCase.contains("ios")) || ((str = aqbVar.app_name) != null && str.toLowerCase().contains("web"))) {
                if (lowerCase2.contains("safari")) {
                    i3 = aje.O7;
                    i13 = R.raw.safari_30;
                } else if (lowerCase2.contains("edge")) {
                    i3 = aje.O7;
                    i13 = R.raw.edge_30;
                } else if (lowerCase2.contains("chrome")) {
                    i3 = aje.O7;
                } else if (lowerCase2.contains("firefox")) {
                    i3 = aje.I7;
                    i13 = R.raw.firefox_30;
                } else if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                    int i14 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                    i3 = aje.O7;
                    i2 = i14;
                    z2 = false;
                    ShapeDrawable I = aje.I(nm.M(42.0f), aje.v0(null, i3, false));
                    yje M = cke.M(i3);
                    sa9Var.setBackground(I);
                    cke.j(sa9Var, I, M, null, null);
                    if (z2) {
                        sa9Var.setImageDrawable(lhaVar.getContext().getDrawable(i2));
                    } else {
                        sa9Var.f(i2, 50, 50, new int[]{0, aje.v0(null, i3, false)});
                    }
                    f02Var = new f02(parentActivity, false);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(aqbVar.app_name);
                    sb2.append(" ");
                    sb2.append(aqbVar.app_version);
                    ((TextView) f02Var.d).setText(sb2);
                    Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                    View view = f02Var.c;
                    i4 = aje.g6;
                    mode = PorterDuff.Mode.SRC_IN;
                    cke.x((ImageView) view, mutate, i4, null, mode);
                    ((ImageView) view).setImageDrawable(mutate);
                    ((TextView) f02Var.e).setText(ki6.M0(2131754175, null));
                    linearLayout2.addView(f02Var);
                    if (aqbVar.sim_bind_primary) {
                        f02 f02Var2 = new f02(parentActivity, false);
                        ((TextView) f02Var2.d).setText(ki6.M0(2131744860, null));
                        Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_policy).mutate();
                        View view2 = f02Var2.c;
                        cke.x((ImageView) view2, mutate2, i4, null, mode);
                        ((ImageView) view2).setImageDrawable(mutate2);
                        ((TextView) f02Var2.e).setText(ki6.M0(2131744859, null));
                        linearLayout2.addView(f02Var2);
                        f02Var.b = true;
                        f02Var = f02Var2;
                    }
                    if (aqbVar.country.length() != 0) {
                        f02 f02Var3 = new f02(parentActivity, false);
                        ((TextView) f02Var3.d).setText(aqbVar.country);
                        Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                        View view3 = f02Var3.c;
                        cke.x((ImageView) view3, mutate3, i4, null, mode);
                        ((ImageView) view3).setImageDrawable(mutate3);
                        ((TextView) f02Var3.e).setText(ki6.M0(2131748396, null));
                        byte b4 = 0;
                        f02Var3.setOnClickListener(new iha(lhaVar, aqbVar, b4));
                        f02Var3.setOnLongClickListener(new jha(lhaVar, aqbVar, b4));
                        int i15 = aje.c6;
                        wu9 d0 = aje.d0(aje.v0(null, i15, false), 2, -1);
                        yje M2 = cke.M(i15);
                        f02Var3.setBackground(d0);
                        cke.j(f02Var3, d0, null, M2, null);
                        linearLayout2.addView(f02Var3);
                        f02Var.b = true;
                        f02Var = f02Var3;
                    }
                    if (aqbVar.ip.length() == 0) {
                        f02 f02Var4 = new f02(parentActivity, false);
                        ((TextView) f02Var4.d).setText(aqbVar.ip);
                        Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                        View view4 = f02Var4.c;
                        cke.x((ImageView) view4, mutate4, i4, null, mode);
                        ((ImageView) view4).setImageDrawable(mutate4);
                        ((TextView) f02Var4.e).setText(ki6.M0(2131748744, null));
                        byte b5 = 1;
                        f02Var4.setOnClickListener(new iha(lhaVar, aqbVar, b5));
                        f02Var4.setOnLongClickListener(new jha(lhaVar, aqbVar, b5));
                        int i16 = aje.c6;
                        wu9 d02 = aje.d0(aje.v0(null, i16, false), 2, -1);
                        yje M3 = cke.M(i16);
                        f02Var4.setBackground(d02);
                        cke.j(f02Var4, d02, null, M3, null);
                        linearLayout2.addView(f02Var4);
                        z3 = true;
                        f02Var.b = true;
                        f02Var = f02Var4;
                    } else {
                        z3 = true;
                    }
                    i5 = aqbVar.api_id;
                    if (i5 != 2040 && i5 != 2496) {
                        f02 f02Var5 = new f02(parentActivity, z3);
                        ((TextView) f02Var5.d).setText(ki6.M0(2131754708, null));
                        Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                        View view5 = f02Var5.c;
                        cke.x((ImageView) view5, mutate5, i4, null, mode);
                        ((ImageView) view5).setImageDrawable(mutate5);
                        ((Switch) f02Var5.f).c(!aqbVar.encrypted_requests_disabled, false);
                        int i17 = aje.c6;
                        wu9 d03 = aje.d0(aje.v0(null, i17, false), 7, -1);
                        yje M4 = cke.M(i17);
                        f02Var5.setBackground(d03);
                        cke.j(f02Var5, d03, null, M4, null);
                        f02Var5.setOnClickListener(new kha(lhaVar, f02Var5, aqbVar, (byte) 0));
                        f02Var.b = true;
                        ((TextView) f02Var5.e).setText(ki6.M0(2131754707, null));
                        linearLayout2.addView(f02Var5);
                        f02Var = f02Var5;
                    }
                    if (aqbVar.api_id != 22) {
                        f02 f02Var6 = new f02(parentActivity, true);
                        ((TextView) f02Var6.d).setText(ki6.M0(2131754710, null));
                        Drawable mutate6 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                        View view6 = f02Var6.c;
                        cke.x((ImageView) view6, mutate6, i4, null, mode);
                        ((ImageView) view6).setImageDrawable(mutate6);
                        ((Switch) f02Var6.f).c(!aqbVar.call_requests_disabled, false);
                        int i18 = aje.c6;
                        wu9 d04 = aje.d0(aje.v0(null, i18, false), 7, -1);
                        yje M5 = cke.M(i18);
                        f02Var6.setBackground(d04);
                        cke.j(f02Var6, d04, null, M5, null);
                        f02Var6.setOnClickListener(new kha(lhaVar, f02Var6, aqbVar, (byte) 1));
                        f02Var.b = true;
                        ((TextView) f02Var6.e).setText(ki6.M0(2131754709, null));
                        linearLayout2.addView(f02Var6);
                    }
                    if (!z) {
                        TextView textView5 = new TextView(parentActivity);
                        textView5.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                        textView5.setGravity(17);
                        textView5.setTextSize(1, 14.0f);
                        textView5.setTypeface(nm.o());
                        textView5.setText(ki6.M0(2131743654, null));
                        cke.X(textView5, aje.Bi, null);
                        int M6 = nm.M(24.0f);
                        int i19 = aje.ea;
                        int v0 = aje.v0(null, i19, false);
                        int i20 = aje.X5;
                        int p2 = ro2.p(aje.v0(null, i20, false), yv7.E1);
                        wu9 h0 = aje.h0(M6, M6, M6, M6, v0, p2, p2);
                        yje M7 = cke.M(i19);
                        yje g = cke.g(i20, yv7.E1);
                        textView5.setBackground(h0);
                        cke.j(textView5, h0, M7, g, null);
                        linearLayout2.addView(textView5, nqh.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                        textView5.setOnClickListener(new ns(lhaVar, ajaVar, aqbVar, this));
                    }
                    ScrollView scrollView = new ScrollView(parentActivity);
                    scrollView.addView(linearLayout2);
                    lhaVar.Q = scrollView;
                    lhaVar.show();
                }
                i2 = i13;
                z2 = true;
                ShapeDrawable I2 = aje.I(nm.M(42.0f), aje.v0(null, i3, false));
                yje M8 = cke.M(i3);
                sa9Var.setBackground(I2);
                cke.j(sa9Var, I2, M8, null, null);
                if (z2) {
                }
                f02Var = new f02(parentActivity, false);
                StringBuilder sb22 = new StringBuilder();
                sb22.append(aqbVar.app_name);
                sb22.append(" ");
                sb22.append(aqbVar.app_version);
                ((TextView) f02Var.d).setText(sb22);
                Drawable mutate7 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                View view7 = f02Var.c;
                i4 = aje.g6;
                mode = PorterDuff.Mode.SRC_IN;
                cke.x((ImageView) view7, mutate7, i4, null, mode);
                ((ImageView) view7).setImageDrawable(mutate7);
                ((TextView) f02Var.e).setText(ki6.M0(2131754175, null));
                linearLayout2.addView(f02Var);
                if (aqbVar.sim_bind_primary) {
                }
                if (aqbVar.country.length() != 0) {
                }
                if (aqbVar.ip.length() == 0) {
                }
                i5 = aqbVar.api_id;
                if (i5 != 2040) {
                    f02 f02Var52 = new f02(parentActivity, z3);
                    ((TextView) f02Var52.d).setText(ki6.M0(2131754708, null));
                    Drawable mutate52 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                    View view52 = f02Var52.c;
                    cke.x((ImageView) view52, mutate52, i4, null, mode);
                    ((ImageView) view52).setImageDrawable(mutate52);
                    ((Switch) f02Var52.f).c(!aqbVar.encrypted_requests_disabled, false);
                    int i172 = aje.c6;
                    wu9 d032 = aje.d0(aje.v0(null, i172, false), 7, -1);
                    yje M42 = cke.M(i172);
                    f02Var52.setBackground(d032);
                    cke.j(f02Var52, d032, null, M42, null);
                    f02Var52.setOnClickListener(new kha(lhaVar, f02Var52, aqbVar, (byte) 0));
                    f02Var.b = true;
                    ((TextView) f02Var52.e).setText(ki6.M0(2131754707, null));
                    linearLayout2.addView(f02Var52);
                    f02Var = f02Var52;
                }
                if (aqbVar.api_id != 22) {
                }
                if (!z) {
                }
                ScrollView scrollView2 = new ScrollView(parentActivity);
                scrollView2.addView(linearLayout2);
                lhaVar.Q = scrollView2;
                lhaVar.show();
            }
            if (lowerCase.contains("ubuntu")) {
                i3 = aje.N7;
                i13 = R.raw.ubuntu_30;
            } else if (lowerCase.contains("linux")) {
                i3 = aje.N7;
                i13 = R.raw.linux_30;
            } else {
                if (!lowerCase.contains("ios")) {
                    boolean contains2 = lowerCase.contains("windows");
                    i2 = R.raw.windows_30;
                    if (contains2) {
                        i3 = aje.M7;
                    } else if (lowerCase.contains("macos")) {
                        i3 = aje.M7;
                        i13 = R.raw.mac_30;
                    } else if (lowerCase.contains("android")) {
                        i3 = aje.L7;
                        i13 = R.raw.android_30;
                    } else if (aqbVar.app_name.toLowerCase().contains("desktop")) {
                        i3 = aje.M7;
                    } else {
                        i3 = aje.O7;
                    }
                    z2 = true;
                    ShapeDrawable I22 = aje.I(nm.M(42.0f), aje.v0(null, i3, false));
                    yje M82 = cke.M(i3);
                    sa9Var.setBackground(I22);
                    cke.j(sa9Var, I22, M82, null, null);
                    if (z2) {
                    }
                    f02Var = new f02(parentActivity, false);
                    StringBuilder sb222 = new StringBuilder();
                    sb222.append(aqbVar.app_name);
                    sb222.append(" ");
                    sb222.append(aqbVar.app_version);
                    ((TextView) f02Var.d).setText(sb222);
                    Drawable mutate72 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                    View view72 = f02Var.c;
                    i4 = aje.g6;
                    mode = PorterDuff.Mode.SRC_IN;
                    cke.x((ImageView) view72, mutate72, i4, null, mode);
                    ((ImageView) view72).setImageDrawable(mutate72);
                    ((TextView) f02Var.e).setText(ki6.M0(2131754175, null));
                    linearLayout2.addView(f02Var);
                    if (aqbVar.sim_bind_primary) {
                    }
                    if (aqbVar.country.length() != 0) {
                    }
                    if (aqbVar.ip.length() == 0) {
                    }
                    i5 = aqbVar.api_id;
                    if (i5 != 2040) {
                    }
                    if (aqbVar.api_id != 22) {
                    }
                    if (!z) {
                    }
                    ScrollView scrollView22 = new ScrollView(parentActivity);
                    scrollView22.addView(linearLayout2);
                    lhaVar.Q = scrollView22;
                    lhaVar.show();
                }
                i13 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                i3 = aje.N7;
            }
            i2 = i13;
            z2 = true;
            ShapeDrawable I222 = aje.I(nm.M(42.0f), aje.v0(null, i3, false));
            yje M822 = cke.M(i3);
            sa9Var.setBackground(I222);
            cke.j(sa9Var, I222, M822, null, null);
            if (z2) {
            }
            f02Var = new f02(parentActivity, false);
            StringBuilder sb2222 = new StringBuilder();
            sb2222.append(aqbVar.app_name);
            sb2222.append(" ");
            sb2222.append(aqbVar.app_version);
            ((TextView) f02Var.d).setText(sb2222);
            Drawable mutate722 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view722 = f02Var.c;
            i4 = aje.g6;
            mode = PorterDuff.Mode.SRC_IN;
            cke.x((ImageView) view722, mutate722, i4, null, mode);
            ((ImageView) view722).setImageDrawable(mutate722);
            ((TextView) f02Var.e).setText(ki6.M0(2131754175, null));
            linearLayout2.addView(f02Var);
            if (aqbVar.sim_bind_primary) {
            }
            if (aqbVar.country.length() != 0) {
            }
            if (aqbVar.ip.length() == 0) {
            }
            i5 = aqbVar.api_id;
            if (i5 != 2040) {
            }
            if (aqbVar.api_id != 22) {
            }
            if (!z) {
            }
            ScrollView scrollView222 = new ScrollView(parentActivity);
            scrollView222.addView(linearLayout2);
            lhaVar.Q = scrollView222;
            lhaVar.show();
        }
    }

    public final /* synthetic */ void u0() {
        p51.a(this.currentAccount).b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            fnd fndVar = new fnd();
            fndVar.bot = gj7.w1(this.currentAccount).s1(((pxb) this.f.get(0)).bot_id);
            fndVar.deleted = true;
            fndVar.recipients = new c2c();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(fndVar, new uia(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new xod(), new uia(this, b));
    }

    public final /* synthetic */ void w0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            t4d t4dVar = (t4d) tLObject;
            gj7.w1(this.currentAccount).q4(t4dVar.users, false);
            arrayList.addAll(t4dVar.authorizations);
            z0();
        }
        m82 m82Var = this.a;
        if (m82Var != null) {
            m82Var.f();
        }
        dw8 dw8Var = this.b0;
        if (dw8Var != null) {
            dw8Var.a();
        }
        int i = this.Y;
        if (i > 0) {
            int i2 = i - 1;
            this.Y = i2;
            if (i2 > 0) {
                nm.i3(new via(this, z, (byte) 0), 2500L);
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
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hkd((byte) 11), new RequestDelegate(this) { // from class: yia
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
                            nm.h3(new Runnable() { // from class: tia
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
                                                y2d y2dVar = (y2d) tLObject2;
                                                int size = y2dVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    aqb aqbVar = y2dVar.authorizations.get(i);
                                                    if ((aqbVar.flags & 1) != 0) {
                                                        sessionsActivity2.h = aqbVar;
                                                    } else if (aqbVar.password_pending) {
                                                        arrayList.add(aqbVar);
                                                    } else {
                                                        arrayList2.add(aqbVar);
                                                    }
                                                }
                                                sessionsActivity2.s = y2dVar.authorization_ttl_days;
                                                sessionsActivity2.z0();
                                                dw8 dw8Var = sessionsActivity2.b0;
                                                if (dw8Var != null) {
                                                    dw8Var.a();
                                                }
                                            }
                                            m82 m82Var = sessionsActivity2.a;
                                            if (m82Var != null) {
                                                m82Var.f();
                                            }
                                            dw8 dw8Var2 = sessionsActivity2.b0;
                                            if (dw8Var2 != null) {
                                                dw8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.Y = i3;
                                                if (i3 > 0) {
                                                    nm.i3(new via(sessionsActivity2, z3, (byte) 1), 2500L);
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
                            nm.h3(new Runnable() { // from class: tia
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
                                                y2d y2dVar = (y2d) tLObject2;
                                                int size = y2dVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    aqb aqbVar = y2dVar.authorizations.get(i);
                                                    if ((aqbVar.flags & 1) != 0) {
                                                        sessionsActivity22.h = aqbVar;
                                                    } else if (aqbVar.password_pending) {
                                                        arrayList.add(aqbVar);
                                                    } else {
                                                        arrayList2.add(aqbVar);
                                                    }
                                                }
                                                sessionsActivity22.s = y2dVar.authorization_ttl_days;
                                                sessionsActivity22.z0();
                                                dw8 dw8Var = sessionsActivity22.b0;
                                                if (dw8Var != null) {
                                                    dw8Var.a();
                                                }
                                            }
                                            m82 m82Var = sessionsActivity22.a;
                                            if (m82Var != null) {
                                                m82Var.f();
                                            }
                                            dw8 dw8Var2 = sessionsActivity22.b0;
                                            if (dw8Var2 != null) {
                                                dw8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.Y = i3;
                                                if (i3 > 0) {
                                                    nm.i3(new via(sessionsActivity22, z32, (byte) 1), 2500L);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hkd((byte) 2), new RequestDelegate(this) { // from class: yia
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
                        nm.h3(new Runnable() { // from class: tia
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
                                            y2d y2dVar = (y2d) tLObject2;
                                            int size = y2dVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                aqb aqbVar = y2dVar.authorizations.get(i);
                                                if ((aqbVar.flags & 1) != 0) {
                                                    sessionsActivity22.h = aqbVar;
                                                } else if (aqbVar.password_pending) {
                                                    arrayList.add(aqbVar);
                                                } else {
                                                    arrayList2.add(aqbVar);
                                                }
                                            }
                                            sessionsActivity22.s = y2dVar.authorization_ttl_days;
                                            sessionsActivity22.z0();
                                            dw8 dw8Var = sessionsActivity22.b0;
                                            if (dw8Var != null) {
                                                dw8Var.a();
                                            }
                                        }
                                        m82 m82Var = sessionsActivity22.a;
                                        if (m82Var != null) {
                                            m82Var.f();
                                        }
                                        dw8 dw8Var2 = sessionsActivity22.b0;
                                        if (dw8Var2 != null) {
                                            dw8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                nm.i3(new via(sessionsActivity22, z32, (byte) 1), 2500L);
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
                        nm.h3(new Runnable() { // from class: tia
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
                                            y2d y2dVar = (y2d) tLObject2;
                                            int size = y2dVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                aqb aqbVar = y2dVar.authorizations.get(i);
                                                if ((aqbVar.flags & 1) != 0) {
                                                    sessionsActivity22.h = aqbVar;
                                                } else if (aqbVar.password_pending) {
                                                    arrayList.add(aqbVar);
                                                } else {
                                                    arrayList2.add(aqbVar);
                                                }
                                            }
                                            sessionsActivity22.s = y2dVar.authorization_ttl_days;
                                            sessionsActivity22.z0();
                                            dw8 dw8Var = sessionsActivity22.b0;
                                            if (dw8Var != null) {
                                                dw8Var.a();
                                            }
                                        }
                                        m82 m82Var = sessionsActivity22.a;
                                        if (m82Var != null) {
                                            m82Var.f();
                                        }
                                        dw8 dw8Var2 = sessionsActivity22.b0;
                                        if (dw8Var2 != null) {
                                            dw8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                nm.i3(new via(sessionsActivity22, z32, (byte) 1), 2500L);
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
