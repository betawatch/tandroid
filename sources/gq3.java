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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class gq3 extends e implements f38, au4, hg4, rw6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final mm3 K4 = new mm3((byte) 1);
    public static float L4;
    public p22 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final ko0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final ko0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public yn3 C4;
    public up3 D0;
    public ee2 D1;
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
    public np3 G0;
    public oo3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public s1b H0;
    public qo3 H1;
    public aq3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public vo3 I0;
    public t7 I1;
    public ArrayList I2;
    public pn I3;
    public boolean J;
    public hq3 J0;
    public final TextPaint J1;
    public String J2;
    public ap J3;
    public TLRPC.RequestPeerType K;
    public boolean K0;
    public mo3 K1;
    public CharSequence K2;
    public yo3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public txa L2;
    public final no3 L3;
    public ValueAnimator M;
    public float M0;
    public mo3 M1;
    public dk3 M2;
    public final no3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public oo4 N3;
    public boolean O;
    public wb O0;
    public jq3 O1;
    public boolean O2;
    public qra O3;
    public boolean P;
    public g76 P0;
    public iq3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public ap3 Q0;
    public o9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public fr3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public duc S1;
    public int S2;
    public final qra S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final rn3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public et2 V1;
    public int V2;
    public boolean V3;
    public w51 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final rn3 W3;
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
    public kb8 a1;
    public boolean a2;
    public boolean a3;
    public ie3 a4;
    public final fp0 b;
    public tp3 b0;
    public cm3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final fp0 c;
    public xea c0;
    public cm3 c1;
    public TLObject c2;
    public gq3 c3;
    public ArrayList c4;
    public final fp0 d;
    public kea d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final fp0 e;
    public y5d e0;
    public boolean e1;
    public int e2;
    public TLRPC.Chat e3;
    public CharSequence e4;
    public final fp0 f;
    public pq4 f0;
    public final ArrayList f1;
    public boolean f2;
    public TLRPC.ChatFull f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public yg0 g3;
    public float g4;
    public final fp0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public le0 h3;
    public boolean h4;
    public fq3[] i0;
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
    public m06 k4;
    public lx3 l0;
    public ImageView l1;
    public String l2;
    public AnimatorSet l3;
    public TLRPC.FileLocation l4;
    public boolean m0;
    public NumberTextView m1;
    public String m2;
    public boolean m3;
    public TLRPC.FileLocation m4;
    public final fp0 n;
    public t7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public w51 n4;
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
    public final fp0 r;
    public ue9 r0;
    public t7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final fp0 s;
    public c8 s0;
    public c8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public ws5 t0;
    public c8 t1;
    public String t2;
    public w51 t3;
    public int t4;
    public ws5 u0;
    public c8 u1;
    public final dt7 u2;
    public final rp u3;
    public final qx3 u4;
    public boolean v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final lb5 v4;
    public final zqd w;
    public boolean w0;
    public c8 w1;
    public boolean w2;
    public boolean w3;
    public final lb5 w4;
    public boolean x;
    public wy4 x0;
    public c8 x1;
    public boolean x2;
    public boolean x3;
    public final hb5 x4;
    public int y;
    public wy4 y0;
    public c8 y1;
    public boolean y2;
    public boolean y3;
    public final ko0 y4;
    public f81 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final ko0 z4;

    public gq3(Bundle bundle) {
        super(bundle);
        ko0 ko0Var;
        ko0 ko0Var2;
        ko0 ko0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        m93 m93Var = m93.h;
        this.b = new fp0(1, this, m93Var, 350L, false);
        this.c = new fp0(2, this, m93Var, 350L, false);
        this.d = new fp0(3, this, m93Var, 350L, false);
        this.e = new fp0(4, this, m93Var, 350L, false);
        this.f = new fp0(5, this, m93Var, 350L, false);
        this.h = new fp0(6, this, m93Var, 350L, false);
        this.n = new fp0(7, this, m93Var, 350L, false);
        this.r = new fp0(8, this, m93Var, 350L, false);
        this.s = new fp0(9, this, m93Var, 350L, false);
        this.w = new zqd(new rn3(this, (byte) 7));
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
        this.u2 = new dt7();
        this.N2 = new ArrayList();
        this.O2 = true;
        this.u3 = new rp((int[]) null);
        this.L3 = new no3(this, (byte) 0);
        this.M3 = new no3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = ui4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.S3 = new qra(new hv3((byte) 27), (HashSet) hashMap.get(Integer.valueOf(i2)), new vf(i2, (byte) 6));
        this.T3 = new rn3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new rn3(this, (byte) 9);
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
        hb5 d = this.glassEngine.d(new mn3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            qx3 qx3Var = new qx3(false);
            this.u4 = qx3Var;
            lb5 lb5Var = new lb5(d);
            this.w4 = lb5Var;
            lb5Var.f = d;
            lb5Var.d = qx3Var;
            lb5Var.e = -2;
            lb5 lb5Var2 = new lb5(null);
            this.v4 = lb5Var2;
            lb5Var2.f = d;
            lb5Var2.d = qx3Var;
            lb5Var2.e = -3;
            ko0Var2 = new ko0(lb5Var, lb5Var, lb5Var);
            this.A4 = ko0Var2;
            ko0Var2.k = true;
            int M = ol6.e(262144) ? cn.M(8.0f) : cn.M(48.0f);
            ko0Var2.d = M;
            ko0Var2.e = M;
            ko0Var = new ko0(lb5Var2, lb5Var2, lb5Var2);
            this.y4 = ko0Var;
            ko0Var.k = true;
            int M2 = cn.M(48.0f);
            ko0Var.d = M2;
            ko0Var.e = M2;
            ko0Var3 = new ko0(lb5Var2, lb5Var2, lb5Var2);
            this.z4 = ko0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            ko0Var = new ko0(d, d, d);
            this.y4 = ko0Var;
            ko0Var2 = new ko0(d, d, d);
            this.A4 = ko0Var2;
            ko0Var3 = new ko0(d, d, d);
            this.z4 = ko0Var3;
        }
        ko0 ko0Var4 = new ko0(d, d, d);
        this.B4 = ko0Var4;
        ka5 ka5Var = this.glassEngine;
        ko0Var2.j = ka5Var;
        ko0Var.j = ka5Var;
        ko0Var3.j = ka5Var;
        ko0Var4.j = ka5Var;
    }

    public static void F4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = J4;
        if (zArr[i]) {
            return;
        }
        pq7 v1 = pq7.v1(i);
        byte b = 6;
        byte b2 = 1;
        if (v1.p2 == 0 && !v1.getUserConfig().W) {
            SharedPreferences sharedPreferences = pq7.v1(v1.currentAccount).c4;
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
            v1.p2 = 4;
            for (int i2 = 0; i2 < 3; i2++) {
                TLMethod_account_getNotifySettings tLMethod_account_getNotifySettings = new TLMethod_account_getNotifySettings();
                if (i2 == 0) {
                    tLMethod_account_getNotifySettings.peer = new TLRPC.TL_inputNotifyChats();
                } else if (i2 == 1) {
                    tLMethod_account_getNotifySettings.peer = new TLRPC.TL_inputNotifyUsers();
                } else {
                    tLMethod_account_getNotifySettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                }
                v1.getConnectionsManager().sendRequest(tLMethod_account_getNotifySettings, new vl7(v1, i2, b2));
            }
            v1.getConnectionsManager().sendRequest(new TLMethod_account_getReactionsNotifySettings(), new zk7(v1, b));
        }
        if (!v1.getUserConfig().X && !v1.q2) {
            v1.q2 = true;
            v1.getConnectionsManager().sendRequest(new TLMethod_account_getContactSignUpNotification(), new zk7(v1, (byte) 12));
        }
        v1.h3(0, 0, 100, true, null);
        if (v1.s.isEmpty() && !TextUtils.isEmpty(v1.z3)) {
            TLMethod_help_getRecentMeUrls tLMethod_help_getRecentMeUrls = new TLMethod_help_getRecentMeUrls();
            tLMethod_help_getRecentMeUrls.referer = v1.z3;
            v1.getConnectionsManager().sendRequest(tLMethod_help_getRecentMeUrls, new zk7(v1, (byte) 5));
        }
        v1.s3(0, hwc.h(i).f(), false);
        j03.r(i).f();
        x57.e0(i).x(false);
        cn.h3(new kg3(k5Var, b), 200L);
        Iterator it = v1.E3.iterator();
        while (it.hasNext()) {
            x57.e0(i).f1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    public static void J3(yx1 yx1Var, fi7 fi7Var) {
        if (fi7Var == null || !fi7Var.A2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(fi7Var.z) ? fi7Var.z : fi7Var.v;
            CharSequence z1 = cn.z1(charSequence, fi7Var.b2, null);
            if (z1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) z1;
                fx4[] fx4VarArr = (fx4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fx4.class);
                if (fx4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(fx4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(fx4VarArr[0]);
                    for (int i = 1; i < fx4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(fx4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(fx4VarArr[i]);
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
                    yx1Var.Ub(fi7Var.P1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public static cm3 u3(fq3 fq3Var) {
        cq3 cq3Var = fq3Var.a;
        for (int i = 0; i < cq3Var.getChildCount(); i++) {
            View childAt = cq3Var.getChildAt(i);
            if (childAt instanceof cm3) {
                cm3 cm3Var = (cm3) childAt;
                if (cm3Var.T()) {
                    return cm3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        yo3 yo3Var = this.K3;
        if (yo3Var == null || !yo3Var.c()) {
            return 0.0f;
        }
        return this.K3.e;
    }

    public final void A4() {
        pq7.v1(this.currentAccount).A4(0L, "PREMIUM_CHRISTMAS");
        y5();
        w51 G = d61.b0(this).G(R.raw.gift, 4, xo6.M0(2131753285, null));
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
        vp7 vp7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.D0 == null || this.inPreviewMode || this.v3) {
            return;
        }
        yo3 yo3Var = this.K3;
        if (yo3Var == null || !yo3Var.c()) {
            g76 g76Var = this.P0;
            String str = null;
            if (g76Var != null) {
                g76Var.v();
                this.P0 = null;
            }
            ArrayList U0 = getMessagesController().U0();
            int size = U0.size();
            fp0 fp0Var = this.r;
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
                        lo3 lo3Var = this.i0[0].d;
                        lo3Var.h = 0;
                        lo3Var.f();
                        fq3 fq3Var = this.i0[0];
                        fq3Var.s = this.W0;
                        fq3Var.d.f();
                    }
                    this.i0[1].setVisibility(8);
                    fq3 fq3Var2 = this.i0[1];
                    fq3Var2.h = 0;
                    lo3 lo3Var2 = fq3Var2.d;
                    lo3Var2.h = 0;
                    lo3Var2.f();
                    fq3 fq3Var3 = this.i0[1];
                    fq3Var3.s = this.W0;
                    fq3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.a4 != null) ? false : z2;
                        if (!this.v3) {
                            fp0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        fq3[] fq3VarArr = this.i0;
                        if (i >= fq3VarArr.length) {
                            break;
                        }
                        fq3 fq3Var4 = fq3VarArr[i];
                        if (fq3Var4.s == 0 && fq3Var4.w == 2 && F3() && ((K0 = this.i0[i].c.K0()) == 0 || K0 == 1)) {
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
                        fp0Var.a(this.x, z9);
                    }
                }
                int currentTabId = this.D0.getCurrentTabId();
                int currentTabStableId = this.D0.getCurrentTabStableId();
                if (currentTabId == this.D0.getDefaultTabId() || currentTabId < U0.size()) {
                    objArr = false;
                } else {
                    this.D0.P = -1;
                    objArr = true;
                }
                up3 up3Var = this.D0;
                up3Var.h.clear();
                up3Var.o0.clear();
                up3Var.q0.clear();
                up3Var.r0.clear();
                up3Var.s0.clear();
                up3Var.t0.clear();
                up3Var.Q = 0;
                int size2 = U0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((vp7) U0.get(i2)).d()) {
                        this.D0.b(i2, 0, xo6.M0(2131750730, str), null, false, true, ((vp7) U0.get(i2)).p);
                        z5 = z6;
                    } else {
                        vp7 vp7Var2 = (vp7) U0.get(i2);
                        z5 = z6;
                        this.D0.b(i2, vp7Var2.o, vp7Var2.b, vp7Var2.c, vp7Var2.n, false, ((vp7) U0.get(i2)).p);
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
                            up3 up3Var2 = this.D0;
                            if (up3Var2.k(up3Var2.p0.get(currentTabId, -1))) {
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
                    fq3[] fq3VarArr2 = this.i0;
                    if (i3 >= fq3VarArr2.length) {
                        break;
                    }
                    if (fq3VarArr2[i3].h >= U0.size()) {
                        this.i0[i3].h = U0.size() - 1;
                    }
                    this.i0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                up3 up3Var3 = this.D0;
                up3Var3.J.setItemAnimator(z8 ? up3Var3.x0 : null);
                up3Var3.M.f();
                if (isEmpty) {
                    v5(z10);
                }
                up3 up3Var4 = this.D0;
                int currentTabId2 = up3Var4.getCurrentTabId();
                ArrayList arrayList = up3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((xo4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((xo4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    up3 up3Var5 = this.D0;
                    ArrayList arrayList2 = up3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        up3Var5.i((xo4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            x5(r5);
            int i5 = this.i0[r5].s;
            if ((i5 == 7 || i5 == 8) && (vp7Var = getMessagesController().Q[i5 - 7]) != null) {
                for (int i6 = 0; i6 < U0.size(); i6++) {
                    vp7 vp7Var3 = (vp7) U0.get(i6);
                    if (vp7Var3 == null || vp7Var3.a != vp7Var.a) {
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
        pq7.v1(this.currentAccount).A4(0L, "PREMIUM_RESTORE");
        y5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        np3 np3Var;
        boolean z4;
        y5d y5dVar;
        if (!this.v3 || this.q2 || (np3Var = this.G0) == null) {
            return;
        }
        ArrayList<nq4> currentSearchFilters = np3Var.getCurrentSearchFilters();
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
                this.f0.L1(arrayList, arrayList2, z2);
                z4 = true;
                if (!z4) {
                    this.f0.L1(null, null, false);
                }
                if (!z3) {
                    this.f0.getAdapter().f();
                }
                y5dVar = this.e0;
                if (y5dVar != null) {
                    y5dVar.c(z4, true);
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
        y5dVar = this.e0;
        if (y5dVar != null) {
        }
        this.f0.setEnabled(z4);
        this.s.a(z4, true);
    }

    public final upb C3() {
        return getMessagesController().R1();
    }

    public final /* synthetic */ void C4() {
        pq7.v1(this.currentAccount).A4(0L, this.F3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        y5();
    }

    public final void C5() {
        float f = (((-this.p4) - this.s4) - this.z1) - this.A1;
        wy4 wy4Var = this.x0;
        if (wy4Var != null) {
            wy4Var.setTranslationY(f);
        }
        wy4 wy4Var2 = this.y0;
        if (wy4Var2 != null) {
            wy4Var2.setTranslationY(f - cn.M(52.0f));
            ws5 ws5Var = this.t0;
            if (ws5Var != null) {
                ws5Var.setTranslationY(f - cn.M(52.0f));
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
            zp3 zp3Var = (zp3) this.fragmentView;
            zp3Var.removeView(undoViewArr[0]);
            zp3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final /* synthetic */ void D4() {
        pq7.v1(this.currentAccount).A4(0L, "USERPIC_SETUP");
        y5();
    }

    public final void D5(boolean z) {
        boolean z2 = this.q2;
        boolean z3 = (!z2 || this.W0 == 10) && this.b3 == 0 && this.d3 == 0 && !this.inPreviewMode && (!this.o2 || z2) && !this.d4;
        wy4 wy4Var = this.x0;
        if (wy4Var != null) {
            wy4Var.e(z3, z);
        }
        wy4 wy4Var2 = this.y0;
        if (wy4Var2 != null) {
            wy4Var2.e(z3, z);
        }
    }

    public final vp7 E3() {
        fq3[] fq3VarArr = this.i0;
        if (fq3VarArr != null && fq3VarArr[0] != null) {
            ArrayList U0 = getMessagesController().U0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < U0.size()) {
                return (vp7) U0.get(i);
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
        fq3 fq3Var;
        if (this.W0 != 0) {
            return;
        }
        rn3 rn3Var = this.T3;
        cn.r(rn3Var);
        cn.h3(rn3Var, 500L);
        fq3[] fq3VarArr = this.i0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        cq3 cq3Var = (fq3VarArr == null || (fq3Var = fq3VarArr[0]) == null) ? null : fq3Var.a;
        if (cn.S1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).u0;
        }
        qra qraVar = this.S3;
        if (cq3Var != null && !this.v3 && cq3Var.getScrollState() == 0) {
            qb5 qb5Var = ui4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof sw6) && ((sw6) eVar).j0() == this) {
                        e = ui4.e(eVar) && !ui4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = cq3Var.getPaddingTop() + this.R;
                            float height = cq3Var.getHeight() - cq3Var.getPaddingBottom();
                            i = 0;
                            while (i < cq3Var.getChildCount()) {
                                View childAt = cq3Var.getChildAt(i);
                                if ((childAt instanceof cm3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((cm3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (hh2.V(getMessagesController().N0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().X.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    fi7 fi7Var = (fi7) obj;
                                                    if (fi7Var.i1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, fi7Var.i1());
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
                            Object obj2 = qraVar.b;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) qraVar.e).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    qraVar.p(uptimeMillis, jArr3);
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
                            qraVar.P();
                            qraVar.e = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = ui4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = cq3Var.getPaddingTop() + this.R;
                float height2 = cq3Var.getHeight() - cq3Var.getPaddingBottom();
                i = 0;
                while (i < cq3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = qraVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                qraVar.P();
                qraVar.e = linkedHashMap2;
                return;
            }
        }
        qraVar.P();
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
                        if (getFileLoader().V(((fi7) getDownloadController().K.get(i)).W0())) {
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
                this.s0.setSubtext(xo6.M0(z4 ? z5 ? 2131748244 : 2131748243 : 2131748242, null));
                this.r0.b(z4, z5, z);
            }
        }
    }

    @Override // rw6
    public final lb5 F() {
        return this.w4;
    }

    public final boolean F3() {
        if (this.q2 || this.W0 != 0 || this.d3 != 0 || this.b3 != 0) {
            return false;
        }
        pq7 messagesController = getMessagesController();
        messagesController.getClass();
        return yxa.m1 && messagesController.W.f(2305843009213693953L) != null;
    }

    public final void F5() {
        if (!this.x3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.b3 == 0 && this.d3 == 0) ? l8c.p8 : l8c.I8);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = l8c.s8;
        aVar.L(or2.f(this.C1, themedColor, getThemedColor(i)), false);
        this.actionBar.L(or2.f(this.C1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(or2.f(this.C1, getThemedColor((this.b3 == 0 && this.d3 == 0) ? l8c.n8 : l8c.H8), getThemedColor(l8c.t8)), false);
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
        if ((!this.actionBar.D() || this.actionBar.E(null)) && P4(this.i0[0], dialog)) {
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
        if (getMessagesController().y2(j2) || getMessagesController().F2(j2)) {
            pq7 messagesController = getMessagesController();
            et7 messagesStorage = messagesController.getMessagesStorage();
            tn7 tn7Var = new tn7(messagesController, j2);
            pv3 pv3Var = messagesStorage.a;
            ij2 ij2Var = new ij2((Object) messagesStorage, j2, (Object) tn7Var, (byte) 5);
            j2 = j2;
            pv3Var.b(ij2Var);
        }
        getMessagesController().A3(j2, 0L);
        pq7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.v3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.W1.remove(i4);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void G5() {
        txa txaVar;
        oo3 oo3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (oo3Var == null) {
            if (this.W0 == 10) {
                I3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        H5();
        if (arrayList.isEmpty()) {
            String M0 = xo6.M0((this.W0 == 3 && this.k2 == null) ? 2131750493 : 2131745222, null);
            boolean z = this.Z3;
            boolean isEmpty = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.R(M0, true, 350L, m93.h);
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
                if (!this.f4 && (txaVar = this.L2) != null) {
                    this.f4 = true;
                    String M02 = xo6.M0(2131744982, null);
                    txaVar.j();
                    txaVar.J = M02;
                    ((p5b) txaVar.a[0].f).l(M02, false);
                    fka fkaVar = new fka(txaVar, (byte) 15);
                    txaVar.K = fkaVar;
                    cn.h3(fkaVar, 1000L);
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
                long P1 = getMessagesController().P1(longValue);
                if (P1 <= 0 && longValue > 0) {
                    P1 = km3.j(getMessagesController().S2(longValue));
                }
                j += P1;
            }
            this.H1.i(i, j, true);
            this.G1.Q2();
            boolean z2 = this.Z3;
            boolean isEmpty2 = arrayList.isEmpty();
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(xo6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.R(xo6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, m93.h);
            }
        }
        this.Z3 = arrayList.isEmpty();
    }

    public final boolean H2(long j, View view) {
        if (this.q2 && getMessagesController().y2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.N2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof cm3) {
                ((cm3) view).a0(false, true);
            } else if (view instanceof tc9) {
                ((tc9) view).u(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof cm3) {
            ((cm3) view).a0(true, true);
        } else if (view instanceof tc9) {
            ((tc9) view).u(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H3(boolean z) {
        boolean z2;
        this.actionBar.C();
        this.N2.clear();
        ag0 ag0Var = this.j1;
        if (ag0Var != null) {
            ag0Var.c(true, 0.0f);
        }
        up3 up3Var = this.D0;
        if (up3Var != null) {
            up3Var.c(l8c.E8, l8c.C8, l8c.D8, l8c.F8, l8c.X5);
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
            fq3[] fq3VarArr = this.i0;
            if (i >= fq3VarArr.length) {
                break;
            }
            fq3 fq3Var = fq3VarArr[i];
            if (fq3Var != null) {
                fq3Var.a.P0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, cn.M((this.O ? 81 : 0) + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new un3(this, max, (byte) 1));
        this.A3.addListener(new hp3(this, max, b));
        this.A3.setInterpolator(m93.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                vp7 vp7Var = (vp7) arrayList.get(i2);
                go4.H0(vp7Var, vp7Var.g, vp7Var.b, vp7Var.c, vp7Var.n, vp7Var.m, vp7Var.h, vp7Var.i, vp7Var.j, false, false, true, true, false, this, null);
                i2++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.e1) {
            getMessagesController().C4(this.b3, 0L, null);
            z2 = 0;
            this.e1 = false;
        } else {
            z2 = 0;
        }
        x5(true);
        if (this.i0 != null) {
            int i3 = z2;
            while (true) {
                fq3[] fq3VarArr2 = this.i0;
                if (i3 >= fq3VarArr2.length) {
                    break;
                }
                fq3VarArr2[i3].d.L = z2;
                i3++;
            }
        }
        int i4 = pq7.A5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        O5(196608 | i5, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (hh2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = hh2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.K.bot_participant) == null || !bool2.booleanValue() || getMessagesController().C2(chat, user) || hh2.b(chat)))) {
                Boolean bool3 = this.K.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.K.forum;
                if ((bool4 == null || bool4.booleanValue() == hh2.c0(chat)) && ((this.K.user_admin_rights == null || getMessagesController().G3(chat, getUserConfig().f(), this.K.user_admin_rights)) && (this.K.bot_admin_rights == null || getMessagesController().G3(chat, user, this.K.bot_admin_rights) || hh2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void H5() {
        txa txaVar = this.L2;
        if (txaVar != null) {
            int i = this.currentAccount;
            txaVar.h(i);
            txaVar.d = hwc.h(k5.a(i).a).e();
            ArrayList arrayList = txaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            d34 d34Var = txaVar.a[0];
            if (txaVar.b == 1) {
                ((p5b) d34Var.e).l(txaVar.c(d34Var), false);
            }
        }
    }

    @Override // au4
    public final List I() {
        return Arrays.asList(new zt4(xo6.M0(2131751571, null)), new zt4(xo6.M0(2131751999, null), new gn3(this, (byte) 28)), new zt4(xo6.M0(2131751572, null), new gn3(this, (byte) 29)));
    }

    public final void I2(nq4 nq4Var) {
        np3 np3Var;
        if (!this.v3 || (np3Var = this.G0) == null) {
            return;
        }
        ArrayList arrayList = np3Var.G0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (nq4Var.b((nq4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(nq4Var);
        tp3 tp3Var = this.b0;
        tp3Var.K.add(nq4Var);
        tp3Var.N = r1.size() - 1;
        tp3Var.f();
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
            ws5 ws5Var = this.t0;
            if (ws5Var != null) {
                ws5Var.f(true);
            }
            ws5 ws5Var2 = this.u0;
            if (ws5Var2 != null) {
                ws5Var2.f(true);
            }
        }
    }

    public final boolean I4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.K;
        if (user == null || uwc.B(user) || uwc.z(user)) {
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
            fi7 fi7Var = (fi7) obj;
            if (fi7Var.I0() != null && fi7Var.I0().size >= 157286400) {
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
            fi7 fi7Var2 = (fi7) obj2;
            if (fi7Var2.I0() != null && fi7Var2.I0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().R3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && s48.A0(parentActivity)) {
                if (z) {
                    showDialog(new s48(parentActivity, !hkf.a(), new sn3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    ef efVar = el.v(parentActivity, new fn3(this, b)).a;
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
            } else if ((i <= 28 || g41.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
        i01 j = j19.j(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().P != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, yxa.m1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? xo6.M0(2131748318, null) : null, xo6.M0(yxa.m1 ? 2131746807 : 2131748963, null)};
        j50 j50Var = new j50(this, b);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = j50Var;
        showDialog(j);
    }

    public final void J5(TLRPC.User user, boolean z) {
        pn pnVar;
        vo3 vo3Var = this.I0;
        pn pnVar2 = null;
        if (vo3Var != null && (pnVar = vo3Var.e0) != null && vo3Var.u0 != null) {
            Long i = uwc.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                pnVar.j(i.longValue(), z);
                pnVar.m(z2, z);
            } else {
                if (user != null) {
                    pq7.v1(vo3Var.f);
                    if (pq7.I2(user)) {
                        if (vo3Var.R0 == null) {
                            vo3Var.R0 = vo3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            vo3Var.R0 = new wm3(cn.M(18.0f), cn.M(18.0f), vo3Var.R0);
                        }
                        Drawable drawable = vo3Var.R0;
                        int i2 = l8c.ii;
                        gq3 gq3Var = vo3Var.i0;
                        n9c.x(vo3Var, drawable, i2, gq3Var != null ? gq3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        pnVar.g(vo3Var.R0, z);
                        pnVar.m(false, z);
                    }
                }
                pnVar.g(null, z);
                pnVar.m(false, z);
            }
            pnVar.k(Integer.valueOf(vo3Var.f(l8c.ii)));
            vo3Var.d0.invalidate();
        }
        if (this.I3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = uwc.i(user);
        this.G3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.I3.j(i3.longValue(), z);
            this.I3.m(z3, z);
            if (z3) {
                this.G3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new ln3(this, (byte) 1));
            xja.r(this.currentAccount);
        } else {
            if (user != null) {
                pq7.v1(this.currentAccount);
                if (pq7.I2(user)) {
                    if (this.P3 == null) {
                        this.P3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.P3 = new lp3(cn.M(18.0f), cn.M(18.0f), this.P3);
                    }
                    Drawable drawable2 = this.P3;
                    int themedColor = getThemedColor(l8c.ii);
                    this.H4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.I3.g(this.P3, z);
                    this.I3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new ln3(this, (byte) 2));
                    xja.r(this.currentAccount);
                }
            }
            this.I3.g(null, z);
            this.I3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        pn pnVar3 = this.I3;
        int i4 = l8c.ii;
        pnVar3.k(Integer.valueOf(getThemedColor(i4)));
        ap apVar = this.J3;
        if (apVar != null) {
            apVar.setColor(getThemedColor(i4));
        }
        ap3 ap3Var = this.Q0;
        if (ap3Var == null || !(ap3Var.getContentView() instanceof xja)) {
            return;
        }
        p5b titleTextView = this.actionBar.getTitleTextView();
        xja xjaVar = (xja) this.Q0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            pn pnVar4 = this.I3;
            if (rightDrawable == pnVar4) {
                pnVar2 = pnVar4;
            }
        }
        xjaVar.x(pnVar2, titleTextView);
    }

    public final void K2(CharSequence charSequence) {
        if (this.G1 != null) {
            if (this.I2 == null && this.J2 == null && this.K2 == null) {
                return;
            }
            if (this.L2 == null) {
                txa txaVar = new txa(getParentActivity(), getResourceProvider());
                this.L2 = txaVar;
                byte b = 11;
                txaVar.setLayoutClickListener(new ln3(this, b));
                this.L2.setOnModeChangeListener(new mn3(this, b));
                oo3 oo3Var = this.G1;
                txa txaVar2 = this.L2;
                if (txaVar2 == null) {
                    oo3Var.getClass();
                } else {
                    oo3Var.y2 = txaVar2;
                    oo3Var.addView(txaVar2, 0, mgf.e(-1, 48, 51));
                    oo3Var.Y3 = false;
                    oo3Var.U();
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
                    txa txaVar3 = this.L2;
                    txaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        txaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        txa txaVar4 = this.L2;
                        txaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            txaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            this.G1.setOverrideHint(xo6.M0(G3() ? 2131754447 : 2131745015, null));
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
        qx3 qx3Var;
        if (Build.VERSION.SDK_INT < 31 || (qx3Var = this.u4) == null) {
            return;
        }
        if (the.a(i, 4)) {
            int M = cn.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.p4) - cn.M(8.0f);
            int M2 = measuredHeight - cn.M(56.0f);
            int M3 = cn.M(this.O ? 81.0f : 0.0f) + cn.M(48.0f) + this.actionBar.getMeasuredHeight();
            up3 up3Var = this.D0;
            boolean z = false;
            int measuredHeight2 = M3 + ((up3Var == null || up3Var.getVisibility() != 0) ? 0 : this.D0.getMeasuredHeight());
            jq3 jq3Var = this.O1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((jq3Var == null || jq3Var.getVisibility() != 0) ? 0 : this.O1.getSumHeightOfAllVisibleChild()) + ((int) this.R);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.E4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), cn.Y1(this.b.e, sumHeightOfAllVisibleChild, cn.M(30.0f) + measuredHeight3 + (this.d0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.a0;
            RectF rectF = this.F4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, ol6.e(262144) ? 0.0f : -cn.M(48.0f));
            } else {
                if (this.G1 != null && this.D1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - M2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, ol6.e(262144) ? 0.0f : -cn.M(48.0f));
                }
                qx3Var.g(z ? 2 : 1, this.D4);
            }
            z = true;
            qx3Var.g(z ? 2 : 1, this.D4);
        }
        qx3Var.e(this.C4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
    public final void K4(View view, int i, to9 to9Var) {
        to9 to9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        fi7 fi7Var;
        long j2;
        long j3;
        lfa lfaVar;
        yo3 yo3Var;
        long j4;
        long j5;
        int i5;
        fi7 fi7Var2;
        long E;
        long j6;
        long j7;
        TLRPC.Chat N0;
        boolean z2;
        np3 np3Var;
        int i6;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i7;
        if (getParentActivity() != null) {
            boolean z3 = to9Var instanceof rq3;
            if (z3) {
                rq3 rq3Var = (rq3) to9Var;
                int i8 = rq3Var.h;
                if (i8 == 7 || i8 == 8) {
                    vp7 vp7Var = getMessagesController().Q[i8 == 7 ? (char) 0 : (char) 1];
                    if (vp7Var != null) {
                        i6 = vp7Var.a;
                        J = rq3Var.J(i);
                        if (this.H2 == null && rq3Var.n && to9Var.d(i) == 21) {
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
                                    if (this.actionBar.E(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new gq3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.E(null)) {
                                    p5(j8, view);
                                    return;
                                }
                                to9Var2 = to9Var;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                fi7Var = null;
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
                                        showDialog(new iob(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                to9Var2 = to9Var;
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
                                    showDialog(new l96(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (hh2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new l96(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i7 = 0;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                fi7Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        to9Var2 = to9Var;
                        i7 = 0;
                        i2 = i7;
                        z = false;
                        i3 = 0;
                        fi7Var = null;
                        i4 = i6;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i6 = 0;
                J = rq3Var.J(i);
                if (this.H2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                to9Var2 = to9Var;
                i7 = 0;
                i2 = i7;
                z = false;
                i3 = 0;
                fi7Var = null;
                i4 = i6;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                to9Var2 = to9Var;
                np3 np3Var2 = this.G0;
                if (np3Var2 == null || to9Var2 != (lfaVar = np3Var2.h0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    fi7Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = lfaVar.I(i);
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
                        E = km3.E(encryptedChat.id);
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = encryptedChat;
                        }
                    } else {
                        if (I instanceof fi7) {
                            fi7Var2 = (fi7) I;
                            long E0 = fi7.E0(fi7Var2.k);
                            int i1 = fi7Var2.i1();
                            j = 0;
                            j5 = hh2.c0(getMessagesController().N0(Long.valueOf(-E0))) ? fi7.i2(fi7Var2.K1, fi7Var2.k, true, false) : 0L;
                            np3 np3Var3 = this.G0;
                            if (np3Var3 != null) {
                                lfa lfaVar2 = np3Var3.h0;
                                lfaVar2.n0.a(lfaVar2.d0);
                            }
                            i5 = i1;
                            j4 = E0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                np3 np3Var4 = this.G0;
                                if (np3Var4 != null && !np3Var4.h0.N.isEmpty()) {
                                    this.b0.r.setText(str3);
                                    this.b0.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    vz7 vz7Var = new vz7(this, getParentActivity());
                                    vz7Var.D0(str3, true);
                                    vz7Var.show();
                                }
                            } else if (I instanceof g03) {
                                g03 g03Var = (g03) I;
                                el.u(this, g03Var.i, g03Var.j, (String) g03Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (yo3Var = this.K3) != null && (yo3Var.getFragment() instanceof qkc)) {
                                j4 = -((qkc) this.K3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                fi7Var2 = null;
                            }
                            i5 = 0;
                            fi7Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.D()) {
                            if (this.actionBar.E("search_dialogs_action_mode") && i5 == 0 && !z) {
                                p5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        fi7Var = fi7Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    fi7Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    fi7Var = fi7Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.q2) {
                    if (P5(j3)) {
                        if ((!getMessagesController().y2(j3) && !getMessagesController().q2(j3)) || O3(j3)) {
                            ArrayList arrayList = this.N2;
                            if (!arrayList.isEmpty() || (this.W0 == 3 && this.k2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || R2(j3)) {
                                    boolean H2 = H2(j3, view);
                                    np3 np3Var5 = this.G0;
                                    if (np3Var5 != null && to9Var2 == np3Var5.h0) {
                                        this.actionBar.s(true);
                                        t3(j3, H2);
                                    }
                                    G5();
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.r2 && getMessagesController().q2(j3)) {
                            Bundle bundle2 = new Bundle(this.arguments);
                            bundle2.putLong("community_id", -j3);
                            gq3 gq3Var = new gq3(bundle2);
                            gq3Var.c3 = this;
                            gq3Var.H2 = this.H2;
                            presentFragment(gq3Var);
                            return;
                        }
                        if (!this.r2 || ((!getMessagesController().y2(j3) || O3(j3)) && !getMessagesController().F2(j3))) {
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
                        qkc qkcVar = new qkc(bundle3);
                        qkcVar.P0 = this;
                        presentFragment(qkcVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (km3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (km3.D(j3)) {
                        bundle4.putLong("user_id", j3);
                    } else {
                        if (i3 == 0 || (N0 = getMessagesController().N0(Long.valueOf(-j3))) == null || N0.migrated_to == null) {
                            j7 = j3;
                        } else {
                            bundle4.putLong("migrated_to", j3);
                            j7 = -N0.migrated_to.channel_id;
                        }
                        bundle4.putLong("chat_id", -j7);
                    }
                }
                if (i3 != 0) {
                    bundle4.putInt("message_id", i3);
                } else if (z) {
                    TLObject tLObject = this.c2;
                    if (tLObject != null) {
                        np3 np3Var6 = this.G0;
                        if (np3Var6 != null) {
                            np3Var6.h0.Q(this.b2, tLObject);
                        }
                        this.c2 = null;
                    }
                } else {
                    m3();
                }
                boolean z4 = (xo6.a0 || this.o2 || (cn.S1() && i2 != 0) || !ol6.e(64) || this.d3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (cn.S1() && ((!getMessagesController().y2(j3) || !z4) && this.u2.a == j3 && ((np3Var = this.G0) == null || to9Var2 != np3Var.h0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.u0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (ds1.n(1, fragmentStack) instanceof yx1)) {
                            ((yx1) ds1.n(1, fragmentStack)).qa();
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
                np3 np3Var7 = this.G0;
                if (np3Var7 != null && np3Var7.E0) {
                    np3Var7.R(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().V3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", hwc.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    s1b s1bVar = this.H0;
                    if (s1bVar == null) {
                        s1bVar = new s1b(this);
                        this.H0 = s1bVar;
                    }
                    presentFragment(new f07(bundle5, s1bVar));
                    return;
                }
                if (this.s2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(j38.s, new Object[0]);
                        yx1 yx1Var = new yx1(bundle4);
                        J3(yx1Var, fi7Var);
                        presentFragment(yx1Var);
                        return;
                    }
                    return;
                }
                this.E3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(-j3));
                    TLRPC.Dialog T0 = getMessagesController().T0(j3);
                    boolean V = hh2.V(N02);
                    boolean z5 = T0 != null && T0.view_forum_as_messages;
                    int b = (this.d3 == j || N02 == null) ? 0 : zt2.b(this.currentAccount, -N02.id);
                    if (b == 3) {
                        showDialog(new l96(getParentActivity(), N02, null, this, this.resourceProvider));
                        return;
                    }
                    if (b == 4) {
                        ax2.v(null, V ? 2131751853 : 2131751850, d61.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (N02 == null || !(((z2 = N02.monoforum) || N02.forum) && j6 == j)) {
                        if (hh2.Y(N02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", N02.id);
                            presentFragment(new gq3(bundle6));
                            return;
                        }
                        yx1 yx1Var2 = new yx1(bundle4);
                        if (j6 != j) {
                            px4.a(yx1Var2, dt7.a(j3, j6));
                        }
                        if (z3 && km3.D(j3) && getMessagesController().W.f(j3) == null) {
                            x57 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.C0;
                            mediaDataController.q1();
                            if (document != null) {
                                yx1Var2.ja = document;
                                yx1Var2.ka = true;
                            }
                        }
                        if (cn.S1()) {
                            yo3 yo3Var2 = this.K3;
                            if (yo3Var2.a != null) {
                                yo3Var2.a();
                            }
                        }
                        J3(yx1Var2, fi7Var);
                        presentFragment(yx1Var2);
                        return;
                    }
                    if (z2) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !hh2.A(this.currentAccount, N02, 24));
                        yx1 yx1Var3 = new yx1(bundle4);
                        J3(yx1Var3, fi7Var);
                        presentFragment(yx1Var3);
                        return;
                    }
                    if (hh2.a(N02)) {
                        yx1 yx1Var4 = new yx1(bundle4);
                        px4.a(yx1Var4, dt7.a(-N02.id, getMessagesController().d4.getLong(yz6.l(N02.id, "forumlasttopic"), 1L)));
                        presentFragment(yx1Var4);
                        return;
                    }
                    if (!ol6.e(64) || this.d3 != j) {
                        if (!z5) {
                            presentFragment(new qkc(bundle4));
                            return;
                        }
                        yx1 yx1Var5 = new yx1(bundle4);
                        J3(yx1Var5, fi7Var);
                        presentFragment(yx1Var5);
                        return;
                    }
                    if (!z4) {
                        if (!z5) {
                            presentFragment(new qkc(bundle4));
                            return;
                        }
                        yx1 yx1Var6 = new yx1(bundle4);
                        J3(yx1Var6, fi7Var);
                        presentFragment(yx1Var6);
                        return;
                    }
                    if (this.o2) {
                        return;
                    }
                    if (z5) {
                        yx1 yx1Var7 = new yx1(bundle4);
                        J3(yx1Var7, fi7Var);
                        presentFragment(yx1Var7);
                        return;
                    }
                    yo3 yo3Var3 = this.K3;
                    fp3 fp3Var = yo3Var3.a;
                    if (fp3Var == null || (-fp3Var.a) != j3) {
                        cq3 cq3Var = this.i0[0].a;
                        cq3Var.z3 = 0.0f;
                        cq3Var.A3 = cq3Var.y3;
                        cq3Var.B3 = cq3Var.s3 != 0.0f;
                        fp3 fp3Var2 = new fp3(bundle4);
                        fp3Var2.Q0 = this;
                        final yo3 yo3Var4 = this.K3;
                        hx5 parentLayout = getParentLayout();
                        rp rpVar = yo3Var4.n;
                        if (!yo3Var4.r) {
                            yo3Var4.x = parentLayout;
                            fp3Var2.onFragmentCreate();
                            fp3Var2.setInPreviewMode(true);
                            fp3Var2.setParentLayout(parentLayout);
                            View performCreateView = fp3Var2.performCreateView(yo3Var4.getContext());
                            fp3Var2.onResume();
                            yo3Var4.b = performCreateView;
                            yo3Var4.addView(performCreateView);
                            final fp3 fp3Var3 = yo3Var4.a;
                            gsb gsbVar = fp3Var2.e;
                            yo3Var4.c = gsbVar;
                            yo3Var4.addView(gsbVar);
                            yo3Var4.a = fp3Var2;
                            d4a.U = j;
                            d4a.U = -fp3Var2.a;
                            if (fp3Var2.getActionBar() != null) {
                                org.telegram.ui.ActionBar.a actionBar = fp3Var2.getActionBar();
                                yo3Var4.d = actionBar;
                                yo3Var4.addView(actionBar);
                                yo3Var4.d.i1 = new hy9(yo3Var4, (byte) 8);
                            }
                            byte b2 = 13;
                            if (fp3Var3 != null) {
                                final fp3 fp3Var4 = yo3Var4.a;
                                if (yxa.c()) {
                                    g9b g9bVar = yo3Var4.y;
                                    if (g9bVar != null) {
                                        g9bVar.d();
                                    }
                                    fp3Var4.onTransitionAnimationStart(true, false);
                                    yo3Var4.I = fp3Var3;
                                    yo3Var4.w = true;
                                    rpVar.d();
                                    g9b g9bVar2 = new g9b(new tt4(0.0f));
                                    yo3Var4.y = g9bVar2;
                                    g9bVar2.m = ds1.k(1000.0f, 400.0f, 1.0f);
                                    d4a.f(fp3Var3, fp3Var4, 0.0f);
                                    yo3Var4.y.b(new a40(yo3Var4, b2));
                                    yo3Var4.y.a(new lz3() { // from class: b4a
                                        @Override // lz3
                                        public final void a(g9b g9bVar3, boolean z6, float f, float f2) {
                                            yo3 yo3Var5 = yo3.this;
                                            if (yo3Var5.y == null) {
                                                return;
                                            }
                                            yo3Var5.y = null;
                                            fp3 fp3Var5 = fp3Var4;
                                            fp3Var5.onTransitionAnimationEnd(true, false);
                                            fp3 fp3Var6 = fp3Var3;
                                            d4a.f(fp3Var6, fp3Var5, 1.0f);
                                            yo3Var5.w = false;
                                            yo3Var5.I = null;
                                            fp3Var6.onPause();
                                            fp3Var6.onFragmentDestroy();
                                            yo3Var5.removeView(fp3Var6.getFragmentView());
                                            yo3Var5.removeView(fp3Var6.getActionBar());
                                            yo3Var5.n.e();
                                        }
                                    });
                                    yo3Var4.y.h();
                                } else {
                                    fp3Var4.onTransitionAnimationStart(true, false);
                                    fp3Var4.onTransitionAnimationEnd(true, false);
                                    d4a.f(fp3Var3, fp3Var4, 1.0f);
                                    yo3Var4.w = false;
                                    yo3Var4.I = null;
                                    fp3Var3.onPause();
                                    fp3Var3.onFragmentDestroy();
                                    yo3Var4.removeView(fp3Var3.getFragmentView());
                                    yo3Var4.removeView(fp3Var3.getActionBar());
                                    rpVar.e();
                                }
                            } else if (!yo3Var4.f) {
                                yo3Var4.f = true;
                                if (yxa.c()) {
                                    rpVar.d();
                                    yo3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    yo3Var4.e = 0.0f;
                                    yo3Var4.e(true);
                                    yo3Var4.g();
                                    fp3Var2.onTransitionAnimationStart(true, false);
                                    yo3Var4.h.addUpdateListener(new f99(yo3Var4, (byte) 18));
                                    yo3Var4.h.addListener(new fh8(yo3Var4, fp3Var2, b2));
                                    yo3Var4.h.setDuration(250L);
                                    yo3Var4.h.setInterpolator(m93.f);
                                    yo3Var4.h.setStartDelay(yxa.o() >= 2 ? 50L : 150L);
                                    yo3Var4.h.start();
                                } else {
                                    yo3Var4.e(true);
                                    fp3Var2.onTransitionAnimationStart(true, false);
                                    fp3Var2.onTransitionAnimationEnd(true, false);
                                    yo3Var4.e = 1.0f;
                                    yo3Var4.g();
                                    yo3Var4.d(false);
                                }
                            }
                            fp3Var2.setPreviewDelegate(new jk9((Object) yo3Var4, (byte) 15));
                            WeakHashMap weakHashMap = m4d.a;
                            c4d.c(yo3Var4);
                        }
                    } else {
                        yo3Var3.a();
                    }
                    np3 np3Var8 = this.G0;
                    if (np3Var8 != null) {
                        np3Var8.S();
                    }
                }
            }
        }
    }

    public final void K5() {
        boolean p5 = getMessagesController().p5();
        if (this.U3 != p5) {
            C5();
            if (!this.U3 && p5 && this.t0 != null && (j03.w() || !getContactsController().i0.isEmpty())) {
                this.t0.y();
            }
            this.U3 = p5;
        }
        wy4 wy4Var = this.x0;
        if (wy4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            wy4Var.setImageResource(R.drawable.floating_check);
            this.x0.setContentDescription(xo6.M0(2131751277, null));
        } else {
            wy4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.x0.setContentDescription(xo6.M0(2131747901, null));
        }
    }

    public final String L2() {
        ArrayList arrayList = this.N2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return xo6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(xo6.M0(2131745460, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? km3.k(i2, longValue) : km3.r(i2, longValue));
            }
        }
        return xo6.a0(null, null, 2131744992, sb.toString());
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, to9 to9Var) {
        lfa lfaVar;
        lfa lfaVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof fr3) && to9Var.d(i) != 21) {
            if (!this.actionBar.D() && !cn.S1() && !this.q2 && (view instanceof cm3)) {
                cm3 cm3Var = (cm3) view;
                if (!getMessagesController().y2(cm3Var.getDialogId()) && !this.K3.c() && cm3Var.W(f)) {
                    return k5(cm3Var);
                }
            }
            yo3 yo3Var = this.K3;
            if (yo3Var == null || !yo3Var.c()) {
                np3 np3Var = this.G0;
                char c = 1;
                if (np3Var != null && to9Var == (lfaVar2 = np3Var.h0)) {
                    Object I = lfaVar2.I(i);
                    np3 np3Var2 = this.G0;
                    if (!np3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = xo6.M0(2131751977, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                efVar.X = xo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, px4.i(this.currentAccount, chat, false));
                            } else {
                                efVar.X = xo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                efVar.X = xo6.a0("ClearSearchSingleChatAlertText", null, 2131751976, xo6.M0(2131745460, null));
                            } else {
                                efVar.X = xo6.a0("ClearSearchSingleUserAlertText", null, 2131751974, j03.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            efVar.X = xo6.a0("ClearSearchSingleUserAlertText", null, 2131751974, j03.m(0, a2.first_name, a2.last_name));
                            E = km3.E(r14.id);
                        }
                        alertDialog$Builder.j(xo6.M0(2131751978, null), new l32((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        showDialog(efVar);
                        TextView textView = (TextView) efVar.d(-1);
                        if (textView != null) {
                            n9c.X(textView, l8c.k7, getResourceProvider());
                        }
                        return true;
                    }
                    np3Var = np3Var2;
                }
                if (np3Var == null || to9Var != (lfaVar = np3Var.h0)) {
                    Object J = ((rq3) to9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && P5(dialog.id)) {
                                if (this.W0 != 1 || !l3() || !this.r2 || !getMessagesController().y2(dialog.id)) {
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
                                qkc qkcVar = new qkc(bundle);
                                qkcVar.P0 = this;
                                presentFragment(qkcVar);
                                return false;
                            }
                        } else {
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                J4(view);
                                return false;
                            }
                            if (!this.actionBar.D() || !P3(dialog)) {
                                p5(dialog.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.q2) {
                        K4(view, i, to9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof tc9) || lfaVar.N(i)) ? 0L : ((tc9) view).getDialogId();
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
        vo3 vo3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i;
        vo3Var.setAlpha(f4 * f5);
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
                vo3 vo3Var2 = this.I0;
                vo3Var2.setClipTop((int) (cn.m - vo3Var2.getY()));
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
        return this.D0 != null && this.W0 == 0 && !this.q2 && this.b3 == 0 && this.d3 == 0 && getMessagesController().o2();
    }

    public final void M4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (hwc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new d53((byte) 12));
        g76 K = g76.K(this, view);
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
                int i3 = l8c.c6;
                Drawable W = l8c.W(getThemedColor(i3), 0, 0);
                j9c M = n9c.M(i3);
                h8c resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                n9c.j(linearLayout, W, null, M, resourceProvider);
                TLRPC.User f = hwc.h(intValue).f();
                le0 le0Var = new le0((h8c) null);
                le0Var.q(f);
                sp3 sp3Var = new sp3(this, getParentActivity(), z);
                linearLayout.addView(sp3Var, mgf.t(34, 34, 16, 12, 0, 0, 0));
                yg0 yg0Var = new yg0(getParentActivity());
                if (z) {
                    yg0Var.setScaleX(0.833f);
                    yg0Var.setScaleY(0.833f);
                }
                yg0Var.setRoundRadius(cn.M(16.0f));
                yg0Var.getImageReceiver().d = intValue;
                yg0Var.g(f, le0Var);
                sp3Var.addView(yg0Var, mgf.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                n9c.X(textView, l8c.d5, getResourceProvider());
                textView.setText(uwc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, mgf.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new wf((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, mgf.o(j38.G3, 48));
            }
        }
        ShapeDrawable Z = l8c.Z(cn.M(24.0f), getThemedColor(l8c.X5));
        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), l8c.q1(0.15f, -16777216));
        K.G.set(-cn.M(4.0f), -cn.M(4.0f), -cn.M(4.0f), -cn.M(4.0f));
        K.Z(Z);
        K.d0(0.0f, -cn.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void M5(boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        boolean z2;
        upb C3;
        ArrayList arrayList;
        if (this.I0 == null || this.M != null) {
            return;
        }
        yo3 yo3Var = this.K3;
        if ((yo3Var != null && yo3Var.c()) || this.v3 || (aVar = this.actionBar) == null || aVar.D() || this.q2) {
            return;
        }
        svb svbVar = svb.K2;
        int i = 0;
        if ((svbVar != null && svbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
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
                this.N.addListener(new zi2((Object) this, (byte) 13));
                this.N.setDuration(200L);
                this.N.setInterpolator(m93.f);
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
                ofFloat2.addUpdateListener(new mp3(this, f, z2, x3));
                this.M.addListener(new ep3(this, z2, b));
                this.M.setDuration(200L);
                this.M.setInterpolator(m93.f);
                this.M.start();
                return;
            }
            this.O = z2;
            vo3 vo3Var = this.I0;
            if ((z2 || this.P) && !isInPreviewMode()) {
                i2 = 0;
            }
            vo3Var.setVisibility(i2);
            if (z2) {
                this.D3 = -cn.M(81.0f);
                e5(-x3());
            } else {
                e5(0.0f);
            }
            while (true) {
                fq3[] fq3VarArr = this.i0;
                if (i >= fq3VarArr.length) {
                    break;
                }
                fq3 fq3Var = fq3VarArr[i];
                if (fq3Var != null) {
                    fq3Var.a.requestLayout();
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
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (N0 != null && !hh2.l(N0)) {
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
            ((vj9) ((le0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.k4 == null) {
            m06 m06Var = new m06(0, true, true);
            this.k4 = m06Var;
            m06Var.L = true;
            m06Var.a = this;
            m06Var.b = new rp3(this);
            getMediaDataController().A();
            getMessagesController().p3();
            getMessagesController().s3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(hwc.h(this.currentAccount).e()));
        if (a2 == null) {
            a2 = hwc.h(this.currentAccount).f();
        }
        if (a2 == null) {
            return;
        }
        a52 a52Var = this.k4.c;
        if (a52Var != null) {
            a52Var.N();
        }
        m06 m06Var2 = this.k4;
        TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
        m06Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new gn3(this, (byte) 5), new in3(this, b), 0);
    }

    public final void N5(int i, boolean z) {
        if (this.D0 == null || this.W0 != 0 || this.q2) {
            return;
        }
        this.X3 = i;
        vp7 E3 = E3();
        this.X3 = -1;
        boolean z2 = false;
        boolean z3 = E3 != null && getMessagesController().U0().size() > 1 && getMessagesController().x2(E3);
        up3 up3Var = this.D0;
        if (z && up3Var.getVisibility() == 0) {
            z2 = true;
        }
        up3Var.m(z3, z2);
    }

    public final void O2() {
        int themedColor;
        n09 n09Var;
        ko3 ko3Var;
        lfa lfaVar;
        b9c b9cVar;
        np3 np3Var = this.G0;
        if (np3Var != null && (lfaVar = np3Var.h0) != null && (b9cVar = lfaVar.o0) != null) {
            int childCount = b9cVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = b9cVar.getChildAt(i);
                if (childAt instanceof qs5) {
                    qs5 qs5Var = (qs5) childAt;
                    le0 le0Var = qs5Var.c;
                    boolean D = km3.D(qs5Var.f);
                    int i2 = qs5Var.h;
                    if (D) {
                        TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(qs5Var.f));
                        qs5Var.e = a2;
                        le0Var.q(a2);
                    } else {
                        le0Var.p(pq7.v1(i2).N0(Long.valueOf(-qs5Var.f)));
                        qs5Var.e = null;
                    }
                    qs5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                fq3[] fq3VarArr = this.i0;
                if (i3 >= fq3VarArr.length) {
                    break;
                }
                fq3 fq3Var = fq3VarArr[i3];
                if (fq3Var != null && (ko3Var = fq3Var.n) != null) {
                    ko3Var.h();
                }
                i3++;
            }
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(l8c.A8), true);
            this.actionBar.N(getThemedColor(l8c.y8), false, true);
            this.actionBar.N(getThemedColor(l8c.z8), true, true);
            this.actionBar.O(getThemedColor(l8c.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(l8c.ii);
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
        fr3 fr3Var = this.R1;
        if (fr3Var != null) {
            l8c.G1(fr3Var.getBackground(), l8c.v0(null, l8c.c6, false), true);
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(l8c.p8));
        }
        oo3 oo3Var = this.G1;
        if (oo3Var != null) {
            oo3Var.updateColors();
        }
        up3 up3Var = this.D0;
        if (up3Var != null) {
            io0 io0Var = up3Var.J0;
            if (io0Var != null) {
                io0Var.updateColors();
            }
            ir0 ir0Var = up3Var.D0;
            if (ir0Var != null) {
                ir0Var.e();
            }
            up3Var.invalidate();
        }
        pq4 pq4Var = this.f0;
        if (pq4Var != null) {
            pq4Var.updateColors();
        }
        np3 np3Var2 = this.G0;
        if (np3Var2 != null && (n09Var = np3Var2.v0) != null) {
            n09Var.c();
        }
        y5d y5dVar = this.e0;
        if (y5dVar != null) {
            y5dVar.updateColors();
        }
        kea keaVar = this.d0;
        if (keaVar != null) {
            keaVar.updateColors();
        }
        if (this.O0 != null) {
            int p = or2.p(getThemedColor(l8c.X5), 100);
            boolean z = this.O0.getForeground() instanceof ColorDrawable;
            wb wbVar = this.O0;
            if (!z) {
                wbVar.setForeground(new ColorDrawable(p));
            } else if (((ColorDrawable) wbVar.getForeground()).getColor() != p) {
                ((ColorDrawable) this.O0.getForeground()).setColor(p);
            }
        }
        wy4 wy4Var = this.x0;
        if (wy4Var != null) {
            wy4Var.updateColors();
        }
        wy4 wy4Var2 = this.y0;
        if (wy4Var2 != null) {
            wy4Var2.updateColors();
        }
        int i4 = l8c.X5;
        this.x4.a(getThemedColor(i4));
        jq3 jq3Var = this.O1;
        if (jq3Var != null) {
            jq3Var.updateColors();
        }
        iq3 iq3Var = this.P1;
        if (iq3Var != null) {
            iq3Var.setColor(l8c.v0(null, i4, false));
        }
        mo3 mo3Var = this.M1;
        if (mo3Var != null) {
            mo3Var.updateColors();
        }
        mo3 mo3Var2 = this.K1;
        if (mo3Var2 != null) {
            mo3Var2.updateColors();
        }
        F5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        vo3 vo3Var = this.I0;
        if (vo3Var != null) {
            vo3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(l8c.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        tp3 tp3Var = this.b0;
        if (tp3Var != null) {
            tp3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j));
        if (!uwc.w(a2)) {
            return false;
        }
        ArrayList m = pq7.v1(this.currentAccount).m4.m(-a2.id);
        return (m == null || m.isEmpty()) && pq7.v1(this.currentAccount).m4.f(-a2.id);
    }

    public final void O4() {
        if (this.U3) {
            ws5 ws5Var = this.t0;
            if (ws5Var != null) {
                ws5Var.f(true);
            }
            zz n = pq7.v1(this.currentAccount).R1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new rh6(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                svb D = svb.D(getParentActivity(), this.currentAccount);
                D.y = new po3(this);
                D.R(null);
                return;
            }
        }
        ws5 ws5Var2 = this.u0;
        if (ws5Var2 != null) {
            if (ws5Var2.c0) {
                return;
            } else {
                cn.F2(ws5Var2);
            }
        }
        SpannableStringBuilder R2 = cn.R2(xo6.N0("StoriesPremiumHint2").replace('\n', ' '), l8c.pj, 0, new rn3(this, (byte) 16), null);
        ws5 ws5Var3 = new ws5(getParentActivity(), 2);
        ws5Var3.s(8.0f);
        ws5Var3.d = 8000L;
        ws5Var3.j(true);
        ws5Var3.r(true);
        ws5Var3.h = cn.q.x - cn.M(148.0f);
        ws5Var3.v(R2);
        ws5Var3.p(1.0f, -40.0f);
        ws5Var3.i(getThemedColor(l8c.oj));
        this.u0 = ws5Var3;
        ws5Var3.setTranslationY((-this.p4) - this.r4);
        ((ViewGroup) this.fragmentView).addView(this.u0, mgf.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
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
            int i5 = pq7.A5;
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
                np3 np3Var = this.G0;
                recyclerView = np3Var != null ? np3Var.e0 : null;
            } else {
                fq3[] fq3VarArr = this.i0;
                if (fq3VarArr != null) {
                    cq3 cq3Var = i6 < fq3VarArr.length ? fq3VarArr[i6].a : null;
                    if (cq3Var != null) {
                        r6 = fq3VarArr[i6].getVisibility() == 0 ? this.i0[i6] : null;
                    }
                    recyclerView = cq3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = pq7.A5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof cm3;
                        ArrayList arrayList = this.N2;
                        if (z2 && (this.G0 == null || recyclerView.getAdapter() != this.G0.h0)) {
                            cm3 cm3Var = (cm3) childAt;
                            int i9 = pq7.A5;
                            if ((i & i4) != 0) {
                                cm3Var.X(this.actionBar.D(), true);
                                if (this.X1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                cm3Var.a0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (cm3Var.g0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.i0[i6].a() && cn.S1()) {
                                    i2 = i6;
                                    cm3Var.setDialogSelected(cm3Var.getDialogId() == this.u2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    cm3Var.a0(arrayList.contains(Long.valueOf(cm3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof ewc)) {
                                    ((ewc) childAt).i(i);
                                } else if (childAt instanceof tc9) {
                                    tc9 tc9Var = (tc9) childAt;
                                    tc9Var.x(i);
                                    if (arrayList != null) {
                                        tc9Var.u(arrayList.contains(Long.valueOf(tc9Var.getDialogId())), false);
                                    }
                                }
                                if (!this.X1 && (childAt instanceof uo9)) {
                                    uo9 uo9Var = (uo9) childAt;
                                    childCount = uo9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = uo9Var.getChildAt(i3);
                                        if (childAt2 instanceof qs5) {
                                            ((qs5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof ewc)) {
                        }
                        if (!this.X1) {
                            uo9 uo9Var2 = (uo9) childAt;
                            childCount = uo9Var2.getChildCount();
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
        cn.h3(new gn3(this, (byte) 7), 300L);
    }

    public final boolean P3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.i0[0].s;
            vp7 vp7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.D() || this.actionBar.E(null))) {
                vp7Var = getMessagesController().Q[this.i0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (vp7Var == null) {
                return dialog.pinned;
            }
            if (vp7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean P4(fq3 fq3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat b1;
        if (fq3Var != null && dialog != null) {
            if (!getMessagesController().v4.containsKey(Long.valueOf(dialog.id))) {
                if (S3(fq3Var)) {
                    return true;
                }
                vp7 z3 = z3(fq3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = pq7.A5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (km3.B(j) && (b1 = pq7.v1(i3).b1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = b1.user_id;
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
        TLRPC.Chat N0;
        oo3 oo3Var;
        if ((this.X0 <= 1 && ((oo3Var = this.G1) == null || oo3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !km3.y(j) || (N0 = getMessagesController().N0(Long.valueOf(-j))) == null || hh2.N(N0) || !N0.slowmode_enabled) {
            return true;
        }
        el.r0(this, xo6.M0(2131744834, null), xo6.M0(2131744826, null), null);
        return false;
    }

    public final boolean Q2(fq3 fq3Var) {
        if (this.K3.c()) {
            return false;
        }
        int i = (int) (-this.R);
        int x3 = x3();
        int y3 = y3();
        if (i == 0 || i == x3 || i == y3 || !fq3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (y3 >= i || i >= x3) {
            float i2 = this.z3 != 1.0f ? Utilities.i((-this.R) / cn.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.I0.F0;
            lr lrVar = fq3Var.b;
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
        lr lrVar2 = fq3Var.b;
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
            if (getMessagesController().x2(getMessagesController().Q[i == 8 ? (char) 1 : (char) 0])) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q4(fq3 fq3Var) {
        if (fq3Var == null) {
            return false;
        }
        if (S3(fq3Var)) {
            return true;
        }
        vp7 z3 = z3(fq3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = pq7.A5;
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
        if (!km3.y(j)) {
            if (!km3.B(j)) {
                return true;
            }
            if (this.Y0 == 0 && !this.Z0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xo6.M0(2131745149, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            int i3 = this.Y0;
            if (i3 == 3) {
                efVar.X = xo6.M0(2131743534, null);
            } else if (i3 != 0) {
                efVar.X = xo6.M0(2131746737, null);
            } else {
                efVar.X = xo6.M0(2131748743, null);
            }
            alertDialog$Builder.g(xo6.M0(2131747393, null), null);
            showDialog(efVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j2));
        if (!hh2.T(N0) || N0.megagroup) {
            return true;
        }
        if (!this.v2) {
            TLRPC.Chat N02 = pq7.v1(this.currentAccount).N0(Long.valueOf(j2));
            if ((hh2.n(N02) || N02.megagroup) && (i = this.Y0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M02 = xo6.M0(2131745149, null);
        ef efVar2 = alertDialog$Builder2.a;
        efVar2.V = M02;
        int i4 = this.Y0;
        if (i4 == 3) {
            efVar2.X = xo6.M0(2131743535, null);
        } else if (i4 == 2) {
            efVar2.X = xo6.M0(2131746148, null);
        } else {
            efVar2.X = xo6.M0(2131752376, null);
        }
        alertDialog$Builder2.g(xo6.M0(2131747393, null), null);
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
        } else if (hh2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().e0(-j, getMessagesController().a2(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (cn.S1()) {
            getNotificationCenter().k(j38.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final void S2(boolean z) {
        et2 et2Var;
        TLRPC.ChatFull chatFull;
        jq3 jq3Var = this.O1;
        if (jq3Var == null || (et2Var = this.V1) == null || (chatFull = this.f3) == null) {
            return;
        }
        jq3Var.j(et2Var, (this.d3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.V1.setTitle(xo6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final boolean S3(fq3 fq3Var) {
        return fq3Var != null && Q3(fq3Var.s);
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
        throw new UnsupportedOperationException("Method not decompiled: gq3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().Z1.get(r14.b3) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T2(fq3 fq3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = fq3Var.c.K0();
        int M0 = fq3Var.c.M0();
        if (this.m3 || this.r3) {
            return;
        }
        up3 up3Var = this.D0;
        if (up3Var != null && up3Var.getVisibility() == 0 && this.D0.T) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            vp9 N = fq3Var.a.N(M0);
            boolean z6 = N != null && N.f == 11;
            this.g2 = z6;
            if (z6) {
                I3(false);
            }
        } else {
            this.g2 = false;
        }
        int i3 = fq3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList U0 = getMessagesController().U0();
            int i4 = fq3Var.h;
            if (i4 >= 0 && i4 < U0.size()) {
                int i5 = ((vp7) U0.get(fq3Var.h)).g;
                int i6 = pq7.A5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= v3(this.currentAccount, fq3Var.s, 1, this.X1).size() - 10) || (abs == 0 && !getMessagesController().Z1.get(1)))) {
                    boolean z7 = getMessagesController().Z1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().a2.get(1)) ? false : true;
                    if (abs > 0 || M0 < v3(this.currentAccount, fq3Var.s, this.b3, this.X1).size() - 10) {
                        if (abs == 0 && ((i = fq3Var.s) == 7 || i == 8 || S3(fq3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = fq3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            cn.g3(new Runnable() { // from class: vn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    gq3 gq3Var = gq3.this;
                                    if (z3) {
                                        pq7 messagesController = gq3Var.getMessagesController();
                                        int i7 = gq3Var.b3;
                                        boolean z9 = z4;
                                        messagesController.h3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        gq3Var.getMessagesController().h3(1, -1, 100, z8, null);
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
                            i2 = fq3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            cn.g3(new Runnable() { // from class: vn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    gq3 gq3Var = gq3.this;
                                    if (z3) {
                                        pq7 messagesController = gq3Var.getMessagesController();
                                        int i7 = gq3Var.b3;
                                        boolean z92 = z4;
                                        messagesController.h3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        gq3Var.getMessagesController().h3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = fq3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    cn.g3(new Runnable() { // from class: vn3
                        @Override // java.lang.Runnable
                        public final void run() {
                            gq3 gq3Var = gq3.this;
                            if (z3) {
                                pq7 messagesController = gq3Var.getMessagesController();
                                int i7 = gq3Var.b3;
                                boolean z92 = z4;
                                messagesController.h3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                gq3Var.getMessagesController().h3(1, -1, 100, z822, null);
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
        i2 = fq3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        cn.g3(new Runnable() { // from class: vn3
            @Override // java.lang.Runnable
            public final void run() {
                gq3 gq3Var = gq3.this;
                if (z3) {
                    pq7 messagesController = gq3Var.getMessagesController();
                    int i7 = gq3Var.b3;
                    boolean z92 = z4;
                    messagesController.h3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    gq3Var.getMessagesController().h3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void T3() {
        d51 d51Var = new d51(getParentActivity(), this.resourceProvider);
        d51Var.h(R.raw.email_check_inbox, new String[0]);
        d51Var.b.setText(xo6.M0(2131742154, null));
        w51.g(this, d51Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, vp7 vp7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean P3;
        int i3 = 0;
        int i4 = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
        int K0 = this.i0[0].c.K0();
        if (vp7Var != null) {
            int i5 = vp7Var.j.get(j, TLObject.FLAG_31);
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
        if (vp7Var != null) {
            LongSparseIntArray longSparseIntArray = vp7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().K3(vp7Var);
            }
            P3 = true;
        } else {
            P3 = getMessagesController().P3(j, z, null, -1L);
        }
        if (P3) {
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
                fq3 fq3Var = this.i0[0];
                ho3 ho3Var = fq3Var.c;
                if (fq3Var.s == 0 && F3() && this.i0[0].w == 2) {
                    i3 = 1;
                }
                ho3Var.g1(i3, (int) this.R);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                cn.h3(new gn3(this, (byte) 26), 200L);
                return;
            }
        }
        c5(false, true);
    }

    public final void U2() {
        getMessagesStorage().getClass();
    }

    public final void U3(int i) {
        htc G = this.G0.u0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e m0 = nu0.m0(i2, j);
            if (m0 == null) {
                m0 = ProfileActivity.m3(j);
            }
            presentFragment(m0);
            return;
        }
        if (obj instanceof fi7) {
            fi7 fi7Var = (fi7) obj;
            Bundle bundle = new Bundle();
            long E0 = fi7.E0(fi7Var.k);
            TLRPC.Message message = fi7Var.k;
            if (E0 >= 0) {
                bundle.putLong("user_id", fi7.E0(message));
            } else {
                bundle.putLong("chat_id", -fi7.E0(message));
            }
            bundle.putInt("message_id", fi7Var.i1());
            yx1 yx1Var = new yx1(bundle);
            J3(yx1Var, fi7Var);
            presentFragment(yx1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(l8c.X5));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / j38.J2));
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
            fq3[] fq3VarArr = this.i0;
            if (i >= fq3VarArr.length) {
                return;
            }
            fq3 fq3Var = fq3VarArr[i];
            if (fq3Var != null) {
                cq3 cq3Var = fq3Var.a;
                cq3Var.setPadding(0, cq3Var.j3, 0, M2);
            }
            i++;
        }
    }

    public final void V3(int i) {
        Object obj;
        gfa gfaVar = this.G0.u0;
        if (i < gfaVar.d0 || i >= gfaVar.e0) {
            obj = Boolean.FALSE;
        } else {
            htc G = gfaVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = xo6.M0(2131754133, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.a0(null, null, 2131754132, "\"" + uwc.r(user) + "\"");
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            alertDialog$Builder.j(xo6.M0(2131745882, null), new lb2((Object) this, (Object) user, (byte) 25));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        fq3[] fq3VarArr = this.i0;
        if (fq3VarArr != null && !this.X1) {
            for (fq3 fq3Var : fq3VarArr) {
                if (fq3Var.getVisibility() == 0) {
                    if (z) {
                        fo3 fo3Var = fq3Var.y;
                        fo3Var.D();
                        fo3Var.A = true;
                    }
                    fq3Var.b(z);
                    T2(fq3Var);
                }
            }
        }
        up3 up3Var = this.D0;
        if (up3Var == null || up3Var.getVisibility() != 0) {
            return;
        }
        this.D0.d();
    }

    public final void W2() {
        ee2 ee2Var = this.D1;
        if (ee2Var != null) {
            ee2Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + cn.M(9.0f) + cn.M(7.0f));
        }
    }

    public final void W3(fq3 fq3Var, View view, int i) {
        int i2;
        if (view instanceof vh5) {
            return;
        }
        boolean z = view instanceof cm3;
        if (z) {
            cm3 cm3Var = (cm3) view;
            if (cm3Var.q2) {
                q5(cm3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, fq3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof c5c)) {
            fq3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = ax2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            jp5 jp5Var = new jp5(m);
            jp5Var.a0 = new io3(this);
            presentFragment(jp5Var);
            return;
        }
        if ((view instanceof fr3) && ((i2 = fq3Var.s) == 7 || i2 == 8)) {
            pq3 pq3Var = (pq3) fq3Var.d.Q.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (pq3Var == null || pq3Var.a != 17) ? null : pq3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                vp7 vp7Var = getMessagesController().Q[fq3Var.s - 7];
                if (vp7Var != null) {
                    int i5 = vp7Var.a;
                    nw4 nw4Var = new nw4(this, false);
                    nw4Var.S1 = -1;
                    nw4Var.W1 = "";
                    nw4Var.X1 = new ArrayList();
                    nw4Var.Z1 = "";
                    nw4Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    nw4Var.c2 = arrayList;
                    nw4Var.t2 = -1;
                    nw4Var.w2 = -5;
                    nw4Var.S1 = i5;
                    nw4Var.U1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    nw4Var.a2 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((vp7) arrayList2.get(i4)).a == i5) {
                                nw4Var.W1 = ((vp7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    nw4Var.W0();
                    showDialog(nw4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.D() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((cm3) view).b2;
            cn.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, fq3Var.d);
    }

    public final void W4(fq3 fq3Var) {
        int i;
        if (fq3Var.getVisibility() != 0) {
            return;
        }
        int i2 = fq3Var.d.w;
        if (fq3Var.s == 0 && F3() && fq3Var.a.getChildCount() == 0 && fq3Var.w == 2) {
            ((di6) fq3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        fq3Var.d.getClass();
        fq3Var.d.Q();
        int b = fq3Var.d.b();
        if (b == 1 && i2 == 1 && fq3Var.d.d(0) == 5) {
            fq3Var.b(true);
        } else {
            fq3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                fq3Var.H.b(i2);
            }
        }
        try {
            fq3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? fq3Var.x : null);
        } catch (Exception e) {
            tk4.g(e, true);
        }
        T2(fq3Var);
    }

    public final void X2() {
        fq3 fq3Var;
        float w3 = w3(true);
        up3 up3Var = this.D0;
        if (up3Var != null) {
            boolean z = up3Var.getAlpha() != w3;
            float V1 = cn.V1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(V1);
            this.D0.setScaleY(V1);
            this.D0.setVisibility(w3 > 0.0f ? 0 : 8);
            if (z && (fq3Var = this.i0[0]) != null) {
                fq3Var.a.requestLayout();
            }
        }
        w5();
    }

    public final void X3() {
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.W0 != 10) {
            if (pq7.v1(this.currentAccount).A2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(ax2.m("destroyAfterSelect", true)));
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
                arrayList2.add(dt7.a(((Long) arrayList.get(i)).longValue(), 0L));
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
        animatorSet.setInterpolator(m93.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Y2() {
        float f = this.n.e;
        float V1 = cn.V1(0.2f, 1.0f, f);
        qo3 qo3Var = this.H1;
        if (qo3Var != null) {
            qo3Var.setScaleX(V1);
            this.H1.setScaleY(V1);
            this.H1.setAlpha(f);
            this.H1.setVisibility(f > 0.0f ? 0 : 8);
        }
        ee2 ee2Var = this.D1;
        if (ee2Var != null) {
            ee2Var.setAlpha(f);
            this.D1.setVisibility(f > 0.0f ? 0 : 8);
            this.D1.getFadeView().setAlpha(f);
            this.D1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void Y3() {
        pq7.v1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y4(int i) {
        xo4 xo4Var;
        up3 up3Var = this.D0;
        if (up3Var == null) {
            A5(true, true);
            up3Var = this.D0;
            if (up3Var == null) {
                return;
            }
        }
        int tabsCount = up3Var.getTabsCount() - 1;
        ArrayList U0 = getMessagesController().U0();
        int i2 = 0;
        while (true) {
            if (i2 >= U0.size()) {
                break;
            }
            if (((vp7) U0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        up3 up3Var2 = this.D0;
        if (tabsCount < 0) {
            up3Var2.getClass();
        } else if (tabsCount < up3Var2.getTabsCount()) {
            xo4Var = (xo4) up3Var2.h.get(tabsCount);
            if (xo4Var != null) {
                up3 up3Var3 = this.D0;
                ArrayList arrayList = up3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                up3Var3.i((xo4) y50.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            fq3[] fq3VarArr = this.i0;
            if (fq3VarArr == null || fq3VarArr.length <= 0 || fq3VarArr[0].h != xo4Var.a) {
                this.D0.i(xo4Var, tabsCount);
                return;
            }
            return;
        }
        xo4Var = null;
        if (xo4Var != null) {
        }
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float A3 = 1.0f - A3();
        wy4.d(this.actionBar.getBackButton(), Math.max(this.z3, f * A3 * (1.0f - this.c.e)));
    }

    public final /* synthetic */ void Z3(ef[] efVarArr) {
        zt2.e(efVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        yo3 yo3Var = this.K3;
        if (yo3Var == null || !yo3Var.c()) {
            int i = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
            int i2 = (!this.O || z2 || this.I0.g()) ? 0 : -cn.M(81.0f);
            fq3[] fq3VarArr = this.i0;
            if (!z) {
                fq3VarArr[0].c.g1(i, i2);
                X4();
            } else {
                r97 r97Var = fq3VarArr[0].r;
                r97Var.b = 1;
                r97Var.d(i, i2, false, false);
                X4();
            }
        }
    }

    public final void a3() {
        wy4.d(this.k0, xyb.C(this.m0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(ef efVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLMethod_messages_checkHistoryImportPeer tLMethod_messages_checkHistoryImportPeer) {
        try {
            efVar.dismiss();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (tLObject == null) {
            el.c0(this.currentAccount, tL_error, this, tLMethod_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(j38.x1, Long.valueOf(j), tLMethod_messages_checkHistoryImportPeer, tL_error);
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
            long e2 = hwc.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            n9c.X(textView, l8c.d5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((xo6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            le0 le0Var = new le0((h8c) null);
            le0Var.s(cn.M(12.0f));
            yg0 yg0Var = new yg0(parentActivity);
            yg0Var.setRoundRadius(cn.M(20.0f));
            frameLayout.addView(yg0Var, mgf.d(40, 40.0f, (xo6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            rl4.w(textView2, l8c.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((xo6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(xo6.M0(2131748884, null));
            boolean z = xo6.a0;
            frameLayout.addView(textView2, mgf.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                le0Var.p(chat);
                yg0Var.g(chat, le0Var);
            } else if (uwc.B(user)) {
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
            alertDialog$Builder.j(xo6.M0(2131748904, null), new l0(jvVar, (byte) 12));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void a5(String str, boolean z) {
        s5(true, false, true, false);
        xea xeaVar = this.c0;
        if (xeaVar != null) {
            xeaVar.b(true);
        }
        tp3 tp3Var = this.b0;
        if (tp3Var != null) {
            tp3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.Rk));
        hashSet.add(Integer.valueOf(l8c.Qk));
        hashSet.add(Integer.valueOf(l8c.Vk));
        hashSet.add(Integer.valueOf(l8c.Uk));
        hashSet.add(Integer.valueOf(l8c.Tk));
        hashSet.add(Integer.valueOf(l8c.Sk));
        hashSet.add(Integer.valueOf(l8c.Li));
        hashSet.add(Integer.valueOf(l8c.a8));
        hashSet.add(Integer.valueOf(l8c.He));
        hashSet.add(Integer.valueOf(l8c.Bj));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.Ge));
        hashSet.add(Integer.valueOf(l8c.Fe));
        hashSet.add(Integer.valueOf(l8c.Ee));
        hashSet.add(Integer.valueOf(l8c.De));
        hashSet.add(Integer.valueOf(l8c.qj));
        hashSet.add(Integer.valueOf(l8c.oj));
        hashSet.add(Integer.valueOf(l8c.pj));
        hashSet.add(Integer.valueOf(l8c.N8));
        hashSet.add(Integer.valueOf(l8c.Z8));
        hashSet.add(Integer.valueOf(l8c.Q8));
        hashSet.add(Integer.valueOf(l8c.P8));
        hashSet.add(Integer.valueOf(l8c.O8));
        hashSet.add(Integer.valueOf(l8c.M9));
        hashSet.add(Integer.valueOf(l8c.L9));
        hashSet.add(Integer.valueOf(l8c.a9));
        hashSet.add(Integer.valueOf(l8c.g9));
        hashSet.add(Integer.valueOf(l8c.Rl));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.Y8));
        hashSet.add(Integer.valueOf(l8c.X8));
        hashSet.add(Integer.valueOf(l8c.W8));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.G7));
        hashSet.add(Integer.valueOf(l8c.H7));
        hashSet.add(Integer.valueOf(l8c.b9));
        hashSet.add(Integer.valueOf(l8c.h9));
        hashSet.add(Integer.valueOf(l8c.f9));
        hashSet.add(Integer.valueOf(l8c.S8));
        hashSet.add(Integer.valueOf(l8c.i9));
        hashSet.add(Integer.valueOf(l8c.d9));
        hashSet.add(Integer.valueOf(l8c.e9));
        hashSet.add(Integer.valueOf(l8c.F7));
        hashSet.add(Integer.valueOf(l8c.V7));
        hashSet.add(Integer.valueOf(l8c.U7));
        hashSet.add(Integer.valueOf(l8c.T7));
        hashSet.add(Integer.valueOf(l8c.S7));
        hashSet.add(Integer.valueOf(l8c.R7));
        hashSet.add(Integer.valueOf(l8c.Q7));
        hashSet.add(Integer.valueOf(l8c.P7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.E7));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.j6));
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.e7));
        hashSet.add(Integer.valueOf(l8c.ik));
        hashSet.add(Integer.valueOf(l8c.T5));
        hashSet.add(Integer.valueOf(l8c.v9));
        hashSet.add(Integer.valueOf(l8c.t9));
        hashSet.add(Integer.valueOf(l8c.u9));
        hashSet.add(Integer.valueOf(l8c.s9));
        hashSet.add(Integer.valueOf(l8c.r9));
        hashSet.add(Integer.valueOf(l8c.q9));
        hashSet.add(Integer.valueOf(l8c.p9));
        hashSet.add(Integer.valueOf(l8c.o9));
        hashSet.add(Integer.valueOf(l8c.n9));
        hashSet.add(Integer.valueOf(l8c.m9));
        hashSet.add(Integer.valueOf(l8c.l9));
        hashSet.add(Integer.valueOf(l8c.k9));
        hashSet.add(Integer.valueOf(l8c.j9));
        hashSet.add(Integer.valueOf(l8c.c9));
        hashSet.add(Integer.valueOf(l8c.T8));
        hashSet.add(Integer.valueOf(l8c.R8));
        hashSet.add(Integer.valueOf(l8c.V8));
        hashSet.add(Integer.valueOf(l8c.U8));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.O9));
        hashSet.add(Integer.valueOf(l8c.N9));
        hashSet.add(Integer.valueOf(l8c.qi));
        hashSet.add(Integer.valueOf(l8c.C5));
        hashSet.add(Integer.valueOf(l8c.y8));
        hashSet.add(Integer.valueOf(l8c.A8));
    }

    public final void b3() {
        wy4.d(this.j0, xyb.C(yxa.q.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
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
        for (fq3 fq3Var : this.i0) {
            cq3 cq3Var = fq3Var.a;
            for (int i = 0; i < cq3Var.getChildCount(); i++) {
                View childAt = cq3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= fq3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void c3() {
        wy4.d(this.n0, xyb.C(this.W0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        vo3 vo3Var = this.I0;
        if (vo3Var != null) {
            vo3Var.invalidate();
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
        getMessagesController().m5(null);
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
        fq3 fq3Var = this.i0[0];
        fq3Var.d.K = z;
        if (z || !z2) {
            return;
        }
        boolean g0 = fq3Var.a.g0();
        fq3[] fq3VarArr = this.i0;
        if (g0) {
            fq3VarArr[0].a.post(new gn3(this, b));
        } else {
            fq3VarArr[0].d.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        up3 up3Var;
        if (this.K3.c()) {
            return false;
        }
        return this.W0 != 3 || (up3Var = this.D0) == null || up3Var.getVisibility() != 0 || this.D0.O <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.K3.c()) {
            return super.closeLastFragment();
        }
        this.K3.a();
        np3 np3Var = this.G0;
        if (np3Var == null) {
            return true;
        }
        np3Var.S();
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
        n9c.l(p40Var, 3, l8c.n8, getResourceProvider());
        n9c.a(p40Var, l8c.t8, getResourceProvider(), true);
        n9c.l(p40Var, 1, l8c.p8, getResourceProvider());
        n9c.b(p40Var, l8c.s8, getResourceProvider(), true);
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
    /* JADX WARN: Type inference failed for: r0v181, types: [cq3, uo9] */
    /* JADX WARN: Type inference failed for: r0v28, types: [ee2] */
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
    /* JADX WARN: Type inference failed for: r5v23, types: [ko0] */
    /* JADX WARN: Type inference failed for: r6v10, types: [cq3, uo9] */
    /* JADX WARN: Type inference failed for: r6v11, types: [cq3, uo9] */
    /* JADX WARN: Type inference failed for: r6v12, types: [androidx.recyclerview.widget.RecyclerView, cq3] */
    /* JADX WARN: Type inference failed for: r9v38, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        byte b;
        float f;
        float f2;
        yx1 yx1Var;
        up3 up3Var;
        tp3 tp3Var;
        tp3 tp3Var2;
        jq3 jq3Var;
        aq3 aq3Var;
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
        cn.g3(new bj1(context2, b2));
        this.S1 = null;
        this.Q1 = null;
        this.R1 = null;
        this.V1 = null;
        this.O1 = null;
        s6 y = this.actionBar.y();
        y.setTranslationX(-cn.M(5.0f));
        t7 a = y.a(0, R.drawable.outline_header_search);
        a.N();
        this.n0 = a;
        a.setOnClickListener(new ln3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.W0 == 2 || (N3() && v3(this.currentAccount, this.W0, this.b3, false).isEmpty())) {
            this.n0.setVisibility(8);
        }
        this.n0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.q2 && this.s2 == null && this.b3 == 0 && this.d3 == 0) {
            int i2 = l8c.n8;
            int themedColor = getThemedColor(i2);
            int i3 = l8c.p8;
            t7 t7Var = new t7(context2, themedColor, getThemedColor(i3));
            this.q0 = t7Var;
            t7Var.setText(xo6.L0(2131751277).toUpperCase());
            if (this.q0.getTextView() != null) {
                n9c.X(this.q0.getTextView(), i3, getResourceProvider());
            }
            t7 t7Var2 = this.q0;
            n9c.R(t7Var2, t7Var2.getBackground(), null, n9c.M(i2), getResourceProvider());
            this.actionBar.addView(this.q0, mgf.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.q0.setOnClickListener(new ln3(this, b4));
            this.q0.setAlpha(0.0f);
            this.q0.setVisibility(8);
            this.r0 = new ue9(context2);
            c8 c8Var = new c8(this.resourceProvider, context2, false, true);
            this.s0 = c8Var;
            c8Var.setItemHeight(56);
            this.s0.k(xo6.L0(2131748241), 0, this.r0);
            this.s0.setContentDescription(xo6.L0(2131746162));
            t7 a2 = y.a(1, R.drawable.outline_header_lock_24);
            this.j0 = a2;
            a2.setContentDescription(xo6.L0(2131754808));
            ?? c = y.c(3, new ColorDrawable(0));
            this.k0 = c;
            lx3 lx3Var = new lx3(context2, this.currentAccount);
            this.l0 = lx3Var;
            c.addView(lx3Var);
            this.k0.setContentDescription(xo6.L0(2131751266));
            this.k0.setVisibility(8);
            E5(false, false);
        }
        tp3 tp3Var3 = new tp3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.b0 = tp3Var3;
        tp3Var3.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        if (this.W0 == 0) {
            t7 a3 = y.a(-47, R.drawable.avd_speed);
            this.p0 = a3;
            cn.F2(a3);
            this.p0.setOnClickListener(new ln3(this, b3));
            this.b0.a(this.p0);
            this.b0.updateColors();
        }
        byte b6 = 5;
        this.b0.setCloseButtonOnClickListener(new rn3(this, b6));
        this.b0.r.setOnFocusChangeListener(new qv0(this, b6));
        ?? r3 = this.b0.r;
        byte b7 = 10;
        xea xeaVar = new xea(r3, new j40(this, b7));
        this.c0 = xeaVar;
        r3.addTextChangedListener(xeaVar);
        this.b0.setSearchFiltersListener(new kp3(this));
        this.c0.a();
        if (this.W0 == 0) {
            t7 a4 = y.a(4, R.drawable.ic_ab_other);
            this.o0 = a4;
            a4.setContentDescription(xo6.L0(2131754834));
            this.o0.setOnClickListener(new ln3(this, (byte) 9));
            this.o0.setOnLongClickListener(new qn3(this, b5));
        }
        this.n0.setSearchFieldHint(xo6.L0(2131745395));
        this.n0.setContentDescription(xo6.L0(2131745395));
        if (this.q2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.W0;
            if (i4 == 16) {
                this.actionBar.setTitle(xo6.L0(2131753055));
            } else if (this.R0) {
                this.actionBar.setTitle(xo6.L0(2131745811));
            } else if (this.S0) {
                this.actionBar.setTitle(xo6.L0(2131745990));
            } else if (i4 == 3 && this.k2 == null) {
                this.actionBar.setTitle(xo6.L0(2131750493));
            } else if (i4 == 10) {
                this.actionBar.setTitle(xo6.L0(2131745221));
            } else if (i4 == 14) {
                boolean z = this.F2;
                if (!z || this.E2 || this.A2 || this.D2) {
                    boolean z2 = this.E2;
                    if (!z2 || z || this.A2 || this.D2) {
                        boolean z3 = this.A2;
                        if (z3 && !z2 && !z && !this.D2) {
                            this.actionBar.setTitle(xo6.L0(2131752048));
                        } else if (!this.D2 || z2 || z || z3) {
                            this.actionBar.setTitle(xo6.L0(2131745222));
                        } else {
                            this.actionBar.setTitle(xo6.L0(2131752058));
                        }
                    } else {
                        this.actionBar.setTitle(xo6.L0(2131752033));
                    }
                } else {
                    this.actionBar.setTitle(xo6.L0(2131752060));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.K;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        org.telegram.ui.ActionBar.a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(xo6.L0(2131752060));
                        } else {
                            aVar.setTitle(xo6.L0(2131752033));
                        }
                    } else {
                        this.actionBar.setTitle(xo6.L0(2131752033));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(xo6.L0(2131752058));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(xo6.L0(2131752048));
                    } else {
                        aVar2.setTitle(xo6.L0(2131745222));
                    }
                }
            }
            n9c.h(l8c.X5, getResourceProvider(), this.actionBar);
        } else {
            if (this.s2 != null || this.b3 != 0 || this.d3 != 0) {
                ?? r4 = this.actionBar;
                ag0 ag0Var = new ag0(false);
                this.j1 = ag0Var;
                r4.setBackButtonDrawable(ag0Var);
            }
            if (this.b3 != 0) {
                this.actionBar.setTitle(xo6.L0(2131754089));
            } else if (this.d3 != 0) {
                this.actionBar.setTitle(km3.l(this.e3));
                this.actionBar.setAdditionalTextLeft(cn.M(28.0f));
                this.h3 = new le0(this.e3);
                yg0 yg0Var = new yg0(getContext());
                this.g3 = yg0Var;
                yg0Var.setRoundRadius(cn.M(11.0f));
                this.g3.g(this.e3, this.h3);
                this.actionBar.addView(this.g3, mgf.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                pn pnVar = new pn(cn.M(26.0f), null);
                this.I3 = pnVar;
                pnVar.a = true;
                Drawable e = y50.e(context2, R.drawable.telegram_logo_2);
                this.H3 = e;
                e.setBounds(0, cn.M(2.0f), this.H3.getIntrinsicWidth(), this.H3.getIntrinsicHeight() + cn.M(2.0f));
                Drawable drawable = this.H3;
                int themedColor2 = getThemedColor(l8c.Pl);
                this.G4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.H3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.Q(spannableStringBuilder, this.I3);
                J5(hwc.h(this.currentAccount).f(), false);
            }
            if (this.b3 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new rn3(this, (byte) 6));
        int i5 = this.W0;
        if (((i5 == 0 && !this.q2) || i5 == 3) && this.b3 == 0 && this.d3 == 0 && TextUtils.isEmpty(this.s2)) {
            up3 up3Var2 = new up3(this, context2, this.resourceProvider);
            this.D0 = up3Var2;
            up3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.D0.setDelegate(new xp3(this, context2));
        }
        int i6 = 17;
        if (this.w2 && hwc.c() > 1) {
            this.I1 = y.f(11, 0, cn.M(56.0f));
            le0 le0Var = new le0();
            le0Var.s(cn.M(12.0f));
            yg0 yg0Var2 = new yg0(context2);
            yg0Var2.setRoundRadius(cn.M(18.0f));
            this.I1.addView(yg0Var2, mgf.e(36, 36, 17));
            this.I1.setOnClickListener(new ln3(this, b7));
            this.I1.setOnLongClickListener(new qn3(this, (byte) 2));
            TLRPC.User f3 = getUserConfig().f();
            le0Var.q(f3);
            ImageReceiver imageReceiver = yg0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            yg0Var2.k(xz5.m(i7, 1, f3), "50_50", xz5.n(f3), "50_50", (f3 == null || (userProfilePhoto = f3.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? le0Var : r9, f3);
        }
        byte b8 = 13;
        this.actionBar.setActionBarMenuOnItemClick(new bl2(this, b8));
        zp3 zp3Var = new zp3(this, context2);
        this.fragmentView = zp3Var;
        this.C4 = new yn3(this, zp3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.b3 == 0 && this.d3 == 0 && (((i = this.W0) == 0 && !this.q2) || i == 3)) ? 2 : 1;
        this.i0 = new fq3[i8];
        int i9 = 0;
        while (i9 < i8) {
            fq3 fq3Var = new fq3(this, context2);
            zp3Var.addView(fq3Var, mgf.c(-1.0f, -1));
            fq3Var.s = this.W0;
            this.i0[i9] = fq3Var;
            pt4 pt4Var = new pt4(context2);
            fq3Var.x = pt4Var;
            pt4Var.setViewType(7);
            fq3Var.x.setVisibility(b3);
            fq3Var.addView(fq3Var.x, mgf.e(-2, -2, i6));
            cq3 cq3Var = new cq3(this, context2, fq3Var);
            fq3Var.a = cq3Var;
            this.glassEngine.b(cq3Var);
            cq3 cq3Var2 = fq3Var.a;
            fq3Var.b = new lr(cq3Var2, b8);
            cq3Var2.setAllowStopHeaveOperations(true);
            fq3Var.a.setAccessibilityEnabled(r11);
            fq3Var.a.x1(r11, true);
            fq3Var.a.setClipToPadding(r11);
            fq3Var.a.setPivotY(0.0f);
            if (this.W0 == 15) {
                n9c.h(l8c.U6, getResourceProvider(), fq3Var.a);
            }
            fq3Var.y = new fo3(fq3Var.a, fq3Var);
            fq3Var.a.setVerticalScrollBarEnabled(true);
            fq3Var.a.setInstantClick(true);
            ho3 ho3Var = new ho3(this, fq3Var);
            fq3Var.c = ho3Var;
            ho3Var.i1(1);
            fq3Var.a.setLayoutManager(fq3Var.c);
            fq3Var.a.setVerticalScrollbarPosition(xo6.a0 ? 1 : 2);
            fq3Var.addView(fq3Var.a, mgf.c(-1.0f, -1));
            fq3Var.a.setOnItemClickListener(new lb2((Object) this, (Object) fq3Var, (byte) 26));
            fq3Var.a.setOnItemLongClickListener(new ab7(this, fq3Var, r11, (byte) 25));
            fq3Var.f = new eq3(this, fq3Var);
            fq3Var.H = new zn9(fq3Var.a, r11);
            m76 m76Var = new m76(fq3Var.f);
            fq3Var.e = m76Var;
            m76Var.h(fq3Var.a);
            fq3Var.a.setOnScrollListener(new jo3(this, fq3Var));
            fq3Var.w = yxa.m1 ? (byte) 2 : r11;
            if (fq3Var.n == null && this.b3 == 0 && this.d3 == 0) {
                fq3Var.n = new ko3(xo6.L0(2131754715), xo6.L0(2131754717), fq3Var);
                boolean F3 = F3();
                ko3 ko3Var = fq3Var.n;
                if (F3) {
                    ko3Var.g();
                } else {
                    ko3Var.b();
                }
                fq3Var.n.X = fq3Var.w != 0 ? true : r11;
            }
            zp3 zp3Var2 = zp3Var;
            int i10 = i9;
            byte b9 = 12;
            int i11 = i8;
            lo3 lo3Var = new lo3(this, this, context, fq3Var.s, this.b3, this.q2, arrayList, this.currentAccount, this.K, fq3Var);
            context2 = context;
            fq3Var.d = lo3Var;
            lo3Var.O = fq3Var.a;
            lo3Var.U = this.y2;
            if (fq3Var.s == 3) {
                lo3Var.n = getMessagesController().p5() && (aq3Var = this.H2) != null && aq3Var.J();
            }
            if (cn.S1()) {
                long j = this.u2.a;
                if (j != 0) {
                    fq3Var.d.s = j;
                }
            }
            lo3 lo3Var2 = fq3Var.d;
            lo3Var2.P = fq3Var.n;
            fq3Var.a.setAdapter(lo3Var2);
            fq3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? fq3Var.x : null);
            r97 r97Var = new r97(fq3Var.a, fq3Var.c);
            fq3Var.r = r97Var;
            r97Var.c = true;
            r97Var.d = true;
            r97Var.h = new mn3(this, b9);
            if (i10 != 0) {
                this.i0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            zp3Var = zp3Var2;
            i8 = i11;
            i6 = 17;
            b8 = 13;
            r11 = 0;
            b3 = 8;
        }
        zp3 zp3Var3 = zp3Var;
        byte b10 = 3;
        iq3 iq3Var = new iq3(context2);
        this.P1 = iq3Var;
        int i12 = l8c.X5;
        iq3Var.setColor(l8c.t0(i12));
        zp3Var3.addView(this.P1, mgf.e(-1, 100, 48));
        this.F0 = zp3Var3.getChildCount();
        kea keaVar = new kea((Activity) getContext());
        this.d0 = keaVar;
        zp3Var3.addView(keaVar, mgf.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        kea keaVar2 = this.d0;
        no0 o = fie.o(this.resourceProvider);
        ?? r5 = this.A4;
        io0 b11 = r5.b(keaVar2, o);
        j19.s(b11, cn.M(18.0f), 6.666f);
        this.d0.setPadding(0, cn.M(7.0f), 0, cn.M(7.0f));
        this.d0.setBlurredBackground(b11);
        pq4 pq4Var = new pq4(getParentActivity(), null);
        this.f0 = pq4Var;
        pq4Var.setPadding(0, cn.M(3.0f), 0, cn.M(3.0f));
        pq4 pq4Var2 = this.f0;
        pq4Var2.l3 = false;
        pq4Var2.setOnItemClickListener(new nn3(this, b2));
        this.d0.addView(this.f0, mgf.e(-1, -1, 48));
        wy4 wy4Var = new wy4(this.resourceProvider, context2, true);
        this.y0 = wy4Var;
        wy4Var.setContentDescription(xo6.L0(2131744005));
        this.y0.setImageResource(R.drawable.outline_fab_story_24);
        this.y0.setOnClickListener(new ln3(this, (byte) 19));
        zp3Var3.addView(this.y0, wy4.c());
        wy4 wy4Var2 = new wy4(context2, this.resourceProvider);
        this.x0 = wy4Var2;
        zp3Var3.addView(wy4Var2, wy4.b());
        this.x0.setOnClickListener(new ln3(this, (byte) 28));
        if (!N3() && this.W0 == 0 && pq7.v1(this.currentAccount).d4.getBoolean("storyhint", true)) {
            ws5 ws5Var = new ws5(context2, 2);
            ws5Var.s(8.0f);
            ws5Var.d = 8000L;
            ws5Var.j(true);
            ws5Var.h = cn.M(165.0f);
            ws5Var.r(true);
            ws5Var.v(cn.K2(xo6.L0(2131744162), svb.l(context2), "%s"));
            ws5Var.p(1.0f, -40.0f);
            ws5Var.i(getThemedColor(l8c.oj));
            ws5Var.u0 = new rn3(this, (byte) 13);
            this.t0 = ws5Var;
            zp3Var3.addView(ws5Var, mgf.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        }
        K5();
        this.e0 = null;
        if (this.q2 || this.W0 != 0) {
            b = 4;
            f = 72.0f;
            if (this.W0 == 3 || l3()) {
                ee2 ee2Var = new ee2(context2);
                this.D1 = ee2Var;
                ee2Var.setClipChildren(false);
                ?? r0 = this.D1;
                zqd zqdVar = this.w;
                r0.setWindowInsetsProvider(zqdVar);
                ee2 ee2Var2 = this.D1;
                ee2Var2.setInputIslandBubbleDrawable(r5.b(ee2Var2, fie.o(this.resourceProvider)));
                ee2 ee2Var3 = this.D1;
                ee2Var3.setUnderKeyboardBackgroundDrawable(this.y4.b(ee2Var3, fie.o(this.resourceProvider)));
                ro0 ro0Var = new ro0(this.B4.b(this.D1, null));
                if (!yxa.f() || ol6.e(262144)) {
                    ro0Var.b(cn.M(72.0f), true);
                }
                this.D1.setBackgroundWithFadeDrawable(ro0Var);
                FrameLayout inputIslandBubbleContainer = this.D1.getInputIslandBubbleContainer();
                this.E1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.F1 = this.D1.getInAppKeyboardBubbleContainer();
                oo3 oo3Var = this.G1;
                if (oo3Var != null) {
                    oo3Var.m1();
                }
                oo3 oo3Var2 = new oo3(this, getParentActivity(), zp3Var3);
                this.G1 = oo3Var2;
                oo3Var2.setInAppInsetsController(zqdVar);
                this.G1.l6 = false;
                zp3Var3.setClipChildren(false);
                zp3Var3.setClipToPadding(false);
                oo3 oo3Var3 = this.G1;
                oo3Var3.getClass();
                oo3Var3.a3 = !cn.E && ((yx1Var = oo3Var3.H3) == null || !yx1Var.isInBubbleMode());
                this.G1.M1(false, false, false);
                this.G1.X1(true, false);
                this.G1.r2.setPadding(0, cn.M(1.0f), cn.M(20.0f), 0);
                f2 = 0.0f;
                this.G1.getSendButton().setAlpha(0.0f);
                this.G1.setViewParentForEmoji(this.F1);
                this.E1.addView(this.G1, mgf.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                zp3Var3.addView(this.D1.getFadeView(), mgf.c(-1.0f, -1));
                zp3Var3.addView(this.D1, mgf.c(-1.0f, -1));
                if (G3() || this.J2 != null || this.K2 != null) {
                    K2(this.e4);
                    this.e4 = null;
                }
                this.G1.setDelegate(new po3(this));
                qo3 qo3Var = new qo3(this, context2, this.resourceProvider);
                this.H1 = qo3Var;
                int M = cn.M(52.0f);
                int M2 = cn.M(38.0f);
                qo3Var.O = M;
                qo3Var.P = M2;
                qo3 qo3Var2 = this.H1;
                float M3 = cn.M(7.0f);
                float M4 = cn.M(8.0f);
                qo3Var2.S = M3;
                qo3Var2.T = M4;
                qo3 qo3Var3 = this.H1;
                qo3Var3.w0 = true;
                zp3Var3.addView(qo3Var3, mgf.e(j38.u1, 50, 85));
                this.H1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.H1.setOnClickListener(new ln3(this, b));
                this.H1.setOnLongClickListener(new qn3(this, (byte) 0));
                this.H1.setVisibility(8);
                this.H1.setScaleX(0.2f);
                this.H1.setScaleY(0.2f);
                this.H1.setAlpha(0.0f);
                dg9.p(this.J1, cn.M(12.0f));
                up3Var = this.D0;
                if (up3Var != null) {
                    io0 b12 = r5.b(up3Var, fie.s(this.resourceProvider));
                    j19.s(b12, cn.M(18.0f), 6.666f);
                    this.D0.setPadding(0, cn.M(7.0f), 0, cn.M(7.0f));
                    this.D0.setBlurredBackground(b12);
                    this.D0.l(new rn3(this, (byte) 2), new rn3(this, b));
                    zp3Var3.addView(this.D0, mgf.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                tp3Var = this.b0;
                if (tp3Var != null) {
                    tp3Var.setupBlurredBackground(r5.b(tp3Var, fie.o(this.resourceProvider)));
                }
                vo3 vo3Var = new vo3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
                this.I0 = vo3Var;
                vo3Var.setActionBar(this.actionBar);
                this.I0.setMenuItemsOffset(!N3() ? cn.M(68.0f) : cn.O(16.66f));
                vo3 vo3Var2 = this.I0;
                vo3Var2.p0 = false;
                vo3Var2.setVisibility(8);
                this.Q = false;
                this.P = false;
                this.O = false;
                if (this.q2 && this.W0 == 3) {
                    pq7.v1(this.currentAccount).L1();
                }
                zp3Var3.addView(this.actionBar, mgf.c(-2.0f, -1));
                if (!this.q2) {
                    ap apVar = new ap(context2);
                    this.J3 = apVar;
                    zp3Var3.addView(apVar, mgf.e(20, 20, 51));
                }
                tp3Var2 = this.b0;
                if (tp3Var2 != null) {
                    zp3Var3.addView(tp3Var2, mgf.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.B0 = zp3Var3.getChildCount();
                UndoView[] undoViewArr = this.C0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.a0) {
                    this.actionBar.getTitlesContainer().setTranslationX(cn.M(4.0f));
                    n9c.d(this.actionBar, l8c.Pl, getResourceProvider());
                }
                if (this.b3 == 0 || this.d3 != 0) {
                    this.i0[0].a.setGlowColor(getThemedColor(i12));
                    n9c.b(this.actionBar, l8c.I8, getResourceProvider(), false);
                    n9c.a(this.actionBar, l8c.H8, getResourceProvider(), false);
                    this.actionBar.P(getThemedColor(l8c.K8), false);
                    this.actionBar.P(getThemedColor(l8c.L8), true);
                }
                if (!this.q2 && this.W0 == 0) {
                    wb wbVar = new wb((byte) 12, context2, this);
                    this.O0 = wbVar;
                    wbVar.setForeground(new ColorDrawable(or2.p(getThemedColor(i12), 100)));
                    this.O0.setFocusable(false);
                    this.O0.setImportantForAccessibility(2);
                    this.O0.setOnClickListener(new ln3(this, (byte) 6));
                    this.O0.setVisibility(8);
                    zp3Var3.addView(this.O0, mgf.c(-1.0f, -1));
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
                    tp3 tp3Var4 = this.b0;
                    if (tp3Var4 != null) {
                        tp3Var4.setTranslationY(B3() + (-cn.M(36.0f)));
                    }
                } else {
                    s5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                org.telegram.ui.ActionBar.a aVar3 = this.actionBar;
                zp3 zp3Var4 = (zp3) this.fragmentView;
                Objects.requireNonNull(zp3Var4);
                aVar3.setDrawBlurBackground(new wq2(zp3Var4, (byte) 26));
                this.K3 = new yo3(this, context2, zp3Var3, context2);
                A5(true, false);
                this.K3.setOpenProgress(f2);
                zp3Var3.addView(this.I0, mgf.c(81.0f, -1));
                zp3Var3.addView(this.K3, mgf.c(-1.0f, -1));
                this.J0 = new hq3(context2);
                jq3Var = this.O1;
                if (jq3Var != null) {
                    zp3Var3.addView(jq3Var, mgf.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.d3 != 0 && this.W0 != 3 && hh2.c(this.e3)) {
                    pr2 pr2Var = new pr2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) xo6.L0(2131751912));
                    spannableStringBuilder2.setSpan(pr2Var, 0, 1, 33);
                    f81 f81Var = new f81(context2, this.resourceProvider);
                    this.z0 = f81Var;
                    f81Var.f();
                    this.z0.setText(spannableStringBuilder2);
                    this.z0.setOnClickListener(new yk3(this, new ef[1], b10));
                    p22 p22Var = new p22(getContext());
                    this.A0 = p22Var;
                    p22Var.setupColorKey(l8c.U6);
                    this.A0.setFadeZoneBottom(cn.M(f) + cn.n);
                    this.A0.setFadeHeightBottom(cn.M(24.0f));
                    zp3Var3.addView(this.A0, mgf.g());
                    zp3Var3.addView(this.z0, mgf.f(48.0f, -1, 80, cn.M(12.0f), 0, cn.M(12.0f), cn.M(12.0f) + cn.n));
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
                this.glassEngine.a = new mn3(this, (byte) 6);
                View view = this.fragmentView;
                mn3 mn3Var = new mn3(this, (byte) 7);
                WeakHashMap weakHashMap = m4d.a;
                e4d.i(view, mn3Var);
                return this.fragmentView;
            }
        } else {
            jq3 jq3Var2 = new jq3(context2);
            this.O1 = jq3Var2;
            byte b13 = 17;
            jq3Var2.setOnAnimatedHeightChangedListener(new rn3(this, b13));
            io0 a5 = r5.a(this.O1);
            a5.q(fie.o(this.resourceProvider));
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
            mo3 mo3Var = new mo3(this, context2, this, (byte) 0);
            this.K1 = mo3Var;
            this.L1.addView(mo3Var);
            mo3 mo3Var2 = new mo3(this, context2, this, (byte) 1);
            this.M1 = mo3Var2;
            this.N1.addView(mo3Var2);
            this.O1.setCallFragmentContextView(this.M1);
            fr3 fr3Var = new fr3(context2);
            this.R1 = fr3Var;
            fr3Var.setBackground(l8c.L0(false));
            y5();
            da1.k0(new hn3(this, (byte) 0));
            da1.t0(new pc2(this, b13));
            this.O1.addView(this.R1);
            if (this.d3 != 0) {
                et2 et2Var = new et2(this.resourceProvider, context2, true);
                this.V1 = et2Var;
                et2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, xo6.L0(2131751818), null, false);
                this.V1.setUnreadMode(true);
                this.V1.setBackground(l8c.L0(false));
                this.V1.setOnClickListener(new ln3(this, b10));
                this.O1.addView(this.V1);
                S2(false);
            }
        }
        f2 = 0.0f;
        up3Var = this.D0;
        if (up3Var != null) {
        }
        tp3Var = this.b0;
        if (tp3Var != null) {
        }
        vo3 vo3Var3 = new vo3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
        this.I0 = vo3Var3;
        vo3Var3.setActionBar(this.actionBar);
        this.I0.setMenuItemsOffset(!N3() ? cn.M(68.0f) : cn.O(16.66f));
        vo3 vo3Var22 = this.I0;
        vo3Var22.p0 = false;
        vo3Var22.setVisibility(8);
        this.Q = false;
        this.P = false;
        this.O = false;
        if (this.q2) {
            pq7.v1(this.currentAccount).L1();
        }
        zp3Var3.addView(this.actionBar, mgf.c(-2.0f, -1));
        if (!this.q2) {
        }
        tp3Var2 = this.b0;
        if (tp3Var2 != null) {
        }
        this.B0 = zp3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.C0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.a0) {
        }
        if (this.b3 == 0) {
        }
        this.i0[0].a.setGlowColor(getThemedColor(i12));
        n9c.b(this.actionBar, l8c.I8, getResourceProvider(), false);
        n9c.a(this.actionBar, l8c.H8, getResourceProvider(), false);
        this.actionBar.P(getThemedColor(l8c.K8), false);
        this.actionBar.P(getThemedColor(l8c.L8), true);
        if (!this.q2) {
            wb wbVar2 = new wb((byte) 12, context2, this);
            this.O0 = wbVar2;
            wbVar2.setForeground(new ColorDrawable(or2.p(getThemedColor(i12), 100)));
            this.O0.setFocusable(false);
            this.O0.setImportantForAccessibility(2);
            this.O0.setOnClickListener(new ln3(this, (byte) 6));
            this.O0.setVisibility(8);
            zp3Var3.addView(this.O0, mgf.c(-1.0f, -1));
        }
        this.k1.setColor(getThemedColor(i12));
        this.v3 = false;
        if (this.s2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        org.telegram.ui.ActionBar.a aVar32 = this.actionBar;
        zp3 zp3Var42 = (zp3) this.fragmentView;
        Objects.requireNonNull(zp3Var42);
        aVar32.setDrawBlurBackground(new wq2(zp3Var42, (byte) 26));
        this.K3 = new yo3(this, context2, zp3Var3, context2);
        A5(true, false);
        this.K3.setOpenProgress(f2);
        zp3Var3.addView(this.I0, mgf.c(81.0f, -1));
        zp3Var3.addView(this.K3, mgf.c(-1.0f, -1));
        this.J0 = new hq3(context2);
        jq3Var = this.O1;
        if (jq3Var != null) {
        }
        if (this.d3 != 0) {
            pr2 pr2Var2 = new pr2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) xo6.L0(2131751912));
            spannableStringBuilder22.setSpan(pr2Var2, 0, 1, 33);
            f81 f81Var2 = new f81(context2, this.resourceProvider);
            this.z0 = f81Var2;
            f81Var2.f();
            this.z0.setText(spannableStringBuilder22);
            this.z0.setOnClickListener(new yk3(this, new ef[1], b10));
            p22 p22Var2 = new p22(getContext());
            this.A0 = p22Var2;
            p22Var2.setupColorKey(l8c.U6);
            this.A0.setFadeZoneBottom(cn.M(f) + cn.n);
            this.A0.setFadeHeightBottom(cn.M(24.0f));
            zp3Var3.addView(this.A0, mgf.g());
            zp3Var3.addView(this.z0, mgf.f(48.0f, -1, 80, cn.M(12.0f), 0, cn.M(12.0f), cn.M(12.0f) + cn.n));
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
        this.glassEngine.a = new mn3(this, (byte) 6);
        View view2 = this.fragmentView;
        mn3 mn3Var2 = new mn3(this, (byte) 7);
        WeakHashMap weakHashMap2 = m4d.a;
        e4d.i(view2, mn3Var2);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, rw6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        yo3 yo3Var;
        wb wbVar;
        up3 up3Var;
        if (!this.v3 && (((yo3Var = this.K3) == null || !yo3Var.c()) && (((wbVar = this.O0) == null || wbVar.getVisibility() != 0) && ((up3Var = this.D0) == null || !up3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                up3 up3Var2 = this.D0;
                boolean z2 = up3Var2 == null || up3Var2.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getFirstTabId();
                up3 up3Var3 = this.D0;
                boolean z3 = up3Var3 == null || up3Var3.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getLastTabId();
                yxa.m(this.currentAccount);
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
        wy4.d(this.p0, xyb.C(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, g76 g76Var) {
        if (this.currentAccount != i) {
            g76Var.v();
            if (getParentActivity() == null) {
                return;
            }
            aq3 aq3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence = this.K2;
            oo3 oo3Var = this.G1;
            CharSequence fieldText = oo3Var != null ? oo3Var.getFieldText() : null;
            launchActivity.P0(i);
            gq3 gq3Var = new gq3(this.arguments);
            gq3Var.H2 = aq3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    gq3Var.g5(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        gq3Var.K2 = null;
                    } else {
                        gq3Var.K2 = charSequence;
                        gq3Var.J2 = null;
                        gq3Var.I2 = null;
                        if (gq3Var.G1 != null) {
                            gq3Var.K2(fieldText);
                        } else {
                            gq3Var.e4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                gq3Var.I2 = null;
            } else {
                gq3Var.I2 = arrayList;
                gq3Var.J2 = null;
                gq3Var.R2 = false;
                if (gq3Var.G1 != null) {
                    gq3Var.K2(fieldText);
                } else {
                    gq3Var.e4 = fieldText;
                }
            }
            launchActivity.v0(gq3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        fq3 fq3Var;
        if (yxa.o() <= 1 || !ol6.e(32768)) {
            return;
        }
        fq3[] fq3VarArr = this.i0;
        if (z) {
            if (fq3VarArr != null && (fq3Var = fq3VarArr[0]) != null) {
                fq3Var.setLayerType(2, null);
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
        if (fq3VarArr != null) {
            int i = 0;
            while (true) {
                fq3[] fq3VarArr2 = this.i0;
                if (i >= fq3VarArr2.length) {
                    break;
                }
                fq3 fq3Var2 = fq3VarArr2[i];
                if (fq3Var2 != null) {
                    fq3Var2.setLayerType(0, null);
                    fq3Var2.setClipChildren(true);
                    fq3Var2.setClipToPadding(true);
                    fq3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        vo3 vo3Var = this.I0;
        if (vo3Var != null) {
            vo3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x0597, code lost:
    
        if (hh2.S(r1.N0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // f38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        vp7 vp7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        lfa lfaVar;
        lfa lfaVar2;
        int i5;
        boolean z2;
        byte b = 3;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == j38.r) {
            if (this.i0 == null || this.X1) {
                return;
            }
            int i9 = 0;
            while (true) {
                fq3[] fq3VarArr = this.i0;
                if (i9 >= fq3VarArr.length) {
                    break;
                }
                fq3 fq3Var = fq3VarArr[i9];
                boolean Q4 = Q4(fq3Var);
                if (this.E3 && Q4) {
                    cn.h3(new x33(this, fq3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    W4(fq3Var);
                }
                i9++;
            }
            up3 up3Var = this.D0;
            if (up3Var != null && up3Var.getVisibility() == 0) {
                this.D0.d();
            }
            N5(-1, true);
            this.E3 = false;
            return;
        }
        if (i == j38.z5) {
            O5(0, true);
            fq3[] fq3VarArr2 = this.i0;
            if (fq3VarArr2 != null) {
                for (fq3 fq3Var2 : fq3VarArr2) {
                    if (fq3Var2.getVisibility() == 0 && Q4(fq3Var2)) {
                        rn3 rn3Var = this.W3;
                        cn.r(rn3Var);
                        cn.h3(rn3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == j38.V) {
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
                fq3[] fq3VarArr3 = this.i0;
                if (i6 >= fq3VarArr3.length) {
                    return;
                }
                W4(fq3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == j38.f2) {
                up3 up3Var2 = this.D0;
                if (up3Var2 == null || up3Var2.getVisibility() != 0) {
                    return;
                }
                up3 up3Var3 = this.D0;
                int defaultTabId = up3Var3.getDefaultTabId();
                ew ewVar = up3Var3.J;
                ArrayList arrayList2 = up3Var3.h;
                int i10 = up3Var3.q0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                xo4 xo4Var = (xo4) arrayList2.get(i10);
                if (xo4Var.d == up3Var3.N.o(xo4Var.a) || up3Var3.N.o(xo4Var.a) < 0) {
                    return;
                }
                ewVar.n1();
                if (up3Var3.r0.get(i10) != xo4Var.a(true) || up3Var3.m0) {
                    up3Var3.m0 = true;
                    up3Var3.requestLayout();
                    ewVar.setItemAnimator(up3Var3.x0);
                    ta2 ta2Var = up3Var3.M;
                    if (ta2Var != null) {
                        ta2Var.f();
                    }
                    up3Var3.Q = 0;
                    xo4 e = up3Var3.e();
                    if (e != null) {
                        e.b(xo6.M0(2131750730, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        up3Var3.Q = dg9.w(24.0f, ((xo4) arrayList2.get(i11)).a(true), up3Var3.Q);
                    }
                    return;
                }
                return;
            }
            if (i == j38.i5) {
                O5(0, true);
                return;
            }
            if (i == j38.h5) {
                O5(0, true);
                return;
            }
            if (i == j38.r4) {
                if (this.i0 != null) {
                    int i12 = 0;
                    while (true) {
                        fq3[] fq3VarArr4 = this.i0;
                        if (i12 >= fq3VarArr4.length) {
                            break;
                        }
                        cq3 cq3Var = fq3VarArr4[i12].a;
                        if (cq3Var != null) {
                            for (int i13 = 0; i13 < cq3Var.getChildCount(); i13++) {
                                View childAt = cq3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                up3 up3Var4 = this.D0;
                if (up3Var4 != null) {
                    up3Var4.getTabsContainer().n1();
                    return;
                }
                return;
            }
            if (i == j38.R4) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.s(true);
                    return;
                }
                return;
            }
            if (i == j38.J4) {
                E5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                O5(num.intValue(), true);
                up3 up3Var5 = this.D0;
                if (up3Var5 != null && up3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = pq7.A5;
                    if ((intValue & 256) != 0) {
                        this.D0.d();
                    }
                }
                if (this.d3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = pq7.A5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.d3));
                        this.e3 = N0;
                        this.actionBar.setTitle(km3.l(N0));
                        this.g3.g(this.e3, this.h3);
                    }
                }
                if (this.i0 != null) {
                    for (int i16 = 0; i16 < this.i0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = pq7.A5;
                        if ((intValue3 & 4) != 0) {
                            this.i0[i16].d.P(true);
                        }
                    }
                }
                J5(hwc.h(i2).f(), true);
                return;
            }
            int i18 = j38.J2;
            boolean[] zArr = J4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == j38.a0) {
                O5(0, true);
                return;
            }
            if (i == j38.N) {
                if (this.i0 == null || this.X1) {
                    return;
                }
                wy4 wy4Var = this.x0;
                if (wy4Var != null) {
                    z2 = wy4Var.getProgressVisible();
                    this.x0.b.a(false, true);
                } else {
                    z2 = false;
                }
                for (fq3 fq3Var3 : this.i0) {
                    fq3Var3.d.e = false;
                }
                if (z2) {
                    b5(0.0f);
                    ValueAnimator valueAnimator = this.h0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.g0, 1.0f).setDuration(250L);
                    this.h0 = duration;
                    duration.setInterpolator(m93.f);
                    this.h0.addUpdateListener(new jn3(this, (byte) 0));
                    this.h0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    fq3[] fq3VarArr5 = this.i0;
                    if (i19 >= fq3VarArr5.length) {
                        break;
                    }
                    if (!fq3VarArr5[i19].a() || getMessagesController().E0() > 10) {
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
            if (i != j38.j0) {
                if (i == j38.h0) {
                    O5(0, true);
                    return;
                }
                if (i == j38.I || i == j38.J || i == j38.L) {
                    int i20 = pq7.A5;
                    O5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == j38.p0) {
                    b3();
                    return;
                }
                byte b2 = 15;
                if (i == j38.R0) {
                    np3 np3Var = this.G0;
                    if (np3Var == null || (lfaVar2 = np3Var.h0) == null || (i5 = lfaVar2.l0) == 15) {
                        return;
                    }
                    int i21 = lfaVar2.w0;
                    et7.a0(i21).a.b(new cv(i21, i5, (Object) new wr3(lfaVar2), (byte) 6));
                    return;
                }
                if (i == j38.u0) {
                    int i22 = pq7.A5;
                    O5(32768, true);
                    return;
                }
                if (i == j38.U0) {
                    np3 np3Var2 = this.G0;
                    if (np3Var2 == null || (lfaVar = np3Var2.h0) == null) {
                        return;
                    }
                    lfaVar.f();
                    return;
                }
                if (i == j38.V1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.i2 != connectionState) {
                        this.i2 = connectionState;
                        E5(true, false);
                        return;
                    }
                    return;
                }
                if (i == j38.k5) {
                    E5(true, false);
                    np3 np3Var3 = this.G0;
                    if (np3Var3 != null) {
                        int currentPosition = np3Var3.getCurrentPosition();
                        aq0 aq0Var = np3Var3.c0;
                        I5(aq0Var != null && aq0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == j38.L2) {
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
                        Runnable ao3Var = new ao3(this, chat, longValue, z5, user, z);
                        q3();
                        if (this.C0[0] == null) {
                            ao3Var.run();
                            return;
                        }
                        if (hh2.c0(chat)) {
                            ao3Var.run();
                            return;
                        }
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(z5 ? 1 : 95, longValue, ao3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == j38.f0) {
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
                if (i == j38.P2) {
                    A5(true, true);
                    N5(-1, true);
                    return;
                }
                if (i == j38.Q2) {
                    z3 = true;
                } else if (i != j38.R2) {
                    if (i == j38.S2) {
                        m5();
                        return;
                    }
                    if (i == j38.u1) {
                        o5();
                        y5();
                        pq7 messagesController = getMessagesController();
                        if (!messagesController.s5 && messagesController.J4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.A3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                ev6 ev6Var = new ev6();
                                rn3 rn3Var2 = new rn3(this, (byte) 14);
                                rn3 rn3Var3 = new rn3(this, b2);
                                boolean z6 = c == 2;
                                ev6Var.J = (byte) 3;
                                ev6Var.a = 12;
                                ev6Var.j0 = rn3Var2;
                                ev6Var.k0 = rn3Var3;
                                ev6Var.m0 = z6;
                                ev6Var.n0 = true;
                                presentFragment(ev6Var);
                                getMessagesController().s5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == j38.M) {
                            wy4 wy4Var2 = this.x0;
                            if (wy4Var2 != null) {
                                wy4Var2.b.a(true, true);
                            }
                            fq3[] fq3VarArr6 = this.i0;
                            if (fq3VarArr6 != null) {
                                for (fq3 fq3Var4 : fq3VarArr6) {
                                    lo3 lo3Var = fq3Var4.d;
                                    lo3Var.U = false;
                                    lo3Var.e = true;
                                    lo3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == j38.v) {
                            if (!this.v3 || this.G0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            np3 np3Var4 = this.G0;
                            HashMap hashMap = np3Var4.F0;
                            SparseArray sparseArray = np3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof xp4) {
                                    ((xp4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < np3Var4.getChildCount(); i25++) {
                                if (np3Var4.getChildAt(i25) instanceof xp4) {
                                    ((xp4) np3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            np3Var4.S0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                op4 op4Var = (op4) arrayList4.get(i26);
                                fi7 fi7Var = (fi7) hashMap.get(op4Var);
                                if (fi7Var != null) {
                                    long E0 = fi7.E0(fi7Var.k);
                                    if (E0 < 0) {
                                        i4 = (int) (-E0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (fi7Var.i1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(op4Var);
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
                                np3Var4.D0.a(hashMap.size(), true);
                                t7 t7Var = np3Var4.I0;
                                if (t7Var != null) {
                                    t7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == j38.U4) {
                            if (this.i0 != null) {
                                while (true) {
                                    fq3[] fq3VarArr7 = this.i0;
                                    if (i7 >= fq3VarArr7.length) {
                                        break;
                                    }
                                    oq3 oq3Var = fq3VarArr7[i7].d.T;
                                    if (oq3Var != null) {
                                        oq3Var.a.clear();
                                        oq3Var.b.clear();
                                        oq3Var.c.clear();
                                        oq3Var.d.clear();
                                        cn.r(oq3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = g95.k1;
                            return;
                        }
                        if (i == j38.c6) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.d3 != longValue3 || booleanValue2) {
                                return;
                            }
                            hx5 hx5Var = this.parentLayout;
                            if (hx5Var == null || hx5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == j38.b6) {
                            if (this.d3 == ((Long) objArr[0]).longValue()) {
                                S2(true);
                                return;
                            }
                            return;
                        }
                        if (i == j38.b5) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                ie3 ie3Var = this.a4;
                                if (!booleanValue3) {
                                    if (ie3Var == null || ie3Var.getTag() == null) {
                                        return;
                                    }
                                    ie3 ie3Var2 = this.a4;
                                    ie3Var2.animate().setListener(null).cancel();
                                    ie3Var2.animate().setListener(new v5((Object) this, (Object) ie3Var2, (byte) 20)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.a4.setTag(null);
                                    return;
                                }
                                if (ie3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    ie3 ie3Var3 = new ie3(context);
                                    LinearLayout j = dg9.j(context, 1);
                                    yj9 yj9Var = new yj9(context);
                                    yj9Var.f(R.raw.db_migration_placeholder, j38.f2, j38.f2, null);
                                    yj9Var.getAnimatedDrawable().G(1);
                                    yj9Var.d();
                                    j.addView(yj9Var, mgf.r(j38.f2, j38.f2, 1));
                                    TextView textView = new TextView(context);
                                    ax2.q(24.0f, 1, 2131747340, textView, null);
                                    int i30 = l8c.A6;
                                    n9c.X(textView, i30, null);
                                    textView.setGravity(1);
                                    TextView l = dg9.l(j, textView, mgf.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    l.setLineSpacing(cn.M(2.0f), 1.0f);
                                    ax2.q(14.0f, 1, 2131747339, l, null);
                                    n9c.X(l, i30, null);
                                    l.setGravity(1);
                                    TextView l2 = dg9.l(j, l, mgf.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    ax2.q(14.0f, 1, 2131747338, l2, null);
                                    n9c.X(l2, i30, null);
                                    l2.setGravity(1);
                                    j.addView(l2, mgf.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    ie3Var3.addView(j, mgf.e(-1, -2, 16));
                                    n9c.h(l8c.X5, null, ie3Var3);
                                    ie3Var3.setOnTouchListener(new he3());
                                    this.a4 = ie3Var3;
                                    ie3Var3.setAlpha(0.0f);
                                    ((zp3) this.fragmentView).addView(this.a4);
                                    this.a4.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.a4.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == j38.j5) {
                            U2();
                            return;
                        }
                        if (i == j38.v5) {
                            J5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == j38.o5) {
                            J5(hwc.h(i2).f(), true);
                            K5();
                            return;
                        }
                        if (i == j38.C5) {
                            zArr[this.currentAccount] = false;
                            F4(getAccountInstance());
                            getMessagesController().n3(this.b3);
                            return;
                        }
                        if (i == j38.I5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                fq3[] fq3VarArr8 = this.i0;
                                if (i8 >= fq3VarArr8.length) {
                                    return;
                                }
                                fq3 fq3Var5 = fq3VarArr8[i8];
                                if (fq3Var5 != null && (((i3 = fq3Var5.s) == 7 || i3 == 8) && (vp7Var = getMessagesController().Q[fq3Var5.s - 7]) != null && intValue5 == vp7Var.a)) {
                                    fq3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != j38.R1) {
                                if (i == j38.E5) {
                                    M5(this.Z);
                                    O5(0, true);
                                    return;
                                }
                                if (i == j38.c3) {
                                    K5();
                                    return;
                                }
                                if (i == j38.g3) {
                                    y5();
                                    return;
                                }
                                if (i == j38.p5) {
                                    y5();
                                    return;
                                }
                                if (i == j38.E3 || i == j38.G3) {
                                    y5();
                                    return;
                                } else if (i == j38.W3) {
                                    y5();
                                    return;
                                } else {
                                    if (i == j38.X3) {
                                        y5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i31 = 0;
                            while (true) {
                                fq3[] fq3VarArr9 = this.i0;
                                if (i31 >= fq3VarArr9.length) {
                                    return;
                                }
                                fq3 fq3Var6 = fq3VarArr9[i31];
                                if (fq3Var6.a != null) {
                                    int i32 = 0;
                                    while (true) {
                                        if (i32 < fq3Var6.a.getChildCount()) {
                                            View childAt2 = fq3Var6.a.getChildAt(i32);
                                            if (childAt2 instanceof cm3) {
                                                cm3 cm3Var = (cm3) childAt2;
                                                if (longValue4 == cm3Var.getDialogId()) {
                                                    cm3Var.v();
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
                fq3[] fq3VarArr10 = this.i0;
                if (i33 >= fq3VarArr10.length) {
                    int i34 = pq7.A5;
                    O5(512, true);
                    return;
                }
                if (fq3VarArr10[i33].a() && cn.S1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    dt7 dt7Var = this.u2;
                    if (booleanValue4) {
                        long j2 = dt7Var.a;
                        if (longValue5 == j2 && longValue6 == dt7Var.b) {
                            dt7Var.a = 0L;
                            dt7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j2;
                        }
                    } else {
                        dt7Var.a = longValue5;
                        dt7Var.b = longValue6;
                    }
                    this.i0[i33].d.s = longValue5;
                }
                i33++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof sz0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e3() {
        wb wbVar;
        boolean z = !this.o2 && ((wbVar = this.O0) == null || wbVar.getBackground() == null || this.O0.getAlpha() < 0.01f || this.O0.getVisibility() == 8);
        oo4 oo4Var = this.N3;
        if (oo4Var != null) {
            ((sw6) oo4Var.b).I.a(z, true);
        }
    }

    public final /* synthetic */ void e4() {
        pq7.v1(this.currentAccount).j0(null);
    }

    public final void e5(float f) {
        fq3[] fq3VarArr = this.i0;
        if (fq3VarArr != null) {
            int paddingTop = fq3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                fq3[] fq3VarArr2 = this.i0;
                if (i >= fq3VarArr2.length) {
                    break;
                }
                fq3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.R) {
            return;
        }
        this.R = f;
        w51 w51Var = this.t3;
        if (w51Var != null) {
            w51Var.l();
        }
        if (this.J3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / org.telegram.ui.ActionBar.a.getCurrentActionBarHeight());
            ap apVar = this.J3;
            float f2 = (int) f;
            float f3 = apVar.f;
            apVar.h = f2;
            apVar.setTranslationY(f3 + f2);
            this.J3.setAlpha(qhf.a(currentActionBarHeight, 0.0f, 1.0f));
            this.J3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        h3();
        this.fragmentView.invalidate();
    }

    public final void f3() {
        Z2();
        wy4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final /* synthetic */ void f4() {
        if (this.k4.g()) {
            pq7.v1(this.currentAccount).A4(0L, "USERPIC_SETUP");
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
        if (yxa.o() != 0) {
            ol6.e(32768);
        }
        w5();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        g76 g76Var = this.P0;
        if (g76Var != null) {
            g76Var.v();
        }
    }

    public final void g3() {
        String M0 = xo6.M0(A3() > 0.5f ? 2131745265 : 2131745372, null);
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
        pq7 messagesController = getMessagesController();
        messagesController.o0 = false;
        messagesController.getNotificationCenter().k(j38.r, Boolean.TRUE);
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
    public final cx5 getBackButtonState() {
        return (N3() || this.K3.f) ? cx5.a : cx5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g4, 1.0f);
            this.j4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? j38.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.g4, 1.0f);
        this.j4 = ofFloat2;
        ofFloat2.addUpdateListener(new jn3(this, (byte) 1));
        this.j4.setInterpolator(m93.g);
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
            arrayList.add(new p9c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.n8));
        }
        int i2 = this.b3;
        np3 np3Var = this.G0;
        if (i2 == 0) {
            if (np3Var != null) {
                arrayList.add(new p9c(np3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
            }
            arrayList.add(new p9c(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{l8c.q1}, (o9c) null, !this.a0 ? l8c.u8 : l8c.Pl));
            arrayList.add(new p9c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.w8));
            arrayList.add(new p9c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.x8));
        } else {
            if (np3Var != null) {
                arrayList.add(new p9c(np3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
            }
            arrayList.add(new p9c(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{l8c.q1}, (o9c) null, !this.a0 ? l8c.J8 : l8c.Pl));
            arrayList.add(new p9c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.K8));
            arrayList.add(new p9c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.L8));
        }
        arrayList.add(new p9c(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.r8));
        NumberTextView numberTextView = this.m1;
        int i3 = l8c.s8;
        arrayList.add(new p9c(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        if (this.D0 != null) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar == null || !aVar.D()) {
                arrayList.add(new p9c(this.D0, 0, new Class[]{bp4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (o9c) null, l8c.E8));
                arrayList.add(new p9c(this.D0.getTabsContainer(), 262148, new Class[]{zo4.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.C8));
                arrayList.add(new p9c(this.D0.getTabsContainer(), 262148, new Class[]{zo4.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.D8));
                arrayList.add(new p9c(this.D0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.F8));
            } else {
                arrayList.add(new p9c(this.D0, 0, new Class[]{bp4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (o9c) null, l8c.pi));
                arrayList.add(new p9c(this.D0.getTabsContainer(), 262148, new Class[]{zo4.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.oi));
                arrayList.add(new p9c(this.D0.getTabsContainer(), 262148, new Class[]{zo4.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.ni));
            }
        }
        arrayList.addAll(qnf.a(new m30(this, (byte) 6), l8c.q8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                np3 np3Var2 = this.G0;
                if (np3Var2 != null) {
                    view = np3Var2.e0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new p9c(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.c6));
                        arrayList.add(new p9c(view2, 0, new Class[]{co6.class}, new String[]{"progressBar"}, (Drawable[]) null, (o9c) null, l8c.b6));
                        int i5 = vh5.h;
                        arrayList.add(new p9c(view2, 4, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.i6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                fq3[] fq3VarArr = this.i0;
                if (fq3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < fq3VarArr.length ? fq3VarArr[i4].a : null;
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
                fq3[] fq3VarArr2 = this.i0;
                if (i6 >= fq3VarArr2.length) {
                    break;
                }
                if (this.b3 == 0) {
                    cq3 cq3Var = fq3VarArr2[i6].a;
                    int i7 = l8c.X5;
                    arrayList.add(new p9c(cq3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i7));
                    i = i7;
                } else {
                    cq3 cq3Var2 = fq3VarArr2[i6].a;
                    int i8 = l8c.X5;
                    arrayList.add(new p9c(cq3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i8));
                    i = i8;
                }
                boolean z = yxa.a;
                int i9 = l8c.k6;
                arrayList.add(new p9c(this.i0[i6].a, 0, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, i9));
                arrayList.add(new p9c(this.i0[i6].a, 0, new Class[]{c5c.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, i9));
                arrayList.add(new p9c(this.i0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b6));
                this.i0[i6].d.getClass();
                arrayList.add(new p9c((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.C0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new p9c(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.oj));
            i10++;
        }
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.c5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.d5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.e5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.g5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.h5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.i5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.k7));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.j5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.k5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.l5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.m5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.D5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.j7));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.n5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.o5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.p5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.q5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.r5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.s5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.t5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.x5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.y5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.B5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.C5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.u5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.v5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.w5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.z5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.E5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.G5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.H5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.I5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.J5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.K5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.L5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.M5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.O5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.P5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.rj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.sj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.wj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.xj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.yj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.zj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Aj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Bj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Cj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Dj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ej));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Fj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Gj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ch));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Dh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Eh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Fh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Gh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Hh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ih));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Jh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Kh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Lh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Mh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Nh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Oh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Rh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Sh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Th));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ph));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Qh));
        pq4 pq4Var = this.f0;
        if (pq4Var != null) {
            arrayList.addAll(pq4Var.getThemeDescriptions());
            this.f0.updateColors();
        }
        lx3 lx3Var = this.l0;
        if (lx3Var != null) {
            lx3Var.updateColors();
            this.l0.invalidate();
        }
        np3 np3Var3 = this.G0;
        if (np3Var3 != null) {
            ffa ffaVar = np3Var3.f0;
            SparseArray sparseArray = np3Var3.h;
            bea beaVar = np3Var3.e0;
            for (int i11 = 0; i11 < beaVar.getChildCount(); i11++) {
                View childAt = beaVar.getChildAt(i11);
                if ((childAt instanceof tc9) || (childAt instanceof cm3) || (childAt instanceof ir5)) {
                    arrayList.add(new p9c(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
                }
            }
            for (int i12 = 0; i12 < np3Var3.getChildCount(); i12++) {
                if (np3Var3.getChildAt(i12) instanceof xp4) {
                    arrayList.addAll(((xp4) np3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof xp4) {
                    arrayList.addAll(((xp4) view3).getThemeDescriptions());
                }
            }
            xp4 xp4Var = np3Var3.S0;
            if (xp4Var != null) {
                arrayList.addAll(xp4Var.getThemeDescriptions());
            }
            arrayList.add(new p9c(ffaVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A6));
            arrayList.add(new p9c(ffaVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.s6));
            arrayList.addAll(qnf.a(new m30(np3Var3, (byte) 17), l8c.s8));
        }
        fr3 fr3Var = this.R1;
        byte b = 18;
        if (fr3Var != null) {
            arrayList.addAll(qnf.a(new m30(new kg3((Object) fr3Var, (byte) 7), b), l8c.X5, l8c.A6, l8c.s6));
        }
        duc ducVar = this.S1;
        if (ducVar != null) {
            arrayList.addAll(qnf.a(new m30(new kg3((Object) ducVar, (byte) 8), b), l8c.X5, l8c.A6, l8c.s6, l8c.C6, l8c.k7));
        }
        o9 o9Var = this.Q1;
        if (o9Var != null) {
            arrayList.addAll(qnf.a(new m30(new kg3((Object) o9Var, (byte) 9), b), l8c.X5, l8c.A6, l8c.s6, l8c.C6, l8c.k7));
        }
        return arrayList;
    }

    public final void h3() {
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - qhf.a(((-this.R) - y3()) / cn.M(48.0f), 0.0f, 1.0f);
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
        if (i == 103 && hh2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || hh2.t0(chat2)) {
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
            D3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new tn3(this, i, j, chat2, z, z2));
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
        if (yxa.o() <= 0) {
            boolean z = g41.a;
            return;
        }
        if (this.g4 != f) {
            boolean z2 = true;
            if (yxa.o() > 1 && ol6.e(32768)) {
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
                vo3 vo3Var = this.I0;
                if (vo3Var != null) {
                    vo3Var.setTranslationX(f2);
                }
                tp3 tp3Var = this.b0;
                if (tp3Var != null) {
                    tp3Var.setTranslationX(f2);
                }
                yo3 yo3Var = this.K3;
                if (yo3Var == null || yo3Var.getFragmentView() == null || this.H) {
                    return;
                }
                this.K3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -cn.M(4.0f);
            float f4 = 1.0f - this.g4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            vo3 vo3Var2 = this.I0;
            if (vo3Var2 != null) {
                vo3Var2.setScaleX(f6);
                this.I0.setScaleY(f6);
                this.I0.setTranslationX(f5);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            tp3 tp3Var2 = this.b0;
            if (tp3Var2 != null) {
                tp3Var2.setTranslationX(f5);
                this.b0.setScaleX(f6);
                this.b0.setScaleY(f6);
            }
            yo3 yo3Var2 = this.K3;
            if (yo3Var2 == null || yo3Var2.getFragmentView() == null) {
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
        y5d y5dVar = this.e0;
        fp0 fp0Var = this.s;
        if (y5dVar != null) {
            float f2 = 1.0f - fp0Var.e;
            y5dVar.setAlpha(f2);
            this.e0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        pq4 pq4Var = this.f0;
        if (pq4Var != null) {
            float f3 = fp0Var.e;
            pq4Var.setAlpha(f3);
            this.f0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", hwc.h(this.currentAccount).e());
        presentFragment(new yx1(bundle));
    }

    public final void i5(fq3 fq3Var, float f) {
        if (this.X != f) {
            this.X = f;
            byte b = 0;
            if (f == 0.0f) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            fq3Var.a.setViewsOffset(f);
            fq3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= cn.M(90.0f) || this.Y) {
                return;
            }
            vo3 vo3Var = this.I0;
            ValueAnimator valueAnimator = vo3Var.L0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                vo3Var.i(vo3Var.t0, true);
                this.Y = true;
                getOrCreateStoryViewer().u(new rn3(this, b));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        yo3 yo3Var;
        return (this.o2 || (yo3Var = this.K3) == null || yo3Var.getFragment() == null) ? or2.h(getThemedColor(l8c.X5)) > 0.699999988079071d : this.K3.getFragment().isLightStatusBar();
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
        jq3 jq3Var = this.O1;
        int c = M2 + (jq3Var != null ? (int) jq3Var.c(cn.M(7.0f)) : 0);
        np3 np3Var = this.G0;
        SparseArray sparseArray = np3Var.h;
        np3Var.Z0 = c;
        np3Var.a1 = i;
        bea beaVar = np3Var.e0;
        if (z) {
            beaVar.y1(0, c, 0, i);
        } else {
            beaVar.setPadding(0, c, 0, i);
        }
        np3Var.S0.j(np3Var.Z0, np3Var.a1, z);
        ffa ffaVar = np3Var.f0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ffaVar.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = np3Var.Z0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != np3Var.a1) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = np3Var.a1;
            ffaVar.requestLayout();
        }
        sfa.Q(np3Var.l0, np3Var.o0, np3Var.Z0, np3Var.a1, z);
        sfa.Q(np3Var.q0, np3Var.t0, np3Var.Z0, np3Var.a1, z);
        sfa.Q(np3Var.x0, np3Var.A0, np3Var.Z0, np3Var.a1, z);
        n09 n09Var = np3Var.v0;
        int i5 = np3Var.Z0;
        int i6 = np3Var.a1;
        n09Var.setClipToPadding(false);
        yuc yucVar = n09Var.c;
        n09Var.N = z;
        n09Var.setPadding(0, i5, 0, i6);
        if (z) {
            yucVar.y1(0, i5, 0, i6);
        } else {
            yucVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) yucVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        n09Var.N = false;
        gea geaVar = np3Var.M0;
        if (geaVar != null) {
            geaVar.b(np3Var.Z0, np3Var.a1, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof xp4) {
                ((xp4) view).j(np3Var.Z0, np3Var.a1, z);
            }
        }
        for (int i8 = 0; i8 < np3Var.getChildCount(); i8++) {
            if (np3Var.getChildAt(i8) instanceof xp4) {
                ((xp4) np3Var.getChildAt(i8)).j(np3Var.Z0, np3Var.a1, z);
            }
        }
    }

    public final void j4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.H0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        x57 e0 = x57.e0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
        if (tL_attachMenuBots != null) {
            e0.getMessagesStorage().a.b(new ll7((Object) e0, (Object) tL_attachMenuBots, e0.a, e0.e, (byte) 7));
        }
    }

    public final void j5() {
        getContactsController().B();
        zt ztVar = new zt(getParentActivity(), this.currentAccount, getResourceProvider(), new dk3(this, r1, (byte) 3), new kg3((Object) r1, (byte) 5));
        i01 j = j19.j(getParentActivity(), false, 1, getResourceProvider());
        j.Q = ztVar;
        j.V0 = (byte) 49;
        j.show();
        i01[] i01VarArr = {j};
        j.H(l8c.b5);
    }

    @Override // rw6
    public final lb5 k() {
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
        tLMethod_messages_toggleBotInAttachMenu.bot = pq7.v1(this.currentAccount).r1(tL_attachMenuBot.bot_id);
        tLMethod_messages_toggleBotInAttachMenu.enabled = true;
        tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new eq0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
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
    public final boolean k5(cm3 cm3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        byte b2;
        LinearLayout linearLayout;
        gq3 gq3Var;
        char c;
        long j3;
        vp7 vp7Var;
        boolean[] zArr;
        ?? r5;
        gq3 gq3Var2;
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
        gp3 gp3Var;
        c8 c8Var;
        boolean z6;
        final gq3 gq3Var3 = this;
        int i7 = j38.s;
        boolean Y = hh2.Y(cm3Var.j2);
        byte b3 = 0;
        if (!cm3Var.R()) {
            long dialogId = cm3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = cm3Var.getMessageId();
            if (!km3.B(dialogId)) {
                if (km3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (gq3Var3.d3 == 0 || ((b = zt2.b(gq3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat N0 = gq3Var3.getMessagesController().N0(Long.valueOf(-dialogId));
                        if (messageId == 0 || N0 == null || N0.migrated_to == null) {
                            j2 = dialogId;
                        } else {
                            bundle.putLong("migrated_to", dialogId);
                            j2 = -N0.migrated_to.channel_id;
                        }
                        bundle.putLong("chat_id", -j2);
                    }
                }
                if (messageId != 0) {
                    bundle.putInt("message_id", messageId);
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Long.valueOf(dialogId));
                boolean z7 = gq3Var3.d3 == j && gq3Var3.getMessagesController().r4.W0.f && gq3Var3.getMessagesController().Q0 && gq3Var3.getMessagesController().L0 != null && gq3Var3.getMessagesController().L0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(gq3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    gp3 gp3Var2 = new gp3(gq3Var3.getParentActivity(), b3);
                    LinearLayout linearLayout3 = new LinearLayout(gq3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    gp3Var2.addView(linearLayout3);
                    int size = gq3Var3.getMessagesController().L0.size();
                    int i8 = 0;
                    c8 c8Var2 = null;
                    while (i8 < size) {
                        final vp7 vp7Var2 = (vp7) gq3Var3.getMessagesController().L0.get(i8);
                        if (vp7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            final boolean a = vp7Var2.a(k5.a(gq3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList z0 = zp4.z0(gq3Var3, vp7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            c8 c8Var3 = new c8(2, null, gq3Var3.getParentActivity(), false, false);
                            c8Var3.setChecked(a);
                            String str = vp7Var2.b;
                            TextPaint paint = c8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            gp3 gp3Var3 = gp3Var2;
                            Spannable O5 = fi7.O5(u24.m(str, paint.getFontMetricsInt(), false, null, 0), vp7Var2.c, c8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            c8Var3.setEmojiCacheType(vp7Var2.n ? 26 : 0);
                            i5 = size;
                            c8Var3.k(O5, 0, new ow4(gq3Var3.getParentActivity(), R.drawable.msg_folders, vp7Var2.m));
                            c8Var3.getTextView().setEmojiColor(gq3Var3.getThemedColor(l8c.xi));
                            c8Var3.setMinimumWidth(j38.p2);
                            z5 = Y;
                            i6 = i8;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                            arrayList2 = arrayList4;
                            gp3Var = gp3Var3;
                            c8Var = c8Var3;
                            z6 = z7;
                            dialogId = j5;
                            c8Var.setOnClickListener(new View.OnClickListener() { // from class: zn3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    vp7 vp7Var3 = vp7Var2;
                                    LongSparseIntArray longSparseIntArray = vp7Var3.j;
                                    gq3 gq3Var4 = gq3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = z0;
                                    long j7 = j5;
                                    if (z8) {
                                        vp7Var3.h.remove(Long.valueOf(j7));
                                        vp7Var3.i.add(Long.valueOf(j7));
                                        go4.H0(vp7Var3, vp7Var3.g, vp7Var3.b, vp7Var3.c, vp7Var3.n, vp7Var3.m, vp7Var3.h, vp7Var3.i, longSparseIntArray, false, false, true, true, false, gq3Var4, null);
                                        gq3Var4.D3().k(j7, 21, Integer.valueOf(arrayList6.size()), vp7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                                                vp7Var3.i.remove(arrayList6.get(i9));
                                            }
                                            vp7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            go4.H0(vp7Var3, vp7Var3.g, vp7Var3.b, vp7Var3.c, vp7Var3.n, vp7Var3.m, vp7Var3.h, vp7Var3.i, longSparseIntArray, false, false, true, true, false, gq3Var4, null);
                                            vp7Var3 = vp7Var3;
                                        }
                                        gq3Var4.D3().k(j6, 20, Integer.valueOf(arrayList5.size()), vp7Var3, null, null);
                                    }
                                    gq3Var4.H3(true);
                                    gq3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(c8Var);
                            gq3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            gp3Var2 = gp3Var;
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
                        gp3Var = gp3Var2;
                        z6 = z7;
                        dialogId = j5;
                        gq3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        gp3Var2 = gp3Var;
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
                    gp3 gp3Var4 = gp3Var2;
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
                        l8 l8Var = new l8(l8c.B8, getResourceProvider(), getParentActivity());
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        c8 c8Var5 = new c8(getParentActivity(), true, false);
                        c8Var5.k(xo6.M0(2131753710, null), R.drawable.ic_ab_back, null);
                        c8Var5.setMinimumWidth(j38.p2);
                        c8Var5.setOnClickListener(new xk3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr5, b2));
                        linearLayout2.addView(c8Var5);
                        linearLayout2.addView(l8Var, mgf.o(-1, 8));
                        linearLayout2.addView(gp3Var4);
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
                    c8Var6.k(xo6.M0(2131750735, null), R.drawable.msg_addfolder, null);
                    c8Var6.setMinimumWidth(j38.p2);
                    c8Var6.setOnClickListener(new yk3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new wq2(eVarArr, (byte) 27));
                }
                if (z) {
                    gq3Var = this;
                    c = 0;
                } else {
                    c8 c8Var7 = new c8(getParentActivity(), !z2, false);
                    if (cm3Var.getHasUnread()) {
                        c8Var7.k(xo6.M0(2131748317, null), R.drawable.msg_markread, null);
                    } else {
                        c8Var7.k(xo6.M0(2131748316, null), R.drawable.msg_markunread, null);
                    }
                    c8Var7.setMinimumWidth(j38.p2);
                    gq3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    c8Var7.setOnClickListener(new yh(gq3Var, cm3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) gq3Var.getMessagesController().W.f(dialogId);
                int i9 = gq3Var.i0[c].s;
                boolean z8 = (i9 == 7 || i9 == 8) && (!gq3Var.actionBar.D() || gq3Var.actionBar.E(null));
                if (z8) {
                    j3 = dialogId;
                    vp7Var = gq3Var.getMessagesController().Q[gq3Var.i0[0].s == 8 ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    vp7Var = null;
                }
                if (gq3Var.P3(dialog)) {
                    zArr = zArr2;
                    r5 = 0;
                } else {
                    ArrayList X0 = gq3Var.getMessagesController().X0(gq3Var.b3);
                    int size2 = X0.size();
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        if (i10 >= size2) {
                            zArr = zArr2;
                            z4 = z8;
                            break;
                        }
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) X0.get(i10);
                        ArrayList arrayList5 = X0;
                        if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                            zArr = zArr2;
                            if (!gq3Var.P3(dialog2)) {
                                z4 = z8;
                                if (!gq3Var.getMessagesController().J2(dialog2.id, false)) {
                                    break;
                                }
                                i10++;
                                X0 = arrayList5;
                                zArr2 = zArr;
                                z8 = z4;
                            } else if (km3.B(dialog2.id)) {
                                i12++;
                            } else {
                                i11++;
                            }
                        } else {
                            zArr = zArr2;
                        }
                        z4 = z8;
                        i10++;
                        X0 = arrayList5;
                        zArr2 = zArr;
                        z8 = z4;
                    }
                    if (dialog == null || gq3Var.P3(dialog)) {
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                    } else {
                        boolean B = km3.B(j3);
                        int i13 = !B ? 1 : 0;
                        if (vp7Var == null || !vp7Var.h.contains(Long.valueOf(j3))) {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 0;
                        } else {
                            i4 = i13;
                            i3 = B ? 1 : 0;
                            i2 = 1;
                        }
                    }
                    int f = (!z4 || vp7Var == null) ? (gq3Var.b3 == 0 && vp7Var == null) ? gq3Var.getUserConfig().p() ? gq3Var.getMessagesController().r4.n1.f() : gq3Var.getMessagesController().r4.m1.f() : gq3Var.getUserConfig().p() ? gq3Var.getMessagesController().j3 : gq3Var.getMessagesController().i3 : 100 - vp7Var.h.size();
                    boolean z9 = i3 + i12 <= f && (i4 + i11) - i2 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                }
                if (zArr[r5]) {
                    c8 c8Var8 = new c8(gq3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (gq3Var.P3(dialog)) {
                        c8Var8.k(xo6.M0(2131743290, null), R.drawable.msg_unpin, null);
                    } else {
                        c8Var8.k(xo6.M0(2131746806, null), R.drawable.msg_pin, null);
                    }
                    c8Var8.setMinimumWidth(j38.p2);
                    long j7 = j3;
                    xq0 xq0Var = new xq0(gq3Var, vp7Var, dialog, j7, (byte) 2);
                    gq3Var2 = gq3Var;
                    j4 = j7;
                    c8Var8.setOnClickListener(xq0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var8);
                } else {
                    gq3Var2 = gq3Var;
                    j4 = j3;
                }
                if (km3.D(j4) && uwc.D(gq3Var2.getMessagesController().a2(Long.valueOf(j4)))) {
                    z3 = true;
                    i = 0;
                } else {
                    c8 c8Var9 = new c8(gq3Var2.getParentActivity(), false, false);
                    if (gq3Var2.getMessagesController().s2(j4, 0L, null)) {
                        c8Var9.k(xo6.M0(2131743295, null), R.drawable.msg_unmute, null);
                    } else {
                        c8Var9.k(xo6.M0(2131747945, null), R.drawable.msg_mute, null);
                    }
                    c8Var9.setMinimumWidth(j38.p2);
                    z3 = true;
                    c8Var9.setOnClickListener(new c10(gq3Var2, j4, true ? 1 : 0));
                    i = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var9);
                }
                if (z) {
                    if (gq3Var2.s2 != null) {
                        gq3Var2.getNotificationCenter().k(i7, new Object[i]);
                    }
                    gq3Var2.U4();
                    gq3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    gq3 gq3Var4 = new gq3(bundle2);
                    Point point = cn.q;
                    if (point.x > point.y) {
                        eVarArr[0] = gq3Var4;
                        gq3Var2.presentFragmentAsPreview(gq3Var4);
                        return false;
                    }
                    eVarArr[0] = gq3Var4;
                    gq3Var2.presentFragmentAsPreviewWithMenu(gq3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                    return false;
                }
                c8 c8Var10 = new c8(gq3Var2.getParentActivity(), i, z3);
                c8Var10.setIconColor(gq3Var2.getThemedColor(l8c.j7));
                int i14 = l8c.k7;
                c8Var10.setTextColor(gq3Var2.getThemedColor(i14));
                c8Var10.i(0.12f, i14);
                c8Var10.k(xo6.M0(2131751521, null), R.drawable.msg_delete, null);
                c8Var10.setMinimumWidth(j38.p2);
                c8Var10.setOnClickListener(new yk3(gq3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var10);
                if (!gq3Var2.getMessagesController().C(bundle, gq3Var2, null, null)) {
                    return false;
                }
                if (gq3Var2.s2 != null) {
                    gq3Var2.getNotificationCenter().k(i7, new Object[0]);
                }
                gq3Var2.U4();
                gq3Var2.parentLayout.setHighlightActionButtons(true);
                yx1 yx1Var = new yx1(bundle);
                Point point2 = cn.q;
                if (point2.x > point2.y) {
                    eVarArr[0] = yx1Var;
                    gq3Var2.presentFragmentAsPreview(yx1Var);
                    return true;
                }
                eVarArr[0] = yx1Var;
                gq3Var2.presentFragmentAsPreviewWithMenu(yx1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                yx1Var.ra = true;
                try {
                    yx1Var.t1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (cm3Var.getCurrentDialogFolderId() == 1) {
            J4(cm3Var);
            return false;
        }
        return false;
    }

    public boolean l3() {
        return this.W0 == 10;
    }

    public final void l4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            fld.a(getParentActivity(), new se(this, tL_attachMenuBot, launchActivity, (byte) 14), null);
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
        this.Y3.addListener(new ep3(this, z, b));
        this.Y3.start();
    }

    public final void m3() {
        if (!cn.S1()) {
            this.a2 = true;
            return;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.s(true);
        }
        TLObject tLObject = this.c2;
        if (tLObject != null) {
            np3 np3Var = this.G0;
            if (np3Var != null) {
                np3Var.h0.Q(this.b2, tLObject);
            }
            this.c2 = null;
        }
    }

    public final /* synthetic */ void m4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        sz0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void m5() {
        if (this.E0 || !getMessagesController().Q0 || !getMessagesController().s3 || this.D0 == null || !getMessagesController().U0().isEmpty() || this.isPaused || !getUserConfig().T || this.inPreviewMode) {
            return;
        }
        SharedPreferences f1 = pq7.f1();
        if (f1.getBoolean("filterhint", false)) {
            return;
        }
        f1.edit().putBoolean("filterhint", true).apply();
        cn.h3(new gn3(this, (byte) 2), 1000L);
    }

    public final void n3() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null || !aVar.r0) {
            return;
        }
        aVar.s(true);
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
        kn3 kn3Var;
        dk3 dk3Var;
        c8 c8Var;
        h8c h8cVar;
        int intValue;
        Integer num;
        int i3;
        g76 K = g76.K(this, this.o0);
        int i4 = l8c.u8;
        K.V(getThemedColor(i4), getThemedColor(i4));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.d3 != 0) {
            if (hh2.N(this.e3)) {
                K.b(R.drawable.msg_customize, xo6.M0(2131751836, null), new gn3(this, b2), false);
                K.k();
            }
            K.h(new gn3(this, (byte) 11), xo6.M0(2131751835, null), this.e3.collapsed_in_dialogs);
            K.h(new gn3(this, (byte) 12), xo6.M0(2131751834, null), !this.e3.collapsed_in_dialogs);
            K.c0();
            K.a0(-cn.M(64.0f));
            return;
        }
        if (N3()) {
            K.b(R.drawable.msg_customize, xo6.M0(2131754096, null), new gn3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, xo6.M0(2131748915, null), new gn3(this, (byte) 14), false);
            K.c0();
            K.a0(-cn.M(64.0f));
            return;
        }
        h8c h8cVar2 = this.resourceProvider;
        if (h8cVar2 != null ? h8cVar2.a() : l8c.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743746;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743745;
        }
        K.b(i, xo6.M0(i2, null), new gn3(this, (byte) 15), false);
        K.k();
        byte b4 = 16;
        K.b(R.drawable.msg_contacts, xo6.M0(2131751703, null), new gn3(this, b4), false);
        K.b(R.drawable.msg_calls, xo6.M0(2131752539, null), new gn3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, xo6.M0(2131747904, null), new gn3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, xo6.M0(2131745460, null), new gn3(this, (byte) 19), false);
        a aVar = a.a;
        byte b5 = 2;
        if (getMessagesController().r4.B0.f) {
            K.b(R.drawable.ic_gram, xo6.M0(2131742635, null), new gn3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = x57.e0(hwc.w0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i5 = 0;
                while (i5 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i5);
                    i5++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        kn3 kn3Var2 = new kn3(this, tL_attachMenuBot2, launchActivity2, b3);
                        dk3 dk3Var2 = new dk3(this, tL_attachMenuBot2, b5);
                        h8c h8cVar3 = K.d;
                        b = b4;
                        if (K.e == null) {
                            arrayList2 = arrayList3;
                            launchActivity = launchActivity2;
                        } else {
                            int i6 = l8c.z8;
                            f = f2;
                            int i7 = l8c.y8;
                            c8 c8Var2 = new c8(0, K.d, K.e, false, false);
                            c8Var2.setPadding(cn.M(18.0f), b3, cn.M(18.0f), b3);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = c5c.b(str);
                            }
                            Pattern pattern = x57.X1;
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
                                q0c f3 = hw3.f(tL_attachMenuBotIcon.icon, l8c.W6, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.D0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : l8c.u0(i6, h8cVar3), PorterDuff.Mode.SRC_IN);
                                }
                                xz5 b6 = xz5.b(tL_attachMenuBotIcon.icon);
                                kn3Var = kn3Var2;
                                c8Var = c8Var2;
                                h8cVar = h8cVar3;
                                dk3Var = dk3Var2;
                                c8Var.l(charSequence, b6, "24_24", f3, tL_attachMenuBot2);
                                yg0 yg0Var = c8Var.h;
                                if (yg0Var != null) {
                                    yg0Var.setLayoutParams(mgf.e(24, 24, (xo6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                kn3Var = kn3Var2;
                                dk3Var = dk3Var2;
                                c8Var = c8Var2;
                                h8cVar = h8cVar3;
                                c8Var.k(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.C0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.D0 == null) {
                                c8Var.c(i7, i6);
                                Integer num4 = K.D0;
                                c8Var.setIconColorImage(num4 == null ? num4.intValue() : l8c.u0(i6, h8cVar));
                                num = K.E0;
                                if (num == null) {
                                    c8Var.setSelectorColor(num.intValue());
                                } else {
                                    c8Var.i(0.12f, i7);
                                }
                                c8Var.setOnClickListener(new r46(K, kn3Var, (byte) 1));
                                c8Var.setOnLongClickListener(new u0(K, dk3Var, (byte) 4));
                                i3 = K.j0;
                                if (i3 <= 0) {
                                    c8Var.setMinimumWidth(cn.M(i3));
                                    K.r(c8Var, mgf.o(K.j0, -2));
                                } else {
                                    K.r(c8Var, mgf.o(-1, -2));
                                }
                                b4 = b;
                                f2 = f;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                b5 = 2;
                                b3 = 0;
                            } else {
                                intValue = l8c.u0(i7, h8cVar);
                            }
                            Integer num5 = K.D0;
                            c8Var.d(intValue, num5 != null ? num5.intValue() : l8c.u0(i6, h8cVar));
                            Integer num42 = K.D0;
                            c8Var.setIconColorImage(num42 == null ? num42.intValue() : l8c.u0(i6, h8cVar));
                            num = K.E0;
                            if (num == null) {
                            }
                            c8Var.setOnClickListener(new r46(K, kn3Var, (byte) 1));
                            c8Var.setOnLongClickListener(new u0(K, dk3Var, (byte) 4));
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
            K.b(R.drawable.msg_settings_old, xo6.M0(2131745048, null), new gn3(this, (byte) 10), false);
        }
        c8 c8Var3 = this.s0;
        if (c8Var3 != null) {
            n9c.X(c8Var3.b, l8c.Ji, getResourceProvider());
            this.s0.setOnClickListener(new yk3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().q3 && !yxa.v1.isEmpty())) {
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
        s6 u = this.actionBar.u(str);
        boolean z = this.a0;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.n1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.l1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.l1.setImageDrawable(new ag0(true));
            n9c.s(this.l1, l8c.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = l8c.t8;
            n9c.R(imageView2, l8c.d0(getThemedColor(i), 1, -1), null, n9c.M(i), getResourceProvider());
            this.l1.setOnClickListener(new ln3(this, b));
            u.addView(this.l1, mgf.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(u.getContext());
        this.m1 = numberTextView;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(cn.o());
        this.m1.setTextColor(getThemedColor(l8c.s8));
        u.addView(this.m1, mgf.m(1.0f, 0, -1, this.a0 ? 18 : 72, 0, 0));
        this.m1.setOnTouchListener(new x72((byte) 3));
        this.p1 = u.f(100, R.drawable.msg_pin, cn.M(48.0f));
        this.q1 = u.f(j38.o1, R.drawable.msg_mute, cn.M(48.0f));
        this.r1 = u.f(j38.r1, R.drawable.msg_archive, cn.M(48.0f));
        this.o1 = u.g(j38.m1, R.drawable.msg_delete, cn.M(48.0f), xo6.M0(2131751521, null));
        t7 g = u.g(0, R.drawable.ic_ab_other, cn.M(48.0f), xo6.M0(2131754834, null));
        u.addView(new View(getParentActivity()), mgf.o(5, -1));
        this.v1 = g.e(j38.p1, R.drawable.msg_archive, xo6.M0(2131754125, null));
        this.s1 = g.e(j38.s1, R.drawable.msg_pin, xo6.M0(2131751376, null));
        this.t1 = g.e(j38.t1, R.drawable.msg_addfolder, xo6.M0(2131750735, null));
        this.u1 = g.e(j38.u1, R.drawable.msg_removefolder, xo6.M0(2131750633, null));
        this.x1 = g.e(101, R.drawable.msg_markread, xo6.M0(2131748317, null));
        this.w1 = g.e(j38.n1, R.drawable.msg_clear, xo6.M0(2131752012, null));
        this.y1 = g.e(j38.q1, R.drawable.msg_block, xo6.M0(2131753646, null));
        this.q1.setOnLongClickListener(new qn3(this, b2));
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
                    String M0 = xo6.M0(2131748958, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = cn.W2(xo6.M0(2131748959, null));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(xo6.M0(2131749189, null), new mn3(this, (byte) 5));
                    showDialog(efVar, new in3(this, (byte) 1));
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
            g76 g76Var = this.P0;
            if (g76Var == null) {
                up3 up3Var = this.D0;
                if (up3Var == null || !up3Var.n) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (aVar == null || !aVar.D()) {
                        if (!this.b.f) {
                            up3 up3Var2 = this.D0;
                            if (up3Var2 != null && up3Var2.getVisibility() == 0 && !this.m3) {
                                up3 up3Var3 = this.D0;
                                if (!up3Var3.T && !this.r3) {
                                    ArrayList arrayList = up3Var3.h;
                                    if (!arrayList.isEmpty() && up3Var3.P != ((xo4) arrayList.get(0)).a) {
                                        if (z) {
                                            up3 up3Var4 = this.D0;
                                            ArrayList arrayList2 = up3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                up3Var4.i((xo4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            oo3 oo3Var = this.G1;
                            if (oo3Var == null || !oo3Var.Z0()) {
                                vo3 vo3Var = this.I0;
                                if (vo3Var.S != 0 || vo3Var.W.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                vo3Var.h.E0(0);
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
                        np3 np3Var = this.G0;
                        if (np3Var != null && np3Var.getVisibility() == 0) {
                            this.G0.R(false);
                        }
                        H3(true);
                        return false;
                    }
                } else if (z) {
                    up3Var.setIsEditing(false);
                    l5(false);
                    return false;
                }
            } else if (z) {
                g76Var.v();
                this.P0 = null;
                return false;
            }
        } else if (z) {
            this.K3.a();
            np3 np3Var2 = this.G0;
            if (np3Var2 != null) {
                np3Var2.S();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        wb wbVar;
        up3 up3Var;
        if (this.a2) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.s(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                np3 np3Var = this.G0;
                if (np3Var != null) {
                    np3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (up3Var = this.D0) != null && up3Var.getVisibility() == 0 && this.r.f) {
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
            SharedPreferences f1 = pq7.f1();
            boolean z = f1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                pq7.f1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                f1.edit().putBoolean("archivehint", false).commit();
                j5();
            }
        }
        if (this.v0 && !this.w0 && this.t0 != null && this.U3 && (j03.w() || !getContactsController().i0.isEmpty())) {
            this.w0 = true;
            this.v0 = false;
            this.t0.y();
        }
        cn.h3(new rn3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g76 g76Var = this.P0;
        if (g76Var != null) {
            g76Var.v();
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
                this.e3 = getMessagesController().N0(Long.valueOf(this.d3));
                this.f3 = getMessagesController().O0(this.d3);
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
            this.Z1 = pq7.g1().getBoolean("askAboutContacts", true);
            yxa.t();
        }
        j38 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new qra(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.d(j38.r4);
            if (!this.q2) {
                this.O3.d(j38.R4);
                this.O3.d(j38.J4);
                this.O3.b(j38.S2);
                this.O3.b(j38.f2);
            }
            qra qraVar = this.O3;
            qraVar.b(j38.r);
            qraVar.b(j38.P2);
            qraVar.b(j38.Q2);
            qraVar.b(j38.R2);
            qraVar.b(2);
            qraVar.b(j38.a0);
            qraVar.b(j38.N);
            qraVar.b(j38.J2);
            qraVar.b(j38.j0);
            qraVar.b(j38.h0);
            qraVar.b(j38.I);
            qraVar.b(j38.J);
            qraVar.b(j38.L);
            qraVar.b(j38.R0);
            qraVar.b(j38.u0);
            qraVar.b(j38.z5);
            qraVar.b(j38.U0);
            qraVar.b(j38.V1);
            qraVar.b(j38.k5);
            qraVar.b(j38.L2);
            qraVar.b(j38.f0);
            qraVar.b(j38.u1);
            qraVar.b(j38.h5);
            qraVar.b(j38.i5);
            qraVar.b(j38.M);
            qraVar.b(j38.v5);
            qraVar.b(j38.o5);
            this.O3.d(j38.p0);
        }
        qra qraVar2 = this.O3;
        qraVar2.b(j38.v);
        qraVar2.b(j38.b5);
        qraVar2.b(j38.j5);
        qraVar2.b(j38.V);
        qraVar2.b(j38.U4);
        qraVar2.b(j38.C5);
        qraVar2.b(j38.E5);
        qraVar2.b(j38.c3);
        qraVar2.b(j38.g3);
        qraVar2.b(j38.p5);
        qraVar2.b(j38.E3);
        qraVar2.b(j38.G3);
        qraVar2.b(j38.b6);
        qraVar2.b(j38.c6);
        qraVar2.b(j38.W3);
        qraVar2.b(j38.X3);
        if (this.W0 == 0) {
            this.O3.b(j38.I5);
            this.O3.b(j38.R1);
        }
        F4(getAccountInstance());
        upb R1 = getMessagesController().R1();
        if (!R1.A) {
            R1.V();
            if (!R1.s) {
                ConnectionsManager.getInstance(R1.a).sendRequest(new TLMethod_stories_getAllReadPeerStories(), new xob(R1, (byte) 4));
            }
        }
        getMessagesController().n3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            ie3 ie3Var = this.a4;
            if (ie3Var.getParent() != null) {
                ((ViewGroup) ie3Var.getParent()).removeView(ie3Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            upb R12 = getMessagesController().R1();
            if (R12.z) {
                R12.S(true);
            }
        } else {
            getMessagesController().R1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            qba I1 = getMessagesController().I1();
            if (!I1.e) {
                I1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().i3(0, this.d3, true);
        }
        km0 a = km0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = g41.a;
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
        qra qraVar = this.O3;
        if (qraVar != null) {
            qraVar.a();
            this.O3 = null;
        }
        oo3 oo3Var = this.G1;
        if (oo3Var != null) {
            oo3Var.m1();
        }
        txa txaVar = this.L2;
        if (txaVar != null) {
            txaVar.j();
        }
        dk3 dk3Var = this.M2;
        if (dk3Var != null) {
            cn.r(dk3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.u3.e();
        this.H2 = null;
        int i = g95.k1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            oo3 oo3Var = this.G1;
            int i = 0;
            if (oo3Var == null || !oo3Var.Z0()) {
                while (true) {
                    fq3[] fq3VarArr = this.i0;
                    if (i >= fq3VarArr.length) {
                        break;
                    }
                    fq3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(f);
                    w51 w51Var = this.t3;
                    if (w51Var != null) {
                        w51Var.l();
                    }
                }
                np3 np3Var = this.G0;
                if (np3Var != null) {
                    np3Var.setTranslationY(this.N0 + this.M0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                fq3[] fq3VarArr2 = this.i0;
                if (i >= fq3VarArr2.length) {
                    break;
                }
                fq3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(0.0f);
                w51 w51Var2 = this.t3;
                if (w51Var2 != null) {
                    w51Var2.l();
                }
            }
            np3 np3Var2 = this.G0;
            if (np3Var2 != null) {
                np3Var2.setTranslationY(this.M0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        cn.r(this.T3);
        this.S3.P();
        w51 w51Var = this.W;
        if (w51Var != null) {
            w51Var.b();
            this.W = null;
        }
        yo3 yo3Var = this.K3;
        if (yo3Var != null) {
            yo3Var.r = true;
            fp3 fp3Var = yo3Var.a;
            if (fp3Var != null) {
                fp3Var.onPause();
            }
        }
        g76 g76Var = this.P0;
        if (g76Var != null) {
            g76Var.v();
        }
        oo3 oo3Var = this.G1;
        if (oo3Var != null) {
            oo3Var.o1();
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
            fq3[] fq3VarArr = this.i0;
            if (i >= fq3VarArr.length) {
                return;
            }
            fq3VarArr[i].d.getClass();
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
                            h58.n(this.currentAccount).Y();
                            break;
                        } else {
                            s48.z0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            wz5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            cn.g3(new rn3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = pq7.g1().edit();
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
        gq3 gq3Var;
        fq3 fq3Var;
        lo3 lo3Var;
        lfa lfaVar;
        wb wbVar;
        super.onResume();
        E4();
        vo3 vo3Var = this.I0;
        if (vo3Var != null) {
            ArrayList arrayList = vo3Var.y;
            upb upbVar = vo3Var.s;
            upbVar.k(upbVar.g);
            upbVar.k(upbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = upbVar.x(((bn3) arrayList.get(i)).c);
                if (x != null) {
                    upbVar.Z(x);
                }
            }
        }
        yo3 yo3Var = this.K3;
        if (yo3Var != null) {
            yo3Var.r = false;
            fp3 fp3Var = yo3Var.a;
            if (fp3Var != null) {
                fp3Var.onResume();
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
                fq3[] fq3VarArr = this.i0;
                if (i2 >= fq3VarArr.length) {
                    break;
                }
                fq3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().m5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    fq3[] fq3VarArr2 = this.i0;
                    if (i3 >= fq3VarArr2.length) {
                        break;
                    }
                    fq3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        N5(-1, false);
        oo3 oo3Var = this.G1;
        if (oo3Var != null) {
            oo3Var.p1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().E(4);
        }
        np3 np3Var = this.G0;
        if (np3Var != null && (lfaVar = np3Var.h0) != null) {
            lfaVar.f();
        }
        boolean z = this.y2 || getUserConfig().d0 == null;
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        if (z && this.b3 == 0 && this.d3 == 0 && this.h2 && !this.q2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.h2 = false;
                boolean z2 = parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0;
                int i4 = Build.VERSION.SDK_INT;
                boolean z3 = (i4 <= 28 || g41.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                gq3Var = this;
                uz2 uz2Var = new uz2(gq3Var, z4, z2, z3, parentActivity);
                if (gq3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                cn.h3(uz2Var, j);
            } else {
                gq3Var = this;
            }
        } else {
            gq3Var = this;
            if (!gq3Var.q2 && gq3Var.b3 == 0 && gq3Var.d3 == 0 && esf.b() && !esf.a()) {
                if (gq3Var.getParentActivity() == null) {
                    return;
                }
                if (!pq7.g1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gq3Var.getParentActivity());
                    int i5 = l8c.F5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, gq3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, gq3Var.getResourceProvider());
                    String M0 = xo6.M0(2131746860, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.X = M0;
                    alertDialog$Builder.j(xo6.M0(2131746862, null), new mn3(gq3Var, b));
                    alertDialog$Builder.g(xo6.M0(2131751695, null), new mf3((byte) 22));
                    gq3Var.showDialog(efVar);
                }
            } else if (gq3Var.b3 == 0 && gq3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (gq3Var.getParentActivity() == null) {
                    return;
                }
                if (!pq7.g1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gq3Var.getParentActivity());
                    int i6 = l8c.F5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, gq3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, gq3Var.getResourceProvider());
                    String M02 = xo6.M0(2131746876, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.X = M02;
                    alertDialog$Builder2.j(xo6.M0(2131746862, null), new mn3(gq3Var, (byte) 9));
                    alertDialog$Builder2.g(xo6.M0(2131751695, null), new mf3((byte) 23));
                    gq3Var.showDialog(efVar2);
                }
            }
        }
        gq3Var.m5();
        if (gq3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                fq3[] fq3VarArr3 = gq3Var.i0;
                if (i7 >= fq3VarArr3.length) {
                    break;
                }
                fq3 fq3Var2 = fq3VarArr3[i7];
                if (fq3Var2.s == 0 && fq3Var2.w == 2 && fq3Var2.c.K0() == 0 && gq3Var.F3()) {
                    gq3Var.i0[i7].c.g1(1, (int) gq3Var.R);
                }
                fq3[] fq3VarArr4 = gq3Var.i0;
                if (i7 == 0) {
                    fq3VarArr4[i7].d.getClass();
                } else {
                    fq3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        gq3Var.o5();
        gq3Var.setBulletinDelegate(new k00(gq3Var, (byte) 10));
        if (gq3Var.v3) {
            cn.Z2(gq3Var.getParentActivity(), gq3Var.classGuid);
        }
        gq3Var.O5(0, false);
        gq3Var.E5(false, true);
        gq3Var.M5(false);
        gq3Var.U2();
        gq3Var.e3();
        if (gq3Var.D0 == null || (fq3Var = gq3Var.i0[0]) == null || (lo3Var = fq3Var.d) == null) {
            return;
        }
        int i8 = lo3Var.h;
        if (i8 == 7 || i8 == 8) {
            vp7 vp7Var = gq3Var.getMessagesController().Q[i8 != 7 ? (char) 1 : (char) 0];
            if (vp7Var != null) {
                gq3Var.D0.k(vp7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (yxa.o() <= 0) {
            boolean z2 = g41.a;
        } else if (this.i4 && this.j4 == null) {
            h5(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(l8c.X5));
            O2();
            z5();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        gq3 gq3Var;
        yo3 yo3Var = this.K3;
        if (yo3Var == null || !yo3Var.c()) {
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
        if (!z && (gq3Var = this.c3) != null) {
            gq3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        yo3 yo3Var = this.K3;
        if (yo3Var == null || !yo3Var.c()) {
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
        np3 np3Var = this.G0;
        if ((np3Var != null && np3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        np3 np3Var2 = new np3(this, getParentActivity(), this, this.s2 != null ? 2 : !this.q2 ? 1 : 0, this.W0, this.b3, this.d3, new ew6(this));
        this.G0 = np3Var2;
        this.glassEngine.c(np3Var2);
        ((zp3) this.fragmentView).addView(this.G0, this.F0);
        np3 np3Var3 = this.G0;
        np3Var3.h0.Y = new pp3(this);
        np3Var3.o0.setOnItemClickListener(new mn3(this, b3));
        this.G0.t0.setOnItemClickListener(new mn3(this, b));
        this.G0.A0.setOnItemClickListener(new nn3(this, b3));
        this.G0.t0.setOnItemLongClickListener(new mn3(this, b2));
        this.G0.e0.setOnItemClickListener(new mn3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new io3(this));
        this.G0.setFilteredSearchViewDelegate(new mn3(this, (byte) 4));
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
        TLRPC.EncryptedChat b1;
        ValueAnimator valueAnimator;
        int i2;
        fq3[] fq3VarArr;
        float max;
        up3 up3Var;
        ag0 ag0Var;
        H2(j, view);
        boolean D = this.actionBar.D();
        ArrayList arrayList = this.N2;
        boolean z = true;
        char c = 1;
        if (!D) {
            if (this.v3) {
                o3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof sf7)) {
                    this.actionBar.setBackButtonDrawable(new ag0(false));
                }
            } else {
                o3(null);
            }
            cn.x1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(l8c.X5));
            this.actionBar.V(null, null);
            int i3 = this.i0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.D() && !this.actionBar.E(null))) {
                v3 = getMessagesController().X0(this.b3);
            } else if (S3(this.i0[0])) {
                vp7 z3 = z3(this.i0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && z3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (km3.B(j2) && (b1 = getMessagesController().b1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = b1.user_id;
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
                            fq3[] fq3VarArr2 = this.i0;
                            if (i5 >= fq3VarArr2.length) {
                                break;
                            }
                            fq3VarArr2[i5].d.L = true;
                            i5++;
                        }
                    }
                    int i6 = pq7.A5;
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
                    fq3VarArr = this.i0;
                    if (i2 < fq3VarArr.length) {
                        break;
                    }
                    fq3 fq3Var = fq3VarArr[i2];
                    if (fq3Var != null) {
                        fq3Var.a.P0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, cn.M((!this.O ? 81 : 0) + 48) + this.R);
                if (max != 0.0f) {
                    this.T = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.A3.addUpdateListener(new un3(this, max, (byte) 0));
                this.A3.addListener(new hp3(this, max, c == true ? 1 : 0));
                this.A3.setInterpolator(m93.f);
                this.A3.setDuration(200L);
                this.A3.start();
                up3Var = this.D0;
                if (up3Var != null) {
                    up3Var.c(l8c.pi, l8c.oi, l8c.ni, l8c.qi, l8c.q8);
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
                        if (!getMessagesController().J2(dialog2.id, false)) {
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
                fq3VarArr = this.i0;
                if (i2 < fq3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, cn.M((!this.O ? 81 : 0) + 48) + this.R);
            if (max != 0.0f) {
            }
            this.A3.addUpdateListener(new un3(this, max, (byte) 0));
            this.A3.addListener(new hp3(this, max, c == true ? 1 : 0));
            this.A3.setInterpolator(m93.f);
            this.A3.setDuration(200L);
            this.A3.start();
            up3Var = this.D0;
            if (up3Var != null) {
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
                fq3[] fq3VarArr = this.i0;
                if (i >= fq3VarArr.length) {
                    break;
                }
                fq3VarArr[i].d.getClass();
                i++;
            }
        }
        ws5 ws5Var = this.t0;
        if (ws5Var != null) {
            ws5Var.f(true);
        }
        ws5 ws5Var2 = this.u0;
        if (ws5Var2 != null) {
            ws5Var2.f(true);
        }
        w51.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new ip3(this, parentActivity);
            FrameLayout.LayoutParams d = mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
            zp3 zp3Var = (zp3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.B0 + 1;
            this.B0 = i2;
            zp3Var.addView(undoView, i2, d);
        }
    }

    public final void q4() {
        PasskeysActivity.m0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void q5(long j, View view) {
        int i = -this.Q3;
        this.Q3 = i;
        cn.E3(i, view, null);
        tz0.H.a();
        String r = j >= 0 ? uwc.r(pq7.v1(this.currentAccount).a2(Long.valueOf(j))) : "";
        (getMessagesController().R3() ? d61.b0(this).Q(R.raw.star_premium_2, 36, cn.W2(xo6.a0(null, null, 2131743206, r))) : d61.b0(this).K(R.raw.star_premium_2, cn.W2(xo6.a0(null, null, 2131743206, r)), xo6.M0(2131743205, null), new rn3(this, (byte) 3))).j();
    }

    public final void r3(final long j, final long j2, boolean z, final qkc qkcVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic g;
        if (R2(j)) {
            int i = this.W0;
            if (i == 11 || i == 12 || i == 13) {
                if (km3.D(j)) {
                    TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j));
                    if (!a2.mutual_contact) {
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    user = a2;
                    chat = null;
                } else {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
                    if (!hh2.N(N0) || !hh2.w(1, N0)) {
                        UndoView D32 = D3();
                        if (D32 != null) {
                            D32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    chat = N0;
                    user = null;
                }
                ef efVar = new ef(3, null, getParentActivity());
                TLMethod_messages_checkHistoryImportPeer tLMethod_messages_checkHistoryImportPeer = new TLMethod_messages_checkHistoryImportPeer();
                tLMethod_messages_checkHistoryImportPeer.peer = getMessagesController().m1(j);
                getConnectionsManager().sendRequest(tLMethod_messages_checkHistoryImportPeer, new do3(this, efVar, user, chat, j, tLMethod_messages_checkHistoryImportPeer));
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
                    arrayList.add(dt7.a(j, j2));
                    if (this.H2.t(this, arrayList, null, false, this.O2, this.P2, this.Q2, qkcVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                }
                Runnable ij2Var = new ij2((Object) this, j, (Object) new g60((Object) this, j, j2, (Object) qkcVar, (byte) 2), (byte) 22);
                if (j < 0) {
                    u5(getMessagesController().N0(Long.valueOf(-j)), ij2Var, null);
                    return;
                }
                TLRPC.User a22 = getMessagesController().a2(Long.valueOf(j));
                TLRPC.User a23 = getMessagesController().a2(Long.valueOf(this.L));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = xo6.a0(null, null, 2131754027, uwc.k(a22, true), uwc.k(a23, true));
                ef efVar2 = alertDialog$Builder.a;
                efVar2.V = a0;
                efVar2.X = TextUtils.concat(cn.W2(xo6.a0(null, null, 2131754028, uwc.k(a22, true), uwc.k(a23, true))));
                alertDialog$Builder.j(xo6.a0("Send", null, 2131745193, new Object[0]), new wq2(ij2Var, (byte) 24));
                alertDialog$Builder.g(xo6.a0("Cancel", null, 2131752532, new Object[0]), new vga((byte) 8));
                showDialog(efVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (km3.B(j)) {
                    TLRPC.User a24 = getMessagesController().a2(Long.valueOf(getMessagesController().b1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (a24 == null) {
                        return;
                    }
                    M0 = xo6.M0(2131745149, null);
                    b0 = xo6.b0(this.k2, uwc.r(a24));
                    M02 = xo6.M0(2131745193, null);
                } else if (!km3.D(j)) {
                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(-j));
                    if (N02 == null) {
                        return;
                    }
                    String str = N02.title;
                    if (j2 != 0 && (g = getMessagesController().m4.g(N02.id, j2)) != null) {
                        str = ((Object) str) + " " + g.title;
                    }
                    if (this.m2 != null) {
                        M0 = xo6.M0(2131754359, null);
                        b0 = xo6.b0(this.m2, str);
                        M02 = xo6.M0(2131754479, null);
                    } else {
                        M0 = xo6.M0(2131745149, null);
                        b0 = xo6.b0(this.l2, str);
                        M02 = xo6.M0(2131745193, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = xo6.M0(2131745149, null);
                    b0 = xo6.b0(this.l2, xo6.M0(2131745460, null));
                    M02 = xo6.M0(2131745193, null);
                } else {
                    TLRPC.User a25 = getMessagesController().a2(Long.valueOf(j));
                    if (a25 == null || this.k2 == null) {
                        return;
                    }
                    M0 = xo6.M0(2131745149, null);
                    b0 = xo6.b0(this.k2, uwc.r(a25));
                    M02 = xo6.M0(2131745193, null);
                }
                ef efVar3 = alertDialog$Builder2.a;
                efVar3.V = M0;
                efVar3.X = cn.W2(b0);
                alertDialog$Builder2.j(M02, new we() { // from class: eo3
                    @Override // we
                    public final void y(ef efVar4, int i2) {
                        gq3.this.r3(j, j2, false, qkcVar);
                    }
                });
                alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                if (showDialog(efVar3) == null) {
                    efVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void r4() {
        pq7.v1(this.currentAccount).A4(0L, "SETUP_PASSKEY");
        y5();
    }

    public final void r5(boolean z) {
        if (this.i0 == null || this.R3 == z) {
            return;
        }
        this.R3 = z;
        int i = 0;
        while (true) {
            fq3[] fq3VarArr = this.i0;
            if (i >= fq3VarArr.length) {
                return;
            }
            if (z) {
                fq3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.i0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.i0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void s3(Canvas canvas, int i) {
        hx5 hx5Var;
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
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (hx5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) hx5Var).o(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void s4() {
        pq7.v1(this.currentAccount).A4(0L, "PREMIUM_GRACE");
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
        np3 np3Var;
        boolean z6;
        y5d y5dVar;
        TLRPC.Chat chat;
        yo3 yo3Var;
        np3 np3Var2;
        np3 np3Var3;
        float f;
        vo3 vo3Var;
        np3 np3Var4;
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
                    np3Var = this.G0;
                    if (np3Var != null) {
                        np3Var.U0 = z5;
                    }
                    z6 = z5 || this.O;
                    this.x3 = z6;
                    if (z6) {
                        this.y3 = true;
                    }
                    y5dVar = this.e0;
                    if (y5dVar != null && np3Var != null && !z5 && this.d3 == 0) {
                        y5d m = np3Var.m(-2, false);
                        this.e0 = m;
                        this.d0.addView(m, 0, mgf.e(-1, -1, j38.D1));
                    } else if (this.d0 != null && z5 && this.d3 == 0) {
                        cn.F2(y5dVar);
                        this.e0 = null;
                    }
                    if (this.G0 != null) {
                        j3(false);
                        this.G0.setKeyboardHeight(((zp3) this.fragmentView).getKeyboardHeight());
                        np3 np3Var5 = this.G0;
                        np3Var5.G0.clear();
                        np3Var5.L();
                    }
                    chat = this.e3;
                    if (chat == null) {
                        nq4 nq4Var = new nq4(R.drawable.search_users_filled, 4, km3.t(chat));
                        nq4Var.f = this.e3;
                        I2(nq4Var);
                    } else if (this.b3 != 0 && ((yo3Var = this.K3) == null || !yo3Var.c())) {
                        I2(new nq4(R.drawable.chats_archive, 2131754103, null, 7));
                    }
                }
            }
            z5 = false;
            np3Var = this.G0;
            if (np3Var != null) {
            }
            if (z5) {
            }
            this.x3 = z6;
            if (z6) {
            }
            y5dVar = this.e0;
            if (y5dVar != null) {
            }
            if (this.d0 != null) {
                cn.F2(y5dVar);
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
        if (z7 && (np3Var4 = this.G0) != null && np3Var4.h0.M()) {
            cn.k3(getParentActivity(), this.classGuid);
        } else {
            cn.Z2(getParentActivity(), this.classGuid);
        }
        if (!z && (vo3Var = this.I0) != null && this.K0) {
            vo3Var.setVisibility(0);
        }
        Object[] objArr = yxa.o() == 0 || !ol6.e(32768);
        if (z7) {
            if (z) {
                np3 np3Var6 = this.G0;
                if (np3Var6 != null) {
                    np3Var6.setVisibility(0);
                    np3 np3Var7 = this.G0;
                    np3Var7.setPosition(0);
                    if (np3Var7.h0.b() > 0) {
                        np3Var7.i0.g1(0, 0);
                    }
                    di6 di6Var = np3Var7.n0;
                    if (di6Var != null) {
                        di6Var.g1(0, 0);
                    }
                    di6 di6Var2 = np3Var7.s0;
                    if (di6Var2 != null) {
                        di6Var2.g1(0, 0);
                    }
                    di6 di6Var3 = np3Var7.z0;
                    if (di6Var3 != null) {
                        di6Var3.g1(0, 0);
                    }
                    np3Var7.h.clear();
                }
                B5(true, null, null, false, false);
                y5d y5dVar2 = this.e0;
                if (y5dVar2 != null) {
                    y5dVar2.c(false, false);
                }
            } else {
                this.i0[0].a.setVisibility(0);
                this.i0[0].setVisibility(0);
            }
            c5(true, true);
            this.i0[0].a.setVerticalScrollBarEnabled(false);
            np3 np3Var8 = this.G0;
            if (np3Var8 != null) {
                n9c.h(l8c.X5, getResourceProvider(), np3Var8);
            }
            this.B1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            fq3 fq3Var = this.i0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(fq3Var, (Property<fq3, Float>) property, z ? 0.0f : 1.0f));
            fq3[] fq3VarArr = this.i0;
            if (objArr == true) {
                fq3VarArr[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(fq3VarArr[0], (Property<fq3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.i0[0], (Property<fq3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            yo3 yo3Var2 = this.K3;
            if (yo3Var2 != null) {
                yo3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.K3, (Property<yo3, Float>) property, z ? 0.0f : 1.0f));
            }
            np3 np3Var9 = this.G0;
            if (np3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(np3Var9, (Property<np3, Float>) property, z ? 1.0f : 0.0f));
                if (this.O) {
                    float M = cn.M(81.0f) + this.R + cn.M(48.0f);
                    np3 np3Var10 = this.G0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(np3Var10, this.M3, f, M));
                }
                np3 np3Var11 = this.G0;
                if (objArr == true) {
                    np3Var11.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(np3Var11, (Property<np3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.G0, (Property<np3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.k0 != null) {
                E5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new jn3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.B1.playTogether(arrayList2);
            this.B1.setDuration(z ? 200L : 180L);
            this.B1.setInterpolator(m93.g);
            if (!z) {
                this.B1.setStartDelay(20L);
            }
            this.B1.addListener(new ep3(this, z, b));
            this.u3.d();
            this.B1.start();
        } else {
            c5(false, true);
            fq3[] fq3VarArr2 = this.i0;
            if (z) {
                fq3VarArr2[0].a.i1();
            } else {
                cq3 cq3Var = fq3VarArr2[0].a;
                if (cq3Var.k1) {
                    cq3Var.k1 = false;
                    cq3Var.R0(false);
                }
            }
            this.i0[0].setAlpha(z ? 0.0f : 1.0f);
            fq3[] fq3VarArr3 = this.i0;
            if (objArr == true) {
                fq3VarArr3[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                fq3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.i0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            np3 np3Var12 = this.G0;
            if (np3Var12 != null) {
                np3Var12.setAlpha(z ? 1.0f : 0.0f);
                np3 np3Var13 = this.G0;
                if (objArr == true) {
                    np3Var13.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    np3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.G0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.G0.setVisibility(z ? 0 : 8);
            }
            tp3 tp3Var = this.b0;
            if (tp3Var != null) {
                tp3Var.setTranslationY(B3() + (z ? -cn.M(36.0f) : 0));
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
        if (i2 >= 0 && (np3Var3 = this.G0) != null) {
            np3Var3.setPosition(np3Var3.N(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (np3Var2 = this.G0) != null) {
            np3Var2.setPosition((np3Var2.w0 ? 1 : 0) + 5);
            I5(true);
        }
        i3();
        y5();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        vo3 vo3Var = this.I0;
        if (vo3Var != null) {
            if (!this.K0 || z) {
                vo3Var.setVisibility(8);
            } else {
                vo3Var.setVisibility(0);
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
        ap3 ap3Var;
        pn pnVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (ap3Var = this.Q0) != null && (ap3Var.getContentView() instanceof xja)) {
            p5b titleTextView = this.actionBar.getTitleTextView();
            xja xjaVar = (xja) this.Q0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                pnVar = this.I3;
            }
            pnVar = null;
            xjaVar.x(pnVar, titleTextView);
        }
        vo3 vo3Var = this.I0;
        if (vo3Var != null) {
            kp kpVar = vo3Var.a0;
            vo3Var.b0.a(i == 2131751728 ? cn.I2(xo6.M0(2131743557, null), true, cn.M(2.6666667f), cn.M(2.0f)) : null, true);
            if (str != null) {
                vo3Var.k0 = true;
                if (vo3Var.l0 != i) {
                    vo3Var.l0 = i;
                    kpVar.c(xo6.M0(i, str), !xo6.a0, true);
                }
            } else {
                vo3Var.k0 = false;
                vo3Var.l0 = 0;
                kpVar.c(vo3Var.j0, !xo6.a0, true);
            }
            vo3Var.a.a(vo3Var.k0, true);
            vo3Var.P0.C(kpVar);
        }
    }

    public final void t3(long j, boolean z) {
        if (this.i0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            fq3[] fq3VarArr = this.i0;
            if (i >= fq3VarArr.length) {
                return;
            }
            int childCount = fq3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.i0[i].a.getChildAt(i2);
                    if (childAt instanceof cm3) {
                        cm3 cm3Var = (cm3) childAt;
                        if (cm3Var.getDialogId() == j) {
                            cm3Var.a0(z, true);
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
        pq7.v1(this.currentAccount).A4(0L, tL_pendingSuggestion.suggestion);
        y5();
    }

    public final void t5() {
        int i;
        int i2;
        if (this.Q0 != null || yxa.v) {
            return;
        }
        if (!this.O || this.I0.g()) {
            oja[] ojaVarArr = new oja[1];
            TLRPC.User f = hwc.h(hwc.w0).f();
            p5b titleTextView = this.actionBar.getTitleTextView();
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
            zo3 zo3Var = new zo3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), ojaVarArr);
            if (f != null && km3.g(f.emoji_status) > 0) {
                zo3Var.setExpireDateHint(km3.g(f.emoji_status));
            }
            Long l = this.G3;
            if (l != null) {
                zo3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.I3.f[0];
                zo3Var.setSelected(drawable2 instanceof rn ? Long.valueOf(((rn) drawable2).h()) : null);
            }
            zo3Var.setSaveState(1);
            zo3Var.x(this.I3, titleTextView);
            ap3 ap3Var = new ap3(this, zo3Var);
            this.Q0 = ap3Var;
            ojaVarArr[0] = ap3Var;
            ap3Var.showAsDropDown(this.actionBar, cn.M(16.0f), i2, 48);
            ojaVarArr[0].a();
        }
    }

    public final /* synthetic */ void u4() {
        pq7.v1(this.currentAccount).A4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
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
    /* JADX WARN: Type inference failed for: r13v0, types: [gq3, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.L));
        boolean V = hh2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = xo6.a0(null, null, 2131754027, chat.title, uwc.k(a2, true));
        ef efVar = alertDialog$Builder.a;
        efVar.V = a02;
        SpannableStringBuilder W2 = cn.W2(xo6.a0(null, null, 2131754028, chat.title, uwc.k(a2, true)));
        Boolean bool = this.K.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().C2(chat, a2)) {
            charSequence = r10;
        }
        if (this.K.bot_admin_rights == null) {
            a0 = xo6.a0(null, null, 2131754030, uwc.k(a2, true), chat.title);
        } else {
            String k = uwc.k(a2, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.K.bot_admin_rights;
            int i = qt9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                dg9.o(1, V ? xo6.M0(2131751247, null) : xo6.M0(2131751246, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                dg9.o(1, xo6.M0(2131751235, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                dg9.o(1, xo6.M0(2131751242, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                dg9.o(1, xo6.M0(V ? 2131751244 : 2131751239, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                dg9.o(1, xo6.M0(2131751251, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                dg9.o(1, xo6.M0(2131751253, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                dg9.o(1, xo6.M0(2131751236, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                dg9.o(1, xo6.M0(2131751254, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                dg9.o(1, xo6.M0(2131751226, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                dg9.o(1, xo6.M0(2131744351, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                dg9.o(1, xo6.M0(2131748328, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((rt9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((rt9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = xo6.a0(null, null, 2131754029, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", cn.W2(a0));
        efVar.X = TextUtils.concat(W2, charSequence);
        alertDialog$Builder.j(xo6.a0("Send", null, 2131745193, new Object[0]), new qf(runnable, (byte) 7));
        alertDialog$Builder.g(xo6.a0("Cancel", null, 2131752532, new Object[0]), new qf(runnable2, (byte) 8));
        showDialog(efVar);
    }

    @Override // hg4
    public final void v0(float f, int i) {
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
        if (yxa.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = x57.e0(this.currentAccount).H;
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
                    ok4.I(this.currentAccount).a0(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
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
        pq7 v1 = pq7.v1(k5.a(i).a);
        mv6 mv6Var = v1.W;
        ArrayList arrayList2 = v1.N;
        ArrayList arrayList3 = v1.M;
        ArrayList arrayList4 = v1.L;
        ArrayList arrayList5 = v1.K;
        ArrayList arrayList6 = v1.P;
        ArrayList arrayList7 = v1.J;
        if (i2 == 0) {
            return (i3 == 0 && M3()) ? v1.w4 : v1.X0(i3);
        }
        if (i2 == 10 || i2 == 13) {
            return v1.I;
        }
        if (i2 == 2) {
            ArrayList arrayList8 = new ArrayList(arrayList4.size() + arrayList5.size() + arrayList7.size() + 2);
            if (arrayList5.size() > 0 && this.D2) {
                arrayList8.add(new bq3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.A2) {
                arrayList8.add(new bq3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.D2 && hh2.U(i, -dialog.id)) || (this.A2 && (hh2.m0(i, -dialog.id) || !hh2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new bq3(2));
                            r9 = false;
                        }
                        arrayList8.add(dialog);
                    }
                }
            }
            return arrayList8;
        }
        if (i2 == 3) {
            return v1.H;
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
            vp7 vp7Var = v1.Q[i2 != 7 ? 1 : 0];
            return vp7Var == null ? v1.X0(i3) : this.W0 == 3 ? vp7Var.l : vp7Var.k;
        }
        if (i2 == 9) {
            return v1.O;
        }
        if (i2 != 1 && i2 != 16 && i2 != 14) {
            if (i2 != 15) {
                return new ArrayList();
            }
            ArrayList arrayList9 = new ArrayList();
            TLRPC.User a2 = v1.a2(Long.valueOf(this.L));
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                ConcurrentHashMap concurrentHashMap = v1.d;
                int size2 = arrayList2.size();
                while (r8 < size2) {
                    Object obj = arrayList2.get(r8);
                    r8++;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) obj;
                    if (I4(getMessagesController().a2(Long.valueOf(dialog2.id)))) {
                        arrayList9.add(dialog2);
                    }
                }
                for (TLRPC.User user : concurrentHashMap.values()) {
                    if (user != null && !mv6Var.d(user.id) && I4(user)) {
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
                    ConcurrentHashMap concurrentHashMap2 = v1.b;
                    if (z3) {
                        arrayList3 = arrayList6;
                    }
                    int size3 = arrayList3.size();
                    while (r8 < size3) {
                        Object obj2 = arrayList3.get(r8);
                        r8++;
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) obj2;
                        if (H4(getMessagesController().N0(Long.valueOf(-dialog3.id)), a2)) {
                            arrayList9.add(dialog3);
                        }
                    }
                    for (TLRPC.Chat chat : concurrentHashMap2.values()) {
                        if (chat != null && !mv6Var.d(-chat.id) && H4(chat, a2)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (hh2.T(chat)) {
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
                TLRPC.User a22 = v1.a2(Long.valueOf(dialog4.id));
                if (a22 != null && !uwc.z(a22)) {
                    if (!r9) {
                        if (a22.bot) {
                            if (this.F2) {
                                if (uwc.D(a22)) {
                                }
                            }
                        } else if (this.E2) {
                            if (uwc.D(a22)) {
                            }
                        }
                        this.c4.add(dialog4);
                    } else if (!uwc.C(a22.id) && !pq7.N2(a22)) {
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
                TLRPC.Chat N0 = v1.N0(Long.valueOf(-dialog5.id));
                if (N0 != null && !hh2.V(N0)) {
                    if (r9) {
                        if (hh2.n0(N0)) {
                            this.c4.add(dialog5);
                        }
                    } else if (v1.x(dialog5)) {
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
                TLRPC.Chat N02 = v1.N0(Long.valueOf(-dialog6.id));
                if (N02 != null && !hh2.V(N02)) {
                    if (r9) {
                        if (hh2.n0(N02)) {
                            this.c4.add(dialog6);
                        }
                    } else if (v1.x(dialog6)) {
                        if (this.C2) {
                            if (!hh2.n0(N02)) {
                                this.c4.add(dialog6);
                            }
                        }
                        if (this.B2 && hh2.n0(N02)) {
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
                TLRPC.Chat N03 = v1.N0(Long.valueOf(-dialog7.id));
                if (r9) {
                    if (N03 instanceof TLRPC.TL_channel) {
                        this.c4.add(dialog7);
                    }
                } else if (v1.x(dialog7)) {
                    this.c4.add(dialog7);
                }
            }
        }
        pq7 messagesController = getMessagesController();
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
            g85.c1(false, im0Var);
            return;
        }
        c95 c95Var = new c95(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        c95Var.W0(true);
        showDialog(c95Var);
    }

    public final void v5(boolean z) {
        fq3[] fq3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            fq3VarArr = this.i0;
            if (i2 >= fq3VarArr.length) {
                break;
            }
            fq3VarArr[i2].a.I0();
            i2++;
        }
        char c = (!z || fq3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = fq3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().U0().size()) {
            return;
        }
        vp7 vp7Var = (vp7) getMessagesController().U0().get(this.i0[c].h);
        boolean d = vp7Var.d();
        fq3[] fq3VarArr2 = this.i0;
        if (d) {
            fq3 fq3Var = fq3VarArr2[c];
            fq3Var.s = this.W0;
            cq3 cq3Var = fq3Var.a;
            int i4 = cq3.F3;
            cq3Var.L1();
        } else {
            if (fq3VarArr2[c ^ 1].s == 7) {
                fq3VarArr2[c].s = 8;
            } else {
                fq3VarArr2[c].s = 7;
            }
            fq3VarArr2[c].a.setScrollEnabled(true);
            pq7 messagesController = getMessagesController();
            char c2 = this.i0[c].s == 8 ? (char) 1 : (char) 0;
            vp7[] vp7VarArr = messagesController.Q;
            vp7 vp7Var2 = vp7VarArr[c2];
            if (vp7Var2 != vp7Var) {
                vp7VarArr[c2] = vp7Var;
                int i5 = c2 ^ 1;
                if (vp7VarArr[i5] == vp7Var) {
                    vp7VarArr[i5] = null;
                }
                if (vp7VarArr[c2] != null) {
                    messagesController.m5(null);
                } else if (vp7Var2 != null) {
                    vp7Var2.k.clear();
                    vp7Var2.l.clear();
                }
            }
        }
        fq3[] fq3VarArr3 = this.i0;
        if (fq3VarArr3.length > 1) {
            fq3VarArr3[1].I = vp7Var.p;
        }
        fq3 fq3Var2 = fq3VarArr3[c];
        lo3 lo3Var = fq3Var2.d;
        lo3Var.h = fq3Var2.s;
        lo3Var.f();
        fq3 fq3Var3 = this.i0[c];
        ho3 ho3Var = fq3Var3.c;
        if (fq3Var3.s == 0 && F3() && this.i0[c].w == 2) {
            i = 1;
        }
        ho3Var.g1(i, (int) this.R);
        T2(this.i0[c]);
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            tp3 tp3Var = this.b0;
            fp0 fp0Var = this.b;
            tp3Var.setBlurredBackgroundVisibility(fp0Var.e);
            float a = y9f.a(fp0Var.e);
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
            SharedPreferences.Editor edit = pq7.v1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            j38.f(i).k(j38.p5, new Object[0]);
        }
        pq7.v1(this.currentAccount).A4(0L, "BIRTHDAY_CONTACTS_TODAY");
        y5();
        w51 G = d61.b0(this).G(R.raw.gift, 4, xo6.M0(2131753285, null));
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
        kea keaVar = this.d0;
        float measuredHeight = (keaVar == null || keaVar.getVisibility() == 8) ? 0.0f : this.d0.getMeasuredHeight();
        float M = this.O ? cn.M(81.0f) : 0.0f;
        boolean z = this.O;
        float f8 = this.R;
        float f9 = this.C1;
        if (z) {
            f = (measuredHeight * f9) + rl4.z(1.0f, f9, M, f8);
            f2 = this.C3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.C3;
        }
        float f10 = f + f2 + this.X;
        tp3 tp3Var = this.b0;
        float M2 = cn.M(4.0f) * ((tp3Var == null || tp3Var.getVisibility() != 0) ? 0.0f : this.b0.getAlpha());
        up3 up3Var = this.D0;
        if (up3Var != null) {
            up3Var.setTranslationY(f10 - M2);
            f4 = this.D0.getAlpha();
            f5 = (this.D0.getUnreadOnlyBannerHeight() + cn.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        jq3 jq3Var = this.O1;
        if (jq3Var != null) {
            jq3Var.setTranslationY(cn.V1(f3 - M2, (-cn.M(3.0f)) - (this.e0 == null ? cn.M(44.0f) : 0), this.b.e));
            f6 = this.O1.getMetadata().c.a;
            f7 = this.O1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        iq3 iq3Var = this.P1;
        if (iq3Var != null) {
            iq3Var.setTranslationY(f10 - M2);
            float Y1 = cn.Y1(Math.min(f6, f4), cn.M(7.0f), cn.M(50.0f));
            iq3 iq3Var2 = this.P1;
            float min = Math.min(cn.M(40.0f), (f7 + f5) - Y1);
            Matrix matrix = iq3Var2.b;
            if (iq3Var2.e != Y1 || iq3Var2.f != min) {
                iq3Var2.e = Y1;
                iq3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, Y1);
                LinearGradient linearGradient = iq3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                iq3Var2.invalidate();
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
            w51 I = d61.b0(this).I(R.raw.gift, xo6.M0(2131746419, null), xo6.M0(2131746418, null));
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
            ax2.v(null, 2131743325, d61.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = xo6.M0(2131746415, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131746416, null);
            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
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
        up3 up3Var;
        xo4 e;
        up3 up3Var2;
        xo4 e2;
        TLRPC.User a2;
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
                if (getMessagesController().y2(j2)) {
                    this.Z2++;
                }
                if (getMessagesController().s2(j2, 0L, null)) {
                    this.V2++;
                } else {
                    this.U2++;
                }
                if (z3) {
                    this.S2++;
                }
                if (this.b3 == 1 || dialog.folder_id == 1) {
                    this.Y2++;
                } else if (j2 != j && dialog.community_id == 0 && j2 != 777000 && !getMessagesController().J2(j2, false)) {
                    i5++;
                }
                if (dialog.community_id != 0) {
                    i3++;
                }
                if (!km3.D(j2) || j2 == j || j2 == 489000 || pq7.N2(getMessagesController().a2(Long.valueOf(j2)))) {
                    i7++;
                } else if (yz6.w("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.X2++;
                }
                if (km3.x(dialog)) {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j2));
                    if (getMessagesController().J2(dialog.id, true)) {
                        this.W2++;
                        int i8 = getMessagesController().y2;
                        int i9 = pq7.A5;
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
                        if (N0 == null || !N0.megagroup) {
                            this.W2++;
                        } else if (hh2.t0(N0)) {
                            this.W2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = km3.y(dialog.id);
                    if (y) {
                        getMessagesController().N0(Long.valueOf(-dialog.id));
                    }
                    if (km3.B(dialog.id)) {
                        TLRPC.EncryptedChat b1 = getMessagesController().b1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        a2 = b1 != null ? getMessagesController().a2(Long.valueOf(b1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        a2 = (y || !km3.D(dialog.id)) ? null : getMessagesController().a2(Long.valueOf(dialog.id));
                    }
                    if (a2 != null && a2.bot) {
                        int i10 = pq7.A5;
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
                    c8Var3.setText(xo6.M0(2131752011, null));
                } else {
                    c8Var3.setText(xo6.M0(2131752012, null));
                }
            } else {
                c8Var2.setVisibility(8);
            }
        }
        c8 c8Var4 = this.v1;
        if (c8Var4 != null && this.r1 != null) {
            if (this.Y2 != 0 && i3 == 0 && this.d3 == 0) {
                String M0 = xo6.M0(2131743361, null);
                this.v1.k(M0, R.drawable.msg_unarchive, null);
                this.r1.setIcon(R.drawable.msg_unarchive);
                this.r1.setContentDescription(M0);
                up3 up3Var3 = this.D0;
                if (up3Var3 == null || up3Var3.getVisibility() != 0) {
                    this.v1.setVisibility(0);
                    this.r1.setVisibility(8);
                } else {
                    this.r1.setVisibility(0);
                    this.v1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.d3 == 0) {
                String M02 = xo6.M0(2131754125, null);
                this.v1.k(M02, R.drawable.msg_archive, null);
                this.r1.setIcon(R.drawable.msg_archive);
                this.r1.setContentDescription(M02);
                up3 up3Var4 = this.D0;
                if (up3Var4 == null || up3Var4.getVisibility() != 0) {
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
                up3 up3Var5 = this.D0;
                if (up3Var5 == null || up3Var5.getVisibility() != 0) {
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
            up3 up3Var6 = this.D0;
            boolean z4 = up3Var6 == null || up3Var6.getVisibility() != 0 || ((e2 = (up3Var2 = this.D0).e()) != null && e2.a == up3Var2.P);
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
                        if (this.D0 != null && w3(z2) > 0.5f && (e = (up3Var = this.D0).e()) != null && e.a == up3Var.P) {
                            int i13 = zp4.v1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().L0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                vp7 vp7Var = (vp7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!zp4.z0(this, vp7Var, arrayList6, true, true).isEmpty() && !vp7Var.d()) {
                                    arrayList4.add(vp7Var);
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
                    this.q1.setContentDescription(xo6.M0(2131752088, null));
                } else {
                    r5 = 0;
                    t7Var.setIcon(R.drawable.msg_mute);
                    this.q1.setContentDescription(xo6.M0(2131752098, null));
                }
                c8Var = this.x1;
                if (c8Var != 0) {
                    if (this.S2 != 0) {
                        c8Var.k(xo6.M0(2131748317, r5), R.drawable.msg_markread, r5);
                        this.x1.setVisibility(0);
                    } else if (this.Z2 == 0 && i3 == 0) {
                        c8Var.k(xo6.M0(2131748316, r5), R.drawable.msg_markunread, r5);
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
                    this.p1.setContentDescription(xo6.M0(2131746798, null));
                    this.s1.setText(xo6.M0(2131751376, null));
                    return;
                } else {
                    t7Var2.setIcon(R.drawable.msg_unpin);
                    this.p1.setContentDescription(xo6.M0(2131743291, null));
                    this.s1.setText(xo6.M0(2131751375, null));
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

    @Override // rw6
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
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        if (b2 != null) {
            tL_birthday2 = b2.birthday;
            b2.flags2 |= 32;
            b2.birthday = tL_birthday;
        } else {
            tL_birthday2 = null;
        }
        getMessagesController().m2();
        getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new eq0((Object) this, (Object) b2, (Object) tL_birthday2, (byte) 21), 1024);
        pq7.v1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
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
        yo3 yo3Var;
        fp0 fp0Var;
        boolean z2;
        boolean z3;
        o9 o9Var;
        yo3 yo3Var2;
        i55 i55Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z4;
        duc ducVar;
        boolean z5;
        yo3 yo3Var3;
        long j;
        im0 b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.O1 == null || this.R1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        fr3 fr3Var = this.R1;
        final byte b2 = 0;
        String str = null;
        if (fr3Var != null) {
            try {
                ((vj9) ((le0) fr3Var.h.getImageReceiver().q0).K).N(null);
            } catch (Exception unused) {
            }
            fr3 fr3Var2 = this.R1;
            fr3Var2.setCompact(false);
            fr3Var2.a(hwc.w0, null);
            yg0 yg0Var = fr3Var2.h;
            yg0Var.setVisibility(8);
            yg0Var.c();
        }
        byte b3 = 20;
        byte b4 = 2;
        long j4 = 0;
        final byte b5 = 1;
        if (!isInPreviewMode()) {
            byte b6 = 12;
            if (getMessagesController().A2()) {
                this.R1.setOnClickListener(new ln3(this, b6));
                this.R1.c(xo6.M0(2131754696, null), xo6.M0(2131754697, null), false, true);
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("SETUP_PASSKEY")) {
                this.R1.setOnClickListener(new ln3(this, b3));
                this.R1.b(u24.q(xo6.M0(2131747192, null), this.R1.c, new rn3(this, b6)), xo6.M0(2131747193, null));
                this.R1.setOnCloseListener(new ln3(this, (byte) 25));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("PREMIUM_GRACE")) {
                this.R1.setOnClickListener(new ln3(this, (byte) 26));
                this.R1.b(u24.q(xo6.M0(2131749181, null), this.R1.c, new rn3(this, b6)), xo6.M0(2131749185, null));
                this.R1.setOnCloseListener(new ln3(this, (byte) 27));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().C3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().C3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                fi7.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable O5 = fi7.O5(u24.m(spannableStringBuilder, this.R1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.R1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                fi7.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.R1.b(O5, fi7.O5(u24.m(spannableStringBuilder2, this.R1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.R1.d.getPaint().getFontMetricsInt(), false));
                this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: bo3
                    public final /* synthetic */ gq3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        gq3 gq3Var = this.b;
                        switch (b7) {
                            case 0:
                                m31.u(gq3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                gq3Var.t4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
                this.R1.setOnCloseListener(new View.OnClickListener(this) { // from class: bo3
                    public final /* synthetic */ gq3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        gq3 gq3Var = this.b;
                        switch (b7) {
                            case 0:
                                m31.u(gq3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                gq3Var.t4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.b3 == 0 && this.d3 == 0 && pq7.v1(this.currentAccount).A3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    ygb v = ygb.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = km3.n(starsSubscription.peer);
                            if (n >= j6) {
                                if (getMessagesController().a2(Long.valueOf(n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += starsSubscription.pricing.amount;
                                i2++;
                                j4 = j6;
                            } else {
                                if (getMessagesController().N0(Long.valueOf(-n)) == null) {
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
                            ygb v2 = ygb.v(this.currentAccount, false);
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
                                    long n2 = km3.n(starsSubscription2.peer);
                                    if (j3 == j) {
                                        j3 = n2;
                                    }
                                    if (n2 >= j) {
                                        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(n2));
                                        if (a2 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(uwc.r(a2));
                                            j7 += starsSubscription2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    } else {
                                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-n2));
                                        if (N0 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(N0.title);
                                            j7 += starsSubscription2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    }
                                }
                                sb = sb2;
                                j2 = j7;
                            }
                            final String sb3 = sb.toString();
                            this.R1.setOnClickListener(new View.OnClickListener() { // from class: co3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    gq3 gq3Var = gq3.this;
                                    new sib(gq3Var.getParentActivity(), gq3Var.getResourceProvider(), j2, 2, sb3, new gn3(gq3Var, (byte) 21), j3).show();
                                }
                            });
                            fr3 fr3Var3 = this.R1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            fr3Var3.b(djb.j1(false, xo6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), xo6.M0(2131744439, null));
                            this.R1.setOnCloseListener(new ln3(this, (byte) 13));
                        }
                        if (this.b3 != 0 && this.d3 == j && !getMessagesController().S3() && (b = km0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().B3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            im0 b7 = km0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b7.c;
                            this.R1.setOnClickListener(new yk3(this, b7, (byte) 6));
                            this.R1.a(this.currentAccount, arrayList3);
                            this.R1.b(u24.q(cn.R2(arrayList3.size() == 1 ? xo6.a0(null, null, 2131753660, uwc.l((TLRPC.User) arrayList3.get(0))) : xo6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), l8c.C6, 2, null, null), this.R1.c, new rn3(this, b6)), xo6.a0(null, null, arrayList3.size() == 1 ? 2131753661 : 2131753664, new Object[0]));
                            this.R1.setOnCloseListener(new ln3(this, (byte) 14));
                            ygb.v(this.currentAccount, false).U();
                        } else if (this.b3 != 0 && this.d3 == j && pq7.v1(this.currentAccount).A3.contains("BIRTHDAY_SETUP") && getMessagesController().b2(getUserConfig().e()) != null && getMessagesController().b2(getUserConfig().e()).birthday == null) {
                            j03.r(this.currentAccount).D(false);
                            this.R1.setOnClickListener(new ln3(this, (byte) 15));
                            this.R1.b(u24.q(xo6.M0(2131753666, null), this.R1.c, new rn3(this, b6)), xo6.a0(null, null, 2131753667, new Object[0]));
                            this.R1.setOnCloseListener(new ln3(this, (byte) 16));
                        } else if (!((pq7.v1(this.currentAccount).R3() && this.b3 == 0 && this.d3 == j) ? pq7.v1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.R1.setOnClickListener(new q30((byte) 3));
                            this.R1.b(u24.m(cn.R2(xo6.M0(2131749359, null), l8c.C6, 2, null, null), null, false, null, 0), xo6.a0(null, null, 2131753286, new Object[0]));
                            this.R1.setOnCloseListener(new ln3(this, (byte) 17));
                        } else if (!pq7.v1(this.currentAccount).R3() && this.b3 == 0 && this.d3 == j && pq7.v1(this.currentAccount).A3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && x57.e0(this.currentAccount).j0(false) != null) {
                            this.R1.setOnClickListener(new ln3(this, (byte) 18));
                            this.R1.b(cn.R2(xo6.a0(null, null, 2131745622, x57.e0(this.currentAccount).j0(false)), l8c.C6, 2, null, null), xo6.M0(2131745623, null));
                        } else if (pq7.v1(this.currentAccount).R3() || this.b3 != 0 || this.d3 != j || ((!(pq7.v1(this.currentAccount).A3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!pq7.v1(this.currentAccount).A3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!hwc.h(this.currentAccount).p() ? x57.e0(this.currentAccount).j0(false) == null : g41.b() || x57.e0(this.currentAccount).j0(true) == null))) {
                            if (this.T1 != null && this.U1 != null) {
                                if (r0.longValue() / this.U1.longValue() < 0.3f) {
                                    pq7.f1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > pq7.f1().getLong("cache_hint_showafter", j)) {
                                    this.R1.setOnClickListener(new ln3(this, (byte) 22));
                                    this.R1.b(cn.R2(xo6.a0(null, null, 2131751971, cn.j0(this.T1.longValue(), false, false)), l8c.C6, 2, null, null), xo6.M0(2131751972, null));
                                }
                            }
                            if (this.b3 == 0 && this.d3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && pq7.v1(this.currentAccount).A3.contains("USERPIC_SETUP"))) {
                                this.R1.setOnClickListener(new ln3(this, (byte) 23));
                                this.R1.h.setVisibility(0);
                                le0 le0Var = new le0((h8c) null);
                                le0Var.setBounds(0, 0, cn.M(36.0f), cn.M(36.0f));
                                long e = getUserConfig().e();
                                le0Var.A = true;
                                le0Var.b = true;
                                le0Var.c = false;
                                int i5 = l8c.j8[le0.d(e)];
                                h8c h8cVar = le0Var.z;
                                le0Var.d = l8c.u0(i5, h8cVar);
                                le0Var.e = l8c.u0(l8c.k8[le0.d(e)], h8cVar);
                                le0Var.n = (byte) 0;
                                le0Var.m = false;
                                le0.a("", "", "", le0Var.q);
                                le0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.R1.h.setImageDrawable(le0Var);
                                this.R1.b(u24.q(xo6.M0(2131748940, null), this.R1.c, new rn3(this, b6)), xo6.M0(2131748939, null));
                                this.R1.setOnCloseListener(new ln3(this, (byte) 24));
                            } else if (this.b3 == 0 && this.d3 == 0 && a.a != null) {
                                for (String str2 : pq7.v1(this.currentAccount).A3) {
                                    a.a.getClass();
                                }
                            }
                        } else {
                            this.F3 = pq7.v1(this.currentAccount).A3.contains("PREMIUM_UPGRADE");
                            this.R1.setOnClickListener(new ln3(this, (byte) 21));
                            this.R1.b(cn.R2(xo6.a0(null, null, this.F3 ? 2131745493 : 2131743252, x57.e0(this.currentAccount).j0(false)), l8c.C6, 2, null, null), xo6.M0(this.F3 ? 2131743255 : 2131745494, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TLMethod_payments_getStarsSubscriptions tLMethod_payments_getStarsSubscriptions = new TLMethod_payments_getStarsSubscriptions();
                        tLMethod_payments_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tLMethod_payments_getStarsSubscriptions.missing_balance = true;
                        tLMethod_payments_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tLMethod_payments_getStarsSubscriptions, new cgb(v, b4));
                    }
                }
                j = 0;
                if (this.b3 != 0) {
                }
                if (this.b3 != 0) {
                }
                if (!((pq7.v1(this.currentAccount).R3() && this.b3 == 0 && this.d3 == j) ? pq7.v1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            yo3Var = this.K3;
            fp0Var = this.b;
            if ((yo3Var != null && yo3Var.c()) || fp0Var.f) {
                z = false;
            }
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null && this.O1 != null) {
                z4 = isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0 && !getMessagesController().U1().b.isEmpty() && ((yo3Var3 = this.K3) == null || !yo3Var3.c()) && !fp0Var.f;
                if (z4) {
                    if (this.S1 == null) {
                        duc ducVar2 = new duc(getParentActivity());
                        this.S1 = ducVar2;
                        this.O1.addView(ducVar2);
                    }
                    duc ducVar3 = this.S1;
                    int i6 = this.currentAccount;
                    TextView textView = ducVar3.c;
                    TextView textView2 = ducVar3.b;
                    ArrayList arrayList4 = pq7.v1(i6).U1().b;
                    cuc cucVar = ducVar3.d;
                    cucVar.setText(xo6.M0(2131743356, null));
                    cucVar.a(false, false);
                    cuc cucVar2 = ducVar3.e;
                    cucVar2.setText(xo6.M0(2131743346, null));
                    cucVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            ztc ztcVar = (ztc) arrayList4.get(0);
                            boolean z6 = ztcVar.a;
                            String str3 = ztcVar.f;
                            textView2.setText(xo6.M0(z6 ? 2131743336 : 2131743337, null));
                            String valueOf = String.valueOf(ztcVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = y50.i(valueOf, str3);
                            if (ztcVar.a) {
                                textView.setText(xo6.a0(null, null, 2131743338, "@" + km3.s(ztcVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(xo6.a0(null, null, 2131743339, i7));
                                z5 = false;
                            }
                            cucVar.setOnClickListener(new yo1(this, z5, i6, arrayList4));
                            cucVar2.setOnClickListener(new wf((Object) ducVar3, i6, (Object) arrayList4, (byte) 20));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(xo6.M0(2131743337, null));
                            String str4 = ((ztc) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((ztc) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(xo6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(xo6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    cucVar.setOnClickListener(new yo1(this, z5, i6, arrayList4));
                    cucVar2.setOnClickListener(new wf((Object) ducVar3, i6, (Object) arrayList4, (byte) 20));
                }
                ducVar = this.S1;
                if (ducVar != null) {
                    this.O1.j(ducVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.O1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0) {
                m55 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().d4;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        TLMethod_payments_getStarGiftActiveAuctions tLMethod_payments_getStarGiftActiveAuctions = new TLMethod_payments_getStarGiftActiveAuctions();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            j55 j55Var = (j55) longSparseArray.valueAt(i9);
                            i55 i55Var2 = j55Var.b;
                            if (i55Var2 != null && !i55Var2.f() && (tL_starGiftAuctionState = (i55Var = j55Var.b).f) != null && (i = i55Var.e.bid_date) > 0) {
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
                            j9 = x57.s(x57.s(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        tLMethod_payments_getStarGiftActiveAuctions.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftActiveAuctions, new oc(0 == true ? 1 : 0), new o35((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((yo3Var2 = this.K3) == null || !yo3Var2.c()) && !fp0Var.f)) {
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
        yo3Var = this.K3;
        fp0Var = this.b;
        if (yo3Var != null) {
            z = false;
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                ducVar = this.S1;
                if (ducVar != null) {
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

    public final vp7 z3(fq3 fq3Var) {
        if (fq3Var == null) {
            return null;
        }
        int i = fq3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().Q[fq3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void z4() {
        pq7.v1(this.currentAccount).A4(0L, "BIRTHDAY_SETUP");
        y5();
        w51 K = d61.b0(this).K(R.raw.chats_infotip, xo6.M0(2131753668, null), xo6.M0(2131745048, null), new gn3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void z5() {
        bea beaVar;
        cq3 cq3Var;
        try {
            oo3 oo3Var = this.G1;
            if (oo3Var != null && oo3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(l8c.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(l8c.s8));
            }
            up3 up3Var = this.D0;
            int i = 0;
            if (up3Var != null && (up3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                ((GradientDrawable) this.D0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.D() ? l8c.pi : l8c.E8));
                this.D0.invalidate();
            }
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.P(getThemedColor(l8c.K8), false);
                    this.actionBar.P(getThemedColor(l8c.L8), true);
                }
                if (this.actionBar.D()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(l8c.X5));
                }
                F5();
            }
            if (this.i0 != null) {
                while (true) {
                    fq3[] fq3VarArr = this.i0;
                    if (i >= fq3VarArr.length) {
                        break;
                    }
                    fq3 fq3Var = fq3VarArr[i];
                    if (fq3Var != null && (cq3Var = fq3Var.a) != null) {
                        cq3Var.setGlowColor(getThemedColor(l8c.X5));
                    }
                    i++;
                }
            }
            np3 np3Var = this.G0;
            if (np3Var != null && (beaVar = np3Var.e0) != null) {
                beaVar.setGlowColor(getThemedColor(l8c.X5));
            }
            qo3 qo3Var = this.H1;
            if (qo3Var != null) {
                qo3Var.setScrimViewBackgroundColor(getThemedColor(l8c.X5));
            }
            ws5 ws5Var = this.t0;
            if (ws5Var != null) {
                ws5Var.i(getThemedColor(l8c.oj));
            }
            ws5 ws5Var2 = this.u0;
            if (ws5Var2 != null) {
                ws5Var2.i(getThemedColor(l8c.oj));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // rw6
    public final void K() {
    }
}
