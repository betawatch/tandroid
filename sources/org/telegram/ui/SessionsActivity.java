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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements ss7 {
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
    public st a;
    public boolean a0;
    public u98 b;
    public vs8 b0;
    public j44 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public ykb h;
    public boolean n;
    public rs1 r;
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
        hashSet.add(Integer.valueOf(ave.qj));
        hashSet.add(Integer.valueOf(ave.j7));
        hashSet.add(Integer.valueOf(ave.oj));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new zm4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        poa poaVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            poaVar.setTitle(rf6.M0(2131742220, null));
        } else {
            poaVar.setTitle(rf6.M0(2131751378, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 19));
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new st(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.c = j44Var;
        j44Var.b();
        u98 u98Var = new u98((byte) 6, context, this);
        this.b = u98Var;
        u98Var.z1();
        this.b.setLayoutManager(new nt((byte) 16, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        u98 u98Var2 = this.b;
        u98Var2.a2 = true;
        u98Var2.b2 = false;
        frameLayout.addView(u98Var2, g2i.c(-1.0f, -1));
        frameLayout.addView(this.c, g2i.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        this.b.setItemAnimator(ad3Var);
        this.b.setOnItemClickListener(new t39(this, (byte) 9));
        if (!z) {
            rs1 rs1Var = new rs1((byte) 4, context, this);
            this.r = rs1Var;
            frameLayout.addView(rs1Var, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        y0();
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.w0) {
            w0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 16, new Class[]{pte.class, xi5.class, yca.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        int i = ave.j7;
        arrayList.add(new dwe(this.b, 262148, new Class[]{pte.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.b, 262148, new Class[]{pte.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.k6));
        arrayList.add(new dwe(this.b, 262144, new Class[]{yca.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (cwe) null, ave.C6));
        arrayList.add(new dwe(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (cwe) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        rs1 rs1Var = this.r;
        if (rs1Var != null) {
            rs1Var.d(true, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        y0();
        byte b = 0;
        w0(false);
        if (!this.w) {
            e51.a(this.currentAccount).c(new eea(this, b));
        }
        ws7.f(this.currentAccount).b(this, ws7.w0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.w0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        rs1 rs1Var = this.r;
        if (rs1Var != null) {
            rs1Var.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        rs1 rs1Var = this.r;
        if (rs1Var != null) {
            rs1Var.d(true, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            nb1.q0(getParentActivity(), 2, new c27(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = pm.X2(rf6.M0(2131746034, null));
        alertDialog$Builder.j(rf6.M0(2131746832, null), new jea(this, b));
        alertDialog$Builder.g(rf6.M0(2131751695, null), null);
        int i2 = ave.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ave.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        st stVar = this.a;
        if (stVar != null) {
            stVar.f();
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
            if (childAt instanceof oea) {
                ((oea) childAt).b.invalidate();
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

    public final void q0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new u0e(), new gea(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new vxd(), new gea(this, (byte) 3));
        }
    }

    public final void r0(int i, boolean[] zArr) {
        ykb ykbVar;
        if (getParentActivity() != null) {
            bf bfVar = new bf(3, null, getParentActivity());
            bfVar.m0 = false;
            bfVar.show();
            int i2 = this.N;
            ArrayList arrayList = this.d;
            if (this.w) {
                ncd ncdVar = (ncd) arrayList.get(i - i2);
                uxd uxdVar = new uxd();
                uxdVar.hash = ncdVar.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(uxdVar, new z78((Object) this, (Object) bfVar, (Object) ncdVar, (byte) 16));
                if (zArr[0]) {
                    gg7.w1(this.currentAccount).u(ncdVar.bot_id);
                    return;
                }
                return;
            }
            if (i < i2 || i >= this.O) {
                ykbVar = (ykb) this.e.get(i - this.J);
            } else {
                ykbVar = (ykb) arrayList.get(i - i2);
            }
            rxd rxdVar = new rxd();
            rxdVar.hash = ykbVar.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(rxdVar, new z78((Object) this, (Object) bfVar, (Object) ykbVar, (byte) 15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(int i) {
        CharSequence charSequence;
        ykb ykbVar;
        boolean z;
        String str;
        int i2;
        int i3;
        boolean z2;
        cz1 cz1Var;
        int i4;
        PorterDuff.Mode mode;
        boolean z3;
        int i5;
        ArrayList arrayList;
        String M0;
        byte b = 13;
        boolean z4 = false;
        if (i == this.ttlRow) {
            if (getParentActivity() != null) {
                int i6 = this.s;
                int i7 = i6 <= 7 ? 0 : i6 <= 93 ? 1 : i6 <= 183 ? 2 : 3;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M02 = rf6.M0(2131745076, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M02;
                String[] strArr = {rf6.G(1, "Weeks", new Object[0]), rf6.G(3, "Months", new Object[0]), rf6.G(6, "Months", new Object[0]), rf6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i8 = 0;
                while (i8 < 4) {
                    i79 i79Var = new i79(getParentActivity(), null);
                    i79Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                    i79Var.setTag(Integer.valueOf(i8));
                    i79Var.a(ave.v0(null, ave.a7, false), ave.v0(null, ave.y5, false));
                    i79Var.b(strArr[i8], i7 == i8);
                    linearLayout.addView(i79Var);
                    i79Var.setBackground(ave.d0(ave.v0(null, ave.c6, false), 2, -1));
                    i79Var.setOnClickListener(new su8(this, alertDialog$Builder, b));
                    i8++;
                }
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar);
                return;
            }
            return;
        }
        int i9 = this.terminateAllSessionsRow;
        boolean z5 = this.w;
        if (i == i9) {
            if (getParentActivity() != null) {
                ArrayList arrayList2 = this.f;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    bf bfVar2 = alertDialog$Builder2.a;
                    if (z5) {
                        bfVar2.X = rf6.M0(2131754015, null);
                        bfVar2.V = rf6.M0(2131743612, null);
                        M0 = rf6.M0(2131751314, null);
                    } else {
                        bfVar2.X = rf6.M0(2131754025, null);
                        bfVar2.V = rf6.M0(2131754024, null);
                        M0 = rf6.M0(2131743622, null);
                    }
                    alertDialog$Builder2.j(M0, new jea(this, (byte) 1));
                    alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                    showDialog(bfVar2);
                    TextView textView = (TextView) bfVar2.d(-1);
                    if (textView != null) {
                        bwe.X(textView, ave.k7, null);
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
                    s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(((hub) obj).bot_id));
                    if (b2 != null) {
                        String p = iif.p(b2);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) iif.r(b2));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new eff(c50.i("https://t.me/", p), (qte) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                sk.f0(getParentActivity(), rf6.M0(2131754024, null), rf6.M0(2131754025, null), rf6.V(null, null, 2131754224, spannableStringBuilder), rf6.M0(2131743622, null), new eea(this, (byte) 1), this.resourceProvider, false);
                return;
            }
            return;
        }
        if (i >= this.P && i < this.Q) {
            if (getParentActivity() == null || (arrayList = this.f) == null || arrayList.isEmpty()) {
                return;
            }
            int i11 = i - this.P;
            new mg2(getParentActivity(), (hub) this.f.get(i11), new uh7((Object) this, i11, (byte) 21), this.resourceProvider).show();
            return;
        }
        if (((i < this.N || i >= this.O) && ((i < this.J || i >= this.K) && i != this.y)) || getParentActivity() == null) {
            return;
        }
        ArrayList arrayList4 = this.d;
        if (z5) {
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
            boolean[] zArr = new boolean[1];
            byte b3 = 16;
            bf bfVar3 = alertDialog$Builder3.a;
            if (z5) {
                ncd ncdVar = (ncd) arrayList4.get(i - this.N);
                bfVar3.X = rf6.a0("TerminateWebSessionText", null, 2131743614, ncdVar.domain);
                bfVar3.V = rf6.M0(2131743613, null);
                CharSequence M03 = rf6.M0(2131751314, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                s8d b22 = gg7.w1(this.currentAccount).b2(Long.valueOf(ncdVar.bot_id));
                String k = b22 != null ? iif.k(b22, true) : "";
                bh2 bh2Var = new bh2(getParentActivity(), 1);
                bh2Var.setBackgroundDrawable(ave.L0(false));
                bh2Var.e(rf6.a0("TerminateWebSessionStop", null, 2131743615, k), "", false, false, false);
                bh2Var.setPadding(rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                frameLayout.addView(bh2Var, g2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                bh2Var.setOnClickListener(new nf(zArr, b));
                bfVar3.K = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                bfVar3.X = rf6.M0(2131743617, null);
                bfVar3.V = rf6.M0(2131754026, null);
                charSequence = rf6.M0(2131743622, null);
            }
            alertDialog$Builder3.j(charSequence, new ug(this, i, zArr, b3));
            alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
            showDialog(bfVar3);
            TextView textView2 = (TextView) bfVar3.d(-1);
            if (textView2 != null) {
                bwe.X(textView2, ave.k7, null);
                return;
            }
            return;
        }
        if (i == this.y) {
            ykbVar = this.h;
            z = true;
        } else {
            int i12 = this.N;
            ykbVar = (i < i12 || i >= this.O) ? (ykb) this.e.get(i - this.J) : (ykb) arrayList4.get(i - i12);
            z = false;
        }
        if (ykbVar != null) {
            je8 je8Var = new je8(this, (byte) 18);
            jb1 jb1Var = new jb1(getParentActivity(), z4);
            jb1Var.T0 = true;
            Activity parentActivity = getParentActivity();
            jb1Var.l1 = ykbVar;
            jb1Var.m1 = this;
            jb1Var.D();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            d79 d79Var = new d79(parentActivity);
            jb1Var.n1 = d79Var;
            d79Var.setOnClickListener(new i6(jb1Var, (byte) 15));
            d79Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(d79Var, g2i.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            os2.t(textView3, 2, 20.0f);
            bwe.X(textView3, ave.A6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, g2i.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            bwe.X(textView4, ave.s6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, g2i.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((ykbVar.flags & 1) != 0 ? rf6.M0(2131747358, null) : rf6.x(ykbVar.date_active, true));
            StringBuilder sb = new StringBuilder();
            if (ykbVar.device_model.length() != 0) {
                sb.append(ykbVar.device_model);
            }
            if (sb.length() == 0) {
                if (ykbVar.platform.length() != 0) {
                    sb.append(ykbVar.platform);
                }
                if (ykbVar.system_version.length() != 0) {
                    if (ykbVar.platform.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append(ykbVar.system_version);
                }
            }
            textView3.setText(sb);
            String lowerCase = ykbVar.platform.toLowerCase();
            if (lowerCase.isEmpty()) {
                lowerCase = ykbVar.system_version.toLowerCase();
            }
            String lowerCase2 = ykbVar.device_model.toLowerCase();
            if ((!lowerCase.contains("android") && !lowerCase.contains("ios")) || ((str = ykbVar.app_name) != null && str.toLowerCase().contains("web"))) {
                if (lowerCase2.contains("safari")) {
                    i2 = ave.O7;
                    i3 = R.raw.safari_30;
                } else if (lowerCase2.contains("edge")) {
                    i2 = ave.O7;
                    i3 = R.raw.edge_30;
                } else {
                    if (lowerCase2.contains("chrome")) {
                        i2 = ave.O7;
                        z2 = true;
                        i3 = R.raw.chrome_30;
                        ShapeDrawable I = ave.I(pm.M(42.0f), ave.v0(null, i2, false));
                        xve M = bwe.M(i2);
                        d79Var.setBackground(I);
                        bwe.j(d79Var, I, M, null, null);
                        if (z2) {
                            d79Var.f(i3, 50, 50, new int[]{0, ave.v0(null, i2, false)});
                        } else {
                            d79Var.setImageDrawable(jb1Var.getContext().getDrawable(i3));
                        }
                        cz1Var = new cz1(parentActivity, false);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(ykbVar.app_name);
                        sb2.append(" ");
                        sb2.append(ykbVar.app_version);
                        ((TextView) cz1Var.d).setText(sb2);
                        Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                        View view = cz1Var.c;
                        i4 = ave.g6;
                        mode = PorterDuff.Mode.SRC_IN;
                        bwe.x((ImageView) view, mutate, i4, null, mode);
                        ((ImageView) view).setImageDrawable(mutate);
                        ((TextView) cz1Var.e).setText(rf6.M0(2131754175, null));
                        linearLayout2.addView(cz1Var);
                        if (ykbVar.sim_bind_primary) {
                            cz1 cz1Var2 = new cz1(parentActivity, false);
                            ((TextView) cz1Var2.d).setText(rf6.M0(2131744827, null));
                            Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_policy).mutate();
                            View view2 = cz1Var2.c;
                            bwe.x((ImageView) view2, mutate2, i4, null, mode);
                            ((ImageView) view2).setImageDrawable(mutate2);
                            ((TextView) cz1Var2.e).setText(rf6.M0(2131744826, null));
                            linearLayout2.addView(cz1Var2);
                            cz1Var.b = true;
                            cz1Var = cz1Var2;
                        }
                        if (ykbVar.country.length() != 0) {
                            cz1 cz1Var3 = new cz1(parentActivity, false);
                            ((TextView) cz1Var3.d).setText(ykbVar.country);
                            Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                            View view3 = cz1Var3.c;
                            bwe.x((ImageView) view3, mutate3, i4, null, mode);
                            ((ImageView) view3).setImageDrawable(mutate3);
                            ((TextView) cz1Var3.e).setText(rf6.M0(2131748363, null));
                            byte b4 = 0;
                            cz1Var3.setOnClickListener(new vca(jb1Var, ykbVar, b4));
                            cz1Var3.setOnLongClickListener(new wca(jb1Var, ykbVar, b4));
                            int i13 = ave.c6;
                            rq9 d0 = ave.d0(ave.v0(null, i13, false), 2, -1);
                            xve M2 = bwe.M(i13);
                            cz1Var3.setBackground(d0);
                            bwe.j(cz1Var3, d0, null, M2, null);
                            linearLayout2.addView(cz1Var3);
                            cz1Var.b = true;
                            cz1Var = cz1Var3;
                        }
                        if (ykbVar.ip.length() != 0) {
                            cz1 cz1Var4 = new cz1(parentActivity, false);
                            ((TextView) cz1Var4.d).setText(ykbVar.ip);
                            Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                            View view4 = cz1Var4.c;
                            bwe.x((ImageView) view4, mutate4, i4, null, mode);
                            ((ImageView) view4).setImageDrawable(mutate4);
                            ((TextView) cz1Var4.e).setText(rf6.M0(2131748744, null));
                            byte b5 = 1;
                            cz1Var4.setOnClickListener(new vca(jb1Var, ykbVar, b5));
                            cz1Var4.setOnLongClickListener(new wca(jb1Var, ykbVar, b5));
                            int i14 = ave.c6;
                            rq9 d02 = ave.d0(ave.v0(null, i14, false), 2, -1);
                            xve M3 = bwe.M(i14);
                            cz1Var4.setBackground(d02);
                            bwe.j(cz1Var4, d02, null, M3, null);
                            linearLayout2.addView(cz1Var4);
                            z3 = true;
                            cz1Var.b = true;
                            cz1Var = cz1Var4;
                        } else {
                            z3 = true;
                        }
                        i5 = ykbVar.api_id;
                        if (i5 != 2040 && i5 != 2496) {
                            cz1 cz1Var5 = new cz1(parentActivity, z3);
                            ((TextView) cz1Var5.d).setText(rf6.M0(2131754708, null));
                            Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                            View view5 = cz1Var5.c;
                            bwe.x((ImageView) view5, mutate5, i4, null, mode);
                            ((ImageView) view5).setImageDrawable(mutate5);
                            ((Switch) cz1Var5.f).c(!ykbVar.encrypted_requests_disabled, false);
                            int i15 = ave.c6;
                            rq9 d03 = ave.d0(ave.v0(null, i15, false), 7, -1);
                            xve M4 = bwe.M(i15);
                            cz1Var5.setBackground(d03);
                            bwe.j(cz1Var5, d03, null, M4, null);
                            cz1Var5.setOnClickListener(new xca(jb1Var, cz1Var5, ykbVar, (byte) 0));
                            cz1Var.b = true;
                            ((TextView) cz1Var5.e).setText(rf6.M0(2131754707, null));
                            linearLayout2.addView(cz1Var5);
                            cz1Var = cz1Var5;
                        }
                        if (ykbVar.api_id != 22) {
                            cz1 cz1Var6 = new cz1(parentActivity, true);
                            ((TextView) cz1Var6.d).setText(rf6.M0(2131754710, null));
                            Drawable mutate6 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                            View view6 = cz1Var6.c;
                            bwe.x((ImageView) view6, mutate6, i4, null, mode);
                            ((ImageView) view6).setImageDrawable(mutate6);
                            ((Switch) cz1Var6.f).c(!ykbVar.call_requests_disabled, false);
                            int i16 = ave.c6;
                            rq9 d04 = ave.d0(ave.v0(null, i16, false), 7, -1);
                            xve M5 = bwe.M(i16);
                            cz1Var6.setBackground(d04);
                            bwe.j(cz1Var6, d04, null, M5, null);
                            cz1Var6.setOnClickListener(new xca(jb1Var, cz1Var6, ykbVar, (byte) 1));
                            cz1Var.b = true;
                            ((TextView) cz1Var6.e).setText(rf6.M0(2131754709, null));
                            linearLayout2.addView(cz1Var6);
                        }
                        if (!z) {
                            TextView textView5 = new TextView(parentActivity);
                            textView5.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                            textView5.setGravity(17);
                            textView5.setTextSize(1, 14.0f);
                            textView5.setTypeface(pm.o());
                            textView5.setText(rf6.M0(2131743618, null));
                            bwe.X(textView5, ave.Bi, null);
                            int M6 = pm.M(24.0f);
                            int i17 = ave.ea;
                            int v0 = ave.v0(null, i17, false);
                            int i18 = ave.X5;
                            int p2 = en2.p(ave.v0(null, i18, false), ws7.E1);
                            rq9 h0 = ave.h0(M6, M6, M6, M6, v0, p2, p2);
                            xve M7 = bwe.M(i17);
                            xve g = bwe.g(i18, ws7.E1);
                            textView5.setBackground(h0);
                            bwe.j(textView5, h0, M7, g, null);
                            linearLayout2.addView(textView5, g2i.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                            textView5.setOnClickListener(new ps(jb1Var, je8Var, ykbVar, this));
                        }
                        ScrollView scrollView = new ScrollView(parentActivity);
                        scrollView.addView(linearLayout2);
                        jb1Var.Q = scrollView;
                        jb1Var.show();
                    }
                    if (lowerCase2.contains("firefox")) {
                        i2 = ave.I7;
                        i3 = R.raw.firefox_30;
                    } else if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                        i3 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                        i2 = ave.O7;
                        z2 = false;
                        ShapeDrawable I2 = ave.I(pm.M(42.0f), ave.v0(null, i2, false));
                        xve M8 = bwe.M(i2);
                        d79Var.setBackground(I2);
                        bwe.j(d79Var, I2, M8, null, null);
                        if (z2) {
                        }
                        cz1Var = new cz1(parentActivity, false);
                        StringBuilder sb22 = new StringBuilder();
                        sb22.append(ykbVar.app_name);
                        sb22.append(" ");
                        sb22.append(ykbVar.app_version);
                        ((TextView) cz1Var.d).setText(sb22);
                        Drawable mutate7 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                        View view7 = cz1Var.c;
                        i4 = ave.g6;
                        mode = PorterDuff.Mode.SRC_IN;
                        bwe.x((ImageView) view7, mutate7, i4, null, mode);
                        ((ImageView) view7).setImageDrawable(mutate7);
                        ((TextView) cz1Var.e).setText(rf6.M0(2131754175, null));
                        linearLayout2.addView(cz1Var);
                        if (ykbVar.sim_bind_primary) {
                        }
                        if (ykbVar.country.length() != 0) {
                        }
                        if (ykbVar.ip.length() != 0) {
                        }
                        i5 = ykbVar.api_id;
                        if (i5 != 2040) {
                            cz1 cz1Var52 = new cz1(parentActivity, z3);
                            ((TextView) cz1Var52.d).setText(rf6.M0(2131754708, null));
                            Drawable mutate52 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                            View view52 = cz1Var52.c;
                            bwe.x((ImageView) view52, mutate52, i4, null, mode);
                            ((ImageView) view52).setImageDrawable(mutate52);
                            ((Switch) cz1Var52.f).c(!ykbVar.encrypted_requests_disabled, false);
                            int i152 = ave.c6;
                            rq9 d032 = ave.d0(ave.v0(null, i152, false), 7, -1);
                            xve M42 = bwe.M(i152);
                            cz1Var52.setBackground(d032);
                            bwe.j(cz1Var52, d032, null, M42, null);
                            cz1Var52.setOnClickListener(new xca(jb1Var, cz1Var52, ykbVar, (byte) 0));
                            cz1Var.b = true;
                            ((TextView) cz1Var52.e).setText(rf6.M0(2131754707, null));
                            linearLayout2.addView(cz1Var52);
                            cz1Var = cz1Var52;
                        }
                        if (ykbVar.api_id != 22) {
                        }
                        if (!z) {
                        }
                        ScrollView scrollView2 = new ScrollView(parentActivity);
                        scrollView2.addView(linearLayout2);
                        jb1Var.Q = scrollView2;
                        jb1Var.show();
                    }
                }
                z2 = true;
                ShapeDrawable I22 = ave.I(pm.M(42.0f), ave.v0(null, i2, false));
                xve M82 = bwe.M(i2);
                d79Var.setBackground(I22);
                bwe.j(d79Var, I22, M82, null, null);
                if (z2) {
                }
                cz1Var = new cz1(parentActivity, false);
                StringBuilder sb222 = new StringBuilder();
                sb222.append(ykbVar.app_name);
                sb222.append(" ");
                sb222.append(ykbVar.app_version);
                ((TextView) cz1Var.d).setText(sb222);
                Drawable mutate72 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                View view72 = cz1Var.c;
                i4 = ave.g6;
                mode = PorterDuff.Mode.SRC_IN;
                bwe.x((ImageView) view72, mutate72, i4, null, mode);
                ((ImageView) view72).setImageDrawable(mutate72);
                ((TextView) cz1Var.e).setText(rf6.M0(2131754175, null));
                linearLayout2.addView(cz1Var);
                if (ykbVar.sim_bind_primary) {
                }
                if (ykbVar.country.length() != 0) {
                }
                if (ykbVar.ip.length() != 0) {
                }
                i5 = ykbVar.api_id;
                if (i5 != 2040) {
                }
                if (ykbVar.api_id != 22) {
                }
                if (!z) {
                }
                ScrollView scrollView22 = new ScrollView(parentActivity);
                scrollView22.addView(linearLayout2);
                jb1Var.Q = scrollView22;
                jb1Var.show();
            }
            if (lowerCase.contains("ubuntu")) {
                i2 = ave.N7;
                i3 = R.raw.ubuntu_30;
            } else if (lowerCase.contains("linux")) {
                i2 = ave.N7;
                i3 = R.raw.linux_30;
            } else if (lowerCase.contains("ios")) {
                i3 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                i2 = ave.N7;
            } else {
                if (lowerCase.contains("windows")) {
                    i2 = ave.M7;
                } else if (lowerCase.contains("macos")) {
                    i2 = ave.M7;
                    i3 = R.raw.mac_30;
                } else if (lowerCase.contains("android")) {
                    i2 = ave.L7;
                    i3 = R.raw.android_30;
                } else {
                    if (!ykbVar.app_name.toLowerCase().contains("desktop")) {
                        i2 = ave.O7;
                        z2 = true;
                        i3 = R.raw.chrome_30;
                        ShapeDrawable I222 = ave.I(pm.M(42.0f), ave.v0(null, i2, false));
                        xve M822 = bwe.M(i2);
                        d79Var.setBackground(I222);
                        bwe.j(d79Var, I222, M822, null, null);
                        if (z2) {
                        }
                        cz1Var = new cz1(parentActivity, false);
                        StringBuilder sb2222 = new StringBuilder();
                        sb2222.append(ykbVar.app_name);
                        sb2222.append(" ");
                        sb2222.append(ykbVar.app_version);
                        ((TextView) cz1Var.d).setText(sb2222);
                        Drawable mutate722 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                        View view722 = cz1Var.c;
                        i4 = ave.g6;
                        mode = PorterDuff.Mode.SRC_IN;
                        bwe.x((ImageView) view722, mutate722, i4, null, mode);
                        ((ImageView) view722).setImageDrawable(mutate722);
                        ((TextView) cz1Var.e).setText(rf6.M0(2131754175, null));
                        linearLayout2.addView(cz1Var);
                        if (ykbVar.sim_bind_primary) {
                        }
                        if (ykbVar.country.length() != 0) {
                        }
                        if (ykbVar.ip.length() != 0) {
                        }
                        i5 = ykbVar.api_id;
                        if (i5 != 2040) {
                        }
                        if (ykbVar.api_id != 22) {
                        }
                        if (!z) {
                        }
                        ScrollView scrollView222 = new ScrollView(parentActivity);
                        scrollView222.addView(linearLayout2);
                        jb1Var.Q = scrollView222;
                        jb1Var.show();
                    }
                    i2 = ave.M7;
                }
                i3 = R.raw.windows_30;
            }
            z2 = true;
            ShapeDrawable I2222 = ave.I(pm.M(42.0f), ave.v0(null, i2, false));
            xve M8222 = bwe.M(i2);
            d79Var.setBackground(I2222);
            bwe.j(d79Var, I2222, M8222, null, null);
            if (z2) {
            }
            cz1Var = new cz1(parentActivity, false);
            StringBuilder sb22222 = new StringBuilder();
            sb22222.append(ykbVar.app_name);
            sb22222.append(" ");
            sb22222.append(ykbVar.app_version);
            ((TextView) cz1Var.d).setText(sb22222);
            Drawable mutate7222 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view7222 = cz1Var.c;
            i4 = ave.g6;
            mode = PorterDuff.Mode.SRC_IN;
            bwe.x((ImageView) view7222, mutate7222, i4, null, mode);
            ((ImageView) view7222).setImageDrawable(mutate7222);
            ((TextView) cz1Var.e).setText(rf6.M0(2131754175, null));
            linearLayout2.addView(cz1Var);
            if (ykbVar.sim_bind_primary) {
            }
            if (ykbVar.country.length() != 0) {
            }
            if (ykbVar.ip.length() != 0) {
            }
            i5 = ykbVar.api_id;
            if (i5 != 2040) {
            }
            if (ykbVar.api_id != 22) {
            }
            if (!z) {
            }
            ScrollView scrollView2222 = new ScrollView(parentActivity);
            scrollView2222.addView(linearLayout2);
            jb1Var.Q = scrollView2222;
            jb1Var.show();
        }
    }

    public final /* synthetic */ void t0() {
        e51.a(this.currentAccount).b();
    }

    public final void u0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            czd czdVar = new czd();
            czdVar.bot = gg7.w1(this.currentAccount).s1(((hub) this.f.get(0)).bot_id);
            czdVar.deleted = true;
            czdVar.recipients = new xzb();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(czdVar, new gea(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new u0e(), new gea(this, b));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final /* synthetic */ void v0(TLObject tLObject, jxb jxbVar, boolean z) {
        this.n = false;
        if (jxbVar == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            pfd pfdVar = (pfd) tLObject;
            gg7.w1(this.currentAccount).o4(pfdVar.users, false);
            arrayList.addAll(pfdVar.authorizations);
            y0();
        }
        st stVar = this.a;
        if (stVar != null) {
            stVar.f();
        }
        vs8 vs8Var = this.b0;
        if (vs8Var != null) {
            vs8Var.a();
        }
        int i = this.Y;
        if (i > 0) {
            int i2 = i - 1;
            this.Y = i2;
            if (i2 > 0) {
                pm.i3(new hea(this, z, (byte) 1), 2500L);
            }
        }
    }

    public final void w0(final boolean z) {
        if (this.n) {
            return;
        }
        if (!z) {
            this.n = true;
        }
        if (this.w) {
            final byte b = 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ewd((byte) 11), new RequestDelegate(this) { // from class: kea
                public final /* synthetic */ SessionsActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final jxb jxbVar) {
                    switch (b) {
                        case 0:
                            final byte b2 = 0;
                            final SessionsActivity sessionsActivity = this.b;
                            final boolean z2 = z;
                            pm.h3(new Runnable() { // from class: fea
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    boolean z3 = z2;
                                    TLObject tLObject2 = tLObject;
                                    jxb jxbVar2 = jxbVar;
                                    SessionsActivity sessionsActivity2 = sessionsActivity;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity2.e;
                                            ArrayList arrayList2 = sessionsActivity2.d;
                                            sessionsActivity2.n = false;
                                            if (jxbVar2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                udd uddVar = (udd) tLObject2;
                                                int size = uddVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    ykb ykbVar = uddVar.authorizations.get(i);
                                                    if ((ykbVar.flags & 1) != 0) {
                                                        sessionsActivity2.h = ykbVar;
                                                    } else if (ykbVar.password_pending) {
                                                        arrayList.add(ykbVar);
                                                    } else {
                                                        arrayList2.add(ykbVar);
                                                    }
                                                }
                                                sessionsActivity2.s = uddVar.authorization_ttl_days;
                                                sessionsActivity2.y0();
                                                vs8 vs8Var = sessionsActivity2.b0;
                                                if (vs8Var != null) {
                                                    vs8Var.a();
                                                }
                                            }
                                            st stVar = sessionsActivity2.a;
                                            if (stVar != null) {
                                                stVar.f();
                                            }
                                            vs8 vs8Var2 = sessionsActivity2.b0;
                                            if (vs8Var2 != null) {
                                                vs8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.Y = i3;
                                                if (i3 > 0) {
                                                    pm.i3(new hea(sessionsActivity2, z3, (byte) 0), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity2.v0(tLObject2, jxbVar2, z3);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b3 = 1;
                            final SessionsActivity sessionsActivity2 = this.b;
                            final boolean z3 = z;
                            pm.h3(new Runnable() { // from class: fea
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b32 = b3;
                                    boolean z32 = z3;
                                    TLObject tLObject2 = tLObject;
                                    jxb jxbVar2 = jxbVar;
                                    SessionsActivity sessionsActivity22 = sessionsActivity2;
                                    switch (b32) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity22.e;
                                            ArrayList arrayList2 = sessionsActivity22.d;
                                            sessionsActivity22.n = false;
                                            if (jxbVar2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                udd uddVar = (udd) tLObject2;
                                                int size = uddVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    ykb ykbVar = uddVar.authorizations.get(i);
                                                    if ((ykbVar.flags & 1) != 0) {
                                                        sessionsActivity22.h = ykbVar;
                                                    } else if (ykbVar.password_pending) {
                                                        arrayList.add(ykbVar);
                                                    } else {
                                                        arrayList2.add(ykbVar);
                                                    }
                                                }
                                                sessionsActivity22.s = uddVar.authorization_ttl_days;
                                                sessionsActivity22.y0();
                                                vs8 vs8Var = sessionsActivity22.b0;
                                                if (vs8Var != null) {
                                                    vs8Var.a();
                                                }
                                            }
                                            st stVar = sessionsActivity22.a;
                                            if (stVar != null) {
                                                stVar.f();
                                            }
                                            vs8 vs8Var2 = sessionsActivity22.b0;
                                            if (vs8Var2 != null) {
                                                vs8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.Y = i3;
                                                if (i3 > 0) {
                                                    pm.i3(new hea(sessionsActivity22, z32, (byte) 0), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity22.v0(tLObject2, jxbVar2, z32);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ewd((byte) 2), new RequestDelegate(this) { // from class: kea
            public final /* synthetic */ SessionsActivity b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final jxb jxbVar) {
                switch (b2) {
                    case 0:
                        final byte b22 = 0;
                        final SessionsActivity sessionsActivity = this.b;
                        final boolean z2 = z;
                        pm.h3(new Runnable() { // from class: fea
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b22;
                                boolean z32 = z2;
                                TLObject tLObject2 = tLObject;
                                jxb jxbVar2 = jxbVar;
                                SessionsActivity sessionsActivity22 = sessionsActivity;
                                switch (b32) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (jxbVar2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            udd uddVar = (udd) tLObject2;
                                            int size = uddVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                ykb ykbVar = uddVar.authorizations.get(i);
                                                if ((ykbVar.flags & 1) != 0) {
                                                    sessionsActivity22.h = ykbVar;
                                                } else if (ykbVar.password_pending) {
                                                    arrayList.add(ykbVar);
                                                } else {
                                                    arrayList2.add(ykbVar);
                                                }
                                            }
                                            sessionsActivity22.s = uddVar.authorization_ttl_days;
                                            sessionsActivity22.y0();
                                            vs8 vs8Var = sessionsActivity22.b0;
                                            if (vs8Var != null) {
                                                vs8Var.a();
                                            }
                                        }
                                        st stVar = sessionsActivity22.a;
                                        if (stVar != null) {
                                            stVar.f();
                                        }
                                        vs8 vs8Var2 = sessionsActivity22.b0;
                                        if (vs8Var2 != null) {
                                            vs8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                pm.i3(new hea(sessionsActivity22, z32, (byte) 0), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.v0(tLObject2, jxbVar2, z32);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b3 = 1;
                        final SessionsActivity sessionsActivity2 = this.b;
                        final boolean z3 = z;
                        pm.h3(new Runnable() { // from class: fea
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                boolean z32 = z3;
                                TLObject tLObject2 = tLObject;
                                jxb jxbVar2 = jxbVar;
                                SessionsActivity sessionsActivity22 = sessionsActivity2;
                                switch (b32) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (jxbVar2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            udd uddVar = (udd) tLObject2;
                                            int size = uddVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                ykb ykbVar = uddVar.authorizations.get(i);
                                                if ((ykbVar.flags & 1) != 0) {
                                                    sessionsActivity22.h = ykbVar;
                                                } else if (ykbVar.password_pending) {
                                                    arrayList.add(ykbVar);
                                                } else {
                                                    arrayList2.add(ykbVar);
                                                }
                                            }
                                            sessionsActivity22.s = uddVar.authorization_ttl_days;
                                            sessionsActivity22.y0();
                                            vs8 vs8Var = sessionsActivity22.b0;
                                            if (vs8Var != null) {
                                                vs8Var.a();
                                            }
                                        }
                                        st stVar = sessionsActivity22.a;
                                        if (stVar != null) {
                                            stVar.f();
                                        }
                                        vs8 vs8Var2 = sessionsActivity22.b0;
                                        if (vs8Var2 != null) {
                                            vs8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                pm.i3(new hea(sessionsActivity22, z32, (byte) 0), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.v0(tLObject2, jxbVar2, z32);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        }), this.classGuid);
    }

    public final void x0() {
        this.Z = true;
    }

    public final void y0() {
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
