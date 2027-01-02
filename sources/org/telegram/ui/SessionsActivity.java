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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements fq7 {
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
    public aaa a;
    public boolean a0;
    public b78 b;
    public sp8 b0;
    public q24 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public qfb h;
    public boolean n;
    public is1 r;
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
        hashSet.add(Integer.valueOf(eve.qj));
        hashSet.add(Integer.valueOf(eve.j7));
        hashSet.add(Integer.valueOf(eve.oj));
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new fl4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        sja sjaVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            sjaVar.setTitle(md6.M0(2131742158, null));
        } else {
            sjaVar.setTitle(md6.M0(2131751378, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 21));
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new aaa(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        q24 q24Var = new q24(context, null);
        this.c = q24Var;
        q24Var.b();
        b78 b78Var = new b78((byte) 6, context, this);
        this.b = b78Var;
        b78Var.z1();
        this.b.setLayoutManager(new nt((byte) 16, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        b78 b78Var2 = this.b;
        b78Var2.a2 = true;
        b78Var2.b2 = false;
        frameLayout.addView(b78Var2, f2i.c(-1.0f, -1));
        frameLayout.addView(this.c, f2i.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        wb3 wb3Var = new wb3();
        wb3Var.n(350L);
        wb3Var.o(q33.h);
        wb3Var.C = false;
        this.b.setItemAnimator(wb3Var);
        this.b.setOnItemClickListener(new k09(this, (byte) 9));
        if (!z) {
            is1 is1Var = new is1((byte) 4, context, this);
            this.r = is1Var;
            frameLayout.addView(is1Var, f2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        z0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.w0) {
            x0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.b, 16, new Class[]{tte.class, bh5.class, l8a.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        arrayList.add(new hwe(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b6));
        int i = eve.j7;
        arrayList.add(new hwe(this.b, 262148, new Class[]{tte.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.b, 262148, new Class[]{tte.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.k6));
        arrayList.add(new hwe(this.b, 262144, new Class[]{l8a.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (gwe) null, eve.C6));
        arrayList.add(new hwe(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (gwe) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        is1 is1Var = this.r;
        if (is1Var != null) {
            is1Var.d(true, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        byte b = 0;
        x0(false);
        if (!this.w) {
            y41.a(this.currentAccount).c(new r9a(this, b));
        }
        jq7.f(this.currentAccount).b(this, jq7.w0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, jq7.w0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        is1 is1Var = this.r;
        if (is1Var != null) {
            is1Var.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        is1 is1Var = this.r;
        if (is1Var != null) {
            is1Var.d(true, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            hb1.r0(getParentActivity(), 2, new lu6(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = pm.X2(md6.M0(2131746034, null));
        alertDialog$Builder.j(md6.M0(2131746832, null), new w9a(this, b));
        alertDialog$Builder.g(md6.M0(2131751695, null), null);
        int i2 = eve.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, eve.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        aaa aaaVar = this.a;
        if (aaaVar != null) {
            aaaVar.f();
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
            if (childAt instanceof caa) {
                ((caa) childAt).b.invalidate();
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

    public final void r0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new z0e(), new t9a(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ayd(), new t9a(this, (byte) 3));
        }
    }

    public final void s0(int i, boolean[] zArr) {
        qfb qfbVar;
        if (getParentActivity() != null) {
            bf bfVar = new bf(3, null, getParentActivity());
            bfVar.m0 = false;
            bfVar.show();
            int i2 = this.N;
            ArrayList arrayList = this.d;
            if (this.w) {
                rcd rcdVar = (rcd) arrayList.get(i - i2);
                zxd zxdVar = new zxd();
                zxdVar.hash = rcdVar.hash;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(zxdVar, new k58((Object) this, (Object) bfVar, (Object) rcdVar, (byte) 16));
                if (zArr[0]) {
                    rd7.w1(this.currentAccount).u(rcdVar.bot_id);
                    return;
                }
                return;
            }
            if (i < i2 || i >= this.O) {
                qfbVar = (qfb) this.e.get(i - this.J);
            } else {
                qfbVar = (qfb) arrayList.get(i - i2);
            }
            wxd wxdVar = new wxd();
            wxdVar.hash = qfbVar.hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(wxdVar, new k58((Object) this, (Object) bfVar, (Object) qfbVar, (byte) 15));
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
    public final void t0(int i) {
        CharSequence charSequence;
        qfb qfbVar;
        boolean z;
        String str;
        int i2;
        int i3;
        boolean z2;
        py1 py1Var;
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
                String M02 = md6.M0(2131745076, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M02;
                String[] strArr = {md6.G(1, "Weeks", new Object[0]), md6.G(3, "Months", new Object[0]), md6.G(6, "Months", new Object[0]), md6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i8 = 0;
                while (i8 < 4) {
                    u39 u39Var = new u39(getParentActivity(), null);
                    u39Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                    u39Var.setTag(Integer.valueOf(i8));
                    u39Var.a(eve.v0(null, eve.a7, false), eve.v0(null, eve.y5, false));
                    u39Var.b(strArr[i8], i7 == i8);
                    linearLayout.addView(u39Var);
                    u39Var.setBackground(eve.d0(eve.v0(null, eve.c6, false), 2, -1));
                    u39Var.setOnClickListener(new pr8(this, alertDialog$Builder, b));
                    i8++;
                }
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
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
                        bfVar2.X = md6.M0(2131754015, null);
                        bfVar2.V = md6.M0(2131743550, null);
                        M0 = md6.M0(2131751314, null);
                    } else {
                        bfVar2.X = md6.M0(2131754025, null);
                        bfVar2.V = md6.M0(2131754024, null);
                        M0 = md6.M0(2131743560, null);
                    }
                    alertDialog$Builder2.j(M0, new w9a(this, (byte) 1));
                    alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                    showDialog(bfVar2);
                    TextView textView = (TextView) bfVar2.d(-1);
                    if (textView != null) {
                        fwe.X(textView, eve.k7, null);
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
                    w8d b2 = rd7.w1(this.currentAccount).b2(Long.valueOf(((npb) obj).bot_id));
                    if (b2 != null) {
                        String p = hif.p(b2);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) hif.r(b2));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new dff(b50.i("https://t.me/", p), (ute) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                sk.f0(getParentActivity(), md6.M0(2131754024, null), md6.M0(2131754025, null), md6.V(null, null, 2131754224, spannableStringBuilder), md6.M0(2131743560, null), new r9a(this, (byte) 1), this.resourceProvider, false);
                return;
            }
            return;
        }
        if (i >= this.P && i < this.Q) {
            if (getParentActivity() == null || (arrayList = this.f) == null || arrayList.isEmpty()) {
                return;
            }
            int i11 = i - this.P;
            new rf2(getParentActivity(), (npb) this.f.get(i11), new ff7((Object) this, i11, (byte) 21), this.resourceProvider).show();
            return;
        }
        if (((i < this.N || i >= this.O) && ((i < this.J || i >= this.K) && i != this.y)) || getParentActivity() == null) {
            return;
        }
        byte b3 = 16;
        ArrayList arrayList4 = this.d;
        if (z5) {
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
            boolean[] zArr = new boolean[1];
            bf bfVar3 = alertDialog$Builder3.a;
            if (z5) {
                rcd rcdVar = (rcd) arrayList4.get(i - this.N);
                bfVar3.X = md6.a0("TerminateWebSessionText", null, 2131743552, rcdVar.domain);
                bfVar3.V = md6.M0(2131743551, null);
                CharSequence M03 = md6.M0(2131751314, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                w8d b22 = rd7.w1(this.currentAccount).b2(Long.valueOf(rcdVar.bot_id));
                String k = b22 != null ? hif.k(b22, true) : "";
                gg2 gg2Var = new gg2(getParentActivity(), 1);
                gg2Var.setBackgroundDrawable(eve.L0(false));
                gg2Var.e(md6.a0("TerminateWebSessionStop", null, 2131743553, k), "", false, false, false);
                gg2Var.setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                frameLayout.addView(gg2Var, f2i.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                gg2Var.setOnClickListener(new kf(zArr, b));
                bfVar3.K = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                bfVar3.X = md6.M0(2131743555, null);
                bfVar3.V = md6.M0(2131754026, null);
                charSequence = md6.M0(2131743560, null);
            }
            alertDialog$Builder3.j(charSequence, new xg(this, i, zArr, b3));
            alertDialog$Builder3.g(md6.M0(2131752532, null), null);
            showDialog(bfVar3);
            TextView textView2 = (TextView) bfVar3.d(-1);
            if (textView2 != null) {
                fwe.X(textView2, eve.k7, null);
                return;
            }
            return;
        }
        if (i == this.y) {
            qfbVar = this.h;
            z = true;
        } else {
            int i12 = this.N;
            qfbVar = (i < i12 || i >= this.O) ? (qfb) this.e.get(i - this.J) : (qfb) arrayList4.get(i - i12);
            z = false;
        }
        if (qfbVar != null) {
            i88 i88Var = new i88(this, (byte) 22);
            db1 db1Var = new db1(getParentActivity(), z4);
            db1Var.T0 = true;
            Activity parentActivity = getParentActivity();
            db1Var.l1 = qfbVar;
            db1Var.m1 = this;
            db1Var.D();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            p39 p39Var = new p39(parentActivity);
            db1Var.n1 = p39Var;
            p39Var.setOnClickListener(new i6(db1Var, b3));
            p39Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(p39Var, f2i.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            sr2.s(textView3, 2, 20.0f);
            fwe.X(textView3, eve.A6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, f2i.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            fwe.X(textView4, eve.s6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, f2i.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((qfbVar.flags & 1) != 0 ? md6.M0(2131747358, null) : md6.x(qfbVar.date_active, true));
            StringBuilder sb = new StringBuilder();
            if (qfbVar.device_model.length() != 0) {
                sb.append(qfbVar.device_model);
            }
            if (sb.length() == 0) {
                if (qfbVar.platform.length() != 0) {
                    sb.append(qfbVar.platform);
                }
                if (qfbVar.system_version.length() != 0) {
                    if (qfbVar.platform.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append(qfbVar.system_version);
                }
            }
            textView3.setText(sb);
            String lowerCase = qfbVar.platform.toLowerCase();
            if (lowerCase.isEmpty()) {
                lowerCase = qfbVar.system_version.toLowerCase();
            }
            String lowerCase2 = qfbVar.device_model.toLowerCase();
            if ((!lowerCase.contains("android") && !lowerCase.contains("ios")) || ((str = qfbVar.app_name) != null && str.toLowerCase().contains("web"))) {
                if (lowerCase2.contains("safari")) {
                    i2 = eve.O7;
                    i3 = R.raw.safari_30;
                } else if (lowerCase2.contains("edge")) {
                    i2 = eve.O7;
                    i3 = R.raw.edge_30;
                } else {
                    if (lowerCase2.contains("chrome")) {
                        i2 = eve.O7;
                        z2 = true;
                        i3 = R.raw.chrome_30;
                        ShapeDrawable I = eve.I(pm.M(42.0f), eve.v0(null, i2, false));
                        bwe M = fwe.M(i2);
                        p39Var.setBackground(I);
                        fwe.j(p39Var, I, M, null, null);
                        if (z2) {
                            p39Var.f(i3, 50, 50, new int[]{0, eve.v0(null, i2, false)});
                        } else {
                            p39Var.setImageDrawable(db1Var.getContext().getDrawable(i3));
                        }
                        py1Var = new py1(parentActivity, false);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(qfbVar.app_name);
                        sb2.append(" ");
                        sb2.append(qfbVar.app_version);
                        ((TextView) py1Var.d).setText(sb2);
                        Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                        View view = py1Var.c;
                        i4 = eve.g6;
                        mode = PorterDuff.Mode.SRC_IN;
                        fwe.x((ImageView) view, mutate, i4, null, mode);
                        ((ImageView) view).setImageDrawable(mutate);
                        ((TextView) py1Var.e).setText(md6.M0(2131754175, null));
                        linearLayout2.addView(py1Var);
                        if (qfbVar.sim_bind_primary) {
                            py1 py1Var2 = new py1(parentActivity, false);
                            ((TextView) py1Var2.d).setText(md6.M0(2131744827, null));
                            Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_policy).mutate();
                            View view2 = py1Var2.c;
                            fwe.x((ImageView) view2, mutate2, i4, null, mode);
                            ((ImageView) view2).setImageDrawable(mutate2);
                            ((TextView) py1Var2.e).setText(md6.M0(2131744826, null));
                            linearLayout2.addView(py1Var2);
                            py1Var.b = true;
                            py1Var = py1Var2;
                        }
                        if (qfbVar.country.length() != 0) {
                            py1 py1Var3 = new py1(parentActivity, false);
                            ((TextView) py1Var3.d).setText(qfbVar.country);
                            Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                            View view3 = py1Var3.c;
                            fwe.x((ImageView) view3, mutate3, i4, null, mode);
                            ((ImageView) view3).setImageDrawable(mutate3);
                            ((TextView) py1Var3.e).setText(md6.M0(2131748363, null));
                            byte b4 = 0;
                            py1Var3.setOnClickListener(new i8a(db1Var, qfbVar, b4));
                            py1Var3.setOnLongClickListener(new j8a(db1Var, qfbVar, b4));
                            int i13 = eve.c6;
                            km9 d0 = eve.d0(eve.v0(null, i13, false), 2, -1);
                            bwe M2 = fwe.M(i13);
                            py1Var3.setBackground(d0);
                            fwe.j(py1Var3, d0, null, M2, null);
                            linearLayout2.addView(py1Var3);
                            py1Var.b = true;
                            py1Var = py1Var3;
                        }
                        if (qfbVar.ip.length() != 0) {
                            py1 py1Var4 = new py1(parentActivity, false);
                            ((TextView) py1Var4.d).setText(qfbVar.ip);
                            Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                            View view4 = py1Var4.c;
                            fwe.x((ImageView) view4, mutate4, i4, null, mode);
                            ((ImageView) view4).setImageDrawable(mutate4);
                            ((TextView) py1Var4.e).setText(md6.M0(2131748744, null));
                            byte b5 = 1;
                            py1Var4.setOnClickListener(new i8a(db1Var, qfbVar, b5));
                            py1Var4.setOnLongClickListener(new j8a(db1Var, qfbVar, b5));
                            int i14 = eve.c6;
                            km9 d02 = eve.d0(eve.v0(null, i14, false), 2, -1);
                            bwe M3 = fwe.M(i14);
                            py1Var4.setBackground(d02);
                            fwe.j(py1Var4, d02, null, M3, null);
                            linearLayout2.addView(py1Var4);
                            z3 = true;
                            py1Var.b = true;
                            py1Var = py1Var4;
                        } else {
                            z3 = true;
                        }
                        i5 = qfbVar.api_id;
                        if (i5 != 2040 && i5 != 2496) {
                            py1 py1Var5 = new py1(parentActivity, z3);
                            ((TextView) py1Var5.d).setText(md6.M0(2131754708, null));
                            Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                            View view5 = py1Var5.c;
                            fwe.x((ImageView) view5, mutate5, i4, null, mode);
                            ((ImageView) view5).setImageDrawable(mutate5);
                            ((Switch) py1Var5.f).c(!qfbVar.encrypted_requests_disabled, false);
                            int i15 = eve.c6;
                            km9 d03 = eve.d0(eve.v0(null, i15, false), 7, -1);
                            bwe M4 = fwe.M(i15);
                            py1Var5.setBackground(d03);
                            fwe.j(py1Var5, d03, null, M4, null);
                            py1Var5.setOnClickListener(new k8a(db1Var, py1Var5, qfbVar, (byte) 0));
                            py1Var.b = true;
                            ((TextView) py1Var5.e).setText(md6.M0(2131754707, null));
                            linearLayout2.addView(py1Var5);
                            py1Var = py1Var5;
                        }
                        if (qfbVar.api_id != 22) {
                            py1 py1Var6 = new py1(parentActivity, true);
                            ((TextView) py1Var6.d).setText(md6.M0(2131754710, null));
                            Drawable mutate6 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                            View view6 = py1Var6.c;
                            fwe.x((ImageView) view6, mutate6, i4, null, mode);
                            ((ImageView) view6).setImageDrawable(mutate6);
                            ((Switch) py1Var6.f).c(!qfbVar.call_requests_disabled, false);
                            int i16 = eve.c6;
                            km9 d04 = eve.d0(eve.v0(null, i16, false), 7, -1);
                            bwe M5 = fwe.M(i16);
                            py1Var6.setBackground(d04);
                            fwe.j(py1Var6, d04, null, M5, null);
                            py1Var6.setOnClickListener(new k8a(db1Var, py1Var6, qfbVar, (byte) 1));
                            py1Var.b = true;
                            ((TextView) py1Var6.e).setText(md6.M0(2131754709, null));
                            linearLayout2.addView(py1Var6);
                        }
                        if (!z) {
                            TextView textView5 = new TextView(parentActivity);
                            textView5.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                            textView5.setGravity(17);
                            textView5.setTextSize(1, 14.0f);
                            textView5.setTypeface(pm.o());
                            textView5.setText(md6.M0(2131743556, null));
                            fwe.X(textView5, eve.Bi, null);
                            int M6 = pm.M(24.0f);
                            int i17 = eve.ea;
                            int v0 = eve.v0(null, i17, false);
                            int i18 = eve.X5;
                            int p2 = im2.p(eve.v0(null, i18, false), jq7.E1);
                            km9 h0 = eve.h0(M6, M6, M6, M6, v0, p2, p2);
                            bwe M7 = fwe.M(i17);
                            bwe g = fwe.g(i18, jq7.E1);
                            textView5.setBackground(h0);
                            fwe.j(textView5, h0, M7, g, null);
                            linearLayout2.addView(textView5, f2i.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                            textView5.setOnClickListener(new ps(db1Var, i88Var, qfbVar, this));
                        }
                        ScrollView scrollView = new ScrollView(parentActivity);
                        scrollView.addView(linearLayout2);
                        db1Var.Q = scrollView;
                        db1Var.show();
                    }
                    if (lowerCase2.contains("firefox")) {
                        i2 = eve.I7;
                        i3 = R.raw.firefox_30;
                    } else if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                        i3 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                        i2 = eve.O7;
                        z2 = false;
                        ShapeDrawable I2 = eve.I(pm.M(42.0f), eve.v0(null, i2, false));
                        bwe M8 = fwe.M(i2);
                        p39Var.setBackground(I2);
                        fwe.j(p39Var, I2, M8, null, null);
                        if (z2) {
                        }
                        py1Var = new py1(parentActivity, false);
                        StringBuilder sb22 = new StringBuilder();
                        sb22.append(qfbVar.app_name);
                        sb22.append(" ");
                        sb22.append(qfbVar.app_version);
                        ((TextView) py1Var.d).setText(sb22);
                        Drawable mutate7 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                        View view7 = py1Var.c;
                        i4 = eve.g6;
                        mode = PorterDuff.Mode.SRC_IN;
                        fwe.x((ImageView) view7, mutate7, i4, null, mode);
                        ((ImageView) view7).setImageDrawable(mutate7);
                        ((TextView) py1Var.e).setText(md6.M0(2131754175, null));
                        linearLayout2.addView(py1Var);
                        if (qfbVar.sim_bind_primary) {
                        }
                        if (qfbVar.country.length() != 0) {
                        }
                        if (qfbVar.ip.length() != 0) {
                        }
                        i5 = qfbVar.api_id;
                        if (i5 != 2040) {
                            py1 py1Var52 = new py1(parentActivity, z3);
                            ((TextView) py1Var52.d).setText(md6.M0(2131754708, null));
                            Drawable mutate52 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                            View view52 = py1Var52.c;
                            fwe.x((ImageView) view52, mutate52, i4, null, mode);
                            ((ImageView) view52).setImageDrawable(mutate52);
                            ((Switch) py1Var52.f).c(!qfbVar.encrypted_requests_disabled, false);
                            int i152 = eve.c6;
                            km9 d032 = eve.d0(eve.v0(null, i152, false), 7, -1);
                            bwe M42 = fwe.M(i152);
                            py1Var52.setBackground(d032);
                            fwe.j(py1Var52, d032, null, M42, null);
                            py1Var52.setOnClickListener(new k8a(db1Var, py1Var52, qfbVar, (byte) 0));
                            py1Var.b = true;
                            ((TextView) py1Var52.e).setText(md6.M0(2131754707, null));
                            linearLayout2.addView(py1Var52);
                            py1Var = py1Var52;
                        }
                        if (qfbVar.api_id != 22) {
                        }
                        if (!z) {
                        }
                        ScrollView scrollView2 = new ScrollView(parentActivity);
                        scrollView2.addView(linearLayout2);
                        db1Var.Q = scrollView2;
                        db1Var.show();
                    }
                }
                z2 = true;
                ShapeDrawable I22 = eve.I(pm.M(42.0f), eve.v0(null, i2, false));
                bwe M82 = fwe.M(i2);
                p39Var.setBackground(I22);
                fwe.j(p39Var, I22, M82, null, null);
                if (z2) {
                }
                py1Var = new py1(parentActivity, false);
                StringBuilder sb222 = new StringBuilder();
                sb222.append(qfbVar.app_name);
                sb222.append(" ");
                sb222.append(qfbVar.app_version);
                ((TextView) py1Var.d).setText(sb222);
                Drawable mutate72 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                View view72 = py1Var.c;
                i4 = eve.g6;
                mode = PorterDuff.Mode.SRC_IN;
                fwe.x((ImageView) view72, mutate72, i4, null, mode);
                ((ImageView) view72).setImageDrawable(mutate72);
                ((TextView) py1Var.e).setText(md6.M0(2131754175, null));
                linearLayout2.addView(py1Var);
                if (qfbVar.sim_bind_primary) {
                }
                if (qfbVar.country.length() != 0) {
                }
                if (qfbVar.ip.length() != 0) {
                }
                i5 = qfbVar.api_id;
                if (i5 != 2040) {
                }
                if (qfbVar.api_id != 22) {
                }
                if (!z) {
                }
                ScrollView scrollView22 = new ScrollView(parentActivity);
                scrollView22.addView(linearLayout2);
                db1Var.Q = scrollView22;
                db1Var.show();
            }
            if (lowerCase.contains("ubuntu")) {
                i2 = eve.N7;
                i3 = R.raw.ubuntu_30;
            } else if (lowerCase.contains("linux")) {
                i2 = eve.N7;
                i3 = R.raw.linux_30;
            } else if (lowerCase.contains("ios")) {
                i3 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                i2 = eve.N7;
            } else {
                if (lowerCase.contains("windows")) {
                    i2 = eve.M7;
                } else if (lowerCase.contains("macos")) {
                    i2 = eve.M7;
                    i3 = R.raw.mac_30;
                } else if (lowerCase.contains("android")) {
                    i2 = eve.L7;
                    i3 = R.raw.android_30;
                } else {
                    if (!qfbVar.app_name.toLowerCase().contains("desktop")) {
                        i2 = eve.O7;
                        z2 = true;
                        i3 = R.raw.chrome_30;
                        ShapeDrawable I222 = eve.I(pm.M(42.0f), eve.v0(null, i2, false));
                        bwe M822 = fwe.M(i2);
                        p39Var.setBackground(I222);
                        fwe.j(p39Var, I222, M822, null, null);
                        if (z2) {
                        }
                        py1Var = new py1(parentActivity, false);
                        StringBuilder sb2222 = new StringBuilder();
                        sb2222.append(qfbVar.app_name);
                        sb2222.append(" ");
                        sb2222.append(qfbVar.app_version);
                        ((TextView) py1Var.d).setText(sb2222);
                        Drawable mutate722 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
                        View view722 = py1Var.c;
                        i4 = eve.g6;
                        mode = PorterDuff.Mode.SRC_IN;
                        fwe.x((ImageView) view722, mutate722, i4, null, mode);
                        ((ImageView) view722).setImageDrawable(mutate722);
                        ((TextView) py1Var.e).setText(md6.M0(2131754175, null));
                        linearLayout2.addView(py1Var);
                        if (qfbVar.sim_bind_primary) {
                        }
                        if (qfbVar.country.length() != 0) {
                        }
                        if (qfbVar.ip.length() != 0) {
                        }
                        i5 = qfbVar.api_id;
                        if (i5 != 2040) {
                        }
                        if (qfbVar.api_id != 22) {
                        }
                        if (!z) {
                        }
                        ScrollView scrollView222 = new ScrollView(parentActivity);
                        scrollView222.addView(linearLayout2);
                        db1Var.Q = scrollView222;
                        db1Var.show();
                    }
                    i2 = eve.M7;
                }
                i3 = R.raw.windows_30;
            }
            z2 = true;
            ShapeDrawable I2222 = eve.I(pm.M(42.0f), eve.v0(null, i2, false));
            bwe M8222 = fwe.M(i2);
            p39Var.setBackground(I2222);
            fwe.j(p39Var, I2222, M8222, null, null);
            if (z2) {
            }
            py1Var = new py1(parentActivity, false);
            StringBuilder sb22222 = new StringBuilder();
            sb22222.append(qfbVar.app_name);
            sb22222.append(" ");
            sb22222.append(qfbVar.app_version);
            ((TextView) py1Var.d).setText(sb22222);
            Drawable mutate7222 = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view7222 = py1Var.c;
            i4 = eve.g6;
            mode = PorterDuff.Mode.SRC_IN;
            fwe.x((ImageView) view7222, mutate7222, i4, null, mode);
            ((ImageView) view7222).setImageDrawable(mutate7222);
            ((TextView) py1Var.e).setText(md6.M0(2131754175, null));
            linearLayout2.addView(py1Var);
            if (qfbVar.sim_bind_primary) {
            }
            if (qfbVar.country.length() != 0) {
            }
            if (qfbVar.ip.length() != 0) {
            }
            i5 = qfbVar.api_id;
            if (i5 != 2040) {
            }
            if (qfbVar.api_id != 22) {
            }
            if (!z) {
            }
            ScrollView scrollView2222 = new ScrollView(parentActivity);
            scrollView2222.addView(linearLayout2);
            db1Var.Q = scrollView2222;
            db1Var.show();
        }
    }

    public final /* synthetic */ void u0() {
        y41.a(this.currentAccount).b();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            hzd hzdVar = new hzd();
            hzdVar.bot = rd7.w1(this.currentAccount).s1(((npb) this.f.get(0)).bot_id);
            hzdVar.deleted = true;
            hzdVar.recipients = new cyb();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(hzdVar, new t9a(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new z0e(), new t9a(this, b));
    }

    public final /* synthetic */ void w0(TLObject tLObject, bvb bvbVar, boolean z) {
        this.n = false;
        if (bvbVar == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            sfd sfdVar = (sfd) tLObject;
            rd7.w1(this.currentAccount).o4(sfdVar.users, false);
            arrayList.addAll(sfdVar.authorizations);
            z0();
        }
        aaa aaaVar = this.a;
        if (aaaVar != null) {
            aaaVar.f();
        }
        sp8 sp8Var = this.b0;
        if (sp8Var != null) {
            sp8Var.a();
        }
        int i = this.Y;
        if (i > 0) {
            int i2 = i - 1;
            this.Y = i2;
            if (i2 > 0) {
                pm.i3(new u9a(this, z, (byte) 1), 2500L);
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
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new jwd((byte) 11), new RequestDelegate(this) { // from class: x9a
                public final /* synthetic */ SessionsActivity b;

                {
                    this.b = this;
                }

                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(final TLObject tLObject, final bvb bvbVar) {
                    switch (b) {
                        case 0:
                            final byte b2 = 0;
                            final SessionsActivity sessionsActivity = this.b;
                            final boolean z2 = z;
                            pm.h3(new Runnable() { // from class: s9a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    boolean z3 = z2;
                                    TLObject tLObject2 = tLObject;
                                    bvb bvbVar2 = bvbVar;
                                    SessionsActivity sessionsActivity2 = sessionsActivity;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity2.e;
                                            ArrayList arrayList2 = sessionsActivity2.d;
                                            sessionsActivity2.n = false;
                                            if (bvbVar2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                xdd xddVar = (xdd) tLObject2;
                                                int size = xddVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    qfb qfbVar = xddVar.authorizations.get(i);
                                                    if ((qfbVar.flags & 1) != 0) {
                                                        sessionsActivity2.h = qfbVar;
                                                    } else if (qfbVar.password_pending) {
                                                        arrayList.add(qfbVar);
                                                    } else {
                                                        arrayList2.add(qfbVar);
                                                    }
                                                }
                                                sessionsActivity2.s = xddVar.authorization_ttl_days;
                                                sessionsActivity2.z0();
                                                sp8 sp8Var = sessionsActivity2.b0;
                                                if (sp8Var != null) {
                                                    sp8Var.a();
                                                }
                                            }
                                            aaa aaaVar = sessionsActivity2.a;
                                            if (aaaVar != null) {
                                                aaaVar.f();
                                            }
                                            sp8 sp8Var2 = sessionsActivity2.b0;
                                            if (sp8Var2 != null) {
                                                sp8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.Y = i3;
                                                if (i3 > 0) {
                                                    pm.i3(new u9a(sessionsActivity2, z3, (byte) 0), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity2.w0(tLObject2, bvbVar2, z3);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b3 = 1;
                            final SessionsActivity sessionsActivity2 = this.b;
                            final boolean z3 = z;
                            pm.h3(new Runnable() { // from class: s9a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b32 = b3;
                                    boolean z32 = z3;
                                    TLObject tLObject2 = tLObject;
                                    bvb bvbVar2 = bvbVar;
                                    SessionsActivity sessionsActivity22 = sessionsActivity2;
                                    switch (b32) {
                                        case 0:
                                            ArrayList arrayList = sessionsActivity22.e;
                                            ArrayList arrayList2 = sessionsActivity22.d;
                                            sessionsActivity22.n = false;
                                            if (bvbVar2 == null) {
                                                arrayList2.clear();
                                                arrayList.clear();
                                                xdd xddVar = (xdd) tLObject2;
                                                int size = xddVar.authorizations.size();
                                                for (int i = 0; i < size; i++) {
                                                    qfb qfbVar = xddVar.authorizations.get(i);
                                                    if ((qfbVar.flags & 1) != 0) {
                                                        sessionsActivity22.h = qfbVar;
                                                    } else if (qfbVar.password_pending) {
                                                        arrayList.add(qfbVar);
                                                    } else {
                                                        arrayList2.add(qfbVar);
                                                    }
                                                }
                                                sessionsActivity22.s = xddVar.authorization_ttl_days;
                                                sessionsActivity22.z0();
                                                sp8 sp8Var = sessionsActivity22.b0;
                                                if (sp8Var != null) {
                                                    sp8Var.a();
                                                }
                                            }
                                            aaa aaaVar = sessionsActivity22.a;
                                            if (aaaVar != null) {
                                                aaaVar.f();
                                            }
                                            sp8 sp8Var2 = sessionsActivity22.b0;
                                            if (sp8Var2 != null) {
                                                sp8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.Y;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.Y = i3;
                                                if (i3 > 0) {
                                                    pm.i3(new u9a(sessionsActivity22, z32, (byte) 0), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity22.w0(tLObject2, bvbVar2, z32);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new jwd((byte) 2), new RequestDelegate(this) { // from class: x9a
            public final /* synthetic */ SessionsActivity b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, final bvb bvbVar) {
                switch (b2) {
                    case 0:
                        final byte b22 = 0;
                        final SessionsActivity sessionsActivity = this.b;
                        final boolean z2 = z;
                        pm.h3(new Runnable() { // from class: s9a
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b22;
                                boolean z32 = z2;
                                TLObject tLObject2 = tLObject;
                                bvb bvbVar2 = bvbVar;
                                SessionsActivity sessionsActivity22 = sessionsActivity;
                                switch (b32) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (bvbVar2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            xdd xddVar = (xdd) tLObject2;
                                            int size = xddVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                qfb qfbVar = xddVar.authorizations.get(i);
                                                if ((qfbVar.flags & 1) != 0) {
                                                    sessionsActivity22.h = qfbVar;
                                                } else if (qfbVar.password_pending) {
                                                    arrayList.add(qfbVar);
                                                } else {
                                                    arrayList2.add(qfbVar);
                                                }
                                            }
                                            sessionsActivity22.s = xddVar.authorization_ttl_days;
                                            sessionsActivity22.z0();
                                            sp8 sp8Var = sessionsActivity22.b0;
                                            if (sp8Var != null) {
                                                sp8Var.a();
                                            }
                                        }
                                        aaa aaaVar = sessionsActivity22.a;
                                        if (aaaVar != null) {
                                            aaaVar.f();
                                        }
                                        sp8 sp8Var2 = sessionsActivity22.b0;
                                        if (sp8Var2 != null) {
                                            sp8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                pm.i3(new u9a(sessionsActivity22, z32, (byte) 0), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.w0(tLObject2, bvbVar2, z32);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b3 = 1;
                        final SessionsActivity sessionsActivity2 = this.b;
                        final boolean z3 = z;
                        pm.h3(new Runnable() { // from class: s9a
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                boolean z32 = z3;
                                TLObject tLObject2 = tLObject;
                                bvb bvbVar2 = bvbVar;
                                SessionsActivity sessionsActivity22 = sessionsActivity2;
                                switch (b32) {
                                    case 0:
                                        ArrayList arrayList = sessionsActivity22.e;
                                        ArrayList arrayList2 = sessionsActivity22.d;
                                        sessionsActivity22.n = false;
                                        if (bvbVar2 == null) {
                                            arrayList2.clear();
                                            arrayList.clear();
                                            xdd xddVar = (xdd) tLObject2;
                                            int size = xddVar.authorizations.size();
                                            for (int i = 0; i < size; i++) {
                                                qfb qfbVar = xddVar.authorizations.get(i);
                                                if ((qfbVar.flags & 1) != 0) {
                                                    sessionsActivity22.h = qfbVar;
                                                } else if (qfbVar.password_pending) {
                                                    arrayList.add(qfbVar);
                                                } else {
                                                    arrayList2.add(qfbVar);
                                                }
                                            }
                                            sessionsActivity22.s = xddVar.authorization_ttl_days;
                                            sessionsActivity22.z0();
                                            sp8 sp8Var = sessionsActivity22.b0;
                                            if (sp8Var != null) {
                                                sp8Var.a();
                                            }
                                        }
                                        aaa aaaVar = sessionsActivity22.a;
                                        if (aaaVar != null) {
                                            aaaVar.f();
                                        }
                                        sp8 sp8Var2 = sessionsActivity22.b0;
                                        if (sp8Var2 != null) {
                                            sp8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.Y;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.Y = i3;
                                            if (i3 > 0) {
                                                pm.i3(new u9a(sessionsActivity22, z32, (byte) 0), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.w0(tLObject2, bvbVar2, z32);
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
