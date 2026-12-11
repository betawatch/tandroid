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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class am3 extends e implements nu7, lo4, za4, ap6 {
    public static boolean F4;
    public static final boolean[] G4 = new boolean[4];
    public static final hi3 H4 = new hi3((byte) 1);
    public static float I4;
    public ol3 A0;
    public wb2 A1;
    public boolean A2;
    public float A3;
    public final ArrayList A4;
    public boolean B0;
    public FrameLayout B1;
    public boolean B2;
    public boolean B3;
    public final RectF B4;
    public int C0;
    public FrameLayout C1;
    public boolean C2;
    public boolean C3;
    public final RectF C4;
    public hl3 D0;
    public ik3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public wqa E0;
    public kk3 E1;
    public ul3 E2;
    public Drawable E3;
    public int E4;
    public boolean F;
    public pk3 F0;
    public t7 F1;
    public ArrayList F2;
    public nm F3;
    public boolean G;
    public bm3 G0;
    public final TextPaint G1;
    public String G2;
    public xn G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public gk3 H1;
    public CharSequence H2;
    public sk3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public oma I2;
    public final hk3 I3;
    public ValueAnimator J;
    public float J0;
    public gk3 J1;
    public fg3 J2;
    public final hk3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public av4 K3;
    public boolean L;
    public vb L0;
    public dm3 L1;
    public boolean L2;
    public k7d L3;
    public boolean M;
    public uz5 M0;
    public cm3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public uk3 N0;
    public n9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public zm3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public chc P1;
    public int P2;
    public final mga P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final kj3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public jq2 S1;
    public int S2;
    public boolean S3;
    public e41 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final kj3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public ce V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public y18 X0;
    public boolean X1;
    public boolean X2;
    public kb3 X3;
    public nl3 Y;
    public xh3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public g4a Z;
    public xh3 Z0;
    public TLObject Z1;
    public am3 Z2;
    public ArrayList Z3;
    public final byte a;
    public t3a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final on0 b;
    public brc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final on0 c;
    public dl4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final on0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public lf0 d3;
    public float d4;
    public final on0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public zc0 e3;
    public boolean e4;
    public final on0 f;
    public zl3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public t7 g0;
    public oe0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final on0 h;
    public t7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public lt5 h4;
    public xs3 i0;
    public ImageView i1;
    public String i2;
    public AnimatorSet i3;
    public TLRPC.FileLocation i4;
    public boolean j0;
    public NumberTextView j1;
    public String j2;
    public boolean j3;
    public TLRPC.FileLocation j4;
    public t7 k0;
    public final ArrayList k1;
    public boolean k2;
    public boolean k3;
    public e41 k4;
    public t7 l0;
    public t7 l1;
    public boolean l2;
    public float l3;
    public int l4;
    public t7 m0;
    public t7 m1;
    public boolean m2;
    public boolean m3;
    public int m4;
    public final on0 n;
    public t7 n0;
    public t7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public d59 o0;
    public t7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public c8 p0;
    public c8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public xl5 q0;
    public c8 q1;
    public String q2;
    public e41 q3;
    public int q4;
    public final on0 r;
    public xl5 r0;
    public c8 r1;
    public final yk7 r2;
    public final po r3;
    public final ct3 r4;
    public final on0 s;
    public boolean s0;
    public c8 s1;
    public boolean s2;
    public boolean s3;
    public final v45 s4;
    public boolean t0;
    public c8 t1;
    public boolean t2;
    public boolean t3;
    public final v45 t4;
    public gt4 u0;
    public c8 u1;
    public boolean u2;
    public boolean u3;
    public final s45 u4;
    public gt4 v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final tm0 v4;
    public final tbd w;
    public l61 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final tm0 w4;
    public boolean x;
    public q02 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final tm0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public final tm0 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public sj3 z4;

    public am3(Bundle bundle) {
        super(bundle);
        tm0 tm0Var;
        tm0 tm0Var2;
        tm0 tm0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        r63 r63Var = r63.h;
        this.b = new on0(1, this, r63Var, 350L, false);
        this.c = new on0(2, this, r63Var, 350L, false);
        this.d = new on0(3, this, r63Var, 350L, false);
        this.e = new on0(4, this, r63Var, 350L, false);
        this.f = new on0(5, this, r63Var, 350L, false);
        this.h = new on0(6, this, r63Var, 350L, false);
        this.n = new on0(7, this, r63Var, 350L, false);
        this.r = new on0(8, this, r63Var, 350L, false);
        this.s = new on0(9, this, r63Var, 350L, false);
        this.w = new tbd(new kj3(this, (byte) 7));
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
        this.r2 = new yk7();
        this.K2 = new ArrayList();
        this.L2 = true;
        this.r3 = new po((int[]) null);
        this.I3 = new hk3(this, (byte) 0);
        this.J3 = new hk3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = nd4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.P3 = new mga(new fu3((byte) 23), (HashSet) hashMap.get(Integer.valueOf(i2)), new se(i2, (byte) 5));
        this.Q3 = new kj3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new kj3(this, (byte) 9);
        this.U3 = -1;
        this.d4 = 1.0f;
        this.q4 = -1;
        ArrayList arrayList = new ArrayList();
        this.A4 = arrayList;
        RectF rectF = new RectF();
        this.B4 = rectF;
        RectF rectF2 = new RectF();
        this.C4 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        s45 d = this.glassEngine.d(new gj3(this, (byte) 10));
        this.u4 = d;
        if (i >= 31) {
            ct3 ct3Var = new ct3(false);
            this.r4 = ct3Var;
            v45 v45Var = new v45(d);
            this.t4 = v45Var;
            v45Var.f = d;
            v45Var.d = ct3Var;
            v45Var.e = -2;
            v45 v45Var2 = new v45(null);
            this.s4 = v45Var2;
            v45Var2.f = d;
            v45Var2.d = ct3Var;
            v45Var2.e = -3;
            tm0Var2 = new tm0(v45Var, v45Var, v45Var);
            this.x4 = tm0Var2;
            tm0Var2.k = true;
            int M = ae6.e(262144) ? am.M(8.0f) : am.M(48.0f);
            tm0Var2.d = M;
            tm0Var2.e = M;
            tm0Var = new tm0(v45Var2, v45Var2, v45Var2);
            this.v4 = tm0Var;
            tm0Var.k = true;
            int M2 = am.M(48.0f);
            tm0Var.d = M2;
            tm0Var.e = M2;
            tm0Var3 = new tm0(v45Var2, v45Var2, v45Var2);
            this.w4 = tm0Var3;
        } else {
            this.r4 = null;
            this.s4 = null;
            this.t4 = null;
            tm0Var = new tm0(d, d, d);
            this.v4 = tm0Var;
            tm0Var2 = new tm0(d, d, d);
            this.x4 = tm0Var2;
            tm0Var3 = new tm0(d, d, d);
            this.w4 = tm0Var3;
        }
        tm0 tm0Var4 = new tm0(d, d, d);
        this.y4 = tm0Var4;
        y35 y35Var = this.glassEngine;
        tm0Var2.j = y35Var;
        tm0Var.j = y35Var;
        tm0Var3.j = y35Var;
        tm0Var4.j = y35Var;
    }

    public static void C3(hw1 hw1Var, ca7 ca7Var) {
        if (ca7Var == null || !ca7Var.s2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(ca7Var.z) ? ca7Var.z : ca7Var.v;
            CharSequence y1 = am.y1(charSequence, ca7Var.a2, null);
            if (y1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) y1;
                pr4[] pr4VarArr = (pr4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pr4.class);
                if (pr4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(pr4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(pr4VarArr[0]);
                    for (int i = 1; i < pr4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(pr4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(pr4VarArr[i]);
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
                    hw1Var.Nb(ca7Var.M1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public static xh3 n3(zl3 zl3Var) {
        wl3 wl3Var = zl3Var.a;
        for (int i = 0; i < wl3Var.getChildCount(); i++) {
            View childAt = wl3Var.getChildAt(i);
            if (childAt instanceof xh3) {
                xh3 xh3Var = (xh3) childAt;
                if (xh3Var.V()) {
                    return xh3Var;
                }
            }
        }
        return null;
    }

    public static void y4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = G4;
        if (zArr[i]) {
            return;
        }
        li7 s1 = li7.s1(i);
        byte b = 3;
        byte b2 = 1;
        if (s1.m2 == 0 && !s1.getUserConfig().T) {
            SharedPreferences sharedPreferences = li7.s1(s1.currentAccount).Z3;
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
            s1.m2 = 4;
            for (int i2 = 0; i2 < 3; i2++) {
                TL_account.getNotifySettings getnotifysettings = new TL_account.getNotifySettings();
                if (i2 == 0) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyChats();
                } else if (i2 == 1) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
                } else {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                }
                s1.getConnectionsManager().sendRequest(getnotifysettings, new pd7(s1, i2, b2));
            }
            s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new wc7(s1, (byte) 7));
        }
        if (!s1.getUserConfig().U && !s1.n2) {
            s1.n2 = true;
            s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new wc7(s1, (byte) 13));
        }
        s1.d3(0, 0, 100, true, null);
        if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.w3)) {
            TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
            tL_help_getRecentMeUrls.referer = s1.w3;
            s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new wc7(s1, (byte) 6));
        }
        s1.o3(0, djc.h(i).f(), false);
        px2.r(i).f();
        rx6.d0(i).w(false);
        am.g3(new kf3(k5Var, b), 200L);
        Iterator it = s1.B3.iterator();
        while (it.hasNext()) {
            rx6.d0(i).e1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    public final boolean A2(long j, View view) {
        if (this.n2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof xh3) {
                ((xh3) view).c0(false, true);
            } else if (view instanceof b39) {
                ((b39) view).w(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof xh3) {
            ((xh3) view).c0(true, true);
        } else if (view instanceof b39) {
            ((b39) view).w(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A3(boolean z) {
        boolean z2;
        this.actionBar.B();
        this.K2.clear();
        oe0 oe0Var = this.g1;
        if (oe0Var != null) {
            oe0Var.c(true, 0.0f);
        }
        ol3 ol3Var = this.A0;
        if (ol3Var != null) {
            ol3Var.c(jwb.K8, jwb.I8, jwb.J8, jwb.L8, jwb.d6);
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (this.w3 == 0.0f) {
            return;
        }
        X4(-q3());
        byte b = 0;
        int i = 0;
        while (true) {
            zl3[] zl3VarArr = this.f0;
            if (i >= zl3VarArr.length) {
                break;
            }
            zl3 zl3Var = zl3VarArr[i];
            if (zl3Var != null) {
                zl3Var.a.N0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, am.M((this.L ? 81 : 0) + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new oj3(this, max, (byte) 1));
        this.x3.addListener(new bl3(this, max, b));
        this.x3.setInterpolator(r63.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                qh7 qh7Var = (qh7) arrayList.get(i2);
                yi4.A0(qh7Var, qh7Var.g, qh7Var.b, qh7Var.c, qh7Var.n, qh7Var.m, qh7Var.h, qh7Var.i, qh7Var.j, false, false, true, true, false, this, null);
                i2++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.b1) {
            getMessagesController().y4(this.Y2, 0L, null);
            z2 = 0;
            this.b1 = false;
        } else {
            z2 = 0;
        }
        q5(true);
        if (this.f0 != null) {
            int i3 = z2;
            while (true) {
                zl3[] zl3VarArr2 = this.f0;
                if (i3 >= zl3VarArr2.length) {
                    break;
                }
                zl3VarArr2[i3].d.I = z2;
                i3++;
            }
        }
        int i4 = li7.w5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        H5(196608 | i5, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (ve2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = ve2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.H.bot_participant) == null || !bool2.booleanValue() || getMessagesController().z2(chat, user) || ve2.b(chat)))) {
                Boolean bool3 = this.H.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.H.forum;
                if ((bool4 == null || bool4.booleanValue() == ve2.c0(chat)) && ((this.H.user_admin_rights == null || getMessagesController().C3(chat, getUserConfig().f(), this.H.user_admin_rights)) && (this.H.bot_admin_rights == null || getMessagesController().C3(chat, user, this.H.bot_admin_rights) || ve2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void A5() {
        oma omaVar = this.I2;
        if (omaVar != null) {
            int i = this.currentAccount;
            omaVar.h(i);
            omaVar.d = djc.h(k5.a(i).a).e();
            ArrayList arrayList = omaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            ky3 ky3Var = omaVar.a[0];
            if (omaVar.b == 1) {
                ((kua) ky3Var.e).l(omaVar.c(ky3Var), false);
            }
        }
    }

    @Override // ap6
    public final v45 B() {
        return this.t4;
    }

    public final void B2(bl4 bl4Var) {
        hl3 hl3Var;
        if (!this.s3 || (hl3Var = this.D0) == null) {
            return;
        }
        ArrayList arrayList = hl3Var.D0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (bl4Var.b((bl4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(bl4Var);
        nl3 nl3Var = this.Y;
        nl3Var.H.add(bl4Var);
        nl3Var.K = r1.size() - 1;
        nl3Var.f();
        this.Y.r.getText().clear();
        u5(true, null, null, false, true);
    }

    public final void B3(boolean z) {
        if (this.H3.c()) {
            z = true;
        }
        if (z && this.d2) {
            return;
        }
        this.a4 = z;
        w5(true);
        if (z) {
            xl5 xl5Var = this.q0;
            if (xl5Var != null) {
                xl5Var.f(true);
            }
            xl5 xl5Var2 = this.r0;
            if (xl5Var2 != null) {
                xl5Var2.f(true);
            }
        }
    }

    public final boolean B4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user == null || rjc.B(user) || rjc.z(user)) {
            return false;
        }
        Boolean bool = tL_requestPeerTypeUser.bot;
        if (bool != null && bool.booleanValue() != user.bot) {
            return false;
        }
        Boolean bool2 = tL_requestPeerTypeUser.premium;
        return bool2 == null || bool2.booleanValue() == user.premium;
    }

    public final void B5(boolean z) {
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
            ca7 ca7Var = (ca7) obj;
            if (ca7Var.F0() != null && ca7Var.F0().size >= 157286400) {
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
            ca7 ca7Var2 = (ca7) obj2;
            if (ca7Var2.F0() != null && ca7Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().N3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final void C2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && aw7.z0(parentActivity)) {
                if (z) {
                    showDialog(new aw7(parentActivity, !t4f.a(), new lj3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    ce ceVar = ck.v(parentActivity, new zi3(this, b)).a;
                    this.V1 = ceVar;
                    showDialog(ceVar);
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
            } else if ((i <= 28 || o21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
                f5();
            }
        }
    }

    public final void C4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        vy0 i = zr8.i(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().M != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, uma.l1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? jh6.M0(2131748409, null) : null, jh6.M0(uma.l1 ? 2131746904 : 2131749054, null)};
        y30 y30Var = new y30(this, b);
        i.L = charSequenceArr;
        i.M = iArr;
        i.K = y30Var;
        showDialog(i);
    }

    public final void C5(TLRPC.User user, boolean z) {
        nm nmVar;
        pk3 pk3Var = this.F0;
        nm nmVar2 = null;
        if (pk3Var != null && (nmVar = pk3Var.b0) != null && pk3Var.r0 != null) {
            Long i = rjc.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                nmVar.j(i.longValue(), z);
                nmVar.m(z2, z);
            } else {
                if (user != null) {
                    li7.s1(pk3Var.f);
                    if (li7.F2(user)) {
                        if (pk3Var.O0 == null) {
                            pk3Var.O0 = pk3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            pk3Var.O0 = new ri3(am.M(18.0f), am.M(18.0f), pk3Var.O0);
                        }
                        Drawable drawable = pk3Var.O0;
                        int i2 = jwb.oi;
                        am3 am3Var = pk3Var.f0;
                        hxb.x(pk3Var, drawable, i2, am3Var != null ? am3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        nmVar.g(pk3Var.O0, z);
                        nmVar.m(false, z);
                    }
                }
                nmVar.g(null, z);
                nmVar.m(false, z);
            }
            nmVar.k(Integer.valueOf(pk3Var.f(jwb.oi)));
            pk3Var.a0.invalidate();
        }
        if (this.F3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = rjc.i(user);
        this.D3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.F3.j(i3.longValue(), z);
            this.F3.m(z3, z);
            if (z3) {
                this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new fj3(this, (byte) 1));
            e9a.s(this.currentAccount);
        } else {
            if (user != null) {
                li7.s1(this.currentAccount);
                if (li7.F2(user)) {
                    if (this.M3 == null) {
                        this.M3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.M3 = new fl3(am.M(18.0f), am.M(18.0f), this.M3);
                    }
                    Drawable drawable2 = this.M3;
                    int themedColor = getThemedColor(jwb.oi);
                    this.E4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.F3.g(this.M3, z);
                    this.F3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new fj3(this, (byte) 2));
                    e9a.s(this.currentAccount);
                }
            }
            this.F3.g(null, z);
            this.F3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        nm nmVar3 = this.F3;
        int i4 = jwb.oi;
        nmVar3.k(Integer.valueOf(getThemedColor(i4)));
        xn xnVar = this.G3;
        if (xnVar != null) {
            xnVar.setColor(getThemedColor(i4));
        }
        uk3 uk3Var = this.N0;
        if (uk3Var == null || !(uk3Var.getContentView() instanceof e9a)) {
            return;
        }
        kua titleTextView = this.actionBar.getTitleTextView();
        e9a e9aVar = (e9a) this.N0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            nm nmVar4 = this.F3;
            if (rightDrawable == nmVar4) {
                nmVar2 = nmVar4;
            }
        }
        e9aVar.y(nmVar2, titleTextView);
    }

    public final void D2(CharSequence charSequence) {
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                oma omaVar = new oma(getParentActivity(), getResourceProvider());
                this.I2 = omaVar;
                byte b = 11;
                omaVar.setLayoutClickListener(new fj3(this, b));
                this.I2.setOnModeChangeListener(new gj3(this, b));
                ik3 ik3Var = this.D1;
                oma omaVar2 = this.I2;
                if (omaVar2 == null) {
                    ik3Var.getClass();
                } else {
                    ik3Var.v2 = omaVar2;
                    ik3Var.addView(omaVar2, 0, b1f.e(-1, 48, 51));
                    ik3Var.V3 = false;
                    ik3Var.T();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.I2.getLayoutParams();
                layoutParams.rightMargin = -this.D1.getPaddingRight();
                this.I2.setLayoutParams(layoutParams);
            }
            if (z3()) {
                this.I2.i(this.currentAccount, this.F2);
            } else {
                String str = this.G2;
                if (str != null) {
                    oma omaVar3 = this.I2;
                    omaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        omaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        oma omaVar4 = this.I2;
                        omaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            omaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            this.D1.setOverrideHint(jh6.M0(z3() ? 2131754447 : 2131745112, null));
            R2();
            if (this.I2.getMode() != 0) {
                this.D1.l2(false, false);
            }
            A5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D3(int i) {
        ct3 ct3Var;
        if (Build.VERSION.SDK_INT < 31 || (ct3Var = this.r4) == null) {
            return;
        }
        if (h2e.a(i, 4)) {
            int M = am.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.m4) - am.M(8.0f);
            int M2 = measuredHeight - am.M(56.0f);
            int M3 = am.M(this.L ? 81.0f : 0.0f) + am.M(48.0f) + this.actionBar.getMeasuredHeight();
            ol3 ol3Var = this.A0;
            boolean z = false;
            int measuredHeight2 = M3 + ((ol3Var == null || ol3Var.getVisibility() != 0) ? 0 : this.A0.getMeasuredHeight());
            dm3 dm3Var = this.L1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((dm3Var == null || dm3Var.getVisibility() != 0) ? 0 : this.L1.getSumHeightOfAllVisibleChild()) + ((int) this.O);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.B4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), am.X1(this.b.e, sumHeightOfAllVisibleChild, am.M(30.0f) + measuredHeight3 + (this.a0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.X;
            RectF rectF = this.C4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, ae6.e(262144) ? 0.0f : -am.M(48.0f));
            } else {
                if (this.D1 != null && this.A1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - F2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, ae6.e(262144) ? 0.0f : -am.M(48.0f));
                }
                ct3Var.g(z ? 2 : 1, this.A4);
            }
            z = true;
            ct3Var.g(z ? 2 : 1, this.A4);
        }
        ct3Var.e(this.z4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
    public final void D4(View view, int i, xe9 xe9Var) {
        xe9 xe9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        ca7 ca7Var;
        long j2;
        long j3;
        v4a v4aVar;
        sk3 sk3Var;
        long j4;
        long j5;
        int i5;
        ca7 ca7Var2;
        long E;
        long j6;
        long j7;
        TLRPC.Chat M0;
        boolean z2;
        int i6;
        boolean z3;
        hl3 hl3Var;
        int i7;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i8;
        if (getParentActivity() != null) {
            boolean z4 = xe9Var instanceof lm3;
            if (z4) {
                lm3 lm3Var = (lm3) xe9Var;
                int i9 = lm3Var.h;
                if (i9 == 7 || i9 == 8) {
                    qh7 qh7Var = getMessagesController().N[i9 == 7 ? (char) 0 : (char) 1];
                    if (qh7Var != null) {
                        i7 = qh7Var.a;
                        J = lm3Var.J(i);
                        if (this.E2 == null && lm3Var.n && xe9Var.d(i) == 21) {
                            this.E2.u(this);
                            return;
                        }
                        if (J instanceof TLRPC.User) {
                            if (J instanceof TLRPC.Chat) {
                                j9 = ((TLRPC.Chat) J).id;
                            } else if (J instanceof TLRPC.Dialog) {
                                TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                                i8 = dialog.folder_id;
                                if (dialog instanceof TLRPC.TL_dialogFolder) {
                                    if (this.actionBar.D(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new am3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.D(null)) {
                                    i5(j8, view);
                                    return;
                                }
                                xe9Var2 = xe9Var;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                ca7Var = null;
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
                                        showDialog(new adb(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                xe9Var2 = xe9Var;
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
                                    showDialog(new x16(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (ve2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new x16(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i8 = 0;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                ca7Var = null;
                                i4 = i7;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        xe9Var2 = xe9Var;
                        i8 = 0;
                        i2 = i8;
                        z = false;
                        i3 = 0;
                        ca7Var = null;
                        i4 = i7;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i7 = 0;
                J = lm3Var.J(i);
                if (this.E2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                xe9Var2 = xe9Var;
                i8 = 0;
                i2 = i8;
                z = false;
                i3 = 0;
                ca7Var = null;
                i4 = i7;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                xe9Var2 = xe9Var;
                hl3 hl3Var2 = this.D0;
                if (hl3Var2 == null || xe9Var2 != (v4aVar = hl3Var2.e0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    ca7Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = v4aVar.I(i);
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
                        E = fi3.E(encryptedChat.id);
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = encryptedChat;
                        }
                    } else {
                        if (I instanceof ca7) {
                            ca7Var2 = (ca7) I;
                            long B0 = ca7.B0(ca7Var2.k);
                            int f1 = ca7Var2.f1();
                            j = 0;
                            j5 = ve2.c0(getMessagesController().M0(Long.valueOf(-B0))) ? ca7.c2(ca7Var2.K1, ca7Var2.k, true, false) : 0L;
                            hl3 hl3Var3 = this.D0;
                            if (hl3Var3 != null) {
                                v4a v4aVar2 = hl3Var3.e0;
                                v4aVar2.k0.a(v4aVar2.a0);
                            }
                            i5 = f1;
                            j4 = B0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                hl3 hl3Var4 = this.D0;
                                if (hl3Var4 != null && !hl3Var4.e0.K.isEmpty()) {
                                    this.Y.r.setText(str3);
                                    this.Y.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    fr7 fr7Var = new fr7(this, getParentActivity());
                                    fr7Var.C0(str3, true);
                                    fr7Var.show();
                                }
                            } else if (I instanceof mx2) {
                                mx2 mx2Var = (mx2) I;
                                ck.u(this, mx2Var.i, mx2Var.j, (String) mx2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (sk3Var = this.H3) != null && (sk3Var.getFragment() instanceof z7c)) {
                                j4 = -((z7c) this.H3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                ca7Var2 = null;
                            }
                            i5 = 0;
                            ca7Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.C()) {
                            if (this.actionBar.D("search_dialogs_action_mode") && i5 == 0 && !z) {
                                i5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        ca7Var = ca7Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    ca7Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    ca7Var = ca7Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.n2) {
                    if (I5(j3)) {
                        if ((!getMessagesController().v2(j3) && !getMessagesController().n2(j3)) || H3(j3)) {
                            ArrayList arrayList = this.K2;
                            if (!arrayList.isEmpty() || (this.T0 == 3 && this.h2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || K2(j3)) {
                                    boolean A2 = A2(j3, view);
                                    hl3 hl3Var5 = this.D0;
                                    if (hl3Var5 != null && xe9Var2 == hl3Var5.e0) {
                                        this.actionBar.s(true);
                                        m3(j3, A2);
                                    }
                                    z5();
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.o2 && getMessagesController().n2(j3)) {
                            Bundle bundle2 = new Bundle(this.arguments);
                            bundle2.putLong("community_id", -j3);
                            am3 am3Var = new am3(bundle2);
                            am3Var.Z2 = this;
                            am3Var.E2 = this.E2;
                            presentFragment(am3Var);
                            return;
                        }
                        if (!this.o2 || ((!getMessagesController().v2(j3) || H3(j3)) && !getMessagesController().C2(j3))) {
                            k3(j3, 0L, true, null);
                            return;
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("chat_id", -j3);
                        bundle3.putBoolean("for_select", true);
                        bundle3.putBoolean("forward_to", true);
                        bundle3.putBoolean("bot_share_to", this.T0 == 1);
                        bundle3.putBoolean("quote", this.P0);
                        bundle3.putBoolean("reply_to", this.O0);
                        z7c z7cVar = new z7c(bundle3);
                        z7cVar.M0 = this;
                        presentFragment(z7cVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (fi3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (fi3.D(j3)) {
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
                        hl3 hl3Var6 = this.D0;
                        if (hl3Var6 != null) {
                            hl3Var6.e0.Q(this.Y1, tLObject);
                        }
                        this.Z1 = null;
                    }
                } else {
                    f3();
                }
                boolean z5 = (jh6.a0 || this.l2 || (am.R1() && i2 != 0) || !ae6.e(64) || this.a3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (am.R1() && ((!getMessagesController().v2(j3) || !z5) && this.r2.a == j3 && ((hl3Var = this.D0) == null || xe9Var2 != hl3Var.e0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.r0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (kq1.o(1, fragmentStack) instanceof hw1)) {
                            ((hw1) kq1.o(1, fragmentStack)).ka();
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
                                launchActivity.r0.V(true, true);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                hl3 hl3Var7 = this.D0;
                if (hl3Var7 != null && hl3Var7.B0) {
                    hl3Var7.Q(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().S3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", djc.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    wqa wqaVar = this.E0;
                    if (wqaVar == null) {
                        wqaVar = new wqa(this);
                        this.E0 = wqaVar;
                    }
                    presentFragment(new zr6(bundle5, wqaVar));
                    return;
                }
                if (this.p2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(ru7.s, new Object[0]);
                        hw1 hw1Var = new hw1(bundle4);
                        C3(hw1Var, ca7Var);
                        presentFragment(hw1Var);
                        return;
                    }
                    return;
                }
                this.B3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-j3));
                    TLRPC.Dialog S0 = getMessagesController().S0(j3);
                    boolean V = ve2.V(M02);
                    boolean z6 = S0 != null && S0.view_forum_as_messages;
                    if (this.a3 == j || M02 == null) {
                        z2 = z6;
                        i6 = 0;
                    } else {
                        z2 = z6;
                        i6 = fr2.b(this.currentAccount, -M02.id);
                    }
                    if (i6 == 3) {
                        showDialog(new x16(getParentActivity(), M02, null, this, this.resourceProvider));
                        return;
                    }
                    if (i6 == 4) {
                        ku2.u(null, V ? 2131751889 : 2131751886, m41.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (M02 == null || !(((z3 = M02.monoforum) || M02.forum) && j6 == j)) {
                        if (ve2.Y(M02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", M02.id);
                            presentFragment(new am3(bundle6));
                            return;
                        }
                        hw1 hw1Var2 = new hw1(bundle4);
                        if (j6 != j) {
                            zr4.a(hw1Var2, yk7.a(j3, j6));
                        }
                        if (z4 && fi3.D(j3) && getMessagesController().T.f(j3) == null) {
                            rx6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.z0;
                            mediaDataController.p1();
                            if (document != null) {
                                hw1Var2.ea = document;
                                hw1Var2.fa = true;
                            }
                        }
                        if (am.R1()) {
                            sk3 sk3Var2 = this.H3;
                            if (sk3Var2.a != null) {
                                sk3Var2.a();
                            }
                        }
                        C3(hw1Var2, ca7Var);
                        presentFragment(hw1Var2);
                        return;
                    }
                    if (z3) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !ve2.A(this.currentAccount, M02, 24));
                        hw1 hw1Var3 = new hw1(bundle4);
                        C3(hw1Var3, ca7Var);
                        presentFragment(hw1Var3);
                        return;
                    }
                    if (ve2.a(M02)) {
                        hw1 hw1Var4 = new hw1(bundle4);
                        zr4.a(hw1Var4, yk7.a(-M02.id, getMessagesController().a4.getLong(xz6.n(M02.id, "forumlasttopic"), 1L)));
                        presentFragment(hw1Var4);
                        return;
                    }
                    if (!ae6.e(64) || this.a3 != j) {
                        if (!z2) {
                            presentFragment(new z7c(bundle4));
                            return;
                        }
                        hw1 hw1Var5 = new hw1(bundle4);
                        C3(hw1Var5, ca7Var);
                        presentFragment(hw1Var5);
                        return;
                    }
                    if (!z5) {
                        if (!z2) {
                            presentFragment(new z7c(bundle4));
                            return;
                        }
                        hw1 hw1Var6 = new hw1(bundle4);
                        C3(hw1Var6, ca7Var);
                        presentFragment(hw1Var6);
                        return;
                    }
                    if (this.l2) {
                        return;
                    }
                    if (z2) {
                        hw1 hw1Var7 = new hw1(bundle4);
                        C3(hw1Var7, ca7Var);
                        presentFragment(hw1Var7);
                        return;
                    }
                    sk3 sk3Var3 = this.H3;
                    zk3 zk3Var = sk3Var3.a;
                    if (zk3Var == null || (-zk3Var.a) != j3) {
                        wl3 wl3Var = this.f0[0].a;
                        wl3Var.x3 = 0.0f;
                        wl3Var.y3 = wl3Var.w3;
                        wl3Var.z3 = wl3Var.q3 != 0.0f;
                        zk3 zk3Var2 = new zk3(bundle4);
                        zk3Var2.N0 = this;
                        final sk3 sk3Var4 = this.H3;
                        iq5 parentLayout = getParentLayout();
                        po poVar = sk3Var4.n;
                        if (!sk3Var4.r) {
                            sk3Var4.x = parentLayout;
                            zk3Var2.onFragmentCreate();
                            zk3Var2.setInPreviewMode(true);
                            zk3Var2.setParentLayout(parentLayout);
                            View performCreateView = zk3Var2.performCreateView(sk3Var4.getContext());
                            zk3Var2.onResume();
                            sk3Var4.b = performCreateView;
                            sk3Var4.addView(performCreateView);
                            final zk3 zk3Var3 = sk3Var4.a;
                            pgb pgbVar = zk3Var2.e;
                            sk3Var4.c = pgbVar;
                            sk3Var4.addView(pgbVar);
                            sk3Var4.a = zk3Var2;
                            eu9.R = j;
                            eu9.R = -zk3Var2.a;
                            if (zk3Var2.getActionBar() != null) {
                                a actionBar = zk3Var2.getActionBar();
                                sk3Var4.d = actionBar;
                                sk3Var4.addView(actionBar);
                                sk3Var4.d.f1 = new b59(sk3Var4, (byte) 28);
                            }
                            if (zk3Var3 != null) {
                                final zk3 zk3Var4 = sk3Var4.a;
                                if (uma.c()) {
                                    zxa zxaVar = sk3Var4.y;
                                    if (zxaVar != null) {
                                        zxaVar.d();
                                    }
                                    zk3Var4.onTransitionAnimationStart(true, false);
                                    sk3Var4.F = zk3Var3;
                                    sk3Var4.w = true;
                                    poVar.d();
                                    zxa zxaVar2 = new zxa(new eo4(0.0f));
                                    sk3Var4.y = zxaVar2;
                                    zxaVar2.m = kq1.l(1000.0f, 400.0f, 1.0f);
                                    eu9.f(zk3Var3, zk3Var4, 0.0f);
                                    sk3Var4.y.b(new p20(sk3Var4, (byte) 13));
                                    sk3Var4.y.a(new zu3() { // from class: cu9
                                        @Override // zu3
                                        public final void a(zxa zxaVar3, boolean z7, float f, float f2) {
                                            sk3 sk3Var5 = sk3.this;
                                            if (sk3Var5.y == null) {
                                                return;
                                            }
                                            sk3Var5.y = null;
                                            zk3 zk3Var5 = zk3Var4;
                                            zk3Var5.onTransitionAnimationEnd(true, false);
                                            zk3 zk3Var6 = zk3Var3;
                                            eu9.f(zk3Var6, zk3Var5, 1.0f);
                                            sk3Var5.w = false;
                                            sk3Var5.F = null;
                                            zk3Var6.onPause();
                                            zk3Var6.onFragmentDestroy();
                                            sk3Var5.removeView(zk3Var6.getFragmentView());
                                            sk3Var5.removeView(zk3Var6.getActionBar());
                                            sk3Var5.n.e();
                                        }
                                    });
                                    sk3Var4.y.h();
                                } else {
                                    zk3Var4.onTransitionAnimationStart(true, false);
                                    zk3Var4.onTransitionAnimationEnd(true, false);
                                    eu9.f(zk3Var3, zk3Var4, 1.0f);
                                    sk3Var4.w = false;
                                    sk3Var4.F = null;
                                    zk3Var3.onPause();
                                    zk3Var3.onFragmentDestroy();
                                    sk3Var4.removeView(zk3Var3.getFragmentView());
                                    sk3Var4.removeView(zk3Var3.getActionBar());
                                    poVar.e();
                                }
                            } else if (!sk3Var4.f) {
                                sk3Var4.f = true;
                                if (uma.c()) {
                                    poVar.d();
                                    sk3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    sk3Var4.e = 0.0f;
                                    sk3Var4.e(true);
                                    sk3Var4.g();
                                    zk3Var2.onTransitionAnimationStart(true, false);
                                    sk3Var4.h.addUpdateListener(new e39(sk3Var4, (byte) 15));
                                    sk3Var4.h.addListener(new hj8((Object) sk3Var4, (Object) zk3Var2, (byte) 12));
                                    sk3Var4.h.setDuration(250L);
                                    sk3Var4.h.setInterpolator(r63.f);
                                    sk3Var4.h.setStartDelay(uma.o() >= 2 ? 50L : 150L);
                                    sk3Var4.h.start();
                                } else {
                                    sk3Var4.e(true);
                                    zk3Var2.onTransitionAnimationStart(true, false);
                                    zk3Var2.onTransitionAnimationEnd(true, false);
                                    sk3Var4.e = 1.0f;
                                    sk3Var4.g();
                                    sk3Var4.d(false);
                                }
                            }
                            zk3Var2.setPreviewDelegate(new hj9(sk3Var4, (byte) 11));
                            WeakHashMap weakHashMap = qpc.a;
                            gpc.c(sk3Var4);
                        }
                    } else {
                        sk3Var3.a();
                    }
                    hl3 hl3Var8 = this.D0;
                    if (hl3Var8 != null) {
                        hl3Var8.R();
                    }
                }
            }
        }
    }

    public final void D5() {
        xl5 xl5Var;
        boolean l5 = getMessagesController().l5();
        if (this.R3 != l5) {
            v5();
            if (!this.R3 && l5 && (xl5Var = this.q0) != null) {
                xl5Var.w();
            }
            this.R3 = l5;
        }
        gt4 gt4Var = this.u0;
        if (gt4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            gt4Var.setImageResource(R.drawable.floating_check);
            this.u0.setContentDescription(jh6.M0(2131751313, null));
        } else {
            gt4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.u0.setContentDescription(jh6.M0(2131747997, null));
        }
    }

    @Override // lo4
    public final List E() {
        return Arrays.asList(new ko4(jh6.M0(2131751607, null)), new ko4(jh6.M0(2131752035, null), new aj3(this, (byte) 28)), new ko4(jh6.M0(2131751608, null), new aj3(this, (byte) 29)));
    }

    public final String E2() {
        ArrayList arrayList = this.K2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return jh6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(jh6.M0(2131745557, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? fi3.k(i2, longValue) : fi3.r(i2, longValue));
            }
        }
        return jh6.a0(null, null, 2131745089, sb.toString());
    }

    public final void E3() {
        this.glassEngine.g();
    }

    public final boolean E4(View view, int i, float f, xe9 xe9Var) {
        v4a v4aVar;
        v4a v4aVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof zm3) && xe9Var.d(i) != 21) {
            if (!this.actionBar.C() && !am.R1() && !this.n2 && (view instanceof xh3)) {
                xh3 xh3Var = (xh3) view;
                if (!getMessagesController().v2(xh3Var.getDialogId()) && !this.H3.c() && xh3Var.Y(f)) {
                    return d5(xh3Var);
                }
            }
            sk3 sk3Var = this.H3;
            if (sk3Var == null || !sk3Var.c()) {
                hl3 hl3Var = this.D0;
                char c = 1;
                if (hl3Var != null && xe9Var == (v4aVar2 = hl3Var.e0)) {
                    Object I = v4aVar2.I(i);
                    hl3 hl3Var2 = this.D0;
                    if (!hl3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = jh6.M0(2131752013, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                ceVar.U = jh6.a0("ClearSearchSingleChatAlertText", null, 2131752012, zr4.j(this.currentAccount, chat, false));
                            } else {
                                ceVar.U = jh6.a0("ClearSearchSingleChatAlertText", null, 2131752012, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                ceVar.U = jh6.a0("ClearSearchSingleChatAlertText", null, 2131752012, jh6.M0(2131745557, null));
                            } else {
                                ceVar.U = jh6.a0("ClearSearchSingleUserAlertText", null, 2131752010, px2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            ceVar.U = jh6.a0("ClearSearchSingleUserAlertText", null, 2131752010, px2.m(0, X1.first_name, X1.last_name));
                            E = fi3.E(r14.id);
                        }
                        alertDialog$Builder.j(jh6.M0(2131752014, null), new m12((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        showDialog(ceVar);
                        TextView textView = (TextView) ceVar.d(-1);
                        if (textView != null) {
                            hxb.X(textView, jwb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    hl3Var = hl3Var2;
                }
                if (hl3Var == null || xe9Var != (v4aVar = hl3Var.e0)) {
                    Object J = ((lm3) xe9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || e3()) && I5(dialog.id)) {
                                if (this.T0 != 1 || !e3() || !this.o2 || !getMessagesController().v2(dialog.id)) {
                                    A2(dialog.id, view);
                                    z5();
                                    return true;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -dialog.id);
                                bundle.putBoolean("for_select", true);
                                bundle.putBoolean("forward_to", true);
                                bundle.putBoolean("bot_share_to", this.T0 == 1);
                                bundle.putBoolean("quote", this.P0);
                                bundle.putBoolean("reply_to", this.O0);
                                z7c z7cVar = new z7c(bundle);
                                z7cVar.M0 = this;
                                presentFragment(z7cVar);
                                return false;
                            }
                        } else {
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                C4(view);
                                return false;
                            }
                            if (!this.actionBar.C() || !I3(dialog)) {
                                i5(dialog.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.n2) {
                        D4(view, i, xe9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof b39) || v4aVar.N(i)) ? 0L : ((b39) view).getDialogId();
                    if (dialogId != 0) {
                        i5(dialogId, view);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void E5(float f) {
        float f2;
        float f3;
        float i = Utilities.i(this.z1 * 2.0f, 1.0f, 0.0f);
        pk3 pk3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i;
        pk3Var.setAlpha(f4 * f5);
        if (this.L || this.N) {
            float i2 = Utilities.i((-this.O) / am.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (this.L || !this.N) {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -r3()) + this.y3)) - am.M(8.0f));
                this.F0.l(!this.H3.c(), i2);
                if (this.N) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.I0;
                }
            } else {
                this.F0.setTranslationY((-am.M(81.0f)) - am.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -r3()) + (-am.M(81.0f))) - am.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                pk3 pk3Var2 = this.F0;
                pk3Var2.setClipTop((int) (am.m - pk3Var2.getY()));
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
        aVar.getTitlesContainer().setPivotY(am.m);
        this.actionBar.getTitlesContainer().setPivotX(am.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-am.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.w3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    public final int F2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + am.M(9.0f) + am.M(7.0f) + am.M(2.0f));
        }
        long j = this.a3;
        int i = this.m4;
        return j != 0 ? am.M(72.0f) + i : i + this.o4;
    }

    public final boolean F3() {
        return this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2();
    }

    public final void F4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (djc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new j23((byte) 12));
        uz5 K = uz5.K(this, view);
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
                int i3 = jwb.i6;
                Drawable Y = jwb.Y(getThemedColor(i3), 0, 0);
                dxb M = hxb.M(i3);
                ewb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                hxb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = djc.h(intValue).f();
                zc0 zc0Var = new zc0((ewb) null);
                zc0Var.q(f);
                ml3 ml3Var = new ml3(this, getParentActivity(), z);
                linearLayout.addView(ml3Var, b1f.t(34, 34, 16, 12, 0, 0, 0));
                lf0 lf0Var = new lf0(getParentActivity());
                if (z) {
                    lf0Var.setScaleX(0.833f);
                    lf0Var.setScaleY(0.833f);
                }
                lf0Var.setRoundRadius(am.M(16.0f));
                lf0Var.getImageReceiver().d = intValue;
                lf0Var.g(f, zc0Var);
                ml3Var.addView(lf0Var, b1f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                hxb.X(textView, jwb.j5, getResourceProvider());
                textView.setText(rjc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, b1f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new te((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, b1f.o(ru7.G3, 48));
            }
        }
        ShapeDrawable b0 = jwb.b0(am.M(24.0f), getThemedColor(jwb.d6));
        b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
        K.G.set(-am.M(4.0f), -am.M(4.0f), -am.M(4.0f), -am.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -am.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void F5(boolean z) {
        a aVar;
        boolean z2;
        meb v3;
        ArrayList arrayList;
        if (this.F0 == null || this.J != null) {
            return;
        }
        sk3 sk3Var = this.H3;
        if ((sk3Var != null && sk3Var.c()) || this.s3 || (aVar = this.actionBar) == null || aVar.C() || this.n2) {
            return;
        }
        bkb bkbVar = bkb.H2;
        int i = 0;
        if ((bkbVar != null && bkbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
            z = false;
        }
        boolean z3 = !G3() && v3().H();
        if (this.a3 != 0) {
            z2 = false;
        } else if (G3()) {
            z2 = !v3().h.isEmpty();
        } else {
            z2 = !z3 && (((arrayList = (v3 = v3()).g) != null && arrayList.size() > 0) || v3.I());
            z3 = v3().H();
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
        int i2 = 8;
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
                ofFloat.addUpdateListener(new kf0(this, (byte) 4));
                this.K.addListener(new ni2(this, (byte) 10));
                this.K.setDuration(200L);
                this.K.setInterpolator(r63.f);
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
                float q3 = z2 ? 0.0f : q3();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.J = ofFloat2;
                ofFloat2.addUpdateListener(new gl3(this, f, z2, q3));
                this.J.addListener(new yk3(this, z2, b));
                this.J.setDuration(200L);
                this.J.setInterpolator(r63.f);
                this.J.start();
                return;
            }
            this.L = z2;
            pk3 pk3Var = this.F0;
            if ((z2 || this.M) && !isInPreviewMode()) {
                i2 = 0;
            }
            pk3Var.setVisibility(i2);
            if (z2) {
                this.A3 = -am.M(81.0f);
                X4(-q3());
            } else {
                X4(0.0f);
            }
            while (true) {
                zl3[] zl3VarArr = this.f0;
                if (i >= zl3VarArr.length) {
                    break;
                }
                zl3 zl3Var = zl3VarArr[i];
                if (zl3Var != null) {
                    zl3Var.a.requestLayout();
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

    public final boolean G2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i >= arrayList.size()) {
                return true;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (M0 != null && !ve2.l(M0)) {
                return false;
            }
            i++;
        }
    }

    public final boolean G3() {
        return this.Y2 == 1;
    }

    public final void G4() {
        try {
            ((z99) ((zc0) this.O1.h.getImageReceiver().n0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.h4 == null) {
            lt5 lt5Var = new lt5(0, true, true);
            this.h4 = lt5Var;
            lt5Var.I = true;
            lt5Var.a = this;
            lt5Var.b = new ll3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = li7.s1(this.currentAccount).X1(Long.valueOf(djc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = djc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        b32 b32Var = this.h4.c;
        if (b32Var != null) {
            b32Var.O();
        }
        lt5 lt5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        lt5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new aj3(this, (byte) 5), new cj3(this, b), 0);
    }

    public final void G5(int i, boolean z) {
        if (this.A0 == null || this.T0 != 0 || this.n2) {
            return;
        }
        this.U3 = i;
        qh7 x3 = x3();
        this.U3 = -1;
        boolean z2 = false;
        boolean z3 = x3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(x3);
        ol3 ol3Var = this.A0;
        if (z && ol3Var.getVisibility() == 0) {
            z2 = true;
        }
        ol3Var.m(z3, z2);
    }

    public final void H2() {
        int themedColor;
        dr8 dr8Var;
        ek3 ek3Var;
        v4a v4aVar;
        zwb zwbVar;
        hl3 hl3Var = this.D0;
        if (hl3Var != null && (v4aVar = hl3Var.e0) != null && (zwbVar = v4aVar.l0) != null) {
            int childCount = zwbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = zwbVar.getChildAt(i);
                if (childAt instanceof rl5) {
                    rl5 rl5Var = (rl5) childAt;
                    zc0 zc0Var = rl5Var.c;
                    boolean D = fi3.D(rl5Var.f);
                    int i2 = rl5Var.h;
                    if (D) {
                        TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(rl5Var.f));
                        rl5Var.e = X1;
                        zc0Var.q(X1);
                    } else {
                        zc0Var.p(li7.s1(i2).M0(Long.valueOf(-rl5Var.f)));
                        rl5Var.e = null;
                    }
                    rl5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                zl3[] zl3VarArr = this.f0;
                if (i3 >= zl3VarArr.length) {
                    break;
                }
                zl3 zl3Var = zl3VarArr[i3];
                if (zl3Var != null && (ek3Var = zl3Var.n) != null) {
                    ek3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(jwb.G8), true);
            this.actionBar.N(getThemedColor(jwb.E8), false, true);
            this.actionBar.N(getThemedColor(jwb.F8), true, true);
            this.actionBar.O(getThemedColor(jwb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(jwb.oi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.E4) {
                this.E4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            nm nmVar = this.F3;
            if (nmVar != null) {
                nmVar.k(Integer.valueOf(themedColor2));
            }
            xn xnVar = this.G3;
            if (xnVar != null) {
                xnVar.setColor(themedColor2);
            }
        }
        zm3 zm3Var = this.O1;
        if (zm3Var != null) {
            jwb.H1(zm3Var.getBackground(), jwb.x0(null, jwb.i6, false), true);
        }
        t7 t7Var = this.n0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(jwb.v8));
        }
        ik3 ik3Var = this.D1;
        if (ik3Var != null) {
            ik3Var.updateColors();
        }
        ol3 ol3Var = this.A0;
        if (ol3Var != null) {
            rm0 rm0Var = ol3Var.G0;
            if (rm0Var != null) {
                rm0Var.updateColors();
            }
            sp0 sp0Var = ol3Var.A0;
            if (sp0Var != null) {
                sp0Var.e();
            }
            ol3Var.invalidate();
        }
        dl4 dl4Var = this.c0;
        if (dl4Var != null) {
            dl4Var.updateColors();
        }
        hl3 hl3Var2 = this.D0;
        if (hl3Var2 != null && (dr8Var = hl3Var2.s0) != null) {
            dr8Var.c();
        }
        brc brcVar = this.b0;
        if (brcVar != null) {
            brcVar.updateColors();
        }
        t3a t3aVar = this.a0;
        if (t3aVar != null) {
            t3aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = vo2.o(getThemedColor(jwb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            vb vbVar = this.L0;
            if (!z) {
                vbVar.setForeground(new ColorDrawable(o));
            } else if (((ColorDrawable) vbVar.getForeground()).getColor() != o) {
                ((ColorDrawable) this.L0.getForeground()).setColor(o);
            }
        }
        gt4 gt4Var = this.u0;
        if (gt4Var != null) {
            gt4Var.updateColors();
        }
        gt4 gt4Var2 = this.v0;
        if (gt4Var2 != null) {
            gt4Var2.updateColors();
        }
        int i4 = jwb.d6;
        this.u4.a(getThemedColor(i4));
        dm3 dm3Var = this.L1;
        if (dm3Var != null) {
            dm3Var.updateColors();
        }
        cm3 cm3Var = this.M1;
        if (cm3Var != null) {
            cm3Var.setColor(jwb.x0(null, i4, false));
        }
        gk3 gk3Var = this.J1;
        if (gk3Var != null) {
            gk3Var.updateColors();
        }
        gk3 gk3Var2 = this.H1;
        if (gk3Var2 != null) {
            gk3Var2.updateColors();
        }
        y5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        pk3 pk3Var = this.F0;
        if (pk3Var != null) {
            pk3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(jwb.Vl)) != this.D4) {
            this.D4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        nl3 nl3Var = this.Y;
        if (nl3Var != null) {
            nl3Var.updateColors();
        }
    }

    public final boolean H3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!rjc.w(X1)) {
            return false;
        }
        ArrayList l = li7.s1(this.currentAccount).j4.l(-X1.id);
        return (l == null || l.isEmpty()) && li7.s1(this.currentAccount).j4.e(-X1.id);
    }

    public final void H4() {
        if (this.R3) {
            xl5 xl5Var = this.q0;
            if (xl5Var != null) {
                xl5Var.f(true);
            }
            ty n = li7.s1(this.currentAccount).O1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new da6(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                bkb D = bkb.D(getParentActivity(), this.currentAccount);
                D.y = new jk3(this);
                D.R(null);
                return;
            }
        }
        xl5 xl5Var2 = this.r0;
        if (xl5Var2 != null) {
            if (xl5Var2.W) {
                return;
            } else {
                am.E2(xl5Var2);
            }
        }
        SpannableStringBuilder Q2 = am.Q2(jh6.N0("StoriesPremiumHint2").replace('\n', ' '), jwb.vj, 0, new kj3(this, (byte) 16), null);
        xl5 xl5Var3 = new xl5(getParentActivity(), 2);
        xl5Var3.r(8.0f);
        xl5Var3.d = 8000L;
        xl5Var3.j(true);
        xl5Var3.q(true);
        xl5Var3.h = am.q.x - am.M(148.0f);
        xl5Var3.u(Q2);
        xl5Var3.o(1.0f, -40.0f);
        xl5Var3.i(getThemedColor(jwb.uj));
        this.r0 = xl5Var3;
        xl5Var3.setTranslationY((-this.m4) - this.o4);
        ((ViewGroup) this.fragmentView).addView(this.r0, b1f.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
        this.r0.w();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H5(int i, boolean z) {
        RecyclerView recyclerView;
        int i2;
        int childCount;
        int i3;
        int i4 = 131072;
        if (this.U1) {
            int i5 = li7.w5;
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
                hl3 hl3Var = this.D0;
                recyclerView = hl3Var != null ? hl3Var.b0 : null;
            } else {
                zl3[] zl3VarArr = this.f0;
                if (zl3VarArr != null) {
                    wl3 wl3Var = i6 < zl3VarArr.length ? zl3VarArr[i6].a : null;
                    if (wl3Var != null) {
                        r6 = zl3VarArr[i6].getVisibility() == 0 ? this.f0[i6] : null;
                    }
                    recyclerView = wl3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = li7.w5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof xh3;
                        ArrayList arrayList = this.K2;
                        if (z2 && (this.D0 == null || recyclerView.getAdapter() != this.D0.e0)) {
                            xh3 xh3Var = (xh3) childAt;
                            int i9 = li7.w5;
                            if ((i & i4) != 0) {
                                xh3Var.Z(this.actionBar.C(), true);
                                if (this.U1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                xh3Var.c0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (xh3Var.i0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.f0[i6].a() && am.R1()) {
                                    i2 = i6;
                                    xh3Var.setDialogSelected(xh3Var.getDialogId() == this.r2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    xh3Var.c0(arrayList.contains(Long.valueOf(xh3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof ajc)) {
                                    ((ajc) childAt).i(i);
                                } else if (childAt instanceof b39) {
                                    b39 b39Var = (b39) childAt;
                                    b39Var.y(i);
                                    if (arrayList != null) {
                                        b39Var.w(arrayList.contains(Long.valueOf(b39Var.getDialogId())), false);
                                    }
                                }
                                if (!this.U1 && (childAt instanceof ye9)) {
                                    ye9 ye9Var = (ye9) childAt;
                                    childCount = ye9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = ye9Var.getChildAt(i3);
                                        if (childAt2 instanceof rl5) {
                                            ((rl5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof ajc)) {
                        }
                        if (!this.U1) {
                            ye9 ye9Var2 = (ye9) childAt;
                            childCount = ye9Var2.getChildCount();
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

    @Override // za4
    public final void I(float f, int i) {
        t7 t7Var;
        if (i != 3 || (t7Var = this.m0) == null) {
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) t7Var.getIconView().getDrawable();
        if (!this.d.f) {
            animatedVectorDrawable.reset();
            return;
        }
        animatedVectorDrawable.start();
        if (uma.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = rx6.d0(this.currentAccount).E;
            String q0 = PremiumPreviewFragment.q0(2);
            if (tL_help_premiumPromo != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_help_premiumPromo.video_sections.size()) {
                        i2 = -1;
                        break;
                    } else if (tL_help_premiumPromo.video_sections.get(i2).equals(q0)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    gf4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final void I2() {
        am.g3(new aj3(this, (byte) 7), 300L);
    }

    public final boolean I3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.f0[0].s;
            qh7 qh7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.C() || this.actionBar.D(null))) {
                qh7Var = getMessagesController().N[this.f0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (qh7Var == null) {
                return dialog.pinned;
            }
            if (qh7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean I4(zl3 zl3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (zl3Var != null && dialog != null) {
            if (!getMessagesController().r4.containsKey(Long.valueOf(dialog.id))) {
                if (L3(zl3Var)) {
                    return true;
                }
                qh7 s3 = s3(zl3Var);
                if (s3 != null) {
                    int i = s3.g;
                    int i2 = li7.w5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (fi3.B(j) && (a1 = li7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = a1.user_id;
                        }
                        if (!s3.h.contains(Long.valueOf(j))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean I5(long j) {
        TLRPC.Chat M0;
        ik3 ik3Var;
        if ((this.U0 <= 1 && ((ik3Var = this.D1) == null || ik3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !fi3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || ve2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        ck.r0(this, jh6.M0(2131744960, null), jh6.M0(2131744952, null), null);
        return false;
    }

    public final boolean J2(zl3 zl3Var) {
        if (this.H3.c()) {
            return false;
        }
        int i = (int) (-this.O);
        int q3 = q3();
        int r3 = r3();
        if (i == 0 || i == q3 || i == r3 || !zl3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (r3 >= i || i >= q3) {
            float i2 = this.w3 != 1.0f ? Utilities.i((-this.O) / am.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.F0.C0;
            jq jqVar = zl3Var.b;
            if (i2 < f) {
                jqVar.z(-i);
                return true;
            }
            jqVar.z(r3 - i);
            return true;
        }
        int M = am.M(48.0f);
        int i3 = i - r3;
        int i4 = M / 2;
        jq jqVar2 = zl3Var.b;
        if (i3 < i4) {
            jqVar2.z(-i3);
            return true;
        }
        jqVar2.z(M - i3);
        return true;
    }

    public final boolean J3(int i) {
        if (i == 0) {
            return F3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            if (getMessagesController().u2(getMessagesController().N[i == 8 ? (char) 1 : (char) 0])) {
                return true;
            }
        }
        return false;
    }

    public final boolean J4(zl3 zl3Var) {
        if (zl3Var == null) {
            return false;
        }
        if (L3(zl3Var)) {
            return true;
        }
        qh7 s3 = s3(zl3Var);
        if (s3 != null) {
            int i = s3.g;
            int i2 = li7.w5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean K2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 == 15 || i2 == 16 || this.j2 != null || !this.u2) {
            return true;
        }
        if (!fi3.y(j)) {
            if (!fi3.B(j)) {
                return true;
            }
            if (this.V0 == 0 && !this.W0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = jh6.M0(2131745246, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            int i3 = this.V0;
            if (i3 == 3) {
                ceVar.U = jh6.M0(2131743662, null);
            } else if (i3 != 0) {
                ceVar.U = jh6.M0(2131746834, null);
            } else {
                ceVar.U = jh6.M0(2131748834, null);
            }
            alertDialog$Builder.g(jh6.M0(2131747489, null), null);
            showDialog(ceVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
        if (!ve2.T(M02) || M02.megagroup) {
            return true;
        }
        if (!this.s2) {
            TLRPC.Chat M03 = li7.s1(this.currentAccount).M0(Long.valueOf(j2));
            if ((ve2.n(M03) || M03.megagroup) && (i = this.V0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M04 = jh6.M0(2131745246, null);
        ce ceVar2 = alertDialog$Builder2.a;
        ceVar2.S = M04;
        int i4 = this.V0;
        if (i4 == 3) {
            ceVar2.U = jh6.M0(2131743663, null);
        } else if (i4 == 2) {
            ceVar2.U = jh6.M0(2131746245, null);
        } else {
            ceVar2.U = jh6.M0(2131752408, null);
        }
        alertDialog$Builder2.g(jh6.M0(2131747489, null), null);
        showDialog(ceVar2);
        return false;
    }

    public final boolean K3() {
        return this.E2 == null && this.p2 == null;
    }

    public final void K4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat == null) {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        } else if (ve2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().e0(-j, getMessagesController().X1(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (am.R1()) {
            getNotificationCenter().k(ru7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final void L2(boolean z) {
        jq2 jq2Var;
        TLRPC.ChatFull chatFull;
        dm3 dm3Var = this.L1;
        if (dm3Var == null || (jq2Var = this.S1) == null || (chatFull = this.c3) == null) {
            return;
        }
        dm3Var.j(jq2Var, (this.a3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.S1.setTitle(jh6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final boolean L3(zl3 zl3Var) {
        return zl3Var != null && J3(zl3Var.s);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void L4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        /*
            Method dump skipped, instructions count: 2667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: am3.L4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().W1.get(r14.Y2) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M2(zl3 zl3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = zl3Var.c.K0();
        int M0 = zl3Var.c.M0();
        if (this.j3 || this.o3) {
            return;
        }
        ol3 ol3Var = this.A0;
        if (ol3Var != null && ol3Var.getVisibility() == 0 && this.A0.Q) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            zf9 L = zl3Var.a.L(M0);
            boolean z6 = L != null && L.f == 11;
            this.d2 = z6;
            if (z6) {
                B3(false);
            }
        } else {
            this.d2 = false;
        }
        int i3 = zl3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList T0 = getMessagesController().T0();
            int i4 = zl3Var.h;
            if (i4 >= 0 && i4 < T0.size()) {
                int i5 = ((qh7) T0.get(zl3Var.h)).g;
                int i6 = li7.w5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= o3(this.currentAccount, zl3Var.s, 1, this.U1).size() - 10) || (abs == 0 && !getMessagesController().W1.get(1)))) {
                    boolean z7 = getMessagesController().W1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().X1.get(1)) ? false : true;
                    if (abs > 0 || M0 < o3(this.currentAccount, zl3Var.s, this.Y2, this.U1).size() - 10) {
                        if (abs == 0 && ((i = zl3Var.s) == 7 || i == 8 || L3(zl3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = zl3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            am.f3(new Runnable() { // from class: pj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    am3 am3Var = am3.this;
                                    if (z3) {
                                        li7 messagesController = am3Var.getMessagesController();
                                        int i7 = am3Var.Y2;
                                        boolean z9 = z4;
                                        messagesController.d3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        am3Var.getMessagesController().d3(1, -1, 100, z8, null);
                                    }
                                }
                            });
                        }
                        return;
                    }
                    boolean z9 = getMessagesController().W1.get(this.Y2);
                    z4 = !z9;
                    if (z9) {
                        if (getMessagesController().X1.get(this.Y2)) {
                            z3 = false;
                            if (z3) {
                            }
                            i2 = zl3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            am.f3(new Runnable() { // from class: pj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    am3 am3Var = am3.this;
                                    if (z3) {
                                        li7 messagesController = am3Var.getMessagesController();
                                        int i7 = am3Var.Y2;
                                        boolean z92 = z4;
                                        messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        am3Var.getMessagesController().d3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = zl3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    am.f3(new Runnable() { // from class: pj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            am3 am3Var = am3.this;
                            if (z3) {
                                li7 messagesController = am3Var.getMessagesController();
                                int i7 = am3Var.Y2;
                                boolean z92 = z4;
                                messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                am3Var.getMessagesController().d3(1, -1, 100, z822, null);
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
        i2 = zl3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        am.f3(new Runnable() { // from class: pj3
            @Override // java.lang.Runnable
            public final void run() {
                am3 am3Var = am3.this;
                if (z3) {
                    li7 messagesController = am3Var.getMessagesController();
                    int i7 = am3Var.Y2;
                    boolean z92 = z4;
                    messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    am3Var.getMessagesController().d3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void M3() {
        l31 l31Var = new l31(getParentActivity(), this.resourceProvider);
        l31Var.h(R.raw.email_check_inbox, new String[0]);
        l31Var.b.setText(jh6.M0(2131742288, null));
        e41.g(this, l31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void M4(long j, boolean z, qh7 qh7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean L3;
        int i3 = 0;
        int i4 = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
        int K0 = this.f0[0].c.K0();
        if (qh7Var != null) {
            int i5 = qh7Var.j.get(j, TLObject.FLAG_31);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 > i4 || !z2) {
            z3 = true;
        } else {
            V4(true, true);
            I2();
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
        if (qh7Var != null) {
            LongSparseIntArray longSparseIntArray = qh7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(qh7Var);
            }
            L3 = true;
        } else {
            L3 = getMessagesController().L3(j, z, null, -1L);
        }
        if (L3) {
            if (z3) {
                if (this.T0 != 10) {
                    B3(false);
                }
                S4(true, false);
            } else {
                ArrayList o3 = o3(this.currentAccount, this.f0[0].s, this.Y2, false);
                int i8 = 0;
                while (true) {
                    if (i8 >= o3.size()) {
                        break;
                    }
                    if (((TLRPC.Dialog) o3.get(i8)).id == j) {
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
                zl3 zl3Var = this.f0[0];
                bk3 bk3Var = zl3Var.c;
                if (zl3Var.s == 0 && y3() && this.f0[0].w == 2) {
                    i3 = 1;
                }
                bk3Var.g1(i3, (int) this.O);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                am.g3(new aj3(this, (byte) 26), 200L);
                return;
            }
        }
        V4(false, true);
    }

    public final void N2() {
        getMessagesStorage().getClass();
    }

    public final void N3(int i) {
        ggc G = this.D0.r0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e g0 = zs0.g0(i2, j);
            if (g0 == null) {
                g0 = ProfileActivity.b3(j);
            }
            presentFragment(g0);
            return;
        }
        if (obj instanceof ca7) {
            ca7 ca7Var = (ca7) obj;
            Bundle bundle = new Bundle();
            long B0 = ca7.B0(ca7Var.k);
            TLRPC.Message message = ca7Var.k;
            if (B0 >= 0) {
                bundle.putLong("user_id", ca7.B0(message));
            } else {
                bundle.putLong("chat_id", -ca7.B0(message));
            }
            bundle.putInt("message_id", ca7Var.f1());
            hw1 hw1Var = new hw1(bundle);
            C3(hw1Var, ca7Var);
            presentFragment(hw1Var);
        }
    }

    public final void N4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(jwb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / ru7.J2));
        this.L0.setBackground(new BitmapDrawable(createBitmap));
        this.L0.setAlpha(0.0f);
        this.L0.setVisibility(0);
        X2();
    }

    public final void O2() {
        if (this.f0 == null) {
            return;
        }
        int F2 = F2();
        int i = 0;
        while (true) {
            zl3[] zl3VarArr = this.f0;
            if (i >= zl3VarArr.length) {
                return;
            }
            zl3 zl3Var = zl3VarArr[i];
            if (zl3Var != null) {
                wl3 wl3Var = zl3Var.a;
                wl3Var.setPadding(0, wl3Var.h3, 0, F2);
            }
            i++;
        }
    }

    public final void O3(int i) {
        Object obj;
        q4a q4aVar = this.D0.r0;
        if (i < q4aVar.a0 || i >= q4aVar.b0) {
            obj = Boolean.FALSE;
        } else {
            ggc G = q4aVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = jh6.M0(2131754165, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.a0(null, null, 2131754164, "\"" + rjc.r(user) + "\"");
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            alertDialog$Builder.j(jh6.M0(2131745979, null), new l92((Object) this, (Object) user, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void O4(boolean z) {
        zl3[] zl3VarArr = this.f0;
        if (zl3VarArr != null && !this.U1) {
            for (zl3 zl3Var : zl3VarArr) {
                if (zl3Var.getVisibility() == 0) {
                    if (z) {
                        zj3 zj3Var = zl3Var.y;
                        zj3Var.D();
                        zj3Var.A = true;
                    }
                    zl3Var.b(z);
                    M2(zl3Var);
                }
            }
        }
        ol3 ol3Var = this.A0;
        if (ol3Var == null || ol3Var.getVisibility() != 0) {
            return;
        }
        this.A0.d();
    }

    public final void P2() {
        wb2 wb2Var = this.A1;
        if (wb2Var != null) {
            wb2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + am.M(9.0f) + am.M(7.0f));
        }
    }

    public final void P3(zl3 zl3Var, View view, int i) {
        int i2;
        if (view instanceof ab5) {
            return;
        }
        boolean z = view instanceof xh3;
        if (z) {
            xh3 xh3Var = (xh3) view;
            if (xh3Var.n2) {
                j5(xh3Var.getDialogId(), view);
                return;
            }
        }
        if (e3()) {
            E4(view, i, 0.0f, zl3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof btb)) {
            zl3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle k = ku2.k("forImport", true);
            k.putLongArray("result", new long[]{getUserConfig().e()});
            k.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                k.putString("title", string);
            }
            ji5 ji5Var = new ji5(k);
            ji5Var.X = new ck3(this);
            presentFragment(ji5Var);
            return;
        }
        if ((view instanceof zm3) && ((i2 = zl3Var.s) == 7 || i2 == 8)) {
            jm3 jm3Var = (jm3) zl3Var.d.N.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (jm3Var == null || jm3Var.a != 17) ? null : jm3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                qh7 qh7Var = getMessagesController().N[zl3Var.s - 7];
                if (qh7Var != null) {
                    int i5 = qh7Var.a;
                    xq4 xq4Var = new xq4(this, false);
                    xq4Var.P1 = -1;
                    xq4Var.T1 = "";
                    xq4Var.U1 = new ArrayList();
                    xq4Var.W1 = "";
                    xq4Var.Y1 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    xq4Var.Z1 = arrayList;
                    xq4Var.q2 = -1;
                    xq4Var.t2 = -5;
                    xq4Var.P1 = i5;
                    xq4Var.R1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    xq4Var.X1 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().I0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((qh7) arrayList2.get(i4)).a == i5) {
                                xq4Var.T1 = ((qh7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    xq4Var.V0();
                    showDialog(xq4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.C() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((xh3) view).Y1;
            am.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        D4(view, i, zl3Var.d);
    }

    public final void P4(zl3 zl3Var) {
        int i;
        if (zl3Var.getVisibility() != 0) {
            return;
        }
        int i2 = zl3Var.d.w;
        if (zl3Var.s == 0 && y3() && zl3Var.a.getChildCount() == 0 && zl3Var.w == 2) {
            ((pa6) zl3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        zl3Var.d.getClass();
        zl3Var.d.Q();
        int b = zl3Var.d.b();
        if (b == 1 && i2 == 1 && zl3Var.d.d(0) == 5) {
            zl3Var.b(true);
        } else {
            zl3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                zl3Var.E.b(i2);
            }
        }
        try {
            zl3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? zl3Var.x : null);
        } catch (Exception e) {
            lf4.g(e, true);
        }
        M2(zl3Var);
    }

    public final void Q2() {
        zl3 zl3Var;
        float p3 = p3(true);
        ol3 ol3Var = this.A0;
        if (ol3Var != null) {
            boolean z = ol3Var.getAlpha() != p3;
            float U1 = am.U1(0.98f, 1.0f, p3);
            this.A0.setAlpha(p3);
            this.A0.setScaleX(U1);
            this.A0.setScaleY(U1);
            this.A0.setVisibility(p3 > 0.0f ? 0 : 8);
            if (z && (zl3Var = this.f0[0]) != null) {
                zl3Var.a.requestLayout();
            }
        }
        p5();
    }

    public final void Q3() {
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).v()) {
            finishPreviewFragment();
            return;
        }
        if (this.T0 != 10) {
            if (li7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(ku2.k("destroyAfterSelect", true)));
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
                arrayList2.add(yk7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.E2.t(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
        }
    }

    public final void Q4() {
        boolean z;
        if (this.O == 0.0f || (z = this.L)) {
            return;
        }
        float f = z ? -r3() : 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.I3, f));
        animatorSet.setInterpolator(r63.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void R2() {
        float f = this.n.e;
        float U1 = am.U1(0.2f, 1.0f, f);
        kk3 kk3Var = this.E1;
        if (kk3Var != null) {
            kk3Var.setScaleX(U1);
            this.E1.setScaleY(U1);
            this.E1.setAlpha(f);
            this.E1.setVisibility(f > 0.0f ? 0 : 8);
        }
        wb2 wb2Var = this.A1;
        if (wb2Var != null) {
            wb2Var.setAlpha(f);
            this.A1.setVisibility(f > 0.0f ? 0 : 8);
            this.A1.getFadeView().setAlpha(f);
            this.A1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void R3() {
        li7.s1(this.currentAccount).a4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R4(int i) {
        nj4 nj4Var;
        ol3 ol3Var = this.A0;
        if (ol3Var == null) {
            t5(true, true);
            ol3Var = this.A0;
            if (ol3Var == null) {
                return;
            }
        }
        int tabsCount = ol3Var.getTabsCount() - 1;
        ArrayList T0 = getMessagesController().T0();
        int i2 = 0;
        while (true) {
            if (i2 >= T0.size()) {
                break;
            }
            if (((qh7) T0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        ol3 ol3Var2 = this.A0;
        if (tabsCount < 0) {
            ol3Var2.getClass();
        } else if (tabsCount < ol3Var2.getTabsCount()) {
            nj4Var = (nj4) ol3Var2.h.get(tabsCount);
            if (nj4Var != null) {
                ol3 ol3Var3 = this.A0;
                ArrayList arrayList = ol3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                ol3Var3.i((nj4) j10.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            zl3[] zl3VarArr = this.f0;
            if (zl3VarArr == null || zl3VarArr.length <= 0 || zl3VarArr[0].h != nj4Var.a) {
                this.A0.i(nj4Var, tabsCount);
                return;
            }
            return;
        }
        nj4Var = null;
        if (nj4Var != null) {
        }
    }

    public final void S2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float t3 = 1.0f - t3();
        gt4.d(this.actionBar.getBackButton(), Math.max(this.w3, f * t3 * (1.0f - this.c.e)));
    }

    public final /* synthetic */ void S3(ce[] ceVarArr) {
        fr2.e(ceVarArr, this, this.currentAccount, this.b3);
    }

    public final void S4(boolean z, boolean z2) {
        sk3 sk3Var = this.H3;
        if (sk3Var == null || !sk3Var.c()) {
            int i = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
            int i2 = (!this.L || z2 || this.F0.g()) ? 0 : -am.M(81.0f);
            zl3[] zl3VarArr = this.f0;
            if (!z) {
                zl3VarArr[0].c.g1(i, i2);
                Q4();
            } else {
                n17 n17Var = zl3VarArr[0].r;
                n17Var.b = 1;
                n17Var.d(i, i2, false, false);
                Q4();
            }
        }
    }

    public final void T2() {
        gt4.d(this.h0, gwb.C(this.j0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final void T3(ce ceVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        try {
            ceVar.dismiss();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        if (tLObject == null) {
            ck.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(ru7.x1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
        gu guVar = new gu((Object) this, j, (byte) 14);
        Pattern pattern = ck.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = djc.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            hxb.X(textView, jwb.j5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((jh6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            zc0 zc0Var = new zc0((ewb) null);
            zc0Var.s(am.M(12.0f));
            lf0 lf0Var = new lf0(parentActivity);
            lf0Var.setRoundRadius(am.M(20.0f));
            frameLayout.addView(lf0Var, b1f.d(40, 40.0f, (jh6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            ah4.w(textView2, jwb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((jh6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(jh6.M0(2131748975, null));
            boolean z = jh6.a0;
            frameLayout.addView(textView2, b1f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, b1f.d(-2, -2.0f, (jh6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                zc0Var.p(chat);
                lf0Var.g(chat, zc0Var);
            } else if (rjc.B(user)) {
                zc0Var.p = 0.8f;
                zc0Var.f(12);
                lf0Var.n(null, null, zc0Var, user);
            } else if (user.id == e2) {
                zc0Var.p = 0.8f;
                zc0Var.f(1);
                lf0Var.n(null, null, zc0Var, user);
            } else {
                zc0Var.p = 1.0f;
                zc0Var.q(user);
                lf0Var.g(user, zc0Var);
            }
            textView.setText(am.V2(str));
            alertDialog$Builder.j(jh6.M0(2131748995, null), new m0(guVar, (byte) 10));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void T4(String str, boolean z) {
        l5(true, false, true, false);
        g4a g4aVar = this.Z;
        if (g4aVar != null) {
            g4aVar.b(true);
        }
        nl3 nl3Var = this.Y;
        if (nl3Var != null) {
            nl3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void U2() {
        gt4.d(this.g0, gwb.C(uma.r.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void U3(float f, ValueAnimator valueAnimator) {
        this.f0[0].setTranslationY((1.0f - this.w3) * f);
        this.w3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (int i = 0; i < this.actionBar.getChildCount(); i++) {
            if (this.actionBar.getChildAt(i).getVisibility() == 0 && this.actionBar.getChildAt(i) != this.actionBar.getActionMode() && this.actionBar.getChildAt(i) != this.actionBar.getBackButton()) {
                this.actionBar.getChildAt(i).setAlpha(1.0f - this.w3);
            }
        }
        a3();
        S2();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void U4(float f) {
        this.d0 = f;
        for (zl3 zl3Var : this.f0) {
            wl3 wl3Var = zl3Var.a;
            for (int i = 0; i < wl3Var.getChildCount(); i++) {
                View childAt = wl3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= zl3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void V2() {
        gt4.d(this.k0, gwb.C(this.T0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - t3(), 1.0f - this.c.e));
        pk3 pk3Var = this.F0;
        if (pk3Var != null) {
            pk3Var.invalidate();
        }
    }

    public final /* synthetic */ void V3() {
        if (this.f0 == null) {
            return;
        }
        if (this.U1 || this.isPaused) {
            this.S3 = true;
            return;
        }
        this.S3 = false;
        getMessagesController().i5(null);
        O4(false);
    }

    public final void V4(boolean z, boolean z2) {
        if (this.f0 == null || this.U1 == z) {
            return;
        }
        byte b = 0;
        if (z) {
            this.T1 = new ArrayList(o3(this.currentAccount, this.f0[0].s, this.Y2, false));
        } else {
            this.T1 = null;
        }
        this.U1 = z;
        zl3 zl3Var = this.f0[0];
        zl3Var.d.H = z;
        if (z || !z2) {
            return;
        }
        boolean e0 = zl3Var.a.e0();
        zl3[] zl3VarArr = this.f0;
        if (e0) {
            zl3VarArr[0].a.post(new aj3(this, b));
        } else {
            zl3VarArr[0].d.f();
        }
    }

    public final void W2() {
        gt4.d(this.m0, gwb.C(this.b.e, 1.0f - t3(), 1.0f - this.c.e, this.d.e));
    }

    public final void W3(int i, uz5 uz5Var) {
        if (this.currentAccount != i) {
            uz5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            ul3 ul3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence = this.H2;
            ik3 ik3Var = this.D1;
            CharSequence fieldText = ik3Var != null ? ik3Var.getFieldText() : null;
            launchActivity.N0(i);
            am3 am3Var = new am3(this.arguments);
            am3Var.E2 = ul3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    am3Var.Z4(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        am3Var.H2 = null;
                    } else {
                        am3Var.H2 = charSequence;
                        am3Var.G2 = null;
                        am3Var.F2 = null;
                        if (am3Var.D1 != null) {
                            am3Var.D2(fieldText);
                        } else {
                            am3Var.b4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                am3Var.F2 = null;
            } else {
                am3Var.F2 = arrayList;
                am3Var.G2 = null;
                am3Var.O2 = false;
                if (am3Var.D1 != null) {
                    am3Var.D2(fieldText);
                } else {
                    am3Var.b4 = fieldText;
                }
            }
            launchActivity.u0(am3Var, false, true);
        }
    }

    public final void W4(boolean z) {
        zl3 zl3Var;
        if (uma.o() <= 1 || !ae6.e(32768)) {
            return;
        }
        zl3[] zl3VarArr = this.f0;
        if (z) {
            if (zl3VarArr != null && (zl3Var = zl3VarArr[0]) != null) {
                zl3Var.setLayerType(2, null);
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
        if (zl3VarArr != null) {
            int i = 0;
            while (true) {
                zl3[] zl3VarArr2 = this.f0;
                if (i >= zl3VarArr2.length) {
                    break;
                }
                zl3 zl3Var2 = zl3VarArr2[i];
                if (zl3Var2 != null) {
                    zl3Var2.setLayerType(0, null);
                    zl3Var2.setClipChildren(true);
                    zl3Var2.setClipToPadding(true);
                    zl3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        pk3 pk3Var = this.F0;
        if (pk3Var != null) {
            pk3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    @Override // org.telegram.ui.ActionBar.e, ap6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        sk3 sk3Var;
        vb vbVar;
        ol3 ol3Var;
        if (!this.s3 && (((sk3Var = this.H3) == null || !sk3Var.c()) && (((vbVar = this.L0) == null || vbVar.getVisibility() != 0) && ((ol3Var = this.A0) == null || !ol3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                ol3 ol3Var2 = this.A0;
                boolean z2 = ol3Var2 == null || ol3Var2.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getFirstTabId();
                ol3 ol3Var3 = this.A0;
                boolean z3 = ol3Var3 == null || ol3Var3.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getLastTabId();
                uma.m(this.currentAccount);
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

    public final void X2() {
        vb vbVar;
        boolean z = !this.l2 && ((vbVar = this.L0) == null || vbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8);
        av4 av4Var = this.K3;
        if (av4Var != null) {
            ((bp6) av4Var.a).F.a(z, true);
        }
    }

    public final /* synthetic */ void X3() {
        li7.s1(this.currentAccount).j0(null);
    }

    public final void X4(float f) {
        zl3[] zl3VarArr = this.f0;
        if (zl3VarArr != null) {
            int paddingTop = zl3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                zl3[] zl3VarArr2 = this.f0;
                if (i >= zl3VarArr2.length) {
                    break;
                }
                zl3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.O) {
            return;
        }
        this.O = f;
        e41 e41Var = this.q3;
        if (e41Var != null) {
            e41Var.l();
        }
        if (this.G3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
            xn xnVar = this.G3;
            float f2 = (int) f;
            float f3 = xnVar.f;
            xnVar.h = f2;
            xnVar.setTranslationY(f3 + f2);
            this.G3.setAlpha(i2f.a(currentActionBarHeight, 0.0f, 1.0f));
            this.G3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        a3();
        this.fragmentView.invalidate();
    }

    public final void Y2() {
        S2();
        gt4.d(this.l0, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e));
        T2();
        W2();
        U2();
        V2();
    }

    public final /* synthetic */ void Y3() {
        if (this.h4.g()) {
            li7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
            r5();
        }
    }

    public final void Y4(float f) {
        this.z1 = f;
        y5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (uma.o() != 0) {
            ae6.e(32768);
        }
        p5();
    }

    public final void Z2() {
        String M0 = jh6.M0(t3() > 0.5f ? 2131745362 : 2131745469, null);
        this.Y.r.setContentDescription(M0);
        this.Y.r.setHint(M0);
    }

    public final void Z3(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        if (i != 102) {
            L4(arrayList, i, false, false, null);
            return;
        }
        getMessagesController().l0 = true;
        L4(arrayList, i, false, false, z ? hashSet : null);
        li7 messagesController = getMessagesController();
        messagesController.l0 = false;
        messagesController.getNotificationCenter().k(ru7.r, Boolean.TRUE);
        getMessagesController().H(this.Y2);
        int i2 = this.Y2;
        if (i2 == 0 || o3(this.currentAccount, this.f0[0].s, i2, false).size() != 0) {
            return;
        }
        this.f0[0].a.setEmptyView(null);
        this.f0[0].x.setVisibility(4);
        finishFragment();
    }

    public final void Z4(CharSequence charSequence, String str) {
        if (str == null || str.isEmpty()) {
            this.G2 = null;
            this.H2 = null;
            return;
        }
        this.G2 = str;
        this.H2 = null;
        this.F2 = null;
        if (this.D1 != null) {
            D2(charSequence);
        } else {
            this.b4 = charSequence;
        }
    }

    public final void a3() {
        if (this.Y == null) {
            return;
        }
        float a = 1.0f - i2f.a(((-this.O) - r3()) / am.M(48.0f), 0.0f, 1.0f);
        float max = (this.T0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.w3, this.h.e)) * Math.max(this.b.e, (1.0f - t3()) * a);
        this.Y.setAlpha(max);
        this.Y.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final void a4(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        A3(false);
        if (i == 103 && ve2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || ve2.t0(chat2)) {
                getMessagesController().V(2, j, z2);
                return;
            }
        } else {
            chat2 = chat;
        }
        if (i == 102 && (i4 = this.Y2) != 0 && o3(this.currentAccount, this.f0[0].s, i4, false).size() == 1) {
            this.f0[0].x.setVisibility(4);
        }
        int i5 = -1;
        if (i == 102) {
            V4(true, true);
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
            I2();
            i2 = i3;
        } else {
            i2 = -1;
        }
        UndoView w3 = w3();
        if (w3 != null) {
            w3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new Runnable() { // from class: nj3
                @Override // java.lang.Runnable
                public final void run() {
                    am3.this.K4(i, j, chat2, z, z2);
                }
            });
        }
        ArrayList arrayList2 = new ArrayList(o3(this.currentAccount, this.f0[0].s, this.Y2, false));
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
                V4(false, true);
                return;
            }
            arrayList.remove(i2);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void a5(float f) {
        if (uma.o() <= 0) {
            boolean z = o21.a;
            return;
        }
        if (this.d4 != f) {
            boolean z2 = true;
            if (uma.o() > 1 && ae6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-am.M(40.0f));
                pk3 pk3Var = this.F0;
                if (pk3Var != null) {
                    pk3Var.setTranslationX(f2);
                }
                nl3 nl3Var = this.Y;
                if (nl3Var != null) {
                    nl3Var.setTranslationX(f2);
                }
                sk3 sk3Var = this.H3;
                if (sk3Var == null || sk3Var.getFragmentView() == null || this.E) {
                    return;
                }
                this.H3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -am.M(4.0f);
            float f4 = 1.0f - this.d4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            pk3 pk3Var2 = this.F0;
            if (pk3Var2 != null) {
                pk3Var2.setScaleX(f6);
                this.F0.setScaleY(f6);
                this.F0.setTranslationX(f5);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            nl3 nl3Var2 = this.Y;
            if (nl3Var2 != null) {
                nl3Var2.setTranslationX(f5);
                this.Y.setScaleX(f6);
                this.Y.setScaleY(f6);
            }
            sk3 sk3Var2 = this.H3;
            if (sk3Var2 == null || sk3Var2.getFragmentView() == null) {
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

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.Xk));
        hashSet.add(Integer.valueOf(jwb.Wk));
        hashSet.add(Integer.valueOf(jwb.bl));
        hashSet.add(Integer.valueOf(jwb.al));
        hashSet.add(Integer.valueOf(jwb.Zk));
        hashSet.add(Integer.valueOf(jwb.Yk));
        hashSet.add(Integer.valueOf(jwb.Ri));
        hashSet.add(Integer.valueOf(jwb.g8));
        hashSet.add(Integer.valueOf(jwb.Ne));
        hashSet.add(Integer.valueOf(jwb.Hj));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.Me));
        hashSet.add(Integer.valueOf(jwb.Le));
        hashSet.add(Integer.valueOf(jwb.Ke));
        hashSet.add(Integer.valueOf(jwb.Je));
        hashSet.add(Integer.valueOf(jwb.wj));
        hashSet.add(Integer.valueOf(jwb.uj));
        hashSet.add(Integer.valueOf(jwb.vj));
        hashSet.add(Integer.valueOf(jwb.T8));
        hashSet.add(Integer.valueOf(jwb.f9));
        hashSet.add(Integer.valueOf(jwb.W8));
        hashSet.add(Integer.valueOf(jwb.V8));
        hashSet.add(Integer.valueOf(jwb.U8));
        hashSet.add(Integer.valueOf(jwb.S9));
        hashSet.add(Integer.valueOf(jwb.R9));
        hashSet.add(Integer.valueOf(jwb.g9));
        hashSet.add(Integer.valueOf(jwb.m9));
        hashSet.add(Integer.valueOf(jwb.Xl));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.e9));
        hashSet.add(Integer.valueOf(jwb.d9));
        hashSet.add(Integer.valueOf(jwb.c9));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.M7));
        hashSet.add(Integer.valueOf(jwb.N7));
        hashSet.add(Integer.valueOf(jwb.h9));
        hashSet.add(Integer.valueOf(jwb.n9));
        hashSet.add(Integer.valueOf(jwb.l9));
        hashSet.add(Integer.valueOf(jwb.Y8));
        hashSet.add(Integer.valueOf(jwb.o9));
        hashSet.add(Integer.valueOf(jwb.j9));
        hashSet.add(Integer.valueOf(jwb.k9));
        hashSet.add(Integer.valueOf(jwb.L7));
        hashSet.add(Integer.valueOf(jwb.b8));
        hashSet.add(Integer.valueOf(jwb.a8));
        hashSet.add(Integer.valueOf(jwb.Z7));
        hashSet.add(Integer.valueOf(jwb.Y7));
        hashSet.add(Integer.valueOf(jwb.X7));
        hashSet.add(Integer.valueOf(jwb.W7));
        hashSet.add(Integer.valueOf(jwb.V7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.K7));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.p6));
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.k7));
        hashSet.add(Integer.valueOf(jwb.ok));
        hashSet.add(Integer.valueOf(jwb.Z5));
        hashSet.add(Integer.valueOf(jwb.B9));
        hashSet.add(Integer.valueOf(jwb.z9));
        hashSet.add(Integer.valueOf(jwb.A9));
        hashSet.add(Integer.valueOf(jwb.y9));
        hashSet.add(Integer.valueOf(jwb.x9));
        hashSet.add(Integer.valueOf(jwb.w9));
        hashSet.add(Integer.valueOf(jwb.v9));
        hashSet.add(Integer.valueOf(jwb.u9));
        hashSet.add(Integer.valueOf(jwb.t9));
        hashSet.add(Integer.valueOf(jwb.s9));
        hashSet.add(Integer.valueOf(jwb.r9));
        hashSet.add(Integer.valueOf(jwb.q9));
        hashSet.add(Integer.valueOf(jwb.p9));
        hashSet.add(Integer.valueOf(jwb.i9));
        hashSet.add(Integer.valueOf(jwb.Z8));
        hashSet.add(Integer.valueOf(jwb.X8));
        hashSet.add(Integer.valueOf(jwb.b9));
        hashSet.add(Integer.valueOf(jwb.a9));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.U9));
        hashSet.add(Integer.valueOf(jwb.T9));
        hashSet.add(Integer.valueOf(jwb.wi));
        hashSet.add(Integer.valueOf(jwb.I5));
        hashSet.add(Integer.valueOf(jwb.E8));
        hashSet.add(Integer.valueOf(jwb.G8));
    }

    public final void b3() {
        if (this.a0 != null) {
            float f = (this.b0 != null ? 1.0f : 0.0f) * this.b.e;
            float U1 = am.U1(0.98f, 1.0f, f);
            this.a0.setScaleX(U1);
            this.a0.setScaleY(U1);
            this.a0.setAlpha(f);
            this.a0.setVisibility(f > 0.0f ? 0 : 8);
        }
        brc brcVar = this.b0;
        on0 on0Var = this.s;
        if (brcVar != null) {
            float f2 = 1.0f - on0Var.e;
            brcVar.setAlpha(f2);
            this.b0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        dl4 dl4Var = this.c0;
        if (dl4Var != null) {
            float f3 = on0Var.e;
            dl4Var.setAlpha(f3);
            this.c0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void b4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", djc.h(this.currentAccount).e());
        presentFragment(new hw1(bundle));
    }

    public final void b5(zl3 zl3Var, float f) {
        if (this.U != f) {
            this.U = f;
            byte b = 0;
            if (f == 0.0f) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            zl3Var.a.setViewsOffset(f);
            zl3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= am.M(90.0f) || this.V) {
                return;
            }
            pk3 pk3Var = this.F0;
            ValueAnimator valueAnimator = pk3Var.I0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                pk3Var.i(pk3Var.q0, true);
                this.V = true;
                getOrCreateStoryViewer().s(new kj3(this, b));
            }
        }
    }

    public final void c3(boolean z) {
        if (this.D0 == null || this.actionBar == null) {
            return;
        }
        int i = am.n;
        int M = am.M(this.a);
        int i2 = this.q4;
        if (i2 < 0) {
            i2 = this.actionBar.getMeasuredHeight();
        }
        int M2 = M + i2 + (this.b0 != null ? am.M(50.0f) : 0);
        dm3 dm3Var = this.L1;
        int c = M2 + (dm3Var != null ? (int) dm3Var.c(am.M(7.0f)) : 0);
        hl3 hl3Var = this.D0;
        SparseArray sparseArray = hl3Var.h;
        hl3Var.W0 = c;
        hl3Var.X0 = i;
        k3a k3aVar = hl3Var.b0;
        if (z) {
            k3aVar.x1(0, c, 0, i);
        } else {
            k3aVar.setPadding(0, c, 0, i);
        }
        hl3Var.P0.j(hl3Var.W0, hl3Var.X0, z);
        p4a p4aVar = hl3Var.c0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) p4aVar.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = hl3Var.W0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != hl3Var.X0) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = hl3Var.X0;
            p4aVar.requestLayout();
        }
        c5a.P(hl3Var.i0, hl3Var.l0, hl3Var.W0, hl3Var.X0, z);
        c5a.P(hl3Var.n0, hl3Var.q0, hl3Var.W0, hl3Var.X0, z);
        c5a.P(hl3Var.u0, hl3Var.x0, hl3Var.W0, hl3Var.X0, z);
        dr8 dr8Var = hl3Var.s0;
        int i5 = hl3Var.W0;
        int i6 = hl3Var.X0;
        dr8Var.setClipToPadding(false);
        whc whcVar = dr8Var.c;
        dr8Var.K = z;
        dr8Var.setPadding(0, i5, 0, i6);
        if (z) {
            whcVar.x1(0, i5, 0, i6);
        } else {
            whcVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) whcVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        dr8Var.K = false;
        p3a p3aVar = hl3Var.J0;
        if (p3aVar != null) {
            p3aVar.b(hl3Var.W0, hl3Var.X0, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof kk4) {
                ((kk4) view).j(hl3Var.W0, hl3Var.X0, z);
            }
        }
        for (int i8 = 0; i8 < hl3Var.getChildCount(); i8++) {
            if (hl3Var.getChildAt(i8) instanceof kk4) {
                ((kk4) hl3Var.getChildAt(i8)).j(hl3Var.W0, hl3Var.X0, z);
            }
        }
    }

    public final void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        rx6 d0 = rx6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new gd7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void c5() {
        getContactsController().B();
        ws wsVar = new ws(getParentActivity(), this.currentAccount, getResourceProvider(), new fg3(this, r1, (byte) 2), new kf3(r1, (byte) 2));
        vy0 i = zr8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = wsVar;
        i.S0 = (byte) 49;
        i.show();
        vy0[] vy0VarArr = {i};
        i.H(jwb.h5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        ol3 ol3Var;
        if (this.H3.c()) {
            return false;
        }
        return this.T0 != 3 || (ol3Var = this.A0) == null || ol3Var.getVisibility() != 0 || this.A0.L <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.H3.c()) {
            return super.closeLastFragment();
        }
        this.H3.a();
        hl3 hl3Var = this.D0;
        if (hl3Var == null) {
            return true;
        }
        hl3Var.R();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        e30 e30Var = new e30(this, context, this.resourceProvider, (byte) 1);
        e30Var.setAllowOverlayTitle(true);
        e30Var.H0 = true;
        if (e30Var.G0 == null) {
            b6 b6Var = new b6(e30Var.getContext(), (byte) 0);
            e30Var.G0 = b6Var;
            e30Var.addView(b6Var);
        }
        hxb.l(e30Var, 3, jwb.t8, getResourceProvider());
        hxb.a(e30Var, jwb.z8, getResourceProvider(), true);
        hxb.l(e30Var, 1, jwb.v8, getResourceProvider());
        hxb.b(e30Var, jwb.y8, getResourceProvider(), true);
        if (e30Var.A1 == null) {
            c6 c6Var = new c6(e30Var, e30Var.getContext(), e30Var.K0, e30Var.P0);
            e30Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            e30Var.addView(e30Var.A1);
        }
        e30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(am.M(4.0f));
        e30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-am.M(3.0f));
        if (!this.inPreviewMode && (!am.R1() || this.Y2 == 0 || G3())) {
            return e30Var;
        }
        e30Var.setOccupyStatusBar(false);
        return e30Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bd6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c26  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c4f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c91  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ca7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0ccf  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d88  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0de6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e2d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0da2  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c57  */
    /* JADX WARN: Type inference failed for: r0v181, types: [wl3, ye9] */
    /* JADX WARN: Type inference failed for: r0v28, types: [wb2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v7, types: [wl3, ye9] */
    /* JADX WARN: Type inference failed for: r12v8, types: [wl3, ye9] */
    /* JADX WARN: Type inference failed for: r12v9, types: [androidx.recyclerview.widget.RecyclerView, wl3] */
    /* JADX WARN: Type inference failed for: r3v18, types: [n7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v284, types: [android.view.ViewGroup, t7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v22, types: [tm0] */
    /* JADX WARN: Type inference failed for: r9v30, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        float f;
        byte b;
        float f2;
        float f3;
        hw1 hw1Var;
        ol3 ol3Var;
        nl3 nl3Var;
        nl3 nl3Var2;
        dm3 dm3Var;
        ul3 ul3Var;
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
        am.f3(new gh1(context2, b2));
        this.P1 = null;
        this.N1 = null;
        this.O1 = null;
        this.S1 = null;
        this.L1 = null;
        s6 x = this.actionBar.x();
        x.setTranslationX(-am.M(5.0f));
        t7 a = x.a(0, R.drawable.outline_header_search);
        a.N();
        this.k0 = a;
        a.setOnClickListener(new fj3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.T0 == 2 || (G3() && o3(this.currentAccount, this.T0, this.Y2, false).isEmpty())) {
            this.k0.setVisibility(8);
        }
        this.k0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.n2 && this.p2 == null && this.Y2 == 0 && this.a3 == 0) {
            int i2 = jwb.t8;
            int themedColor = getThemedColor(i2);
            int i3 = jwb.v8;
            t7 t7Var = new t7(context2, themedColor, getThemedColor(i3));
            this.n0 = t7Var;
            t7Var.setText(jh6.L0(2131751313).toUpperCase());
            if (this.n0.getTextView() != null) {
                hxb.X(this.n0.getTextView(), i3, getResourceProvider());
            }
            t7 t7Var2 = this.n0;
            hxb.R(t7Var2, t7Var2.getBackground(), null, hxb.M(i2), getResourceProvider());
            this.actionBar.addView(this.n0, b1f.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.n0.setOnClickListener(new fj3(this, b4));
            this.n0.setAlpha(0.0f);
            this.n0.setVisibility(8);
            this.o0 = new d59(context2);
            c8 c8Var = new c8(this.resourceProvider, context2, false, true);
            this.p0 = c8Var;
            c8Var.setItemHeight(56);
            this.p0.k(jh6.L0(2131748332), 0, this.o0);
            this.p0.setContentDescription(jh6.L0(2131746259));
            t7 a2 = x.a(1, R.drawable.outline_header_lock_24);
            this.g0 = a2;
            a2.setContentDescription(jh6.L0(2131754808));
            ?? c = x.c(3, new ColorDrawable(0));
            this.h0 = c;
            xs3 xs3Var = new xs3(context2, this.currentAccount);
            this.i0 = xs3Var;
            c.addView(xs3Var);
            this.h0.setContentDescription(jh6.L0(2131751302));
            this.h0.setVisibility(8);
            x5(false, false);
        }
        nl3 nl3Var3 = new nl3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.Y = nl3Var3;
        nl3Var3.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        if (this.T0 == 0) {
            t7 a3 = x.a(-47, R.drawable.avd_speed);
            this.m0 = a3;
            am.E2(a3);
            this.m0.setOnClickListener(new fj3(this, b3));
            this.Y.a(this.m0);
            this.Y.updateColors();
        }
        byte b6 = 5;
        this.Y.setCloseButtonOnClickListener(new kj3(this, b6));
        this.Y.r.setOnFocusChangeListener(new cu0(this, b6));
        ?? r3 = this.Y.r;
        byte b7 = 10;
        g4a g4aVar = new g4a(r3, new y20(this, b7));
        this.Z = g4aVar;
        r3.addTextChangedListener(g4aVar);
        this.Y.setSearchFiltersListener(new el3(this));
        this.Z.a();
        if (this.T0 == 0) {
            t7 a4 = x.a(4, R.drawable.ic_ab_other);
            this.l0 = a4;
            a4.setContentDescription(jh6.L0(2131754834));
            this.l0.setOnClickListener(new fj3(this, (byte) 9));
            this.l0.setOnLongClickListener(new jj3(this, b5));
        }
        this.k0.setSearchFieldHint(jh6.L0(2131745492));
        this.k0.setContentDescription(jh6.L0(2131745492));
        if (this.n2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.T0;
            if (i4 == 16) {
                this.actionBar.setTitle(jh6.L0(2131753087));
            } else if (this.O0) {
                this.actionBar.setTitle(jh6.L0(2131745908));
            } else if (this.P0) {
                this.actionBar.setTitle(jh6.L0(2131746087));
            } else if (i4 == 3 && this.h2 == null) {
                this.actionBar.setTitle(jh6.L0(2131750529));
            } else if (i4 == 10) {
                this.actionBar.setTitle(jh6.L0(2131745318));
            } else if (i4 == 14) {
                boolean z = this.C2;
                if (!z || this.B2 || this.x2 || this.A2) {
                    boolean z2 = this.B2;
                    if (!z2 || z || this.x2 || this.A2) {
                        boolean z3 = this.x2;
                        if (z3 && !z2 && !z && !this.A2) {
                            this.actionBar.setTitle(jh6.L0(2131752084));
                        } else if (!this.A2 || z2 || z || z3) {
                            this.actionBar.setTitle(jh6.L0(2131745319));
                        } else {
                            this.actionBar.setTitle(jh6.L0(2131752094));
                        }
                    } else {
                        this.actionBar.setTitle(jh6.L0(2131752069));
                    }
                } else {
                    this.actionBar.setTitle(jh6.L0(2131752096));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.H;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(jh6.L0(2131752096));
                        } else {
                            aVar.setTitle(jh6.L0(2131752069));
                        }
                    } else {
                        this.actionBar.setTitle(jh6.L0(2131752069));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(jh6.L0(2131752094));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(jh6.L0(2131752084));
                    } else {
                        aVar2.setTitle(jh6.L0(2131745319));
                    }
                }
            }
            hxb.h(jwb.d6, getResourceProvider(), this.actionBar);
        } else {
            if (this.p2 != null || this.Y2 != 0 || this.a3 != 0) {
                ?? r4 = this.actionBar;
                oe0 oe0Var = new oe0(false);
                this.g1 = oe0Var;
                r4.setBackButtonDrawable(oe0Var);
            }
            if (this.Y2 != 0) {
                this.actionBar.setTitle(jh6.L0(2131754121));
            } else if (this.a3 != 0) {
                this.actionBar.setTitle(fi3.l(this.b3));
                this.actionBar.setAdditionalTextLeft(am.M(28.0f));
                this.e3 = new zc0(this.b3);
                lf0 lf0Var = new lf0(getContext());
                this.d3 = lf0Var;
                lf0Var.setRoundRadius(am.M(11.0f));
                this.d3.g(this.b3, this.e3);
                this.actionBar.addView(this.d3, b1f.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                nm nmVar = new nm(am.M(26.0f), null);
                this.F3 = nmVar;
                nmVar.a = true;
                Drawable e = j10.e(context2, R.drawable.telegram_logo_2);
                this.E3 = e;
                e.setBounds(0, am.M(2.0f), this.E3.getIntrinsicWidth(), this.E3.getIntrinsicHeight() + am.M(2.0f));
                Drawable drawable = this.E3;
                int themedColor2 = getThemedColor(jwb.Vl);
                this.D4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.E3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.Q(spannableStringBuilder, this.F3);
                C5(djc.h(this.currentAccount).f(), false);
            }
            if (this.Y2 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new kj3(this, (byte) 6));
        int i5 = this.T0;
        if (((i5 == 0 && !this.n2) || i5 == 3) && this.Y2 == 0 && this.a3 == 0 && TextUtils.isEmpty(this.p2)) {
            ol3 ol3Var2 = new ol3(this, context2, this.resourceProvider);
            this.A0 = ol3Var2;
            ol3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.A0.setDelegate(new rl3(this, context2));
        }
        int i6 = 17;
        if (this.t2 && djc.c() > 1) {
            this.F1 = x.f(11, 0, am.M(56.0f));
            zc0 zc0Var = new zc0();
            zc0Var.s(am.M(12.0f));
            lf0 lf0Var2 = new lf0(context2);
            lf0Var2.setRoundRadius(am.M(18.0f));
            this.F1.addView(lf0Var2, b1f.e(36, 36, 17));
            this.F1.setOnClickListener(new fj3(this, b7));
            this.F1.setOnLongClickListener(new jj3(this, (byte) 2));
            TLRPC.User f4 = getUserConfig().f();
            zc0Var.q(f4);
            ImageReceiver imageReceiver = lf0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            lf0Var2.k(vs5.m(i7, 1, f4), "50_50", vs5.n(f4), "50_50", (f4 == null || (userProfilePhoto = f4.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? zc0Var : r9, f4);
        }
        this.actionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 13));
        tl3 tl3Var = new tl3(this, context2);
        this.fragmentView = tl3Var;
        this.z4 = new sj3(this, tl3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.Y2 == 0 && this.a3 == 0 && (((i = this.T0) == 0 && !this.n2) || i == 3)) ? 2 : 1;
        this.f0 = new zl3[i8];
        int i9 = 0;
        while (true) {
            byte b8 = 25;
            if (i9 >= i8) {
                break;
            }
            zl3 zl3Var = new zl3(this, context2);
            tl3Var.addView(zl3Var, b1f.c(-1.0f, -1));
            zl3Var.s = this.T0;
            this.f0[i9] = zl3Var;
            ao4 ao4Var = new ao4(context2);
            zl3Var.x = ao4Var;
            ao4Var.setViewType(7);
            zl3Var.x.setVisibility(b3);
            zl3Var.addView(zl3Var.x, b1f.e(-2, -2, i6));
            wl3 wl3Var = new wl3(this, context2, zl3Var);
            zl3Var.a = wl3Var;
            this.glassEngine.b(wl3Var);
            wl3 wl3Var2 = zl3Var.a;
            zl3Var.b = new jq(wl3Var2);
            wl3Var2.setAllowStopHeaveOperations(true);
            zl3Var.a.setAccessibilityEnabled(r11);
            zl3Var.a.w1(r11, true);
            zl3Var.a.setClipToPadding(r11);
            zl3Var.a.setPivotY(0.0f);
            if (this.T0 == 15) {
                hxb.h(jwb.a7, getResourceProvider(), zl3Var.a);
            }
            zl3Var.y = new zj3(zl3Var.a, zl3Var);
            zl3Var.a.setVerticalScrollBarEnabled(true);
            zl3Var.a.setInstantClick(true);
            bk3 bk3Var = new bk3(this, zl3Var);
            zl3Var.c = bk3Var;
            bk3Var.i1(1);
            zl3Var.a.setLayoutManager(zl3Var.c);
            zl3Var.a.setVerticalScrollbarPosition(jh6.a0 ? 1 : 2);
            zl3Var.addView(zl3Var.a, b1f.c(-1.0f, -1));
            zl3Var.a.setOnItemClickListener(new l92(this, zl3Var, b8));
            zl3Var.a.setOnItemLongClickListener(new jj2(this, zl3Var, r11, (byte) 23));
            zl3Var.f = new yl3(this, zl3Var);
            zl3Var.E = new ce9(zl3Var.a, r11);
            a06 a06Var = new a06(zl3Var.f);
            zl3Var.e = a06Var;
            a06Var.h(zl3Var.a);
            zl3Var.a.setOnScrollListener(new dk3(this, zl3Var));
            zl3Var.w = uma.l1 ? (byte) 2 : r11;
            if (zl3Var.n == null && this.Y2 == 0 && this.a3 == 0) {
                zl3Var.n = new ek3(jh6.L0(2131754715), jh6.L0(2131754717), zl3Var);
                boolean y3 = y3();
                ek3 ek3Var = zl3Var.n;
                if (y3) {
                    ek3Var.g();
                } else {
                    ek3Var.b();
                }
                zl3Var.n.X = zl3Var.w != 0;
            }
            tl3 tl3Var2 = tl3Var;
            int i10 = i9;
            byte b9 = 12;
            int i11 = i8;
            fk3 fk3Var = new fk3(this, this, context, zl3Var.s, this.Y2, this.n2, arrayList, this.currentAccount, this.H, zl3Var);
            context2 = context;
            zl3Var.d = fk3Var;
            fk3Var.L = zl3Var.a;
            fk3Var.R = this.v2;
            if (zl3Var.s == 3) {
                fk3Var.n = getMessagesController().l5() && (ul3Var = this.E2) != null && ul3Var.F();
            }
            if (am.R1()) {
                long j = this.r2.a;
                if (j != 0) {
                    zl3Var.d.s = j;
                }
            }
            fk3 fk3Var2 = zl3Var.d;
            fk3Var2.M = zl3Var.n;
            zl3Var.a.setAdapter(fk3Var2);
            zl3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? zl3Var.x : null);
            n17 n17Var = new n17(zl3Var.a, zl3Var.c);
            zl3Var.r = n17Var;
            n17Var.c = true;
            n17Var.d = true;
            n17Var.h = new gj3(this, b9);
            if (i10 != 0) {
                this.f0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            tl3Var = tl3Var2;
            i8 = i11;
            i6 = 17;
            r11 = 0;
            b3 = 8;
        }
        tl3 tl3Var3 = tl3Var;
        byte b10 = 3;
        cm3 cm3Var = new cm3(context2);
        this.M1 = cm3Var;
        int i12 = jwb.d6;
        cm3Var.setColor(jwb.v0(i12));
        tl3Var3.addView(this.M1, b1f.e(-1, 100, 48));
        this.C0 = tl3Var3.getChildCount();
        t3a t3aVar = new t3a((Activity) getContext());
        this.a0 = t3aVar;
        tl3Var3.addView(t3aVar, b1f.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        t3a t3aVar2 = this.a0;
        xm0 n = o2e.n(this.resourceProvider);
        ?? r5 = this.x4;
        rm0 b11 = r5.b(t3aVar2, n);
        zr8.r(b11, am.M(18.0f), 6.666f);
        this.a0.setPadding(0, am.M(7.0f), 0, am.M(7.0f));
        this.a0.setBlurredBackground(b11);
        dl4 dl4Var = new dl4(getParentActivity(), null);
        this.c0 = dl4Var;
        dl4Var.setPadding(0, am.M(3.0f), 0, am.M(3.0f));
        dl4 dl4Var2 = this.c0;
        dl4Var2.j3 = false;
        dl4Var2.setOnItemClickListener(new hj3(this, b2));
        this.a0.addView(this.c0, b1f.e(-1, -1, 48));
        gt4 gt4Var = new gt4(this.resourceProvider, context2, true);
        this.v0 = gt4Var;
        gt4Var.setContentDescription(jh6.L0(2131744131));
        this.v0.setImageResource(R.drawable.outline_fab_story_24);
        this.v0.setOnClickListener(new fj3(this, (byte) 19));
        tl3Var3.addView(this.v0, gt4.c());
        gt4 gt4Var2 = new gt4(context2, this.resourceProvider);
        this.u0 = gt4Var2;
        tl3Var3.addView(gt4Var2, gt4.b());
        this.u0.setOnClickListener(new fj3(this, (byte) 28));
        if (!G3() && this.T0 == 0 && li7.s1(this.currentAccount).a4.getBoolean("storyhint", true)) {
            xl5 xl5Var = new xl5(context2, 2);
            xl5Var.r(8.0f);
            xl5Var.d = 8000L;
            xl5Var.j(true);
            xl5Var.h = am.M(165.0f);
            xl5Var.q(true);
            f = 8.0f;
            xl5Var.u(am.J2(jh6.L0(2131744288), bkb.l(context2), "%s"));
            xl5Var.o(1.0f, -40.0f);
            xl5Var.i(getThemedColor(jwb.uj));
            xl5Var.r0 = new kj3(this, (byte) 13);
            this.q0 = xl5Var;
            tl3Var3.addView(xl5Var, b1f.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        } else {
            f = 8.0f;
        }
        D5();
        this.b0 = null;
        if (this.n2 || this.T0 != 0) {
            b = 4;
            f2 = 72.0f;
            if (this.T0 == 3 || e3()) {
                wb2 wb2Var = new wb2(context2);
                this.A1 = wb2Var;
                wb2Var.setClipChildren(false);
                ?? r0 = this.A1;
                tbd tbdVar = this.w;
                r0.setWindowInsetsProvider(tbdVar);
                wb2 wb2Var2 = this.A1;
                wb2Var2.setInputIslandBubbleDrawable(r5.b(wb2Var2, o2e.n(this.resourceProvider)));
                wb2 wb2Var3 = this.A1;
                wb2Var3.setUnderKeyboardBackgroundDrawable(this.v4.b(wb2Var3, o2e.n(this.resourceProvider)));
                an0 an0Var = new an0(this.y4.b(this.A1, null));
                if (!uma.f() || ae6.e(262144)) {
                    an0Var.b(am.M(72.0f), true);
                }
                this.A1.setBackgroundWithFadeDrawable(an0Var);
                FrameLayout inputIslandBubbleContainer = this.A1.getInputIslandBubbleContainer();
                this.B1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.C1 = this.A1.getInAppKeyboardBubbleContainer();
                ik3 ik3Var = this.D1;
                if (ik3Var != null) {
                    ik3Var.f1();
                }
                ik3 ik3Var2 = new ik3(this, getParentActivity(), tl3Var3);
                this.D1 = ik3Var2;
                ik3Var2.setInAppInsetsController(tbdVar);
                this.D1.i6 = false;
                tl3Var3.setClipChildren(false);
                tl3Var3.setClipToPadding(false);
                ik3 ik3Var3 = this.D1;
                ik3Var3.getClass();
                ik3Var3.X2 = !am.E && ((hw1Var = ik3Var3.E3) == null || !hw1Var.isInBubbleMode());
                this.D1.F1(false, false, false);
                this.D1.Q1(true, false);
                this.D1.o2.setPadding(0, am.M(1.0f), am.M(20.0f), 0);
                f3 = 0.0f;
                this.D1.getSendButton().setAlpha(0.0f);
                this.D1.setViewParentForEmoji(this.C1);
                this.B1.addView(this.D1, b1f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                tl3Var3.addView(this.A1.getFadeView(), b1f.c(-1.0f, -1));
                tl3Var3.addView(this.A1, b1f.c(-1.0f, -1));
                if (z3() || this.G2 != null || this.H2 != null) {
                    D2(this.b4);
                    this.b4 = null;
                }
                this.D1.setDelegate(new jk3(this));
                kk3 kk3Var = new kk3(this, context2, this.resourceProvider);
                this.E1 = kk3Var;
                int M = am.M(52.0f);
                int M2 = am.M(38.0f);
                kk3Var.L = M;
                kk3Var.M = M2;
                kk3 kk3Var2 = this.E1;
                float M3 = am.M(7.0f);
                float M4 = am.M(f);
                kk3Var2.P = M3;
                kk3Var2.Q = M4;
                kk3 kk3Var3 = this.E1;
                kk3Var3.t0 = true;
                tl3Var3.addView(kk3Var3, b1f.e(ru7.u1, 50, 85));
                this.E1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.E1.setOnClickListener(new fj3(this, b));
                this.E1.setOnLongClickListener(new jj3(this, (byte) 0));
                this.E1.setVisibility(8);
                this.E1.setScaleX(0.2f);
                this.E1.setScaleY(0.2f);
                this.E1.setAlpha(0.0f);
                gp9.p(this.G1, am.M(12.0f));
                ol3Var = this.A0;
                if (ol3Var != null) {
                    rm0 b12 = r5.b(ol3Var, o2e.r(this.resourceProvider));
                    zr8.r(b12, am.M(18.0f), 6.666f);
                    this.A0.setPadding(0, am.M(7.0f), 0, am.M(7.0f));
                    this.A0.setBlurredBackground(b12);
                    this.A0.l(new kj3(this, (byte) 2), new kj3(this, b));
                    tl3Var3.addView(this.A0, b1f.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                nl3Var = this.Y;
                if (nl3Var != null) {
                    nl3Var.setupBlurredBackground(r5.b(nl3Var, o2e.n(this.resourceProvider)));
                }
                pk3 pk3Var = new pk3(this, context2, this, this.currentAccount, G3() ? 1 : 0);
                this.F0 = pk3Var;
                pk3Var.setActionBar(this.actionBar);
                this.F0.setMenuItemsOffset(!G3() ? am.M(68.0f) : am.O(16.66f));
                pk3 pk3Var2 = this.F0;
                pk3Var2.m0 = false;
                pk3Var2.setVisibility(8);
                this.N = false;
                this.M = false;
                this.L = false;
                if (this.n2 && this.T0 == 3) {
                    li7.s1(this.currentAccount).I1();
                }
                tl3Var3.addView(this.actionBar, b1f.c(-2.0f, -1));
                if (!this.n2) {
                    xn xnVar = new xn(context2);
                    this.G3 = xnVar;
                    tl3Var3.addView(xnVar, b1f.e(20, 20, 51));
                }
                nl3Var2 = this.Y;
                if (nl3Var2 != null) {
                    tl3Var3.addView(nl3Var2, b1f.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.y0 = tl3Var3.getChildCount();
                UndoView[] undoViewArr = this.z0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.X) {
                    this.actionBar.getTitlesContainer().setTranslationX(am.M(4.0f));
                    hxb.d(this.actionBar, jwb.Vl, getResourceProvider());
                }
                if (this.Y2 == 0 || this.a3 != 0) {
                    this.f0[0].a.setGlowColor(getThemedColor(i12));
                    hxb.b(this.actionBar, jwb.O8, getResourceProvider(), false);
                    hxb.a(this.actionBar, jwb.N8, getResourceProvider(), false);
                    this.actionBar.P(getThemedColor(jwb.Q8), false);
                    this.actionBar.P(getThemedColor(jwb.R8), true);
                }
                if (!this.n2 && this.T0 == 0) {
                    vb vbVar = new vb((byte) 12, context2, this);
                    this.L0 = vbVar;
                    vbVar.setForeground(new ColorDrawable(vo2.o(getThemedColor(i12), 100)));
                    this.L0.setFocusable(false);
                    this.L0.setImportantForAccessibility(2);
                    this.L0.setOnClickListener(new fj3(this, (byte) 6));
                    this.L0.setVisibility(8);
                    tl3Var3.addView(this.L0, b1f.c(-1.0f, -1));
                }
                this.h1.setColor(getThemedColor(i12));
                this.s3 = false;
                if (this.p2 == null) {
                    l5(true, false, false, false);
                    this.Y.r.setText(this.p2);
                    this.Y.r.setSelection(this.p2.length());
                } else if (this.q2 != null) {
                    l5(true, false, false, true);
                    this.Z.b(true);
                    this.Y.r.setText(this.q2);
                    this.Y.r.setSelection(this.q2.length());
                    this.q2 = null;
                    nl3 nl3Var4 = this.Y;
                    if (nl3Var4 != null) {
                        nl3Var4.setTranslationY(u3() + (-am.M(36.0f)));
                    }
                } else {
                    l5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                a aVar3 = this.actionBar;
                tl3 tl3Var4 = (tl3) this.fragmentView;
                Objects.requireNonNull(tl3Var4);
                aVar3.setDrawBlurBackground(new lv2(tl3Var4, (byte) 25));
                this.H3 = new sk3(this, context2, tl3Var3, context2);
                t5(true, false);
                this.H3.setOpenProgress(f3);
                tl3Var3.addView(this.F0, b1f.c(81.0f, -1));
                tl3Var3.addView(this.H3, b1f.c(-1.0f, -1));
                this.G0 = new bm3(context2);
                dm3Var = this.L1;
                if (dm3Var != null) {
                    tl3Var3.addView(dm3Var, b1f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.a3 != 0 && this.T0 != 3 && ve2.c(this.b3)) {
                    wo2 wo2Var = new wo2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) jh6.L0(2131751948));
                    spannableStringBuilder2.setSpan(wo2Var, 0, 1, 33);
                    l61 l61Var = new l61(context2, this.resourceProvider);
                    this.w0 = l61Var;
                    l61Var.f();
                    this.w0.setText(spannableStringBuilder2);
                    this.w0.setOnClickListener(new sg3(this, new ce[1], b10));
                    q02 q02Var = new q02(getContext());
                    this.x0 = q02Var;
                    q02Var.setupColorKey(jwb.a7);
                    this.x0.setFadeZoneBottom(am.M(f2) + am.n);
                    this.x0.setFadeHeightBottom(am.M(24.0f));
                    tl3Var3.addView(this.x0, b1f.g());
                    tl3Var3.addView(this.w0, b1f.f(48.0f, -1, 80, am.M(12.0f), 0, am.M(12.0f), am.M(12.0f) + am.n));
                }
                F5(false);
                w5(false);
                b3();
                Y2();
                a3();
                Z2();
                X2();
                R2();
                this.Y.setBlurredBackgroundVisibility(this.b.e);
                this.glassEngine.a = new gj3(this, (byte) 6);
                View view = this.fragmentView;
                gj3 gj3Var = new gj3(this, (byte) 7);
                WeakHashMap weakHashMap = qpc.a;
                ipc.i(view, gj3Var);
                return this.fragmentView;
            }
        } else {
            dm3 dm3Var2 = new dm3(context2);
            this.L1 = dm3Var2;
            byte b13 = 17;
            dm3Var2.setOnAnimatedHeightChangedListener(new kj3(this, b13));
            rm0 a5 = r5.a(this.L1);
            a5.q(o2e.n(this.resourceProvider));
            a5.r(am.M(7.0f));
            f2 = 72.0f;
            this.L1.setPadding(am.M(11.0f), am.M(21.0f), am.M(11.0f), am.M(21.0f));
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
            gk3 gk3Var = new gk3(this, context2, this, (byte) 0);
            this.H1 = gk3Var;
            this.I1.addView(gk3Var);
            gk3 gk3Var2 = new gk3(this, context2, this, (byte) 1);
            this.J1 = gk3Var2;
            this.K1.addView(gk3Var2);
            this.L1.setCallFragmentContextView(this.J1);
            zm3 zm3Var = new zm3(context2);
            this.O1 = zm3Var;
            zm3Var.setBackground(jwb.M0(false));
            r5();
            i81.e0(new bj3(this, (byte) 0));
            i81.n0(new ia2(this, b13));
            this.L1.addView(this.O1);
            if (this.a3 != 0) {
                jq2 jq2Var = new jq2(this.resourceProvider, context2, true);
                this.S1 = jq2Var;
                jq2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, jh6.L0(2131751854), null, false);
                this.S1.setUnreadMode(true);
                this.S1.setBackground(jwb.M0(false));
                this.S1.setOnClickListener(new fj3(this, b10));
                this.L1.addView(this.S1);
                L2(false);
            }
        }
        f3 = 0.0f;
        ol3Var = this.A0;
        if (ol3Var != null) {
        }
        nl3Var = this.Y;
        if (nl3Var != null) {
        }
        pk3 pk3Var3 = new pk3(this, context2, this, this.currentAccount, G3() ? 1 : 0);
        this.F0 = pk3Var3;
        pk3Var3.setActionBar(this.actionBar);
        this.F0.setMenuItemsOffset(!G3() ? am.M(68.0f) : am.O(16.66f));
        pk3 pk3Var22 = this.F0;
        pk3Var22.m0 = false;
        pk3Var22.setVisibility(8);
        this.N = false;
        this.M = false;
        this.L = false;
        if (this.n2) {
            li7.s1(this.currentAccount).I1();
        }
        tl3Var3.addView(this.actionBar, b1f.c(-2.0f, -1));
        if (!this.n2) {
        }
        nl3Var2 = this.Y;
        if (nl3Var2 != null) {
        }
        this.y0 = tl3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.z0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.X) {
        }
        if (this.Y2 == 0) {
        }
        this.f0[0].a.setGlowColor(getThemedColor(i12));
        hxb.b(this.actionBar, jwb.O8, getResourceProvider(), false);
        hxb.a(this.actionBar, jwb.N8, getResourceProvider(), false);
        this.actionBar.P(getThemedColor(jwb.Q8), false);
        this.actionBar.P(getThemedColor(jwb.R8), true);
        if (!this.n2) {
            vb vbVar2 = new vb((byte) 12, context2, this);
            this.L0 = vbVar2;
            vbVar2.setForeground(new ColorDrawable(vo2.o(getThemedColor(i12), 100)));
            this.L0.setFocusable(false);
            this.L0.setImportantForAccessibility(2);
            this.L0.setOnClickListener(new fj3(this, (byte) 6));
            this.L0.setVisibility(8);
            tl3Var3.addView(this.L0, b1f.c(-1.0f, -1));
        }
        this.h1.setColor(getThemedColor(i12));
        this.s3 = false;
        if (this.p2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        a aVar32 = this.actionBar;
        tl3 tl3Var42 = (tl3) this.fragmentView;
        Objects.requireNonNull(tl3Var42);
        aVar32.setDrawBlurBackground(new lv2(tl3Var42, (byte) 25));
        this.H3 = new sk3(this, context2, tl3Var3, context2);
        t5(true, false);
        this.H3.setOpenProgress(f3);
        tl3Var3.addView(this.F0, b1f.c(81.0f, -1));
        tl3Var3.addView(this.H3, b1f.c(-1.0f, -1));
        this.G0 = new bm3(context2);
        dm3Var = this.L1;
        if (dm3Var != null) {
        }
        if (this.a3 != 0) {
            wo2 wo2Var2 = new wo2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) jh6.L0(2131751948));
            spannableStringBuilder22.setSpan(wo2Var2, 0, 1, 33);
            l61 l61Var2 = new l61(context2, this.resourceProvider);
            this.w0 = l61Var2;
            l61Var2.f();
            this.w0.setText(spannableStringBuilder22);
            this.w0.setOnClickListener(new sg3(this, new ce[1], b10));
            q02 q02Var2 = new q02(getContext());
            this.x0 = q02Var2;
            q02Var2.setupColorKey(jwb.a7);
            this.x0.setFadeZoneBottom(am.M(f2) + am.n);
            this.x0.setFadeHeightBottom(am.M(24.0f));
            tl3Var3.addView(this.x0, b1f.g());
            tl3Var3.addView(this.w0, b1f.f(48.0f, -1, 80, am.M(12.0f), 0, am.M(12.0f), am.M(12.0f) + am.n));
        }
        F5(false);
        w5(false);
        b3();
        Y2();
        a3();
        Z2();
        X2();
        R2();
        this.Y.setBlurredBackgroundVisibility(this.b.e);
        this.glassEngine.a = new gj3(this, (byte) 6);
        View view2 = this.fragmentView;
        gj3 gj3Var2 = new gj3(this, (byte) 7);
        WeakHashMap weakHashMap2 = qpc.a;
        ipc.i(view2, gj3Var2);
        return this.fragmentView;
    }

    public final void d3() {
        if (this.L1 != null) {
            float U1 = am.U1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(U1);
            this.L1.setScaleY(U1);
            this.L1.setVisibility(0);
        }
    }

    public final /* synthetic */ void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = li7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new oo0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0132, code lost:
    
        if ((r25.size() + r11.h.size()) > 100) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v42 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d5(xh3 xh3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        byte b2;
        LinearLayout linearLayout;
        am3 am3Var;
        char c;
        long j3;
        qh7 qh7Var;
        boolean[] zArr;
        ?? r4;
        am3 am3Var2;
        long j4;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        int i2;
        int i3;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        final long j5;
        int i4;
        boolean z6;
        int i5;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
        ArrayList arrayList2;
        al3 al3Var;
        c8 c8Var;
        boolean z7;
        final am3 am3Var3 = this;
        int i6 = ru7.s;
        boolean Y = ve2.Y(xh3Var.g2);
        byte b3 = 0;
        if (!xh3Var.U()) {
            long dialogId = xh3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = xh3Var.getMessageId();
            if (!fi3.B(dialogId)) {
                if (fi3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (am3Var3.a3 == 0 || ((b = fr2.b(am3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat M0 = am3Var3.getMessagesController().M0(Long.valueOf(-dialogId));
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
                boolean z8 = am3Var3.a3 == j && am3Var3.getMessagesController().n4.R0.f && am3Var3.getMessagesController().N0 && am3Var3.getMessagesController().I0 != null && am3Var3.getMessagesController().I0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z8) {
                    LinearLayout linearLayout2 = new LinearLayout(am3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    al3 al3Var2 = new al3(am3Var3.getParentActivity(), b3);
                    LinearLayout linearLayout3 = new LinearLayout(am3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    al3Var2.addView(linearLayout3);
                    int size = am3Var3.getMessagesController().I0.size();
                    int i7 = 0;
                    c8 c8Var2 = null;
                    while (i7 < size) {
                        final qh7 qh7Var2 = (qh7) am3Var3.getMessagesController().I0.get(i7);
                        if (qh7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            final boolean a = qh7Var2.a(k5.a(am3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList y0 = mk4.y0(am3Var3, qh7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            c8 c8Var3 = new c8(2, null, am3Var3.getParentActivity(), false, false);
                            c8Var3.setChecked(a);
                            String str = qh7Var2.b;
                            TextPaint paint = c8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            al3 al3Var3 = al3Var2;
                            Spannable D5 = ca7.D5(ay3.m(str, paint.getFontMetricsInt(), false, null, 0), qh7Var2.c, c8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            c8Var3.setEmojiCacheType(qh7Var2.n ? 26 : 0);
                            i4 = size;
                            c8Var3.k(D5, 0, new yq4(am3Var3.getParentActivity(), R.drawable.msg_folders, qh7Var2.m));
                            c8Var3.getTextView().setEmojiColor(am3Var3.getThemedColor(jwb.Di));
                            c8Var3.setMinimumWidth(ru7.p2);
                            z6 = Y;
                            i5 = i7;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                            arrayList2 = arrayList4;
                            al3Var = al3Var3;
                            c8Var = c8Var3;
                            z7 = z8;
                            dialogId = j5;
                            c8Var.setOnClickListener(new View.OnClickListener() { // from class: tj3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    qh7 qh7Var3 = qh7Var2;
                                    LongSparseIntArray longSparseIntArray = qh7Var3.j;
                                    am3 am3Var4 = am3.this;
                                    boolean z9 = a;
                                    ArrayList arrayList6 = y0;
                                    long j7 = j5;
                                    if (z9) {
                                        qh7Var3.h.remove(Long.valueOf(j7));
                                        qh7Var3.i.add(Long.valueOf(j7));
                                        yi4.A0(qh7Var3, qh7Var3.g, qh7Var3.b, qh7Var3.c, qh7Var3.n, qh7Var3.m, qh7Var3.h, qh7Var3.i, longSparseIntArray, false, false, true, true, false, am3Var4, null);
                                        am3Var4.w3().k(j7, 21, Integer.valueOf(arrayList6.size()), qh7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                                qh7Var3.i.remove(arrayList6.get(i8));
                                            }
                                            qh7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            yi4.A0(qh7Var3, qh7Var3.g, qh7Var3.b, qh7Var3.c, qh7Var3.n, qh7Var3.m, qh7Var3.h, qh7Var3.i, longSparseIntArray, false, false, true, true, false, am3Var4, null);
                                            qh7Var3 = qh7Var3;
                                        }
                                        am3Var4.w3().k(j6, 20, Integer.valueOf(arrayList5.size()), qh7Var3, null, null);
                                    }
                                    am3Var4.A3(true);
                                    am3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(c8Var);
                            am3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            al3Var2 = al3Var;
                            Y = z6;
                            z8 = z7;
                            size = i4;
                            c8Var2 = c8Var;
                            i7 = i5 + 1;
                            arrayList3 = arrayList2;
                        }
                        arrayList2 = arrayList3;
                        i4 = size;
                        z6 = Y;
                        i5 = i7;
                        c8Var = c8Var2;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                        al3Var = al3Var2;
                        z7 = z8;
                        dialogId = j5;
                        am3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        al3Var2 = al3Var;
                        Y = z6;
                        z8 = z7;
                        size = i4;
                        c8Var2 = c8Var;
                        i7 = i5 + 1;
                        arrayList3 = arrayList2;
                    }
                    arrayList = arrayList3;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                    z = Y;
                    c8 c8Var4 = c8Var2;
                    al3 al3Var4 = al3Var2;
                    z2 = z8;
                    b2 = 26;
                    if (c8Var4 != null) {
                        c8Var4.o(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        linearLayout = linearLayout2;
                    } else {
                        l8 l8Var = new l8(jwb.H8, getResourceProvider(), getParentActivity());
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        c8 c8Var5 = new c8(getParentActivity(), true, false);
                        c8Var5.k(jh6.M0(2131753742, null), R.drawable.ic_ab_back, null);
                        c8Var5.setMinimumWidth(ru7.p2);
                        c8Var5.setOnClickListener(new jh3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr5, (byte) 1));
                        linearLayout2.addView(c8Var5);
                        linearLayout2.addView(l8Var, b1f.o(-1, 8));
                        linearLayout2.addView(al3Var4);
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        linearLayout = linearLayout2;
                    }
                } else {
                    arrayList = arrayList3;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                    z = Y;
                    z2 = z8;
                    b2 = 26;
                    linearLayout = null;
                }
                e[] eVarArr = new e[1];
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, z2 ? 3 : 2, getResourceProvider(), getParentActivity());
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0] = actionBarPopupWindow$ActionBarPopupWindowLayout;
                if (z2) {
                    int[] iArr = {actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout)};
                    c8 c8Var6 = new c8(getParentActivity(), true, false);
                    c8Var6.k(jh6.M0(2131750771, null), R.drawable.msg_addfolder, null);
                    c8Var6.setMinimumWidth(ru7.p2);
                    c8Var6.setOnClickListener(new sg3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new lv2(eVarArr, b2));
                }
                if (z) {
                    am3Var = this;
                    c = 0;
                } else {
                    c8 c8Var7 = new c8(getParentActivity(), !z2, false);
                    if (xh3Var.getHasUnread()) {
                        c8Var7.k(jh6.M0(2131748408, null), R.drawable.msg_markread, null);
                    } else {
                        c8Var7.k(jh6.M0(2131748407, null), R.drawable.msg_markunread, null);
                    }
                    c8Var7.setMinimumWidth(ru7.p2);
                    am3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    c8Var7.setOnClickListener(new wg(am3Var, xh3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) am3Var.getMessagesController().T.f(dialogId);
                int i8 = am3Var.f0[c].s;
                boolean z9 = (i8 == 7 || i8 == 8) && (!am3Var.actionBar.C() || am3Var.actionBar.D(null));
                if (z9) {
                    j3 = dialogId;
                    qh7Var = am3Var.getMessagesController().N[am3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    qh7Var = null;
                }
                if (am3Var.I3(dialog)) {
                    zArr = zArr2;
                    r4 = 0;
                } else {
                    ArrayList W0 = am3Var.getMessagesController().W0(am3Var.Y2);
                    int size2 = W0.size();
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    while (true) {
                        if (i9 >= size2) {
                            zArr = zArr2;
                            z5 = z9;
                            break;
                        }
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) W0.get(i9);
                        ArrayList arrayList5 = W0;
                        if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                            zArr = zArr2;
                            if (!am3Var.I3(dialog2)) {
                                z5 = z9;
                                if (!am3Var.getMessagesController().G2(dialog2.id, false)) {
                                    break;
                                }
                                i9++;
                                W0 = arrayList5;
                                zArr2 = zArr;
                                z9 = z5;
                            } else if (fi3.B(dialog2.id)) {
                                i11++;
                            } else {
                                i10++;
                            }
                        } else {
                            zArr = zArr2;
                        }
                        z5 = z9;
                        i9++;
                        W0 = arrayList5;
                        zArr2 = zArr;
                        z9 = z5;
                    }
                    if (dialog == null || am3Var.I3(dialog)) {
                        i = 0;
                        i2 = 0;
                        i3 = 0;
                    } else {
                        boolean B = fi3.B(j3);
                        int i12 = !B ? 1 : 0;
                        if (qh7Var == null || !qh7Var.h.contains(Long.valueOf(j3))) {
                            i3 = i12;
                            i2 = B ? 1 : 0;
                            i = 0;
                        } else {
                            i3 = i12;
                            i2 = B ? 1 : 0;
                            i = 1;
                        }
                    }
                    int f = (!z5 || qh7Var == null) ? (am3Var.Y2 == 0 && qh7Var == null) ? am3Var.getUserConfig().p() ? am3Var.getMessagesController().n4.i1.f() : am3Var.getMessagesController().n4.h1.f() : am3Var.getUserConfig().p() ? am3Var.getMessagesController().g3 : am3Var.getMessagesController().f3 : 100 - qh7Var.h.size();
                    boolean z10 = i2 + i11 <= f && (i3 + i10) - i <= f;
                    r4 = 0;
                    zArr[0] = z10;
                }
                if (zArr[r4]) {
                    c8 c8Var8 = new c8(am3Var.getParentActivity(), (z2 || !z) ? r4 : true, r4);
                    if (am3Var.I3(dialog)) {
                        c8Var8.k(jh6.M0(2131743418, null), R.drawable.msg_unpin, null);
                    } else {
                        c8Var8.k(jh6.M0(2131746903, null), R.drawable.msg_pin, null);
                    }
                    c8Var8.setMinimumWidth(ru7.p2);
                    long j7 = j3;
                    hp0 hp0Var = new hp0(am3Var, qh7Var, dialog, j7, (byte) 2);
                    am3Var2 = am3Var;
                    j4 = j7;
                    c8Var8.setOnClickListener(hp0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var8);
                } else {
                    am3Var2 = am3Var;
                    j4 = j3;
                }
                if (fi3.D(j4) && rjc.D(am3Var2.getMessagesController().X1(Long.valueOf(j4)))) {
                    z3 = true;
                    z4 = 0;
                } else {
                    c8 c8Var9 = new c8(am3Var2.getParentActivity(), false, false);
                    if (am3Var2.getMessagesController().p2(j4, 0L, null)) {
                        c8Var9.k(jh6.M0(2131743423, null), R.drawable.msg_unmute, null);
                    } else {
                        c8Var9.k(jh6.M0(2131748041, null), R.drawable.msg_mute, null);
                    }
                    c8Var9.setMinimumWidth(ru7.p2);
                    z3 = true;
                    c8Var9.setOnClickListener(new vz(am3Var2, j4, true ? 1 : 0));
                    z4 = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var9);
                }
                if (z) {
                    int i13 = z4;
                    if (am3Var2.p2 != null) {
                        am3Var2.getNotificationCenter().k(i6, new Object[i13]);
                    }
                    am3Var2.N4();
                    am3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    am3 am3Var4 = new am3(bundle2);
                    Point point = am.q;
                    if (point.x > point.y) {
                        eVarArr[0] = am3Var4;
                        am3Var2.presentFragmentAsPreview(am3Var4);
                        return false;
                    }
                    eVarArr[0] = am3Var4;
                    am3Var2.presentFragmentAsPreviewWithMenu(am3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                    return false;
                }
                c8 c8Var10 = new c8(am3Var2.getParentActivity(), z4, z3);
                c8Var10.setIconColor(am3Var2.getThemedColor(jwb.p7));
                int i14 = jwb.q7;
                c8Var10.setTextColor(am3Var2.getThemedColor(i14));
                c8Var10.i(0.12f, i14);
                c8Var10.k(jh6.M0(2131751557, null), R.drawable.msg_delete, null);
                c8Var10.setMinimumWidth(ru7.p2);
                c8Var10.setOnClickListener(new sg3(am3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var10);
                if (!am3Var2.getMessagesController().C(bundle, am3Var2, null, null)) {
                    return false;
                }
                if (am3Var2.p2 != null) {
                    am3Var2.getNotificationCenter().k(i6, new Object[0]);
                }
                am3Var2.N4();
                am3Var2.parentLayout.setHighlightActionButtons(true);
                hw1 hw1Var = new hw1(bundle);
                Point point2 = am.q;
                if (point2.x > point2.y) {
                    eVarArr[0] = hw1Var;
                    am3Var2.presentFragmentAsPreview(hw1Var);
                    return true;
                }
                eVarArr[0] = hw1Var;
                am3Var2.presentFragmentAsPreviewWithMenu(hw1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                hw1Var.ma = true;
                try {
                    hw1Var.p1.getAvatarImageView().performAccessibilityAction(64, null);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            }
        } else if (xh3Var.getCurrentDialogFolderId() == 1) {
            C4(xh3Var);
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x0597, code lost:
    
        if (ve2.S(r1.K0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // nu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        qh7 qh7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        v4a v4aVar;
        v4a v4aVar2;
        int i5;
        boolean z2;
        byte b = 3;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == ru7.r) {
            if (this.f0 == null || this.U1) {
                return;
            }
            int i9 = 0;
            while (true) {
                zl3[] zl3VarArr = this.f0;
                if (i9 >= zl3VarArr.length) {
                    break;
                }
                zl3 zl3Var = zl3VarArr[i9];
                boolean J4 = J4(zl3Var);
                if (this.B3 && J4) {
                    am.g3(new d13(this, zl3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    P4(zl3Var);
                }
                i9++;
            }
            ol3 ol3Var = this.A0;
            if (ol3Var != null && ol3Var.getVisibility() == 0) {
                this.A0.d();
            }
            G5(-1, true);
            this.B3 = false;
            return;
        }
        if (i == ru7.v5) {
            H5(0, true);
            zl3[] zl3VarArr2 = this.f0;
            if (zl3VarArr2 != null) {
                for (zl3 zl3Var2 : zl3VarArr2) {
                    if (zl3Var2.getVisibility() == 0 && J4(zl3Var2)) {
                        kj3 kj3Var = this.T3;
                        am.r(kj3Var);
                        am.g3(kj3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == ru7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a3 != chatFull.id) {
                return;
            }
            this.c3 = chatFull;
            L2(false);
            if (this.f0 == null || this.U1) {
                return;
            }
            while (true) {
                zl3[] zl3VarArr3 = this.f0;
                if (i6 >= zl3VarArr3.length) {
                    return;
                }
                P4(zl3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == ru7.f2) {
                ol3 ol3Var2 = this.A0;
                if (ol3Var2 == null || ol3Var2.getVisibility() != 0) {
                    return;
                }
                ol3 ol3Var3 = this.A0;
                int defaultTabId = ol3Var3.getDefaultTabId();
                bv bvVar = ol3Var3.G;
                ArrayList arrayList2 = ol3Var3.h;
                int i10 = ol3Var3.n0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                nj4 nj4Var = (nj4) arrayList2.get(i10);
                if (nj4Var.d == ol3Var3.K.n(nj4Var.a) || ol3Var3.K.n(nj4Var.a) < 0) {
                    return;
                }
                bvVar.m1();
                if (ol3Var3.o0.get(i10) != nj4Var.a(true) || ol3Var3.j0) {
                    ol3Var3.j0 = true;
                    ol3Var3.requestLayout();
                    bvVar.setItemAnimator(ol3Var3.u0);
                    t82 t82Var = ol3Var3.J;
                    if (t82Var != null) {
                        t82Var.f();
                    }
                    ol3Var3.N = 0;
                    nj4 e = ol3Var3.e();
                    if (e != null) {
                        e.b(jh6.M0(2131750766, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        ol3Var3.N = gp9.w(24.0f, ((nj4) arrayList2.get(i11)).a(true), ol3Var3.N);
                    }
                    return;
                }
                return;
            }
            if (i == ru7.e5) {
                H5(0, true);
                return;
            }
            if (i == ru7.d5) {
                H5(0, true);
                return;
            }
            if (i == ru7.n4) {
                if (this.f0 != null) {
                    int i12 = 0;
                    while (true) {
                        zl3[] zl3VarArr4 = this.f0;
                        if (i12 >= zl3VarArr4.length) {
                            break;
                        }
                        wl3 wl3Var = zl3VarArr4[i12].a;
                        if (wl3Var != null) {
                            for (int i13 = 0; i13 < wl3Var.getChildCount(); i13++) {
                                View childAt = wl3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                ol3 ol3Var4 = this.A0;
                if (ol3Var4 != null) {
                    ol3Var4.getTabsContainer().m1();
                    return;
                }
                return;
            }
            if (i == ru7.N4) {
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.s(true);
                    return;
                }
                return;
            }
            if (i == ru7.F4) {
                x5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                H5(num.intValue(), true);
                ol3 ol3Var5 = this.A0;
                if (ol3Var5 != null && ol3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = li7.w5;
                    if ((intValue & 256) != 0) {
                        this.A0.d();
                    }
                }
                if (this.a3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = li7.w5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.a3));
                        this.b3 = M0;
                        this.actionBar.setTitle(fi3.l(M0));
                        this.d3.g(this.b3, this.e3);
                    }
                }
                if (this.f0 != null) {
                    for (int i16 = 0; i16 < this.f0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = li7.w5;
                        if ((intValue3 & 4) != 0) {
                            this.f0[i16].d.P(true);
                        }
                    }
                }
                C5(djc.h(i2).f(), true);
                return;
            }
            int i18 = ru7.J2;
            boolean[] zArr = G4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == ru7.a0) {
                H5(0, true);
                return;
            }
            if (i == ru7.N) {
                if (this.f0 == null || this.U1) {
                    return;
                }
                gt4 gt4Var = this.u0;
                if (gt4Var != null) {
                    z2 = gt4Var.getProgressVisible();
                    this.u0.b.a(false, true);
                } else {
                    z2 = false;
                }
                for (zl3 zl3Var3 : this.f0) {
                    zl3Var3.d.e = false;
                }
                if (z2) {
                    U4(0.0f);
                    ValueAnimator valueAnimator = this.e0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.d0, 1.0f).setDuration(250L);
                    this.e0 = duration;
                    duration.setInterpolator(r63.f);
                    this.e0.addUpdateListener(new dj3(this, (byte) 0));
                    this.e0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    zl3[] zl3VarArr5 = this.f0;
                    if (i19 >= zl3VarArr5.length) {
                        break;
                    }
                    if (!zl3VarArr5[i19].a() || getMessagesController().D0() > 10) {
                        z4 = true;
                    } else {
                        this.f0[i19].d.f();
                    }
                    i19++;
                    z4 = z4;
                }
                if (z4) {
                    H5(0, true);
                    return;
                }
                return;
            }
            if (i != ru7.j0) {
                if (i == ru7.h0) {
                    H5(0, true);
                    return;
                }
                if (i == ru7.I || i == ru7.J || i == ru7.L) {
                    int i20 = li7.w5;
                    H5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == ru7.p0) {
                    U2();
                    return;
                }
                byte b2 = 15;
                if (i == ru7.R0) {
                    hl3 hl3Var = this.D0;
                    if (hl3Var == null || (v4aVar2 = hl3Var.e0) == null || (i5 = v4aVar2.i0) == 15) {
                        return;
                    }
                    int i21 = v4aVar2.t0;
                    zk7.a0(i21).a.b(new zt(i21, i5, (Object) new qn3(v4aVar2), (byte) 6));
                    return;
                }
                if (i == ru7.u0) {
                    int i22 = li7.w5;
                    H5(32768, true);
                    return;
                }
                if (i == ru7.U0) {
                    hl3 hl3Var2 = this.D0;
                    if (hl3Var2 == null || (v4aVar = hl3Var2.e0) == null) {
                        return;
                    }
                    v4aVar.f();
                    return;
                }
                if (i == ru7.V1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.f2 != connectionState) {
                        this.f2 = connectionState;
                        x5(true, false);
                        return;
                    }
                    return;
                }
                if (i == ru7.g5) {
                    x5(true, false);
                    hl3 hl3Var3 = this.D0;
                    if (hl3Var3 != null) {
                        int currentPosition = hl3Var3.getCurrentPosition();
                        ko0 ko0Var = hl3Var3.W;
                        B5(ko0Var != null && ko0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == ru7.L2) {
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
                        Runnable uj3Var = new uj3(this, chat, longValue, z5, user, z);
                        j3();
                        if (this.z0[0] == null) {
                            uj3Var.run();
                            return;
                        }
                        if (ve2.c0(chat)) {
                            uj3Var.run();
                            return;
                        }
                        UndoView w3 = w3();
                        if (w3 != null) {
                            w3.j(z5 ? 1 : 95, longValue, uj3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == ru7.f0) {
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
                if (i == ru7.P2) {
                    t5(true, true);
                    G5(-1, true);
                    return;
                }
                if (i == ru7.Q2) {
                    z3 = true;
                } else if (i != ru7.R2) {
                    if (i == ru7.S2) {
                        f5();
                        return;
                    }
                    if (i == ru7.u1) {
                        h5();
                        r5();
                        li7 messagesController = getMessagesController();
                        if (!messagesController.o5 && messagesController.F4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.x3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                nn6 nn6Var = new nn6();
                                kj3 kj3Var2 = new kj3(this, (byte) 14);
                                kj3 kj3Var3 = new kj3(this, b2);
                                boolean z6 = c == 2;
                                nn6Var.G = (byte) 3;
                                nn6Var.a = 12;
                                nn6Var.g0 = kj3Var2;
                                nn6Var.h0 = kj3Var3;
                                nn6Var.j0 = z6;
                                nn6Var.k0 = true;
                                presentFragment(nn6Var);
                                getMessagesController().o5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == ru7.M) {
                            gt4 gt4Var2 = this.u0;
                            if (gt4Var2 != null) {
                                gt4Var2.b.a(true, true);
                            }
                            zl3[] zl3VarArr6 = this.f0;
                            if (zl3VarArr6 != null) {
                                for (zl3 zl3Var4 : zl3VarArr6) {
                                    fk3 fk3Var = zl3Var4.d;
                                    fk3Var.R = false;
                                    fk3Var.e = true;
                                    fk3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == ru7.v) {
                            if (!this.s3 || this.D0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            hl3 hl3Var4 = this.D0;
                            HashMap hashMap = hl3Var4.C0;
                            SparseArray sparseArray = hl3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof kk4) {
                                    ((kk4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < hl3Var4.getChildCount(); i25++) {
                                if (hl3Var4.getChildAt(i25) instanceof kk4) {
                                    ((kk4) hl3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            hl3Var4.P0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                ck4 ck4Var = (ck4) arrayList4.get(i26);
                                ca7 ca7Var = (ca7) hashMap.get(ck4Var);
                                if (ca7Var != null) {
                                    long B0 = ca7.B0(ca7Var.k);
                                    if (B0 < 0) {
                                        i4 = (int) (-B0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (ca7Var.f1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(ck4Var);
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
                                hl3Var4.A0.a(hashMap.size(), true);
                                t7 t7Var = hl3Var4.F0;
                                if (t7Var != null) {
                                    t7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == ru7.Q4) {
                            if (this.f0 != null) {
                                while (true) {
                                    zl3[] zl3VarArr7 = this.f0;
                                    if (i7 >= zl3VarArr7.length) {
                                        break;
                                    }
                                    im3 im3Var = zl3VarArr7[i7].d.Q;
                                    if (im3Var != null) {
                                        im3Var.a.clear();
                                        im3Var.b.clear();
                                        im3Var.c.clear();
                                        im3Var.d.clear();
                                        am.r(im3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = e35.h1;
                            return;
                        }
                        if (i == ru7.Y5) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.a3 != longValue3 || booleanValue2) {
                                return;
                            }
                            iq5 iq5Var = this.parentLayout;
                            if (iq5Var == null || iq5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == ru7.X5) {
                            if (this.a3 == ((Long) objArr[0]).longValue()) {
                                L2(true);
                                return;
                            }
                            return;
                        }
                        if (i == ru7.X4) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                kb3 kb3Var = this.X3;
                                if (!booleanValue3) {
                                    if (kb3Var == null || kb3Var.getTag() == null) {
                                        return;
                                    }
                                    kb3 kb3Var2 = this.X3;
                                    kb3Var2.animate().setListener(null).cancel();
                                    kb3Var2.animate().setListener(new v5(this, kb3Var2, (byte) 19)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.X3.setTag(null);
                                    return;
                                }
                                if (kb3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    kb3 kb3Var3 = new kb3(context);
                                    LinearLayout j = gp9.j(context, 1);
                                    ca9 ca9Var = new ca9(context);
                                    ca9Var.f(R.raw.db_migration_placeholder, ru7.f2, ru7.f2, null);
                                    ca9Var.getAnimatedDrawable().G(1);
                                    ca9Var.d();
                                    j.addView(ca9Var, b1f.r(ru7.f2, ru7.f2, 1));
                                    TextView textView = new TextView(context);
                                    ku2.q(24.0f, 1, 2131747436, textView, null);
                                    int i30 = jwb.G6;
                                    hxb.X(textView, i30, null);
                                    textView.setGravity(1);
                                    TextView m = zr8.m(j, textView, b1f.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    m.setLineSpacing(am.M(2.0f), 1.0f);
                                    ku2.q(14.0f, 1, 2131747435, m, null);
                                    hxb.X(m, i30, null);
                                    m.setGravity(1);
                                    TextView m2 = zr8.m(j, m, b1f.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    ku2.q(14.0f, 1, 2131747434, m2, null);
                                    hxb.X(m2, i30, null);
                                    m2.setGravity(1);
                                    j.addView(m2, b1f.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    kb3Var3.addView(j, b1f.e(-1, -2, 16));
                                    hxb.h(jwb.d6, null, kb3Var3);
                                    kb3Var3.setOnTouchListener(new jb3());
                                    this.X3 = kb3Var3;
                                    kb3Var3.setAlpha(0.0f);
                                    ((tl3) this.fragmentView).addView(this.X3);
                                    this.X3.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.X3.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == ru7.f5) {
                            N2();
                            return;
                        }
                        if (i == ru7.r5) {
                            C5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == ru7.k5) {
                            C5(djc.h(i2).f(), true);
                            D5();
                            return;
                        }
                        if (i == ru7.y5) {
                            zArr[this.currentAccount] = false;
                            y4(getAccountInstance());
                            getMessagesController().j3(this.Y2);
                            return;
                        }
                        if (i == ru7.E5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                zl3[] zl3VarArr8 = this.f0;
                                if (i8 >= zl3VarArr8.length) {
                                    return;
                                }
                                zl3 zl3Var5 = zl3VarArr8[i8];
                                if (zl3Var5 != null && (((i3 = zl3Var5.s) == 7 || i3 == 8) && (qh7Var = getMessagesController().N[zl3Var5.s - 7]) != null && intValue5 == qh7Var.a)) {
                                    zl3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != ru7.R1) {
                                if (i == ru7.A5) {
                                    F5(this.W);
                                    H5(0, true);
                                    return;
                                }
                                if (i == ru7.c3) {
                                    D5();
                                    return;
                                }
                                if (i == ru7.g3) {
                                    r5();
                                    return;
                                }
                                if (i == ru7.l5) {
                                    r5();
                                    return;
                                }
                                if (i == ru7.B3 || i == ru7.D3) {
                                    r5();
                                    return;
                                } else if (i == ru7.T3) {
                                    r5();
                                    return;
                                } else {
                                    if (i == ru7.U3) {
                                        r5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i31 = 0;
                            while (true) {
                                zl3[] zl3VarArr9 = this.f0;
                                if (i31 >= zl3VarArr9.length) {
                                    return;
                                }
                                zl3 zl3Var6 = zl3VarArr9[i31];
                                if (zl3Var6.a != null) {
                                    int i32 = 0;
                                    while (true) {
                                        if (i32 < zl3Var6.a.getChildCount()) {
                                            View childAt2 = zl3Var6.a.getChildAt(i32);
                                            if (childAt2 instanceof xh3) {
                                                xh3 xh3Var = (xh3) childAt2;
                                                if (longValue4 == xh3Var.getDialogId()) {
                                                    xh3Var.x();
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
                O4(z3);
                G5(-1, true);
                return;
            }
            if (this.f0 == null) {
                return;
            }
            int i33 = 0;
            while (true) {
                zl3[] zl3VarArr10 = this.f0;
                if (i33 >= zl3VarArr10.length) {
                    int i34 = li7.w5;
                    H5(512, true);
                    return;
                }
                if (zl3VarArr10[i33].a() && am.R1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    yk7 yk7Var = this.r2;
                    if (booleanValue4) {
                        long j2 = yk7Var.a;
                        if (longValue5 == j2 && longValue6 == yk7Var.b) {
                            yk7Var.a = 0L;
                            yk7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j2;
                        }
                    } else {
                        yk7Var.a = longValue5;
                        yk7Var.b = longValue6;
                    }
                    this.f0[i33].d.s = longValue5;
                }
                i33++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof fy0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public boolean e3() {
        return this.T0 == 10;
    }

    public final void e4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            b6d.a(getParentActivity(), new qd(this, tL_attachMenuBot, launchActivity, (byte) 14), null);
        } else {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        }
    }

    public final void e5(boolean z) {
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
        t7 t7Var = this.n0;
        if (z) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setSelected(false);
            Drawable background = this.n0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.n0, (Property<t7, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.V3.playTogether(arrayList);
        this.V3.addListener(new yk3(this, z, b));
        this.V3.start();
    }

    public final void f3() {
        if (!am.R1()) {
            this.X1 = true;
            return;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.s(true);
        }
        TLObject tLObject = this.Z1;
        if (tLObject != null) {
            hl3 hl3Var = this.D0;
            if (hl3Var != null) {
                hl3Var.e0.Q(this.Y1, tLObject);
            }
            this.Z1 = null;
        }
    }

    public final /* synthetic */ void f4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        fy0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void f5() {
        if (this.B0 || !getMessagesController().N0 || !getMessagesController().p3 || this.A0 == null || !getMessagesController().T0().isEmpty() || this.isPaused || !getUserConfig().Q || this.inPreviewMode) {
            return;
        }
        SharedPreferences e1 = li7.e1();
        if (e1.getBoolean("filterhint", false)) {
            return;
        }
        e1.edit().putBoolean("filterhint", true).apply();
        am.g3(new aj3(this, (byte) 2), 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        uz5 uz5Var = this.M0;
        if (uz5Var != null) {
            uz5Var.v();
        }
    }

    public final void g3() {
        a aVar = this.actionBar;
        if (aVar == null || !aVar.o0) {
            return;
        }
        aVar.s(true);
        this.s3 = false;
        t5(true, true);
    }

    public final /* synthetic */ void g4(float f, ValueAnimator valueAnimator) {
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
        a3();
        S2();
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0295  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g5() {
        int i;
        int i2;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2;
        LaunchActivity launchActivity;
        int i3;
        byte b;
        float f;
        byte b2;
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        ej3 ej3Var;
        fg3 fg3Var;
        ewb ewbVar;
        int i4;
        int intValue;
        Integer num;
        int i5;
        uz5 K = uz5.K(this, this.l0);
        int i6 = jwb.A8;
        K.V(getThemedColor(i6), getThemedColor(i6));
        byte b3 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b4 = 1;
        byte b5 = 0;
        if (this.a3 != 0) {
            if (ve2.N(this.b3)) {
                K.b(R.drawable.msg_customize, jh6.M0(2131751872, null), new aj3(this, b3), false);
                K.k();
            }
            K.h(new aj3(this, (byte) 11), jh6.M0(2131751871, null), this.b3.collapsed_in_dialogs);
            K.h(new aj3(this, (byte) 12), jh6.M0(2131751870, null), !this.b3.collapsed_in_dialogs);
            K.c0();
            K.a0(-am.M(64.0f));
            return;
        }
        if (G3()) {
            K.b(R.drawable.msg_customize, jh6.M0(2131754128, null), new aj3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, jh6.M0(2131749006, null), new aj3(this, (byte) 14), false);
            K.c0();
            K.a0(-am.M(64.0f));
            return;
        }
        ewb ewbVar2 = this.resourceProvider;
        if (ewbVar2 != null ? ewbVar2.b() : jwb.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743872;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743871;
        }
        K.b(i, jh6.M0(i2, null), new aj3(this, (byte) 15), false);
        K.k();
        byte b6 = 16;
        K.b(R.drawable.msg_contacts, jh6.M0(2131751739, null), new aj3(this, b6), false);
        K.b(R.drawable.msg_calls, jh6.M0(2131752571, null), new aj3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, jh6.M0(2131748000, null), new aj3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, jh6.M0(2131745557, null), new aj3(this, (byte) 19), false);
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        if (getMessagesController().n4.w0.f) {
            K.b(R.drawable.ic_gram, jh6.M0(2131742764, null), new aj3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = rx6.d0(djc.t0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i7 = 0;
                while (i7 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i7);
                    i7++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        ej3 ej3Var2 = new ej3(this, tL_attachMenuBot2, launchActivity2, b5);
                        fg3 fg3Var2 = new fg3(this, tL_attachMenuBot2, b4);
                        ewb ewbVar3 = K.d;
                        if (K.e != null) {
                            int i8 = jwb.F8;
                            b = b6;
                            int i9 = jwb.E8;
                            f = f2;
                            c8 c8Var = new c8(0, K.d, K.e, false, false);
                            c8Var.setPadding(am.M(18.0f), b5, am.M(18.0f), b5);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = btb.b(str);
                            }
                            Pattern pattern = rx6.U1;
                            ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList4 = tL_attachMenuBot2.icons;
                            int size2 = arrayList4.size();
                            arrayList2 = arrayList3;
                            int i10 = 0;
                            while (true) {
                                if (i10 >= size2) {
                                    launchActivity = launchActivity2;
                                    tL_attachMenuBotIcon = null;
                                    break;
                                }
                                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = arrayList4.get(i10);
                                int i11 = i10 + 1;
                                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon3 = tL_attachMenuBotIcon2;
                                launchActivity = launchActivity2;
                                if (tL_attachMenuBotIcon3.name.equals("android_side_menu_static")) {
                                    tL_attachMenuBotIcon = tL_attachMenuBotIcon3;
                                    break;
                                } else {
                                    i10 = i11;
                                    launchActivity2 = launchActivity;
                                }
                            }
                            if (tL_attachMenuBotIcon != null) {
                                i3 = size;
                                pob f3 = ur3.f(tL_attachMenuBotIcon.icon, jwb.c7, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.D0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : jwb.w0(i8, ewbVar3), PorterDuff.Mode.SRC_IN);
                                }
                                vs5 b7 = vs5.b(tL_attachMenuBotIcon.icon);
                                i4 = i8;
                                fg3Var = fg3Var2;
                                ewbVar = ewbVar3;
                                ej3Var = ej3Var2;
                                c8Var.l(charSequence, b7, "24_24", f3, tL_attachMenuBot2);
                                lf0 lf0Var = c8Var.h;
                                if (lf0Var != null) {
                                    lf0Var.setLayoutParams(b1f.e(24, 24, (jh6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                i3 = size;
                                ej3Var = ej3Var2;
                                fg3Var = fg3Var2;
                                ewbVar = ewbVar3;
                                i4 = i8;
                                c8Var.k(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.C0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.D0 == null) {
                                c8Var.c(i9, i4);
                                Integer num4 = K.D0;
                                c8Var.setIconColorImage(num4 == null ? num4.intValue() : jwb.w0(i4, ewbVar));
                                num = K.E0;
                                if (num == null) {
                                    c8Var.setSelectorColor(num.intValue());
                                } else {
                                    c8Var.i(0.12f, i9);
                                }
                                b2 = 1;
                                c8Var.setOnClickListener(new gx5(K, ej3Var, b2));
                                c8Var.setOnLongClickListener(new v0(K, fg3Var, (byte) 4));
                                i5 = K.j0;
                                if (i5 <= 0) {
                                    c8Var.setMinimumWidth(am.M(i5));
                                    K.r(c8Var, b1f.o(K.j0, -2));
                                } else {
                                    K.r(c8Var, b1f.o(-1, -2));
                                }
                                b4 = b2;
                                b6 = b;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                size = i3;
                                f2 = f;
                                b5 = 0;
                            } else {
                                intValue = jwb.w0(i9, ewbVar);
                            }
                            Integer num5 = K.D0;
                            c8Var.d(intValue, num5 != null ? num5.intValue() : jwb.w0(i4, ewbVar));
                            Integer num42 = K.D0;
                            c8Var.setIconColorImage(num42 == null ? num42.intValue() : jwb.w0(i4, ewbVar));
                            num = K.E0;
                            if (num == null) {
                            }
                            b2 = 1;
                            c8Var.setOnClickListener(new gx5(K, ej3Var, b2));
                            c8Var.setOnLongClickListener(new v0(K, fg3Var, (byte) 4));
                            i5 = K.j0;
                            if (i5 <= 0) {
                            }
                            b4 = b2;
                            b6 = b;
                            arrayList3 = arrayList2;
                            launchActivity2 = launchActivity;
                            size = i3;
                            f2 = f;
                            b5 = 0;
                        }
                    }
                    arrayList2 = arrayList3;
                    launchActivity = launchActivity2;
                    i3 = size;
                    b = b6;
                    f = f2;
                    b2 = b4;
                    b4 = b2;
                    b6 = b;
                    arrayList3 = arrayList2;
                    launchActivity2 = launchActivity;
                    size = i3;
                    f2 = f;
                    b5 = 0;
                }
            }
        }
        float f4 = f2;
        if (getMessagesController().w()) {
            K.b(R.drawable.msg_settings_old, jh6.M0(2131745145, null), new aj3(this, (byte) 10), false);
        }
        c8 c8Var2 = this.p0;
        if (c8Var2 != null) {
            hxb.X(c8Var2.b, jwb.Pi, getResourceProvider());
            this.p0.setOnClickListener(new sg3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().n3 && !uma.u1.isEmpty())) {
                K.k();
                K.c(this.p0);
            }
        }
        K.c0();
        K.a0(-am.M(f4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dq5 getBackButtonState() {
        return (G3() || this.H3.f) ? dq5.a : dq5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d4, 1.0f);
            this.g4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? ru7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.d4, 1.0f);
        this.g4 = ofFloat2;
        ofFloat2.addUpdateListener(new dj3(this, (byte) 1));
        this.g4.setInterpolator(r63.g);
        this.g4.setDuration(i);
        this.g4.start();
        return this.g4;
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
        t7 t7Var = this.n0;
        if (t7Var != null) {
            arrayList.add(new jxb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.t8));
        }
        int i2 = this.Y2;
        hl3 hl3Var = this.D0;
        if (i2 == 0) {
            if (hl3Var != null) {
                arrayList.add(new jxb(hl3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
            }
            arrayList.add(new jxb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{jwb.s1}, (ixb) null, !this.X ? jwb.A8 : jwb.Vl));
            arrayList.add(new jxb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.C8));
            arrayList.add(new jxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.D8));
        } else {
            if (hl3Var != null) {
                arrayList.add(new jxb(hl3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
            }
            arrayList.add(new jxb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{jwb.s1}, (ixb) null, !this.X ? jwb.P8 : jwb.Vl));
            arrayList.add(new jxb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Q8));
            arrayList.add(new jxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.R8));
        }
        arrayList.add(new jxb(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.x8));
        NumberTextView numberTextView = this.j1;
        int i3 = jwb.y8;
        arrayList.add(new jxb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i3));
        if (this.A0 != null) {
            a aVar = this.actionBar;
            if (aVar == null || !aVar.C()) {
                arrayList.add(new jxb(this.A0, 0, new Class[]{rj4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (ixb) null, jwb.K8));
                arrayList.add(new jxb(this.A0.getTabsContainer(), 262148, new Class[]{pj4.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.I8));
                arrayList.add(new jxb(this.A0.getTabsContainer(), 262148, new Class[]{pj4.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.J8));
                arrayList.add(new jxb(this.A0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.L8));
            } else {
                arrayList.add(new jxb(this.A0, 0, new Class[]{rj4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (ixb) null, jwb.vi));
                arrayList.add(new jxb(this.A0.getTabsContainer(), 262148, new Class[]{pj4.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ui));
                arrayList.add(new jxb(this.A0.getTabsContainer(), 262148, new Class[]{pj4.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ti));
            }
        }
        byte b = 6;
        arrayList.addAll(f8f.a(new b20(this, b), jwb.w8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                hl3 hl3Var2 = this.D0;
                if (hl3Var2 != null) {
                    view = hl3Var2.b0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new jxb(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.i6));
                        arrayList.add(new jxb(view2, 0, new Class[]{og6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ixb) null, jwb.h6));
                        int i5 = ab5.h;
                        arrayList.add(new jxb(view2, 4, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.o6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                zl3[] zl3VarArr = this.f0;
                if (zl3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < zl3VarArr.length ? zl3VarArr[i4].a : null;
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
                zl3[] zl3VarArr2 = this.f0;
                if (i6 >= zl3VarArr2.length) {
                    break;
                }
                if (this.Y2 == 0) {
                    wl3 wl3Var = zl3VarArr2[i6].a;
                    int i7 = jwb.d6;
                    arrayList.add(new jxb(wl3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i7));
                    i = i7;
                } else {
                    wl3 wl3Var2 = zl3VarArr2[i6].a;
                    int i8 = jwb.d6;
                    arrayList.add(new jxb(wl3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i8));
                    i = i8;
                }
                boolean z = uma.a;
                int i9 = jwb.q6;
                arrayList.add(new jxb(this.f0[i6].a, 0, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, i9));
                arrayList.add(new jxb(this.f0[i6].a, 0, new Class[]{btb.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, i9));
                arrayList.add(new jxb(this.f0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h6));
                this.f0[i6].d.getClass();
                arrayList.add(new jxb((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.z0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new jxb(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.uj));
            i10++;
        }
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.i5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.j5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.k5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.m5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.n5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.o5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.q7));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.p5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.q5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.r5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.s5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.J5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.p7));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.t5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.u5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.v5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.w5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.x5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.y5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.z5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.D5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.E5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.H5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.I5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.A5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.B5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.C5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.F5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.K5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.M5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.N5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.O5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.P5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Q5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.R5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.S5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.U5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.V5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.xj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.yj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Cj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Dj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ej));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Fj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Gj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Hj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ij));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Jj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Kj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Lj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Mj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ih));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Jh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Kh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Lh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Mh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Nh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Oh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ph));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Qh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Rh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Sh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Th));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Uh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Xh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Yh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Zh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Vh));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Wh));
        dl4 dl4Var = this.c0;
        if (dl4Var != null) {
            arrayList.addAll(dl4Var.getThemeDescriptions());
            this.c0.updateColors();
        }
        xs3 xs3Var = this.i0;
        if (xs3Var != null) {
            xs3Var.updateColors();
            this.i0.invalidate();
        }
        hl3 hl3Var3 = this.D0;
        if (hl3Var3 != null) {
            p4a p4aVar = hl3Var3.c0;
            SparseArray sparseArray = hl3Var3.h;
            k3a k3aVar = hl3Var3.b0;
            for (int i11 = 0; i11 < k3aVar.getChildCount(); i11++) {
                View childAt = k3aVar.getChildAt(i11);
                if ((childAt instanceof b39) || (childAt instanceof xh3) || (childAt instanceof jk5)) {
                    arrayList.add(new jxb(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
                }
            }
            for (int i12 = 0; i12 < hl3Var3.getChildCount(); i12++) {
                if (hl3Var3.getChildAt(i12) instanceof kk4) {
                    arrayList.addAll(((kk4) hl3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof kk4) {
                    arrayList.addAll(((kk4) view3).getThemeDescriptions());
                }
            }
            kk4 kk4Var = hl3Var3.P0;
            if (kk4Var != null) {
                arrayList.addAll(kk4Var.getThemeDescriptions());
            }
            arrayList.add(new jxb(p4aVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G6));
            arrayList.add(new jxb(p4aVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.y6));
            arrayList.addAll(f8f.a(new b20(hl3Var3, (byte) 17), jwb.y8));
        }
        zm3 zm3Var = this.O1;
        byte b2 = 18;
        if (zm3Var != null) {
            arrayList.addAll(f8f.a(new b20(new kf3(zm3Var, (byte) 4), b2), jwb.d6, jwb.G6, jwb.y6));
        }
        chc chcVar = this.P1;
        if (chcVar != null) {
            arrayList.addAll(f8f.a(new b20(new kf3(chcVar, (byte) 5), b2), jwb.d6, jwb.G6, jwb.y6, jwb.I6, jwb.q7));
        }
        n9 n9Var = this.N1;
        if (n9Var != null) {
            arrayList.addAll(f8f.a(new b20(new kf3(n9Var, b), b2), jwb.d6, jwb.G6, jwb.y6, jwb.I6, jwb.q7));
        }
        return arrayList;
    }

    public final void h3(String str) {
        if (this.actionBar.d(str)) {
            return;
        }
        s6 u = this.actionBar.u(str);
        boolean z = this.X;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new oe0(true));
            hxb.s(this.i1, jwb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = jwb.z8;
            hxb.R(imageView2, jwb.f0(getThemedColor(i), 1, -1), null, hxb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new fj3(this, b));
            u.addView(this.i1, b1f.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(u.getContext());
        this.j1 = numberTextView;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(am.o());
        this.j1.setTextColor(getThemedColor(jwb.y8));
        u.addView(this.j1, b1f.m(1.0f, 0, -1, this.X ? 18 : 72, 0, 0));
        this.j1.setOnTouchListener(new y52((byte) 3));
        this.m1 = u.f(100, R.drawable.msg_pin, am.M(48.0f));
        this.n1 = u.f(ru7.o1, R.drawable.msg_mute, am.M(48.0f));
        this.o1 = u.f(ru7.r1, R.drawable.msg_archive, am.M(48.0f));
        this.l1 = u.g(ru7.m1, R.drawable.msg_delete, am.M(48.0f), jh6.M0(2131751557, null));
        t7 g = u.g(0, R.drawable.ic_ab_other, am.M(48.0f), jh6.M0(2131754834, null));
        u.addView(new View(getParentActivity()), b1f.o(5, -1));
        this.s1 = g.e(ru7.p1, R.drawable.msg_archive, jh6.M0(2131754157, null));
        this.p1 = g.e(ru7.s1, R.drawable.msg_pin, jh6.M0(2131751412, null));
        this.q1 = g.e(ru7.t1, R.drawable.msg_addfolder, jh6.M0(2131750771, null));
        this.r1 = g.e(ru7.u1, R.drawable.msg_removefolder, jh6.M0(2131750669, null));
        this.u1 = g.e(101, R.drawable.msg_markread, jh6.M0(2131748408, null));
        this.t1 = g.e(ru7.n1, R.drawable.msg_clear, jh6.M0(2131752048, null));
        this.v1 = g.e(ru7.q1, R.drawable.msg_block, jh6.M0(2131753678, null));
        this.n1.setOnLongClickListener(new jj3(this, b2));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(g);
        q5(false);
    }

    public final /* synthetic */ void h4() {
        presentFragment(new PrivacySettingsActivity());
        am.i3(this.parentLayout, "newChatsRow");
    }

    public final void h5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().x3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = jh6.M0(2131749049, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = am.V2(jh6.M0(2131749050, null));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    alertDialog$Builder.j(jh6.M0(2131749280, null), new gj3(this, (byte) 5));
                    showDialog(ceVar, new cj3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    public final void i3() {
        hl3 hl3Var = this.D0;
        if ((hl3Var != null && hl3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        hl3 hl3Var2 = new hl3(this, getParentActivity(), this, this.p2 != null ? 2 : !this.n2 ? 1 : 0, this.T0, this.Y2, this.a3, new a55(this));
        this.D0 = hl3Var2;
        this.glassEngine.c(hl3Var2);
        ((tl3) this.fragmentView).addView(this.D0, this.C0);
        hl3 hl3Var3 = this.D0;
        hl3Var3.e0.V = new jl3(this);
        hl3Var3.l0.setOnItemClickListener(new gj3(this, b3));
        this.D0.q0.setOnItemClickListener(new gj3(this, b));
        this.D0.x0.setOnItemClickListener(new hj3(this, b3));
        this.D0.q0.setOnItemLongClickListener(new gj3(this, b2));
        this.D0.b0.setOnItemClickListener(new gj3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new ck3(this));
        this.D0.setFilteredSearchViewDelegate(new gj3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.w4);
    }

    public final void i4() {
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
    public final void i5(long j, View view) {
        ArrayList o3;
        int i;
        TLRPC.EncryptedChat a1;
        ValueAnimator valueAnimator;
        int i2;
        zl3[] zl3VarArr;
        float max;
        ol3 ol3Var;
        oe0 oe0Var;
        A2(j, view);
        boolean C = this.actionBar.C();
        ArrayList arrayList = this.K2;
        boolean z = true;
        char c = 1;
        if (!C) {
            if (this.s3) {
                h3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof o77)) {
                    this.actionBar.setBackButtonDrawable(new oe0(false));
                }
            } else {
                h3(null);
            }
            am.w1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(jwb.d6));
            this.actionBar.V(null, null);
            int i3 = this.f0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.C() && !this.actionBar.D(null))) {
                o3 = getMessagesController().W0(this.Y2);
            } else if (L3(this.f0[0])) {
                qh7 s3 = s3(this.f0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && s3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (fi3.B(j2) && (a1 = getMessagesController().a1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = a1.user_id;
                        }
                        if (s3.b(getAccountInstance(), j2, dialog, false)) {
                            i++;
                        }
                    }
                }
                if (i > 1) {
                    if (this.f0 != null) {
                        int i5 = 0;
                        while (true) {
                            zl3[] zl3VarArr2 = this.f0;
                            if (i5 >= zl3VarArr2.length) {
                                break;
                            }
                            zl3VarArr2[i5].d.I = true;
                            i5++;
                        }
                    }
                    int i6 = li7.w5;
                    H5(131072, true);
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
                        am.y(view2);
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
                    zl3VarArr = this.f0;
                    if (i2 < zl3VarArr.length) {
                        break;
                    }
                    zl3 zl3Var = zl3VarArr[i2];
                    if (zl3Var != null) {
                        zl3Var.a.N0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, am.M((!this.L ? 81 : 0) + 48) + this.O);
                if (max != 0.0f) {
                    this.Q = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.x3.addUpdateListener(new oj3(this, max, (byte) 0));
                this.x3.addListener(new bl3(this, max, c == true ? 1 : 0));
                this.x3.setInterpolator(r63.f);
                this.x3.setDuration(200L);
                this.x3.start();
                ol3Var = this.A0;
                if (ol3Var != null) {
                    ol3Var.c(jwb.vi, jwb.ui, jwb.ti, jwb.wi, jwb.w8);
                }
                oe0Var = this.g1;
                if (oe0Var != null) {
                    oe0Var.c(true, 1.0f);
                }
                z = false;
            } else {
                o3 = o3(this.currentAccount, this.f0[0].s, this.Y2, this.U1);
            }
            int size2 = o3.size();
            i = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(i8);
                if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
                    if (!I3(dialog2)) {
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
                zl3VarArr = this.f0;
                if (i2 < zl3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, am.M((!this.L ? 81 : 0) + 48) + this.O);
            if (max != 0.0f) {
            }
            this.x3.addUpdateListener(new oj3(this, max, (byte) 0));
            this.x3.addListener(new bl3(this, max, c == true ? 1 : 0));
            this.x3.setInterpolator(r63.f);
            this.x3.setDuration(200L);
            this.x3.start();
            ol3Var = this.A0;
            if (ol3Var != null) {
            }
            oe0Var = this.g1;
            if (oe0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            A3(true);
            return;
        }
        q5(false);
        this.j1.a(arrayList.size(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        sk3 sk3Var;
        return (this.l2 || (sk3Var = this.H3) == null || sk3Var.getFragment() == null) ? vo2.h(getThemedColor(jwb.d6)) > 0.699999988079071d : this.H3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ap6
    public final v45 j() {
        return this.s4;
    }

    public final void j3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new cl3(this, parentActivity);
            FrameLayout.LayoutParams d = b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
            tl3 tl3Var = (tl3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.y0 + 1;
            this.y0 = i2;
            tl3Var.addView(undoView, i2, d);
        }
    }

    public final void j4() {
        PasskeysActivity.g0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void j5(long j, View view) {
        int i = -this.N3;
        this.N3 = i;
        am.D3(i, view, null);
        gy0.E.a();
        String r = j >= 0 ? rjc.r(li7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
        (getMessagesController().N3() ? m41.b0(this).Q(R.raw.star_premium_2, 36, am.V2(jh6.a0(null, null, 2131743334, r))) : m41.b0(this).K(R.raw.star_premium_2, am.V2(jh6.a0(null, null, 2131743334, r)), jh6.M0(2131743333, null), new kj3(this, (byte) 3))).j();
    }

    public final void k3(final long j, final long j2, boolean z, final z7c z7cVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (K2(j)) {
            int i = this.T0;
            byte b = 1;
            if (i == 11 || i == 12 || i == 13) {
                if (fi3.D(j)) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (!X1.mutual_contact) {
                        UndoView w3 = w3();
                        if (w3 != null) {
                            w3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    user = X1;
                    chat = null;
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(-j));
                    if (!ve2.N(M03) || !ve2.w(1, M03)) {
                        UndoView w32 = w3();
                        if (w32 != null) {
                            w32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    chat = M03;
                    user = null;
                }
                ce ceVar = new ce(3, null, getParentActivity());
                TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
                tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new xj3(this, ceVar, user, chat, j, tL_messages_checkHistoryImportPeer));
                try {
                    ceVar.r(300L);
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
                    arrayList.add(yk7.a(j, j2));
                    if (this.E2.t(this, arrayList, null, false, this.L2, this.M2, this.N2, z7cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                }
                Runnable sg2Var = new sg2((Object) this, j, (Object) new v40((Object) this, j, j2, (Object) z7cVar, (byte) 2), (byte) 21);
                if (j < 0) {
                    n5(getMessagesController().M0(Long.valueOf(-j)), sg2Var, null);
                    return;
                }
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.I));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = jh6.a0(null, null, 2131754059, rjc.k(X12, true), rjc.k(X13, true));
                ce ceVar2 = alertDialog$Builder.a;
                ceVar2.S = a0;
                ceVar2.U = TextUtils.concat(am.V2(jh6.a0(null, null, 2131754060, rjc.k(X12, true), rjc.k(X13, true))));
                alertDialog$Builder.j(jh6.a0("Send", null, 2131745290, new Object[0]), new lv2(sg2Var, (byte) 23));
                alertDialog$Builder.g(jh6.a0("Cancel", null, 2131752564, new Object[0]), new sma(b));
                showDialog(ceVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (fi3.B(j)) {
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (X14 == null) {
                        return;
                    }
                    M0 = jh6.M0(2131745246, null);
                    b0 = jh6.b0(this.h2, rjc.r(X14));
                    M02 = jh6.M0(2131745290, null);
                } else if (!fi3.D(j)) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                    if (M04 == null) {
                        return;
                    }
                    String str = M04.title;
                    if (j2 != 0 && (f = getMessagesController().j4.f(M04.id, j2)) != null) {
                        str = ((Object) str) + " " + f.title;
                    }
                    if (this.j2 != null) {
                        M0 = jh6.M0(2131754359, null);
                        b0 = jh6.b0(this.j2, str);
                        M02 = jh6.M0(2131754479, null);
                    } else {
                        M0 = jh6.M0(2131745246, null);
                        b0 = jh6.b0(this.i2, str);
                        M02 = jh6.M0(2131745290, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = jh6.M0(2131745246, null);
                    b0 = jh6.b0(this.i2, jh6.M0(2131745557, null));
                    M02 = jh6.M0(2131745290, null);
                } else {
                    TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                    if (X15 == null || this.h2 == null) {
                        return;
                    }
                    M0 = jh6.M0(2131745246, null);
                    b0 = jh6.b0(this.h2, rjc.r(X15));
                    M02 = jh6.M0(2131745290, null);
                }
                ce ceVar3 = alertDialog$Builder2.a;
                ceVar3.S = M0;
                ceVar3.U = am.V2(b0);
                alertDialog$Builder2.j(M02, new ud() { // from class: yj3
                    @Override // ud
                    public final void p(ce ceVar4, int i2) {
                        am3.this.k3(j, j2, false, z7cVar);
                    }
                });
                alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                if (showDialog(ceVar3) == null) {
                    ceVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void k4() {
        li7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
        r5();
    }

    public final void k5(boolean z) {
        if (this.f0 == null || this.O3 == z) {
            return;
        }
        this.O3 = z;
        int i = 0;
        while (true) {
            zl3[] zl3VarArr = this.f0;
            if (i >= zl3VarArr.length) {
                return;
            }
            if (z) {
                zl3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.f0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.f0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void l3(Canvas canvas, int i) {
        iq5 iq5Var;
        if (this.parentLayout == null || this.actionBar == null) {
            return;
        }
        float max = Math.max(this.e.e, t3());
        float f = 1.0f;
        float f2 = 1.0f - this.z1;
        float f3 = max * f2 * f2;
        if (f3 != 0.0f) {
            if (-1 >= i) {
                f = 0.0f;
                i = -1;
            }
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (iq5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) iq5Var).n(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void l4() {
        li7.s1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
        r5();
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
    public final void l5(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        hl3 hl3Var;
        boolean z6;
        brc brcVar;
        TLRPC.Chat chat;
        sk3 sk3Var;
        hl3 hl3Var2;
        hl3 hl3Var3;
        float f;
        pk3 pk3Var;
        hl3 hl3Var4;
        boolean z7 = z3;
        this.b.a(z, z7);
        byte b = 0;
        if (z) {
            i3();
        } else {
            B5(false);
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
                    hl3Var = this.D0;
                    if (hl3Var != null) {
                        hl3Var.R0 = z5;
                    }
                    z6 = z5 || this.L;
                    this.u3 = z6;
                    if (z6) {
                        this.v3 = true;
                    }
                    brcVar = this.b0;
                    if (brcVar != null && hl3Var != null && !z5 && this.a3 == 0) {
                        brc k = hl3Var.k(-2, false);
                        this.b0 = k;
                        this.a0.addView(k, 0, b1f.e(-1, -1, ru7.D1));
                    } else if (this.a0 != null && z5 && this.a3 == 0) {
                        am.E2(brcVar);
                        this.b0 = null;
                    }
                    if (this.D0 != null) {
                        c3(false);
                        this.D0.setKeyboardHeight(((tl3) this.fragmentView).getKeyboardHeight());
                        hl3 hl3Var5 = this.D0;
                        hl3Var5.D0.clear();
                        hl3Var5.K();
                    }
                    chat = this.b3;
                    if (chat == null) {
                        bl4 bl4Var = new bl4(R.drawable.search_users_filled, 4, fi3.t(chat));
                        bl4Var.f = this.b3;
                        B2(bl4Var);
                    } else if (this.Y2 != 0 && ((sk3Var = this.H3) == null || !sk3Var.c())) {
                        B2(new bl4(R.drawable.chats_archive, 2131754135, null, 7));
                    }
                }
            }
            z5 = false;
            hl3Var = this.D0;
            if (hl3Var != null) {
            }
            if (z5) {
            }
            this.u3 = z6;
            if (z6) {
            }
            brcVar = this.b0;
            if (brcVar != null) {
            }
            if (this.a0 != null) {
                am.E2(brcVar);
                this.b0 = null;
            }
            if (this.D0 != null) {
            }
            chat = this.b3;
            if (chat == null) {
            }
        } else {
            t5(false, z7);
        }
        if (z7 && (hl3Var4 = this.D0) != null && hl3Var4.e0.M()) {
            am.j3(getParentActivity(), this.classGuid);
        } else {
            am.Y2(getParentActivity(), this.classGuid);
        }
        if (!z && (pk3Var = this.F0) != null && this.H0) {
            pk3Var.setVisibility(0);
        }
        Object[] objArr = uma.o() == 0 || !ae6.e(32768);
        if (z7) {
            if (z) {
                hl3 hl3Var6 = this.D0;
                if (hl3Var6 != null) {
                    hl3Var6.setVisibility(0);
                    hl3 hl3Var7 = this.D0;
                    hl3Var7.setPosition(0);
                    if (hl3Var7.e0.b() > 0) {
                        hl3Var7.f0.g1(0, 0);
                    }
                    pa6 pa6Var = hl3Var7.k0;
                    if (pa6Var != null) {
                        pa6Var.g1(0, 0);
                    }
                    pa6 pa6Var2 = hl3Var7.p0;
                    if (pa6Var2 != null) {
                        pa6Var2.g1(0, 0);
                    }
                    pa6 pa6Var3 = hl3Var7.w0;
                    if (pa6Var3 != null) {
                        pa6Var3.g1(0, 0);
                    }
                    hl3Var7.h.clear();
                }
                u5(true, null, null, false, false);
                brc brcVar2 = this.b0;
                if (brcVar2 != null) {
                    brcVar2.c(false, false);
                }
            } else {
                this.f0[0].a.setVisibility(0);
                this.f0[0].setVisibility(0);
            }
            V4(true, true);
            this.f0[0].a.setVerticalScrollBarEnabled(false);
            hl3 hl3Var8 = this.D0;
            if (hl3Var8 != null) {
                hxb.h(jwb.d6, getResourceProvider(), hl3Var8);
            }
            this.y1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            zl3 zl3Var = this.f0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(zl3Var, (Property<zl3, Float>) property, z ? 0.0f : 1.0f));
            zl3[] zl3VarArr = this.f0;
            if (objArr == true) {
                zl3VarArr[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(zl3VarArr[0], (Property<zl3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.f0[0], (Property<zl3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            sk3 sk3Var2 = this.H3;
            if (sk3Var2 != null) {
                sk3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.H3, (Property<sk3, Float>) property, z ? 0.0f : 1.0f));
            }
            hl3 hl3Var9 = this.D0;
            if (hl3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(hl3Var9, (Property<hl3, Float>) property, z ? 1.0f : 0.0f));
                if (this.L) {
                    float M = am.M(81.0f) + this.O + am.M(48.0f);
                    hl3 hl3Var10 = this.D0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(hl3Var10, this.J3, f, M));
                }
                hl3 hl3Var11 = this.D0;
                if (objArr == true) {
                    hl3Var11.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(hl3Var11, (Property<hl3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.D0, (Property<hl3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.h0 != null) {
                x5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new dj3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.y1.playTogether(arrayList2);
            this.y1.setDuration(z ? 200L : 180L);
            this.y1.setInterpolator(r63.g);
            if (!z) {
                this.y1.setStartDelay(20L);
            }
            this.y1.addListener(new yk3(this, z, b));
            this.r3.d();
            this.y1.start();
        } else {
            V4(false, true);
            zl3[] zl3VarArr2 = this.f0;
            if (z) {
                zl3VarArr2[0].a.h1();
            } else {
                wl3 wl3Var = zl3VarArr2[0].a;
                if (wl3Var.h1) {
                    wl3Var.h1 = false;
                    wl3Var.P0(false);
                }
            }
            this.f0[0].setAlpha(z ? 0.0f : 1.0f);
            zl3[] zl3VarArr3 = this.f0;
            if (objArr == true) {
                zl3VarArr3[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                zl3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.f0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            hl3 hl3Var12 = this.D0;
            if (hl3Var12 != null) {
                hl3Var12.setAlpha(z ? 1.0f : 0.0f);
                hl3 hl3Var13 = this.D0;
                if (objArr == true) {
                    hl3Var13.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    hl3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.D0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.D0.setVisibility(z ? 0 : 8);
            }
            nl3 nl3Var = this.Y;
            if (nl3Var != null) {
                nl3Var.setTranslationY(u3() + (z ? -am.M(36.0f) : 0));
            }
            if (this.F0 != null) {
                if (!this.H0 || isInPreviewMode() || z) {
                    this.F0.setVisibility(8);
                } else {
                    this.F0.setVisibility(0);
                }
            }
            Y4(z ? 1.0f : 0.0f);
            this.fragmentView.invalidate();
        }
        int i2 = this.y;
        if (i2 >= 0 && (hl3Var3 = this.D0) != null) {
            hl3Var3.setPosition(hl3Var3.M(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (hl3Var2 = this.D0) != null) {
            hl3Var2.setPosition((hl3Var2.t0 ? 1 : 0) + 5);
            B5(true);
        }
        b3();
        r5();
    }

    public final void m3(long j, boolean z) {
        if (this.f0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            zl3[] zl3VarArr = this.f0;
            if (i >= zl3VarArr.length) {
                return;
            }
            int childCount = zl3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.f0[i].a.getChildAt(i2);
                    if (childAt instanceof xh3) {
                        xh3 xh3Var = (xh3) childAt;
                        if (xh3Var.getDialogId() == j) {
                            xh3Var.c0(z, true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void m4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        li7.s1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        r5();
    }

    public final void m5() {
        int i;
        int i2;
        if (this.N0 != null || uma.w) {
            return;
        }
        if (!this.L || this.F0.g()) {
            u8a[] u8aVarArr = new u8a[1];
            TLRPC.User f = djc.h(djc.t0).f();
            kua titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.F3.f();
                Drawable drawable = this.F3.f[0];
                Rect rect = am.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - am.M(16.0f);
                i = am.M(4.0f) + (rect.centerX() - am.M(16.0f));
                xn xnVar = this.G3;
                if (xnVar != null) {
                    xnVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            tk3 tk3Var = new tk3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), u8aVarArr);
            if (f != null && fi3.g(f.emoji_status) > 0) {
                tk3Var.setExpireDateHint(fi3.g(f.emoji_status));
            }
            Long l = this.D3;
            if (l != null) {
                tk3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.F3.f[0];
                tk3Var.setSelected(drawable2 instanceof pm ? Long.valueOf(((pm) drawable2).h()) : null);
            }
            tk3Var.setSaveState(1);
            tk3Var.y(this.F3, titleTextView);
            uk3 uk3Var = new uk3(this, tk3Var);
            this.N0 = uk3Var;
            u8aVarArr[0] = uk3Var;
            uk3Var.showAsDropDown(this.actionBar, am.M(16.0f), i2, 48);
            u8aVarArr[0].a();
        }
    }

    public final /* synthetic */ void n4() {
        li7.s1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        r5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0069, code lost:
    
        if (r13.H.bot_admin_rights != null) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [am3, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        boolean V = ve2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = jh6.a0(null, null, 2131754059, chat.title, rjc.k(X1, true));
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = a02;
        SpannableStringBuilder V2 = am.V2(jh6.a0(null, null, 2131754060, chat.title, rjc.k(X1, true)));
        Boolean bool = this.H.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().z2(chat, X1)) {
            charSequence = r10;
        }
        if (this.H.bot_admin_rights == null) {
            a0 = jh6.a0(null, null, 2131754062, rjc.k(X1, true), chat.title);
        } else {
            String k = rjc.k(X1, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.H.bot_admin_rights;
            int i = vj9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                xz6.q(1, V ? jh6.M0(2131751283, null) : jh6.M0(2131751282, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                xz6.q(1, jh6.M0(2131751271, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                xz6.q(1, jh6.M0(2131751278, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                xz6.q(1, jh6.M0(V ? 2131751280 : 2131751275, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                xz6.q(1, jh6.M0(2131751287, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                xz6.q(1, jh6.M0(2131751289, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                xz6.q(1, jh6.M0(2131751272, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                xz6.q(1, jh6.M0(2131751290, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                xz6.q(1, jh6.M0(2131751262, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                xz6.q(1, jh6.M0(2131744477, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                xz6.q(1, jh6.M0(2131748419, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((wj9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((wj9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = jh6.a0(null, null, 2131754061, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", am.V2(a0));
        ceVar.U = TextUtils.concat(V2, charSequence);
        alertDialog$Builder.j(jh6.a0("Send", null, 2131745290, new Object[0]), new ne(runnable, (byte) 7));
        alertDialog$Builder.g(jh6.a0("Cancel", null, 2131752564, new Object[0]), new ne(runnable2, (byte) 8));
        showDialog(ceVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:288:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0216 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList o3(int i, int i2, int i3, boolean z) {
        boolean z2;
        long j;
        ArrayList arrayList;
        if (z && (arrayList = this.T1) != null) {
            return arrayList;
        }
        li7 s1 = li7.s1(k5.a(i).a);
        vn6 vn6Var = s1.T;
        ArrayList arrayList2 = s1.K;
        ArrayList arrayList3 = s1.J;
        ArrayList arrayList4 = s1.I;
        ArrayList arrayList5 = s1.H;
        ArrayList arrayList6 = s1.M;
        ArrayList arrayList7 = s1.G;
        if (i2 == 0) {
            return (i3 == 0 && F3()) ? s1.s4 : s1.W0(i3);
        }
        if (i2 == 10 || i2 == 13) {
            return s1.F;
        }
        if (i2 == 2) {
            ArrayList arrayList8 = new ArrayList(arrayList4.size() + arrayList5.size() + arrayList7.size() + 2);
            if (arrayList5.size() > 0 && this.A2) {
                arrayList8.add(new vl3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.x2) {
                arrayList8.add(new vl3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.A2 && ve2.U(i, -dialog.id)) || (this.x2 && (ve2.m0(i, -dialog.id) || !ve2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new vl3(2));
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
            qh7 qh7Var = s1.N[i2 != 7 ? 1 : 0];
            return qh7Var == null ? s1.W0(i3) : this.T0 == 3 ? qh7Var.l : qh7Var.k;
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
                    if (B4(getMessagesController().X1(Long.valueOf(dialog2.id)))) {
                        arrayList9.add(dialog2);
                    }
                }
                for (TLRPC.User user : concurrentHashMap.values()) {
                    if (user != null && !vn6Var.d(user.id) && B4(user)) {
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
                        if (A4(getMessagesController().M0(Long.valueOf(-dialog3.id)), X1)) {
                            arrayList9.add(dialog3);
                        }
                    }
                    for (TLRPC.Chat chat : concurrentHashMap2.values()) {
                        if (chat != null && !vn6Var.d(-chat.id) && A4(chat, X1)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (ve2.T(chat)) {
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
                if (X12 != null && !rjc.z(X12)) {
                    if (!r9) {
                        if (X12.bot) {
                            if (this.C2) {
                                if (rjc.D(X12)) {
                                }
                            }
                        } else if (this.B2) {
                            if (rjc.D(X12)) {
                            }
                        }
                        this.Z3.add(dialog4);
                    } else if (!rjc.C(X12.id) && !li7.K2(X12)) {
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
                if (M0 != null && !ve2.V(M0)) {
                    if (r9) {
                        if (ve2.n0(M0)) {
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
                if (M02 != null && !ve2.V(M02)) {
                    if (r9) {
                        if (ve2.n0(M02)) {
                            this.Z3.add(dialog6);
                        }
                    } else if (s1.x(dialog6)) {
                        if (this.z2) {
                            if (!ve2.n0(M02)) {
                                this.Z3.add(dialog6);
                            }
                        }
                        if (this.y2 && ve2.n0(M02)) {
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
        li7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.Z3;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.v4);
        }
        return this.Z3;
    }

    public final void o4(xk0 xk0Var) {
        ArrayList arrayList = xk0Var.c;
        if (arrayList.size() != 1) {
            d25.a1(false, xk0Var);
            return;
        }
        a35 a35Var = new a35(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        a35Var.V0(true);
        showDialog(a35Var);
    }

    public final void o5(boolean z) {
        zl3[] zl3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            zl3VarArr = this.f0;
            if (i2 >= zl3VarArr.length) {
                break;
            }
            zl3VarArr[i2].a.G0();
            i2++;
        }
        char c = (!z || zl3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = zl3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().T0().size()) {
            return;
        }
        qh7 qh7Var = (qh7) getMessagesController().T0().get(this.f0[c].h);
        boolean d = qh7Var.d();
        zl3[] zl3VarArr2 = this.f0;
        if (d) {
            zl3 zl3Var = zl3VarArr2[c];
            zl3Var.s = this.T0;
            wl3 wl3Var = zl3Var.a;
            int i4 = wl3.D3;
            wl3Var.K1();
        } else {
            if (zl3VarArr2[c ^ 1].s == 7) {
                zl3VarArr2[c].s = 8;
            } else {
                zl3VarArr2[c].s = 7;
            }
            zl3VarArr2[c].a.setScrollEnabled(true);
            li7 messagesController = getMessagesController();
            char c2 = this.f0[c].s == 8 ? (char) 1 : (char) 0;
            qh7[] qh7VarArr = messagesController.N;
            qh7 qh7Var2 = qh7VarArr[c2];
            if (qh7Var2 != qh7Var) {
                qh7VarArr[c2] = qh7Var;
                int i5 = c2 ^ 1;
                if (qh7VarArr[i5] == qh7Var) {
                    qh7VarArr[i5] = null;
                }
                if (qh7VarArr[c2] != null) {
                    messagesController.i5(null);
                } else if (qh7Var2 != null) {
                    qh7Var2.k.clear();
                    qh7Var2.l.clear();
                }
            }
        }
        zl3[] zl3VarArr3 = this.f0;
        if (zl3VarArr3.length > 1) {
            zl3VarArr3[1].F = qh7Var.p;
        }
        zl3 zl3Var2 = zl3VarArr3[c];
        fk3 fk3Var = zl3Var2.d;
        fk3Var.h = zl3Var2.s;
        fk3Var.f();
        zl3 zl3Var3 = this.f0[c];
        bk3 bk3Var = zl3Var3.c;
        if (zl3Var3.s == 0 && y3() && this.f0[c].w == 2) {
            i = 1;
        }
        bk3Var.g1(i, (int) this.O);
        M2(this.f0[c]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
                return false;
            }
        } else if (!this.H3.c() || !this.H3.getFragment().onBackPressed(z)) {
            uz5 uz5Var = this.M0;
            if (uz5Var == null) {
                ol3 ol3Var = this.A0;
                if (ol3Var == null || !ol3Var.n) {
                    a aVar = this.actionBar;
                    if (aVar == null || !aVar.C()) {
                        if (!this.b.f) {
                            ol3 ol3Var2 = this.A0;
                            if (ol3Var2 != null && ol3Var2.getVisibility() == 0 && !this.j3) {
                                ol3 ol3Var3 = this.A0;
                                if (!ol3Var3.Q && !this.o3) {
                                    ArrayList arrayList = ol3Var3.h;
                                    if (!arrayList.isEmpty() && ol3Var3.M != ((nj4) arrayList.get(0)).a) {
                                        if (z) {
                                            ol3 ol3Var4 = this.A0;
                                            ArrayList arrayList2 = ol3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                ol3Var4.i((nj4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            ik3 ik3Var = this.D1;
                            if (ik3Var == null || !ik3Var.T0()) {
                                pk3 pk3Var = this.F0;
                                if (pk3Var.P != 0 || pk3Var.T.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                pk3Var.h.C0(0);
                                return false;
                            }
                            if (z) {
                                this.D1.M0(true);
                            }
                        } else if (z) {
                            this.Y.r.getText().clear();
                            this.Z.b(false);
                            this.Y.r.clearFocus();
                            return false;
                        }
                    } else if (z) {
                        hl3 hl3Var = this.D0;
                        if (hl3Var != null && hl3Var.getVisibility() == 0) {
                            this.D0.Q(false);
                        }
                        A3(true);
                        return false;
                    }
                } else if (z) {
                    ol3Var.setIsEditing(false);
                    e5(false);
                    return false;
                }
            } else if (z) {
                uz5Var.v();
                this.M0 = null;
                return false;
            }
        } else if (z) {
            this.H3.a();
            hl3 hl3Var2 = this.D0;
            if (hl3Var2 != null) {
                hl3Var2.R();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        vb vbVar;
        ol3 ol3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.s(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                hl3 hl3Var = this.D0;
                if (hl3Var != null) {
                    hl3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
            AnimatorSet animatorSet = this.y1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.L && (ol3Var = this.A0) != null && ol3Var.getVisibility() == 0 && this.r.f) {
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
        if (!isInPreviewMode() && (vbVar = this.L0) != null && vbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        X2();
        this.s0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        xl5 xl5Var;
        super.onBecomeFullyVisible();
        if (G3()) {
            SharedPreferences e1 = li7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = o3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                li7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                c5();
            }
        }
        if (this.s0 && !this.t0 && (xl5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            xl5Var.w();
        }
        am.g3(new kj3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        uz5 uz5Var = this.M0;
        if (uz5Var != null) {
            uz5Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        ce ceVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (ceVar = this.V1) != null && dialog == ceVar && getParentActivity() != null) {
            C2(false);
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
            this.W1 = li7.f1().getBoolean("askAboutContacts", true);
            uma.t();
        }
        ru7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new k7d(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.c(ru7.n4);
            if (!this.n2) {
                this.L3.c(ru7.N4);
                this.L3.c(ru7.F4);
                this.L3.b(ru7.S2);
                this.L3.b(ru7.f2);
            }
            k7d k7dVar = this.L3;
            k7dVar.b(ru7.r);
            k7dVar.b(ru7.P2);
            k7dVar.b(ru7.Q2);
            k7dVar.b(ru7.R2);
            k7dVar.b(2);
            k7dVar.b(ru7.a0);
            k7dVar.b(ru7.N);
            k7dVar.b(ru7.J2);
            k7dVar.b(ru7.j0);
            k7dVar.b(ru7.h0);
            k7dVar.b(ru7.I);
            k7dVar.b(ru7.J);
            k7dVar.b(ru7.L);
            k7dVar.b(ru7.R0);
            k7dVar.b(ru7.u0);
            k7dVar.b(ru7.v5);
            k7dVar.b(ru7.U0);
            k7dVar.b(ru7.V1);
            k7dVar.b(ru7.g5);
            k7dVar.b(ru7.L2);
            k7dVar.b(ru7.f0);
            k7dVar.b(ru7.u1);
            k7dVar.b(ru7.d5);
            k7dVar.b(ru7.e5);
            k7dVar.b(ru7.M);
            k7dVar.b(ru7.r5);
            k7dVar.b(ru7.k5);
            this.L3.c(ru7.p0);
        }
        k7d k7dVar2 = this.L3;
        k7dVar2.b(ru7.v);
        k7dVar2.b(ru7.X4);
        k7dVar2.b(ru7.f5);
        k7dVar2.b(ru7.V);
        k7dVar2.b(ru7.Q4);
        k7dVar2.b(ru7.y5);
        k7dVar2.b(ru7.A5);
        k7dVar2.b(ru7.c3);
        k7dVar2.b(ru7.g3);
        k7dVar2.b(ru7.l5);
        k7dVar2.b(ru7.B3);
        k7dVar2.b(ru7.D3);
        k7dVar2.b(ru7.X5);
        k7dVar2.b(ru7.Y5);
        k7dVar2.b(ru7.T3);
        k7dVar2.b(ru7.U3);
        if (this.T0 == 0) {
            this.L3.b(ru7.E5);
            this.L3.b(ru7.R1);
        }
        y4(getAccountInstance());
        meb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new pdb(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            kb3 kb3Var = this.X3;
            if (kb3Var.getParent() != null) {
                ((ViewGroup) kb3Var.getParent()).removeView(kb3Var);
            }
            this.X3 = null;
        }
        if (G3()) {
            meb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().S3) {
            b1a F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().e3(0, this.a3, true);
        }
        zk0 a = zk0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = o21.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new sf(a, (byte) 3));
            }
        }
        this.o4 = this.X ? am.M(72.0f) : 0;
        this.p4 = this.X ? am.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        am.r(this.T3);
        am.r(this.Q3);
        this.P3.Q();
        super.onFragmentDestroy();
        k7d k7dVar = this.L3;
        if (k7dVar != null) {
            k7dVar.a();
            this.L3 = null;
        }
        ik3 ik3Var = this.D1;
        if (ik3Var != null) {
            ik3Var.f1();
        }
        oma omaVar = this.I2;
        if (omaVar != null) {
            omaVar.j();
        }
        fg3 fg3Var = this.J2;
        if (fg3Var != null) {
            am.r(fg3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = e35.h1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            ik3 ik3Var = this.D1;
            int i = 0;
            if (ik3Var == null || !ik3Var.T0()) {
                while (true) {
                    zl3[] zl3VarArr = this.f0;
                    if (i >= zl3VarArr.length) {
                        break;
                    }
                    zl3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(f);
                    e41 e41Var = this.q3;
                    if (e41Var != null) {
                        e41Var.l();
                    }
                }
                hl3 hl3Var = this.D0;
                if (hl3Var != null) {
                    hl3Var.setTranslationY(this.K0 + this.J0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                zl3[] zl3VarArr2 = this.f0;
                if (i >= zl3VarArr2.length) {
                    break;
                }
                zl3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(0.0f);
                e41 e41Var2 = this.q3;
                if (e41Var2 != null) {
                    e41Var2.l();
                }
            }
            hl3 hl3Var2 = this.D0;
            if (hl3Var2 != null) {
                hl3Var2.setTranslationY(this.J0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        am.r(this.Q3);
        this.P3.Q();
        e41 e41Var = this.T;
        if (e41Var != null) {
            e41Var.b();
            this.T = null;
        }
        sk3 sk3Var = this.H3;
        if (sk3Var != null) {
            sk3Var.r = true;
            zk3 zk3Var = sk3Var.a;
            if (zk3Var != null) {
                zk3Var.onPause();
            }
        }
        uz5 uz5Var = this.M0;
        if (uz5Var != null) {
            uz5Var.v();
        }
        ik3 ik3Var = this.D1;
        if (ik3Var != null) {
            ik3Var.h1();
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
            zl3[] zl3VarArr = this.f0;
            if (i >= zl3VarArr.length) {
                return;
            }
            zl3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        jc0 jc0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (jc0Var = FilesMigrationService.e) == null) {
                    return;
                }
                jc0Var.y0();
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
                            pw7.n(this.currentAccount).Y();
                            break;
                        } else {
                            aw7.y0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            us5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            am.f3(new kj3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = li7.f1().edit();
                            this.W1 = false;
                            edit.putBoolean("askAboutContacts", false).commit();
                            break;
                        }
                }
            }
        }
        if (this.B0) {
            this.B0 = false;
            f5();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        am3 am3Var;
        zl3 zl3Var;
        fk3 fk3Var;
        v4a v4aVar;
        vb vbVar;
        super.onResume();
        x4();
        pk3 pk3Var = this.F0;
        if (pk3Var != null) {
            ArrayList arrayList = pk3Var.y;
            meb mebVar = pk3Var.s;
            mebVar.k(mebVar.g);
            mebVar.k(mebVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = mebVar.x(((vi3) arrayList.get(i)).c);
                if (x != null) {
                    mebVar.Z(x);
                }
            }
        }
        sk3 sk3Var = this.H3;
        if (sk3Var != null) {
            sk3Var.r = false;
            zk3 zk3Var = sk3Var.a;
            if (zk3Var != null) {
                zk3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).v() && (vbVar = this.L0) != null && vbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                zl3[] zl3VarArr = this.f0;
                if (i2 >= zl3VarArr.length) {
                    break;
                }
                zl3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().i5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    zl3[] zl3VarArr2 = this.f0;
                    if (i3 >= zl3VarArr2.length) {
                        break;
                    }
                    zl3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        G5(-1, false);
        ik3 ik3Var = this.D1;
        if (ik3Var != null) {
            ik3Var.i1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        hl3 hl3Var = this.D0;
        if (hl3Var != null && (v4aVar = hl3Var.e0) != null) {
            v4aVar.f();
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
                boolean z3 = (i4 <= 28 || o21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                am3Var = this;
                ax2 ax2Var = new ax2(am3Var, z4, z2, z3, parentActivity);
                if (am3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                am.g3(ax2Var, j);
            } else {
                am3Var = this;
            }
        } else {
            am3Var = this;
            if (!am3Var.n2 && am3Var.Y2 == 0 && am3Var.a3 == 0 && ncf.b() && !ncf.a()) {
                if (am3Var.getParentActivity() == null) {
                    return;
                }
                if (!li7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(am3Var.getParentActivity());
                    int i5 = jwb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, am3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, am3Var.getResourceProvider());
                    String M0 = jh6.M0(2131746956, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.U = M0;
                    alertDialog$Builder.j(jh6.M0(2131746958, null), new gj3(am3Var, b));
                    alertDialog$Builder.g(jh6.M0(2131751731, null), new kc3((byte) 17));
                    am3Var.showDialog(ceVar);
                }
            } else if (am3Var.Y2 == 0 && am3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (am3Var.getParentActivity() == null) {
                    return;
                }
                if (!li7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(am3Var.getParentActivity());
                    int i6 = jwb.L5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, am3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, am3Var.getResourceProvider());
                    String M02 = jh6.M0(2131746972, null);
                    ce ceVar2 = alertDialog$Builder2.a;
                    ceVar2.U = M02;
                    alertDialog$Builder2.j(jh6.M0(2131746958, null), new gj3(am3Var, b2));
                    alertDialog$Builder2.g(jh6.M0(2131751731, null), new kc3((byte) 18));
                    am3Var.showDialog(ceVar2);
                }
            }
        }
        am3Var.f5();
        if (am3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                zl3[] zl3VarArr3 = am3Var.f0;
                if (i7 >= zl3VarArr3.length) {
                    break;
                }
                zl3 zl3Var2 = zl3VarArr3[i7];
                if (zl3Var2.s == 0 && zl3Var2.w == 2 && zl3Var2.c.K0() == 0 && am3Var.y3()) {
                    am3Var.f0[i7].c.g1(1, (int) am3Var.O);
                }
                zl3[] zl3VarArr4 = am3Var.f0;
                if (i7 == 0) {
                    zl3VarArr4[i7].d.getClass();
                } else {
                    zl3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        am3Var.h5();
        am3Var.setBulletinDelegate(new cz(am3Var, b2));
        if (am3Var.s3) {
            am.Y2(am3Var.getParentActivity(), am3Var.classGuid);
        }
        am3Var.H5(0, false);
        am3Var.x5(false, true);
        am3Var.F5(false);
        am3Var.N2();
        am3Var.X2();
        if (am3Var.A0 == null || (zl3Var = am3Var.f0[0]) == null || (fk3Var = zl3Var.d) == null) {
            return;
        }
        int i8 = fk3Var.h;
        if (i8 == 7 || i8 == 8) {
            qh7 qh7Var = am3Var.getMessagesController().N[i8 != 7 ? (char) 1 : (char) 0];
            if (qh7Var != null) {
                am3Var.A0.k(qh7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (uma.o() <= 0) {
            boolean z2 = o21.a;
        } else if (this.f4 && this.g4 == null) {
            a5(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(jwb.d6));
            H2();
            s5();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        vb vbVar;
        am3 am3Var;
        sk3 sk3Var = this.H3;
        if (sk3Var == null || !sk3Var.c()) {
            if (z && (vbVar = this.L0) != null && vbVar.getVisibility() == 0) {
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
        if (!z && (am3Var = this.Z2) != null) {
            am3Var.removeSelfFromStack();
        }
        X2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        sk3 sk3Var = this.H3;
        if (sk3Var == null || !sk3Var.c()) {
            vb vbVar = this.L0;
            if (vbVar != null && vbVar.getVisibility() == 0) {
                vb vbVar2 = this.L0;
                if (z) {
                    vbVar2.setAlpha(1.0f - f);
                } else {
                    vbVar2.setAlpha(f);
                }
            }
        } else {
            this.H3.getFragment().onTransitionAnimationProgress(z, f);
        }
        X2();
    }

    public final float p3(boolean z) {
        return (z ? 1.0f - this.b.e : 1.0f) * (1.0f - t3()) * this.r.e;
    }

    public final void p4() {
        zk0 a = zk0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        xk0 xk0Var = a.c;
        if (xk0Var != null && !set.contains(xk0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = li7.s1(i).a4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            ru7.f(i).k(ru7.l5, new Object[0]);
        }
        li7.s1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        r5();
        e41 G = m41.b0(this).G(R.raw.gift, 4, jh6.M0(2131753317, null));
        G.j = 5000;
        G.j();
    }

    public final void p5() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        t3a t3aVar = this.a0;
        float measuredHeight = (t3aVar == null || t3aVar.getVisibility() == 8) ? 0.0f : this.a0.getMeasuredHeight();
        float M = this.L ? am.M(81.0f) : 0.0f;
        boolean z = this.L;
        float f8 = this.O;
        float f9 = this.z1;
        if (z) {
            f = (measuredHeight * f9) + ah4.A(1.0f, f9, M, f8);
            f2 = this.z3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.z3;
        }
        float f10 = f + f2 + this.U;
        nl3 nl3Var = this.Y;
        float M2 = am.M(4.0f) * ((nl3Var == null || nl3Var.getVisibility() != 0) ? 0.0f : this.Y.getAlpha());
        ol3 ol3Var = this.A0;
        if (ol3Var != null) {
            ol3Var.setTranslationY(f10 - M2);
            f4 = this.A0.getAlpha();
            f5 = (this.A0.getUnreadOnlyBannerHeight() + am.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        dm3 dm3Var = this.L1;
        if (dm3Var != null) {
            dm3Var.setTranslationY(am.U1(f3 - M2, (-am.M(3.0f)) - (this.b0 == null ? am.M(44.0f) : 0), this.b.e));
            f6 = this.L1.getMetadata().c.a;
            f7 = this.L1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        cm3 cm3Var = this.M1;
        if (cm3Var != null) {
            cm3Var.setTranslationY(f10 - M2);
            float X1 = am.X1(Math.min(f6, f4), am.M(7.0f), am.M(50.0f));
            cm3 cm3Var2 = this.M1;
            float min = Math.min(am.M(40.0f), (f7 + f5) - X1);
            Matrix matrix = cm3Var2.b;
            if (cm3Var2.e != X1 || cm3Var2.f != min) {
                cm3Var2.e = X1;
                cm3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, X1);
                LinearGradient linearGradient = cm3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                cm3Var2.invalidate();
            }
            this.M1.setAlpha(Math.max(f4, f6));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.f4 = true;
            W4(true);
        } else {
            this.g4 = null;
            this.f4 = false;
            W4(false);
            a5(1.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.f0 != null) {
            int i = 0;
            while (true) {
                zl3[] zl3VarArr = this.f0;
                if (i >= zl3VarArr.length) {
                    break;
                }
                zl3VarArr[i].d.getClass();
                i++;
            }
        }
        xl5 xl5Var = this.q0;
        if (xl5Var != null) {
            xl5Var.f(true);
        }
        xl5 xl5Var2 = this.r0;
        if (xl5Var2 != null) {
            xl5Var2.f(true);
        }
        e41.e();
        return presentFragment;
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 1) {
            Y2();
            a3();
            d3();
            Q2();
            b3();
            nl3 nl3Var = this.Y;
            on0 on0Var = this.b;
            nl3Var.setBlurredBackgroundVisibility(on0Var.e);
            float a = aue.a(on0Var.e);
            lf0 lf0Var = this.d3;
            if (lf0Var != null) {
                lf0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                this.d3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.w0 != null) {
                float U1 = am.U1(0.9f, 1.0f, a);
                this.w0.setScaleX(U1);
                this.w0.setScaleY(U1);
                this.w0.setAlpha(a);
                this.w0.setVisibility(a > 0.0f ? 0 : 8);
                this.x0.setAlpha(a);
                this.x0.setVisibility(a > 0.0f ? 0 : 8);
                return;
            }
            return;
        }
        if (i == 2) {
            Y2();
            a3();
            return;
        }
        if (i == 3) {
            W2();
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
            V2();
            return;
        }
        if (i == 6) {
            Y2();
            a3();
        } else {
            if (i == 7) {
                R2();
                return;
            }
            if (i == 8) {
                Q2();
                b3();
            } else if (i == 9) {
                b3();
            }
        }
    }

    public final int q3() {
        if (!this.L) {
            return am.M(48.0f);
        }
        return am.M(48.0f) + am.M(81.0f);
    }

    public final void q4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            e41 I = m41.b0(this).I(R.raw.gift, jh6.M0(2131746516, null), jh6.M0(2131746515, null));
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
            getMessagesStorage().m2(userFull, false);
        }
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            ku2.u(null, 2131743453, m41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = jh6.M0(2131746512, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131746513, null);
            alertDialog$Builder.j(jh6.M0(2131747489, null), null);
            showDialog(ceVar);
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
    public final void q5(boolean z) {
        boolean z2;
        t7 t7Var;
        ?? r5;
        c8 c8Var;
        t7 t7Var2;
        ol3 ol3Var;
        nj4 e;
        ol3 ol3Var2;
        nj4 e2;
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
            TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(((Long) arrayList.get(i)).longValue());
            long j = e3;
            if (dialog != null) {
                long j2 = dialog.id;
                boolean I3 = I3(dialog);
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
                if (!fi3.D(j2) || j2 == j || j2 == 489000 || li7.K2(getMessagesController().X1(Long.valueOf(j2)))) {
                    i7++;
                } else if (xz6.v("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.U2++;
                }
                if (fi3.x(dialog)) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (getMessagesController().G2(dialog.id, true)) {
                        this.T2++;
                        int i8 = getMessagesController().v2;
                        int i9 = li7.w5;
                        if (i8 == 1) {
                            i2++;
                            this.X2 = true;
                        }
                    } else {
                        if (I3) {
                            i6++;
                        } else {
                            this.Q2++;
                        }
                        if (M0 == null || !M0.megagroup) {
                            this.T2++;
                        } else if (ve2.t0(M0)) {
                            this.T2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = fi3.y(dialog.id);
                    if (y) {
                        getMessagesController().M0(Long.valueOf(-dialog.id));
                    }
                    if (fi3.B(dialog.id)) {
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        X1 = (y || !fi3.D(dialog.id)) ? null : getMessagesController().X1(Long.valueOf(dialog.id));
                    }
                    if (X1 != null && X1.bot) {
                        int i10 = li7.w5;
                    }
                    if (I3) {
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
        t7 t7Var3 = this.l1;
        if (t7Var3 != null) {
            if (i2 != size || i3 > 0) {
                t7Var3.setVisibility(8);
            } else {
                t7Var3.setVisibility(0);
            }
        }
        c8 c8Var2 = this.t1;
        if (c8Var2 != null) {
            int i11 = this.T2;
            if ((i11 == 0 || i11 == size) && ((i4 == 0 || i4 == size) && i3 <= 0)) {
                c8Var2.setVisibility(0);
                int i12 = this.T2;
                c8 c8Var3 = this.t1;
                if (i12 != 0) {
                    c8Var3.setText(jh6.M0(2131752047, null));
                } else {
                    c8Var3.setText(jh6.M0(2131752048, null));
                }
            } else {
                c8Var2.setVisibility(8);
            }
        }
        c8 c8Var4 = this.s1;
        if (c8Var4 != null && this.o1 != null) {
            if (this.V2 != 0 && i3 == 0 && this.a3 == 0) {
                String M02 = jh6.M0(2131743489, null);
                this.s1.k(M02, R.drawable.msg_unarchive, null);
                this.o1.setIcon(R.drawable.msg_unarchive);
                this.o1.setContentDescription(M02);
                ol3 ol3Var3 = this.A0;
                if (ol3Var3 == null || ol3Var3.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.a3 == 0) {
                String M03 = jh6.M0(2131754157, null);
                this.s1.k(M03, R.drawable.msg_archive, null);
                this.o1.setIcon(R.drawable.msg_archive);
                this.o1.setContentDescription(M03);
                ol3 ol3Var4 = this.A0;
                if (ol3Var4 == null || ol3Var4.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else {
                c8Var4.setVisibility(8);
                this.o1.setVisibility(8);
            }
        }
        t7 t7Var4 = this.m1;
        if (t7Var4 != null && this.p1 != null) {
            if (this.Q2 + i6 == size && this.a3 == 0) {
                ol3 ol3Var5 = this.A0;
                if (ol3Var5 == null || ol3Var5.getVisibility() != 0) {
                    this.m1.setVisibility(0);
                    this.p1.setVisibility(8);
                } else {
                    this.p1.setVisibility(0);
                    this.m1.setVisibility(8);
                }
            } else {
                t7Var4.setVisibility(8);
                this.p1.setVisibility(8);
            }
        }
        c8 c8Var5 = this.v1;
        if (c8Var5 != null) {
            if (i7 != 0) {
                c8Var5.setVisibility(8);
            } else {
                c8Var5.setVisibility(0);
            }
        }
        if (this.r1 != null) {
            ol3 ol3Var6 = this.A0;
            boolean z4 = ol3Var6 == null || ol3Var6.getVisibility() != 0 || ((e2 = (ol3Var2 = this.A0).e()) != null && e2.a == ol3Var2.M);
            if (!z4) {
                try {
                    z4 = size >= o3(this.currentAccount, this.f0[0].d.h, this.Y2, this.U1).size();
                } catch (Exception unused) {
                }
            }
            c8 c8Var6 = this.r1;
            if (!z4) {
                z2 = false;
                c8Var6.setVisibility(0);
                if (this.q1 != null) {
                    if (this.Y2 != 1) {
                        if (this.A0 != null && p3(z2) > 0.5f && (e = (ol3Var = this.A0).e()) != null && e.a == ol3Var.M) {
                            int i13 = mk4.s1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().I0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                qh7 qh7Var = (qh7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!mk4.y0(this, qh7Var, arrayList6, true, true).isEmpty() && !qh7Var.d()) {
                                    arrayList4.add(qh7Var);
                                }
                                i14++;
                                arrayList3 = arrayList6;
                            }
                        }
                        this.q1.setVisibility(8);
                    }
                    this.q1.setVisibility(0);
                }
                t7Var = this.n1;
                if (t7Var != null) {
                    r5 = 0;
                } else if (this.S2 != 0) {
                    t7Var.setIcon(R.drawable.msg_unmute);
                    r5 = 0;
                    this.n1.setContentDescription(jh6.M0(2131752124, null));
                } else {
                    r5 = 0;
                    t7Var.setIcon(R.drawable.msg_mute);
                    this.n1.setContentDescription(jh6.M0(2131752134, null));
                }
                c8Var = this.u1;
                if (c8Var != 0) {
                    if (this.P2 != 0) {
                        c8Var.k(jh6.M0(2131748408, r5), R.drawable.msg_markread, r5);
                        this.u1.setVisibility(0);
                    } else if (this.W2 == 0 && i3 == 0) {
                        c8Var.k(jh6.M0(2131748407, r5), R.drawable.msg_markunread, r5);
                        this.u1.setVisibility(0);
                    } else {
                        c8Var.setVisibility(8);
                    }
                }
                t7Var2 = this.m1;
                if (t7Var2 != null || this.p1 == null) {
                }
                if (this.Q2 != 0) {
                    t7Var2.setIcon(R.drawable.msg_pin);
                    this.m1.setContentDescription(jh6.M0(2131746895, null));
                    this.p1.setText(jh6.M0(2131751412, null));
                    return;
                } else {
                    t7Var2.setIcon(R.drawable.msg_unpin);
                    this.m1.setContentDescription(jh6.M0(2131743419, null));
                    this.p1.setText(jh6.M0(2131751411, null));
                    return;
                }
            }
            c8Var6.setVisibility(8);
        }
        z2 = false;
        if (this.q1 != null) {
        }
        t7Var = this.n1;
        if (t7Var != null) {
        }
        c8Var = this.u1;
        if (c8Var != 0) {
        }
        t7Var2 = this.m1;
        if (t7Var2 != null) {
        }
    }

    public final int r3() {
        if (this.L) {
            return am.M(81.0f);
        }
        return 0;
    }

    public final /* synthetic */ void r4(TL_account.TL_birthday tL_birthday) {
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
        getConnectionsManager().sendRequest(updatebirthday, new oo0((Object) this, (Object) Y1, (Object) tL_birthday2, (byte) 21), 1024);
        li7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        r5();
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
    public final void r5() {
        boolean z;
        sk3 sk3Var;
        on0 on0Var;
        boolean z2;
        boolean z3;
        n9 n9Var;
        sk3 sk3Var2;
        kz4 kz4Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z4;
        chc chcVar;
        boolean z5;
        sk3 sk3Var3;
        long j;
        xk0 b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.L1 == null || this.O1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        zm3 zm3Var = this.O1;
        final byte b2 = 0;
        String str = null;
        if (zm3Var != null) {
            try {
                ((z99) ((zc0) zm3Var.h.getImageReceiver().n0).K).N(null);
            } catch (Exception unused) {
            }
            zm3 zm3Var2 = this.O1;
            zm3Var2.setCompact(false);
            zm3Var2.a(djc.t0, null);
            lf0 lf0Var = zm3Var2.h;
            lf0Var.setVisibility(8);
            lf0Var.c();
        }
        byte b3 = 20;
        byte b4 = 2;
        long j4 = 0;
        final byte b5 = 1;
        if (!isInPreviewMode()) {
            byte b6 = 12;
            if (getMessagesController().x2()) {
                this.O1.setOnClickListener(new fj3(this, b6));
                this.O1.c(jh6.M0(2131754696, null), jh6.M0(2131754697, null), false, true);
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3.contains("SETUP_PASSKEY")) {
                this.O1.setOnClickListener(new fj3(this, b3));
                this.O1.b(ay3.p(jh6.M0(2131747288, null), this.O1.c, new kj3(this, b6)), jh6.M0(2131747289, null));
                this.O1.setOnCloseListener(new fj3(this, (byte) 25));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3.contains("PREMIUM_GRACE")) {
                this.O1.setOnClickListener(new fj3(this, (byte) 26));
                this.O1.b(ay3.p(jh6.M0(2131749272, null), this.O1.c, new kj3(this, b6)), jh6.M0(2131749276, null));
                this.O1.setOnCloseListener(new fj3(this, (byte) 27));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().z3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().z3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                ca7.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable D5 = ca7.D5(ay3.m(spannableStringBuilder, this.O1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.O1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                ca7.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.O1.b(D5, ca7.D5(ay3.m(spannableStringBuilder2, this.O1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.O1.d.getPaint().getFontMetricsInt(), false));
                this.O1.setOnClickListener(new View.OnClickListener(this) { // from class: vj3
                    public final /* synthetic */ am3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        am3 am3Var = this.b;
                        switch (b7) {
                            case 0:
                                v11.u(am3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                am3Var.m4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
                this.O1.setOnCloseListener(new View.OnClickListener(this) { // from class: vj3
                    public final /* synthetic */ am3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        am3 am3Var = this.b;
                        switch (b7) {
                            case 0:
                                v11.u(am3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                am3Var.m4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.Y2 == 0 && this.a3 == 0 && li7.s1(this.currentAccount).x3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    o5b v = o5b.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = fi3.n(starsSubscription.peer);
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
                            o5b v2 = o5b.v(this.currentAccount, false);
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
                                    long n2 = fi3.n(starsSubscription2.peer);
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
                                            sb2.append(rjc.r(X1));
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
                            this.O1.setOnClickListener(new View.OnClickListener() { // from class: wj3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    am3 am3Var = am3.this;
                                    new i7b(am3Var.getParentActivity(), am3Var.getResourceProvider(), j2, 2, sb3, new aj3(am3Var, (byte) 21), j3).show();
                                }
                            });
                            zm3 zm3Var3 = this.O1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            zm3Var3.b(t7b.c1(false, jh6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), jh6.M0(2131744565, null));
                            this.O1.setOnCloseListener(new fj3(this, (byte) 13));
                        }
                        if (this.Y2 != 0 && this.a3 == j && !getMessagesController().O3() && (b = zk0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().y3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            xk0 b7 = zk0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b7.c;
                            this.O1.setOnClickListener(new sg3(this, b7, (byte) 6));
                            this.O1.a(this.currentAccount, arrayList3);
                            this.O1.b(ay3.p(am.Q2(arrayList3.size() == 1 ? jh6.a0(null, null, 2131753692, rjc.l((TLRPC.User) arrayList3.get(0))) : jh6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), jwb.I6, 2, null, null), this.O1.c, new kj3(this, b6)), jh6.a0(null, null, arrayList3.size() == 1 ? 2131753693 : 2131753696, new Object[0]));
                            this.O1.setOnCloseListener(new fj3(this, (byte) 14));
                            o5b.v(this.currentAccount, false).U();
                        } else if (this.Y2 != 0 && this.a3 == j && li7.s1(this.currentAccount).x3.contains("BIRTHDAY_SETUP") && getMessagesController().Y1(getUserConfig().e()) != null && getMessagesController().Y1(getUserConfig().e()).birthday == null) {
                            px2.r(this.currentAccount).D(false);
                            this.O1.setOnClickListener(new fj3(this, (byte) 15));
                            this.O1.b(ay3.p(jh6.M0(2131753698, null), this.O1.c, new kj3(this, b6)), jh6.a0(null, null, 2131753699, new Object[0]));
                            this.O1.setOnCloseListener(new fj3(this, (byte) 16));
                        } else if (!((li7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? li7.s1(this.currentAccount).x3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.O1.setOnClickListener(new f20((byte) 3));
                            this.O1.b(ay3.m(am.Q2(jh6.M0(2131749438, null), jwb.I6, 2, null, null), null, false, null, 0), jh6.a0(null, null, 2131753318, new Object[0]));
                            this.O1.setOnCloseListener(new fj3(this, (byte) 17));
                        } else if (!li7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j && li7.s1(this.currentAccount).x3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && rx6.d0(this.currentAccount).i0(false) != null) {
                            this.O1.setOnClickListener(new fj3(this, (byte) 18));
                            this.O1.b(am.Q2(jh6.a0(null, null, 2131745719, rx6.d0(this.currentAccount).i0(false)), jwb.I6, 2, null, null), jh6.M0(2131745720, null));
                        } else if (li7.s1(this.currentAccount).N3() || this.Y2 != 0 || this.a3 != j || ((!(li7.s1(this.currentAccount).x3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!li7.s1(this.currentAccount).x3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!djc.h(this.currentAccount).p() ? rx6.d0(this.currentAccount).i0(false) == null : o21.b() || rx6.d0(this.currentAccount).i0(true) == null))) {
                            if (this.Q1 != null && this.R1 != null) {
                                if (r0.longValue() / this.R1.longValue() < 0.3f) {
                                    li7.e1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > li7.e1().getLong("cache_hint_showafter", j)) {
                                    this.O1.setOnClickListener(new fj3(this, (byte) 22));
                                    this.O1.b(am.Q2(jh6.a0(null, null, 2131752007, am.j0(this.Q1.longValue(), false, false)), jwb.I6, 2, null, null), jh6.M0(2131752008, null));
                                }
                            }
                            if (this.Y2 == 0 && this.a3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && li7.s1(this.currentAccount).x3.contains("USERPIC_SETUP"))) {
                                this.O1.setOnClickListener(new fj3(this, (byte) 23));
                                this.O1.h.setVisibility(0);
                                zc0 zc0Var = new zc0((ewb) null);
                                zc0Var.setBounds(0, 0, am.M(36.0f), am.M(36.0f));
                                long e = getUserConfig().e();
                                zc0Var.A = true;
                                zc0Var.b = true;
                                zc0Var.c = false;
                                int i5 = jwb.p8[zc0.d(e)];
                                ewb ewbVar = zc0Var.z;
                                zc0Var.d = jwb.w0(i5, ewbVar);
                                zc0Var.e = jwb.w0(jwb.q8[zc0.d(e)], ewbVar);
                                zc0Var.n = (byte) 0;
                                zc0Var.m = false;
                                zc0.a("", "", "", zc0Var.q);
                                zc0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.O1.h.setImageDrawable(zc0Var);
                                this.O1.b(ay3.p(jh6.M0(2131749031, null), this.O1.c, new kj3(this, b6)), jh6.M0(2131749030, null));
                                this.O1.setOnCloseListener(new fj3(this, (byte) 24));
                            } else if (this.Y2 == 0 && this.a3 == 0 && org.telegram.messenger.a.a != null) {
                                for (String str2 : li7.s1(this.currentAccount).x3) {
                                    org.telegram.messenger.a.a.getClass();
                                }
                            }
                        } else {
                            this.C3 = li7.s1(this.currentAccount).x3.contains("PREMIUM_UPGRADE");
                            this.O1.setOnClickListener(new fj3(this, (byte) 21));
                            this.O1.b(am.Q2(jh6.a0(null, null, this.C3 ? 2131745590 : 2131743380, rx6.d0(this.currentAccount).i0(false)), jwb.I6, 2, null, null), jh6.M0(this.C3 ? 2131743383 : 2131745591, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
                        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tL_getStarsSubscriptions.missing_balance = true;
                        tL_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tL_getStarsSubscriptions, new r4b(v, b4));
                    }
                }
                j = 0;
                if (this.Y2 != 0) {
                }
                if (this.Y2 != 0) {
                }
                if (!((li7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? li7.s1(this.currentAccount).x3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            sk3Var = this.H3;
            on0Var = this.b;
            if ((sk3Var != null && sk3Var.c()) || on0Var.f) {
                z = false;
            }
            this.L1.j(this.O1, z, true);
            L2(true);
            if (this.fragmentView != null && this.L1 != null) {
                z4 = isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0 && !getMessagesController().R1().b.isEmpty() && ((sk3Var3 = this.H3) == null || !sk3Var3.c()) && !on0Var.f;
                if (z4) {
                    if (this.P1 == null) {
                        chc chcVar2 = new chc(getParentActivity());
                        this.P1 = chcVar2;
                        this.L1.addView(chcVar2);
                    }
                    chc chcVar3 = this.P1;
                    int i6 = this.currentAccount;
                    TextView textView = chcVar3.c;
                    TextView textView2 = chcVar3.b;
                    ArrayList arrayList4 = li7.s1(i6).R1().b;
                    bhc bhcVar = chcVar3.d;
                    bhcVar.setText(jh6.M0(2131743484, null));
                    bhcVar.a(false, false);
                    bhc bhcVar2 = chcVar3.e;
                    bhcVar2.setText(jh6.M0(2131743474, null));
                    bhcVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            ygc ygcVar = (ygc) arrayList4.get(0);
                            boolean z6 = ygcVar.a;
                            String str3 = ygcVar.f;
                            textView2.setText(jh6.M0(z6 ? 2131743464 : 2131743465, null));
                            String valueOf = String.valueOf(ygcVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = j10.i(valueOf, str3);
                            if (ygcVar.a) {
                                textView.setText(jh6.a0(null, null, 2131743466, "@" + fi3.s(ygcVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(jh6.a0(null, null, 2131743467, i7));
                                z5 = false;
                            }
                            bhcVar.setOnClickListener(new fn1(this, z5, i6, arrayList4));
                            bhcVar2.setOnClickListener(new te((Object) chcVar3, i6, (Object) arrayList4, (byte) 20));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(jh6.M0(2131743465, null));
                            String str4 = ((ygc) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((ygc) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(jh6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(jh6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    bhcVar.setOnClickListener(new fn1(this, z5, i6, arrayList4));
                    bhcVar2.setOnClickListener(new te((Object) chcVar3, i6, (Object) arrayList4, (byte) 20));
                }
                chcVar = this.P1;
                if (chcVar != null) {
                    this.L1.j(chcVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.L1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0) {
                oz4 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().a4;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        TL_payments.TL_getStarGiftActiveAuctions tL_getStarGiftActiveAuctions = new TL_payments.TL_getStarGiftActiveAuctions();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            lz4 lz4Var = (lz4) longSparseArray.valueAt(i9);
                            kz4 kz4Var2 = lz4Var.b;
                            if (kz4Var2 != null && !kz4Var2.f() && (tL_starGiftAuctionState = (kz4Var = lz4Var.b).f) != null && (i = kz4Var.e.bid_date) > 0) {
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
                            j9 = rx6.r(rx6.r(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        tL_getStarGiftActiveAuctions.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(tL_getStarGiftActiveAuctions, new sc(0 == true ? 1 : 0), new qx4((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((sk3Var2 = this.H3) == null || !sk3Var2.c()) && !on0Var.f)) {
                            z3 = true;
                            if (z3 && this.N1 == null) {
                                n9 n9Var2 = new n9(getParentActivity(), this.currentAccount);
                                this.N1 = n9Var2;
                                this.L1.addView(n9Var2);
                            }
                            n9Var = this.N1;
                            if (n9Var != null) {
                                this.L1.j(n9Var, z3, true);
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
                        n9 n9Var22 = new n9(getParentActivity(), this.currentAccount);
                        this.N1 = n9Var22;
                        this.L1.addView(n9Var22);
                    }
                    n9Var = this.N1;
                    if (n9Var != null) {
                    }
                }
            } else {
                z2 = false;
            }
            z3 = z2;
            if (z3) {
            }
            n9Var = this.N1;
            if (n9Var != null) {
            }
        }
        z = false;
        sk3Var = this.H3;
        on0Var = this.b;
        if (sk3Var != null) {
            z = false;
            this.L1.j(this.O1, z, true);
            L2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                chcVar = this.P1;
                if (chcVar != null) {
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
        L2(true);
        if (this.fragmentView != null) {
        }
        if (this.fragmentView == null) {
        }
    }

    public final qh7 s3(zl3 zl3Var) {
        if (zl3Var == null) {
            return null;
        }
        int i = zl3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().N[zl3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void s4() {
        li7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        r5();
        e41 K = m41.b0(this).K(R.raw.chats_infotip, jh6.M0(2131753700, null), jh6.M0(2131745145, null), new aj3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void s5() {
        k3a k3aVar;
        wl3 wl3Var;
        try {
            ik3 ik3Var = this.D1;
            if (ik3Var != null && ik3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(jwb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(jwb.y8));
            }
            ol3 ol3Var = this.A0;
            int i = 0;
            if (ol3Var != null && (ol3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                ((GradientDrawable) this.A0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.C() ? jwb.vi : jwb.K8));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(jwb.Q8), false);
                    this.actionBar.P(getThemedColor(jwb.R8), true);
                }
                if (this.actionBar.C()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(jwb.d6));
                }
                y5();
            }
            if (this.f0 != null) {
                while (true) {
                    zl3[] zl3VarArr = this.f0;
                    if (i >= zl3VarArr.length) {
                        break;
                    }
                    zl3 zl3Var = zl3VarArr[i];
                    if (zl3Var != null && (wl3Var = zl3Var.a) != null) {
                        wl3Var.setGlowColor(getThemedColor(jwb.d6));
                    }
                    i++;
                }
            }
            hl3 hl3Var = this.D0;
            if (hl3Var != null && (k3aVar = hl3Var.b0) != null) {
                k3aVar.setGlowColor(getThemedColor(jwb.d6));
            }
            kk3 kk3Var = this.E1;
            if (kk3Var != null) {
                kk3Var.setScrimViewBackgroundColor(getThemedColor(jwb.d6));
            }
            xl5 xl5Var = this.q0;
            if (xl5Var != null) {
                xl5Var.i(getThemedColor(jwb.uj));
            }
            xl5 xl5Var2 = this.r0;
            if (xl5Var2 != null) {
                xl5Var2.i(getThemedColor(jwb.uj));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        pk3 pk3Var = this.F0;
        if (pk3Var != null) {
            if (!this.H0 || z) {
                pk3Var.setVisibility(8);
            } else {
                pk3Var.setVisibility(0);
            }
        }
        w5(true);
        r5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r2 != r3) goto L12;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        uk3 uk3Var;
        nm nmVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (uk3Var = this.N0) != null && (uk3Var.getContentView() instanceof e9a)) {
            kua titleTextView = this.actionBar.getTitleTextView();
            e9a e9aVar = (e9a) this.N0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                nmVar = this.F3;
            }
            nmVar = null;
            e9aVar.y(nmVar, titleTextView);
        }
        pk3 pk3Var = this.F0;
        if (pk3Var != null) {
            io ioVar = pk3Var.U;
            pk3Var.V.b(i == 2131751764 ? am.H2(jh6.M0(2131743685, null), true, am.M(2.6666667f), am.M(2.0f)) : null, true);
            if (str != null) {
                pk3Var.h0 = true;
                if (pk3Var.i0 != i) {
                    pk3Var.i0 = i;
                    ioVar.c(jh6.M0(i, str), !jh6.a0, true);
                }
            } else {
                pk3Var.h0 = false;
                pk3Var.i0 = 0;
                ioVar.c(pk3Var.g0, !jh6.a0, true);
            }
            pk3Var.a.a(pk3Var.h0, true);
            pk3Var.M0.F(ioVar);
        }
    }

    public final float t3() {
        sk3 sk3Var = this.H3;
        if (sk3Var == null || !sk3Var.c()) {
            return 0.0f;
        }
        return this.H3.e;
    }

    public final void t4() {
        li7.s1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        r5();
        e41 G = m41.b0(this).G(R.raw.gift, 4, jh6.M0(2131753317, null));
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
    public final void t5(boolean z, boolean z2) {
        ?? r5;
        int K0;
        qh7 qh7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.A0 == null || this.inPreviewMode || this.s3) {
            return;
        }
        sk3 sk3Var = this.H3;
        if (sk3Var == null || !sk3Var.c()) {
            uz5 uz5Var = this.M0;
            String str = null;
            if (uz5Var != null) {
                uz5Var.v();
                this.M0 = null;
            }
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            on0 on0Var = this.r;
            boolean z6 = false;
            if (size <= 1) {
                r5 = 0;
                if (this.A0.getVisibility() != 8) {
                    this.A0.setIsEditing(false);
                    e5(false);
                    this.p3 = false;
                    if (this.o3) {
                        this.o3 = false;
                        this.f0[0].setTranslationX(0.0f);
                        this.f0[1].setTranslationX(r2[0].getMeasuredWidth());
                    }
                    if (this.f0[0].h != this.A0.getDefaultTabId()) {
                        this.f0[0].h = this.A0.getDefaultTabId();
                        fk3 fk3Var = this.f0[0].d;
                        fk3Var.h = 0;
                        fk3Var.f();
                        zl3 zl3Var = this.f0[0];
                        zl3Var.s = this.T0;
                        zl3Var.d.f();
                    }
                    this.f0[1].setVisibility(8);
                    zl3 zl3Var2 = this.f0[1];
                    zl3Var2.h = 0;
                    fk3 fk3Var2 = zl3Var2.d;
                    fk3Var2.h = 0;
                    fk3Var2.f();
                    zl3 zl3Var3 = this.f0[1];
                    zl3Var3.s = this.T0;
                    zl3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.X3 != null) ? false : z2;
                        if (!this.s3) {
                            on0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        zl3[] zl3VarArr = this.f0;
                        if (i >= zl3VarArr.length) {
                            break;
                        }
                        zl3 zl3Var4 = zl3VarArr[i];
                        if (zl3Var4.s == 0 && zl3Var4.w == 2 && y3() && ((K0 = this.f0[i].c.K0()) == 0 || K0 == 1)) {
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
                        on0Var.a(this.x, z9);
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
                ol3 ol3Var = this.A0;
                ol3Var.h.clear();
                ol3Var.l0.clear();
                ol3Var.n0.clear();
                ol3Var.o0.clear();
                ol3Var.p0.clear();
                ol3Var.q0.clear();
                ol3Var.N = 0;
                int size2 = T0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((qh7) T0.get(i2)).d()) {
                        this.A0.b(i2, 0, jh6.M0(2131750766, str), null, false, true, ((qh7) T0.get(i2)).p);
                        z5 = z6;
                    } else {
                        qh7 qh7Var2 = (qh7) T0.get(i2);
                        z5 = z6;
                        this.A0.b(i2, qh7Var2.o, qh7Var2.b, qh7Var2.c, qh7Var2.n, false, ((qh7) T0.get(i2)).p);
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
                            ol3 ol3Var2 = this.A0;
                            if (ol3Var2.k(ol3Var2.m0.get(currentTabId, -1))) {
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
                    zl3[] zl3VarArr2 = this.f0;
                    if (i3 >= zl3VarArr2.length) {
                        break;
                    }
                    if (zl3VarArr2[i3].h >= T0.size()) {
                        this.f0[i3].h = T0.size() - 1;
                    }
                    this.f0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                ol3 ol3Var3 = this.A0;
                ol3Var3.G.setItemAnimator(z8 ? ol3Var3.u0 : null);
                ol3Var3.J.f();
                if (isEmpty) {
                    o5(z10);
                }
                ol3 ol3Var4 = this.A0;
                int currentTabId2 = ol3Var4.getCurrentTabId();
                ArrayList arrayList = ol3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((nj4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((nj4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    ol3 ol3Var5 = this.A0;
                    ArrayList arrayList2 = ol3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        ol3Var5.i((nj4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            q5(r5);
            int i5 = this.f0[r5].s;
            if ((i5 == 7 || i5 == 8) && (qh7Var = getMessagesController().N[i5 - 7]) != null) {
                for (int i6 = 0; i6 < T0.size(); i6++) {
                    qh7 qh7Var3 = (qh7) T0.get(i6);
                    if (qh7Var3 == null || qh7Var3.a != qh7Var.a) {
                    }
                }
                z3 = false;
                o5(false);
                G5(-1, this.A0.getVisibility() != 0 ? z3 : true);
            }
            z3 = false;
            G5(-1, this.A0.getVisibility() != 0 ? z3 : true);
        }
    }

    public final float u3() {
        return -am.X1(this.b.e, am.M(4.0f), am.M(48.0f));
    }

    public final /* synthetic */ void u4() {
        li7.s1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        r5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        hl3 hl3Var;
        boolean z4;
        brc brcVar;
        if (!this.s3 || this.n2 || (hl3Var = this.D0) == null) {
            return;
        }
        ArrayList<bl4> currentSearchFilters = hl3Var.getCurrentSearchFilters();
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
                this.c0.K1(arrayList, arrayList2, z2);
                z4 = true;
                if (!z4) {
                    this.c0.K1(null, null, false);
                }
                if (!z3) {
                    this.c0.getAdapter().f();
                }
                brcVar = this.b0;
                if (brcVar != null) {
                    brcVar.c(z4, true);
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
        brcVar = this.b0;
        if (brcVar != null) {
        }
        this.c0.setEnabled(z4);
        this.s.a(z4, true);
    }

    public final meb v3() {
        return getMessagesController().O1();
    }

    public final /* synthetic */ void v4() {
        li7.s1(this.currentAccount).w4(0L, this.C3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        r5();
    }

    public final void v5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        gt4 gt4Var = this.u0;
        if (gt4Var != null) {
            gt4Var.setTranslationY(f);
        }
        gt4 gt4Var2 = this.v0;
        if (gt4Var2 != null) {
            gt4Var2.setTranslationY(f - am.M(52.0f));
            xl5 xl5Var = this.q0;
            if (xl5Var != null) {
                xl5Var.setTranslationY(f - am.M(52.0f));
            }
        }
    }

    @Override // ap6
    public final void w() {
        S4(true, true);
    }

    public final UndoView w3() {
        j3();
        UndoView[] undoViewArr = this.z0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            tl3 tl3Var = (tl3) this.fragmentView;
            tl3Var.removeView(undoViewArr[0]);
            tl3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final /* synthetic */ void w4() {
        li7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
        r5();
    }

    public final void w5(boolean z) {
        boolean z2 = this.n2;
        boolean z3 = (!z2 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && (!this.l2 || z2) && !this.a4;
        gt4 gt4Var = this.u0;
        if (gt4Var != null) {
            gt4Var.e(z3, z);
        }
        gt4 gt4Var2 = this.v0;
        if (gt4Var2 != null) {
            gt4Var2.e(z3, z);
        }
    }

    public final qh7 x3() {
        zl3[] zl3VarArr = this.f0;
        if (zl3VarArr != null && zl3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (qh7) T0.get(i);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x4() {
        boolean e;
        int i;
        int size;
        int i2;
        int i3;
        float f;
        int i4;
        zl3 zl3Var;
        if (this.T0 != 0) {
            return;
        }
        kj3 kj3Var = this.Q3;
        am.r(kj3Var);
        am.g3(kj3Var, 500L);
        zl3[] zl3VarArr = this.f0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        wl3 wl3Var = (zl3VarArr == null || (zl3Var = zl3VarArr[0]) == null) ? null : zl3Var.a;
        if (am.R1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).r0;
        }
        mga mgaVar = this.P3;
        if (wl3Var != null && !this.s3 && wl3Var.getScrollState() == 0) {
            w64 w64Var = nd4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof bp6) && ((bp6) eVar).d0() == this) {
                        e = nd4.e(eVar) && !nd4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = wl3Var.getPaddingTop() + this.O;
                            float height = wl3Var.getHeight() - wl3Var.getPaddingBottom();
                            i = 0;
                            while (i < wl3Var.getChildCount()) {
                                View childAt = wl3Var.getChildAt(i);
                                if ((childAt instanceof xh3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((xh3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (ve2.V(getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().U.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    ca7 ca7Var = (ca7) obj;
                                                    if (ca7Var.f1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, ca7Var.f1());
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
                            Object obj2 = mgaVar.b;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) mgaVar.e).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    mgaVar.q(jArr3, uptimeMillis);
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
                            mgaVar.Q();
                            mgaVar.e = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = nd4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = wl3Var.getPaddingTop() + this.O;
                float height2 = wl3Var.getHeight() - wl3Var.getPaddingBottom();
                i = 0;
                while (i < wl3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = mgaVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                mgaVar.Q();
                mgaVar.e = linkedHashMap2;
                return;
            }
        }
        mgaVar.Q();
    }

    public final void x5(boolean z, boolean z2) {
        boolean z3;
        if (this.o0 != null) {
            t7 t7Var = this.n0;
            if (t7Var == null || t7Var.getVisibility() != 0) {
                int i = 0;
                while (true) {
                    if (i >= getDownloadController().H.size()) {
                        z3 = false;
                        break;
                    } else {
                        if (getFileLoader().U(((ca7) getDownloadController().H.get(i)).T0())) {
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
                T2();
                boolean z4 = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i2 = this.f2;
                boolean z5 = i2 == 3 || i2 == 5;
                this.p0.setSubtext(jh6.M0(z4 ? z5 ? 2131748335 : 2131748334 : 2131748333, null));
                this.o0.b(z4, z5, z);
            }
        }
    }

    public final boolean y3() {
        if (this.n2 || this.T0 != 0 || this.a3 != 0 || this.Y2 != 0) {
            return false;
        }
        li7 messagesController = getMessagesController();
        messagesController.getClass();
        return uma.l1 && messagesController.T.f(2305843009213693953L) != null;
    }

    public final void y5() {
        if (!this.u3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.Y2 == 0 && this.a3 == 0) ? jwb.v8 : jwb.O8);
        a aVar = this.actionBar;
        int i = jwb.y8;
        aVar.L(vo2.f(this.z1, themedColor, getThemedColor(i)), false);
        this.actionBar.L(vo2.f(this.z1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(vo2.f(this.z1, getThemedColor((this.Y2 == 0 && this.a3 == 0) ? jwb.t8 : jwb.N8), getThemedColor(jwb.z8)), false);
    }

    public final boolean z3() {
        ArrayList arrayList = this.F2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public final void z4(long j) {
        long j2 = j;
        TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(j2);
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
                z4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        int i2 = -1;
        if ((!this.actionBar.C() || this.actionBar.D(null)) && I4(this.f0[0], dialog)) {
            V4(true, true);
            I2();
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
                    V4(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            li7 messagesController = getMessagesController();
            zk7 messagesStorage = messagesController.getMessagesStorage();
            nf7 nf7Var = new nf7(messagesController, j2);
            cr3 cr3Var = messagesStorage.a;
            sg2 sg2Var = new sg2((Object) messagesStorage, j2, (Object) nf7Var, (byte) 5);
            j2 = j2;
            cr3Var.b(sg2Var);
        }
        getMessagesController().w3(j2, 0L);
        li7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void z5() {
        oma omaVar;
        ik3 ik3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (ik3Var == null) {
            if (this.T0 == 10) {
                B3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        A5();
        byte b = 3;
        if (arrayList.isEmpty()) {
            String M0 = jh6.M0((this.T0 == 3 && this.h2 == null) ? 2131750529 : 2131745319, null);
            boolean z = this.W3;
            boolean isEmpty = arrayList.isEmpty();
            a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.R(M0, true, 350L, r63.h);
            }
            if (this.D1.getTag() != null) {
                this.D1.N0(false, false, false);
                this.D1.V();
                this.D1.setTag(null);
                this.fragmentView.requestLayout();
            }
        } else {
            if (this.D1.getTag() == null) {
                if (!z3() && this.G2 == null) {
                    this.D1.setFieldText("");
                }
                this.D1.setTag(1);
                if (!this.c4 && (omaVar = this.I2) != null) {
                    this.c4 = true;
                    String M02 = jh6.M0(2131745079, null);
                    omaVar.j();
                    omaVar.G = M02;
                    ((kua) omaVar.a[0].f).l(M02, false);
                    jia jiaVar = new jia(omaVar, b);
                    omaVar.H = jiaVar;
                    am.g3(jiaVar, 1000L);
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
                    M1 = fi3.j(getMessagesController().P2(longValue));
                }
                j += M1;
            }
            this.E1.i(i, j, true);
            this.D1.I2();
            boolean z2 = this.W3;
            boolean isEmpty2 = arrayList.isEmpty();
            a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(jh6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.R(jh6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, r63.h);
            }
        }
        this.W3 = arrayList.isEmpty();
    }

    @Override // ap6
    public final void G() {
    }
}
