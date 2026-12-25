// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.LongSparseArray;
import android.util.Property;
import android.util.SparseArray;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getContactSignUpNotification;
import org.telegram.tlgen.TLMethod_account_getNotifySettings;
import org.telegram.tlgen.TLMethod_account_getReactionsNotifySettings;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.tlgen.TLMethod_contacts_getBirthdays;
import org.telegram.tlgen.TLMethod_help_getRecentMeUrls;
import org.telegram.tlgen.TLMethod_messages_checkHistoryImportPeer;
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.tlgen.TLMethod_payments_getStarGiftActiveAuctions;
import org.telegram.tlgen.TLMethod_payments_getStarsSubscriptions;
import org.telegram.tlgen.TLMethod_stories_getAllReadPeerStories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class eq3 extends e implements r28, yt4, fg4, ow6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final km3 K4 = new km3((byte) 1);
    public static float L4;
    public n22 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final jo0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final jo0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public wn3 C4;
    public sp3 D0;
    public de2 D1;
    public boolean D2;
    public float D3;
    public final ArrayList D4;
    public boolean E0;
    public FrameLayout E1;
    public boolean E2;
    public boolean E3;
    public final RectF E4;
    public int F0;
    public FrameLayout F1;
    public boolean F2;
    public boolean F3;
    public final RectF F4;
    public lp3 G0;
    public mo3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public s0b H0;
    public oo3 H1;
    public yp3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public to3 I0;
    public t7 I1;
    public ArrayList I2;
    public pn I3;
    public boolean J;
    public fq3 J0;
    public final TextPaint J1;
    public String J2;
    public ap J3;
    public TLRPC.RequestPeerType K;
    public boolean K0;
    public ko3 K1;
    public CharSequence K2;
    public wo3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public swa L2;
    public final lo3 L3;
    public ValueAnimator M;
    public float M0;
    public ko3 M1;
    public bk3 M2;
    public final lo3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public mo4 N3;
    public boolean O;
    public wb O0;
    public hq3 O1;
    public boolean O2;
    public qqa O3;
    public boolean P;
    public d76 P0;
    public gq3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public yo3 Q0;
    public o9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public dr3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public usc S1;
    public int S2;
    public final qqa S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final pn3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public ct2 V1;
    public int V2;
    public boolean V3;
    public u51 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final pn3 W3;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean Y;
    public int Y0;
    public ef Y1;
    public int Y2;
    public AnimatorSet Y3;
    public boolean Z;
    public boolean Z0;
    public boolean Z1;
    public int Z2;
    public boolean Z3;
    public final byte a;
    public boolean a0;
    public la8 a1;
    public boolean a2;
    public boolean a3;
    public ge3 a4;
    public final ep0 b;
    public rp3 b0;
    public am3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final ep0 c;
    public xda c0;
    public am3 c1;
    public TLObject c2;
    public eq3 c3;
    public ArrayList c4;
    public final ep0 d;
    public kda d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final ep0 e;
    public n4d e0;
    public boolean e1;
    public int e2;
    public TLRPC.Chat e3;
    public CharSequence e4;
    public final ep0 f;
    public nq4 f0;
    public final ArrayList f1;
    public boolean f2;
    public TLRPC.ChatFull f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public yg0 g3;
    public float g4;
    public final ep0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public le0 h3;
    public boolean h4;
    public dq3[] i0;
    public boolean i1;
    public int i2;
    public long i3;
    public boolean i4;
    public t7 j0;
    public ag0 j1;
    public boolean j2;
    public boolean j3;
    public ValueAnimator j4;
    public t7 k0;
    public final Paint k1;
    public String k2;
    public boolean k3;
    public i06 k4;
    public jx3 l0;
    public ImageView l1;
    public String l2;
    public AnimatorSet l3;
    public TLRPC.FileLocation l4;
    public boolean m0;
    public NumberTextView m1;
    public String m2;
    public boolean m3;
    public TLRPC.FileLocation m4;
    public final ep0 n;
    public t7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public u51 n4;
    public t7 o0;
    public t7 o1;
    public boolean o2;
    public float o3;
    public int o4;
    public t7 p0;
    public t7 p1;
    public boolean p2;
    public boolean p3;
    public int p4;
    public t7 q0;
    public t7 q1;
    public boolean q2;
    public int q3;
    public int q4;
    public final ep0 r;
    public vd9 r0;
    public t7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final ep0 s;
    public c8 s0;
    public c8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public ss5 t0;
    public c8 t1;
    public String t2;
    public u51 t3;
    public int t4;
    public ss5 u0;
    public c8 u1;
    public final ps7 u2;
    public final rp u3;
    public final ox3 u4;
    public boolean v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final jb5 v4;
    public final qpd w;
    public boolean w0;
    public c8 w1;
    public boolean w2;
    public boolean w3;
    public final jb5 w4;
    public boolean x;
    public uy4 x0;
    public c8 x1;
    public boolean x2;
    public boolean x3;
    public final fb5 x4;
    public int y;
    public uy4 y0;
    public c8 y1;
    public boolean y2;
    public boolean y3;
    public final jo0 y4;
    public d81 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final jo0 z4;

    public eq3(Bundle bundle) {
        super(bundle);
        jo0 jo0Var;
        jo0 jo0Var2;
        jo0 jo0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        k93 k93Var = k93.h;
        this.b = new ep0(1, this, k93Var, 350L, false);
        this.c = new ep0(2, this, k93Var, 350L, false);
        this.d = new ep0(3, this, k93Var, 350L, false);
        this.e = new ep0(4, this, k93Var, 350L, false);
        this.f = new ep0(5, this, k93Var, 350L, false);
        this.h = new ep0(6, this, k93Var, 350L, false);
        this.n = new ep0(7, this, k93Var, 350L, false);
        this.r = new ep0(8, this, k93Var, 350L, false);
        this.s = new ep0(9, this, k93Var, 350L, false);
        this.w = new qpd(new pn3(this, (byte) 7));
        this.y = -1;
        this.J = true;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.U = true;
        this.g0 = 1.0f;
        this.C0 = new UndoView[2];
        this.f1 = new ArrayList();
        this.k1 = new Paint();
        this.n1 = new ArrayList();
        new Paint(1);
        this.J1 = new TextPaint(1);
        this.Z1 = true;
        this.h2 = true;
        this.n2 = true;
        this.u2 = new ps7();
        this.N2 = new ArrayList();
        this.O2 = true;
        this.u3 = new rp((int[]) null);
        this.L3 = new lo3(this, (byte) 0);
        this.M3 = new lo3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = si4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.S3 = new qqa(new fv3((byte) 28), (HashSet) hashMap.get(Integer.valueOf(i2)), new vf(i2, (byte) 6));
        this.T3 = new pn3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new pn3(this, (byte) 9);
        this.X3 = -1;
        this.g4 = 1.0f;
        this.t4 = -1;
        ArrayList arrayList = new ArrayList();
        this.D4 = arrayList;
        RectF rectF = new RectF();
        this.E4 = rectF;
        RectF rectF2 = new RectF();
        this.F4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        fb5 d = this.glassEngine.d(new kn3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            ox3 ox3Var = new ox3(false);
            this.u4 = ox3Var;
            jb5 jb5Var = new jb5(d);
            this.w4 = jb5Var;
            jb5Var.f = d;
            jb5Var.d = ox3Var;
            jb5Var.e = -2;
            jb5 jb5Var2 = new jb5(null);
            this.v4 = jb5Var2;
            jb5Var2.f = d;
            jb5Var2.d = ox3Var;
            jb5Var2.e = -3;
            jo0Var2 = new jo0(jb5Var, jb5Var, jb5Var);
            this.A4 = jo0Var2;
            jo0Var2.k = true;
            int M = ml6.e(262144) ? cn.M(8.0f) : cn.M(48.0f);
            jo0Var2.d = M;
            jo0Var2.e = M;
            jo0Var = new jo0(jb5Var2, jb5Var2, jb5Var2);
            this.y4 = jo0Var;
            jo0Var.k = true;
            int M2 = cn.M(48.0f);
            jo0Var.d = M2;
            jo0Var.e = M2;
            jo0Var3 = new jo0(jb5Var2, jb5Var2, jb5Var2);
            this.z4 = jo0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            jo0Var = new jo0(d, d, d);
            this.y4 = jo0Var;
            jo0Var2 = new jo0(d, d, d);
            this.A4 = jo0Var2;
            jo0Var3 = new jo0(d, d, d);
            this.z4 = jo0Var3;
        }
        jo0 jo0Var4 = new jo0(d, d, d);
        this.B4 = jo0Var4;
        ia5 ia5Var = this.glassEngine;
        jo0Var2.j = ia5Var;
        jo0Var.j = ia5Var;
        jo0Var3.j = ia5Var;
        jo0Var4.j = ia5Var;
    }

    public static void F4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = J4;
        if (zArr[i]) {
            return;
        }
        cq7 w1 = cq7.w1(i);
        byte b = 1;
        if (w1.p2 == 0 && !w1.getUserConfig().W) {
            SharedPreferences sharedPreferences = cq7.w1(w1.currentAccount).c4;
            if (sharedPreferences.contains("EnableGroup")) {
                boolean z = sharedPreferences.getBoolean("EnableGroup", true);
                editor = sharedPreferences.edit();
                if (!z) {
                    editor.putInt("EnableGroup2", ConnectionsManager.DEFAULT_DATACENTER_ID);
                    editor.putInt("EnableChannel2", ConnectionsManager.DEFAULT_DATACENTER_ID);
                }
                editor.remove("EnableGroup").commit();
            } else {
                editor = null;
            }
            if (sharedPreferences.contains("EnableAll")) {
                boolean z2 = sharedPreferences.getBoolean("EnableAll", true);
                if (editor == null) {
                    editor = sharedPreferences.edit();
                }
                if (!z2) {
                    editor.putInt("EnableAll2", ConnectionsManager.DEFAULT_DATACENTER_ID);
                }
                editor.remove("EnableAll").commit();
            }
            if (editor != null) {
                editor.commit();
            }
            w1.p2 = 4;
            for (int i2 = 0; i2 < 3; i2++) {
                TLMethod_account_getNotifySettings tLMethod_account_getNotifySettings = new TLMethod_account_getNotifySettings();
                if (i2 == 0) {
                    tLMethod_account_getNotifySettings.peer = new TLRPC.TL_inputNotifyChats();
                } else if (i2 == 1) {
                    tLMethod_account_getNotifySettings.peer = new TLRPC.TL_inputNotifyUsers();
                } else {
                    tLMethod_account_getNotifySettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                }
                w1.getConnectionsManager().sendRequest(tLMethod_account_getNotifySettings, new fl7(w1, i2, b));
            }
            w1.getConnectionsManager().sendRequest(new TLMethod_account_getReactionsNotifySettings(), new kk7(w1, (byte) 6));
        }
        if (!w1.getUserConfig().X && !w1.q2) {
            w1.q2 = true;
            w1.getConnectionsManager().sendRequest(new TLMethod_account_getContactSignUpNotification(), new kk7(w1, (byte) 12));
        }
        w1.i3(0, 0, 100, true, null);
        if (w1.s.isEmpty() && !TextUtils.isEmpty(w1.z3)) {
            TLMethod_help_getRecentMeUrls tLMethod_help_getRecentMeUrls = new TLMethod_help_getRecentMeUrls();
            tLMethod_help_getRecentMeUrls.referer = w1.z3;
            w1.getConnectionsManager().sendRequest(tLMethod_help_getRecentMeUrls, new kk7(w1, (byte) 5));
        }
        w1.t3(0, yuc.h(i).f(), false);
        h03.r(i).f();
        i57.e0(i).x(false);
        cn.h3(new hg3((Object) k5Var, (byte) 7), 200L);
        Iterator it = w1.E3.iterator();
        while (it.hasNext()) {
            i57.e0(i).f1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    public static void J3(wx1 wx1Var, qh7 qh7Var) {
        if (qh7Var == null || !qh7Var.A2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(qh7Var.z) ? qh7Var.z : qh7Var.v;
            CharSequence z1 = cn.z1(charSequence, qh7Var.b2, null);
            if (z1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) z1;
                dx4[] dx4VarArr = (dx4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), dx4.class);
                if (dx4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(dx4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(dx4VarArr[0]);
                    for (int i = 1; i < dx4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(dx4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(dx4VarArr[i]);
                        if (spanStart2 != spanEnd) {
                            if (spanStart2 > spanEnd) {
                                for (int i2 = spanEnd; i2 <= spanStart2; i2++) {
                                    if (Character.isWhitespace(spannableStringBuilder.charAt(i2))) {
                                    }
                                }
                            }
                        }
                        spanEnd = spanStart3;
                    }
                    wx1Var.Vb(qh7Var.P1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public static am3 u3(dq3 dq3Var) {
        aq3 aq3Var = dq3Var.a;
        for (int i = 0; i < aq3Var.getChildCount(); i++) {
            View childAt = aq3Var.getChildAt(i);
            if (childAt instanceof am3) {
                am3 am3Var = (am3) childAt;
                if (am3Var.T()) {
                    return am3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        wo3 wo3Var = this.K3;
        if (wo3Var == null || !wo3Var.c()) {
            return 0.0f;
        }
        return this.K3.e;
    }

    public final void A4() {
        cq7.w1(this.currentAccount).B4(0L, "PREMIUM_CHRISTMAS");
        y5();
        u51 G = b61.b0(this).G(R.raw.gift, 4, uo6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0308  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A5(boolean z, boolean z2) {
        ?? r5;
        int K0;
        ip7 ip7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.D0 == null || this.inPreviewMode || this.v3) {
            return;
        }
        wo3 wo3Var = this.K3;
        if (wo3Var == null || !wo3Var.c()) {
            d76 d76Var = this.P0;
            String str = null;
            if (d76Var != null) {
                d76Var.v();
                this.P0 = null;
            }
            ArrayList V0 = getMessagesController().V0();
            int size = V0.size();
            ep0 ep0Var = this.r;
            boolean z6 = false;
            if (size <= 1) {
                r5 = 0;
                if (this.D0.getVisibility() != 8) {
                    this.D0.setIsEditing(false);
                    l5(false);
                    this.s3 = false;
                    if (this.r3) {
                        this.r3 = false;
                        this.i0[0].setTranslationX(0.0f);
                        this.i0[1].setTranslationX(r2[0].getMeasuredWidth());
                    }
                    if (this.i0[0].h != this.D0.getDefaultTabId()) {
                        this.i0[0].h = this.D0.getDefaultTabId();
                        jo3 jo3Var = this.i0[0].d;
                        jo3Var.h = 0;
                        jo3Var.f();
                        dq3 dq3Var = this.i0[0];
                        dq3Var.s = this.W0;
                        dq3Var.d.f();
                    }
                    this.i0[1].setVisibility(8);
                    dq3 dq3Var2 = this.i0[1];
                    dq3Var2.h = 0;
                    jo3 jo3Var2 = dq3Var2.d;
                    jo3Var2.h = 0;
                    jo3Var2.f();
                    dq3 dq3Var3 = this.i0[1];
                    dq3Var3.s = this.W0;
                    dq3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.a4 != null) ? false : z2;
                        if (!this.v3) {
                            ep0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        dq3[] dq3VarArr = this.i0;
                        if (i >= dq3VarArr.length) {
                            break;
                        }
                        dq3 dq3Var4 = dq3VarArr[i];
                        if (dq3Var4.s == 0 && dq3Var4.w == 2 && F3() && ((K0 = this.i0[i].c.K0()) == 0 || K0 == 1)) {
                            this.i0[i].c.g1(1, (int) this.R);
                        }
                        this.i0[i].a.setScrollingTouchSlop(0);
                        this.i0[i].a.requestLayout();
                        this.i0[i].requestLayout();
                        i++;
                    }
                    this.D0.P = -1;
                    r5 = 0;
                }
            } else if (z || this.D0.getVisibility() != 0) {
                boolean z8 = this.D0.getVisibility() != 0 ? false : z2;
                this.x = true;
                boolean isEmpty = this.D0.h.isEmpty();
                if (this.fragmentView != null) {
                    boolean z9 = (this.isPaused || this.a4 != null) ? false : z2;
                    if (!this.v3) {
                        ep0Var.a(this.x, z9);
                    }
                }
                int currentTabId = this.D0.getCurrentTabId();
                int currentTabStableId = this.D0.getCurrentTabStableId();
                if (currentTabId == this.D0.getDefaultTabId() || currentTabId < V0.size()) {
                    objArr = false;
                } else {
                    this.D0.P = -1;
                    objArr = true;
                }
                sp3 sp3Var = this.D0;
                sp3Var.h.clear();
                sp3Var.o0.clear();
                sp3Var.q0.clear();
                sp3Var.r0.clear();
                sp3Var.s0.clear();
                sp3Var.t0.clear();
                sp3Var.Q = 0;
                int size2 = V0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((ip7) V0.get(i2)).d()) {
                        this.D0.b(i2, 0, uo6.M0(2131750730, str), null, false, true, ((ip7) V0.get(i2)).p);
                        z5 = z6;
                    } else {
                        ip7 ip7Var2 = (ip7) V0.get(i2);
                        z5 = z6;
                        this.D0.b(i2, ip7Var2.o, ip7Var2.b, ip7Var2.c, ip7Var2.n, false, ((ip7) V0.get(i2)).p);
                    }
                    i2++;
                    z6 = z5;
                    str = null;
                }
                boolean z10 = z6;
                if (currentTabStableId >= 0) {
                    if (objArr != false && !this.D0.k(currentTabStableId)) {
                        while (true) {
                            if (currentTabId < 0) {
                                currentTabId = z10 ? 1 : 0;
                                break;
                            }
                            sp3 sp3Var2 = this.D0;
                            if (sp3Var2.k(sp3Var2.p0.get(currentTabId, -1))) {
                                break;
                            } else {
                                currentTabId--;
                            }
                        }
                    }
                    if (this.D0.p0.get(this.i0[z10 ? 1 : 0].h, -1) != currentTabStableId) {
                        this.i0[z10 ? 1 : 0].h = currentTabId;
                        isEmpty = true;
                    }
                }
                int i3 = z10 ? 1 : 0;
                while (true) {
                    dq3[] dq3VarArr2 = this.i0;
                    if (i3 >= dq3VarArr2.length) {
                        break;
                    }
                    if (dq3VarArr2[i3].h >= V0.size()) {
                        this.i0[i3].h = V0.size() - 1;
                    }
                    this.i0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                sp3 sp3Var3 = this.D0;
                sp3Var3.J.setItemAnimator(z8 ? sp3Var3.x0 : null);
                sp3Var3.M.f();
                if (isEmpty) {
                    v5(z10);
                }
                sp3 sp3Var4 = this.D0;
                int currentTabId2 = sp3Var4.getCurrentTabId();
                ArrayList arrayList = sp3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((vo4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((vo4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    sp3 sp3Var5 = this.D0;
                    ArrayList arrayList2 = sp3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        sp3Var5.i((vo4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            x5(r5);
            int i5 = this.i0[r5].s;
            if ((i5 == 7 || i5 == 8) && (ip7Var = getMessagesController().Q[i5 - 7]) != null) {
                for (int i6 = 0; i6 < V0.size(); i6++) {
                    ip7 ip7Var3 = (ip7) V0.get(i6);
                    if (ip7Var3 == null || ip7Var3.a != ip7Var.a) {
                    }
                }
                z3 = false;
                v5(false);
                N5(-1, this.D0.getVisibility() != 0 ? z3 : true);
            }
            z3 = false;
            N5(-1, this.D0.getVisibility() != 0 ? z3 : true);
        }
    }

    public final float B3() {
        return -cn.Y1(this.b.e, cn.M(4.0f), cn.M(48.0f));
    }

    public final /* synthetic */ void B4() {
        cq7.w1(this.currentAccount).B4(0L, "PREMIUM_RESTORE");
        y5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        lp3 lp3Var;
        boolean z4;
        n4d n4dVar;
        if (!this.v3 || this.q2 || (lp3Var = this.G0) == null) {
            return;
        }
        ArrayList<lq4> currentSearchFilters = lp3Var.getCurrentSearchFilters();
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        for (int i = 0; i < currentSearchFilters.size(); i++) {
            if (currentSearchFilters.get(i).a()) {
                z6 = true;
            } else if (currentSearchFilters.get(i).d == 4) {
                z7 = true;
            } else if (currentSearchFilters.get(i).d == 6) {
                z8 = true;
            } else if (currentSearchFilters.get(i).d == 7) {
                z5 = true;
            }
        }
        if (z5) {
            z2 = false;
        }
        boolean z9 = !(arrayList == null || arrayList.isEmpty()) || !(arrayList2 == null || arrayList2.isEmpty()) || z2;
        if ((z6 || z9 || !z) && z9) {
            if (arrayList == null || arrayList.isEmpty() || z7) {
                arrayList = null;
            }
            if (arrayList2 == null || arrayList2.isEmpty() || z8) {
                arrayList2 = null;
            }
            if (arrayList != null || arrayList2 != null || z2) {
                this.f0.M1(arrayList, arrayList2, z2);
                z4 = true;
                if (!z4) {
                    this.f0.M1(null, null, false);
                }
                if (!z3) {
                    this.f0.getAdapter().f();
                }
                n4dVar = this.e0;
                if (n4dVar != null) {
                    n4dVar.c(z4, true);
                }
                this.f0.setEnabled(z4);
                this.s.a(z4, true);
            }
        }
        z4 = false;
        if (!z4) {
        }
        if (!z3) {
        }
        n4dVar = this.e0;
        if (n4dVar != null) {
        }
        this.f0.setEnabled(z4);
        this.s.a(z4, true);
    }

    public final uob C3() {
        return getMessagesController().S1();
    }

    public final /* synthetic */ void C4() {
        cq7.w1(this.currentAccount).B4(0L, this.F3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        y5();
    }

    public final void C5() {
        float f = (((-this.p4) - this.s4) - this.z1) - this.A1;
        uy4 uy4Var = this.x0;
        if (uy4Var != null) {
            uy4Var.setTranslationY(f);
        }
        uy4 uy4Var2 = this.y0;
        if (uy4Var2 != null) {
            uy4Var2.setTranslationY(f - cn.M(52.0f));
            ss5 ss5Var = this.t0;
            if (ss5Var != null) {
                ss5Var.setTranslationY(f - cn.M(52.0f));
            }
        }
    }

    public final UndoView D3() {
        q3();
        UndoView[] undoViewArr = this.C0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            xp3 xp3Var = (xp3) this.fragmentView;
            xp3Var.removeView(undoViewArr[0]);
            xp3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final /* synthetic */ void D4() {
        cq7.w1(this.currentAccount).B4(0L, "USERPIC_SETUP");
        y5();
    }

    public final void D5(boolean z) {
        boolean z2 = this.q2;
        boolean z3 = (!z2 || this.W0 == 10) && this.b3 == 0 && this.d3 == 0 && !this.inPreviewMode && (!this.o2 || z2) && !this.d4;
        uy4 uy4Var = this.x0;
        if (uy4Var != null) {
            uy4Var.e(z3, z);
        }
        uy4 uy4Var2 = this.y0;
        if (uy4Var2 != null) {
            uy4Var2.e(z3, z);
        }
    }

    public final ip7 E3() {
        dq3[] dq3VarArr = this.i0;
        if (dq3VarArr != null && dq3VarArr[0] != null) {
            ArrayList V0 = getMessagesController().V0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < V0.size()) {
                return (ip7) V0.get(i);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E4() {
        boolean e;
        int i;
        int size;
        int i2;
        int i3;
        float f;
        int i4;
        dq3 dq3Var;
        if (this.W0 != 0) {
            return;
        }
        pn3 pn3Var = this.T3;
        cn.r(pn3Var);
        cn.h3(pn3Var, 500L);
        dq3[] dq3VarArr = this.i0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        aq3 aq3Var = (dq3VarArr == null || (dq3Var = dq3VarArr[0]) == null) ? null : dq3Var.a;
        if (cn.S1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).u0;
        }
        qqa qqaVar = this.S3;
        if (aq3Var != null && !this.v3 && aq3Var.getScrollState() == 0) {
            ob5 ob5Var = si4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof pw6) && ((pw6) eVar).j0() == this) {
                        e = si4.e(eVar) && !si4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = aq3Var.getPaddingTop() + this.R;
                            float height = aq3Var.getHeight() - aq3Var.getPaddingBottom();
                            i = 0;
                            while (i < aq3Var.getChildCount()) {
                                View childAt = aq3Var.getChildAt(i);
                                if ((childAt instanceof am3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((am3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (fh2.V(getMessagesController().O0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().X.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    qh7 qh7Var = (qh7) obj;
                                                    if (qh7Var.i1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, qh7Var.i1());
                                                    } else {
                                                        i4 = i5;
                                                    }
                                                    i5 = i4;
                                                }
                                            }
                                            i3 = i5;
                                            long y = (long) childAt.getY();
                                            long[] jArr = new long[3];
                                            jArr[i3] = dialogId;
                                            jArr[1] = i6;
                                            jArr[2] = y;
                                            arrayList.add(jArr);
                                        } else {
                                            i3 = i5;
                                        }
                                        i++;
                                        height = f;
                                        i5 = i3;
                                    }
                                }
                                i3 = i5;
                                f = height;
                                i++;
                                height = f;
                                i5 = i3;
                            }
                            int i8 = i5;
                            Object obj2 = qqaVar.b;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) qqaVar.e).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    qqaVar.p(uptimeMillis, jArr3);
                                }
                                String str = jArr2[i8] + ":" + jArr2[1];
                                if (jArr3 == null || jArr3[2] != jArr2[2]) {
                                    jArr3 = new long[4];
                                    jArr3[i8] = jArr2[i8];
                                    jArr3[1] = jArr2[1];
                                    jArr3[2] = jArr2[2];
                                    jArr3[3] = uptimeMillis;
                                }
                                linkedHashMap.put(str, jArr3);
                            }
                            qqaVar.P();
                            qqaVar.e = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = si4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = aq3Var.getPaddingTop() + this.R;
                float height2 = aq3Var.getHeight() - aq3Var.getPaddingBottom();
                i = 0;
                while (i < aq3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = qqaVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                qqaVar.P();
                qqaVar.e = linkedHashMap2;
                return;
            }
        }
        qqaVar.P();
    }

    public final void E5(boolean z, boolean z2) {
        boolean z3;
        if (this.r0 != null) {
            t7 t7Var = this.q0;
            if (t7Var == null || t7Var.getVisibility() != 0) {
                int i = 0;
                while (true) {
                    if (i >= getDownloadController().K.size()) {
                        z3 = false;
                        break;
                    } else {
                        if (getFileLoader().V(((qh7) getDownloadController().K.get(i)).W0())) {
                            z3 = true;
                            break;
                        }
                        i++;
                    }
                }
                if (getDownloadController().M.size() > 0 || z3 || (this.k0.getVisibility() == 0 && this.k0.getAlpha() == 1.0f && !z2)) {
                    this.m0 = true;
                } else {
                    this.m0 = false;
                }
                a3();
                boolean z4 = a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i2 = this.i2;
                boolean z5 = i2 == 3 || i2 == 5;
                this.s0.setSubtext(uo6.M0(z4 ? z5 ? 2131748247 : 2131748246 : 2131748245, null));
                this.r0.b(z4, z5, z);
            }
        }
    }

    @Override // ow6
    public final jb5 F() {
        return this.w4;
    }

    public final boolean F3() {
        if (this.q2 || this.W0 != 0 || this.d3 != 0 || this.b3 != 0) {
            return false;
        }
        cq7 messagesController = getMessagesController();
        messagesController.getClass();
        return xwa.m1 && messagesController.W.f(2305843009213693953L) != null;
    }

    public final void F5() {
        if (!this.x3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.b3 == 0 && this.d3 == 0) ? d7c.p8 : d7c.I8);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = d7c.s8;
        aVar.M(mr2.f(this.C1, themedColor, getThemedColor(i)), false);
        this.actionBar.M(mr2.f(this.C1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.L(mr2.f(this.C1, getThemedColor((this.b3 == 0 && this.d3 == 0) ? d7c.n8 : d7c.H8), getThemedColor(d7c.t8)), false);
    }

    public final boolean G3() {
        ArrayList arrayList = this.I2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final void G4(long j) {
        long j2 = j;
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(j2);
        int i = 0;
        if (dialog instanceof TLRPC.TL_dialogCommunity) {
            ArrayList arrayList = (ArrayList) getMessagesController().x.f(dialog.community_id);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                G4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        int i2 = -1;
        if ((!this.actionBar.E() || this.actionBar.F(null)) && P4(this.i0[0], dialog)) {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.W1.size()) {
                        break;
                    }
                    if (((TLRPC.Dialog) this.W1.get(i3)).id == j2) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
                if (i2 < 0) {
                    c5(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().z2(j2) || getMessagesController().G2(j2)) {
            cq7 messagesController = getMessagesController();
            qs7 messagesStorage = messagesController.getMessagesStorage();
            en7 en7Var = new en7(messagesController, j2);
            nv3 nv3Var = messagesStorage.a;
            gj2 gj2Var = new gj2((Object) messagesStorage, j2, (Object) en7Var, (byte) 5);
            j2 = j2;
            nv3Var.b(gj2Var);
        }
        getMessagesController().B3(j2, 0L);
        cq7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.w3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.W1.remove(i4);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void G5() {
        swa swaVar;
        mo3 mo3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (mo3Var == null) {
            if (this.W0 == 10) {
                I3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        H5();
        if (arrayList.isEmpty()) {
            String M0 = uo6.M0((this.W0 == 3 && this.k2 == null) ? 2131750493 : 2131745225, null);
            boolean z = this.Z3;
            boolean isEmpty = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.S(M0, true, 350L, k93.h);
            }
            if (this.G1.getTag() != null) {
                this.G1.R0(false, false, false);
                this.G1.W();
                this.G1.setTag(null);
                this.fragmentView.requestLayout();
            }
        } else {
            if (this.G1.getTag() == null) {
                if (!G3() && this.J2 == null) {
                    this.G1.setFieldText("");
                }
                this.G1.setTag(1);
                if (!this.f4 && (swaVar = this.L2) != null) {
                    this.f4 = true;
                    String M02 = uo6.M0(2131744985, null);
                    swaVar.j();
                    swaVar.J = M02;
                    ((q4b) swaVar.a[0].f).l(M02, false);
                    kia kiaVar = new kia(swaVar, (byte) 17);
                    swaVar.K = kiaVar;
                    cn.h3(kiaVar, 1000L);
                }
            }
            this.H1.g(Math.max(1, arrayList.size()), true);
            int i = this.X0 + (!TextUtils.isEmpty(this.G1.getFieldText()) ? 1 : 0);
            int size = arrayList.size();
            int i2 = 0;
            long j = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long longValue = ((Long) obj).longValue();
                long Q1 = getMessagesController().Q1(longValue);
                if (Q1 <= 0 && longValue > 0) {
                    Q1 = im3.j(getMessagesController().T2(longValue));
                }
                j += Q1;
            }
            this.H1.i(i, j, true);
            this.G1.R2();
            boolean z2 = this.Z3;
            boolean isEmpty2 = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(uo6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.S(uo6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, k93.h);
            }
        }
        this.Z3 = arrayList.isEmpty();
    }

    public final boolean H2(long j, View view) {
        if (this.q2 && getMessagesController().z2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.N2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof am3) {
                ((am3) view).a0(false, true);
            } else if (view instanceof ub9) {
                ((ub9) view).u(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof am3) {
            ((am3) view).a0(true, true);
        } else if (view instanceof ub9) {
            ((ub9) view).u(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H3(boolean z) {
        boolean z2;
        this.actionBar.D();
        this.N2.clear();
        ag0 ag0Var = this.j1;
        if (ag0Var != null) {
            ag0Var.c(true, 0.0f);
        }
        sp3 sp3Var = this.D0;
        if (sp3Var != null) {
            sp3Var.c(d7c.E8, d7c.C8, d7c.D8, d7c.F8, d7c.X5);
        }
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.A3 = null;
        }
        if (this.z3 == 0.0f) {
            return;
        }
        e5(-x3());
        byte b = 0;
        int i = 0;
        while (true) {
            dq3[] dq3VarArr = this.i0;
            if (i >= dq3VarArr.length) {
                break;
            }
            dq3 dq3Var = dq3VarArr[i];
            if (dq3Var != null) {
                dq3Var.a.P0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, cn.M((this.O ? 81 : 0) + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new sn3(this, max, (byte) 1));
        this.A3.addListener(new fp3(this, max, b));
        this.A3.setInterpolator(k93.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                ip7 ip7Var = (ip7) arrayList.get(i2);
                eo4.H0(ip7Var, ip7Var.g, ip7Var.b, ip7Var.c, ip7Var.n, ip7Var.m, ip7Var.h, ip7Var.i, ip7Var.j, false, false, true, true, false, this, null);
                i2++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.e1) {
            getMessagesController().D4(this.b3, 0L, null);
            z2 = 0;
            this.e1 = false;
        } else {
            z2 = 0;
        }
        x5(true);
        if (this.i0 != null) {
            int i3 = z2;
            while (true) {
                dq3[] dq3VarArr2 = this.i0;
                if (i3 >= dq3VarArr2.length) {
                    break;
                }
                dq3VarArr2[i3].d.L = z2;
                i3++;
            }
        }
        int i4 = cq7.A5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        O5(196608 | i5, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (fh2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = fh2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.K.bot_participant) == null || !bool2.booleanValue() || getMessagesController().D2(chat, user) || fh2.b(chat)))) {
                Boolean bool3 = this.K.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.K.forum;
                if ((bool4 == null || bool4.booleanValue() == fh2.c0(chat)) && ((this.K.user_admin_rights == null || getMessagesController().H3(chat, getUserConfig().f(), this.K.user_admin_rights)) && (this.K.bot_admin_rights == null || getMessagesController().H3(chat, user, this.K.bot_admin_rights) || fh2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void H5() {
        swa swaVar = this.L2;
        if (swaVar != null) {
            int i = this.currentAccount;
            swaVar.h(i);
            swaVar.d = yuc.h(k5.a(i).a).e();
            ArrayList arrayList = swaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            b34 b34Var = swaVar.a[0];
            if (swaVar.b == 1) {
                ((q4b) b34Var.e).l(swaVar.c(b34Var), false);
            }
        }
    }

    @Override // yt4
    public final List I() {
        return Arrays.asList(new xt4(uo6.M0(2131751571, null)), new xt4(uo6.M0(2131751999, null), new en3(this, (byte) 28)), new xt4(uo6.M0(2131751572, null), new en3(this, (byte) 29)));
    }

    public final void I2(lq4 lq4Var) {
        lp3 lp3Var;
        if (!this.v3 || (lp3Var = this.G0) == null) {
            return;
        }
        ArrayList arrayList = lp3Var.G0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (lq4Var.b((lq4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(lq4Var);
        rp3 rp3Var = this.b0;
        rp3Var.K.add(lq4Var);
        rp3Var.N = r1.size() - 1;
        rp3Var.f();
        this.b0.r.getText().clear();
        B5(true, null, null, false, true);
    }

    public final void I3(boolean z) {
        if (this.K3.c()) {
            z = true;
        }
        if (z && this.g2) {
            return;
        }
        this.d4 = z;
        D5(true);
        if (z) {
            ss5 ss5Var = this.t0;
            if (ss5Var != null) {
                ss5Var.f(true);
            }
            ss5 ss5Var2 = this.u0;
            if (ss5Var2 != null) {
                ss5Var2.f(true);
            }
        }
    }

    public final boolean I4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.K;
        if (user == null || lvc.B(user) || lvc.z(user)) {
            return false;
        }
        Boolean bool = tL_requestPeerTypeUser.bot;
        if (bool != null && bool.booleanValue() != user.bot) {
            return false;
        }
        Boolean bool2 = tL_requestPeerTypeUser.premium;
        return bool2 == null || bool2.booleanValue() == user.premium;
    }

    public final void I5(boolean z) {
        boolean z2;
        if (this.p0 == null) {
            return;
        }
        ArrayList arrayList = getDownloadController().K;
        int size = arrayList.size();
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z2 = false;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            qh7 qh7Var = (qh7) obj;
            if (qh7Var.I0() != null && qh7Var.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        ArrayList arrayList2 = getDownloadController().L;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i2);
            i2++;
            qh7 qh7Var2 = (qh7) obj2;
            if (qh7Var2.I0() != null && qh7Var2.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().S3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && e48.A0(parentActivity)) {
                if (z) {
                    showDialog(new e48(parentActivity, !zif.a(), new qn3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    ef efVar = el.v(parentActivity, new dn3(this, b)).a;
                    this.Y1 = efVar;
                    showDialog(efVar);
                    return;
                } else {
                    arrayList.add("android.permission.READ_CONTACTS");
                    arrayList.add("android.permission.WRITE_CONTACTS");
                    arrayList.add("android.permission.GET_ACCOUNTS");
                }
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 33) {
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_IMAGES");
                }
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                    arrayList.add("android.permission.READ_MEDIA_VIDEO");
                }
                if (parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            } else if ((i <= 28 || e41.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (!arrayList.isEmpty()) {
                try {
                    parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
                } catch (Exception unused) {
                }
            } else if (this.E0) {
                this.E0 = false;
                m5();
            }
        }
    }

    public final void J4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        h01 j = k09.j(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().P != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, xwa.m1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? uo6.M0(2131748321, null) : null, uo6.M0(xwa.m1 ? 2131746810 : 2131748966, null)};
        j50 j50Var = new j50(this, b);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = j50Var;
        showDialog(j);
    }

    public final void J5(TLRPC.User user, boolean z) {
        pn pnVar;
        to3 to3Var = this.I0;
        pn pnVar2 = null;
        if (to3Var != null && (pnVar = to3Var.e0) != null && to3Var.u0 != null) {
            Long i = lvc.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                pnVar.j(i.longValue(), z);
                pnVar.m(z2, z);
            } else {
                if (user != null) {
                    cq7.w1(to3Var.f);
                    if (cq7.J2(user)) {
                        if (to3Var.R0 == null) {
                            to3Var.R0 = to3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            to3Var.R0 = new um3(cn.M(18.0f), cn.M(18.0f), to3Var.R0);
                        }
                        Drawable drawable = to3Var.R0;
                        int i2 = d7c.ii;
                        eq3 eq3Var = to3Var.i0;
                        f8c.x(to3Var, drawable, i2, eq3Var != null ? eq3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        pnVar.g(to3Var.R0, z);
                        pnVar.m(false, z);
                    }
                }
                pnVar.g(null, z);
                pnVar.m(false, z);
            }
            pnVar.k(Integer.valueOf(to3Var.f(d7c.ii)));
            to3Var.d0.invalidate();
        }
        if (this.I3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = lvc.i(user);
        this.G3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.I3.j(i3.longValue(), z);
            this.I3.m(z3, z);
            if (z3) {
                this.G3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new jn3(this, (byte) 1));
            xia.r(this.currentAccount);
        } else {
            if (user != null) {
                cq7.w1(this.currentAccount);
                if (cq7.J2(user)) {
                    if (this.P3 == null) {
                        this.P3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.P3 = new jp3(cn.M(18.0f), cn.M(18.0f), this.P3);
                    }
                    Drawable drawable2 = this.P3;
                    int themedColor = getThemedColor(d7c.ii);
                    this.H4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.I3.g(this.P3, z);
                    this.I3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new jn3(this, (byte) 2));
                    xia.r(this.currentAccount);
                }
            }
            this.I3.g(null, z);
            this.I3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        pn pnVar3 = this.I3;
        int i4 = d7c.ii;
        pnVar3.k(Integer.valueOf(getThemedColor(i4)));
        ap apVar = this.J3;
        if (apVar != null) {
            apVar.setColor(getThemedColor(i4));
        }
        yo3 yo3Var = this.Q0;
        if (yo3Var == null || !(yo3Var.getContentView() instanceof xia)) {
            return;
        }
        q4b titleTextView = this.actionBar.getTitleTextView();
        xia xiaVar = (xia) this.Q0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            pn pnVar4 = this.I3;
            if (rightDrawable == pnVar4) {
                pnVar2 = pnVar4;
            }
        }
        xiaVar.x(pnVar2, titleTextView);
    }

    public final void K2(CharSequence charSequence) {
        if (this.G1 != null) {
            if (this.I2 == null && this.J2 == null && this.K2 == null) {
                return;
            }
            if (this.L2 == null) {
                swa swaVar = new swa(getParentActivity(), getResourceProvider());
                this.L2 = swaVar;
                byte b = 11;
                swaVar.setLayoutClickListener(new jn3(this, b));
                this.L2.setOnModeChangeListener(new kn3(this, b));
                mo3 mo3Var = this.G1;
                swa swaVar2 = this.L2;
                if (swaVar2 == null) {
                    mo3Var.getClass();
                } else {
                    mo3Var.y2 = swaVar2;
                    mo3Var.addView(swaVar2, 0, eff.e(-1, 48, 51));
                    mo3Var.Y3 = false;
                    mo3Var.U();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L2.getLayoutParams();
                layoutParams.rightMargin = -this.G1.getPaddingRight();
                this.L2.setLayoutParams(layoutParams);
            }
            if (G3()) {
                this.L2.i(this.currentAccount, this.I2);
            } else {
                String str = this.J2;
                if (str != null) {
                    swa swaVar3 = this.L2;
                    swaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        swaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        swa swaVar4 = this.L2;
                        swaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            swaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            this.G1.setOverrideHint(uo6.M0(G3() ? 2131754447 : 2131745018, null));
            Y2();
            if (this.L2.getMode() != 0) {
                this.G1.s2(false, false);
            }
            H5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K3(int i) {
        ox3 ox3Var;
        if (Build.VERSION.SDK_INT < 31 || (ox3Var = this.u4) == null) {
            return;
        }
        if (pge.a(i, 4)) {
            int M = cn.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.p4) - cn.M(8.0f);
            int M2 = measuredHeight - cn.M(56.0f);
            int M3 = cn.M(this.O ? 81.0f : 0.0f) + cn.M(48.0f) + this.actionBar.getMeasuredHeight();
            sp3 sp3Var = this.D0;
            boolean z = false;
            int measuredHeight2 = M3 + ((sp3Var == null || sp3Var.getVisibility() != 0) ? 0 : this.D0.getMeasuredHeight());
            hq3 hq3Var = this.O1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((hq3Var == null || hq3Var.getVisibility() != 0) ? 0 : this.O1.getSumHeightOfAllVisibleChild()) + ((int) this.R);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.E4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), cn.Y1(this.b.e, sumHeightOfAllVisibleChild, cn.M(30.0f) + measuredHeight3 + (this.d0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.a0;
            RectF rectF = this.F4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, ml6.e(262144) ? 0.0f : -cn.M(48.0f));
            } else {
                if (this.G1 != null && this.D1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - M2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, ml6.e(262144) ? 0.0f : -cn.M(48.0f));
                }
                ox3Var.g(z ? 2 : 1, this.D4);
            }
            z = true;
            ox3Var.g(z ? 2 : 1, this.D4);
        }
        ox3Var.e(this.C4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:321:0x00c6, code lost:
    
        if (r2.megagroup == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x00d5, code lost:
    
        if (r1 == null) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x00d7, code lost:
    
        r13 = -r1.id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x00d3, code lost:
    
        if (r1.megagroup == false) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K4(View view, int i, tn9 tn9Var) {
        tn9 tn9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        qh7 qh7Var;
        long j2;
        long j3;
        lea leaVar;
        wo3 wo3Var;
        long j4;
        long j5;
        int i5;
        qh7 qh7Var2;
        long E;
        long j6;
        long j7;
        TLRPC.Chat O0;
        boolean z2;
        lp3 lp3Var;
        int i6;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i7;
        if (getParentActivity() != null) {
            boolean z3 = tn9Var instanceof pq3;
            if (z3) {
                pq3 pq3Var = (pq3) tn9Var;
                int i8 = pq3Var.h;
                if (i8 == 7 || i8 == 8) {
                    ip7 ip7Var = getMessagesController().Q[i8 == 7 ? (char) 0 : (char) 1];
                    if (ip7Var != null) {
                        i6 = ip7Var.a;
                        J = pq3Var.J(i);
                        if (this.H2 == null && pq3Var.n && tn9Var.d(i) == 21) {
                            this.H2.v(this);
                            return;
                        }
                        if (J instanceof TLRPC.User) {
                            if (J instanceof TLRPC.Chat) {
                                j9 = ((TLRPC.Chat) J).id;
                            } else if (J instanceof TLRPC.Dialog) {
                                TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                                i7 = dialog.folder_id;
                                if (dialog instanceof TLRPC.TL_dialogFolder) {
                                    if (this.actionBar.F(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new eq3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.F(null)) {
                                    p5(j8, view);
                                    return;
                                }
                                tn9Var2 = tn9Var;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                qh7Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            } else if (J instanceof TLRPC.TL_recentMeUrlChat) {
                                j9 = ((TLRPC.TL_recentMeUrlChat) J).chat_id;
                            } else if (J instanceof TLRPC.TL_recentMeUrlUser) {
                                j8 = ((TLRPC.TL_recentMeUrlUser) J).user_id;
                            } else {
                                if (!(J instanceof TLRPC.TL_recentMeUrlChatInvite)) {
                                    if (J instanceof TLRPC.TL_recentMeUrlStickerSet) {
                                        TLRPC.StickerSet stickerSet = ((TLRPC.TL_recentMeUrlStickerSet) J).set.set;
                                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                                        tL_inputStickerSetID.id = stickerSet.id;
                                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                                        showDialog(new jnb(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                tn9Var2 = tn9Var;
                                TLRPC.ChatInvite chatInvite = tL_recentMeUrlChatInvite.chat_invite;
                                TLRPC.Chat chat = chatInvite.chat;
                                if (chat == null) {
                                    if (chatInvite.channel) {
                                    }
                                    String str = tL_recentMeUrlChatInvite.url;
                                    indexOf = str.indexOf(47);
                                    if (indexOf > 0) {
                                        str = str.substring(indexOf + 1);
                                    }
                                    showDialog(new i96(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (fh2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new i96(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i7 = 0;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                qh7Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        tn9Var2 = tn9Var;
                        i7 = 0;
                        i2 = i7;
                        z = false;
                        i3 = 0;
                        qh7Var = null;
                        i4 = i6;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i6 = 0;
                J = pq3Var.J(i);
                if (this.H2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                tn9Var2 = tn9Var;
                i7 = 0;
                i2 = i7;
                z = false;
                i3 = 0;
                qh7Var = null;
                i4 = i6;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                tn9Var2 = tn9Var;
                lp3 lp3Var2 = this.G0;
                if (lp3Var2 == null || tn9Var2 != (leaVar = lp3Var2.h0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    qh7Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = leaVar.I(i);
                    z = this.G0.h0.N(i);
                    if (I instanceof TLRPC.User) {
                        TLRPC.User user = (TLRPC.User) I;
                        E = user.id;
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = user;
                        }
                    } else if (I instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) I;
                        E = -chat2.id;
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = chat2;
                        }
                    } else if (I instanceof TLRPC.EncryptedChat) {
                        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) I;
                        E = im3.E(encryptedChat.id);
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = encryptedChat;
                        }
                    } else {
                        if (I instanceof qh7) {
                            qh7Var2 = (qh7) I;
                            long E0 = qh7.E0(qh7Var2.k);
                            int i1 = qh7Var2.i1();
                            j = 0;
                            j5 = fh2.c0(getMessagesController().O0(Long.valueOf(-E0))) ? qh7.i2(qh7Var2.K1, qh7Var2.k, true, false) : 0L;
                            lp3 lp3Var3 = this.G0;
                            if (lp3Var3 != null) {
                                lea leaVar2 = lp3Var3.h0;
                                leaVar2.n0.a(leaVar2.d0);
                            }
                            i5 = i1;
                            j4 = E0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                lp3 lp3Var4 = this.G0;
                                if (lp3Var4 != null && !lp3Var4.h0.N.isEmpty()) {
                                    this.b0.r.setText(str3);
                                    this.b0.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    hz7 hz7Var = new hz7(this, getParentActivity());
                                    hz7Var.D0(str3, true);
                                    hz7Var.show();
                                }
                            } else if (I instanceof e03) {
                                e03 e03Var = (e03) I;
                                el.u(this, e03Var.i, e03Var.j, (String) e03Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (wo3Var = this.K3) != null && (wo3Var.getFragment() instanceof gjc)) {
                                j4 = -((gjc) this.K3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                qh7Var2 = null;
                            }
                            i5 = 0;
                            qh7Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.E()) {
                            if (this.actionBar.F("search_dialogs_action_mode") && i5 == 0 && !z) {
                                p5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        qh7Var = qh7Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    qh7Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    qh7Var = qh7Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.q2) {
                    if (P5(j3)) {
                        if ((!getMessagesController().z2(j3) && !getMessagesController().r2(j3)) || O3(j3)) {
                            ArrayList arrayList = this.N2;
                            if (!arrayList.isEmpty() || (this.W0 == 3 && this.k2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || R2(j3)) {
                                    boolean H2 = H2(j3, view);
                                    lp3 lp3Var5 = this.G0;
                                    if (lp3Var5 != null && tn9Var2 == lp3Var5.h0) {
                                        this.actionBar.t(true);
                                        t3(j3, H2);
                                    }
                                    G5();
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.r2 && getMessagesController().r2(j3)) {
                            Bundle bundle2 = new Bundle(this.arguments);
                            bundle2.putLong("community_id", -j3);
                            eq3 eq3Var = new eq3(bundle2);
                            eq3Var.c3 = this;
                            eq3Var.H2 = this.H2;
                            presentFragment(eq3Var);
                            return;
                        }
                        if (!this.r2 || ((!getMessagesController().z2(j3) || O3(j3)) && !getMessagesController().G2(j3))) {
                            r3(j3, 0L, true, null);
                            return;
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("chat_id", -j3);
                        bundle3.putBoolean("for_select", true);
                        bundle3.putBoolean("forward_to", true);
                        bundle3.putBoolean("bot_share_to", this.W0 == 1);
                        bundle3.putBoolean("quote", this.S0);
                        bundle3.putBoolean("reply_to", this.R0);
                        gjc gjcVar = new gjc(bundle3);
                        gjcVar.P0 = this;
                        presentFragment(gjcVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (im3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (im3.D(j3)) {
                        bundle4.putLong("user_id", j3);
                    } else {
                        if (i3 == 0 || (O0 = getMessagesController().O0(Long.valueOf(-j3))) == null || O0.migrated_to == null) {
                            j7 = j3;
                        } else {
                            bundle4.putLong("migrated_to", j3);
                            j7 = -O0.migrated_to.channel_id;
                        }
                        bundle4.putLong("chat_id", -j7);
                    }
                }
                if (i3 != 0) {
                    bundle4.putInt("message_id", i3);
                } else if (z) {
                    TLObject tLObject = this.c2;
                    if (tLObject != null) {
                        lp3 lp3Var6 = this.G0;
                        if (lp3Var6 != null) {
                            lp3Var6.h0.Q(this.b2, tLObject);
                        }
                        this.c2 = null;
                    }
                } else {
                    m3();
                }
                boolean z4 = (uo6.a0 || this.o2 || (cn.S1() && i2 != 0) || !ml6.e(64) || this.d3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (cn.S1() && ((!getMessagesController().z2(j3) || !z4) && this.u2.a == j3 && ((lp3Var = this.G0) == null || tn9Var2 != lp3Var.h0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.u0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (bs1.n(1, fragmentStack) instanceof wx1)) {
                            ((wx1) bs1.n(1, fragmentStack)).ra();
                            return;
                        }
                        if (fragmentStack.size() == 2) {
                            launchActivity.u0.k(true, false);
                            return;
                        } else {
                            if (getParentActivity() instanceof LaunchActivity) {
                                e eVar = (e) fragmentStack.get(0);
                                fragmentStack.clear();
                                fragmentStack.add(eVar);
                                launchActivity.u0.W(true, true);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                lp3 lp3Var7 = this.G0;
                if (lp3Var7 != null && lp3Var7.E0) {
                    lp3Var7.R(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().V3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", yuc.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    s0b s0bVar = this.H0;
                    if (s0bVar == null) {
                        s0bVar = new s0b(this);
                        this.H0 = s0bVar;
                    }
                    presentFragment(new qz6(bundle5, s0bVar));
                    return;
                }
                if (this.s2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(v28.s, new Object[0]);
                        wx1 wx1Var = new wx1(bundle4);
                        J3(wx1Var, qh7Var);
                        presentFragment(wx1Var);
                        return;
                    }
                    return;
                }
                this.E3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(-j3));
                    TLRPC.Dialog U0 = getMessagesController().U0(j3);
                    boolean V = fh2.V(O02);
                    boolean z5 = U0 != null && U0.view_forum_as_messages;
                    int b = (this.d3 == j || O02 == null) ? 0 : xt2.b(this.currentAccount, -O02.id);
                    if (b == 3) {
                        showDialog(new i96(getParentActivity(), O02, null, this, this.resourceProvider));
                        return;
                    }
                    if (b == 4) {
                        yw2.v(null, V ? 2131751853 : 2131751850, b61.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (O02 == null || !(((z2 = O02.monoforum) || O02.forum) && j6 == j)) {
                        if (fh2.Y(O02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", O02.id);
                            presentFragment(new eq3(bundle6));
                            return;
                        }
                        wx1 wx1Var2 = new wx1(bundle4);
                        if (j6 != j) {
                            nx4.a(wx1Var2, ps7.a(j3, j6));
                        }
                        if (z3 && im3.D(j3) && getMessagesController().W.f(j3) == null) {
                            i57 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.C0;
                            mediaDataController.q1();
                            if (document != null) {
                                wx1Var2.ja = document;
                                wx1Var2.ka = true;
                            }
                        }
                        if (cn.S1()) {
                            wo3 wo3Var2 = this.K3;
                            if (wo3Var2.a != null) {
                                wo3Var2.a();
                            }
                        }
                        J3(wx1Var2, qh7Var);
                        presentFragment(wx1Var2);
                        return;
                    }
                    if (z2) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !fh2.A(this.currentAccount, O02, 24));
                        wx1 wx1Var3 = new wx1(bundle4);
                        J3(wx1Var3, qh7Var);
                        presentFragment(wx1Var3);
                        return;
                    }
                    if (fh2.a(O02)) {
                        wx1 wx1Var4 = new wx1(bundle4);
                        nx4.a(wx1Var4, ps7.a(-O02.id, getMessagesController().d4.getLong(jz6.m(O02.id, "forumlasttopic"), 1L)));
                        presentFragment(wx1Var4);
                        return;
                    }
                    if (!ml6.e(64) || this.d3 != j) {
                        if (!z5) {
                            presentFragment(new gjc(bundle4));
                            return;
                        }
                        wx1 wx1Var5 = new wx1(bundle4);
                        J3(wx1Var5, qh7Var);
                        presentFragment(wx1Var5);
                        return;
                    }
                    if (!z4) {
                        if (!z5) {
                            presentFragment(new gjc(bundle4));
                            return;
                        }
                        wx1 wx1Var6 = new wx1(bundle4);
                        J3(wx1Var6, qh7Var);
                        presentFragment(wx1Var6);
                        return;
                    }
                    if (this.o2) {
                        return;
                    }
                    if (z5) {
                        wx1 wx1Var7 = new wx1(bundle4);
                        J3(wx1Var7, qh7Var);
                        presentFragment(wx1Var7);
                        return;
                    }
                    wo3 wo3Var3 = this.K3;
                    dp3 dp3Var = wo3Var3.a;
                    if (dp3Var == null || (-dp3Var.a) != j3) {
                        aq3 aq3Var = this.i0[0].a;
                        aq3Var.z3 = 0.0f;
                        aq3Var.A3 = aq3Var.y3;
                        aq3Var.B3 = aq3Var.s3 != 0.0f;
                        dp3 dp3Var2 = new dp3(bundle4);
                        dp3Var2.Q0 = this;
                        final wo3 wo3Var4 = this.K3;
                        dx5 parentLayout = getParentLayout();
                        rp rpVar = wo3Var4.n;
                        if (!wo3Var4.r) {
                            wo3Var4.x = parentLayout;
                            dp3Var2.onFragmentCreate();
                            dp3Var2.setInPreviewMode(true);
                            dp3Var2.setParentLayout(parentLayout);
                            View performCreateView = dp3Var2.performCreateView(wo3Var4.getContext());
                            dp3Var2.onResume();
                            wo3Var4.b = performCreateView;
                            wo3Var4.addView(performCreateView);
                            final dp3 dp3Var3 = wo3Var4.a;
                            irb irbVar = dp3Var2.e;
                            wo3Var4.c = irbVar;
                            wo3Var4.addView(irbVar);
                            wo3Var4.a = dp3Var2;
                            c3a.U = j;
                            c3a.U = -dp3Var2.a;
                            if (dp3Var2.getActionBar() != null) {
                                org.telegram.ui.ActionBar.a actionBar = dp3Var2.getActionBar();
                                wo3Var4.d = actionBar;
                                wo3Var4.addView(actionBar);
                                wo3Var4.d.i1 = new ov9(wo3Var4, (byte) 10);
                            }
                            byte b2 = 13;
                            if (dp3Var3 != null) {
                                final dp3 dp3Var4 = wo3Var4.a;
                                if (xwa.c()) {
                                    h8b h8bVar = wo3Var4.y;
                                    if (h8bVar != null) {
                                        h8bVar.d();
                                    }
                                    dp3Var4.onTransitionAnimationStart(true, false);
                                    wo3Var4.I = dp3Var3;
                                    wo3Var4.w = true;
                                    rpVar.d();
                                    h8b h8bVar2 = new h8b(new rt4(0.0f));
                                    wo3Var4.y = h8bVar2;
                                    h8bVar2.m = bs1.k(1000.0f, 400.0f, 1.0f);
                                    c3a.f(dp3Var3, dp3Var4, 0.0f);
                                    wo3Var4.y.b(new a40(wo3Var4, b2));
                                    wo3Var4.y.a(new jz3() { // from class: a3a
                                        @Override // jz3
                                        public final void a(h8b h8bVar3, boolean z6, float f, float f2) {
                                            wo3 wo3Var5 = wo3.this;
                                            if (wo3Var5.y == null) {
                                                return;
                                            }
                                            wo3Var5.y = null;
                                            dp3 dp3Var5 = dp3Var4;
                                            dp3Var5.onTransitionAnimationEnd(true, false);
                                            dp3 dp3Var6 = dp3Var3;
                                            c3a.f(dp3Var6, dp3Var5, 1.0f);
                                            wo3Var5.w = false;
                                            wo3Var5.I = null;
                                            dp3Var6.onPause();
                                            dp3Var6.onFragmentDestroy();
                                            wo3Var5.removeView(dp3Var6.getFragmentView());
                                            wo3Var5.removeView(dp3Var6.getActionBar());
                                            wo3Var5.n.e();
                                        }
                                    });
                                    wo3Var4.y.h();
                                } else {
                                    dp3Var4.onTransitionAnimationStart(true, false);
                                    dp3Var4.onTransitionAnimationEnd(true, false);
                                    c3a.f(dp3Var3, dp3Var4, 1.0f);
                                    wo3Var4.w = false;
                                    wo3Var4.I = null;
                                    dp3Var3.onPause();
                                    dp3Var3.onFragmentDestroy();
                                    wo3Var4.removeView(dp3Var3.getFragmentView());
                                    wo3Var4.removeView(dp3Var3.getActionBar());
                                    rpVar.e();
                                }
                            } else if (!wo3Var4.f) {
                                wo3Var4.f = true;
                                if (xwa.c()) {
                                    rpVar.d();
                                    wo3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    wo3Var4.e = 0.0f;
                                    wo3Var4.e(true);
                                    wo3Var4.g();
                                    dp3Var2.onTransitionAnimationStart(true, false);
                                    wo3Var4.h.addUpdateListener(new j69(wo3Var4, (byte) 19));
                                    wo3Var4.h.addListener(new fg8(wo3Var4, dp3Var2, b2));
                                    wo3Var4.h.setDuration(250L);
                                    wo3Var4.h.setInterpolator(k93.f);
                                    wo3Var4.h.setStartDelay(xwa.o() >= 2 ? 50L : 150L);
                                    wo3Var4.h.start();
                                } else {
                                    wo3Var4.e(true);
                                    dp3Var2.onTransitionAnimationStart(true, false);
                                    dp3Var2.onTransitionAnimationEnd(true, false);
                                    wo3Var4.e = 1.0f;
                                    wo3Var4.g();
                                    wo3Var4.d(false);
                                }
                            }
                            dp3Var2.setPreviewDelegate(new zj9((Object) wo3Var4, (byte) 14));
                            WeakHashMap weakHashMap = b3d.a;
                            r2d.c(wo3Var4);
                        }
                    } else {
                        wo3Var3.a();
                    }
                    lp3 lp3Var8 = this.G0;
                    if (lp3Var8 != null) {
                        lp3Var8.S();
                    }
                }
            }
        }
    }

    public final void K5() {
        boolean q5 = getMessagesController().q5();
        if (this.U3 != q5) {
            C5();
            if (!this.U3 && q5 && this.t0 != null && (h03.w() || !getContactsController().i0.isEmpty())) {
                this.t0.y();
            }
            this.U3 = q5;
        }
        uy4 uy4Var = this.x0;
        if (uy4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            uy4Var.setImageResource(R.drawable.floating_check);
            this.x0.setContentDescription(uo6.M0(2131751277, null));
        } else {
            uy4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.x0.setContentDescription(uo6.M0(2131747904, null));
        }
    }

    public final String L2() {
        ArrayList arrayList = this.N2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return uo6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            if (longValue == getUserConfig().e()) {
                sb.append(uo6.M0(2131745463, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? im3.k(i2, longValue) : im3.r(i2, longValue));
            }
        }
        return uo6.a0(null, null, 2131744995, sb.toString());
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, tn9 tn9Var) {
        lea leaVar;
        lea leaVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof dr3) && tn9Var.d(i) != 21) {
            if (!this.actionBar.E() && !cn.S1() && !this.q2 && (view instanceof am3)) {
                am3 am3Var = (am3) view;
                if (!getMessagesController().z2(am3Var.getDialogId()) && !this.K3.c() && am3Var.W(f)) {
                    return k5(am3Var);
                }
            }
            wo3 wo3Var = this.K3;
            if (wo3Var == null || !wo3Var.c()) {
                lp3 lp3Var = this.G0;
                char c = 1;
                if (lp3Var != null && tn9Var == (leaVar2 = lp3Var.h0)) {
                    Object I = leaVar2.I(i);
                    lp3 lp3Var2 = this.G0;
                    if (!lp3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = uo6.M0(2131751977, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                efVar.X = uo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, nx4.i(this.currentAccount, chat, false));
                            } else {
                                efVar.X = uo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                efVar.X = uo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, uo6.M0(2131745463, null));
                            } else {
                                efVar.X = uo6.a0("ClearSearchSingleUserAlertText", null, 2131751974, h03.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            efVar.X = uo6.a0("ClearSearchSingleUserAlertText", null, 2131751974, h03.m(0, b2.first_name, b2.last_name));
                            E = im3.E(r14.id);
                        }
                        alertDialog$Builder.j(uo6.M0(2131751978, null), new j32((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        showDialog(efVar);
                        TextView textView = (TextView) efVar.d(-1);
                        if (textView != null) {
                            f8c.X(textView, d7c.k7, getResourceProvider());
                        }
                        return true;
                    }
                    lp3Var = lp3Var2;
                }
                if (lp3Var == null || tn9Var != (leaVar = lp3Var.h0)) {
                    Object J = ((pq3) tn9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && P5(dialog.id)) {
                                if (this.W0 != 1 || !l3() || !this.r2 || !getMessagesController().z2(dialog.id)) {
                                    H2(dialog.id, view);
                                    G5();
                                    return true;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -dialog.id);
                                bundle.putBoolean("for_select", true);
                                bundle.putBoolean("forward_to", true);
                                bundle.putBoolean("bot_share_to", this.W0 == 1);
                                bundle.putBoolean("quote", this.S0);
                                bundle.putBoolean("reply_to", this.R0);
                                gjc gjcVar = new gjc(bundle);
                                gjcVar.P0 = this;
                                presentFragment(gjcVar);
                                return false;
                            }
                        } else {
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                J4(view);
                                return false;
                            }
                            if (!this.actionBar.E() || !P3(dialog)) {
                                p5(dialog.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.q2) {
                        K4(view, i, tn9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof ub9) || leaVar.N(i)) ? 0L : ((ub9) view).getDialogId();
                    if (dialogId != 0) {
                        p5(dialogId, view);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void L5(float f) {
        float f2;
        float f3;
        float i = Utilities.i(this.C1 * 2.0f, 1.0f, 0.0f);
        to3 to3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i;
        to3Var.setAlpha(f4 * f5);
        if (this.O || this.Q) {
            float i2 = Utilities.i((-this.R) / cn.M(81.0f), 1.0f, 0.0f);
            if (this.z3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.I0.setClipTop(0);
            if (this.O || !this.Q) {
                this.I0.setTranslationY(((this.X / 2.0f) + (Math.max(this.R, -y3()) + this.B3)) - cn.M(8.0f));
                this.I0.l(!this.K3.c(), i2);
                if (this.Q) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.L0;
                }
            } else {
                this.I0.setTranslationY((-cn.M(81.0f)) - cn.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                f3 = this.L0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.P) {
                this.I0.setTranslationY((Math.max(this.R, -y3()) + (-cn.M(81.0f))) - cn.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                to3 to3Var2 = this.I0;
                to3Var2.setClipTop((int) (cn.m - to3Var2.getY()));
            }
            f2 = 1.0f - this.L0;
            this.actionBar.setTranslationY(0.0f);
        }
        float f6 = f2 * f5;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (f6 == 1.0f) {
            aVar.getTitlesContainer().setScaleY(1.0f);
            this.actionBar.getTitlesContainer().setScaleX(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(1.0f);
            float f7 = 1.0f - this.z3;
            this.actionBar.getTitlesContainer().setAlpha(f7);
            this.actionBar.getTitlesContainer().setVisibility(f7 > 0.0f ? 0 : 4);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f7 <= 0.0f ? 4 : 0);
            return;
        }
        aVar.getTitlesContainer().setPivotY(cn.m);
        this.actionBar.getTitlesContainer().setPivotX(cn.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-cn.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.z3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    public final int M2() {
        if (this.G1 != null) {
            return (int) (this.D1.getInputBubbleHeight() + this.w.d() + cn.M(9.0f) + cn.M(7.0f) + cn.M(2.0f));
        }
        long j = this.d3;
        int i = this.p4;
        return j != 0 ? cn.M(72.0f) + i : i + this.r4;
    }

    public final boolean M3() {
        return this.D0 != null && this.W0 == 0 && !this.q2 && this.b3 == 0 && this.d3 == 0 && getMessagesController().p2();
    }

    public final void M4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (yuc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new b53((byte) 12));
        d76 K = d76.K(this, view);
        if (arrayList.size() > 0) {
            if (K.A() > 0) {
                K.k();
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                int intValue = ((Integer) obj).intValue();
                boolean z = this.currentAccount == intValue;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(0);
                int i3 = d7c.c6;
                Drawable W = d7c.W(getThemedColor(i3), 0, 0);
                b8c M = f8c.M(i3);
                z6c resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                f8c.j(linearLayout, W, null, M, resourceProvider);
                TLRPC.User f = yuc.h(intValue).f();
                le0 le0Var = new le0((z6c) null);
                le0Var.q(f);
                qp3 qp3Var = new qp3(this, getParentActivity(), z);
                linearLayout.addView(qp3Var, eff.t(34, 34, 16, 12, 0, 0, 0));
                yg0 yg0Var = new yg0(getParentActivity());
                if (z) {
                    yg0Var.setScaleX(0.833f);
                    yg0Var.setScaleY(0.833f);
                }
                yg0Var.setRoundRadius(cn.M(16.0f));
                yg0Var.getImageReceiver().d = intValue;
                yg0Var.g(f, le0Var);
                qp3Var.addView(yg0Var, eff.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                f8c.X(textView, d7c.d5, getResourceProvider());
                textView.setText(lvc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, eff.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new wf((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, eff.o(v28.G3, 48));
            }
        }
        ShapeDrawable Z = d7c.Z(cn.M(24.0f), getThemedColor(d7c.X5));
        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), d7c.q1(0.15f, -16777216));
        K.G.set(-cn.M(4.0f), -cn.M(4.0f), -cn.M(4.0f), -cn.M(4.0f));
        K.Z(Z);
        K.d0(0.0f, -cn.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void M5(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        boolean z2;
        uob C3;
        ArrayList arrayList;
        if (this.I0 == null || this.M != null) {
            return;
        }
        wo3 wo3Var = this.K3;
        if ((wo3Var != null && wo3Var.c()) || this.v3 || (aVar = this.actionBar) == null || aVar.E() || this.q2) {
            return;
        }
        uub uubVar = uub.K2;
        int i = 0;
        if ((uubVar != null && uubVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
            z = false;
        }
        boolean z3 = !N3() && C3().H();
        if (this.d3 != 0) {
            z2 = false;
        } else if (N3()) {
            z2 = !C3().h.isEmpty();
        } else {
            z2 = !z3 && (((arrayList = (C3 = C3()).g) != null && arrayList.size() > 0) || C3.I());
            z3 = C3().H();
        }
        this.P = z3;
        boolean z4 = this.K0;
        boolean z5 = z3 || z2;
        this.K0 = z5;
        if (z2 || z5) {
            this.I0.p(z, z5 != z4);
        }
        boolean z6 = this.K0;
        byte b = 2;
        int i2 = 8;
        if (z6 != z4) {
            if (z) {
                ValueAnimator valueAnimator = this.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (this.K0 && !isInPreviewMode()) {
                    this.I0.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L0, this.K0 ? 1.0f : 0.0f);
                this.N = ofFloat;
                ofFloat.addUpdateListener(new xg0(this, (byte) 3));
                this.N.addListener(new xi2((Object) this, (byte) 13));
                this.N.setDuration(200L);
                this.N.setInterpolator(k93.f);
                this.N.start();
            } else {
                this.I0.setVisibility((!z6 || isInPreviewMode()) ? 8 : 0);
                this.L0 = this.K0 ? 1.0f : 0.0f;
                View view = this.fragmentView;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        if (z2 != this.Q) {
            this.Q = z2;
            if (z2) {
                this.I0.l(false, 1.0f);
            }
            if (z && !isInPreviewMode()) {
                this.I0.setVisibility(0);
                float f = -this.R;
                float x3 = z2 ? 0.0f : x3();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat2;
                ofFloat2.addUpdateListener(new kp3(this, f, z2, x3));
                this.M.addListener(new cp3(this, z2, b));
                this.M.setDuration(200L);
                this.M.setInterpolator(k93.f);
                this.M.start();
                return;
            }
            this.O = z2;
            to3 to3Var = this.I0;
            if ((z2 || this.P) && !isInPreviewMode()) {
                i2 = 0;
            }
            to3Var.setVisibility(i2);
            if (z2) {
                this.D3 = -cn.M(81.0f);
                e5(-x3());
            } else {
                e5(0.0f);
            }
            while (true) {
                dq3[] dq3VarArr = this.i0;
                if (i >= dq3VarArr.length) {
                    break;
                }
                dq3 dq3Var = dq3VarArr[i];
                if (dq3Var != null) {
                    dq3Var.a.requestLayout();
                }
                i++;
            }
            View view2 = this.fragmentView;
            if (view2 != null) {
                view2.requestLayout();
                this.fragmentView.invalidate();
            }
        }
    }

    public final boolean N2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.N2;
            if (i >= arrayList.size()) {
                return true;
            }
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (O0 != null && !fh2.l(O0)) {
                return false;
            }
            i++;
        }
    }

    public final boolean N3() {
        return this.b3 == 1;
    }

    public final void N4() {
        try {
            ((vi9) ((le0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.k4 == null) {
            i06 i06Var = new i06(0, true, true);
            this.k4 = i06Var;
            i06Var.L = true;
            i06Var.a = this;
            i06Var.b = new pp3(this);
            getMediaDataController().A();
            getMessagesController().q3();
            getMessagesController().t3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User b2 = cq7.w1(this.currentAccount).b2(Long.valueOf(yuc.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = yuc.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        y42 y42Var = this.k4.c;
        if (y42Var != null) {
            y42Var.N();
        }
        i06 i06Var2 = this.k4;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        i06Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new en3(this, (byte) 5), new gn3(this, b), 0);
    }

    public final void N5(int i, boolean z) {
        if (this.D0 == null || this.W0 != 0 || this.q2) {
            return;
        }
        this.X3 = i;
        ip7 E3 = E3();
        this.X3 = -1;
        boolean z2 = false;
        boolean z3 = E3 != null && getMessagesController().V0().size() > 1 && getMessagesController().y2(E3);
        sp3 sp3Var = this.D0;
        if (z && sp3Var.getVisibility() == 0) {
            z2 = true;
        }
        sp3Var.m(z3, z2);
    }

    public final void O2() {
        int themedColor;
        oz8 oz8Var;
        io3 io3Var;
        lea leaVar;
        t7c t7cVar;
        lp3 lp3Var = this.G0;
        if (lp3Var != null && (leaVar = lp3Var.h0) != null && (t7cVar = leaVar.o0) != null) {
            int childCount = t7cVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = t7cVar.getChildAt(i);
                if (childAt instanceof ms5) {
                    ms5 ms5Var = (ms5) childAt;
                    le0 le0Var = ms5Var.c;
                    boolean D = im3.D(ms5Var.f);
                    int i2 = ms5Var.h;
                    if (D) {
                        TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(ms5Var.f));
                        ms5Var.e = b2;
                        le0Var.q(b2);
                    } else {
                        le0Var.p(cq7.w1(i2).O0(Long.valueOf(-ms5Var.f)));
                        ms5Var.e = null;
                    }
                    ms5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                dq3[] dq3VarArr = this.i0;
                if (i3 >= dq3VarArr.length) {
                    break;
                }
                dq3 dq3Var = dq3VarArr[i3];
                if (dq3Var != null && (io3Var = dq3Var.n) != null) {
                    io3Var.h();
                }
                i3++;
            }
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.N(getThemedColor(d7c.A8), true);
            this.actionBar.O(getThemedColor(d7c.y8), false, true);
            this.actionBar.O(getThemedColor(d7c.z8), true, true);
            this.actionBar.P(getThemedColor(d7c.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(d7c.ii);
            Drawable drawable = this.P3;
            if (drawable != null && themedColor2 != this.H4) {
                this.H4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            pn pnVar = this.I3;
            if (pnVar != null) {
                pnVar.k(Integer.valueOf(themedColor2));
            }
            ap apVar = this.J3;
            if (apVar != null) {
                apVar.setColor(themedColor2);
            }
        }
        dr3 dr3Var = this.R1;
        if (dr3Var != null) {
            d7c.G1(dr3Var.getBackground(), d7c.v0(null, d7c.c6, false), true);
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(d7c.p8));
        }
        mo3 mo3Var = this.G1;
        if (mo3Var != null) {
            mo3Var.updateColors();
        }
        sp3 sp3Var = this.D0;
        if (sp3Var != null) {
            ho0 ho0Var = sp3Var.J0;
            if (ho0Var != null) {
                ho0Var.updateColors();
            }
            hr0 hr0Var = sp3Var.D0;
            if (hr0Var != null) {
                hr0Var.e();
            }
            sp3Var.invalidate();
        }
        nq4 nq4Var = this.f0;
        if (nq4Var != null) {
            nq4Var.updateColors();
        }
        lp3 lp3Var2 = this.G0;
        if (lp3Var2 != null && (oz8Var = lp3Var2.v0) != null) {
            oz8Var.c();
        }
        n4d n4dVar = this.e0;
        if (n4dVar != null) {
            n4dVar.updateColors();
        }
        kda kdaVar = this.d0;
        if (kdaVar != null) {
            kdaVar.updateColors();
        }
        if (this.O0 != null) {
            int p = mr2.p(getThemedColor(d7c.X5), 100);
            boolean z = this.O0.getForeground() instanceof ColorDrawable;
            wb wbVar = this.O0;
            if (!z) {
                wbVar.setForeground(new ColorDrawable(p));
            } else if (((ColorDrawable) wbVar.getForeground()).getColor() != p) {
                ((ColorDrawable) this.O0.getForeground()).setColor(p);
            }
        }
        uy4 uy4Var = this.x0;
        if (uy4Var != null) {
            uy4Var.updateColors();
        }
        uy4 uy4Var2 = this.y0;
        if (uy4Var2 != null) {
            uy4Var2.updateColors();
        }
        int i4 = d7c.X5;
        this.x4.a(getThemedColor(i4));
        hq3 hq3Var = this.O1;
        if (hq3Var != null) {
            hq3Var.updateColors();
        }
        gq3 gq3Var = this.P1;
        if (gq3Var != null) {
            gq3Var.setColor(d7c.v0(null, i4, false));
        }
        ko3 ko3Var = this.M1;
        if (ko3Var != null) {
            ko3Var.updateColors();
        }
        ko3 ko3Var2 = this.K1;
        if (ko3Var2 != null) {
            ko3Var2.updateColors();
        }
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        to3 to3Var = this.I0;
        if (to3Var != null) {
            to3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(d7c.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        rp3 rp3Var = this.b0;
        if (rp3Var != null) {
            rp3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
        if (!lvc.w(b2)) {
            return false;
        }
        ArrayList m = cq7.w1(this.currentAccount).m4.m(-b2.id);
        return (m == null || m.isEmpty()) && cq7.w1(this.currentAccount).m4.f(-b2.id);
    }

    public final void O4() {
        if (this.U3) {
            ss5 ss5Var = this.t0;
            if (ss5Var != null) {
                ss5Var.f(true);
            }
            zz n = cq7.w1(this.currentAccount).S1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new ph6(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                uub D = uub.D(getParentActivity(), this.currentAccount);
                D.y = new no3(this);
                D.R(null);
                return;
            }
        }
        ss5 ss5Var2 = this.u0;
        if (ss5Var2 != null) {
            if (ss5Var2.c0) {
                return;
            } else {
                cn.F2(ss5Var2);
            }
        }
        SpannableStringBuilder R2 = cn.R2(uo6.N0("StoriesPremiumHint2").replace('\n', ' '), d7c.pj, 0, new pn3(this, (byte) 16), null);
        ss5 ss5Var3 = new ss5(getParentActivity(), 2);
        ss5Var3.s(8.0f);
        ss5Var3.d = 8000L;
        ss5Var3.j(true);
        ss5Var3.r(true);
        ss5Var3.h = cn.q.x - cn.M(148.0f);
        ss5Var3.v(R2);
        ss5Var3.p(1.0f, -40.0f);
        ss5Var3.i(getThemedColor(d7c.oj));
        this.u0 = ss5Var3;
        ss5Var3.setTranslationY((-this.p4) - this.r4);
        ((ViewGroup) this.fragmentView).addView(this.u0, eff.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
        this.u0.y();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O5(int i, boolean z) {
        RecyclerView recyclerView;
        int i2;
        int childCount;
        int i3;
        int i4 = 131072;
        if (this.X1) {
            int i5 = cq7.A5;
            if ((i & 131072) == 0) {
                return;
            }
        }
        if (this.isPaused) {
            return;
        }
        int i6 = 0;
        while (i6 < 3) {
            if (i6 == 2) {
                lp3 lp3Var = this.G0;
                recyclerView = lp3Var != null ? lp3Var.e0 : null;
            } else {
                dq3[] dq3VarArr = this.i0;
                if (dq3VarArr != null) {
                    aq3 aq3Var = i6 < dq3VarArr.length ? dq3VarArr[i6].a : null;
                    if (aq3Var != null) {
                        r6 = dq3VarArr[i6].getVisibility() == 0 ? this.i0[i6] : null;
                    }
                    recyclerView = aq3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = cq7.A5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof am3;
                        ArrayList arrayList = this.N2;
                        if (z2 && (this.G0 == null || recyclerView.getAdapter() != this.G0.h0)) {
                            am3 am3Var = (am3) childAt;
                            int i9 = cq7.A5;
                            if ((i & i4) != 0) {
                                am3Var.X(this.actionBar.E(), true);
                                if (this.X1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                am3Var.a0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (am3Var.g0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.i0[i6].a() && cn.S1()) {
                                    i2 = i6;
                                    am3Var.setDialogSelected(am3Var.getDialogId() == this.u2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    am3Var.a0(arrayList.contains(Long.valueOf(am3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof vuc)) {
                                    ((vuc) childAt).i(i);
                                } else if (childAt instanceof ub9) {
                                    ub9 ub9Var = (ub9) childAt;
                                    ub9Var.x(i);
                                    if (arrayList != null) {
                                        ub9Var.u(arrayList.contains(Long.valueOf(ub9Var.getDialogId())), false);
                                    }
                                }
                                if (!this.X1 && (childAt instanceof un9)) {
                                    un9 un9Var = (un9) childAt;
                                    childCount = un9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = un9Var.getChildAt(i3);
                                        if (childAt2 instanceof ms5) {
                                            ((ms5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof vuc)) {
                        }
                        if (!this.X1) {
                            un9 un9Var2 = (un9) childAt;
                            childCount = un9Var2.getChildCount();
                            while (i3 < childCount) {
                            }
                        }
                        i8++;
                        i6 = i2;
                        i4 = 131072;
                    }
                }
            }
            i2 = i6;
            i6 = i2 + 1;
            i4 = 131072;
        }
    }

    public final void P2() {
        cn.h3(new en3(this, (byte) 7), 300L);
    }

    public final boolean P3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.i0[0].s;
            ip7 ip7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.E() || this.actionBar.F(null))) {
                ip7Var = getMessagesController().Q[this.i0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (ip7Var == null) {
                return dialog.pinned;
            }
            if (ip7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean P4(dq3 dq3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat c1;
        if (dq3Var != null && dialog != null) {
            if (!getMessagesController().v4.containsKey(Long.valueOf(dialog.id))) {
                if (S3(dq3Var)) {
                    return true;
                }
                ip7 z3 = z3(dq3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = cq7.A5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (im3.B(j) && (c1 = cq7.w1(i3).c1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = c1.user_id;
                        }
                        if (!z3.h.contains(Long.valueOf(j))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean P5(long j) {
        TLRPC.Chat O0;
        mo3 mo3Var;
        if ((this.X0 <= 1 && ((mo3Var = this.G1) == null || mo3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !im3.y(j) || (O0 = getMessagesController().O0(Long.valueOf(-j))) == null || fh2.N(O0) || !O0.slowmode_enabled) {
            return true;
        }
        el.r0(this, uo6.M0(2131744837, null), uo6.M0(2131744829, null), null);
        return false;
    }

    public final boolean Q2(dq3 dq3Var) {
        if (this.K3.c()) {
            return false;
        }
        int i = (int) (-this.R);
        int x3 = x3();
        int y3 = y3();
        if (i == 0 || i == x3 || i == y3 || !dq3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (y3 >= i || i >= x3) {
            float i2 = this.z3 != 1.0f ? Utilities.i((-this.R) / cn.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.I0.F0;
            lr lrVar = dq3Var.b;
            if (i2 < f) {
                lrVar.z(-i);
                return true;
            }
            lrVar.z(y3 - i);
            return true;
        }
        int M = cn.M(48.0f);
        int i3 = i - y3;
        int i4 = M / 2;
        lr lrVar2 = dq3Var.b;
        if (i3 < i4) {
            lrVar2.z(-i3);
            return true;
        }
        lrVar2.z(M - i3);
        return true;
    }

    public final boolean Q3(int i) {
        if (i == 0) {
            return M3();
        }
        if ((i == 7 || i == 8) && this.W0 == 0) {
            if (getMessagesController().y2(getMessagesController().Q[i == 8 ? (char) 1 : (char) 0])) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q4(dq3 dq3Var) {
        if (dq3Var == null) {
            return false;
        }
        if (S3(dq3Var)) {
            return true;
        }
        ip7 z3 = z3(dq3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = cq7.A5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean R2(long j) {
        int i;
        int i2 = this.W0;
        if (i2 == 15 || i2 == 16 || this.m2 != null || !this.x2) {
            return true;
        }
        if (!im3.y(j)) {
            if (!im3.B(j)) {
                return true;
            }
            if (this.Y0 == 0 && !this.Z0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = uo6.M0(2131745152, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            int i3 = this.Y0;
            if (i3 == 3) {
                efVar.X = uo6.M0(2131743537, null);
            } else if (i3 != 0) {
                efVar.X = uo6.M0(2131746740, null);
            } else {
                efVar.X = uo6.M0(2131748746, null);
            }
            alertDialog$Builder.g(uo6.M0(2131747396, null), null);
            showDialog(efVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j2));
        if (!fh2.T(O0) || O0.megagroup) {
            return true;
        }
        if (!this.v2) {
            TLRPC.Chat O02 = cq7.w1(this.currentAccount).O0(Long.valueOf(j2));
            if ((fh2.n(O02) || O02.megagroup) && (i = this.Y0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M02 = uo6.M0(2131745152, null);
        ef efVar2 = alertDialog$Builder2.a;
        efVar2.V = M02;
        int i4 = this.Y0;
        if (i4 == 3) {
            efVar2.X = uo6.M0(2131743538, null);
        } else if (i4 == 2) {
            efVar2.X = uo6.M0(2131746151, null);
        } else {
            efVar2.X = uo6.M0(2131752376, null);
        }
        alertDialog$Builder2.g(uo6.M0(2131747396, null), null);
        showDialog(efVar2);
        return false;
    }

    public final boolean R3() {
        return this.H2 == null && this.s2 == null;
    }

    public final void R4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat == null) {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        } else if (fh2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().f0(-j, getMessagesController().b2(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (cn.S1()) {
            getNotificationCenter().k(v28.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final void S2(boolean z) {
        ct2 ct2Var;
        TLRPC.ChatFull chatFull;
        hq3 hq3Var = this.O1;
        if (hq3Var == null || (ct2Var = this.V1) == null || (chatFull = this.f3) == null) {
            return;
        }
        hq3Var.j(ct2Var, (this.d3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.V1.setTitle(uo6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final boolean S3(dq3 dq3Var) {
        return dq3Var != null && Q3(dq3Var.s);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void S4(java.util.ArrayList r46, int r47, boolean r48, boolean r49, java.util.HashSet r50) {
        /*
            Method dump skipped, instructions count: 2673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eq3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().Z1.get(r14.b3) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T2(dq3 dq3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = dq3Var.c.K0();
        int M0 = dq3Var.c.M0();
        if (this.m3 || this.r3) {
            return;
        }
        sp3 sp3Var = this.D0;
        if (sp3Var != null && sp3Var.getVisibility() == 0 && this.D0.T) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            vo9 N = dq3Var.a.N(M0);
            boolean z6 = N != null && N.f == 11;
            this.g2 = z6;
            if (z6) {
                I3(false);
            }
        } else {
            this.g2 = false;
        }
        int i3 = dq3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList V0 = getMessagesController().V0();
            int i4 = dq3Var.h;
            if (i4 >= 0 && i4 < V0.size()) {
                int i5 = ((ip7) V0.get(dq3Var.h)).g;
                int i6 = cq7.A5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= v3(this.currentAccount, dq3Var.s, 1, this.X1).size() - 10) || (abs == 0 && !getMessagesController().Z1.get(1)))) {
                    boolean z7 = getMessagesController().Z1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().a2.get(1)) ? false : true;
                    if (abs > 0 || M0 < v3(this.currentAccount, dq3Var.s, this.b3, this.X1).size() - 10) {
                        if (abs == 0 && ((i = dq3Var.s) == 7 || i == 8 || S3(dq3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = dq3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            cn.g3(new Runnable() { // from class: tn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    eq3 eq3Var = eq3.this;
                                    if (z3) {
                                        cq7 messagesController = eq3Var.getMessagesController();
                                        int i7 = eq3Var.b3;
                                        boolean z9 = z4;
                                        messagesController.i3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        eq3Var.getMessagesController().i3(1, -1, 100, z8, null);
                                    }
                                }
                            });
                        }
                        return;
                    }
                    boolean z9 = getMessagesController().Z1.get(this.b3);
                    z4 = !z9;
                    if (z9) {
                        if (getMessagesController().a2.get(this.b3)) {
                            z3 = false;
                            if (z3) {
                            }
                            i2 = dq3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            cn.g3(new Runnable() { // from class: tn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    eq3 eq3Var = eq3.this;
                                    if (z3) {
                                        cq7 messagesController = eq3Var.getMessagesController();
                                        int i7 = eq3Var.b3;
                                        boolean z92 = z4;
                                        messagesController.i3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        eq3Var.getMessagesController().i3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = dq3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    cn.g3(new Runnable() { // from class: tn3
                        @Override // java.lang.Runnable
                        public final void run() {
                            eq3 eq3Var = eq3.this;
                            if (z3) {
                                cq7 messagesController = eq3Var.getMessagesController();
                                int i7 = eq3Var.b3;
                                boolean z92 = z4;
                                messagesController.i3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                eq3Var.getMessagesController().i3(1, -1, 100, z822, null);
                            }
                        }
                    });
                }
            }
        }
        z2 = false;
        z = false;
        if (abs > 0) {
        }
        if (abs == 0) {
        }
        z3 = false;
        z4 = false;
        if (z3) {
        }
        i2 = dq3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        cn.g3(new Runnable() { // from class: tn3
            @Override // java.lang.Runnable
            public final void run() {
                eq3 eq3Var = eq3.this;
                if (z3) {
                    cq7 messagesController = eq3Var.getMessagesController();
                    int i7 = eq3Var.b3;
                    boolean z92 = z4;
                    messagesController.i3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    eq3Var.getMessagesController().i3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void T3() {
        b51 b51Var = new b51(getParentActivity(), this.resourceProvider);
        b51Var.h(R.raw.email_check_inbox, new String[0]);
        b51Var.b.setText(uo6.M0(2131742157, null));
        u51.g(this, b51Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, ip7 ip7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean Q3;
        int i3 = 0;
        int i4 = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
        int K0 = this.i0[0].c.K0();
        if (ip7Var != null) {
            int i5 = ip7Var.j.get(j, TLObject.FLAG_31);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 > i4 || !z2) {
            z3 = true;
        } else {
            c5(true, true);
            P2();
            if (this.W1 != null) {
                for (int i7 = 0; i7 < this.W1.size(); i7++) {
                    if (((TLRPC.Dialog) this.W1.get(i7)).id == j) {
                        i2 = i7;
                        z3 = false;
                        break;
                    }
                }
            }
            z3 = false;
        }
        i2 = -1;
        if (ip7Var != null) {
            LongSparseIntArray longSparseIntArray = ip7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().L3(ip7Var);
            }
            Q3 = true;
        } else {
            Q3 = getMessagesController().Q3(j, z, null, -1L);
        }
        if (Q3) {
            if (z3) {
                if (this.W0 != 10) {
                    I3(false);
                }
                Z4(true, false);
            } else {
                ArrayList v3 = v3(this.currentAccount, this.i0[0].s, this.b3, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= v3.size()) {
                        break;
                    }
                    if (((TLRPC.Dialog) v3.get(i8)).id == j) {
                        i6 = i8;
                        break;
                    }
                    i8++;
                }
            }
        }
        if (z3) {
            return;
        }
        if (i2 >= 0) {
            ArrayList arrayList = this.W1;
            if (arrayList != null && i6 >= 0 && i2 != i6) {
                arrayList.add(i6, (TLRPC.Dialog) arrayList.remove(i2));
                this.i0[0].y.D();
                this.i0[0].b(true);
                dq3 dq3Var = this.i0[0];
                fo3 fo3Var = dq3Var.c;
                if (dq3Var.s == 0 && F3() && this.i0[0].w == 2) {
                    i3 = 1;
                }
                fo3Var.g1(i3, (int) this.R);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                cn.h3(new en3(this, (byte) 26), 200L);
                return;
            }
        }
        c5(false, true);
    }

    public final void U2() {
        getMessagesStorage().getClass();
    }

    public final void U3(int i) {
        yrc G = this.G0.u0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e m0 = mu0.m0(i2, j);
            if (m0 == null) {
                m0 = ProfileActivity.m3(j);
            }
            presentFragment(m0);
            return;
        }
        if (obj instanceof qh7) {
            qh7 qh7Var = (qh7) obj;
            Bundle bundle = new Bundle();
            long E0 = qh7.E0(qh7Var.k);
            TLRPC.Message message = qh7Var.k;
            if (E0 >= 0) {
                bundle.putLong("user_id", qh7.E0(message));
            } else {
                bundle.putLong("chat_id", -qh7.E0(message));
            }
            bundle.putInt("message_id", qh7Var.i1());
            wx1 wx1Var = new wx1(bundle);
            J3(wx1Var, qh7Var);
            presentFragment(wx1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(d7c.X5));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / v28.J2));
        this.O0.setBackground(new BitmapDrawable(createBitmap));
        this.O0.setAlpha(0.0f);
        this.O0.setVisibility(0);
        e3();
    }

    public final void V2() {
        if (this.i0 == null) {
            return;
        }
        int M2 = M2();
        int i = 0;
        while (true) {
            dq3[] dq3VarArr = this.i0;
            if (i >= dq3VarArr.length) {
                return;
            }
            dq3 dq3Var = dq3VarArr[i];
            if (dq3Var != null) {
                aq3 aq3Var = dq3Var.a;
                aq3Var.setPadding(0, aq3Var.j3, 0, M2);
            }
            i++;
        }
    }

    public final void V3(int i) {
        Object obj;
        gea geaVar = this.G0.u0;
        if (i < geaVar.d0 || i >= geaVar.e0) {
            obj = Boolean.FALSE;
        } else {
            yrc G = geaVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = uo6.M0(2131754133, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.a0(null, null, 2131754132, "\"" + lvc.r(user) + "\"");
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            alertDialog$Builder.j(uo6.M0(2131745885, null), new jb2((Object) this, (Object) user, (byte) 25));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        dq3[] dq3VarArr = this.i0;
        if (dq3VarArr != null && !this.X1) {
            for (dq3 dq3Var : dq3VarArr) {
                if (dq3Var.getVisibility() == 0) {
                    if (z) {
                        do3 do3Var = dq3Var.y;
                        do3Var.D();
                        do3Var.A = true;
                    }
                    dq3Var.b(z);
                    T2(dq3Var);
                }
            }
        }
        sp3 sp3Var = this.D0;
        if (sp3Var == null || sp3Var.getVisibility() != 0) {
            return;
        }
        this.D0.d();
    }

    public final void W2() {
        de2 de2Var = this.D1;
        if (de2Var != null) {
            de2Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + cn.M(9.0f) + cn.M(7.0f));
        }
    }

    public final void W3(dq3 dq3Var, View view, int i) {
        int i2;
        if (view instanceof rh5) {
            return;
        }
        boolean z = view instanceof am3;
        if (z) {
            am3 am3Var = (am3) view;
            if (am3Var.q2) {
                q5(am3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, dq3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof w3c)) {
            dq3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = yw2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            fp5 fp5Var = new fp5(m);
            fp5Var.a0 = new go3(this);
            presentFragment(fp5Var);
            return;
        }
        if ((view instanceof dr3) && ((i2 = dq3Var.s) == 7 || i2 == 8)) {
            nq3 nq3Var = (nq3) dq3Var.d.Q.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (nq3Var == null || nq3Var.a != 17) ? null : nq3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                ip7 ip7Var = getMessagesController().Q[dq3Var.s - 7];
                if (ip7Var != null) {
                    int i5 = ip7Var.a;
                    lw4 lw4Var = new lw4(this, false);
                    lw4Var.S1 = -1;
                    lw4Var.W1 = "";
                    lw4Var.X1 = new ArrayList();
                    lw4Var.Z1 = "";
                    lw4Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    lw4Var.c2 = arrayList;
                    lw4Var.t2 = -1;
                    lw4Var.w2 = -5;
                    lw4Var.S1 = i5;
                    lw4Var.U1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    lw4Var.a2 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((ip7) arrayList2.get(i4)).a == i5) {
                                lw4Var.W1 = ((ip7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    lw4Var.W0();
                    showDialog(lw4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.E() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((am3) view).b2;
            cn.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, dq3Var.d);
    }

    public final void W4(dq3 dq3Var) {
        int i;
        if (dq3Var.getVisibility() != 0) {
            return;
        }
        int i2 = dq3Var.d.w;
        if (dq3Var.s == 0 && F3() && dq3Var.a.getChildCount() == 0 && dq3Var.w == 2) {
            ((bi6) dq3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        dq3Var.d.getClass();
        dq3Var.d.Q();
        int b = dq3Var.d.b();
        if (b == 1 && i2 == 1 && dq3Var.d.d(0) == 5) {
            dq3Var.b(true);
        } else {
            dq3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                dq3Var.H.b(i2);
            }
        }
        try {
            dq3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? dq3Var.x : null);
        } catch (Exception e) {
            rk4.g(e, true);
        }
        T2(dq3Var);
    }

    public final void X2() {
        dq3 dq3Var;
        float w3 = w3(true);
        sp3 sp3Var = this.D0;
        if (sp3Var != null) {
            boolean z = sp3Var.getAlpha() != w3;
            float V1 = cn.V1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(V1);
            this.D0.setScaleY(V1);
            this.D0.setVisibility(w3 > 0.0f ? 0 : 8);
            if (z && (dq3Var = this.i0[0]) != null) {
                dq3Var.a.requestLayout();
            }
        }
        w5();
    }

    public final void X3() {
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.W0 != 10) {
            if (cq7.w1(this.currentAccount).B2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(yw2.m("destroyAfterSelect", true)));
                return;
            }
        }
        if (this.H2 != null) {
            ArrayList arrayList = this.N2;
            if (arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                arrayList2.add(ps7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.H2.t(this, arrayList2, null, false, this.O2, this.P2, this.Q2, null);
        }
    }

    public final void X4() {
        boolean z;
        if (this.R == 0.0f || (z = this.O)) {
            return;
        }
        float f = z ? -y3() : 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.L3, f));
        animatorSet.setInterpolator(k93.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Y2() {
        float f = this.n.e;
        float V1 = cn.V1(0.2f, 1.0f, f);
        oo3 oo3Var = this.H1;
        if (oo3Var != null) {
            oo3Var.setScaleX(V1);
            this.H1.setScaleY(V1);
            this.H1.setAlpha(f);
            this.H1.setVisibility(f > 0.0f ? 0 : 8);
        }
        de2 de2Var = this.D1;
        if (de2Var != null) {
            de2Var.setAlpha(f);
            this.D1.setVisibility(f > 0.0f ? 0 : 8);
            this.D1.getFadeView().setAlpha(f);
            this.D1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void Y3() {
        cq7.w1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y4(int i) {
        vo4 vo4Var;
        sp3 sp3Var = this.D0;
        if (sp3Var == null) {
            A5(true, true);
            sp3Var = this.D0;
            if (sp3Var == null) {
                return;
            }
        }
        int tabsCount = sp3Var.getTabsCount() - 1;
        ArrayList V0 = getMessagesController().V0();
        int i2 = 0;
        while (true) {
            if (i2 >= V0.size()) {
                break;
            }
            if (((ip7) V0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        sp3 sp3Var2 = this.D0;
        if (tabsCount < 0) {
            sp3Var2.getClass();
        } else if (tabsCount < sp3Var2.getTabsCount()) {
            vo4Var = (vo4) sp3Var2.h.get(tabsCount);
            if (vo4Var != null) {
                sp3 sp3Var3 = this.D0;
                ArrayList arrayList = sp3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                sp3Var3.i((vo4) y50.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            dq3[] dq3VarArr = this.i0;
            if (dq3VarArr == null || dq3VarArr.length <= 0 || dq3VarArr[0].h != vo4Var.a) {
                this.D0.i(vo4Var, tabsCount);
                return;
            }
            return;
        }
        vo4Var = null;
        if (vo4Var != null) {
        }
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float A3 = 1.0f - A3();
        uy4.d(this.actionBar.getBackButton(), Math.max(this.z3, f * A3 * (1.0f - this.c.e)));
    }

    public final /* synthetic */ void Z3(ef[] efVarArr) {
        xt2.e(efVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        wo3 wo3Var = this.K3;
        if (wo3Var == null || !wo3Var.c()) {
            int i = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
            int i2 = (!this.O || z2 || this.I0.g()) ? 0 : -cn.M(81.0f);
            dq3[] dq3VarArr = this.i0;
            if (!z) {
                dq3VarArr[0].c.g1(i, i2);
                X4();
            } else {
                c97 c97Var = dq3VarArr[0].r;
                c97Var.b = 1;
                c97Var.d(i, i2, false, false);
                X4();
            }
        }
    }

    public final void a3() {
        uy4.d(this.k0, bxb.C(this.m0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(ef efVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLMethod_messages_checkHistoryImportPeer tLMethod_messages_checkHistoryImportPeer) {
        try {
            efVar.dismiss();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (tLObject == null) {
            el.c0(this.currentAccount, tL_error, this, tLMethod_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(v28.x1, Long.valueOf(j), tLMethod_messages_checkHistoryImportPeer, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
        jv jvVar = new jv((Object) this, j, (byte) 14);
        Pattern pattern = el.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = yuc.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            f8c.X(textView, d7c.d5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((uo6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            le0 le0Var = new le0((z6c) null);
            le0Var.s(cn.M(12.0f));
            yg0 yg0Var = new yg0(parentActivity);
            yg0Var.setRoundRadius(cn.M(20.0f));
            frameLayout.addView(yg0Var, eff.d(40, 40.0f, (uo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            pl4.w(textView2, d7c.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((uo6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(uo6.M0(2131748887, null));
            boolean z = uo6.a0;
            frameLayout.addView(textView2, eff.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, eff.d(-2, -2.0f, (uo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                le0Var.p(chat);
                yg0Var.g(chat, le0Var);
            } else if (lvc.B(user)) {
                le0Var.p = 0.8f;
                le0Var.f(12);
                yg0Var.m(null, null, le0Var, user);
            } else if (user.id == e2) {
                le0Var.p = 0.8f;
                le0Var.f(1);
                yg0Var.m(null, null, le0Var, user);
            } else {
                le0Var.p = 1.0f;
                le0Var.q(user);
                yg0Var.g(user, le0Var);
            }
            textView.setText(cn.W2(str));
            alertDialog$Builder.j(uo6.M0(2131748907, null), new l0(jvVar, (byte) 12));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void a5(String str, boolean z) {
        s5(true, false, true, false);
        xda xdaVar = this.c0;
        if (xdaVar != null) {
            xdaVar.b(true);
        }
        rp3 rp3Var = this.b0;
        if (rp3Var != null) {
            rp3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.Rk));
        hashSet.add(Integer.valueOf(d7c.Qk));
        hashSet.add(Integer.valueOf(d7c.Vk));
        hashSet.add(Integer.valueOf(d7c.Uk));
        hashSet.add(Integer.valueOf(d7c.Tk));
        hashSet.add(Integer.valueOf(d7c.Sk));
        hashSet.add(Integer.valueOf(d7c.Li));
        hashSet.add(Integer.valueOf(d7c.a8));
        hashSet.add(Integer.valueOf(d7c.He));
        hashSet.add(Integer.valueOf(d7c.Bj));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.Ge));
        hashSet.add(Integer.valueOf(d7c.Fe));
        hashSet.add(Integer.valueOf(d7c.Ee));
        hashSet.add(Integer.valueOf(d7c.De));
        hashSet.add(Integer.valueOf(d7c.qj));
        hashSet.add(Integer.valueOf(d7c.oj));
        hashSet.add(Integer.valueOf(d7c.pj));
        hashSet.add(Integer.valueOf(d7c.N8));
        hashSet.add(Integer.valueOf(d7c.Z8));
        hashSet.add(Integer.valueOf(d7c.Q8));
        hashSet.add(Integer.valueOf(d7c.P8));
        hashSet.add(Integer.valueOf(d7c.O8));
        hashSet.add(Integer.valueOf(d7c.M9));
        hashSet.add(Integer.valueOf(d7c.L9));
        hashSet.add(Integer.valueOf(d7c.a9));
        hashSet.add(Integer.valueOf(d7c.g9));
        hashSet.add(Integer.valueOf(d7c.Rl));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.Y8));
        hashSet.add(Integer.valueOf(d7c.X8));
        hashSet.add(Integer.valueOf(d7c.W8));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.G7));
        hashSet.add(Integer.valueOf(d7c.H7));
        hashSet.add(Integer.valueOf(d7c.b9));
        hashSet.add(Integer.valueOf(d7c.h9));
        hashSet.add(Integer.valueOf(d7c.f9));
        hashSet.add(Integer.valueOf(d7c.S8));
        hashSet.add(Integer.valueOf(d7c.i9));
        hashSet.add(Integer.valueOf(d7c.d9));
        hashSet.add(Integer.valueOf(d7c.e9));
        hashSet.add(Integer.valueOf(d7c.F7));
        hashSet.add(Integer.valueOf(d7c.V7));
        hashSet.add(Integer.valueOf(d7c.U7));
        hashSet.add(Integer.valueOf(d7c.T7));
        hashSet.add(Integer.valueOf(d7c.S7));
        hashSet.add(Integer.valueOf(d7c.R7));
        hashSet.add(Integer.valueOf(d7c.Q7));
        hashSet.add(Integer.valueOf(d7c.P7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.E7));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.j6));
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.e7));
        hashSet.add(Integer.valueOf(d7c.ik));
        hashSet.add(Integer.valueOf(d7c.T5));
        hashSet.add(Integer.valueOf(d7c.v9));
        hashSet.add(Integer.valueOf(d7c.t9));
        hashSet.add(Integer.valueOf(d7c.u9));
        hashSet.add(Integer.valueOf(d7c.s9));
        hashSet.add(Integer.valueOf(d7c.r9));
        hashSet.add(Integer.valueOf(d7c.q9));
        hashSet.add(Integer.valueOf(d7c.p9));
        hashSet.add(Integer.valueOf(d7c.o9));
        hashSet.add(Integer.valueOf(d7c.n9));
        hashSet.add(Integer.valueOf(d7c.m9));
        hashSet.add(Integer.valueOf(d7c.l9));
        hashSet.add(Integer.valueOf(d7c.k9));
        hashSet.add(Integer.valueOf(d7c.j9));
        hashSet.add(Integer.valueOf(d7c.c9));
        hashSet.add(Integer.valueOf(d7c.T8));
        hashSet.add(Integer.valueOf(d7c.R8));
        hashSet.add(Integer.valueOf(d7c.V8));
        hashSet.add(Integer.valueOf(d7c.U8));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.O9));
        hashSet.add(Integer.valueOf(d7c.N9));
        hashSet.add(Integer.valueOf(d7c.qi));
        hashSet.add(Integer.valueOf(d7c.C5));
        hashSet.add(Integer.valueOf(d7c.y8));
        hashSet.add(Integer.valueOf(d7c.A8));
    }

    public final void b3() {
        uy4.d(this.j0, bxb.C(xwa.q.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void b4(float f, ValueAnimator valueAnimator) {
        this.i0[0].setTranslationY((1.0f - this.z3) * f);
        this.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.z3);
            }
        }
        h3();
        Z2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void b5(float f) {
        this.g0 = f;
        for (dq3 dq3Var : this.i0) {
            aq3 aq3Var = dq3Var.a;
            for (int i = 0; i < aq3Var.getChildCount(); i++) {
                View childAt = aq3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= dq3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void c3() {
        uy4.d(this.n0, bxb.C(this.W0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        to3 to3Var = this.I0;
        if (to3Var != null) {
            to3Var.invalidate();
        }
    }

    public final /* synthetic */ void c4() {
        if (this.i0 == null) {
            return;
        }
        if (this.X1 || this.isPaused) {
            this.V3 = true;
            return;
        }
        this.V3 = false;
        getMessagesController().n5(null);
        V4(false);
    }

    public final void c5(boolean z, boolean z2) {
        if (this.i0 == null || this.X1 == z) {
            return;
        }
        byte b = 0;
        if (z) {
            this.W1 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
        } else {
            this.W1 = null;
        }
        this.X1 = z;
        dq3 dq3Var = this.i0[0];
        dq3Var.d.K = z;
        if (z || !z2) {
            return;
        }
        boolean g0 = dq3Var.a.g0();
        dq3[] dq3VarArr = this.i0;
        if (g0) {
            dq3VarArr[0].a.post(new en3(this, b));
        } else {
            dq3VarArr[0].d.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        sp3 sp3Var;
        if (this.K3.c()) {
            return false;
        }
        return this.W0 != 3 || (sp3Var = this.D0) == null || sp3Var.getVisibility() != 0 || this.D0.O <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.K3.c()) {
            return super.closeLastFragment();
        }
        this.K3.a();
        lp3 lp3Var = this.G0;
        if (lp3Var == null) {
            return true;
        }
        lp3Var.S();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final org.telegram.ui.ActionBar.a createActionBar(Context context) {
        p40 p40Var = new p40(this, context, this.resourceProvider, (byte) 1);
        p40Var.setAllowOverlayTitle(true);
        p40Var.K0 = true;
        if (p40Var.J0 == null) {
            b6 b6Var = new b6(p40Var.getContext(), (byte) 0);
            p40Var.J0 = b6Var;
            p40Var.addView(b6Var);
        }
        f8c.l(p40Var, 3, d7c.n8, getResourceProvider());
        f8c.a(p40Var, d7c.t8, getResourceProvider(), true);
        f8c.l(p40Var, 1, d7c.p8, getResourceProvider());
        f8c.b(p40Var, d7c.s8, getResourceProvider(), true);
        if (p40Var.D1 == null) {
            c6 c6Var = new c6(p40Var, p40Var.getContext(), p40Var.N0, p40Var.S0);
            p40Var.D1 = c6Var;
            c6Var.setClipChildren(false);
            p40Var.addView(p40Var.D1);
        }
        p40Var.getAdditionalSubTitleOverlayContainer().setTranslationX(cn.M(4.0f));
        p40Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-cn.M(3.0f));
        if (!this.inPreviewMode && (!cn.S1() || this.b3 == 0 || N3())) {
            return p40Var;
        }
        p40Var.setOccupyStatusBar(false);
        return p40Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c27  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c50  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c92  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ca8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0cd1  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d8a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0de8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e2f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0da4  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c58  */
    /* JADX WARN: Type inference failed for: r0v181, types: [aq3, un9] */
    /* JADX WARN: Type inference failed for: r0v28, types: [de2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r3v18, types: [n7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v284, types: [android.view.ViewGroup, t7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v23, types: [jo0] */
    /* JADX WARN: Type inference failed for: r6v10, types: [aq3, un9] */
    /* JADX WARN: Type inference failed for: r6v11, types: [aq3, un9] */
    /* JADX WARN: Type inference failed for: r6v12, types: [androidx.recyclerview.widget.RecyclerView, aq3] */
    /* JADX WARN: Type inference failed for: r9v38, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        byte b;
        float f;
        float f2;
        wx1 wx1Var;
        sp3 sp3Var;
        rp3 rp3Var;
        rp3 rp3Var2;
        hq3 hq3Var;
        yp3 yp3Var;
        int i;
        TLRPC.UserProfilePhoto userProfilePhoto;
        ?? r9;
        Context context2 = context;
        ?? r11 = 0;
        ?? r112 = 0;
        ?? r113 = 0;
        this.o2 = false;
        this.p2 = false;
        this.Z = false;
        this.a1 = null;
        this.D0 = null;
        ArrayList arrayList = this.N2;
        arrayList.clear();
        this.q3 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        byte b2 = 1;
        cn.g3(new zi1(context2, b2));
        this.S1 = null;
        this.Q1 = null;
        this.R1 = null;
        this.V1 = null;
        this.O1 = null;
        s6 z = this.actionBar.z();
        z.setTranslationX(-cn.M(5.0f));
        t7 a = z.a(0, R.drawable.outline_header_search);
        a.N();
        this.n0 = a;
        a.setOnClickListener(new jn3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.W0 == 2 || (N3() && v3(this.currentAccount, this.W0, this.b3, false).isEmpty())) {
            this.n0.setVisibility(8);
        }
        this.n0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.q2 && this.s2 == null && this.b3 == 0 && this.d3 == 0) {
            int i2 = d7c.n8;
            int themedColor = getThemedColor(i2);
            int i3 = d7c.p8;
            t7 t7Var = new t7(context2, themedColor, getThemedColor(i3));
            this.q0 = t7Var;
            t7Var.setText(uo6.L0(2131751277).toUpperCase());
            if (this.q0.getTextView() != null) {
                f8c.X(this.q0.getTextView(), i3, getResourceProvider());
            }
            t7 t7Var2 = this.q0;
            f8c.R(t7Var2, t7Var2.getBackground(), null, f8c.M(i2), getResourceProvider());
            this.actionBar.addView(this.q0, eff.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.q0.setOnClickListener(new jn3(this, b4));
            this.q0.setAlpha(0.0f);
            this.q0.setVisibility(8);
            this.r0 = new vd9(context2);
            c8 c8Var = new c8(this.resourceProvider, context2, false, true);
            this.s0 = c8Var;
            c8Var.setItemHeight(56);
            this.s0.k(uo6.L0(2131748244), 0, this.r0);
            this.s0.setContentDescription(uo6.L0(2131746165));
            t7 a2 = z.a(1, R.drawable.outline_header_lock_24);
            this.j0 = a2;
            a2.setContentDescription(uo6.L0(2131754808));
            ?? c = z.c(3, new ColorDrawable(0));
            this.k0 = c;
            jx3 jx3Var = new jx3(context2, this.currentAccount);
            this.l0 = jx3Var;
            c.addView(jx3Var);
            this.k0.setContentDescription(uo6.L0(2131751266));
            this.k0.setVisibility(8);
            E5(false, false);
        }
        rp3 rp3Var3 = new rp3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.b0 = rp3Var3;
        rp3Var3.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        if (this.W0 == 0) {
            t7 a3 = z.a(-47, R.drawable.avd_speed);
            this.p0 = a3;
            cn.F2(a3);
            this.p0.setOnClickListener(new jn3(this, b3));
            this.b0.a(this.p0);
            this.b0.updateColors();
        }
        byte b6 = 5;
        this.b0.setCloseButtonOnClickListener(new pn3(this, b6));
        this.b0.r.setOnFocusChangeListener(new pv0(this, b6));
        ?? r3 = this.b0.r;
        byte b7 = 10;
        xda xdaVar = new xda(r3, new j40(this, b7));
        this.c0 = xdaVar;
        r3.addTextChangedListener(xdaVar);
        this.b0.setSearchFiltersListener(new ip3(this));
        this.c0.a();
        if (this.W0 == 0) {
            t7 a4 = z.a(4, R.drawable.ic_ab_other);
            this.o0 = a4;
            a4.setContentDescription(uo6.L0(2131754834));
            this.o0.setOnClickListener(new jn3(this, (byte) 9));
            this.o0.setOnLongClickListener(new on3(this, b5));
        }
        this.n0.setSearchFieldHint(uo6.L0(2131745398));
        this.n0.setContentDescription(uo6.L0(2131745398));
        if (this.q2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.W0;
            if (i4 == 16) {
                this.actionBar.setTitle(uo6.L0(2131753055));
            } else if (this.R0) {
                this.actionBar.setTitle(uo6.L0(2131745814));
            } else if (this.S0) {
                this.actionBar.setTitle(uo6.L0(2131745993));
            } else if (i4 == 3 && this.k2 == null) {
                this.actionBar.setTitle(uo6.L0(2131750493));
            } else if (i4 == 10) {
                this.actionBar.setTitle(uo6.L0(2131745224));
            } else if (i4 == 14) {
                boolean z2 = this.F2;
                if (!z2 || this.E2 || this.A2 || this.D2) {
                    boolean z3 = this.E2;
                    if (!z3 || z2 || this.A2 || this.D2) {
                        boolean z4 = this.A2;
                        if (z4 && !z3 && !z2 && !this.D2) {
                            this.actionBar.setTitle(uo6.L0(2131752048));
                        } else if (!this.D2 || z3 || z2 || z4) {
                            this.actionBar.setTitle(uo6.L0(2131745225));
                        } else {
                            this.actionBar.setTitle(uo6.L0(2131752058));
                        }
                    } else {
                        this.actionBar.setTitle(uo6.L0(2131752033));
                    }
                } else {
                    this.actionBar.setTitle(uo6.L0(2131752060));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.K;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        org.telegram.ui.ActionBar.a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(uo6.L0(2131752060));
                        } else {
                            aVar.setTitle(uo6.L0(2131752033));
                        }
                    } else {
                        this.actionBar.setTitle(uo6.L0(2131752033));
                    }
                } else {
                    boolean z5 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                    if (z5) {
                        aVar2.setTitle(uo6.L0(2131752058));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(uo6.L0(2131752048));
                    } else {
                        aVar2.setTitle(uo6.L0(2131745225));
                    }
                }
            }
            f8c.h(d7c.X5, getResourceProvider(), this.actionBar);
        } else {
            if (this.s2 != null || this.b3 != 0 || this.d3 != 0) {
                ?? r4 = this.actionBar;
                ag0 ag0Var = new ag0(false);
                this.j1 = ag0Var;
                r4.setBackButtonDrawable(ag0Var);
            }
            if (this.b3 != 0) {
                this.actionBar.setTitle(uo6.L0(2131754089));
            } else if (this.d3 != 0) {
                this.actionBar.setTitle(im3.l(this.e3));
                this.actionBar.setAdditionalTextLeft(cn.M(28.0f));
                this.h3 = new le0(this.e3);
                yg0 yg0Var = new yg0(getContext());
                this.g3 = yg0Var;
                yg0Var.setRoundRadius(cn.M(11.0f));
                this.g3.g(this.e3, this.h3);
                this.actionBar.addView(this.g3, eff.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                pn pnVar = new pn(cn.M(26.0f), null);
                this.I3 = pnVar;
                pnVar.a = true;
                Drawable e = y50.e(context2, R.drawable.telegram_logo_2);
                this.H3 = e;
                e.setBounds(0, cn.M(2.0f), this.H3.getIntrinsicWidth(), this.H3.getIntrinsicHeight() + cn.M(2.0f));
                Drawable drawable = this.H3;
                int themedColor2 = getThemedColor(d7c.Pl);
                this.G4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.H3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.R(spannableStringBuilder, this.I3);
                J5(yuc.h(this.currentAccount).f(), false);
            }
            if (this.b3 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new pn3(this, (byte) 6));
        int i5 = this.W0;
        if (((i5 == 0 && !this.q2) || i5 == 3) && this.b3 == 0 && this.d3 == 0 && TextUtils.isEmpty(this.s2)) {
            sp3 sp3Var2 = new sp3(this, context2, this.resourceProvider);
            this.D0 = sp3Var2;
            sp3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.D0.setDelegate(new vp3(this, context2));
        }
        int i6 = 17;
        if (this.w2 && yuc.c() > 1) {
            this.I1 = z.f(11, 0, cn.M(56.0f));
            le0 le0Var = new le0();
            le0Var.s(cn.M(12.0f));
            yg0 yg0Var2 = new yg0(context2);
            yg0Var2.setRoundRadius(cn.M(18.0f));
            this.I1.addView(yg0Var2, eff.e(36, 36, 17));
            this.I1.setOnClickListener(new jn3(this, b7));
            this.I1.setOnLongClickListener(new on3(this, (byte) 2));
            TLRPC.User f3 = getUserConfig().f();
            le0Var.q(f3);
            ImageReceiver imageReceiver = yg0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            yg0Var2.k(tz5.m(i7, 1, f3), "50_50", tz5.n(f3), "50_50", (f3 == null || (userProfilePhoto = f3.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? le0Var : r9, f3);
        }
        byte b8 = 13;
        this.actionBar.setActionBarMenuOnItemClick(new zk2(this, b8));
        xp3 xp3Var = new xp3(this, context2);
        this.fragmentView = xp3Var;
        this.C4 = new wn3(this, xp3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.b3 == 0 && this.d3 == 0 && (((i = this.W0) == 0 && !this.q2) || i == 3)) ? 2 : 1;
        this.i0 = new dq3[i8];
        int i9 = 0;
        while (i9 < i8) {
            dq3 dq3Var = new dq3(this, context2);
            xp3Var.addView(dq3Var, eff.c(-1.0f, -1));
            dq3Var.s = this.W0;
            this.i0[i9] = dq3Var;
            nt4 nt4Var = new nt4(context2);
            dq3Var.x = nt4Var;
            nt4Var.setViewType(7);
            dq3Var.x.setVisibility(b3);
            dq3Var.addView(dq3Var.x, eff.e(-2, -2, i6));
            aq3 aq3Var = new aq3(this, context2, dq3Var);
            dq3Var.a = aq3Var;
            this.glassEngine.b(aq3Var);
            aq3 aq3Var2 = dq3Var.a;
            dq3Var.b = new lr(aq3Var2, b8);
            aq3Var2.setAllowStopHeaveOperations(true);
            dq3Var.a.setAccessibilityEnabled(r11);
            dq3Var.a.x1(r11, true);
            dq3Var.a.setClipToPadding(r11);
            dq3Var.a.setPivotY(0.0f);
            if (this.W0 == 15) {
                f8c.h(d7c.U6, getResourceProvider(), dq3Var.a);
            }
            dq3Var.y = new do3(dq3Var.a, dq3Var);
            dq3Var.a.setVerticalScrollBarEnabled(true);
            dq3Var.a.setInstantClick(true);
            fo3 fo3Var = new fo3(this, dq3Var);
            dq3Var.c = fo3Var;
            fo3Var.i1(1);
            dq3Var.a.setLayoutManager(dq3Var.c);
            dq3Var.a.setVerticalScrollbarPosition(uo6.a0 ? 1 : 2);
            dq3Var.addView(dq3Var.a, eff.c(-1.0f, -1));
            dq3Var.a.setOnItemClickListener(new jb2((Object) this, (Object) dq3Var, (byte) 26));
            dq3Var.a.setOnItemLongClickListener(new la7(this, dq3Var, r11, (byte) 25));
            dq3Var.f = new cq3(this, dq3Var);
            dq3Var.H = new zm9(dq3Var.a, r11);
            j76 j76Var = new j76(dq3Var.f);
            dq3Var.e = j76Var;
            j76Var.h(dq3Var.a);
            dq3Var.a.setOnScrollListener(new ho3(this, dq3Var));
            dq3Var.w = xwa.m1 ? (byte) 2 : r11;
            if (dq3Var.n == null && this.b3 == 0 && this.d3 == 0) {
                dq3Var.n = new io3(uo6.L0(2131754715), uo6.L0(2131754717), dq3Var);
                boolean F3 = F3();
                io3 io3Var = dq3Var.n;
                if (F3) {
                    io3Var.g();
                } else {
                    io3Var.b();
                }
                dq3Var.n.X = dq3Var.w != 0 ? true : r11;
            }
            xp3 xp3Var2 = xp3Var;
            int i10 = i9;
            byte b9 = 12;
            int i11 = i8;
            jo3 jo3Var = new jo3(this, this, context, dq3Var.s, this.b3, this.q2, arrayList, this.currentAccount, this.K, dq3Var);
            context2 = context;
            dq3Var.d = jo3Var;
            jo3Var.O = dq3Var.a;
            jo3Var.U = this.y2;
            if (dq3Var.s == 3) {
                jo3Var.n = getMessagesController().q5() && (yp3Var = this.H2) != null && yp3Var.J();
            }
            if (cn.S1()) {
                long j = this.u2.a;
                if (j != 0) {
                    dq3Var.d.s = j;
                }
            }
            jo3 jo3Var2 = dq3Var.d;
            jo3Var2.P = dq3Var.n;
            dq3Var.a.setAdapter(jo3Var2);
            dq3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? dq3Var.x : null);
            c97 c97Var = new c97(dq3Var.a, dq3Var.c);
            dq3Var.r = c97Var;
            c97Var.c = true;
            c97Var.d = true;
            c97Var.h = new kn3(this, b9);
            if (i10 != 0) {
                this.i0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            xp3Var = xp3Var2;
            i8 = i11;
            i6 = 17;
            b8 = 13;
            r11 = 0;
            b3 = 8;
        }
        xp3 xp3Var3 = xp3Var;
        byte b10 = 3;
        gq3 gq3Var = new gq3(context2);
        this.P1 = gq3Var;
        int i12 = d7c.X5;
        gq3Var.setColor(d7c.t0(i12));
        xp3Var3.addView(this.P1, eff.e(-1, 100, 48));
        this.F0 = xp3Var3.getChildCount();
        kda kdaVar = new kda((Activity) getContext());
        this.d0 = kdaVar;
        xp3Var3.addView(kdaVar, eff.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        kda kdaVar2 = this.d0;
        mo0 o = che.o(this.resourceProvider);
        ?? r5 = this.A4;
        ho0 b11 = r5.b(kdaVar2, o);
        k09.s(b11, cn.M(18.0f), 6.666f);
        this.d0.setPadding(0, cn.M(7.0f), 0, cn.M(7.0f));
        this.d0.setBlurredBackground(b11);
        nq4 nq4Var = new nq4(getParentActivity(), null);
        this.f0 = nq4Var;
        nq4Var.setPadding(0, cn.M(3.0f), 0, cn.M(3.0f));
        nq4 nq4Var2 = this.f0;
        nq4Var2.l3 = false;
        nq4Var2.setOnItemClickListener(new ln3(this, b2));
        this.d0.addView(this.f0, eff.e(-1, -1, 48));
        uy4 uy4Var = new uy4(this.resourceProvider, context2, true);
        this.y0 = uy4Var;
        uy4Var.setContentDescription(uo6.L0(2131744008));
        this.y0.setImageResource(R.drawable.outline_fab_story_24);
        this.y0.setOnClickListener(new jn3(this, (byte) 19));
        xp3Var3.addView(this.y0, uy4.c());
        uy4 uy4Var2 = new uy4(context2, this.resourceProvider);
        this.x0 = uy4Var2;
        xp3Var3.addView(uy4Var2, uy4.b());
        this.x0.setOnClickListener(new jn3(this, (byte) 28));
        if (!N3() && this.W0 == 0 && cq7.w1(this.currentAccount).d4.getBoolean("storyhint", true)) {
            ss5 ss5Var = new ss5(context2, 2);
            ss5Var.s(8.0f);
            ss5Var.d = 8000L;
            ss5Var.j(true);
            ss5Var.h = cn.M(165.0f);
            ss5Var.r(true);
            ss5Var.v(cn.K2(uo6.L0(2131744165), uub.l(context2), "%s"));
            ss5Var.p(1.0f, -40.0f);
            ss5Var.i(getThemedColor(d7c.oj));
            ss5Var.u0 = new pn3(this, (byte) 13);
            this.t0 = ss5Var;
            xp3Var3.addView(ss5Var, eff.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        }
        K5();
        this.e0 = null;
        if (this.q2 || this.W0 != 0) {
            b = 4;
            f = 72.0f;
            if (this.W0 == 3 || l3()) {
                de2 de2Var = new de2(context2);
                this.D1 = de2Var;
                de2Var.setClipChildren(false);
                ?? r0 = this.D1;
                qpd qpdVar = this.w;
                r0.setWindowInsetsProvider(qpdVar);
                de2 de2Var2 = this.D1;
                de2Var2.setInputIslandBubbleDrawable(r5.b(de2Var2, che.o(this.resourceProvider)));
                de2 de2Var3 = this.D1;
                de2Var3.setUnderKeyboardBackgroundDrawable(this.y4.b(de2Var3, che.o(this.resourceProvider)));
                qo0 qo0Var = new qo0(this.B4.b(this.D1, null));
                if (!xwa.f() || ml6.e(262144)) {
                    qo0Var.b(cn.M(72.0f), true);
                }
                this.D1.setBackgroundWithFadeDrawable(qo0Var);
                FrameLayout inputIslandBubbleContainer = this.D1.getInputIslandBubbleContainer();
                this.E1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.F1 = this.D1.getInAppKeyboardBubbleContainer();
                mo3 mo3Var = this.G1;
                if (mo3Var != null) {
                    mo3Var.m1();
                }
                mo3 mo3Var2 = new mo3(this, getParentActivity(), xp3Var3);
                this.G1 = mo3Var2;
                mo3Var2.setInAppInsetsController(qpdVar);
                this.G1.l6 = false;
                xp3Var3.setClipChildren(false);
                xp3Var3.setClipToPadding(false);
                mo3 mo3Var3 = this.G1;
                mo3Var3.getClass();
                mo3Var3.a3 = !cn.E && ((wx1Var = mo3Var3.H3) == null || !wx1Var.isInBubbleMode());
                this.G1.M1(false, false, false);
                this.G1.X1(true, false);
                this.G1.r2.setPadding(0, cn.M(1.0f), cn.M(20.0f), 0);
                f2 = 0.0f;
                this.G1.getSendButton().setAlpha(0.0f);
                this.G1.setViewParentForEmoji(this.F1);
                this.E1.addView(this.G1, eff.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                xp3Var3.addView(this.D1.getFadeView(), eff.c(-1.0f, -1));
                xp3Var3.addView(this.D1, eff.c(-1.0f, -1));
                if (G3() || this.J2 != null || this.K2 != null) {
                    K2(this.e4);
                    this.e4 = null;
                }
                this.G1.setDelegate(new no3(this));
                oo3 oo3Var = new oo3(this, context2, this.resourceProvider);
                this.H1 = oo3Var;
                int M = cn.M(52.0f);
                int M2 = cn.M(38.0f);
                oo3Var.O = M;
                oo3Var.P = M2;
                oo3 oo3Var2 = this.H1;
                float M3 = cn.M(7.0f);
                float M4 = cn.M(8.0f);
                oo3Var2.S = M3;
                oo3Var2.T = M4;
                oo3 oo3Var3 = this.H1;
                oo3Var3.w0 = true;
                xp3Var3.addView(oo3Var3, eff.e(v28.u1, 50, 85));
                this.H1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.H1.setOnClickListener(new jn3(this, b));
                this.H1.setOnLongClickListener(new on3(this, (byte) 0));
                this.H1.setVisibility(8);
                this.H1.setScaleX(0.2f);
                this.H1.setScaleY(0.2f);
                this.H1.setAlpha(0.0f);
                hd9.o(this.J1, cn.M(12.0f));
                sp3Var = this.D0;
                if (sp3Var != null) {
                    ho0 b12 = r5.b(sp3Var, che.s(this.resourceProvider));
                    k09.s(b12, cn.M(18.0f), 6.666f);
                    this.D0.setPadding(0, cn.M(7.0f), 0, cn.M(7.0f));
                    this.D0.setBlurredBackground(b12);
                    this.D0.l(new pn3(this, (byte) 2), new pn3(this, b));
                    xp3Var3.addView(this.D0, eff.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                rp3Var = this.b0;
                if (rp3Var != null) {
                    rp3Var.setupBlurredBackground(r5.b(rp3Var, che.o(this.resourceProvider)));
                }
                to3 to3Var = new to3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
                this.I0 = to3Var;
                to3Var.setActionBar(this.actionBar);
                this.I0.setMenuItemsOffset(!N3() ? cn.M(68.0f) : cn.O(16.66f));
                to3 to3Var2 = this.I0;
                to3Var2.p0 = false;
                to3Var2.setVisibility(8);
                this.Q = false;
                this.P = false;
                this.O = false;
                if (this.q2 && this.W0 == 3) {
                    cq7.w1(this.currentAccount).M1();
                }
                xp3Var3.addView(this.actionBar, eff.c(-2.0f, -1));
                if (!this.q2) {
                    ap apVar = new ap(context2);
                    this.J3 = apVar;
                    xp3Var3.addView(apVar, eff.e(20, 20, 51));
                }
                rp3Var2 = this.b0;
                if (rp3Var2 != null) {
                    xp3Var3.addView(rp3Var2, eff.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.B0 = xp3Var3.getChildCount();
                UndoView[] undoViewArr = this.C0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.a0) {
                    this.actionBar.getTitlesContainer().setTranslationX(cn.M(4.0f));
                    f8c.d(this.actionBar, d7c.Pl, getResourceProvider());
                }
                if (this.b3 == 0 || this.d3 != 0) {
                    this.i0[0].a.setGlowColor(getThemedColor(i12));
                    f8c.b(this.actionBar, d7c.I8, getResourceProvider(), false);
                    f8c.a(this.actionBar, d7c.H8, getResourceProvider(), false);
                    this.actionBar.Q(getThemedColor(d7c.K8), false);
                    this.actionBar.Q(getThemedColor(d7c.L8), true);
                }
                if (!this.q2 && this.W0 == 0) {
                    wb wbVar = new wb((byte) 12, context2, this);
                    this.O0 = wbVar;
                    wbVar.setForeground(new ColorDrawable(mr2.p(getThemedColor(i12), 100)));
                    this.O0.setFocusable(false);
                    this.O0.setImportantForAccessibility(2);
                    this.O0.setOnClickListener(new jn3(this, (byte) 6));
                    this.O0.setVisibility(8);
                    xp3Var3.addView(this.O0, eff.c(-1.0f, -1));
                }
                this.k1.setColor(getThemedColor(i12));
                this.v3 = false;
                if (this.s2 == null) {
                    s5(true, false, false, false);
                    this.b0.r.setText(this.s2);
                    this.b0.r.setSelection(this.s2.length());
                } else if (this.t2 != null) {
                    s5(true, false, false, true);
                    this.c0.b(true);
                    this.b0.r.setText(this.t2);
                    this.b0.r.setSelection(this.t2.length());
                    this.t2 = null;
                    rp3 rp3Var4 = this.b0;
                    if (rp3Var4 != null) {
                        rp3Var4.setTranslationY(B3() + (-cn.M(36.0f)));
                    }
                } else {
                    s5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                org.telegram.ui.ActionBar.a aVar3 = this.actionBar;
                xp3 xp3Var4 = (xp3) this.fragmentView;
                Objects.requireNonNull(xp3Var4);
                aVar3.setDrawBlurBackground(new uq2(xp3Var4, (byte) 26));
                this.K3 = new wo3(this, context2, xp3Var3, context2);
                A5(true, false);
                this.K3.setOpenProgress(f2);
                xp3Var3.addView(this.I0, eff.c(81.0f, -1));
                xp3Var3.addView(this.K3, eff.c(-1.0f, -1));
                this.J0 = new fq3(context2);
                hq3Var = this.O1;
                if (hq3Var != null) {
                    xp3Var3.addView(hq3Var, eff.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.d3 != 0 && this.W0 != 3 && fh2.c(this.e3)) {
                    nr2 nr2Var = new nr2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) uo6.L0(2131751912));
                    spannableStringBuilder2.setSpan(nr2Var, 0, 1, 33);
                    d81 d81Var = new d81(context2, this.resourceProvider);
                    this.z0 = d81Var;
                    d81Var.f();
                    this.z0.setText(spannableStringBuilder2);
                    this.z0.setOnClickListener(new wk3(this, new ef[1], b10));
                    n22 n22Var = new n22(getContext());
                    this.A0 = n22Var;
                    n22Var.setupColorKey(d7c.U6);
                    this.A0.setFadeZoneBottom(cn.M(f) + cn.n);
                    this.A0.setFadeHeightBottom(cn.M(24.0f));
                    xp3Var3.addView(this.A0, eff.g());
                    xp3Var3.addView(this.z0, eff.f(48.0f, -1, 80, cn.M(12.0f), 0, cn.M(12.0f), cn.M(12.0f) + cn.n));
                }
                M5(false);
                D5(false);
                i3();
                f3();
                h3();
                g3();
                e3();
                Y2();
                this.b0.setBlurredBackgroundVisibility(this.b.e);
                this.glassEngine.a = new kn3(this, (byte) 6);
                View view = this.fragmentView;
                kn3 kn3Var = new kn3(this, (byte) 7);
                WeakHashMap weakHashMap = b3d.a;
                t2d.i(view, kn3Var);
                return this.fragmentView;
            }
        } else {
            hq3 hq3Var2 = new hq3(context2);
            this.O1 = hq3Var2;
            byte b13 = 17;
            hq3Var2.setOnAnimatedHeightChangedListener(new pn3(this, b13));
            ho0 a5 = r5.a(this.O1);
            a5.q(che.o(this.resourceProvider));
            a5.r(cn.M(7.0f));
            f = 72.0f;
            this.O1.setPadding(cn.M(11.0f), cn.M(21.0f), cn.M(11.0f), cn.M(21.0f));
            this.O1.setBlurredBackground(a5);
            this.O1.setDefaultRadiusDp(this.d3 != 0 ? 18 : 24);
            FrameLayout frameLayout = new FrameLayout(context2);
            this.L1 = frameLayout;
            this.O1.addView(frameLayout);
            this.O1.i(5, this.L1);
            this.O1.h(this.L1);
            this.O1.j(this.L1, true, false);
            FrameLayout frameLayout2 = new FrameLayout(context2);
            this.N1 = frameLayout2;
            this.O1.addView(frameLayout2);
            b = 4;
            this.O1.i(4, this.N1);
            this.O1.h(this.N1);
            this.O1.j(this.N1, true, false);
            ko3 ko3Var = new ko3(this, context2, this, (byte) 0);
            this.K1 = ko3Var;
            this.L1.addView(ko3Var);
            ko3 ko3Var2 = new ko3(this, context2, this, (byte) 1);
            this.M1 = ko3Var2;
            this.N1.addView(ko3Var2);
            this.O1.setCallFragmentContextView(this.M1);
            dr3 dr3Var = new dr3(context2);
            this.R1 = dr3Var;
            dr3Var.setBackground(d7c.L0(false));
            y5();
            ba1.k0(new fn3(this, (byte) 0));
            ba1.t0(new nc2(this, b13));
            this.O1.addView(this.R1);
            if (this.d3 != 0) {
                ct2 ct2Var = new ct2(this.resourceProvider, context2, true);
                this.V1 = ct2Var;
                ct2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, uo6.L0(2131751818), null, false);
                this.V1.setUnreadMode(true);
                this.V1.setBackground(d7c.L0(false));
                this.V1.setOnClickListener(new jn3(this, b10));
                this.O1.addView(this.V1);
                S2(false);
            }
        }
        f2 = 0.0f;
        sp3Var = this.D0;
        if (sp3Var != null) {
        }
        rp3Var = this.b0;
        if (rp3Var != null) {
        }
        to3 to3Var3 = new to3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
        this.I0 = to3Var3;
        to3Var3.setActionBar(this.actionBar);
        this.I0.setMenuItemsOffset(!N3() ? cn.M(68.0f) : cn.O(16.66f));
        to3 to3Var22 = this.I0;
        to3Var22.p0 = false;
        to3Var22.setVisibility(8);
        this.Q = false;
        this.P = false;
        this.O = false;
        if (this.q2) {
            cq7.w1(this.currentAccount).M1();
        }
        xp3Var3.addView(this.actionBar, eff.c(-2.0f, -1));
        if (!this.q2) {
        }
        rp3Var2 = this.b0;
        if (rp3Var2 != null) {
        }
        this.B0 = xp3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.C0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.a0) {
        }
        if (this.b3 == 0) {
        }
        this.i0[0].a.setGlowColor(getThemedColor(i12));
        f8c.b(this.actionBar, d7c.I8, getResourceProvider(), false);
        f8c.a(this.actionBar, d7c.H8, getResourceProvider(), false);
        this.actionBar.Q(getThemedColor(d7c.K8), false);
        this.actionBar.Q(getThemedColor(d7c.L8), true);
        if (!this.q2) {
            wb wbVar2 = new wb((byte) 12, context2, this);
            this.O0 = wbVar2;
            wbVar2.setForeground(new ColorDrawable(mr2.p(getThemedColor(i12), 100)));
            this.O0.setFocusable(false);
            this.O0.setImportantForAccessibility(2);
            this.O0.setOnClickListener(new jn3(this, (byte) 6));
            this.O0.setVisibility(8);
            xp3Var3.addView(this.O0, eff.c(-1.0f, -1));
        }
        this.k1.setColor(getThemedColor(i12));
        this.v3 = false;
        if (this.s2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        org.telegram.ui.ActionBar.a aVar32 = this.actionBar;
        xp3 xp3Var42 = (xp3) this.fragmentView;
        Objects.requireNonNull(xp3Var42);
        aVar32.setDrawBlurBackground(new uq2(xp3Var42, (byte) 26));
        this.K3 = new wo3(this, context2, xp3Var3, context2);
        A5(true, false);
        this.K3.setOpenProgress(f2);
        xp3Var3.addView(this.I0, eff.c(81.0f, -1));
        xp3Var3.addView(this.K3, eff.c(-1.0f, -1));
        this.J0 = new fq3(context2);
        hq3Var = this.O1;
        if (hq3Var != null) {
        }
        if (this.d3 != 0) {
            nr2 nr2Var2 = new nr2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) uo6.L0(2131751912));
            spannableStringBuilder22.setSpan(nr2Var2, 0, 1, 33);
            d81 d81Var2 = new d81(context2, this.resourceProvider);
            this.z0 = d81Var2;
            d81Var2.f();
            this.z0.setText(spannableStringBuilder22);
            this.z0.setOnClickListener(new wk3(this, new ef[1], b10));
            n22 n22Var2 = new n22(getContext());
            this.A0 = n22Var2;
            n22Var2.setupColorKey(d7c.U6);
            this.A0.setFadeZoneBottom(cn.M(f) + cn.n);
            this.A0.setFadeHeightBottom(cn.M(24.0f));
            xp3Var3.addView(this.A0, eff.g());
            xp3Var3.addView(this.z0, eff.f(48.0f, -1, 80, cn.M(12.0f), 0, cn.M(12.0f), cn.M(12.0f) + cn.n));
        }
        M5(false);
        D5(false);
        i3();
        f3();
        h3();
        g3();
        e3();
        Y2();
        this.b0.setBlurredBackgroundVisibility(this.b.e);
        this.glassEngine.a = new kn3(this, (byte) 6);
        View view2 = this.fragmentView;
        kn3 kn3Var2 = new kn3(this, (byte) 7);
        WeakHashMap weakHashMap2 = b3d.a;
        t2d.i(view2, kn3Var2);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, ow6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        wo3 wo3Var;
        wb wbVar;
        sp3 sp3Var;
        if (!this.v3 && (((wo3Var = this.K3) == null || !wo3Var.c()) && (((wbVar = this.O0) == null || wbVar.getVisibility() != 0) && ((sp3Var = this.D0) == null || !sp3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                sp3 sp3Var2 = this.D0;
                boolean z2 = sp3Var2 == null || sp3Var2.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getFirstTabId();
                sp3 sp3Var3 = this.D0;
                boolean z3 = sp3Var3 == null || sp3Var3.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getLastTabId();
                xwa.m(this.currentAccount);
                if (!z) {
                    return z2;
                }
                if (!z3 || z2) {
                }
            }
            return true;
        }
        return false;
    }

    public final void d3() {
        uy4.d(this.p0, bxb.C(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, d76 d76Var) {
        if (this.currentAccount != i) {
            d76Var.v();
            if (getParentActivity() == null) {
                return;
            }
            yp3 yp3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence = this.K2;
            mo3 mo3Var = this.G1;
            CharSequence fieldText = mo3Var != null ? mo3Var.getFieldText() : null;
            launchActivity.P0(i);
            eq3 eq3Var = new eq3(this.arguments);
            eq3Var.H2 = yp3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    eq3Var.g5(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        eq3Var.K2 = null;
                    } else {
                        eq3Var.K2 = charSequence;
                        eq3Var.J2 = null;
                        eq3Var.I2 = null;
                        if (eq3Var.G1 != null) {
                            eq3Var.K2(fieldText);
                        } else {
                            eq3Var.e4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                eq3Var.I2 = null;
            } else {
                eq3Var.I2 = arrayList;
                eq3Var.J2 = null;
                eq3Var.R2 = false;
                if (eq3Var.G1 != null) {
                    eq3Var.K2(fieldText);
                } else {
                    eq3Var.e4 = fieldText;
                }
            }
            launchActivity.v0(eq3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        dq3 dq3Var;
        if (xwa.o() <= 1 || !ml6.e(32768)) {
            return;
        }
        dq3[] dq3VarArr = this.i0;
        if (z) {
            if (dq3VarArr != null && (dq3Var = dq3VarArr[0]) != null) {
                dq3Var.setLayerType(2, null);
                this.i0[0].setClipChildren(false);
                this.i0[0].setClipToPadding(false);
                this.i0[0].a.setClipChildren(false);
            }
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.setLayerType(2, null);
            }
            View view = this.fragmentView;
            if (view != null) {
                ((ViewGroup) view).setClipChildren(false);
                this.fragmentView.requestLayout();
                return;
            }
            return;
        }
        if (dq3VarArr != null) {
            int i = 0;
            while (true) {
                dq3[] dq3VarArr2 = this.i0;
                if (i >= dq3VarArr2.length) {
                    break;
                }
                dq3 dq3Var2 = dq3VarArr2[i];
                if (dq3Var2 != null) {
                    dq3Var2.setLayerType(0, null);
                    dq3Var2.setClipChildren(true);
                    dq3Var2.setClipToPadding(true);
                    dq3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        to3 to3Var = this.I0;
        if (to3Var != null) {
            to3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x0597, code lost:
    
        if (fh2.S(r1.N0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // r28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        ip7 ip7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        lea leaVar;
        lea leaVar2;
        int i5;
        boolean z2;
        byte b = 3;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == v28.r) {
            if (this.i0 == null || this.X1) {
                return;
            }
            int i9 = 0;
            while (true) {
                dq3[] dq3VarArr = this.i0;
                if (i9 >= dq3VarArr.length) {
                    break;
                }
                dq3 dq3Var = dq3VarArr[i9];
                boolean Q4 = Q4(dq3Var);
                if (this.E3 && Q4) {
                    cn.h3(new v33(this, dq3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    W4(dq3Var);
                }
                i9++;
            }
            sp3 sp3Var = this.D0;
            if (sp3Var != null && sp3Var.getVisibility() == 0) {
                this.D0.d();
            }
            N5(-1, true);
            this.E3 = false;
            return;
        }
        if (i == v28.z5) {
            O5(0, true);
            dq3[] dq3VarArr2 = this.i0;
            if (dq3VarArr2 != null) {
                for (dq3 dq3Var2 : dq3VarArr2) {
                    if (dq3Var2.getVisibility() == 0 && Q4(dq3Var2)) {
                        pn3 pn3Var = this.W3;
                        cn.r(pn3Var);
                        cn.h3(pn3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == v28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.d3 != chatFull.id) {
                return;
            }
            this.f3 = chatFull;
            S2(false);
            if (this.i0 == null || this.X1) {
                return;
            }
            while (true) {
                dq3[] dq3VarArr3 = this.i0;
                if (i6 >= dq3VarArr3.length) {
                    return;
                }
                W4(dq3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == v28.f2) {
                sp3 sp3Var2 = this.D0;
                if (sp3Var2 == null || sp3Var2.getVisibility() != 0) {
                    return;
                }
                sp3 sp3Var3 = this.D0;
                int defaultTabId = sp3Var3.getDefaultTabId();
                ew ewVar = sp3Var3.J;
                ArrayList arrayList2 = sp3Var3.h;
                int i10 = sp3Var3.q0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                vo4 vo4Var = (vo4) arrayList2.get(i10);
                if (vo4Var.d == sp3Var3.N.o(vo4Var.a) || sp3Var3.N.o(vo4Var.a) < 0) {
                    return;
                }
                ewVar.n1();
                if (sp3Var3.r0.get(i10) != vo4Var.a(true) || sp3Var3.m0) {
                    sp3Var3.m0 = true;
                    sp3Var3.requestLayout();
                    ewVar.setItemAnimator(sp3Var3.x0);
                    ra2 ra2Var = sp3Var3.M;
                    if (ra2Var != null) {
                        ra2Var.f();
                    }
                    sp3Var3.Q = 0;
                    vo4 e = sp3Var3.e();
                    if (e != null) {
                        e.b(uo6.M0(2131750730, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        sp3Var3.Q = hd9.v(24.0f, ((vo4) arrayList2.get(i11)).a(true), sp3Var3.Q);
                    }
                    return;
                }
                return;
            }
            if (i == v28.i5) {
                O5(0, true);
                return;
            }
            if (i == v28.h5) {
                O5(0, true);
                return;
            }
            if (i == v28.r4) {
                if (this.i0 != null) {
                    int i12 = 0;
                    while (true) {
                        dq3[] dq3VarArr4 = this.i0;
                        if (i12 >= dq3VarArr4.length) {
                            break;
                        }
                        aq3 aq3Var = dq3VarArr4[i12].a;
                        if (aq3Var != null) {
                            for (int i13 = 0; i13 < aq3Var.getChildCount(); i13++) {
                                View childAt = aq3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                sp3 sp3Var4 = this.D0;
                if (sp3Var4 != null) {
                    sp3Var4.getTabsContainer().n1();
                    return;
                }
                return;
            }
            if (i == v28.R4) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.t(true);
                    return;
                }
                return;
            }
            if (i == v28.J4) {
                E5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                O5(num.intValue(), true);
                sp3 sp3Var5 = this.D0;
                if (sp3Var5 != null && sp3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = cq7.A5;
                    if ((intValue & 256) != 0) {
                        this.D0.d();
                    }
                }
                if (this.d3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = cq7.A5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.d3));
                        this.e3 = O0;
                        this.actionBar.setTitle(im3.l(O0));
                        this.g3.g(this.e3, this.h3);
                    }
                }
                if (this.i0 != null) {
                    for (int i16 = 0; i16 < this.i0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = cq7.A5;
                        if ((intValue3 & 4) != 0) {
                            this.i0[i16].d.P(true);
                        }
                    }
                }
                J5(yuc.h(i2).f(), true);
                return;
            }
            int i18 = v28.J2;
            boolean[] zArr = J4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == v28.a0) {
                O5(0, true);
                return;
            }
            if (i == v28.N) {
                if (this.i0 == null || this.X1) {
                    return;
                }
                uy4 uy4Var = this.x0;
                if (uy4Var != null) {
                    z2 = uy4Var.getProgressVisible();
                    this.x0.b.a(false, true);
                } else {
                    z2 = false;
                }
                for (dq3 dq3Var3 : this.i0) {
                    dq3Var3.d.e = false;
                }
                if (z2) {
                    b5(0.0f);
                    ValueAnimator valueAnimator = this.h0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.g0, 1.0f).setDuration(250L);
                    this.h0 = duration;
                    duration.setInterpolator(k93.f);
                    this.h0.addUpdateListener(new hn3(this, (byte) 0));
                    this.h0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    dq3[] dq3VarArr5 = this.i0;
                    if (i19 >= dq3VarArr5.length) {
                        break;
                    }
                    if (!dq3VarArr5[i19].a() || getMessagesController().F0() > 10) {
                        z4 = true;
                    } else {
                        this.i0[i19].d.f();
                    }
                    i19++;
                    z4 = z4;
                }
                if (z4) {
                    O5(0, true);
                    return;
                }
                return;
            }
            if (i != v28.j0) {
                if (i == v28.h0) {
                    O5(0, true);
                    return;
                }
                if (i == v28.I || i == v28.J || i == v28.L) {
                    int i20 = cq7.A5;
                    O5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == v28.p0) {
                    b3();
                    return;
                }
                byte b2 = 15;
                if (i == v28.R0) {
                    lp3 lp3Var = this.G0;
                    if (lp3Var == null || (leaVar2 = lp3Var.h0) == null || (i5 = leaVar2.l0) == 15) {
                        return;
                    }
                    int i21 = leaVar2.w0;
                    qs7.a0(i21).a.b(new cv(i21, i5, (Object) new ur3(leaVar2), (byte) 6));
                    return;
                }
                if (i == v28.u0) {
                    int i22 = cq7.A5;
                    O5(32768, true);
                    return;
                }
                if (i == v28.U0) {
                    lp3 lp3Var2 = this.G0;
                    if (lp3Var2 == null || (leaVar = lp3Var2.h0) == null) {
                        return;
                    }
                    leaVar.f();
                    return;
                }
                if (i == v28.V1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.i2 != connectionState) {
                        this.i2 = connectionState;
                        E5(true, false);
                        return;
                    }
                    return;
                }
                if (i == v28.k5) {
                    E5(true, false);
                    lp3 lp3Var3 = this.G0;
                    if (lp3Var3 != null) {
                        int currentPosition = lp3Var3.getCurrentPosition();
                        zp0 zp0Var = lp3Var3.c0;
                        I5(zp0Var != null && zp0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == v28.L2) {
                    if (this.fragmentView != null) {
                        long longValue = ((Long) objArr[0]).longValue();
                        TLRPC.User user = (TLRPC.User) objArr[1];
                        TLRPC.Chat chat = (TLRPC.Chat) objArr[2];
                        if (user == null || !user.bot) {
                            booleanValue = ((Boolean) objArr[3]).booleanValue();
                            z = false;
                        } else {
                            z = ((Boolean) objArr[3]).booleanValue();
                            booleanValue = false;
                        }
                        boolean z5 = booleanValue;
                        Runnable yn3Var = new yn3(this, chat, longValue, z5, user, z);
                        q3();
                        if (this.C0[0] == null) {
                            yn3Var.run();
                            return;
                        }
                        if (fh2.c0(chat)) {
                            yn3Var.run();
                            return;
                        }
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(z5 ? 1 : 95, longValue, yn3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == v28.f0) {
                    int intValue4 = ((Integer) objArr[0]).intValue();
                    int i23 = this.b3;
                    if (i23 != intValue4 || i23 == 0) {
                        return;
                    }
                    if (isLastFragment()) {
                        finishFragment();
                        return;
                    } else {
                        removeSelfFromStack();
                        return;
                    }
                }
                if (i == v28.P2) {
                    A5(true, true);
                    N5(-1, true);
                    return;
                }
                if (i == v28.Q2) {
                    z3 = true;
                } else if (i != v28.R2) {
                    if (i == v28.S2) {
                        m5();
                        return;
                    }
                    if (i == v28.u1) {
                        o5();
                        y5();
                        cq7 messagesController = getMessagesController();
                        if (!messagesController.s5 && messagesController.J4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.A3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                bv6 bv6Var = new bv6();
                                pn3 pn3Var2 = new pn3(this, (byte) 14);
                                pn3 pn3Var3 = new pn3(this, b2);
                                boolean z6 = c == 2;
                                bv6Var.J = (byte) 3;
                                bv6Var.a = 12;
                                bv6Var.j0 = pn3Var2;
                                bv6Var.k0 = pn3Var3;
                                bv6Var.m0 = z6;
                                bv6Var.n0 = true;
                                presentFragment(bv6Var);
                                getMessagesController().s5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == v28.M) {
                            uy4 uy4Var2 = this.x0;
                            if (uy4Var2 != null) {
                                uy4Var2.b.a(true, true);
                            }
                            dq3[] dq3VarArr6 = this.i0;
                            if (dq3VarArr6 != null) {
                                for (dq3 dq3Var4 : dq3VarArr6) {
                                    jo3 jo3Var = dq3Var4.d;
                                    jo3Var.U = false;
                                    jo3Var.e = true;
                                    jo3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == v28.v) {
                            if (!this.v3 || this.G0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            lp3 lp3Var4 = this.G0;
                            HashMap hashMap = lp3Var4.F0;
                            SparseArray sparseArray = lp3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof vp4) {
                                    ((vp4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < lp3Var4.getChildCount(); i25++) {
                                if (lp3Var4.getChildAt(i25) instanceof vp4) {
                                    ((vp4) lp3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            lp3Var4.S0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                mp4 mp4Var = (mp4) arrayList4.get(i26);
                                qh7 qh7Var = (qh7) hashMap.get(mp4Var);
                                if (qh7Var != null) {
                                    long E0 = qh7.E0(qh7Var.k);
                                    if (E0 < 0) {
                                        i4 = (int) (-E0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (qh7Var.i1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(mp4Var);
                                            }
                                        }
                                    }
                                }
                            }
                            if (arrayList != null) {
                                int size3 = arrayList.size();
                                for (int i28 = 0; i28 < size3; i28++) {
                                    hashMap.remove(arrayList.get(i28));
                                }
                                lp3Var4.D0.a(hashMap.size(), true);
                                t7 t7Var = lp3Var4.I0;
                                if (t7Var != null) {
                                    t7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == v28.U4) {
                            if (this.i0 != null) {
                                while (true) {
                                    dq3[] dq3VarArr7 = this.i0;
                                    if (i7 >= dq3VarArr7.length) {
                                        break;
                                    }
                                    mq3 mq3Var = dq3VarArr7[i7].d.T;
                                    if (mq3Var != null) {
                                        mq3Var.a.clear();
                                        mq3Var.b.clear();
                                        mq3Var.c.clear();
                                        mq3Var.d.clear();
                                        cn.r(mq3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = e95.k1;
                            return;
                        }
                        if (i == v28.c6) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.d3 != longValue3 || booleanValue2) {
                                return;
                            }
                            dx5 dx5Var = this.parentLayout;
                            if (dx5Var == null || dx5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == v28.b6) {
                            if (this.d3 == ((Long) objArr[0]).longValue()) {
                                S2(true);
                                return;
                            }
                            return;
                        }
                        if (i == v28.b5) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                ge3 ge3Var = this.a4;
                                if (!booleanValue3) {
                                    if (ge3Var == null || ge3Var.getTag() == null) {
                                        return;
                                    }
                                    ge3 ge3Var2 = this.a4;
                                    ge3Var2.animate().setListener(null).cancel();
                                    ge3Var2.animate().setListener(new v5((Object) this, (Object) ge3Var2, (byte) 20)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.a4.setTag(null);
                                    return;
                                }
                                if (ge3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    ge3 ge3Var3 = new ge3(context);
                                    LinearLayout j = hd9.j(context, 1);
                                    yi9 yi9Var = new yi9(context);
                                    yi9Var.f(R.raw.db_migration_placeholder, v28.f2, v28.f2, null);
                                    yi9Var.getAnimatedDrawable().G(1);
                                    yi9Var.d();
                                    j.addView(yi9Var, eff.r(v28.f2, v28.f2, 1));
                                    TextView textView = new TextView(context);
                                    yw2.q(24.0f, 1, 2131747343, textView, null);
                                    int i30 = d7c.A6;
                                    f8c.X(textView, i30, null);
                                    textView.setGravity(1);
                                    TextView l = hd9.l(j, textView, eff.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    l.setLineSpacing(cn.M(2.0f), 1.0f);
                                    yw2.q(14.0f, 1, 2131747342, l, null);
                                    f8c.X(l, i30, null);
                                    l.setGravity(1);
                                    TextView l2 = hd9.l(j, l, eff.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    yw2.q(14.0f, 1, 2131747341, l2, null);
                                    f8c.X(l2, i30, null);
                                    l2.setGravity(1);
                                    j.addView(l2, eff.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    ge3Var3.addView(j, eff.e(-1, -2, 16));
                                    f8c.h(d7c.X5, null, ge3Var3);
                                    ge3Var3.setOnTouchListener(new fe3());
                                    this.a4 = ge3Var3;
                                    ge3Var3.setAlpha(0.0f);
                                    ((xp3) this.fragmentView).addView(this.a4);
                                    this.a4.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.a4.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == v28.j5) {
                            U2();
                            return;
                        }
                        if (i == v28.v5) {
                            J5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == v28.o5) {
                            J5(yuc.h(i2).f(), true);
                            K5();
                            return;
                        }
                        if (i == v28.C5) {
                            zArr[this.currentAccount] = false;
                            F4(getAccountInstance());
                            getMessagesController().o3(this.b3);
                            return;
                        }
                        if (i == v28.I5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                dq3[] dq3VarArr8 = this.i0;
                                if (i8 >= dq3VarArr8.length) {
                                    return;
                                }
                                dq3 dq3Var5 = dq3VarArr8[i8];
                                if (dq3Var5 != null && (((i3 = dq3Var5.s) == 7 || i3 == 8) && (ip7Var = getMessagesController().Q[dq3Var5.s - 7]) != null && intValue5 == ip7Var.a)) {
                                    dq3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != v28.R1) {
                                if (i == v28.E5) {
                                    M5(this.Z);
                                    O5(0, true);
                                    return;
                                }
                                if (i == v28.c3) {
                                    K5();
                                    return;
                                }
                                if (i == v28.g3) {
                                    y5();
                                    return;
                                }
                                if (i == v28.p5) {
                                    y5();
                                    return;
                                }
                                if (i == v28.E3 || i == v28.G3) {
                                    y5();
                                    return;
                                } else if (i == v28.W3) {
                                    y5();
                                    return;
                                } else {
                                    if (i == v28.X3) {
                                        y5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i31 = 0;
                            while (true) {
                                dq3[] dq3VarArr9 = this.i0;
                                if (i31 >= dq3VarArr9.length) {
                                    return;
                                }
                                dq3 dq3Var6 = dq3VarArr9[i31];
                                if (dq3Var6.a != null) {
                                    int i32 = 0;
                                    while (true) {
                                        if (i32 < dq3Var6.a.getChildCount()) {
                                            View childAt2 = dq3Var6.a.getChildAt(i32);
                                            if (childAt2 instanceof am3) {
                                                am3 am3Var = (am3) childAt2;
                                                if (longValue4 == am3Var.getDialogId()) {
                                                    am3Var.v();
                                                    break;
                                                }
                                            }
                                            i32++;
                                        }
                                    }
                                }
                                i31++;
                            }
                        }
                    }
                }
                V4(z3);
                N5(-1, true);
                return;
            }
            if (this.i0 == null) {
                return;
            }
            int i33 = 0;
            while (true) {
                dq3[] dq3VarArr10 = this.i0;
                if (i33 >= dq3VarArr10.length) {
                    int i34 = cq7.A5;
                    O5(512, true);
                    return;
                }
                if (dq3VarArr10[i33].a() && cn.S1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    ps7 ps7Var = this.u2;
                    if (booleanValue4) {
                        long j2 = ps7Var.a;
                        if (longValue5 == j2 && longValue6 == ps7Var.b) {
                            ps7Var.a = 0L;
                            ps7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j2;
                        }
                    } else {
                        ps7Var.a = longValue5;
                        ps7Var.b = longValue6;
                    }
                    this.i0[i33].d.s = longValue5;
                }
                i33++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof rz0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e3() {
        wb wbVar;
        boolean z = !this.o2 && ((wbVar = this.O0) == null || wbVar.getBackground() == null || this.O0.getAlpha() < 0.01f || this.O0.getVisibility() == 8);
        mo4 mo4Var = this.N3;
        if (mo4Var != null) {
            ((pw6) mo4Var.b).I.a(z, true);
        }
    }

    public final /* synthetic */ void e4() {
        cq7.w1(this.currentAccount).k0(null);
    }

    public final void e5(float f) {
        dq3[] dq3VarArr = this.i0;
        if (dq3VarArr != null) {
            int paddingTop = dq3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                dq3[] dq3VarArr2 = this.i0;
                if (i >= dq3VarArr2.length) {
                    break;
                }
                dq3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.R) {
            return;
        }
        this.R = f;
        u51 u51Var = this.t3;
        if (u51Var != null) {
            u51Var.l();
        }
        if (this.J3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            ap apVar = this.J3;
            float f2 = (int) f;
            float f3 = apVar.f;
            apVar.h = f2;
            apVar.setTranslationY(f3 + f2);
            this.J3.setAlpha(igf.a(currentActionBarHeight, 0.0f, 1.0f));
            this.J3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        h3();
        this.fragmentView.invalidate();
    }

    public final void f3() {
        Z2();
        uy4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final /* synthetic */ void f4() {
        if (this.k4.g()) {
            cq7.w1(this.currentAccount).B4(0L, "USERPIC_SETUP");
            y5();
        }
    }

    public final void f5(float f) {
        this.C1 = f;
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (xwa.o() != 0) {
            ml6.e(32768);
        }
        w5();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        d76 d76Var = this.P0;
        if (d76Var != null) {
            d76Var.v();
        }
    }

    public final void g3() {
        String M0 = uo6.M0(A3() > 0.5f ? 2131745268 : 2131745375, null);
        this.b0.r.setContentDescription(M0);
        this.b0.r.setHint(M0);
    }

    public final void g4(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        if (i != 102) {
            S4(arrayList, i, false, false, null);
            return;
        }
        getMessagesController().o0 = true;
        S4(arrayList, i, false, false, z ? hashSet : null);
        cq7 messagesController = getMessagesController();
        messagesController.o0 = false;
        messagesController.getNotificationCenter().k(v28.r, Boolean.TRUE);
        getMessagesController().H(this.b3);
        int i2 = this.b3;
        if (i2 == 0 || v3(this.currentAccount, this.i0[0].s, i2, false).size() != 0) {
            return;
        }
        this.i0[0].a.setEmptyView(null);
        this.i0[0].x.setVisibility(4);
        finishFragment();
    }

    public final void g5(CharSequence charSequence, String str) {
        if (str == null || str.isEmpty()) {
            this.J2 = null;
            this.K2 = null;
            return;
        }
        this.J2 = str;
        this.K2 = null;
        this.I2 = null;
        if (this.G1 != null) {
            K2(charSequence);
        } else {
            this.e4 = charSequence;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final yw5 getBackButtonState() {
        return (N3() || this.K3.f) ? yw5.a : yw5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g4, 1.0f);
            this.j4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? v28.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.g4, 1.0f);
        this.j4 = ofFloat2;
        ofFloat2.addUpdateListener(new hn3(this, (byte) 1));
        this.j4.setInterpolator(k93.g);
        this.j4.setDuration(i);
        this.j4.start();
        return this.j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0246 A[SYNTHETIC] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList getThemeDescriptions() {
        int i;
        View view;
        View view2;
        ArrayList arrayList = new ArrayList();
        t7 t7Var = this.q0;
        if (t7Var != null) {
            arrayList.add(new h8c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.n8));
        }
        int i2 = this.b3;
        lp3 lp3Var = this.G0;
        if (i2 == 0) {
            if (lp3Var != null) {
                arrayList.add(new h8c(lp3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
            }
            arrayList.add(new h8c(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{d7c.q1}, (g8c) null, !this.a0 ? d7c.u8 : d7c.Pl));
            arrayList.add(new h8c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.w8));
            arrayList.add(new h8c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.x8));
        } else {
            if (lp3Var != null) {
                arrayList.add(new h8c(lp3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
            }
            arrayList.add(new h8c(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{d7c.q1}, (g8c) null, !this.a0 ? d7c.J8 : d7c.Pl));
            arrayList.add(new h8c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.K8));
            arrayList.add(new h8c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.L8));
        }
        arrayList.add(new h8c(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.r8));
        NumberTextView numberTextView = this.m1;
        int i3 = d7c.s8;
        arrayList.add(new h8c(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        if (this.D0 != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar == null || !aVar.E()) {
                arrayList.add(new h8c(this.D0, 0, new Class[]{ap4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (g8c) null, d7c.E8));
                arrayList.add(new h8c(this.D0.getTabsContainer(), 262148, new Class[]{xo4.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.C8));
                arrayList.add(new h8c(this.D0.getTabsContainer(), 262148, new Class[]{xo4.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.D8));
                arrayList.add(new h8c(this.D0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.F8));
            } else {
                arrayList.add(new h8c(this.D0, 0, new Class[]{ap4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (g8c) null, d7c.pi));
                arrayList.add(new h8c(this.D0.getTabsContainer(), 262148, new Class[]{xo4.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.oi));
                arrayList.add(new h8c(this.D0.getTabsContainer(), 262148, new Class[]{xo4.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.ni));
            }
        }
        arrayList.addAll(jmf.a(new m30(this, (byte) 6), d7c.q8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                lp3 lp3Var2 = this.G0;
                if (lp3Var2 != null) {
                    view = lp3Var2.e0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new h8c(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.c6));
                        arrayList.add(new h8c(view2, 0, new Class[]{zn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (g8c) null, d7c.b6));
                        int i5 = rh5.h;
                        arrayList.add(new h8c(view2, 4, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.i6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                dq3[] dq3VarArr = this.i0;
                if (dq3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < dq3VarArr.length ? dq3VarArr[i4].a : null;
                    view2 = view;
                    if (view2 == null) {
                    }
                    i4++;
                }
            }
        }
        if (this.i0 != null) {
            int i6 = 0;
            while (true) {
                dq3[] dq3VarArr2 = this.i0;
                if (i6 >= dq3VarArr2.length) {
                    break;
                }
                if (this.b3 == 0) {
                    aq3 aq3Var = dq3VarArr2[i6].a;
                    int i7 = d7c.X5;
                    arrayList.add(new h8c(aq3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i7));
                    i = i7;
                } else {
                    aq3 aq3Var2 = dq3VarArr2[i6].a;
                    int i8 = d7c.X5;
                    arrayList.add(new h8c(aq3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i8));
                    i = i8;
                }
                boolean z = xwa.a;
                int i9 = d7c.k6;
                arrayList.add(new h8c(this.i0[i6].a, 0, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, i9));
                arrayList.add(new h8c(this.i0[i6].a, 0, new Class[]{w3c.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, i9));
                arrayList.add(new h8c(this.i0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b6));
                this.i0[i6].d.getClass();
                arrayList.add(new h8c((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.C0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new h8c(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.oj));
            i10++;
        }
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.c5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.d5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.e5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.g5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.h5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.i5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.k7));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.j5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.k5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.l5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.D5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.j7));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.n5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.o5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.p5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.q5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.r5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.s5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.t5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.x5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.y5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.B5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.C5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.u5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.v5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.w5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.z5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.E5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.G5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.H5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.I5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.J5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.K5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.L5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.M5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.O5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.P5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.rj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.sj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.wj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.xj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.yj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.zj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Aj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Bj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Cj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Dj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ej));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Fj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Gj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ch));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Dh));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Eh));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Fh));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Gh));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Hh));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ih));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Jh));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Kh));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Lh));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Mh));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Nh));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Oh));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Rh));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Sh));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Th));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ph));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Qh));
        nq4 nq4Var = this.f0;
        if (nq4Var != null) {
            arrayList.addAll(nq4Var.getThemeDescriptions());
            this.f0.updateColors();
        }
        jx3 jx3Var = this.l0;
        if (jx3Var != null) {
            jx3Var.updateColors();
            this.l0.invalidate();
        }
        lp3 lp3Var3 = this.G0;
        if (lp3Var3 != null) {
            fea feaVar = lp3Var3.f0;
            SparseArray sparseArray = lp3Var3.h;
            bda bdaVar = lp3Var3.e0;
            for (int i11 = 0; i11 < bdaVar.getChildCount(); i11++) {
                View childAt = bdaVar.getChildAt(i11);
                if ((childAt instanceof ub9) || (childAt instanceof am3) || (childAt instanceof er5)) {
                    arrayList.add(new h8c(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
                }
            }
            for (int i12 = 0; i12 < lp3Var3.getChildCount(); i12++) {
                if (lp3Var3.getChildAt(i12) instanceof vp4) {
                    arrayList.addAll(((vp4) lp3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof vp4) {
                    arrayList.addAll(((vp4) view3).getThemeDescriptions());
                }
            }
            vp4 vp4Var = lp3Var3.S0;
            if (vp4Var != null) {
                arrayList.addAll(vp4Var.getThemeDescriptions());
            }
            arrayList.add(new h8c(feaVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A6));
            arrayList.add(new h8c(feaVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.s6));
            arrayList.addAll(jmf.a(new m30(lp3Var3, (byte) 17), d7c.s8));
        }
        dr3 dr3Var = this.R1;
        byte b = 18;
        if (dr3Var != null) {
            arrayList.addAll(jmf.a(new m30(new hg3((Object) dr3Var, (byte) 8), b), d7c.X5, d7c.A6, d7c.s6));
        }
        usc uscVar = this.S1;
        if (uscVar != null) {
            arrayList.addAll(jmf.a(new m30(new hg3((Object) uscVar, (byte) 9), b), d7c.X5, d7c.A6, d7c.s6, d7c.C6, d7c.k7));
        }
        o9 o9Var = this.Q1;
        if (o9Var != null) {
            arrayList.addAll(jmf.a(new m30(new hg3((Object) o9Var, (byte) 10), b), d7c.X5, d7c.A6, d7c.s6, d7c.C6, d7c.k7));
        }
        return arrayList;
    }

    public final void h3() {
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - igf.a(((-this.R) - y3()) / cn.M(48.0f), 0.0f, 1.0f);
        float max = (this.W0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.z3, this.h.e)) * Math.max(this.b.e, (1.0f - A3()) * a);
        this.b0.setAlpha(max);
        this.b0.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final void h4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        H3(false);
        if (i == 103 && fh2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || fh2.t0(chat2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            chat2 = chat;
        }
        if (i == 102 && (i4 = this.b3) != 0 && v3(this.currentAccount, this.i0[0].s, i4, false).size() == 1) {
            this.i0[0].x.setVisibility(4);
        }
        int i5 = -1;
        if (i == 102) {
            c5(true, true);
            if (this.W1 != null) {
                i3 = 0;
                while (i3 < this.W1.size()) {
                    if (((TLRPC.Dialog) this.W1.get(i3)).id == j) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            i3 = -1;
            P2();
            i2 = i3;
        } else {
            i2 = -1;
        }
        UndoView D3 = D3();
        if (D3 != null) {
            D3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new rn3(this, i, j, chat2, z, z2));
        }
        ArrayList arrayList2 = new ArrayList(v3(this.currentAccount, this.i0[0].s, this.b3, false));
        int i6 = 0;
        while (true) {
            if (i6 >= arrayList2.size()) {
                break;
            }
            if (((TLRPC.Dialog) arrayList2.get(i6)).id == j) {
                i5 = i6;
                break;
            }
            i6++;
        }
        if (i == 102) {
            if (i2 < 0 || i5 >= 0 || (arrayList = this.W1) == null) {
                c5(false, true);
                return;
            }
            arrayList.remove(i2);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void h5(float f) {
        if (xwa.o() <= 0) {
            boolean z = e41.a;
            return;
        }
        if (this.g4 != f) {
            boolean z2 = true;
            if (xwa.o() > 1 && ml6.e(32768)) {
                z2 = false;
            }
            this.h4 = z2;
            this.g4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.h4) {
                float f2 = (1.0f - this.g4) * (-cn.M(40.0f));
                to3 to3Var = this.I0;
                if (to3Var != null) {
                    to3Var.setTranslationX(f2);
                }
                rp3 rp3Var = this.b0;
                if (rp3Var != null) {
                    rp3Var.setTranslationX(f2);
                }
                wo3 wo3Var = this.K3;
                if (wo3Var == null || wo3Var.getFragmentView() == null || this.H) {
                    return;
                }
                this.K3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -cn.M(4.0f);
            float f4 = 1.0f - this.g4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            to3 to3Var2 = this.I0;
            if (to3Var2 != null) {
                to3Var2.setScaleX(f6);
                this.I0.setScaleY(f6);
                this.I0.setTranslationX(f5);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            rp3 rp3Var2 = this.b0;
            if (rp3Var2 != null) {
                rp3Var2.setTranslationX(f5);
                this.b0.setScaleX(f6);
                this.b0.setScaleY(f6);
            }
            wo3 wo3Var2 = this.K3;
            if (wo3Var2 == null || wo3Var2.getFragmentView() == null) {
                return;
            }
            if (!this.H) {
                this.K3.getFragmentView().setScaleX(f6);
                this.K3.getFragmentView().setScaleY(f6);
                this.K3.getFragmentView().setTranslationX(f5);
            }
            this.K3.getFragmentView().setPivotX(0.0f);
            this.K3.getFragmentView().setPivotY(0.0f);
        }
    }

    public final void i3() {
        if (this.d0 != null) {
            float f = (this.e0 != null ? 1.0f : 0.0f) * this.b.e;
            float V1 = cn.V1(0.98f, 1.0f, f);
            this.d0.setScaleX(V1);
            this.d0.setScaleY(V1);
            this.d0.setAlpha(f);
            this.d0.setVisibility(f > 0.0f ? 0 : 8);
        }
        n4d n4dVar = this.e0;
        ep0 ep0Var = this.s;
        if (n4dVar != null) {
            float f2 = 1.0f - ep0Var.e;
            n4dVar.setAlpha(f2);
            this.e0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        nq4 nq4Var = this.f0;
        if (nq4Var != null) {
            float f3 = ep0Var.e;
            nq4Var.setAlpha(f3);
            this.f0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", yuc.h(this.currentAccount).e());
        presentFragment(new wx1(bundle));
    }

    public final void i5(dq3 dq3Var, float f) {
        if (this.X != f) {
            this.X = f;
            byte b = 0;
            if (f == 0.0f) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            dq3Var.a.setViewsOffset(f);
            dq3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= cn.M(90.0f) || this.Y) {
                return;
            }
            to3 to3Var = this.I0;
            ValueAnimator valueAnimator = to3Var.L0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                to3Var.i(to3Var.t0, true);
                this.Y = true;
                getOrCreateStoryViewer().u(new pn3(this, b));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        wo3 wo3Var;
        return (this.o2 || (wo3Var = this.K3) == null || wo3Var.getFragment() == null) ? mr2.h(getThemedColor(d7c.X5)) > 0.699999988079071d : this.K3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j3(boolean z) {
        if (this.G0 == null || this.actionBar == null) {
            return;
        }
        int i = cn.n;
        int M = cn.M(this.a);
        int i2 = this.t4;
        if (i2 < 0) {
            i2 = this.actionBar.getMeasuredHeight();
        }
        int M2 = M + i2 + (this.e0 != null ? cn.M(50.0f) : 0);
        hq3 hq3Var = this.O1;
        int c = M2 + (hq3Var != null ? (int) hq3Var.c(cn.M(7.0f)) : 0);
        lp3 lp3Var = this.G0;
        SparseArray sparseArray = lp3Var.h;
        lp3Var.Z0 = c;
        lp3Var.a1 = i;
        bda bdaVar = lp3Var.e0;
        if (z) {
            bdaVar.y1(0, c, 0, i);
        } else {
            bdaVar.setPadding(0, c, 0, i);
        }
        lp3Var.S0.j(lp3Var.Z0, lp3Var.a1, z);
        fea feaVar = lp3Var.f0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) feaVar.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = lp3Var.Z0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != lp3Var.a1) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = lp3Var.a1;
            feaVar.requestLayout();
        }
        sea.Q(lp3Var.l0, lp3Var.o0, lp3Var.Z0, lp3Var.a1, z);
        sea.Q(lp3Var.q0, lp3Var.t0, lp3Var.Z0, lp3Var.a1, z);
        sea.Q(lp3Var.x0, lp3Var.A0, lp3Var.Z0, lp3Var.a1, z);
        oz8 oz8Var = lp3Var.v0;
        int i5 = lp3Var.Z0;
        int i6 = lp3Var.a1;
        oz8Var.setClipToPadding(false);
        ptc ptcVar = oz8Var.c;
        oz8Var.N = z;
        oz8Var.setPadding(0, i5, 0, i6);
        if (z) {
            ptcVar.y1(0, i5, 0, i6);
        } else {
            ptcVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ptcVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        oz8Var.N = false;
        gda gdaVar = lp3Var.M0;
        if (gdaVar != null) {
            gdaVar.b(lp3Var.Z0, lp3Var.a1, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof vp4) {
                ((vp4) view).j(lp3Var.Z0, lp3Var.a1, z);
            }
        }
        for (int i8 = 0; i8 < lp3Var.getChildCount(); i8++) {
            if (lp3Var.getChildAt(i8) instanceof vp4) {
                ((vp4) lp3Var.getChildAt(i8)).j(lp3Var.Z0, lp3Var.a1, z);
            }
        }
    }

    public final void j4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.H0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        i57 e0 = i57.e0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
        if (tL_attachMenuBots != null) {
            e0.getMessagesStorage().a.b(new vk7((Object) e0, (Object) tL_attachMenuBots, e0.a, e0.e, (byte) 7));
        }
    }

    public final void j5() {
        getContactsController().B();
        zt ztVar = new zt(getParentActivity(), this.currentAccount, getResourceProvider(), new bk3(this, r1, (byte) 3), new hg3((Object) r1, (byte) 6));
        h01 j = k09.j(getParentActivity(), false, 1, getResourceProvider());
        j.Q = ztVar;
        j.V0 = (byte) 49;
        j.show();
        h01[] h01VarArr = {j};
        j.H(d7c.b5);
    }

    @Override // ow6
    public final jb5 k() {
        return this.v4;
    }

    public final void k3() {
        if (this.O1 != null) {
            float V1 = cn.V1(0.98f, 1.0f, 1.0f);
            this.O1.setAlpha(1.0f);
            this.O1.setScaleX(V1);
            this.O1.setScaleY(V1);
            this.O1.setVisibility(0);
        }
    }

    public final /* synthetic */ void k4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
        tLMethod_messages_toggleBotInAttachMenu.bot = cq7.w1(this.currentAccount).s1(tL_attachMenuBot.bot_id);
        tLMethod_messages_toggleBotInAttachMenu.enabled = true;
        tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new dq0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0132, code lost:
    
        if ((r25.size() + r11.h.size()) > 100) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k5(am3 am3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        byte b2;
        LinearLayout linearLayout;
        eq3 eq3Var;
        char c;
        long j3;
        ip7 ip7Var;
        boolean[] zArr;
        ?? r5;
        eq3 eq3Var2;
        long j4;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        int i3;
        int i4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        final long j5;
        int i5;
        boolean z5;
        int i6;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
        ArrayList arrayList2;
        ep3 ep3Var;
        c8 c8Var;
        boolean z6;
        final eq3 eq3Var3 = this;
        int i7 = v28.s;
        boolean Y = fh2.Y(am3Var.j2);
        byte b3 = 0;
        if (!am3Var.R()) {
            long dialogId = am3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = am3Var.getMessageId();
            if (!im3.B(dialogId)) {
                if (im3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (eq3Var3.d3 == 0 || ((b = xt2.b(eq3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat O0 = eq3Var3.getMessagesController().O0(Long.valueOf(-dialogId));
                        if (messageId == 0 || O0 == null || O0.migrated_to == null) {
                            j2 = dialogId;
                        } else {
                            bundle.putLong("migrated_to", dialogId);
                            j2 = -O0.migrated_to.channel_id;
                        }
                        bundle.putLong("chat_id", -j2);
                    }
                }
                if (messageId != 0) {
                    bundle.putInt("message_id", messageId);
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Long.valueOf(dialogId));
                boolean z7 = eq3Var3.d3 == j && eq3Var3.getMessagesController().r4.W0.f && eq3Var3.getMessagesController().Q0 && eq3Var3.getMessagesController().L0 != null && eq3Var3.getMessagesController().L0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(eq3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    ep3 ep3Var2 = new ep3(eq3Var3.getParentActivity(), b3);
                    LinearLayout linearLayout3 = new LinearLayout(eq3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    ep3Var2.addView(linearLayout3);
                    int size = eq3Var3.getMessagesController().L0.size();
                    int i8 = 0;
                    c8 c8Var2 = null;
                    while (i8 < size) {
                        final ip7 ip7Var2 = (ip7) eq3Var3.getMessagesController().L0.get(i8);
                        if (ip7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            final boolean a = ip7Var2.a(k5.a(eq3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList z0 = xp4.z0(eq3Var3, ip7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            c8 c8Var3 = new c8(2, null, eq3Var3.getParentActivity(), false, false);
                            c8Var3.setChecked(a);
                            String str = ip7Var2.b;
                            TextPaint paint = c8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            ep3 ep3Var3 = ep3Var2;
                            Spannable O5 = qh7.O5(s24.m(str, paint.getFontMetricsInt(), false, null, 0), ip7Var2.c, c8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            c8Var3.setEmojiCacheType(ip7Var2.n ? 26 : 0);
                            i5 = size;
                            c8Var3.k(O5, 0, new mw4(eq3Var3.getParentActivity(), R.drawable.msg_folders, ip7Var2.m));
                            c8Var3.getTextView().setEmojiColor(eq3Var3.getThemedColor(d7c.xi));
                            c8Var3.setMinimumWidth(v28.p2);
                            z5 = Y;
                            i6 = i8;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                            arrayList2 = arrayList4;
                            ep3Var = ep3Var3;
                            c8Var = c8Var3;
                            z6 = z7;
                            dialogId = j5;
                            c8Var.setOnClickListener(new View.OnClickListener() { // from class: xn3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    ip7 ip7Var3 = ip7Var2;
                                    LongSparseIntArray longSparseIntArray = ip7Var3.j;
                                    eq3 eq3Var4 = eq3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = z0;
                                    long j7 = j5;
                                    if (z8) {
                                        ip7Var3.h.remove(Long.valueOf(j7));
                                        ip7Var3.i.add(Long.valueOf(j7));
                                        eo4.H0(ip7Var3, ip7Var3.g, ip7Var3.b, ip7Var3.c, ip7Var3.n, ip7Var3.m, ip7Var3.h, ip7Var3.i, longSparseIntArray, false, false, true, true, false, eq3Var4, null);
                                        eq3Var4.D3().k(j7, 21, Integer.valueOf(arrayList6.size()), ip7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                                                ip7Var3.i.remove(arrayList6.get(i9));
                                            }
                                            ip7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            eo4.H0(ip7Var3, ip7Var3.g, ip7Var3.b, ip7Var3.c, ip7Var3.n, ip7Var3.m, ip7Var3.h, ip7Var3.i, longSparseIntArray, false, false, true, true, false, eq3Var4, null);
                                            ip7Var3 = ip7Var3;
                                        }
                                        eq3Var4.D3().k(j6, 20, Integer.valueOf(arrayList5.size()), ip7Var3, null, null);
                                    }
                                    eq3Var4.H3(true);
                                    eq3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(c8Var);
                            eq3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            ep3Var2 = ep3Var;
                            Y = z5;
                            z7 = z6;
                            size = i5;
                            c8Var2 = c8Var;
                            i8 = i6 + 1;
                            arrayList3 = arrayList2;
                        }
                        arrayList2 = arrayList3;
                        i5 = size;
                        z5 = Y;
                        i6 = i8;
                        c8Var = c8Var2;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                        ep3Var = ep3Var2;
                        z6 = z7;
                        dialogId = j5;
                        eq3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        ep3Var2 = ep3Var;
                        Y = z5;
                        z7 = z6;
                        size = i5;
                        c8Var2 = c8Var;
                        i8 = i6 + 1;
                        arrayList3 = arrayList2;
                    }
                    arrayList = arrayList3;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                    z = Y;
                    c8 c8Var4 = c8Var2;
                    ep3 ep3Var4 = ep3Var2;
                    z2 = z7;
                    b2 = 2;
                    if (c8Var4 != null) {
                        c8Var4.o(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        linearLayout = linearLayout2;
                    } else {
                        l8 l8Var = new l8(d7c.B8, getResourceProvider(), getParentActivity());
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        c8 c8Var5 = new c8(getParentActivity(), true, false);
                        c8Var5.k(uo6.M0(2131753710, null), R.drawable.ic_ab_back, null);
                        c8Var5.setMinimumWidth(v28.p2);
                        c8Var5.setOnClickListener(new vk3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr5, b2));
                        linearLayout2.addView(c8Var5);
                        linearLayout2.addView(l8Var, eff.o(-1, 8));
                        linearLayout2.addView(ep3Var4);
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        linearLayout = linearLayout2;
                    }
                } else {
                    arrayList = arrayList3;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                    z = Y;
                    z2 = z7;
                    b2 = 2;
                    linearLayout = null;
                }
                e[] eVarArr = new e[1];
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, z2 ? (byte) 3 : b2, getResourceProvider(), getParentActivity());
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0] = actionBarPopupWindow$ActionBarPopupWindowLayout;
                if (z2) {
                    int[] iArr = {actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout)};
                    c8 c8Var6 = new c8(getParentActivity(), true, false);
                    c8Var6.k(uo6.M0(2131750735, null), R.drawable.msg_addfolder, null);
                    c8Var6.setMinimumWidth(v28.p2);
                    c8Var6.setOnClickListener(new wk3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new uq2(eVarArr, (byte) 27));
                }
                if (z) {
                    eq3Var = this;
                    c = 0;
                } else {
                    c8 c8Var7 = new c8(getParentActivity(), !z2, false);
                    if (am3Var.getHasUnread()) {
                        c8Var7.k(uo6.M0(2131748320, null), R.drawable.msg_markread, null);
                    } else {
                        c8Var7.k(uo6.M0(2131748319, null), R.drawable.msg_markunread, null);
                    }
                    c8Var7.setMinimumWidth(v28.p2);
                    eq3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    c8Var7.setOnClickListener(new yh(eq3Var, am3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) eq3Var.getMessagesController().W.f(dialogId);
                int i9 = eq3Var.i0[c].s;
                boolean z8 = (i9 == 7 || i9 == 8) && (!eq3Var.actionBar.E() || eq3Var.actionBar.F(null));
                if (z8) {
                    j3 = dialogId;
                    ip7Var = eq3Var.getMessagesController().Q[eq3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    ip7Var = null;
                }
                if (eq3Var.P3(dialog)) {
                    zArr = zArr2;
                    r5 = 0;
                } else {
                    ArrayList Y0 = eq3Var.getMessagesController().Y0(eq3Var.b3);
                    int size2 = Y0.size();
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        if (i10 >= size2) {
                            zArr = zArr2;
                            z4 = z8;
                            break;
                        }
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) Y0.get(i10);
                        ArrayList arrayList5 = Y0;
                        if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                            zArr = zArr2;
                            if (!eq3Var.P3(dialog2)) {
                                z4 = z8;
                                if (!eq3Var.getMessagesController().K2(dialog2.id, false)) {
                                    break;
                                }
                                i10++;
                                Y0 = arrayList5;
                                zArr2 = zArr;
                                z8 = z4;
                            } else if (im3.B(dialog2.id)) {
                                i12++;
                            } else {
                                i11++;
                            }
                        } else {
                            zArr = zArr2;
                        }
                        z4 = z8;
                        i10++;
                        Y0 = arrayList5;
                        zArr2 = zArr;
                        z8 = z4;
                    }
                    if (dialog == null || eq3Var.P3(dialog)) {
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                    } else {
                        boolean B = im3.B(j3);
                        int i13 = !B ? 1 : 0;
                        if (ip7Var == null || !ip7Var.h.contains(Long.valueOf(j3))) {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 0;
                        } else {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 1;
                        }
                    }
                    int f = (!z4 || ip7Var == null) ? (eq3Var.b3 == 0 && ip7Var == null) ? eq3Var.getUserConfig().p() ? eq3Var.getMessagesController().r4.n1.f() : eq3Var.getMessagesController().r4.m1.f() : eq3Var.getUserConfig().p() ? eq3Var.getMessagesController().j3 : eq3Var.getMessagesController().i3 : 100 - ip7Var.h.size();
                    boolean z9 = i3 + i12 <= f && (i4 + i11) - i2 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                }
                if (zArr[r5]) {
                    c8 c8Var8 = new c8(eq3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (eq3Var.P3(dialog)) {
                        c8Var8.k(uo6.M0(2131743293, null), R.drawable.msg_unpin, null);
                    } else {
                        c8Var8.k(uo6.M0(2131746809, null), R.drawable.msg_pin, null);
                    }
                    c8Var8.setMinimumWidth(v28.p2);
                    long j7 = j3;
                    wq0 wq0Var = new wq0(eq3Var, ip7Var, dialog, j7, (byte) 2);
                    eq3Var2 = eq3Var;
                    j4 = j7;
                    c8Var8.setOnClickListener(wq0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var8);
                } else {
                    eq3Var2 = eq3Var;
                    j4 = j3;
                }
                if (im3.D(j4) && lvc.D(eq3Var2.getMessagesController().b2(Long.valueOf(j4)))) {
                    z3 = true;
                    i = 0;
                } else {
                    c8 c8Var9 = new c8(eq3Var2.getParentActivity(), false, false);
                    if (eq3Var2.getMessagesController().t2(j4, 0L, null)) {
                        c8Var9.k(uo6.M0(2131743298, null), R.drawable.msg_unmute, null);
                    } else {
                        c8Var9.k(uo6.M0(2131747948, null), R.drawable.msg_mute, null);
                    }
                    c8Var9.setMinimumWidth(v28.p2);
                    z3 = true;
                    c8Var9.setOnClickListener(new c10(eq3Var2, j4, true ? 1 : 0));
                    i = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var9);
                }
                if (z) {
                    if (eq3Var2.s2 != null) {
                        eq3Var2.getNotificationCenter().k(i7, new Object[i]);
                    }
                    eq3Var2.U4();
                    eq3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    eq3 eq3Var4 = new eq3(bundle2);
                    Point point = cn.q;
                    if (point.x > point.y) {
                        eVarArr[0] = eq3Var4;
                        eq3Var2.presentFragmentAsPreview(eq3Var4);
                        return false;
                    }
                    eVarArr[0] = eq3Var4;
                    eq3Var2.presentFragmentAsPreviewWithMenu(eq3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                    return false;
                }
                c8 c8Var10 = new c8(eq3Var2.getParentActivity(), i, z3);
                c8Var10.setIconColor(eq3Var2.getThemedColor(d7c.j7));
                int i14 = d7c.k7;
                c8Var10.setTextColor(eq3Var2.getThemedColor(i14));
                c8Var10.i(0.12f, i14);
                c8Var10.k(uo6.M0(2131751521, null), R.drawable.msg_delete, null);
                c8Var10.setMinimumWidth(v28.p2);
                c8Var10.setOnClickListener(new wk3(eq3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var10);
                if (!eq3Var2.getMessagesController().C(bundle, eq3Var2, null, null)) {
                    return false;
                }
                if (eq3Var2.s2 != null) {
                    eq3Var2.getNotificationCenter().k(i7, new Object[0]);
                }
                eq3Var2.U4();
                eq3Var2.parentLayout.setHighlightActionButtons(true);
                wx1 wx1Var = new wx1(bundle);
                Point point2 = cn.q;
                if (point2.x > point2.y) {
                    eVarArr[0] = wx1Var;
                    eq3Var2.presentFragmentAsPreview(wx1Var);
                    return true;
                }
                eVarArr[0] = wx1Var;
                eq3Var2.presentFragmentAsPreviewWithMenu(wx1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                wx1Var.ra = true;
                try {
                    wx1Var.t1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (am3Var.getCurrentDialogFolderId() == 1) {
            J4(am3Var);
            return false;
        }
        return false;
    }

    public boolean l3() {
        return this.W0 == 10;
    }

    public final void l4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            vjd.a(getParentActivity(), new se(this, tL_attachMenuBot, launchActivity, (byte) 14), null);
        } else {
            LaunchActivity.H0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        }
    }

    public final void l5(boolean z) {
        byte b = 1;
        this.c.a(z, true);
        if (this.q0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.Y3;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Y3 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.Y3 = animatorSet2;
        animatorSet2.setDuration(180L);
        t7 t7Var = this.q0;
        if (z) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setSelected(false);
            Drawable background = this.q0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.q0, (Property<t7, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.Y3.playTogether(arrayList);
        this.Y3.addListener(new cp3(this, z, b));
        this.Y3.start();
    }

    public final void m3() {
        if (!cn.S1()) {
            this.a2 = true;
            return;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.t(true);
        }
        TLObject tLObject = this.c2;
        if (tLObject != null) {
            lp3 lp3Var = this.G0;
            if (lp3Var != null) {
                lp3Var.h0.Q(this.b2, tLObject);
            }
            this.c2 = null;
        }
    }

    public final /* synthetic */ void m4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        rz0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void m5() {
        if (this.E0 || !getMessagesController().Q0 || !getMessagesController().s3 || this.D0 == null || !getMessagesController().V0().isEmpty() || this.isPaused || !getUserConfig().T || this.inPreviewMode) {
            return;
        }
        SharedPreferences g1 = cq7.g1();
        if (g1.getBoolean("filterhint", false)) {
            return;
        }
        g1.edit().putBoolean("filterhint", true).apply();
        cn.h3(new en3(this, (byte) 2), 1000L);
    }

    public final void n3() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || !aVar.r0) {
            return;
        }
        aVar.t(true);
        this.v3 = false;
        A5(true, true);
    }

    public final /* synthetic */ void n4(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.z3 = floatValue;
        this.i0[0].setTranslationY((-f) * floatValue);
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.z3);
            }
        }
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        h3();
        Z2();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n5() {
        int i;
        int i2;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2;
        LaunchActivity launchActivity;
        byte b;
        float f;
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        in3 in3Var;
        bk3 bk3Var;
        c8 c8Var;
        z6c z6cVar;
        int intValue;
        Integer num;
        int i3;
        d76 K = d76.K(this, this.o0);
        int i4 = d7c.u8;
        K.V(getThemedColor(i4), getThemedColor(i4));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.d3 != 0) {
            if (fh2.N(this.e3)) {
                K.b(R.drawable.msg_customize, uo6.M0(2131751836, null), new en3(this, b2), false);
                K.k();
            }
            K.h(new en3(this, (byte) 11), uo6.M0(2131751835, null), this.e3.collapsed_in_dialogs);
            K.h(new en3(this, (byte) 12), uo6.M0(2131751834, null), !this.e3.collapsed_in_dialogs);
            K.c0();
            K.a0(-cn.M(64.0f));
            return;
        }
        if (N3()) {
            K.b(R.drawable.msg_customize, uo6.M0(2131754096, null), new en3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, uo6.M0(2131748918, null), new en3(this, (byte) 14), false);
            K.c0();
            K.a0(-cn.M(64.0f));
            return;
        }
        z6c z6cVar2 = this.resourceProvider;
        if (z6cVar2 != null ? z6cVar2.a() : d7c.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743749;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743748;
        }
        K.b(i, uo6.M0(i2, null), new en3(this, (byte) 15), false);
        K.k();
        byte b4 = 16;
        K.b(R.drawable.msg_contacts, uo6.M0(2131751703, null), new en3(this, b4), false);
        K.b(R.drawable.msg_calls, uo6.M0(2131752539, null), new en3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, uo6.M0(2131747907, null), new en3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, uo6.M0(2131745463, null), new en3(this, (byte) 19), false);
        a aVar = a.a;
        byte b5 = 2;
        if (getMessagesController().r4.B0.f) {
            K.b(R.drawable.ic_gram, uo6.M0(2131742638, null), new en3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = i57.e0(yuc.w0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i5 = 0;
                while (i5 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i5);
                    i5++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        in3 in3Var2 = new in3(this, tL_attachMenuBot2, launchActivity2, b3);
                        bk3 bk3Var2 = new bk3(this, tL_attachMenuBot2, b5);
                        z6c z6cVar3 = K.d;
                        b = b4;
                        if (K.e == null) {
                            arrayList2 = arrayList3;
                            launchActivity = launchActivity2;
                        } else {
                            int i6 = d7c.z8;
                            f = f2;
                            int i7 = d7c.y8;
                            c8 c8Var2 = new c8(0, K.d, K.e, false, false);
                            c8Var2.setPadding(cn.M(18.0f), b3, cn.M(18.0f), b3);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = w3c.b(str);
                            }
                            Pattern pattern = i57.X1;
                            ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList4 = tL_attachMenuBot2.icons;
                            int size2 = arrayList4.size();
                            arrayList2 = arrayList3;
                            int i8 = 0;
                            while (true) {
                                if (i8 >= size2) {
                                    launchActivity = launchActivity2;
                                    tL_attachMenuBotIcon = null;
                                    break;
                                }
                                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = arrayList4.get(i8);
                                int i9 = i8 + 1;
                                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon3 = tL_attachMenuBotIcon2;
                                launchActivity = launchActivity2;
                                if (tL_attachMenuBotIcon3.name.equals("android_side_menu_static")) {
                                    tL_attachMenuBotIcon = tL_attachMenuBotIcon3;
                                    break;
                                } else {
                                    i8 = i9;
                                    launchActivity2 = launchActivity;
                                }
                            }
                            if (tL_attachMenuBotIcon != null) {
                                jzb f3 = fw3.f(tL_attachMenuBotIcon.icon, d7c.W6, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.D0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : d7c.u0(i6, z6cVar3), PorterDuff.Mode.SRC_IN);
                                }
                                tz5 b6 = tz5.b(tL_attachMenuBotIcon.icon);
                                in3Var = in3Var2;
                                c8Var = c8Var2;
                                z6cVar = z6cVar3;
                                bk3Var = bk3Var2;
                                c8Var.l(charSequence, b6, "24_24", f3, tL_attachMenuBot2);
                                yg0 yg0Var = c8Var.h;
                                if (yg0Var != null) {
                                    yg0Var.setLayoutParams(eff.e(24, 24, (uo6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                in3Var = in3Var2;
                                bk3Var = bk3Var2;
                                c8Var = c8Var2;
                                z6cVar = z6cVar3;
                                c8Var.k(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.C0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.D0 == null) {
                                c8Var.c(i7, i6);
                                Integer num4 = K.D0;
                                c8Var.setIconColorImage(num4 == null ? num4.intValue() : d7c.u0(i6, z6cVar));
                                num = K.E0;
                                if (num == null) {
                                    c8Var.setSelectorColor(num.intValue());
                                } else {
                                    c8Var.i(0.12f, i7);
                                }
                                c8Var.setOnClickListener(new o46(K, in3Var, (byte) 1));
                                c8Var.setOnLongClickListener(new u0(K, bk3Var, (byte) 4));
                                i3 = K.j0;
                                if (i3 <= 0) {
                                    c8Var.setMinimumWidth(cn.M(i3));
                                    K.r(c8Var, eff.o(K.j0, -2));
                                } else {
                                    K.r(c8Var, eff.o(-1, -2));
                                }
                                b4 = b;
                                f2 = f;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                b5 = 2;
                                b3 = 0;
                            } else {
                                intValue = d7c.u0(i7, z6cVar);
                            }
                            Integer num5 = K.D0;
                            c8Var.d(intValue, num5 != null ? num5.intValue() : d7c.u0(i6, z6cVar));
                            Integer num42 = K.D0;
                            c8Var.setIconColorImage(num42 == null ? num42.intValue() : d7c.u0(i6, z6cVar));
                            num = K.E0;
                            if (num == null) {
                            }
                            c8Var.setOnClickListener(new o46(K, in3Var, (byte) 1));
                            c8Var.setOnLongClickListener(new u0(K, bk3Var, (byte) 4));
                            i3 = K.j0;
                            if (i3 <= 0) {
                            }
                            b4 = b;
                            f2 = f;
                            arrayList3 = arrayList2;
                            launchActivity2 = launchActivity;
                            b5 = 2;
                            b3 = 0;
                        }
                    } else {
                        arrayList2 = arrayList3;
                        launchActivity = launchActivity2;
                        b = b4;
                    }
                    f = f2;
                    b4 = b;
                    f2 = f;
                    arrayList3 = arrayList2;
                    launchActivity2 = launchActivity;
                    b5 = 2;
                    b3 = 0;
                }
            }
        }
        float f4 = f2;
        if (getMessagesController().w()) {
            K.b(R.drawable.msg_settings_old, uo6.M0(2131745051, null), new en3(this, (byte) 10), false);
        }
        c8 c8Var3 = this.s0;
        if (c8Var3 != null) {
            f8c.X(c8Var3.b, d7c.Ji, getResourceProvider());
            this.s0.setOnClickListener(new wk3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().q3 && !xwa.v1.isEmpty())) {
                K.k();
                K.c(this.s0);
            }
        }
        K.c0();
        K.a0(-cn.M(f4));
    }

    public final void o3(String str) {
        if (this.actionBar.e(str)) {
            return;
        }
        s6 v = this.actionBar.v(str);
        boolean z = this.a0;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.n1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.l1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.l1.setImageDrawable(new ag0(true));
            f8c.s(this.l1, d7c.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = d7c.t8;
            f8c.R(imageView2, d7c.d0(getThemedColor(i), 1, -1), null, f8c.M(i), getResourceProvider());
            this.l1.setOnClickListener(new jn3(this, b));
            v.addView(this.l1, eff.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(v.getContext());
        this.m1 = numberTextView;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(cn.o());
        this.m1.setTextColor(getThemedColor(d7c.s8));
        v.addView(this.m1, eff.m(1.0f, 0, -1, this.a0 ? 18 : 72, 0, 0));
        this.m1.setOnTouchListener(new v72((byte) 3));
        this.p1 = v.f(100, R.drawable.msg_pin, cn.M(48.0f));
        this.q1 = v.f(v28.o1, R.drawable.msg_mute, cn.M(48.0f));
        this.r1 = v.f(v28.r1, R.drawable.msg_archive, cn.M(48.0f));
        this.o1 = v.g(v28.m1, R.drawable.msg_delete, cn.M(48.0f), uo6.M0(2131751521, null));
        t7 g = v.g(0, R.drawable.ic_ab_other, cn.M(48.0f), uo6.M0(2131754834, null));
        v.addView(new View(getParentActivity()), eff.o(5, -1));
        this.v1 = g.e(v28.p1, R.drawable.msg_archive, uo6.M0(2131754125, null));
        this.s1 = g.e(v28.s1, R.drawable.msg_pin, uo6.M0(2131751376, null));
        this.t1 = g.e(v28.t1, R.drawable.msg_addfolder, uo6.M0(2131750735, null));
        this.u1 = g.e(v28.u1, R.drawable.msg_removefolder, uo6.M0(2131750633, null));
        this.x1 = g.e(101, R.drawable.msg_markread, uo6.M0(2131748320, null));
        this.w1 = g.e(v28.n1, R.drawable.msg_clear, uo6.M0(2131752012, null));
        this.y1 = g.e(v28.q1, R.drawable.msg_block, uo6.M0(2131753646, null));
        this.q1.setOnLongClickListener(new on3(this, b2));
        arrayList.add(this.p1);
        arrayList.add(this.r1);
        arrayList.add(this.q1);
        arrayList.add(this.o1);
        arrayList.add(g);
        x5(false);
    }

    public final /* synthetic */ void o4() {
        presentFragment(new PrivacySettingsActivity());
        cn.j3(this.parentLayout, "newChatsRow");
    }

    public final void o5() {
        if (this.b4 == null) {
            for (String str : getMessagesController().A3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = uo6.M0(2131748961, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = cn.W2(uo6.M0(2131748962, null));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(uo6.M0(2131749192, null), new kn3(this, (byte) 5));
                    showDialog(efVar, new gn3(this, (byte) 1));
                    this.b4 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (!this.K3.c() || !this.K3.getFragment().onBackPressed(z)) {
            d76 d76Var = this.P0;
            if (d76Var == null) {
                sp3 sp3Var = this.D0;
                if (sp3Var == null || !sp3Var.n) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (aVar == null || !aVar.E()) {
                        if (!this.b.f) {
                            sp3 sp3Var2 = this.D0;
                            if (sp3Var2 != null && sp3Var2.getVisibility() == 0 && !this.m3) {
                                sp3 sp3Var3 = this.D0;
                                if (!sp3Var3.T && !this.r3) {
                                    ArrayList arrayList = sp3Var3.h;
                                    if (!arrayList.isEmpty() && sp3Var3.P != ((vo4) arrayList.get(0)).a) {
                                        if (z) {
                                            sp3 sp3Var4 = this.D0;
                                            ArrayList arrayList2 = sp3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                sp3Var4.i((vo4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            mo3 mo3Var = this.G1;
                            if (mo3Var == null || !mo3Var.Z0()) {
                                to3 to3Var = this.I0;
                                if (to3Var.S != 0 || to3Var.W.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                to3Var.h.E0(0);
                                return false;
                            }
                            if (z) {
                                this.G1.Q0(true);
                            }
                        } else if (z) {
                            this.b0.r.getText().clear();
                            this.c0.b(false);
                            this.b0.r.clearFocus();
                            return false;
                        }
                    } else if (z) {
                        lp3 lp3Var = this.G0;
                        if (lp3Var != null && lp3Var.getVisibility() == 0) {
                            this.G0.R(false);
                        }
                        H3(true);
                        return false;
                    }
                } else if (z) {
                    sp3Var.setIsEditing(false);
                    l5(false);
                    return false;
                }
            } else if (z) {
                d76Var.v();
                this.P0 = null;
                return false;
            }
        } else if (z) {
            this.K3.a();
            lp3 lp3Var2 = this.G0;
            if (lp3Var2 != null) {
                lp3Var2.S();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        wb wbVar;
        sp3 sp3Var;
        if (this.a2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.t(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                lp3 lp3Var = this.G0;
                if (lp3Var != null) {
                    lp3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (sp3Var = this.D0) != null && sp3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.R);
            int currentActionBarHeight = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.i0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        if (!isInPreviewMode() && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        e3();
        this.v0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (N3()) {
            SharedPreferences g1 = cq7.g1();
            boolean z = g1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                cq7.g1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                g1.edit().putBoolean("archivehint", false).commit();
                j5();
            }
        }
        if (this.v0 && !this.w0 && this.t0 != null && this.U3 && (h03.w() || !getContactsController().i0.isEmpty())) {
            this.w0 = true;
            this.v0 = false;
            this.t0.y();
        }
        cn.h3(new pn3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        d76 d76Var = this.P0;
        if (d76Var != null) {
            d76Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        ef efVar;
        super.onDialogDismiss(dialog);
        if (this.b3 == 0 && this.d3 == 0 && (efVar = this.Y1) != null && dialog == efVar && getParentActivity() != null) {
            J2(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.q2 = bundle.getBoolean("onlySelect", false);
            this.r2 = this.arguments.getBoolean("canSelectTopics", false);
            this.v2 = this.arguments.getBoolean("cantSendToChannels", false);
            this.W0 = this.arguments.getInt("dialogsType", 0);
            this.S0 = this.arguments.getBoolean("quote", false);
            this.R0 = this.arguments.getBoolean("reply_to", false);
            this.T0 = this.arguments.getLong("reply_to_author", 0L);
            this.U0 = this.arguments.getLong("reply_to_channel_direct", 0L);
            this.V0 = this.arguments.getLong("forward_into_channel", 0L);
            this.k2 = this.arguments.getString("selectAlertString");
            this.l2 = this.arguments.getString("selectAlertStringGroup");
            this.m2 = this.arguments.getString("addToGroupAlertString");
            this.w2 = this.arguments.getBoolean("allowSwitchAccount");
            this.x2 = this.arguments.getBoolean("checkCanWrite", true);
            this.y2 = this.arguments.getBoolean("afterSignup", false);
            this.b3 = this.arguments.getInt("folderId", 0);
            long j = this.arguments.getLong("community_id", 0L);
            this.d3 = j;
            if (j != 0) {
                this.e3 = getMessagesController().O0(Long.valueOf(this.d3));
                this.f3 = getMessagesController().P0(this.d3);
            }
            this.n2 = this.arguments.getBoolean("resetDelegate", true);
            this.X0 = this.arguments.getInt("messagesCount", 0);
            this.Y0 = this.arguments.getInt("hasPoll", 0);
            this.Z0 = this.arguments.getBoolean("hasInvoice", false);
            this.z2 = this.arguments.getBoolean("showSetPasswordConfirm", this.z2);
            this.arguments.getInt("otherwiseRelogin");
            this.A2 = this.arguments.getBoolean("allowGroups", true);
            this.B2 = this.arguments.getBoolean("allowMegagroups", true);
            this.C2 = this.arguments.getBoolean("allowLegacyGroups", true);
            this.D2 = this.arguments.getBoolean("allowChannels", true);
            this.E2 = this.arguments.getBoolean("allowUsers", true);
            this.F2 = this.arguments.getBoolean("allowBots", true);
            this.G2 = this.arguments.getBoolean("closeFragment", true);
            this.J = this.arguments.getBoolean("allowGlobalSearch", true);
            this.a0 = this.arguments.getBoolean("hasMainTabs", false);
            byte[] byteArray = this.arguments.getByteArray("requestPeerType");
            if (byteArray != null) {
                try {
                    SerializedData serializedData = new SerializedData(byteArray);
                    this.K = TLRPC.RequestPeerType.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                } catch (Exception unused) {
                }
            }
            this.L = this.arguments.getLong("requestPeerBotId", 0L);
        }
        if (this.W0 == 0) {
            this.Z1 = cq7.h1().getBoolean("askAboutContacts", true);
            xwa.t();
        }
        v28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new qqa(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.d(v28.r4);
            if (!this.q2) {
                this.O3.d(v28.R4);
                this.O3.d(v28.J4);
                this.O3.b(v28.S2);
                this.O3.b(v28.f2);
            }
            qqa qqaVar = this.O3;
            qqaVar.b(v28.r);
            qqaVar.b(v28.P2);
            qqaVar.b(v28.Q2);
            qqaVar.b(v28.R2);
            qqaVar.b(2);
            qqaVar.b(v28.a0);
            qqaVar.b(v28.N);
            qqaVar.b(v28.J2);
            qqaVar.b(v28.j0);
            qqaVar.b(v28.h0);
            qqaVar.b(v28.I);
            qqaVar.b(v28.J);
            qqaVar.b(v28.L);
            qqaVar.b(v28.R0);
            qqaVar.b(v28.u0);
            qqaVar.b(v28.z5);
            qqaVar.b(v28.U0);
            qqaVar.b(v28.V1);
            qqaVar.b(v28.k5);
            qqaVar.b(v28.L2);
            qqaVar.b(v28.f0);
            qqaVar.b(v28.u1);
            qqaVar.b(v28.h5);
            qqaVar.b(v28.i5);
            qqaVar.b(v28.M);
            qqaVar.b(v28.v5);
            qqaVar.b(v28.o5);
            this.O3.d(v28.p0);
        }
        qqa qqaVar2 = this.O3;
        qqaVar2.b(v28.v);
        qqaVar2.b(v28.b5);
        qqaVar2.b(v28.j5);
        qqaVar2.b(v28.V);
        qqaVar2.b(v28.U4);
        qqaVar2.b(v28.C5);
        qqaVar2.b(v28.E5);
        qqaVar2.b(v28.c3);
        qqaVar2.b(v28.g3);
        qqaVar2.b(v28.p5);
        qqaVar2.b(v28.E3);
        qqaVar2.b(v28.G3);
        qqaVar2.b(v28.b6);
        qqaVar2.b(v28.c6);
        qqaVar2.b(v28.W3);
        qqaVar2.b(v28.X3);
        if (this.W0 == 0) {
            this.O3.b(v28.I5);
            this.O3.b(v28.R1);
        }
        F4(getAccountInstance());
        uob S1 = getMessagesController().S1();
        if (!S1.A) {
            S1.V();
            if (!S1.s) {
                ConnectionsManager.getInstance(S1.a).sendRequest(new TLMethod_stories_getAllReadPeerStories(), new ynb(S1, (byte) 4));
            }
        }
        getMessagesController().o3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            ge3 ge3Var = this.a4;
            if (ge3Var.getParent() != null) {
                ((ViewGroup) ge3Var.getParent()).removeView(ge3Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            uob S12 = getMessagesController().S1();
            if (S12.z) {
                S12.S(true);
            }
        } else {
            getMessagesController().S1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            qaa J1 = getMessagesController().J1();
            if (!J1.e) {
                J1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().j3(0, this.d3, true);
        }
        km0 a = km0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = e41.a;
                z = j3 > 43200000;
            }
            if (!z) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(a.b);
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(currentTimeMillis);
                z = (calendar.get(5) == calendar2.get(5) && calendar.get(2) == calendar2.get(2) && calendar.get(1) == calendar2.get(1)) ? false : true;
            }
            if (z) {
                a.e = true;
                ConnectionsManager.getInstance(a.a).sendRequest(new TLMethod_contacts_getBirthdays(), new ug(a, (byte) 3));
            }
        }
        this.r4 = this.a0 ? cn.M(72.0f) : 0;
        this.s4 = this.a0 ? cn.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        cn.r(this.W3);
        cn.r(this.T3);
        this.S3.P();
        super.onFragmentDestroy();
        qqa qqaVar = this.O3;
        if (qqaVar != null) {
            qqaVar.a();
            this.O3 = null;
        }
        mo3 mo3Var = this.G1;
        if (mo3Var != null) {
            mo3Var.m1();
        }
        swa swaVar = this.L2;
        if (swaVar != null) {
            swaVar.j();
        }
        bk3 bk3Var = this.M2;
        if (bk3Var != null) {
            cn.r(bk3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.u3.e();
        this.H2 = null;
        int i = e95.k1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            mo3 mo3Var = this.G1;
            int i = 0;
            if (mo3Var == null || !mo3Var.Z0()) {
                while (true) {
                    dq3[] dq3VarArr = this.i0;
                    if (i >= dq3VarArr.length) {
                        break;
                    }
                    dq3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(f);
                    u51 u51Var = this.t3;
                    if (u51Var != null) {
                        u51Var.l();
                    }
                }
                lp3 lp3Var = this.G0;
                if (lp3Var != null) {
                    lp3Var.setTranslationY(this.N0 + this.M0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                dq3[] dq3VarArr2 = this.i0;
                if (i >= dq3VarArr2.length) {
                    break;
                }
                dq3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(0.0f);
                u51 u51Var2 = this.t3;
                if (u51Var2 != null) {
                    u51Var2.l();
                }
            }
            lp3 lp3Var2 = this.G0;
            if (lp3Var2 != null) {
                lp3Var2.setTranslationY(this.M0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        cn.r(this.T3);
        this.S3.P();
        u51 u51Var = this.W;
        if (u51Var != null) {
            u51Var.b();
            this.W = null;
        }
        wo3 wo3Var = this.K3;
        if (wo3Var != null) {
            wo3Var.r = true;
            dp3 dp3Var = wo3Var.a;
            if (dp3Var != null) {
                dp3Var.onPause();
            }
        }
        d76 d76Var = this.P0;
        if (d76Var != null) {
            d76Var.v();
        }
        mo3 mo3Var = this.G1;
        if (mo3Var != null) {
            mo3Var.o1();
        }
        int i = 0;
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        setBulletinDelegate(null);
        if (this.i0 == null) {
            return;
        }
        while (true) {
            dq3[] dq3VarArr = this.i0;
            if (i >= dq3VarArr.length) {
                return;
            }
            dq3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        vd0 vd0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (vd0Var = FilesMigrationService.e) == null) {
                    return;
                }
                vd0Var.z0();
                return;
            }
            return;
        }
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (iArr.length > i3) {
                String str = strArr[i3];
                str.getClass();
                switch (str) {
                    case "android.permission.POST_NOTIFICATIONS":
                        if (iArr[i3] == 0) {
                            t48.n(this.currentAccount).Y();
                            break;
                        } else {
                            e48.z0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            sz5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            cn.g3(new pn3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = cq7.h1().edit();
                            this.Z1 = false;
                            edit.putBoolean("askAboutContacts", false).commit();
                            break;
                        }
                }
            }
        }
        if (this.E0) {
            this.E0 = false;
            m5();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        eq3 eq3Var;
        dq3 dq3Var;
        jo3 jo3Var;
        lea leaVar;
        wb wbVar;
        super.onResume();
        E4();
        to3 to3Var = this.I0;
        if (to3Var != null) {
            ArrayList arrayList = to3Var.y;
            uob uobVar = to3Var.s;
            uobVar.k(uobVar.g);
            uobVar.k(uobVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = uobVar.x(((zm3) arrayList.get(i)).c);
                if (x != null) {
                    uobVar.Z(x);
                }
            }
        }
        wo3 wo3Var = this.K3;
        if (wo3Var != null) {
            wo3Var.r = false;
            dp3 dp3Var = wo3Var.a;
            if (dp3Var != null) {
                dp3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).w() && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        if (this.i0 != null) {
            int i2 = 0;
            while (true) {
                dq3[] dq3VarArr = this.i0;
                if (i2 >= dq3VarArr.length) {
                    break;
                }
                dq3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().n5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    dq3[] dq3VarArr2 = this.i0;
                    if (i3 >= dq3VarArr2.length) {
                        break;
                    }
                    dq3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        N5(-1, false);
        mo3 mo3Var = this.G1;
        if (mo3Var != null) {
            mo3Var.p1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().E(4);
        }
        lp3 lp3Var = this.G0;
        if (lp3Var != null && (leaVar = lp3Var.h0) != null) {
            leaVar.f();
        }
        boolean z = this.y2 || getUserConfig().d0 == null;
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        if (z && this.b3 == 0 && this.d3 == 0 && this.h2 && !this.q2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.h2 = false;
                boolean z2 = parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0;
                int i4 = Build.VERSION.SDK_INT;
                boolean z3 = (i4 <= 28 || e41.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                eq3Var = this;
                sz2 sz2Var = new sz2(eq3Var, z4, z2, z3, parentActivity);
                if (eq3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                cn.h3(sz2Var, j);
            } else {
                eq3Var = this;
            }
        } else {
            eq3Var = this;
            if (!eq3Var.q2 && eq3Var.b3 == 0 && eq3Var.d3 == 0 && wqf.b() && !wqf.a()) {
                if (eq3Var.getParentActivity() == null) {
                    return;
                }
                if (!cq7.h1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eq3Var.getParentActivity());
                    int i5 = d7c.F5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, eq3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, eq3Var.getResourceProvider());
                    String M0 = uo6.M0(2131746863, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.X = M0;
                    alertDialog$Builder.j(uo6.M0(2131746865, null), new kn3(eq3Var, b));
                    alertDialog$Builder.g(uo6.M0(2131751695, null), new kf3((byte) 22));
                    eq3Var.showDialog(efVar);
                }
            } else if (eq3Var.b3 == 0 && eq3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (eq3Var.getParentActivity() == null) {
                    return;
                }
                if (!cq7.h1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eq3Var.getParentActivity());
                    int i6 = d7c.F5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, eq3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, eq3Var.getResourceProvider());
                    String M02 = uo6.M0(2131746879, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.X = M02;
                    alertDialog$Builder2.j(uo6.M0(2131746865, null), new kn3(eq3Var, (byte) 9));
                    alertDialog$Builder2.g(uo6.M0(2131751695, null), new kf3((byte) 23));
                    eq3Var.showDialog(efVar2);
                }
            }
        }
        eq3Var.m5();
        if (eq3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                dq3[] dq3VarArr3 = eq3Var.i0;
                if (i7 >= dq3VarArr3.length) {
                    break;
                }
                dq3 dq3Var2 = dq3VarArr3[i7];
                if (dq3Var2.s == 0 && dq3Var2.w == 2 && dq3Var2.c.K0() == 0 && eq3Var.F3()) {
                    eq3Var.i0[i7].c.g1(1, (int) eq3Var.R);
                }
                dq3[] dq3VarArr4 = eq3Var.i0;
                if (i7 == 0) {
                    dq3VarArr4[i7].d.getClass();
                } else {
                    dq3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        eq3Var.o5();
        eq3Var.setBulletinDelegate(new k00(eq3Var, (byte) 10));
        if (eq3Var.v3) {
            cn.Z2(eq3Var.getParentActivity(), eq3Var.classGuid);
        }
        eq3Var.O5(0, false);
        eq3Var.E5(false, true);
        eq3Var.M5(false);
        eq3Var.U2();
        eq3Var.e3();
        if (eq3Var.D0 == null || (dq3Var = eq3Var.i0[0]) == null || (jo3Var = dq3Var.d) == null) {
            return;
        }
        int i8 = jo3Var.h;
        if (i8 == 7 || i8 == 8) {
            ip7 ip7Var = eq3Var.getMessagesController().Q[i8 != 7 ? (char) 1 : (char) 0];
            if (ip7Var != null) {
                eq3Var.D0.k(ip7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (xwa.o() <= 0) {
            boolean z2 = e41.a;
        } else if (this.i4 && this.j4 == null) {
            h5(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(d7c.X5));
            O2();
            z5();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        eq3 eq3Var;
        wo3 wo3Var = this.K3;
        if (wo3Var == null || !wo3Var.c()) {
            if (z && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
                this.O0.setVisibility(8);
                this.O0.setBackground(null);
            }
            if (z && this.y2) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                if (getParentActivity() instanceof LaunchActivity) {
                    ((LaunchActivity) getParentActivity()).z0.c(false);
                }
            }
        } else {
            this.K3.getFragment().onTransitionAnimationEnd(z, z2);
        }
        if (!z && (eq3Var = this.c3) != null) {
            eq3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        wo3 wo3Var = this.K3;
        if (wo3Var == null || !wo3Var.c()) {
            wb wbVar = this.O0;
            if (wbVar != null && wbVar.getVisibility() == 0) {
                wb wbVar2 = this.O0;
                if (z) {
                    wbVar2.setAlpha(1.0f - f);
                } else {
                    wbVar2.setAlpha(f);
                }
            }
        } else {
            this.K3.getFragment().onTransitionAnimationProgress(z, f);
        }
        e3();
    }

    public final void p3() {
        lp3 lp3Var = this.G0;
        if ((lp3Var != null && lp3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        lp3 lp3Var2 = new lp3(this, getParentActivity(), this, this.s2 != null ? 2 : !this.q2 ? 1 : 0, this.W0, this.b3, this.d3, new bw6(this));
        this.G0 = lp3Var2;
        this.glassEngine.c(lp3Var2);
        ((xp3) this.fragmentView).addView(this.G0, this.F0);
        lp3 lp3Var3 = this.G0;
        lp3Var3.h0.Y = new np3(this);
        lp3Var3.o0.setOnItemClickListener(new kn3(this, b3));
        this.G0.t0.setOnItemClickListener(new kn3(this, b));
        this.G0.A0.setOnItemClickListener(new ln3(this, b3));
        this.G0.t0.setOnItemLongClickListener(new kn3(this, b2));
        this.G0.e0.setOnItemClickListener(new kn3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new go3(this));
        this.G0.setFilteredSearchViewDelegate(new kn3(this, (byte) 4));
        this.G0.setAlpha(0.0f);
        this.G0.setScaleX(1.05f);
        this.G0.setScaleY(1.05f);
        this.G0.setVisibility(8);
        this.G0.setBlurredBackgroundDrawableFactory(this.z4);
    }

    public final void p4() {
        i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b5 A[EDGE_INSN: B:63:0x01b5->B:64:0x01b5 BREAK  A[LOOP:3: B:55:0x01a4->B:61:0x01b2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p5(long j, View view) {
        ArrayList v3;
        int i;
        TLRPC.EncryptedChat c1;
        ValueAnimator valueAnimator;
        int i2;
        dq3[] dq3VarArr;
        float max;
        sp3 sp3Var;
        ag0 ag0Var;
        H2(j, view);
        boolean E = this.actionBar.E();
        ArrayList arrayList = this.N2;
        boolean z = true;
        char c = 1;
        if (!E) {
            if (this.v3) {
                o3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof df7)) {
                    this.actionBar.setBackButtonDrawable(new ag0(false));
                }
            } else {
                o3(null);
            }
            cn.x1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(d7c.X5));
            this.actionBar.W(null, null);
            int i3 = this.i0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.E() && !this.actionBar.F(null))) {
                v3 = getMessagesController().Y0(this.b3);
            } else if (S3(this.i0[0])) {
                ip7 z3 = z3(this.i0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && z3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (im3.B(j2) && (c1 = getMessagesController().c1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = c1.user_id;
                        }
                        if (z3.b(getAccountInstance(), j2, dialog, false)) {
                            i++;
                        }
                    }
                }
                if (i > 1) {
                    if (this.i0 != null) {
                        int i5 = 0;
                        while (true) {
                            dq3[] dq3VarArr2 = this.i0;
                            if (i5 >= dq3VarArr2.length) {
                                break;
                            }
                            dq3VarArr2[i5].d.L = true;
                            i5++;
                        }
                    }
                    int i6 = cq7.A5;
                    O5(131072, true);
                }
                if (!this.v3) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList3 = new ArrayList();
                    int i7 = 0;
                    while (true) {
                        ArrayList arrayList4 = this.n1;
                        if (i7 >= arrayList4.size()) {
                            break;
                        }
                        View view2 = (View) arrayList4.get(i7);
                        view2.setPivotY(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2);
                        cn.y(view2);
                        arrayList3.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i7++;
                    }
                    animatorSet.playTogether(arrayList3);
                    animatorSet.setDuration(200L);
                    animatorSet.start();
                }
                valueAnimator = this.A3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.A3 = ValueAnimator.ofFloat(this.z3, 1.0f);
                i2 = 0;
                while (true) {
                    dq3VarArr = this.i0;
                    if (i2 < dq3VarArr.length) {
                        break;
                    }
                    dq3 dq3Var = dq3VarArr[i2];
                    if (dq3Var != null) {
                        dq3Var.a.P0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, cn.M((!this.O ? 81 : 0) + 48) + this.R);
                if (max != 0.0f) {
                    this.T = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.A3.addUpdateListener(new sn3(this, max, (byte) 0));
                this.A3.addListener(new fp3(this, max, c == true ? 1 : 0));
                this.A3.setInterpolator(k93.f);
                this.A3.setDuration(200L);
                this.A3.start();
                sp3Var = this.D0;
                if (sp3Var != null) {
                    sp3Var.c(d7c.pi, d7c.oi, d7c.ni, d7c.qi, d7c.q8);
                }
                ag0Var = this.j1;
                if (ag0Var != null) {
                    ag0Var.c(true, 1.0f);
                }
                z = false;
            } else {
                v3 = v3(this.currentAccount, this.i0[0].s, this.b3, this.X1);
            }
            int size2 = v3.size();
            i = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) v3.get(i8);
                if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                    if (!P3(dialog2)) {
                        if (!getMessagesController().K2(dialog2.id, false)) {
                            break;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (i > 1) {
            }
            if (!this.v3) {
            }
            valueAnimator = this.A3;
            if (valueAnimator != null) {
            }
            this.A3 = ValueAnimator.ofFloat(this.z3, 1.0f);
            i2 = 0;
            while (true) {
                dq3VarArr = this.i0;
                if (i2 < dq3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, cn.M((!this.O ? 81 : 0) + 48) + this.R);
            if (max != 0.0f) {
            }
            this.A3.addUpdateListener(new sn3(this, max, (byte) 0));
            this.A3.addListener(new fp3(this, max, c == true ? 1 : 0));
            this.A3.setInterpolator(k93.f);
            this.A3.setDuration(200L);
            this.A3.start();
            sp3Var = this.D0;
            if (sp3Var != null) {
            }
            ag0Var = this.j1;
            if (ag0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            H3(true);
            return;
        }
        x5(false);
        this.m1.a(arrayList.size(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.i4 = true;
            d5(true);
        } else {
            this.j4 = null;
            this.i4 = false;
            d5(false);
            h5(1.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.i0 != null) {
            int i = 0;
            while (true) {
                dq3[] dq3VarArr = this.i0;
                if (i >= dq3VarArr.length) {
                    break;
                }
                dq3VarArr[i].d.getClass();
                i++;
            }
        }
        ss5 ss5Var = this.t0;
        if (ss5Var != null) {
            ss5Var.f(true);
        }
        ss5 ss5Var2 = this.u0;
        if (ss5Var2 != null) {
            ss5Var2.f(true);
        }
        u51.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new gp3(this, parentActivity);
            FrameLayout.LayoutParams d = eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
            xp3 xp3Var = (xp3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.B0 + 1;
            this.B0 = i2;
            xp3Var.addView(undoView, i2, d);
        }
    }

    public final void q4() {
        PasskeysActivity.m0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void q5(long j, View view) {
        int i = -this.Q3;
        this.Q3 = i;
        cn.E3(i, view, null);
        sz0.H.a();
        String r = j >= 0 ? lvc.r(cq7.w1(this.currentAccount).b2(Long.valueOf(j))) : "";
        (getMessagesController().S3() ? b61.b0(this).Q(R.raw.star_premium_2, 36, cn.W2(uo6.a0(null, null, 2131743209, r))) : b61.b0(this).K(R.raw.star_premium_2, cn.W2(uo6.a0(null, null, 2131743209, r)), uo6.M0(2131743208, null), new pn3(this, (byte) 3))).j();
    }

    public final void r3(final long j, final long j2, boolean z, final gjc gjcVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic g;
        if (R2(j)) {
            int i = this.W0;
            if (i == 11 || i == 12 || i == 13) {
                if (im3.D(j)) {
                    TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
                    if (!b2.mutual_contact) {
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    user = b2;
                    chat = null;
                } else {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (!fh2.N(O0) || !fh2.w(1, O0)) {
                        UndoView D32 = D3();
                        if (D32 != null) {
                            D32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    chat = O0;
                    user = null;
                }
                ef efVar = new ef(3, null, getParentActivity());
                TLMethod_messages_checkHistoryImportPeer tLMethod_messages_checkHistoryImportPeer = new TLMethod_messages_checkHistoryImportPeer();
                tLMethod_messages_checkHistoryImportPeer.peer = getMessagesController().n1(j);
                getConnectionsManager().sendRequest(tLMethod_messages_checkHistoryImportPeer, new bo3(this, efVar, user, chat, j, tLMethod_messages_checkHistoryImportPeer));
                try {
                    efVar.r(300L);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (!z || ((this.k2 == null || this.l2 == null) && this.m2 == null)) {
                if (i != 15) {
                    if (this.H2 == null) {
                        finishFragment();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ps7.a(j, j2));
                    if (this.H2.t(this, arrayList, null, false, this.O2, this.P2, this.Q2, gjcVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                }
                Runnable gj2Var = new gj2((Object) this, j, (Object) new g60((Object) this, j, j2, (Object) gjcVar, (byte) 2), (byte) 22);
                if (j < 0) {
                    u5(getMessagesController().O0(Long.valueOf(-j)), gj2Var, null);
                    return;
                }
                TLRPC.User b22 = getMessagesController().b2(Long.valueOf(j));
                TLRPC.User b23 = getMessagesController().b2(Long.valueOf(this.L));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = uo6.a0(null, null, 2131754027, lvc.k(b22, true), lvc.k(b23, true));
                ef efVar2 = alertDialog$Builder.a;
                efVar2.V = a0;
                efVar2.X = TextUtils.concat(cn.W2(uo6.a0(null, null, 2131754028, lvc.k(b22, true), lvc.k(b23, true))));
                alertDialog$Builder.j(uo6.a0("Send", null, 2131745196, new Object[0]), new uq2(gj2Var, (byte) 24));
                alertDialog$Builder.g(uo6.a0("Cancel", null, 2131752532, new Object[0]), new wfa((byte) 8));
                showDialog(efVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (im3.B(j)) {
                    TLRPC.User b24 = getMessagesController().b2(Long.valueOf(getMessagesController().c1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (b24 == null) {
                        return;
                    }
                    M0 = uo6.M0(2131745152, null);
                    b0 = uo6.b0(this.k2, lvc.r(b24));
                    M02 = uo6.M0(2131745196, null);
                } else if (!im3.D(j)) {
                    TLRPC.Chat O02 = getMessagesController().O0(Long.valueOf(-j));
                    if (O02 == null) {
                        return;
                    }
                    String str = O02.title;
                    if (j2 != 0 && (g = getMessagesController().m4.g(O02.id, j2)) != null) {
                        str = ((Object) str) + " " + g.title;
                    }
                    if (this.m2 != null) {
                        M0 = uo6.M0(2131754359, null);
                        b0 = uo6.b0(this.m2, str);
                        M02 = uo6.M0(2131754479, null);
                    } else {
                        M0 = uo6.M0(2131745152, null);
                        b0 = uo6.b0(this.l2, str);
                        M02 = uo6.M0(2131745196, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = uo6.M0(2131745152, null);
                    b0 = uo6.b0(this.l2, uo6.M0(2131745463, null));
                    M02 = uo6.M0(2131745196, null);
                } else {
                    TLRPC.User b25 = getMessagesController().b2(Long.valueOf(j));
                    if (b25 == null || this.k2 == null) {
                        return;
                    }
                    M0 = uo6.M0(2131745152, null);
                    b0 = uo6.b0(this.k2, lvc.r(b25));
                    M02 = uo6.M0(2131745196, null);
                }
                ef efVar3 = alertDialog$Builder2.a;
                efVar3.V = M0;
                efVar3.X = cn.W2(b0);
                alertDialog$Builder2.j(M02, new we() { // from class: co3
                    @Override // we
                    public final void y(ef efVar4, int i2) {
                        eq3.this.r3(j, j2, false, gjcVar);
                    }
                });
                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                if (showDialog(efVar3) == null) {
                    efVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void r4() {
        cq7.w1(this.currentAccount).B4(0L, "SETUP_PASSKEY");
        y5();
    }

    public final void r5(boolean z) {
        if (this.i0 == null || this.R3 == z) {
            return;
        }
        this.R3 = z;
        int i = 0;
        while (true) {
            dq3[] dq3VarArr = this.i0;
            if (i >= dq3VarArr.length) {
                return;
            }
            if (z) {
                dq3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.i0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.i0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void s3(Canvas canvas, int i) {
        dx5 dx5Var;
        if (this.parentLayout == null || this.actionBar == null) {
            return;
        }
        float max = Math.max(this.e.e, A3());
        float f = 1.0f;
        float f2 = 1.0f - this.C1;
        float f3 = max * f2 * f2;
        if (f3 != 0.0f) {
            if (-1 >= i) {
                f = 0.0f;
                i = -1;
            }
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (dx5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) dx5Var).o(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void s4() {
        cq7.w1(this.currentAccount).B4(0L, "PREMIUM_GRACE");
        y5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s5(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        lp3 lp3Var;
        boolean z6;
        n4d n4dVar;
        TLRPC.Chat chat;
        wo3 wo3Var;
        lp3 lp3Var2;
        lp3 lp3Var3;
        float f;
        to3 to3Var;
        lp3 lp3Var4;
        boolean z7 = z3;
        this.b.a(z, z7);
        byte b = 0;
        if (z) {
            p3();
        } else {
            I5(false);
        }
        int i = this.W0;
        if (i != 0 && i != 3) {
            z7 = false;
        }
        AnimatorSet animatorSet = this.B1;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.B1 = null;
        }
        this.v3 = z;
        this.glassEngine.g();
        if (z) {
            if (!this.y3 && !z4) {
                ArrayList arrayList = (ArrayList) getMessagesController().w.get(0);
                int size = arrayList != null ? arrayList.size() : 0;
                if (this.q2 || (size <= 10 && !this.O)) {
                    z5 = true;
                    lp3Var = this.G0;
                    if (lp3Var != null) {
                        lp3Var.U0 = z5;
                    }
                    z6 = z5 || this.O;
                    this.x3 = z6;
                    if (z6) {
                        this.y3 = true;
                    }
                    n4dVar = this.e0;
                    if (n4dVar != null && lp3Var != null && !z5 && this.d3 == 0) {
                        n4d m = lp3Var.m(-2, false);
                        this.e0 = m;
                        this.d0.addView(m, 0, eff.e(-1, -1, v28.D1));
                    } else if (this.d0 != null && z5 && this.d3 == 0) {
                        cn.F2(n4dVar);
                        this.e0 = null;
                    }
                    if (this.G0 != null) {
                        j3(false);
                        this.G0.setKeyboardHeight(((xp3) this.fragmentView).getKeyboardHeight());
                        lp3 lp3Var5 = this.G0;
                        lp3Var5.G0.clear();
                        lp3Var5.L();
                    }
                    chat = this.e3;
                    if (chat == null) {
                        lq4 lq4Var = new lq4(R.drawable.search_users_filled, 4, im3.t(chat));
                        lq4Var.f = this.e3;
                        I2(lq4Var);
                    } else if (this.b3 != 0 && ((wo3Var = this.K3) == null || !wo3Var.c())) {
                        I2(new lq4(R.drawable.chats_archive, 2131754103, null, 7));
                    }
                }
            }
            z5 = false;
            lp3Var = this.G0;
            if (lp3Var != null) {
            }
            if (z5) {
            }
            this.x3 = z6;
            if (z6) {
            }
            n4dVar = this.e0;
            if (n4dVar != null) {
            }
            if (this.d0 != null) {
                cn.F2(n4dVar);
                this.e0 = null;
            }
            if (this.G0 != null) {
            }
            chat = this.e3;
            if (chat == null) {
            }
        } else {
            A5(false, z7);
        }
        if (z7 && (lp3Var4 = this.G0) != null && lp3Var4.h0.M()) {
            cn.k3(getParentActivity(), this.classGuid);
        } else {
            cn.Z2(getParentActivity(), this.classGuid);
        }
        if (!z && (to3Var = this.I0) != null && this.K0) {
            to3Var.setVisibility(0);
        }
        Object[] objArr = xwa.o() == 0 || !ml6.e(32768);
        if (z7) {
            if (z) {
                lp3 lp3Var6 = this.G0;
                if (lp3Var6 != null) {
                    lp3Var6.setVisibility(0);
                    lp3 lp3Var7 = this.G0;
                    lp3Var7.setPosition(0);
                    if (lp3Var7.h0.b() > 0) {
                        lp3Var7.i0.g1(0, 0);
                    }
                    bi6 bi6Var = lp3Var7.n0;
                    if (bi6Var != null) {
                        bi6Var.g1(0, 0);
                    }
                    bi6 bi6Var2 = lp3Var7.s0;
                    if (bi6Var2 != null) {
                        bi6Var2.g1(0, 0);
                    }
                    bi6 bi6Var3 = lp3Var7.z0;
                    if (bi6Var3 != null) {
                        bi6Var3.g1(0, 0);
                    }
                    lp3Var7.h.clear();
                }
                B5(true, null, null, false, false);
                n4d n4dVar2 = this.e0;
                if (n4dVar2 != null) {
                    n4dVar2.c(false, false);
                }
            } else {
                this.i0[0].a.setVisibility(0);
                this.i0[0].setVisibility(0);
            }
            c5(true, true);
            this.i0[0].a.setVerticalScrollBarEnabled(false);
            lp3 lp3Var8 = this.G0;
            if (lp3Var8 != null) {
                f8c.h(d7c.X5, getResourceProvider(), lp3Var8);
            }
            this.B1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            dq3 dq3Var = this.i0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(dq3Var, (Property<dq3, Float>) property, z ? 0.0f : 1.0f));
            dq3[] dq3VarArr = this.i0;
            if (objArr == true) {
                dq3VarArr[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(dq3VarArr[0], (Property<dq3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.i0[0], (Property<dq3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            wo3 wo3Var2 = this.K3;
            if (wo3Var2 != null) {
                wo3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.K3, (Property<wo3, Float>) property, z ? 0.0f : 1.0f));
            }
            lp3 lp3Var9 = this.G0;
            if (lp3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(lp3Var9, (Property<lp3, Float>) property, z ? 1.0f : 0.0f));
                if (this.O) {
                    float M = cn.M(81.0f) + this.R + cn.M(48.0f);
                    lp3 lp3Var10 = this.G0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(lp3Var10, this.M3, f, M));
                }
                lp3 lp3Var11 = this.G0;
                if (objArr == true) {
                    lp3Var11.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(lp3Var11, (Property<lp3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.G0, (Property<lp3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.k0 != null) {
                E5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new hn3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.B1.playTogether(arrayList2);
            this.B1.setDuration(z ? 200L : 180L);
            this.B1.setInterpolator(k93.g);
            if (!z) {
                this.B1.setStartDelay(20L);
            }
            this.B1.addListener(new cp3(this, z, b));
            this.u3.d();
            this.B1.start();
        } else {
            c5(false, true);
            dq3[] dq3VarArr2 = this.i0;
            if (z) {
                dq3VarArr2[0].a.i1();
            } else {
                aq3 aq3Var = dq3VarArr2[0].a;
                if (aq3Var.k1) {
                    aq3Var.k1 = false;
                    aq3Var.R0(false);
                }
            }
            this.i0[0].setAlpha(z ? 0.0f : 1.0f);
            dq3[] dq3VarArr3 = this.i0;
            if (objArr == true) {
                dq3VarArr3[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                dq3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.i0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            lp3 lp3Var12 = this.G0;
            if (lp3Var12 != null) {
                lp3Var12.setAlpha(z ? 1.0f : 0.0f);
                lp3 lp3Var13 = this.G0;
                if (objArr == true) {
                    lp3Var13.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    lp3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.G0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.G0.setVisibility(z ? 0 : 8);
            }
            rp3 rp3Var = this.b0;
            if (rp3Var != null) {
                rp3Var.setTranslationY(B3() + (z ? -cn.M(36.0f) : 0));
            }
            if (this.I0 != null) {
                if (!this.K0 || isInPreviewMode() || z) {
                    this.I0.setVisibility(8);
                } else {
                    this.I0.setVisibility(0);
                }
            }
            f5(z ? 1.0f : 0.0f);
            this.fragmentView.invalidate();
        }
        int i2 = this.y;
        if (i2 >= 0 && (lp3Var3 = this.G0) != null) {
            lp3Var3.setPosition(lp3Var3.N(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (lp3Var2 = this.G0) != null) {
            lp3Var2.setPosition((lp3Var2.w0 ? 1 : 0) + 5);
            I5(true);
        }
        i3();
        y5();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        to3 to3Var = this.I0;
        if (to3Var != null) {
            if (!this.K0 || z) {
                to3Var.setVisibility(8);
            } else {
                to3Var.setVisibility(0);
            }
        }
        D5(true);
        y5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r2 != r3) goto L12;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        yo3 yo3Var;
        pn pnVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (yo3Var = this.Q0) != null && (yo3Var.getContentView() instanceof xia)) {
            q4b titleTextView = this.actionBar.getTitleTextView();
            xia xiaVar = (xia) this.Q0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                pnVar = this.I3;
            }
            pnVar = null;
            xiaVar.x(pnVar, titleTextView);
        }
        to3 to3Var = this.I0;
        if (to3Var != null) {
            kp kpVar = to3Var.a0;
            to3Var.b0.a(i == 2131751728 ? cn.I2(uo6.M0(2131743560, null), true, cn.M(2.6666667f), cn.M(2.0f)) : null, true);
            if (str != null) {
                to3Var.k0 = true;
                if (to3Var.l0 != i) {
                    to3Var.l0 = i;
                    kpVar.c(uo6.M0(i, str), !uo6.a0, true);
                }
            } else {
                to3Var.k0 = false;
                to3Var.l0 = 0;
                kpVar.c(to3Var.j0, !uo6.a0, true);
            }
            to3Var.a.a(to3Var.k0, true);
            to3Var.P0.C(kpVar);
        }
    }

    public final void t3(long j, boolean z) {
        if (this.i0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            dq3[] dq3VarArr = this.i0;
            if (i >= dq3VarArr.length) {
                return;
            }
            int childCount = dq3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.i0[i].a.getChildAt(i2);
                    if (childAt instanceof am3) {
                        am3 am3Var = (am3) childAt;
                        if (am3Var.getDialogId() == j) {
                            am3Var.a0(z, true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void t4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        cq7.w1(this.currentAccount).B4(0L, tL_pendingSuggestion.suggestion);
        y5();
    }

    public final void t5() {
        int i;
        int i2;
        if (this.Q0 != null || xwa.v) {
            return;
        }
        if (!this.O || this.I0.g()) {
            oia[] oiaVarArr = new oia[1];
            TLRPC.User f = yuc.h(yuc.w0).f();
            q4b titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.I3.f();
                Drawable drawable = this.I3.f[0];
                Rect rect = cn.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - cn.M(16.0f);
                i = cn.M(4.0f) + (rect.centerX() - cn.M(16.0f));
                ap apVar = this.J3;
                if (apVar != null) {
                    apVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            xo3 xo3Var = new xo3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), oiaVarArr);
            if (f != null && im3.g(f.emoji_status) > 0) {
                xo3Var.setExpireDateHint(im3.g(f.emoji_status));
            }
            Long l = this.G3;
            if (l != null) {
                xo3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.I3.f[0];
                xo3Var.setSelected(drawable2 instanceof rn ? Long.valueOf(((rn) drawable2).h()) : null);
            }
            xo3Var.setSaveState(1);
            xo3Var.x(this.I3, titleTextView);
            yo3 yo3Var = new yo3(this, xo3Var);
            this.Q0 = yo3Var;
            oiaVarArr[0] = yo3Var;
            yo3Var.showAsDropDown(this.actionBar, cn.M(16.0f), i2, 48);
            oiaVarArr[0].a();
        }
    }

    @Override // fg4
    public final void u0(float f, int i) {
        t7 t7Var;
        if (i != 3 || (t7Var = this.p0) == null) {
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) t7Var.getIconView().getDrawable();
        if (!this.d.f) {
            animatedVectorDrawable.reset();
            return;
        }
        animatedVectorDrawable.start();
        if (xwa.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = i57.e0(this.currentAccount).H;
            String x0 = PremiumPreviewFragment.x0(2);
            if (tL_help_premiumPromo != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_help_premiumPromo.video_sections.size()) {
                        i2 = -1;
                        break;
                    } else if (tL_help_premiumPromo.video_sections.get(i2).equals(x0)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    mk4.I(this.currentAccount).a0(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final /* synthetic */ void u4() {
        cq7.w1(this.currentAccount).B4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        y5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0069, code lost:
    
        if (r13.K.bot_admin_rights != null) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [eq3, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.L));
        boolean V = fh2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = uo6.a0(null, null, 2131754027, chat.title, lvc.k(b2, true));
        ef efVar = alertDialog$Builder.a;
        efVar.V = a02;
        SpannableStringBuilder W2 = cn.W2(uo6.a0(null, null, 2131754028, chat.title, lvc.k(b2, true)));
        Boolean bool = this.K.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().D2(chat, b2)) {
            charSequence = r10;
        }
        if (this.K.bot_admin_rights == null) {
            a0 = uo6.a0(null, null, 2131754030, lvc.k(b2, true), chat.title);
        } else {
            String k = lvc.k(b2, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.K.bot_admin_rights;
            int i = qs9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                hd9.n(1, V ? uo6.M0(2131751247, null) : uo6.M0(2131751246, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                hd9.n(1, uo6.M0(2131751235, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                hd9.n(1, uo6.M0(2131751242, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                hd9.n(1, uo6.M0(V ? 2131751244 : 2131751239, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                hd9.n(1, uo6.M0(2131751251, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                hd9.n(1, uo6.M0(2131751253, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                hd9.n(1, uo6.M0(2131751236, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                hd9.n(1, uo6.M0(2131751254, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                hd9.n(1, uo6.M0(2131751226, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                hd9.n(1, uo6.M0(2131744354, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                hd9.n(1, uo6.M0(2131748331, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((rs9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((rs9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = uo6.a0(null, null, 2131754029, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", cn.W2(a0));
        efVar.X = TextUtils.concat(W2, charSequence);
        alertDialog$Builder.j(uo6.a0("Send", null, 2131745196, new Object[0]), new qf(runnable, (byte) 7));
        alertDialog$Builder.g(uo6.a0("Cancel", null, 2131752532, new Object[0]), new qf(runnable2, (byte) 8));
        showDialog(efVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0216 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList v3(int i, int i2, int i3, boolean z) {
        boolean z2;
        long j;
        ArrayList arrayList;
        if (z && (arrayList = this.W1) != null) {
            return arrayList;
        }
        cq7 w1 = cq7.w1(k5.a(i).a);
        jv6 jv6Var = w1.W;
        ArrayList arrayList2 = w1.N;
        ArrayList arrayList3 = w1.M;
        ArrayList arrayList4 = w1.L;
        ArrayList arrayList5 = w1.K;
        ArrayList arrayList6 = w1.P;
        ArrayList arrayList7 = w1.J;
        if (i2 == 0) {
            return (i3 == 0 && M3()) ? w1.w4 : w1.Y0(i3);
        }
        if (i2 == 10 || i2 == 13) {
            return w1.I;
        }
        if (i2 == 2) {
            ArrayList arrayList8 = new ArrayList(arrayList4.size() + arrayList5.size() + arrayList7.size() + 2);
            if (arrayList5.size() > 0 && this.D2) {
                arrayList8.add(new zp3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.A2) {
                arrayList8.add(new zp3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.D2 && fh2.U(i, -dialog.id)) || (this.A2 && (fh2.m0(i, -dialog.id) || !fh2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new zp3(2));
                            r9 = false;
                        }
                        arrayList8.add(dialog);
                    }
                }
            }
            return arrayList8;
        }
        if (i2 == 3) {
            return w1.H;
        }
        if (i2 == 4 || i2 == 12) {
            return arrayList2;
        }
        if (i2 == 5) {
            return arrayList3;
        }
        if (i2 == 6 || i2 == 11) {
            return arrayList6;
        }
        if (i2 == 7 || i2 == 8) {
            ip7 ip7Var = w1.Q[i2 != 7 ? 1 : 0];
            return ip7Var == null ? w1.Y0(i3) : this.W0 == 3 ? ip7Var.l : ip7Var.k;
        }
        if (i2 == 9) {
            return w1.O;
        }
        if (i2 != 1 && i2 != 16 && i2 != 14) {
            if (i2 != 15) {
                return new ArrayList();
            }
            ArrayList arrayList9 = new ArrayList();
            TLRPC.User b2 = w1.b2(Long.valueOf(this.L));
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                ConcurrentHashMap concurrentHashMap = w1.d;
                int size2 = arrayList2.size();
                while (r8 < size2) {
                    Object obj = arrayList2.get(r8);
                    r8++;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) obj;
                    if (I4(getMessagesController().b2(Long.valueOf(dialog2.id)))) {
                        arrayList9.add(dialog2);
                    }
                }
                for (TLRPC.User user : concurrentHashMap.values()) {
                    if (user != null && !jv6Var.d(user.id) && I4(user)) {
                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_dialog.peer = tL_peerUser;
                        long j2 = user.id;
                        tL_peerUser.user_id = j2;
                        tL_dialog.id = j2;
                        arrayList9.add(tL_dialog);
                    }
                }
            } else {
                boolean z3 = requestPeerType instanceof TLRPC.TL_requestPeerTypeChat;
                if (z3 || (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
                    ConcurrentHashMap concurrentHashMap2 = w1.b;
                    if (z3) {
                        arrayList3 = arrayList6;
                    }
                    int size3 = arrayList3.size();
                    while (r8 < size3) {
                        Object obj2 = arrayList3.get(r8);
                        r8++;
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) obj2;
                        if (H4(getMessagesController().O0(Long.valueOf(-dialog3.id)), b2)) {
                            arrayList9.add(dialog3);
                        }
                    }
                    for (TLRPC.Chat chat : concurrentHashMap2.values()) {
                        if (chat != null && !jv6Var.d(-chat.id) && H4(chat, b2)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (fh2.T(chat)) {
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_dialog2.peer = tL_peerChannel;
                                j = chat.id;
                                tL_peerChannel.channel_id = j;
                            } else {
                                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                                tL_dialog2.peer = tL_peerChat;
                                j = chat.id;
                                tL_peerChat.chat_id = j;
                            }
                            tL_dialog2.id = -j;
                            arrayList9.add(tL_dialog2);
                        }
                    }
                }
            }
            return arrayList9;
        }
        ArrayList arrayList10 = this.c4;
        if (arrayList10 != null) {
            return arrayList10;
        }
        this.c4 = new ArrayList();
        r9 = i2 == 16;
        if (this.E2 || this.F2 || r9) {
            int size4 = arrayList2.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj3 = arrayList2.get(i5);
                i5++;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) obj3;
                TLRPC.User b22 = w1.b2(Long.valueOf(dialog4.id));
                if (b22 != null && !lvc.z(b22)) {
                    if (!r9) {
                        if (b22.bot) {
                            if (this.F2) {
                                if (lvc.D(b22)) {
                                }
                            }
                        } else if (this.E2) {
                            if (lvc.D(b22)) {
                            }
                        }
                        this.c4.add(dialog4);
                    } else if (!lvc.C(b22.id) && !cq7.O2(b22)) {
                        this.c4.add(dialog4);
                    }
                }
            }
        }
        if (this.A2 || (((z2 = this.C2) && this.B2) || r9)) {
            int size5 = arrayList6.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj4 = arrayList6.get(i6);
                i6++;
                TLRPC.Dialog dialog5 = (TLRPC.Dialog) obj4;
                TLRPC.Chat O0 = w1.O0(Long.valueOf(-dialog5.id));
                if (O0 != null && !fh2.V(O0)) {
                    if (r9) {
                        if (fh2.n0(O0)) {
                            this.c4.add(dialog5);
                        }
                    } else if (w1.x(dialog5)) {
                        this.c4.add(dialog5);
                    }
                }
            }
        } else if (z2 || this.B2 || r9) {
            int size6 = arrayList6.size();
            int i7 = 0;
            while (i7 < size6) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                TLRPC.Dialog dialog6 = (TLRPC.Dialog) obj5;
                TLRPC.Chat O02 = w1.O0(Long.valueOf(-dialog6.id));
                if (O02 != null && !fh2.V(O02)) {
                    if (r9) {
                        if (fh2.n0(O02)) {
                            this.c4.add(dialog6);
                        }
                    } else if (w1.x(dialog6)) {
                        if (this.C2) {
                            if (!fh2.n0(O02)) {
                                this.c4.add(dialog6);
                            }
                        }
                        if (this.B2 && fh2.n0(O02)) {
                            this.c4.add(dialog6);
                        }
                    }
                }
            }
        }
        if (this.D2 || r9) {
            int size7 = arrayList3.size();
            while (r8 < size7) {
                Object obj6 = arrayList3.get(r8);
                r8++;
                TLRPC.Dialog dialog7 = (TLRPC.Dialog) obj6;
                TLRPC.Chat O03 = w1.O0(Long.valueOf(-dialog7.id));
                if (r9) {
                    if (O03 instanceof TLRPC.TL_channel) {
                        this.c4.add(dialog7);
                    }
                } else if (w1.x(dialog7)) {
                    this.c4.add(dialog7);
                }
            }
        }
        cq7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.c4;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.z4);
        }
        return this.c4;
    }

    public final void v4(im0 im0Var) {
        ArrayList arrayList = im0Var.c;
        if (arrayList.size() != 1) {
            e85.c1(false, im0Var);
            return;
        }
        b95 b95Var = new b95(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        b95Var.W0(true);
        showDialog(b95Var);
    }

    public final void v5(boolean z) {
        dq3[] dq3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            dq3VarArr = this.i0;
            if (i2 >= dq3VarArr.length) {
                break;
            }
            dq3VarArr[i2].a.I0();
            i2++;
        }
        char c = (!z || dq3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = dq3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().V0().size()) {
            return;
        }
        ip7 ip7Var = (ip7) getMessagesController().V0().get(this.i0[c].h);
        boolean d = ip7Var.d();
        dq3[] dq3VarArr2 = this.i0;
        if (d) {
            dq3 dq3Var = dq3VarArr2[c];
            dq3Var.s = this.W0;
            aq3 aq3Var = dq3Var.a;
            int i4 = aq3.F3;
            aq3Var.M1();
        } else {
            if (dq3VarArr2[c ^ 1].s == 7) {
                dq3VarArr2[c].s = 8;
            } else {
                dq3VarArr2[c].s = 7;
            }
            dq3VarArr2[c].a.setScrollEnabled(true);
            cq7 messagesController = getMessagesController();
            char c2 = this.i0[c].s == 8 ? (char) 1 : (char) 0;
            ip7[] ip7VarArr = messagesController.Q;
            ip7 ip7Var2 = ip7VarArr[c2];
            if (ip7Var2 != ip7Var) {
                ip7VarArr[c2] = ip7Var;
                int i5 = c2 ^ 1;
                if (ip7VarArr[i5] == ip7Var) {
                    ip7VarArr[i5] = null;
                }
                if (ip7VarArr[c2] != null) {
                    messagesController.n5(null);
                } else if (ip7Var2 != null) {
                    ip7Var2.k.clear();
                    ip7Var2.l.clear();
                }
            }
        }
        dq3[] dq3VarArr3 = this.i0;
        if (dq3VarArr3.length > 1) {
            dq3VarArr3[1].I = ip7Var.p;
        }
        dq3 dq3Var2 = dq3VarArr3[c];
        jo3 jo3Var = dq3Var2.d;
        jo3Var.h = dq3Var2.s;
        jo3Var.f();
        dq3 dq3Var3 = this.i0[c];
        fo3 fo3Var = dq3Var3.c;
        if (dq3Var3.s == 0 && F3() && this.i0[c].w == 2) {
            i = 1;
        }
        fo3Var.g1(i, (int) this.R);
        T2(this.i0[c]);
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            rp3 rp3Var = this.b0;
            ep0 ep0Var = this.b;
            rp3Var.setBlurredBackgroundVisibility(ep0Var.e);
            float a = e9f.a(ep0Var.e);
            yg0 yg0Var = this.g3;
            if (yg0Var != null) {
                yg0Var.setScaleX(a);
                this.g3.setScaleY(a);
                this.g3.setAlpha(a);
                this.g3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.z0 != null) {
                float V1 = cn.V1(0.9f, 1.0f, a);
                this.z0.setScaleX(V1);
                this.z0.setScaleY(V1);
                this.z0.setAlpha(a);
                this.z0.setVisibility(a > 0.0f ? 0 : 8);
                this.A0.setAlpha(a);
                this.A0.setVisibility(a > 0.0f ? 0 : 8);
                return;
            }
            return;
        }
        if (i == 2) {
            f3();
            h3();
            return;
        }
        if (i == 3) {
            d3();
            return;
        }
        if (i == 4) {
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
                return;
            }
            return;
        }
        if (i == 5) {
            c3();
            return;
        }
        if (i == 6) {
            f3();
            h3();
        } else {
            if (i == 7) {
                Y2();
                return;
            }
            if (i == 8) {
                X2();
                i3();
            } else if (i == 9) {
                i3();
            }
        }
    }

    public final float w3(boolean z) {
        return (z ? 1.0f - this.b.e : 1.0f) * (1.0f - A3()) * this.r.e;
    }

    public final void w4() {
        km0 a = km0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        im0 im0Var = a.c;
        if (im0Var != null && !set.contains(im0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = cq7.w1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            v28.f(i).k(v28.p5, new Object[0]);
        }
        cq7.w1(this.currentAccount).B4(0L, "BIRTHDAY_CONTACTS_TODAY");
        y5();
        u51 G = b61.b0(this).G(R.raw.gift, 4, uo6.M0(2131753285, null));
        G.j = 5000;
        G.j();
    }

    public final void w5() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        kda kdaVar = this.d0;
        float measuredHeight = (kdaVar == null || kdaVar.getVisibility() == 8) ? 0.0f : this.d0.getMeasuredHeight();
        float M = this.O ? cn.M(81.0f) : 0.0f;
        boolean z = this.O;
        float f8 = this.R;
        float f9 = this.C1;
        if (z) {
            f = (measuredHeight * f9) + pl4.z(1.0f, f9, M, f8);
            f2 = this.C3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.C3;
        }
        float f10 = f + f2 + this.X;
        rp3 rp3Var = this.b0;
        float M2 = cn.M(4.0f) * ((rp3Var == null || rp3Var.getVisibility() != 0) ? 0.0f : this.b0.getAlpha());
        sp3 sp3Var = this.D0;
        if (sp3Var != null) {
            sp3Var.setTranslationY(f10 - M2);
            f4 = this.D0.getAlpha();
            f5 = (this.D0.getUnreadOnlyBannerHeight() + cn.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        hq3 hq3Var = this.O1;
        if (hq3Var != null) {
            hq3Var.setTranslationY(cn.V1(f3 - M2, (-cn.M(3.0f)) - (this.e0 == null ? cn.M(44.0f) : 0), this.b.e));
            f6 = this.O1.getMetadata().c.a;
            f7 = this.O1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        gq3 gq3Var = this.P1;
        if (gq3Var != null) {
            gq3Var.setTranslationY(f10 - M2);
            float Y1 = cn.Y1(Math.min(f6, f4), cn.M(7.0f), cn.M(50.0f));
            gq3 gq3Var2 = this.P1;
            float min = Math.min(cn.M(40.0f), (f7 + f5) - Y1);
            Matrix matrix = gq3Var2.b;
            if (gq3Var2.e != Y1 || gq3Var2.f != min) {
                gq3Var2.e = Y1;
                gq3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, Y1);
                LinearGradient linearGradient = gq3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                gq3Var2.invalidate();
            }
            this.P1.setAlpha(Math.max(f4, f6));
        }
    }

    public final int x3() {
        if (!this.O) {
            return cn.M(48.0f);
        }
        return cn.M(48.0f) + cn.M(81.0f);
    }

    public final void x4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            u51 I = b61.b0(this).I(R.raw.gift, uo6.M0(2131746422, null), uo6.M0(2131746421, null));
            I.j = 5000;
            I.j();
            return;
        }
        if (userFull != null) {
            int i = userFull.flags2;
            if (tL_birthday == null) {
                userFull.flags2 = i & (-33);
            } else {
                userFull.flags2 = i | 32;
            }
            userFull.birthday = tL_birthday;
            getMessagesStorage().p2(userFull, false);
        }
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            yw2.v(null, 2131743328, b61.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = uo6.M0(2131746418, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131746419, null);
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
            showDialog(efVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:206:0x03ca, code lost:
    
        if (r1.isEmpty() != false) goto L205;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0408  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.graphics.drawable.Drawable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x5(boolean z) {
        boolean z2;
        t7 t7Var;
        ?? r5;
        c8 c8Var;
        t7 t7Var2;
        sp3 sp3Var;
        vo4 e;
        sp3 sp3Var2;
        vo4 e2;
        TLRPC.User b2;
        this.a3 = false;
        this.Y2 = 0;
        this.V2 = 0;
        this.U2 = 0;
        this.T2 = 0;
        this.S2 = 0;
        this.Z2 = 0;
        this.W2 = 0;
        this.X2 = 0;
        if (z) {
            return;
        }
        ArrayList arrayList = this.N2;
        int size = arrayList.size();
        long e3 = getUserConfig().e();
        SharedPreferences notificationsSettings = getNotificationsSettings();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i < size) {
            ArrayList arrayList2 = arrayList;
            TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(((Long) arrayList.get(i)).longValue());
            long j = e3;
            if (dialog != null) {
                long j2 = dialog.id;
                boolean P3 = P3(dialog);
                boolean z3 = dialog.unread_count != 0 || dialog.unread_mark;
                if (getMessagesController().z2(j2)) {
                    this.Z2++;
                }
                if (getMessagesController().t2(j2, 0L, null)) {
                    this.V2++;
                } else {
                    this.U2++;
                }
                if (z3) {
                    this.S2++;
                }
                if (this.b3 == 1 || dialog.folder_id == 1) {
                    this.Y2++;
                } else if (j2 != j && dialog.community_id == 0 && j2 != 777000 && !getMessagesController().K2(j2, false)) {
                    i5++;
                }
                if (dialog.community_id != 0) {
                    i3++;
                }
                if (!im3.D(j2) || j2 == j || j2 == 489000 || cq7.O2(getMessagesController().b2(Long.valueOf(j2)))) {
                    i7++;
                } else if (jz6.x("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.X2++;
                }
                if (im3.x(dialog)) {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j2));
                    if (getMessagesController().K2(dialog.id, true)) {
                        this.W2++;
                        int i8 = getMessagesController().y2;
                        int i9 = cq7.A5;
                        if (i8 == 1) {
                            i2++;
                            this.a3 = true;
                        }
                    } else {
                        if (P3) {
                            i6++;
                        } else {
                            this.T2++;
                        }
                        if (O0 == null || !O0.megagroup) {
                            this.W2++;
                        } else if (fh2.t0(O0)) {
                            this.W2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = im3.y(dialog.id);
                    if (y) {
                        getMessagesController().O0(Long.valueOf(-dialog.id));
                    }
                    if (im3.B(dialog.id)) {
                        TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        b2 = c1 != null ? getMessagesController().b2(Long.valueOf(c1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        b2 = (y || !im3.D(dialog.id)) ? null : getMessagesController().b2(Long.valueOf(dialog.id));
                    }
                    if (b2 != null && b2.bot) {
                        int i10 = cq7.A5;
                    }
                    if (P3) {
                        i6++;
                    } else {
                        this.T2++;
                    }
                }
                i4++;
                i2++;
            }
            i++;
            arrayList = arrayList2;
            e3 = j;
        }
        ArrayList arrayList3 = arrayList;
        t7 t7Var3 = this.o1;
        if (t7Var3 != null) {
            if (i2 != size || i3 > 0) {
                t7Var3.setVisibility(8);
            } else {
                t7Var3.setVisibility(0);
            }
        }
        c8 c8Var2 = this.w1;
        if (c8Var2 != null) {
            int i11 = this.W2;
            if ((i11 == 0 || i11 == size) && ((i4 == 0 || i4 == size) && i3 <= 0)) {
                c8Var2.setVisibility(0);
                int i12 = this.W2;
                c8 c8Var3 = this.w1;
                if (i12 != 0) {
                    c8Var3.setText(uo6.M0(2131752011, null));
                } else {
                    c8Var3.setText(uo6.M0(2131752012, null));
                }
            } else {
                c8Var2.setVisibility(8);
            }
        }
        c8 c8Var4 = this.v1;
        if (c8Var4 != null && this.r1 != null) {
            if (this.Y2 != 0 && i3 == 0 && this.d3 == 0) {
                String M0 = uo6.M0(2131743364, null);
                this.v1.k(M0, R.drawable.msg_unarchive, null);
                this.r1.setIcon(R.drawable.msg_unarchive);
                this.r1.setContentDescription(M0);
                sp3 sp3Var3 = this.D0;
                if (sp3Var3 == null || sp3Var3.getVisibility() != 0) {
                    this.v1.setVisibility(0);
                    this.r1.setVisibility(8);
                } else {
                    this.r1.setVisibility(0);
                    this.v1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.d3 == 0) {
                String M02 = uo6.M0(2131754125, null);
                this.v1.k(M02, R.drawable.msg_archive, null);
                this.r1.setIcon(R.drawable.msg_archive);
                this.r1.setContentDescription(M02);
                sp3 sp3Var4 = this.D0;
                if (sp3Var4 == null || sp3Var4.getVisibility() != 0) {
                    this.v1.setVisibility(0);
                    this.r1.setVisibility(8);
                } else {
                    this.r1.setVisibility(0);
                    this.v1.setVisibility(8);
                }
            } else {
                c8Var4.setVisibility(8);
                this.r1.setVisibility(8);
            }
        }
        t7 t7Var4 = this.p1;
        if (t7Var4 != null && this.s1 != null) {
            if (this.T2 + i6 == size && this.d3 == 0) {
                sp3 sp3Var5 = this.D0;
                if (sp3Var5 == null || sp3Var5.getVisibility() != 0) {
                    this.p1.setVisibility(0);
                    this.s1.setVisibility(8);
                } else {
                    this.s1.setVisibility(0);
                    this.p1.setVisibility(8);
                }
            } else {
                t7Var4.setVisibility(8);
                this.s1.setVisibility(8);
            }
        }
        c8 c8Var5 = this.y1;
        if (c8Var5 != null) {
            if (i7 != 0) {
                c8Var5.setVisibility(8);
            } else {
                c8Var5.setVisibility(0);
            }
        }
        if (this.u1 != null) {
            sp3 sp3Var6 = this.D0;
            boolean z4 = sp3Var6 == null || sp3Var6.getVisibility() != 0 || ((e2 = (sp3Var2 = this.D0).e()) != null && e2.a == sp3Var2.P);
            if (!z4) {
                try {
                    z4 = size >= v3(this.currentAccount, this.i0[0].d.h, this.b3, this.X1).size();
                } catch (Exception unused) {
                }
            }
            c8 c8Var6 = this.u1;
            if (!z4) {
                z2 = false;
                c8Var6.setVisibility(0);
                if (this.t1 != null) {
                    if (this.b3 != 1) {
                        if (this.D0 != null && w3(z2) > 0.5f && (e = (sp3Var = this.D0).e()) != null && e.a == sp3Var.P) {
                            int i13 = xp4.v1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().L0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                ip7 ip7Var = (ip7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!xp4.z0(this, ip7Var, arrayList6, true, true).isEmpty() && !ip7Var.d()) {
                                    arrayList4.add(ip7Var);
                                }
                                i14++;
                                arrayList3 = arrayList6;
                            }
                        }
                        this.t1.setVisibility(8);
                    }
                    this.t1.setVisibility(0);
                }
                t7Var = this.q1;
                if (t7Var != null) {
                    r5 = 0;
                } else if (this.V2 != 0) {
                    t7Var.setIcon(R.drawable.msg_unmute);
                    r5 = 0;
                    this.q1.setContentDescription(uo6.M0(2131752088, null));
                } else {
                    r5 = 0;
                    t7Var.setIcon(R.drawable.msg_mute);
                    this.q1.setContentDescription(uo6.M0(2131752098, null));
                }
                c8Var = this.x1;
                if (c8Var != 0) {
                    if (this.S2 != 0) {
                        c8Var.k(uo6.M0(2131748320, r5), R.drawable.msg_markread, r5);
                        this.x1.setVisibility(0);
                    } else if (this.Z2 == 0 && i3 == 0) {
                        c8Var.k(uo6.M0(2131748319, r5), R.drawable.msg_markunread, r5);
                        this.x1.setVisibility(0);
                    } else {
                        c8Var.setVisibility(8);
                    }
                }
                t7Var2 = this.p1;
                if (t7Var2 != null || this.s1 == null) {
                }
                if (this.T2 != 0) {
                    t7Var2.setIcon(R.drawable.msg_pin);
                    this.p1.setContentDescription(uo6.M0(2131746801, null));
                    this.s1.setText(uo6.M0(2131751376, null));
                    return;
                } else {
                    t7Var2.setIcon(R.drawable.msg_unpin);
                    this.p1.setContentDescription(uo6.M0(2131743294, null));
                    this.s1.setText(uo6.M0(2131751375, null));
                    return;
                }
            }
            c8Var6.setVisibility(8);
        }
        z2 = false;
        if (this.t1 != null) {
        }
        t7Var = this.q1;
        if (t7Var != null) {
        }
        c8Var = this.x1;
        if (c8Var != 0) {
        }
        t7Var2 = this.p1;
        if (t7Var2 != null) {
        }
    }

    @Override // ow6
    public final void y() {
        Z4(true, true);
    }

    public final int y3() {
        if (this.O) {
            return cn.M(81.0f);
        }
        return 0;
    }

    public final /* synthetic */ void y4(TL_account.TL_birthday tL_birthday) {
        TL_account.TL_birthday tL_birthday2;
        TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
        tLMethod_account_updateBirthday.birthday = tL_birthday;
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 != null) {
            tL_birthday2 = c2.birthday;
            c2.flags2 |= 32;
            c2.birthday = tL_birthday;
        } else {
            tL_birthday2 = null;
        }
        getMessagesController().n2();
        getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new dq0((Object) this, (Object) c2, (Object) tL_birthday2, (byte) 21), 1024);
        cq7.w1(this.currentAccount).B4(0L, "BIRTHDAY_SETUP");
        y5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0a0d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0922  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x092c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y5() {
        boolean z;
        wo3 wo3Var;
        ep0 ep0Var;
        boolean z2;
        boolean z3;
        o9 o9Var;
        wo3 wo3Var2;
        g55 g55Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z4;
        usc uscVar;
        boolean z5;
        wo3 wo3Var3;
        long j;
        im0 b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.O1 == null || this.R1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        dr3 dr3Var = this.R1;
        final byte b2 = 0;
        String str = null;
        if (dr3Var != null) {
            try {
                ((vi9) ((le0) dr3Var.h.getImageReceiver().q0).K).N(null);
            } catch (Exception unused) {
            }
            dr3 dr3Var2 = this.R1;
            dr3Var2.setCompact(false);
            dr3Var2.a(yuc.w0, null);
            yg0 yg0Var = dr3Var2.h;
            yg0Var.setVisibility(8);
            yg0Var.c();
        }
        byte b3 = 20;
        byte b4 = 2;
        long j4 = 0;
        final byte b5 = 1;
        if (!isInPreviewMode()) {
            byte b6 = 12;
            if (getMessagesController().B2()) {
                this.R1.setOnClickListener(new jn3(this, b6));
                this.R1.c(uo6.M0(2131754696, null), uo6.M0(2131754697, null), false, true);
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("SETUP_PASSKEY")) {
                this.R1.setOnClickListener(new jn3(this, b3));
                this.R1.b(s24.q(uo6.M0(2131747195, null), this.R1.c, new pn3(this, b6)), uo6.M0(2131747196, null));
                this.R1.setOnCloseListener(new jn3(this, (byte) 25));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("PREMIUM_GRACE")) {
                this.R1.setOnClickListener(new jn3(this, (byte) 26));
                this.R1.b(s24.q(uo6.M0(2131749184, null), this.R1.c, new pn3(this, b6)), uo6.M0(2131749188, null));
                this.R1.setOnCloseListener(new jn3(this, (byte) 27));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().C3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().C3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                qh7.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable O5 = qh7.O5(s24.m(spannableStringBuilder, this.R1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.R1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                qh7.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.R1.b(O5, qh7.O5(s24.m(spannableStringBuilder2, this.R1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.R1.d.getPaint().getFontMetricsInt(), false));
                this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: zn3
                    public final /* synthetic */ eq3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        eq3 eq3Var = this.b;
                        switch (b7) {
                            case 0:
                                k31.u(eq3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                eq3Var.t4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
                this.R1.setOnCloseListener(new View.OnClickListener(this) { // from class: zn3
                    public final /* synthetic */ eq3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        eq3 eq3Var = this.b;
                        switch (b7) {
                            case 0:
                                k31.u(eq3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                eq3Var.t4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.b3 == 0 && this.d3 == 0 && cq7.w1(this.currentAccount).A3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    zfb v = zfb.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = im3.n(starsSubscription.peer);
                            if (n >= j6) {
                                if (getMessagesController().b2(Long.valueOf(n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += starsSubscription.pricing.amount;
                                i2++;
                                j4 = j6;
                            } else {
                                if (getMessagesController().O0(Long.valueOf(-n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += starsSubscription.pricing.amount;
                                i2++;
                                j4 = j6;
                            }
                        }
                        j = j4;
                        if (j5 > j) {
                            zfb v2 = zfb.v(this.currentAccount, false);
                            ArrayList arrayList2 = v2.z;
                            StringBuilder sb2 = new StringBuilder();
                            if (arrayList2.isEmpty()) {
                                sb = sb2;
                                j2 = j;
                                j3 = j2;
                            } else {
                                int i3 = 0;
                                long j7 = j;
                                j3 = j7;
                                while (i3 < arrayList2.size()) {
                                    TL_stars.StarsSubscription starsSubscription2 = (TL_stars.StarsSubscription) arrayList2.get(i3);
                                    int i4 = i3;
                                    long n2 = im3.n(starsSubscription2.peer);
                                    if (j3 == j) {
                                        j3 = n2;
                                    }
                                    if (n2 >= j) {
                                        TLRPC.User b22 = getMessagesController().b2(Long.valueOf(n2));
                                        if (b22 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(lvc.r(b22));
                                            j7 += starsSubscription2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    } else {
                                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-n2));
                                        if (O0 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(O0.title);
                                            j7 += starsSubscription2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    }
                                }
                                sb = sb2;
                                j2 = j7;
                            }
                            final String sb3 = sb.toString();
                            this.R1.setOnClickListener(new View.OnClickListener() { // from class: ao3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    eq3 eq3Var = eq3.this;
                                    new thb(eq3Var.getParentActivity(), eq3Var.getResourceProvider(), j2, 2, sb3, new en3(eq3Var, (byte) 21), j3).show();
                                }
                            });
                            dr3 dr3Var3 = this.R1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            dr3Var3.b(eib.j1(false, uo6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), uo6.M0(2131744442, null));
                            this.R1.setOnCloseListener(new jn3(this, (byte) 13));
                        }
                        if (this.b3 != 0 && this.d3 == j && !getMessagesController().T3() && (b = km0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().B3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            im0 b7 = km0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b7.c;
                            this.R1.setOnClickListener(new wk3(this, b7, (byte) 6));
                            this.R1.a(this.currentAccount, arrayList3);
                            this.R1.b(s24.q(cn.R2(arrayList3.size() == 1 ? uo6.a0(null, null, 2131753660, lvc.l((TLRPC.User) arrayList3.get(0))) : uo6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), d7c.C6, 2, null, null), this.R1.c, new pn3(this, b6)), uo6.a0(null, null, arrayList3.size() == 1 ? 2131753661 : 2131753664, new Object[0]));
                            this.R1.setOnCloseListener(new jn3(this, (byte) 14));
                            zfb.v(this.currentAccount, false).U();
                        } else if (this.b3 != 0 && this.d3 == j && cq7.w1(this.currentAccount).A3.contains("BIRTHDAY_SETUP") && getMessagesController().c2(getUserConfig().e()) != null && getMessagesController().c2(getUserConfig().e()).birthday == null) {
                            h03.r(this.currentAccount).D(false);
                            this.R1.setOnClickListener(new jn3(this, (byte) 15));
                            this.R1.b(s24.q(uo6.M0(2131753666, null), this.R1.c, new pn3(this, b6)), uo6.a0(null, null, 2131753667, new Object[0]));
                            this.R1.setOnCloseListener(new jn3(this, (byte) 16));
                        } else if (!((cq7.w1(this.currentAccount).S3() && this.b3 == 0 && this.d3 == j) ? cq7.w1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.R1.setOnClickListener(new q30((byte) 3));
                            this.R1.b(s24.m(cn.R2(uo6.M0(2131749362, null), d7c.C6, 2, null, null), null, false, null, 0), uo6.a0(null, null, 2131753286, new Object[0]));
                            this.R1.setOnCloseListener(new jn3(this, (byte) 17));
                        } else if (!cq7.w1(this.currentAccount).S3() && this.b3 == 0 && this.d3 == j && cq7.w1(this.currentAccount).A3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && i57.e0(this.currentAccount).j0(false) != null) {
                            this.R1.setOnClickListener(new jn3(this, (byte) 18));
                            this.R1.b(cn.R2(uo6.a0(null, null, 2131745625, i57.e0(this.currentAccount).j0(false)), d7c.C6, 2, null, null), uo6.M0(2131745626, null));
                        } else if (cq7.w1(this.currentAccount).S3() || this.b3 != 0 || this.d3 != j || ((!(cq7.w1(this.currentAccount).A3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!cq7.w1(this.currentAccount).A3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!yuc.h(this.currentAccount).p() ? i57.e0(this.currentAccount).j0(false) == null : e41.b() || i57.e0(this.currentAccount).j0(true) == null))) {
                            if (this.T1 != null && this.U1 != null) {
                                if (r0.longValue() / this.U1.longValue() < 0.3f) {
                                    cq7.g1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > cq7.g1().getLong("cache_hint_showafter", j)) {
                                    this.R1.setOnClickListener(new jn3(this, (byte) 22));
                                    this.R1.b(cn.R2(uo6.a0(null, null, 2131751971, cn.j0(this.T1.longValue(), false, false)), d7c.C6, 2, null, null), uo6.M0(2131751972, null));
                                }
                            }
                            if (this.b3 == 0 && this.d3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && cq7.w1(this.currentAccount).A3.contains("USERPIC_SETUP"))) {
                                this.R1.setOnClickListener(new jn3(this, (byte) 23));
                                this.R1.h.setVisibility(0);
                                le0 le0Var = new le0((z6c) null);
                                le0Var.setBounds(0, 0, cn.M(36.0f), cn.M(36.0f));
                                long e = getUserConfig().e();
                                le0Var.A = true;
                                le0Var.b = true;
                                le0Var.c = false;
                                int i5 = d7c.j8[le0.d(e)];
                                z6c z6cVar = le0Var.z;
                                le0Var.d = d7c.u0(i5, z6cVar);
                                le0Var.e = d7c.u0(d7c.k8[le0.d(e)], z6cVar);
                                le0Var.n = (byte) 0;
                                le0Var.m = false;
                                le0.a("", "", "", le0Var.q);
                                le0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.R1.h.setImageDrawable(le0Var);
                                this.R1.b(s24.q(uo6.M0(2131748943, null), this.R1.c, new pn3(this, b6)), uo6.M0(2131748942, null));
                                this.R1.setOnCloseListener(new jn3(this, (byte) 24));
                            } else if (this.b3 == 0 && this.d3 == 0 && a.a != null) {
                                for (String str2 : cq7.w1(this.currentAccount).A3) {
                                    a.a.getClass();
                                }
                            }
                        } else {
                            this.F3 = cq7.w1(this.currentAccount).A3.contains("PREMIUM_UPGRADE");
                            this.R1.setOnClickListener(new jn3(this, (byte) 21));
                            this.R1.b(cn.R2(uo6.a0(null, null, this.F3 ? 2131745496 : 2131743255, i57.e0(this.currentAccount).j0(false)), d7c.C6, 2, null, null), uo6.M0(this.F3 ? 2131743258 : 2131745497, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TLMethod_payments_getStarsSubscriptions tLMethod_payments_getStarsSubscriptions = new TLMethod_payments_getStarsSubscriptions();
                        tLMethod_payments_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tLMethod_payments_getStarsSubscriptions.missing_balance = true;
                        tLMethod_payments_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tLMethod_payments_getStarsSubscriptions, new dfb(v, b4));
                    }
                }
                j = 0;
                if (this.b3 != 0) {
                }
                if (this.b3 != 0) {
                }
                if (!((cq7.w1(this.currentAccount).S3() && this.b3 == 0 && this.d3 == j) ? cq7.w1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            wo3Var = this.K3;
            ep0Var = this.b;
            if ((wo3Var != null && wo3Var.c()) || ep0Var.f) {
                z = false;
            }
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null && this.O1 != null) {
                z4 = isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0 && !getMessagesController().V1().b.isEmpty() && ((wo3Var3 = this.K3) == null || !wo3Var3.c()) && !ep0Var.f;
                if (z4) {
                    if (this.S1 == null) {
                        usc uscVar2 = new usc(getParentActivity());
                        this.S1 = uscVar2;
                        this.O1.addView(uscVar2);
                    }
                    usc uscVar3 = this.S1;
                    int i6 = this.currentAccount;
                    TextView textView = uscVar3.c;
                    TextView textView2 = uscVar3.b;
                    ArrayList arrayList4 = cq7.w1(i6).V1().b;
                    tsc tscVar = uscVar3.d;
                    tscVar.setText(uo6.M0(2131743359, null));
                    tscVar.a(false, false);
                    tsc tscVar2 = uscVar3.e;
                    tscVar2.setText(uo6.M0(2131743349, null));
                    tscVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            qsc qscVar = (qsc) arrayList4.get(0);
                            boolean z6 = qscVar.a;
                            String str3 = qscVar.f;
                            textView2.setText(uo6.M0(z6 ? 2131743339 : 2131743340, null));
                            String valueOf = String.valueOf(qscVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = y50.i(valueOf, str3);
                            if (qscVar.a) {
                                textView.setText(uo6.a0(null, null, 2131743341, "@" + im3.s(qscVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(uo6.a0(null, null, 2131743342, i7));
                                z5 = false;
                            }
                            tscVar.setOnClickListener(new wo1(this, z5, i6, arrayList4));
                            tscVar2.setOnClickListener(new wf((Object) uscVar3, i6, (Object) arrayList4, (byte) 20));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(uo6.M0(2131743340, null));
                            String str4 = ((qsc) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((qsc) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(uo6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(uo6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    tscVar.setOnClickListener(new wo1(this, z5, i6, arrayList4));
                    tscVar2.setOnClickListener(new wf((Object) uscVar3, i6, (Object) arrayList4, (byte) 20));
                }
                uscVar = this.S1;
                if (uscVar != null) {
                    this.O1.j(uscVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.O1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0) {
                k55 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().d4;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        TLMethod_payments_getStarGiftActiveAuctions tLMethod_payments_getStarGiftActiveAuctions = new TLMethod_payments_getStarGiftActiveAuctions();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            h55 h55Var = (h55) longSparseArray.valueAt(i9);
                            g55 g55Var2 = h55Var.b;
                            if (g55Var2 != null && !g55Var2.f() && (tL_starGiftAuctionState = (g55Var = h55Var.b).f) != null && (i = g55Var.e.bid_date) > 0) {
                                arrayList5.add(Long.valueOf((i << 32) | tL_starGiftAuctionState.version));
                            }
                        }
                        Collections.sort(arrayList5);
                        int size2 = arrayList5.size();
                        long j9 = 0;
                        int i10 = 0;
                        while (i10 < size2) {
                            Object obj = arrayList5.get(i10);
                            i10++;
                            Long l = (Long) obj;
                            j9 = i57.s(i57.s(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        tLMethod_payments_getStarGiftActiveAuctions.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftActiveAuctions, new oc(0 == true ? 1 : 0), new m35((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((wo3Var2 = this.K3) == null || !wo3Var2.c()) && !ep0Var.f)) {
                            z3 = true;
                            if (z3 && this.Q1 == null) {
                                o9 o9Var2 = new o9(getParentActivity(), this.currentAccount);
                                this.Q1 = o9Var2;
                                this.O1.addView(o9Var2);
                            }
                            o9Var = this.Q1;
                            if (o9Var != null) {
                                this.O1.j(o9Var, z3, true);
                                return;
                            }
                            return;
                        }
                    }
                }
                z2 = false;
                if (!giftAuctionsController.c.isEmpty()) {
                    z3 = true;
                    if (z3) {
                        o9 o9Var22 = new o9(getParentActivity(), this.currentAccount);
                        this.Q1 = o9Var22;
                        this.O1.addView(o9Var22);
                    }
                    o9Var = this.Q1;
                    if (o9Var != null) {
                    }
                }
            } else {
                z2 = false;
            }
            z3 = z2;
            if (z3) {
            }
            o9Var = this.Q1;
            if (o9Var != null) {
            }
        }
        z = false;
        wo3Var = this.K3;
        ep0Var = this.b;
        if (wo3Var != null) {
            z = false;
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                uscVar = this.S1;
                if (uscVar != null) {
                }
            }
            if (this.fragmentView == null) {
                return;
            } else {
                return;
            }
        }
        z = false;
        this.O1.j(this.R1, z, true);
        S2(true);
        if (this.fragmentView != null) {
        }
        if (this.fragmentView == null) {
        }
    }

    public final ip7 z3(dq3 dq3Var) {
        if (dq3Var == null) {
            return null;
        }
        int i = dq3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().Q[dq3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void z4() {
        cq7.w1(this.currentAccount).B4(0L, "BIRTHDAY_SETUP");
        y5();
        u51 K = b61.b0(this).K(R.raw.chats_infotip, uo6.M0(2131753668, null), uo6.M0(2131745051, null), new en3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void z5() {
        bda bdaVar;
        aq3 aq3Var;
        try {
            mo3 mo3Var = this.G1;
            if (mo3Var != null && mo3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(d7c.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(d7c.s8));
            }
            sp3 sp3Var = this.D0;
            int i = 0;
            if (sp3Var != null && (sp3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                ((GradientDrawable) this.D0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.E() ? d7c.pi : d7c.E8));
                this.D0.invalidate();
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.Q(getThemedColor(d7c.K8), false);
                    this.actionBar.Q(getThemedColor(d7c.L8), true);
                }
                if (this.actionBar.E()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(d7c.X5));
                }
                F5();
            }
            if (this.i0 != null) {
                while (true) {
                    dq3[] dq3VarArr = this.i0;
                    if (i >= dq3VarArr.length) {
                        break;
                    }
                    dq3 dq3Var = dq3VarArr[i];
                    if (dq3Var != null && (aq3Var = dq3Var.a) != null) {
                        aq3Var.setGlowColor(getThemedColor(d7c.X5));
                    }
                    i++;
                }
            }
            lp3 lp3Var = this.G0;
            if (lp3Var != null && (bdaVar = lp3Var.e0) != null) {
                bdaVar.setGlowColor(getThemedColor(d7c.X5));
            }
            oo3 oo3Var = this.H1;
            if (oo3Var != null) {
                oo3Var.setScrimViewBackgroundColor(getThemedColor(d7c.X5));
            }
            ss5 ss5Var = this.t0;
            if (ss5Var != null) {
                ss5Var.i(getThemedColor(d7c.oj));
            }
            ss5 ss5Var2 = this.u0;
            if (ss5Var2 != null) {
                ss5Var2.i(getThemedColor(d7c.oj));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // ow6
    public final void K() {
    }
}
