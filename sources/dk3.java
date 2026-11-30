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
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class dk3 extends e implements ap7, am4, b94, jk6 {
    public static boolean E4;
    public static final boolean[] F4 = new boolean[4];
    public static final hg3 G4 = new hg3((byte) 1);
    public static float H4;
    public rj3 A0;
    public ga2 A1;
    public boolean A2;
    public float A3;
    public final RectF A4;
    public boolean B0;
    public FrameLayout B1;
    public boolean B2;
    public boolean B3;
    public final RectF B4;
    public int C0;
    public FrameLayout C1;
    public boolean C2;
    public boolean C3;
    public int C4;
    public kj3 D0;
    public ki3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public kla E0;
    public mi3 E1;
    public xj3 E2;
    public Drawable E3;
    public boolean F;
    public ri3 F0;
    public r7 F1;
    public ArrayList F2;
    public tl F3;
    public boolean G;
    public ek3 G0;
    public final TextPaint G1;
    public String G2;
    public ym G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public ii3 H1;
    public CharSequence H2;
    public ui3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public fha I2;
    public final ji3 I3;
    public ValueAnimator J;
    public float J0;
    public ii3 J1;
    public fe3 J2;
    public final ji3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public jj3 K3;
    public boolean L;
    public sb L0;
    public gk3 L1;
    public boolean L2;
    public hba L3;
    public boolean M;
    public gv5 M0;
    public fk3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public wi3 N0;
    public l9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public dl3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public obc P1;
    public int P2;
    public final hba P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final lh3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public to2 S1;
    public int S2;
    public boolean S3;
    public w21 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final lh3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public hd V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public ow7 X0;
    public boolean X1;
    public boolean X2;
    public m93 X3;
    public qj3 Y;
    public xf3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public cz9 Z;
    public xf3 Z0;
    public TLObject Z1;
    public dk3 Z2;
    public ArrayList Z3;
    public final byte a;
    public oy9 a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final fm0 b;
    public llc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final fm0 c;
    public oi4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final fm0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public de0 d3;
    public float d4;
    public final fm0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public rb0 e3;
    public boolean e4;
    public final fm0 f;
    public ck3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public r7 g0;
    public gd0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final fm0 h;
    public r7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public yo5 h4;
    public yq3 i0;
    public ImageView i1;
    public String i2;
    public AnimatorSet i3;
    public TLRPC.FileLocation i4;
    public boolean j0;
    public NumberTextView j1;
    public String j2;
    public boolean j3;
    public TLRPC.FileLocation j4;
    public r7 k0;
    public final ArrayList k1;
    public boolean k2;
    public boolean k3;
    public w21 k4;
    public r7 l0;
    public r7 l1;
    public boolean l2;
    public float l3;
    public int l4;
    public r7 m0;
    public r7 m1;
    public boolean m2;
    public boolean m3;
    public int m4;
    public final fm0 n;
    public r7 n0;
    public r7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public iz8 o0;
    public r7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public a8 p0;
    public a8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public jh5 q0;
    public a8 q1;
    public String q2;
    public w21 q3;
    public final dr3 q4;
    public final fm0 r;
    public jh5 r0;
    public a8 r1;
    public final qg7 r2;
    public final on r3;
    public final o05 r4;
    public final fm0 s;
    public boolean s0;
    public a8 s1;
    public boolean s2;
    public boolean s3;
    public final o05 s4;
    public boolean t0;
    public a8 t1;
    public boolean t2;
    public boolean t3;
    public final l05 t4;
    public wq4 u0;
    public a8 u1;
    public boolean u2;
    public boolean u3;
    public final ll0 u4;
    public wq4 v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final ll0 v4;
    public final s5d w;
    public d51 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final ll0 w4;
    public boolean x;
    public mz1 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final ll0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public th3 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final ArrayList z4;

    public dk3(Bundle bundle) {
        super(bundle);
        ll0 ll0Var;
        ll0 ll0Var2;
        ll0 ll0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        t43 t43Var = t43.h;
        this.b = new fm0(1, this, t43Var, 350L, false);
        this.c = new fm0(2, this, t43Var, 350L, false);
        this.d = new fm0(3, this, t43Var, 350L, false);
        this.e = new fm0(4, this, t43Var, 350L, false);
        this.f = new fm0(5, this, t43Var, 350L, false);
        this.h = new fm0(6, this, t43Var, 350L, false);
        this.n = new fm0(7, this, t43Var, 350L, false);
        this.r = new fm0(8, this, t43Var, 350L, false);
        this.s = new fm0(9, this, t43Var, 350L, false);
        this.w = new s5d(new lh3(this, (byte) 7));
        this.y = -1;
        this.G = true;
        this.L = false;
        this.M = false;
        this.N = false;
        this.R = true;
        this.d0 = 1.0f;
        this.z0 = new UndoView[2];
        this.c1 = new ArrayList();
        this.h1 = new Paint();
        this.k1 = new ArrayList();
        new Paint(1);
        this.G1 = new TextPaint(1);
        this.W1 = true;
        this.e2 = true;
        this.k2 = true;
        this.r2 = new qg7();
        this.K2 = new ArrayList();
        this.L2 = true;
        this.r3 = new on(null);
        this.I3 = new ji3(this, (byte) 0);
        this.J3 = new ji3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = ab4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        bv3 bv3Var = new bv3((byte) 21);
        HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(i2));
        xd xdVar = new xd(i2, (byte) 5);
        hba hbaVar = new hba();
        hbaVar.d = new LinkedHashMap();
        hbaVar.a = bv3Var;
        hbaVar.b = hashSet;
        hbaVar.c = xdVar;
        this.P3 = hbaVar;
        this.Q3 = new lh3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new lh3(this, (byte) 9);
        this.U3 = -1;
        this.d4 = 1.0f;
        ArrayList arrayList = new ArrayList();
        this.z4 = arrayList;
        RectF rectF = new RectF();
        this.A4 = rectF;
        RectF rectF2 = new RectF();
        this.B4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        l05 d = this.glassEngine.d(new gh3(this, (byte) 10));
        this.t4 = d;
        if (i >= 31) {
            dr3 dr3Var = new dr3(false);
            this.q4 = dr3Var;
            o05 o05Var = new o05(d);
            this.s4 = o05Var;
            o05Var.f = d;
            o05Var.d = dr3Var;
            o05Var.e = -2;
            o05 o05Var2 = new o05(null);
            this.r4 = o05Var2;
            o05Var2.f = d;
            o05Var2.d = dr3Var;
            o05Var2.e = -3;
            ll0Var2 = new ll0(o05Var, o05Var, o05Var);
            this.w4 = ll0Var2;
            ll0Var2.k = true;
            int M = l96.e(262144) ? gl.M(8.0f) : gl.M(48.0f);
            ll0Var2.d = M;
            ll0Var2.e = M;
            ll0Var = new ll0(o05Var2, o05Var2, o05Var2);
            this.u4 = ll0Var;
            ll0Var.k = true;
            int M2 = gl.M(48.0f);
            ll0Var.d = M2;
            ll0Var.e = M2;
            ll0Var3 = new ll0(o05Var2, o05Var2, o05Var2);
            this.v4 = ll0Var3;
        } else {
            this.q4 = null;
            this.r4 = null;
            this.s4 = null;
            ll0Var = new ll0(d, d, d);
            this.u4 = ll0Var;
            ll0Var2 = new ll0(d, d, d);
            this.w4 = ll0Var2;
            ll0Var3 = new ll0(d, d, d);
            this.v4 = ll0Var3;
        }
        ll0 ll0Var4 = new ll0(d, d, d);
        this.x4 = ll0Var4;
        sz4 sz4Var = this.glassEngine;
        ll0Var2.j = sz4Var;
        ll0Var.j = sz4Var;
        ll0Var3.j = sz4Var;
        ll0Var4.j = sz4Var;
    }

    public static void B3(cv1 cv1Var, y57 y57Var) {
        if (y57Var == null || !y57Var.r2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(y57Var.z) ? y57Var.z : y57Var.v;
            CharSequence w1 = gl.w1(charSequence, y57Var.a2, null);
            if (w1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) w1;
                fp4[] fp4VarArr = (fp4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fp4.class);
                if (fp4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(fp4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(fp4VarArr[0]);
                    for (int i = 1; i < fp4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(fp4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(fp4VarArr[i]);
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
                    cv1Var.Kb(y57Var.L1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public static xf3 m3(ck3 ck3Var) {
        zj3 zj3Var = ck3Var.a;
        for (int i = 0; i < zj3Var.getChildCount(); i++) {
            View childAt = zj3Var.getChildAt(i);
            if (childAt instanceof xf3) {
                xf3 xf3Var = (xf3) childAt;
                if (xf3Var.X()) {
                    return xf3Var;
                }
            }
        }
        return null;
    }

    public static void w4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = F4;
        if (zArr[i]) {
            return;
        }
        ce7 s1 = ce7.s1(i);
        byte b = 1;
        if (s1.k2 == 0 && !s1.getUserConfig().T) {
            SharedPreferences sharedPreferences = ce7.s1(s1.currentAccount).X3;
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
            s1.k2 = 4;
            for (int i2 = 0; i2 < 3; i2++) {
                TL_account.getNotifySettings getnotifysettings = new TL_account.getNotifySettings();
                if (i2 == 0) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyChats();
                } else if (i2 == 1) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
                } else {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                }
                s1.getConnectionsManager().sendRequest(getnotifysettings, new i97(s1, i2, b));
            }
            s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new o87(s1, (byte) 7));
        }
        if (!s1.getUserConfig().U && !s1.l2) {
            s1.l2 = true;
            s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new o87(s1, (byte) 13));
        }
        s1.d3(0, 0, 100, true, null);
        if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.u3)) {
            TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
            tL_help_getRecentMeUrls.referer = s1.u3;
            s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new o87(s1, (byte) 5));
        }
        s1.o3(0, pdc.h(i).f(), false);
        uv2.r(i).f();
        ot6.d0(i).w(false);
        gl.e3(new ih3(k5Var, b), 200L);
        Iterator it = s1.z3.iterator();
        while (it.hasNext()) {
            ot6.d0(i).e1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    @Override // jk6
    public final o05 A() {
        return this.s4;
    }

    public final void A2(mi4 mi4Var) {
        kj3 kj3Var;
        if (!this.s3 || (kj3Var = this.D0) == null) {
            return;
        }
        ArrayList arrayList = kj3Var.D0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (mi4Var.b((mi4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(mi4Var);
        qj3 qj3Var = this.Y;
        qj3Var.H.add(mi4Var);
        qj3Var.K = r1.size() - 1;
        qj3Var.f();
        this.Y.r.getText().clear();
        s5(true, null, null, false, true);
    }

    public final void A3(boolean z) {
        if (this.H3.c()) {
            z = true;
        }
        if (z && this.d2) {
            return;
        }
        this.a4 = z;
        u5(true);
        if (z) {
            jh5 jh5Var = this.q0;
            if (jh5Var != null) {
                jh5Var.f(true);
            }
            jh5 jh5Var2 = this.r0;
            if (jh5Var2 != null) {
                jh5Var2.f(true);
            }
        }
    }

    public final void A4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        nx0 i = km8.i(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().M != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, kha.m1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? sc6.M0(2131748428, null) : null, sc6.M0(kha.m1 ? 2131746965 : 2131749070, null)};
        r20 r20Var = new r20(this, b);
        i.M = charSequenceArr;
        i.N = iArr;
        i.L = r20Var;
        showDialog(i);
    }

    public final void A5(TLRPC.User user, boolean z) {
        tl tlVar;
        ri3 ri3Var = this.F0;
        tl tlVar2 = null;
        if (ri3Var != null && (tlVar = ri3Var.b0) != null && ri3Var.r0 != null) {
            Long i = cec.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                tlVar.j(i.longValue(), z);
                tlVar.m(z2, z);
            } else {
                if (user != null) {
                    ce7.s1(ri3Var.f);
                    if (ce7.F2(user)) {
                        if (ri3Var.O0 == null) {
                            ri3Var.O0 = ri3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            ri3Var.O0 = new rg3(gl.M(18.0f), gl.M(18.0f), ri3Var.O0);
                        }
                        Drawable drawable = ri3Var.O0;
                        int i2 = pqb.qi;
                        dk3 dk3Var = ri3Var.f0;
                        nrb.x(ri3Var, drawable, i2, dk3Var != null ? dk3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        tlVar.g(ri3Var.O0, z);
                        tlVar.m(false, z);
                    }
                }
                tlVar.g(null, z);
                tlVar.m(false, z);
            }
            tlVar.k(Integer.valueOf(ri3Var.f(pqb.qi)));
            ri3Var.a0.invalidate();
        }
        if (this.F3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = cec.i(user);
        this.D3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.F3.j(i3.longValue(), z);
            this.F3.m(z3, z);
            if (z3) {
                this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new fh3(this, (byte) 1));
            y3a.s(this.currentAccount);
        } else {
            if (user != null) {
                ce7.s1(this.currentAccount);
                if (ce7.F2(user)) {
                    if (this.M3 == null) {
                        this.M3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.M3 = new hj3(gl.M(18.0f), gl.M(18.0f), this.M3);
                    }
                    Drawable drawable2 = this.M3;
                    int themedColor = getThemedColor(pqb.qi);
                    this.D4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.F3.g(this.M3, z);
                    this.F3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new fh3(this, (byte) 2));
                    y3a.s(this.currentAccount);
                }
            }
            this.F3.g(null, z);
            this.F3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        tl tlVar3 = this.F3;
        int i4 = pqb.qi;
        tlVar3.k(Integer.valueOf(getThemedColor(i4)));
        ym ymVar = this.G3;
        if (ymVar != null) {
            ymVar.setColor(getThemedColor(i4));
        }
        wi3 wi3Var = this.N0;
        if (wi3Var == null || !(wi3Var.getContentView() instanceof y3a)) {
            return;
        }
        qoa titleTextView = this.actionBar.getTitleTextView();
        y3a y3aVar = (y3a) this.N0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            tl tlVar4 = this.F3;
            if (rightDrawable == tlVar4) {
                tlVar2 = tlVar4;
            }
        }
        y3aVar.y(tlVar2, titleTextView);
    }

    public final void B2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && nq7.F0(parentActivity)) {
                if (z) {
                    showDialog(new nq7(parentActivity, !kye.a(), new mh3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    hd hdVar = ij.v(parentActivity, new zg3(this, b)).a;
                    this.V1 = hdVar;
                    showDialog(hdVar);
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
            } else if ((i <= 28 || g11.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (!arrayList.isEmpty()) {
                try {
                    parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
                } catch (Exception unused) {
                }
            } else if (this.B0) {
                this.B0 = false;
                d5();
            }
        }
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
    public final void B4(View view, int i, k99 k99Var) {
        k99 k99Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        y57 y57Var;
        long j2;
        long j3;
        sz9 sz9Var;
        ui3 ui3Var;
        long j4;
        long j5;
        int i5;
        y57 y57Var2;
        long E;
        long j6;
        long j7;
        TLRPC.Chat M0;
        boolean z2;
        int i6;
        boolean z3;
        kj3 kj3Var;
        int i7;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i8;
        if (getParentActivity() != null) {
            boolean z4 = k99Var instanceof pk3;
            if (z4) {
                pk3 pk3Var = (pk3) k99Var;
                int i9 = pk3Var.h;
                if (i9 == 7 || i9 == 8) {
                    id7 id7Var = getMessagesController().N[i9 == 7 ? (char) 0 : (char) 1];
                    if (id7Var != null) {
                        i7 = id7Var.a;
                        J = pk3Var.J(i);
                        if (this.E2 == null && pk3Var.n && k99Var.d(i) == 21) {
                            this.E2.s(this);
                            return;
                        }
                        if (J instanceof TLRPC.User) {
                            if (J instanceof TLRPC.Chat) {
                                j9 = ((TLRPC.Chat) J).id;
                            } else if (J instanceof TLRPC.Dialog) {
                                TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                                i8 = dialog.folder_id;
                                if (dialog instanceof TLRPC.TL_dialogFolder) {
                                    if (this.actionBar.A(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new dk3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.A(null)) {
                                    g5(j8, view);
                                    return;
                                }
                                k99Var2 = k99Var;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                y57Var = null;
                                i4 = i7;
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
                                        showDialog(new i7b(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                k99Var2 = k99Var;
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
                                    showDialog(new kx5(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (fd2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new kx5(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i8 = 0;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                y57Var = null;
                                i4 = i7;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        k99Var2 = k99Var;
                        i8 = 0;
                        i2 = i8;
                        z = false;
                        i3 = 0;
                        y57Var = null;
                        i4 = i7;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i7 = 0;
                J = pk3Var.J(i);
                if (this.E2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                k99Var2 = k99Var;
                i8 = 0;
                i2 = i8;
                z = false;
                i3 = 0;
                y57Var = null;
                i4 = i7;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                k99Var2 = k99Var;
                kj3 kj3Var2 = this.D0;
                if (kj3Var2 == null || k99Var2 != (sz9Var = kj3Var2.e0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    y57Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = sz9Var.I(i);
                    z = this.D0.e0.N(i);
                    if (I instanceof TLRPC.User) {
                        TLRPC.User user = (TLRPC.User) I;
                        E = user.id;
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = user;
                        }
                    } else if (I instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) I;
                        E = -chat2.id;
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = chat2;
                        }
                    } else if (I instanceof TLRPC.EncryptedChat) {
                        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) I;
                        E = fg3.E(encryptedChat.id);
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = encryptedChat;
                        }
                    } else {
                        if (I instanceof y57) {
                            y57Var2 = (y57) I;
                            long B0 = y57.B0(y57Var2.k);
                            int e1 = y57Var2.e1();
                            j = 0;
                            j5 = fd2.c0(getMessagesController().M0(Long.valueOf(-B0))) ? y57.b2(y57Var2.K1, y57Var2.k, true, false) : 0L;
                            kj3 kj3Var3 = this.D0;
                            if (kj3Var3 != null) {
                                sz9 sz9Var2 = kj3Var3.e0;
                                sz9Var2.k0.a(sz9Var2.a0);
                            }
                            i5 = e1;
                            j4 = B0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                kj3 kj3Var4 = this.D0;
                                if (kj3Var4 != null && !kj3Var4.e0.K.isEmpty()) {
                                    this.Y.r.setText(str3);
                                    this.Y.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    cn7 cn7Var = new cn7(this, getParentActivity());
                                    cn7Var.I0(str3, true);
                                    cn7Var.show();
                                }
                            } else if (I instanceof rv2) {
                                rv2 rv2Var = (rv2) I;
                                ij.u(this, rv2Var.i, rv2Var.j, (String) rv2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (ui3Var = this.H3) != null && (ui3Var.getFragment() instanceof k2c)) {
                                j4 = -((k2c) this.H3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                y57Var2 = null;
                            }
                            i5 = 0;
                            y57Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.z()) {
                            if (this.actionBar.A("search_dialogs_action_mode") && i5 == 0 && !z) {
                                g5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        y57Var = y57Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    y57Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    y57Var = y57Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.n2) {
                    if (G5(j3)) {
                        if ((!getMessagesController().v2(j3) && !getMessagesController().n2(j3)) || F3(j3)) {
                            ArrayList arrayList = this.K2;
                            if (!arrayList.isEmpty() || (this.T0 == 3 && this.h2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || J2(j3)) {
                                    boolean z22 = z2(j3, view);
                                    kj3 kj3Var5 = this.D0;
                                    if (kj3Var5 != null && k99Var2 == kj3Var5.e0) {
                                        this.actionBar.o(true);
                                        l3(j3, z22);
                                    }
                                    x5();
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.o2 && getMessagesController().n2(j3)) {
                            Bundle bundle2 = new Bundle(this.arguments);
                            bundle2.putLong("community_id", -j3);
                            dk3 dk3Var = new dk3(bundle2);
                            dk3Var.Z2 = this;
                            dk3Var.E2 = this.E2;
                            presentFragment(dk3Var);
                            return;
                        }
                        if (!this.o2 || ((!getMessagesController().v2(j3) || F3(j3)) && !getMessagesController().C2(j3))) {
                            j3(j3, 0L, true, null);
                            return;
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("chat_id", -j3);
                        bundle3.putBoolean("for_select", true);
                        bundle3.putBoolean("forward_to", true);
                        bundle3.putBoolean("bot_share_to", this.T0 == 1);
                        bundle3.putBoolean("quote", this.P0);
                        bundle3.putBoolean("reply_to", this.O0);
                        k2c k2cVar = new k2c(bundle3);
                        k2cVar.M0 = this;
                        presentFragment(k2cVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (fg3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (fg3.D(j3)) {
                        bundle4.putLong("user_id", j3);
                    } else {
                        if (i3 == 0 || (M0 = getMessagesController().M0(Long.valueOf(-j3))) == null || M0.migrated_to == null) {
                            j7 = j3;
                        } else {
                            bundle4.putLong("migrated_to", j3);
                            j7 = -M0.migrated_to.channel_id;
                        }
                        bundle4.putLong("chat_id", -j7);
                    }
                }
                if (i3 != 0) {
                    bundle4.putInt("message_id", i3);
                } else if (z) {
                    TLObject tLObject = this.Z1;
                    if (tLObject != null) {
                        kj3 kj3Var6 = this.D0;
                        if (kj3Var6 != null) {
                            kj3Var6.e0.Q(this.Y1, tLObject);
                        }
                        this.Z1 = null;
                    }
                } else {
                    e3();
                }
                boolean z5 = (sc6.a0 || this.l2 || (gl.P1() && i2 != 0) || !l96.e(64) || this.a3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (gl.P1() && ((!getMessagesController().v2(j3) || !z5) && this.r2.a == j3 && ((kj3Var = this.D0) == null || k99Var2 != kj3Var.e0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.r0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (dp1.m(1, fragmentStack) instanceof cv1)) {
                            ((cv1) dp1.m(1, fragmentStack)).ja();
                            return;
                        }
                        if (fragmentStack.size() == 2) {
                            launchActivity.r0.j(true, false);
                            return;
                        } else {
                            if (getParentActivity() instanceof LaunchActivity) {
                                e eVar = (e) fragmentStack.get(0);
                                fragmentStack.clear();
                                fragmentStack.add(eVar);
                                launchActivity.r0.W(true, true);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                kj3 kj3Var7 = this.D0;
                if (kj3Var7 != null && kj3Var7.B0) {
                    kj3Var7.S(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().Q3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", pdc.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    kla klaVar = this.E0;
                    if (klaVar == null) {
                        klaVar = new kla(this);
                        this.E0 = klaVar;
                    }
                    presentFragment(new jn6(bundle5, klaVar));
                    return;
                }
                if (this.p2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(ep7.s, new Object[0]);
                        cv1 cv1Var = new cv1(bundle4);
                        B3(cv1Var, y57Var);
                        presentFragment(cv1Var);
                        return;
                    }
                    return;
                }
                this.B3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-j3));
                    TLRPC.Dialog S0 = getMessagesController().S0(j3);
                    boolean V = fd2.V(M02);
                    boolean z6 = S0 != null && S0.view_forum_as_messages;
                    if (this.a3 == j || M02 == null) {
                        z2 = z6;
                        i6 = 0;
                    } else {
                        z2 = z6;
                        i6 = pp2.b(this.currentAccount, -M02.id);
                    }
                    if (i6 == 3) {
                        showDialog(new kx5(getParentActivity(), M02, null, this, this.resourceProvider));
                        return;
                    }
                    if (i6 == 4) {
                        ks2.v(null, V ? 2131751887 : 2131751884, e31.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (M02 == null || !(((z3 = M02.monoforum) || M02.forum) && j6 == j)) {
                        if (fd2.Y(M02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", M02.id);
                            presentFragment(new dk3(bundle6));
                            return;
                        }
                        cv1 cv1Var2 = new cv1(bundle4);
                        if (j6 != j) {
                            pp4.a(cv1Var2, qg7.a(j3, j6));
                        }
                        if (z4 && fg3.D(j3) && getMessagesController().R.f(j3) == null) {
                            ot6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.z0;
                            mediaDataController.p1();
                            if (document != null) {
                                cv1Var2.Z9 = document;
                                cv1Var2.aa = true;
                            }
                        }
                        if (gl.P1()) {
                            ui3 ui3Var2 = this.H3;
                            if (ui3Var2.a != null) {
                                ui3Var2.a();
                            }
                        }
                        B3(cv1Var2, y57Var);
                        presentFragment(cv1Var2);
                        return;
                    }
                    if (z3) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !fd2.A(this.currentAccount, M02, 24));
                        cv1 cv1Var3 = new cv1(bundle4);
                        B3(cv1Var3, y57Var);
                        presentFragment(cv1Var3);
                        return;
                    }
                    if (fd2.a(M02)) {
                        cv1 cv1Var4 = new cv1(bundle4);
                        pp4.a(cv1Var4, qg7.a(-M02.id, getMessagesController().Y3.getLong(uv6.n(M02.id, "forumlasttopic"), 1L)));
                        presentFragment(cv1Var4);
                        return;
                    }
                    if (!l96.e(64) || this.a3 != j) {
                        if (!z2) {
                            presentFragment(new k2c(bundle4));
                            return;
                        }
                        cv1 cv1Var5 = new cv1(bundle4);
                        B3(cv1Var5, y57Var);
                        presentFragment(cv1Var5);
                        return;
                    }
                    if (!z5) {
                        if (!z2) {
                            presentFragment(new k2c(bundle4));
                            return;
                        }
                        cv1 cv1Var6 = new cv1(bundle4);
                        B3(cv1Var6, y57Var);
                        presentFragment(cv1Var6);
                        return;
                    }
                    if (this.l2) {
                        return;
                    }
                    if (z2) {
                        cv1 cv1Var7 = new cv1(bundle4);
                        B3(cv1Var7, y57Var);
                        presentFragment(cv1Var7);
                        return;
                    }
                    ui3 ui3Var3 = this.H3;
                    bj3 bj3Var = ui3Var3.a;
                    if (bj3Var == null || (-bj3Var.a) != j3) {
                        zj3 zj3Var = this.f0[0].a;
                        zj3Var.w3 = 0.0f;
                        zj3Var.x3 = zj3Var.v3;
                        zj3Var.y3 = zj3Var.p3 != 0.0f;
                        bj3 bj3Var2 = new bj3(bundle4);
                        bj3Var2.N0 = this;
                        final ui3 ui3Var4 = this.H3;
                        vl5 parentLayout = getParentLayout();
                        on onVar = ui3Var4.n;
                        if (!ui3Var4.r) {
                            ui3Var4.x = parentLayout;
                            bj3Var2.onFragmentCreate();
                            bj3Var2.setInPreviewMode(true);
                            bj3Var2.setParentLayout(parentLayout);
                            View performCreateView = bj3Var2.performCreateView(ui3Var4.getContext());
                            bj3Var2.onResume();
                            ui3Var4.b = performCreateView;
                            ui3Var4.addView(performCreateView);
                            final bj3 bj3Var3 = ui3Var4.a;
                            wab wabVar = bj3Var2.e;
                            ui3Var4.c = wabVar;
                            ui3Var4.addView(wabVar);
                            ui3Var4.a = bj3Var2;
                            zo9.R = j;
                            zo9.R = -bj3Var2.a;
                            if (bj3Var2.getActionBar() != null) {
                                a actionBar = bj3Var2.getActionBar();
                                ui3Var4.d = actionBar;
                                ui3Var4.addView(actionBar);
                                ui3Var4.d.f1 = new d89(ui3Var4, (byte) 16);
                            }
                            if (bj3Var3 != null) {
                                final bj3 bj3Var4 = ui3Var4.a;
                                if (kha.c()) {
                                    hsa hsaVar = ui3Var4.y;
                                    if (hsaVar != null) {
                                        hsaVar.d();
                                    }
                                    bj3Var4.onTransitionAnimationStart(true, false);
                                    ui3Var4.F = bj3Var3;
                                    ui3Var4.w = true;
                                    onVar.d();
                                    hsa hsaVar2 = new hsa(new tl4(0.0f));
                                    ui3Var4.y = hsaVar2;
                                    hsaVar2.m = dp1.j(1000.0f, 400.0f, 1.0f);
                                    zo9.f(bj3Var3, bj3Var4, 0.0f);
                                    ui3Var4.y.b(new h10(ui3Var4, (byte) 14));
                                    ui3Var4.y.a(new zs3() { // from class: xo9
                                        @Override // zs3
                                        public final void a(hsa hsaVar3, boolean z7, float f, float f2) {
                                            ui3 ui3Var5 = ui3.this;
                                            if (ui3Var5.y == null) {
                                                return;
                                            }
                                            ui3Var5.y = null;
                                            bj3 bj3Var5 = bj3Var4;
                                            bj3Var5.onTransitionAnimationEnd(true, false);
                                            bj3 bj3Var6 = bj3Var3;
                                            zo9.f(bj3Var6, bj3Var5, 1.0f);
                                            ui3Var5.w = false;
                                            ui3Var5.F = null;
                                            bj3Var6.onPause();
                                            bj3Var6.onFragmentDestroy();
                                            ui3Var5.removeView(bj3Var6.getFragmentView());
                                            ui3Var5.removeView(bj3Var6.getActionBar());
                                            ui3Var5.n.e();
                                        }
                                    });
                                    ui3Var4.y.h();
                                } else {
                                    bj3Var4.onTransitionAnimationStart(true, false);
                                    bj3Var4.onTransitionAnimationEnd(true, false);
                                    zo9.f(bj3Var3, bj3Var4, 1.0f);
                                    ui3Var4.w = false;
                                    ui3Var4.F = null;
                                    bj3Var3.onPause();
                                    bj3Var3.onFragmentDestroy();
                                    ui3Var4.removeView(bj3Var3.getFragmentView());
                                    ui3Var4.removeView(bj3Var3.getActionBar());
                                    onVar.e();
                                }
                            } else if (!ui3Var4.f) {
                                ui3Var4.f = true;
                                if (kha.c()) {
                                    onVar.d();
                                    ui3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ui3Var4.e = 0.0f;
                                    ui3Var4.e(true);
                                    ui3Var4.g();
                                    bj3Var2.onTransitionAnimationStart(true, false);
                                    ui3Var4.h.addUpdateListener(new k69(ui3Var4, (byte) 5));
                                    ui3Var4.h.addListener(new xf8((Object) ui3Var4, (Object) bj3Var2, (byte) 11));
                                    ui3Var4.h.setDuration(250L);
                                    ui3Var4.h.setInterpolator(t43.f);
                                    ui3Var4.h.setStartDelay(kha.o() >= 2 ? 50L : 150L);
                                    ui3Var4.h.start();
                                } else {
                                    ui3Var4.e(true);
                                    bj3Var2.onTransitionAnimationStart(true, false);
                                    bj3Var2.onTransitionAnimationEnd(true, false);
                                    ui3Var4.e = 1.0f;
                                    ui3Var4.g();
                                    ui3Var4.d(false);
                                }
                            }
                            bj3Var2.setPreviewDelegate(new ud9(ui3Var4, (byte) 11));
                            WeakHashMap weakHashMap = zjc.a;
                            pjc.c(ui3Var4);
                        }
                    } else {
                        ui3Var3.a();
                    }
                    kj3 kj3Var8 = this.D0;
                    if (kj3Var8 != null) {
                        kj3Var8.T();
                    }
                }
            }
        }
    }

    public final void B5() {
        jh5 jh5Var;
        boolean k5 = getMessagesController().k5();
        if (this.R3 != k5) {
            t5();
            if (!this.R3 && k5 && (jh5Var = this.q0) != null) {
                jh5Var.w();
            }
            this.R3 = k5;
        }
        wq4 wq4Var = this.u0;
        if (wq4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            wq4Var.setImageResource(R.drawable.floating_check);
            this.u0.setContentDescription(sc6.M0(2131751311, null));
        } else {
            wq4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.u0.setContentDescription(sc6.M0(2131748016, null));
        }
    }

    public final void C2(CharSequence charSequence) {
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                fha fhaVar = new fha(getParentActivity(), getResourceProvider());
                this.I2 = fhaVar;
                byte b = 11;
                fhaVar.setLayoutClickListener(new fh3(this, b));
                this.I2.setOnModeChangeListener(new gh3(this, b));
                ki3 ki3Var = this.D1;
                fha fhaVar2 = this.I2;
                if (fhaVar2 == null) {
                    ki3Var.getClass();
                } else {
                    ki3Var.v2 = fhaVar2;
                    ki3Var.addView(fhaVar2, 0, que.e(-1, 48, 51));
                    ki3Var.V3 = false;
                    ki3Var.S();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I2.getLayoutParams();
                layoutParams.rightMargin = -this.D1.getPaddingRight();
                this.I2.setLayoutParams(layoutParams);
            }
            if (y3()) {
                this.I2.i(this.currentAccount, this.F2);
            } else {
                String str = this.G2;
                if (str != null) {
                    fha fhaVar3 = this.I2;
                    fhaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        fhaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        fha fhaVar4 = this.I2;
                        fhaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            fhaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            this.D1.setOverrideHint(sc6.M0(y3() ? 2131754447 : 2131745182, null));
            Q2();
            if (this.I2.getMode() != 0) {
                this.D1.n2(false, false);
            }
            y5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C3(int i) {
        dr3 dr3Var;
        if (Build.VERSION.SDK_INT < 31 || (dr3Var = this.q4) == null) {
            return;
        }
        if (svd.a(i, 4)) {
            int M = gl.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.m4) - gl.M(8.0f);
            int M2 = measuredHeight - gl.M(56.0f);
            int M3 = gl.M(this.L ? 81.0f : 0.0f) + gl.M(48.0f) + this.actionBar.getMeasuredHeight();
            rj3 rj3Var = this.A0;
            boolean z = false;
            int measuredHeight2 = M3 + ((rj3Var == null || rj3Var.getVisibility() != 0) ? 0 : this.A0.getMeasuredHeight());
            gk3 gk3Var = this.L1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((gk3Var == null || gk3Var.getVisibility() != 0) ? 0 : this.L1.getSumHeightOfAllVisibleChild()) + ((int) this.O);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.A4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), gl.V1(this.b.e, sumHeightOfAllVisibleChild, gl.M(30.0f) + measuredHeight3 + (this.a0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.X;
            RectF rectF = this.B4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, l96.e(262144) ? 0.0f : -gl.M(48.0f));
            } else {
                if (this.D1 != null && this.A1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - E2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, l96.e(262144) ? 0.0f : -gl.M(48.0f));
                }
                dr3Var.g(z ? 2 : 1, this.z4);
            }
            z = true;
            dr3Var.g(z ? 2 : 1, this.z4);
        }
        dr3Var.e(this.y4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    public final boolean C4(View view, int i, float f, k99 k99Var) {
        sz9 sz9Var;
        sz9 sz9Var2;
        long E;
        if (getParentActivity() != null && !(view instanceof dl3) && k99Var.d(i) != 21) {
            if (!this.actionBar.z() && !gl.P1() && !this.n2 && (view instanceof xf3)) {
                xf3 xf3Var = (xf3) view;
                if (!getMessagesController().v2(xf3Var.getDialogId()) && !this.H3.c() && xf3Var.a0(f)) {
                    return b5(xf3Var);
                }
            }
            ui3 ui3Var = this.H3;
            if (ui3Var == null || !ui3Var.c()) {
                kj3 kj3Var = this.D0;
                char c = 1;
                if (kj3Var != null && k99Var == (sz9Var2 = kj3Var.e0)) {
                    Object I = sz9Var2.I(i);
                    kj3 kj3Var2 = this.D0;
                    if (!kj3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = sc6.M0(2131752011, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                hdVar.U = sc6.a0("ClearSearchSingleChatAlertText", null, 2131752010, pp4.j(this.currentAccount, chat, false));
                            } else {
                                hdVar.U = sc6.a0("ClearSearchSingleChatAlertText", null, 2131752010, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                hdVar.U = sc6.a0("ClearSearchSingleChatAlertText", null, 2131752010, sc6.M0(2131745621, null));
                            } else {
                                hdVar.U = sc6.a0("ClearSearchSingleUserAlertText", null, 2131752008, uv2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            hdVar.U = sc6.a0("ClearSearchSingleUserAlertText", null, 2131752008, uv2.m(0, X1.first_name, X1.last_name));
                            E = fg3.E(r14.id);
                        }
                        alertDialog$Builder.j(sc6.M0(2131752012, null), new l02((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        showDialog(hdVar);
                        TextView textView = (TextView) hdVar.c(-1);
                        if (textView != null) {
                            nrb.X(textView, pqb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    kj3Var = kj3Var2;
                }
                if (kj3Var == null || k99Var != (sz9Var = kj3Var.e0)) {
                    Object J = ((pk3) k99Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || d3()) && G5(dialog.id)) {
                                if (this.T0 != 1 || !d3() || !this.o2 || !getMessagesController().v2(dialog.id)) {
                                    z2(dialog.id, view);
                                    x5();
                                    return true;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -dialog.id);
                                bundle.putBoolean("for_select", true);
                                bundle.putBoolean("forward_to", true);
                                bundle.putBoolean("bot_share_to", this.T0 == 1);
                                bundle.putBoolean("quote", this.P0);
                                bundle.putBoolean("reply_to", this.O0);
                                k2c k2cVar = new k2c(bundle);
                                k2cVar.M0 = this;
                                presentFragment(k2cVar);
                                return false;
                            }
                        } else {
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                A4(view);
                                return false;
                            }
                            if (!this.actionBar.z() || !G3(dialog)) {
                                g5(dialog.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.n2) {
                        B4(view, i, k99Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof hx8) || sz9Var.N(i)) ? 0L : ((hx8) view).getDialogId();
                    if (dialogId != 0) {
                        g5(dialogId, view);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void C5(float f) {
        float f2;
        float f3;
        float i = Utilities.i(this.z1 * 2.0f, 1.0f, 0.0f);
        ri3 ri3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i;
        ri3Var.setAlpha(f4 * f5);
        if (this.L || this.N) {
            float i2 = Utilities.i((-this.O) / gl.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (this.L || !this.N) {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -q3()) + this.y3)) - gl.M(8.0f));
                this.F0.l(!this.H3.c(), i2);
                if (this.N) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.I0;
                }
            } else {
                this.F0.setTranslationY((-gl.M(81.0f)) - gl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -q3()) + (-gl.M(81.0f))) - gl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                ri3 ri3Var2 = this.F0;
                ri3Var2.setClipTop((int) (gl.m - ri3Var2.getY()));
            }
            f2 = 1.0f - this.I0;
            this.actionBar.setTranslationY(0.0f);
        }
        float f6 = f2 * f5;
        a aVar = this.actionBar;
        if (f6 == 1.0f) {
            aVar.getTitlesContainer().setScaleY(1.0f);
            this.actionBar.getTitlesContainer().setScaleX(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(1.0f);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(1.0f);
            float f7 = 1.0f - this.w3;
            this.actionBar.getTitlesContainer().setAlpha(f7);
            this.actionBar.getTitlesContainer().setVisibility(f7 > 0.0f ? 0 : 4);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f7);
            this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f7 <= 0.0f ? 4 : 0);
            return;
        }
        aVar.getTitlesContainer().setPivotY(gl.m);
        this.actionBar.getTitlesContainer().setPivotX(gl.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-gl.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.w3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    @Override // am4
    public final List D() {
        return Arrays.asList(new zl4(sc6.M0(2131751605, null)), new zl4(sc6.M0(2131752033, null), new ah3(this, (byte) 28)), new zl4(sc6.M0(2131751606, null), new ah3(this, (byte) 29)));
    }

    public final String D2() {
        ArrayList arrayList = this.K2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return sc6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(sc6.M0(2131745621, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? fg3.k(i2, longValue) : fg3.r(i2, longValue));
            }
        }
        return sc6.a0(null, null, 2131745159, sb.toString());
    }

    public final boolean D3() {
        return this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2();
    }

    public final void D4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (pdc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new o03((byte) 12));
        gv5 K = gv5.K(this, view);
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
                int i3 = pqb.i6;
                Drawable Y = pqb.Y(getThemedColor(i3), 0, 0);
                jrb M = nrb.M(i3);
                kqb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                nrb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = pdc.h(intValue).f();
                rb0 rb0Var = new rb0((kqb) null);
                rb0Var.q(f);
                pj3 pj3Var = new pj3(this, getParentActivity(), z);
                linearLayout.addView(pj3Var, que.t(34, 34, 16, 12, 0, 0, 0));
                de0 de0Var = new de0(getParentActivity());
                if (z) {
                    de0Var.setScaleX(0.833f);
                    de0Var.setScaleY(0.833f);
                }
                de0Var.setRoundRadius(gl.M(16.0f));
                de0Var.getImageReceiver().d = intValue;
                de0Var.g(f, rb0Var);
                pj3Var.addView(de0Var, que.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                nrb.X(textView, pqb.j5, getResourceProvider());
                textView.setText(cec.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, que.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new zd((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, que.o(230, 48));
            }
        }
        ShapeDrawable b0 = pqb.b0(gl.M(24.0f), getThemedColor(pqb.d6));
        b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), pqb.p1(0.15f, -16777216));
        K.E.set(-gl.M(4.0f), -gl.M(4.0f), -gl.M(4.0f), -gl.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -gl.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void D5(boolean z) {
        a aVar;
        boolean z2;
        s8b u3;
        ArrayList arrayList;
        if (this.F0 == null || this.J != null) {
            return;
        }
        ui3 ui3Var = this.H3;
        if ((ui3Var != null && ui3Var.c()) || this.s3 || (aVar = this.actionBar) == null || aVar.z() || this.n2) {
            return;
        }
        jeb jebVar = jeb.G2;
        int i = 0;
        if ((jebVar != null && jebVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
            z = false;
        }
        boolean z3 = !E3() && u3().H();
        if (this.a3 != 0) {
            z2 = false;
        } else if (E3()) {
            z2 = !u3().h.isEmpty();
        } else {
            z2 = !z3 && (((arrayList = (u3 = u3()).g) != null && arrayList.size() > 0) || u3.I());
            z3 = u3().H();
        }
        this.M = z3;
        boolean z4 = this.H0;
        boolean z5 = z3 || z2;
        this.H0 = z5;
        if (z2 || z5) {
            this.F0.p(z, z5 != z4);
        }
        boolean z6 = this.H0;
        byte b = 2;
        byte b2 = 8;
        if (z6 != z4) {
            if (z) {
                ValueAnimator valueAnimator = this.K;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (this.H0 && !isInPreviewMode()) {
                    this.F0.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I0, this.H0 ? 1.0f : 0.0f);
                this.K = ofFloat;
                ofFloat.addUpdateListener(new ce0(this, (byte) 4));
                this.K.addListener(new ln2(this, b2));
                this.K.setDuration(200L);
                this.K.setInterpolator(t43.f);
                this.K.start();
            } else {
                this.F0.setVisibility((!z6 || isInPreviewMode()) ? 8 : 0);
                this.I0 = this.H0 ? 1.0f : 0.0f;
                View view = this.fragmentView;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        if (z2 != this.N) {
            this.N = z2;
            if (z2) {
                this.F0.l(false, 1.0f);
            }
            if (z && !isInPreviewMode()) {
                this.F0.setVisibility(0);
                float f = -this.O;
                float p3 = z2 ? 0.0f : p3();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.J = ofFloat2;
                ofFloat2.addUpdateListener(new ij3(this, f, z2, p3));
                this.J.addListener(new aj3(this, z2, b));
                this.J.setDuration(200L);
                this.J.setInterpolator(t43.f);
                this.J.start();
                return;
            }
            this.L = z2;
            ri3 ri3Var = this.F0;
            if ((z2 || this.M) && !isInPreviewMode()) {
                b2 = 0;
            }
            ri3Var.setVisibility(b2);
            if (z2) {
                this.A3 = -gl.M(81.0f);
                V4(-p3());
            } else {
                V4(0.0f);
            }
            while (true) {
                ck3[] ck3VarArr = this.f0;
                if (i >= ck3VarArr.length) {
                    break;
                }
                ck3 ck3Var = ck3VarArr[i];
                if (ck3Var != null) {
                    ck3Var.a.requestLayout();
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

    public final int E2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + gl.M(9.0f) + gl.M(7.0f) + gl.M(2.0f));
        }
        long j = this.a3;
        int i = this.m4;
        return j != 0 ? gl.M(72.0f) + i : i + this.o4;
    }

    public final boolean E3() {
        return this.Y2 == 1;
    }

    public final void E4() {
        try {
            ((j49) ((rb0) this.O1.h.getImageReceiver().n0).K).C(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.h4 == null) {
            yo5 yo5Var = new yo5(0, true, true);
            this.h4 = yo5Var;
            yo5Var.I = true;
            yo5Var.a = this;
            yo5Var.b = new oj3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(pdc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = pdc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        s12 s12Var = this.h4.c;
        if (s12Var != null) {
            s12Var.I0();
        }
        yo5 yo5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        yo5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new ah3(this, (byte) 5), new ch3(this, b), 0);
    }

    public final void E5(int i, boolean z) {
        if (this.A0 == null || this.T0 != 0 || this.n2) {
            return;
        }
        this.U3 = i;
        id7 w3 = w3();
        this.U3 = -1;
        boolean z2 = false;
        boolean z3 = w3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(w3);
        rj3 rj3Var = this.A0;
        if (z && rj3Var.getVisibility() == 0) {
            z2 = true;
        }
        rj3Var.m(z3, z2);
    }

    public final boolean F2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i >= arrayList.size()) {
                return true;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (M0 != null && !fd2.l(M0)) {
                return false;
            }
            i++;
        }
    }

    public final boolean F3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!cec.w(X1)) {
            return false;
        }
        ArrayList l = ce7.s1(this.currentAccount).h4.l(-X1.id);
        return (l == null || l.isEmpty()) && ce7.s1(this.currentAccount).h4.e(-X1.id);
    }

    public final void F4() {
        if (this.R3) {
            jh5 jh5Var = this.q0;
            if (jh5Var != null) {
                jh5Var.f(true);
            }
            wx n = ce7.s1(this.currentAccount).O1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new o56(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                jeb D = jeb.D(getParentActivity(), this.currentAccount);
                D.y = new li3(this);
                D.R(null);
                return;
            }
        }
        jh5 jh5Var2 = this.r0;
        if (jh5Var2 != null) {
            if (jh5Var2.W) {
                return;
            } else {
                gl.C2(jh5Var2);
            }
        }
        SpannableStringBuilder O2 = gl.O2(sc6.N0("StoriesPremiumHint2").replace('\n', ' '), pqb.xj, 0, new lh3(this, (byte) 16), null);
        jh5 jh5Var3 = new jh5(getParentActivity(), 2);
        jh5Var3.r(8.0f);
        jh5Var3.d = 8000L;
        jh5Var3.j(true);
        jh5Var3.q(true);
        jh5Var3.h = gl.q.x - gl.M(148.0f);
        jh5Var3.u(O2);
        jh5Var3.o(1.0f, -40.0f);
        jh5Var3.i(getThemedColor(pqb.wj));
        this.r0 = jh5Var3;
        jh5Var3.setTranslationY((-this.m4) - this.o4);
        ((ViewGroup) this.fragmentView).addView(this.r0, que.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
        this.r0.w();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F5(int i, boolean z) {
        RecyclerView recyclerView;
        int i2;
        int childCount;
        int i3;
        int i4 = 131072;
        if (this.U1) {
            int i5 = ce7.s5;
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
                kj3 kj3Var = this.D0;
                recyclerView = kj3Var != null ? kj3Var.b0 : null;
            } else {
                ck3[] ck3VarArr = this.f0;
                if (ck3VarArr != null) {
                    zj3 zj3Var = i6 < ck3VarArr.length ? ck3VarArr[i6].a : null;
                    if (zj3Var != null) {
                        r6 = ck3VarArr[i6].getVisibility() == 0 ? this.f0[i6] : null;
                    }
                    recyclerView = zj3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = ce7.s5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof xf3;
                        ArrayList arrayList = this.K2;
                        if (z2 && (this.D0 == null || recyclerView.getAdapter() != this.D0.e0)) {
                            xf3 xf3Var = (xf3) childAt;
                            int i9 = ce7.s5;
                            if ((i & i4) != 0) {
                                xf3Var.b0(this.actionBar.z(), true);
                                if (this.U1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                xf3Var.d0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (xf3Var.j0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.f0[i6].a() && gl.P1()) {
                                    i2 = i6;
                                    xf3Var.setDialogSelected(xf3Var.getDialogId() == this.r2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    xf3Var.d0(arrayList.contains(Long.valueOf(xf3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof mdc)) {
                                    ((mdc) childAt).i(i);
                                } else if (childAt instanceof hx8) {
                                    hx8 hx8Var = (hx8) childAt;
                                    hx8Var.D(i);
                                    if (arrayList != null) {
                                        hx8Var.A(arrayList.contains(Long.valueOf(hx8Var.getDialogId())), false);
                                    }
                                }
                                if (!this.U1 && (childAt instanceof l99)) {
                                    l99 l99Var = (l99) childAt;
                                    childCount = l99Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = l99Var.getChildAt(i3);
                                        if (childAt2 instanceof dh5) {
                                            ((dh5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof mdc)) {
                        }
                        if (!this.U1) {
                            l99 l99Var2 = (l99) childAt;
                            childCount = l99Var2.getChildCount();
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

    public final void G2() {
        int themedColor;
        ol8 ol8Var;
        gi3 gi3Var;
        sz9 sz9Var;
        frb frbVar;
        kj3 kj3Var = this.D0;
        if (kj3Var != null && (sz9Var = kj3Var.e0) != null && (frbVar = sz9Var.l0) != null) {
            int childCount = frbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = frbVar.getChildAt(i);
                if (childAt instanceof dh5) {
                    dh5 dh5Var = (dh5) childAt;
                    rb0 rb0Var = dh5Var.c;
                    boolean D = fg3.D(dh5Var.f);
                    int i2 = dh5Var.h;
                    if (D) {
                        TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(dh5Var.f));
                        dh5Var.e = X1;
                        rb0Var.q(X1);
                    } else {
                        rb0Var.p(ce7.s1(i2).M0(Long.valueOf(-dh5Var.f)));
                        dh5Var.e = null;
                    }
                    dh5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                ck3[] ck3VarArr = this.f0;
                if (i3 >= ck3VarArr.length) {
                    break;
                }
                ck3 ck3Var = ck3VarArr[i3];
                if (ck3Var != null && (gi3Var = ck3Var.n) != null) {
                    gi3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.I(getThemedColor(pqb.G8), true);
            this.actionBar.J(getThemedColor(pqb.E8), false, true);
            this.actionBar.J(getThemedColor(pqb.F8), true, true);
            this.actionBar.K(getThemedColor(pqb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(pqb.qi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.D4) {
                this.D4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            tl tlVar = this.F3;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(themedColor2));
            }
            ym ymVar = this.G3;
            if (ymVar != null) {
                ymVar.setColor(themedColor2);
            }
        }
        dl3 dl3Var = this.O1;
        if (dl3Var != null) {
            pqb.F1(dl3Var.getBackground(), pqb.w0(null, pqb.i6, false), true);
        }
        r7 r7Var = this.n0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(pqb.v8));
        }
        ki3 ki3Var = this.D1;
        if (ki3Var != null) {
            ki3Var.updateColors();
        }
        rj3 rj3Var = this.A0;
        if (rj3Var != null) {
            jl0 jl0Var = rj3Var.G0;
            if (jl0Var != null) {
                jl0Var.updateColors();
            }
            jo0 jo0Var = rj3Var.A0;
            if (jo0Var != null) {
                jo0Var.e();
            }
            rj3Var.invalidate();
        }
        oi4 oi4Var = this.c0;
        if (oi4Var != null) {
            oi4Var.updateColors();
        }
        kj3 kj3Var2 = this.D0;
        if (kj3Var2 != null && (ol8Var = kj3Var2.s0) != null) {
            ol8Var.c();
        }
        llc llcVar = this.b0;
        if (llcVar != null) {
            llcVar.updateColors();
        }
        oy9 oy9Var = this.a0;
        if (oy9Var != null) {
            oy9Var.updateColors();
        }
        if (this.L0 != null) {
            int o = en2.o(getThemedColor(pqb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            sb sbVar = this.L0;
            if (!z) {
                sbVar.setForeground(new ColorDrawable(o));
            } else if (((ColorDrawable) sbVar.getForeground()).getColor() != o) {
                ((ColorDrawable) this.L0.getForeground()).setColor(o);
            }
        }
        wq4 wq4Var = this.u0;
        if (wq4Var != null) {
            wq4Var.updateColors();
        }
        wq4 wq4Var2 = this.v0;
        if (wq4Var2 != null) {
            wq4Var2.updateColors();
        }
        int i4 = pqb.d6;
        this.t4.a(getThemedColor(i4));
        gk3 gk3Var = this.L1;
        if (gk3Var != null) {
            gk3Var.updateColors();
        }
        fk3 fk3Var = this.M1;
        if (fk3Var != null) {
            fk3Var.setColor(pqb.w0(null, i4, false));
        }
        ii3 ii3Var = this.J1;
        if (ii3Var != null) {
            ii3Var.updateColors();
        }
        ii3 ii3Var2 = this.H1;
        if (ii3Var2 != null) {
            ii3Var2.updateColors();
        }
        w5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        ri3 ri3Var = this.F0;
        if (ri3Var != null) {
            ri3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(pqb.Xl)) != this.C4) {
            this.C4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        qj3 qj3Var = this.Y;
        if (qj3Var != null) {
            qj3Var.updateColors();
        }
    }

    public final boolean G3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.f0[0].s;
            id7 id7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.z() || this.actionBar.A(null))) {
                id7Var = getMessagesController().N[this.f0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (id7Var == null) {
                return dialog.pinned;
            }
            if (id7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean G4(ck3 ck3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (ck3Var != null && dialog != null) {
            if (!getMessagesController().p4.containsKey(Long.valueOf(dialog.id))) {
                if (J3(ck3Var)) {
                    return true;
                }
                id7 r3 = r3(ck3Var);
                if (r3 != null) {
                    int i = r3.g;
                    int i2 = ce7.s5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (fg3.B(j) && (a1 = ce7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = a1.user_id;
                        }
                        if (!r3.h.contains(Long.valueOf(j))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean G5(long j) {
        TLRPC.Chat M0;
        ki3 ki3Var;
        if ((this.U0 <= 1 && ((ki3Var = this.D1) == null || ki3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !fg3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || fd2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        ij.r0(this, sc6.M0(2131745030, null), sc6.M0(2131745022, null), null);
        return false;
    }

    public final void H2() {
        gl.e3(new ah3(this, (byte) 7), 300L);
    }

    public final boolean H3(int i) {
        if (i == 0) {
            return D3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            if (getMessagesController().u2(getMessagesController().N[i == 8 ? (char) 1 : (char) 0])) {
                return true;
            }
        }
        return false;
    }

    public final boolean H4(ck3 ck3Var) {
        if (ck3Var == null) {
            return false;
        }
        if (J3(ck3Var)) {
            return true;
        }
        id7 r3 = r3(ck3Var);
        if (r3 != null) {
            int i = r3.g;
            int i2 = ce7.s5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean I2(ck3 ck3Var) {
        if (this.H3.c()) {
            return false;
        }
        int i = (int) (-this.O);
        int p3 = p3();
        int q3 = q3();
        if (i == 0 || i == p3 || i == q3 || !ck3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (q3 >= i || i >= p3) {
            float i2 = this.w3 != 1.0f ? Utilities.i((-this.O) / gl.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.F0.C0;
            kp kpVar = ck3Var.b;
            if (i2 < f) {
                kpVar.z(-i);
                return true;
            }
            kpVar.z(q3 - i);
            return true;
        }
        int M = gl.M(48.0f);
        int i3 = i - q3;
        int i4 = M / 2;
        kp kpVar2 = ck3Var.b;
        if (i3 < i4) {
            kpVar2.z(-i3);
            return true;
        }
        kpVar2.z(M - i3);
        return true;
    }

    public final boolean I3() {
        return this.E2 == null && this.p2 == null;
    }

    public final void I4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat == null) {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        } else if (fd2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().e0(-j, getMessagesController().X1(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (gl.P1()) {
            getNotificationCenter().k(ep7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final boolean J2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 == 15 || i2 == 16 || this.j2 != null || !this.u2) {
            return true;
        }
        if (!fg3.y(j)) {
            if (!fg3.B(j)) {
                return true;
            }
            if (this.V0 == 0 && !this.W0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = sc6.M0(2131745316, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            int i3 = this.V0;
            if (i3 == 3) {
                hdVar.U = sc6.M0(2131743735, null);
            } else if (i3 != 0) {
                hdVar.U = sc6.M0(2131746895, null);
            } else {
                hdVar.U = sc6.M0(2131748850, null);
            }
            alertDialog$Builder.g(sc6.M0(2131747550, null), null);
            showDialog(hdVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
        if (!fd2.T(M02) || M02.megagroup) {
            return true;
        }
        if (!this.s2) {
            TLRPC.Chat M03 = ce7.s1(this.currentAccount).M0(Long.valueOf(j2));
            if ((fd2.n(M03) || M03.megagroup) && (i = this.V0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M04 = sc6.M0(2131745316, null);
        hd hdVar2 = alertDialog$Builder2.a;
        hdVar2.S = M04;
        int i4 = this.V0;
        if (i4 == 3) {
            hdVar2.U = sc6.M0(2131743736, null);
        } else if (i4 == 2) {
            hdVar2.U = sc6.M0(2131746306, null);
        } else {
            hdVar2.U = sc6.M0(2131752406, null);
        }
        alertDialog$Builder2.g(sc6.M0(2131747550, null), null);
        showDialog(hdVar2);
        return false;
    }

    public final boolean J3(ck3 ck3Var) {
        return ck3Var != null && H3(ck3Var.s);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void J4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        /*
            Method dump skipped, instructions count: 2667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dk3.J4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void K2(boolean z) {
        to2 to2Var;
        TLRPC.ChatFull chatFull;
        gk3 gk3Var = this.L1;
        if (gk3Var == null || (to2Var = this.S1) == null || (chatFull = this.c3) == null) {
            return;
        }
        gk3Var.j(to2Var, (this.a3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.S1.setTitle(sc6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final void K3() {
        d21 d21Var = new d21(getParentActivity(), this.resourceProvider);
        d21Var.h(R.raw.email_check_inbox, new String[0]);
        d21Var.b.setText(sc6.M0(2131742434, null));
        w21.g(this, d21Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void K4(long j, boolean z, id7 id7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean K3;
        int i3 = 0;
        int i4 = (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) ? 1 : 0;
        int K0 = this.f0[0].c.K0();
        if (id7Var != null) {
            int i5 = id7Var.j.get(j, TLObject.FLAG_31);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 > i4 || !z2) {
            z3 = true;
        } else {
            T4(true, true);
            H2();
            if (this.T1 != null) {
                for (int i7 = 0; i7 < this.T1.size(); i7++) {
                    if (((TLRPC.Dialog) this.T1.get(i7)).id == j) {
                        i2 = i7;
                        z3 = false;
                        break;
                    }
                }
            }
            z3 = false;
        }
        i2 = -1;
        if (id7Var != null) {
            LongSparseIntArray longSparseIntArray = id7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().F3(id7Var);
            }
            K3 = true;
        } else {
            K3 = getMessagesController().K3(j, z, null, -1L);
        }
        if (K3) {
            if (z3) {
                if (this.T0 != 10) {
                    A3(false);
                }
                Q4(true, false);
            } else {
                ArrayList n3 = n3(this.currentAccount, this.f0[0].s, this.Y2, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= n3.size()) {
                        break;
                    }
                    if (((TLRPC.Dialog) n3.get(i8)).id == j) {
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
            ArrayList arrayList = this.T1;
            if (arrayList != null && i6 >= 0 && i2 != i6) {
                arrayList.add(i6, (TLRPC.Dialog) arrayList.remove(i2));
                this.f0[0].y.D();
                this.f0[0].b(true);
                ck3 ck3Var = this.f0[0];
                di3 di3Var = ck3Var.c;
                if (ck3Var.s == 0 && x3() && this.f0[0].w == 2) {
                    i3 = 1;
                }
                di3Var.g1(i3, (int) this.O);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                gl.e3(new ah3(this, (byte) 26), 200L);
                return;
            }
        }
        T4(false, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e9, code lost:
    
        if (getMessagesController().U1.get(r14.Y2) != false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0113 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L2(ck3 ck3Var) {
        final boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int K0 = ck3Var.c.K0();
        int M0 = ck3Var.c.M0();
        if (this.j3 || this.o3) {
            return;
        }
        rj3 rj3Var = this.A0;
        if (rj3Var != null && rj3Var.getVisibility() == 0 && this.A0.Q) {
            return;
        }
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            na9 L = ck3Var.a.L(M0);
            boolean z5 = L != null && L.f == 11;
            this.d2 = z5;
            if (z5) {
                A3(false);
            }
        } else {
            this.d2 = false;
        }
        int i2 = ck3Var.s;
        if (i2 == 7 || i2 == 8) {
            ArrayList T0 = getMessagesController().T0();
            int i3 = ck3Var.h;
            if (i3 >= 0 && i3 < T0.size()) {
                int i4 = ((id7) T0.get(ck3Var.h)).g;
                int i5 = ce7.s5;
                if ((i4 & 128) == 0 && ((abs > 0 && M0 >= n3(this.currentAccount, ck3Var.s, 1, this.U1).size() - 10) || (abs == 0 && !getMessagesController().U1.get(1)))) {
                    boolean z6 = getMessagesController().U1.get(1);
                    boolean z7 = !z6;
                    z = (z6 && getMessagesController().V1.get(1)) ? false : true;
                    z2 = z7;
                    if (abs > 0 || M0 < n3(this.currentAccount, ck3Var.s, this.Y2, this.U1).size() - 10) {
                        if (abs == 0 && ((i = ck3Var.s) == 7 || i == 8 || J3(ck3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z) {
                            gl.d3(new Runnable() { // from class: qh3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    dk3 dk3Var = dk3.this;
                                    if (z3) {
                                        dk3Var.getMessagesController().d3(dk3Var.Y2, -1, 100, z4, null);
                                    }
                                    if (z) {
                                        dk3Var.getMessagesController().d3(1, -1, 100, z2, null);
                                    }
                                }
                            });
                        }
                        return;
                    }
                    boolean z8 = getMessagesController().U1.get(this.Y2);
                    boolean z9 = !z8;
                    if (z8) {
                        if (getMessagesController().V1.get(this.Y2)) {
                            z4 = z9;
                            z3 = false;
                            if (z3) {
                            }
                            gl.d3(new Runnable() { // from class: qh3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    dk3 dk3Var = dk3.this;
                                    if (z3) {
                                        dk3Var.getMessagesController().d3(dk3Var.Y2, -1, 100, z4, null);
                                    }
                                    if (z) {
                                        dk3Var.getMessagesController().d3(1, -1, 100, z2, null);
                                    }
                                }
                            });
                        }
                    }
                    z4 = z9;
                    z3 = true;
                    if (z3) {
                    }
                    gl.d3(new Runnable() { // from class: qh3
                        @Override // java.lang.Runnable
                        public final void run() {
                            dk3 dk3Var = dk3.this;
                            if (z3) {
                                dk3Var.getMessagesController().d3(dk3Var.Y2, -1, 100, z4, null);
                            }
                            if (z) {
                                dk3Var.getMessagesController().d3(1, -1, 100, z2, null);
                            }
                        }
                    });
                }
            }
        }
        z = false;
        z2 = false;
        if (abs > 0) {
        }
        if (abs == 0) {
        }
        z3 = false;
        z4 = false;
        if (z3) {
        }
        gl.d3(new Runnable() { // from class: qh3
            @Override // java.lang.Runnable
            public final void run() {
                dk3 dk3Var = dk3.this;
                if (z3) {
                    dk3Var.getMessagesController().d3(dk3Var.Y2, -1, 100, z4, null);
                }
                if (z) {
                    dk3Var.getMessagesController().d3(1, -1, 100, z2, null);
                }
            }
        });
    }

    public final void L3(int i) {
        tac G = this.D0.r0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e d0 = rr0.d0(i2, j);
            if (d0 == null) {
                d0 = ProfileActivity.P2(j);
            }
            presentFragment(d0);
            return;
        }
        if (obj instanceof y57) {
            y57 y57Var = (y57) obj;
            Bundle bundle = new Bundle();
            long B0 = y57.B0(y57Var.k);
            TLRPC.Message message = y57Var.k;
            if (B0 >= 0) {
                bundle.putLong("user_id", y57.B0(message));
            } else {
                bundle.putLong("chat_id", -y57.B0(message));
            }
            bundle.putInt("message_id", y57Var.e1());
            cv1 cv1Var = new cv1(bundle);
            B3(cv1Var, y57Var);
            presentFragment(cv1Var);
        }
    }

    public final void L4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(pqb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / ep7.J2));
        this.L0.setBackground(new BitmapDrawable(createBitmap));
        this.L0.setAlpha(0.0f);
        this.L0.setVisibility(0);
        W2();
    }

    public final void M2() {
        getMessagesStorage().getClass();
    }

    public final void M3(int i) {
        Object obj;
        nz9 nz9Var = this.D0.r0;
        if (i < nz9Var.a0 || i >= nz9Var.b0) {
            obj = Boolean.FALSE;
        } else {
            tac G = nz9Var.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = sc6.M0(2131754165, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.a0(null, null, 2131754164, "\"" + cec.r(user) + "\"");
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder.j(sc6.M0(2131746040, null), new w72((Object) this, (Object) user, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void M4(boolean z) {
        ck3[] ck3VarArr = this.f0;
        if (ck3VarArr != null && !this.U1) {
            for (ck3 ck3Var : ck3VarArr) {
                if (ck3Var.getVisibility() == 0) {
                    if (z) {
                        bi3 bi3Var = ck3Var.y;
                        bi3Var.D();
                        bi3Var.A = true;
                    }
                    ck3Var.b(z);
                    L2(ck3Var);
                }
            }
        }
        rj3 rj3Var = this.A0;
        if (rj3Var == null || rj3Var.getVisibility() != 0) {
            return;
        }
        this.A0.d();
    }

    public final void N2() {
        if (this.f0 == null) {
            return;
        }
        int E2 = E2();
        int i = 0;
        while (true) {
            ck3[] ck3VarArr = this.f0;
            if (i >= ck3VarArr.length) {
                return;
            }
            ck3 ck3Var = ck3VarArr[i];
            if (ck3Var != null) {
                zj3 zj3Var = ck3Var.a;
                zj3Var.setPadding(0, zj3Var.g3, 0, E2);
            }
            i++;
        }
    }

    public final void N3(ck3 ck3Var, View view, int i) {
        int i2;
        if (view instanceof m65) {
            return;
        }
        boolean z = view instanceof xf3;
        if (z) {
            xf3 xf3Var = (xf3) view;
            if (xf3Var.o2) {
                h5(xf3Var.getDialogId(), view);
                return;
            }
        }
        if (d3()) {
            C4(view, i, 0.0f, ck3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof hnb)) {
            ck3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle l = ks2.l("forImport", true);
            l.putLongArray("result", new long[]{getUserConfig().e()});
            l.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                l.putString("title", string);
            }
            vd5 vd5Var = new vd5(l);
            vd5Var.Z = new ei3(this);
            presentFragment(vd5Var);
            return;
        }
        if ((view instanceof dl3) && ((i2 = ck3Var.s) == 7 || i2 == 8)) {
            nk3 nk3Var = (nk3) ck3Var.d.N.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (nk3Var == null || nk3Var.a != 17) ? null : nk3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                id7 id7Var = getMessagesController().N[ck3Var.s - 7];
                if (id7Var != null) {
                    int i5 = id7Var.a;
                    no4 no4Var = new no4(this, false);
                    no4Var.T1 = -1;
                    no4Var.X1 = "";
                    no4Var.Y1 = new ArrayList();
                    no4Var.a2 = "";
                    no4Var.c2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    no4Var.d2 = arrayList;
                    no4Var.u2 = -1;
                    no4Var.x2 = -5;
                    no4Var.T1 = i5;
                    no4Var.V1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    no4Var.b2 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().G0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((id7) arrayList2.get(i4)).a == i5) {
                                no4Var.X1 = ((id7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    no4Var.b1();
                    showDialog(no4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.z() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((xf3) view).Z1;
            gl.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        B4(view, i, ck3Var.d);
    }

    public final void N4(ck3 ck3Var) {
        int i;
        if (ck3Var.getVisibility() != 0) {
            return;
        }
        int i2 = ck3Var.d.w;
        if (ck3Var.s == 0 && x3() && ck3Var.a.getChildCount() == 0 && ck3Var.w == 2) {
            ((a66) ck3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        ck3Var.d.getClass();
        ck3Var.d.Q();
        int b = ck3Var.d.b();
        if (b == 1 && i2 == 1 && ck3Var.d.d(0) == 5) {
            ck3Var.b(true);
        } else {
            ck3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                ck3Var.E.b(i2);
            }
        }
        try {
            ck3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? ck3Var.x : null);
        } catch (Exception e) {
            yc4.g(e, true);
        }
        L2(ck3Var);
    }

    public final void O2() {
        ga2 ga2Var = this.A1;
        if (ga2Var != null) {
            ga2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + gl.M(9.0f) + gl.M(7.0f));
        }
    }

    public final void O3() {
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.T0 != 10) {
            if (ce7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(ks2.l("destroyAfterSelect", true)));
                return;
            }
        }
        if (this.E2 != null) {
            ArrayList arrayList = this.K2;
            if (arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                arrayList2.add(qg7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.E2.q(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
        }
    }

    public final void O4() {
        boolean z;
        if (this.O == 0.0f || (z = this.L)) {
            return;
        }
        float f = z ? -q3() : 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.I3, f));
        animatorSet.setInterpolator(t43.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void P2() {
        ck3 ck3Var;
        float o3 = o3(true);
        rj3 rj3Var = this.A0;
        if (rj3Var != null) {
            boolean z = rj3Var.getAlpha() != o3;
            float S1 = gl.S1(0.98f, 1.0f, o3);
            this.A0.setAlpha(o3);
            this.A0.setScaleX(S1);
            this.A0.setScaleY(S1);
            this.A0.setVisibility(o3 > 0.0f ? 0 : 8);
            if (z && (ck3Var = this.f0[0]) != null) {
                ck3Var.a.requestLayout();
            }
        }
        n5();
    }

    public final void P3() {
        ce7.s1(this.currentAccount).Y3.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P4(int i) {
        yg4 yg4Var;
        rj3 rj3Var = this.A0;
        if (rj3Var == null) {
            r5(true, true);
            rj3Var = this.A0;
            if (rj3Var == null) {
                return;
            }
        }
        int tabsCount = rj3Var.getTabsCount() - 1;
        ArrayList T0 = getMessagesController().T0();
        int i2 = 0;
        while (true) {
            if (i2 >= T0.size()) {
                break;
            }
            if (((id7) T0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        rj3 rj3Var2 = this.A0;
        if (tabsCount < 0) {
            rj3Var2.getClass();
        } else if (tabsCount < rj3Var2.getTabsCount()) {
            yg4Var = (yg4) rj3Var2.h.get(tabsCount);
            if (yg4Var != null) {
                rj3 rj3Var3 = this.A0;
                ArrayList arrayList = rj3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                rj3Var3.i((yg4) b00.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            ck3[] ck3VarArr = this.f0;
            if (ck3VarArr == null || ck3VarArr.length <= 0 || ck3VarArr[0].h != yg4Var.a) {
                this.A0.i(yg4Var, tabsCount);
                return;
            }
            return;
        }
        yg4Var = null;
        if (yg4Var != null) {
        }
    }

    public final void Q2() {
        float f = this.n.e;
        float S1 = gl.S1(0.2f, 1.0f, f);
        mi3 mi3Var = this.E1;
        if (mi3Var != null) {
            mi3Var.setScaleX(S1);
            this.E1.setScaleY(S1);
            this.E1.setAlpha(f);
            this.E1.setVisibility(f > 0.0f ? 0 : 8);
        }
        ga2 ga2Var = this.A1;
        if (ga2Var != null) {
            ga2Var.setAlpha(f);
            this.A1.setVisibility(f > 0.0f ? 0 : 8);
            this.A1.getFadeView().setAlpha(f);
            this.A1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void Q3(hd[] hdVarArr) {
        pp2.e(hdVarArr, this, this.currentAccount, this.b3);
    }

    public final void Q4(boolean z, boolean z2) {
        ui3 ui3Var = this.H3;
        if (ui3Var == null || !ui3Var.c()) {
            int i = (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) ? 1 : 0;
            int i2 = (!this.L || z2 || this.F0.g()) ? 0 : -gl.M(81.0f);
            ck3[] ck3VarArr = this.f0;
            if (!z) {
                ck3VarArr[0].c.g1(i, i2);
                O4();
            } else {
                lx6 lx6Var = ck3VarArr[0].r;
                lx6Var.b = 1;
                lx6Var.k(i, i2, false, false);
                O4();
            }
        }
    }

    public final void R2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float s3 = 1.0f - s3();
        wq4.d(this.actionBar.getBackButton(), Math.max(this.w3, f * s3 * (1.0f - this.c.e)));
    }

    public final void R3(hd hdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        if (tLObject == null) {
            ij.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(ep7.v1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
        jt jtVar = new jt((Object) this, j, (byte) 14);
        Pattern pattern = ij.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = pdc.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            nrb.X(textView, pqb.j5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((sc6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            rb0 rb0Var = new rb0((kqb) null);
            rb0Var.s(gl.M(12.0f));
            de0 de0Var = new de0(parentActivity);
            de0Var.setRoundRadius(gl.M(20.0f));
            frameLayout.addView(de0Var, que.d(40, 40.0f, (sc6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            me4.w(textView2, pqb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((sc6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(sc6.M0(2131748991, null));
            boolean z = sc6.a0;
            frameLayout.addView(textView2, que.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, que.d(-2, -2.0f, (sc6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                rb0Var.p(chat);
                de0Var.g(chat, rb0Var);
            } else if (cec.B(user)) {
                rb0Var.p = 0.8f;
                rb0Var.f(12);
                de0Var.n(null, null, rb0Var, user);
            } else if (user.id == e2) {
                rb0Var.p = 0.8f;
                rb0Var.f(1);
                de0Var.n(null, null, rb0Var, user);
            } else {
                rb0Var.p = 1.0f;
                rb0Var.q(user);
                de0Var.g(user, rb0Var);
            }
            textView.setText(gl.T2(str));
            alertDialog$Builder.j(sc6.M0(2131749011, null), new m0(jtVar, (byte) 10));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void R4(String str, boolean z) {
        j5(true, false, true, false);
        cz9 cz9Var = this.Z;
        if (cz9Var != null) {
            cz9Var.b(true);
        }
        qj3 qj3Var = this.Y;
        if (qj3Var != null) {
            qj3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void S2() {
        wq4.d(this.h0, mqb.C(this.j0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void S3(float f, ValueAnimator valueAnimator) {
        this.f0[0].setTranslationY((1.0f - this.w3) * f);
        this.w3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.w3);
            }
        }
        Z2();
        R2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void S4(float f) {
        this.d0 = f;
        for (ck3 ck3Var : this.f0) {
            zj3 zj3Var = ck3Var.a;
            for (int i = 0; i < zj3Var.getChildCount(); i++) {
                View childAt = zj3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= ck3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void T2() {
        wq4.d(this.g0, mqb.C(kha.r.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void T3() {
        if (this.f0 == null) {
            return;
        }
        if (this.U1 || this.isPaused) {
            this.S3 = true;
            return;
        }
        this.S3 = false;
        getMessagesController().h5(null);
        M4(false);
    }

    public final void T4(boolean z, boolean z2) {
        if (this.f0 == null || this.U1 == z) {
            return;
        }
        byte b = 0;
        if (z) {
            this.T1 = new ArrayList(n3(this.currentAccount, this.f0[0].s, this.Y2, false));
        } else {
            this.T1 = null;
        }
        this.U1 = z;
        ck3 ck3Var = this.f0[0];
        ck3Var.d.H = z;
        if (z || !z2) {
            return;
        }
        boolean e0 = ck3Var.a.e0();
        ck3[] ck3VarArr = this.f0;
        if (e0) {
            ck3VarArr[0].a.post(new ah3(this, b));
        } else {
            ck3VarArr[0].d.f();
        }
    }

    public final void U2() {
        wq4.d(this.k0, mqb.C(this.T0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - s3(), 1.0f - this.c.e));
        ri3 ri3Var = this.F0;
        if (ri3Var != null) {
            ri3Var.invalidate();
        }
    }

    public final void U3(int i, gv5 gv5Var) {
        if (this.currentAccount != i) {
            gv5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            xj3 xj3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence = this.H2;
            ki3 ki3Var = this.D1;
            CharSequence fieldText = ki3Var != null ? ki3Var.getFieldText() : null;
            launchActivity.N0(i);
            dk3 dk3Var = new dk3(this.arguments);
            dk3Var.E2 = xj3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    dk3Var.X4(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        dk3Var.H2 = null;
                    } else {
                        dk3Var.H2 = charSequence;
                        dk3Var.G2 = null;
                        dk3Var.F2 = null;
                        if (dk3Var.D1 != null) {
                            dk3Var.C2(fieldText);
                        } else {
                            dk3Var.b4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                dk3Var.F2 = null;
            } else {
                dk3Var.F2 = arrayList;
                dk3Var.G2 = null;
                dk3Var.O2 = false;
                if (dk3Var.D1 != null) {
                    dk3Var.C2(fieldText);
                } else {
                    dk3Var.b4 = fieldText;
                }
            }
            launchActivity.u0(dk3Var, false, true);
        }
    }

    public final void U4(boolean z) {
        ck3 ck3Var;
        if (kha.o() <= 1 || !l96.e(32768)) {
            return;
        }
        ck3[] ck3VarArr = this.f0;
        if (z) {
            if (ck3VarArr != null && (ck3Var = ck3VarArr[0]) != null) {
                ck3Var.setLayerType(2, null);
                this.f0[0].setClipChildren(false);
                this.f0[0].setClipToPadding(false);
                this.f0[0].a.setClipChildren(false);
            }
            a aVar = this.actionBar;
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
        if (ck3VarArr != null) {
            int i = 0;
            while (true) {
                ck3[] ck3VarArr2 = this.f0;
                if (i >= ck3VarArr2.length) {
                    break;
                }
                ck3 ck3Var2 = ck3VarArr2[i];
                if (ck3Var2 != null) {
                    ck3Var2.setLayerType(0, null);
                    ck3Var2.setClipChildren(true);
                    ck3Var2.setClipToPadding(true);
                    ck3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        ri3 ri3Var = this.F0;
        if (ri3Var != null) {
            ri3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    @Override // org.telegram.ui.ActionBar.e, jk6
    public final boolean V(MotionEvent motionEvent, boolean z) {
        ui3 ui3Var;
        sb sbVar;
        rj3 rj3Var;
        if (!this.s3 && (((ui3Var = this.H3) == null || !ui3Var.c()) && (((sbVar = this.L0) == null || sbVar.getVisibility() != 0) && ((rj3Var = this.A0) == null || !rj3Var.n)))) {
            if (motionEvent.getY() < this.actionBar.getMeasuredHeight() || (this.X && getMessagesController().E3())) {
                return true;
            }
            rj3 rj3Var2 = this.A0;
            boolean z2 = rj3Var2 == null || rj3Var2.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getFirstTabId();
            rj3 rj3Var3 = this.A0;
            boolean z3 = rj3Var3 == null || rj3Var3.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getLastTabId();
            kha.m(this.currentAccount);
            if (!z) {
                return z2;
            }
            if (z3 && !z2) {
                return true;
            }
        }
        return false;
    }

    public final void V2() {
        wq4.d(this.m0, mqb.C(this.b.e, 1.0f - s3(), 1.0f - this.c.e, this.d.e));
    }

    public final /* synthetic */ void V3() {
        ce7.s1(this.currentAccount).j0(null);
    }

    public final void V4(float f) {
        ck3[] ck3VarArr = this.f0;
        if (ck3VarArr != null) {
            int paddingTop = ck3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                ck3[] ck3VarArr2 = this.f0;
                if (i >= ck3VarArr2.length) {
                    break;
                }
                ck3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.O) {
            return;
        }
        this.O = f;
        w21 w21Var = this.q3;
        if (w21Var != null) {
            w21Var.l();
        }
        if (this.G3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
            ym ymVar = this.G3;
            float f2 = (int) f;
            float f3 = ymVar.f;
            ymVar.h = f2;
            ymVar.setTranslationY(f3 + f2);
            this.G3.setAlpha(bwe.a(currentActionBarHeight, 0.0f, 1.0f));
            this.G3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        Z2();
        this.fragmentView.invalidate();
    }

    public final void W2() {
        sb sbVar;
        boolean z = !this.l2 && ((sbVar = this.L0) == null || sbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8);
        jj3 jj3Var = this.K3;
        if (jj3Var != null) {
            ((kk6) jj3Var.b).F.a(z, true);
        }
    }

    public final /* synthetic */ void W3() {
        if (this.h4.g()) {
            ce7.s1(this.currentAccount).v4(0L, "USERPIC_SETUP");
            p5();
        }
    }

    public final void W4(float f) {
        this.z1 = f;
        w5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (kha.o() != 0) {
            l96.e(32768);
        }
        n5();
    }

    public final void X2() {
        R2();
        wq4.d(this.l0, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e));
        S2();
        V2();
        T2();
        U2();
    }

    public final void X3(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        if (i != 102) {
            J4(arrayList, i, false, false, null);
            return;
        }
        getMessagesController().j0 = true;
        J4(arrayList, i, false, false, z ? hashSet : null);
        ce7 messagesController = getMessagesController();
        messagesController.j0 = false;
        messagesController.getNotificationCenter().k(ep7.r, Boolean.TRUE);
        getMessagesController().H(this.Y2);
        int i2 = this.Y2;
        if (i2 == 0 || n3(this.currentAccount, this.f0[0].s, i2, false).size() != 0) {
            return;
        }
        this.f0[0].a.setEmptyView(null);
        this.f0[0].x.setVisibility(4);
        finishFragment();
    }

    public final void X4(CharSequence charSequence, String str) {
        if (str == null || str.isEmpty()) {
            this.G2 = null;
            this.H2 = null;
            return;
        }
        this.G2 = str;
        this.H2 = null;
        this.F2 = null;
        if (this.D1 != null) {
            C2(charSequence);
        } else {
            this.b4 = charSequence;
        }
    }

    public final void Y2() {
        String M0 = sc6.M0(s3() > 0.5f ? 2131745426 : 2131745533, null);
        this.Y.r.setContentDescription(M0);
        this.Y.r.setHint(M0);
    }

    public final void Y3(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        z3(false);
        if (i == 103 && fd2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || fd2.t0(chat2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            chat2 = chat;
        }
        if (i == 102 && (i4 = this.Y2) != 0 && n3(this.currentAccount, this.f0[0].s, i4, false).size() == 1) {
            this.f0[0].x.setVisibility(4);
        }
        int i5 = -1;
        if (i == 102) {
            T4(true, true);
            if (this.T1 != null) {
                i3 = 0;
                while (i3 < this.T1.size()) {
                    if (((TLRPC.Dialog) this.T1.get(i3)).id == j) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            i3 = -1;
            H2();
            i2 = i3;
        } else {
            i2 = -1;
        }
        UndoView v3 = v3();
        if (v3 != null) {
            v3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new Runnable() { // from class: oh3
                @Override // java.lang.Runnable
                public final void run() {
                    dk3.this.I4(i, j, chat2, z, z2);
                }
            });
        }
        ArrayList arrayList2 = new ArrayList(n3(this.currentAccount, this.f0[0].s, this.Y2, false));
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
            if (i2 < 0 || i5 >= 0 || (arrayList = this.T1) == null) {
                T4(false, true);
                return;
            }
            arrayList.remove(i2);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void Y4(float f) {
        if (kha.o() <= 0) {
            boolean z = g11.a;
            return;
        }
        if (this.d4 != f) {
            boolean z2 = true;
            if (kha.o() > 1 && l96.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-gl.M(40.0f));
                ri3 ri3Var = this.F0;
                if (ri3Var != null) {
                    ri3Var.setTranslationX(f2);
                }
                qj3 qj3Var = this.Y;
                if (qj3Var != null) {
                    qj3Var.setTranslationX(f2);
                }
                ui3 ui3Var = this.H3;
                if (ui3Var == null || ui3Var.getFragmentView() == null || this.E) {
                    return;
                }
                this.H3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -gl.M(4.0f);
            float f4 = 1.0f - this.d4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            ri3 ri3Var2 = this.F0;
            if (ri3Var2 != null) {
                ri3Var2.setScaleX(f6);
                this.F0.setScaleY(f6);
                this.F0.setTranslationX(f5);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            qj3 qj3Var2 = this.Y;
            if (qj3Var2 != null) {
                qj3Var2.setTranslationX(f5);
                this.Y.setScaleX(f6);
                this.Y.setScaleY(f6);
            }
            ui3 ui3Var2 = this.H3;
            if (ui3Var2 == null || ui3Var2.getFragmentView() == null) {
                return;
            }
            if (!this.E) {
                this.H3.getFragmentView().setScaleX(f6);
                this.H3.getFragmentView().setScaleY(f6);
                this.H3.getFragmentView().setTranslationX(f5);
            }
            this.H3.getFragmentView().setPivotX(0.0f);
            this.H3.getFragmentView().setPivotY(0.0f);
        }
    }

    public final void Z2() {
        if (this.Y == null) {
            return;
        }
        float a = 1.0f - bwe.a(((-this.O) - q3()) / gl.M(48.0f), 0.0f, 1.0f);
        float max = (this.T0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.w3, this.h.e)) * Math.max(this.b.e, (1.0f - s3()) * a);
        this.Y.setAlpha(max);
        this.Y.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final /* synthetic */ void Z3() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", pdc.h(this.currentAccount).e());
        presentFragment(new cv1(bundle));
    }

    public final void Z4(ck3 ck3Var, float f) {
        if (this.U != f) {
            this.U = f;
            byte b = 0;
            if (f == 0.0f) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            ck3Var.a.setViewsOffset(f);
            ck3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= gl.M(90.0f) || this.V) {
                return;
            }
            ri3 ri3Var = this.F0;
            ValueAnimator valueAnimator = ri3Var.I0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                ri3Var.i(ri3Var.q0, true);
                this.V = true;
                getOrCreateStoryViewer().t(new lh3(this, b));
            }
        }
    }

    public final void a3() {
        if (this.a0 != null) {
            float f = (this.b0 != null ? 1.0f : 0.0f) * this.b.e;
            float S1 = gl.S1(0.98f, 1.0f, f);
            this.a0.setScaleX(S1);
            this.a0.setScaleY(S1);
            this.a0.setAlpha(f);
            this.a0.setVisibility(f > 0.0f ? 0 : 8);
        }
        llc llcVar = this.b0;
        fm0 fm0Var = this.s;
        if (llcVar != null) {
            float f2 = 1.0f - fm0Var.e;
            llcVar.setAlpha(f2);
            this.b0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        oi4 oi4Var = this.c0;
        if (oi4Var != null) {
            float f3 = fm0Var.e;
            oi4Var.setAlpha(f3);
            this.c0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final void a4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        ot6 d0 = ot6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new y87((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void a5() {
        getContactsController().B();
        yr yrVar = new yr(getParentActivity(), this.currentAccount, getResourceProvider(), new fe3(this, r1, (byte) 2), new ih3(r1, (byte) 0));
        nx0 i = km8.i(getParentActivity(), false, 1, getResourceProvider());
        i.O = yrVar;
        i.U0 = (byte) 49;
        i.show();
        nx0[] nx0VarArr = {i};
        i.L(pqb.h5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.Zk));
        hashSet.add(Integer.valueOf(pqb.Yk));
        hashSet.add(Integer.valueOf(pqb.dl));
        hashSet.add(Integer.valueOf(pqb.cl));
        hashSet.add(Integer.valueOf(pqb.bl));
        hashSet.add(Integer.valueOf(pqb.al));
        hashSet.add(Integer.valueOf(pqb.Ti));
        hashSet.add(Integer.valueOf(pqb.g8));
        hashSet.add(Integer.valueOf(pqb.Ne));
        hashSet.add(Integer.valueOf(pqb.Jj));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.Me));
        hashSet.add(Integer.valueOf(pqb.Le));
        hashSet.add(Integer.valueOf(pqb.Ke));
        hashSet.add(Integer.valueOf(pqb.Je));
        hashSet.add(Integer.valueOf(pqb.yj));
        hashSet.add(Integer.valueOf(pqb.wj));
        hashSet.add(Integer.valueOf(pqb.xj));
        hashSet.add(Integer.valueOf(pqb.T8));
        hashSet.add(Integer.valueOf(pqb.f9));
        hashSet.add(Integer.valueOf(pqb.W8));
        hashSet.add(Integer.valueOf(pqb.V8));
        hashSet.add(Integer.valueOf(pqb.U8));
        hashSet.add(Integer.valueOf(pqb.S9));
        hashSet.add(Integer.valueOf(pqb.R9));
        hashSet.add(Integer.valueOf(pqb.g9));
        hashSet.add(Integer.valueOf(pqb.m9));
        hashSet.add(Integer.valueOf(pqb.Zl));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.e9));
        hashSet.add(Integer.valueOf(pqb.d9));
        hashSet.add(Integer.valueOf(pqb.c9));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.M7));
        hashSet.add(Integer.valueOf(pqb.N7));
        hashSet.add(Integer.valueOf(pqb.h9));
        hashSet.add(Integer.valueOf(pqb.n9));
        hashSet.add(Integer.valueOf(pqb.l9));
        hashSet.add(Integer.valueOf(pqb.Y8));
        hashSet.add(Integer.valueOf(pqb.o9));
        hashSet.add(Integer.valueOf(pqb.j9));
        hashSet.add(Integer.valueOf(pqb.k9));
        hashSet.add(Integer.valueOf(pqb.L7));
        hashSet.add(Integer.valueOf(pqb.b8));
        hashSet.add(Integer.valueOf(pqb.a8));
        hashSet.add(Integer.valueOf(pqb.Z7));
        hashSet.add(Integer.valueOf(pqb.Y7));
        hashSet.add(Integer.valueOf(pqb.X7));
        hashSet.add(Integer.valueOf(pqb.W7));
        hashSet.add(Integer.valueOf(pqb.V7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.K7));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.p6));
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.k7));
        hashSet.add(Integer.valueOf(pqb.qk));
        hashSet.add(Integer.valueOf(pqb.Z5));
        hashSet.add(Integer.valueOf(pqb.B9));
        hashSet.add(Integer.valueOf(pqb.z9));
        hashSet.add(Integer.valueOf(pqb.A9));
        hashSet.add(Integer.valueOf(pqb.y9));
        hashSet.add(Integer.valueOf(pqb.x9));
        hashSet.add(Integer.valueOf(pqb.w9));
        hashSet.add(Integer.valueOf(pqb.v9));
        hashSet.add(Integer.valueOf(pqb.u9));
        hashSet.add(Integer.valueOf(pqb.t9));
        hashSet.add(Integer.valueOf(pqb.s9));
        hashSet.add(Integer.valueOf(pqb.r9));
        hashSet.add(Integer.valueOf(pqb.q9));
        hashSet.add(Integer.valueOf(pqb.p9));
        hashSet.add(Integer.valueOf(pqb.i9));
        hashSet.add(Integer.valueOf(pqb.Z8));
        hashSet.add(Integer.valueOf(pqb.X8));
        hashSet.add(Integer.valueOf(pqb.b9));
        hashSet.add(Integer.valueOf(pqb.a9));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.U9));
        hashSet.add(Integer.valueOf(pqb.T9));
        hashSet.add(Integer.valueOf(pqb.yi));
        hashSet.add(Integer.valueOf(pqb.I5));
        hashSet.add(Integer.valueOf(pqb.E8));
        hashSet.add(Integer.valueOf(pqb.G8));
    }

    public final void b3(boolean z) {
        if (this.D0 == null || this.actionBar == null) {
            return;
        }
        int i = gl.n;
        int measuredHeight = this.actionBar.getMeasuredHeight() + gl.M(this.a) + (this.b0 != null ? gl.M(50.0f) : 0);
        gk3 gk3Var = this.L1;
        int c = measuredHeight + (gk3Var != null ? (int) gk3Var.c(gl.M(7.0f)) : 0);
        kj3 kj3Var = this.D0;
        SparseArray sparseArray = kj3Var.h;
        kj3Var.X0 = c;
        kj3Var.Y0 = i;
        ry9 ry9Var = kj3Var.b0;
        if (z) {
            ry9Var.t1(0, c, 0, i);
        } else {
            ry9Var.setPadding(0, c, 0, i);
        }
        kj3Var.P0.j(kj3Var.X0, kj3Var.Y0, z);
        mz9 mz9Var = kj3Var.c0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mz9Var.getLayoutParams();
        int i2 = marginLayoutParams.topMargin;
        int i3 = kj3Var.X0;
        if (i2 != i3 || marginLayoutParams.bottomMargin != kj3Var.Y0) {
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = kj3Var.Y0;
            mz9Var.requestLayout();
        }
        zz9.R(kj3Var.i0, kj3Var.l0, kj3Var.X0, kj3Var.Y0, z);
        zz9.R(kj3Var.n0, kj3Var.q0, kj3Var.X0, kj3Var.Y0, z);
        zz9.R(kj3Var.u0, kj3Var.x0, kj3Var.X0, kj3Var.Y0, z);
        ol8 ol8Var = kj3Var.s0;
        int i4 = kj3Var.X0;
        int i5 = kj3Var.Y0;
        ol8Var.setClipToPadding(false);
        hcc hccVar = ol8Var.c;
        ol8Var.K = z;
        ol8Var.setPadding(0, i4, 0, i5);
        if (z) {
            hccVar.t1(0, i4, 0, i5);
        } else {
            hccVar.setPadding(0, i4, 0, i5);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) hccVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i4;
        marginLayoutParams2.bottomMargin = -i5;
        ol8Var.K = false;
        ky9 ky9Var = kj3Var.J0;
        if (ky9Var != null) {
            ky9Var.b(kj3Var.X0, kj3Var.Y0, z);
        }
        int size = sparseArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) sparseArray.valueAt(i6);
            if (view instanceof vh4) {
                ((vh4) view).j(kj3Var.X0, kj3Var.Y0, z);
            }
        }
        for (int i7 = 0; i7 < kj3Var.getChildCount(); i7++) {
            if (kj3Var.getChildAt(i7) instanceof vh4) {
                ((vh4) kj3Var.getChildAt(i7)).j(kj3Var.X0, kj3Var.Y0, z);
            }
        }
    }

    public final /* synthetic */ void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ce7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new fn0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0132, code lost:
    
        if ((r25.size() + r11.h.size()) > 100) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b5(xf3 xf3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        int i;
        LinearLayout linearLayout;
        dk3 dk3Var;
        char c;
        long j3;
        id7 id7Var;
        boolean[] zArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        Object[] objArr;
        ?? r5;
        dk3 dk3Var2;
        long j4;
        boolean z3;
        int i2;
        boolean z4;
        Object[] objArr2;
        int i3;
        int i4;
        int i5;
        int i6;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
        final long j5;
        int i7;
        boolean z5;
        int i8;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
        ArrayList arrayList2;
        cj3 cj3Var;
        a8 a8Var;
        boolean z6;
        final dk3 dk3Var3 = this;
        int i9 = ep7.s;
        boolean Y = fd2.Y(xf3Var.h2);
        byte b2 = 0;
        if (!xf3Var.W()) {
            long dialogId = xf3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = xf3Var.getMessageId();
            if (!fg3.B(dialogId)) {
                if (fg3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (dk3Var3.a3 == 0 || ((b = pp2.b(dk3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat M0 = dk3Var3.getMessagesController().M0(Long.valueOf(-dialogId));
                        if (messageId == 0 || M0 == null || M0.migrated_to == null) {
                            j2 = dialogId;
                        } else {
                            bundle.putLong("migrated_to", dialogId);
                            j2 = -M0.migrated_to.channel_id;
                        }
                        bundle.putLong("chat_id", -j2);
                    }
                }
                if (messageId != 0) {
                    bundle.putInt("message_id", messageId);
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Long.valueOf(dialogId));
                boolean z7 = dk3Var3.a3 == j && dk3Var3.getMessagesController().l4.P0.f && dk3Var3.getMessagesController().L0 && dk3Var3.getMessagesController().G0 != null && dk3Var3.getMessagesController().G0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(dk3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    cj3 cj3Var2 = new cj3(dk3Var3.getParentActivity(), b2);
                    LinearLayout linearLayout3 = new LinearLayout(dk3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    cj3Var2.addView(linearLayout3);
                    int size = dk3Var3.getMessagesController().G0.size();
                    int i10 = 0;
                    a8 a8Var2 = null;
                    while (i10 < size) {
                        final id7 id7Var2 = (id7) dk3Var3.getMessagesController().G0.get(i10);
                        if (id7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                            final boolean a = id7Var2.a(k5.a(dk3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList E0 = xh4.E0(dk3Var3, id7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            a8 a8Var3 = new a8(2, null, dk3Var3.getParentActivity(), false, false);
                            a8Var3.setChecked(a);
                            String str = id7Var2.b;
                            TextPaint paint = a8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            i7 = size;
                            Spannable A5 = y57.A5(yv3.m(str, paint.getFontMetricsInt(), false, null, 0), id7Var2.c, a8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            a8Var3.setEmojiCacheType(id7Var2.n ? 26 : 0);
                            a8Var3.j(A5, 0, new oo4(dk3Var3.getParentActivity(), R.drawable.msg_folders, id7Var2.m));
                            a8Var3.getTextView().setEmojiColor(dk3Var3.getThemedColor(pqb.Fi));
                            a8Var3.setMinimumWidth(ep7.p2);
                            z5 = Y;
                            i8 = i10;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            arrayList2 = arrayList4;
                            cj3Var = cj3Var2;
                            a8Var = a8Var3;
                            z6 = z7;
                            dialogId = j5;
                            a8Var.setOnClickListener(new View.OnClickListener() { // from class: uh3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    id7 id7Var3 = id7Var2;
                                    LongSparseIntArray longSparseIntArray = id7Var3.j;
                                    dk3 dk3Var4 = dk3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = E0;
                                    long j7 = j5;
                                    if (z8) {
                                        id7Var3.h.remove(Long.valueOf(j7));
                                        id7Var3.i.add(Long.valueOf(j7));
                                        kg4.y0(id7Var3, id7Var3.g, id7Var3.b, id7Var3.c, id7Var3.n, id7Var3.m, id7Var3.h, id7Var3.i, longSparseIntArray, false, false, true, true, false, dk3Var4, null);
                                        dk3Var4.v3().k(j7, 21, Integer.valueOf(arrayList6.size()), id7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                id7Var3.i.remove(arrayList6.get(i11));
                                            }
                                            id7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            kg4.y0(id7Var3, id7Var3.g, id7Var3.b, id7Var3.c, id7Var3.n, id7Var3.m, id7Var3.h, id7Var3.i, longSparseIntArray, false, false, true, true, false, dk3Var4, null);
                                            id7Var3 = id7Var3;
                                        }
                                        dk3Var4.v3().k(j6, 20, Integer.valueOf(arrayList5.size()), id7Var3, null, null);
                                    }
                                    dk3Var4.z3(true);
                                    dk3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(a8Var);
                            dk3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            cj3Var2 = cj3Var;
                            a8Var2 = a8Var;
                            Y = z5;
                            z7 = z6;
                            size = i7;
                            i10 = i8 + 1;
                            arrayList3 = arrayList2;
                        }
                        arrayList2 = arrayList3;
                        i7 = size;
                        z5 = Y;
                        i8 = i10;
                        a8Var = a8Var2;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        cj3Var = cj3Var2;
                        z6 = z7;
                        dialogId = j5;
                        dk3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        cj3Var2 = cj3Var;
                        a8Var2 = a8Var;
                        Y = z5;
                        z7 = z6;
                        size = i7;
                        i10 = i8 + 1;
                        arrayList3 = arrayList2;
                    }
                    arrayList = arrayList3;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr6 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                    z = Y;
                    z2 = z7;
                    a8 a8Var4 = a8Var2;
                    i = 8;
                    cj3 cj3Var3 = cj3Var2;
                    if (a8Var4 != null) {
                        a8Var4.n(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    } else {
                        j8 j8Var = new j8(pqb.H8, getResourceProvider(), getParentActivity());
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        a8 a8Var5 = new a8(getParentActivity(), true, false);
                        a8Var5.j(sc6.M0(2131753741, null), R.drawable.ic_ab_back, null);
                        a8Var5.setMinimumWidth(ep7.p2);
                        a8Var5.setOnClickListener(new vh3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr6, (byte) 0));
                        linearLayout2.addView(a8Var5);
                        linearLayout2.addView(j8Var, que.o(-1, 8));
                        linearLayout2.addView(cj3Var3);
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    }
                } else {
                    arrayList = arrayList3;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                    z = Y;
                    z2 = z7;
                    i = 8;
                    linearLayout = null;
                }
                Object[] objArr3 = new e[1];
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, z2 ? 3 : 2, getResourceProvider(), getParentActivity());
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0] = actionBarPopupWindow$ActionBarPopupWindowLayout;
                if (z2) {
                    int[] iArr = {actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout)};
                    a8 a8Var6 = new a8(getParentActivity(), true, false);
                    a8Var6.j(sc6.M0(2131750769, null), R.drawable.msg_addfolder, null);
                    a8Var6.setMinimumWidth(ep7.p2);
                    a8Var6.setOnClickListener(new se3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new qt2(objArr3, (byte) 25));
                }
                if (z) {
                    dk3Var = this;
                    c = 0;
                } else {
                    a8 a8Var7 = new a8(getParentActivity(), !z2, false);
                    if (xf3Var.getHasUnread()) {
                        a8Var7.j(sc6.M0(2131748427, null), R.drawable.msg_markread, null);
                    } else {
                        a8Var7.j(sc6.M0(2131748426, null), R.drawable.msg_markunread, null);
                    }
                    a8Var7.setMinimumWidth(ep7.p2);
                    dk3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    a8Var7.setOnClickListener(new cg(dk3Var, xf3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) dk3Var.getMessagesController().R.f(dialogId);
                int i11 = dk3Var.f0[c].s;
                boolean z8 = (i11 == 7 || i11 == i) && (!dk3Var.actionBar.z() || dk3Var.actionBar.A(null));
                if (z8) {
                    j3 = dialogId;
                    id7Var = dk3Var.getMessagesController().N[dk3Var.f0[0].s == i ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    id7Var = null;
                }
                if (dk3Var.G3(dialog)) {
                    zArr = zArr2;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    objArr = objArr3;
                    r5 = 0;
                } else {
                    ArrayList W0 = dk3Var.getMessagesController().W0(dk3Var.Y2);
                    int size2 = W0.size();
                    int i12 = 0;
                    int i13 = 0;
                    int i14 = 0;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr7 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    while (true) {
                        if (i12 >= size2) {
                            zArr = zArr2;
                            z4 = z8;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                            objArr2 = objArr3;
                            break;
                        }
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) W0.get(i12);
                        zArr = zArr2;
                        if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                            z4 = z8;
                            if (!dk3Var.G3(dialog2)) {
                                i6 = size2;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                                objArr2 = objArr3;
                                if (!dk3Var.getMessagesController().G2(dialog2.id, false)) {
                                    break;
                                }
                                i12++;
                                z8 = z4;
                                size2 = i6;
                                zArr2 = zArr;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr7 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                                objArr3 = objArr2;
                            } else {
                                i6 = size2;
                                if (fg3.B(dialog2.id)) {
                                    i14++;
                                } else {
                                    i13++;
                                }
                            }
                        } else {
                            z4 = z8;
                            i6 = size2;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                        objArr2 = objArr3;
                        i12++;
                        z8 = z4;
                        size2 = i6;
                        zArr2 = zArr;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr7 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                        objArr3 = objArr2;
                    }
                    if (dialog == null || dk3Var.G3(dialog)) {
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                    } else {
                        boolean B = fg3.B(j3);
                        int i15 = !B ? 1 : 0;
                        if (id7Var == null || !id7Var.h.contains(Long.valueOf(j3))) {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 0;
                        } else {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 1;
                        }
                    }
                    int f = (!z4 || id7Var == null) ? (dk3Var.Y2 == 0 && id7Var == null) ? dk3Var.getUserConfig().p() ? dk3Var.getMessagesController().l4.g1.f() : dk3Var.getMessagesController().l4.f1.f() : dk3Var.getUserConfig().p() ? dk3Var.getMessagesController().e3 : dk3Var.getMessagesController().d3 : 100 - id7Var.h.size();
                    boolean z9 = i4 + i14 <= f && (i5 + i13) - i3 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                    objArr = objArr2;
                }
                if (zArr[r5]) {
                    a8 a8Var8 = new a8(dk3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (dk3Var.G3(dialog)) {
                        a8Var8.j(sc6.M0(2131743491, null), R.drawable.msg_unpin, null);
                    } else {
                        a8Var8.j(sc6.M0(2131746964, null), R.drawable.msg_pin, null);
                    }
                    a8Var8.setMinimumWidth(ep7.p2);
                    long j7 = j3;
                    yn0 yn0Var = new yn0(dk3Var, id7Var, dialog, j7, (byte) 2);
                    dk3Var2 = dk3Var;
                    j4 = j7;
                    a8Var8.setOnClickListener(yn0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var8);
                } else {
                    dk3Var2 = dk3Var;
                    j4 = j3;
                }
                if (fg3.D(j4) && cec.D(dk3Var2.getMessagesController().X1(Long.valueOf(j4)))) {
                    z3 = true;
                    i2 = 0;
                } else {
                    a8 a8Var9 = new a8(dk3Var2.getParentActivity(), false, false);
                    if (dk3Var2.getMessagesController().p2(j4, 0L, null)) {
                        a8Var9.j(sc6.M0(2131743496, null), R.drawable.msg_unmute, null);
                    } else {
                        a8Var9.j(sc6.M0(2131748060, null), R.drawable.msg_mute, null);
                    }
                    a8Var9.setMinimumWidth(ep7.p2);
                    z3 = true;
                    a8Var9.setOnClickListener(new ly(dk3Var2, j4, true ? 1 : 0));
                    i2 = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var9);
                }
                if (z) {
                    if (dk3Var2.p2 != null) {
                        dk3Var2.getNotificationCenter().k(i9, new Object[i2]);
                    }
                    dk3Var2.L4();
                    dk3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    dk3 dk3Var4 = new dk3(bundle2);
                    Point point = gl.q;
                    if (point.x > point.y) {
                        objArr[0] = dk3Var4;
                        dk3Var2.presentFragmentAsPreview(dk3Var4);
                        return false;
                    }
                    objArr[0] = dk3Var4;
                    dk3Var2.presentFragmentAsPreviewWithMenu(dk3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                    return false;
                }
                a8 a8Var10 = new a8(dk3Var2.getParentActivity(), i2, z3);
                a8Var10.setIconColor(dk3Var2.getThemedColor(pqb.p7));
                int i16 = pqb.q7;
                a8Var10.setTextColor(dk3Var2.getThemedColor(i16));
                a8Var10.h(0.12f, i16);
                a8Var10.j(sc6.M0(2131751555, null), R.drawable.msg_delete, null);
                a8Var10.setMinimumWidth(ep7.p2);
                a8Var10.setOnClickListener(new se3(dk3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var10);
                if (!dk3Var2.getMessagesController().C(bundle, dk3Var2, null, null)) {
                    return false;
                }
                if (dk3Var2.p2 != null) {
                    dk3Var2.getNotificationCenter().k(i9, new Object[0]);
                }
                dk3Var2.L4();
                dk3Var2.parentLayout.setHighlightActionButtons(true);
                cv1 cv1Var = new cv1(bundle);
                Point point2 = gl.q;
                if (point2.x > point2.y) {
                    objArr[0] = cv1Var;
                    dk3Var2.presentFragmentAsPreview(cv1Var);
                    return true;
                }
                objArr[0] = cv1Var;
                dk3Var2.presentFragmentAsPreviewWithMenu(cv1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                cv1Var.ha = true;
                try {
                    cv1Var.p1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (xf3Var.getCurrentDialogFolderId() == 1) {
            A4(xf3Var);
            return false;
        }
        return false;
    }

    public final void c3() {
        if (this.L1 != null) {
            float S1 = gl.S1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(S1);
            this.L1.setScaleY(S1);
            this.L1.setVisibility(0);
        }
    }

    public final void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            b0d.a(getParentActivity(), new ft(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
        } else {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        }
    }

    public final void c5(boolean z) {
        byte b = 1;
        this.c.a(z, true);
        if (this.n0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.V3;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.V3 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.V3 = animatorSet2;
        animatorSet2.setDuration(180L);
        r7 r7Var = this.n0;
        if (z) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setSelected(false);
            Drawable background = this.n0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.n0, (Property<r7, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.V3.playTogether(arrayList);
        this.V3.addListener(new aj3(this, z, b));
        this.V3.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        rj3 rj3Var;
        if (this.H3.c()) {
            return false;
        }
        return this.T0 != 3 || (rj3Var = this.A0) == null || rj3Var.getVisibility() != 0 || this.A0.L <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.H3.c()) {
            return super.closeLastFragment();
        }
        this.H3.a();
        kj3 kj3Var = this.D0;
        if (kj3Var == null) {
            return true;
        }
        kj3Var.T();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        x10 x10Var = new x10(this, context, this.resourceProvider, (byte) 2);
        x10Var.setAllowOverlayTitle(true);
        x10Var.H0 = true;
        if (x10Var.G0 == null) {
            b6 b6Var = new b6(x10Var.getContext(), (byte) 0);
            x10Var.G0 = b6Var;
            x10Var.addView(b6Var);
        }
        nrb.l(x10Var, 3, pqb.t8, getResourceProvider());
        nrb.a(x10Var, pqb.z8, getResourceProvider(), true);
        nrb.l(x10Var, 1, pqb.v8, getResourceProvider());
        nrb.b(x10Var, pqb.y8, getResourceProvider(), true);
        if (x10Var.z1 == null) {
            c6 c6Var = new c6(x10Var, x10Var.getContext(), x10Var.K0, x10Var.P0);
            x10Var.z1 = c6Var;
            c6Var.setClipChildren(false);
            x10Var.addView(x10Var.z1);
        }
        x10Var.getAdditionalSubTitleOverlayContainer().setTranslationX(gl.M(4.0f));
        x10Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-gl.M(3.0f));
        if (!this.inPreviewMode && (!gl.P1() || this.Y2 == 0 || E3())) {
            return x10Var;
        }
        x10Var.setOccupyStatusBar(false);
        return x10Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bd2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c25  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c4e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c90  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ca6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0ccf  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d86  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0de4  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e1b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0da0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c56  */
    /* JADX WARN: Type inference failed for: r0v100, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r0v178, types: [l99, zj3] */
    /* JADX WARN: Type inference failed for: r0v27, types: [ga2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r3v18, types: [l7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v269, types: [android.view.ViewGroup, r7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v22, types: [ll0] */
    /* JADX WARN: Type inference failed for: r5v40, types: [l99, zj3] */
    /* JADX WARN: Type inference failed for: r5v41, types: [l99, zj3] */
    /* JADX WARN: Type inference failed for: r5v42, types: [androidx.recyclerview.widget.RecyclerView, zj3] */
    /* JADX WARN: Type inference failed for: r9v40, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        float f;
        byte b;
        float f2;
        float f3;
        cv1 cv1Var;
        rj3 rj3Var;
        qj3 qj3Var;
        qj3 qj3Var2;
        gk3 gk3Var;
        xj3 xj3Var;
        int i;
        TLRPC.UserProfilePhoto userProfilePhoto;
        ?? r9;
        Context context2 = context;
        ?? r11 = 0;
        ?? r112 = 0;
        ?? r113 = 0;
        this.l2 = false;
        this.m2 = false;
        this.W = false;
        this.X0 = null;
        this.A0 = null;
        ArrayList arrayList = this.K2;
        arrayList.clear();
        this.n3 = ViewConfiguration.get(context2).getScaledMaximumFlingVelocity();
        byte b2 = 1;
        gl.d3(new zf1(context2, b2));
        this.P1 = null;
        this.N1 = null;
        this.O1 = null;
        this.S1 = null;
        this.L1 = null;
        r6 u = this.actionBar.u();
        u.setTranslationX(-gl.M(5.0f));
        r7 a = u.a(0, R.drawable.outline_header_search);
        a.N();
        this.k0 = a;
        a.setOnClickListener(new fh3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.T0 == 2 || (E3() && n3(this.currentAccount, this.T0, this.Y2, false).isEmpty())) {
            this.k0.setVisibility(8);
        }
        this.k0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.n2 && this.p2 == null && this.Y2 == 0 && this.a3 == 0) {
            int i2 = pqb.t8;
            int themedColor = getThemedColor(i2);
            int i3 = pqb.v8;
            r7 r7Var = new r7(context2, themedColor, getThemedColor(i3));
            this.n0 = r7Var;
            r7Var.setText(sc6.L0(2131751311).toUpperCase());
            if (this.n0.getTextView() != null) {
                nrb.X(this.n0.getTextView(), i3, getResourceProvider());
            }
            r7 r7Var2 = this.n0;
            nrb.R(r7Var2, r7Var2.getBackground(), null, nrb.M(i2), getResourceProvider());
            this.actionBar.addView(this.n0, que.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.n0.setOnClickListener(new fh3(this, b4));
            this.n0.setAlpha(0.0f);
            this.n0.setVisibility(8);
            this.o0 = new iz8(context2);
            a8 a8Var = new a8(this.resourceProvider, context2, false, true);
            this.p0 = a8Var;
            a8Var.setItemHeight(56);
            this.p0.j(sc6.L0(2131748351), 0, this.o0);
            this.p0.setContentDescription(sc6.L0(2131746320));
            r7 a2 = u.a(1, R.drawable.outline_header_lock_24);
            this.g0 = a2;
            a2.setContentDescription(sc6.L0(2131754808));
            ?? d = u.d(3, new ColorDrawable(0));
            this.h0 = d;
            yq3 yq3Var = new yq3(context2, this.currentAccount);
            this.i0 = yq3Var;
            d.addView(yq3Var);
            this.h0.setContentDescription(sc6.L0(2131751300));
            this.h0.setVisibility(8);
            v5(false, false);
        }
        qj3 qj3Var3 = new qj3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.Y = qj3Var3;
        qj3Var3.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        if (this.T0 == 0) {
            r7 a3 = u.a(-47, R.drawable.avd_speed);
            this.m0 = a3;
            gl.C2(a3);
            this.m0.setOnClickListener(new fh3(this, b3));
            this.Y.a(this.m0);
            this.Y.updateColors();
        }
        byte b6 = 5;
        this.Y.setCloseButtonOnClickListener(new lh3(this, b6));
        this.Y.r.setOnFocusChangeListener(new ts0(this, b6));
        ?? r3 = this.Y.r;
        byte b7 = 10;
        cz9 cz9Var = new cz9(r3, new q10(this, b7));
        this.Z = cz9Var;
        r3.addTextChangedListener(cz9Var);
        this.Y.setSearchFiltersListener(new gj3(this));
        this.Z.a();
        if (this.T0 == 0) {
            r7 a4 = u.a(4, R.drawable.ic_ab_other);
            this.l0 = a4;
            a4.setContentDescription(sc6.L0(2131754834));
            this.l0.setOnClickListener(new fh3(this, (byte) 9));
            this.l0.setOnLongClickListener(new kh3(this, b5));
        }
        this.k0.setSearchFieldHint(sc6.L0(2131745556));
        this.k0.setContentDescription(sc6.L0(2131745556));
        if (this.n2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.T0;
            if (i4 == 16) {
                this.actionBar.setTitle(sc6.L0(2131753085));
            } else if (this.O0) {
                this.actionBar.setTitle(sc6.L0(2131745971));
            } else if (this.P0) {
                this.actionBar.setTitle(sc6.L0(2131746148));
            } else if (i4 == 3 && this.h2 == null) {
                this.actionBar.setTitle(sc6.L0(2131750527));
            } else if (i4 == 10) {
                this.actionBar.setTitle(sc6.L0(2131745388));
            } else if (i4 == 14) {
                boolean z = this.C2;
                if (!z || this.B2 || this.x2 || this.A2) {
                    boolean z2 = this.B2;
                    if (!z2 || z || this.x2 || this.A2) {
                        boolean z3 = this.x2;
                        if (z3 && !z2 && !z && !this.A2) {
                            this.actionBar.setTitle(sc6.L0(2131752082));
                        } else if (!this.A2 || z2 || z || z3) {
                            this.actionBar.setTitle(sc6.L0(2131745389));
                        } else {
                            this.actionBar.setTitle(sc6.L0(2131752092));
                        }
                    } else {
                        this.actionBar.setTitle(sc6.L0(2131752067));
                    }
                } else {
                    this.actionBar.setTitle(sc6.L0(2131752094));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.H;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(sc6.L0(2131752094));
                        } else {
                            aVar.setTitle(sc6.L0(2131752067));
                        }
                    } else {
                        this.actionBar.setTitle(sc6.L0(2131752067));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(sc6.L0(2131752092));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(sc6.L0(2131752082));
                    } else {
                        aVar2.setTitle(sc6.L0(2131745389));
                    }
                }
            }
            nrb.h(pqb.d6, getResourceProvider(), this.actionBar);
        } else {
            if (this.p2 != null || this.Y2 != 0 || this.a3 != 0) {
                ?? r4 = this.actionBar;
                gd0 gd0Var = new gd0(false);
                this.g1 = gd0Var;
                r4.setBackButtonDrawable(gd0Var);
            }
            if (this.Y2 != 0) {
                this.actionBar.setTitle(sc6.L0(2131754121));
            } else if (this.a3 != 0) {
                this.actionBar.setTitle(fg3.l(this.b3));
                this.actionBar.setAdditionalTextLeft(gl.M(28.0f));
                this.e3 = new rb0(this.b3);
                de0 de0Var = new de0(getContext());
                this.d3 = de0Var;
                de0Var.setRoundRadius(gl.M(11.0f));
                this.d3.g(this.b3, this.e3);
                this.actionBar.addView(this.d3, que.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                tl tlVar = new tl(gl.M(26.0f), null);
                this.F3 = tlVar;
                tlVar.a = true;
                Drawable e = b00.e(context2, R.drawable.telegram_logo_2);
                this.E3 = e;
                e.setBounds(0, gl.M(2.0f), this.E3.getIntrinsicWidth(), this.E3.getIntrinsicHeight() + gl.M(2.0f));
                Drawable drawable = this.E3;
                int themedColor2 = getThemedColor(pqb.Xl);
                this.C4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.E3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.M(spannableStringBuilder, this.F3);
                A5(pdc.h(this.currentAccount).f(), false);
            }
            if (this.Y2 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new lh3(this, (byte) 6));
        int i5 = this.T0;
        if (((i5 == 0 && !this.n2) || i5 == 3) && this.Y2 == 0 && this.a3 == 0 && TextUtils.isEmpty(this.p2)) {
            rj3 rj3Var2 = new rj3(this, context2, this.resourceProvider);
            this.A0 = rj3Var2;
            rj3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.A0.setDelegate(new uj3(this, context2));
        }
        int i6 = 17;
        if (this.t2 && pdc.c() > 1) {
            this.F1 = u.g(11, 0, gl.M(56.0f));
            rb0 rb0Var = new rb0();
            rb0Var.s(gl.M(12.0f));
            de0 de0Var2 = new de0(context2);
            de0Var2.setRoundRadius(gl.M(18.0f));
            this.F1.addView(de0Var2, que.e(36, 36, 17));
            this.F1.setOnClickListener(new fh3(this, b7));
            this.F1.setOnLongClickListener(new kh3(this, (byte) 2));
            TLRPC.User f4 = getUserConfig().f();
            rb0Var.q(f4);
            ImageReceiver imageReceiver = de0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            de0Var2.k(io5.m(i7, 1, f4), "50_50", io5.n(f4), "50_50", (f4 == null || (userProfilePhoto = f4.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? rb0Var : r9, f4);
        }
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 13));
        wj3 wj3Var = new wj3(this, context2);
        this.fragmentView = wj3Var;
        this.y4 = new th3(this, wj3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.Y2 == 0 && this.a3 == 0 && (((i = this.T0) == 0 && !this.n2) || i == 3)) ? 2 : 1;
        this.f0 = new ck3[i8];
        int i9 = 0;
        while (true) {
            byte b8 = 12;
            if (i9 >= i8) {
                break;
            }
            ck3 ck3Var = new ck3(this, context2);
            wj3Var.addView(ck3Var, que.c(-1.0f, -1));
            ck3Var.s = this.T0;
            this.f0[i9] = ck3Var;
            pl4 pl4Var = new pl4(context2);
            ck3Var.x = pl4Var;
            pl4Var.setViewType(7);
            ck3Var.x.setVisibility(8);
            ck3Var.addView(ck3Var.x, que.e(-2, -2, i6));
            zj3 zj3Var = new zj3(this, context2, ck3Var);
            ck3Var.a = zj3Var;
            this.glassEngine.b(zj3Var);
            zj3 zj3Var2 = ck3Var.a;
            ck3Var.b = new kp(zj3Var2);
            zj3Var2.setAllowStopHeaveOperations(true);
            ck3Var.a.setAccessibilityEnabled(r11);
            ck3Var.a.s1(r11, true);
            ck3Var.a.setClipToPadding(r11);
            ck3Var.a.setPivotY(0.0f);
            if (this.T0 == 15) {
                nrb.h(pqb.a7, getResourceProvider(), ck3Var.a);
            }
            ck3Var.y = new bi3(ck3Var.a, ck3Var);
            ck3Var.a.setVerticalScrollBarEnabled(true);
            ck3Var.a.setInstantClick(true);
            di3 di3Var = new di3(this, ck3Var);
            ck3Var.c = di3Var;
            di3Var.i1(1);
            ck3Var.a.setLayoutManager(ck3Var.c);
            ck3Var.a.setVerticalScrollbarPosition(sc6.a0 ? 1 : 2);
            ck3Var.addView(ck3Var.a, que.c(-1.0f, -1));
            ck3Var.a.setOnItemClickListener(new w72((Object) this, (Object) ck3Var, (byte) 25));
            ck3Var.a.setOnItemLongClickListener(new uy6((Object) this, (Object) ck3Var, (byte) 22));
            ck3Var.f = new bk3(this, ck3Var);
            ck3Var.E = new q89(ck3Var.a, r11);
            mv5 mv5Var = new mv5(ck3Var.f);
            ck3Var.e = mv5Var;
            mv5Var.h(ck3Var.a);
            ck3Var.a.setOnScrollListener(new fi3(this, ck3Var, wj3Var));
            ck3Var.w = kha.m1 ? (byte) 2 : r11;
            if (ck3Var.n == null && this.Y2 == 0 && this.a3 == 0) {
                ck3Var.n = new gi3(sc6.L0(2131754715), sc6.L0(2131754717), ck3Var);
                boolean x3 = x3();
                gi3 gi3Var = ck3Var.n;
                if (x3) {
                    gi3Var.g();
                } else {
                    gi3Var.b();
                }
                ck3Var.n.X = ck3Var.w != 0 ? true : r11;
            }
            wj3 wj3Var2 = wj3Var;
            int i10 = i9;
            int i11 = i8;
            hi3 hi3Var = new hi3(this, this, context, ck3Var.s, this.Y2, this.n2, arrayList, this.currentAccount, this.H, ck3Var);
            context2 = context;
            ck3Var.d = hi3Var;
            hi3Var.L = ck3Var.a;
            hi3Var.R = this.v2;
            if (ck3Var.s == 3) {
                hi3Var.n = getMessagesController().k5() && (xj3Var = this.E2) != null && xj3Var.E();
            }
            if (gl.P1()) {
                long j = this.r2.a;
                if (j != 0) {
                    ck3Var.d.s = j;
                }
            }
            hi3 hi3Var2 = ck3Var.d;
            hi3Var2.M = ck3Var.n;
            ck3Var.a.setAdapter(hi3Var2);
            ck3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? ck3Var.x : null);
            lx6 lx6Var = new lx6(ck3Var.a, ck3Var.c);
            ck3Var.r = lx6Var;
            lx6Var.c = true;
            lx6Var.d = true;
            lx6Var.n = new gh3(this, b8);
            if (i10 != 0) {
                this.f0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            wj3Var = wj3Var2;
            i8 = i11;
            i6 = 17;
            r11 = 0;
        }
        wj3 wj3Var3 = wj3Var;
        byte b9 = 3;
        fk3 fk3Var = new fk3(context2);
        this.M1 = fk3Var;
        int i12 = pqb.d6;
        fk3Var.setColor(pqb.u0(i12));
        wj3Var3.addView(this.M1, que.e(-1, 100, 48));
        this.C0 = wj3Var3.getChildCount();
        oy9 oy9Var = new oy9((Activity) getContext());
        this.a0 = oy9Var;
        wj3Var3.addView(oy9Var, que.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        oy9 oy9Var2 = this.a0;
        ol0 n = awd.n(this.resourceProvider);
        ?? r5 = this.w4;
        jl0 b10 = r5.b(oy9Var2, n);
        km8.r(b10, gl.M(18.0f), 6.666f);
        this.a0.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
        this.a0.setBlurredBackground(b10);
        oi4 oi4Var = new oi4(getParentActivity(), null);
        this.c0 = oi4Var;
        oi4Var.setPadding(0, gl.M(3.0f), 0, gl.M(3.0f));
        oi4 oi4Var2 = this.c0;
        oi4Var2.i3 = false;
        oi4Var2.setOnItemClickListener(new hh3(this, b2));
        this.a0.addView(this.c0, que.e(-1, -1, 48));
        wq4 wq4Var = new wq4(this.resourceProvider, context2, true);
        this.v0 = wq4Var;
        wq4Var.setContentDescription(sc6.L0(2131744204));
        this.v0.setImageResource(R.drawable.outline_fab_story_24);
        this.v0.setOnClickListener(new fh3(this, (byte) 20));
        wj3Var3.addView(this.v0, wq4.c());
        wq4 wq4Var2 = new wq4(context2, this.resourceProvider);
        this.u0 = wq4Var2;
        wj3Var3.addView(wq4Var2, wq4.b());
        this.u0.setOnClickListener(new fh3(this, (byte) 28));
        if (!E3() && this.T0 == 0 && ce7.s1(this.currentAccount).Y3.getBoolean("storyhint", true)) {
            jh5 jh5Var = new jh5(context2, 2);
            jh5Var.r(8.0f);
            jh5Var.d = 8000L;
            jh5Var.j(true);
            jh5Var.h = gl.M(165.0f);
            jh5Var.q(true);
            f = 8.0f;
            jh5Var.u(gl.H2(sc6.L0(2131744361), jeb.l(context2), "%s"));
            jh5Var.o(1.0f, -40.0f);
            jh5Var.i(getThemedColor(pqb.wj));
            jh5Var.r0 = new lh3(this, (byte) 13);
            this.q0 = jh5Var;
            wj3Var3.addView(jh5Var, que.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        } else {
            f = 8.0f;
        }
        B5();
        this.b0 = null;
        if (this.n2 || this.T0 != 0) {
            b = 4;
            f2 = 72.0f;
            if (this.T0 == 3 || d3()) {
                ga2 ga2Var = new ga2(context2);
                this.A1 = ga2Var;
                ga2Var.setClipChildren(false);
                ?? r0 = this.A1;
                s5d s5dVar = this.w;
                r0.setWindowInsetsProvider(s5dVar);
                ga2 ga2Var2 = this.A1;
                ga2Var2.setInputIslandBubbleDrawable(r5.b(ga2Var2, awd.n(this.resourceProvider)));
                ga2 ga2Var3 = this.A1;
                ga2Var3.setUnderKeyboardBackgroundDrawable(this.u4.b(ga2Var3, awd.n(this.resourceProvider)));
                rl0 rl0Var = new rl0(this.x4.b(this.A1, null));
                if (!kha.f() || l96.e(262144)) {
                    rl0Var.b(gl.M(72.0f), true);
                }
                this.A1.setBackgroundWithFadeDrawable(rl0Var);
                FrameLayout inputIslandBubbleContainer = this.A1.getInputIslandBubbleContainer();
                this.B1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.C1 = this.A1.getInAppKeyboardBubbleContainer();
                ki3 ki3Var = this.D1;
                if (ki3Var != null) {
                    ki3Var.g1();
                }
                ki3 ki3Var2 = new ki3(this, getParentActivity(), wj3Var3);
                this.D1 = ki3Var2;
                ki3Var2.setInAppInsetsController(s5dVar);
                this.D1.i6 = false;
                wj3Var3.setClipChildren(false);
                wj3Var3.setClipToPadding(false);
                ki3 ki3Var3 = this.D1;
                ki3Var3.h6 = false;
                ki3Var3.X2 = !gl.E && ((cv1Var = ki3Var3.E3) == null || !cv1Var.isInBubbleMode());
                this.D1.G1(false, false, false);
                this.D1.R1(true, false);
                this.D1.o2.setPadding(0, gl.M(1.0f), gl.M(20.0f), 0);
                f3 = 0.0f;
                this.D1.getSendButton().setAlpha(0.0f);
                this.D1.setViewParentForEmoji(this.C1);
                this.B1.addView(this.D1, que.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                wj3Var3.addView(this.A1.getFadeView(), que.c(-1.0f, -1));
                wj3Var3.addView(this.A1, que.c(-1.0f, -1));
                if (y3() || this.G2 != null || this.H2 != null) {
                    C2(this.b4);
                    this.b4 = null;
                }
                this.D1.setDelegate(new li3(this));
                mi3 mi3Var = new mi3(this, context2, this.resourceProvider);
                this.E1 = mi3Var;
                int M = gl.M(52.0f);
                int M2 = gl.M(38.0f);
                mi3Var.L = M;
                mi3Var.M = M2;
                mi3 mi3Var2 = this.E1;
                float M3 = gl.M(7.0f);
                float M4 = gl.M(f);
                mi3Var2.P = M3;
                mi3Var2.Q = M4;
                mi3 mi3Var3 = this.E1;
                mi3Var3.t0 = true;
                wj3Var3.addView(mi3Var3, que.e(ep7.u1, 50, 85));
                this.E1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.E1.setOnClickListener(new fh3(this, b));
                this.E1.setOnLongClickListener(new kh3(this, (byte) 0));
                this.E1.setVisibility(8);
                this.E1.setScaleX(0.2f);
                this.E1.setScaleY(0.2f);
                this.E1.setAlpha(0.0f);
                ck9.p(this.G1, gl.M(12.0f));
                rj3Var = this.A0;
                if (rj3Var != null) {
                    jl0 b11 = r5.b(rj3Var, awd.r(this.resourceProvider));
                    km8.r(b11, gl.M(18.0f), 6.666f);
                    this.A0.setPadding(0, gl.M(7.0f), 0, gl.M(7.0f));
                    this.A0.setBlurredBackground(b11);
                    this.A0.l(new lh3(this, (byte) 2), new lh3(this, b));
                    wj3Var3.addView(this.A0, que.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                qj3Var = this.Y;
                if (qj3Var != null) {
                    qj3Var.setupBlurredBackground(r5.b(qj3Var, awd.n(this.resourceProvider)));
                }
                ri3 ri3Var = new ri3(this, context2, this, this.currentAccount, E3() ? 1 : 0);
                this.F0 = ri3Var;
                ri3Var.setActionBar(this.actionBar);
                this.F0.setMenuItemsOffset(!E3() ? gl.M(68.0f) : gl.O(16.66f));
                ri3 ri3Var2 = this.F0;
                ri3Var2.m0 = false;
                ri3Var2.setVisibility(8);
                this.N = false;
                this.M = false;
                this.L = false;
                if (this.n2 && this.T0 == 3) {
                    ce7.s1(this.currentAccount).I1();
                }
                wj3Var3.addView(this.actionBar, que.c(-2.0f, -1));
                if (!this.n2) {
                    ym ymVar = new ym(context2);
                    this.G3 = ymVar;
                    wj3Var3.addView(ymVar, que.e(20, 20, 51));
                }
                qj3Var2 = this.Y;
                if (qj3Var2 != null) {
                    wj3Var3.addView(qj3Var2, que.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.y0 = wj3Var3.getChildCount();
                UndoView[] undoViewArr = this.z0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.X) {
                    this.actionBar.getTitlesContainer().setTranslationX(gl.M(4.0f));
                    nrb.d(this.actionBar, pqb.Xl, getResourceProvider());
                }
                if (this.Y2 == 0 || this.a3 != 0) {
                    this.f0[0].a.setGlowColor(getThemedColor(i12));
                    nrb.b(this.actionBar, pqb.O8, getResourceProvider(), false);
                    nrb.a(this.actionBar, pqb.N8, getResourceProvider(), false);
                    this.actionBar.L(getThemedColor(pqb.Q8), false);
                    this.actionBar.L(getThemedColor(pqb.R8), true);
                }
                if (!this.n2 && this.T0 == 0) {
                    sb sbVar = new sb((byte) 12, context2, this);
                    this.L0 = sbVar;
                    sbVar.setForeground(new ColorDrawable(en2.o(getThemedColor(i12), 100)));
                    this.L0.setFocusable(false);
                    this.L0.setImportantForAccessibility(2);
                    this.L0.setOnClickListener(new fh3(this, (byte) 6));
                    this.L0.setVisibility(8);
                    wj3Var3.addView(this.L0, que.c(-1.0f, -1));
                }
                this.h1.setColor(getThemedColor(i12));
                this.s3 = false;
                if (this.p2 == null) {
                    j5(true, false, false, false);
                    this.Y.r.setText(this.p2);
                    this.Y.r.setSelection(this.p2.length());
                } else if (this.q2 != null) {
                    j5(true, false, false, true);
                    this.Z.b(true);
                    this.Y.r.setText(this.q2);
                    this.Y.r.setSelection(this.q2.length());
                    this.q2 = null;
                    qj3 qj3Var4 = this.Y;
                    if (qj3Var4 != null) {
                        qj3Var4.setTranslationY(t3() + (-gl.M(36.0f)));
                    }
                } else {
                    j5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                this.actionBar.setDrawBlurBackground(wj3Var3);
                this.H3 = new ui3(this, context2, wj3Var3, context2);
                r5(true, false);
                this.H3.setOpenProgress(f3);
                wj3Var3.addView(this.F0, que.c(81.0f, -1));
                wj3Var3.addView(this.H3, que.c(-1.0f, -1));
                this.G0 = new ek3(context2);
                gk3Var = this.L1;
                if (gk3Var != null) {
                    wj3Var3.addView(gk3Var, que.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.a3 != 0 && this.T0 != 3 && fd2.c(this.b3)) {
                    fn2 fn2Var = new fn2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) sc6.L0(2131751946));
                    spannableStringBuilder2.setSpan(fn2Var, 0, 1, 33);
                    d51 d51Var = new d51(context2, this.resourceProvider);
                    this.w0 = d51Var;
                    d51Var.f();
                    this.w0.setText(spannableStringBuilder2);
                    this.w0.setOnClickListener(new se3(this, new hd[1], b9));
                    mz1 mz1Var = new mz1(getContext());
                    this.x0 = mz1Var;
                    mz1Var.setupColorKey(pqb.a7);
                    this.x0.setFadeZoneBottom(gl.M(f2) + gl.n);
                    this.x0.setFadeHeightBottom(gl.M(24.0f));
                    wj3Var3.addView(this.x0, que.g());
                    wj3Var3.addView(this.w0, que.f(48.0f, -1, 80, gl.M(12.0f), 0, gl.M(12.0f), gl.M(12.0f) + gl.n));
                }
                D5(false);
                u5(false);
                a3();
                X2();
                Z2();
                Y2();
                W2();
                Q2();
                this.Y.setBlurredBackgroundVisibility(this.b.e);
                sz4 sz4Var = this.glassEngine;
                sz4Var.a = new gh3(this, (byte) 6);
                sz4Var.d = new d05(gl.M(48.0f));
                View view = this.fragmentView;
                gh3 gh3Var = new gh3(this, (byte) 7);
                WeakHashMap weakHashMap = zjc.a;
                rjc.i(view, gh3Var);
                return this.fragmentView;
            }
        } else {
            gk3 gk3Var2 = new gk3(context2);
            this.L1 = gk3Var2;
            byte b12 = 17;
            gk3Var2.setOnAnimatedHeightChangedListener(new lh3(this, b12));
            jl0 a5 = r5.a(this.L1);
            a5.q(awd.n(this.resourceProvider));
            a5.r(gl.M(7.0f));
            f2 = 72.0f;
            this.L1.setPadding(gl.M(11.0f), gl.M(21.0f), gl.M(11.0f), gl.M(21.0f));
            this.L1.setBlurredBackground(a5);
            this.L1.setDefaultRadiusDp(this.a3 != 0 ? 18 : 24);
            FrameLayout frameLayout = new FrameLayout(context2);
            this.I1 = frameLayout;
            this.L1.addView(frameLayout);
            this.L1.i(5, this.I1);
            this.L1.h(this.I1);
            this.L1.j(this.I1, true, false);
            FrameLayout frameLayout2 = new FrameLayout(context2);
            this.K1 = frameLayout2;
            this.L1.addView(frameLayout2);
            b = 4;
            this.L1.i(4, this.K1);
            this.L1.h(this.K1);
            this.L1.j(this.K1, true, false);
            ii3 ii3Var = new ii3(this, context2, this, (byte) 0);
            this.H1 = ii3Var;
            this.I1.addView(ii3Var);
            ii3 ii3Var2 = new ii3(this, context2, this, (byte) 1);
            this.J1 = ii3Var2;
            this.K1.addView(ii3Var2);
            this.L1.setCallFragmentContextView(this.J1);
            dl3 dl3Var = new dl3(context2);
            this.O1 = dl3Var;
            dl3Var.setBackground(pqb.L0(false));
            p5();
            a71.b0(new bh3(this, (byte) 0));
            a71.k0(new t82(this, b12));
            this.L1.addView(this.O1);
            if (this.a3 != 0) {
                to2 to2Var = new to2(this.resourceProvider, context2, true);
                this.S1 = to2Var;
                to2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, sc6.L0(2131751852), null, false);
                this.S1.setUnreadMode(true);
                this.S1.setBackground(pqb.L0(false));
                this.S1.setOnClickListener(new fh3(this, b9));
                this.L1.addView(this.S1);
                K2(false);
            }
        }
        f3 = 0.0f;
        rj3Var = this.A0;
        if (rj3Var != null) {
        }
        qj3Var = this.Y;
        if (qj3Var != null) {
        }
        ri3 ri3Var3 = new ri3(this, context2, this, this.currentAccount, E3() ? 1 : 0);
        this.F0 = ri3Var3;
        ri3Var3.setActionBar(this.actionBar);
        this.F0.setMenuItemsOffset(!E3() ? gl.M(68.0f) : gl.O(16.66f));
        ri3 ri3Var22 = this.F0;
        ri3Var22.m0 = false;
        ri3Var22.setVisibility(8);
        this.N = false;
        this.M = false;
        this.L = false;
        if (this.n2) {
            ce7.s1(this.currentAccount).I1();
        }
        wj3Var3.addView(this.actionBar, que.c(-2.0f, -1));
        if (!this.n2) {
        }
        qj3Var2 = this.Y;
        if (qj3Var2 != null) {
        }
        this.y0 = wj3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.z0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.X) {
        }
        if (this.Y2 == 0) {
        }
        this.f0[0].a.setGlowColor(getThemedColor(i12));
        nrb.b(this.actionBar, pqb.O8, getResourceProvider(), false);
        nrb.a(this.actionBar, pqb.N8, getResourceProvider(), false);
        this.actionBar.L(getThemedColor(pqb.Q8), false);
        this.actionBar.L(getThemedColor(pqb.R8), true);
        if (!this.n2) {
            sb sbVar2 = new sb((byte) 12, context2, this);
            this.L0 = sbVar2;
            sbVar2.setForeground(new ColorDrawable(en2.o(getThemedColor(i12), 100)));
            this.L0.setFocusable(false);
            this.L0.setImportantForAccessibility(2);
            this.L0.setOnClickListener(new fh3(this, (byte) 6));
            this.L0.setVisibility(8);
            wj3Var3.addView(this.L0, que.c(-1.0f, -1));
        }
        this.h1.setColor(getThemedColor(i12));
        this.s3 = false;
        if (this.p2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        this.actionBar.setDrawBlurBackground(wj3Var3);
        this.H3 = new ui3(this, context2, wj3Var3, context2);
        r5(true, false);
        this.H3.setOpenProgress(f3);
        wj3Var3.addView(this.F0, que.c(81.0f, -1));
        wj3Var3.addView(this.H3, que.c(-1.0f, -1));
        this.G0 = new ek3(context2);
        gk3Var = this.L1;
        if (gk3Var != null) {
        }
        if (this.a3 != 0) {
            fn2 fn2Var2 = new fn2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) sc6.L0(2131751946));
            spannableStringBuilder22.setSpan(fn2Var2, 0, 1, 33);
            d51 d51Var2 = new d51(context2, this.resourceProvider);
            this.w0 = d51Var2;
            d51Var2.f();
            this.w0.setText(spannableStringBuilder22);
            this.w0.setOnClickListener(new se3(this, new hd[1], b9));
            mz1 mz1Var2 = new mz1(getContext());
            this.x0 = mz1Var2;
            mz1Var2.setupColorKey(pqb.a7);
            this.x0.setFadeZoneBottom(gl.M(f2) + gl.n);
            this.x0.setFadeHeightBottom(gl.M(24.0f));
            wj3Var3.addView(this.x0, que.g());
            wj3Var3.addView(this.w0, que.f(48.0f, -1, 80, gl.M(12.0f), 0, gl.M(12.0f), gl.M(12.0f) + gl.n));
        }
        D5(false);
        u5(false);
        a3();
        X2();
        Z2();
        Y2();
        W2();
        Q2();
        this.Y.setBlurredBackgroundVisibility(this.b.e);
        sz4 sz4Var2 = this.glassEngine;
        sz4Var2.a = new gh3(this, (byte) 6);
        sz4Var2.d = new d05(gl.M(48.0f));
        View view2 = this.fragmentView;
        gh3 gh3Var2 = new gh3(this, (byte) 7);
        WeakHashMap weakHashMap2 = zjc.a;
        rjc.i(view2, gh3Var2);
        return this.fragmentView;
    }

    public boolean d3() {
        return this.T0 == 10;
    }

    public final /* synthetic */ void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        xw0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void d5() {
        if (this.B0 || !getMessagesController().L0 || !getMessagesController().n3 || this.A0 == null || !getMessagesController().T0().isEmpty() || this.isPaused || !getUserConfig().Q || this.inPreviewMode) {
            return;
        }
        SharedPreferences e1 = ce7.e1();
        if (e1.getBoolean("filterhint", false)) {
            return;
        }
        e1.edit().putBoolean("filterhint", true).apply();
        gl.e3(new ah3(this, (byte) 2), 1000L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x058c, code lost:
    
        if (fd2.S(r1.K0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // ap7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        id7 id7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        sz9 sz9Var;
        sz9 sz9Var2;
        int i5;
        boolean z2;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == ep7.r) {
            if (this.f0 == null || this.U1) {
                return;
            }
            int i9 = 0;
            while (true) {
                ck3[] ck3VarArr = this.f0;
                if (i9 >= ck3VarArr.length) {
                    break;
                }
                ck3 ck3Var = ck3VarArr[i9];
                boolean H42 = H4(ck3Var);
                if (this.B3 && H42) {
                    gl.e3(new lv2(this, ck3Var, objArr, (byte) 5), 160L);
                } else {
                    int length = objArr.length;
                    N4(ck3Var);
                }
                i9++;
            }
            rj3 rj3Var = this.A0;
            if (rj3Var != null && rj3Var.getVisibility() == 0) {
                this.A0.d();
            }
            E5(-1, true);
            this.B3 = false;
            return;
        }
        if (i == ep7.t5) {
            F5(0, true);
            ck3[] ck3VarArr2 = this.f0;
            if (ck3VarArr2 != null) {
                for (ck3 ck3Var2 : ck3VarArr2) {
                    if (ck3Var2.getVisibility() == 0 && H4(ck3Var2)) {
                        lh3 lh3Var = this.T3;
                        gl.r(lh3Var);
                        gl.e3(lh3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == ep7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a3 != chatFull.id) {
                return;
            }
            this.c3 = chatFull;
            K2(false);
            if (this.f0 == null || this.U1) {
                return;
            }
            while (true) {
                ck3[] ck3VarArr3 = this.f0;
                if (i6 >= ck3VarArr3.length) {
                    return;
                }
                N4(ck3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == ep7.d2) {
                rj3 rj3Var2 = this.A0;
                if (rj3Var2 == null || rj3Var2.getVisibility() != 0) {
                    return;
                }
                rj3 rj3Var3 = this.A0;
                int defaultTabId = rj3Var3.getDefaultTabId();
                fu fuVar = rj3Var3.G;
                ArrayList arrayList2 = rj3Var3.h;
                int i10 = rj3Var3.n0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                yg4 yg4Var = (yg4) arrayList2.get(i10);
                if (yg4Var.d == rj3Var3.K.q(yg4Var.a) || rj3Var3.K.q(yg4Var.a) < 0) {
                    return;
                }
                fuVar.k1();
                if (rj3Var3.o0.get(i10) != yg4Var.a(true) || rj3Var3.j0) {
                    rj3Var3.j0 = true;
                    rj3Var3.requestLayout();
                    fuVar.setItemAnimator(rj3Var3.u0);
                    s20 s20Var = rj3Var3.J;
                    if (s20Var != null) {
                        s20Var.f();
                    }
                    rj3Var3.N = 0;
                    yg4 e = rj3Var3.e();
                    if (e != null) {
                        e.b(sc6.M0(2131750764, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        rj3Var3.N = ck9.w(24.0f, ((yg4) arrayList2.get(i11)).a(true), rj3Var3.N);
                    }
                    return;
                }
                return;
            }
            if (i == ep7.c5) {
                F5(0, true);
                return;
            }
            if (i == ep7.b5) {
                F5(0, true);
                return;
            }
            if (i == ep7.l4) {
                if (this.f0 != null) {
                    int i12 = 0;
                    while (true) {
                        ck3[] ck3VarArr4 = this.f0;
                        if (i12 >= ck3VarArr4.length) {
                            break;
                        }
                        zj3 zj3Var = ck3VarArr4[i12].a;
                        if (zj3Var != null) {
                            for (int i13 = 0; i13 < zj3Var.getChildCount(); i13++) {
                                View childAt = zj3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                rj3 rj3Var4 = this.A0;
                if (rj3Var4 != null) {
                    rj3Var4.getTabsContainer().k1();
                    return;
                }
                return;
            }
            if (i == ep7.L4) {
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.o(true);
                    return;
                }
                return;
            }
            if (i == ep7.D4) {
                v5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                F5(num.intValue(), true);
                rj3 rj3Var5 = this.A0;
                if (rj3Var5 != null && rj3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = ce7.s5;
                    if ((intValue & 256) != 0) {
                        this.A0.d();
                    }
                }
                if (this.a3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = ce7.s5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.a3));
                        this.b3 = M0;
                        this.actionBar.setTitle(fg3.l(M0));
                        this.d3.g(this.b3, this.e3);
                    }
                }
                if (this.f0 != null) {
                    for (int i16 = 0; i16 < this.f0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = ce7.s5;
                        if ((intValue3 & 4) != 0) {
                            this.f0[i16].d.P(true);
                        }
                    }
                }
                A5(pdc.h(i2).f(), true);
                return;
            }
            int i18 = ep7.I2;
            boolean[] zArr = F4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == ep7.Y) {
                F5(0, true);
                return;
            }
            if (i == ep7.N) {
                if (this.f0 == null || this.U1) {
                    return;
                }
                wq4 wq4Var = this.u0;
                if (wq4Var != null) {
                    z2 = wq4Var.getProgressVisible();
                    this.u0.f(false, true);
                } else {
                    z2 = false;
                }
                for (ck3 ck3Var3 : this.f0) {
                    ck3Var3.d.e = false;
                }
                if (z2) {
                    S4(0.0f);
                    ValueAnimator valueAnimator = this.e0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.d0, 1.0f).setDuration(250L);
                    this.e0 = duration;
                    duration.setInterpolator(t43.f);
                    this.e0.addUpdateListener(new dh3(this, (byte) 0));
                    this.e0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    ck3[] ck3VarArr5 = this.f0;
                    if (i19 >= ck3VarArr5.length) {
                        break;
                    }
                    if (!ck3VarArr5[i19].a() || getMessagesController().D0() > 10) {
                        z4 = true;
                    } else {
                        this.f0[i19].d.f();
                    }
                    i19++;
                    z4 = z4;
                }
                if (z4) {
                    F5(0, true);
                    return;
                }
                return;
            }
            if (i != ep7.h0) {
                if (i == ep7.f0) {
                    F5(0, true);
                    return;
                }
                if (i == ep7.I || i == ep7.J || i == ep7.L) {
                    int i20 = ce7.s5;
                    F5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == ep7.n0) {
                    T2();
                    return;
                }
                byte b = 15;
                if (i == ep7.P0) {
                    kj3 kj3Var = this.D0;
                    if (kj3Var == null || (sz9Var2 = kj3Var.e0) == null || (i5 = sz9Var2.i0) == 15) {
                        return;
                    }
                    int i21 = sz9Var2.t0;
                    rg7.a0(i21).a.c(new at(i21, i5, (Object) new vl3(sz9Var2), (byte) 6));
                    return;
                }
                if (i == ep7.s0) {
                    int i22 = ce7.s5;
                    F5(32768, true);
                    return;
                }
                if (i == ep7.S0) {
                    kj3 kj3Var2 = this.D0;
                    if (kj3Var2 == null || (sz9Var = kj3Var2.e0) == null) {
                        return;
                    }
                    sz9Var.f();
                    return;
                }
                if (i == ep7.T1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.f2 != connectionState) {
                        this.f2 = connectionState;
                        v5(true, false);
                        return;
                    }
                    return;
                }
                if (i == ep7.e5) {
                    v5(true, false);
                    kj3 kj3Var3 = this.D0;
                    if (kj3Var3 != null) {
                        int currentPosition = kj3Var3.getCurrentPosition();
                        bn0 bn0Var = kj3Var3.W;
                        z5(bn0Var != null && bn0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == ep7.K2) {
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
                        Runnable wh3Var = new wh3(this, chat, longValue, booleanValue, user, z);
                        i3();
                        if (this.z0[0] == null) {
                            wh3Var.run();
                            return;
                        }
                        if (fd2.c0(chat)) {
                            wh3Var.run();
                            return;
                        }
                        UndoView v3 = v3();
                        if (v3 != null) {
                            v3.j(booleanValue ? 1 : 95, longValue, wh3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == ep7.d0) {
                    int intValue4 = ((Integer) objArr[0]).intValue();
                    int i23 = this.Y2;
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
                if (i == ep7.O2) {
                    r5(true, true);
                    E5(-1, true);
                    return;
                }
                if (i == ep7.P2) {
                    z3 = true;
                } else if (i != ep7.Q2) {
                    if (i == ep7.R2) {
                        d5();
                        return;
                    }
                    if (i == ep7.s1) {
                        f5();
                        p5();
                        ce7 messagesController = getMessagesController();
                        if (!messagesController.k5 && messagesController.B4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.v3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.v3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                vi6 vi6Var = new vi6();
                                lh3 lh3Var2 = new lh3(this, (byte) 14);
                                lh3 lh3Var3 = new lh3(this, b);
                                boolean z5 = c == 2;
                                vi6Var.G = (byte) 3;
                                vi6Var.a = 12;
                                vi6Var.e0 = lh3Var2;
                                vi6Var.f0 = lh3Var3;
                                vi6Var.h0 = z5;
                                vi6Var.i0 = true;
                                presentFragment(vi6Var);
                                getMessagesController().k5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == ep7.M) {
                            wq4 wq4Var2 = this.u0;
                            if (wq4Var2 != null) {
                                wq4Var2.f(true, true);
                            }
                            ck3[] ck3VarArr6 = this.f0;
                            if (ck3VarArr6 != null) {
                                for (ck3 ck3Var4 : ck3VarArr6) {
                                    hi3 hi3Var = ck3Var4.d;
                                    hi3Var.R = false;
                                    hi3Var.e = true;
                                    hi3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == ep7.v) {
                            if (!this.s3 || this.D0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            kj3 kj3Var4 = this.D0;
                            HashMap hashMap = kj3Var4.C0;
                            SparseArray sparseArray = kj3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof vh4) {
                                    ((vh4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < kj3Var4.getChildCount(); i25++) {
                                if (kj3Var4.getChildAt(i25) instanceof vh4) {
                                    ((vh4) kj3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            kj3Var4.P0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                nh4 nh4Var = (nh4) arrayList4.get(i26);
                                y57 y57Var = (y57) hashMap.get(nh4Var);
                                if (y57Var != null) {
                                    long B0 = y57.B0(y57Var.k);
                                    if (B0 < 0) {
                                        i4 = (int) (-B0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (y57Var.e1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(nh4Var);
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
                                kj3Var4.A0.a(hashMap.size(), true);
                                r7 r7Var = kj3Var4.F0;
                                if (r7Var != null) {
                                    r7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == ep7.O4) {
                            if (this.f0 != null) {
                                while (true) {
                                    ck3[] ck3VarArr7 = this.f0;
                                    if (i7 >= ck3VarArr7.length) {
                                        break;
                                    }
                                    mk3 mk3Var = ck3VarArr7[i7].d.Q;
                                    if (mk3Var != null) {
                                        mk3Var.a.clear();
                                        mk3Var.b.clear();
                                        mk3Var.c.clear();
                                        mk3Var.d.clear();
                                        gl.r(mk3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = yy4.l1;
                            return;
                        }
                        if (i == ep7.W5) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.a3 != longValue3 || booleanValue2) {
                                return;
                            }
                            vl5 vl5Var = this.parentLayout;
                            if (vl5Var == null || vl5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == ep7.V5) {
                            if (this.a3 == ((Long) objArr[0]).longValue()) {
                                K2(true);
                                return;
                            }
                            return;
                        }
                        if (i == ep7.V4) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                m93 m93Var = this.X3;
                                if (!booleanValue3) {
                                    if (m93Var == null || m93Var.getTag() == null) {
                                        return;
                                    }
                                    m93 m93Var2 = this.X3;
                                    m93Var2.animate().setListener(null).cancel();
                                    m93Var2.animate().setListener(new v5(this, m93Var2, (byte) 18)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.X3.setTag(null);
                                    return;
                                }
                                if (m93Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    m93 m93Var3 = new m93(context);
                                    LinearLayout j = ck9.j(context, 1);
                                    m49 m49Var = new m49(context);
                                    m49Var.f(R.raw.db_migration_placeholder, ep7.f2, ep7.f2, null);
                                    m49Var.getAnimatedDrawable().F(1);
                                    m49Var.d();
                                    j.addView(m49Var, que.r(ep7.f2, ep7.f2, 1));
                                    TextView textView = new TextView(context);
                                    ks2.r(24.0f, 1, 2131747497, textView, null);
                                    int i30 = pqb.G6;
                                    nrb.X(textView, i30, null);
                                    textView.setGravity(1);
                                    TextView m = km8.m(j, textView, que.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    m.setLineSpacing(gl.M(2.0f), 1.0f);
                                    ks2.r(14.0f, 1, 2131747496, m, null);
                                    nrb.X(m, i30, null);
                                    m.setGravity(1);
                                    TextView m2 = km8.m(j, m, que.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    ks2.r(14.0f, 1, 2131747495, m2, null);
                                    nrb.X(m2, i30, null);
                                    m2.setGravity(1);
                                    j.addView(m2, que.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    m93Var3.addView(j, que.e(-1, -2, 16));
                                    nrb.h(pqb.d6, null, m93Var3);
                                    m93Var3.setOnTouchListener(new l93());
                                    this.X3 = m93Var3;
                                    m93Var3.setAlpha(0.0f);
                                    ((wj3) this.fragmentView).addView(this.X3);
                                    this.X3.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.X3.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == ep7.d5) {
                            M2();
                            return;
                        }
                        if (i == ep7.p5) {
                            A5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == ep7.i5) {
                            A5(pdc.h(i2).f(), true);
                            B5();
                            return;
                        }
                        if (i == ep7.w5) {
                            zArr[this.currentAccount] = false;
                            w4(getAccountInstance());
                            getMessagesController().j3(this.Y2);
                            return;
                        }
                        if (i == ep7.C5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                ck3[] ck3VarArr8 = this.f0;
                                if (i8 >= ck3VarArr8.length) {
                                    return;
                                }
                                ck3 ck3Var5 = ck3VarArr8[i8];
                                if (ck3Var5 != null && (((i3 = ck3Var5.s) == 7 || i3 == 8) && (id7Var = getMessagesController().N[ck3Var5.s - 7]) != null && intValue5 == id7Var.a)) {
                                    ck3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != ep7.P1) {
                                if (i == ep7.y5) {
                                    D5(this.W);
                                    F5(0, true);
                                    return;
                                }
                                if (i == ep7.b3) {
                                    B5();
                                    return;
                                }
                                if (i == ep7.f3) {
                                    p5();
                                    return;
                                }
                                if (i == ep7.j5) {
                                    p5();
                                    return;
                                }
                                if (i == ep7.A3 || i == ep7.C3) {
                                    p5();
                                    return;
                                } else if (i == ep7.S3) {
                                    p5();
                                    return;
                                } else {
                                    if (i == ep7.T3) {
                                        p5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i31 = 0;
                            while (true) {
                                ck3[] ck3VarArr9 = this.f0;
                                if (i31 >= ck3VarArr9.length) {
                                    return;
                                }
                                ck3 ck3Var6 = ck3VarArr9[i31];
                                if (ck3Var6.a != null) {
                                    int i32 = 0;
                                    while (true) {
                                        if (i32 < ck3Var6.a.getChildCount()) {
                                            View childAt2 = ck3Var6.a.getChildAt(i32);
                                            if (childAt2 instanceof xf3) {
                                                xf3 xf3Var = (xf3) childAt2;
                                                if (longValue4 == xf3Var.getDialogId()) {
                                                    xf3Var.C();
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
                M4(z3);
                E5(-1, true);
                return;
            }
            if (this.f0 == null) {
                return;
            }
            int i33 = 0;
            while (true) {
                ck3[] ck3VarArr10 = this.f0;
                if (i33 >= ck3VarArr10.length) {
                    int i34 = ce7.s5;
                    F5(512, true);
                    return;
                }
                if (ck3VarArr10[i33].a() && gl.P1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    qg7 qg7Var = this.r2;
                    if (booleanValue4) {
                        long j2 = qg7Var.a;
                        if (longValue5 == j2 && longValue6 == qg7Var.b) {
                            qg7Var.a = 0L;
                            qg7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j2;
                        }
                    } else {
                        qg7Var.a = longValue5;
                        qg7Var.b = longValue6;
                    }
                    this.f0[i33].d.s = longValue5;
                }
                i33++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof xw0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e3() {
        if (!gl.P1()) {
            this.X1 = true;
            return;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.o(true);
        }
        TLObject tLObject = this.Z1;
        if (tLObject != null) {
            kj3 kj3Var = this.D0;
            if (kj3Var != null) {
                kj3Var.e0.Q(this.Y1, tLObject);
            }
            this.Z1 = null;
        }
    }

    public final /* synthetic */ void e4(float f, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.w3 = floatValue;
        this.f0[0].setTranslationY((-f) * floatValue);
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.w3);
            }
        }
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        Z2();
        R2();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e5() {
        int i;
        int i2;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2;
        LaunchActivity launchActivity;
        byte b;
        float f;
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        eh3 eh3Var;
        fe3 fe3Var;
        a8 a8Var;
        kqb kqbVar;
        int intValue;
        Integer num;
        int i3;
        gv5 K = gv5.K(this, this.l0);
        int i4 = pqb.A8;
        K.V(getThemedColor(i4), getThemedColor(i4));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 1;
        byte b4 = 0;
        if (this.a3 != 0) {
            if (fd2.N(this.b3)) {
                K.b(R.drawable.msg_customize, sc6.M0(2131751870, null), new ah3(this, b2), false);
                K.k();
            }
            K.h(new ah3(this, (byte) 11), sc6.M0(2131751869, null), this.b3.collapsed_in_dialogs);
            K.h(new ah3(this, (byte) 12), sc6.M0(2131751868, null), !this.b3.collapsed_in_dialogs);
            K.c0();
            K.a0(-gl.M(64.0f));
            return;
        }
        if (E3()) {
            K.b(R.drawable.msg_customize, sc6.M0(2131754128, null), new ah3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, sc6.M0(2131749022, null), new ah3(this, (byte) 14), false);
            K.c0();
            K.a0(-gl.M(64.0f));
            return;
        }
        kqb kqbVar2 = this.resourceProvider;
        if (kqbVar2 != null ? kqbVar2.a() : pqb.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743945;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743944;
        }
        K.b(i, sc6.M0(i2, null), new ah3(this, (byte) 15), false);
        K.k();
        byte b5 = 16;
        K.b(R.drawable.msg_contacts, sc6.M0(2131751737, null), new ah3(this, b5), false);
        K.b(R.drawable.msg_calls, sc6.M0(2131752569, null), new ah3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, sc6.M0(2131748019, null), new ah3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, sc6.M0(2131745621, null), new ah3(this, (byte) 19), false);
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        if (getMessagesController().l4.v0.f) {
            K.b(R.drawable.ic_gram, sc6.M0(2131742837, null), new ah3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = ot6.d0(pdc.t0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i5 = 0;
                while (i5 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i5);
                    i5++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        eh3 eh3Var2 = new eh3(this, tL_attachMenuBot2, launchActivity2, b4);
                        fe3 fe3Var2 = new fe3(this, tL_attachMenuBot2, b3);
                        kqb kqbVar3 = K.d;
                        b = b5;
                        if (K.e == null) {
                            arrayList2 = arrayList3;
                            launchActivity = launchActivity2;
                        } else {
                            int i6 = pqb.F8;
                            f = f2;
                            int i7 = pqb.E8;
                            a8 a8Var2 = new a8(0, K.d, K.e, false, false);
                            a8Var2.setPadding(gl.M(18.0f), b4, gl.M(18.0f), b4);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = hnb.b(str);
                            }
                            Pattern pattern = ot6.U1;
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
                                wib f3 = vp3.f(tL_attachMenuBotIcon.icon, pqb.c7, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.v0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : pqb.v0(i6, kqbVar3), PorterDuff.Mode.SRC_IN);
                                }
                                io5 b6 = io5.b(tL_attachMenuBotIcon.icon);
                                eh3Var = eh3Var2;
                                a8Var = a8Var2;
                                kqbVar = kqbVar3;
                                fe3Var = fe3Var2;
                                a8Var.k(charSequence, b6, "24_24", f3, tL_attachMenuBot2);
                                de0 de0Var = a8Var.h;
                                if (de0Var != null) {
                                    de0Var.setLayoutParams(que.e(24, 24, (sc6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                eh3Var = eh3Var2;
                                fe3Var = fe3Var2;
                                a8Var = a8Var2;
                                kqbVar = kqbVar3;
                                a8Var.j(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.u0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.v0 == null) {
                                a8Var.c(i7, i6);
                                Integer num4 = K.v0;
                                a8Var.setIconColorImage(num4 == null ? num4.intValue() : pqb.v0(i6, kqbVar));
                                num = K.w0;
                                if (num == null) {
                                    a8Var.setSelectorColor(num.intValue());
                                } else {
                                    a8Var.h(0.12f, i7);
                                }
                                a8Var.setOnClickListener(new se3(K, eh3Var, (byte) 28));
                                a8Var.setOnLongClickListener(new v0(K, fe3Var, (byte) 2));
                                i3 = K.d0;
                                if (i3 <= 0) {
                                    a8Var.setMinimumWidth(gl.M(i3));
                                    K.r(a8Var, que.o(K.d0, -2));
                                } else {
                                    K.r(a8Var, que.o(-1, -2));
                                }
                                b5 = b;
                                f2 = f;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                b3 = 1;
                                b4 = 0;
                            } else {
                                intValue = pqb.v0(i7, kqbVar);
                            }
                            Integer num5 = K.v0;
                            a8Var.d(intValue, num5 != null ? num5.intValue() : pqb.v0(i6, kqbVar));
                            Integer num42 = K.v0;
                            a8Var.setIconColorImage(num42 == null ? num42.intValue() : pqb.v0(i6, kqbVar));
                            num = K.w0;
                            if (num == null) {
                            }
                            a8Var.setOnClickListener(new se3(K, eh3Var, (byte) 28));
                            a8Var.setOnLongClickListener(new v0(K, fe3Var, (byte) 2));
                            i3 = K.d0;
                            if (i3 <= 0) {
                            }
                            b5 = b;
                            f2 = f;
                            arrayList3 = arrayList2;
                            launchActivity2 = launchActivity;
                            b3 = 1;
                            b4 = 0;
                        }
                    } else {
                        arrayList2 = arrayList3;
                        launchActivity = launchActivity2;
                        b = b5;
                    }
                    f = f2;
                    b5 = b;
                    f2 = f;
                    arrayList3 = arrayList2;
                    launchActivity2 = launchActivity;
                    b3 = 1;
                    b4 = 0;
                }
            }
        }
        float f4 = f2;
        if (getMessagesController().w()) {
            K.b(R.drawable.msg_settings_old, sc6.M0(2131745215, null), new ah3(this, (byte) 10), false);
        }
        a8 a8Var3 = this.p0;
        if (a8Var3 != null) {
            nrb.X(a8Var3.b, pqb.Ri, getResourceProvider());
            this.p0.setOnClickListener(new se3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().l3 && !kha.v1.isEmpty())) {
                K.k();
                K.c(this.p0);
            }
        }
        K.c0();
        K.a0(-gl.M(f4));
    }

    public final void f3() {
        a aVar = this.actionBar;
        if (aVar == null || !aVar.o0) {
            return;
        }
        aVar.o(true);
        this.s3 = false;
        r5(true, true);
    }

    public final /* synthetic */ void f4() {
        presentFragment(new PrivacySettingsActivity());
        gl.g3(this.parentLayout, "newChatsRow");
    }

    public final void f5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().v3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = sc6.M0(2131749065, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = gl.T2(sc6.M0(2131749066, null));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    alertDialog$Builder.j(sc6.M0(2131749296, null), new gh3(this, (byte) 5));
                    showDialog(hdVar, new ch3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        gv5 gv5Var = this.M0;
        if (gv5Var != null) {
            gv5Var.v();
        }
    }

    public final void g3(String str) {
        if (this.actionBar.e(str)) {
            return;
        }
        r6 q = this.actionBar.q(str);
        boolean z = this.X;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new gd0(true));
            nrb.s(this.i1, pqb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = pqb.z8;
            nrb.R(imageView2, pqb.f0(getThemedColor(i), 1, -1), null, nrb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new fh3(this, b));
            q.addView(this.i1, que.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(q.getContext());
        this.j1 = numberTextView;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(gl.o());
        this.j1.setTextColor(getThemedColor(pqb.y8));
        q.addView(this.j1, que.m(1.0f, 0, -1, this.X ? 18 : 72, 0, 0));
        this.j1.setOnTouchListener(new e02((byte) 5));
        this.m1 = q.g(100, R.drawable.msg_pin, gl.M(48.0f));
        this.n1 = q.g(ep7.o1, R.drawable.msg_mute, gl.M(48.0f));
        this.o1 = q.g(ep7.r1, R.drawable.msg_archive, gl.M(48.0f));
        this.l1 = q.h(ep7.m1, R.drawable.msg_delete, gl.M(48.0f), sc6.M0(2131751555, null));
        r7 h = q.h(0, R.drawable.ic_ab_other, gl.M(48.0f), sc6.M0(2131754834, null));
        q.addView(new View(getParentActivity()), que.o(5, -1));
        this.s1 = h.e(ep7.p1, R.drawable.msg_archive, sc6.M0(2131754157, null));
        this.p1 = h.e(ep7.s1, R.drawable.msg_pin, sc6.M0(2131751410, null));
        this.q1 = h.e(ep7.t1, R.drawable.msg_addfolder, sc6.M0(2131750769, null));
        this.r1 = h.e(ep7.u1, R.drawable.msg_removefolder, sc6.M0(2131750667, null));
        this.u1 = h.e(101, R.drawable.msg_markread, sc6.M0(2131748427, null));
        this.t1 = h.e(ep7.n1, R.drawable.msg_clear, sc6.M0(2131752046, null));
        this.v1 = h.e(ep7.q1, R.drawable.msg_block, sc6.M0(2131753677, null));
        this.n1.setOnLongClickListener(new kh3(this, b2));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(h);
        o5(false);
    }

    public final void g4() {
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
    public final void g5(long j, View view) {
        ArrayList n3;
        int i;
        TLRPC.EncryptedChat a1;
        ValueAnimator valueAnimator;
        int i2;
        ck3[] ck3VarArr;
        float max;
        rj3 rj3Var;
        gd0 gd0Var;
        z2(j, view);
        boolean z = this.actionBar.z();
        ArrayList arrayList = this.K2;
        boolean z2 = true;
        char c = 1;
        if (!z) {
            if (this.s3) {
                g3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof l37)) {
                    this.actionBar.setBackButtonDrawable(new gd0(false));
                }
            } else {
                g3(null);
            }
            gl.u1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(pqb.d6));
            this.actionBar.R(null, null);
            int i3 = this.f0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.z() && !this.actionBar.A(null))) {
                n3 = getMessagesController().W0(this.Y2);
            } else if (J3(this.f0[0])) {
                id7 r3 = r3(this.f0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && r3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (fg3.B(j2) && (a1 = getMessagesController().a1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = a1.user_id;
                        }
                        if (r3.b(getAccountInstance(), j2, dialog, false)) {
                            i++;
                        }
                    }
                }
                if (i > 1) {
                    if (this.f0 != null) {
                        int i5 = 0;
                        while (true) {
                            ck3[] ck3VarArr2 = this.f0;
                            if (i5 >= ck3VarArr2.length) {
                                break;
                            }
                            ck3VarArr2[i5].d.I = true;
                            i5++;
                        }
                    }
                    int i6 = ce7.s5;
                    F5(131072, true);
                }
                if (!this.s3) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList3 = new ArrayList();
                    int i7 = 0;
                    while (true) {
                        ArrayList arrayList4 = this.k1;
                        if (i7 >= arrayList4.size()) {
                            break;
                        }
                        View view2 = (View) arrayList4.get(i7);
                        view2.setPivotY(a.getCurrentActionBarHeight() / 2);
                        gl.y(view2);
                        arrayList3.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.1f, 1.0f));
                        i7++;
                    }
                    animatorSet.playTogether(arrayList3);
                    animatorSet.setDuration(200L);
                    animatorSet.start();
                }
                valueAnimator = this.x3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.x3 = ValueAnimator.ofFloat(this.w3, 1.0f);
                i2 = 0;
                while (true) {
                    ck3VarArr = this.f0;
                    if (i2 < ck3VarArr.length) {
                        break;
                    }
                    ck3 ck3Var = ck3VarArr[i2];
                    if (ck3Var != null) {
                        ck3Var.a.L0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, gl.M((!this.L ? 81 : 0) + 48) + this.O);
                if (max != 0.0f) {
                    this.Q = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.x3.addUpdateListener(new ph3(this, max, (byte) 0));
                this.x3.addListener(new dj3(this, max, c == true ? 1 : 0));
                this.x3.setInterpolator(t43.f);
                this.x3.setDuration(200L);
                this.x3.start();
                rj3Var = this.A0;
                if (rj3Var != null) {
                    rj3Var.c(pqb.xi, pqb.wi, pqb.vi, pqb.yi, pqb.w8);
                }
                gd0Var = this.g1;
                if (gd0Var != null) {
                    gd0Var.c(true, 1.0f);
                }
                z2 = false;
            } else {
                n3 = n3(this.currentAccount, this.f0[0].s, this.Y2, this.U1);
            }
            int size2 = n3.size();
            i = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) n3.get(i8);
                if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                    if (!G3(dialog2)) {
                        if (!getMessagesController().G2(dialog2.id, false)) {
                            break;
                        }
                    } else {
                        i++;
                    }
                }
            }
            if (i > 1) {
            }
            if (!this.s3) {
            }
            valueAnimator = this.x3;
            if (valueAnimator != null) {
            }
            this.x3 = ValueAnimator.ofFloat(this.w3, 1.0f);
            i2 = 0;
            while (true) {
                ck3VarArr = this.f0;
                if (i2 < ck3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, gl.M((!this.L ? 81 : 0) + 48) + this.O);
            if (max != 0.0f) {
            }
            this.x3.addUpdateListener(new ph3(this, max, (byte) 0));
            this.x3.addListener(new dj3(this, max, c == true ? 1 : 0));
            this.x3.setInterpolator(t43.f);
            this.x3.setDuration(200L);
            this.x3.start();
            rj3Var = this.A0;
            if (rj3Var != null) {
            }
            gd0Var = this.g1;
            if (gd0Var != null) {
            }
            z2 = false;
        } else if (arrayList.isEmpty()) {
            z3(true);
            return;
        }
        o5(false);
        this.j1.a(arrayList.size(), z2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ql5 getBackButtonState() {
        return (E3() || this.H3.f) ? ql5.a : ql5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d4, 1.0f);
            this.g4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? ep7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.d4, 1.0f);
        this.g4 = ofFloat2;
        ofFloat2.addUpdateListener(new dh3(this, (byte) 1));
        this.g4.setInterpolator(t43.g);
        this.g4.setDuration(i);
        this.g4.start();
        return this.g4;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0246 A[SYNTHETIC] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList getThemeDescriptions() {
        byte b;
        byte b2;
        int i;
        View view;
        View view2;
        ArrayList arrayList = new ArrayList();
        r7 r7Var = this.n0;
        if (r7Var != null) {
            arrayList.add(new prb(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.t8));
        }
        int i2 = this.Y2;
        kj3 kj3Var = this.D0;
        if (i2 == 0) {
            if (kj3Var != null) {
                arrayList.add(new prb(kj3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
            }
            arrayList.add(new prb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{pqb.s1}, (orb) null, !this.X ? pqb.A8 : pqb.Xl));
            arrayList.add(new prb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.C8));
            arrayList.add(new prb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.D8));
        } else {
            if (kj3Var != null) {
                arrayList.add(new prb(kj3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
            }
            arrayList.add(new prb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{pqb.s1}, (orb) null, !this.X ? pqb.P8 : pqb.Xl));
            arrayList.add(new prb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Q8));
            arrayList.add(new prb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.R8));
        }
        arrayList.add(new prb(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.x8));
        NumberTextView numberTextView = this.j1;
        int i3 = pqb.y8;
        arrayList.add(new prb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i3));
        if (this.A0 != null) {
            a aVar = this.actionBar;
            if (aVar == null || !aVar.z()) {
                arrayList.add(new prb(this.A0, 0, new Class[]{ch4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (orb) null, pqb.K8));
                arrayList.add(new prb(this.A0.getTabsContainer(), 262148, new Class[]{ah4.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.I8));
                arrayList.add(new prb(this.A0.getTabsContainer(), 262148, new Class[]{ah4.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.J8));
                arrayList.add(new prb(this.A0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.L8));
            } else {
                arrayList.add(new prb(this.A0, 0, new Class[]{ch4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (orb) null, pqb.xi));
                arrayList.add(new prb(this.A0.getTabsContainer(), 262148, new Class[]{ah4.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.wi));
                arrayList.add(new prb(this.A0.getTabsContainer(), 262148, new Class[]{ah4.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.vi));
            }
        }
        arrayList.addAll(x1f.a(new t00(this, (byte) 6), pqb.w8, i3));
        int i4 = 0;
        while (true) {
            b = 2;
            b2 = 3;
            if (i4 >= 3) {
                break;
            }
            if (i4 == 2) {
                kj3 kj3Var2 = this.D0;
                if (kj3Var2 != null) {
                    view = kj3Var2.b0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new prb(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.i6));
                        arrayList.add(new prb(view2, 0, new Class[]{yb6.class}, new String[]{"progressBar"}, (Drawable[]) null, (orb) null, pqb.h6));
                        int i5 = m65.h;
                        arrayList.add(new prb(view2, 4, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.o6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                ck3[] ck3VarArr = this.f0;
                if (ck3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < ck3VarArr.length ? ck3VarArr[i4].a : null;
                    view2 = view;
                    if (view2 == null) {
                    }
                    i4++;
                }
            }
        }
        if (this.f0 != null) {
            int i6 = 0;
            while (true) {
                ck3[] ck3VarArr2 = this.f0;
                if (i6 >= ck3VarArr2.length) {
                    break;
                }
                if (this.Y2 == 0) {
                    zj3 zj3Var = ck3VarArr2[i6].a;
                    int i7 = pqb.d6;
                    arrayList.add(new prb(zj3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i7));
                    i = i7;
                } else {
                    zj3 zj3Var2 = ck3VarArr2[i6].a;
                    int i8 = pqb.d6;
                    arrayList.add(new prb(zj3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i8));
                    i = i8;
                }
                boolean z = kha.a;
                int i9 = pqb.q6;
                arrayList.add(new prb(this.f0[i6].a, 0, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, i9));
                arrayList.add(new prb(this.f0[i6].a, 0, new Class[]{hnb.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, i9));
                arrayList.add(new prb(this.f0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h6));
                this.f0[i6].d.getClass();
                arrayList.add(new prb((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.z0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new prb(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.wj));
            i10++;
        }
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.i5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.j5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.k5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.m5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.n5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.o5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.q7));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.p5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.q5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.r5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.s5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.J5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.p7));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.t5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.u5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.v5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.w5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.x5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.y5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.z5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.D5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.E5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.H5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.I5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.A5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.B5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.C5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.F5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.K5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.M5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.N5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.O5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.P5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Q5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.R5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.S5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.U5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.V5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.zj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Aj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ej));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Fj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Gj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Hj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ij));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Jj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Kj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Lj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Mj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Nj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Oj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Kh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Lh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Mh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Nh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Oh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ph));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Qh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Rh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Sh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Th));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Uh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Vh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Wh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Zh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.ai));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.bi));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Xh));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Yh));
        oi4 oi4Var = this.c0;
        if (oi4Var != null) {
            arrayList.addAll(oi4Var.getThemeDescriptions());
            this.c0.updateColors();
        }
        yq3 yq3Var = this.i0;
        if (yq3Var != null) {
            yq3Var.updateColors();
            this.i0.invalidate();
        }
        kj3 kj3Var3 = this.D0;
        if (kj3Var3 != null) {
            mz9 mz9Var = kj3Var3.c0;
            SparseArray sparseArray = kj3Var3.h;
            ry9 ry9Var = kj3Var3.b0;
            for (int i11 = 0; i11 < ry9Var.getChildCount(); i11++) {
                View childAt = ry9Var.getChildAt(i11);
                if ((childAt instanceof hx8) || (childAt instanceof xf3) || (childAt instanceof vf5)) {
                    arrayList.add(new prb(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
                }
            }
            for (int i12 = 0; i12 < kj3Var3.getChildCount(); i12++) {
                if (kj3Var3.getChildAt(i12) instanceof vh4) {
                    arrayList.addAll(((vh4) kj3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof vh4) {
                    arrayList.addAll(((vh4) view3).getThemeDescriptions());
                }
            }
            vh4 vh4Var = kj3Var3.P0;
            if (vh4Var != null) {
                arrayList.addAll(vh4Var.getThemeDescriptions());
            }
            arrayList.add(new prb(mz9Var.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G6));
            arrayList.add(new prb(mz9Var.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.y6));
            arrayList.addAll(x1f.a(new t00(kj3Var3, (byte) 17), pqb.y8));
        }
        dl3 dl3Var = this.O1;
        byte b3 = 18;
        if (dl3Var != null) {
            arrayList.addAll(x1f.a(new t00(new ih3(dl3Var, b), b3), pqb.d6, pqb.G6, pqb.y6));
        }
        obc obcVar = this.P1;
        if (obcVar != null) {
            arrayList.addAll(x1f.a(new t00(new ih3(obcVar, b2), b3), pqb.d6, pqb.G6, pqb.y6, pqb.I6, pqb.q7));
        }
        l9 l9Var = this.N1;
        if (l9Var != null) {
            arrayList.addAll(x1f.a(new t00(new ih3(l9Var, (byte) 4), b3), pqb.d6, pqb.G6, pqb.y6, pqb.I6, pqb.q7));
        }
        return arrayList;
    }

    public final void h3() {
        kj3 kj3Var = this.D0;
        if ((kj3Var != null && kj3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        kj3 kj3Var2 = new kj3(this, getParentActivity(), this, this.p2 != null ? 2 : !this.n2 ? 1 : 0, this.T0, this.Y2, this.a3, new jj3(this, b3));
        this.D0 = kj3Var2;
        this.glassEngine.c(kj3Var2);
        ((wj3) this.fragmentView).addView(this.D0, this.C0);
        kj3 kj3Var3 = this.D0;
        kj3Var3.e0.V = new mj3(this);
        kj3Var3.l0.setOnItemClickListener(new gh3(this, b3));
        this.D0.q0.setOnItemClickListener(new gh3(this, b));
        this.D0.x0.setOnItemClickListener(new hh3(this, b3));
        this.D0.q0.setOnItemLongClickListener(new gh3(this, b2));
        this.D0.b0.setOnItemClickListener(new gh3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new ei3(this));
        this.D0.setFilteredSearchViewDelegate(new gh3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.v4);
    }

    public final void h4() {
        PasskeysActivity.d0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void h5(long j, View view) {
        int i = -this.N3;
        this.N3 = i;
        gl.B3(i, view, null);
        yw0.E.a();
        String r = j >= 0 ? cec.r(ce7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
        (getMessagesController().M3() ? e31.b0(this).Q(R.raw.star_premium_2, 36, gl.T2(sc6.a0(null, null, 2131743407, r))) : e31.b0(this).K(R.raw.star_premium_2, gl.T2(sc6.a0(null, null, 2131743407, r)), sc6.M0(2131743406, null), new lh3(this, (byte) 3))).j();
    }

    public final void i3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new ej3(this, parentActivity);
            FrameLayout.LayoutParams d = que.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
            wj3 wj3Var = (wj3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.y0 + 1;
            this.y0 = i2;
            wj3Var.addView(undoView, i2, d);
        }
    }

    public final /* synthetic */ void i4() {
        ce7.s1(this.currentAccount).v4(0L, "SETUP_PASSKEY");
        p5();
    }

    public final void i5(boolean z) {
        if (this.f0 == null || this.O3 == z) {
            return;
        }
        this.O3 = z;
        int i = 0;
        while (true) {
            ck3[] ck3VarArr = this.f0;
            if (i >= ck3VarArr.length) {
                return;
            }
            if (z) {
                ck3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.f0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.f0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        ui3 ui3Var;
        return (this.l2 || (ui3Var = this.H3) == null || ui3Var.getFragment() == null) ? en2.h(getThemedColor(pqb.d6)) > 0.699999988079071d : this.H3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // jk6
    public final o05 j() {
        return this.r4;
    }

    public final void j3(final long j, final long j2, boolean z, final k2c k2cVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (J2(j)) {
            int i = this.T0;
            if (i == 11 || i == 12 || i == 13) {
                if (fg3.D(j)) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (!X1.mutual_contact) {
                        UndoView v3 = v3();
                        if (v3 != null) {
                            v3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    user = X1;
                    chat = null;
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(-j));
                    if (!fd2.N(M03) || !fd2.w(1, M03)) {
                        UndoView v32 = v3();
                        if (v32 != null) {
                            v32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    chat = M03;
                    user = null;
                }
                hd hdVar = new hd(3, null, getParentActivity());
                TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
                tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new zh3(this, hdVar, user, chat, j, tL_messages_checkHistoryImportPeer));
                try {
                    hdVar.q(300L);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (!z || ((this.h2 == null || this.i2 == null) && this.j2 == null)) {
                if (i != 15) {
                    if (this.E2 == null) {
                        finishFragment();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(qg7.a(j, j2));
                    if (this.E2.q(this, arrayList, null, false, this.L2, this.M2, this.N2, k2cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                }
                Runnable df2Var = new df2((Object) this, j, (Object) new n30((Object) this, j, j2, (Object) k2cVar, (byte) 2), (byte) 21);
                if (j < 0) {
                    l5(getMessagesController().M0(Long.valueOf(-j)), df2Var, null);
                    return;
                }
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.I));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = sc6.a0(null, null, 2131754059, cec.k(X12, true), cec.k(X13, true));
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.S = a0;
                hdVar2.U = TextUtils.concat(gl.T2(sc6.a0(null, null, 2131754060, cec.k(X12, true), cec.k(X13, true))));
                alertDialog$Builder.j(sc6.a0("Send", null, 2131745360, new Object[0]), new qt2(df2Var, (byte) 23));
                alertDialog$Builder.g(sc6.a0("Cancel", null, 2131752562, new Object[0]), new eu9((byte) 16));
                showDialog(hdVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (fg3.B(j)) {
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (X14 == null) {
                        return;
                    }
                    M0 = sc6.M0(2131745316, null);
                    b0 = sc6.b0(this.h2, cec.r(X14));
                    M02 = sc6.M0(2131745360, null);
                } else if (!fg3.D(j)) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                    if (M04 == null) {
                        return;
                    }
                    String str = M04.title;
                    if (j2 != 0 && (f = getMessagesController().h4.f(M04.id, j2)) != null) {
                        str = ((Object) str) + " " + f.title;
                    }
                    if (this.j2 != null) {
                        M0 = sc6.M0(2131754359, null);
                        b0 = sc6.b0(this.j2, str);
                        M02 = sc6.M0(2131754479, null);
                    } else {
                        M0 = sc6.M0(2131745316, null);
                        b0 = sc6.b0(this.i2, str);
                        M02 = sc6.M0(2131745360, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = sc6.M0(2131745316, null);
                    b0 = sc6.b0(this.i2, sc6.M0(2131745621, null));
                    M02 = sc6.M0(2131745360, null);
                } else {
                    TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                    if (X15 == null || this.h2 == null) {
                        return;
                    }
                    M0 = sc6.M0(2131745316, null);
                    b0 = sc6.b0(this.h2, cec.r(X15));
                    M02 = sc6.M0(2131745360, null);
                }
                hd hdVar3 = alertDialog$Builder2.a;
                hdVar3.S = M0;
                hdVar3.U = gl.T2(b0);
                alertDialog$Builder2.j(M02, new ed() { // from class: ai3
                    @Override // ed
                    public final void w(hd hdVar4, int i2) {
                        dk3.this.j3(j, j2, false, k2cVar);
                    }
                });
                alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                if (showDialog(hdVar3) == null) {
                    hdVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void j4() {
        ce7.s1(this.currentAccount).v4(0L, "PREMIUM_GRACE");
        p5();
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
    public final void j5(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        kj3 kj3Var;
        boolean z6;
        llc llcVar;
        TLRPC.Chat chat;
        ui3 ui3Var;
        kj3 kj3Var2;
        kj3 kj3Var3;
        float f;
        ri3 ri3Var;
        kj3 kj3Var4;
        boolean z7 = z3;
        this.b.a(z, z7);
        byte b = 0;
        if (z) {
            h3();
        } else {
            z5(false);
        }
        int i = this.T0;
        if (i != 0 && i != 3) {
            z7 = false;
        }
        AnimatorSet animatorSet = this.y1;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.y1 = null;
        }
        this.s3 = z;
        this.glassEngine.g();
        if (z) {
            if (!this.v3 && !z4) {
                ArrayList arrayList = (ArrayList) getMessagesController().w.get(0);
                int size = arrayList != null ? arrayList.size() : 0;
                if (this.n2 || (size <= 10 && !this.L)) {
                    z5 = true;
                    kj3Var = this.D0;
                    if (kj3Var != null) {
                        kj3Var.R0 = z5;
                    }
                    z6 = z5 || this.L;
                    this.u3 = z6;
                    if (z6) {
                        this.v3 = true;
                    }
                    llcVar = this.b0;
                    if (llcVar != null && kj3Var != null && !z5 && this.a3 == 0) {
                        llc l = kj3Var.l(-2, false);
                        this.b0 = l;
                        this.a0.addView(l, 0, que.e(-1, -1, ep7.D1));
                    } else if (this.a0 != null && z5 && this.a3 == 0) {
                        gl.C2(llcVar);
                        this.b0 = null;
                    }
                    if (this.D0 != null) {
                        b3(false);
                        this.D0.setKeyboardHeight(((wj3) this.fragmentView).getKeyboardHeight());
                        kj3 kj3Var5 = this.D0;
                        kj3Var5.D0.clear();
                        kj3Var5.M();
                    }
                    chat = this.b3;
                    if (chat == null) {
                        mi4 mi4Var = new mi4(R.drawable.search_users_filled, 4, fg3.t(chat));
                        mi4Var.f = this.b3;
                        A2(mi4Var);
                    } else if (this.Y2 != 0 && ((ui3Var = this.H3) == null || !ui3Var.c())) {
                        A2(new mi4(R.drawable.chats_archive, 2131754135, null, 7));
                    }
                }
            }
            z5 = false;
            kj3Var = this.D0;
            if (kj3Var != null) {
            }
            if (z5) {
            }
            this.u3 = z6;
            if (z6) {
            }
            llcVar = this.b0;
            if (llcVar != null) {
            }
            if (this.a0 != null) {
                gl.C2(llcVar);
                this.b0 = null;
            }
            if (this.D0 != null) {
            }
            chat = this.b3;
            if (chat == null) {
            }
        } else {
            r5(false, z7);
        }
        if (z7 && (kj3Var4 = this.D0) != null && kj3Var4.e0.M()) {
            gl.h3(getParentActivity(), this.classGuid);
        } else {
            gl.W2(getParentActivity(), this.classGuid);
        }
        if (!z && (ri3Var = this.F0) != null && this.H0) {
            ri3Var.setVisibility(0);
        }
        Object[] objArr = kha.o() == 0 || !l96.e(32768);
        if (z7) {
            if (z) {
                kj3 kj3Var6 = this.D0;
                if (kj3Var6 != null) {
                    kj3Var6.setVisibility(0);
                    kj3 kj3Var7 = this.D0;
                    kj3Var7.setPosition(0);
                    if (kj3Var7.e0.b() > 0) {
                        kj3Var7.f0.g1(0, 0);
                    }
                    a66 a66Var = kj3Var7.k0;
                    if (a66Var != null) {
                        a66Var.g1(0, 0);
                    }
                    a66 a66Var2 = kj3Var7.p0;
                    if (a66Var2 != null) {
                        a66Var2.g1(0, 0);
                    }
                    a66 a66Var3 = kj3Var7.w0;
                    if (a66Var3 != null) {
                        a66Var3.g1(0, 0);
                    }
                    kj3Var7.h.clear();
                }
                s5(true, null, null, false, false);
                llc llcVar2 = this.b0;
                if (llcVar2 != null) {
                    llcVar2.b(false, false);
                }
            } else {
                this.f0[0].a.setVisibility(0);
                this.f0[0].setVisibility(0);
            }
            T4(true, true);
            this.f0[0].a.setVerticalScrollBarEnabled(false);
            kj3 kj3Var8 = this.D0;
            if (kj3Var8 != null) {
                nrb.h(pqb.d6, getResourceProvider(), kj3Var8);
            }
            this.y1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            ck3 ck3Var = this.f0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(ck3Var, (Property<ck3, Float>) property, z ? 0.0f : 1.0f));
            ck3[] ck3VarArr = this.f0;
            if (objArr == true) {
                ck3VarArr[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(ck3VarArr[0], (Property<ck3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.f0[0], (Property<ck3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            ui3 ui3Var2 = this.H3;
            if (ui3Var2 != null) {
                ui3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.H3, (Property<ui3, Float>) property, z ? 0.0f : 1.0f));
            }
            kj3 kj3Var9 = this.D0;
            if (kj3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(kj3Var9, (Property<kj3, Float>) property, z ? 1.0f : 0.0f));
                if (this.L) {
                    float M = gl.M(81.0f) + this.O + gl.M(48.0f);
                    kj3 kj3Var10 = this.D0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(kj3Var10, this.J3, f, M));
                }
                kj3 kj3Var11 = this.D0;
                if (objArr == true) {
                    kj3Var11.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(kj3Var11, (Property<kj3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.D0, (Property<kj3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.h0 != null) {
                v5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new dh3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.y1.playTogether(arrayList2);
            this.y1.setDuration(z ? 200L : 180L);
            this.y1.setInterpolator(t43.g);
            if (!z) {
                this.y1.setStartDelay(20L);
            }
            this.y1.addListener(new aj3(this, z, b));
            this.r3.d();
            this.y1.start();
        } else {
            T4(false, true);
            ck3[] ck3VarArr2 = this.f0;
            if (z) {
                ck3VarArr2[0].a.g1();
            } else {
                zj3 zj3Var = ck3VarArr2[0].a;
                if (zj3Var.h1) {
                    zj3Var.h1 = false;
                    zj3Var.N0(false);
                }
            }
            this.f0[0].setAlpha(z ? 0.0f : 1.0f);
            ck3[] ck3VarArr3 = this.f0;
            if (objArr == true) {
                ck3VarArr3[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                ck3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.f0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            kj3 kj3Var12 = this.D0;
            if (kj3Var12 != null) {
                kj3Var12.setAlpha(z ? 1.0f : 0.0f);
                kj3 kj3Var13 = this.D0;
                if (objArr == true) {
                    kj3Var13.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    kj3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.D0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.D0.setVisibility(z ? 0 : 8);
            }
            qj3 qj3Var = this.Y;
            if (qj3Var != null) {
                qj3Var.setTranslationY(t3() + (z ? -gl.M(36.0f) : 0));
            }
            if (this.F0 != null) {
                if (!this.H0 || isInPreviewMode() || z) {
                    this.F0.setVisibility(8);
                } else {
                    this.F0.setVisibility(0);
                }
            }
            W4(z ? 1.0f : 0.0f);
            this.fragmentView.invalidate();
        }
        int i2 = this.y;
        if (i2 >= 0 && (kj3Var3 = this.D0) != null) {
            kj3Var3.setPosition(kj3Var3.O(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (kj3Var2 = this.D0) != null) {
            kj3Var2.setPosition((kj3Var2.t0 ? 1 : 0) + 5);
            z5(true);
        }
        a3();
        p5();
    }

    public final void k3(Canvas canvas, int i) {
        vl5 vl5Var;
        if (this.parentLayout == null || this.actionBar == null) {
            return;
        }
        float max = Math.max(this.e.e, s3());
        float f = 1.0f;
        float f2 = 1.0f - this.z1;
        float f3 = max * f2 * f2;
        if (f3 != 0.0f) {
            if (-1 >= i) {
                f = 0.0f;
                i = -1;
            }
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (vl5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) vl5Var).n(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void k4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        ce7.s1(this.currentAccount).v4(0L, tL_pendingSuggestion.suggestion);
        p5();
    }

    public final void k5() {
        int i;
        int i2;
        if (this.N0 != null || kha.w) {
            return;
        }
        if (!this.L || this.F0.g()) {
            o3a[] o3aVarArr = new o3a[1];
            TLRPC.User f = pdc.h(pdc.t0).f();
            qoa titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.F3.f();
                Drawable drawable = this.F3.f[0];
                Rect rect = gl.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - gl.M(16.0f);
                i = gl.M(4.0f) + (rect.centerX() - gl.M(16.0f));
                ym ymVar = this.G3;
                if (ymVar != null) {
                    ymVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            vi3 vi3Var = new vi3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), o3aVarArr);
            if (f != null && fg3.g(f.emoji_status) > 0) {
                vi3Var.setExpireDateHint(fg3.g(f.emoji_status));
            }
            Long l = this.D3;
            if (l != null) {
                vi3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.F3.f[0];
                vi3Var.setSelected(drawable2 instanceof vl ? Long.valueOf(((vl) drawable2).h()) : null);
            }
            vi3Var.setSaveState(1);
            vi3Var.y(this.F3, titleTextView);
            wi3 wi3Var = new wi3(this, vi3Var);
            this.N0 = wi3Var;
            o3aVarArr[0] = wi3Var;
            wi3Var.showAsDropDown(this.actionBar, gl.M(16.0f), i2, 48);
            o3aVarArr[0].a();
        }
    }

    public final void l3(long j, boolean z) {
        if (this.f0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            ck3[] ck3VarArr = this.f0;
            if (i >= ck3VarArr.length) {
                return;
            }
            int childCount = ck3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.f0[i].a.getChildAt(i2);
                    if (childAt instanceof xf3) {
                        xf3 xf3Var = (xf3) childAt;
                        if (xf3Var.getDialogId() == j) {
                            xf3Var.d0(z, true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void l4() {
        ce7.s1(this.currentAccount).v4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        p5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0069, code lost:
    
        if (r13.H.bot_admin_rights != null) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [dk3, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        boolean V = fd2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = sc6.a0(null, null, 2131754059, chat.title, cec.k(X1, true));
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = a02;
        SpannableStringBuilder T2 = gl.T2(sc6.a0(null, null, 2131754060, chat.title, cec.k(X1, true)));
        Boolean bool = this.H.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().z2(chat, X1)) {
            charSequence = r10;
        }
        if (this.H.bot_admin_rights == null) {
            a0 = sc6.a0(null, null, 2131754062, cec.k(X1, true), chat.title);
        } else {
            String k = cec.k(X1, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.H.bot_admin_rights;
            int i = he9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                uv6.q(1, V ? sc6.M0(2131751281, null) : sc6.M0(2131751280, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                uv6.q(1, sc6.M0(2131751269, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                uv6.q(1, sc6.M0(2131751276, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                uv6.q(1, sc6.M0(V ? 2131751278 : 2131751273, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                uv6.q(1, sc6.M0(2131751285, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                uv6.q(1, sc6.M0(2131751287, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                uv6.q(1, sc6.M0(2131751270, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                uv6.q(1, sc6.M0(2131751288, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                uv6.q(1, sc6.M0(2131751260, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                uv6.q(1, sc6.M0(2131744550, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                uv6.q(1, sc6.M0(2131748438, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((ie9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((ie9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = sc6.a0(null, null, 2131754061, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", gl.T2(a0));
        hdVar.U = TextUtils.concat(T2, charSequence);
        alertDialog$Builder.j(sc6.a0("Send", null, 2131745360, new Object[0]), new sd(runnable, (byte) 7));
        alertDialog$Builder.g(sc6.a0("Cancel", null, 2131752562, new Object[0]), new sd(runnable2, (byte) 8));
        showDialog(hdVar);
    }

    public final void m4(nj0 nj0Var) {
        ArrayList arrayList = nj0Var.c;
        if (arrayList.size() != 1) {
            yx4.g1(false, nj0Var);
            return;
        }
        vy4 vy4Var = new vy4(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        vy4Var.b1(true);
        showDialog(vy4Var);
    }

    public final void m5(boolean z) {
        ck3[] ck3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            ck3VarArr = this.f0;
            if (i2 >= ck3VarArr.length) {
                break;
            }
            ck3VarArr[i2].a.F0();
            i2++;
        }
        char c = (!z || ck3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = ck3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().T0().size()) {
            return;
        }
        id7 id7Var = (id7) getMessagesController().T0().get(this.f0[c].h);
        boolean d = id7Var.d();
        ck3[] ck3VarArr2 = this.f0;
        if (d) {
            ck3 ck3Var = ck3VarArr2[c];
            ck3Var.s = this.T0;
            zj3 zj3Var = ck3Var.a;
            int i4 = zj3.C3;
            zj3Var.G1();
        } else {
            if (ck3VarArr2[c ^ 1].s == 7) {
                ck3VarArr2[c].s = 8;
            } else {
                ck3VarArr2[c].s = 7;
            }
            ck3VarArr2[c].a.setScrollEnabled(true);
            ce7 messagesController = getMessagesController();
            char c2 = this.f0[c].s == 8 ? (char) 1 : (char) 0;
            id7[] id7VarArr = messagesController.N;
            id7 id7Var2 = id7VarArr[c2];
            if (id7Var2 != id7Var) {
                id7VarArr[c2] = id7Var;
                int i5 = c2 ^ 1;
                if (id7VarArr[i5] == id7Var) {
                    id7VarArr[i5] = null;
                }
                if (id7VarArr[c2] != null) {
                    messagesController.h5(null);
                } else if (id7Var2 != null) {
                    id7Var2.k.clear();
                    id7Var2.l.clear();
                }
            }
        }
        ck3[] ck3VarArr3 = this.f0;
        if (ck3VarArr3.length > 1) {
            ck3VarArr3[1].F = id7Var.p;
        }
        ck3 ck3Var2 = ck3VarArr3[c];
        hi3 hi3Var = ck3Var2.d;
        hi3Var.h = ck3Var2.s;
        hi3Var.f();
        ck3 ck3Var3 = this.f0[c];
        di3 di3Var = ck3Var3.c;
        if (ck3Var3.s == 0 && x3() && this.f0[c].w == 2) {
            i = 1;
        }
        di3Var.g1(i, (int) this.O);
        L2(this.f0[c]);
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0216 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList n3(int i, int i2, int i3, boolean z) {
        boolean z2;
        long j;
        ArrayList arrayList;
        if (z && (arrayList = this.T1) != null) {
            return arrayList;
        }
        ce7 s1 = ce7.s1(k5.a(i).a);
        ej6 ej6Var = s1.R;
        ArrayList arrayList2 = s1.K;
        ArrayList arrayList3 = s1.J;
        ArrayList arrayList4 = s1.I;
        ArrayList arrayList5 = s1.H;
        ArrayList arrayList6 = s1.M;
        ArrayList arrayList7 = s1.G;
        if (i2 == 0) {
            return (i3 == 0 && D3()) ? s1.q4 : s1.W0(i3);
        }
        if (i2 == 10 || i2 == 13) {
            return s1.F;
        }
        if (i2 == 2) {
            ArrayList arrayList8 = new ArrayList(arrayList4.size() + arrayList5.size() + arrayList7.size() + 2);
            if (arrayList5.size() > 0 && this.A2) {
                arrayList8.add(new yj3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.x2) {
                arrayList8.add(new yj3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.A2 && fd2.U(i, -dialog.id)) || (this.x2 && (fd2.m0(i, -dialog.id) || !fd2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new yj3(2));
                            r9 = false;
                        }
                        arrayList8.add(dialog);
                    }
                }
            }
            return arrayList8;
        }
        if (i2 == 3) {
            return s1.E;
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
            id7 id7Var = s1.N[i2 != 7 ? 1 : 0];
            return id7Var == null ? s1.W0(i3) : this.T0 == 3 ? id7Var.l : id7Var.k;
        }
        if (i2 == 9) {
            return s1.L;
        }
        if (i2 != 1 && i2 != 16 && i2 != 14) {
            if (i2 != 15) {
                return new ArrayList();
            }
            ArrayList arrayList9 = new ArrayList();
            TLRPC.User X1 = s1.X1(Long.valueOf(this.I));
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                ConcurrentHashMap concurrentHashMap = s1.d;
                int size2 = arrayList2.size();
                while (r8 < size2) {
                    Object obj = arrayList2.get(r8);
                    r8++;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) obj;
                    if (z4(getMessagesController().X1(Long.valueOf(dialog2.id)))) {
                        arrayList9.add(dialog2);
                    }
                }
                for (TLRPC.User user : concurrentHashMap.values()) {
                    if (user != null && !ej6Var.d(user.id) && z4(user)) {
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
                    ConcurrentHashMap concurrentHashMap2 = s1.b;
                    if (z3) {
                        arrayList3 = arrayList6;
                    }
                    int size3 = arrayList3.size();
                    while (r8 < size3) {
                        Object obj2 = arrayList3.get(r8);
                        r8++;
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) obj2;
                        if (y4(getMessagesController().M0(Long.valueOf(-dialog3.id)), X1)) {
                            arrayList9.add(dialog3);
                        }
                    }
                    for (TLRPC.Chat chat : concurrentHashMap2.values()) {
                        if (chat != null && !ej6Var.d(-chat.id) && y4(chat, X1)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (fd2.T(chat)) {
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
        ArrayList arrayList10 = this.Z3;
        if (arrayList10 != null) {
            return arrayList10;
        }
        this.Z3 = new ArrayList();
        r9 = i2 == 16;
        if (this.B2 || this.C2 || r9) {
            int size4 = arrayList2.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj3 = arrayList2.get(i5);
                i5++;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) obj3;
                TLRPC.User X12 = s1.X1(Long.valueOf(dialog4.id));
                if (X12 != null && !cec.z(X12)) {
                    if (!r9) {
                        if (X12.bot) {
                            if (this.C2) {
                                if (cec.D(X12)) {
                                }
                            }
                        } else if (this.B2) {
                            if (cec.D(X12)) {
                            }
                        }
                        this.Z3.add(dialog4);
                    } else if (!cec.C(X12.id) && !ce7.K2(X12)) {
                        this.Z3.add(dialog4);
                    }
                }
            }
        }
        if (this.x2 || (((z2 = this.z2) && this.y2) || r9)) {
            int size5 = arrayList6.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj4 = arrayList6.get(i6);
                i6++;
                TLRPC.Dialog dialog5 = (TLRPC.Dialog) obj4;
                TLRPC.Chat M0 = s1.M0(Long.valueOf(-dialog5.id));
                if (M0 != null && !fd2.V(M0)) {
                    if (r9) {
                        if (fd2.n0(M0)) {
                            this.Z3.add(dialog5);
                        }
                    } else if (s1.x(dialog5)) {
                        this.Z3.add(dialog5);
                    }
                }
            }
        } else if (z2 || this.y2 || r9) {
            int size6 = arrayList6.size();
            int i7 = 0;
            while (i7 < size6) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                TLRPC.Dialog dialog6 = (TLRPC.Dialog) obj5;
                TLRPC.Chat M02 = s1.M0(Long.valueOf(-dialog6.id));
                if (M02 != null && !fd2.V(M02)) {
                    if (r9) {
                        if (fd2.n0(M02)) {
                            this.Z3.add(dialog6);
                        }
                    } else if (s1.x(dialog6)) {
                        if (this.z2) {
                            if (!fd2.n0(M02)) {
                                this.Z3.add(dialog6);
                            }
                        }
                        if (this.y2 && fd2.n0(M02)) {
                            this.Z3.add(dialog6);
                        }
                    }
                }
            }
        }
        if (this.A2 || r9) {
            int size7 = arrayList3.size();
            while (r8 < size7) {
                Object obj6 = arrayList3.get(r8);
                r8++;
                TLRPC.Dialog dialog7 = (TLRPC.Dialog) obj6;
                TLRPC.Chat M03 = s1.M0(Long.valueOf(-dialog7.id));
                if (r9) {
                    if (M03 instanceof TLRPC.TL_channel) {
                        this.Z3.add(dialog7);
                    }
                } else if (s1.x(dialog7)) {
                    this.Z3.add(dialog7);
                }
            }
        }
        ce7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.Z3;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.t4);
        }
        return this.Z3;
    }

    public final void n4() {
        pj0 a = pj0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        nj0 nj0Var = a.c;
        if (nj0Var != null && !set.contains(nj0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = ce7.s1(i).Y3.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            ep7.f(i).k(ep7.j5, new Object[0]);
        }
        ce7.s1(this.currentAccount).v4(0L, "BIRTHDAY_CONTACTS_TODAY");
        p5();
        w21 G = e31.b0(this).G(R.raw.gift, 4, sc6.M0(2131753315, null));
        G.j = 5000;
        G.j();
    }

    public final void n5() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        oy9 oy9Var = this.a0;
        float measuredHeight = (oy9Var == null || oy9Var.getVisibility() == 8) ? 0.0f : this.a0.getMeasuredHeight();
        float M = this.L ? gl.M(81.0f) : 0.0f;
        boolean z = this.L;
        float f8 = this.O;
        float f9 = this.z1;
        if (z) {
            f = (measuredHeight * f9) + me4.A(1.0f, f9, M, f8);
            f2 = this.z3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.z3;
        }
        float f10 = f + f2 + this.U;
        qj3 qj3Var = this.Y;
        float M2 = gl.M(4.0f) * ((qj3Var == null || qj3Var.getVisibility() != 0) ? 0.0f : this.Y.getAlpha());
        rj3 rj3Var = this.A0;
        if (rj3Var != null) {
            rj3Var.setTranslationY(f10 - M2);
            f4 = this.A0.getAlpha();
            f5 = (this.A0.getUnreadOnlyBannerHeight() + gl.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        gk3 gk3Var = this.L1;
        if (gk3Var != null) {
            gk3Var.setTranslationY(gl.S1(f3 - M2, (-gl.M(3.0f)) - (this.b0 == null ? gl.M(44.0f) : 0), this.b.e));
            f6 = this.L1.getMetadata().c.a;
            f7 = this.L1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        fk3 fk3Var = this.M1;
        if (fk3Var != null) {
            fk3Var.setTranslationY(f10 - M2);
            float V1 = gl.V1(Math.min(f6, f4), gl.M(7.0f), gl.M(50.0f));
            fk3 fk3Var2 = this.M1;
            float min = Math.min(gl.M(40.0f), (f7 + f5) - V1);
            Matrix matrix = fk3Var2.b;
            if (fk3Var2.e != V1 || fk3Var2.f != min) {
                fk3Var2.e = V1;
                fk3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, V1);
                LinearGradient linearGradient = fk3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                fk3Var2.invalidate();
            }
            this.M1.setAlpha(Math.max(f4, f6));
        }
    }

    public final float o3(boolean z) {
        return (z ? 1.0f - this.b.e : 1.0f) * (1.0f - s3()) * this.r.e;
    }

    public final void o4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            w21 I = e31.b0(this).I(R.raw.gift, sc6.M0(2131746577, null), sc6.M0(2131746576, null));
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
            getMessagesStorage().l2(userFull, false);
        }
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            ks2.v(null, 2131743526, e31.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = sc6.M0(2131746573, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131746574, null);
            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
            showDialog(hdVar);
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
    public final void o5(boolean z) {
        boolean z2;
        r7 r7Var;
        ?? r5;
        a8 a8Var;
        r7 r7Var2;
        rj3 rj3Var;
        yg4 e;
        rj3 rj3Var2;
        yg4 e2;
        TLRPC.User X1;
        this.X2 = false;
        this.V2 = 0;
        this.S2 = 0;
        this.R2 = 0;
        this.Q2 = 0;
        this.P2 = 0;
        this.W2 = 0;
        this.T2 = 0;
        this.U2 = 0;
        if (z) {
            return;
        }
        ArrayList arrayList = this.K2;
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
            TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(((Long) arrayList.get(i)).longValue());
            long j = e3;
            if (dialog != null) {
                long j2 = dialog.id;
                boolean G3 = G3(dialog);
                boolean z3 = dialog.unread_count != 0 || dialog.unread_mark;
                if (getMessagesController().v2(j2)) {
                    this.W2++;
                }
                if (getMessagesController().p2(j2, 0L, null)) {
                    this.S2++;
                } else {
                    this.R2++;
                }
                if (z3) {
                    this.P2++;
                }
                if (this.Y2 == 1 || dialog.folder_id == 1) {
                    this.V2++;
                } else if (j2 != j && dialog.community_id == 0 && j2 != 777000 && !getMessagesController().G2(j2, false)) {
                    i5++;
                }
                if (dialog.community_id != 0) {
                    i3++;
                }
                if (!fg3.D(j2) || j2 == j || j2 == 489000 || ce7.K2(getMessagesController().X1(Long.valueOf(j2)))) {
                    i7++;
                } else if (uv6.v("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.U2++;
                }
                if (fg3.x(dialog)) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (getMessagesController().G2(dialog.id, true)) {
                        this.T2++;
                        int i8 = getMessagesController().t2;
                        int i9 = ce7.s5;
                        if (i8 == 1) {
                            i2++;
                            this.X2 = true;
                        }
                    } else {
                        if (G3) {
                            i6++;
                        } else {
                            this.Q2++;
                        }
                        if (M0 == null || !M0.megagroup) {
                            this.T2++;
                        } else if (fd2.t0(M0)) {
                            this.T2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = fg3.y(dialog.id);
                    if (y) {
                        getMessagesController().M0(Long.valueOf(-dialog.id));
                    }
                    if (fg3.B(dialog.id)) {
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        X1 = (y || !fg3.D(dialog.id)) ? null : getMessagesController().X1(Long.valueOf(dialog.id));
                    }
                    if (X1 != null && X1.bot) {
                        int i10 = ce7.s5;
                    }
                    if (G3) {
                        i6++;
                    } else {
                        this.Q2++;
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
        r7 r7Var3 = this.l1;
        if (r7Var3 != null) {
            if (i2 != size || i3 > 0) {
                r7Var3.setVisibility(8);
            } else {
                r7Var3.setVisibility(0);
            }
        }
        a8 a8Var2 = this.t1;
        if (a8Var2 != null) {
            int i11 = this.T2;
            if ((i11 == 0 || i11 == size) && ((i4 == 0 || i4 == size) && i3 <= 0)) {
                a8Var2.setVisibility(0);
                int i12 = this.T2;
                a8 a8Var3 = this.t1;
                if (i12 != 0) {
                    a8Var3.setText(sc6.M0(2131752045, null));
                } else {
                    a8Var3.setText(sc6.M0(2131752046, null));
                }
            } else {
                a8Var2.setVisibility(8);
            }
        }
        a8 a8Var4 = this.s1;
        if (a8Var4 != null && this.o1 != null) {
            if (this.V2 != 0 && i3 == 0 && this.a3 == 0) {
                String M02 = sc6.M0(2131743562, null);
                this.s1.j(M02, R.drawable.msg_unarchive, null);
                this.o1.setIcon(R.drawable.msg_unarchive);
                this.o1.setContentDescription(M02);
                rj3 rj3Var3 = this.A0;
                if (rj3Var3 == null || rj3Var3.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.a3 == 0) {
                String M03 = sc6.M0(2131754157, null);
                this.s1.j(M03, R.drawable.msg_archive, null);
                this.o1.setIcon(R.drawable.msg_archive);
                this.o1.setContentDescription(M03);
                rj3 rj3Var4 = this.A0;
                if (rj3Var4 == null || rj3Var4.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else {
                a8Var4.setVisibility(8);
                this.o1.setVisibility(8);
            }
        }
        r7 r7Var4 = this.m1;
        if (r7Var4 != null && this.p1 != null) {
            if (this.Q2 + i6 == size && this.a3 == 0) {
                rj3 rj3Var5 = this.A0;
                if (rj3Var5 == null || rj3Var5.getVisibility() != 0) {
                    this.m1.setVisibility(0);
                    this.p1.setVisibility(8);
                } else {
                    this.p1.setVisibility(0);
                    this.m1.setVisibility(8);
                }
            } else {
                r7Var4.setVisibility(8);
                this.p1.setVisibility(8);
            }
        }
        a8 a8Var5 = this.v1;
        if (a8Var5 != null) {
            if (i7 != 0) {
                a8Var5.setVisibility(8);
            } else {
                a8Var5.setVisibility(0);
            }
        }
        if (this.r1 != null) {
            rj3 rj3Var6 = this.A0;
            boolean z4 = rj3Var6 == null || rj3Var6.getVisibility() != 0 || ((e2 = (rj3Var2 = this.A0).e()) != null && e2.a == rj3Var2.M);
            if (!z4) {
                try {
                    z4 = size >= n3(this.currentAccount, this.f0[0].d.h, this.Y2, this.U1).size();
                } catch (Exception unused) {
                }
            }
            a8 a8Var6 = this.r1;
            if (!z4) {
                z2 = false;
                a8Var6.setVisibility(0);
                if (this.q1 != null) {
                    if (this.Y2 != 1) {
                        if (this.A0 != null && o3(z2) > 0.5f && (e = (rj3Var = this.A0).e()) != null && e.a == rj3Var.M) {
                            int i13 = xh4.w1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().G0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                id7 id7Var = (id7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!xh4.E0(this, id7Var, arrayList6, true, true).isEmpty() && !id7Var.d()) {
                                    arrayList4.add(id7Var);
                                }
                                i14++;
                                arrayList3 = arrayList6;
                            }
                        }
                        this.q1.setVisibility(8);
                    }
                    this.q1.setVisibility(0);
                }
                r7Var = this.n1;
                if (r7Var != null) {
                    r5 = 0;
                } else if (this.S2 != 0) {
                    r7Var.setIcon(R.drawable.msg_unmute);
                    r5 = 0;
                    this.n1.setContentDescription(sc6.M0(2131752122, null));
                } else {
                    r5 = 0;
                    r7Var.setIcon(R.drawable.msg_mute);
                    this.n1.setContentDescription(sc6.M0(2131752132, null));
                }
                a8Var = this.u1;
                if (a8Var != 0) {
                    if (this.P2 != 0) {
                        a8Var.j(sc6.M0(2131748427, r5), R.drawable.msg_markread, r5);
                        this.u1.setVisibility(0);
                    } else if (this.W2 == 0 && i3 == 0) {
                        a8Var.j(sc6.M0(2131748426, r5), R.drawable.msg_markunread, r5);
                        this.u1.setVisibility(0);
                    } else {
                        a8Var.setVisibility(8);
                    }
                }
                r7Var2 = this.m1;
                if (r7Var2 != null || this.p1 == null) {
                }
                if (this.Q2 != 0) {
                    r7Var2.setIcon(R.drawable.msg_pin);
                    this.m1.setContentDescription(sc6.M0(2131746956, null));
                    this.p1.setText(sc6.M0(2131751410, null));
                    return;
                } else {
                    r7Var2.setIcon(R.drawable.msg_unpin);
                    this.m1.setContentDescription(sc6.M0(2131743492, null));
                    this.p1.setText(sc6.M0(2131751409, null));
                    return;
                }
            }
            a8Var6.setVisibility(8);
        }
        z2 = false;
        if (this.q1 != null) {
        }
        r7Var = this.n1;
        if (r7Var != null) {
        }
        a8Var = this.u1;
        if (a8Var != 0) {
        }
        r7Var2 = this.m1;
        if (r7Var2 != null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (!this.H3.c() || !this.H3.getFragment().onBackPressed(z)) {
            gv5 gv5Var = this.M0;
            if (gv5Var == null) {
                rj3 rj3Var = this.A0;
                if (rj3Var == null || !rj3Var.n) {
                    a aVar = this.actionBar;
                    if (aVar == null || !aVar.z()) {
                        if (!this.b.f) {
                            rj3 rj3Var2 = this.A0;
                            if (rj3Var2 != null && rj3Var2.getVisibility() == 0 && !this.j3) {
                                rj3 rj3Var3 = this.A0;
                                if (!rj3Var3.Q && !this.o3) {
                                    ArrayList arrayList = rj3Var3.h;
                                    if (!arrayList.isEmpty() && rj3Var3.M != ((yg4) arrayList.get(0)).a) {
                                        if (z) {
                                            rj3 rj3Var4 = this.A0;
                                            ArrayList arrayList2 = rj3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                rj3Var4.i((yg4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            ki3 ki3Var = this.D1;
                            if (ki3Var == null || !ki3Var.U0()) {
                                ri3 ri3Var = this.F0;
                                if (ri3Var.P != 0 || ri3Var.T.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                ri3Var.h.B0(0);
                                return false;
                            }
                            if (z) {
                                this.D1.N0(true);
                            }
                        } else if (z) {
                            this.Y.r.getText().clear();
                            this.Z.b(false);
                            this.Y.r.clearFocus();
                            return false;
                        }
                    } else if (z) {
                        kj3 kj3Var = this.D0;
                        if (kj3Var != null && kj3Var.getVisibility() == 0) {
                            this.D0.S(false);
                        }
                        z3(true);
                        return false;
                    }
                } else if (z) {
                    rj3Var.setIsEditing(false);
                    c5(false);
                    return false;
                }
            } else if (z) {
                gv5Var.v();
                this.M0 = null;
                return false;
            }
        } else if (z) {
            this.H3.a();
            kj3 kj3Var2 = this.D0;
            if (kj3Var2 != null) {
                kj3Var2.T();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        sb sbVar;
        rj3 rj3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.o(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                kj3 kj3Var = this.D0;
                if (kj3Var != null) {
                    kj3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (rj3Var = this.A0) != null && rj3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.O);
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            if (i != 0 && i != currentActionBarHeight && i >= currentActionBarHeight / 2) {
                this.f0[0].a.canScrollVertically(1);
            }
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        if (!isInPreviewMode() && (sbVar = this.L0) != null && sbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        W2();
        this.s0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        jh5 jh5Var;
        super.onBecomeFullyVisible();
        if (E3()) {
            SharedPreferences e1 = ce7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = n3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                ce7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                a5();
            }
        }
        if (this.s0 && !this.t0 && (jh5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            jh5Var.w();
        }
        gl.e3(new lh3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        gv5 gv5Var = this.M0;
        if (gv5Var != null) {
            gv5Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        hd hdVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (hdVar = this.V1) != null && dialog == hdVar && getParentActivity() != null) {
            B2(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.n2 = bundle.getBoolean("onlySelect", false);
            this.o2 = this.arguments.getBoolean("canSelectTopics", false);
            this.s2 = this.arguments.getBoolean("cantSendToChannels", false);
            this.T0 = this.arguments.getInt("dialogsType", 0);
            this.P0 = this.arguments.getBoolean("quote", false);
            this.O0 = this.arguments.getBoolean("reply_to", false);
            this.Q0 = this.arguments.getLong("reply_to_author", 0L);
            this.R0 = this.arguments.getLong("reply_to_channel_direct", 0L);
            this.S0 = this.arguments.getLong("forward_into_channel", 0L);
            this.h2 = this.arguments.getString("selectAlertString");
            this.i2 = this.arguments.getString("selectAlertStringGroup");
            this.j2 = this.arguments.getString("addToGroupAlertString");
            this.t2 = this.arguments.getBoolean("allowSwitchAccount");
            this.u2 = this.arguments.getBoolean("checkCanWrite", true);
            this.v2 = this.arguments.getBoolean("afterSignup", false);
            this.Y2 = this.arguments.getInt("folderId", 0);
            long j = this.arguments.getLong("community_id", 0L);
            this.a3 = j;
            if (j != 0) {
                this.b3 = getMessagesController().M0(Long.valueOf(this.a3));
                this.c3 = getMessagesController().N0(this.a3);
            }
            this.k2 = this.arguments.getBoolean("resetDelegate", true);
            this.U0 = this.arguments.getInt("messagesCount", 0);
            this.V0 = this.arguments.getInt("hasPoll", 0);
            this.W0 = this.arguments.getBoolean("hasInvoice", false);
            this.w2 = this.arguments.getBoolean("showSetPasswordConfirm", this.w2);
            this.arguments.getInt("otherwiseRelogin");
            this.x2 = this.arguments.getBoolean("allowGroups", true);
            this.y2 = this.arguments.getBoolean("allowMegagroups", true);
            this.z2 = this.arguments.getBoolean("allowLegacyGroups", true);
            this.A2 = this.arguments.getBoolean("allowChannels", true);
            this.B2 = this.arguments.getBoolean("allowUsers", true);
            this.C2 = this.arguments.getBoolean("allowBots", true);
            this.D2 = this.arguments.getBoolean("closeFragment", true);
            this.G = this.arguments.getBoolean("allowGlobalSearch", true);
            this.X = this.arguments.getBoolean("hasMainTabs", false);
            byte[] byteArray = this.arguments.getByteArray("requestPeerType");
            if (byteArray != null) {
                try {
                    SerializedData serializedData = new SerializedData(byteArray);
                    this.H = TLRPC.RequestPeerType.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                    serializedData.cleanup();
                } catch (Exception unused) {
                }
            }
            this.I = this.arguments.getLong("requestPeerBotId", 0L);
        }
        if (this.T0 == 0) {
            this.W1 = ce7.f1().getBoolean("askAboutContacts", true);
            kha.t();
        }
        ep7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new hba(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.e(ep7.l4);
            if (!this.n2) {
                this.L3.e(ep7.L4);
                this.L3.e(ep7.D4);
                this.L3.b(ep7.R2);
                this.L3.b(ep7.d2);
            }
            hba hbaVar = this.L3;
            hbaVar.b(ep7.r);
            hbaVar.b(ep7.O2);
            hbaVar.b(ep7.P2);
            hbaVar.b(ep7.Q2);
            hbaVar.b(2);
            hbaVar.b(ep7.Y);
            hbaVar.b(ep7.N);
            hbaVar.b(ep7.I2);
            hbaVar.b(ep7.h0);
            hbaVar.b(ep7.f0);
            hbaVar.b(ep7.I);
            hbaVar.b(ep7.J);
            hbaVar.b(ep7.L);
            hbaVar.b(ep7.P0);
            hbaVar.b(ep7.s0);
            hbaVar.b(ep7.t5);
            hbaVar.b(ep7.S0);
            hbaVar.b(ep7.T1);
            hbaVar.b(ep7.e5);
            hbaVar.b(ep7.K2);
            hbaVar.b(ep7.d0);
            hbaVar.b(ep7.s1);
            hbaVar.b(ep7.b5);
            hbaVar.b(ep7.c5);
            hbaVar.b(ep7.M);
            hbaVar.b(ep7.p5);
            hbaVar.b(ep7.i5);
            this.L3.e(ep7.n0);
        }
        hba hbaVar2 = this.L3;
        hbaVar2.b(ep7.v);
        hbaVar2.b(ep7.V4);
        hbaVar2.b(ep7.d5);
        hbaVar2.b(ep7.T);
        hbaVar2.b(ep7.O4);
        hbaVar2.b(ep7.w5);
        hbaVar2.b(ep7.y5);
        hbaVar2.b(ep7.b3);
        hbaVar2.b(ep7.f3);
        hbaVar2.b(ep7.j5);
        hbaVar2.b(ep7.A3);
        hbaVar2.b(ep7.C3);
        hbaVar2.b(ep7.V5);
        hbaVar2.b(ep7.W5);
        hbaVar2.b(ep7.S3);
        hbaVar2.b(ep7.T3);
        if (this.T0 == 0) {
            this.L3.b(ep7.C5);
            this.L3.b(ep7.P1);
        }
        w4(getAccountInstance());
        s8b O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new w7b(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            m93 m93Var = this.X3;
            if (m93Var.getParent() != null) {
                ((ViewGroup) m93Var.getParent()).removeView(m93Var);
            }
            this.X3 = null;
        }
        if (E3()) {
            s8b O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().Q3) {
            wv9 F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().e3(0, this.a3, true);
        }
        pj0 a = pj0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = g11.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new xe(a, (byte) 3));
            }
        }
        this.o4 = this.X ? gl.M(72.0f) : 0;
        this.p4 = this.X ? gl.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        gl.r(this.T3);
        gl.r(this.Q3);
        this.P3.A();
        super.onFragmentDestroy();
        hba hbaVar = this.L3;
        if (hbaVar != null) {
            hbaVar.a();
            this.L3 = null;
        }
        ki3 ki3Var = this.D1;
        if (ki3Var != null) {
            ki3Var.g1();
        }
        fha fhaVar = this.I2;
        if (fhaVar != null) {
            fhaVar.j();
        }
        fe3 fe3Var = this.J2;
        if (fe3Var != null) {
            gl.r(fe3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = yy4.l1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            ki3 ki3Var = this.D1;
            int i = 0;
            if (ki3Var == null || !ki3Var.U0()) {
                while (true) {
                    ck3[] ck3VarArr = this.f0;
                    if (i >= ck3VarArr.length) {
                        break;
                    }
                    ck3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(f);
                    w21 w21Var = this.q3;
                    if (w21Var != null) {
                        w21Var.l();
                    }
                }
                kj3 kj3Var = this.D0;
                if (kj3Var != null) {
                    kj3Var.setTranslationY(this.K0 + this.J0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                ck3[] ck3VarArr2 = this.f0;
                if (i >= ck3VarArr2.length) {
                    break;
                }
                ck3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(0.0f);
                w21 w21Var2 = this.q3;
                if (w21Var2 != null) {
                    w21Var2.l();
                }
            }
            kj3 kj3Var2 = this.D0;
            if (kj3Var2 != null) {
                kj3Var2.setTranslationY(this.J0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        gl.r(this.Q3);
        this.P3.A();
        w21 w21Var = this.T;
        if (w21Var != null) {
            w21Var.b();
            this.T = null;
        }
        ui3 ui3Var = this.H3;
        if (ui3Var != null) {
            ui3Var.r = true;
            bj3 bj3Var = ui3Var.a;
            if (bj3Var != null) {
                bj3Var.onPause();
            }
        }
        gv5 gv5Var = this.M0;
        if (gv5Var != null) {
            gv5Var.v();
        }
        ki3 ki3Var = this.D1;
        if (ki3Var != null) {
            ki3Var.i1();
        }
        int i = 0;
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        setBulletinDelegate(null);
        if (this.f0 == null) {
            return;
        }
        while (true) {
            ck3[] ck3VarArr = this.f0;
            if (i >= ck3VarArr.length) {
                return;
            }
            ck3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        ab0 ab0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (ab0Var = FilesMigrationService.e) == null) {
                    return;
                }
                ab0Var.E0();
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
                            dr7.n(this.currentAccount).Y();
                            break;
                        } else {
                            nq7.E0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            ho5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            gl.d3(new lh3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = ce7.f1().edit();
                            this.W1 = false;
                            edit.putBoolean("askAboutContacts", false).commit();
                            break;
                        }
                }
            }
        }
        if (this.B0) {
            this.B0 = false;
            d5();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        dk3 dk3Var;
        ck3 ck3Var;
        hi3 hi3Var;
        sz9 sz9Var;
        sb sbVar;
        super.onResume();
        v4();
        ri3 ri3Var = this.F0;
        if (ri3Var != null) {
            ArrayList arrayList = ri3Var.y;
            s8b s8bVar = ri3Var.s;
            s8bVar.k(s8bVar.g);
            s8bVar.k(s8bVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = s8bVar.x(((vg3) arrayList.get(i)).c);
                if (x != null) {
                    s8bVar.Z(x);
                }
            }
        }
        ui3 ui3Var = this.H3;
        if (ui3Var != null) {
            ui3Var.r = false;
            bj3 bj3Var = ui3Var.a;
            if (bj3Var != null) {
                bj3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).w() && (sbVar = this.L0) != null && sbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                ck3[] ck3VarArr = this.f0;
                if (i2 >= ck3VarArr.length) {
                    break;
                }
                ck3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().h5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    ck3[] ck3VarArr2 = this.f0;
                    if (i3 >= ck3VarArr2.length) {
                        break;
                    }
                    ck3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        E5(-1, false);
        ki3 ki3Var = this.D1;
        if (ki3Var != null) {
            ki3Var.j1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        kj3 kj3Var = this.D0;
        if (kj3Var != null && (sz9Var = kj3Var.e0) != null) {
            sz9Var.f();
        }
        boolean z = this.v2 || getUserConfig().a0 == null;
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        byte b2 = 9;
        if (z && this.Y2 == 0 && this.a3 == 0 && this.e2 && !this.n2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.e2 = false;
                boolean z2 = parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0;
                int i4 = Build.VERSION.SDK_INT;
                boolean z3 = (i4 <= 28 || g11.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                dk3Var = this;
                ev2 ev2Var = new ev2(dk3Var, z4, z2, z3, parentActivity);
                if (dk3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                gl.e3(ev2Var, j);
            } else {
                dk3Var = this;
            }
        } else {
            dk3Var = this;
            if (!dk3Var.n2 && dk3Var.Y2 == 0 && dk3Var.a3 == 0 && e6f.b() && !e6f.a()) {
                if (dk3Var.getParentActivity() == null) {
                    return;
                }
                if (!ce7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dk3Var.getParentActivity());
                    int i5 = pqb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, dk3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, dk3Var.getResourceProvider());
                    String M0 = sc6.M0(2131747017, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.U = M0;
                    alertDialog$Builder.j(sc6.M0(2131747019, null), new gh3(dk3Var, b));
                    alertDialog$Builder.g(sc6.M0(2131751729, null), new ma3((byte) 15));
                    dk3Var.showDialog(hdVar);
                }
            } else if (dk3Var.Y2 == 0 && dk3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (dk3Var.getParentActivity() == null) {
                    return;
                }
                if (!ce7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dk3Var.getParentActivity());
                    int i6 = pqb.L5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, dk3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, dk3Var.getResourceProvider());
                    String M02 = sc6.M0(2131747033, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.U = M02;
                    alertDialog$Builder2.j(sc6.M0(2131747019, null), new gh3(dk3Var, b2));
                    alertDialog$Builder2.g(sc6.M0(2131751729, null), new ma3((byte) 16));
                    dk3Var.showDialog(hdVar2);
                }
            }
        }
        dk3Var.d5();
        if (dk3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                ck3[] ck3VarArr3 = dk3Var.f0;
                if (i7 >= ck3VarArr3.length) {
                    break;
                }
                ck3 ck3Var2 = ck3VarArr3[i7];
                if (ck3Var2.s == 0 && ck3Var2.w == 2 && ck3Var2.c.K0() == 0 && dk3Var.x3()) {
                    dk3Var.f0[i7].c.g1(1, (int) dk3Var.O);
                }
                ck3[] ck3VarArr4 = dk3Var.f0;
                if (i7 == 0) {
                    ck3VarArr4[i7].d.getClass();
                } else {
                    ck3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        dk3Var.f5();
        dk3Var.setBulletinDelegate(new s10(dk3Var, b2));
        if (dk3Var.s3) {
            gl.W2(dk3Var.getParentActivity(), dk3Var.classGuid);
        }
        dk3Var.F5(0, false);
        dk3Var.v5(false, true);
        dk3Var.D5(false);
        dk3Var.M2();
        dk3Var.W2();
        if (dk3Var.A0 == null || (ck3Var = dk3Var.f0[0]) == null || (hi3Var = ck3Var.d) == null) {
            return;
        }
        int i8 = hi3Var.h;
        if (i8 == 7 || i8 == 8) {
            id7 id7Var = dk3Var.getMessagesController().N[i8 != 7 ? (char) 1 : (char) 0];
            if (id7Var != null) {
                dk3Var.A0.k(id7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (kha.o() <= 0) {
            boolean z2 = g11.a;
        } else if (this.f4 && this.g4 == null) {
            Y4(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(pqb.d6));
            G2();
            q5();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        sb sbVar;
        dk3 dk3Var;
        ui3 ui3Var = this.H3;
        if (ui3Var == null || !ui3Var.c()) {
            if (z && (sbVar = this.L0) != null && sbVar.getVisibility() == 0) {
                this.L0.setVisibility(8);
                this.L0.setBackground(null);
            }
            if (z && this.v2) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                if (getParentActivity() instanceof LaunchActivity) {
                    ((LaunchActivity) getParentActivity()).w0.c(false);
                }
            }
        } else {
            this.H3.getFragment().onTransitionAnimationEnd(z, z2);
        }
        if (!z && (dk3Var = this.Z2) != null) {
            dk3Var.removeSelfFromStack();
        }
        W2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        ui3 ui3Var = this.H3;
        if (ui3Var == null || !ui3Var.c()) {
            sb sbVar = this.L0;
            if (sbVar != null && sbVar.getVisibility() == 0) {
                sb sbVar2 = this.L0;
                if (z) {
                    sbVar2.setAlpha(1.0f - f);
                } else {
                    sbVar2.setAlpha(f);
                }
            }
        } else {
            this.H3.getFragment().onTransitionAnimationProgress(z, f);
        }
        W2();
    }

    public final int p3() {
        if (!this.L) {
            return gl.M(48.0f);
        }
        return gl.M(48.0f) + gl.M(81.0f);
    }

    public final /* synthetic */ void p4(TL_account.TL_birthday tL_birthday) {
        TL_account.TL_birthday tL_birthday2;
        TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
        updatebirthday.flags |= 1;
        updatebirthday.birthday = tL_birthday;
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 != null) {
            tL_birthday2 = Y1.birthday;
            Y1.flags2 |= 32;
            Y1.birthday = tL_birthday;
        } else {
            tL_birthday2 = null;
        }
        getMessagesController().j2();
        getConnectionsManager().sendRequest(updatebirthday, new fn0((Object) this, (Object) Y1, (Object) tL_birthday2, (byte) 21), 1024);
        ce7.s1(this.currentAccount).v4(0L, "BIRTHDAY_SETUP");
        p5();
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
    public final void p5() {
        boolean z;
        ui3 ui3Var;
        fm0 fm0Var;
        boolean z2;
        boolean z3;
        l9 l9Var;
        ui3 ui3Var2;
        hw4 hw4Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z4;
        obc obcVar;
        boolean z5;
        ui3 ui3Var3;
        long j;
        nj0 b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.L1 == null || this.O1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        dl3 dl3Var = this.O1;
        final byte b2 = 0;
        String str = null;
        if (dl3Var != null) {
            try {
                ((j49) ((rb0) dl3Var.h.getImageReceiver().n0).K).M(null);
            } catch (Exception unused) {
            }
            dl3 dl3Var2 = this.O1;
            dl3Var2.setCompact(false);
            dl3Var2.a(pdc.t0, null);
            de0 de0Var = dl3Var2.h;
            de0Var.setVisibility(8);
            de0Var.b();
        }
        byte b3 = 19;
        byte b4 = 2;
        long j4 = 0;
        final byte b5 = 1;
        if (!isInPreviewMode()) {
            byte b6 = 12;
            if (getMessagesController().x2()) {
                this.O1.setOnClickListener(new fh3(this, b6));
                this.O1.c(sc6.M0(2131754696, null), sc6.M0(2131754697, null), false, true);
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().v3.contains("SETUP_PASSKEY")) {
                this.O1.setOnClickListener(new fh3(this, b3));
                this.O1.b(yv3.p(sc6.M0(2131747349, null), this.O1.c, new lh3(this, b6)), sc6.M0(2131747350, null));
                this.O1.setOnCloseListener(new fh3(this, (byte) 25));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().v3.contains("PREMIUM_GRACE")) {
                this.O1.setOnClickListener(new fh3(this, (byte) 26));
                this.O1.b(yv3.p(sc6.M0(2131749288, null), this.O1.c, new lh3(this, b6)), sc6.M0(2131749292, null));
                this.O1.setOnCloseListener(new fh3(this, (byte) 27));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().x3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                y57.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable A5 = y57.A5(yv3.m(spannableStringBuilder, this.O1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.O1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                y57.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.O1.b(A5, y57.A5(yv3.m(spannableStringBuilder2, this.O1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.O1.d.getPaint().getFontMetricsInt(), false));
                this.O1.setOnClickListener(new View.OnClickListener(this) { // from class: xh3
                    public final /* synthetic */ dk3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        dk3 dk3Var = this.b;
                        switch (b7) {
                            case 0:
                                n01.u(dk3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                dk3Var.k4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
                this.O1.setOnCloseListener(new View.OnClickListener(this) { // from class: xh3
                    public final /* synthetic */ dk3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        dk3 dk3Var = this.b;
                        switch (b7) {
                            case 0:
                                n01.u(dk3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                dk3Var.k4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.Y2 == 0 && this.a3 == 0 && ce7.s1(this.currentAccount).v3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    wza v = wza.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = fg3.n(starsSubscription.peer);
                            if (n >= j6) {
                                if (getMessagesController().X1(Long.valueOf(n)) == null) {
                                    i2++;
                                    j4 = j6;
                                }
                                j5 += starsSubscription.pricing.amount;
                                i2++;
                                j4 = j6;
                            } else {
                                if (getMessagesController().M0(Long.valueOf(-n)) == null) {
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
                            wza v2 = wza.v(this.currentAccount, false);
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
                                    long n2 = fg3.n(starsSubscription2.peer);
                                    if (j3 == j) {
                                        j3 = n2;
                                    }
                                    if (n2 >= j) {
                                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(n2));
                                        if (X1 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(cec.r(X1));
                                            j7 += starsSubscription2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    } else {
                                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-n2));
                                        if (M0 == null) {
                                            i3 = i4 + 1;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(M0.title);
                                            j7 += starsSubscription2.pricing.amount;
                                            i3 = i4 + 1;
                                        }
                                    }
                                }
                                sb = sb2;
                                j2 = j7;
                            }
                            final String sb3 = sb.toString();
                            this.O1.setOnClickListener(new View.OnClickListener() { // from class: yh3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    dk3 dk3Var = dk3.this;
                                    new r1b(dk3Var.getParentActivity(), dk3Var.getResourceProvider(), j2, 2, sb3, new ah3(dk3Var, (byte) 21), j3).show();
                                }
                            });
                            dl3 dl3Var3 = this.O1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            dl3Var3.b(b2b.a1(false, sc6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), sc6.M0(2131744638, null));
                            this.O1.setOnCloseListener(new fh3(this, (byte) 13));
                        }
                        if (this.Y2 != 0 && this.a3 == j && !getMessagesController().N3() && (b = pj0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().w3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            nj0 b7 = pj0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b7.c;
                            this.O1.setOnClickListener(new se3(this, b7, (byte) 6));
                            this.O1.a(this.currentAccount, arrayList3);
                            this.O1.b(yv3.p(gl.O2(arrayList3.size() == 1 ? sc6.a0(null, null, 2131753691, cec.l((TLRPC.User) arrayList3.get(0))) : sc6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), pqb.I6, 2, null, null), this.O1.c, new lh3(this, b6)), sc6.a0(null, null, arrayList3.size() == 1 ? 2131753692 : 2131753695, new Object[0]));
                            this.O1.setOnCloseListener(new fh3(this, (byte) 14));
                            wza.v(this.currentAccount, false).U();
                        } else if (this.Y2 != 0 && this.a3 == j && ce7.s1(this.currentAccount).v3.contains("BIRTHDAY_SETUP") && getMessagesController().Y1(getUserConfig().e()) != null && getMessagesController().Y1(getUserConfig().e()).birthday == null) {
                            uv2.r(this.currentAccount).D(false);
                            this.O1.setOnClickListener(new fh3(this, (byte) 15));
                            this.O1.b(yv3.p(sc6.M0(2131753697, null), this.O1.c, new lh3(this, b6)), sc6.a0(null, null, 2131753698, new Object[0]));
                            this.O1.setOnCloseListener(new fh3(this, (byte) 16));
                        } else if (!((ce7.s1(this.currentAccount).M3() && this.Y2 == 0 && this.a3 == j) ? ce7.s1(this.currentAccount).v3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.O1.setOnClickListener(new x00((byte) 3));
                            this.O1.b(yv3.m(gl.O2(sc6.M0(2131749454, null), pqb.I6, 2, null, null), null, false, null, 0), sc6.a0(null, null, 2131753316, new Object[0]));
                            this.O1.setOnCloseListener(new fh3(this, (byte) 17));
                        } else if (!ce7.s1(this.currentAccount).M3() && this.Y2 == 0 && this.a3 == j && ce7.s1(this.currentAccount).v3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && ot6.d0(this.currentAccount).i0(false) != null) {
                            this.O1.setOnClickListener(new fh3(this, (byte) 18));
                            this.O1.b(gl.O2(sc6.a0(null, null, 2131745783, ot6.d0(this.currentAccount).i0(false)), pqb.I6, 2, null, null), sc6.M0(2131745784, null));
                        } else if (ce7.s1(this.currentAccount).M3() || this.Y2 != 0 || this.a3 != j || ((!(ce7.s1(this.currentAccount).v3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!ce7.s1(this.currentAccount).v3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!pdc.h(this.currentAccount).p() ? ot6.d0(this.currentAccount).i0(false) == null : g11.b() || ot6.d0(this.currentAccount).i0(true) == null))) {
                            if (this.Q1 != null && this.R1 != null) {
                                if (r0.longValue() / this.R1.longValue() < 0.3f) {
                                    ce7.e1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > ce7.e1().getLong("cache_hint_showafter", j)) {
                                    this.O1.setOnClickListener(new fh3(this, (byte) 22));
                                    this.O1.b(gl.O2(sc6.a0(null, null, 2131752005, gl.j0(this.Q1.longValue(), false, false)), pqb.I6, 2, null, null), sc6.M0(2131752006, null));
                                }
                            }
                            if (this.Y2 == 0 && this.a3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && ce7.s1(this.currentAccount).v3.contains("USERPIC_SETUP"))) {
                                this.O1.setOnClickListener(new fh3(this, (byte) 23));
                                this.O1.h.setVisibility(0);
                                rb0 rb0Var = new rb0((kqb) null);
                                rb0Var.setBounds(0, 0, gl.M(36.0f), gl.M(36.0f));
                                long e = getUserConfig().e();
                                rb0Var.A = true;
                                rb0Var.b = true;
                                rb0Var.c = false;
                                int i5 = pqb.p8[rb0.d(e)];
                                kqb kqbVar = rb0Var.z;
                                rb0Var.d = pqb.v0(i5, kqbVar);
                                rb0Var.e = pqb.v0(pqb.q8[rb0.d(e)], kqbVar);
                                rb0Var.n = (byte) 0;
                                rb0Var.m = false;
                                rb0.a("", "", "", rb0Var.q);
                                rb0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.O1.h.setImageDrawable(rb0Var);
                                this.O1.b(yv3.p(sc6.M0(2131749047, null), this.O1.c, new lh3(this, b6)), sc6.M0(2131749046, null));
                                this.O1.setOnCloseListener(new fh3(this, (byte) 24));
                            } else if (this.Y2 == 0 && this.a3 == 0 && org.telegram.messenger.a.a != null) {
                                for (String str2 : ce7.s1(this.currentAccount).v3) {
                                    org.telegram.messenger.a.a.getClass();
                                }
                            }
                        } else {
                            this.C3 = ce7.s1(this.currentAccount).v3.contains("PREMIUM_UPGRADE");
                            this.O1.setOnClickListener(new fh3(this, (byte) 21));
                            this.O1.b(gl.O2(sc6.a0(null, null, this.C3 ? 2131745654 : 2131743453, ot6.d0(this.currentAccount).i0(false)), pqb.I6, 2, null, null), sc6.M0(this.C3 ? 2131743456 : 2131745655, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
                        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tL_getStarsSubscriptions.missing_balance = true;
                        tL_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tL_getStarsSubscriptions, new zya(v, b4));
                    }
                }
                j = 0;
                if (this.Y2 != 0) {
                }
                if (this.Y2 != 0) {
                }
                if (!((ce7.s1(this.currentAccount).M3() && this.Y2 == 0 && this.a3 == j) ? ce7.s1(this.currentAccount).v3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            ui3Var = this.H3;
            fm0Var = this.b;
            if ((ui3Var != null && ui3Var.c()) || fm0Var.f) {
                z = false;
            }
            this.L1.j(this.O1, z, true);
            K2(true);
            if (this.fragmentView != null && this.L1 != null) {
                z4 = isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0 && !getMessagesController().R1().b.isEmpty() && ((ui3Var3 = this.H3) == null || !ui3Var3.c()) && !fm0Var.f;
                if (z4) {
                    if (this.P1 == null) {
                        obc obcVar2 = new obc(getParentActivity());
                        this.P1 = obcVar2;
                        this.L1.addView(obcVar2);
                    }
                    obc obcVar3 = this.P1;
                    int i6 = this.currentAccount;
                    TextView textView = obcVar3.c;
                    TextView textView2 = obcVar3.b;
                    ArrayList arrayList4 = ce7.s1(i6).R1().b;
                    nbc nbcVar = obcVar3.d;
                    nbcVar.setText(sc6.M0(2131743557, null));
                    nbcVar.a(false, false);
                    nbc nbcVar2 = obcVar3.e;
                    nbcVar2.setText(sc6.M0(2131743547, null));
                    nbcVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            lbc lbcVar = (lbc) arrayList4.get(0);
                            boolean z6 = lbcVar.a;
                            String str3 = lbcVar.f;
                            textView2.setText(sc6.M0(z6 ? 2131743537 : 2131743538, null));
                            String valueOf = String.valueOf(lbcVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = b00.i(valueOf, str3);
                            if (lbcVar.a) {
                                textView.setText(sc6.a0(null, null, 2131743539, "@" + fg3.s(lbcVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(sc6.a0(null, null, 2131743540, i7));
                                z5 = false;
                            }
                            nbcVar.setOnClickListener(new xl1(this, z5, i6, arrayList4));
                            nbcVar2.setOnClickListener(new zd((Object) obcVar3, i6, (Object) arrayList4, (byte) 19));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(sc6.M0(2131743538, null));
                            String str4 = ((lbc) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((lbc) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(sc6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(sc6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    nbcVar.setOnClickListener(new xl1(this, z5, i6, arrayList4));
                    nbcVar2.setOnClickListener(new zd((Object) obcVar3, i6, (Object) arrayList4, (byte) 19));
                }
                obcVar = this.P1;
                if (obcVar != null) {
                    this.L1.j(obcVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.L1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0) {
                lw4 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().Y3;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        TL_payments.TL_getStarGiftActiveAuctions tL_getStarGiftActiveAuctions = new TL_payments.TL_getStarGiftActiveAuctions();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            iw4 iw4Var = (iw4) longSparseArray.valueAt(i9);
                            hw4 hw4Var2 = iw4Var.b;
                            if (hw4Var2 != null && !hw4Var2.f() && (tL_starGiftAuctionState = (hw4Var = iw4Var.b).f) != null && (i = hw4Var.e.bid_date) > 0) {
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
                            j9 = ot6.r(ot6.r(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        tL_getStarGiftActiveAuctions.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(tL_getStarGiftActiveAuctions, new hc(0 == true ? 1 : 0), new vu4((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((ui3Var2 = this.H3) == null || !ui3Var2.c()) && !fm0Var.f)) {
                            z3 = true;
                            if (z3 && this.N1 == null) {
                                l9 l9Var2 = new l9(getParentActivity(), this.currentAccount);
                                this.N1 = l9Var2;
                                this.L1.addView(l9Var2);
                            }
                            l9Var = this.N1;
                            if (l9Var != null) {
                                this.L1.j(l9Var, z3, true);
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
                        l9 l9Var22 = new l9(getParentActivity(), this.currentAccount);
                        this.N1 = l9Var22;
                        this.L1.addView(l9Var22);
                    }
                    l9Var = this.N1;
                    if (l9Var != null) {
                    }
                }
            } else {
                z2 = false;
            }
            z3 = z2;
            if (z3) {
            }
            l9Var = this.N1;
            if (l9Var != null) {
            }
        }
        z = false;
        ui3Var = this.H3;
        fm0Var = this.b;
        if (ui3Var != null) {
            z = false;
            this.L1.j(this.O1, z, true);
            K2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                obcVar = this.P1;
                if (obcVar != null) {
                }
            }
            if (this.fragmentView == null) {
                return;
            } else {
                return;
            }
        }
        z = false;
        this.L1.j(this.O1, z, true);
        K2(true);
        if (this.fragmentView != null) {
        }
        if (this.fragmentView == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.f4 = true;
            U4(true);
        } else {
            this.g4 = null;
            this.f4 = false;
            U4(false);
            Y4(1.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.f0 != null) {
            int i = 0;
            while (true) {
                ck3[] ck3VarArr = this.f0;
                if (i >= ck3VarArr.length) {
                    break;
                }
                ck3VarArr[i].d.getClass();
                i++;
            }
        }
        jh5 jh5Var = this.q0;
        if (jh5Var != null) {
            jh5Var.f(true);
        }
        jh5 jh5Var2 = this.r0;
        if (jh5Var2 != null) {
            jh5Var2.f(true);
        }
        w21.e();
        return presentFragment;
    }

    public final int q3() {
        if (this.L) {
            return gl.M(81.0f);
        }
        return 0;
    }

    public final void q4() {
        ce7.s1(this.currentAccount).v4(0L, "BIRTHDAY_SETUP");
        p5();
        w21 K = e31.b0(this).K(R.raw.chats_infotip, sc6.M0(2131753699, null), sc6.M0(2131745215, null), new ah3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void q5() {
        ry9 ry9Var;
        zj3 zj3Var;
        try {
            ki3 ki3Var = this.D1;
            if (ki3Var != null && ki3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(pqb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(pqb.y8));
            }
            rj3 rj3Var = this.A0;
            int i = 0;
            if (rj3Var != null && (rj3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                ((GradientDrawable) this.A0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.z() ? pqb.xi : pqb.K8));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.L(getThemedColor(pqb.Q8), false);
                    this.actionBar.L(getThemedColor(pqb.R8), true);
                }
                if (this.actionBar.z()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(pqb.d6));
                }
                w5();
            }
            if (this.f0 != null) {
                while (true) {
                    ck3[] ck3VarArr = this.f0;
                    if (i >= ck3VarArr.length) {
                        break;
                    }
                    ck3 ck3Var = ck3VarArr[i];
                    if (ck3Var != null && (zj3Var = ck3Var.a) != null) {
                        zj3Var.setGlowColor(getThemedColor(pqb.d6));
                    }
                    i++;
                }
            }
            kj3 kj3Var = this.D0;
            if (kj3Var != null && (ry9Var = kj3Var.b0) != null) {
                ry9Var.setGlowColor(getThemedColor(pqb.d6));
            }
            mi3 mi3Var = this.E1;
            if (mi3Var != null) {
                mi3Var.setScrimViewBackgroundColor(getThemedColor(pqb.d6));
            }
            jh5 jh5Var = this.q0;
            if (jh5Var != null) {
                jh5Var.i(getThemedColor(pqb.wj));
            }
            jh5 jh5Var2 = this.r0;
            if (jh5Var2 != null) {
                jh5Var2.i(getThemedColor(pqb.wj));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final id7 r3(ck3 ck3Var) {
        if (ck3Var == null) {
            return null;
        }
        int i = ck3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().N[ck3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void r4() {
        ce7.s1(this.currentAccount).v4(0L, "PREMIUM_CHRISTMAS");
        p5();
        w21 G = e31.b0(this).G(R.raw.gift, 4, sc6.M0(2131753315, null));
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
    public final void r5(boolean z, boolean z2) {
        ?? r5;
        int K0;
        id7 id7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.A0 == null || this.inPreviewMode || this.s3) {
            return;
        }
        ui3 ui3Var = this.H3;
        if (ui3Var == null || !ui3Var.c()) {
            gv5 gv5Var = this.M0;
            String str = null;
            if (gv5Var != null) {
                gv5Var.v();
                this.M0 = null;
            }
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            fm0 fm0Var = this.r;
            boolean z6 = false;
            if (size <= 1) {
                r5 = 0;
                if (this.A0.getVisibility() != 8) {
                    this.A0.setIsEditing(false);
                    c5(false);
                    this.p3 = false;
                    if (this.o3) {
                        this.o3 = false;
                        this.f0[0].setTranslationX(0.0f);
                        this.f0[1].setTranslationX(r2[0].getMeasuredWidth());
                    }
                    if (this.f0[0].h != this.A0.getDefaultTabId()) {
                        this.f0[0].h = this.A0.getDefaultTabId();
                        hi3 hi3Var = this.f0[0].d;
                        hi3Var.h = 0;
                        hi3Var.f();
                        ck3 ck3Var = this.f0[0];
                        ck3Var.s = this.T0;
                        ck3Var.d.f();
                    }
                    this.f0[1].setVisibility(8);
                    ck3 ck3Var2 = this.f0[1];
                    ck3Var2.h = 0;
                    hi3 hi3Var2 = ck3Var2.d;
                    hi3Var2.h = 0;
                    hi3Var2.f();
                    ck3 ck3Var3 = this.f0[1];
                    ck3Var3.s = this.T0;
                    ck3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.X3 != null) ? false : z2;
                        if (!this.s3) {
                            fm0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        ck3[] ck3VarArr = this.f0;
                        if (i >= ck3VarArr.length) {
                            break;
                        }
                        ck3 ck3Var4 = ck3VarArr[i];
                        if (ck3Var4.s == 0 && ck3Var4.w == 2 && x3() && ((K0 = this.f0[i].c.K0()) == 0 || K0 == 1)) {
                            this.f0[i].c.g1(1, (int) this.O);
                        }
                        this.f0[i].a.setScrollingTouchSlop(0);
                        this.f0[i].a.requestLayout();
                        this.f0[i].requestLayout();
                        i++;
                    }
                    this.A0.M = -1;
                    r5 = 0;
                }
            } else if (z || this.A0.getVisibility() != 0) {
                boolean z8 = this.A0.getVisibility() != 0 ? false : z2;
                this.x = true;
                boolean isEmpty = this.A0.h.isEmpty();
                if (this.fragmentView != null) {
                    boolean z9 = (this.isPaused || this.X3 != null) ? false : z2;
                    if (!this.s3) {
                        fm0Var.a(this.x, z9);
                    }
                }
                int currentTabId = this.A0.getCurrentTabId();
                int currentTabStableId = this.A0.getCurrentTabStableId();
                if (currentTabId == this.A0.getDefaultTabId() || currentTabId < T0.size()) {
                    objArr = false;
                } else {
                    this.A0.M = -1;
                    objArr = true;
                }
                rj3 rj3Var = this.A0;
                rj3Var.h.clear();
                rj3Var.l0.clear();
                rj3Var.n0.clear();
                rj3Var.o0.clear();
                rj3Var.p0.clear();
                rj3Var.q0.clear();
                rj3Var.N = 0;
                int size2 = T0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((id7) T0.get(i2)).d()) {
                        this.A0.b(i2, 0, sc6.M0(2131750764, str), null, false, true, ((id7) T0.get(i2)).p);
                        z5 = z6;
                    } else {
                        id7 id7Var2 = (id7) T0.get(i2);
                        z5 = z6;
                        this.A0.b(i2, id7Var2.o, id7Var2.b, id7Var2.c, id7Var2.n, false, ((id7) T0.get(i2)).p);
                    }
                    i2++;
                    z6 = z5;
                    str = null;
                }
                boolean z10 = z6;
                if (currentTabStableId >= 0) {
                    if (objArr != false && !this.A0.k(currentTabStableId)) {
                        while (true) {
                            if (currentTabId < 0) {
                                currentTabId = z10 ? 1 : 0;
                                break;
                            }
                            rj3 rj3Var2 = this.A0;
                            if (rj3Var2.k(rj3Var2.m0.get(currentTabId, -1))) {
                                break;
                            } else {
                                currentTabId--;
                            }
                        }
                    }
                    if (this.A0.m0.get(this.f0[z10 ? 1 : 0].h, -1) != currentTabStableId) {
                        this.f0[z10 ? 1 : 0].h = currentTabId;
                        isEmpty = true;
                    }
                }
                int i3 = z10 ? 1 : 0;
                while (true) {
                    ck3[] ck3VarArr2 = this.f0;
                    if (i3 >= ck3VarArr2.length) {
                        break;
                    }
                    if (ck3VarArr2[i3].h >= T0.size()) {
                        this.f0[i3].h = T0.size() - 1;
                    }
                    this.f0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                rj3 rj3Var3 = this.A0;
                rj3Var3.G.setItemAnimator(z8 ? rj3Var3.u0 : null);
                rj3Var3.J.f();
                if (isEmpty) {
                    m5(z10);
                }
                rj3 rj3Var4 = this.A0;
                int currentTabId2 = rj3Var4.getCurrentTabId();
                ArrayList arrayList = rj3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((yg4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((yg4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    rj3 rj3Var5 = this.A0;
                    ArrayList arrayList2 = rj3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        rj3Var5.i((yg4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            o5(r5);
            int i5 = this.f0[r5].s;
            if ((i5 == 7 || i5 == 8) && (id7Var = getMessagesController().N[i5 - 7]) != null) {
                for (int i6 = 0; i6 < T0.size(); i6++) {
                    id7 id7Var3 = (id7) T0.get(i6);
                    if (id7Var3 == null || id7Var3.a != id7Var.a) {
                    }
                }
                z3 = false;
                m5(false);
                E5(-1, this.A0.getVisibility() != 0 ? z3 : true);
            }
            z3 = false;
            E5(-1, this.A0.getVisibility() != 0 ? z3 : true);
        }
    }

    public final float s3() {
        ui3 ui3Var = this.H3;
        if (ui3Var == null || !ui3Var.c()) {
            return 0.0f;
        }
        return this.H3.e;
    }

    public final /* synthetic */ void s4() {
        ce7.s1(this.currentAccount).v4(0L, "PREMIUM_RESTORE");
        p5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        kj3 kj3Var;
        boolean z4;
        llc llcVar;
        if (!this.s3 || this.n2 || (kj3Var = this.D0) == null) {
            return;
        }
        ArrayList<mi4> currentSearchFilters = kj3Var.getCurrentSearchFilters();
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
                this.c0.G1(arrayList, arrayList2, z2);
                z4 = true;
                if (!z4) {
                    this.c0.G1(null, null, false);
                }
                if (!z3) {
                    this.c0.getAdapter().f();
                }
                llcVar = this.b0;
                if (llcVar != null) {
                    llcVar.b(z4, true);
                }
                this.c0.setEnabled(z4);
                this.s.a(z4, true);
            }
        }
        z4 = false;
        if (!z4) {
        }
        if (!z3) {
        }
        llcVar = this.b0;
        if (llcVar != null) {
        }
        this.c0.setEnabled(z4);
        this.s.a(z4, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        ri3 ri3Var = this.F0;
        if (ri3Var != null) {
            if (!this.H0 || z) {
                ri3Var.setVisibility(8);
            } else {
                ri3Var.setVisibility(0);
            }
        }
        u5(true);
        p5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r2 != r3) goto L12;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        wi3 wi3Var;
        tl tlVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (wi3Var = this.N0) != null && (wi3Var.getContentView() instanceof y3a)) {
            qoa titleTextView = this.actionBar.getTitleTextView();
            y3a y3aVar = (y3a) this.N0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                tlVar = this.F3;
            }
            tlVar = null;
            y3aVar.y(tlVar, titleTextView);
        }
        ri3 ri3Var = this.F0;
        if (ri3Var != null) {
            hn hnVar = ri3Var.U;
            ri3Var.V.a(i == 2131751762 ? gl.F2(sc6.M0(2131743758, null), true, gl.M(2.6666667f), gl.M(2.0f)) : null, true);
            if (str != null) {
                ri3Var.h0 = true;
                if (ri3Var.i0 != i) {
                    ri3Var.i0 = i;
                    hnVar.c(sc6.M0(i, str), !sc6.a0, true);
                }
            } else {
                ri3Var.h0 = false;
                ri3Var.i0 = 0;
                hnVar.c(ri3Var.g0, !sc6.a0, true);
            }
            ri3Var.a.a(ri3Var.h0, true);
            ri3Var.M0.F(hnVar);
        }
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 1) {
            X2();
            Z2();
            c3();
            P2();
            a3();
            qj3 qj3Var = this.Y;
            fm0 fm0Var = this.b;
            qj3Var.setBlurredBackgroundVisibility(fm0Var.e);
            float a = nne.a(fm0Var.e);
            de0 de0Var = this.d3;
            if (de0Var != null) {
                de0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                this.d3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.w0 != null) {
                float S1 = gl.S1(0.9f, 1.0f, a);
                this.w0.setScaleX(S1);
                this.w0.setScaleY(S1);
                this.w0.setAlpha(a);
                this.w0.setVisibility(a > 0.0f ? 0 : 8);
                this.x0.setAlpha(a);
                this.x0.setVisibility(a > 0.0f ? 0 : 8);
                return;
            }
            return;
        }
        if (i == 2) {
            X2();
            Z2();
            return;
        }
        if (i == 3) {
            V2();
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
            U2();
            return;
        }
        if (i == 6) {
            X2();
            Z2();
        } else {
            if (i == 7) {
                Q2();
                return;
            }
            if (i == 8) {
                P2();
                a3();
            } else if (i == 9) {
                a3();
            }
        }
    }

    public final float t3() {
        return -gl.V1(this.b.e, gl.M(4.0f), gl.M(48.0f));
    }

    public final /* synthetic */ void t4() {
        ce7.s1(this.currentAccount).v4(0L, this.C3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        p5();
    }

    public final void t5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        wq4 wq4Var = this.u0;
        if (wq4Var != null) {
            wq4Var.setTranslationY(f);
        }
        wq4 wq4Var2 = this.v0;
        if (wq4Var2 != null) {
            wq4Var2.setTranslationY(f - gl.M(52.0f));
            jh5 jh5Var = this.q0;
            if (jh5Var != null) {
                jh5Var.setTranslationY(f - gl.M(52.0f));
            }
        }
    }

    public final s8b u3() {
        return getMessagesController().O1();
    }

    public final /* synthetic */ void u4() {
        ce7.s1(this.currentAccount).v4(0L, "USERPIC_SETUP");
        p5();
    }

    public final void u5(boolean z) {
        boolean z2 = this.n2;
        boolean z3 = (!z2 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && (!this.l2 || z2) && !this.a4;
        wq4 wq4Var = this.u0;
        if (wq4Var != null) {
            wq4Var.e(z3, z);
        }
        wq4 wq4Var2 = this.v0;
        if (wq4Var2 != null) {
            wq4Var2.e(z3, z);
        }
    }

    @Override // jk6
    public final void v() {
        Q4(true, true);
    }

    @Override // b94
    public final void v0(float f, int i) {
        r7 r7Var;
        if (i != 3 || (r7Var = this.m0) == null) {
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) r7Var.getIconView().getDrawable();
        if (!this.d.f) {
            animatedVectorDrawable.reset();
            return;
        }
        animatedVectorDrawable.start();
        if (kha.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = ot6.d0(this.currentAccount).E;
            String n0 = PremiumPreviewFragment.n0(2);
            if (tL_help_premiumPromo != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_help_premiumPromo.video_sections.size()) {
                        i2 = -1;
                        break;
                    } else if (tL_help_premiumPromo.video_sections.get(i2).equals(n0)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    tc4.H(this.currentAccount).Y(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final UndoView v3() {
        i3();
        UndoView[] undoViewArr = this.z0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            wj3 wj3Var = (wj3) this.fragmentView;
            wj3Var.removeView(undoViewArr[0]);
            wj3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v4() {
        boolean e;
        int i;
        int size;
        int i2;
        int i3;
        float f;
        int i4;
        ck3 ck3Var;
        if (this.T0 != 0) {
            return;
        }
        lh3 lh3Var = this.Q3;
        gl.r(lh3Var);
        gl.e3(lh3Var, 500L);
        ck3[] ck3VarArr = this.f0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        zj3 zj3Var = (ck3VarArr == null || (ck3Var = ck3VarArr[0]) == null) ? null : ck3Var.a;
        if (gl.P1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).r0;
        }
        hba hbaVar = this.P3;
        if (zj3Var != null && !this.s3 && zj3Var.getScrollState() == 0) {
            ib4 ib4Var = ab4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof kk6) && ((kk6) eVar).a0() == this) {
                        e = ab4.e(eVar) && !ab4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = zj3Var.getPaddingTop() + this.O;
                            float height = zj3Var.getHeight() - zj3Var.getPaddingBottom();
                            i = 0;
                            while (i < zj3Var.getChildCount()) {
                                View childAt = zj3Var.getChildAt(i);
                                if ((childAt instanceof xf3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((xf3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (fd2.V(getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().S.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    y57 y57Var = (y57) obj;
                                                    if (y57Var.e1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, y57Var.e1());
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
                            Object obj2 = hbaVar.a;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) hbaVar.d).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    hbaVar.n(jArr3, uptimeMillis);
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
                            hbaVar.A();
                            hbaVar.d = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = ab4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = zj3Var.getPaddingTop() + this.O;
                float height2 = zj3Var.getHeight() - zj3Var.getPaddingBottom();
                i = 0;
                while (i < zj3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = hbaVar.a;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                hbaVar.A();
                hbaVar.d = linkedHashMap2;
                return;
            }
        }
        hbaVar.A();
    }

    public final void v5(boolean z, boolean z2) {
        boolean z3;
        if (this.o0 != null) {
            r7 r7Var = this.n0;
            if (r7Var == null || r7Var.getVisibility() != 0) {
                int i = 0;
                while (true) {
                    if (i >= getDownloadController().H.size()) {
                        z3 = false;
                        break;
                    } else {
                        if (getFileLoader().T(((y57) getDownloadController().H.get(i)).S0())) {
                            z3 = true;
                            break;
                        }
                        i++;
                    }
                }
                if (getDownloadController().J.size() > 0 || z3 || (this.h0.getVisibility() == 0 && this.h0.getAlpha() == 1.0f && !z2)) {
                    this.j0 = true;
                } else {
                    this.j0 = false;
                }
                S2();
                boolean z4 = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i2 = this.f2;
                boolean z5 = i2 == 3 || i2 == 5;
                this.p0.setSubtext(sc6.M0(z4 ? z5 ? 2131748354 : 2131748353 : 2131748352, null));
                this.o0.b(z4, z5, z);
            }
        }
    }

    public final id7 w3() {
        ck3[] ck3VarArr = this.f0;
        if (ck3VarArr != null && ck3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (id7) T0.get(i);
            }
        }
        return null;
    }

    public final void w5() {
        if (!this.u3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.Y2 == 0 && this.a3 == 0) ? pqb.v8 : pqb.O8);
        a aVar = this.actionBar;
        int i = pqb.y8;
        aVar.H(en2.f(this.z1, themedColor, getThemedColor(i)), false);
        this.actionBar.H(en2.f(this.z1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.G(en2.f(this.z1, getThemedColor((this.Y2 == 0 && this.a3 == 0) ? pqb.t8 : pqb.N8), getThemedColor(pqb.z8)), false);
    }

    public final boolean x3() {
        if (this.n2 || this.T0 != 0 || this.a3 != 0 || this.Y2 != 0) {
            return false;
        }
        ce7 messagesController = getMessagesController();
        messagesController.getClass();
        return kha.m1 && messagesController.R.f(2305843009213693953L) != null;
    }

    public final void x4(long j) {
        long j2 = j;
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(j2);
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
                x4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        int i2 = -1;
        if ((!this.actionBar.z() || this.actionBar.A(null)) && G4(this.f0[0], dialog)) {
            T4(true, true);
            H2();
            if (this.T1 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.T1.size()) {
                        break;
                    }
                    if (((TLRPC.Dialog) this.T1.get(i3)).id == j2) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
                if (i2 < 0) {
                    T4(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            ce7 messagesController = getMessagesController();
            rg7 messagesStorage = messagesController.getMessagesStorage();
            fb7 fb7Var = new fb7(messagesController, j2);
            dp3 dp3Var = messagesStorage.a;
            df2 df2Var = new df2((Object) messagesStorage, j2, (Object) fb7Var, (byte) 5);
            j2 = j2;
            dp3Var.c(df2Var);
        }
        getMessagesController().w3(j2, 0L);
        ce7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void x5() {
        fha fhaVar;
        ki3 ki3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (ki3Var == null) {
            if (this.T0 == 10) {
                A3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        y5();
        if (arrayList.isEmpty()) {
            String M0 = sc6.M0((this.T0 == 3 && this.h2 == null) ? 2131750527 : 2131745389, null);
            boolean z = this.W3;
            boolean isEmpty = arrayList.isEmpty();
            a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.N(M0, true, 350L, t43.h);
            }
            if (this.D1.getTag() != null) {
                this.D1.O0(false, false, false);
                this.D1.U();
                this.D1.setTag(null);
                this.fragmentView.requestLayout();
            }
        } else {
            if (this.D1.getTag() == null) {
                if (!y3() && this.G2 == null) {
                    this.D1.setFieldText("");
                }
                this.D1.setTag(1);
                if (!this.c4 && (fhaVar = this.I2) != null) {
                    this.c4 = true;
                    String M02 = sc6.M0(2131745149, null);
                    fhaVar.j();
                    fhaVar.G = M02;
                    ((qoa) fhaVar.a[0].f).l(M02, false);
                    jz9 jz9Var = new jz9(fhaVar, (byte) 21);
                    fhaVar.H = jz9Var;
                    gl.e3(jz9Var, 1000L);
                }
            }
            this.E1.g(Math.max(1, arrayList.size()), true);
            int i = this.U0 + (!TextUtils.isEmpty(this.D1.getFieldText()) ? 1 : 0);
            int size = arrayList.size();
            int i2 = 0;
            long j = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long longValue = ((Long) obj).longValue();
                long M1 = getMessagesController().M1(longValue);
                if (M1 <= 0 && longValue > 0) {
                    M1 = fg3.j(getMessagesController().P2(longValue));
                }
                j += M1;
            }
            this.E1.i(i, j, true);
            this.D1.K2();
            boolean z2 = this.W3;
            boolean isEmpty2 = arrayList.isEmpty();
            a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(sc6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.N(sc6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, t43.h);
            }
        }
        this.W3 = arrayList.isEmpty();
    }

    public final boolean y3() {
        ArrayList arrayList = this.F2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (fd2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = fd2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.H.bot_participant) == null || !bool2.booleanValue() || getMessagesController().z2(chat, user) || fd2.b(chat)))) {
                Boolean bool3 = this.H.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.H.forum;
                if ((bool4 == null || bool4.booleanValue() == fd2.c0(chat)) && ((this.H.user_admin_rights == null || getMessagesController().C3(chat, getUserConfig().f(), this.H.user_admin_rights)) && (this.H.bot_admin_rights == null || getMessagesController().C3(chat, user, this.H.bot_admin_rights) || fd2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void y5() {
        fha fhaVar = this.I2;
        if (fhaVar != null) {
            int i = this.currentAccount;
            fhaVar.h(i);
            fhaVar.d = pdc.h(k5.a(i).a).e();
            ArrayList arrayList = fhaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            hw3 hw3Var = fhaVar.a[0];
            if (fhaVar.b == 1) {
                ((qoa) hw3Var.e).l(fhaVar.c(hw3Var), false);
            }
        }
    }

    public final boolean z2(long j, View view) {
        if (this.n2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof xf3) {
                ((xf3) view).d0(false, true);
            } else if (view instanceof hx8) {
                ((hx8) view).A(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof xf3) {
            ((xf3) view).d0(true, true);
        } else if (view instanceof hx8) {
            ((hx8) view).A(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z3(boolean z) {
        boolean z2;
        this.actionBar.y();
        this.K2.clear();
        gd0 gd0Var = this.g1;
        if (gd0Var != null) {
            gd0Var.c(true, 0.0f);
        }
        rj3 rj3Var = this.A0;
        if (rj3Var != null) {
            rj3Var.c(pqb.K8, pqb.I8, pqb.J8, pqb.L8, pqb.d6);
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (this.w3 == 0.0f) {
            return;
        }
        V4(-p3());
        byte b = 0;
        int i = 0;
        while (true) {
            ck3[] ck3VarArr = this.f0;
            if (i >= ck3VarArr.length) {
                break;
            }
            ck3 ck3Var = ck3VarArr[i];
            if (ck3Var != null) {
                ck3Var.a.L0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, gl.M((this.L ? 81 : 0) + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new ph3(this, max, (byte) 1));
        this.x3.addListener(new dj3(this, max, b));
        this.x3.setInterpolator(t43.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                id7 id7Var = (id7) arrayList.get(i2);
                kg4.y0(id7Var, id7Var.g, id7Var.b, id7Var.c, id7Var.n, id7Var.m, id7Var.h, id7Var.i, id7Var.j, false, false, true, true, false, this, null);
                i2++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.b1) {
            getMessagesController().x4(this.Y2, 0L, null);
            z2 = 0;
            this.b1 = false;
        } else {
            z2 = 0;
        }
        o5(true);
        if (this.f0 != null) {
            int i3 = z2;
            while (true) {
                ck3[] ck3VarArr2 = this.f0;
                if (i3 >= ck3VarArr2.length) {
                    break;
                }
                ck3VarArr2[i3].d.I = z2;
                i3++;
            }
        }
        int i4 = ce7.s5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        F5(196608 | i5, true);
    }

    public final boolean z4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user == null || cec.B(user) || cec.z(user)) {
            return false;
        }
        Boolean bool = tL_requestPeerTypeUser.bot;
        if (bool != null && bool.booleanValue() != user.bot) {
            return false;
        }
        Boolean bool2 = tL_requestPeerTypeUser.premium;
        return bool2 == null || bool2.booleanValue() == user.premium;
    }

    public final void z5(boolean z) {
        boolean z2;
        if (this.m0 == null) {
            return;
        }
        ArrayList arrayList = getDownloadController().H;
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
            y57 y57Var = (y57) obj;
            if (y57Var.F0() != null && y57Var.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        ArrayList arrayList2 = getDownloadController().I;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i2);
            i2++;
            y57 y57Var2 = (y57) obj2;
            if (y57Var2.F0() != null && y57Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().M3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }
}
