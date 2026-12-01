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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class SessionsActivity extends org.telegram.ui.ActionBar.e implements jr7 {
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
    public hs8 Y;
    public ufa a;
    public b1a b;
    public k44 c;
    public final ArrayList d;
    public final ArrayList e;
    public ArrayList f;
    public TLRPC.TL_authorization h;
    public boolean n;
    public qfa r;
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
        hashSet.add(Integer.valueOf(ctb.yj));
        hashSet.add(Integer.valueOf(ctb.p7));
        hashSet.add(Integer.valueOf(ctb.wj));
        hashSet.add(Integer.valueOf(ctb.A6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        new sm4(context, null).setIsSingleCell(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        kqa kqaVar = this.simpleActionBar;
        boolean z = this.w;
        if (z) {
            kqaVar.setTitle(ve6.M0(2131742461, null));
        } else {
            kqaVar.setTitle(ve6.M0(2131751412, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 13));
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new ufa(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        k44 k44Var = new k44(context, null);
        this.c = k44Var;
        k44Var.b();
        b1a b1aVar = new b1a((byte) 2, context, this);
        this.b = b1aVar;
        b1aVar.x1();
        this.b.setLayoutManager(new yr((byte) 16, i, false));
        this.b.setSectionsDrawBackground(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setEmptyView(this.c);
        b1a b1aVar2 = this.b;
        b1aVar2.X1 = true;
        b1aVar2.Y1 = false;
        frameLayout.addView(b1aVar2, uxe.c(-1.0f, -1));
        frameLayout.addView(this.c, uxe.e(-1, -1, 17));
        this.b.setAdapter(this.a);
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        this.b.setItemAnimator(fd3Var);
        this.b.setOnItemClickListener(new k89(this, (byte) 7));
        if (!z) {
            qfa qfaVar = new qfa(this, context);
            this.r = qfaVar;
            frameLayout.addView(qfaVar, uxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        q0();
        return this.fragmentView;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.u0) {
            o0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.b, 16, new Class[]{trb.class, mi5.class, dea.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        arrayList.add(new cub(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h6));
        int i = ctb.p7;
        arrayList.add(new cub(this.b, 262148, new Class[]{trb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.b, 262148, new Class[]{trb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.q6));
        arrayList.add(new cub(this.b, 262144, new Class[]{dea.class}, new String[]{"onlineTextView"}, (Drawable[]) null, (bub) null, ctb.I6));
        arrayList.add(new cub(this.r, 0, new Class[]{UndoView.class}, new String[]{"undoImageView"}, (Drawable[]) null, (bub) null, i));
        return arrayList;
    }

    public final int h0() {
        ArrayList arrayList = this.d;
        if (arrayList.size() == 0 && this.n) {
            return 0;
        }
        return arrayList.size() + (!this.w ? 1 : 0);
    }

    public final /* synthetic */ void i0() {
        if (!this.w) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new lfa(this, (byte) 2));
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWebAuthorizations(), new lfa(this, (byte) 3));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i, boolean[] zArr) {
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
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetwebauthorization, new cs8(this, hdVar, tL_webAuthorization, (byte) 13));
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(resetauthorization, new cs8(this, hdVar, tL_authorization, (byte) 12));
        }
    }

    public final void k0(int i) {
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
                String M02 = ve6.M0(2131745273, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M02;
                String[] strArr = {ve6.G(1, "Weeks", new Object[0]), ve6.G(3, "Months", new Object[0]), ve6.G(6, "Months", new Object[0]), ve6.G(1, "Years", new Object[0])};
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                int i6 = 0;
                while (i6 < 4) {
                    z69 z69Var = new z69(getParentActivity(), null);
                    float f2 = f;
                    z69Var.setPadding(gl.M(f), 0, gl.M(f2), 0);
                    z69Var.setTag(Integer.valueOf(i6));
                    z69Var.a(ctb.w0(null, ctb.g7, false), ctb.w0(null, ctb.E5, false));
                    z69Var.b(strArr[i6], i5 == i6);
                    linearLayout.addView(z69Var);
                    z69Var.setBackground(ctb.f0(ctb.w0(null, ctb.i6, false), 2, -1));
                    z69Var.setOnClickListener(new e29(this, alertDialog$Builder, (byte) 12));
                    i6++;
                    f = f2;
                }
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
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
                        hdVar2.U = ve6.M0(2131754047, null);
                        hdVar2.S = ve6.M0(2131743844, null);
                        M0 = ve6.M0(2131751348, null);
                    } else {
                        hdVar2.U = ve6.M0(2131754057, null);
                        hdVar2.S = ve6.M0(2131754056, null);
                        M0 = ve6.M0(2131743854, null);
                    }
                    alertDialog$Builder2.j(M0, new ofa(this, b));
                    alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                    showDialog(hdVar2);
                    TextView textView = (TextView) hdVar2.c(-1);
                    if (textView != null) {
                        aub.X(textView, ctb.q7, null);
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
                        String p = ogc.p(X1);
                        if (TextUtils.isEmpty(p)) {
                            spannableStringBuilder.append((CharSequence) ogc.r(X1));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder("@").append((CharSequence) p);
                            append.setSpan(new jdc(m00.i("https://t.me/", p), (urb) null), 0, append.length(), 33);
                            spannableStringBuilder.append((CharSequence) append);
                        }
                    }
                }
                ij.f0(getParentActivity(), ve6.M0(2131754056, null), ve6.M0(2131754057, null), ve6.V(null, null, 2131754256, spannableStringBuilder), ve6.M0(2131743854, null), new jfa(this, b), this.resourceProvider, false);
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
            new gh2(getParentActivity(), (TL_account.TL_connectedBot) this.f.get(i9), new zh7(this, i9, b2), this.resourceProvider).show();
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
                hdVar3.U = ve6.a0("TerminateWebSessionText", null, 2131743846, tL_webAuthorization.domain);
                hdVar3.S = ve6.M0(2131743845, null);
                CharSequence M03 = ve6.M0(2131751348, null);
                FrameLayout frameLayout = new FrameLayout(getParentActivity());
                TLRPC.User X12 = fg7.s1(this.currentAccount).X1(Long.valueOf(tL_webAuthorization.bot_id));
                String k = X12 != null ? ogc.k(X12, true) : "";
                vh2 vh2Var = new vh2(getParentActivity(), 1);
                vh2Var.setBackgroundDrawable(ctb.L0(false));
                vh2Var.e(ve6.a0("TerminateWebSessionStop", null, 2131743847, k), "", false, false, false);
                vh2Var.setPadding(ve6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ve6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                frameLayout.addView(vh2Var, uxe.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                vh2Var.setOnClickListener(new ce(zArr, (byte) 13));
                hdVar3.H = (byte) 16;
                alertDialog$Builder3.n(frameLayout);
                charSequence = M03;
            } else {
                hdVar3.U = ve6.M0(2131743849, null);
                hdVar3.S = ve6.M0(2131754058, null);
                charSequence = ve6.M0(2131743854, null);
            }
            alertDialog$Builder3.j(charSequence, new af(this, i, zArr, b3));
            alertDialog$Builder3.g(ve6.M0(2131752562, null), null);
            showDialog(hdVar3);
            TextView textView2 = (TextView) hdVar3.c(-1);
            if (textView2 != null) {
                aub.X(textView2, ctb.q7, null);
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
            rfa rfaVar = new rfa(this);
            cea ceaVar = new cea(getParentActivity(), false);
            ceaVar.Q0 = true;
            Activity parentActivity = getParentActivity();
            ceaVar.h1 = tL_authorization;
            ceaVar.i1 = this;
            ceaVar.G();
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
            u69 u69Var = new u69(parentActivity);
            ceaVar.j1 = u69Var;
            u69Var.setOnClickListener(new uda(ceaVar));
            u69Var.setScaleType(ImageView.ScaleType.CENTER);
            linearLayout2.addView(u69Var, uxe.t(70, 70, 1, 0, 16, 0, 0));
            TextView textView3 = new TextView(parentActivity);
            et2.s(textView3, 2, 20.0f);
            aub.X(textView3, ctb.G6, null);
            textView3.setGravity(17);
            linearLayout2.addView(textView3, uxe.t(-1, -2, 1, 21, 12, 21, 0));
            TextView textView4 = new TextView(parentActivity);
            aub.X(textView4, ctb.y6, null);
            textView4.setTextSize(2, 13.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, uxe.t(-1, -2, 1, 21, 4, 21, 21));
            textView4.setText((tL_authorization.flags & 1) != 0 ? ve6.M0(2131747545, null) : ve6.x(tL_authorization.date_active, true));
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
                i3 = ctb.U7;
                i2 = R.raw.safari_30;
            } else if (lowerCase2.contains("edge")) {
                i3 = ctb.U7;
                i2 = R.raw.edge_30;
            } else if (lowerCase2.contains("chrome")) {
                i3 = ctb.U7;
                i2 = R.raw.chrome_30;
            } else if (lowerCase2.contains("firefox")) {
                i3 = ctb.O7;
                i2 = R.raw.firefox_30;
            } else if (lowerCase2.contains("opera") || lowerCase2.contains("firefox") || lowerCase2.contains("vivaldi")) {
                i2 = lowerCase2.contains("opera") ? R.drawable.device_web_opera : lowerCase2.contains("firefox") ? R.drawable.device_web_firefox : R.drawable.device_web_other;
                i3 = ctb.U7;
                b = 0;
            } else {
                if (lowerCase.contains("ubuntu")) {
                    i3 = ctb.T7;
                    i2 = R.raw.ubuntu_30;
                } else if (lowerCase.contains("linux")) {
                    i3 = ctb.T7;
                    i2 = R.raw.linux_30;
                } else if (lowerCase.contains("ios")) {
                    i2 = lowerCase2.contains("ipad") ? R.raw.ipad_30 : R.raw.iphone_30;
                    i3 = ctb.T7;
                } else {
                    if (lowerCase.contains("windows")) {
                        i3 = ctb.S7;
                    } else if (lowerCase.contains("macos")) {
                        i3 = ctb.S7;
                        i2 = R.raw.mac_30;
                    } else if (lowerCase.contains("android")) {
                        i3 = ctb.R7;
                        i2 = R.raw.android_30;
                    } else if (tL_authorization.app_name.toLowerCase().contains("desktop")) {
                        i3 = ctb.S7;
                    } else {
                        i3 = ctb.U7;
                        i2 = R.raw.chrome_30;
                    }
                    i2 = R.raw.windows_30;
                }
                b = 1;
            }
            ShapeDrawable K = ctb.K(gl.M(42.0f), ctb.w0(null, i3, false));
            wtb M = aub.M(i3);
            u69Var.setBackground(K);
            aub.j(u69Var, K, M, null, null);
            if (b != 0) {
                u69Var.f(i2, 50, 50, new int[]{0, ctb.w0(null, i3, false)});
            } else {
                u69Var.setImageDrawable(ceaVar.getContext().getDrawable(i2));
            }
            qz1 qz1Var = new qz1(parentActivity, false);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_authorization.app_name);
            sb2.append(" ");
            sb2.append(tL_authorization.app_version);
            ((TextView) qz1Var.d).setText(sb2);
            Drawable mutate = parentActivity.getDrawable(R.drawable.menu_devices).mutate();
            View view = qz1Var.c;
            int i11 = ctb.m6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            aub.x((ImageView) view, mutate, i11, null, mode);
            ((ImageView) view).setImageDrawable(mutate);
            ((TextView) qz1Var.e).setText(ve6.M0(2131754207, null));
            linearLayout2.addView(qz1Var);
            if (tL_authorization.country.length() != 0) {
                qz1 qz1Var2 = new qz1(parentActivity, false);
                ((TextView) qz1Var2.d).setText(tL_authorization.country);
                Drawable mutate2 = parentActivity.getDrawable(R.drawable.msg_location).mutate();
                View view2 = qz1Var2.c;
                aub.x((ImageView) view2, mutate2, i11, null, mode);
                ((ImageView) view2).setImageDrawable(mutate2);
                ((TextView) qz1Var2.e).setText(ve6.M0(2131748503, null));
                qz1Var2.setOnClickListener(new vda(ceaVar, tL_authorization));
                qz1Var2.setOnLongClickListener(new wda(ceaVar, tL_authorization));
                int i12 = ctb.i6;
                rf0 f0 = ctb.f0(ctb.w0(null, i12, false), 2, -1);
                wtb M2 = aub.M(i12);
                qz1Var2.setBackground(f0);
                aub.j(qz1Var2, f0, null, M2, null);
                linearLayout2.addView(qz1Var2);
                qz1Var.b = true;
                qz1Var = qz1Var2;
            }
            if (tL_authorization.ip.length() != 0) {
                qz1 qz1Var3 = new qz1(parentActivity, false);
                ((TextView) qz1Var3.d).setText(tL_authorization.ip);
                Drawable mutate3 = parentActivity.getDrawable(R.drawable.msg_language).mutate();
                View view3 = qz1Var3.c;
                aub.x((ImageView) view3, mutate3, i11, null, mode);
                ((ImageView) view3).setImageDrawable(mutate3);
                ((TextView) qz1Var3.e).setText(ve6.M0(2131748848, null));
                qz1Var3.setOnClickListener(new xda(ceaVar, tL_authorization));
                qz1Var3.setOnLongClickListener(new yda(ceaVar, tL_authorization));
                int i13 = ctb.i6;
                rf0 f02 = ctb.f0(ctb.w0(null, i13, false), 2, -1);
                wtb M3 = aub.M(i13);
                qz1Var3.setBackground(f02);
                aub.j(qz1Var3, f02, null, M3, null);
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
                ((TextView) qz1Var4.d).setText(ve6.M0(2131754708, null));
                Drawable mutate4 = parentActivity.getDrawable(R.drawable.msg_secret).mutate();
                View view4 = qz1Var4.c;
                aub.x((ImageView) view4, mutate4, i11, null, mode);
                ((ImageView) view4).setImageDrawable(mutate4);
                ((Switch) qz1Var4.f).c(!tL_authorization.encrypted_requests_disabled, false);
                int i15 = ctb.i6;
                rf0 f03 = ctb.f0(ctb.w0(null, i15, false), 7, -1);
                wtb M4 = aub.M(i15);
                qz1Var4.setBackground(f03);
                aub.j(qz1Var4, f03, null, M4, null);
                qz1Var4.setOnClickListener(new zda(ceaVar, qz1Var4, tL_authorization));
                qz1Var.b = true;
                ((TextView) qz1Var4.e).setText(ve6.M0(2131754707, null));
                linearLayout2.addView(qz1Var4);
                qz1Var = qz1Var4;
            }
            if (tL_authorization.api_id != 22) {
                qz1 qz1Var5 = new qz1(parentActivity, true);
                ((TextView) qz1Var5.d).setText(ve6.M0(2131754710, null));
                Drawable mutate5 = parentActivity.getDrawable(R.drawable.msg_calls).mutate();
                View view5 = qz1Var5.c;
                aub.x((ImageView) view5, mutate5, i11, null, mode);
                ((ImageView) view5).setImageDrawable(mutate5);
                ((Switch) qz1Var5.f).c(!tL_authorization.call_requests_disabled, false);
                int i16 = ctb.i6;
                rf0 f04 = ctb.f0(ctb.w0(null, i16, false), 7, -1);
                wtb M5 = aub.M(i16);
                qz1Var5.setBackground(f04);
                aub.j(qz1Var5, f04, null, M5, null);
                qz1Var5.setOnClickListener(new aea(ceaVar, qz1Var5, tL_authorization));
                qz1Var.b = true;
                ((TextView) qz1Var5.e).setText(ve6.M0(2131754709, null));
                linearLayout2.addView(qz1Var5);
            }
            if (!z) {
                TextView textView5 = new TextView(parentActivity);
                textView5.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                textView5.setGravity(17);
                textView5.setTextSize(1, 14.0f);
                textView5.setTypeface(gl.o());
                textView5.setText(ve6.M0(2131743850, null));
                aub.X(textView5, ctb.Ji, null);
                int M6 = gl.M(24.0f);
                int i17 = ctb.ka;
                int w0 = ctb.w0(null, i17, false);
                int i18 = ctb.d6;
                int o = yn2.o(ctb.w0(null, i18, false), nr7.E1);
                rf0 i0 = ctb.i0(M6, M6, M6, M6, w0, o, o);
                wtb M7 = aub.M(i17);
                wtb g = aub.g(i18, nr7.E1);
                textView5.setBackground(i0);
                aub.j(textView5, i0, M7, g, null);
                linearLayout2.addView(textView5, uxe.d(-1, 48.0f, 0, 16.0f, 15.0f, 16.0f, 16.0f));
                textView5.setOnClickListener(new bea(ceaVar, rfaVar, tL_authorization, this));
            }
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.addView(linearLayout2);
            ceaVar.N = scrollView;
            ceaVar.show();
        }
    }

    public final /* synthetic */ void l0() {
        k41.a(this.currentAccount).b();
    }

    public final /* synthetic */ void m0(Boolean bool) {
        ArrayList arrayList;
        byte b = 1;
        if (bool != null && bool.booleanValue() && (arrayList = this.f) != null && !arrayList.isEmpty()) {
            TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
            updateconnectedbot.bot = fg7.s1(this.currentAccount).o1(((TL_account.TL_connectedBot) this.f.get(0)).bot_id);
            updateconnectedbot.deleted = true;
            updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateconnectedbot, new lfa(this, (byte) 0));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_resetAuthorizations(), new lfa(this, b));
    }

    public final /* synthetic */ void n0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        this.n = false;
        if (tL_error == null) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            TL_account.webAuthorizations webauthorizations = (TL_account.webAuthorizations) tLObject;
            fg7.s1(this.currentAccount).j4(webauthorizations.users, false);
            arrayList.addAll(webauthorizations.authorizations);
            q0();
        }
        ufa ufaVar = this.a;
        if (ufaVar != null) {
            ufaVar.f();
        }
        hs8 hs8Var = this.Y;
        if (hs8Var != null) {
            hs8Var.a();
        }
        int i = this.V;
        if (i > 0) {
            int i2 = i - 1;
            this.V = i2;
            if (i2 > 0) {
                gl.e3(new mfa(this, z, (byte) 0), 2500L);
            }
        }
    }

    public final void o0(final boolean z) {
        if (this.n) {
            return;
        }
        if (!z) {
            this.n = true;
        }
        if (this.w) {
            final byte b = 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getWebAuthorizations(), new RequestDelegate(this) { // from class: pfa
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
                            gl.d3(new Runnable() { // from class: kfa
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
                                                sessionsActivity2.q0();
                                                hs8 hs8Var = sessionsActivity2.Y;
                                                if (hs8Var != null) {
                                                    hs8Var.a();
                                                }
                                            }
                                            ufa ufaVar = sessionsActivity2.a;
                                            if (ufaVar != null) {
                                                ufaVar.f();
                                            }
                                            hs8 hs8Var2 = sessionsActivity2.Y;
                                            if (hs8Var2 != null) {
                                                hs8Var2.a();
                                            }
                                            int i2 = sessionsActivity2.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity2.V = i3;
                                                if (i3 > 0) {
                                                    gl.e3(new mfa(sessionsActivity2, z3, (byte) 1), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity2.n0(tLObject2, tL_error2, z3);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final byte b3 = 1;
                            final SessionsActivity sessionsActivity2 = this.b;
                            final boolean z3 = z;
                            gl.d3(new Runnable() { // from class: kfa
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
                                                sessionsActivity22.q0();
                                                hs8 hs8Var = sessionsActivity22.Y;
                                                if (hs8Var != null) {
                                                    hs8Var.a();
                                                }
                                            }
                                            ufa ufaVar = sessionsActivity22.a;
                                            if (ufaVar != null) {
                                                ufaVar.f();
                                            }
                                            hs8 hs8Var2 = sessionsActivity22.Y;
                                            if (hs8Var2 != null) {
                                                hs8Var2.a();
                                            }
                                            int i2 = sessionsActivity22.V;
                                            if (i2 > 0) {
                                                int i3 = i2 - 1;
                                                sessionsActivity22.V = i3;
                                                if (i3 > 0) {
                                                    gl.e3(new mfa(sessionsActivity22, z32, (byte) 1), 2500L);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            sessionsActivity22.n0(tLObject2, tL_error2, z32);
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
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getAuthorizations(), new RequestDelegate(this) { // from class: pfa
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
                        gl.d3(new Runnable() { // from class: kfa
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
                                            sessionsActivity22.q0();
                                            hs8 hs8Var = sessionsActivity22.Y;
                                            if (hs8Var != null) {
                                                hs8Var.a();
                                            }
                                        }
                                        ufa ufaVar = sessionsActivity22.a;
                                        if (ufaVar != null) {
                                            ufaVar.f();
                                        }
                                        hs8 hs8Var2 = sessionsActivity22.Y;
                                        if (hs8Var2 != null) {
                                            hs8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                gl.e3(new mfa(sessionsActivity22, z32, (byte) 1), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.n0(tLObject2, tL_error2, z32);
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b3 = 1;
                        final SessionsActivity sessionsActivity2 = this.b;
                        final boolean z3 = z;
                        gl.d3(new Runnable() { // from class: kfa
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
                                            sessionsActivity22.q0();
                                            hs8 hs8Var = sessionsActivity22.Y;
                                            if (hs8Var != null) {
                                                hs8Var.a();
                                            }
                                        }
                                        ufa ufaVar = sessionsActivity22.a;
                                        if (ufaVar != null) {
                                            ufaVar.f();
                                        }
                                        hs8 hs8Var2 = sessionsActivity22.Y;
                                        if (hs8Var2 != null) {
                                            hs8Var2.a();
                                        }
                                        int i2 = sessionsActivity22.V;
                                        if (i2 > 0) {
                                            int i3 = i2 - 1;
                                            sessionsActivity22.V = i3;
                                            if (i3 > 0) {
                                                gl.e3(new mfa(sessionsActivity22, z32, (byte) 1), 2500L);
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        sessionsActivity22.n0(tLObject2, tL_error2, z32);
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        }), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        qfa qfaVar = this.r;
        if (qfaVar != null) {
            qfaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        q0();
        byte b = 0;
        o0(false);
        if (!this.w) {
            k41.a(this.currentAccount).c(new jfa(this, b));
        }
        nr7.f(this.currentAccount).b(this, nr7.u0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.f(this.currentAccount).n(this, nr7.u0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        qfa qfaVar = this.r;
        if (qfaVar != null) {
            qfaVar.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        qfa qfaVar = this.r;
        if (qfaVar != null) {
            qfaVar.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            za1.i0(getParentActivity(), 2, new tfa(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = gl.T2(ve6.M0(2131746222, null));
        alertDialog$Builder.j(ve6.M0(2131747019, null), new ofa(this, b));
        alertDialog$Builder.g(ve6.M0(2131751729, null), null);
        int i2 = ctb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ctb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ufa ufaVar = this.a;
        if (ufaVar != null) {
            ufaVar.f();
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
            if (childAt instanceof vfa) {
                ((vfa) childAt).b.invalidate();
            }
        }
    }

    public final void p0() {
        this.W = true;
    }

    public final void q0() {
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
