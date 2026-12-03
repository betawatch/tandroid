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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class rl3 extends e implements zr7, vn4, sa4, dn6 {
    public static boolean E4;
    public static final boolean[] F4 = new boolean[4];
    public static final wh3 G4 = new wh3((byte) 1);
    public static float H4;
    public fl3 A0;
    public ob2 A1;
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
    public yk3 D0;
    public zj3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public loa E0;
    public bk3 E1;
    public ll3 E2;
    public Drawable E3;
    public boolean F;
    public gk3 F0;
    public r7 F1;
    public ArrayList F2;
    public bm F3;
    public boolean G;
    public sl3 G0;
    public final TextPaint G1;
    public String G2;
    public ln G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public xj3 H1;
    public CharSequence H2;
    public jk3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public gka I2;
    public final yj3 I3;
    public ValueAnimator J;
    public float J0;
    public xj3 J1;
    public ui3 J2;
    public final yj3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public zo3 K3;
    public boolean L;
    public tb L0;
    public ul3 L1;
    public boolean L2;
    public gea L3;
    public boolean M;
    public by5 M0;
    public tl3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public lk3 N0;
    public l9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public qm3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public wec P1;
    public int P2;
    public final gea P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final aj3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public aq2 S1;
    public int S2;
    public boolean S3;
    public t31 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final aj3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public pd V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public pz7 X0;
    public boolean X1;
    public boolean X2;
    public cb3 X3;
    public el3 Y;
    public mh3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public c2a Z;
    public mh3 Z0;
    public TLObject Z1;
    public rl3 Z2;
    public ArrayList Z3;
    public final byte a;
    public o1a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final cn0 b;
    public uoc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final cn0 c;
    public lk4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final cn0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public af0 d3;
    public float d4;
    public final cn0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public oc0 e3;
    public boolean e4;
    public final cn0 f;
    public ql3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public r7 g0;
    public de0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final cn0 h;
    public r7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public sr5 h4;
    public ps3 i0;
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
    public t31 k4;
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
    public final cn0 n;
    public r7 n0;
    public r7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public l29 o0;
    public r7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public a8 p0;
    public a8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public ek5 q0;
    public a8 q1;
    public String q2;
    public t31 q3;
    public final us3 q4;
    public final cn0 r;
    public ek5 r0;
    public a8 r1;
    public final nj7 r2;
    public final bo r3;
    public final a35 r4;
    public final cn0 s;
    public boolean s0;
    public a8 s1;
    public boolean s2;
    public boolean s3;
    public final a35 s4;
    public boolean t0;
    public a8 t1;
    public boolean t2;
    public boolean t3;
    public final x25 t4;
    public qs4 u0;
    public a8 u1;
    public boolean u2;
    public boolean u3;
    public final im0 u4;
    public qs4 v0;
    public a8 v1;
    public boolean v2;
    public boolean v3;
    public final im0 v4;
    public final n9d w;
    public a61 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final im0 w4;
    public boolean x;
    public k02 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final im0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public ij3 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final ArrayList z4;

    public rl3(Bundle bundle) {
        super(bundle);
        im0 im0Var;
        im0 im0Var2;
        im0 im0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        j63 j63Var = j63.h;
        this.b = new cn0(1, this, j63Var, 350L, false);
        this.c = new cn0(2, this, j63Var, 350L, false);
        this.d = new cn0(3, this, j63Var, 350L, false);
        this.e = new cn0(4, this, j63Var, 350L, false);
        this.f = new cn0(5, this, j63Var, 350L, false);
        this.h = new cn0(6, this, j63Var, 350L, false);
        this.n = new cn0(7, this, j63Var, 350L, false);
        this.r = new cn0(8, this, j63Var, 350L, false);
        this.s = new cn0(9, this, j63Var, 350L, false);
        this.w = new n9d(new aj3(this, (byte) 7));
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
        this.r2 = new nj7();
        this.K2 = new ArrayList();
        this.L2 = true;
        this.r3 = new bo((int[]) null);
        this.I3 = new yj3(this, (byte) 0);
        this.J3 = new yj3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = vc4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        xt3 xt3Var = new xt3((byte) 23);
        HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(i2));
        fe feVar = new fe(i2, (byte) 5);
        gea geaVar = new gea();
        geaVar.d = new LinkedHashMap();
        geaVar.a = xt3Var;
        geaVar.b = hashSet;
        geaVar.c = feVar;
        this.P3 = geaVar;
        this.Q3 = new aj3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new aj3(this, (byte) 9);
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
        x25 d = this.glassEngine.d(new wi3(this, (byte) 10));
        this.t4 = d;
        if (i >= 31) {
            us3 us3Var = new us3(false);
            this.q4 = us3Var;
            a35 a35Var = new a35(d);
            this.s4 = a35Var;
            a35Var.f = d;
            a35Var.d = us3Var;
            a35Var.e = -2;
            a35 a35Var2 = new a35(null);
            this.r4 = a35Var2;
            a35Var2.f = d;
            a35Var2.d = us3Var;
            a35Var2.e = -3;
            im0Var2 = new im0(a35Var, a35Var, a35Var);
            this.w4 = im0Var2;
            im0Var2.k = true;
            int M = fc6.e(262144) ? ol.M(8.0f) : ol.M(48.0f);
            im0Var2.d = M;
            im0Var2.e = M;
            im0Var = new im0(a35Var2, a35Var2, a35Var2);
            this.u4 = im0Var;
            im0Var.k = true;
            int M2 = ol.M(48.0f);
            im0Var.d = M2;
            im0Var.e = M2;
            im0Var3 = new im0(a35Var2, a35Var2, a35Var2);
            this.v4 = im0Var3;
        } else {
            this.q4 = null;
            this.r4 = null;
            this.s4 = null;
            im0Var = new im0(d, d, d);
            this.u4 = im0Var;
            im0Var2 = new im0(d, d, d);
            this.w4 = im0Var2;
            im0Var3 = new im0(d, d, d);
            this.v4 = im0Var3;
        }
        im0 im0Var4 = new im0(d, d, d);
        this.x4 = im0Var4;
        d25 d25Var = this.glassEngine;
        im0Var2.j = d25Var;
        im0Var.j = d25Var;
        im0Var3.j = d25Var;
        im0Var4.j = d25Var;
    }

    public static void C3(bw1 bw1Var, s87 s87Var) {
        if (s87Var == null || !s87Var.r2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(s87Var.z) ? s87Var.z : s87Var.v;
            CharSequence w1 = ol.w1(charSequence, s87Var.a2, null);
            if (w1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) w1;
                zq4[] zq4VarArr = (zq4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zq4.class);
                if (zq4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(zq4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(zq4VarArr[0]);
                    for (int i = 1; i < zq4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(zq4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(zq4VarArr[i]);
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
                    bw1Var.Lb(s87Var.L1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public static mh3 n3(ql3 ql3Var) {
        nl3 nl3Var = ql3Var.a;
        for (int i = 0; i < nl3Var.getChildCount(); i++) {
            View childAt = nl3Var.getChildAt(i);
            if (childAt instanceof mh3) {
                mh3 mh3Var = (mh3) childAt;
                if (mh3Var.Y()) {
                    return mh3Var;
                }
            }
        }
        return null;
    }

    public static void x4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = F4;
        if (zArr[i]) {
            return;
        }
        yg7 s1 = yg7.s1(i);
        byte b = 3;
        byte b2 = 1;
        if (s1.k2 == 0 && !s1.getUserConfig().T) {
            SharedPreferences sharedPreferences = yg7.s1(s1.currentAccount).X3;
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
                s1.getConnectionsManager().sendRequest(getnotifysettings, new dc7(s1, i2, b2));
            }
            s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new jb7(s1, (byte) 7));
        }
        if (!s1.getUserConfig().U && !s1.l2) {
            s1.l2 = true;
            s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new jb7(s1, (byte) 13));
        }
        s1.c3(0, 0, 100, true, null);
        if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.u3)) {
            TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
            tL_help_getRecentMeUrls.referer = s1.u3;
            s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new jb7(s1, (byte) 5));
        }
        s1.n3(0, xgc.h(i).f(), false);
        ix2.r(i).f();
        gw6.d0(i).w(false);
        ol.e3(new bf3(k5Var, b), 200L);
        Iterator it = s1.z3.iterator();
        while (it.hasNext()) {
            gw6.d0(i).e1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    @Override // dn6
    public final a35 A() {
        return this.s4;
    }

    public final boolean A2(long j, View view) {
        if (this.n2 && getMessagesController().u2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof mh3) {
                ((mh3) view).e0(false, true);
            } else if (view instanceof k09) {
                ((k09) view).x(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof mh3) {
            ((mh3) view).e0(true, true);
        } else if (view instanceof k09) {
            ((k09) view).x(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A3(boolean z) {
        boolean z2;
        this.actionBar.A();
        this.K2.clear();
        de0 de0Var = this.g1;
        if (de0Var != null) {
            de0Var.c(true, 0.0f);
        }
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            fl3Var.c(wtb.K8, wtb.I8, wtb.J8, wtb.L8, wtb.d6);
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (this.w3 == 0.0f) {
            return;
        }
        W4(-q3());
        byte b = 0;
        int i = 0;
        while (true) {
            ql3[] ql3VarArr = this.f0;
            if (i >= ql3VarArr.length) {
                break;
            }
            ql3 ql3Var = ql3VarArr[i];
            if (ql3Var != null) {
                ql3Var.a.M0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, ol.M((this.L ? 81 : 0) + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new ej3(this, max, (byte) 1));
        this.x3.addListener(new sk3(this, max, b));
        this.x3.setInterpolator(j63.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                eg7 eg7Var = (eg7) arrayList.get(i2);
                gi4.z0(eg7Var, eg7Var.g, eg7Var.b, eg7Var.c, eg7Var.n, eg7Var.m, eg7Var.h, eg7Var.i, eg7Var.j, false, false, true, true, false, this, null);
                i2++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.b1) {
            getMessagesController().w4(this.Y2, 0L, null);
            z2 = 0;
            this.b1 = false;
        } else {
            z2 = 0;
        }
        p5(true);
        if (this.f0 != null) {
            int i3 = z2;
            while (true) {
                ql3[] ql3VarArr2 = this.f0;
                if (i3 >= ql3VarArr2.length) {
                    break;
                }
                ql3VarArr2[i3].d.I = z2;
                i3++;
            }
        }
        int i4 = yg7.s5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        G5(196608 | i5, true);
    }

    public final boolean A4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user == null || lhc.B(user) || lhc.z(user)) {
            return false;
        }
        Boolean bool = tL_requestPeerTypeUser.bot;
        if (bool != null && bool.booleanValue() != user.bot) {
            return false;
        }
        Boolean bool2 = tL_requestPeerTypeUser.premium;
        return bool2 == null || bool2.booleanValue() == user.premium;
    }

    public final void A5(boolean z) {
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
            s87 s87Var = (s87) obj;
            if (s87Var.F0() != null && s87Var.F0().size >= 157286400) {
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
            s87 s87Var2 = (s87) obj2;
            if (s87Var2.F0() != null && s87Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().L3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final void B2(jk4 jk4Var) {
        yk3 yk3Var;
        if (!this.s3 || (yk3Var = this.D0) == null) {
            return;
        }
        ArrayList arrayList = yk3Var.D0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (jk4Var.b((jk4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(jk4Var);
        el3 el3Var = this.Y;
        el3Var.H.add(jk4Var);
        el3Var.K = r1.size() - 1;
        el3Var.f();
        this.Y.r.getText().clear();
        t5(true, null, null, false, true);
    }

    public final void B3(boolean z) {
        if (this.H3.c()) {
            z = true;
        }
        if (z && this.d2) {
            return;
        }
        this.a4 = z;
        v5(true);
        if (z) {
            ek5 ek5Var = this.q0;
            if (ek5Var != null) {
                ek5Var.f(true);
            }
            ek5 ek5Var2 = this.r0;
            if (ek5Var2 != null) {
                ek5Var2.f(true);
            }
        }
    }

    public final void B4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        ky0 i = np8.i(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().M != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, lka.l1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? of6.M0(2131748425, null) : null, of6.M0(lka.l1 ? 2131746960 : 2131749070, null)};
        o30 o30Var = new o30(this, b);
        i.L = charSequenceArr;
        i.M = iArr;
        i.K = o30Var;
        showDialog(i);
    }

    public final void B5(TLRPC.User user, boolean z) {
        bm bmVar;
        gk3 gk3Var = this.F0;
        bm bmVar2 = null;
        if (gk3Var != null && (bmVar = gk3Var.b0) != null && gk3Var.r0 != null) {
            Long i = lhc.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                bmVar.j(i.longValue(), z);
                bmVar.m(z2, z);
            } else {
                if (user != null) {
                    yg7.s1(gk3Var.f);
                    if (yg7.E2(user)) {
                        if (gk3Var.O0 == null) {
                            gk3Var.O0 = gk3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            gk3Var.O0 = new gi3(ol.M(18.0f), ol.M(18.0f), gk3Var.O0);
                        }
                        Drawable drawable = gk3Var.O0;
                        int i2 = wtb.qi;
                        rl3 rl3Var = gk3Var.f0;
                        uub.x(gk3Var, drawable, i2, rl3Var != null ? rl3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        bmVar.g(gk3Var.O0, z);
                        bmVar.m(false, z);
                    }
                }
                bmVar.g(null, z);
                bmVar.m(false, z);
            }
            bmVar.k(Integer.valueOf(gk3Var.f(wtb.qi)));
            gk3Var.a0.invalidate();
        }
        if (this.F3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = lhc.i(user);
        this.D3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.F3.j(i3.longValue(), z);
            this.F3.m(z3, z);
            if (z3) {
                this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new vi3(this, (byte) 1));
            x6a.s(this.currentAccount);
        } else {
            if (user != null) {
                yg7.s1(this.currentAccount);
                if (yg7.E2(user)) {
                    if (this.M3 == null) {
                        this.M3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.M3 = new wk3(ol.M(18.0f), ol.M(18.0f), this.M3);
                    }
                    Drawable drawable2 = this.M3;
                    int themedColor = getThemedColor(wtb.qi);
                    this.D4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.F3.g(this.M3, z);
                    this.F3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new vi3(this, (byte) 2));
                    x6a.s(this.currentAccount);
                }
            }
            this.F3.g(null, z);
            this.F3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        bm bmVar3 = this.F3;
        int i4 = wtb.qi;
        bmVar3.k(Integer.valueOf(getThemedColor(i4)));
        ln lnVar = this.G3;
        if (lnVar != null) {
            lnVar.setColor(getThemedColor(i4));
        }
        lk3 lk3Var = this.N0;
        if (lk3Var == null || !(lk3Var.getContentView() instanceof x6a)) {
            return;
        }
        tra titleTextView = this.actionBar.getTitleTextView();
        x6a x6aVar = (x6a) this.N0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            bm bmVar4 = this.F3;
            if (rightDrawable == bmVar4) {
                bmVar2 = bmVar4;
            }
        }
        x6aVar.y(bmVar2, titleTextView);
    }

    public final void C2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && nt7.z0(parentActivity)) {
                if (z) {
                    showDialog(new nt7(parentActivity, !h2f.a(), new bj3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    pd pdVar = qj.v(parentActivity, new oi3(this, b)).a;
                    this.V1 = pdVar;
                    showDialog(pdVar);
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
            } else if ((i <= 28 || d21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
                e5();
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
    public final void C4(View view, int i, kc9 kc9Var) {
        kc9 kc9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        s87 s87Var;
        long j2;
        long j3;
        r2a r2aVar;
        jk3 jk3Var;
        long j4;
        long j5;
        int i5;
        s87 s87Var2;
        long E;
        long j6;
        long j7;
        TLRPC.Chat M0;
        boolean z2;
        int i6;
        boolean z3;
        yk3 yk3Var;
        int i7;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i8;
        if (getParentActivity() != null) {
            boolean z4 = kc9Var instanceof cm3;
            if (z4) {
                cm3 cm3Var = (cm3) kc9Var;
                int i9 = cm3Var.h;
                if (i9 == 7 || i9 == 8) {
                    eg7 eg7Var = getMessagesController().N[i9 == 7 ? (char) 0 : (char) 1];
                    if (eg7Var != null) {
                        i7 = eg7Var.a;
                        J = cm3Var.J(i);
                        if (this.E2 == null && cm3Var.n && kc9Var.d(i) == 21) {
                            this.E2.t(this);
                            return;
                        }
                        if (J instanceof TLRPC.User) {
                            if (J instanceof TLRPC.Chat) {
                                j9 = ((TLRPC.Chat) J).id;
                            } else if (J instanceof TLRPC.Dialog) {
                                TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                                i8 = dialog.folder_id;
                                if (dialog instanceof TLRPC.TL_dialogFolder) {
                                    if (this.actionBar.C(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new rl3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.C(null)) {
                                    h5(j8, view);
                                    return;
                                }
                                kc9Var2 = kc9Var;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                s87Var = null;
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
                                        showDialog(new mab(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                kc9Var2 = kc9Var;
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
                                    showDialog(new f06(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (ne2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new f06(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i8 = 0;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                s87Var = null;
                                i4 = i7;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        kc9Var2 = kc9Var;
                        i8 = 0;
                        i2 = i8;
                        z = false;
                        i3 = 0;
                        s87Var = null;
                        i4 = i7;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i7 = 0;
                J = cm3Var.J(i);
                if (this.E2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                kc9Var2 = kc9Var;
                i8 = 0;
                i2 = i8;
                z = false;
                i3 = 0;
                s87Var = null;
                i4 = i7;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                kc9Var2 = kc9Var;
                yk3 yk3Var2 = this.D0;
                if (yk3Var2 == null || kc9Var2 != (r2aVar = yk3Var2.e0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    s87Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = r2aVar.I(i);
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
                        E = uh3.E(encryptedChat.id);
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = encryptedChat;
                        }
                    } else {
                        if (I instanceof s87) {
                            s87Var2 = (s87) I;
                            long B0 = s87.B0(s87Var2.k);
                            int e1 = s87Var2.e1();
                            j = 0;
                            j5 = ne2.c0(getMessagesController().M0(Long.valueOf(-B0))) ? s87.b2(s87Var2.K1, s87Var2.k, true, false) : 0L;
                            yk3 yk3Var3 = this.D0;
                            if (yk3Var3 != null) {
                                r2a r2aVar2 = yk3Var3.e0;
                                r2aVar2.k0.a(r2aVar2.a0);
                            }
                            i5 = e1;
                            j4 = B0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                yk3 yk3Var4 = this.D0;
                                if (yk3Var4 != null && !yk3Var4.e0.K.isEmpty()) {
                                    this.Y.r.setText(str3);
                                    this.Y.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    tp7 tp7Var = new tp7(this, getParentActivity());
                                    tp7Var.C0(str3, true);
                                    tp7Var.show();
                                }
                            } else if (I instanceof fx2) {
                                fx2 fx2Var = (fx2) I;
                                qj.u(this, fx2Var.i, fx2Var.j, (String) fx2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (jk3Var = this.H3) != null && (jk3Var.getFragment() instanceof q5c)) {
                                j4 = -((q5c) this.H3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                s87Var2 = null;
                            }
                            i5 = 0;
                            s87Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.B()) {
                            if (this.actionBar.C("search_dialogs_action_mode") && i5 == 0 && !z) {
                                h5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        s87Var = s87Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    s87Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    s87Var = s87Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.n2) {
                    if (H5(j3)) {
                        if ((!getMessagesController().u2(j3) && !getMessagesController().n2(j3)) || G3(j3)) {
                            ArrayList arrayList = this.K2;
                            if (!arrayList.isEmpty() || (this.T0 == 3 && this.h2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || K2(j3)) {
                                    boolean A2 = A2(j3, view);
                                    yk3 yk3Var5 = this.D0;
                                    if (yk3Var5 != null && kc9Var2 == yk3Var5.e0) {
                                        this.actionBar.r(true);
                                        m3(j3, A2);
                                    }
                                    y5();
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.o2 && getMessagesController().n2(j3)) {
                            Bundle bundle2 = new Bundle(this.arguments);
                            bundle2.putLong("community_id", -j3);
                            rl3 rl3Var = new rl3(bundle2);
                            rl3Var.Z2 = this;
                            rl3Var.E2 = this.E2;
                            presentFragment(rl3Var);
                            return;
                        }
                        if (!this.o2 || ((!getMessagesController().u2(j3) || G3(j3)) && !getMessagesController().B2(j3))) {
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
                        q5c q5cVar = new q5c(bundle3);
                        q5cVar.M0 = this;
                        presentFragment(q5cVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (uh3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (uh3.D(j3)) {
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
                        yk3 yk3Var6 = this.D0;
                        if (yk3Var6 != null) {
                            yk3Var6.e0.Q(this.Y1, tLObject);
                        }
                        this.Z1 = null;
                    }
                } else {
                    f3();
                }
                boolean z5 = (of6.a0 || this.l2 || (ol.P1() && i2 != 0) || !fc6.e(64) || this.a3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (ol.P1() && ((!getMessagesController().u2(j3) || !z5) && this.r2.a == j3 && ((yk3Var = this.D0) == null || kc9Var2 != yk3Var.e0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.r0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (cq1.m(1, fragmentStack) instanceof bw1)) {
                            ((bw1) cq1.m(1, fragmentStack)).ja();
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
                yk3 yk3Var7 = this.D0;
                if (yk3Var7 != null && yk3Var7.B0) {
                    yk3Var7.Q(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().Q3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", xgc.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    loa loaVar = this.E0;
                    if (loaVar == null) {
                        loaVar = new loa(this);
                        this.E0 = loaVar;
                    }
                    presentFragment(new cq6(bundle5, loaVar));
                    return;
                }
                if (this.p2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(ds7.s, new Object[0]);
                        bw1 bw1Var = new bw1(bundle4);
                        C3(bw1Var, s87Var);
                        presentFragment(bw1Var);
                        return;
                    }
                    return;
                }
                this.B3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-j3));
                    TLRPC.Dialog S0 = getMessagesController().S0(j3);
                    boolean V = ne2.V(M02);
                    boolean z6 = S0 != null && S0.view_forum_as_messages;
                    if (this.a3 == j || M02 == null) {
                        z2 = z6;
                        i6 = 0;
                    } else {
                        z2 = z6;
                        i6 = wq2.b(this.currentAccount, -M02.id);
                    }
                    if (i6 == 3) {
                        showDialog(new f06(getParentActivity(), M02, null, this, this.resourceProvider));
                        return;
                    }
                    if (i6 == 4) {
                        wt2.v(null, V ? 2131751887 : 2131751884, b41.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (M02 == null || !(((z3 = M02.monoforum) || M02.forum) && j6 == j)) {
                        if (ne2.Y(M02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", M02.id);
                            presentFragment(new rl3(bundle6));
                            return;
                        }
                        bw1 bw1Var2 = new bw1(bundle4);
                        if (j6 != j) {
                            jr4.a(bw1Var2, nj7.a(j3, j6));
                        }
                        if (z4 && uh3.D(j3) && getMessagesController().R.f(j3) == null) {
                            gw6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.z0;
                            mediaDataController.p1();
                            if (document != null) {
                                bw1Var2.aa = document;
                                bw1Var2.ba = true;
                            }
                        }
                        if (ol.P1()) {
                            jk3 jk3Var2 = this.H3;
                            if (jk3Var2.a != null) {
                                jk3Var2.a();
                            }
                        }
                        C3(bw1Var2, s87Var);
                        presentFragment(bw1Var2);
                        return;
                    }
                    if (z3) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !ne2.A(this.currentAccount, M02, 24));
                        bw1 bw1Var3 = new bw1(bundle4);
                        C3(bw1Var3, s87Var);
                        presentFragment(bw1Var3);
                        return;
                    }
                    if (ne2.a(M02)) {
                        bw1 bw1Var4 = new bw1(bundle4);
                        jr4.a(bw1Var4, nj7.a(-M02.id, getMessagesController().Y3.getLong(my6.n(M02.id, "forumlasttopic"), 1L)));
                        presentFragment(bw1Var4);
                        return;
                    }
                    if (!fc6.e(64) || this.a3 != j) {
                        if (!z2) {
                            presentFragment(new q5c(bundle4));
                            return;
                        }
                        bw1 bw1Var5 = new bw1(bundle4);
                        C3(bw1Var5, s87Var);
                        presentFragment(bw1Var5);
                        return;
                    }
                    if (!z5) {
                        if (!z2) {
                            presentFragment(new q5c(bundle4));
                            return;
                        }
                        bw1 bw1Var6 = new bw1(bundle4);
                        C3(bw1Var6, s87Var);
                        presentFragment(bw1Var6);
                        return;
                    }
                    if (this.l2) {
                        return;
                    }
                    if (z2) {
                        bw1 bw1Var7 = new bw1(bundle4);
                        C3(bw1Var7, s87Var);
                        presentFragment(bw1Var7);
                        return;
                    }
                    jk3 jk3Var3 = this.H3;
                    qk3 qk3Var = jk3Var3.a;
                    if (qk3Var == null || (-qk3Var.a) != j3) {
                        nl3 nl3Var = this.f0[0].a;
                        nl3Var.w3 = 0.0f;
                        nl3Var.x3 = nl3Var.v3;
                        nl3Var.y3 = nl3Var.p3 != 0.0f;
                        qk3 qk3Var2 = new qk3(bundle4);
                        qk3Var2.N0 = this;
                        final jk3 jk3Var4 = this.H3;
                        qo5 parentLayout = getParentLayout();
                        bo boVar = jk3Var4.n;
                        if (!jk3Var4.r) {
                            jk3Var4.x = parentLayout;
                            qk3Var2.onFragmentCreate();
                            qk3Var2.setInPreviewMode(true);
                            qk3Var2.setParentLayout(parentLayout);
                            View performCreateView = qk3Var2.performCreateView(jk3Var4.getContext());
                            qk3Var2.onResume();
                            jk3Var4.b = performCreateView;
                            jk3Var4.addView(performCreateView);
                            final qk3 qk3Var3 = jk3Var4.a;
                            aeb aebVar = qk3Var2.e;
                            jk3Var4.c = aebVar;
                            jk3Var4.addView(aebVar);
                            jk3Var4.a = qk3Var2;
                            as9.R = j;
                            as9.R = -qk3Var2.a;
                            if (qk3Var2.getActionBar() != null) {
                                a actionBar = qk3Var2.getActionBar();
                                jk3Var4.d = actionBar;
                                jk3Var4.addView(actionBar);
                                jk3Var4.d.f1 = new ta9(jk3Var4, (byte) 19);
                            }
                            if (qk3Var3 != null) {
                                final qk3 qk3Var4 = jk3Var4.a;
                                if (lka.c()) {
                                    mva mvaVar = jk3Var4.y;
                                    if (mvaVar != null) {
                                        mvaVar.d();
                                    }
                                    qk3Var4.onTransitionAnimationStart(true, false);
                                    jk3Var4.F = qk3Var3;
                                    jk3Var4.w = true;
                                    boVar.d();
                                    mva mvaVar2 = new mva(new on4(0.0f));
                                    jk3Var4.y = mvaVar2;
                                    mvaVar2.m = cq1.j(1000.0f, 400.0f, 1.0f);
                                    as9.f(qk3Var3, qk3Var4, 0.0f);
                                    jk3Var4.y.b(new f20(jk3Var4, (byte) 13));
                                    jk3Var4.y.a(new ru3() { // from class: yr9
                                        @Override // ru3
                                        public final void a(mva mvaVar3, boolean z7, float f, float f2) {
                                            jk3 jk3Var5 = jk3.this;
                                            if (jk3Var5.y == null) {
                                                return;
                                            }
                                            jk3Var5.y = null;
                                            qk3 qk3Var5 = qk3Var4;
                                            qk3Var5.onTransitionAnimationEnd(true, false);
                                            qk3 qk3Var6 = qk3Var3;
                                            as9.f(qk3Var6, qk3Var5, 1.0f);
                                            jk3Var5.w = false;
                                            jk3Var5.F = null;
                                            qk3Var6.onPause();
                                            qk3Var6.onFragmentDestroy();
                                            jk3Var5.removeView(qk3Var6.getFragmentView());
                                            jk3Var5.removeView(qk3Var6.getActionBar());
                                            jk3Var5.n.e();
                                        }
                                    });
                                    jk3Var4.y.h();
                                } else {
                                    qk3Var4.onTransitionAnimationStart(true, false);
                                    qk3Var4.onTransitionAnimationEnd(true, false);
                                    as9.f(qk3Var3, qk3Var4, 1.0f);
                                    jk3Var4.w = false;
                                    jk3Var4.F = null;
                                    qk3Var3.onPause();
                                    qk3Var3.onFragmentDestroy();
                                    jk3Var4.removeView(qk3Var3.getFragmentView());
                                    jk3Var4.removeView(qk3Var3.getActionBar());
                                    boVar.e();
                                }
                            } else if (!jk3Var4.f) {
                                jk3Var4.f = true;
                                if (lka.c()) {
                                    boVar.d();
                                    jk3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    jk3Var4.e = 0.0f;
                                    jk3Var4.e(true);
                                    jk3Var4.g();
                                    qk3Var2.onTransitionAnimationStart(true, false);
                                    jk3Var4.h.addUpdateListener(new o89(jk3Var4, (byte) 9));
                                    jk3Var4.h.addListener(new zi8((Object) jk3Var4, (Object) qk3Var2, (byte) 11));
                                    jk3Var4.h.setDuration(250L);
                                    jk3Var4.h.setInterpolator(j63.f);
                                    jk3Var4.h.setStartDelay(lka.o() >= 2 ? 50L : 150L);
                                    jk3Var4.h.start();
                                } else {
                                    jk3Var4.e(true);
                                    qk3Var2.onTransitionAnimationStart(true, false);
                                    qk3Var2.onTransitionAnimationEnd(true, false);
                                    jk3Var4.e = 1.0f;
                                    jk3Var4.g();
                                    jk3Var4.d(false);
                                }
                            }
                            qk3Var2.setPreviewDelegate(new ik9(jk3Var4, (byte) 10));
                            WeakHashMap weakHashMap = jnc.a;
                            zmc.c(jk3Var4);
                        }
                    } else {
                        jk3Var3.a();
                    }
                    yk3 yk3Var8 = this.D0;
                    if (yk3Var8 != null) {
                        yk3Var8.R();
                    }
                }
            }
        }
    }

    public final void C5() {
        ek5 ek5Var;
        boolean j5 = getMessagesController().j5();
        if (this.R3 != j5) {
            u5();
            if (!this.R3 && j5 && (ek5Var = this.q0) != null) {
                ek5Var.w();
            }
            this.R3 = j5;
        }
        qs4 qs4Var = this.u0;
        if (qs4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            qs4Var.setImageResource(R.drawable.floating_check);
            this.u0.setContentDescription(of6.M0(2131751311, null));
        } else {
            qs4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.u0.setContentDescription(of6.M0(2131748013, null));
        }
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        if (i == 1) {
            Y2();
            a3();
            d3();
            Q2();
            b3();
            el3 el3Var = this.Y;
            cn0 cn0Var = this.b;
            el3Var.setBlurredBackgroundVisibility(cn0Var.e);
            float a = ure.a(cn0Var.e);
            af0 af0Var = this.d3;
            if (af0Var != null) {
                af0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                this.d3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.w0 != null) {
                float S1 = ol.S1(0.9f, 1.0f, a);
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

    public final void D2(CharSequence charSequence) {
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                gka gkaVar = new gka(getParentActivity(), getResourceProvider());
                this.I2 = gkaVar;
                byte b = 11;
                gkaVar.setLayoutClickListener(new vi3(this, b));
                this.I2.setOnModeChangeListener(new wi3(this, b));
                zj3 zj3Var = this.D1;
                gka gkaVar2 = this.I2;
                if (gkaVar2 == null) {
                    zj3Var.getClass();
                } else {
                    zj3Var.v2 = gkaVar2;
                    zj3Var.addView(gkaVar2, 0, sye.e(-1, 48, 51));
                    zj3Var.V3 = false;
                    zj3Var.T();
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
                    gka gkaVar3 = this.I2;
                    gkaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        gkaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        gka gkaVar4 = this.I2;
                        gkaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            gkaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            this.D1.setOverrideHint(of6.M0(z3() ? 2131754447 : 2131745177, null));
            R2();
            if (this.I2.getMode() != 0) {
                this.D1.n2(false, false);
            }
            z5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D3(int i) {
        us3 us3Var;
        if (Build.VERSION.SDK_INT < 31 || (us3Var = this.q4) == null) {
            return;
        }
        if (a0e.a(i, 4)) {
            int M = ol.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.m4) - ol.M(8.0f);
            int M2 = measuredHeight - ol.M(56.0f);
            int M3 = ol.M(this.L ? 81.0f : 0.0f) + ol.M(48.0f) + this.actionBar.getMeasuredHeight();
            fl3 fl3Var = this.A0;
            boolean z = false;
            int measuredHeight2 = M3 + ((fl3Var == null || fl3Var.getVisibility() != 0) ? 0 : this.A0.getMeasuredHeight());
            ul3 ul3Var = this.L1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((ul3Var == null || ul3Var.getVisibility() != 0) ? 0 : this.L1.getSumHeightOfAllVisibleChild()) + ((int) this.O);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.A4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), ol.V1(this.b.e, sumHeightOfAllVisibleChild, ol.M(30.0f) + measuredHeight3 + (this.a0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.X;
            RectF rectF = this.B4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, fc6.e(262144) ? 0.0f : -ol.M(48.0f));
            } else {
                if (this.D1 != null && this.A1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - F2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, fc6.e(262144) ? 0.0f : -ol.M(48.0f));
                }
                us3Var.g(z ? 2 : 1, this.z4);
            }
            z = true;
            us3Var.g(z ? 2 : 1, this.z4);
        }
        us3Var.e(this.y4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    public final boolean D4(View view, int i, float f, kc9 kc9Var) {
        r2a r2aVar;
        r2a r2aVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof qm3) && kc9Var.d(i) != 21) {
            if (!this.actionBar.B() && !ol.P1() && !this.n2 && (view instanceof mh3)) {
                mh3 mh3Var = (mh3) view;
                if (!getMessagesController().u2(mh3Var.getDialogId()) && !this.H3.c() && mh3Var.b0(f)) {
                    return c5(mh3Var);
                }
            }
            jk3 jk3Var = this.H3;
            if (jk3Var == null || !jk3Var.c()) {
                yk3 yk3Var = this.D0;
                char c = 1;
                if (yk3Var != null && kc9Var == (r2aVar2 = yk3Var.e0)) {
                    Object I = r2aVar2.I(i);
                    yk3 yk3Var2 = this.D0;
                    if (!yk3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = of6.M0(2131752011, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                pdVar.U = of6.a0("ClearSearchSingleChatAlertText", null, 2131752010, jr4.j(this.currentAccount, chat, false));
                            } else {
                                pdVar.U = of6.a0("ClearSearchSingleChatAlertText", null, 2131752010, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                pdVar.U = of6.a0("ClearSearchSingleChatAlertText", null, 2131752010, of6.M0(2131745616, null));
                            } else {
                                pdVar.U = of6.a0("ClearSearchSingleUserAlertText", null, 2131752008, ix2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            pdVar.U = of6.a0("ClearSearchSingleUserAlertText", null, 2131752008, ix2.m(0, X1.first_name, X1.last_name));
                            E = uh3.E(r14.id);
                        }
                        alertDialog$Builder.j(of6.M0(2131752012, null), new h12((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        showDialog(pdVar);
                        TextView textView = (TextView) pdVar.c(-1);
                        if (textView != null) {
                            uub.X(textView, wtb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    yk3Var = yk3Var2;
                }
                if (yk3Var == null || kc9Var != (r2aVar = yk3Var.e0)) {
                    Object J = ((cm3) kc9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || e3()) && H5(dialog.id)) {
                                if (this.T0 != 1 || !e3() || !this.o2 || !getMessagesController().u2(dialog.id)) {
                                    A2(dialog.id, view);
                                    y5();
                                    return true;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -dialog.id);
                                bundle.putBoolean("for_select", true);
                                bundle.putBoolean("forward_to", true);
                                bundle.putBoolean("bot_share_to", this.T0 == 1);
                                bundle.putBoolean("quote", this.P0);
                                bundle.putBoolean("reply_to", this.O0);
                                q5c q5cVar = new q5c(bundle);
                                q5cVar.M0 = this;
                                presentFragment(q5cVar);
                                return false;
                            }
                        } else {
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                B4(view);
                                return false;
                            }
                            if (!this.actionBar.B() || !H3(dialog)) {
                                h5(dialog.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.n2) {
                        C4(view, i, kc9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof k09) || r2aVar.N(i)) ? 0L : ((k09) view).getDialogId();
                    if (dialogId != 0) {
                        h5(dialogId, view);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void D5(float f) {
        float f2;
        float f3;
        float i = Utilities.i(this.z1 * 2.0f, 1.0f, 0.0f);
        gk3 gk3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i;
        gk3Var.setAlpha(f4 * f5);
        if (this.L || this.N) {
            float i2 = Utilities.i((-this.O) / ol.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (this.L || !this.N) {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -r3()) + this.y3)) - ol.M(8.0f));
                this.F0.l(!this.H3.c(), i2);
                if (this.N) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.I0;
                }
            } else {
                this.F0.setTranslationY((-ol.M(81.0f)) - ol.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -r3()) + (-ol.M(81.0f))) - ol.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                gk3 gk3Var2 = this.F0;
                gk3Var2.setClipTop((int) (ol.m - gk3Var2.getY()));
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
        aVar.getTitlesContainer().setPivotY(ol.m);
        this.actionBar.getTitlesContainer().setPivotX(ol.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-ol.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.w3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    @Override // vn4
    public final List E() {
        return Arrays.asList(new un4(of6.M0(2131751605, null)), new un4(of6.M0(2131752033, null), new pi3(this, (byte) 28)), new un4(of6.M0(2131751606, null), new pi3(this, (byte) 29)));
    }

    public final String E2() {
        ArrayList arrayList = this.K2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return of6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(of6.M0(2131745616, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? uh3.k(i2, longValue) : uh3.r(i2, longValue));
            }
        }
        return of6.a0(null, null, 2131745154, sb.toString());
    }

    public final boolean E3() {
        return this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2();
    }

    public final void E4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (xgc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new b23((byte) 12));
        by5 K = by5.K(this, view);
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
                int i3 = wtb.i6;
                Drawable Y = wtb.Y(getThemedColor(i3), 0, 0);
                qub M = uub.M(i3);
                rtb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                uub.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = xgc.h(intValue).f();
                oc0 oc0Var = new oc0((rtb) null);
                oc0Var.q(f);
                dl3 dl3Var = new dl3(this, getParentActivity(), z);
                linearLayout.addView(dl3Var, sye.t(34, 34, 16, 12, 0, 0, 0));
                af0 af0Var = new af0(getParentActivity());
                if (z) {
                    af0Var.setScaleX(0.833f);
                    af0Var.setScaleY(0.833f);
                }
                af0Var.setRoundRadius(ol.M(16.0f));
                af0Var.getImageReceiver().d = intValue;
                af0Var.g(f, oc0Var);
                dl3Var.addView(af0Var, sye.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                uub.X(textView, wtb.j5, getResourceProvider());
                textView.setText(lhc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, sye.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new he((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, sye.o(ds7.F3, 48));
            }
        }
        ShapeDrawable b0 = wtb.b0(ol.M(24.0f), getThemedColor(wtb.d6));
        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
        K.E.set(-ol.M(4.0f), -ol.M(4.0f), -ol.M(4.0f), -ol.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -ol.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void E5(boolean z) {
        a aVar;
        boolean z2;
        wbb v3;
        ArrayList arrayList;
        if (this.F0 == null || this.J != null) {
            return;
        }
        jk3 jk3Var = this.H3;
        if ((jk3Var != null && jk3Var.c()) || this.s3 || (aVar = this.actionBar) == null || aVar.B() || this.n2) {
            return;
        }
        nhb nhbVar = nhb.H2;
        int i = 0;
        if ((nhbVar != null && nhbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
            z = false;
        }
        boolean z3 = !F3() && v3().H();
        if (this.a3 != 0) {
            z2 = false;
        } else if (F3()) {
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
                ofFloat.addUpdateListener(new ze0(this, (byte) 4));
                this.K.addListener(new ei2(this, (byte) 10));
                this.K.setDuration(200L);
                this.K.setInterpolator(j63.f);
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
                ofFloat2.addUpdateListener(new xk3(this, f, z2, q3));
                this.J.addListener(new pk3(this, z2, b));
                this.J.setDuration(200L);
                this.J.setInterpolator(j63.f);
                this.J.start();
                return;
            }
            this.L = z2;
            gk3 gk3Var = this.F0;
            if ((z2 || this.M) && !isInPreviewMode()) {
                i2 = 0;
            }
            gk3Var.setVisibility(i2);
            if (z2) {
                this.A3 = -ol.M(81.0f);
                W4(-q3());
            } else {
                W4(0.0f);
            }
            while (true) {
                ql3[] ql3VarArr = this.f0;
                if (i >= ql3VarArr.length) {
                    break;
                }
                ql3 ql3Var = ql3VarArr[i];
                if (ql3Var != null) {
                    ql3Var.a.requestLayout();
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

    public final int F2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + ol.M(9.0f) + ol.M(7.0f) + ol.M(2.0f));
        }
        long j = this.a3;
        int i = this.m4;
        return j != 0 ? ol.M(72.0f) + i : i + this.o4;
    }

    public final boolean F3() {
        return this.Y2 == 1;
    }

    public final void F4() {
        try {
            ((k79) ((oc0) this.O1.h.getImageReceiver().n0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.h4 == null) {
            sr5 sr5Var = new sr5(0, true, true);
            this.h4 = sr5Var;
            sr5Var.I = true;
            sr5Var.a = this;
            sr5Var.b = new cl3(this);
            getMediaDataController().z();
            getMessagesController().k3();
            getMessagesController().n3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = yg7.s1(this.currentAccount).X1(Long.valueOf(xgc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = xgc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        w22 w22Var = this.h4.c;
        if (w22Var != null) {
            w22Var.O();
        }
        sr5 sr5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        sr5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new pi3(this, (byte) 5), new ri3(this, b), 0);
    }

    public final void F5(int i, boolean z) {
        if (this.A0 == null || this.T0 != 0 || this.n2) {
            return;
        }
        this.U3 = i;
        eg7 x3 = x3();
        this.U3 = -1;
        boolean z2 = false;
        boolean z3 = x3 != null && getMessagesController().T0().size() > 1 && getMessagesController().t2(x3);
        fl3 fl3Var = this.A0;
        if (z && fl3Var.getVisibility() == 0) {
            z2 = true;
        }
        fl3Var.m(z3, z2);
    }

    @Override // sa4
    public final void G(float f, int i) {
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
        if (lka.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = gw6.d0(this.currentAccount).E;
            String p0 = PremiumPreviewFragment.p0(2);
            if (tL_help_premiumPromo != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_help_premiumPromo.video_sections.size()) {
                        i2 = -1;
                        break;
                    } else if (tL_help_premiumPromo.video_sections.get(i2).equals(p0)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    pe4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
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
            if (M0 != null && !ne2.l(M0)) {
                return false;
            }
            i++;
        }
    }

    public final boolean G3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!lhc.w(X1)) {
            return false;
        }
        ArrayList l = yg7.s1(this.currentAccount).h4.l(-X1.id);
        return (l == null || l.isEmpty()) && yg7.s1(this.currentAccount).h4.e(-X1.id);
    }

    public final void G4() {
        if (this.R3) {
            ek5 ek5Var = this.q0;
            if (ek5Var != null) {
                ek5Var.f(true);
            }
            jy n = yg7.s1(this.currentAccount).O1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new i86(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                nhb D = nhb.D(getParentActivity(), this.currentAccount);
                D.y = new ak3(this);
                D.R(null);
                return;
            }
        }
        ek5 ek5Var2 = this.r0;
        if (ek5Var2 != null) {
            if (ek5Var2.W) {
                return;
            } else {
                ol.C2(ek5Var2);
            }
        }
        SpannableStringBuilder O2 = ol.O2(of6.N0("StoriesPremiumHint2").replace('\n', ' '), wtb.xj, 0, new aj3(this, (byte) 16), null);
        ek5 ek5Var3 = new ek5(getParentActivity(), 2);
        ek5Var3.r(8.0f);
        ek5Var3.d = 8000L;
        ek5Var3.j(true);
        ek5Var3.q(true);
        ek5Var3.h = ol.q.x - ol.M(148.0f);
        ek5Var3.u(O2);
        ek5Var3.o(1.0f, -40.0f);
        ek5Var3.i(getThemedColor(wtb.wj));
        this.r0 = ek5Var3;
        ek5Var3.setTranslationY((-this.m4) - this.o4);
        ((ViewGroup) this.fragmentView).addView(this.r0, sye.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
        this.r0.w();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G5(int i, boolean z) {
        RecyclerView recyclerView;
        int i2;
        int childCount;
        int i3;
        int i4 = 131072;
        if (this.U1) {
            int i5 = yg7.s5;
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
                yk3 yk3Var = this.D0;
                recyclerView = yk3Var != null ? yk3Var.b0 : null;
            } else {
                ql3[] ql3VarArr = this.f0;
                if (ql3VarArr != null) {
                    nl3 nl3Var = i6 < ql3VarArr.length ? ql3VarArr[i6].a : null;
                    if (nl3Var != null) {
                        r6 = ql3VarArr[i6].getVisibility() == 0 ? this.f0[i6] : null;
                    }
                    recyclerView = nl3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = yg7.s5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof mh3;
                        ArrayList arrayList = this.K2;
                        if (z2 && (this.D0 == null || recyclerView.getAdapter() != this.D0.e0)) {
                            mh3 mh3Var = (mh3) childAt;
                            int i9 = yg7.s5;
                            if ((i & i4) != 0) {
                                mh3Var.c0(this.actionBar.B(), true);
                                if (this.U1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                mh3Var.e0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (mh3Var.k0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.f0[i6].a() && ol.P1()) {
                                    i2 = i6;
                                    mh3Var.setDialogSelected(mh3Var.getDialogId() == this.r2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    mh3Var.e0(arrayList.contains(Long.valueOf(mh3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof ugc)) {
                                    ((ugc) childAt).i(i);
                                } else if (childAt instanceof k09) {
                                    k09 k09Var = (k09) childAt;
                                    k09Var.z(i);
                                    if (arrayList != null) {
                                        k09Var.x(arrayList.contains(Long.valueOf(k09Var.getDialogId())), false);
                                    }
                                }
                                if (!this.U1 && (childAt instanceof lc9)) {
                                    lc9 lc9Var = (lc9) childAt;
                                    childCount = lc9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = lc9Var.getChildAt(i3);
                                        if (childAt2 instanceof yj5) {
                                            ((yj5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof ugc)) {
                        }
                        if (!this.U1) {
                            lc9 lc9Var2 = (lc9) childAt;
                            childCount = lc9Var2.getChildCount();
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

    public final void H2() {
        int themedColor;
        ro8 ro8Var;
        vj3 vj3Var;
        r2a r2aVar;
        mub mubVar;
        yk3 yk3Var = this.D0;
        if (yk3Var != null && (r2aVar = yk3Var.e0) != null && (mubVar = r2aVar.l0) != null) {
            int childCount = mubVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = mubVar.getChildAt(i);
                if (childAt instanceof yj5) {
                    yj5 yj5Var = (yj5) childAt;
                    oc0 oc0Var = yj5Var.c;
                    boolean D = uh3.D(yj5Var.f);
                    int i2 = yj5Var.h;
                    if (D) {
                        TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(yj5Var.f));
                        yj5Var.e = X1;
                        oc0Var.q(X1);
                    } else {
                        oc0Var.p(yg7.s1(i2).M0(Long.valueOf(-yj5Var.f)));
                        yj5Var.e = null;
                    }
                    yj5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                ql3[] ql3VarArr = this.f0;
                if (i3 >= ql3VarArr.length) {
                    break;
                }
                ql3 ql3Var = ql3VarArr[i3];
                if (ql3Var != null && (vj3Var = ql3Var.n) != null) {
                    vj3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(wtb.G8), true);
            this.actionBar.N(getThemedColor(wtb.E8), false, true);
            this.actionBar.N(getThemedColor(wtb.F8), true, true);
            this.actionBar.O(getThemedColor(wtb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(wtb.qi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.D4) {
                this.D4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            bm bmVar = this.F3;
            if (bmVar != null) {
                bmVar.k(Integer.valueOf(themedColor2));
            }
            ln lnVar = this.G3;
            if (lnVar != null) {
                lnVar.setColor(themedColor2);
            }
        }
        qm3 qm3Var = this.O1;
        if (qm3Var != null) {
            wtb.F1(qm3Var.getBackground(), wtb.w0(null, wtb.i6, false), true);
        }
        r7 r7Var = this.n0;
        if (r7Var != null) {
            r7Var.setIconColor(getThemedColor(wtb.v8));
        }
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.updateColors();
        }
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            gm0 gm0Var = fl3Var.G0;
            if (gm0Var != null) {
                gm0Var.updateColors();
            }
            gp0 gp0Var = fl3Var.A0;
            if (gp0Var != null) {
                gp0Var.e();
            }
            fl3Var.invalidate();
        }
        lk4 lk4Var = this.c0;
        if (lk4Var != null) {
            lk4Var.updateColors();
        }
        yk3 yk3Var2 = this.D0;
        if (yk3Var2 != null && (ro8Var = yk3Var2.s0) != null) {
            ro8Var.c();
        }
        uoc uocVar = this.b0;
        if (uocVar != null) {
            uocVar.updateColors();
        }
        o1a o1aVar = this.a0;
        if (o1aVar != null) {
            o1aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = lo2.o(getThemedColor(wtb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            tb tbVar = this.L0;
            if (!z) {
                tbVar.setForeground(new ColorDrawable(o));
            } else if (((ColorDrawable) tbVar.getForeground()).getColor() != o) {
                ((ColorDrawable) this.L0.getForeground()).setColor(o);
            }
        }
        qs4 qs4Var = this.u0;
        if (qs4Var != null) {
            qs4Var.updateColors();
        }
        qs4 qs4Var2 = this.v0;
        if (qs4Var2 != null) {
            qs4Var2.updateColors();
        }
        int i4 = wtb.d6;
        this.t4.a(getThemedColor(i4));
        ul3 ul3Var = this.L1;
        if (ul3Var != null) {
            ul3Var.updateColors();
        }
        tl3 tl3Var = this.M1;
        if (tl3Var != null) {
            tl3Var.setColor(wtb.w0(null, i4, false));
        }
        xj3 xj3Var = this.J1;
        if (xj3Var != null) {
            xj3Var.updateColors();
        }
        xj3 xj3Var2 = this.H1;
        if (xj3Var2 != null) {
            xj3Var2.updateColors();
        }
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        gk3 gk3Var = this.F0;
        if (gk3Var != null) {
            gk3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(wtb.Xl)) != this.C4) {
            this.C4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        el3 el3Var = this.Y;
        if (el3Var != null) {
            el3Var.updateColors();
        }
    }

    public final boolean H3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.f0[0].s;
            eg7 eg7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.B() || this.actionBar.C(null))) {
                eg7Var = getMessagesController().N[this.f0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (eg7Var == null) {
                return dialog.pinned;
            }
            if (eg7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean H4(ql3 ql3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (ql3Var != null && dialog != null) {
            if (!getMessagesController().p4.containsKey(Long.valueOf(dialog.id))) {
                if (K3(ql3Var)) {
                    return true;
                }
                eg7 s3 = s3(ql3Var);
                if (s3 != null) {
                    int i = s3.g;
                    int i2 = yg7.s5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (uh3.B(j) && (a1 = yg7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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

    public final boolean H5(long j) {
        TLRPC.Chat M0;
        zj3 zj3Var;
        if ((this.U0 <= 1 && ((zj3Var = this.D1) == null || zj3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !uh3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || ne2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        qj.r0(this, of6.M0(2131745025, null), of6.M0(2131745017, null), null);
        return false;
    }

    public final void I2() {
        ol.e3(new pi3(this, (byte) 7), 300L);
    }

    public final boolean I3(int i) {
        if (i == 0) {
            return E3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            if (getMessagesController().t2(getMessagesController().N[i == 8 ? (char) 1 : (char) 0])) {
                return true;
            }
        }
        return false;
    }

    public final boolean I4(ql3 ql3Var) {
        if (ql3Var == null) {
            return false;
        }
        if (K3(ql3Var)) {
            return true;
        }
        eg7 s3 = s3(ql3Var);
        if (s3 != null) {
            int i = s3.g;
            int i2 = yg7.s5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean J2(ql3 ql3Var) {
        if (this.H3.c()) {
            return false;
        }
        int i = (int) (-this.O);
        int q3 = q3();
        int r3 = r3();
        if (i == 0 || i == q3 || i == r3 || !ql3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (r3 >= i || i >= q3) {
            float i2 = this.w3 != 1.0f ? Utilities.i((-this.O) / ol.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.F0.C0;
            wp wpVar = ql3Var.b;
            if (i2 < f) {
                wpVar.z(-i);
                return true;
            }
            wpVar.z(r3 - i);
            return true;
        }
        int M = ol.M(48.0f);
        int i3 = i - r3;
        int i4 = M / 2;
        wp wpVar2 = ql3Var.b;
        if (i3 < i4) {
            wpVar2.z(-i3);
            return true;
        }
        wpVar2.z(M - i3);
        return true;
    }

    public final boolean J3() {
        return this.E2 == null && this.p2 == null;
    }

    public final void J4(int i, long j, TLRPC.Chat chat, boolean z, boolean z2) {
        if (i == 103) {
            getMessagesController().V(1, j, z2);
            return;
        }
        if (chat == null) {
            getMessagesController().V(0, j, z2);
            if (z && z2) {
                getMessagesController().u(j);
            }
        } else if (ne2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().e0(-j, getMessagesController().X1(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (ol.P1()) {
            getNotificationCenter().k(ds7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final boolean K2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 == 15 || i2 == 16 || this.j2 != null || !this.u2) {
            return true;
        }
        if (!uh3.y(j)) {
            if (!uh3.B(j)) {
                return true;
            }
            if (this.V0 == 0 && !this.W0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = of6.M0(2131745311, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            int i3 = this.V0;
            if (i3 == 3) {
                pdVar.U = of6.M0(2131743729, null);
            } else if (i3 != 0) {
                pdVar.U = of6.M0(2131746890, null);
            } else {
                pdVar.U = of6.M0(2131748850, null);
            }
            alertDialog$Builder.g(of6.M0(2131747545, null), null);
            showDialog(pdVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
        if (!ne2.T(M02) || M02.megagroup) {
            return true;
        }
        if (!this.s2) {
            TLRPC.Chat M03 = yg7.s1(this.currentAccount).M0(Long.valueOf(j2));
            if ((ne2.n(M03) || M03.megagroup) && (i = this.V0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M04 = of6.M0(2131745311, null);
        pd pdVar2 = alertDialog$Builder2.a;
        pdVar2.S = M04;
        int i4 = this.V0;
        if (i4 == 3) {
            pdVar2.U = of6.M0(2131743730, null);
        } else if (i4 == 2) {
            pdVar2.U = of6.M0(2131746301, null);
        } else {
            pdVar2.U = of6.M0(2131752406, null);
        }
        alertDialog$Builder2.g(of6.M0(2131747545, null), null);
        showDialog(pdVar2);
        return false;
    }

    public final boolean K3(ql3 ql3Var) {
        return ql3Var != null && I3(ql3Var.s);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void K4(java.util.ArrayList r46, int r47, boolean r48, boolean r49, java.util.HashSet r50) {
        /*
            Method dump skipped, instructions count: 2669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rl3.K4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    public final void L2(boolean z) {
        aq2 aq2Var;
        TLRPC.ChatFull chatFull;
        ul3 ul3Var = this.L1;
        if (ul3Var == null || (aq2Var = this.S1) == null || (chatFull = this.c3) == null) {
            return;
        }
        ul3Var.j(aq2Var, (this.a3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.S1.setTitle(of6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final void L3() {
        a31 a31Var = new a31(getParentActivity(), this.resourceProvider);
        a31Var.h(R.raw.email_check_inbox, new String[0]);
        a31Var.b.setText(of6.M0(2131742355, null));
        t31.g(this, a31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void L4(long j, boolean z, eg7 eg7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean J3;
        int i3 = 0;
        int i4 = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
        int K0 = this.f0[0].c.K0();
        if (eg7Var != null) {
            int i5 = eg7Var.j.get(j, TLObject.FLAG_31);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 > i4 || !z2) {
            z3 = true;
        } else {
            U4(true, true);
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
        if (eg7Var != null) {
            LongSparseIntArray longSparseIntArray = eg7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().E3(eg7Var);
            }
            J3 = true;
        } else {
            J3 = getMessagesController().J3(j, z, null, -1L);
        }
        if (J3) {
            if (z3) {
                if (this.T0 != 10) {
                    B3(false);
                }
                R4(true, false);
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
                ql3 ql3Var = this.f0[0];
                sj3 sj3Var = ql3Var.c;
                if (ql3Var.s == 0 && y3() && this.f0[0].w == 2) {
                    i3 = 1;
                }
                sj3Var.g1(i3, (int) this.O);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                ol.e3(new pi3(this, (byte) 26), 200L);
                return;
            }
        }
        U4(false, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e9, code lost:
    
        if (getMessagesController().U1.get(r14.Y2) != false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0113 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M2(ql3 ql3Var) {
        final boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int K0 = ql3Var.c.K0();
        int M0 = ql3Var.c.M0();
        if (this.j3 || this.o3) {
            return;
        }
        fl3 fl3Var = this.A0;
        if (fl3Var != null && fl3Var.getVisibility() == 0 && this.A0.Q) {
            return;
        }
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            od9 L = ql3Var.a.L(M0);
            boolean z5 = L != null && L.f == 11;
            this.d2 = z5;
            if (z5) {
                B3(false);
            }
        } else {
            this.d2 = false;
        }
        int i2 = ql3Var.s;
        if (i2 == 7 || i2 == 8) {
            ArrayList T0 = getMessagesController().T0();
            int i3 = ql3Var.h;
            if (i3 >= 0 && i3 < T0.size()) {
                int i4 = ((eg7) T0.get(ql3Var.h)).g;
                int i5 = yg7.s5;
                if ((i4 & 128) == 0 && ((abs > 0 && M0 >= o3(this.currentAccount, ql3Var.s, 1, this.U1).size() - 10) || (abs == 0 && !getMessagesController().U1.get(1)))) {
                    boolean z6 = getMessagesController().U1.get(1);
                    boolean z7 = !z6;
                    z = (z6 && getMessagesController().V1.get(1)) ? false : true;
                    z2 = z7;
                    if (abs > 0 || M0 < o3(this.currentAccount, ql3Var.s, this.Y2, this.U1).size() - 10) {
                        if (abs == 0 && ((i = ql3Var.s) == 7 || i == 8 || K3(ql3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z) {
                            ol.d3(new Runnable() { // from class: fj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rl3 rl3Var = rl3.this;
                                    if (z3) {
                                        rl3Var.getMessagesController().c3(rl3Var.Y2, -1, 100, z4, null);
                                    }
                                    if (z) {
                                        rl3Var.getMessagesController().c3(1, -1, 100, z2, null);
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
                            ol.d3(new Runnable() { // from class: fj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rl3 rl3Var = rl3.this;
                                    if (z3) {
                                        rl3Var.getMessagesController().c3(rl3Var.Y2, -1, 100, z4, null);
                                    }
                                    if (z) {
                                        rl3Var.getMessagesController().c3(1, -1, 100, z2, null);
                                    }
                                }
                            });
                        }
                    }
                    z4 = z9;
                    z3 = true;
                    if (z3) {
                    }
                    ol.d3(new Runnable() { // from class: fj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            rl3 rl3Var = rl3.this;
                            if (z3) {
                                rl3Var.getMessagesController().c3(rl3Var.Y2, -1, 100, z4, null);
                            }
                            if (z) {
                                rl3Var.getMessagesController().c3(1, -1, 100, z2, null);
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
        ol.d3(new Runnable() { // from class: fj3
            @Override // java.lang.Runnable
            public final void run() {
                rl3 rl3Var = rl3.this;
                if (z3) {
                    rl3Var.getMessagesController().c3(rl3Var.Y2, -1, 100, z4, null);
                }
                if (z) {
                    rl3Var.getMessagesController().c3(1, -1, 100, z2, null);
                }
            }
        });
    }

    public final void M3(int i) {
        bec G = this.D0.r0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e f0 = os0.f0(i2, j);
            if (f0 == null) {
                f0 = ProfileActivity.Q2(j);
            }
            presentFragment(f0);
            return;
        }
        if (obj instanceof s87) {
            s87 s87Var = (s87) obj;
            Bundle bundle = new Bundle();
            long B0 = s87.B0(s87Var.k);
            TLRPC.Message message = s87Var.k;
            if (B0 >= 0) {
                bundle.putLong("user_id", s87.B0(message));
            } else {
                bundle.putLong("chat_id", -s87.B0(message));
            }
            bundle.putInt("message_id", s87Var.e1());
            bw1 bw1Var = new bw1(bundle);
            C3(bw1Var, s87Var);
            presentFragment(bw1Var);
        }
    }

    public final void M4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(wtb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / ds7.J2));
        this.L0.setBackground(new BitmapDrawable(createBitmap));
        this.L0.setAlpha(0.0f);
        this.L0.setVisibility(0);
        X2();
    }

    public final void N2() {
        getMessagesStorage().getClass();
    }

    public final void N3(int i) {
        Object obj;
        m2a m2aVar = this.D0.r0;
        if (i < m2aVar.a0 || i >= m2aVar.b0) {
            obj = Boolean.FALSE;
        } else {
            bec G = m2aVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = of6.M0(2131754165, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.a0(null, null, 2131754164, "\"" + lhc.r(user) + "\"");
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            alertDialog$Builder.j(of6.M0(2131746035, null), new e92((Object) this, (Object) user, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void N4(boolean z) {
        ql3[] ql3VarArr = this.f0;
        if (ql3VarArr != null && !this.U1) {
            for (ql3 ql3Var : ql3VarArr) {
                if (ql3Var.getVisibility() == 0) {
                    if (z) {
                        qj3 qj3Var = ql3Var.y;
                        qj3Var.D();
                        qj3Var.A = true;
                    }
                    ql3Var.b(z);
                    M2(ql3Var);
                }
            }
        }
        fl3 fl3Var = this.A0;
        if (fl3Var == null || fl3Var.getVisibility() != 0) {
            return;
        }
        this.A0.d();
    }

    public final void O2() {
        if (this.f0 == null) {
            return;
        }
        int F2 = F2();
        int i = 0;
        while (true) {
            ql3[] ql3VarArr = this.f0;
            if (i >= ql3VarArr.length) {
                return;
            }
            ql3 ql3Var = ql3VarArr[i];
            if (ql3Var != null) {
                nl3 nl3Var = ql3Var.a;
                nl3Var.setPadding(0, nl3Var.g3, 0, F2);
            }
            i++;
        }
    }

    public final void O3(ql3 ql3Var, View view, int i) {
        int i2;
        if (view instanceof g95) {
            return;
        }
        boolean z = view instanceof mh3;
        if (z) {
            mh3 mh3Var = (mh3) view;
            if (mh3Var.o2) {
                i5(mh3Var.getDialogId(), view);
                return;
            }
        }
        if (e3()) {
            D4(view, i, 0.0f, ql3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof pqb)) {
            ql3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle l = wt2.l("forImport", true);
            l.putLongArray("result", new long[]{getUserConfig().e()});
            l.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                l.putString("title", string);
            }
            rg5 rg5Var = new rg5(l);
            rg5Var.Z = new tj3(this);
            presentFragment(rg5Var);
            return;
        }
        if ((view instanceof qm3) && ((i2 = ql3Var.s) == 7 || i2 == 8)) {
            am3 am3Var = (am3) ql3Var.d.N.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (am3Var == null || am3Var.a != 17) ? null : am3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                eg7 eg7Var = getMessagesController().N[ql3Var.s - 7];
                if (eg7Var != null) {
                    int i5 = eg7Var.a;
                    hq4 hq4Var = new hq4(this, false);
                    hq4Var.P1 = -1;
                    hq4Var.T1 = "";
                    hq4Var.U1 = new ArrayList();
                    hq4Var.W1 = "";
                    hq4Var.Y1 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    hq4Var.Z1 = arrayList;
                    hq4Var.q2 = -1;
                    hq4Var.t2 = -5;
                    hq4Var.P1 = i5;
                    hq4Var.R1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    hq4Var.X1 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().G0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((eg7) arrayList2.get(i4)).a == i5) {
                                hq4Var.T1 = ((eg7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    hq4Var.V0();
                    showDialog(hq4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.B() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((mh3) view).Z1;
            ol.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        C4(view, i, ql3Var.d);
    }

    public final void O4(ql3 ql3Var) {
        int i;
        if (ql3Var.getVisibility() != 0) {
            return;
        }
        int i2 = ql3Var.d.w;
        if (ql3Var.s == 0 && y3() && ql3Var.a.getChildCount() == 0 && ql3Var.w == 2) {
            ((u86) ql3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        ql3Var.d.getClass();
        ql3Var.d.Q();
        int b = ql3Var.d.b();
        if (b == 1 && i2 == 1 && ql3Var.d.d(0) == 5) {
            ql3Var.b(true);
        } else {
            ql3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                ql3Var.E.b(i2);
            }
        }
        try {
            ql3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? ql3Var.x : null);
        } catch (Exception e) {
            ue4.g(e, true);
        }
        M2(ql3Var);
    }

    public final void P2() {
        ob2 ob2Var = this.A1;
        if (ob2Var != null) {
            ob2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + ol.M(9.0f) + ol.M(7.0f));
        }
    }

    public final void P3() {
        qo5 qo5Var = this.parentLayout;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.T0 != 10) {
            if (yg7.s1(this.currentAccount).w2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(wt2.l("destroyAfterSelect", true)));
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
                arrayList2.add(nj7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.E2.r(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
        }
    }

    public final void P4() {
        boolean z;
        if (this.O == 0.0f || (z = this.L)) {
            return;
        }
        float f = z ? -r3() : 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.I3, f));
        animatorSet.setInterpolator(j63.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Q2() {
        ql3 ql3Var;
        float p3 = p3(true);
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            boolean z = fl3Var.getAlpha() != p3;
            float S1 = ol.S1(0.98f, 1.0f, p3);
            this.A0.setAlpha(p3);
            this.A0.setScaleX(S1);
            this.A0.setScaleY(S1);
            this.A0.setVisibility(p3 > 0.0f ? 0 : 8);
            if (z && (ql3Var = this.f0[0]) != null) {
                ql3Var.a.requestLayout();
            }
        }
        o5();
    }

    public final void Q3() {
        yg7.s1(this.currentAccount).Y3.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q4(int i) {
        vi4 vi4Var;
        fl3 fl3Var = this.A0;
        if (fl3Var == null) {
            s5(true, true);
            fl3Var = this.A0;
            if (fl3Var == null) {
                return;
            }
        }
        int tabsCount = fl3Var.getTabsCount() - 1;
        ArrayList T0 = getMessagesController().T0();
        int i2 = 0;
        while (true) {
            if (i2 >= T0.size()) {
                break;
            }
            if (((eg7) T0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        fl3 fl3Var2 = this.A0;
        if (tabsCount < 0) {
            fl3Var2.getClass();
        } else if (tabsCount < fl3Var2.getTabsCount()) {
            vi4Var = (vi4) fl3Var2.h.get(tabsCount);
            if (vi4Var != null) {
                fl3 fl3Var3 = this.A0;
                ArrayList arrayList = fl3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                fl3Var3.i((vi4) z00.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            ql3[] ql3VarArr = this.f0;
            if (ql3VarArr == null || ql3VarArr.length <= 0 || ql3VarArr[0].h != vi4Var.a) {
                this.A0.i(vi4Var, tabsCount);
                return;
            }
            return;
        }
        vi4Var = null;
        if (vi4Var != null) {
        }
    }

    public final void R2() {
        float f = this.n.e;
        float S1 = ol.S1(0.2f, 1.0f, f);
        bk3 bk3Var = this.E1;
        if (bk3Var != null) {
            bk3Var.setScaleX(S1);
            this.E1.setScaleY(S1);
            this.E1.setAlpha(f);
            this.E1.setVisibility(f > 0.0f ? 0 : 8);
        }
        ob2 ob2Var = this.A1;
        if (ob2Var != null) {
            ob2Var.setAlpha(f);
            this.A1.setVisibility(f > 0.0f ? 0 : 8);
            this.A1.getFadeView().setAlpha(f);
            this.A1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void R3(pd[] pdVarArr) {
        wq2.e(pdVarArr, this, this.currentAccount, this.b3);
    }

    public final void R4(boolean z, boolean z2) {
        jk3 jk3Var = this.H3;
        if (jk3Var == null || !jk3Var.c()) {
            int i = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
            int i2 = (!this.L || z2 || this.F0.g()) ? 0 : -ol.M(81.0f);
            ql3[] ql3VarArr = this.f0;
            if (!z) {
                ql3VarArr[0].c.g1(i, i2);
                P4();
            } else {
                d07 d07Var = ql3VarArr[0].r;
                d07Var.b = 1;
                d07Var.o(i, i2, false, false);
                P4();
            }
        }
    }

    public final void S2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float t3 = 1.0f - t3();
        qs4.d(this.actionBar.getBackButton(), Math.max(this.w3, f * t3 * (1.0f - this.c.e)));
    }

    public final void S3(pd pdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        try {
            pdVar.dismiss();
        } catch (Exception e) {
            ue4.g(e, true);
        }
        if (tLObject == null) {
            qj.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(ds7.v1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
        vt vtVar = new vt((Object) this, j, (byte) 14);
        Pattern pattern = qj.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = xgc.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            uub.X(textView, wtb.j5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((of6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            oc0 oc0Var = new oc0((rtb) null);
            oc0Var.s(ol.M(12.0f));
            af0 af0Var = new af0(parentActivity);
            af0Var.setRoundRadius(ol.M(20.0f));
            frameLayout.addView(af0Var, sye.d(40, 40.0f, (of6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            ig4.w(textView2, wtb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((of6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(of6.M0(2131748991, null));
            boolean z = of6.a0;
            frameLayout.addView(textView2, sye.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, sye.d(-2, -2.0f, (of6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                oc0Var.p(chat);
                af0Var.g(chat, oc0Var);
            } else if (lhc.B(user)) {
                oc0Var.p = 0.8f;
                oc0Var.f(12);
                af0Var.n(null, null, oc0Var, user);
            } else if (user.id == e2) {
                oc0Var.p = 0.8f;
                oc0Var.f(1);
                af0Var.n(null, null, oc0Var, user);
            } else {
                oc0Var.p = 1.0f;
                oc0Var.q(user);
                af0Var.g(user, oc0Var);
            }
            textView.setText(ol.T2(str));
            alertDialog$Builder.j(of6.M0(2131749011, null), new m0(vtVar, (byte) 10));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void S4(String str, boolean z) {
        k5(true, false, true, false);
        c2a c2aVar = this.Z;
        if (c2aVar != null) {
            c2aVar.b(true);
        }
        el3 el3Var = this.Y;
        if (el3Var != null) {
            el3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void T2() {
        qs4.d(this.h0, ttb.C(this.j0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void T3(float f, ValueAnimator valueAnimator) {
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

    public final void T4(float f) {
        this.d0 = f;
        for (ql3 ql3Var : this.f0) {
            nl3 nl3Var = ql3Var.a;
            for (int i = 0; i < nl3Var.getChildCount(); i++) {
                View childAt = nl3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= ql3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void U2() {
        qs4.d(this.g0, ttb.C(lka.q.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void U3() {
        if (this.f0 == null) {
            return;
        }
        if (this.U1 || this.isPaused) {
            this.S3 = true;
            return;
        }
        this.S3 = false;
        getMessagesController().g5(null);
        N4(false);
    }

    public final void U4(boolean z, boolean z2) {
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
        ql3 ql3Var = this.f0[0];
        ql3Var.d.H = z;
        if (z || !z2) {
            return;
        }
        boolean e0 = ql3Var.a.e0();
        ql3[] ql3VarArr = this.f0;
        if (e0) {
            ql3VarArr[0].a.post(new pi3(this, b));
        } else {
            ql3VarArr[0].d.f();
        }
    }

    public final void V2() {
        qs4.d(this.k0, ttb.C(this.T0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - t3(), 1.0f - this.c.e));
        gk3 gk3Var = this.F0;
        if (gk3Var != null) {
            gk3Var.invalidate();
        }
    }

    public final void V3(int i, by5 by5Var) {
        if (this.currentAccount != i) {
            by5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            ll3 ll3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence = this.H2;
            zj3 zj3Var = this.D1;
            CharSequence fieldText = zj3Var != null ? zj3Var.getFieldText() : null;
            launchActivity.N0(i);
            rl3 rl3Var = new rl3(this.arguments);
            rl3Var.E2 = ll3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    rl3Var.Y4(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        rl3Var.H2 = null;
                    } else {
                        rl3Var.H2 = charSequence;
                        rl3Var.G2 = null;
                        rl3Var.F2 = null;
                        if (rl3Var.D1 != null) {
                            rl3Var.D2(fieldText);
                        } else {
                            rl3Var.b4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                rl3Var.F2 = null;
            } else {
                rl3Var.F2 = arrayList;
                rl3Var.G2 = null;
                rl3Var.O2 = false;
                if (rl3Var.D1 != null) {
                    rl3Var.D2(fieldText);
                } else {
                    rl3Var.b4 = fieldText;
                }
            }
            launchActivity.u0(rl3Var, false, true);
        }
    }

    public final void V4(boolean z) {
        ql3 ql3Var;
        if (lka.o() <= 1 || !fc6.e(32768)) {
            return;
        }
        ql3[] ql3VarArr = this.f0;
        if (z) {
            if (ql3VarArr != null && (ql3Var = ql3VarArr[0]) != null) {
                ql3Var.setLayerType(2, null);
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
        if (ql3VarArr != null) {
            int i = 0;
            while (true) {
                ql3[] ql3VarArr2 = this.f0;
                if (i >= ql3VarArr2.length) {
                    break;
                }
                ql3 ql3Var2 = ql3VarArr2[i];
                if (ql3Var2 != null) {
                    ql3Var2.setLayerType(0, null);
                    ql3Var2.setClipChildren(true);
                    ql3Var2.setClipToPadding(true);
                    ql3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        gk3 gk3Var = this.F0;
        if (gk3Var != null) {
            gk3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    public final void W2() {
        qs4.d(this.m0, ttb.C(this.b.e, 1.0f - t3(), 1.0f - this.c.e, this.d.e));
    }

    public final /* synthetic */ void W3() {
        yg7.s1(this.currentAccount).j0(null);
    }

    public final void W4(float f) {
        ql3[] ql3VarArr = this.f0;
        if (ql3VarArr != null) {
            int paddingTop = ql3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                ql3[] ql3VarArr2 = this.f0;
                if (i >= ql3VarArr2.length) {
                    break;
                }
                ql3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.O) {
            return;
        }
        this.O = f;
        t31 t31Var = this.q3;
        if (t31Var != null) {
            t31Var.l();
        }
        if (this.G3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
            ln lnVar = this.G3;
            float f2 = (int) f;
            float f3 = lnVar.f;
            lnVar.h = f2;
            lnVar.setTranslationY(f3 + f2);
            this.G3.setAlpha(yze.a(currentActionBarHeight, 0.0f, 1.0f));
            this.G3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        a3();
        this.fragmentView.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e, dn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        jk3 jk3Var;
        tb tbVar;
        fl3 fl3Var;
        if (!this.s3 && (((jk3Var = this.H3) == null || !jk3Var.c()) && (((tbVar = this.L0) == null || tbVar.getVisibility() != 0) && ((fl3Var = this.A0) == null || !fl3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                fl3 fl3Var2 = this.A0;
                boolean z2 = fl3Var2 == null || fl3Var2.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getFirstTabId();
                fl3 fl3Var3 = this.A0;
                boolean z3 = fl3Var3 == null || fl3Var3.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getLastTabId();
                lka.m(this.currentAccount);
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
        tb tbVar;
        boolean z = !this.l2 && ((tbVar = this.L0) == null || tbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8);
        zo3 zo3Var = this.K3;
        if (zo3Var != null) {
            ((en6) zo3Var.b).F.a(z, true);
        }
    }

    public final /* synthetic */ void X3() {
        if (this.h4.g()) {
            yg7.s1(this.currentAccount).u4(0L, "USERPIC_SETUP");
            q5();
        }
    }

    public final void X4(float f) {
        this.z1 = f;
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (lka.o() != 0) {
            fc6.e(32768);
        }
        o5();
    }

    public final void Y2() {
        S2();
        qs4.d(this.l0, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e));
        T2();
        W2();
        U2();
        V2();
    }

    public final void Y3(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        if (i != 102) {
            K4(arrayList, i, false, false, null);
            return;
        }
        getMessagesController().j0 = true;
        K4(arrayList, i, false, false, z ? hashSet : null);
        yg7 messagesController = getMessagesController();
        messagesController.j0 = false;
        messagesController.getNotificationCenter().k(ds7.r, Boolean.TRUE);
        getMessagesController().H(this.Y2);
        int i2 = this.Y2;
        if (i2 == 0 || o3(this.currentAccount, this.f0[0].s, i2, false).size() != 0) {
            return;
        }
        this.f0[0].a.setEmptyView(null);
        this.f0[0].x.setVisibility(4);
        finishFragment();
    }

    public final void Y4(CharSequence charSequence, String str) {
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

    public final void Z2() {
        String M0 = of6.M0(t3() > 0.5f ? 2131745421 : 2131745528, null);
        this.Y.r.setContentDescription(M0);
        this.Y.r.setHint(M0);
    }

    public final void Z3(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        A3(false);
        if (i == 103 && ne2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || ne2.t0(chat2)) {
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
            U4(true, true);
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
            w3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new Runnable() { // from class: dj3
                @Override // java.lang.Runnable
                public final void run() {
                    rl3.this.J4(i, j, chat2, z, z2);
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
                U4(false, true);
                return;
            }
            arrayList.remove(i2);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void Z4(float f) {
        if (lka.o() <= 0) {
            boolean z = d21.a;
            return;
        }
        if (this.d4 != f) {
            boolean z2 = true;
            if (lka.o() > 1 && fc6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-ol.M(40.0f));
                gk3 gk3Var = this.F0;
                if (gk3Var != null) {
                    gk3Var.setTranslationX(f2);
                }
                el3 el3Var = this.Y;
                if (el3Var != null) {
                    el3Var.setTranslationX(f2);
                }
                jk3 jk3Var = this.H3;
                if (jk3Var == null || jk3Var.getFragmentView() == null || this.E) {
                    return;
                }
                this.H3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -ol.M(4.0f);
            float f4 = 1.0f - this.d4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            gk3 gk3Var2 = this.F0;
            if (gk3Var2 != null) {
                gk3Var2.setScaleX(f6);
                this.F0.setScaleY(f6);
                this.F0.setTranslationX(f5);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            el3 el3Var2 = this.Y;
            if (el3Var2 != null) {
                el3Var2.setTranslationX(f5);
                this.Y.setScaleX(f6);
                this.Y.setScaleY(f6);
            }
            jk3 jk3Var2 = this.H3;
            if (jk3Var2 == null || jk3Var2.getFragmentView() == null) {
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

    public final void a3() {
        if (this.Y == null) {
            return;
        }
        float a = 1.0f - yze.a(((-this.O) - r3()) / ol.M(48.0f), 0.0f, 1.0f);
        float max = (this.T0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.w3, this.h.e)) * Math.max(this.b.e, (1.0f - t3()) * a);
        this.Y.setAlpha(max);
        this.Y.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final /* synthetic */ void a4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", xgc.h(this.currentAccount).e());
        presentFragment(new bw1(bundle));
    }

    public final void a5(ql3 ql3Var, float f) {
        if (this.U != f) {
            this.U = f;
            byte b = 0;
            if (f == 0.0f) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            ql3Var.a.setViewsOffset(f);
            ql3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= ol.M(90.0f) || this.V) {
                return;
            }
            gk3 gk3Var = this.F0;
            ValueAnimator valueAnimator = gk3Var.I0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                gk3Var.i(gk3Var.q0, true);
                this.V = true;
                getOrCreateStoryViewer().u(new aj3(this, b));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.Zk));
        hashSet.add(Integer.valueOf(wtb.Yk));
        hashSet.add(Integer.valueOf(wtb.dl));
        hashSet.add(Integer.valueOf(wtb.cl));
        hashSet.add(Integer.valueOf(wtb.bl));
        hashSet.add(Integer.valueOf(wtb.al));
        hashSet.add(Integer.valueOf(wtb.Ti));
        hashSet.add(Integer.valueOf(wtb.g8));
        hashSet.add(Integer.valueOf(wtb.Ne));
        hashSet.add(Integer.valueOf(wtb.Jj));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.Me));
        hashSet.add(Integer.valueOf(wtb.Le));
        hashSet.add(Integer.valueOf(wtb.Ke));
        hashSet.add(Integer.valueOf(wtb.Je));
        hashSet.add(Integer.valueOf(wtb.yj));
        hashSet.add(Integer.valueOf(wtb.wj));
        hashSet.add(Integer.valueOf(wtb.xj));
        hashSet.add(Integer.valueOf(wtb.T8));
        hashSet.add(Integer.valueOf(wtb.f9));
        hashSet.add(Integer.valueOf(wtb.W8));
        hashSet.add(Integer.valueOf(wtb.V8));
        hashSet.add(Integer.valueOf(wtb.U8));
        hashSet.add(Integer.valueOf(wtb.S9));
        hashSet.add(Integer.valueOf(wtb.R9));
        hashSet.add(Integer.valueOf(wtb.g9));
        hashSet.add(Integer.valueOf(wtb.m9));
        hashSet.add(Integer.valueOf(wtb.Zl));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.e9));
        hashSet.add(Integer.valueOf(wtb.d9));
        hashSet.add(Integer.valueOf(wtb.c9));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.M7));
        hashSet.add(Integer.valueOf(wtb.N7));
        hashSet.add(Integer.valueOf(wtb.h9));
        hashSet.add(Integer.valueOf(wtb.n9));
        hashSet.add(Integer.valueOf(wtb.l9));
        hashSet.add(Integer.valueOf(wtb.Y8));
        hashSet.add(Integer.valueOf(wtb.o9));
        hashSet.add(Integer.valueOf(wtb.j9));
        hashSet.add(Integer.valueOf(wtb.k9));
        hashSet.add(Integer.valueOf(wtb.L7));
        hashSet.add(Integer.valueOf(wtb.b8));
        hashSet.add(Integer.valueOf(wtb.a8));
        hashSet.add(Integer.valueOf(wtb.Z7));
        hashSet.add(Integer.valueOf(wtb.Y7));
        hashSet.add(Integer.valueOf(wtb.X7));
        hashSet.add(Integer.valueOf(wtb.W7));
        hashSet.add(Integer.valueOf(wtb.V7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.K7));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.p6));
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.k7));
        hashSet.add(Integer.valueOf(wtb.qk));
        hashSet.add(Integer.valueOf(wtb.Z5));
        hashSet.add(Integer.valueOf(wtb.B9));
        hashSet.add(Integer.valueOf(wtb.z9));
        hashSet.add(Integer.valueOf(wtb.A9));
        hashSet.add(Integer.valueOf(wtb.y9));
        hashSet.add(Integer.valueOf(wtb.x9));
        hashSet.add(Integer.valueOf(wtb.w9));
        hashSet.add(Integer.valueOf(wtb.v9));
        hashSet.add(Integer.valueOf(wtb.u9));
        hashSet.add(Integer.valueOf(wtb.t9));
        hashSet.add(Integer.valueOf(wtb.s9));
        hashSet.add(Integer.valueOf(wtb.r9));
        hashSet.add(Integer.valueOf(wtb.q9));
        hashSet.add(Integer.valueOf(wtb.p9));
        hashSet.add(Integer.valueOf(wtb.i9));
        hashSet.add(Integer.valueOf(wtb.Z8));
        hashSet.add(Integer.valueOf(wtb.X8));
        hashSet.add(Integer.valueOf(wtb.b9));
        hashSet.add(Integer.valueOf(wtb.a9));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.U9));
        hashSet.add(Integer.valueOf(wtb.T9));
        hashSet.add(Integer.valueOf(wtb.yi));
        hashSet.add(Integer.valueOf(wtb.I5));
        hashSet.add(Integer.valueOf(wtb.E8));
        hashSet.add(Integer.valueOf(wtb.G8));
    }

    public final void b3() {
        if (this.a0 != null) {
            float f = (this.b0 != null ? 1.0f : 0.0f) * this.b.e;
            float S1 = ol.S1(0.98f, 1.0f, f);
            this.a0.setScaleX(S1);
            this.a0.setScaleY(S1);
            this.a0.setAlpha(f);
            this.a0.setVisibility(f > 0.0f ? 0 : 8);
        }
        uoc uocVar = this.b0;
        cn0 cn0Var = this.s;
        if (uocVar != null) {
            float f2 = 1.0f - cn0Var.e;
            uocVar.setAlpha(f2);
            this.b0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        lk4 lk4Var = this.c0;
        if (lk4Var != null) {
            float f3 = cn0Var.e;
            lk4Var.setAlpha(f3);
            this.c0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        gw6 d0 = gw6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new tb7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void b5() {
        getContactsController().B();
        ks ksVar = new ks(getParentActivity(), this.currentAccount, getResourceProvider(), new ui3(this, r1, (byte) 1), new bf3(r1, (byte) 2));
        ky0 i = np8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = ksVar;
        i.S0 = (byte) 49;
        i.show();
        ky0[] ky0VarArr = {i};
        i.I(wtb.h5);
    }

    public final void c3(boolean z) {
        if (this.D0 == null || this.actionBar == null) {
            return;
        }
        int i = ol.n;
        int measuredHeight = this.actionBar.getMeasuredHeight() + ol.M(this.a) + (this.b0 != null ? ol.M(50.0f) : 0);
        ul3 ul3Var = this.L1;
        int c = measuredHeight + (ul3Var != null ? (int) ul3Var.c(ol.M(7.0f)) : 0);
        yk3 yk3Var = this.D0;
        SparseArray sparseArray = yk3Var.h;
        yk3Var.X0 = c;
        yk3Var.Y0 = i;
        r1a r1aVar = yk3Var.b0;
        if (z) {
            r1aVar.x1(0, c, 0, i);
        } else {
            r1aVar.setPadding(0, c, 0, i);
        }
        yk3Var.P0.j(yk3Var.X0, yk3Var.Y0, z);
        l2a l2aVar = yk3Var.c0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) l2aVar.getLayoutParams();
        int i2 = marginLayoutParams.topMargin;
        int i3 = yk3Var.X0;
        if (i2 != i3 || marginLayoutParams.bottomMargin != yk3Var.Y0) {
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.bottomMargin = yk3Var.Y0;
            l2aVar.requestLayout();
        }
        y2a.P(yk3Var.i0, yk3Var.l0, yk3Var.X0, yk3Var.Y0, z);
        y2a.P(yk3Var.n0, yk3Var.q0, yk3Var.X0, yk3Var.Y0, z);
        y2a.P(yk3Var.u0, yk3Var.x0, yk3Var.X0, yk3Var.Y0, z);
        ro8 ro8Var = yk3Var.s0;
        int i4 = yk3Var.X0;
        int i5 = yk3Var.Y0;
        ro8Var.setClipToPadding(false);
        pfc pfcVar = ro8Var.c;
        ro8Var.K = z;
        ro8Var.setPadding(0, i4, 0, i5);
        if (z) {
            pfcVar.x1(0, i4, 0, i5);
        } else {
            pfcVar.setPadding(0, i4, 0, i5);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) pfcVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i4;
        marginLayoutParams2.bottomMargin = -i5;
        ro8Var.K = false;
        k1a k1aVar = yk3Var.J0;
        if (k1aVar != null) {
            k1aVar.b(yk3Var.X0, yk3Var.Y0, z);
        }
        int size = sparseArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) sparseArray.valueAt(i6);
            if (view instanceof tj4) {
                ((tj4) view).j(yk3Var.X0, yk3Var.Y0, z);
            }
        }
        for (int i7 = 0; i7 < yk3Var.getChildCount(); i7++) {
            if (yk3Var.getChildAt(i7) instanceof tj4) {
                ((tj4) yk3Var.getChildAt(i7)).j(yk3Var.X0, yk3Var.Y0, z);
            }
        }
    }

    public final /* synthetic */ void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = yg7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new co0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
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
    public final boolean c5(mh3 mh3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        int i;
        LinearLayout linearLayout;
        rl3 rl3Var;
        char c;
        long j3;
        eg7 eg7Var;
        boolean[] zArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        Object[] objArr;
        ?? r5;
        rl3 rl3Var2;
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
        rk3 rk3Var;
        a8 a8Var;
        boolean z6;
        final rl3 rl3Var3 = this;
        int i9 = ds7.s;
        boolean Y = ne2.Y(mh3Var.h2);
        byte b2 = 0;
        if (!mh3Var.X()) {
            long dialogId = mh3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = mh3Var.getMessageId();
            if (!uh3.B(dialogId)) {
                if (uh3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (rl3Var3.a3 == 0 || ((b = wq2.b(rl3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat M0 = rl3Var3.getMessagesController().M0(Long.valueOf(-dialogId));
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
                boolean z7 = rl3Var3.a3 == j && rl3Var3.getMessagesController().l4.R0.f && rl3Var3.getMessagesController().L0 && rl3Var3.getMessagesController().G0 != null && rl3Var3.getMessagesController().G0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(rl3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    rk3 rk3Var2 = new rk3(rl3Var3.getParentActivity(), b2);
                    LinearLayout linearLayout3 = new LinearLayout(rl3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    rk3Var2.addView(linearLayout3);
                    int size = rl3Var3.getMessagesController().G0.size();
                    int i10 = 0;
                    a8 a8Var2 = null;
                    while (i10 < size) {
                        final eg7 eg7Var2 = (eg7) rl3Var3.getMessagesController().G0.get(i10);
                        if (eg7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                            final boolean a = eg7Var2.a(k5.a(rl3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList y0 = vj4.y0(rl3Var3, eg7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            a8 a8Var3 = new a8(2, null, rl3Var3.getParentActivity(), false, false);
                            a8Var3.setChecked(a);
                            String str = eg7Var2.b;
                            TextPaint paint = a8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            i7 = size;
                            Spannable B5 = s87.B5(sx3.m(str, paint.getFontMetricsInt(), false, null, 0), eg7Var2.c, a8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            a8Var3.setEmojiCacheType(eg7Var2.n ? 26 : 0);
                            a8Var3.j(B5, 0, new iq4(rl3Var3.getParentActivity(), R.drawable.msg_folders, eg7Var2.m));
                            a8Var3.getTextView().setEmojiColor(rl3Var3.getThemedColor(wtb.Fi));
                            a8Var3.setMinimumWidth(ds7.p2);
                            z5 = Y;
                            i8 = i10;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            arrayList2 = arrayList4;
                            rk3Var = rk3Var2;
                            a8Var = a8Var3;
                            z6 = z7;
                            dialogId = j5;
                            a8Var.setOnClickListener(new View.OnClickListener() { // from class: jj3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    eg7 eg7Var3 = eg7Var2;
                                    LongSparseIntArray longSparseIntArray = eg7Var3.j;
                                    rl3 rl3Var4 = rl3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = y0;
                                    long j7 = j5;
                                    if (z8) {
                                        eg7Var3.h.remove(Long.valueOf(j7));
                                        eg7Var3.i.add(Long.valueOf(j7));
                                        gi4.z0(eg7Var3, eg7Var3.g, eg7Var3.b, eg7Var3.c, eg7Var3.n, eg7Var3.m, eg7Var3.h, eg7Var3.i, longSparseIntArray, false, false, true, true, false, rl3Var4, null);
                                        rl3Var4.w3().k(j7, 21, Integer.valueOf(arrayList6.size()), eg7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                eg7Var3.i.remove(arrayList6.get(i11));
                                            }
                                            eg7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            gi4.z0(eg7Var3, eg7Var3.g, eg7Var3.b, eg7Var3.c, eg7Var3.n, eg7Var3.m, eg7Var3.h, eg7Var3.i, longSparseIntArray, false, false, true, true, false, rl3Var4, null);
                                            eg7Var3 = eg7Var3;
                                        }
                                        rl3Var4.w3().k(j6, 20, Integer.valueOf(arrayList5.size()), eg7Var3, null, null);
                                    }
                                    rl3Var4.A3(true);
                                    rl3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(a8Var);
                            rl3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            rk3Var2 = rk3Var;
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
                        rk3Var = rk3Var2;
                        z6 = z7;
                        dialogId = j5;
                        rl3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        rk3Var2 = rk3Var;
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
                    rk3 rk3Var3 = rk3Var2;
                    if (a8Var4 != null) {
                        a8Var4.n(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    } else {
                        j8 j8Var = new j8(wtb.H8, getResourceProvider(), getParentActivity());
                        j8Var.setTag(R.id.fit_width_tag, 1);
                        a8 a8Var5 = new a8(getParentActivity(), true, false);
                        a8Var5.j(of6.M0(2131753741, null), R.drawable.ic_ab_back, null);
                        a8Var5.setMinimumWidth(ds7.p2);
                        a8Var5.setOnClickListener(new kj3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr6, (byte) 0));
                        linearLayout2.addView(a8Var5);
                        linearLayout2.addView(j8Var, sye.o(-1, 8));
                        linearLayout2.addView(rk3Var3);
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
                    a8Var6.j(of6.M0(2131750769, null), R.drawable.msg_addfolder, null);
                    a8Var6.setMinimumWidth(ds7.p2);
                    a8Var6.setOnClickListener(new ig3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new dv2(objArr3, (byte) 25));
                }
                if (z) {
                    rl3Var = this;
                    c = 0;
                } else {
                    a8 a8Var7 = new a8(getParentActivity(), !z2, false);
                    if (mh3Var.getHasUnread()) {
                        a8Var7.j(of6.M0(2131748424, null), R.drawable.msg_markread, null);
                    } else {
                        a8Var7.j(of6.M0(2131748423, null), R.drawable.msg_markunread, null);
                    }
                    a8Var7.setMinimumWidth(ds7.p2);
                    rl3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    a8Var7.setOnClickListener(new kg(rl3Var, mh3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(a8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) rl3Var.getMessagesController().R.f(dialogId);
                int i11 = rl3Var.f0[c].s;
                boolean z8 = (i11 == 7 || i11 == i) && (!rl3Var.actionBar.B() || rl3Var.actionBar.C(null));
                if (z8) {
                    j3 = dialogId;
                    eg7Var = rl3Var.getMessagesController().N[rl3Var.f0[0].s == i ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    eg7Var = null;
                }
                if (rl3Var.H3(dialog)) {
                    zArr = zArr2;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    objArr = objArr3;
                    r5 = 0;
                } else {
                    ArrayList W0 = rl3Var.getMessagesController().W0(rl3Var.Y2);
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
                            if (!rl3Var.H3(dialog2)) {
                                i6 = size2;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                                objArr2 = objArr3;
                                if (!rl3Var.getMessagesController().F2(dialog2.id, false)) {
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
                                if (uh3.B(dialog2.id)) {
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
                    if (dialog == null || rl3Var.H3(dialog)) {
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                    } else {
                        boolean B = uh3.B(j3);
                        int i15 = !B ? 1 : 0;
                        if (eg7Var == null || !eg7Var.h.contains(Long.valueOf(j3))) {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 0;
                        } else {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 1;
                        }
                    }
                    int f = (!z4 || eg7Var == null) ? (rl3Var.Y2 == 0 && eg7Var == null) ? rl3Var.getUserConfig().p() ? rl3Var.getMessagesController().l4.i1.f() : rl3Var.getMessagesController().l4.h1.f() : rl3Var.getUserConfig().p() ? rl3Var.getMessagesController().e3 : rl3Var.getMessagesController().d3 : 100 - eg7Var.h.size();
                    boolean z9 = i4 + i14 <= f && (i5 + i13) - i3 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                    objArr = objArr2;
                }
                if (zArr[r5]) {
                    a8 a8Var8 = new a8(rl3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (rl3Var.H3(dialog)) {
                        a8Var8.j(of6.M0(2131743485, null), R.drawable.msg_unpin, null);
                    } else {
                        a8Var8.j(of6.M0(2131746959, null), R.drawable.msg_pin, null);
                    }
                    a8Var8.setMinimumWidth(ds7.p2);
                    long j7 = j3;
                    vo0 vo0Var = new vo0(rl3Var, eg7Var, dialog, j7, (byte) 2);
                    rl3Var2 = rl3Var;
                    j4 = j7;
                    a8Var8.setOnClickListener(vo0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var8);
                } else {
                    rl3Var2 = rl3Var;
                    j4 = j3;
                }
                if (uh3.D(j4) && lhc.D(rl3Var2.getMessagesController().X1(Long.valueOf(j4)))) {
                    z3 = true;
                    i2 = 0;
                } else {
                    a8 a8Var9 = new a8(rl3Var2.getParentActivity(), false, false);
                    if (rl3Var2.getMessagesController().p2(j4, 0L, null)) {
                        a8Var9.j(of6.M0(2131743490, null), R.drawable.msg_unmute, null);
                    } else {
                        a8Var9.j(of6.M0(2131748057, null), R.drawable.msg_mute, null);
                    }
                    a8Var9.setMinimumWidth(ds7.p2);
                    z3 = true;
                    a8Var9.setOnClickListener(new kz(rl3Var2, j4, true ? 1 : 0));
                    i2 = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var9);
                }
                if (z) {
                    if (rl3Var2.p2 != null) {
                        rl3Var2.getNotificationCenter().k(i9, new Object[i2]);
                    }
                    rl3Var2.M4();
                    rl3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    rl3 rl3Var4 = new rl3(bundle2);
                    Point point = ol.q;
                    if (point.x > point.y) {
                        objArr[0] = rl3Var4;
                        rl3Var2.presentFragmentAsPreview(rl3Var4);
                        return false;
                    }
                    objArr[0] = rl3Var4;
                    rl3Var2.presentFragmentAsPreviewWithMenu(rl3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                    return false;
                }
                a8 a8Var10 = new a8(rl3Var2.getParentActivity(), i2, z3);
                a8Var10.setIconColor(rl3Var2.getThemedColor(wtb.p7));
                int i16 = wtb.q7;
                a8Var10.setTextColor(rl3Var2.getThemedColor(i16));
                a8Var10.h(0.12f, i16);
                a8Var10.j(of6.M0(2131751555, null), R.drawable.msg_delete, null);
                a8Var10.setMinimumWidth(ds7.p2);
                a8Var10.setOnClickListener(new ig3(rl3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(a8Var10);
                if (!rl3Var2.getMessagesController().C(bundle, rl3Var2, null, null)) {
                    return false;
                }
                if (rl3Var2.p2 != null) {
                    rl3Var2.getNotificationCenter().k(i9, new Object[0]);
                }
                rl3Var2.M4();
                rl3Var2.parentLayout.setHighlightActionButtons(true);
                bw1 bw1Var = new bw1(bundle);
                Point point2 = ol.q;
                if (point2.x > point2.y) {
                    objArr[0] = bw1Var;
                    rl3Var2.presentFragmentAsPreview(bw1Var);
                    return true;
                }
                objArr[0] = bw1Var;
                rl3Var2.presentFragmentAsPreviewWithMenu(bw1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                bw1Var.ia = true;
                try {
                    bw1Var.p1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (mh3Var.getCurrentDialogFolderId() == 1) {
            B4(mh3Var);
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        fl3 fl3Var;
        if (this.H3.c()) {
            return false;
        }
        return this.T0 != 3 || (fl3Var = this.A0) == null || fl3Var.getVisibility() != 0 || this.A0.L <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.H3.c()) {
            return super.closeLastFragment();
        }
        this.H3.a();
        yk3 yk3Var = this.D0;
        if (yk3Var == null) {
            return true;
        }
        yk3Var.R();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        u20 u20Var = new u20(this, context, this.resourceProvider, (byte) 1);
        u20Var.setAllowOverlayTitle(true);
        u20Var.H0 = true;
        if (u20Var.G0 == null) {
            b6 b6Var = new b6(u20Var.getContext(), (byte) 0);
            u20Var.G0 = b6Var;
            u20Var.addView(b6Var);
        }
        uub.l(u20Var, 3, wtb.t8, getResourceProvider());
        uub.a(u20Var, wtb.z8, getResourceProvider(), true);
        uub.l(u20Var, 1, wtb.v8, getResourceProvider());
        uub.b(u20Var, wtb.y8, getResourceProvider(), true);
        if (u20Var.A1 == null) {
            c6 c6Var = new c6(u20Var, u20Var.getContext(), u20Var.K0, u20Var.P0);
            u20Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            u20Var.addView(u20Var.A1);
        }
        u20Var.getAdditionalSubTitleOverlayContainer().setTranslationX(ol.M(4.0f));
        u20Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-ol.M(3.0f));
        if (!this.inPreviewMode && (!ol.P1() || this.Y2 == 0 || F3())) {
            return u20Var;
        }
        u20Var.setOccupyStatusBar(false);
        return u20Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bd3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c26  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c4f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c91  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ca7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0ccf  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d86  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0de4  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e1b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0da0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c57  */
    /* JADX WARN: Type inference failed for: r0v100, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r0v178, types: [lc9, nl3] */
    /* JADX WARN: Type inference failed for: r0v27, types: [ob2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v12, types: [lc9, nl3] */
    /* JADX WARN: Type inference failed for: r12v13, types: [lc9, nl3] */
    /* JADX WARN: Type inference failed for: r12v14, types: [androidx.recyclerview.widget.RecyclerView, nl3] */
    /* JADX WARN: Type inference failed for: r3v18, types: [l7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v281, types: [android.view.ViewGroup, r7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v22, types: [im0] */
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
        bw1 bw1Var;
        fl3 fl3Var;
        el3 el3Var;
        el3 el3Var2;
        ul3 ul3Var;
        ll3 ll3Var;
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
        ol.d3(new yg1(context2, b2));
        this.P1 = null;
        this.N1 = null;
        this.O1 = null;
        this.S1 = null;
        this.L1 = null;
        r6 w = this.actionBar.w();
        w.setTranslationX(-ol.M(5.0f));
        r7 a = w.a(0, R.drawable.outline_header_search);
        a.N();
        this.k0 = a;
        a.setOnClickListener(new vi3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.T0 == 2 || (F3() && o3(this.currentAccount, this.T0, this.Y2, false).isEmpty())) {
            this.k0.setVisibility(8);
        }
        this.k0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.n2 && this.p2 == null && this.Y2 == 0 && this.a3 == 0) {
            int i2 = wtb.t8;
            int themedColor = getThemedColor(i2);
            int i3 = wtb.v8;
            r7 r7Var = new r7(context2, themedColor, getThemedColor(i3));
            this.n0 = r7Var;
            r7Var.setText(of6.L0(2131751311).toUpperCase());
            if (this.n0.getTextView() != null) {
                uub.X(this.n0.getTextView(), i3, getResourceProvider());
            }
            r7 r7Var2 = this.n0;
            uub.R(r7Var2, r7Var2.getBackground(), null, uub.M(i2), getResourceProvider());
            this.actionBar.addView(this.n0, sye.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.n0.setOnClickListener(new vi3(this, b4));
            this.n0.setAlpha(0.0f);
            this.n0.setVisibility(8);
            this.o0 = new l29(context2);
            a8 a8Var = new a8(this.resourceProvider, context2, false, true);
            this.p0 = a8Var;
            a8Var.setItemHeight(56);
            this.p0.j(of6.L0(2131748348), 0, this.o0);
            this.p0.setContentDescription(of6.L0(2131746315));
            r7 a2 = w.a(1, R.drawable.outline_header_lock_24);
            this.g0 = a2;
            a2.setContentDescription(of6.L0(2131754808));
            ?? d = w.d(3, new ColorDrawable(0));
            this.h0 = d;
            ps3 ps3Var = new ps3(context2, this.currentAccount);
            this.i0 = ps3Var;
            d.addView(ps3Var);
            this.h0.setContentDescription(of6.L0(2131751300));
            this.h0.setVisibility(8);
            w5(false, false);
        }
        el3 el3Var3 = new el3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.Y = el3Var3;
        el3Var3.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        if (this.T0 == 0) {
            r7 a3 = w.a(-47, R.drawable.avd_speed);
            this.m0 = a3;
            ol.C2(a3);
            this.m0.setOnClickListener(new vi3(this, b3));
            this.Y.a(this.m0);
            this.Y.updateColors();
        }
        byte b6 = 5;
        this.Y.setCloseButtonOnClickListener(new aj3(this, b6));
        this.Y.r.setOnFocusChangeListener(new rt0(this, b6));
        ?? r3 = this.Y.r;
        byte b7 = 10;
        c2a c2aVar = new c2a(r3, new o20(this, b7));
        this.Z = c2aVar;
        r3.addTextChangedListener(c2aVar);
        this.Y.setSearchFiltersListener(new vk3(this));
        this.Z.a();
        if (this.T0 == 0) {
            r7 a4 = w.a(4, R.drawable.ic_ab_other);
            this.l0 = a4;
            a4.setContentDescription(of6.L0(2131754834));
            this.l0.setOnClickListener(new vi3(this, (byte) 9));
            this.l0.setOnLongClickListener(new zi3(this, b5));
        }
        this.k0.setSearchFieldHint(of6.L0(2131745551));
        this.k0.setContentDescription(of6.L0(2131745551));
        if (this.n2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.T0;
            if (i4 == 16) {
                this.actionBar.setTitle(of6.L0(2131753085));
            } else if (this.O0) {
                this.actionBar.setTitle(of6.L0(2131745966));
            } else if (this.P0) {
                this.actionBar.setTitle(of6.L0(2131746143));
            } else if (i4 == 3 && this.h2 == null) {
                this.actionBar.setTitle(of6.L0(2131750527));
            } else if (i4 == 10) {
                this.actionBar.setTitle(of6.L0(2131745383));
            } else if (i4 == 14) {
                boolean z = this.C2;
                if (!z || this.B2 || this.x2 || this.A2) {
                    boolean z2 = this.B2;
                    if (!z2 || z || this.x2 || this.A2) {
                        boolean z3 = this.x2;
                        if (z3 && !z2 && !z && !this.A2) {
                            this.actionBar.setTitle(of6.L0(2131752082));
                        } else if (!this.A2 || z2 || z || z3) {
                            this.actionBar.setTitle(of6.L0(2131745384));
                        } else {
                            this.actionBar.setTitle(of6.L0(2131752092));
                        }
                    } else {
                        this.actionBar.setTitle(of6.L0(2131752067));
                    }
                } else {
                    this.actionBar.setTitle(of6.L0(2131752094));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.H;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(of6.L0(2131752094));
                        } else {
                            aVar.setTitle(of6.L0(2131752067));
                        }
                    } else {
                        this.actionBar.setTitle(of6.L0(2131752067));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(of6.L0(2131752092));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(of6.L0(2131752082));
                    } else {
                        aVar2.setTitle(of6.L0(2131745384));
                    }
                }
            }
            uub.h(wtb.d6, getResourceProvider(), this.actionBar);
        } else {
            if (this.p2 != null || this.Y2 != 0 || this.a3 != 0) {
                ?? r4 = this.actionBar;
                de0 de0Var = new de0(false);
                this.g1 = de0Var;
                r4.setBackButtonDrawable(de0Var);
            }
            if (this.Y2 != 0) {
                this.actionBar.setTitle(of6.L0(2131754121));
            } else if (this.a3 != 0) {
                this.actionBar.setTitle(uh3.l(this.b3));
                this.actionBar.setAdditionalTextLeft(ol.M(28.0f));
                this.e3 = new oc0(this.b3);
                af0 af0Var = new af0(getContext());
                this.d3 = af0Var;
                af0Var.setRoundRadius(ol.M(11.0f));
                this.d3.g(this.b3, this.e3);
                this.actionBar.addView(this.d3, sye.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                bm bmVar = new bm(ol.M(26.0f), null);
                this.F3 = bmVar;
                bmVar.a = true;
                Drawable e = z00.e(context2, R.drawable.telegram_logo_2);
                this.E3 = e;
                e.setBounds(0, ol.M(2.0f), this.E3.getIntrinsicWidth(), this.E3.getIntrinsicHeight() + ol.M(2.0f));
                Drawable drawable = this.E3;
                int themedColor2 = getThemedColor(wtb.Xl);
                this.C4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.E3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.Q(spannableStringBuilder, this.F3);
                B5(xgc.h(this.currentAccount).f(), false);
            }
            if (this.Y2 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new aj3(this, (byte) 6));
        int i5 = this.T0;
        if (((i5 == 0 && !this.n2) || i5 == 3) && this.Y2 == 0 && this.a3 == 0 && TextUtils.isEmpty(this.p2)) {
            fl3 fl3Var2 = new fl3(this, context2, this.resourceProvider);
            this.A0 = fl3Var2;
            fl3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.A0.setDelegate(new il3(this, context2));
        }
        int i6 = 17;
        if (this.t2 && xgc.c() > 1) {
            this.F1 = w.g(11, 0, ol.M(56.0f));
            oc0 oc0Var = new oc0();
            oc0Var.s(ol.M(12.0f));
            af0 af0Var2 = new af0(context2);
            af0Var2.setRoundRadius(ol.M(18.0f));
            this.F1.addView(af0Var2, sye.e(36, 36, 17));
            this.F1.setOnClickListener(new vi3(this, b7));
            this.F1.setOnLongClickListener(new zi3(this, (byte) 2));
            TLRPC.User f4 = getUserConfig().f();
            oc0Var.q(f4);
            ImageReceiver imageReceiver = af0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            af0Var2.k(cr5.m(i7, 1, f4), "50_50", cr5.n(f4), "50_50", (f4 == null || (userProfilePhoto = f4.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? oc0Var : r9, f4);
        }
        this.actionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 12));
        kl3 kl3Var = new kl3(this, context2);
        this.fragmentView = kl3Var;
        this.y4 = new ij3(this, kl3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.Y2 == 0 && this.a3 == 0 && (((i = this.T0) == 0 && !this.n2) || i == 3)) ? 2 : 1;
        this.f0 = new ql3[i8];
        int i9 = 0;
        while (true) {
            byte b8 = 24;
            if (i9 >= i8) {
                break;
            }
            ql3 ql3Var = new ql3(this, context2);
            kl3Var.addView(ql3Var, sye.c(-1.0f, -1));
            ql3Var.s = this.T0;
            this.f0[i9] = ql3Var;
            kn4 kn4Var = new kn4(context2);
            ql3Var.x = kn4Var;
            kn4Var.setViewType(7);
            ql3Var.x.setVisibility(b3);
            ql3Var.addView(ql3Var.x, sye.e(-2, -2, i6));
            nl3 nl3Var = new nl3(this, context2, ql3Var);
            ql3Var.a = nl3Var;
            this.glassEngine.b(nl3Var);
            nl3 nl3Var2 = ql3Var.a;
            ql3Var.b = new wp(nl3Var2);
            nl3Var2.setAllowStopHeaveOperations(true);
            ql3Var.a.setAccessibilityEnabled(r11);
            ql3Var.a.w1(r11, true);
            ql3Var.a.setClipToPadding(r11);
            ql3Var.a.setPivotY(0.0f);
            if (this.T0 == 15) {
                uub.h(wtb.a7, getResourceProvider(), ql3Var.a);
            }
            ql3Var.y = new qj3(ql3Var.a, ql3Var);
            ql3Var.a.setVerticalScrollBarEnabled(true);
            ql3Var.a.setInstantClick(true);
            sj3 sj3Var = new sj3(this, ql3Var);
            ql3Var.c = sj3Var;
            sj3Var.i1(1);
            ql3Var.a.setLayoutManager(ql3Var.c);
            ql3Var.a.setVerticalScrollbarPosition(of6.a0 ? 1 : 2);
            ql3Var.addView(ql3Var.a, sye.c(-1.0f, -1));
            ql3Var.a.setOnItemClickListener(new e92((Object) this, (Object) ql3Var, (byte) 25));
            ql3Var.a.setOnItemLongClickListener(new aj2(this, ql3Var, r11, b8));
            ql3Var.f = new pl3(this, ql3Var);
            ql3Var.E = new pb9(ql3Var.a, r11);
            hy5 hy5Var = new hy5(ql3Var.f);
            ql3Var.e = hy5Var;
            hy5Var.h(ql3Var.a);
            ql3Var.a.setOnScrollListener(new uj3(this, ql3Var, kl3Var));
            ql3Var.w = lka.l1 ? (byte) 2 : r11;
            if (ql3Var.n == null && this.Y2 == 0 && this.a3 == 0) {
                ql3Var.n = new vj3(of6.L0(2131754715), of6.L0(2131754717), ql3Var);
                boolean y3 = y3();
                vj3 vj3Var = ql3Var.n;
                if (y3) {
                    vj3Var.g();
                } else {
                    vj3Var.b();
                }
                ql3Var.n.X = ql3Var.w != 0;
            }
            kl3 kl3Var2 = kl3Var;
            int i10 = i9;
            byte b9 = 12;
            int i11 = i8;
            wj3 wj3Var = new wj3(this, this, context, ql3Var.s, this.Y2, this.n2, arrayList, this.currentAccount, this.H, ql3Var);
            context2 = context;
            ql3Var.d = wj3Var;
            wj3Var.L = ql3Var.a;
            wj3Var.R = this.v2;
            if (ql3Var.s == 3) {
                wj3Var.n = getMessagesController().j5() && (ll3Var = this.E2) != null && ll3Var.F();
            }
            if (ol.P1()) {
                long j = this.r2.a;
                if (j != 0) {
                    ql3Var.d.s = j;
                }
            }
            wj3 wj3Var2 = ql3Var.d;
            wj3Var2.M = ql3Var.n;
            ql3Var.a.setAdapter(wj3Var2);
            ql3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? ql3Var.x : null);
            d07 d07Var = new d07(ql3Var.a, ql3Var.c);
            ql3Var.r = d07Var;
            d07Var.c = true;
            d07Var.d = true;
            d07Var.n = new wi3(this, b9);
            if (i10 != 0) {
                this.f0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            kl3Var = kl3Var2;
            i8 = i11;
            i6 = 17;
            r11 = 0;
            b3 = 8;
        }
        kl3 kl3Var3 = kl3Var;
        byte b10 = 3;
        tl3 tl3Var = new tl3(context2);
        this.M1 = tl3Var;
        int i12 = wtb.d6;
        tl3Var.setColor(wtb.u0(i12));
        kl3Var3.addView(this.M1, sye.e(-1, 100, 48));
        this.C0 = kl3Var3.getChildCount();
        o1a o1aVar = new o1a((Activity) getContext());
        this.a0 = o1aVar;
        kl3Var3.addView(o1aVar, sye.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        o1a o1aVar2 = this.a0;
        lm0 n = h0e.n(this.resourceProvider);
        ?? r5 = this.w4;
        gm0 b11 = r5.b(o1aVar2, n);
        np8.r(b11, ol.M(18.0f), 6.666f);
        this.a0.setPadding(0, ol.M(7.0f), 0, ol.M(7.0f));
        this.a0.setBlurredBackground(b11);
        lk4 lk4Var = new lk4(getParentActivity(), null);
        this.c0 = lk4Var;
        lk4Var.setPadding(0, ol.M(3.0f), 0, ol.M(3.0f));
        lk4 lk4Var2 = this.c0;
        lk4Var2.i3 = false;
        lk4Var2.setOnItemClickListener(new xi3(this, b2));
        this.a0.addView(this.c0, sye.e(-1, -1, 48));
        qs4 qs4Var = new qs4(this.resourceProvider, context2, true);
        this.v0 = qs4Var;
        qs4Var.setContentDescription(of6.L0(2131744198));
        this.v0.setImageResource(R.drawable.outline_fab_story_24);
        this.v0.setOnClickListener(new vi3(this, (byte) 20));
        kl3Var3.addView(this.v0, qs4.c());
        qs4 qs4Var2 = new qs4(context2, this.resourceProvider);
        this.u0 = qs4Var2;
        kl3Var3.addView(qs4Var2, qs4.b());
        this.u0.setOnClickListener(new vi3(this, (byte) 28));
        if (!F3() && this.T0 == 0 && yg7.s1(this.currentAccount).Y3.getBoolean("storyhint", true)) {
            ek5 ek5Var = new ek5(context2, 2);
            ek5Var.r(8.0f);
            ek5Var.d = 8000L;
            ek5Var.j(true);
            ek5Var.h = ol.M(165.0f);
            ek5Var.q(true);
            f = 8.0f;
            ek5Var.u(ol.H2(of6.L0(2131744355), nhb.l(context2), "%s"));
            ek5Var.o(1.0f, -40.0f);
            ek5Var.i(getThemedColor(wtb.wj));
            ek5Var.r0 = new aj3(this, (byte) 13);
            this.q0 = ek5Var;
            kl3Var3.addView(ek5Var, sye.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        } else {
            f = 8.0f;
        }
        C5();
        this.b0 = null;
        if (this.n2 || this.T0 != 0) {
            b = 4;
            f2 = 72.0f;
            if (this.T0 == 3 || e3()) {
                ob2 ob2Var = new ob2(context2);
                this.A1 = ob2Var;
                ob2Var.setClipChildren(false);
                ?? r0 = this.A1;
                n9d n9dVar = this.w;
                r0.setWindowInsetsProvider(n9dVar);
                ob2 ob2Var2 = this.A1;
                ob2Var2.setInputIslandBubbleDrawable(r5.b(ob2Var2, h0e.n(this.resourceProvider)));
                ob2 ob2Var3 = this.A1;
                ob2Var3.setUnderKeyboardBackgroundDrawable(this.u4.b(ob2Var3, h0e.n(this.resourceProvider)));
                om0 om0Var = new om0(this.x4.b(this.A1, null));
                if (!lka.f() || fc6.e(262144)) {
                    om0Var.b(ol.M(72.0f), true);
                }
                this.A1.setBackgroundWithFadeDrawable(om0Var);
                FrameLayout inputIslandBubbleContainer = this.A1.getInputIslandBubbleContainer();
                this.B1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.C1 = this.A1.getInAppKeyboardBubbleContainer();
                zj3 zj3Var = this.D1;
                if (zj3Var != null) {
                    zj3Var.g1();
                }
                zj3 zj3Var2 = new zj3(this, getParentActivity(), kl3Var3);
                this.D1 = zj3Var2;
                zj3Var2.setInAppInsetsController(n9dVar);
                this.D1.j6 = false;
                kl3Var3.setClipChildren(false);
                kl3Var3.setClipToPadding(false);
                zj3 zj3Var3 = this.D1;
                zj3Var3.i6 = false;
                zj3Var3.X2 = !ol.E && ((bw1Var = zj3Var3.E3) == null || !bw1Var.isInBubbleMode());
                this.D1.G1(false, false, false);
                this.D1.R1(true, false);
                this.D1.o2.setPadding(0, ol.M(1.0f), ol.M(20.0f), 0);
                f3 = 0.0f;
                this.D1.getSendButton().setAlpha(0.0f);
                this.D1.setViewParentForEmoji(this.C1);
                this.B1.addView(this.D1, sye.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                kl3Var3.addView(this.A1.getFadeView(), sye.c(-1.0f, -1));
                kl3Var3.addView(this.A1, sye.c(-1.0f, -1));
                if (z3() || this.G2 != null || this.H2 != null) {
                    D2(this.b4);
                    this.b4 = null;
                }
                this.D1.setDelegate(new ak3(this));
                bk3 bk3Var = new bk3(this, context2, this.resourceProvider);
                this.E1 = bk3Var;
                int M = ol.M(52.0f);
                int M2 = ol.M(38.0f);
                bk3Var.L = M;
                bk3Var.M = M2;
                bk3 bk3Var2 = this.E1;
                float M3 = ol.M(7.0f);
                float M4 = ol.M(f);
                bk3Var2.P = M3;
                bk3Var2.Q = M4;
                bk3 bk3Var3 = this.E1;
                bk3Var3.t0 = true;
                kl3Var3.addView(bk3Var3, sye.e(ds7.u1, 50, 85));
                this.E1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.E1.setOnClickListener(new vi3(this, b));
                this.E1.setOnLongClickListener(new zi3(this, (byte) 0));
                this.E1.setVisibility(8);
                this.E1.setScaleX(0.2f);
                this.E1.setScaleY(0.2f);
                this.E1.setAlpha(0.0f);
                cn9.p(this.G1, ol.M(12.0f));
                fl3Var = this.A0;
                if (fl3Var != null) {
                    gm0 b12 = r5.b(fl3Var, h0e.r(this.resourceProvider));
                    np8.r(b12, ol.M(18.0f), 6.666f);
                    this.A0.setPadding(0, ol.M(7.0f), 0, ol.M(7.0f));
                    this.A0.setBlurredBackground(b12);
                    this.A0.l(new aj3(this, (byte) 2), new aj3(this, b));
                    kl3Var3.addView(this.A0, sye.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                el3Var = this.Y;
                if (el3Var != null) {
                    el3Var.setupBlurredBackground(r5.b(el3Var, h0e.n(this.resourceProvider)));
                }
                gk3 gk3Var = new gk3(this, context2, this, this.currentAccount, F3() ? 1 : 0);
                this.F0 = gk3Var;
                gk3Var.setActionBar(this.actionBar);
                this.F0.setMenuItemsOffset(!F3() ? ol.M(68.0f) : ol.O(16.66f));
                gk3 gk3Var2 = this.F0;
                gk3Var2.m0 = false;
                gk3Var2.setVisibility(8);
                this.N = false;
                this.M = false;
                this.L = false;
                if (this.n2 && this.T0 == 3) {
                    yg7.s1(this.currentAccount).I1();
                }
                kl3Var3.addView(this.actionBar, sye.c(-2.0f, -1));
                if (!this.n2) {
                    ln lnVar = new ln(context2);
                    this.G3 = lnVar;
                    kl3Var3.addView(lnVar, sye.e(20, 20, 51));
                }
                el3Var2 = this.Y;
                if (el3Var2 != null) {
                    kl3Var3.addView(el3Var2, sye.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.y0 = kl3Var3.getChildCount();
                UndoView[] undoViewArr = this.z0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.X) {
                    this.actionBar.getTitlesContainer().setTranslationX(ol.M(4.0f));
                    uub.d(this.actionBar, wtb.Xl, getResourceProvider());
                }
                if (this.Y2 == 0 || this.a3 != 0) {
                    this.f0[0].a.setGlowColor(getThemedColor(i12));
                    uub.b(this.actionBar, wtb.O8, getResourceProvider(), false);
                    uub.a(this.actionBar, wtb.N8, getResourceProvider(), false);
                    this.actionBar.P(getThemedColor(wtb.Q8), false);
                    this.actionBar.P(getThemedColor(wtb.R8), true);
                }
                if (!this.n2 && this.T0 == 0) {
                    tb tbVar = new tb((byte) 12, context2, this);
                    this.L0 = tbVar;
                    tbVar.setForeground(new ColorDrawable(lo2.o(getThemedColor(i12), 100)));
                    this.L0.setFocusable(false);
                    this.L0.setImportantForAccessibility(2);
                    this.L0.setOnClickListener(new vi3(this, (byte) 6));
                    this.L0.setVisibility(8);
                    kl3Var3.addView(this.L0, sye.c(-1.0f, -1));
                }
                this.h1.setColor(getThemedColor(i12));
                this.s3 = false;
                if (this.p2 == null) {
                    k5(true, false, false, false);
                    this.Y.r.setText(this.p2);
                    this.Y.r.setSelection(this.p2.length());
                } else if (this.q2 != null) {
                    k5(true, false, false, true);
                    this.Z.b(true);
                    this.Y.r.setText(this.q2);
                    this.Y.r.setSelection(this.q2.length());
                    this.q2 = null;
                    el3 el3Var4 = this.Y;
                    if (el3Var4 != null) {
                        el3Var4.setTranslationY(u3() + (-ol.M(36.0f)));
                    }
                } else {
                    k5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                this.actionBar.setDrawBlurBackground(kl3Var3);
                this.H3 = new jk3(this, context2, kl3Var3, context2);
                s5(true, false);
                this.H3.setOpenProgress(f3);
                kl3Var3.addView(this.F0, sye.c(81.0f, -1));
                kl3Var3.addView(this.H3, sye.c(-1.0f, -1));
                this.G0 = new sl3(context2);
                ul3Var = this.L1;
                if (ul3Var != null) {
                    kl3Var3.addView(ul3Var, sye.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.a3 != 0 && this.T0 != 3 && ne2.c(this.b3)) {
                    mo2 mo2Var = new mo2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) of6.L0(2131751946));
                    spannableStringBuilder2.setSpan(mo2Var, 0, 1, 33);
                    a61 a61Var = new a61(context2, this.resourceProvider);
                    this.w0 = a61Var;
                    a61Var.f();
                    this.w0.setText(spannableStringBuilder2);
                    this.w0.setOnClickListener(new ig3(this, new pd[1], b10));
                    k02 k02Var = new k02(getContext());
                    this.x0 = k02Var;
                    k02Var.setupColorKey(wtb.a7);
                    this.x0.setFadeZoneBottom(ol.M(f2) + ol.n);
                    this.x0.setFadeHeightBottom(ol.M(24.0f));
                    kl3Var3.addView(this.x0, sye.g());
                    kl3Var3.addView(this.w0, sye.f(48.0f, -1, 80, ol.M(12.0f), 0, ol.M(12.0f), ol.M(12.0f) + ol.n));
                }
                E5(false);
                v5(false);
                b3();
                Y2();
                a3();
                Z2();
                X2();
                R2();
                this.Y.setBlurredBackgroundVisibility(this.b.e);
                this.glassEngine.a = new wi3(this, (byte) 6);
                View view = this.fragmentView;
                wi3 wi3Var = new wi3(this, (byte) 7);
                WeakHashMap weakHashMap = jnc.a;
                bnc.i(view, wi3Var);
                return this.fragmentView;
            }
        } else {
            ul3 ul3Var2 = new ul3(context2);
            this.L1 = ul3Var2;
            byte b13 = 17;
            ul3Var2.setOnAnimatedHeightChangedListener(new aj3(this, b13));
            gm0 a5 = r5.a(this.L1);
            a5.q(h0e.n(this.resourceProvider));
            a5.r(ol.M(7.0f));
            f2 = 72.0f;
            this.L1.setPadding(ol.M(11.0f), ol.M(21.0f), ol.M(11.0f), ol.M(21.0f));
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
            xj3 xj3Var = new xj3(this, context2, this, (byte) 0);
            this.H1 = xj3Var;
            this.I1.addView(xj3Var);
            xj3 xj3Var2 = new xj3(this, context2, this, (byte) 1);
            this.J1 = xj3Var2;
            this.K1.addView(xj3Var2);
            this.L1.setCallFragmentContextView(this.J1);
            qm3 qm3Var = new qm3(context2);
            this.O1 = qm3Var;
            qm3Var.setBackground(wtb.L0(false));
            q5();
            x71.d0(new qi3(this, (byte) 0));
            x71.m0(new ba2(this, b13));
            this.L1.addView(this.O1);
            if (this.a3 != 0) {
                aq2 aq2Var = new aq2(this.resourceProvider, context2, true);
                this.S1 = aq2Var;
                aq2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, of6.L0(2131751852), null, false);
                this.S1.setUnreadMode(true);
                this.S1.setBackground(wtb.L0(false));
                this.S1.setOnClickListener(new vi3(this, b10));
                this.L1.addView(this.S1);
                L2(false);
            }
        }
        f3 = 0.0f;
        fl3Var = this.A0;
        if (fl3Var != null) {
        }
        el3Var = this.Y;
        if (el3Var != null) {
        }
        gk3 gk3Var3 = new gk3(this, context2, this, this.currentAccount, F3() ? 1 : 0);
        this.F0 = gk3Var3;
        gk3Var3.setActionBar(this.actionBar);
        this.F0.setMenuItemsOffset(!F3() ? ol.M(68.0f) : ol.O(16.66f));
        gk3 gk3Var22 = this.F0;
        gk3Var22.m0 = false;
        gk3Var22.setVisibility(8);
        this.N = false;
        this.M = false;
        this.L = false;
        if (this.n2) {
            yg7.s1(this.currentAccount).I1();
        }
        kl3Var3.addView(this.actionBar, sye.c(-2.0f, -1));
        if (!this.n2) {
        }
        el3Var2 = this.Y;
        if (el3Var2 != null) {
        }
        this.y0 = kl3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.z0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.X) {
        }
        if (this.Y2 == 0) {
        }
        this.f0[0].a.setGlowColor(getThemedColor(i12));
        uub.b(this.actionBar, wtb.O8, getResourceProvider(), false);
        uub.a(this.actionBar, wtb.N8, getResourceProvider(), false);
        this.actionBar.P(getThemedColor(wtb.Q8), false);
        this.actionBar.P(getThemedColor(wtb.R8), true);
        if (!this.n2) {
            tb tbVar2 = new tb((byte) 12, context2, this);
            this.L0 = tbVar2;
            tbVar2.setForeground(new ColorDrawable(lo2.o(getThemedColor(i12), 100)));
            this.L0.setFocusable(false);
            this.L0.setImportantForAccessibility(2);
            this.L0.setOnClickListener(new vi3(this, (byte) 6));
            this.L0.setVisibility(8);
            kl3Var3.addView(this.L0, sye.c(-1.0f, -1));
        }
        this.h1.setColor(getThemedColor(i12));
        this.s3 = false;
        if (this.p2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        this.actionBar.setDrawBlurBackground(kl3Var3);
        this.H3 = new jk3(this, context2, kl3Var3, context2);
        s5(true, false);
        this.H3.setOpenProgress(f3);
        kl3Var3.addView(this.F0, sye.c(81.0f, -1));
        kl3Var3.addView(this.H3, sye.c(-1.0f, -1));
        this.G0 = new sl3(context2);
        ul3Var = this.L1;
        if (ul3Var != null) {
        }
        if (this.a3 != 0) {
            mo2 mo2Var2 = new mo2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) of6.L0(2131751946));
            spannableStringBuilder22.setSpan(mo2Var2, 0, 1, 33);
            a61 a61Var2 = new a61(context2, this.resourceProvider);
            this.w0 = a61Var2;
            a61Var2.f();
            this.w0.setText(spannableStringBuilder22);
            this.w0.setOnClickListener(new ig3(this, new pd[1], b10));
            k02 k02Var2 = new k02(getContext());
            this.x0 = k02Var2;
            k02Var2.setupColorKey(wtb.a7);
            this.x0.setFadeZoneBottom(ol.M(f2) + ol.n);
            this.x0.setFadeHeightBottom(ol.M(24.0f));
            kl3Var3.addView(this.x0, sye.g());
            kl3Var3.addView(this.w0, sye.f(48.0f, -1, 80, ol.M(12.0f), 0, ol.M(12.0f), ol.M(12.0f) + ol.n));
        }
        E5(false);
        v5(false);
        b3();
        Y2();
        a3();
        Z2();
        X2();
        R2();
        this.Y.setBlurredBackgroundVisibility(this.b.e);
        this.glassEngine.a = new wi3(this, (byte) 6);
        View view2 = this.fragmentView;
        wi3 wi3Var2 = new wi3(this, (byte) 7);
        WeakHashMap weakHashMap2 = jnc.a;
        bnc.i(view2, wi3Var2);
        return this.fragmentView;
    }

    public final void d3() {
        if (this.L1 != null) {
            float S1 = ol.S1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(S1);
            this.L1.setScaleY(S1);
            this.L1.setVisibility(0);
        }
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            v3d.a(getParentActivity(), new st(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
        } else {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        }
    }

    public final void d5(boolean z) {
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
        this.V3.addListener(new pk3(this, z, b));
        this.V3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x058b, code lost:
    
        if (ne2.S(r1.K0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // zr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        eg7 eg7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        r2a r2aVar;
        r2a r2aVar2;
        int i5;
        boolean z2;
        byte b = 4;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == ds7.r) {
            if (this.f0 == null || this.U1) {
                return;
            }
            int i9 = 0;
            while (true) {
                ql3[] ql3VarArr = this.f0;
                if (i9 >= ql3VarArr.length) {
                    break;
                }
                ql3 ql3Var = ql3VarArr[i9];
                boolean I4 = I4(ql3Var);
                if (this.B3 && I4) {
                    ol.e3(new dx2(this, ql3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    O4(ql3Var);
                }
                i9++;
            }
            fl3 fl3Var = this.A0;
            if (fl3Var != null && fl3Var.getVisibility() == 0) {
                this.A0.d();
            }
            F5(-1, true);
            this.B3 = false;
            return;
        }
        if (i == ds7.t5) {
            G5(0, true);
            ql3[] ql3VarArr2 = this.f0;
            if (ql3VarArr2 != null) {
                for (ql3 ql3Var2 : ql3VarArr2) {
                    if (ql3Var2.getVisibility() == 0 && I4(ql3Var2)) {
                        aj3 aj3Var = this.T3;
                        ol.r(aj3Var);
                        ol.e3(aj3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == ds7.T) {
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
                ql3[] ql3VarArr3 = this.f0;
                if (i6 >= ql3VarArr3.length) {
                    return;
                }
                O4(ql3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == ds7.d2) {
                fl3 fl3Var2 = this.A0;
                if (fl3Var2 == null || fl3Var2.getVisibility() != 0) {
                    return;
                }
                fl3 fl3Var3 = this.A0;
                int defaultTabId = fl3Var3.getDefaultTabId();
                ru ruVar = fl3Var3.G;
                ArrayList arrayList2 = fl3Var3.h;
                int i10 = fl3Var3.n0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                vi4 vi4Var = (vi4) arrayList2.get(i10);
                if (vi4Var.d == fl3Var3.K.u(vi4Var.a) || fl3Var3.K.u(vi4Var.a) < 0) {
                    return;
                }
                ruVar.m1();
                if (fl3Var3.o0.get(i10) != vi4Var.a(true) || fl3Var3.j0) {
                    fl3Var3.j0 = true;
                    fl3Var3.requestLayout();
                    ruVar.setItemAnimator(fl3Var3.u0);
                    p30 p30Var = fl3Var3.J;
                    if (p30Var != null) {
                        p30Var.f();
                    }
                    fl3Var3.N = 0;
                    vi4 e = fl3Var3.e();
                    if (e != null) {
                        e.b(of6.M0(2131750764, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        fl3Var3.N = cn9.w(24.0f, ((vi4) arrayList2.get(i11)).a(true), fl3Var3.N);
                    }
                    return;
                }
                return;
            }
            if (i == ds7.c5) {
                G5(0, true);
                return;
            }
            if (i == ds7.b5) {
                G5(0, true);
                return;
            }
            if (i == ds7.l4) {
                if (this.f0 != null) {
                    int i12 = 0;
                    while (true) {
                        ql3[] ql3VarArr4 = this.f0;
                        if (i12 >= ql3VarArr4.length) {
                            break;
                        }
                        nl3 nl3Var = ql3VarArr4[i12].a;
                        if (nl3Var != null) {
                            for (int i13 = 0; i13 < nl3Var.getChildCount(); i13++) {
                                View childAt = nl3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                fl3 fl3Var4 = this.A0;
                if (fl3Var4 != null) {
                    fl3Var4.getTabsContainer().m1();
                    return;
                }
                return;
            }
            if (i == ds7.L4) {
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.r(true);
                    return;
                }
                return;
            }
            if (i == ds7.D4) {
                w5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                G5(num.intValue(), true);
                fl3 fl3Var5 = this.A0;
                if (fl3Var5 != null && fl3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = yg7.s5;
                    if ((intValue & 256) != 0) {
                        this.A0.d();
                    }
                }
                if (this.a3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = yg7.s5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.a3));
                        this.b3 = M0;
                        this.actionBar.setTitle(uh3.l(M0));
                        this.d3.g(this.b3, this.e3);
                    }
                }
                if (this.f0 != null) {
                    for (int i16 = 0; i16 < this.f0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = yg7.s5;
                        if ((intValue3 & 4) != 0) {
                            this.f0[i16].d.P(true);
                        }
                    }
                }
                B5(xgc.h(i2).f(), true);
                return;
            }
            int i18 = ds7.H2;
            boolean[] zArr = F4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == ds7.Y) {
                G5(0, true);
                return;
            }
            if (i == ds7.N) {
                if (this.f0 == null || this.U1) {
                    return;
                }
                qs4 qs4Var = this.u0;
                if (qs4Var != null) {
                    z2 = qs4Var.getProgressVisible();
                    this.u0.f(false, true);
                } else {
                    z2 = false;
                }
                for (ql3 ql3Var3 : this.f0) {
                    ql3Var3.d.e = false;
                }
                if (z2) {
                    T4(0.0f);
                    ValueAnimator valueAnimator = this.e0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.d0, 1.0f).setDuration(250L);
                    this.e0 = duration;
                    duration.setInterpolator(j63.f);
                    this.e0.addUpdateListener(new si3(this, (byte) 0));
                    this.e0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    ql3[] ql3VarArr5 = this.f0;
                    if (i19 >= ql3VarArr5.length) {
                        break;
                    }
                    if (!ql3VarArr5[i19].a() || getMessagesController().D0() > 10) {
                        z4 = true;
                    } else {
                        this.f0[i19].d.f();
                    }
                    i19++;
                    z4 = z4;
                }
                if (z4) {
                    G5(0, true);
                    return;
                }
                return;
            }
            if (i != ds7.h0) {
                if (i == ds7.f0) {
                    G5(0, true);
                    return;
                }
                if (i == ds7.I || i == ds7.J || i == ds7.L) {
                    int i20 = yg7.s5;
                    G5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == ds7.n0) {
                    U2();
                    return;
                }
                byte b2 = 15;
                if (i == ds7.P0) {
                    yk3 yk3Var = this.D0;
                    if (yk3Var == null || (r2aVar2 = yk3Var.e0) == null || (i5 = r2aVar2.i0) == 15) {
                        return;
                    }
                    int i21 = r2aVar2.t0;
                    oj7.a0(i21).a.c(new nt(i21, i5, (Object) new in3(r2aVar2), (byte) 6));
                    return;
                }
                if (i == ds7.s0) {
                    int i22 = yg7.s5;
                    G5(32768, true);
                    return;
                }
                if (i == ds7.S0) {
                    yk3 yk3Var2 = this.D0;
                    if (yk3Var2 == null || (r2aVar = yk3Var2.e0) == null) {
                        return;
                    }
                    r2aVar.f();
                    return;
                }
                if (i == ds7.T1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.f2 != connectionState) {
                        this.f2 = connectionState;
                        w5(true, false);
                        return;
                    }
                    return;
                }
                if (i == ds7.e5) {
                    w5(true, false);
                    yk3 yk3Var3 = this.D0;
                    if (yk3Var3 != null) {
                        int currentPosition = yk3Var3.getCurrentPosition();
                        yn0 yn0Var = yk3Var3.W;
                        A5(yn0Var != null && yn0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == ds7.J2) {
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
                        Runnable lj3Var = new lj3(this, chat, longValue, booleanValue, user, z);
                        j3();
                        if (this.z0[0] == null) {
                            lj3Var.run();
                            return;
                        }
                        if (ne2.c0(chat)) {
                            lj3Var.run();
                            return;
                        }
                        UndoView w3 = w3();
                        if (w3 != null) {
                            w3.j(booleanValue ? 1 : 95, longValue, lj3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == ds7.d0) {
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
                if (i == ds7.N2) {
                    s5(true, true);
                    F5(-1, true);
                    return;
                }
                if (i == ds7.O2) {
                    z3 = true;
                } else if (i != ds7.P2) {
                    if (i == ds7.Q2) {
                        e5();
                        return;
                    }
                    if (i == ds7.s1) {
                        g5();
                        q5();
                        yg7 messagesController = getMessagesController();
                        if (!messagesController.k5 && messagesController.B4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.v3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.v3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                rl6 rl6Var = new rl6();
                                aj3 aj3Var2 = new aj3(this, (byte) 14);
                                aj3 aj3Var3 = new aj3(this, b2);
                                boolean z5 = c == 2;
                                rl6Var.G = (byte) 3;
                                rl6Var.a = 12;
                                rl6Var.e0 = aj3Var2;
                                rl6Var.f0 = aj3Var3;
                                rl6Var.h0 = z5;
                                rl6Var.i0 = true;
                                presentFragment(rl6Var);
                                getMessagesController().k5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == ds7.M) {
                            qs4 qs4Var2 = this.u0;
                            if (qs4Var2 != null) {
                                qs4Var2.f(true, true);
                            }
                            ql3[] ql3VarArr6 = this.f0;
                            if (ql3VarArr6 != null) {
                                for (ql3 ql3Var4 : ql3VarArr6) {
                                    wj3 wj3Var = ql3Var4.d;
                                    wj3Var.R = false;
                                    wj3Var.e = true;
                                    wj3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == ds7.v) {
                            if (!this.s3 || this.D0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            yk3 yk3Var4 = this.D0;
                            HashMap hashMap = yk3Var4.C0;
                            SparseArray sparseArray = yk3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof tj4) {
                                    ((tj4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < yk3Var4.getChildCount(); i25++) {
                                if (yk3Var4.getChildAt(i25) instanceof tj4) {
                                    ((tj4) yk3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            yk3Var4.P0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                lj4 lj4Var = (lj4) arrayList4.get(i26);
                                s87 s87Var = (s87) hashMap.get(lj4Var);
                                if (s87Var != null) {
                                    long B0 = s87.B0(s87Var.k);
                                    if (B0 < 0) {
                                        i4 = (int) (-B0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (s87Var.e1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(lj4Var);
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
                                yk3Var4.A0.a(hashMap.size(), true);
                                r7 r7Var = yk3Var4.F0;
                                if (r7Var != null) {
                                    r7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == ds7.O4) {
                            if (this.f0 != null) {
                                while (true) {
                                    ql3[] ql3VarArr7 = this.f0;
                                    if (i7 >= ql3VarArr7.length) {
                                        break;
                                    }
                                    zl3 zl3Var = ql3VarArr7[i7].d.Q;
                                    if (zl3Var != null) {
                                        zl3Var.a.clear();
                                        zl3Var.b.clear();
                                        zl3Var.c.clear();
                                        zl3Var.d.clear();
                                        ol.r(zl3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = j15.h1;
                            return;
                        }
                        if (i == ds7.W5) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.a3 != longValue3 || booleanValue2) {
                                return;
                            }
                            qo5 qo5Var = this.parentLayout;
                            if (qo5Var == null || qo5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == ds7.V5) {
                            if (this.a3 == ((Long) objArr[0]).longValue()) {
                                L2(true);
                                return;
                            }
                            return;
                        }
                        if (i == ds7.V4) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                cb3 cb3Var = this.X3;
                                if (!booleanValue3) {
                                    if (cb3Var == null || cb3Var.getTag() == null) {
                                        return;
                                    }
                                    cb3 cb3Var2 = this.X3;
                                    cb3Var2.animate().setListener(null).cancel();
                                    cb3Var2.animate().setListener(new v5(this, cb3Var2, (byte) 18)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.X3.setTag(null);
                                    return;
                                }
                                if (cb3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    cb3 cb3Var3 = new cb3(context);
                                    LinearLayout j = cn9.j(context, 1);
                                    n79 n79Var = new n79(context);
                                    n79Var.f(R.raw.db_migration_placeholder, ds7.f2, ds7.f2, null);
                                    n79Var.getAnimatedDrawable().G(1);
                                    n79Var.d();
                                    j.addView(n79Var, sye.r(ds7.f2, ds7.f2, 1));
                                    TextView textView = new TextView(context);
                                    wt2.r(24.0f, 1, 2131747492, textView, null);
                                    int i30 = wtb.G6;
                                    uub.X(textView, i30, null);
                                    textView.setGravity(1);
                                    TextView m = np8.m(j, textView, sye.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    m.setLineSpacing(ol.M(2.0f), 1.0f);
                                    wt2.r(14.0f, 1, 2131747491, m, null);
                                    uub.X(m, i30, null);
                                    m.setGravity(1);
                                    TextView m2 = np8.m(j, m, sye.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    wt2.r(14.0f, 1, 2131747490, m2, null);
                                    uub.X(m2, i30, null);
                                    m2.setGravity(1);
                                    j.addView(m2, sye.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    cb3Var3.addView(j, sye.e(-1, -2, 16));
                                    uub.h(wtb.d6, null, cb3Var3);
                                    cb3Var3.setOnTouchListener(new bb3());
                                    this.X3 = cb3Var3;
                                    cb3Var3.setAlpha(0.0f);
                                    ((kl3) this.fragmentView).addView(this.X3);
                                    this.X3.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.X3.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == ds7.d5) {
                            N2();
                            return;
                        }
                        if (i == ds7.p5) {
                            B5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == ds7.i5) {
                            B5(xgc.h(i2).f(), true);
                            C5();
                            return;
                        }
                        if (i == ds7.w5) {
                            zArr[this.currentAccount] = false;
                            x4(getAccountInstance());
                            getMessagesController().i3(this.Y2);
                            return;
                        }
                        if (i == ds7.C5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                ql3[] ql3VarArr8 = this.f0;
                                if (i8 >= ql3VarArr8.length) {
                                    return;
                                }
                                ql3 ql3Var5 = ql3VarArr8[i8];
                                if (ql3Var5 != null && (((i3 = ql3Var5.s) == 7 || i3 == 8) && (eg7Var = getMessagesController().N[ql3Var5.s - 7]) != null && intValue5 == eg7Var.a)) {
                                    ql3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != ds7.P1) {
                                if (i == ds7.y5) {
                                    E5(this.W);
                                    G5(0, true);
                                    return;
                                }
                                if (i == ds7.a3) {
                                    C5();
                                    return;
                                }
                                if (i == ds7.e3) {
                                    q5();
                                    return;
                                }
                                if (i == ds7.j5) {
                                    q5();
                                    return;
                                }
                                if (i == ds7.z3 || i == ds7.B3) {
                                    q5();
                                    return;
                                } else if (i == ds7.R3) {
                                    q5();
                                    return;
                                } else {
                                    if (i == ds7.S3) {
                                        q5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i31 = 0;
                            while (true) {
                                ql3[] ql3VarArr9 = this.f0;
                                if (i31 >= ql3VarArr9.length) {
                                    return;
                                }
                                ql3 ql3Var6 = ql3VarArr9[i31];
                                if (ql3Var6.a != null) {
                                    int i32 = 0;
                                    while (true) {
                                        if (i32 < ql3Var6.a.getChildCount()) {
                                            View childAt2 = ql3Var6.a.getChildAt(i32);
                                            if (childAt2 instanceof mh3) {
                                                mh3 mh3Var = (mh3) childAt2;
                                                if (longValue4 == mh3Var.getDialogId()) {
                                                    mh3Var.y();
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
                N4(z3);
                F5(-1, true);
                return;
            }
            if (this.f0 == null) {
                return;
            }
            int i33 = 0;
            while (true) {
                ql3[] ql3VarArr10 = this.f0;
                if (i33 >= ql3VarArr10.length) {
                    int i34 = yg7.s5;
                    G5(512, true);
                    return;
                }
                if (ql3VarArr10[i33].a() && ol.P1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    nj7 nj7Var = this.r2;
                    if (booleanValue4) {
                        long j2 = nj7Var.a;
                        if (longValue5 == j2 && longValue6 == nj7Var.b) {
                            nj7Var.a = 0L;
                            nj7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j2;
                        }
                    } else {
                        nj7Var.a = longValue5;
                        nj7Var.b = longValue6;
                    }
                    this.f0[i33].d.s = longValue5;
                }
                i33++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof ux0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public boolean e3() {
        return this.T0 == 10;
    }

    public final /* synthetic */ void e4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        ux0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void e5() {
        if (this.B0 || !getMessagesController().L0 || !getMessagesController().n3 || this.A0 == null || !getMessagesController().T0().isEmpty() || this.isPaused || !getUserConfig().Q || this.inPreviewMode) {
            return;
        }
        SharedPreferences e1 = yg7.e1();
        if (e1.getBoolean("filterhint", false)) {
            return;
        }
        e1.edit().putBoolean("filterhint", true).apply();
        ol.e3(new pi3(this, (byte) 2), 1000L);
    }

    public final void f3() {
        if (!ol.P1()) {
            this.X1 = true;
            return;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.r(true);
        }
        TLObject tLObject = this.Z1;
        if (tLObject != null) {
            yk3 yk3Var = this.D0;
            if (yk3Var != null) {
                yk3Var.e0.Q(this.Y1, tLObject);
            }
            this.Z1 = null;
        }
    }

    public final /* synthetic */ void f4(float f, ValueAnimator valueAnimator) {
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

    /* JADX WARN: Removed duplicated region for block: B:86:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f5() {
        int i;
        int i2;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2;
        LaunchActivity launchActivity;
        byte b;
        float f;
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        ti3 ti3Var;
        ui3 ui3Var;
        int i3;
        a8 a8Var;
        rtb rtbVar;
        int intValue;
        Integer num;
        int i4;
        by5 K = by5.K(this, this.l0);
        int i5 = wtb.A8;
        K.V(getThemedColor(i5), getThemedColor(i5));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.a3 != 0) {
            if (ne2.N(this.b3)) {
                K.b(R.drawable.msg_customize, of6.M0(2131751870, null), new pi3(this, b2), false);
                K.k();
            }
            K.h(new pi3(this, (byte) 11), of6.M0(2131751869, null), this.b3.collapsed_in_dialogs);
            K.h(new pi3(this, (byte) 12), of6.M0(2131751868, null), !this.b3.collapsed_in_dialogs);
            K.c0();
            K.a0(-ol.M(64.0f));
            return;
        }
        if (F3()) {
            K.b(R.drawable.msg_customize, of6.M0(2131754128, null), new pi3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, of6.M0(2131749022, null), new pi3(this, (byte) 14), false);
            K.c0();
            K.a0(-ol.M(64.0f));
            return;
        }
        rtb rtbVar2 = this.resourceProvider;
        if (rtbVar2 != null ? rtbVar2.b() : wtb.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743939;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743938;
        }
        K.b(i, of6.M0(i2, null), new pi3(this, (byte) 15), false);
        K.k();
        byte b4 = 16;
        K.b(R.drawable.msg_contacts, of6.M0(2131751737, null), new pi3(this, b4), false);
        K.b(R.drawable.msg_calls, of6.M0(2131752569, null), new pi3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, of6.M0(2131748016, null), new pi3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, of6.M0(2131745616, null), new pi3(this, (byte) 19), false);
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        if (getMessagesController().l4.w0.f) {
            K.b(R.drawable.ic_gram, of6.M0(2131742831, null), new pi3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = gw6.d0(xgc.t0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i6 = 0;
                while (i6 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i6);
                    i6++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        ti3 ti3Var2 = new ti3(this, tL_attachMenuBot2, launchActivity2, b3);
                        ui3 ui3Var2 = new ui3(this, tL_attachMenuBot2, b3);
                        rtb rtbVar3 = K.d;
                        if (K.e != null) {
                            int i7 = wtb.F8;
                            b = b4;
                            int i8 = wtb.E8;
                            f = f2;
                            a8 a8Var2 = new a8(0, K.d, K.e, false, false);
                            a8Var2.setPadding(ol.M(18.0f), b3, ol.M(18.0f), b3);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = pqb.b(str);
                            }
                            Pattern pattern = gw6.U1;
                            ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList4 = tL_attachMenuBot2.icons;
                            int size2 = arrayList4.size();
                            arrayList2 = arrayList3;
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    launchActivity = launchActivity2;
                                    tL_attachMenuBotIcon = null;
                                    break;
                                }
                                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = arrayList4.get(i9);
                                int i10 = i9 + 1;
                                TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon3 = tL_attachMenuBotIcon2;
                                launchActivity = launchActivity2;
                                if (tL_attachMenuBotIcon3.name.equals("android_side_menu_static")) {
                                    tL_attachMenuBotIcon = tL_attachMenuBotIcon3;
                                    break;
                                } else {
                                    i9 = i10;
                                    launchActivity2 = launchActivity;
                                }
                            }
                            if (tL_attachMenuBotIcon != null) {
                                bmb f3 = mr3.f(tL_attachMenuBotIcon.icon, wtb.c7, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.v0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : wtb.v0(i7, rtbVar3), PorterDuff.Mode.SRC_IN);
                                }
                                cr5 b5 = cr5.b(tL_attachMenuBotIcon.icon);
                                i3 = i7;
                                rtbVar = rtbVar3;
                                ti3Var = ti3Var2;
                                a8Var = a8Var2;
                                ui3Var = ui3Var2;
                                a8Var.k(charSequence, b5, "24_24", f3, tL_attachMenuBot2);
                                af0 af0Var = a8Var.h;
                                if (af0Var != null) {
                                    af0Var.setLayoutParams(sye.e(24, 24, (of6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                ti3Var = ti3Var2;
                                ui3Var = ui3Var2;
                                i3 = i7;
                                a8Var = a8Var2;
                                rtbVar = rtbVar3;
                                a8Var.j(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.u0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.v0 == null) {
                                a8Var.c(i8, i3);
                                Integer num4 = K.v0;
                                a8Var.setIconColorImage(num4 == null ? num4.intValue() : wtb.v0(i3, rtbVar));
                                num = K.w0;
                                if (num == null) {
                                    a8Var.setSelectorColor(num.intValue());
                                } else {
                                    a8Var.h(0.12f, i8);
                                }
                                a8Var.setOnClickListener(new ig3(K, ti3Var, (byte) 28));
                                a8Var.setOnLongClickListener(new v0(K, ui3Var, (byte) 2));
                                i4 = K.d0;
                                if (i4 <= 0) {
                                    a8Var.setMinimumWidth(ol.M(i4));
                                    K.r(a8Var, sye.o(K.d0, -2));
                                } else {
                                    K.r(a8Var, sye.o(-1, -2));
                                }
                                b4 = b;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                f2 = f;
                                b3 = 0;
                            } else {
                                intValue = wtb.v0(i8, rtbVar);
                            }
                            Integer num5 = K.v0;
                            a8Var.d(intValue, num5 != null ? num5.intValue() : wtb.v0(i3, rtbVar));
                            Integer num42 = K.v0;
                            a8Var.setIconColorImage(num42 == null ? num42.intValue() : wtb.v0(i3, rtbVar));
                            num = K.w0;
                            if (num == null) {
                            }
                            a8Var.setOnClickListener(new ig3(K, ti3Var, (byte) 28));
                            a8Var.setOnLongClickListener(new v0(K, ui3Var, (byte) 2));
                            i4 = K.d0;
                            if (i4 <= 0) {
                            }
                            b4 = b;
                            arrayList3 = arrayList2;
                            launchActivity2 = launchActivity;
                            f2 = f;
                            b3 = 0;
                        }
                    }
                    arrayList2 = arrayList3;
                    launchActivity = launchActivity2;
                    b = b4;
                    f = f2;
                    b4 = b;
                    arrayList3 = arrayList2;
                    launchActivity2 = launchActivity;
                    f2 = f;
                    b3 = 0;
                }
            }
        }
        float f4 = f2;
        if (getMessagesController().w()) {
            K.b(R.drawable.msg_settings_old, of6.M0(2131745210, null), new pi3(this, (byte) 10), false);
        }
        a8 a8Var3 = this.p0;
        if (a8Var3 != null) {
            uub.X(a8Var3.b, wtb.Ri, getResourceProvider());
            this.p0.setOnClickListener(new ig3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().l3 && !lka.u1.isEmpty())) {
                K.k();
                K.c(this.p0);
            }
        }
        K.c0();
        K.a0(-ol.M(f4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        by5 by5Var = this.M0;
        if (by5Var != null) {
            by5Var.v();
        }
    }

    public final void g3() {
        a aVar = this.actionBar;
        if (aVar == null || !aVar.o0) {
            return;
        }
        aVar.r(true);
        this.s3 = false;
        s5(true, true);
    }

    public final /* synthetic */ void g4() {
        presentFragment(new PrivacySettingsActivity());
        ol.g3(this.parentLayout, "newChatsRow");
    }

    public final void g5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().v3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = of6.M0(2131749065, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = ol.T2(of6.M0(2131749066, null));
                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    alertDialog$Builder.j(of6.M0(2131749296, null), new wi3(this, (byte) 5));
                    showDialog(pdVar, new ri3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lo5 getBackButtonState() {
        return (F3() || this.H3.f) ? lo5.a : lo5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d4, 1.0f);
            this.g4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? ds7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.d4, 1.0f);
        this.g4 = ofFloat2;
        ofFloat2.addUpdateListener(new si3(this, (byte) 1));
        this.g4.setInterpolator(j63.g);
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
        r7 r7Var = this.n0;
        if (r7Var != null) {
            arrayList.add(new wub(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.t8));
        }
        int i2 = this.Y2;
        yk3 yk3Var = this.D0;
        if (i2 == 0) {
            if (yk3Var != null) {
                arrayList.add(new wub(yk3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
            }
            arrayList.add(new wub(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{wtb.s1}, (vub) null, !this.X ? wtb.A8 : wtb.Xl));
            arrayList.add(new wub(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.C8));
            arrayList.add(new wub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.D8));
        } else {
            if (yk3Var != null) {
                arrayList.add(new wub(yk3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
            }
            arrayList.add(new wub(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{wtb.s1}, (vub) null, !this.X ? wtb.P8 : wtb.Xl));
            arrayList.add(new wub(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Q8));
            arrayList.add(new wub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.R8));
        }
        arrayList.add(new wub(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.x8));
        NumberTextView numberTextView = this.j1;
        int i3 = wtb.y8;
        arrayList.add(new wub(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i3));
        if (this.A0 != null) {
            a aVar = this.actionBar;
            if (aVar == null || !aVar.B()) {
                arrayList.add(new wub(this.A0, 0, new Class[]{zi4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (vub) null, wtb.K8));
                arrayList.add(new wub(this.A0.getTabsContainer(), 262148, new Class[]{xi4.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.I8));
                arrayList.add(new wub(this.A0.getTabsContainer(), 262148, new Class[]{xi4.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.J8));
                arrayList.add(new wub(this.A0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.L8));
            } else {
                arrayList.add(new wub(this.A0, 0, new Class[]{zi4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (vub) null, wtb.xi));
                arrayList.add(new wub(this.A0.getTabsContainer(), 262148, new Class[]{xi4.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.wi));
                arrayList.add(new wub(this.A0.getTabsContainer(), 262148, new Class[]{xi4.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.vi));
            }
        }
        byte b = 6;
        arrayList.addAll(u5f.a(new r10(this, b), wtb.w8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                yk3 yk3Var2 = this.D0;
                if (yk3Var2 != null) {
                    view = yk3Var2.b0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new wub(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.i6));
                        arrayList.add(new wub(view2, 0, new Class[]{te6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, wtb.h6));
                        int i5 = g95.h;
                        arrayList.add(new wub(view2, 4, new Class[]{pqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.o6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                ql3[] ql3VarArr = this.f0;
                if (ql3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < ql3VarArr.length ? ql3VarArr[i4].a : null;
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
                ql3[] ql3VarArr2 = this.f0;
                if (i6 >= ql3VarArr2.length) {
                    break;
                }
                if (this.Y2 == 0) {
                    nl3 nl3Var = ql3VarArr2[i6].a;
                    int i7 = wtb.d6;
                    arrayList.add(new wub(nl3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
                    i = i7;
                } else {
                    nl3 nl3Var2 = ql3VarArr2[i6].a;
                    int i8 = wtb.d6;
                    arrayList.add(new wub(nl3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i8));
                    i = i8;
                }
                boolean z = lka.a;
                int i9 = wtb.q6;
                arrayList.add(new wub(this.f0[i6].a, 0, new Class[]{pqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, i9));
                arrayList.add(new wub(this.f0[i6].a, 0, new Class[]{pqb.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, i9));
                arrayList.add(new wub(this.f0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
                this.f0[i6].d.getClass();
                arrayList.add(new wub((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.z0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new wub(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.wj));
            i10++;
        }
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.i5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.j5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.k5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.m5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.n5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.o5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.q7));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.p5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.q5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.r5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.J5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.t5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.u5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.v5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.w5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.x5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.y5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.z5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.D5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.E5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.H5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.I5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.A5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.B5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.C5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.F5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.K5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.M5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.N5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.O5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.P5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Q5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.R5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.S5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.U5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.V5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.zj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Aj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ej));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Fj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Gj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Hj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ij));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Jj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Kj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Lj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Mj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Oj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Kh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Lh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Mh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Oh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ph));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Qh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Rh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Sh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Th));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Uh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Vh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Wh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Zh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.ai));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.bi));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Xh));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Yh));
        lk4 lk4Var = this.c0;
        if (lk4Var != null) {
            arrayList.addAll(lk4Var.getThemeDescriptions());
            this.c0.updateColors();
        }
        ps3 ps3Var = this.i0;
        if (ps3Var != null) {
            ps3Var.updateColors();
            this.i0.invalidate();
        }
        yk3 yk3Var3 = this.D0;
        if (yk3Var3 != null) {
            l2a l2aVar = yk3Var3.c0;
            SparseArray sparseArray = yk3Var3.h;
            r1a r1aVar = yk3Var3.b0;
            for (int i11 = 0; i11 < r1aVar.getChildCount(); i11++) {
                View childAt = r1aVar.getChildAt(i11);
                if ((childAt instanceof k09) || (childAt instanceof mh3) || (childAt instanceof qi5)) {
                    arrayList.add(new wub(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
                }
            }
            for (int i12 = 0; i12 < yk3Var3.getChildCount(); i12++) {
                if (yk3Var3.getChildAt(i12) instanceof tj4) {
                    arrayList.addAll(((tj4) yk3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof tj4) {
                    arrayList.addAll(((tj4) view3).getThemeDescriptions());
                }
            }
            tj4 tj4Var = yk3Var3.P0;
            if (tj4Var != null) {
                arrayList.addAll(tj4Var.getThemeDescriptions());
            }
            arrayList.add(new wub(l2aVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G6));
            arrayList.add(new wub(l2aVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.y6));
            arrayList.addAll(u5f.a(new r10(yk3Var3, (byte) 17), wtb.y8));
        }
        qm3 qm3Var = this.O1;
        byte b2 = 18;
        if (qm3Var != null) {
            arrayList.addAll(u5f.a(new r10(new bf3(qm3Var, (byte) 4), b2), wtb.d6, wtb.G6, wtb.y6));
        }
        wec wecVar = this.P1;
        if (wecVar != null) {
            arrayList.addAll(u5f.a(new r10(new bf3(wecVar, (byte) 5), b2), wtb.d6, wtb.G6, wtb.y6, wtb.I6, wtb.q7));
        }
        l9 l9Var = this.N1;
        if (l9Var != null) {
            arrayList.addAll(u5f.a(new r10(new bf3(l9Var, b), b2), wtb.d6, wtb.G6, wtb.y6, wtb.I6, wtb.q7));
        }
        return arrayList;
    }

    public final void h3(String str) {
        if (this.actionBar.f(str)) {
            return;
        }
        r6 t = this.actionBar.t(str);
        boolean z = this.X;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new de0(true));
            uub.s(this.i1, wtb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = wtb.z8;
            uub.R(imageView2, wtb.f0(getThemedColor(i), 1, -1), null, uub.M(i), getResourceProvider());
            this.i1.setOnClickListener(new vi3(this, b));
            t.addView(this.i1, sye.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.j1 = numberTextView;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(ol.o());
        this.j1.setTextColor(getThemedColor(wtb.y8));
        t.addView(this.j1, sye.m(1.0f, 0, -1, this.X ? 18 : 72, 0, 0));
        this.j1.setOnTouchListener(new d12((byte) 5));
        this.m1 = t.g(100, R.drawable.msg_pin, ol.M(48.0f));
        this.n1 = t.g(ds7.o1, R.drawable.msg_mute, ol.M(48.0f));
        this.o1 = t.g(ds7.r1, R.drawable.msg_archive, ol.M(48.0f));
        this.l1 = t.h(ds7.m1, R.drawable.msg_delete, ol.M(48.0f), of6.M0(2131751555, null));
        r7 h = t.h(0, R.drawable.ic_ab_other, ol.M(48.0f), of6.M0(2131754834, null));
        t.addView(new View(getParentActivity()), sye.o(5, -1));
        this.s1 = h.e(ds7.p1, R.drawable.msg_archive, of6.M0(2131754157, null));
        this.p1 = h.e(ds7.s1, R.drawable.msg_pin, of6.M0(2131751410, null));
        this.q1 = h.e(ds7.t1, R.drawable.msg_addfolder, of6.M0(2131750769, null));
        this.r1 = h.e(ds7.u1, R.drawable.msg_removefolder, of6.M0(2131750667, null));
        this.u1 = h.e(101, R.drawable.msg_markread, of6.M0(2131748424, null));
        this.t1 = h.e(ds7.n1, R.drawable.msg_clear, of6.M0(2131752046, null));
        this.v1 = h.e(ds7.q1, R.drawable.msg_block, of6.M0(2131753677, null));
        this.n1.setOnLongClickListener(new zi3(this, b2));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(h);
        p5(false);
    }

    public final void h4() {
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
    public final void h5(long j, View view) {
        ArrayList o3;
        int i;
        TLRPC.EncryptedChat a1;
        ValueAnimator valueAnimator;
        int i2;
        ql3[] ql3VarArr;
        float max;
        fl3 fl3Var;
        de0 de0Var;
        A2(j, view);
        boolean B = this.actionBar.B();
        ArrayList arrayList = this.K2;
        boolean z = true;
        char c = 1;
        if (!B) {
            if (this.s3) {
                h3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof e67)) {
                    this.actionBar.setBackButtonDrawable(new de0(false));
                }
            } else {
                h3(null);
            }
            ol.u1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(wtb.d6));
            this.actionBar.V(null, null);
            int i3 = this.f0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.B() && !this.actionBar.C(null))) {
                o3 = getMessagesController().W0(this.Y2);
            } else if (K3(this.f0[0])) {
                eg7 s3 = s3(this.f0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && s3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (uh3.B(j2) && (a1 = getMessagesController().a1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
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
                            ql3[] ql3VarArr2 = this.f0;
                            if (i5 >= ql3VarArr2.length) {
                                break;
                            }
                            ql3VarArr2[i5].d.I = true;
                            i5++;
                        }
                    }
                    int i6 = yg7.s5;
                    G5(131072, true);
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
                        ol.y(view2);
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
                    ql3VarArr = this.f0;
                    if (i2 < ql3VarArr.length) {
                        break;
                    }
                    ql3 ql3Var = ql3VarArr[i2];
                    if (ql3Var != null) {
                        ql3Var.a.M0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, ol.M((!this.L ? 81 : 0) + 48) + this.O);
                if (max != 0.0f) {
                    this.Q = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.x3.addUpdateListener(new ej3(this, max, (byte) 0));
                this.x3.addListener(new sk3(this, max, c == true ? 1 : 0));
                this.x3.setInterpolator(j63.f);
                this.x3.setDuration(200L);
                this.x3.start();
                fl3Var = this.A0;
                if (fl3Var != null) {
                    fl3Var.c(wtb.xi, wtb.wi, wtb.vi, wtb.yi, wtb.w8);
                }
                de0Var = this.g1;
                if (de0Var != null) {
                    de0Var.c(true, 1.0f);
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
                    if (!H3(dialog2)) {
                        if (!getMessagesController().F2(dialog2.id, false)) {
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
                ql3VarArr = this.f0;
                if (i2 < ql3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, ol.M((!this.L ? 81 : 0) + 48) + this.O);
            if (max != 0.0f) {
            }
            this.x3.addUpdateListener(new ej3(this, max, (byte) 0));
            this.x3.addListener(new sk3(this, max, c == true ? 1 : 0));
            this.x3.setInterpolator(j63.f);
            this.x3.setDuration(200L);
            this.x3.start();
            fl3Var = this.A0;
            if (fl3Var != null) {
            }
            de0Var = this.g1;
            if (de0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            A3(true);
            return;
        }
        p5(false);
        this.j1.a(arrayList.size(), z);
    }

    public final void i3() {
        yk3 yk3Var = this.D0;
        if ((yk3Var != null && yk3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        yk3 yk3Var2 = new yk3(this, getParentActivity(), this, this.p2 != null ? 2 : !this.n2 ? 1 : 0, this.T0, this.Y2, this.a3, new uu2(this));
        this.D0 = yk3Var2;
        this.glassEngine.c(yk3Var2);
        ((kl3) this.fragmentView).addView(this.D0, this.C0);
        yk3 yk3Var3 = this.D0;
        yk3Var3.e0.V = new al3(this);
        yk3Var3.l0.setOnItemClickListener(new wi3(this, b3));
        this.D0.q0.setOnItemClickListener(new wi3(this, b));
        this.D0.x0.setOnItemClickListener(new xi3(this, b3));
        this.D0.q0.setOnItemLongClickListener(new wi3(this, b2));
        this.D0.b0.setOnItemClickListener(new wi3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new tj3(this));
        this.D0.setFilteredSearchViewDelegate(new wi3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.v4);
    }

    public final void i4() {
        PasskeysActivity.f0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void i5(long j, View view) {
        int i = -this.N3;
        this.N3 = i;
        ol.B3(i, view, null);
        vx0.E.a();
        String r = j >= 0 ? lhc.r(yg7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
        (getMessagesController().L3() ? b41.b0(this).Q(R.raw.star_premium_2, 36, ol.T2(of6.a0(null, null, 2131743401, r))) : b41.b0(this).K(R.raw.star_premium_2, ol.T2(of6.a0(null, null, 2131743401, r)), of6.M0(2131743400, null), new aj3(this, (byte) 3))).j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        jk3 jk3Var;
        return (this.l2 || (jk3Var = this.H3) == null || jk3Var.getFragment() == null) ? lo2.h(getThemedColor(wtb.d6)) > 0.699999988079071d : this.H3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // dn6
    public final a35 j() {
        return this.r4;
    }

    public final void j3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new tk3(this, parentActivity);
            FrameLayout.LayoutParams d = sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
            kl3 kl3Var = (kl3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.y0 + 1;
            this.y0 = i2;
            kl3Var.addView(undoView, i2, d);
        }
    }

    public final /* synthetic */ void j4() {
        yg7.s1(this.currentAccount).u4(0L, "SETUP_PASSKEY");
        q5();
    }

    public final void j5(boolean z) {
        if (this.f0 == null || this.O3 == z) {
            return;
        }
        this.O3 = z;
        int i = 0;
        while (true) {
            ql3[] ql3VarArr = this.f0;
            if (i >= ql3VarArr.length) {
                return;
            }
            if (z) {
                ql3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.f0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.f0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void k3(final long j, final long j2, boolean z, final q5c q5cVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (K2(j)) {
            int i = this.T0;
            if (i == 11 || i == 12 || i == 13) {
                if (uh3.D(j)) {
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
                    if (!ne2.N(M03) || !ne2.w(1, M03)) {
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
                pd pdVar = new pd(3, null, getParentActivity());
                TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
                tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new oj3(this, pdVar, user, chat, j, tL_messages_checkHistoryImportPeer));
                try {
                    pdVar.q(300L);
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
                    arrayList.add(nj7.a(j, j2));
                    if (this.E2.r(this, arrayList, null, false, this.L2, this.M2, this.N2, q5cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                }
                Runnable kg2Var = new kg2((Object) this, j, (Object) new k40((Object) this, j, j2, (Object) q5cVar, (byte) 2), (byte) 21);
                if (j < 0) {
                    m5(getMessagesController().M0(Long.valueOf(-j)), kg2Var, null);
                    return;
                }
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.I));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = of6.a0(null, null, 2131754059, lhc.k(X12, true), lhc.k(X13, true));
                pd pdVar2 = alertDialog$Builder.a;
                pdVar2.S = a0;
                pdVar2.U = TextUtils.concat(ol.T2(of6.a0(null, null, 2131754060, lhc.k(X12, true), lhc.k(X13, true))));
                alertDialog$Builder.j(of6.a0("Send", null, 2131745355, new Object[0]), new dv2(kg2Var, (byte) 23));
                alertDialog$Builder.g(of6.a0("Cancel", null, 2131752562, new Object[0]), new cx9((byte) 26));
                showDialog(pdVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (uh3.B(j)) {
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (X14 == null) {
                        return;
                    }
                    M0 = of6.M0(2131745311, null);
                    b0 = of6.b0(this.h2, lhc.r(X14));
                    M02 = of6.M0(2131745355, null);
                } else if (!uh3.D(j)) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                    if (M04 == null) {
                        return;
                    }
                    String str = M04.title;
                    if (j2 != 0 && (f = getMessagesController().h4.f(M04.id, j2)) != null) {
                        str = ((Object) str) + " " + f.title;
                    }
                    if (this.j2 != null) {
                        M0 = of6.M0(2131754359, null);
                        b0 = of6.b0(this.j2, str);
                        M02 = of6.M0(2131754479, null);
                    } else {
                        M0 = of6.M0(2131745311, null);
                        b0 = of6.b0(this.i2, str);
                        M02 = of6.M0(2131745355, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = of6.M0(2131745311, null);
                    b0 = of6.b0(this.i2, of6.M0(2131745616, null));
                    M02 = of6.M0(2131745355, null);
                } else {
                    TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                    if (X15 == null || this.h2 == null) {
                        return;
                    }
                    M0 = of6.M0(2131745311, null);
                    b0 = of6.b0(this.h2, lhc.r(X15));
                    M02 = of6.M0(2131745355, null);
                }
                pd pdVar3 = alertDialog$Builder2.a;
                pdVar3.S = M0;
                pdVar3.U = ol.T2(b0);
                alertDialog$Builder2.j(M02, new md() { // from class: pj3
                    @Override // md
                    public final void n(pd pdVar4, int i2) {
                        rl3.this.k3(j, j2, false, q5cVar);
                    }
                });
                alertDialog$Builder2.g(of6.M0(2131752562, null), null);
                if (showDialog(pdVar3) == null) {
                    pdVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void k4() {
        yg7.s1(this.currentAccount).u4(0L, "PREMIUM_GRACE");
        q5();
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
    public final void k5(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        yk3 yk3Var;
        boolean z6;
        uoc uocVar;
        TLRPC.Chat chat;
        jk3 jk3Var;
        yk3 yk3Var2;
        yk3 yk3Var3;
        float f;
        gk3 gk3Var;
        yk3 yk3Var4;
        boolean z7 = z3;
        this.b.a(z, z7);
        byte b = 0;
        if (z) {
            i3();
        } else {
            A5(false);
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
                    yk3Var = this.D0;
                    if (yk3Var != null) {
                        yk3Var.R0 = z5;
                    }
                    z6 = z5 || this.L;
                    this.u3 = z6;
                    if (z6) {
                        this.v3 = true;
                    }
                    uocVar = this.b0;
                    if (uocVar != null && yk3Var != null && !z5 && this.a3 == 0) {
                        uoc k = yk3Var.k(-2, false);
                        this.b0 = k;
                        this.a0.addView(k, 0, sye.e(-1, -1, ds7.D1));
                    } else if (this.a0 != null && z5 && this.a3 == 0) {
                        ol.C2(uocVar);
                        this.b0 = null;
                    }
                    if (this.D0 != null) {
                        c3(false);
                        this.D0.setKeyboardHeight(((kl3) this.fragmentView).getKeyboardHeight());
                        yk3 yk3Var5 = this.D0;
                        yk3Var5.D0.clear();
                        yk3Var5.K();
                    }
                    chat = this.b3;
                    if (chat == null) {
                        jk4 jk4Var = new jk4(R.drawable.search_users_filled, 4, uh3.t(chat));
                        jk4Var.f = this.b3;
                        B2(jk4Var);
                    } else if (this.Y2 != 0 && ((jk3Var = this.H3) == null || !jk3Var.c())) {
                        B2(new jk4(R.drawable.chats_archive, 2131754135, null, 7));
                    }
                }
            }
            z5 = false;
            yk3Var = this.D0;
            if (yk3Var != null) {
            }
            if (z5) {
            }
            this.u3 = z6;
            if (z6) {
            }
            uocVar = this.b0;
            if (uocVar != null) {
            }
            if (this.a0 != null) {
                ol.C2(uocVar);
                this.b0 = null;
            }
            if (this.D0 != null) {
            }
            chat = this.b3;
            if (chat == null) {
            }
        } else {
            s5(false, z7);
        }
        if (z7 && (yk3Var4 = this.D0) != null && yk3Var4.e0.M()) {
            ol.h3(getParentActivity(), this.classGuid);
        } else {
            ol.W2(getParentActivity(), this.classGuid);
        }
        if (!z && (gk3Var = this.F0) != null && this.H0) {
            gk3Var.setVisibility(0);
        }
        Object[] objArr = lka.o() == 0 || !fc6.e(32768);
        if (z7) {
            if (z) {
                yk3 yk3Var6 = this.D0;
                if (yk3Var6 != null) {
                    yk3Var6.setVisibility(0);
                    yk3 yk3Var7 = this.D0;
                    yk3Var7.setPosition(0);
                    if (yk3Var7.e0.b() > 0) {
                        yk3Var7.f0.g1(0, 0);
                    }
                    u86 u86Var = yk3Var7.k0;
                    if (u86Var != null) {
                        u86Var.g1(0, 0);
                    }
                    u86 u86Var2 = yk3Var7.p0;
                    if (u86Var2 != null) {
                        u86Var2.g1(0, 0);
                    }
                    u86 u86Var3 = yk3Var7.w0;
                    if (u86Var3 != null) {
                        u86Var3.g1(0, 0);
                    }
                    yk3Var7.h.clear();
                }
                t5(true, null, null, false, false);
                uoc uocVar2 = this.b0;
                if (uocVar2 != null) {
                    uocVar2.b(false, false);
                }
            } else {
                this.f0[0].a.setVisibility(0);
                this.f0[0].setVisibility(0);
            }
            U4(true, true);
            this.f0[0].a.setVerticalScrollBarEnabled(false);
            yk3 yk3Var8 = this.D0;
            if (yk3Var8 != null) {
                uub.h(wtb.d6, getResourceProvider(), yk3Var8);
            }
            this.y1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            ql3 ql3Var = this.f0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(ql3Var, (Property<ql3, Float>) property, z ? 0.0f : 1.0f));
            ql3[] ql3VarArr = this.f0;
            if (objArr == true) {
                ql3VarArr[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(ql3VarArr[0], (Property<ql3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.f0[0], (Property<ql3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            jk3 jk3Var2 = this.H3;
            if (jk3Var2 != null) {
                jk3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.H3, (Property<jk3, Float>) property, z ? 0.0f : 1.0f));
            }
            yk3 yk3Var9 = this.D0;
            if (yk3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(yk3Var9, (Property<yk3, Float>) property, z ? 1.0f : 0.0f));
                if (this.L) {
                    float M = ol.M(81.0f) + this.O + ol.M(48.0f);
                    yk3 yk3Var10 = this.D0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(yk3Var10, this.J3, f, M));
                }
                yk3 yk3Var11 = this.D0;
                if (objArr == true) {
                    yk3Var11.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(yk3Var11, (Property<yk3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.D0, (Property<yk3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.h0 != null) {
                w5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new si3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.y1.playTogether(arrayList2);
            this.y1.setDuration(z ? 200L : 180L);
            this.y1.setInterpolator(j63.g);
            if (!z) {
                this.y1.setStartDelay(20L);
            }
            this.y1.addListener(new pk3(this, z, b));
            this.r3.d();
            this.y1.start();
        } else {
            U4(false, true);
            ql3[] ql3VarArr2 = this.f0;
            if (z) {
                ql3VarArr2[0].a.h1();
            } else {
                nl3 nl3Var = ql3VarArr2[0].a;
                if (nl3Var.h1) {
                    nl3Var.h1 = false;
                    nl3Var.O0(false);
                }
            }
            this.f0[0].setAlpha(z ? 0.0f : 1.0f);
            ql3[] ql3VarArr3 = this.f0;
            if (objArr == true) {
                ql3VarArr3[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                ql3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.f0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            yk3 yk3Var12 = this.D0;
            if (yk3Var12 != null) {
                yk3Var12.setAlpha(z ? 1.0f : 0.0f);
                yk3 yk3Var13 = this.D0;
                if (objArr == true) {
                    yk3Var13.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    yk3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.D0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.D0.setVisibility(z ? 0 : 8);
            }
            el3 el3Var = this.Y;
            if (el3Var != null) {
                el3Var.setTranslationY(u3() + (z ? -ol.M(36.0f) : 0));
            }
            if (this.F0 != null) {
                if (!this.H0 || isInPreviewMode() || z) {
                    this.F0.setVisibility(8);
                } else {
                    this.F0.setVisibility(0);
                }
            }
            X4(z ? 1.0f : 0.0f);
            this.fragmentView.invalidate();
        }
        int i2 = this.y;
        if (i2 >= 0 && (yk3Var3 = this.D0) != null) {
            yk3Var3.setPosition(yk3Var3.M(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (yk3Var2 = this.D0) != null) {
            yk3Var2.setPosition((yk3Var2.t0 ? 1 : 0) + 5);
            A5(true);
        }
        b3();
        q5();
    }

    public final void l3(Canvas canvas, int i) {
        qo5 qo5Var;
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
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (qo5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) qo5Var).n(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void l4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        yg7.s1(this.currentAccount).u4(0L, tL_pendingSuggestion.suggestion);
        q5();
    }

    public final void l5() {
        int i;
        int i2;
        if (this.N0 != null || lka.v) {
            return;
        }
        if (!this.L || this.F0.g()) {
            n6a[] n6aVarArr = new n6a[1];
            TLRPC.User f = xgc.h(xgc.t0).f();
            tra titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.F3.f();
                Drawable drawable = this.F3.f[0];
                Rect rect = ol.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - ol.M(16.0f);
                i = ol.M(4.0f) + (rect.centerX() - ol.M(16.0f));
                ln lnVar = this.G3;
                if (lnVar != null) {
                    lnVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            kk3 kk3Var = new kk3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), n6aVarArr);
            if (f != null && uh3.g(f.emoji_status) > 0) {
                kk3Var.setExpireDateHint(uh3.g(f.emoji_status));
            }
            Long l = this.D3;
            if (l != null) {
                kk3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.F3.f[0];
                kk3Var.setSelected(drawable2 instanceof dm ? Long.valueOf(((dm) drawable2).h()) : null);
            }
            kk3Var.setSaveState(1);
            kk3Var.y(this.F3, titleTextView);
            lk3 lk3Var = new lk3(this, kk3Var);
            this.N0 = lk3Var;
            n6aVarArr[0] = lk3Var;
            lk3Var.showAsDropDown(this.actionBar, ol.M(16.0f), i2, 48);
            n6aVarArr[0].a();
        }
    }

    public final void m3(long j, boolean z) {
        if (this.f0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            ql3[] ql3VarArr = this.f0;
            if (i >= ql3VarArr.length) {
                return;
            }
            int childCount = ql3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.f0[i].a.getChildAt(i2);
                    if (childAt instanceof mh3) {
                        mh3 mh3Var = (mh3) childAt;
                        if (mh3Var.getDialogId() == j) {
                            mh3Var.e0(z, true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void m4() {
        yg7.s1(this.currentAccount).u4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        q5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0069, code lost:
    
        if (r13.H.bot_admin_rights != null) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [org.telegram.ui.ActionBar.e, rl3] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        boolean V = ne2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = of6.a0(null, null, 2131754059, chat.title, lhc.k(X1, true));
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = a02;
        SpannableStringBuilder T2 = ol.T2(of6.a0(null, null, 2131754060, chat.title, lhc.k(X1, true)));
        Boolean bool = this.H.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().y2(chat, X1)) {
            charSequence = r10;
        }
        if (this.H.bot_admin_rights == null) {
            a0 = of6.a0(null, null, 2131754062, lhc.k(X1, true), chat.title);
        } else {
            String k = lhc.k(X1, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.H.bot_admin_rights;
            int i = hh9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                my6.q(1, V ? of6.M0(2131751281, null) : of6.M0(2131751280, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                my6.q(1, of6.M0(2131751269, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                my6.q(1, of6.M0(2131751276, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                my6.q(1, of6.M0(V ? 2131751278 : 2131751273, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                my6.q(1, of6.M0(2131751285, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                my6.q(1, of6.M0(2131751287, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                my6.q(1, of6.M0(2131751270, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                my6.q(1, of6.M0(2131751288, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                my6.q(1, of6.M0(2131751260, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                my6.q(1, of6.M0(2131744544, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                my6.q(1, of6.M0(2131748435, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((ih9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((ih9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = of6.a0(null, null, 2131754061, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", ol.T2(a0));
        pdVar.U = TextUtils.concat(T2, charSequence);
        alertDialog$Builder.j(of6.a0("Send", null, 2131745355, new Object[0]), new ae(runnable, (byte) 7));
        alertDialog$Builder.g(of6.a0("Cancel", null, 2131752562, new Object[0]), new ae(runnable2, (byte) 8));
        showDialog(pdVar);
    }

    public final void n4(lk0 lk0Var) {
        ArrayList arrayList = lk0Var.c;
        if (arrayList.size() != 1) {
            j05.a1(false, lk0Var);
            return;
        }
        g15 g15Var = new g15(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        g15Var.V0(true);
        showDialog(g15Var);
    }

    public final void n5(boolean z) {
        ql3[] ql3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            ql3VarArr = this.f0;
            if (i2 >= ql3VarArr.length) {
                break;
            }
            ql3VarArr[i2].a.G0();
            i2++;
        }
        char c = (!z || ql3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = ql3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().T0().size()) {
            return;
        }
        eg7 eg7Var = (eg7) getMessagesController().T0().get(this.f0[c].h);
        boolean d = eg7Var.d();
        ql3[] ql3VarArr2 = this.f0;
        if (d) {
            ql3 ql3Var = ql3VarArr2[c];
            ql3Var.s = this.T0;
            nl3 nl3Var = ql3Var.a;
            int i4 = nl3.C3;
            nl3Var.K1();
        } else {
            if (ql3VarArr2[c ^ 1].s == 7) {
                ql3VarArr2[c].s = 8;
            } else {
                ql3VarArr2[c].s = 7;
            }
            ql3VarArr2[c].a.setScrollEnabled(true);
            yg7 messagesController = getMessagesController();
            char c2 = this.f0[c].s == 8 ? (char) 1 : (char) 0;
            eg7[] eg7VarArr = messagesController.N;
            eg7 eg7Var2 = eg7VarArr[c2];
            if (eg7Var2 != eg7Var) {
                eg7VarArr[c2] = eg7Var;
                int i5 = c2 ^ 1;
                if (eg7VarArr[i5] == eg7Var) {
                    eg7VarArr[i5] = null;
                }
                if (eg7VarArr[c2] != null) {
                    messagesController.g5(null);
                } else if (eg7Var2 != null) {
                    eg7Var2.k.clear();
                    eg7Var2.l.clear();
                }
            }
        }
        ql3[] ql3VarArr3 = this.f0;
        if (ql3VarArr3.length > 1) {
            ql3VarArr3[1].F = eg7Var.p;
        }
        ql3 ql3Var2 = ql3VarArr3[c];
        wj3 wj3Var = ql3Var2.d;
        wj3Var.h = ql3Var2.s;
        wj3Var.f();
        ql3 ql3Var3 = this.f0[c];
        sj3 sj3Var = ql3Var3.c;
        if (ql3Var3.s == 0 && y3() && this.f0[c].w == 2) {
            i = 1;
        }
        sj3Var.g1(i, (int) this.O);
        M2(this.f0[c]);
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
        yg7 s1 = yg7.s1(k5.a(i).a);
        zl6 zl6Var = s1.R;
        ArrayList arrayList2 = s1.K;
        ArrayList arrayList3 = s1.J;
        ArrayList arrayList4 = s1.I;
        ArrayList arrayList5 = s1.H;
        ArrayList arrayList6 = s1.M;
        ArrayList arrayList7 = s1.G;
        if (i2 == 0) {
            return (i3 == 0 && E3()) ? s1.q4 : s1.W0(i3);
        }
        if (i2 == 10 || i2 == 13) {
            return s1.F;
        }
        if (i2 == 2) {
            ArrayList arrayList8 = new ArrayList(arrayList4.size() + arrayList5.size() + arrayList7.size() + 2);
            if (arrayList5.size() > 0 && this.A2) {
                arrayList8.add(new ml3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.x2) {
                arrayList8.add(new ml3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.A2 && ne2.U(i, -dialog.id)) || (this.x2 && (ne2.m0(i, -dialog.id) || !ne2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new ml3(2));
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
            eg7 eg7Var = s1.N[i2 != 7 ? 1 : 0];
            return eg7Var == null ? s1.W0(i3) : this.T0 == 3 ? eg7Var.l : eg7Var.k;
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
                    if (A4(getMessagesController().X1(Long.valueOf(dialog2.id)))) {
                        arrayList9.add(dialog2);
                    }
                }
                for (TLRPC.User user : concurrentHashMap.values()) {
                    if (user != null && !zl6Var.d(user.id) && A4(user)) {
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
                        if (z4(getMessagesController().M0(Long.valueOf(-dialog3.id)), X1)) {
                            arrayList9.add(dialog3);
                        }
                    }
                    for (TLRPC.Chat chat : concurrentHashMap2.values()) {
                        if (chat != null && !zl6Var.d(-chat.id) && z4(chat, X1)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (ne2.T(chat)) {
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
                if (X12 != null && !lhc.z(X12)) {
                    if (!r9) {
                        if (X12.bot) {
                            if (this.C2) {
                                if (lhc.D(X12)) {
                                }
                            }
                        } else if (this.B2) {
                            if (lhc.D(X12)) {
                            }
                        }
                        this.Z3.add(dialog4);
                    } else if (!lhc.C(X12.id) && !yg7.J2(X12)) {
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
                if (M0 != null && !ne2.V(M0)) {
                    if (r9) {
                        if (ne2.n0(M0)) {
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
                if (M02 != null && !ne2.V(M02)) {
                    if (r9) {
                        if (ne2.n0(M02)) {
                            this.Z3.add(dialog6);
                        }
                    } else if (s1.x(dialog6)) {
                        if (this.z2) {
                            if (!ne2.n0(M02)) {
                                this.Z3.add(dialog6);
                            }
                        }
                        if (this.y2 && ne2.n0(M02)) {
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
        yg7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.Z3;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.t4);
        }
        return this.Z3;
    }

    public final void o4() {
        nk0 a = nk0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        lk0 lk0Var = a.c;
        if (lk0Var != null && !set.contains(lk0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = yg7.s1(i).Y3.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            ds7.f(i).k(ds7.j5, new Object[0]);
        }
        yg7.s1(this.currentAccount).u4(0L, "BIRTHDAY_CONTACTS_TODAY");
        q5();
        t31 G = b41.b0(this).G(R.raw.gift, 4, of6.M0(2131753315, null));
        G.j = 5000;
        G.j();
    }

    public final void o5() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        o1a o1aVar = this.a0;
        float measuredHeight = (o1aVar == null || o1aVar.getVisibility() == 8) ? 0.0f : this.a0.getMeasuredHeight();
        float M = this.L ? ol.M(81.0f) : 0.0f;
        boolean z = this.L;
        float f8 = this.O;
        float f9 = this.z1;
        if (z) {
            f = (measuredHeight * f9) + ig4.A(1.0f, f9, M, f8);
            f2 = this.z3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.z3;
        }
        float f10 = f + f2 + this.U;
        el3 el3Var = this.Y;
        float M2 = ol.M(4.0f) * ((el3Var == null || el3Var.getVisibility() != 0) ? 0.0f : this.Y.getAlpha());
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            fl3Var.setTranslationY(f10 - M2);
            f4 = this.A0.getAlpha();
            f5 = (this.A0.getUnreadOnlyBannerHeight() + ol.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        ul3 ul3Var = this.L1;
        if (ul3Var != null) {
            ul3Var.setTranslationY(ol.S1(f3 - M2, (-ol.M(3.0f)) - (this.b0 == null ? ol.M(44.0f) : 0), this.b.e));
            f6 = this.L1.getMetadata().c.a;
            f7 = this.L1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        tl3 tl3Var = this.M1;
        if (tl3Var != null) {
            tl3Var.setTranslationY(f10 - M2);
            float V1 = ol.V1(Math.min(f6, f4), ol.M(7.0f), ol.M(50.0f));
            tl3 tl3Var2 = this.M1;
            float min = Math.min(ol.M(40.0f), (f7 + f5) - V1);
            Matrix matrix = tl3Var2.b;
            if (tl3Var2.e != V1 || tl3Var2.f != min) {
                tl3Var2.e = V1;
                tl3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, V1);
                LinearGradient linearGradient = tl3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                tl3Var2.invalidate();
            }
            this.M1.setAlpha(Math.max(f4, f6));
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
            by5 by5Var = this.M0;
            if (by5Var == null) {
                fl3 fl3Var = this.A0;
                if (fl3Var == null || !fl3Var.n) {
                    a aVar = this.actionBar;
                    if (aVar == null || !aVar.B()) {
                        if (!this.b.f) {
                            fl3 fl3Var2 = this.A0;
                            if (fl3Var2 != null && fl3Var2.getVisibility() == 0 && !this.j3) {
                                fl3 fl3Var3 = this.A0;
                                if (!fl3Var3.Q && !this.o3) {
                                    ArrayList arrayList = fl3Var3.h;
                                    if (!arrayList.isEmpty() && fl3Var3.M != ((vi4) arrayList.get(0)).a) {
                                        if (z) {
                                            fl3 fl3Var4 = this.A0;
                                            ArrayList arrayList2 = fl3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                fl3Var4.i((vi4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            zj3 zj3Var = this.D1;
                            if (zj3Var == null || !zj3Var.U0()) {
                                gk3 gk3Var = this.F0;
                                if (gk3Var.P != 0 || gk3Var.T.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                gk3Var.h.C0(0);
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
                        yk3 yk3Var = this.D0;
                        if (yk3Var != null && yk3Var.getVisibility() == 0) {
                            this.D0.Q(false);
                        }
                        A3(true);
                        return false;
                    }
                } else if (z) {
                    fl3Var.setIsEditing(false);
                    d5(false);
                    return false;
                }
            } else if (z) {
                by5Var.v();
                this.M0 = null;
                return false;
            }
        } else if (z) {
            this.H3.a();
            yk3 yk3Var2 = this.D0;
            if (yk3Var2 != null) {
                yk3Var2.R();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        tb tbVar;
        fl3 fl3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                yk3 yk3Var = this.D0;
                if (yk3Var != null) {
                    yk3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (fl3Var = this.A0) != null && fl3Var.getVisibility() == 0 && this.r.f) {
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
        if (!isInPreviewMode() && (tbVar = this.L0) != null && tbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        X2();
        this.s0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        ek5 ek5Var;
        super.onBecomeFullyVisible();
        if (F3()) {
            SharedPreferences e1 = yg7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = o3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                yg7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                b5();
            }
        }
        if (this.s0 && !this.t0 && (ek5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            ek5Var.w();
        }
        ol.e3(new aj3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        by5 by5Var = this.M0;
        if (by5Var != null) {
            by5Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        pd pdVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (pdVar = this.V1) != null && dialog == pdVar && getParentActivity() != null) {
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
            this.W1 = yg7.f1().getBoolean("askAboutContacts", true);
            lka.t();
        }
        ds7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new gea(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.d(ds7.l4);
            if (!this.n2) {
                this.L3.d(ds7.L4);
                this.L3.d(ds7.D4);
                this.L3.b(ds7.Q2);
                this.L3.b(ds7.d2);
            }
            gea geaVar = this.L3;
            geaVar.b(ds7.r);
            geaVar.b(ds7.N2);
            geaVar.b(ds7.O2);
            geaVar.b(ds7.P2);
            geaVar.b(2);
            geaVar.b(ds7.Y);
            geaVar.b(ds7.N);
            geaVar.b(ds7.H2);
            geaVar.b(ds7.h0);
            geaVar.b(ds7.f0);
            geaVar.b(ds7.I);
            geaVar.b(ds7.J);
            geaVar.b(ds7.L);
            geaVar.b(ds7.P0);
            geaVar.b(ds7.s0);
            geaVar.b(ds7.t5);
            geaVar.b(ds7.S0);
            geaVar.b(ds7.T1);
            geaVar.b(ds7.e5);
            geaVar.b(ds7.J2);
            geaVar.b(ds7.d0);
            geaVar.b(ds7.s1);
            geaVar.b(ds7.b5);
            geaVar.b(ds7.c5);
            geaVar.b(ds7.M);
            geaVar.b(ds7.p5);
            geaVar.b(ds7.i5);
            this.L3.d(ds7.n0);
        }
        gea geaVar2 = this.L3;
        geaVar2.b(ds7.v);
        geaVar2.b(ds7.V4);
        geaVar2.b(ds7.d5);
        geaVar2.b(ds7.T);
        geaVar2.b(ds7.O4);
        geaVar2.b(ds7.w5);
        geaVar2.b(ds7.y5);
        geaVar2.b(ds7.a3);
        geaVar2.b(ds7.e3);
        geaVar2.b(ds7.j5);
        geaVar2.b(ds7.z3);
        geaVar2.b(ds7.B3);
        geaVar2.b(ds7.V5);
        geaVar2.b(ds7.W5);
        geaVar2.b(ds7.R3);
        geaVar2.b(ds7.S3);
        if (this.T0 == 0) {
            this.L3.b(ds7.C5);
            this.L3.b(ds7.P1);
        }
        x4(getAccountInstance());
        wbb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new abb(O1, (byte) 4));
            }
        }
        getMessagesController().i3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            cb3 cb3Var = this.X3;
            if (cb3Var.getParent() != null) {
                ((ViewGroup) cb3Var.getParent()).removeView(cb3Var);
            }
            this.X3 = null;
        }
        if (F3()) {
            wbb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().Q3) {
            wy9 F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().d3(0, this.a3, true);
        }
        nk0 a = nk0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = d21.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new ff(a, (byte) 3));
            }
        }
        this.o4 = this.X ? ol.M(72.0f) : 0;
        this.p4 = this.X ? ol.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        ol.r(this.T3);
        ol.r(this.Q3);
        this.P3.y();
        super.onFragmentDestroy();
        gea geaVar = this.L3;
        if (geaVar != null) {
            geaVar.a();
            this.L3 = null;
        }
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.g1();
        }
        gka gkaVar = this.I2;
        if (gkaVar != null) {
            gkaVar.j();
        }
        ui3 ui3Var = this.J2;
        if (ui3Var != null) {
            ol.r(ui3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = j15.h1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            zj3 zj3Var = this.D1;
            int i = 0;
            if (zj3Var == null || !zj3Var.U0()) {
                while (true) {
                    ql3[] ql3VarArr = this.f0;
                    if (i >= ql3VarArr.length) {
                        break;
                    }
                    ql3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(f);
                    t31 t31Var = this.q3;
                    if (t31Var != null) {
                        t31Var.l();
                    }
                }
                yk3 yk3Var = this.D0;
                if (yk3Var != null) {
                    yk3Var.setTranslationY(this.K0 + this.J0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                ql3[] ql3VarArr2 = this.f0;
                if (i >= ql3VarArr2.length) {
                    break;
                }
                ql3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(0.0f);
                t31 t31Var2 = this.q3;
                if (t31Var2 != null) {
                    t31Var2.l();
                }
            }
            yk3 yk3Var2 = this.D0;
            if (yk3Var2 != null) {
                yk3Var2.setTranslationY(this.J0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ol.r(this.Q3);
        this.P3.y();
        t31 t31Var = this.T;
        if (t31Var != null) {
            t31Var.b();
            this.T = null;
        }
        jk3 jk3Var = this.H3;
        if (jk3Var != null) {
            jk3Var.r = true;
            qk3 qk3Var = jk3Var.a;
            if (qk3Var != null) {
                qk3Var.onPause();
            }
        }
        by5 by5Var = this.M0;
        if (by5Var != null) {
            by5Var.v();
        }
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.i1();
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
            ql3[] ql3VarArr = this.f0;
            if (i >= ql3VarArr.length) {
                return;
            }
            ql3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        xb0 xb0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (xb0Var = FilesMigrationService.e) == null) {
                    return;
                }
                xb0Var.y0();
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
                            eu7.n(this.currentAccount).Y();
                            break;
                        } else {
                            nt7.y0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            br5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            ol.d3(new aj3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = yg7.f1().edit();
                            this.W1 = false;
                            edit.putBoolean("askAboutContacts", false).commit();
                            break;
                        }
                }
            }
        }
        if (this.B0) {
            this.B0 = false;
            e5();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        rl3 rl3Var;
        ql3 ql3Var;
        wj3 wj3Var;
        r2a r2aVar;
        tb tbVar;
        super.onResume();
        w4();
        gk3 gk3Var = this.F0;
        if (gk3Var != null) {
            ArrayList arrayList = gk3Var.y;
            wbb wbbVar = gk3Var.s;
            wbbVar.k(wbbVar.g);
            wbbVar.k(wbbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = wbbVar.x(((ki3) arrayList.get(i)).c);
                if (x != null) {
                    wbbVar.Z(x);
                }
            }
        }
        jk3 jk3Var = this.H3;
        if (jk3Var != null) {
            jk3Var.r = false;
            qk3 qk3Var = jk3Var.a;
            if (qk3Var != null) {
                qk3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).w() && (tbVar = this.L0) != null && tbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                ql3[] ql3VarArr = this.f0;
                if (i2 >= ql3VarArr.length) {
                    break;
                }
                ql3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().g5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    ql3[] ql3VarArr2 = this.f0;
                    if (i3 >= ql3VarArr2.length) {
                        break;
                    }
                    ql3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        F5(-1, false);
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.j1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        yk3 yk3Var = this.D0;
        if (yk3Var != null && (r2aVar = yk3Var.e0) != null) {
            r2aVar.f();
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
                boolean z3 = (i4 <= 28 || d21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                rl3Var = this;
                sw2 sw2Var = new sw2(rl3Var, z4, z2, z3, parentActivity);
                if (rl3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                ol.e3(sw2Var, j);
            } else {
                rl3Var = this;
            }
        } else {
            rl3Var = this;
            if (!rl3Var.n2 && rl3Var.Y2 == 0 && rl3Var.a3 == 0 && caf.b() && !caf.a()) {
                if (rl3Var.getParentActivity() == null) {
                    return;
                }
                if (!yg7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl3Var.getParentActivity());
                    int i5 = wtb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, rl3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, rl3Var.getResourceProvider());
                    String M0 = of6.M0(2131747012, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.U = M0;
                    alertDialog$Builder.j(of6.M0(2131747014, null), new wi3(rl3Var, b));
                    alertDialog$Builder.g(of6.M0(2131751729, null), new cc3((byte) 17));
                    rl3Var.showDialog(pdVar);
                }
            } else if (rl3Var.Y2 == 0 && rl3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (rl3Var.getParentActivity() == null) {
                    return;
                }
                if (!yg7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rl3Var.getParentActivity());
                    int i6 = wtb.L5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, rl3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, rl3Var.getResourceProvider());
                    String M02 = of6.M0(2131747028, null);
                    pd pdVar2 = alertDialog$Builder2.a;
                    pdVar2.U = M02;
                    alertDialog$Builder2.j(of6.M0(2131747014, null), new wi3(rl3Var, b2));
                    alertDialog$Builder2.g(of6.M0(2131751729, null), new cc3((byte) 18));
                    rl3Var.showDialog(pdVar2);
                }
            }
        }
        rl3Var.e5();
        if (rl3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                ql3[] ql3VarArr3 = rl3Var.f0;
                if (i7 >= ql3VarArr3.length) {
                    break;
                }
                ql3 ql3Var2 = ql3VarArr3[i7];
                if (ql3Var2.s == 0 && ql3Var2.w == 2 && ql3Var2.c.K0() == 0 && rl3Var.y3()) {
                    rl3Var.f0[i7].c.g1(1, (int) rl3Var.O);
                }
                ql3[] ql3VarArr4 = rl3Var.f0;
                if (i7 == 0) {
                    ql3VarArr4[i7].d.getClass();
                } else {
                    ql3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        rl3Var.g5();
        rl3Var.setBulletinDelegate(new sy(rl3Var, b2));
        if (rl3Var.s3) {
            ol.W2(rl3Var.getParentActivity(), rl3Var.classGuid);
        }
        rl3Var.G5(0, false);
        rl3Var.w5(false, true);
        rl3Var.E5(false);
        rl3Var.N2();
        rl3Var.X2();
        if (rl3Var.A0 == null || (ql3Var = rl3Var.f0[0]) == null || (wj3Var = ql3Var.d) == null) {
            return;
        }
        int i8 = wj3Var.h;
        if (i8 == 7 || i8 == 8) {
            eg7 eg7Var = rl3Var.getMessagesController().N[i8 != 7 ? (char) 1 : (char) 0];
            if (eg7Var != null) {
                rl3Var.A0.k(eg7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (lka.o() <= 0) {
            boolean z2 = d21.a;
        } else if (this.f4 && this.g4 == null) {
            Z4(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(wtb.d6));
            H2();
            r5();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        tb tbVar;
        rl3 rl3Var;
        jk3 jk3Var = this.H3;
        if (jk3Var == null || !jk3Var.c()) {
            if (z && (tbVar = this.L0) != null && tbVar.getVisibility() == 0) {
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
        if (!z && (rl3Var = this.Z2) != null) {
            rl3Var.removeSelfFromStack();
        }
        X2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        jk3 jk3Var = this.H3;
        if (jk3Var == null || !jk3Var.c()) {
            tb tbVar = this.L0;
            if (tbVar != null && tbVar.getVisibility() == 0) {
                tb tbVar2 = this.L0;
                if (z) {
                    tbVar2.setAlpha(1.0f - f);
                } else {
                    tbVar2.setAlpha(f);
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

    public final void p4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            t31 I = b41.b0(this).I(R.raw.gift, of6.M0(2131746572, null), of6.M0(2131746571, null));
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
            wt2.v(null, 2131743520, b41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = of6.M0(2131746568, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131746569, null);
            alertDialog$Builder.j(of6.M0(2131747545, null), null);
            showDialog(pdVar);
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
    public final void p5(boolean z) {
        boolean z2;
        r7 r7Var;
        ?? r5;
        a8 a8Var;
        r7 r7Var2;
        fl3 fl3Var;
        vi4 e;
        fl3 fl3Var2;
        vi4 e2;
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
                boolean H3 = H3(dialog);
                boolean z3 = dialog.unread_count != 0 || dialog.unread_mark;
                if (getMessagesController().u2(j2)) {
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
                } else if (j2 != j && dialog.community_id == 0 && j2 != 777000 && !getMessagesController().F2(j2, false)) {
                    i5++;
                }
                if (dialog.community_id != 0) {
                    i3++;
                }
                if (!uh3.D(j2) || j2 == j || j2 == 489000 || yg7.J2(getMessagesController().X1(Long.valueOf(j2)))) {
                    i7++;
                } else if (my6.v("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.U2++;
                }
                if (uh3.x(dialog)) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (getMessagesController().F2(dialog.id, true)) {
                        this.T2++;
                        int i8 = getMessagesController().t2;
                        int i9 = yg7.s5;
                        if (i8 == 1) {
                            i2++;
                            this.X2 = true;
                        }
                    } else {
                        if (H3) {
                            i6++;
                        } else {
                            this.Q2++;
                        }
                        if (M0 == null || !M0.megagroup) {
                            this.T2++;
                        } else if (ne2.t0(M0)) {
                            this.T2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = uh3.y(dialog.id);
                    if (y) {
                        getMessagesController().M0(Long.valueOf(-dialog.id));
                    }
                    if (uh3.B(dialog.id)) {
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        X1 = (y || !uh3.D(dialog.id)) ? null : getMessagesController().X1(Long.valueOf(dialog.id));
                    }
                    if (X1 != null && X1.bot) {
                        int i10 = yg7.s5;
                    }
                    if (H3) {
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
                    a8Var3.setText(of6.M0(2131752045, null));
                } else {
                    a8Var3.setText(of6.M0(2131752046, null));
                }
            } else {
                a8Var2.setVisibility(8);
            }
        }
        a8 a8Var4 = this.s1;
        if (a8Var4 != null && this.o1 != null) {
            if (this.V2 != 0 && i3 == 0 && this.a3 == 0) {
                String M02 = of6.M0(2131743556, null);
                this.s1.j(M02, R.drawable.msg_unarchive, null);
                this.o1.setIcon(R.drawable.msg_unarchive);
                this.o1.setContentDescription(M02);
                fl3 fl3Var3 = this.A0;
                if (fl3Var3 == null || fl3Var3.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.a3 == 0) {
                String M03 = of6.M0(2131754157, null);
                this.s1.j(M03, R.drawable.msg_archive, null);
                this.o1.setIcon(R.drawable.msg_archive);
                this.o1.setContentDescription(M03);
                fl3 fl3Var4 = this.A0;
                if (fl3Var4 == null || fl3Var4.getVisibility() != 0) {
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
                fl3 fl3Var5 = this.A0;
                if (fl3Var5 == null || fl3Var5.getVisibility() != 0) {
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
            fl3 fl3Var6 = this.A0;
            boolean z4 = fl3Var6 == null || fl3Var6.getVisibility() != 0 || ((e2 = (fl3Var2 = this.A0).e()) != null && e2.a == fl3Var2.M);
            if (!z4) {
                try {
                    z4 = size >= o3(this.currentAccount, this.f0[0].d.h, this.Y2, this.U1).size();
                } catch (Exception unused) {
                }
            }
            a8 a8Var6 = this.r1;
            if (!z4) {
                z2 = false;
                a8Var6.setVisibility(0);
                if (this.q1 != null) {
                    if (this.Y2 != 1) {
                        if (this.A0 != null && p3(z2) > 0.5f && (e = (fl3Var = this.A0).e()) != null && e.a == fl3Var.M) {
                            int i13 = vj4.s1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().G0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                eg7 eg7Var = (eg7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!vj4.y0(this, eg7Var, arrayList6, true, true).isEmpty() && !eg7Var.d()) {
                                    arrayList4.add(eg7Var);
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
                    this.n1.setContentDescription(of6.M0(2131752122, null));
                } else {
                    r5 = 0;
                    r7Var.setIcon(R.drawable.msg_mute);
                    this.n1.setContentDescription(of6.M0(2131752132, null));
                }
                a8Var = this.u1;
                if (a8Var != 0) {
                    if (this.P2 != 0) {
                        a8Var.j(of6.M0(2131748424, r5), R.drawable.msg_markread, r5);
                        this.u1.setVisibility(0);
                    } else if (this.W2 == 0 && i3 == 0) {
                        a8Var.j(of6.M0(2131748423, r5), R.drawable.msg_markunread, r5);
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
                    this.m1.setContentDescription(of6.M0(2131746951, null));
                    this.p1.setText(of6.M0(2131751410, null));
                    return;
                } else {
                    r7Var2.setIcon(R.drawable.msg_unpin);
                    this.m1.setContentDescription(of6.M0(2131743486, null));
                    this.p1.setText(of6.M0(2131751409, null));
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
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        if (!z && z2) {
            this.f4 = true;
            V4(true);
        } else {
            this.g4 = null;
            this.f4 = false;
            V4(false);
            Z4(1.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        boolean presentFragment = super.presentFragment(eVar);
        if (presentFragment && this.f0 != null) {
            int i = 0;
            while (true) {
                ql3[] ql3VarArr = this.f0;
                if (i >= ql3VarArr.length) {
                    break;
                }
                ql3VarArr[i].d.getClass();
                i++;
            }
        }
        ek5 ek5Var = this.q0;
        if (ek5Var != null) {
            ek5Var.f(true);
        }
        ek5 ek5Var2 = this.r0;
        if (ek5Var2 != null) {
            ek5Var2.f(true);
        }
        t31.e();
        return presentFragment;
    }

    public final int q3() {
        if (!this.L) {
            return ol.M(48.0f);
        }
        return ol.M(48.0f) + ol.M(81.0f);
    }

    public final /* synthetic */ void q4(TL_account.TL_birthday tL_birthday) {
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
        getConnectionsManager().sendRequest(updatebirthday, new co0((Object) this, (Object) Y1, (Object) tL_birthday2, (byte) 21), 1024);
        yg7.s1(this.currentAccount).u4(0L, "BIRTHDAY_SETUP");
        q5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0a45  */
    /* JADX WARN: Removed duplicated region for block: B:354:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25, types: [java.lang.Runnable, rtb] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q5() {
        boolean z;
        boolean z2;
        l9 l9Var;
        jk3 jk3Var;
        sy4 sy4Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z3;
        boolean z4;
        jk3 jk3Var2;
        long j;
        lk0 b;
        ?? r7;
        String G;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.L1 == null || this.O1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        qm3 qm3Var = this.O1;
        boolean z5 = false;
        r7 = false;
        boolean z6 = false;
        if (qm3Var != null) {
            try {
                ((k79) ((oc0) qm3Var.h.getImageReceiver().n0).K).N(null);
            } catch (Exception unused) {
            }
            qm3 qm3Var2 = this.O1;
            qm3Var2.setCompact(false);
            qm3Var2.a(xgc.t0, null);
            af0 af0Var = qm3Var2.h;
            af0Var.setVisibility(8);
            af0Var.b();
        }
        byte b2 = 2;
        long j4 = 0;
        final byte b3 = 1;
        if (!isInPreviewMode()) {
            byte b4 = 12;
            if (getMessagesController().w2()) {
                this.O1.setOnClickListener(new vi3(this, b4));
                this.O1.c(of6.M0(2131754696, null), of6.M0(2131754697, null), false, true);
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().v3.contains("SETUP_PASSKEY")) {
                this.O1.setOnClickListener(new vi3(this, (byte) 19));
                this.O1.b(sx3.p(of6.M0(2131747344, null), this.O1.c, new aj3(this, b4)), of6.M0(2131747345, null));
                this.O1.setOnCloseListener(new vi3(this, (byte) 25));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().v3.contains("PREMIUM_GRACE")) {
                this.O1.setOnClickListener(new vi3(this, (byte) 26));
                this.O1.b(sx3.p(of6.M0(2131749288, null), this.O1.c, new aj3(this, b4)), of6.M0(2131749292, null));
                this.O1.setOnCloseListener(new vi3(this, (byte) 27));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().x3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                s87.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable B5 = s87.B5(sx3.m(spannableStringBuilder, this.O1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.O1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                s87.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.O1.b(B5, s87.B5(sx3.m(spannableStringBuilder2, this.O1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.O1.d.getPaint().getFontMetricsInt(), false));
                qm3 qm3Var3 = this.O1;
                final byte b5 = z5 ? (byte) 1 : (byte) 0;
                qm3Var3.setOnClickListener(new View.OnClickListener(this) { // from class: mj3
                    public final /* synthetic */ rl3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        rl3 rl3Var = this.b;
                        switch (b6) {
                            case 0:
                                k11.u(rl3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                rl3Var.l4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
                this.O1.setOnCloseListener(new View.OnClickListener(this) { // from class: mj3
                    public final /* synthetic */ rl3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b3;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        rl3 rl3Var = this.b;
                        switch (b6) {
                            case 0:
                                k11.u(rl3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                rl3Var.l4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.Y2 == 0 && this.a3 == 0 && yg7.s1(this.currentAccount).v3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    b3b v = b3b.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = uh3.n(starsSubscription.peer);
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
                            b3b v2 = b3b.v(this.currentAccount, false);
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
                                    TLRPC.Peer peer = starsSubscription2.peer;
                                    Object[] objArr = z6 ? 1 : 0;
                                    long n2 = uh3.n(peer);
                                    if (j3 == j) {
                                        j3 = n2;
                                    }
                                    if (n2 >= j) {
                                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(n2));
                                        if (X1 == null) {
                                            i3++;
                                            z6 = objArr == true ? 1 : 0;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(lhc.r(X1));
                                            j7 += starsSubscription2.pricing.amount;
                                            i3++;
                                            z6 = objArr == true ? 1 : 0;
                                        }
                                    } else {
                                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-n2));
                                        if (M0 == null) {
                                            i3++;
                                            z6 = objArr == true ? 1 : 0;
                                        } else {
                                            if (sb2.length() > 0) {
                                                sb2.append(", ");
                                            }
                                            sb2.append(M0.title);
                                            j7 += starsSubscription2.pricing.amount;
                                            i3++;
                                            z6 = objArr == true ? 1 : 0;
                                        }
                                    }
                                }
                                sb = sb2;
                                j2 = j7;
                            }
                            boolean z7 = z6;
                            final String sb3 = sb.toString();
                            this.O1.setOnClickListener(new View.OnClickListener() { // from class: nj3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    rl3 rl3Var = rl3.this;
                                    new u4b(rl3Var.getParentActivity(), rl3Var.getResourceProvider(), j2, 2, sb3, new pi3(rl3Var, (byte) 21), j3).show();
                                }
                            });
                            qm3 qm3Var4 = this.O1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            Object[] objArr2 = new Object[1];
                            objArr2[z7 ? 1 : 0] = sb3;
                            qm3Var4.b(e5b.b1(z7, of6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', objArr2), 0.72f, null), of6.M0(2131744632, null));
                            this.O1.setOnCloseListener(new vi3(this, (byte) 13));
                        }
                        if (this.Y2 != 0 && this.a3 == j && !getMessagesController().M3() && (b = nk0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().w3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            lk0 b6 = nk0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b6.c;
                            this.O1.setOnClickListener(new ig3(this, b6, (byte) 6));
                            this.O1.a(this.currentAccount, arrayList3);
                            qm3 qm3Var5 = this.O1;
                            if (arrayList3.size() == 1) {
                                r7 = 0;
                                G = of6.a0(null, null, 2131753691, lhc.l((TLRPC.User) arrayList3.get(0)));
                            } else {
                                r7 = 0;
                                G = of6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]);
                            }
                            qm3Var5.b(sx3.p(ol.O2(G, wtb.I6, 2, r7, r7), this.O1.c, new aj3(this, b4)), of6.a0(null, null, arrayList3.size() == 1 ? 2131753692 : 2131753695, new Object[0]));
                            this.O1.setOnCloseListener(new vi3(this, (byte) 14));
                            b3b.v(this.currentAccount, false).U();
                        } else if (this.Y2 != 0 && this.a3 == j && yg7.s1(this.currentAccount).v3.contains("BIRTHDAY_SETUP") && getMessagesController().Y1(getUserConfig().e()) != null && getMessagesController().Y1(getUserConfig().e()).birthday == null) {
                            ix2.r(this.currentAccount).D(false);
                            this.O1.setOnClickListener(new vi3(this, (byte) 15));
                            this.O1.b(sx3.p(of6.M0(2131753697, null), this.O1.c, new aj3(this, b4)), of6.a0(null, null, 2131753698, new Object[0]));
                            this.O1.setOnCloseListener(new vi3(this, (byte) 16));
                        } else if (!((yg7.s1(this.currentAccount).L3() && this.Y2 == 0 && this.a3 == j) ? yg7.s1(this.currentAccount).v3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.O1.setOnClickListener(new v10((byte) 3));
                            this.O1.b(sx3.m(ol.O2(of6.M0(2131749454, null), wtb.I6, 2, null, null), null, false, null, 0), of6.a0(null, null, 2131753316, new Object[0]));
                            this.O1.setOnCloseListener(new vi3(this, (byte) 17));
                        } else if (!yg7.s1(this.currentAccount).L3() && this.Y2 == 0 && this.a3 == j && yg7.s1(this.currentAccount).v3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && gw6.d0(this.currentAccount).i0(false) != null) {
                            this.O1.setOnClickListener(new vi3(this, (byte) 18));
                            this.O1.b(ol.O2(of6.a0(null, null, 2131745778, gw6.d0(this.currentAccount).i0(false)), wtb.I6, 2, null, null), of6.M0(2131745779, null));
                        } else if (yg7.s1(this.currentAccount).L3() || this.Y2 != 0 || this.a3 != j || ((!(yg7.s1(this.currentAccount).v3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!yg7.s1(this.currentAccount).v3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!xgc.h(this.currentAccount).p() ? gw6.d0(this.currentAccount).i0(false) == null : d21.b() || gw6.d0(this.currentAccount).i0(true) == null))) {
                            if (this.Q1 != null && this.R1 != null) {
                                if (r0.longValue() / this.R1.longValue() < 0.3f) {
                                    yg7.e1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > yg7.e1().getLong("cache_hint_showafter", j)) {
                                    this.O1.setOnClickListener(new vi3(this, (byte) 22));
                                    this.O1.b(ol.O2(of6.a0(null, null, 2131752005, ol.j0(this.Q1.longValue(), false, false)), wtb.I6, 2, null, null), of6.M0(2131752006, null));
                                }
                            }
                            if (this.Y2 == 0 && this.a3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && yg7.s1(this.currentAccount).v3.contains("USERPIC_SETUP"))) {
                                this.O1.setOnClickListener(new vi3(this, (byte) 23));
                                this.O1.h.setVisibility(0);
                                oc0 oc0Var = new oc0((rtb) null);
                                oc0Var.setBounds(0, 0, ol.M(36.0f), ol.M(36.0f));
                                long e = getUserConfig().e();
                                oc0Var.A = true;
                                oc0Var.b = true;
                                oc0Var.c = false;
                                int i4 = wtb.p8[oc0.d(e)];
                                rtb rtbVar = oc0Var.z;
                                oc0Var.d = wtb.v0(i4, rtbVar);
                                oc0Var.e = wtb.v0(wtb.q8[oc0.d(e)], rtbVar);
                                oc0Var.n = (byte) 0;
                                oc0Var.m = false;
                                oc0.a("", "", "", oc0Var.q);
                                oc0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.O1.h.setImageDrawable(oc0Var);
                                this.O1.b(sx3.p(of6.M0(2131749047, null), this.O1.c, new aj3(this, b4)), of6.M0(2131749046, null));
                                this.O1.setOnCloseListener(new vi3(this, (byte) 24));
                            } else {
                                if (this.Y2 == 0 && this.a3 == 0 && org.telegram.messenger.a.a != null) {
                                    for (String str : yg7.s1(this.currentAccount).v3) {
                                        org.telegram.messenger.a.a.getClass();
                                    }
                                }
                                z5 = false;
                            }
                        } else {
                            this.C3 = yg7.s1(this.currentAccount).v3.contains("PREMIUM_UPGRADE");
                            this.O1.setOnClickListener(new vi3(this, (byte) 21));
                            this.O1.b(ol.O2(of6.a0(null, null, this.C3 ? 2131745649 : 2131743447, gw6.d0(this.currentAccount).i0(false)), wtb.I6, 2, null, null), of6.M0(this.C3 ? 2131743450 : 2131745650, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
                        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tL_getStarsSubscriptions.missing_balance = true;
                        tL_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tL_getStarsSubscriptions, new d2b(v, b2));
                    }
                }
                j = 0;
                if (this.Y2 != 0) {
                }
                if (this.Y2 != 0) {
                }
                if (!((yg7.s1(this.currentAccount).L3() && this.Y2 == 0 && this.a3 == j) ? yg7.s1(this.currentAccount).v3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z5 = true;
        }
        jk3 jk3Var3 = this.H3;
        cn0 cn0Var = this.b;
        if ((jk3Var3 != null && jk3Var3.c()) || cn0Var.f) {
            z5 = false;
        }
        this.L1.j(this.O1, z5, true);
        L2(true);
        if (this.fragmentView != null && this.L1 != null) {
            boolean z8 = !isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0 && !getMessagesController().R1().b.isEmpty() && ((jk3Var2 = this.H3) == null || !jk3Var2.c()) && !cn0Var.f;
            if (z8) {
                if (this.P1 == null) {
                    wec wecVar = new wec(getParentActivity());
                    this.P1 = wecVar;
                    this.L1.addView(wecVar);
                }
                wec wecVar2 = this.P1;
                int i5 = this.currentAccount;
                TextView textView = wecVar2.c;
                TextView textView2 = wecVar2.b;
                ArrayList arrayList4 = yg7.s1(i5).R1().b;
                vec vecVar = wecVar2.d;
                vecVar.setText(of6.M0(2131743551, null));
                vecVar.a(false, false);
                vec vecVar2 = wecVar2.e;
                vecVar2.setText(of6.M0(2131743541, null));
                vecVar2.a(false, false);
                if (arrayList4 != null) {
                    if (arrayList4.size() == 1) {
                        tec tecVar = (tec) arrayList4.get(0);
                        boolean z9 = tecVar.a;
                        String str2 = tecVar.f;
                        textView2.setText(of6.M0(z9 ? 2131743531 : 2131743532, null));
                        String valueOf = String.valueOf(tecVar.e);
                        if (!TextUtils.isEmpty(str2) && !valueOf.isEmpty()) {
                            valueOf = valueOf.concat(", ");
                        }
                        String i6 = z00.i(valueOf, str2);
                        if (tecVar.a) {
                            textView.setText(of6.a0(null, null, 2131743533, "@" + uh3.s(tecVar.c), i6));
                            z4 = true;
                        } else {
                            textView.setText(of6.a0(null, null, 2131743534, i6));
                            z4 = false;
                        }
                        z3 = z4;
                        vecVar.setOnClickListener(new wm1(this, z3, i5, arrayList4));
                        vecVar2.setOnClickListener(new he((Object) wecVar2, i5, (Object) arrayList4, (byte) 20));
                    } else if (arrayList4.size() > 1) {
                        textView2.setText(of6.M0(2131743532, null));
                        String str3 = ((tec) arrayList4.get(0)).f;
                        int i7 = 1;
                        while (true) {
                            if (i7 >= arrayList4.size()) {
                                break;
                            }
                            if (!TextUtils.equals(str3, ((tec) arrayList4.get(i7)).f)) {
                                str3 = null;
                                break;
                            }
                            i7++;
                        }
                        if (str3 == null) {
                            textView.setText(of6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                        } else {
                            textView.setText(of6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str3));
                        }
                    }
                }
                z3 = false;
                vecVar.setOnClickListener(new wm1(this, z3, i5, arrayList4));
                vecVar2.setOnClickListener(new he((Object) wecVar2, i5, (Object) arrayList4, (byte) 20));
            }
            wec wecVar3 = this.P1;
            if (wecVar3 != null) {
                this.L1.j(wecVar3, z8, true);
            }
        }
        if (this.fragmentView == null || this.L1 == null) {
            return;
        }
        if (!isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0) {
            wy4 giftAuctionsController = getGiftAuctionsController();
            if (!giftAuctionsController.d) {
                SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().Y3;
                if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                    giftAuctionsController.d = true;
                    TL_payments.TL_getStarGiftActiveAuctions tL_getStarGiftActiveAuctions = new TL_payments.TL_getStarGiftActiveAuctions();
                    ArrayList arrayList5 = new ArrayList();
                    LongSparseArray longSparseArray = giftAuctionsController.b;
                    int size = longSparseArray.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        ty4 ty4Var = (ty4) longSparseArray.valueAt(i8);
                        sy4 sy4Var2 = ty4Var.b;
                        if (sy4Var2 != null && !sy4Var2.f() && (tL_starGiftAuctionState = (sy4Var = ty4Var.b).f) != null && (i = sy4Var.e.bid_date) > 0) {
                            arrayList5.add(Long.valueOf((i << 32) | tL_starGiftAuctionState.version));
                        }
                    }
                    Collections.sort(arrayList5);
                    int size2 = arrayList5.size();
                    long j9 = 0;
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj = arrayList5.get(i9);
                        i9++;
                        Long l = (Long) obj;
                        j9 = gw6.r(gw6.r(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                    }
                    tL_getStarGiftActiveAuctions.hash = j9;
                    z = false;
                    giftAuctionsController.getConnectionsManager().sendRequestTyped(tL_getStarGiftActiveAuctions, new pc(0 == true ? 1 : 0), new yw4((Object) giftAuctionsController, (byte) 1));
                    if (!giftAuctionsController.c.isEmpty() && (((jk3Var = this.H3) == null || !jk3Var.c()) && !cn0Var.f)) {
                        z2 = true;
                        if (z2 && this.N1 == null) {
                            l9 l9Var2 = new l9(getParentActivity(), this.currentAccount);
                            this.N1 = l9Var2;
                            this.L1.addView(l9Var2);
                        }
                        l9Var = this.N1;
                        if (l9Var != null) {
                            this.L1.j(l9Var, z2, true);
                            return;
                        }
                        return;
                    }
                }
            }
            z = false;
            if (!giftAuctionsController.c.isEmpty()) {
                z2 = true;
                if (z2) {
                    l9 l9Var22 = new l9(getParentActivity(), this.currentAccount);
                    this.N1 = l9Var22;
                    this.L1.addView(l9Var22);
                }
                l9Var = this.N1;
                if (l9Var != null) {
                }
            }
        } else {
            z = false;
        }
        z2 = z;
        if (z2) {
        }
        l9Var = this.N1;
        if (l9Var != null) {
        }
    }

    public final int r3() {
        if (this.L) {
            return ol.M(81.0f);
        }
        return 0;
    }

    public final void r4() {
        yg7.s1(this.currentAccount).u4(0L, "BIRTHDAY_SETUP");
        q5();
        t31 K = b41.b0(this).K(R.raw.chats_infotip, of6.M0(2131753699, null), of6.M0(2131745210, null), new pi3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void r5() {
        r1a r1aVar;
        nl3 nl3Var;
        try {
            zj3 zj3Var = this.D1;
            if (zj3Var != null && zj3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(wtb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(wtb.y8));
            }
            fl3 fl3Var = this.A0;
            int i = 0;
            if (fl3Var != null && (fl3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                ((GradientDrawable) this.A0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.B() ? wtb.xi : wtb.K8));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(wtb.Q8), false);
                    this.actionBar.P(getThemedColor(wtb.R8), true);
                }
                if (this.actionBar.B()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(wtb.d6));
                }
                x5();
            }
            if (this.f0 != null) {
                while (true) {
                    ql3[] ql3VarArr = this.f0;
                    if (i >= ql3VarArr.length) {
                        break;
                    }
                    ql3 ql3Var = ql3VarArr[i];
                    if (ql3Var != null && (nl3Var = ql3Var.a) != null) {
                        nl3Var.setGlowColor(getThemedColor(wtb.d6));
                    }
                    i++;
                }
            }
            yk3 yk3Var = this.D0;
            if (yk3Var != null && (r1aVar = yk3Var.b0) != null) {
                r1aVar.setGlowColor(getThemedColor(wtb.d6));
            }
            bk3 bk3Var = this.E1;
            if (bk3Var != null) {
                bk3Var.setScrimViewBackgroundColor(getThemedColor(wtb.d6));
            }
            ek5 ek5Var = this.q0;
            if (ek5Var != null) {
                ek5Var.i(getThemedColor(wtb.wj));
            }
            ek5 ek5Var2 = this.r0;
            if (ek5Var2 != null) {
                ek5Var2.i(getThemedColor(wtb.wj));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final eg7 s3(ql3 ql3Var) {
        if (ql3Var == null) {
            return null;
        }
        int i = ql3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().N[ql3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void s4() {
        yg7.s1(this.currentAccount).u4(0L, "PREMIUM_CHRISTMAS");
        q5();
        t31 G = b41.b0(this).G(R.raw.gift, 4, of6.M0(2131753315, null));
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
    public final void s5(boolean z, boolean z2) {
        ?? r5;
        int K0;
        eg7 eg7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.A0 == null || this.inPreviewMode || this.s3) {
            return;
        }
        jk3 jk3Var = this.H3;
        if (jk3Var == null || !jk3Var.c()) {
            by5 by5Var = this.M0;
            String str = null;
            if (by5Var != null) {
                by5Var.v();
                this.M0 = null;
            }
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            cn0 cn0Var = this.r;
            boolean z6 = false;
            if (size <= 1) {
                r5 = 0;
                if (this.A0.getVisibility() != 8) {
                    this.A0.setIsEditing(false);
                    d5(false);
                    this.p3 = false;
                    if (this.o3) {
                        this.o3 = false;
                        this.f0[0].setTranslationX(0.0f);
                        this.f0[1].setTranslationX(r2[0].getMeasuredWidth());
                    }
                    if (this.f0[0].h != this.A0.getDefaultTabId()) {
                        this.f0[0].h = this.A0.getDefaultTabId();
                        wj3 wj3Var = this.f0[0].d;
                        wj3Var.h = 0;
                        wj3Var.f();
                        ql3 ql3Var = this.f0[0];
                        ql3Var.s = this.T0;
                        ql3Var.d.f();
                    }
                    this.f0[1].setVisibility(8);
                    ql3 ql3Var2 = this.f0[1];
                    ql3Var2.h = 0;
                    wj3 wj3Var2 = ql3Var2.d;
                    wj3Var2.h = 0;
                    wj3Var2.f();
                    ql3 ql3Var3 = this.f0[1];
                    ql3Var3.s = this.T0;
                    ql3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.X3 != null) ? false : z2;
                        if (!this.s3) {
                            cn0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        ql3[] ql3VarArr = this.f0;
                        if (i >= ql3VarArr.length) {
                            break;
                        }
                        ql3 ql3Var4 = ql3VarArr[i];
                        if (ql3Var4.s == 0 && ql3Var4.w == 2 && y3() && ((K0 = this.f0[i].c.K0()) == 0 || K0 == 1)) {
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
                        cn0Var.a(this.x, z9);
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
                fl3 fl3Var = this.A0;
                fl3Var.h.clear();
                fl3Var.l0.clear();
                fl3Var.n0.clear();
                fl3Var.o0.clear();
                fl3Var.p0.clear();
                fl3Var.q0.clear();
                fl3Var.N = 0;
                int size2 = T0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((eg7) T0.get(i2)).d()) {
                        this.A0.b(i2, 0, of6.M0(2131750764, str), null, false, true, ((eg7) T0.get(i2)).p);
                        z5 = z6;
                    } else {
                        eg7 eg7Var2 = (eg7) T0.get(i2);
                        z5 = z6;
                        this.A0.b(i2, eg7Var2.o, eg7Var2.b, eg7Var2.c, eg7Var2.n, false, ((eg7) T0.get(i2)).p);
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
                            fl3 fl3Var2 = this.A0;
                            if (fl3Var2.k(fl3Var2.m0.get(currentTabId, -1))) {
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
                    ql3[] ql3VarArr2 = this.f0;
                    if (i3 >= ql3VarArr2.length) {
                        break;
                    }
                    if (ql3VarArr2[i3].h >= T0.size()) {
                        this.f0[i3].h = T0.size() - 1;
                    }
                    this.f0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                fl3 fl3Var3 = this.A0;
                fl3Var3.G.setItemAnimator(z8 ? fl3Var3.u0 : null);
                fl3Var3.J.f();
                if (isEmpty) {
                    n5(z10);
                }
                fl3 fl3Var4 = this.A0;
                int currentTabId2 = fl3Var4.getCurrentTabId();
                ArrayList arrayList = fl3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((vi4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((vi4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    fl3 fl3Var5 = this.A0;
                    ArrayList arrayList2 = fl3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        fl3Var5.i((vi4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            p5(r5);
            int i5 = this.f0[r5].s;
            if ((i5 == 7 || i5 == 8) && (eg7Var = getMessagesController().N[i5 - 7]) != null) {
                for (int i6 = 0; i6 < T0.size(); i6++) {
                    eg7 eg7Var3 = (eg7) T0.get(i6);
                    if (eg7Var3 == null || eg7Var3.a != eg7Var.a) {
                    }
                }
                z3 = false;
                n5(false);
                F5(-1, this.A0.getVisibility() != 0 ? z3 : true);
            }
            z3 = false;
            F5(-1, this.A0.getVisibility() != 0 ? z3 : true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        gk3 gk3Var = this.F0;
        if (gk3Var != null) {
            if (!this.H0 || z) {
                gk3Var.setVisibility(8);
            } else {
                gk3Var.setVisibility(0);
            }
        }
        v5(true);
        q5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r2 != r3) goto L12;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        lk3 lk3Var;
        bm bmVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (lk3Var = this.N0) != null && (lk3Var.getContentView() instanceof x6a)) {
            tra titleTextView = this.actionBar.getTitleTextView();
            x6a x6aVar = (x6a) this.N0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                bmVar = this.F3;
            }
            bmVar = null;
            x6aVar.y(bmVar, titleTextView);
        }
        gk3 gk3Var = this.F0;
        if (gk3Var != null) {
            un unVar = gk3Var.U;
            gk3Var.V.a(i == 2131751762 ? ol.F2(of6.M0(2131743752, null), true, ol.M(2.6666667f), ol.M(2.0f)) : null, true);
            if (str != null) {
                gk3Var.h0 = true;
                if (gk3Var.i0 != i) {
                    gk3Var.i0 = i;
                    unVar.c(of6.M0(i, str), !of6.a0, true);
                }
            } else {
                gk3Var.h0 = false;
                gk3Var.i0 = 0;
                unVar.c(gk3Var.g0, !of6.a0, true);
            }
            gk3Var.a.a(gk3Var.h0, true);
            gk3Var.M0.F(unVar);
        }
    }

    public final float t3() {
        jk3 jk3Var = this.H3;
        if (jk3Var == null || !jk3Var.c()) {
            return 0.0f;
        }
        return this.H3.e;
    }

    public final /* synthetic */ void t4() {
        yg7.s1(this.currentAccount).u4(0L, "PREMIUM_RESTORE");
        q5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        yk3 yk3Var;
        boolean z4;
        uoc uocVar;
        if (!this.s3 || this.n2 || (yk3Var = this.D0) == null) {
            return;
        }
        ArrayList<jk4> currentSearchFilters = yk3Var.getCurrentSearchFilters();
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
                uocVar = this.b0;
                if (uocVar != null) {
                    uocVar.b(z4, true);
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
        uocVar = this.b0;
        if (uocVar != null) {
        }
        this.c0.setEnabled(z4);
        this.s.a(z4, true);
    }

    public final float u3() {
        return -ol.V1(this.b.e, ol.M(4.0f), ol.M(48.0f));
    }

    public final /* synthetic */ void u4() {
        yg7.s1(this.currentAccount).u4(0L, this.C3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        q5();
    }

    public final void u5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        qs4 qs4Var = this.u0;
        if (qs4Var != null) {
            qs4Var.setTranslationY(f);
        }
        qs4 qs4Var2 = this.v0;
        if (qs4Var2 != null) {
            qs4Var2.setTranslationY(f - ol.M(52.0f));
            ek5 ek5Var = this.q0;
            if (ek5Var != null) {
                ek5Var.setTranslationY(f - ol.M(52.0f));
            }
        }
    }

    @Override // dn6
    public final void v() {
        R4(true, true);
    }

    public final wbb v3() {
        return getMessagesController().O1();
    }

    public final /* synthetic */ void v4() {
        yg7.s1(this.currentAccount).u4(0L, "USERPIC_SETUP");
        q5();
    }

    public final void v5(boolean z) {
        boolean z2 = this.n2;
        boolean z3 = (!z2 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && (!this.l2 || z2) && !this.a4;
        qs4 qs4Var = this.u0;
        if (qs4Var != null) {
            qs4Var.e(z3, z);
        }
        qs4 qs4Var2 = this.v0;
        if (qs4Var2 != null) {
            qs4Var2.e(z3, z);
        }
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
            kl3 kl3Var = (kl3) this.fragmentView;
            kl3Var.removeView(undoViewArr[0]);
            kl3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w4() {
        boolean e;
        int i;
        int size;
        int i2;
        int i3;
        float f;
        int i4;
        ql3 ql3Var;
        if (this.T0 != 0) {
            return;
        }
        aj3 aj3Var = this.Q3;
        ol.r(aj3Var);
        ol.e3(aj3Var, 500L);
        ql3[] ql3VarArr = this.f0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        nl3 nl3Var = (ql3VarArr == null || (ql3Var = ql3VarArr[0]) == null) ? null : ql3Var.a;
        if (ol.P1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).r0;
        }
        gea geaVar = this.P3;
        if (nl3Var != null && !this.s3 && nl3Var.getScrollState() == 0) {
            ed4 ed4Var = vc4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof en6) && ((en6) eVar).c0() == this) {
                        e = vc4.e(eVar) && !vc4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = nl3Var.getPaddingTop() + this.O;
                            float height = nl3Var.getHeight() - nl3Var.getPaddingBottom();
                            i = 0;
                            while (i < nl3Var.getChildCount()) {
                                View childAt = nl3Var.getChildAt(i);
                                if ((childAt instanceof mh3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((mh3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (ne2.V(getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().S.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    s87 s87Var = (s87) obj;
                                                    if (s87Var.e1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, s87Var.e1());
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
                            Object obj2 = geaVar.a;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) geaVar.d).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    geaVar.l(jArr3, uptimeMillis);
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
                            geaVar.y();
                            geaVar.d = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = vc4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = nl3Var.getPaddingTop() + this.O;
                float height2 = nl3Var.getHeight() - nl3Var.getPaddingBottom();
                i = 0;
                while (i < nl3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = geaVar.a;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                geaVar.y();
                geaVar.d = linkedHashMap2;
                return;
            }
        }
        geaVar.y();
    }

    public final void w5(boolean z, boolean z2) {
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
                        if (getFileLoader().U(((s87) getDownloadController().H.get(i)).S0())) {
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
                this.p0.setSubtext(of6.M0(z4 ? z5 ? 2131748351 : 2131748350 : 2131748349, null));
                this.o0.b(z4, z5, z);
            }
        }
    }

    public final eg7 x3() {
        ql3[] ql3VarArr = this.f0;
        if (ql3VarArr != null && ql3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (eg7) T0.get(i);
            }
        }
        return null;
    }

    public final void x5() {
        if (!this.u3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.Y2 == 0 && this.a3 == 0) ? wtb.v8 : wtb.O8);
        a aVar = this.actionBar;
        int i = wtb.y8;
        aVar.L(lo2.f(this.z1, themedColor, getThemedColor(i)), false);
        this.actionBar.L(lo2.f(this.z1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(lo2.f(this.z1, getThemedColor((this.Y2 == 0 && this.a3 == 0) ? wtb.t8 : wtb.N8), getThemedColor(wtb.z8)), false);
    }

    public final boolean y3() {
        if (this.n2 || this.T0 != 0 || this.a3 != 0 || this.Y2 != 0) {
            return false;
        }
        yg7 messagesController = getMessagesController();
        messagesController.getClass();
        return lka.l1 && messagesController.R.f(2305843009213693953L) != null;
    }

    public final void y4(long j) {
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
                y4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        int i2 = -1;
        if ((!this.actionBar.B() || this.actionBar.C(null)) && H4(this.f0[0], dialog)) {
            U4(true, true);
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
                    U4(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().u2(j2) || getMessagesController().B2(j2)) {
            yg7 messagesController = getMessagesController();
            oj7 messagesStorage = messagesController.getMessagesStorage();
            ae7 ae7Var = new ae7(messagesController, j2);
            uq3 uq3Var = messagesStorage.a;
            kg2 kg2Var = new kg2((Object) messagesStorage, j2, (Object) ae7Var, (byte) 5);
            j2 = j2;
            uq3Var.c(kg2Var);
        }
        getMessagesController().v3(j2, 0L);
        yg7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.q3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void y5() {
        gka gkaVar;
        zj3 zj3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (zj3Var == null) {
            if (this.T0 == 10) {
                B3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        z5();
        if (arrayList.isEmpty()) {
            String M0 = of6.M0((this.T0 == 3 && this.h2 == null) ? 2131750527 : 2131745384, null);
            boolean z = this.W3;
            boolean isEmpty = arrayList.isEmpty();
            a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.R(M0, true, 350L, j63.h);
            }
            if (this.D1.getTag() != null) {
                this.D1.O0(false, false, false);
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
                if (!this.c4 && (gkaVar = this.I2) != null) {
                    this.c4 = true;
                    String M02 = of6.M0(2131745144, null);
                    gkaVar.j();
                    gkaVar.G = M02;
                    ((tra) gkaVar.a[0].f).l(M02, false);
                    e1a e1aVar = new e1a(gkaVar, (byte) 24);
                    gkaVar.H = e1aVar;
                    ol.e3(e1aVar, 1000L);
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
                    M1 = uh3.j(getMessagesController().O2(longValue));
                }
                j += M1;
            }
            this.E1.i(i, j, true);
            this.D1.J2();
            boolean z2 = this.W3;
            boolean isEmpty2 = arrayList.isEmpty();
            a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(of6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.R(of6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, j63.h);
            }
        }
        this.W3 = arrayList.isEmpty();
    }

    public final boolean z3() {
        ArrayList arrayList = this.F2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (ne2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = ne2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.H.bot_participant) == null || !bool2.booleanValue() || getMessagesController().y2(chat, user) || ne2.b(chat)))) {
                Boolean bool3 = this.H.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.H.forum;
                if ((bool4 == null || bool4.booleanValue() == ne2.c0(chat)) && ((this.H.user_admin_rights == null || getMessagesController().B3(chat, getUserConfig().f(), this.H.user_admin_rights)) && (this.H.bot_admin_rights == null || getMessagesController().B3(chat, user, this.H.bot_admin_rights) || ne2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void z5() {
        gka gkaVar = this.I2;
        if (gkaVar != null) {
            int i = this.currentAccount;
            gkaVar.h(i);
            gkaVar.d = xgc.h(k5.a(i).a).e();
            ArrayList arrayList = gkaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            cy3 cy3Var = gkaVar.a[0];
            if (gkaVar.b == 1) {
                ((tra) cy3Var.e).l(gkaVar.c(cy3Var), false);
            }
        }
    }

    @Override // dn6
    public final void H() {
    }
}
