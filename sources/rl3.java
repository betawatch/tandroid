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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class rl3 extends e implements nt7, go4, sa4, pn6 {
    public static boolean F4;
    public static final boolean[] G4 = new boolean[4];
    public static final wh3 H4 = new wh3((byte) 1);
    public static float I4;
    public fl3 A0;
    public ob2 A1;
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
    public yk3 D0;
    public zj3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public tpa E0;
    public bk3 E1;
    public ll3 E2;
    public Drawable E3;
    public int E4;
    public boolean F;
    public gk3 F0;
    public s7 F1;
    public ArrayList F2;
    public cm F3;
    public boolean G;
    public sl3 G0;
    public final TextPaint G1;
    public String G2;
    public mn G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public xj3 H1;
    public CharSequence H2;
    public jk3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public nla I2;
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
    public ap3 K3;
    public boolean L;
    public tb L0;
    public ul3 L1;
    public boolean L2;
    public ofa L3;
    public boolean M;
    public ny5 M0;
    public tl3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public lk3 N0;
    public m9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public qm3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public mgc P1;
    public int P2;
    public final ofa P3;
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
    public bq2 S1;
    public int S2;
    public boolean S3;
    public u31 T;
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
    public qd V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public x08 X0;
    public boolean X1;
    public boolean X2;
    public cb3 X3;
    public el3 Y;
    public mh3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public j3a Z;
    public mh3 Z0;
    public TLObject Z1;
    public rl3 Z2;
    public ArrayList Z3;
    public final byte a;
    public v2a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final dn0 b;
    public lqc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final dn0 c;
    public xk4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final dn0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public bf0 d3;
    public float d4;
    public final dn0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public pc0 e3;
    public boolean e4;
    public final dn0 f;
    public ql3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public s7 g0;
    public ee0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final dn0 h;
    public s7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public bs5 h4;
    public rs3 i0;
    public ImageView i1;
    public String i2;
    public AnimatorSet i3;
    public TLRPC.FileLocation i4;
    public boolean j0;
    public NumberTextView j1;
    public String j2;
    public boolean j3;
    public TLRPC.FileLocation j4;
    public s7 k0;
    public final ArrayList k1;
    public boolean k2;
    public boolean k3;
    public u31 k4;
    public s7 l0;
    public s7 l1;
    public boolean l2;
    public float l3;
    public int l4;
    public s7 m0;
    public s7 m1;
    public boolean m2;
    public boolean m3;
    public int m4;
    public final dn0 n;
    public s7 n0;
    public s7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public u39 o0;
    public s7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public b8 p0;
    public b8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public ok5 q0;
    public b8 q1;
    public String q2;
    public u31 q3;
    public int q4;
    public final dn0 r;
    public ok5 r0;
    public b8 r1;
    public final zj7 r2;
    public final co r3;
    public final ws3 r4;
    public final dn0 s;
    public boolean s0;
    public b8 s1;
    public boolean s2;
    public boolean s3;
    public final k35 s4;
    public boolean t0;
    public b8 t1;
    public boolean t2;
    public boolean t3;
    public final k35 t4;
    public at4 u0;
    public b8 u1;
    public boolean u2;
    public boolean u3;
    public final h35 u4;
    public at4 v0;
    public b8 v1;
    public boolean v2;
    public boolean v3;
    public final jm0 v4;
    public final cbd w;
    public b61 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final jm0 w4;
    public boolean x;
    public k02 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final jm0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public final jm0 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public ij3 z4;

    public rl3(Bundle bundle) {
        super(bundle);
        jm0 jm0Var;
        jm0 jm0Var2;
        jm0 jm0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        j63 j63Var = j63.h;
        this.b = new dn0(1, this, j63Var, 350L, false);
        this.c = new dn0(2, this, j63Var, 350L, false);
        this.d = new dn0(3, this, j63Var, 350L, false);
        this.e = new dn0(4, this, j63Var, 350L, false);
        this.f = new dn0(5, this, j63Var, 350L, false);
        this.h = new dn0(6, this, j63Var, 350L, false);
        this.n = new dn0(7, this, j63Var, 350L, false);
        this.r = new dn0(8, this, j63Var, 350L, false);
        this.s = new dn0(9, this, j63Var, 350L, false);
        this.w = new cbd(new aj3(this, (byte) 7));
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
        this.r2 = new zj7();
        this.K2 = new ArrayList();
        this.L2 = true;
        this.r3 = new co((int[]) null);
        this.I3 = new yj3(this, (byte) 0);
        this.J3 = new yj3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = gd4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        zt3 zt3Var = new zt3((byte) 23);
        HashSet hashSet = (HashSet) hashMap.get(Integer.valueOf(i2));
        ge geVar = new ge(i2, (byte) 5);
        ofa ofaVar = new ofa();
        ofaVar.d = new LinkedHashMap();
        ofaVar.a = zt3Var;
        ofaVar.b = hashSet;
        ofaVar.c = geVar;
        this.P3 = ofaVar;
        this.Q3 = new aj3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new aj3(this, (byte) 9);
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
        h35 d = this.glassEngine.d(new wi3(this, (byte) 10));
        this.u4 = d;
        if (i >= 31) {
            ws3 ws3Var = new ws3(false);
            this.r4 = ws3Var;
            k35 k35Var = new k35(d);
            this.t4 = k35Var;
            k35Var.f = d;
            k35Var.d = ws3Var;
            k35Var.e = -2;
            k35 k35Var2 = new k35(null);
            this.s4 = k35Var2;
            k35Var2.f = d;
            k35Var2.d = ws3Var;
            k35Var2.e = -3;
            jm0Var2 = new jm0(k35Var, k35Var, k35Var);
            this.x4 = jm0Var2;
            jm0Var2.k = true;
            int M = rc6.e(262144) ? pl.M(8.0f) : pl.M(48.0f);
            jm0Var2.d = M;
            jm0Var2.e = M;
            jm0Var = new jm0(k35Var2, k35Var2, k35Var2);
            this.v4 = jm0Var;
            jm0Var.k = true;
            int M2 = pl.M(48.0f);
            jm0Var.d = M2;
            jm0Var.e = M2;
            jm0Var3 = new jm0(k35Var2, k35Var2, k35Var2);
            this.w4 = jm0Var3;
        } else {
            this.r4 = null;
            this.s4 = null;
            this.t4 = null;
            jm0Var = new jm0(d, d, d);
            this.v4 = jm0Var;
            jm0Var2 = new jm0(d, d, d);
            this.x4 = jm0Var2;
            jm0Var3 = new jm0(d, d, d);
            this.w4 = jm0Var3;
        }
        jm0 jm0Var4 = new jm0(d, d, d);
        this.y4 = jm0Var4;
        n25 n25Var = this.glassEngine;
        jm0Var2.j = n25Var;
        jm0Var.j = n25Var;
        jm0Var3.j = n25Var;
        jm0Var4.j = n25Var;
    }

    public static void C3(bw1 bw1Var, e97 e97Var) {
        if (e97Var == null || !e97Var.s2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(e97Var.z) ? e97Var.z : e97Var.v;
            CharSequence x1 = pl.x1(charSequence, e97Var.a2, null);
            if (x1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) x1;
                jr4[] jr4VarArr = (jr4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), jr4.class);
                if (jr4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(jr4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(jr4VarArr[0]);
                    for (int i = 1; i < jr4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(jr4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(jr4VarArr[i]);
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
                    bw1Var.Mb(e97Var.M1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public static mh3 n3(ql3 ql3Var) {
        nl3 nl3Var = ql3Var.a;
        for (int i = 0; i < nl3Var.getChildCount(); i++) {
            View childAt = nl3Var.getChildAt(i);
            if (childAt instanceof mh3) {
                mh3 mh3Var = (mh3) childAt;
                if (mh3Var.W()) {
                    return mh3Var;
                }
            }
        }
        return null;
    }

    public static void x4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = G4;
        if (zArr[i]) {
            return;
        }
        kh7 s1 = kh7.s1(i);
        byte b = 3;
        byte b2 = 1;
        if (s1.m2 == 0 && !s1.getUserConfig().T) {
            SharedPreferences sharedPreferences = kh7.s1(s1.currentAccount).Z3;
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
                s1.getConnectionsManager().sendRequest(getnotifysettings, new oc7(s1, i2, b2));
            }
            s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new vb7(s1, (byte) 7));
        }
        if (!s1.getUserConfig().U && !s1.n2) {
            s1.n2 = true;
            s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new vb7(s1, (byte) 12));
        }
        s1.d3(0, 0, 100, true, null);
        if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.w3)) {
            TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
            tL_help_getRecentMeUrls.referer = s1.w3;
            s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new vb7(s1, (byte) 6));
        }
        s1.o3(0, nic.h(i).f(), false);
        ix2.r(i).f();
        sw6.d0(i).w(false);
        pl.f3(new bf3(k5Var, b), 200L);
        Iterator it = s1.B3.iterator();
        while (it.hasNext()) {
            sw6.d0(i).e1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 1) {
            Y2();
            a3();
            d3();
            Q2();
            b3();
            el3 el3Var = this.Y;
            dn0 dn0Var = this.b;
            el3Var.setBlurredBackgroundVisibility(dn0Var.e);
            float a = kte.a(dn0Var.e);
            bf0 bf0Var = this.d3;
            if (bf0Var != null) {
                bf0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                this.d3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.w0 != null) {
                float T1 = pl.T1(0.9f, 1.0f, a);
                this.w0.setScaleX(T1);
                this.w0.setScaleY(T1);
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

    public final boolean A2(long j, View view) {
        if (this.n2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof mh3) {
                ((mh3) view).d0(false, true);
            } else if (view instanceof t19) {
                ((t19) view).w(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof mh3) {
            ((mh3) view).d0(true, true);
        } else if (view instanceof t19) {
            ((t19) view).w(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A3(boolean z) {
        boolean z2;
        this.actionBar.B();
        this.K2.clear();
        ee0 ee0Var = this.g1;
        if (ee0Var != null) {
            ee0Var.c(true, 0.0f);
        }
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            fl3Var.c(lvb.K8, lvb.I8, lvb.J8, lvb.L8, lvb.d6);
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
        float max = Math.max(0.0f, pl.M((this.L ? 81 : 0) + 48) + this.O);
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
                qg7 qg7Var = (qg7) arrayList.get(i2);
                ri4.z0(qg7Var, qg7Var.g, qg7Var.b, qg7Var.c, qg7Var.n, qg7Var.m, qg7Var.h, qg7Var.i, qg7Var.j, false, false, true, true, false, this, null);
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
        int i4 = kh7.u5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        G5(196608 | i5, true);
    }

    public final boolean A4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user == null || bjc.B(user) || bjc.z(user)) {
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
            e97 e97Var = (e97) obj;
            if (e97Var.F0() != null && e97Var.F0().size >= 157286400) {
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
            e97 e97Var2 = (e97) obj2;
            if (e97Var2.F0() != null && e97Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().N3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    @Override // pn6
    public final k35 B() {
        return this.t4;
    }

    public final void B2(vk4 vk4Var) {
        yk3 yk3Var;
        if (!this.s3 || (yk3Var = this.D0) == null) {
            return;
        }
        ArrayList arrayList = yk3Var.D0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (vk4Var.b((vk4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(vk4Var);
        el3 el3Var = this.Y;
        el3Var.H.add(vk4Var);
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
            ok5 ok5Var = this.q0;
            if (ok5Var != null) {
                ok5Var.f(true);
            }
            ok5 ok5Var2 = this.r0;
            if (ok5Var2 != null) {
                ok5Var2.f(true);
            }
        }
    }

    public final void B4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        ly0 i = xq8.i(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().M != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, tla.l1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? ag6.M0(2131748425, null) : null, ag6.M0(tla.l1 ? 2131746920 : 2131749070, null)};
        p30 p30Var = new p30(this, b);
        i.L = charSequenceArr;
        i.M = iArr;
        i.K = p30Var;
        showDialog(i);
    }

    public final void B5(TLRPC.User user, boolean z) {
        cm cmVar;
        gk3 gk3Var = this.F0;
        cm cmVar2 = null;
        if (gk3Var != null && (cmVar = gk3Var.b0) != null && gk3Var.r0 != null) {
            Long i = bjc.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                cmVar.j(i.longValue(), z);
                cmVar.m(z2, z);
            } else {
                if (user != null) {
                    kh7.s1(gk3Var.f);
                    if (kh7.F2(user)) {
                        if (gk3Var.O0 == null) {
                            gk3Var.O0 = gk3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            gk3Var.O0 = new gi3(pl.M(18.0f), pl.M(18.0f), gk3Var.O0);
                        }
                        Drawable drawable = gk3Var.O0;
                        int i2 = lvb.qi;
                        rl3 rl3Var = gk3Var.f0;
                        jwb.x(gk3Var, drawable, i2, rl3Var != null ? rl3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        cmVar.g(gk3Var.O0, z);
                        cmVar.m(false, z);
                    }
                }
                cmVar.g(null, z);
                cmVar.m(false, z);
            }
            cmVar.k(Integer.valueOf(gk3Var.f(lvb.qi)));
            gk3Var.a0.invalidate();
        }
        if (this.F3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = bjc.i(user);
        this.D3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.F3.j(i3.longValue(), z);
            this.F3.m(z3, z);
            if (z3) {
                this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new vi3(this, (byte) 1));
            g8a.s(this.currentAccount);
        } else {
            if (user != null) {
                kh7.s1(this.currentAccount);
                if (kh7.F2(user)) {
                    if (this.M3 == null) {
                        this.M3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.M3 = new wk3(pl.M(18.0f), pl.M(18.0f), this.M3);
                    }
                    Drawable drawable2 = this.M3;
                    int themedColor = getThemedColor(lvb.qi);
                    this.E4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.F3.g(this.M3, z);
                    this.F3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new vi3(this, (byte) 2));
                    g8a.s(this.currentAccount);
                }
            }
            this.F3.g(null, z);
            this.F3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        cm cmVar3 = this.F3;
        int i4 = lvb.qi;
        cmVar3.k(Integer.valueOf(getThemedColor(i4)));
        mn mnVar = this.G3;
        if (mnVar != null) {
            mnVar.setColor(getThemedColor(i4));
        }
        lk3 lk3Var = this.N0;
        if (lk3Var == null || !(lk3Var.getContentView() instanceof g8a)) {
            return;
        }
        gta titleTextView = this.actionBar.getTitleTextView();
        g8a g8aVar = (g8a) this.N0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            cm cmVar4 = this.F3;
            if (rightDrawable == cmVar4) {
                cmVar2 = cmVar4;
            }
        }
        g8aVar.y(cmVar2, titleTextView);
    }

    public final void C2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && av7.z0(parentActivity)) {
                if (z) {
                    showDialog(new av7(parentActivity, !d4f.a(), new bj3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    qd qdVar = rj.v(parentActivity, new oi3(this, b)).a;
                    this.V1 = qdVar;
                    showDialog(qdVar);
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
            } else if ((i <= 28 || e21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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

    /* JADX WARN: Code restructure failed: missing block: B:322:0x00c6, code lost:
    
        if (r2.megagroup == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x00d5, code lost:
    
        if (r1 == null) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x00d7, code lost:
    
        r13 = -r1.id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x00d3, code lost:
    
        if (r1.megagroup == false) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C4(View view, int i, sd9 sd9Var) {
        sd9 sd9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        e97 e97Var;
        long j2;
        long j3;
        z3a z3aVar;
        jk3 jk3Var;
        long j4;
        long j5;
        int i5;
        e97 e97Var2;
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
            boolean z4 = sd9Var instanceof cm3;
            if (z4) {
                cm3 cm3Var = (cm3) sd9Var;
                int i9 = cm3Var.h;
                if (i9 == 7 || i9 == 8) {
                    qg7 qg7Var = getMessagesController().N[i9 == 7 ? (char) 0 : (char) 1];
                    if (qg7Var != null) {
                        i7 = qg7Var.a;
                        J = cm3Var.J(i);
                        if (this.E2 == null && cm3Var.n && sd9Var.d(i) == 21) {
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
                                    if (this.actionBar.D(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new rl3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.D(null)) {
                                    h5(j8, view);
                                    return;
                                }
                                sd9Var2 = sd9Var;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                e97Var = null;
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
                                        showDialog(new zbb(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                sd9Var2 = sd9Var;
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
                                    showDialog(new q06(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (ne2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new q06(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i8 = 0;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                e97Var = null;
                                i4 = i7;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        sd9Var2 = sd9Var;
                        i8 = 0;
                        i2 = i8;
                        z = false;
                        i3 = 0;
                        e97Var = null;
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
                sd9Var2 = sd9Var;
                i8 = 0;
                i2 = i8;
                z = false;
                i3 = 0;
                e97Var = null;
                i4 = i7;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                sd9Var2 = sd9Var;
                yk3 yk3Var2 = this.D0;
                if (yk3Var2 == null || sd9Var2 != (z3aVar = yk3Var2.e0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    e97Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = z3aVar.I(i);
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
                        if (I instanceof e97) {
                            e97Var2 = (e97) I;
                            long B0 = e97.B0(e97Var2.k);
                            int f1 = e97Var2.f1();
                            j = 0;
                            j5 = ne2.c0(getMessagesController().M0(Long.valueOf(-B0))) ? e97.c2(e97Var2.K1, e97Var2.k, true, false) : 0L;
                            yk3 yk3Var3 = this.D0;
                            if (yk3Var3 != null) {
                                z3a z3aVar2 = yk3Var3.e0;
                                z3aVar2.k0.a(z3aVar2.a0);
                            }
                            i5 = f1;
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
                                    eq7 eq7Var = new eq7(this, getParentActivity());
                                    eq7Var.C0(str3, true);
                                    eq7Var.show();
                                }
                            } else if (I instanceof fx2) {
                                fx2 fx2Var = (fx2) I;
                                rj.u(this, fx2Var.i, fx2Var.j, (String) fx2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (jk3Var = this.H3) != null && (jk3Var.getFragment() instanceof f7c)) {
                                j4 = -((f7c) this.H3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                e97Var2 = null;
                            }
                            i5 = 0;
                            e97Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.C()) {
                            if (this.actionBar.D("search_dialogs_action_mode") && i5 == 0 && !z) {
                                h5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        e97Var = e97Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    e97Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    e97Var = e97Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.n2) {
                    if (H5(j3)) {
                        if ((!getMessagesController().v2(j3) && !getMessagesController().n2(j3)) || G3(j3)) {
                            ArrayList arrayList = this.K2;
                            if (!arrayList.isEmpty() || (this.T0 == 3 && this.h2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || K2(j3)) {
                                    boolean A2 = A2(j3, view);
                                    yk3 yk3Var5 = this.D0;
                                    if (yk3Var5 != null && sd9Var2 == yk3Var5.e0) {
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
                        if (!this.o2 || ((!getMessagesController().v2(j3) || G3(j3)) && !getMessagesController().C2(j3))) {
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
                        f7c f7cVar = new f7c(bundle3);
                        f7cVar.M0 = this;
                        presentFragment(f7cVar);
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
                boolean z5 = (ag6.a0 || this.l2 || (pl.Q1() && i2 != 0) || !rc6.e(64) || this.a3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (pl.Q1() && ((!getMessagesController().v2(j3) || !z5) && this.r2.a == j3 && ((yk3Var = this.D0) == null || sd9Var2 != yk3Var.e0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.r0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (cq1.n(1, fragmentStack) instanceof bw1)) {
                            ((bw1) cq1.n(1, fragmentStack)).ja();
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
                if (j3 == getUserConfig().e() && getMessagesController().S3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", nic.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    tpa tpaVar = this.E0;
                    if (tpaVar == null) {
                        tpaVar = new tpa(this);
                        this.E0 = tpaVar;
                    }
                    presentFragment(new pq6(bundle5, tpaVar));
                    return;
                }
                if (this.p2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(rt7.s, new Object[0]);
                        bw1 bw1Var = new bw1(bundle4);
                        C3(bw1Var, e97Var);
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
                        i6 = xq2.b(this.currentAccount, -M02.id);
                    }
                    if (i6 == 3) {
                        showDialog(new q06(getParentActivity(), M02, null, this, this.resourceProvider));
                        return;
                    }
                    if (i6 == 4) {
                        zt2.u(null, V ? 2131751887 : 2131751884, c41.b0(this), R.raw.e_hand_2, 36);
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
                            tr4.a(bw1Var2, zj7.a(j3, j6));
                        }
                        if (z4 && uh3.D(j3) && getMessagesController().T.f(j3) == null) {
                            sw6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.z0;
                            mediaDataController.p1();
                            if (document != null) {
                                bw1Var2.aa = document;
                                bw1Var2.ba = true;
                            }
                        }
                        if (pl.Q1()) {
                            jk3 jk3Var2 = this.H3;
                            if (jk3Var2.a != null) {
                                jk3Var2.a();
                            }
                        }
                        C3(bw1Var2, e97Var);
                        presentFragment(bw1Var2);
                        return;
                    }
                    byte b = 24;
                    if (z3) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !ne2.A(this.currentAccount, M02, 24));
                        bw1 bw1Var3 = new bw1(bundle4);
                        C3(bw1Var3, e97Var);
                        presentFragment(bw1Var3);
                        return;
                    }
                    if (ne2.a(M02)) {
                        bw1 bw1Var4 = new bw1(bundle4);
                        tr4.a(bw1Var4, zj7.a(-M02.id, getMessagesController().a4.getLong(wx6.n(M02.id, "forumlasttopic"), 1L)));
                        presentFragment(bw1Var4);
                        return;
                    }
                    if (!rc6.e(64) || this.a3 != j) {
                        if (!z2) {
                            presentFragment(new f7c(bundle4));
                            return;
                        }
                        bw1 bw1Var5 = new bw1(bundle4);
                        C3(bw1Var5, e97Var);
                        presentFragment(bw1Var5);
                        return;
                    }
                    if (!z5) {
                        if (!z2) {
                            presentFragment(new f7c(bundle4));
                            return;
                        }
                        bw1 bw1Var6 = new bw1(bundle4);
                        C3(bw1Var6, e97Var);
                        presentFragment(bw1Var6);
                        return;
                    }
                    if (this.l2) {
                        return;
                    }
                    if (z2) {
                        bw1 bw1Var7 = new bw1(bundle4);
                        C3(bw1Var7, e97Var);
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
                        zo5 parentLayout = getParentLayout();
                        co coVar = jk3Var4.n;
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
                            qfb qfbVar = qk3Var2.e;
                            jk3Var4.c = qfbVar;
                            jk3Var4.addView(qfbVar);
                            jk3Var4.a = qk3Var2;
                            gt9.R = j;
                            gt9.R = -qk3Var2.a;
                            if (qk3Var2.getActionBar() != null) {
                                a actionBar = qk3Var2.getActionBar();
                                jk3Var4.d = actionBar;
                                jk3Var4.addView(actionBar);
                                jk3Var4.d.f1 = new l79(jk3Var4, b);
                            }
                            byte b2 = 13;
                            if (qk3Var3 != null) {
                                final qk3 qk3Var4 = jk3Var4.a;
                                if (tla.c()) {
                                    axa axaVar = jk3Var4.y;
                                    if (axaVar != null) {
                                        axaVar.d();
                                    }
                                    qk3Var4.onTransitionAnimationStart(true, false);
                                    jk3Var4.F = qk3Var3;
                                    jk3Var4.w = true;
                                    coVar.d();
                                    axa axaVar2 = new axa(new zn4(0.0f));
                                    jk3Var4.y = axaVar2;
                                    axaVar2.m = cq1.k(1000.0f, 400.0f, 1.0f);
                                    gt9.f(qk3Var3, qk3Var4, 0.0f);
                                    jk3Var4.y.b(new g20(jk3Var4, b2));
                                    jk3Var4.y.a(new tu3() { // from class: et9
                                        @Override // tu3
                                        public final void a(axa axaVar3, boolean z7, float f, float f2) {
                                            jk3 jk3Var5 = jk3.this;
                                            if (jk3Var5.y == null) {
                                                return;
                                            }
                                            jk3Var5.y = null;
                                            qk3 qk3Var5 = qk3Var4;
                                            qk3Var5.onTransitionAnimationEnd(true, false);
                                            qk3 qk3Var6 = qk3Var3;
                                            gt9.f(qk3Var6, qk3Var5, 1.0f);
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
                                    gt9.f(qk3Var3, qk3Var4, 1.0f);
                                    jk3Var4.w = false;
                                    jk3Var4.F = null;
                                    qk3Var3.onPause();
                                    qk3Var3.onFragmentDestroy();
                                    jk3Var4.removeView(qk3Var3.getFragmentView());
                                    jk3Var4.removeView(qk3Var3.getActionBar());
                                    coVar.e();
                                }
                            } else if (!jk3Var4.f) {
                                jk3Var4.f = true;
                                if (tla.c()) {
                                    coVar.d();
                                    jk3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    jk3Var4.e = 0.0f;
                                    jk3Var4.e(true);
                                    jk3Var4.g();
                                    qk3Var2.onTransitionAnimationStart(true, false);
                                    jk3Var4.h.addUpdateListener(new e49(jk3Var4, b2));
                                    jk3Var4.h.addListener(new ik8((Object) jk3Var4, (Object) qk3Var2, (byte) 11));
                                    jk3Var4.h.setDuration(250L);
                                    jk3Var4.h.setInterpolator(j63.f);
                                    jk3Var4.h.setStartDelay(tla.o() >= 2 ? 50L : 150L);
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
                            qk3Var2.setPreviewDelegate(new pl9(jk3Var4, (byte) 10));
                            WeakHashMap weakHashMap = zoc.a;
                            poc.c(jk3Var4);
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
        ok5 ok5Var;
        boolean l5 = getMessagesController().l5();
        if (this.R3 != l5) {
            u5();
            if (!this.R3 && l5 && (ok5Var = this.q0) != null) {
                ok5Var.w();
            }
            this.R3 = l5;
        }
        at4 at4Var = this.u0;
        if (at4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            at4Var.setImageResource(R.drawable.floating_check);
            this.u0.setContentDescription(ag6.M0(2131751311, null));
        } else {
            at4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.u0.setContentDescription(ag6.M0(2131748013, null));
        }
    }

    public final void D2(CharSequence charSequence) {
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                nla nlaVar = new nla(getParentActivity(), getResourceProvider());
                this.I2 = nlaVar;
                byte b = 11;
                nlaVar.setLayoutClickListener(new vi3(this, b));
                this.I2.setOnModeChangeListener(new wi3(this, b));
                zj3 zj3Var = this.D1;
                nla nlaVar2 = this.I2;
                if (nlaVar2 == null) {
                    zj3Var.getClass();
                } else {
                    zj3Var.v2 = nlaVar2;
                    zj3Var.addView(nlaVar2, 0, j0f.e(-1, 48, 51));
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
                    nla nlaVar3 = this.I2;
                    nlaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        nlaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        nla nlaVar4 = this.I2;
                        nlaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            nlaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            this.D1.setOverrideHint(ag6.M0(z3() ? 2131754447 : 2131745134, null));
            R2();
            if (this.I2.getMode() != 0) {
                this.D1.l2(false, false);
            }
            z5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D3(int i) {
        ws3 ws3Var;
        if (Build.VERSION.SDK_INT < 31 || (ws3Var = this.r4) == null) {
            return;
        }
        if (q1e.a(i, 4)) {
            int M = pl.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.m4) - pl.M(8.0f);
            int M2 = measuredHeight - pl.M(56.0f);
            int M3 = pl.M(this.L ? 81.0f : 0.0f) + pl.M(48.0f) + this.actionBar.getMeasuredHeight();
            fl3 fl3Var = this.A0;
            boolean z = false;
            int measuredHeight2 = M3 + ((fl3Var == null || fl3Var.getVisibility() != 0) ? 0 : this.A0.getMeasuredHeight());
            ul3 ul3Var = this.L1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((ul3Var == null || ul3Var.getVisibility() != 0) ? 0 : this.L1.getSumHeightOfAllVisibleChild()) + ((int) this.O);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.B4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), pl.W1(this.b.e, sumHeightOfAllVisibleChild, pl.M(30.0f) + measuredHeight3 + (this.a0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.X;
            RectF rectF = this.C4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, rc6.e(262144) ? 0.0f : -pl.M(48.0f));
            } else {
                if (this.D1 != null && this.A1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - F2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, rc6.e(262144) ? 0.0f : -pl.M(48.0f));
                }
                ws3Var.g(z ? 2 : 1, this.A4);
            }
            z = true;
            ws3Var.g(z ? 2 : 1, this.A4);
        }
        ws3Var.e(this.z4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
    }

    public final boolean D4(View view, int i, float f, sd9 sd9Var) {
        z3a z3aVar;
        z3a z3aVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof qm3) && sd9Var.d(i) != 21) {
            if (!this.actionBar.C() && !pl.Q1() && !this.n2 && (view instanceof mh3)) {
                mh3 mh3Var = (mh3) view;
                if (!getMessagesController().v2(mh3Var.getDialogId()) && !this.H3.c() && mh3Var.Z(f)) {
                    return c5(mh3Var);
                }
            }
            jk3 jk3Var = this.H3;
            if (jk3Var == null || !jk3Var.c()) {
                yk3 yk3Var = this.D0;
                char c = 1;
                if (yk3Var != null && sd9Var == (z3aVar2 = yk3Var.e0)) {
                    Object I = z3aVar2.I(i);
                    yk3 yk3Var2 = this.D0;
                    if (!yk3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = ag6.M0(2131752011, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                qdVar.U = ag6.a0("ClearSearchSingleChatAlertText", null, 2131752010, tr4.j(this.currentAccount, chat, false));
                            } else {
                                qdVar.U = ag6.a0("ClearSearchSingleChatAlertText", null, 2131752010, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                qdVar.U = ag6.a0("ClearSearchSingleChatAlertText", null, 2131752010, ag6.M0(2131745573, null));
                            } else {
                                qdVar.U = ag6.a0("ClearSearchSingleUserAlertText", null, 2131752008, ix2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            qdVar.U = ag6.a0("ClearSearchSingleUserAlertText", null, 2131752008, ix2.m(0, X1.first_name, X1.last_name));
                            E = uh3.E(r14.id);
                        }
                        alertDialog$Builder.j(ag6.M0(2131752012, null), new h12((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        showDialog(qdVar);
                        TextView textView = (TextView) qdVar.c(-1);
                        if (textView != null) {
                            jwb.X(textView, lvb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    yk3Var = yk3Var2;
                }
                if (yk3Var == null || sd9Var != (z3aVar = yk3Var.e0)) {
                    Object J = ((cm3) sd9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || e3()) && H5(dialog.id)) {
                                if (this.T0 != 1 || !e3() || !this.o2 || !getMessagesController().v2(dialog.id)) {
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
                                f7c f7cVar = new f7c(bundle);
                                f7cVar.M0 = this;
                                presentFragment(f7cVar);
                                return false;
                            }
                        } else {
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                B4(view);
                                return false;
                            }
                            if (!this.actionBar.C() || !H3(dialog)) {
                                h5(dialog.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.n2) {
                        C4(view, i, sd9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof t19) || z3aVar.N(i)) ? 0L : ((t19) view).getDialogId();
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
            float i2 = Utilities.i((-this.O) / pl.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (this.L || !this.N) {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -r3()) + this.y3)) - pl.M(8.0f));
                this.F0.l(!this.H3.c(), i2);
                if (this.N) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.I0;
                }
            } else {
                this.F0.setTranslationY((-pl.M(81.0f)) - pl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -r3()) + (-pl.M(81.0f))) - pl.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                gk3 gk3Var2 = this.F0;
                gk3Var2.setClipTop((int) (pl.m - gk3Var2.getY()));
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
        aVar.getTitlesContainer().setPivotY(pl.m);
        this.actionBar.getTitlesContainer().setPivotX(pl.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-pl.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.w3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    @Override // go4
    public final List E() {
        return Arrays.asList(new fo4(ag6.M0(2131751605, null)), new fo4(ag6.M0(2131752033, null), new pi3(this, (byte) 28)), new fo4(ag6.M0(2131751606, null), new pi3(this, (byte) 29)));
    }

    public final String E2() {
        ArrayList arrayList = this.K2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return ag6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(ag6.M0(2131745573, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? uh3.k(i2, longValue) : uh3.r(i2, longValue));
            }
        }
        return ag6.a0(null, null, 2131745111, sb.toString());
    }

    public final boolean E3() {
        return this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2();
    }

    public final void E4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (nic.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new b23((byte) 12));
        ny5 K = ny5.K(this, view);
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
                int i3 = lvb.i6;
                Drawable Y = lvb.Y(getThemedColor(i3), 0, 0);
                fwb M = jwb.M(i3);
                hvb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                jwb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = nic.h(intValue).f();
                pc0 pc0Var = new pc0((hvb) null);
                pc0Var.q(f);
                dl3 dl3Var = new dl3(this, getParentActivity(), z);
                linearLayout.addView(dl3Var, j0f.t(34, 34, 16, 12, 0, 0, 0));
                bf0 bf0Var = new bf0(getParentActivity());
                if (z) {
                    bf0Var.setScaleX(0.833f);
                    bf0Var.setScaleY(0.833f);
                }
                bf0Var.setRoundRadius(pl.M(16.0f));
                bf0Var.getImageReceiver().d = intValue;
                bf0Var.g(f, pc0Var);
                dl3Var.addView(bf0Var, j0f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                jwb.X(textView, lvb.j5, getResourceProvider());
                textView.setText(bjc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, j0f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ie((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, j0f.o(rt7.G3, 48));
            }
        }
        ShapeDrawable b0 = lvb.b0(pl.M(24.0f), getThemedColor(lvb.d6));
        b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), lvb.p1(0.15f, -16777216));
        K.F.set(-pl.M(4.0f), -pl.M(4.0f), -pl.M(4.0f), -pl.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -pl.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void E5(boolean z) {
        a aVar;
        boolean z2;
        mdb v3;
        ArrayList arrayList;
        if (this.F0 == null || this.J != null) {
            return;
        }
        jk3 jk3Var = this.H3;
        if ((jk3Var != null && jk3Var.c()) || this.s3 || (aVar = this.actionBar) == null || aVar.C() || this.n2) {
            return;
        }
        bjb bjbVar = bjb.H2;
        int i = 0;
        if ((bjbVar != null && bjbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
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
                ofFloat.addUpdateListener(new af0(this, (byte) 4));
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
                this.A3 = -pl.M(81.0f);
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
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + pl.M(9.0f) + pl.M(7.0f) + pl.M(2.0f));
        }
        long j = this.a3;
        int i = this.m4;
        return j != 0 ? pl.M(72.0f) + i : i + this.o4;
    }

    public final boolean F3() {
        return this.Y2 == 1;
    }

    public final void F4() {
        try {
            ((u89) ((pc0) this.O1.h.getImageReceiver().n0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.h4 == null) {
            bs5 bs5Var = new bs5(0, true, true);
            this.h4 = bs5Var;
            bs5Var.I = true;
            bs5Var.a = this;
            bs5Var.b = new cl3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = kh7.s1(this.currentAccount).X1(Long.valueOf(nic.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = nic.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        w22 w22Var = this.h4.c;
        if (w22Var != null) {
            w22Var.O();
        }
        bs5 bs5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        bs5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new pi3(this, (byte) 5), new ri3(this, b), 0);
    }

    public final void F5(int i, boolean z) {
        if (this.A0 == null || this.T0 != 0 || this.n2) {
            return;
        }
        this.U3 = i;
        qg7 x3 = x3();
        this.U3 = -1;
        boolean z2 = false;
        boolean z3 = x3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(x3);
        fl3 fl3Var = this.A0;
        if (z && fl3Var.getVisibility() == 0) {
            z2 = true;
        }
        fl3Var.m(z3, z2);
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
        if (!bjc.w(X1)) {
            return false;
        }
        ArrayList l = kh7.s1(this.currentAccount).j4.l(-X1.id);
        return (l == null || l.isEmpty()) && kh7.s1(this.currentAccount).j4.e(-X1.id);
    }

    public final void G4() {
        if (this.R3) {
            ok5 ok5Var = this.q0;
            if (ok5Var != null) {
                ok5Var.f(true);
            }
            ky n = kh7.s1(this.currentAccount).O1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new u86(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                bjb D = bjb.D(getParentActivity(), this.currentAccount);
                D.y = new ak3(this);
                D.R(null);
                return;
            }
        }
        ok5 ok5Var2 = this.r0;
        if (ok5Var2 != null) {
            if (ok5Var2.W) {
                return;
            } else {
                pl.D2(ok5Var2);
            }
        }
        SpannableStringBuilder P2 = pl.P2(ag6.N0("StoriesPremiumHint2").replace('\n', ' '), lvb.xj, 0, new aj3(this, (byte) 16), null);
        ok5 ok5Var3 = new ok5(getParentActivity(), 2);
        ok5Var3.r(8.0f);
        ok5Var3.d = 8000L;
        ok5Var3.j(true);
        ok5Var3.q(true);
        ok5Var3.h = pl.q.x - pl.M(148.0f);
        ok5Var3.u(P2);
        ok5Var3.o(1.0f, -40.0f);
        ok5Var3.i(getThemedColor(lvb.wj));
        this.r0 = ok5Var3;
        ok5Var3.setTranslationY((-this.m4) - this.o4);
        ((ViewGroup) this.fragmentView).addView(this.r0, j0f.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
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
            int i5 = kh7.u5;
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
                int i7 = kh7.u5;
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
                            int i9 = kh7.u5;
                            if ((i & i4) != 0) {
                                mh3Var.a0(this.actionBar.C(), true);
                                if (this.U1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                mh3Var.d0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (mh3Var.j0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.f0[i6].a() && pl.Q1()) {
                                    i2 = i6;
                                    mh3Var.setDialogSelected(mh3Var.getDialogId() == this.r2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    mh3Var.d0(arrayList.contains(Long.valueOf(mh3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof kic)) {
                                    ((kic) childAt).i(i);
                                } else if (childAt instanceof t19) {
                                    t19 t19Var = (t19) childAt;
                                    t19Var.y(i);
                                    if (arrayList != null) {
                                        t19Var.w(arrayList.contains(Long.valueOf(t19Var.getDialogId())), false);
                                    }
                                }
                                if (!this.U1 && (childAt instanceof td9)) {
                                    td9 td9Var = (td9) childAt;
                                    childCount = td9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = td9Var.getChildAt(i3);
                                        if (childAt2 instanceof ik5) {
                                            ((ik5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof kic)) {
                        }
                        if (!this.U1) {
                            td9 td9Var2 = (td9) childAt;
                            childCount = td9Var2.getChildCount();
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
        bq8 bq8Var;
        vj3 vj3Var;
        z3a z3aVar;
        bwb bwbVar;
        yk3 yk3Var = this.D0;
        if (yk3Var != null && (z3aVar = yk3Var.e0) != null && (bwbVar = z3aVar.l0) != null) {
            int childCount = bwbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = bwbVar.getChildAt(i);
                if (childAt instanceof ik5) {
                    ik5 ik5Var = (ik5) childAt;
                    pc0 pc0Var = ik5Var.c;
                    boolean D = uh3.D(ik5Var.f);
                    int i2 = ik5Var.h;
                    if (D) {
                        TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(ik5Var.f));
                        ik5Var.e = X1;
                        pc0Var.q(X1);
                    } else {
                        pc0Var.p(kh7.s1(i2).M0(Long.valueOf(-ik5Var.f)));
                        ik5Var.e = null;
                    }
                    ik5Var.c(true);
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
            aVar.M(getThemedColor(lvb.G8), true);
            this.actionBar.N(getThemedColor(lvb.E8), false, true);
            this.actionBar.N(getThemedColor(lvb.F8), true, true);
            this.actionBar.O(getThemedColor(lvb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(lvb.qi);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.E4) {
                this.E4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            cm cmVar = this.F3;
            if (cmVar != null) {
                cmVar.k(Integer.valueOf(themedColor2));
            }
            mn mnVar = this.G3;
            if (mnVar != null) {
                mnVar.setColor(themedColor2);
            }
        }
        qm3 qm3Var = this.O1;
        if (qm3Var != null) {
            lvb.F1(qm3Var.getBackground(), lvb.w0(null, lvb.i6, false), true);
        }
        s7 s7Var = this.n0;
        if (s7Var != null) {
            s7Var.setIconColor(getThemedColor(lvb.v8));
        }
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.updateColors();
        }
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            hm0 hm0Var = fl3Var.G0;
            if (hm0Var != null) {
                hm0Var.updateColors();
            }
            hp0 hp0Var = fl3Var.A0;
            if (hp0Var != null) {
                hp0Var.e();
            }
            fl3Var.invalidate();
        }
        xk4 xk4Var = this.c0;
        if (xk4Var != null) {
            xk4Var.updateColors();
        }
        yk3 yk3Var2 = this.D0;
        if (yk3Var2 != null && (bq8Var = yk3Var2.s0) != null) {
            bq8Var.c();
        }
        lqc lqcVar = this.b0;
        if (lqcVar != null) {
            lqcVar.updateColors();
        }
        v2a v2aVar = this.a0;
        if (v2aVar != null) {
            v2aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = mo2.o(getThemedColor(lvb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            tb tbVar = this.L0;
            if (!z) {
                tbVar.setForeground(new ColorDrawable(o));
            } else if (((ColorDrawable) tbVar.getForeground()).getColor() != o) {
                ((ColorDrawable) this.L0.getForeground()).setColor(o);
            }
        }
        at4 at4Var = this.u0;
        if (at4Var != null) {
            at4Var.updateColors();
        }
        at4 at4Var2 = this.v0;
        if (at4Var2 != null) {
            at4Var2.updateColors();
        }
        int i4 = lvb.d6;
        this.u4.a(getThemedColor(i4));
        ul3 ul3Var = this.L1;
        if (ul3Var != null) {
            ul3Var.updateColors();
        }
        tl3 tl3Var = this.M1;
        if (tl3Var != null) {
            tl3Var.setColor(lvb.w0(null, i4, false));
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
        if (this.E3 != null && (themedColor = getThemedColor(lvb.Xl)) != this.D4) {
            this.D4 = themedColor;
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
            qg7 qg7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.C() || this.actionBar.D(null))) {
                qg7Var = getMessagesController().N[this.f0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (qg7Var == null) {
                return dialog.pinned;
            }
            if (qg7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean H4(ql3 ql3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (ql3Var != null && dialog != null) {
            if (!getMessagesController().r4.containsKey(Long.valueOf(dialog.id))) {
                if (K3(ql3Var)) {
                    return true;
                }
                qg7 s3 = s3(ql3Var);
                if (s3 != null) {
                    int i = s3.g;
                    int i2 = kh7.u5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (uh3.B(j) && (a1 = kh7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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
        rj.r0(this, ag6.M0(2131744982, null), ag6.M0(2131744974, null), null);
        return false;
    }

    public final void I2() {
        pl.f3(new pi3(this, (byte) 7), 300L);
    }

    public final boolean I3(int i) {
        if (i == 0) {
            return E3();
        }
        if ((i == 7 || i == 8) && this.T0 == 0) {
            if (getMessagesController().u2(getMessagesController().N[i == 8 ? (char) 1 : (char) 0])) {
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
        qg7 s3 = s3(ql3Var);
        if (s3 != null) {
            int i = s3.g;
            int i2 = kh7.u5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // sa4
    public final void J(float f, int i) {
        s7 s7Var;
        if (i != 3 || (s7Var = this.m0) == null) {
            return;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) s7Var.getIconView().getDrawable();
        if (!this.d.f) {
            animatedVectorDrawable.reset();
            return;
        }
        animatedVectorDrawable.start();
        if (tla.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = sw6.d0(this.currentAccount).E;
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
                    ze4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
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
            float i2 = this.w3 != 1.0f ? Utilities.i((-this.O) / pl.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.F0.C0;
            xp xpVar = ql3Var.b;
            if (i2 < f) {
                xpVar.z(-i);
                return true;
            }
            xpVar.z(r3 - i);
            return true;
        }
        int M = pl.M(48.0f);
        int i3 = i - r3;
        int i4 = M / 2;
        xp xpVar2 = ql3Var.b;
        if (i3 < i4) {
            xpVar2.z(-i3);
            return true;
        }
        xpVar2.z(M - i3);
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
        if (pl.Q1()) {
            getNotificationCenter().k(rt7.s, Long.valueOf(j));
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
            String M0 = ag6.M0(2131745268, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            int i3 = this.V0;
            if (i3 == 3) {
                qdVar.U = ag6.M0(2131743684, null);
            } else if (i3 != 0) {
                qdVar.U = ag6.M0(2131746850, null);
            } else {
                qdVar.U = ag6.M0(2131748850, null);
            }
            alertDialog$Builder.g(ag6.M0(2131747505, null), null);
            showDialog(qdVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
        if (!ne2.T(M02) || M02.megagroup) {
            return true;
        }
        if (!this.s2) {
            TLRPC.Chat M03 = kh7.s1(this.currentAccount).M0(Long.valueOf(j2));
            if ((ne2.n(M03) || M03.megagroup) && (i = this.V0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M04 = ag6.M0(2131745268, null);
        qd qdVar2 = alertDialog$Builder2.a;
        qdVar2.S = M04;
        int i4 = this.V0;
        if (i4 == 3) {
            qdVar2.U = ag6.M0(2131743685, null);
        } else if (i4 == 2) {
            qdVar2.U = ag6.M0(2131746261, null);
        } else {
            qdVar2.U = ag6.M0(2131752406, null);
        }
        alertDialog$Builder2.g(ag6.M0(2131747505, null), null);
        showDialog(qdVar2);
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
        bq2 bq2Var;
        TLRPC.ChatFull chatFull;
        ul3 ul3Var = this.L1;
        if (ul3Var == null || (bq2Var = this.S1) == null || (chatFull = this.c3) == null) {
            return;
        }
        ul3Var.j(bq2Var, (this.a3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.S1.setTitle(ag6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final void L3() {
        b31 b31Var = new b31(getParentActivity(), this.resourceProvider);
        b31Var.h(R.raw.email_check_inbox, new String[0]);
        b31Var.b.setText(ag6.M0(2131742310, null));
        u31.g(this, b31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void L4(long j, boolean z, qg7 qg7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean L3;
        int i3 = 0;
        int i4 = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
        int K0 = this.f0[0].c.K0();
        if (qg7Var != null) {
            int i5 = qg7Var.j.get(j, TLObject.FLAG_31);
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
        if (qg7Var != null) {
            LongSparseIntArray longSparseIntArray = qg7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(qg7Var);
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
                pl.f3(new pi3(this, (byte) 26), 200L);
                return;
            }
        }
        U4(false, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().W1.get(r14.Y2) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M2(ql3 ql3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = ql3Var.c.K0();
        int M0 = ql3Var.c.M0();
        if (this.j3 || this.o3) {
            return;
        }
        fl3 fl3Var = this.A0;
        if (fl3Var != null && fl3Var.getVisibility() == 0 && this.A0.Q) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            ue9 L = ql3Var.a.L(M0);
            boolean z6 = L != null && L.f == 11;
            this.d2 = z6;
            if (z6) {
                B3(false);
            }
        } else {
            this.d2 = false;
        }
        int i3 = ql3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList T0 = getMessagesController().T0();
            int i4 = ql3Var.h;
            if (i4 >= 0 && i4 < T0.size()) {
                int i5 = ((qg7) T0.get(ql3Var.h)).g;
                int i6 = kh7.u5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= o3(this.currentAccount, ql3Var.s, 1, this.U1).size() - 10) || (abs == 0 && !getMessagesController().W1.get(1)))) {
                    boolean z7 = getMessagesController().W1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().X1.get(1)) ? false : true;
                    if (abs > 0 || M0 < o3(this.currentAccount, ql3Var.s, this.Y2, this.U1).size() - 10) {
                        if (abs == 0 && ((i = ql3Var.s) == 7 || i == 8 || K3(ql3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = ql3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            pl.e3(new Runnable() { // from class: fj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rl3 rl3Var = rl3.this;
                                    if (z3) {
                                        kh7 messagesController = rl3Var.getMessagesController();
                                        int i7 = rl3Var.Y2;
                                        boolean z9 = z4;
                                        messagesController.d3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        rl3Var.getMessagesController().d3(1, -1, 100, z8, null);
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
                            i2 = ql3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            pl.e3(new Runnable() { // from class: fj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rl3 rl3Var = rl3.this;
                                    if (z3) {
                                        kh7 messagesController = rl3Var.getMessagesController();
                                        int i7 = rl3Var.Y2;
                                        boolean z92 = z4;
                                        messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        rl3Var.getMessagesController().d3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = ql3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    pl.e3(new Runnable() { // from class: fj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            rl3 rl3Var = rl3.this;
                            if (z3) {
                                kh7 messagesController = rl3Var.getMessagesController();
                                int i7 = rl3Var.Y2;
                                boolean z92 = z4;
                                messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                rl3Var.getMessagesController().d3(1, -1, 100, z822, null);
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
        i2 = ql3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        pl.e3(new Runnable() { // from class: fj3
            @Override // java.lang.Runnable
            public final void run() {
                rl3 rl3Var = rl3.this;
                if (z3) {
                    kh7 messagesController = rl3Var.getMessagesController();
                    int i7 = rl3Var.Y2;
                    boolean z92 = z4;
                    messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    rl3Var.getMessagesController().d3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void M3(int i) {
        rfc G = this.D0.r0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e f0 = ps0.f0(i2, j);
            if (f0 == null) {
                f0 = ProfileActivity.Q2(j);
            }
            presentFragment(f0);
            return;
        }
        if (obj instanceof e97) {
            e97 e97Var = (e97) obj;
            Bundle bundle = new Bundle();
            long B0 = e97.B0(e97Var.k);
            TLRPC.Message message = e97Var.k;
            if (B0 >= 0) {
                bundle.putLong("user_id", e97.B0(message));
            } else {
                bundle.putLong("chat_id", -e97.B0(message));
            }
            bundle.putInt("message_id", e97Var.f1());
            bw1 bw1Var = new bw1(bundle);
            C3(bw1Var, e97Var);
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
        createBitmap.eraseColor(getThemedColor(lvb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / rt7.J2));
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
        u3a u3aVar = this.D0.r0;
        if (i < u3aVar.a0 || i >= u3aVar.b0) {
            obj = Boolean.FALSE;
        } else {
            rfc G = u3aVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = ag6.M0(2131754165, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.a0(null, null, 2131754164, "\"" + bjc.r(user) + "\"");
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            alertDialog$Builder.j(ag6.M0(2131745995, null), new e92((Object) this, (Object) user, (byte) 24));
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
        if (view instanceof q95) {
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
        if (i3 == 15 && (view instanceof dsb)) {
            ql3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle l = zt2.l("forImport", true);
            l.putLongArray("result", new long[]{getUserConfig().e()});
            l.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                l.putString("title", string);
            }
            ah5 ah5Var = new ah5(l);
            ah5Var.Z = new tj3(this);
            presentFragment(ah5Var);
            return;
        }
        if ((view instanceof qm3) && ((i2 = ql3Var.s) == 7 || i2 == 8)) {
            am3 am3Var = (am3) ql3Var.d.N.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (am3Var == null || am3Var.a != 17) ? null : am3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                qg7 qg7Var = getMessagesController().N[ql3Var.s - 7];
                if (qg7Var != null) {
                    int i5 = qg7Var.a;
                    rq4 rq4Var = new rq4(this, false);
                    rq4Var.P1 = -1;
                    rq4Var.T1 = "";
                    rq4Var.U1 = new ArrayList();
                    rq4Var.W1 = "";
                    rq4Var.Y1 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    rq4Var.Z1 = arrayList;
                    rq4Var.q2 = -1;
                    rq4Var.t2 = -5;
                    rq4Var.P1 = i5;
                    rq4Var.R1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    rq4Var.X1 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().I0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((qg7) arrayList2.get(i4)).a == i5) {
                                rq4Var.T1 = ((qg7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    rq4Var.V0();
                    showDialog(rq4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.C() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((mh3) view).Z1;
            pl.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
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
            ((g96) ql3Var.a.getLayoutManager()).g1(1, (int) this.O);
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
            ef4.g(e, true);
        }
        M2(ql3Var);
    }

    public final void P2() {
        ob2 ob2Var = this.A1;
        if (ob2Var != null) {
            ob2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + pl.M(9.0f) + pl.M(7.0f));
        }
    }

    public final void P3() {
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.T0 != 10) {
            if (kh7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(zt2.l("destroyAfterSelect", true)));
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
                arrayList2.add(zj7.a(((Long) arrayList.get(i)).longValue(), 0L));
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
            float T1 = pl.T1(0.98f, 1.0f, p3);
            this.A0.setAlpha(p3);
            this.A0.setScaleX(T1);
            this.A0.setScaleY(T1);
            this.A0.setVisibility(p3 > 0.0f ? 0 : 8);
            if (z && (ql3Var = this.f0[0]) != null) {
                ql3Var.a.requestLayout();
            }
        }
        o5();
    }

    public final void Q3() {
        kh7.s1(this.currentAccount).a4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q4(int i) {
        gj4 gj4Var;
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
            if (((qg7) T0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        fl3 fl3Var2 = this.A0;
        if (tabsCount < 0) {
            fl3Var2.getClass();
        } else if (tabsCount < fl3Var2.getTabsCount()) {
            gj4Var = (gj4) fl3Var2.h.get(tabsCount);
            if (gj4Var != null) {
                fl3 fl3Var3 = this.A0;
                ArrayList arrayList = fl3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                fl3Var3.i((gj4) a10.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            ql3[] ql3VarArr = this.f0;
            if (ql3VarArr == null || ql3VarArr.length <= 0 || ql3VarArr[0].h != gj4Var.a) {
                this.A0.i(gj4Var, tabsCount);
                return;
            }
            return;
        }
        gj4Var = null;
        if (gj4Var != null) {
        }
    }

    public final void R2() {
        float f = this.n.e;
        float T1 = pl.T1(0.2f, 1.0f, f);
        bk3 bk3Var = this.E1;
        if (bk3Var != null) {
            bk3Var.setScaleX(T1);
            this.E1.setScaleY(T1);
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

    public final /* synthetic */ void R3(qd[] qdVarArr) {
        xq2.e(qdVarArr, this, this.currentAccount, this.b3);
    }

    public final void R4(boolean z, boolean z2) {
        jk3 jk3Var = this.H3;
        if (jk3Var == null || !jk3Var.c()) {
            int i = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
            int i2 = (!this.L || z2 || this.F0.g()) ? 0 : -pl.M(81.0f);
            ql3[] ql3VarArr = this.f0;
            if (!z) {
                ql3VarArr[0].c.g1(i, i2);
                P4();
            } else {
                p07 p07Var = ql3VarArr[0].r;
                p07Var.b = 1;
                p07Var.n(i, i2, false, false);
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
        at4.d(this.actionBar.getBackButton(), Math.max(this.w3, f * t3 * (1.0f - this.c.e)));
    }

    public final void S3(qd qdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        try {
            qdVar.dismiss();
        } catch (Exception e) {
            ef4.g(e, true);
        }
        if (tLObject == null) {
            rj.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(rt7.x1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
        wt wtVar = new wt((Object) this, j, (byte) 14);
        Pattern pattern = rj.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = nic.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            jwb.X(textView, lvb.j5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((ag6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            pc0 pc0Var = new pc0((hvb) null);
            pc0Var.s(pl.M(12.0f));
            bf0 bf0Var = new bf0(parentActivity);
            bf0Var.setRoundRadius(pl.M(20.0f));
            frameLayout.addView(bf0Var, j0f.d(40, 40.0f, (ag6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            tg4.x(textView2, lvb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((ag6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(ag6.M0(2131748991, null));
            boolean z = ag6.a0;
            frameLayout.addView(textView2, j0f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, j0f.d(-2, -2.0f, (ag6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                pc0Var.p(chat);
                bf0Var.g(chat, pc0Var);
            } else if (bjc.B(user)) {
                pc0Var.p = 0.8f;
                pc0Var.f(12);
                bf0Var.n(null, null, pc0Var, user);
            } else if (user.id == e2) {
                pc0Var.p = 0.8f;
                pc0Var.f(1);
                bf0Var.n(null, null, pc0Var, user);
            } else {
                pc0Var.p = 1.0f;
                pc0Var.q(user);
                bf0Var.g(user, pc0Var);
            }
            textView.setText(pl.U2(str));
            alertDialog$Builder.j(ag6.M0(2131749011, null), new m0(wtVar, (byte) 10));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void S4(String str, boolean z) {
        k5(true, false, true, false);
        j3a j3aVar = this.Z;
        if (j3aVar != null) {
            j3aVar.b(true);
        }
        el3 el3Var = this.Y;
        if (el3Var != null) {
            el3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void T2() {
        at4.d(this.h0, wub.C(this.j0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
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
        at4.d(this.g0, wub.C(tla.q.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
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
        getMessagesController().i5(null);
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
        at4.d(this.k0, wub.C(this.T0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - t3(), 1.0f - this.c.e));
        gk3 gk3Var = this.F0;
        if (gk3Var != null) {
            gk3Var.invalidate();
        }
    }

    public final void V3(int i, ny5 ny5Var) {
        if (this.currentAccount != i) {
            ny5Var.v();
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
        if (tla.o() <= 1 || !rc6.e(32768)) {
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
        at4.d(this.m0, wub.C(this.b.e, 1.0f - t3(), 1.0f - this.c.e, this.d.e));
    }

    public final /* synthetic */ void W3() {
        kh7.s1(this.currentAccount).j0(null);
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
        u31 u31Var = this.q3;
        if (u31Var != null) {
            u31Var.l();
        }
        if (this.G3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
            mn mnVar = this.G3;
            float f2 = (int) f;
            float f3 = mnVar.f;
            mnVar.h = f2;
            mnVar.setTranslationY(f3 + f2);
            this.G3.setAlpha(p1f.a(currentActionBarHeight, 0.0f, 1.0f));
            this.G3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        a3();
        this.fragmentView.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e, pn6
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
                tla.m(this.currentAccount);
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
        ap3 ap3Var = this.K3;
        if (ap3Var != null) {
            ((qn6) ap3Var.a).F.a(z, true);
        }
    }

    public final /* synthetic */ void X3() {
        if (this.h4.g()) {
            kh7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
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
        if (tla.o() != 0) {
            rc6.e(32768);
        }
        o5();
    }

    public final void Y2() {
        S2();
        at4.d(this.l0, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e));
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
        getMessagesController().l0 = true;
        K4(arrayList, i, false, false, z ? hashSet : null);
        kh7 messagesController = getMessagesController();
        messagesController.l0 = false;
        messagesController.getNotificationCenter().k(rt7.r, Boolean.TRUE);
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
        String M0 = ag6.M0(t3() > 0.5f ? 2131745378 : 2131745485, null);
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
        if (tla.o() <= 0) {
            boolean z = e21.a;
            return;
        }
        if (this.d4 != f) {
            boolean z2 = true;
            if (tla.o() > 1 && rc6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-pl.M(40.0f));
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
            float f3 = -pl.M(4.0f);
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
        float a = 1.0f - p1f.a(((-this.O) - r3()) / pl.M(48.0f), 0.0f, 1.0f);
        float max = (this.T0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.w3, this.h.e)) * Math.max(this.b.e, (1.0f - t3()) * a);
        this.Y.setAlpha(max);
        this.Y.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final /* synthetic */ void a4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", nic.h(this.currentAccount).e());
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
            if (f <= pl.M(90.0f) || this.V) {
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
        hashSet.add(Integer.valueOf(lvb.Zk));
        hashSet.add(Integer.valueOf(lvb.Yk));
        hashSet.add(Integer.valueOf(lvb.dl));
        hashSet.add(Integer.valueOf(lvb.cl));
        hashSet.add(Integer.valueOf(lvb.bl));
        hashSet.add(Integer.valueOf(lvb.al));
        hashSet.add(Integer.valueOf(lvb.Ti));
        hashSet.add(Integer.valueOf(lvb.g8));
        hashSet.add(Integer.valueOf(lvb.Ne));
        hashSet.add(Integer.valueOf(lvb.Jj));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.Me));
        hashSet.add(Integer.valueOf(lvb.Le));
        hashSet.add(Integer.valueOf(lvb.Ke));
        hashSet.add(Integer.valueOf(lvb.Je));
        hashSet.add(Integer.valueOf(lvb.yj));
        hashSet.add(Integer.valueOf(lvb.wj));
        hashSet.add(Integer.valueOf(lvb.xj));
        hashSet.add(Integer.valueOf(lvb.T8));
        hashSet.add(Integer.valueOf(lvb.f9));
        hashSet.add(Integer.valueOf(lvb.W8));
        hashSet.add(Integer.valueOf(lvb.V8));
        hashSet.add(Integer.valueOf(lvb.U8));
        hashSet.add(Integer.valueOf(lvb.S9));
        hashSet.add(Integer.valueOf(lvb.R9));
        hashSet.add(Integer.valueOf(lvb.g9));
        hashSet.add(Integer.valueOf(lvb.m9));
        hashSet.add(Integer.valueOf(lvb.Zl));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.e9));
        hashSet.add(Integer.valueOf(lvb.d9));
        hashSet.add(Integer.valueOf(lvb.c9));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.M7));
        hashSet.add(Integer.valueOf(lvb.N7));
        hashSet.add(Integer.valueOf(lvb.h9));
        hashSet.add(Integer.valueOf(lvb.n9));
        hashSet.add(Integer.valueOf(lvb.l9));
        hashSet.add(Integer.valueOf(lvb.Y8));
        hashSet.add(Integer.valueOf(lvb.o9));
        hashSet.add(Integer.valueOf(lvb.j9));
        hashSet.add(Integer.valueOf(lvb.k9));
        hashSet.add(Integer.valueOf(lvb.L7));
        hashSet.add(Integer.valueOf(lvb.b8));
        hashSet.add(Integer.valueOf(lvb.a8));
        hashSet.add(Integer.valueOf(lvb.Z7));
        hashSet.add(Integer.valueOf(lvb.Y7));
        hashSet.add(Integer.valueOf(lvb.X7));
        hashSet.add(Integer.valueOf(lvb.W7));
        hashSet.add(Integer.valueOf(lvb.V7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.K7));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.p6));
        hashSet.add(Integer.valueOf(lvb.A6));
        hashSet.add(Integer.valueOf(lvb.k7));
        hashSet.add(Integer.valueOf(lvb.qk));
        hashSet.add(Integer.valueOf(lvb.Z5));
        hashSet.add(Integer.valueOf(lvb.B9));
        hashSet.add(Integer.valueOf(lvb.z9));
        hashSet.add(Integer.valueOf(lvb.A9));
        hashSet.add(Integer.valueOf(lvb.y9));
        hashSet.add(Integer.valueOf(lvb.x9));
        hashSet.add(Integer.valueOf(lvb.w9));
        hashSet.add(Integer.valueOf(lvb.v9));
        hashSet.add(Integer.valueOf(lvb.u9));
        hashSet.add(Integer.valueOf(lvb.t9));
        hashSet.add(Integer.valueOf(lvb.s9));
        hashSet.add(Integer.valueOf(lvb.r9));
        hashSet.add(Integer.valueOf(lvb.q9));
        hashSet.add(Integer.valueOf(lvb.p9));
        hashSet.add(Integer.valueOf(lvb.i9));
        hashSet.add(Integer.valueOf(lvb.Z8));
        hashSet.add(Integer.valueOf(lvb.X8));
        hashSet.add(Integer.valueOf(lvb.b9));
        hashSet.add(Integer.valueOf(lvb.a9));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.U9));
        hashSet.add(Integer.valueOf(lvb.T9));
        hashSet.add(Integer.valueOf(lvb.yi));
        hashSet.add(Integer.valueOf(lvb.I5));
        hashSet.add(Integer.valueOf(lvb.E8));
        hashSet.add(Integer.valueOf(lvb.G8));
    }

    public final void b3() {
        if (this.a0 != null) {
            float f = (this.b0 != null ? 1.0f : 0.0f) * this.b.e;
            float T1 = pl.T1(0.98f, 1.0f, f);
            this.a0.setScaleX(T1);
            this.a0.setScaleY(T1);
            this.a0.setAlpha(f);
            this.a0.setVisibility(f > 0.0f ? 0 : 8);
        }
        lqc lqcVar = this.b0;
        dn0 dn0Var = this.s;
        if (lqcVar != null) {
            float f2 = 1.0f - dn0Var.e;
            lqcVar.setAlpha(f2);
            this.b0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        xk4 xk4Var = this.c0;
        if (xk4Var != null) {
            float f3 = dn0Var.e;
            xk4Var.setAlpha(f3);
            this.c0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        sw6 d0 = sw6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new fc7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void b5() {
        getContactsController().B();
        ls lsVar = new ls(getParentActivity(), this.currentAccount, getResourceProvider(), new ui3(this, r1, (byte) 1), new bf3(r1, (byte) 2));
        ly0 i = xq8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = lsVar;
        i.S0 = (byte) 49;
        i.show();
        ly0[] ly0VarArr = {i};
        i.H(lvb.h5);
    }

    public final void c3(boolean z) {
        if (this.D0 == null || this.actionBar == null) {
            return;
        }
        int i = pl.n;
        int M = pl.M(this.a);
        int i2 = this.q4;
        if (i2 < 0) {
            i2 = this.actionBar.getMeasuredHeight();
        }
        int M2 = M + i2 + (this.b0 != null ? pl.M(50.0f) : 0);
        ul3 ul3Var = this.L1;
        int c = M2 + (ul3Var != null ? (int) ul3Var.c(pl.M(7.0f)) : 0);
        yk3 yk3Var = this.D0;
        SparseArray sparseArray = yk3Var.h;
        yk3Var.X0 = c;
        yk3Var.Y0 = i;
        y2a y2aVar = yk3Var.b0;
        if (z) {
            y2aVar.w1(0, c, 0, i);
        } else {
            y2aVar.setPadding(0, c, 0, i);
        }
        yk3Var.P0.j(yk3Var.X0, yk3Var.Y0, z);
        t3a t3aVar = yk3Var.c0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t3aVar.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = yk3Var.X0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != yk3Var.Y0) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = yk3Var.Y0;
            t3aVar.requestLayout();
        }
        g4a.P(yk3Var.i0, yk3Var.l0, yk3Var.X0, yk3Var.Y0, z);
        g4a.P(yk3Var.n0, yk3Var.q0, yk3Var.X0, yk3Var.Y0, z);
        g4a.P(yk3Var.u0, yk3Var.x0, yk3Var.X0, yk3Var.Y0, z);
        bq8 bq8Var = yk3Var.s0;
        int i5 = yk3Var.X0;
        int i6 = yk3Var.Y0;
        bq8Var.setClipToPadding(false);
        fhc fhcVar = bq8Var.c;
        bq8Var.K = z;
        bq8Var.setPadding(0, i5, 0, i6);
        if (z) {
            fhcVar.w1(0, i5, 0, i6);
        } else {
            fhcVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) fhcVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        bq8Var.K = false;
        r2a r2aVar = yk3Var.J0;
        if (r2aVar != null) {
            r2aVar.b(yk3Var.X0, yk3Var.Y0, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof ek4) {
                ((ek4) view).j(yk3Var.X0, yk3Var.Y0, z);
            }
        }
        for (int i8 = 0; i8 < yk3Var.getChildCount(); i8++) {
            if (yk3Var.getChildAt(i8) instanceof ek4) {
                ((ek4) yk3Var.getChildAt(i8)).j(yk3Var.X0, yk3Var.Y0, z);
            }
        }
    }

    public final /* synthetic */ void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = kh7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new do0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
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
        qg7 qg7Var;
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
        b8 b8Var;
        boolean z6;
        final rl3 rl3Var3 = this;
        int i9 = rt7.s;
        boolean Y = ne2.Y(mh3Var.h2);
        byte b2 = 0;
        if (!mh3Var.V()) {
            long dialogId = mh3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = mh3Var.getMessageId();
            if (!uh3.B(dialogId)) {
                if (uh3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (rl3Var3.a3 == 0 || ((b = xq2.b(rl3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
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
                boolean z7 = rl3Var3.a3 == j && rl3Var3.getMessagesController().n4.S0.f && rl3Var3.getMessagesController().N0 && rl3Var3.getMessagesController().I0 != null && rl3Var3.getMessagesController().I0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(rl3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    rk3 rk3Var2 = new rk3(rl3Var3.getParentActivity(), b2);
                    LinearLayout linearLayout3 = new LinearLayout(rl3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    rk3Var2.addView(linearLayout3);
                    int size = rl3Var3.getMessagesController().I0.size();
                    int i10 = 0;
                    b8 b8Var2 = null;
                    while (i10 < size) {
                        final qg7 qg7Var2 = (qg7) rl3Var3.getMessagesController().I0.get(i10);
                        if (qg7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                            final boolean a = qg7Var2.a(k5.a(rl3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList y0 = gk4.y0(rl3Var3, qg7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            b8 b8Var3 = new b8(2, null, rl3Var3.getParentActivity(), false, false);
                            b8Var3.setChecked(a);
                            String str = qg7Var2.b;
                            TextPaint paint = b8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            i7 = size;
                            Spannable C5 = e97.C5(ux3.m(str, paint.getFontMetricsInt(), false, null, 0), qg7Var2.c, b8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            b8Var3.setEmojiCacheType(qg7Var2.n ? 26 : 0);
                            b8Var3.j(C5, 0, new sq4(rl3Var3.getParentActivity(), R.drawable.msg_folders, qg7Var2.m));
                            b8Var3.getTextView().setEmojiColor(rl3Var3.getThemedColor(lvb.Fi));
                            b8Var3.setMinimumWidth(rt7.p2);
                            z5 = Y;
                            i8 = i10;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            arrayList2 = arrayList4;
                            rk3Var = rk3Var2;
                            b8Var = b8Var3;
                            z6 = z7;
                            dialogId = j5;
                            b8Var.setOnClickListener(new View.OnClickListener() { // from class: jj3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    qg7 qg7Var3 = qg7Var2;
                                    LongSparseIntArray longSparseIntArray = qg7Var3.j;
                                    rl3 rl3Var4 = rl3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = y0;
                                    long j7 = j5;
                                    if (z8) {
                                        qg7Var3.h.remove(Long.valueOf(j7));
                                        qg7Var3.i.add(Long.valueOf(j7));
                                        ri4.z0(qg7Var3, qg7Var3.g, qg7Var3.b, qg7Var3.c, qg7Var3.n, qg7Var3.m, qg7Var3.h, qg7Var3.i, longSparseIntArray, false, false, true, true, false, rl3Var4, null);
                                        rl3Var4.w3().k(j7, 21, Integer.valueOf(arrayList6.size()), qg7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                qg7Var3.i.remove(arrayList6.get(i11));
                                            }
                                            qg7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            ri4.z0(qg7Var3, qg7Var3.g, qg7Var3.b, qg7Var3.c, qg7Var3.n, qg7Var3.m, qg7Var3.h, qg7Var3.i, longSparseIntArray, false, false, true, true, false, rl3Var4, null);
                                            qg7Var3 = qg7Var3;
                                        }
                                        rl3Var4.w3().k(j6, 20, Integer.valueOf(arrayList5.size()), qg7Var3, null, null);
                                    }
                                    rl3Var4.A3(true);
                                    rl3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(b8Var);
                            rl3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            rk3Var2 = rk3Var;
                            b8Var2 = b8Var;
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
                        b8Var = b8Var2;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        rk3Var = rk3Var2;
                        z6 = z7;
                        dialogId = j5;
                        rl3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        rk3Var2 = rk3Var;
                        b8Var2 = b8Var;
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
                    b8 b8Var4 = b8Var2;
                    i = 8;
                    rk3 rk3Var3 = rk3Var2;
                    if (b8Var4 != null) {
                        b8Var4.n(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    } else {
                        k8 k8Var = new k8(lvb.H8, getResourceProvider(), getParentActivity());
                        k8Var.setTag(R.id.fit_width_tag, 1);
                        b8 b8Var5 = new b8(getParentActivity(), true, false);
                        b8Var5.j(ag6.M0(2131753741, null), R.drawable.ic_ab_back, null);
                        b8Var5.setMinimumWidth(rt7.p2);
                        b8Var5.setOnClickListener(new kj3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr6, (byte) 0));
                        linearLayout2.addView(b8Var5);
                        linearLayout2.addView(k8Var, j0f.o(-1, 8));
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
                    b8 b8Var6 = new b8(getParentActivity(), true, false);
                    b8Var6.j(ag6.M0(2131750769, null), R.drawable.msg_addfolder, null);
                    b8Var6.setMinimumWidth(rt7.p2);
                    b8Var6.setOnClickListener(new ig3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(b8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new dv2(objArr3, (byte) 25));
                }
                if (z) {
                    rl3Var = this;
                    c = 0;
                } else {
                    b8 b8Var7 = new b8(getParentActivity(), !z2, false);
                    if (mh3Var.getHasUnread()) {
                        b8Var7.j(ag6.M0(2131748424, null), R.drawable.msg_markread, null);
                    } else {
                        b8Var7.j(ag6.M0(2131748423, null), R.drawable.msg_markunread, null);
                    }
                    b8Var7.setMinimumWidth(rt7.p2);
                    rl3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    b8Var7.setOnClickListener(new lg(rl3Var, mh3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(b8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) rl3Var.getMessagesController().T.f(dialogId);
                int i11 = rl3Var.f0[c].s;
                boolean z8 = (i11 == 7 || i11 == i) && (!rl3Var.actionBar.C() || rl3Var.actionBar.D(null));
                if (z8) {
                    j3 = dialogId;
                    qg7Var = rl3Var.getMessagesController().N[rl3Var.f0[0].s == i ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    qg7Var = null;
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
                                if (!rl3Var.getMessagesController().G2(dialog2.id, false)) {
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
                        if (qg7Var == null || !qg7Var.h.contains(Long.valueOf(j3))) {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 0;
                        } else {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 1;
                        }
                    }
                    int f = (!z4 || qg7Var == null) ? (rl3Var.Y2 == 0 && qg7Var == null) ? rl3Var.getUserConfig().p() ? rl3Var.getMessagesController().n4.j1.f() : rl3Var.getMessagesController().n4.i1.f() : rl3Var.getUserConfig().p() ? rl3Var.getMessagesController().g3 : rl3Var.getMessagesController().f3 : 100 - qg7Var.h.size();
                    boolean z9 = i4 + i14 <= f && (i5 + i13) - i3 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                    objArr = objArr2;
                }
                if (zArr[r5]) {
                    b8 b8Var8 = new b8(rl3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (rl3Var.H3(dialog)) {
                        b8Var8.j(ag6.M0(2131743440, null), R.drawable.msg_unpin, null);
                    } else {
                        b8Var8.j(ag6.M0(2131746919, null), R.drawable.msg_pin, null);
                    }
                    b8Var8.setMinimumWidth(rt7.p2);
                    long j7 = j3;
                    wo0 wo0Var = new wo0(rl3Var, qg7Var, dialog, j7, (byte) 2);
                    rl3Var2 = rl3Var;
                    j4 = j7;
                    b8Var8.setOnClickListener(wo0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(b8Var8);
                } else {
                    rl3Var2 = rl3Var;
                    j4 = j3;
                }
                if (uh3.D(j4) && bjc.D(rl3Var2.getMessagesController().X1(Long.valueOf(j4)))) {
                    z3 = true;
                    i2 = 0;
                } else {
                    b8 b8Var9 = new b8(rl3Var2.getParentActivity(), false, false);
                    if (rl3Var2.getMessagesController().p2(j4, 0L, null)) {
                        b8Var9.j(ag6.M0(2131743445, null), R.drawable.msg_unmute, null);
                    } else {
                        b8Var9.j(ag6.M0(2131748057, null), R.drawable.msg_mute, null);
                    }
                    b8Var9.setMinimumWidth(rt7.p2);
                    z3 = true;
                    b8Var9.setOnClickListener(new lz(rl3Var2, j4, true ? 1 : 0));
                    i2 = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(b8Var9);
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
                    Point point = pl.q;
                    if (point.x > point.y) {
                        objArr[0] = rl3Var4;
                        rl3Var2.presentFragmentAsPreview(rl3Var4);
                        return false;
                    }
                    objArr[0] = rl3Var4;
                    rl3Var2.presentFragmentAsPreviewWithMenu(rl3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                    return false;
                }
                b8 b8Var10 = new b8(rl3Var2.getParentActivity(), i2, z3);
                b8Var10.setIconColor(rl3Var2.getThemedColor(lvb.p7));
                int i16 = lvb.q7;
                b8Var10.setTextColor(rl3Var2.getThemedColor(i16));
                b8Var10.h(0.12f, i16);
                b8Var10.j(ag6.M0(2131751555, null), R.drawable.msg_delete, null);
                b8Var10.setMinimumWidth(rt7.p2);
                b8Var10.setOnClickListener(new ig3(rl3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(b8Var10);
                if (!rl3Var2.getMessagesController().C(bundle, rl3Var2, null, null)) {
                    return false;
                }
                if (rl3Var2.p2 != null) {
                    rl3Var2.getNotificationCenter().k(i9, new Object[0]);
                }
                rl3Var2.M4();
                rl3Var2.parentLayout.setHighlightActionButtons(true);
                bw1 bw1Var = new bw1(bundle);
                Point point2 = pl.q;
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
        v20 v20Var = new v20(this, context, this.resourceProvider, (byte) 1);
        v20Var.setAllowOverlayTitle(true);
        v20Var.H0 = true;
        if (v20Var.G0 == null) {
            b6 b6Var = new b6(v20Var.getContext(), (byte) 0);
            v20Var.G0 = b6Var;
            v20Var.addView(b6Var);
        }
        jwb.l(v20Var, 3, lvb.t8, getResourceProvider());
        jwb.a(v20Var, lvb.z8, getResourceProvider(), true);
        jwb.l(v20Var, 1, lvb.v8, getResourceProvider());
        jwb.b(v20Var, lvb.y8, getResourceProvider(), true);
        if (v20Var.A1 == null) {
            c6 c6Var = new c6(v20Var, v20Var.getContext(), v20Var.K0, v20Var.P0);
            v20Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            v20Var.addView(v20Var.A1);
        }
        v20Var.getAdditionalSubTitleOverlayContainer().setTranslationX(pl.M(4.0f));
        v20Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-pl.M(3.0f));
        if (!this.inPreviewMode && (!pl.Q1() || this.Y2 == 0 || F3())) {
            return v20Var;
        }
        v20Var.setOccupyStatusBar(false);
        return v20Var;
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
    /* JADX WARN: Type inference failed for: r0v178, types: [nl3, td9] */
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
    /* JADX WARN: Type inference failed for: r12v12, types: [nl3, td9] */
    /* JADX WARN: Type inference failed for: r12v13, types: [nl3, td9] */
    /* JADX WARN: Type inference failed for: r12v14, types: [androidx.recyclerview.widget.RecyclerView, nl3] */
    /* JADX WARN: Type inference failed for: r3v18, types: [m7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v281, types: [android.view.ViewGroup, s7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v22, types: [jm0] */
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
        pl.e3(new yg1(context2, b2));
        this.P1 = null;
        this.N1 = null;
        this.O1 = null;
        this.S1 = null;
        this.L1 = null;
        r6 w = this.actionBar.w();
        w.setTranslationX(-pl.M(5.0f));
        s7 a = w.a(0, R.drawable.outline_header_search);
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
            int i2 = lvb.t8;
            int themedColor = getThemedColor(i2);
            int i3 = lvb.v8;
            s7 s7Var = new s7(context2, themedColor, getThemedColor(i3));
            this.n0 = s7Var;
            s7Var.setText(ag6.L0(2131751311).toUpperCase());
            if (this.n0.getTextView() != null) {
                jwb.X(this.n0.getTextView(), i3, getResourceProvider());
            }
            s7 s7Var2 = this.n0;
            jwb.R(s7Var2, s7Var2.getBackground(), null, jwb.M(i2), getResourceProvider());
            this.actionBar.addView(this.n0, j0f.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.n0.setOnClickListener(new vi3(this, b4));
            this.n0.setAlpha(0.0f);
            this.n0.setVisibility(8);
            this.o0 = new u39(context2);
            b8 b8Var = new b8(this.resourceProvider, context2, false, true);
            this.p0 = b8Var;
            b8Var.setItemHeight(56);
            this.p0.j(ag6.L0(2131748348), 0, this.o0);
            this.p0.setContentDescription(ag6.L0(2131746275));
            s7 a2 = w.a(1, R.drawable.outline_header_lock_24);
            this.g0 = a2;
            a2.setContentDescription(ag6.L0(2131754808));
            ?? d = w.d(3, new ColorDrawable(0));
            this.h0 = d;
            rs3 rs3Var = new rs3(context2, this.currentAccount);
            this.i0 = rs3Var;
            d.addView(rs3Var);
            this.h0.setContentDescription(ag6.L0(2131751300));
            this.h0.setVisibility(8);
            w5(false, false);
        }
        el3 el3Var3 = new el3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.Y = el3Var3;
        el3Var3.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        if (this.T0 == 0) {
            s7 a3 = w.a(-47, R.drawable.avd_speed);
            this.m0 = a3;
            pl.D2(a3);
            this.m0.setOnClickListener(new vi3(this, b3));
            this.Y.a(this.m0);
            this.Y.updateColors();
        }
        byte b6 = 5;
        this.Y.setCloseButtonOnClickListener(new aj3(this, b6));
        this.Y.r.setOnFocusChangeListener(new st0(this, b6));
        ?? r3 = this.Y.r;
        byte b7 = 10;
        j3a j3aVar = new j3a(r3, new p20(this, b7));
        this.Z = j3aVar;
        r3.addTextChangedListener(j3aVar);
        this.Y.setSearchFiltersListener(new vk3(this));
        this.Z.a();
        if (this.T0 == 0) {
            s7 a4 = w.a(4, R.drawable.ic_ab_other);
            this.l0 = a4;
            a4.setContentDescription(ag6.L0(2131754834));
            this.l0.setOnClickListener(new vi3(this, (byte) 9));
            this.l0.setOnLongClickListener(new zi3(this, b5));
        }
        this.k0.setSearchFieldHint(ag6.L0(2131745508));
        this.k0.setContentDescription(ag6.L0(2131745508));
        if (this.n2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.T0;
            if (i4 == 16) {
                this.actionBar.setTitle(ag6.L0(2131753085));
            } else if (this.O0) {
                this.actionBar.setTitle(ag6.L0(2131745924));
            } else if (this.P0) {
                this.actionBar.setTitle(ag6.L0(2131746103));
            } else if (i4 == 3 && this.h2 == null) {
                this.actionBar.setTitle(ag6.L0(2131750527));
            } else if (i4 == 10) {
                this.actionBar.setTitle(ag6.L0(2131745340));
            } else if (i4 == 14) {
                boolean z = this.C2;
                if (!z || this.B2 || this.x2 || this.A2) {
                    boolean z2 = this.B2;
                    if (!z2 || z || this.x2 || this.A2) {
                        boolean z3 = this.x2;
                        if (z3 && !z2 && !z && !this.A2) {
                            this.actionBar.setTitle(ag6.L0(2131752082));
                        } else if (!this.A2 || z2 || z || z3) {
                            this.actionBar.setTitle(ag6.L0(2131745341));
                        } else {
                            this.actionBar.setTitle(ag6.L0(2131752092));
                        }
                    } else {
                        this.actionBar.setTitle(ag6.L0(2131752067));
                    }
                } else {
                    this.actionBar.setTitle(ag6.L0(2131752094));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.H;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(ag6.L0(2131752094));
                        } else {
                            aVar.setTitle(ag6.L0(2131752067));
                        }
                    } else {
                        this.actionBar.setTitle(ag6.L0(2131752067));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(ag6.L0(2131752092));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(ag6.L0(2131752082));
                    } else {
                        aVar2.setTitle(ag6.L0(2131745341));
                    }
                }
            }
            jwb.h(lvb.d6, getResourceProvider(), this.actionBar);
        } else {
            if (this.p2 != null || this.Y2 != 0 || this.a3 != 0) {
                ?? r4 = this.actionBar;
                ee0 ee0Var = new ee0(false);
                this.g1 = ee0Var;
                r4.setBackButtonDrawable(ee0Var);
            }
            if (this.Y2 != 0) {
                this.actionBar.setTitle(ag6.L0(2131754121));
            } else if (this.a3 != 0) {
                this.actionBar.setTitle(uh3.l(this.b3));
                this.actionBar.setAdditionalTextLeft(pl.M(28.0f));
                this.e3 = new pc0(this.b3);
                bf0 bf0Var = new bf0(getContext());
                this.d3 = bf0Var;
                bf0Var.setRoundRadius(pl.M(11.0f));
                this.d3.g(this.b3, this.e3);
                this.actionBar.addView(this.d3, j0f.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                cm cmVar = new cm(pl.M(26.0f), null);
                this.F3 = cmVar;
                cmVar.a = true;
                Drawable e = a10.e(context2, R.drawable.telegram_logo_2);
                this.E3 = e;
                e.setBounds(0, pl.M(2.0f), this.E3.getIntrinsicWidth(), this.E3.getIntrinsicHeight() + pl.M(2.0f));
                Drawable drawable = this.E3;
                int themedColor2 = getThemedColor(lvb.Xl);
                this.D4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.E3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.Q(spannableStringBuilder, this.F3);
                B5(nic.h(this.currentAccount).f(), false);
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
        if (this.t2 && nic.c() > 1) {
            this.F1 = w.g(11, 0, pl.M(56.0f));
            pc0 pc0Var = new pc0();
            pc0Var.s(pl.M(12.0f));
            bf0 bf0Var2 = new bf0(context2);
            bf0Var2.setRoundRadius(pl.M(18.0f));
            this.F1.addView(bf0Var2, j0f.e(36, 36, 17));
            this.F1.setOnClickListener(new vi3(this, b7));
            this.F1.setOnLongClickListener(new zi3(this, (byte) 2));
            TLRPC.User f4 = getUserConfig().f();
            pc0Var.q(f4);
            ImageReceiver imageReceiver = bf0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            bf0Var2.k(lr5.m(i7, 1, f4), "50_50", lr5.n(f4), "50_50", (f4 == null || (userProfilePhoto = f4.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? pc0Var : r9, f4);
        }
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 12));
        kl3 kl3Var = new kl3(this, context2);
        this.fragmentView = kl3Var;
        this.z4 = new ij3(this, kl3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.Y2 == 0 && this.a3 == 0 && (((i = this.T0) == 0 && !this.n2) || i == 3)) ? 2 : 1;
        this.f0 = new ql3[i8];
        int i9 = 0;
        while (true) {
            byte b8 = 24;
            if (i9 >= i8) {
                break;
            }
            ql3 ql3Var = new ql3(this, context2);
            kl3Var.addView(ql3Var, j0f.c(-1.0f, -1));
            ql3Var.s = this.T0;
            this.f0[i9] = ql3Var;
            vn4 vn4Var = new vn4(context2);
            ql3Var.x = vn4Var;
            vn4Var.setViewType(7);
            ql3Var.x.setVisibility(b3);
            ql3Var.addView(ql3Var.x, j0f.e(-2, -2, i6));
            nl3 nl3Var = new nl3(this, context2, ql3Var);
            ql3Var.a = nl3Var;
            this.glassEngine.b(nl3Var);
            nl3 nl3Var2 = ql3Var.a;
            ql3Var.b = new xp(nl3Var2);
            nl3Var2.setAllowStopHeaveOperations(true);
            ql3Var.a.setAccessibilityEnabled(r11);
            ql3Var.a.v1(r11, true);
            ql3Var.a.setClipToPadding(r11);
            ql3Var.a.setPivotY(0.0f);
            if (this.T0 == 15) {
                jwb.h(lvb.a7, getResourceProvider(), ql3Var.a);
            }
            ql3Var.y = new qj3(ql3Var.a, ql3Var);
            ql3Var.a.setVerticalScrollBarEnabled(true);
            ql3Var.a.setInstantClick(true);
            sj3 sj3Var = new sj3(this, ql3Var);
            ql3Var.c = sj3Var;
            sj3Var.i1(1);
            ql3Var.a.setLayoutManager(ql3Var.c);
            ql3Var.a.setVerticalScrollbarPosition(ag6.a0 ? 1 : 2);
            ql3Var.addView(ql3Var.a, j0f.c(-1.0f, -1));
            ql3Var.a.setOnItemClickListener(new e92((Object) this, (Object) ql3Var, (byte) 25));
            ql3Var.a.setOnItemLongClickListener(new aj2(this, ql3Var, r11, b8));
            ql3Var.f = new pl3(this, ql3Var);
            ql3Var.E = new yc9(ql3Var.a, r11);
            ty5 ty5Var = new ty5(ql3Var.f);
            ql3Var.e = ty5Var;
            ty5Var.h(ql3Var.a);
            ql3Var.a.setOnScrollListener(new uj3(this, ql3Var, kl3Var));
            ql3Var.w = tla.l1 ? (byte) 2 : r11;
            if (ql3Var.n == null && this.Y2 == 0 && this.a3 == 0) {
                ql3Var.n = new vj3(ag6.L0(2131754715), ag6.L0(2131754717), ql3Var);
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
                wj3Var.n = getMessagesController().l5() && (ll3Var = this.E2) != null && ll3Var.F();
            }
            if (pl.Q1()) {
                long j = this.r2.a;
                if (j != 0) {
                    ql3Var.d.s = j;
                }
            }
            wj3 wj3Var2 = ql3Var.d;
            wj3Var2.M = ql3Var.n;
            ql3Var.a.setAdapter(wj3Var2);
            ql3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? ql3Var.x : null);
            p07 p07Var = new p07(ql3Var.a, ql3Var.c);
            ql3Var.r = p07Var;
            p07Var.c = true;
            p07Var.d = true;
            p07Var.n = new wi3(this, b9);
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
        int i12 = lvb.d6;
        tl3Var.setColor(lvb.u0(i12));
        kl3Var3.addView(this.M1, j0f.e(-1, 100, 48));
        this.C0 = kl3Var3.getChildCount();
        v2a v2aVar = new v2a((Activity) getContext());
        this.a0 = v2aVar;
        kl3Var3.addView(v2aVar, j0f.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        v2a v2aVar2 = this.a0;
        mm0 n = x1e.n(this.resourceProvider);
        ?? r5 = this.x4;
        hm0 b11 = r5.b(v2aVar2, n);
        xq8.r(b11, pl.M(18.0f), 6.666f);
        this.a0.setPadding(0, pl.M(7.0f), 0, pl.M(7.0f));
        this.a0.setBlurredBackground(b11);
        xk4 xk4Var = new xk4(getParentActivity(), null);
        this.c0 = xk4Var;
        xk4Var.setPadding(0, pl.M(3.0f), 0, pl.M(3.0f));
        xk4 xk4Var2 = this.c0;
        xk4Var2.i3 = false;
        xk4Var2.setOnItemClickListener(new xi3(this, b2));
        this.a0.addView(this.c0, j0f.e(-1, -1, 48));
        at4 at4Var = new at4(this.resourceProvider, context2, true);
        this.v0 = at4Var;
        at4Var.setContentDescription(ag6.L0(2131744153));
        this.v0.setImageResource(R.drawable.outline_fab_story_24);
        this.v0.setOnClickListener(new vi3(this, (byte) 20));
        kl3Var3.addView(this.v0, at4.c());
        at4 at4Var2 = new at4(context2, this.resourceProvider);
        this.u0 = at4Var2;
        kl3Var3.addView(at4Var2, at4.b());
        this.u0.setOnClickListener(new vi3(this, (byte) 28));
        if (!F3() && this.T0 == 0 && kh7.s1(this.currentAccount).a4.getBoolean("storyhint", true)) {
            ok5 ok5Var = new ok5(context2, 2);
            ok5Var.r(8.0f);
            ok5Var.d = 8000L;
            ok5Var.j(true);
            ok5Var.h = pl.M(165.0f);
            ok5Var.q(true);
            f = 8.0f;
            ok5Var.u(pl.I2(ag6.L0(2131744310), bjb.l(context2), "%s"));
            ok5Var.o(1.0f, -40.0f);
            ok5Var.i(getThemedColor(lvb.wj));
            ok5Var.r0 = new aj3(this, (byte) 13);
            this.q0 = ok5Var;
            kl3Var3.addView(ok5Var, j0f.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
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
                cbd cbdVar = this.w;
                r0.setWindowInsetsProvider(cbdVar);
                ob2 ob2Var2 = this.A1;
                ob2Var2.setInputIslandBubbleDrawable(r5.b(ob2Var2, x1e.n(this.resourceProvider)));
                ob2 ob2Var3 = this.A1;
                ob2Var3.setUnderKeyboardBackgroundDrawable(this.v4.b(ob2Var3, x1e.n(this.resourceProvider)));
                pm0 pm0Var = new pm0(this.y4.b(this.A1, null));
                if (!tla.f() || rc6.e(262144)) {
                    pm0Var.b(pl.M(72.0f), true);
                }
                this.A1.setBackgroundWithFadeDrawable(pm0Var);
                FrameLayout inputIslandBubbleContainer = this.A1.getInputIslandBubbleContainer();
                this.B1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.C1 = this.A1.getInAppKeyboardBubbleContainer();
                zj3 zj3Var = this.D1;
                if (zj3Var != null) {
                    zj3Var.f1();
                }
                zj3 zj3Var2 = new zj3(this, getParentActivity(), kl3Var3);
                this.D1 = zj3Var2;
                zj3Var2.setInAppInsetsController(cbdVar);
                this.D1.j6 = false;
                kl3Var3.setClipChildren(false);
                kl3Var3.setClipToPadding(false);
                zj3 zj3Var3 = this.D1;
                zj3Var3.i6 = false;
                zj3Var3.X2 = !pl.E && ((bw1Var = zj3Var3.E3) == null || !bw1Var.isInBubbleMode());
                this.D1.F1(false, false, false);
                this.D1.Q1(true, false);
                this.D1.o2.setPadding(0, pl.M(1.0f), pl.M(20.0f), 0);
                f3 = 0.0f;
                this.D1.getSendButton().setAlpha(0.0f);
                this.D1.setViewParentForEmoji(this.C1);
                this.B1.addView(this.D1, j0f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                kl3Var3.addView(this.A1.getFadeView(), j0f.c(-1.0f, -1));
                kl3Var3.addView(this.A1, j0f.c(-1.0f, -1));
                if (z3() || this.G2 != null || this.H2 != null) {
                    D2(this.b4);
                    this.b4 = null;
                }
                this.D1.setDelegate(new ak3(this));
                bk3 bk3Var = new bk3(this, context2, this.resourceProvider);
                this.E1 = bk3Var;
                int M = pl.M(52.0f);
                int M2 = pl.M(38.0f);
                bk3Var.L = M;
                bk3Var.M = M2;
                bk3 bk3Var2 = this.E1;
                float M3 = pl.M(7.0f);
                float M4 = pl.M(f);
                bk3Var2.P = M3;
                bk3Var2.Q = M4;
                bk3 bk3Var3 = this.E1;
                bk3Var3.t0 = true;
                kl3Var3.addView(bk3Var3, j0f.e(rt7.u1, 50, 85));
                this.E1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.E1.setOnClickListener(new vi3(this, b));
                this.E1.setOnLongClickListener(new zi3(this, (byte) 0));
                this.E1.setVisibility(8);
                this.E1.setScaleX(0.2f);
                this.E1.setScaleY(0.2f);
                this.E1.setAlpha(0.0f);
                io9.o(this.G1, pl.M(12.0f));
                fl3Var = this.A0;
                if (fl3Var != null) {
                    hm0 b12 = r5.b(fl3Var, x1e.r(this.resourceProvider));
                    xq8.r(b12, pl.M(18.0f), 6.666f);
                    this.A0.setPadding(0, pl.M(7.0f), 0, pl.M(7.0f));
                    this.A0.setBlurredBackground(b12);
                    this.A0.l(new aj3(this, (byte) 2), new aj3(this, b));
                    kl3Var3.addView(this.A0, j0f.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                el3Var = this.Y;
                if (el3Var != null) {
                    el3Var.setupBlurredBackground(r5.b(el3Var, x1e.n(this.resourceProvider)));
                }
                gk3 gk3Var = new gk3(this, context2, this, this.currentAccount, F3() ? 1 : 0);
                this.F0 = gk3Var;
                gk3Var.setActionBar(this.actionBar);
                this.F0.setMenuItemsOffset(!F3() ? pl.M(68.0f) : pl.O(16.66f));
                gk3 gk3Var2 = this.F0;
                gk3Var2.m0 = false;
                gk3Var2.setVisibility(8);
                this.N = false;
                this.M = false;
                this.L = false;
                if (this.n2 && this.T0 == 3) {
                    kh7.s1(this.currentAccount).I1();
                }
                kl3Var3.addView(this.actionBar, j0f.c(-2.0f, -1));
                if (!this.n2) {
                    mn mnVar = new mn(context2);
                    this.G3 = mnVar;
                    kl3Var3.addView(mnVar, j0f.e(20, 20, 51));
                }
                el3Var2 = this.Y;
                if (el3Var2 != null) {
                    kl3Var3.addView(el3Var2, j0f.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.y0 = kl3Var3.getChildCount();
                UndoView[] undoViewArr = this.z0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.X) {
                    this.actionBar.getTitlesContainer().setTranslationX(pl.M(4.0f));
                    jwb.d(this.actionBar, lvb.Xl, getResourceProvider());
                }
                if (this.Y2 == 0 || this.a3 != 0) {
                    this.f0[0].a.setGlowColor(getThemedColor(i12));
                    jwb.b(this.actionBar, lvb.O8, getResourceProvider(), false);
                    jwb.a(this.actionBar, lvb.N8, getResourceProvider(), false);
                    this.actionBar.P(getThemedColor(lvb.Q8), false);
                    this.actionBar.P(getThemedColor(lvb.R8), true);
                }
                if (!this.n2 && this.T0 == 0) {
                    tb tbVar = new tb((byte) 12, context2, this);
                    this.L0 = tbVar;
                    tbVar.setForeground(new ColorDrawable(mo2.o(getThemedColor(i12), 100)));
                    this.L0.setFocusable(false);
                    this.L0.setImportantForAccessibility(2);
                    this.L0.setOnClickListener(new vi3(this, (byte) 6));
                    this.L0.setVisibility(8);
                    kl3Var3.addView(this.L0, j0f.c(-1.0f, -1));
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
                        el3Var4.setTranslationY(u3() + (-pl.M(36.0f)));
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
                kl3Var3.addView(this.F0, j0f.c(81.0f, -1));
                kl3Var3.addView(this.H3, j0f.c(-1.0f, -1));
                this.G0 = new sl3(context2);
                ul3Var = this.L1;
                if (ul3Var != null) {
                    kl3Var3.addView(ul3Var, j0f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.a3 != 0 && this.T0 != 3 && ne2.c(this.b3)) {
                    no2 no2Var = new no2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) ag6.L0(2131751946));
                    spannableStringBuilder2.setSpan(no2Var, 0, 1, 33);
                    b61 b61Var = new b61(context2, this.resourceProvider);
                    this.w0 = b61Var;
                    b61Var.f();
                    this.w0.setText(spannableStringBuilder2);
                    this.w0.setOnClickListener(new ig3(this, new qd[1], b10));
                    k02 k02Var = new k02(getContext());
                    this.x0 = k02Var;
                    k02Var.setupColorKey(lvb.a7);
                    this.x0.setFadeZoneBottom(pl.M(f2) + pl.n);
                    this.x0.setFadeHeightBottom(pl.M(24.0f));
                    kl3Var3.addView(this.x0, j0f.g());
                    kl3Var3.addView(this.w0, j0f.f(48.0f, -1, 80, pl.M(12.0f), 0, pl.M(12.0f), pl.M(12.0f) + pl.n));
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
                WeakHashMap weakHashMap = zoc.a;
                roc.i(view, wi3Var);
                return this.fragmentView;
            }
        } else {
            ul3 ul3Var2 = new ul3(context2);
            this.L1 = ul3Var2;
            byte b13 = 17;
            ul3Var2.setOnAnimatedHeightChangedListener(new aj3(this, b13));
            hm0 a5 = r5.a(this.L1);
            a5.q(x1e.n(this.resourceProvider));
            a5.r(pl.M(7.0f));
            f2 = 72.0f;
            this.L1.setPadding(pl.M(11.0f), pl.M(21.0f), pl.M(11.0f), pl.M(21.0f));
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
            qm3Var.setBackground(lvb.L0(false));
            q5();
            y71.d0(new qi3(this, (byte) 0));
            y71.m0(new ba2(this, b13));
            this.L1.addView(this.O1);
            if (this.a3 != 0) {
                bq2 bq2Var = new bq2(this.resourceProvider, context2, true);
                this.S1 = bq2Var;
                bq2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, ag6.L0(2131751852), null, false);
                this.S1.setUnreadMode(true);
                this.S1.setBackground(lvb.L0(false));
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
        this.F0.setMenuItemsOffset(!F3() ? pl.M(68.0f) : pl.O(16.66f));
        gk3 gk3Var22 = this.F0;
        gk3Var22.m0 = false;
        gk3Var22.setVisibility(8);
        this.N = false;
        this.M = false;
        this.L = false;
        if (this.n2) {
            kh7.s1(this.currentAccount).I1();
        }
        kl3Var3.addView(this.actionBar, j0f.c(-2.0f, -1));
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
        jwb.b(this.actionBar, lvb.O8, getResourceProvider(), false);
        jwb.a(this.actionBar, lvb.N8, getResourceProvider(), false);
        this.actionBar.P(getThemedColor(lvb.Q8), false);
        this.actionBar.P(getThemedColor(lvb.R8), true);
        if (!this.n2) {
            tb tbVar2 = new tb((byte) 12, context2, this);
            this.L0 = tbVar2;
            tbVar2.setForeground(new ColorDrawable(mo2.o(getThemedColor(i12), 100)));
            this.L0.setFocusable(false);
            this.L0.setImportantForAccessibility(2);
            this.L0.setOnClickListener(new vi3(this, (byte) 6));
            this.L0.setVisibility(8);
            kl3Var3.addView(this.L0, j0f.c(-1.0f, -1));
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
        kl3Var3.addView(this.F0, j0f.c(81.0f, -1));
        kl3Var3.addView(this.H3, j0f.c(-1.0f, -1));
        this.G0 = new sl3(context2);
        ul3Var = this.L1;
        if (ul3Var != null) {
        }
        if (this.a3 != 0) {
            no2 no2Var2 = new no2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) ag6.L0(2131751946));
            spannableStringBuilder22.setSpan(no2Var2, 0, 1, 33);
            b61 b61Var2 = new b61(context2, this.resourceProvider);
            this.w0 = b61Var2;
            b61Var2.f();
            this.w0.setText(spannableStringBuilder22);
            this.w0.setOnClickListener(new ig3(this, new qd[1], b10));
            k02 k02Var2 = new k02(getContext());
            this.x0 = k02Var2;
            k02Var2.setupColorKey(lvb.a7);
            this.x0.setFadeZoneBottom(pl.M(f2) + pl.n);
            this.x0.setFadeHeightBottom(pl.M(24.0f));
            kl3Var3.addView(this.x0, j0f.g());
            kl3Var3.addView(this.w0, j0f.f(48.0f, -1, 80, pl.M(12.0f), 0, pl.M(12.0f), pl.M(12.0f) + pl.n));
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
        WeakHashMap weakHashMap2 = zoc.a;
        roc.i(view2, wi3Var2);
        return this.fragmentView;
    }

    public final void d3() {
        if (this.L1 != null) {
            float T1 = pl.T1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(T1);
            this.L1.setScaleY(T1);
            this.L1.setVisibility(0);
        }
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            l5d.a(getParentActivity(), new tt(this, tL_attachMenuBot, launchActivity, (byte) 13), null);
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
        s7 s7Var = this.n0;
        if (z) {
            s7Var.setVisibility(0);
        } else {
            s7Var.setSelected(false);
            Drawable background = this.n0.getBackground();
            if (background != null) {
                background.setState(StateSet.NOTHING);
                background.jumpToCurrentState();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.n0, (Property<s7, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        this.V3.playTogether(arrayList);
        this.V3.addListener(new pk3(this, z, b));
        this.V3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x058b, code lost:
    
        if (ne2.S(r1.K0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // nt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        qg7 qg7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        z3a z3aVar;
        z3a z3aVar2;
        int i5;
        boolean z2;
        byte b = 4;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == rt7.r) {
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
                boolean I42 = I4(ql3Var);
                if (this.B3 && I42) {
                    pl.f3(new dx2(this, ql3Var, objArr, b), 160L);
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
        if (i == rt7.v5) {
            G5(0, true);
            ql3[] ql3VarArr2 = this.f0;
            if (ql3VarArr2 != null) {
                for (ql3 ql3Var2 : ql3VarArr2) {
                    if (ql3Var2.getVisibility() == 0 && I4(ql3Var2)) {
                        aj3 aj3Var = this.T3;
                        pl.r(aj3Var);
                        pl.f3(aj3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == rt7.V) {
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
            if (i == rt7.f2) {
                fl3 fl3Var2 = this.A0;
                if (fl3Var2 == null || fl3Var2.getVisibility() != 0) {
                    return;
                }
                fl3 fl3Var3 = this.A0;
                int defaultTabId = fl3Var3.getDefaultTabId();
                su suVar = fl3Var3.G;
                ArrayList arrayList2 = fl3Var3.h;
                int i10 = fl3Var3.n0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                gj4 gj4Var = (gj4) arrayList2.get(i10);
                if (gj4Var.d == fl3Var3.K.m(gj4Var.a) || fl3Var3.K.m(gj4Var.a) < 0) {
                    return;
                }
                suVar.l1();
                if (fl3Var3.o0.get(i10) != gj4Var.a(true) || fl3Var3.j0) {
                    fl3Var3.j0 = true;
                    fl3Var3.requestLayout();
                    suVar.setItemAnimator(fl3Var3.u0);
                    q30 q30Var = fl3Var3.J;
                    if (q30Var != null) {
                        q30Var.f();
                    }
                    fl3Var3.N = 0;
                    gj4 e = fl3Var3.e();
                    if (e != null) {
                        e.b(ag6.M0(2131750764, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        fl3Var3.N = io9.v(24.0f, ((gj4) arrayList2.get(i11)).a(true), fl3Var3.N);
                    }
                    return;
                }
                return;
            }
            if (i == rt7.e5) {
                G5(0, true);
                return;
            }
            if (i == rt7.d5) {
                G5(0, true);
                return;
            }
            if (i == rt7.n4) {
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
                    fl3Var4.getTabsContainer().l1();
                    return;
                }
                return;
            }
            if (i == rt7.N4) {
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.r(true);
                    return;
                }
                return;
            }
            if (i == rt7.F4) {
                w5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                G5(num.intValue(), true);
                fl3 fl3Var5 = this.A0;
                if (fl3Var5 != null && fl3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = kh7.u5;
                    if ((intValue & 256) != 0) {
                        this.A0.d();
                    }
                }
                if (this.a3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = kh7.u5;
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
                        int i17 = kh7.u5;
                        if ((intValue3 & 4) != 0) {
                            this.f0[i16].d.P(true);
                        }
                    }
                }
                B5(nic.h(i2).f(), true);
                return;
            }
            int i18 = rt7.J2;
            boolean[] zArr = G4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == rt7.a0) {
                G5(0, true);
                return;
            }
            if (i == rt7.N) {
                if (this.f0 == null || this.U1) {
                    return;
                }
                at4 at4Var = this.u0;
                if (at4Var != null) {
                    z2 = at4Var.getProgressVisible();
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
            if (i != rt7.j0) {
                if (i == rt7.h0) {
                    G5(0, true);
                    return;
                }
                if (i == rt7.I || i == rt7.J || i == rt7.L) {
                    int i20 = kh7.u5;
                    G5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == rt7.p0) {
                    U2();
                    return;
                }
                byte b2 = 15;
                if (i == rt7.R0) {
                    yk3 yk3Var = this.D0;
                    if (yk3Var == null || (z3aVar2 = yk3Var.e0) == null || (i5 = z3aVar2.i0) == 15) {
                        return;
                    }
                    int i21 = z3aVar2.t0;
                    ak7.a0(i21).a.b(new ot(i21, i5, (Object) new in3(z3aVar2), (byte) 6));
                    return;
                }
                if (i == rt7.u0) {
                    int i22 = kh7.u5;
                    G5(32768, true);
                    return;
                }
                if (i == rt7.U0) {
                    yk3 yk3Var2 = this.D0;
                    if (yk3Var2 == null || (z3aVar = yk3Var2.e0) == null) {
                        return;
                    }
                    z3aVar.f();
                    return;
                }
                if (i == rt7.V1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.f2 != connectionState) {
                        this.f2 = connectionState;
                        w5(true, false);
                        return;
                    }
                    return;
                }
                if (i == rt7.g5) {
                    w5(true, false);
                    yk3 yk3Var3 = this.D0;
                    if (yk3Var3 != null) {
                        int currentPosition = yk3Var3.getCurrentPosition();
                        zn0 zn0Var = yk3Var3.W;
                        A5(zn0Var != null && zn0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == rt7.L2) {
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
                if (i == rt7.f0) {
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
                if (i == rt7.P2) {
                    s5(true, true);
                    F5(-1, true);
                    return;
                }
                if (i == rt7.Q2) {
                    z3 = true;
                } else if (i != rt7.R2) {
                    if (i == rt7.S2) {
                        e5();
                        return;
                    }
                    if (i == rt7.u1) {
                        g5();
                        q5();
                        kh7 messagesController = getMessagesController();
                        if (!messagesController.m5 && messagesController.D4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.x3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                dm6 dm6Var = new dm6();
                                aj3 aj3Var2 = new aj3(this, (byte) 14);
                                aj3 aj3Var3 = new aj3(this, b2);
                                boolean z5 = c == 2;
                                dm6Var.G = (byte) 3;
                                dm6Var.a = 12;
                                dm6Var.e0 = aj3Var2;
                                dm6Var.f0 = aj3Var3;
                                dm6Var.h0 = z5;
                                dm6Var.i0 = true;
                                presentFragment(dm6Var);
                                getMessagesController().m5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == rt7.M) {
                            at4 at4Var2 = this.u0;
                            if (at4Var2 != null) {
                                at4Var2.f(true, true);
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
                        if (i == rt7.v) {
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
                                if (view instanceof ek4) {
                                    ((ek4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < yk3Var4.getChildCount(); i25++) {
                                if (yk3Var4.getChildAt(i25) instanceof ek4) {
                                    ((ek4) yk3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            yk3Var4.P0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                wj4 wj4Var = (wj4) arrayList4.get(i26);
                                e97 e97Var = (e97) hashMap.get(wj4Var);
                                if (e97Var != null) {
                                    long B0 = e97.B0(e97Var.k);
                                    if (B0 < 0) {
                                        i4 = (int) (-B0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (e97Var.f1() == ((Integer) arrayList3.get(i27)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(wj4Var);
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
                                s7 s7Var = yk3Var4.F0;
                                if (s7Var != null) {
                                    s7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == rt7.Q4) {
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
                                        pl.r(zl3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = t15.h1;
                            return;
                        }
                        if (i == rt7.Y5) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.a3 != longValue3 || booleanValue2) {
                                return;
                            }
                            zo5 zo5Var = this.parentLayout;
                            if (zo5Var == null || zo5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == rt7.X5) {
                            if (this.a3 == ((Long) objArr[0]).longValue()) {
                                L2(true);
                                return;
                            }
                            return;
                        }
                        if (i == rt7.X4) {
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
                                    LinearLayout i30 = io9.i(context, 1);
                                    x89 x89Var = new x89(context);
                                    x89Var.f(R.raw.db_migration_placeholder, rt7.f2, rt7.f2, null);
                                    x89Var.getAnimatedDrawable().G(1);
                                    x89Var.d();
                                    i30.addView(x89Var, j0f.r(rt7.f2, rt7.f2, 1));
                                    TextView textView = new TextView(context);
                                    zt2.q(24.0f, 1, 2131747452, textView, null);
                                    int i31 = lvb.G6;
                                    jwb.X(textView, i31, null);
                                    textView.setGravity(1);
                                    TextView m = xq8.m(i30, textView, j0f.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    m.setLineSpacing(pl.M(2.0f), 1.0f);
                                    zt2.q(14.0f, 1, 2131747451, m, null);
                                    jwb.X(m, i31, null);
                                    m.setGravity(1);
                                    TextView m2 = xq8.m(i30, m, j0f.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    zt2.q(14.0f, 1, 2131747450, m2, null);
                                    jwb.X(m2, i31, null);
                                    m2.setGravity(1);
                                    i30.addView(m2, j0f.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    cb3Var3.addView(i30, j0f.e(-1, -2, 16));
                                    jwb.h(lvb.d6, null, cb3Var3);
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
                        if (i == rt7.f5) {
                            N2();
                            return;
                        }
                        if (i == rt7.r5) {
                            B5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == rt7.k5) {
                            B5(nic.h(i2).f(), true);
                            C5();
                            return;
                        }
                        if (i == rt7.y5) {
                            zArr[this.currentAccount] = false;
                            x4(getAccountInstance());
                            getMessagesController().j3(this.Y2);
                            return;
                        }
                        if (i == rt7.E5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                ql3[] ql3VarArr8 = this.f0;
                                if (i8 >= ql3VarArr8.length) {
                                    return;
                                }
                                ql3 ql3Var5 = ql3VarArr8[i8];
                                if (ql3Var5 != null && (((i3 = ql3Var5.s) == 7 || i3 == 8) && (qg7Var = getMessagesController().N[ql3Var5.s - 7]) != null && intValue5 == qg7Var.a)) {
                                    ql3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != rt7.R1) {
                                if (i == rt7.A5) {
                                    E5(this.W);
                                    G5(0, true);
                                    return;
                                }
                                if (i == rt7.c3) {
                                    C5();
                                    return;
                                }
                                if (i == rt7.g3) {
                                    q5();
                                    return;
                                }
                                if (i == rt7.l5) {
                                    q5();
                                    return;
                                }
                                if (i == rt7.B3 || i == rt7.D3) {
                                    q5();
                                    return;
                                } else if (i == rt7.T3) {
                                    q5();
                                    return;
                                } else {
                                    if (i == rt7.U3) {
                                        q5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i32 = 0;
                            while (true) {
                                ql3[] ql3VarArr9 = this.f0;
                                if (i32 >= ql3VarArr9.length) {
                                    return;
                                }
                                ql3 ql3Var6 = ql3VarArr9[i32];
                                if (ql3Var6.a != null) {
                                    int i33 = 0;
                                    while (true) {
                                        if (i33 < ql3Var6.a.getChildCount()) {
                                            View childAt2 = ql3Var6.a.getChildAt(i33);
                                            if (childAt2 instanceof mh3) {
                                                mh3 mh3Var = (mh3) childAt2;
                                                if (longValue4 == mh3Var.getDialogId()) {
                                                    mh3Var.x();
                                                    break;
                                                }
                                            }
                                            i33++;
                                        }
                                    }
                                }
                                i32++;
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
            int i34 = 0;
            while (true) {
                ql3[] ql3VarArr10 = this.f0;
                if (i34 >= ql3VarArr10.length) {
                    int i35 = kh7.u5;
                    G5(512, true);
                    return;
                }
                if (ql3VarArr10[i34].a() && pl.Q1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    zj7 zj7Var = this.r2;
                    if (booleanValue4) {
                        long j = zj7Var.a;
                        if (longValue5 == j && longValue6 == zj7Var.b) {
                            zj7Var.a = 0L;
                            zj7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j;
                        }
                    } else {
                        zj7Var.a = longValue5;
                        zj7Var.b = longValue6;
                    }
                    this.f0[i34].d.s = longValue5;
                }
                i34++;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof vx0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public boolean e3() {
        return this.T0 == 10;
    }

    public final /* synthetic */ void e4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        vx0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void e5() {
        if (this.B0 || !getMessagesController().N0 || !getMessagesController().p3 || this.A0 == null || !getMessagesController().T0().isEmpty() || this.isPaused || !getUserConfig().Q || this.inPreviewMode) {
            return;
        }
        SharedPreferences e1 = kh7.e1();
        if (e1.getBoolean("filterhint", false)) {
            return;
        }
        e1.edit().putBoolean("filterhint", true).apply();
        pl.f3(new pi3(this, (byte) 2), 1000L);
    }

    public final void f3() {
        if (!pl.Q1()) {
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
        b8 b8Var;
        hvb hvbVar;
        int intValue;
        Integer num;
        int i4;
        ny5 K = ny5.K(this, this.l0);
        int i5 = lvb.A8;
        K.V(getThemedColor(i5), getThemedColor(i5));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.a3 != 0) {
            if (ne2.N(this.b3)) {
                K.b(R.drawable.msg_customize, ag6.M0(2131751870, null), new pi3(this, b2), false);
                K.k();
            }
            K.h(new pi3(this, (byte) 11), ag6.M0(2131751869, null), this.b3.collapsed_in_dialogs);
            K.h(new pi3(this, (byte) 12), ag6.M0(2131751868, null), !this.b3.collapsed_in_dialogs);
            K.c0();
            K.a0(-pl.M(64.0f));
            return;
        }
        if (F3()) {
            K.b(R.drawable.msg_customize, ag6.M0(2131754128, null), new pi3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, ag6.M0(2131749022, null), new pi3(this, (byte) 14), false);
            K.c0();
            K.a0(-pl.M(64.0f));
            return;
        }
        hvb hvbVar2 = this.resourceProvider;
        if (hvbVar2 != null ? hvbVar2.b() : lvb.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743894;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743893;
        }
        K.b(i, ag6.M0(i2, null), new pi3(this, (byte) 15), false);
        K.k();
        byte b4 = 16;
        K.b(R.drawable.msg_contacts, ag6.M0(2131751737, null), new pi3(this, b4), false);
        K.b(R.drawable.msg_calls, ag6.M0(2131752569, null), new pi3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, ag6.M0(2131748016, null), new pi3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, ag6.M0(2131745573, null), new pi3(this, (byte) 19), false);
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        if (getMessagesController().n4.x0.f) {
            K.b(R.drawable.ic_gram, ag6.M0(2131742786, null), new pi3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = sw6.d0(nic.t0).b;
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
                        hvb hvbVar3 = K.d;
                        if (K.e != null) {
                            int i7 = lvb.F8;
                            b = b4;
                            int i8 = lvb.E8;
                            f = f2;
                            b8 b8Var2 = new b8(0, K.d, K.e, false, false);
                            b8Var2.setPadding(pl.M(18.0f), b3, pl.M(18.0f), b3);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = dsb.b(str);
                            }
                            Pattern pattern = sw6.U1;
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
                                pnb f3 = nr3.f(tL_attachMenuBotIcon.icon, lvb.c7, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.C0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : lvb.v0(i7, hvbVar3), PorterDuff.Mode.SRC_IN);
                                }
                                lr5 b5 = lr5.b(tL_attachMenuBotIcon.icon);
                                i3 = i7;
                                hvbVar = hvbVar3;
                                ti3Var = ti3Var2;
                                b8Var = b8Var2;
                                ui3Var = ui3Var2;
                                b8Var.k(charSequence, b5, "24_24", f3, tL_attachMenuBot2);
                                bf0 bf0Var = b8Var.h;
                                if (bf0Var != null) {
                                    bf0Var.setLayoutParams(j0f.e(24, 24, (ag6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                ti3Var = ti3Var2;
                                ui3Var = ui3Var2;
                                i3 = i7;
                                b8Var = b8Var2;
                                hvbVar = hvbVar3;
                                b8Var.j(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.B0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.C0 == null) {
                                b8Var.c(i8, i3);
                                Integer num4 = K.C0;
                                b8Var.setIconColorImage(num4 == null ? num4.intValue() : lvb.v0(i3, hvbVar));
                                num = K.D0;
                                if (num == null) {
                                    b8Var.setSelectorColor(num.intValue());
                                } else {
                                    b8Var.h(0.12f, i8);
                                }
                                b8Var.setOnClickListener(new ig3(K, ti3Var, (byte) 29));
                                b8Var.setOnLongClickListener(new v0(K, ui3Var, (byte) 2));
                                i4 = K.i0;
                                if (i4 <= 0) {
                                    b8Var.setMinimumWidth(pl.M(i4));
                                    K.r(b8Var, j0f.o(K.i0, -2));
                                } else {
                                    K.r(b8Var, j0f.o(-1, -2));
                                }
                                b4 = b;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                f2 = f;
                                b3 = 0;
                            } else {
                                intValue = lvb.v0(i8, hvbVar);
                            }
                            Integer num5 = K.C0;
                            b8Var.d(intValue, num5 != null ? num5.intValue() : lvb.v0(i3, hvbVar));
                            Integer num42 = K.C0;
                            b8Var.setIconColorImage(num42 == null ? num42.intValue() : lvb.v0(i3, hvbVar));
                            num = K.D0;
                            if (num == null) {
                            }
                            b8Var.setOnClickListener(new ig3(K, ti3Var, (byte) 29));
                            b8Var.setOnLongClickListener(new v0(K, ui3Var, (byte) 2));
                            i4 = K.i0;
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
            K.b(R.drawable.msg_settings_old, ag6.M0(2131745167, null), new pi3(this, (byte) 10), false);
        }
        b8 b8Var3 = this.p0;
        if (b8Var3 != null) {
            jwb.X(b8Var3.b, lvb.Ri, getResourceProvider());
            this.p0.setOnClickListener(new ig3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().n3 && !tla.u1.isEmpty())) {
                K.k();
                K.c(this.p0);
            }
        }
        K.c0();
        K.a0(-pl.M(f4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        ny5 ny5Var = this.M0;
        if (ny5Var != null) {
            ny5Var.v();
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
        pl.h3(this.parentLayout, "newChatsRow");
    }

    public final void g5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().x3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ag6.M0(2131749065, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = pl.U2(ag6.M0(2131749066, null));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    alertDialog$Builder.j(ag6.M0(2131749296, null), new wi3(this, (byte) 5));
                    showDialog(qdVar, new ri3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo5 getBackButtonState() {
        return (F3() || this.H3.f) ? uo5.a : uo5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d4, 1.0f);
            this.g4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? rt7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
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
        s7 s7Var = this.n0;
        if (s7Var != null) {
            arrayList.add(new lwb(s7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.t8));
        }
        int i2 = this.Y2;
        yk3 yk3Var = this.D0;
        if (i2 == 0) {
            if (yk3Var != null) {
                arrayList.add(new lwb(yk3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
            }
            arrayList.add(new lwb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{lvb.s1}, (kwb) null, !this.X ? lvb.A8 : lvb.Xl));
            arrayList.add(new lwb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.C8));
            arrayList.add(new lwb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.D8));
        } else {
            if (yk3Var != null) {
                arrayList.add(new lwb(yk3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
            }
            arrayList.add(new lwb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{lvb.s1}, (kwb) null, !this.X ? lvb.P8 : lvb.Xl));
            arrayList.add(new lwb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Q8));
            arrayList.add(new lwb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.R8));
        }
        arrayList.add(new lwb(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.x8));
        NumberTextView numberTextView = this.j1;
        int i3 = lvb.y8;
        arrayList.add(new lwb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i3));
        if (this.A0 != null) {
            a aVar = this.actionBar;
            if (aVar == null || !aVar.C()) {
                arrayList.add(new lwb(this.A0, 0, new Class[]{kj4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (kwb) null, lvb.K8));
                arrayList.add(new lwb(this.A0.getTabsContainer(), 262148, new Class[]{ij4.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.I8));
                arrayList.add(new lwb(this.A0.getTabsContainer(), 262148, new Class[]{ij4.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.J8));
                arrayList.add(new lwb(this.A0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.L8));
            } else {
                arrayList.add(new lwb(this.A0, 0, new Class[]{kj4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (kwb) null, lvb.xi));
                arrayList.add(new lwb(this.A0.getTabsContainer(), 262148, new Class[]{ij4.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.wi));
                arrayList.add(new lwb(this.A0.getTabsContainer(), 262148, new Class[]{ij4.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.vi));
            }
        }
        byte b = 6;
        arrayList.addAll(m7f.a(new s10(this, b), lvb.w8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                yk3 yk3Var2 = this.D0;
                if (yk3Var2 != null) {
                    view = yk3Var2.b0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new lwb(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.i6));
                        arrayList.add(new lwb(view2, 0, new Class[]{ff6.class}, new String[]{"progressBar"}, (Drawable[]) null, (kwb) null, lvb.h6));
                        int i5 = q95.h;
                        arrayList.add(new lwb(view2, 4, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.o6));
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
                    int i7 = lvb.d6;
                    arrayList.add(new lwb(nl3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i7));
                    i = i7;
                } else {
                    nl3 nl3Var2 = ql3VarArr2[i6].a;
                    int i8 = lvb.d6;
                    arrayList.add(new lwb(nl3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i8));
                    i = i8;
                }
                boolean z = tla.a;
                int i9 = lvb.q6;
                arrayList.add(new lwb(this.f0[i6].a, 0, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, i9));
                arrayList.add(new lwb(this.f0[i6].a, 0, new Class[]{dsb.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, i9));
                arrayList.add(new lwb(this.f0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h6));
                this.f0[i6].d.getClass();
                arrayList.add(new lwb((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.z0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new lwb(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.wj));
            i10++;
        }
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.i5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.j5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.k5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.m5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.n5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.o5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.q7));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.p5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.q5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.r5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.s5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.J5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.p7));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.t5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.u5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.v5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.w5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.x5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.y5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.z5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.D5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.E5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.H5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.I5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.A5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.B5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.C5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.F5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.G5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.K5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.M5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.N5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.O5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.P5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Q5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.R5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.S5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.U5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.V5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.zj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Aj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ej));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Fj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Gj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Hj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ij));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Jj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Kj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Lj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Mj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Nj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Oj));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Kh));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Lh));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Mh));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Nh));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Oh));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ph));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Qh));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Rh));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Sh));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Th));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Uh));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Vh));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Wh));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Zh));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.ai));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.bi));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Xh));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Yh));
        xk4 xk4Var = this.c0;
        if (xk4Var != null) {
            arrayList.addAll(xk4Var.getThemeDescriptions());
            this.c0.updateColors();
        }
        rs3 rs3Var = this.i0;
        if (rs3Var != null) {
            rs3Var.updateColors();
            this.i0.invalidate();
        }
        yk3 yk3Var3 = this.D0;
        if (yk3Var3 != null) {
            t3a t3aVar = yk3Var3.c0;
            SparseArray sparseArray = yk3Var3.h;
            y2a y2aVar = yk3Var3.b0;
            for (int i11 = 0; i11 < y2aVar.getChildCount(); i11++) {
                View childAt = y2aVar.getChildAt(i11);
                if ((childAt instanceof t19) || (childAt instanceof mh3) || (childAt instanceof aj5)) {
                    arrayList.add(new lwb(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
                }
            }
            for (int i12 = 0; i12 < yk3Var3.getChildCount(); i12++) {
                if (yk3Var3.getChildAt(i12) instanceof ek4) {
                    arrayList.addAll(((ek4) yk3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof ek4) {
                    arrayList.addAll(((ek4) view3).getThemeDescriptions());
                }
            }
            ek4 ek4Var = yk3Var3.P0;
            if (ek4Var != null) {
                arrayList.addAll(ek4Var.getThemeDescriptions());
            }
            arrayList.add(new lwb(t3aVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.G6));
            arrayList.add(new lwb(t3aVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.y6));
            arrayList.addAll(m7f.a(new s10(yk3Var3, (byte) 17), lvb.y8));
        }
        qm3 qm3Var = this.O1;
        byte b2 = 18;
        if (qm3Var != null) {
            arrayList.addAll(m7f.a(new s10(new bf3(qm3Var, (byte) 4), b2), lvb.d6, lvb.G6, lvb.y6));
        }
        mgc mgcVar = this.P1;
        if (mgcVar != null) {
            arrayList.addAll(m7f.a(new s10(new bf3(mgcVar, (byte) 5), b2), lvb.d6, lvb.G6, lvb.y6, lvb.I6, lvb.q7));
        }
        m9 m9Var = this.N1;
        if (m9Var != null) {
            arrayList.addAll(m7f.a(new s10(new bf3(m9Var, b), b2), lvb.d6, lvb.G6, lvb.y6, lvb.I6, lvb.q7));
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
            this.i1.setImageDrawable(new ee0(true));
            jwb.s(this.i1, lvb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = lvb.z8;
            jwb.R(imageView2, lvb.f0(getThemedColor(i), 1, -1), null, jwb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new vi3(this, b));
            t.addView(this.i1, j0f.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.j1 = numberTextView;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(pl.o());
        this.j1.setTextColor(getThemedColor(lvb.y8));
        t.addView(this.j1, j0f.m(1.0f, 0, -1, this.X ? 18 : 72, 0, 0));
        this.j1.setOnTouchListener(new d12((byte) 5));
        this.m1 = t.g(100, R.drawable.msg_pin, pl.M(48.0f));
        this.n1 = t.g(rt7.o1, R.drawable.msg_mute, pl.M(48.0f));
        this.o1 = t.g(rt7.r1, R.drawable.msg_archive, pl.M(48.0f));
        this.l1 = t.h(rt7.m1, R.drawable.msg_delete, pl.M(48.0f), ag6.M0(2131751555, null));
        s7 h = t.h(0, R.drawable.ic_ab_other, pl.M(48.0f), ag6.M0(2131754834, null));
        t.addView(new View(getParentActivity()), j0f.o(5, -1));
        this.s1 = h.e(rt7.p1, R.drawable.msg_archive, ag6.M0(2131754157, null));
        this.p1 = h.e(rt7.s1, R.drawable.msg_pin, ag6.M0(2131751410, null));
        this.q1 = h.e(rt7.t1, R.drawable.msg_addfolder, ag6.M0(2131750769, null));
        this.r1 = h.e(rt7.u1, R.drawable.msg_removefolder, ag6.M0(2131750667, null));
        this.u1 = h.e(101, R.drawable.msg_markread, ag6.M0(2131748424, null));
        this.t1 = h.e(rt7.n1, R.drawable.msg_clear, ag6.M0(2131752046, null));
        this.v1 = h.e(rt7.q1, R.drawable.msg_block, ag6.M0(2131753677, null));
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
        ee0 ee0Var;
        A2(j, view);
        boolean C = this.actionBar.C();
        ArrayList arrayList = this.K2;
        boolean z = true;
        char c = 1;
        if (!C) {
            if (this.s3) {
                h3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof q67)) {
                    this.actionBar.setBackButtonDrawable(new ee0(false));
                }
            } else {
                h3(null);
            }
            pl.v1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(lvb.d6));
            this.actionBar.V(null, null);
            int i3 = this.f0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.C() && !this.actionBar.D(null))) {
                o3 = getMessagesController().W0(this.Y2);
            } else if (K3(this.f0[0])) {
                qg7 s3 = s3(this.f0[0]);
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
                    int i6 = kh7.u5;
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
                        pl.y(view2);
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
                max = Math.max(0.0f, pl.M((!this.L ? 81 : 0) + 48) + this.O);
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
                    fl3Var.c(lvb.xi, lvb.wi, lvb.vi, lvb.yi, lvb.w8);
                }
                ee0Var = this.g1;
                if (ee0Var != null) {
                    ee0Var.c(true, 1.0f);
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
                ql3VarArr = this.f0;
                if (i2 < ql3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, pl.M((!this.L ? 81 : 0) + 48) + this.O);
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
            ee0Var = this.g1;
            if (ee0Var != null) {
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
        yk3 yk3Var2 = new yk3(this, getParentActivity(), this, this.p2 != null ? 2 : !this.n2 ? 1 : 0, this.T0, this.Y2, this.a3, new p35(this));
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
        this.D0.setBlurredBackgroundDrawableFactory(this.w4);
    }

    public final void i4() {
        PasskeysActivity.f0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void i5(long j, View view) {
        int i = -this.N3;
        this.N3 = i;
        pl.C3(i, view, null);
        wx0.E.a();
        String r = j >= 0 ? bjc.r(kh7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
        (getMessagesController().N3() ? c41.b0(this).Q(R.raw.star_premium_2, 36, pl.U2(ag6.a0(null, null, 2131743356, r))) : c41.b0(this).K(R.raw.star_premium_2, pl.U2(ag6.a0(null, null, 2131743356, r)), ag6.M0(2131743355, null), new aj3(this, (byte) 3))).j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        jk3 jk3Var;
        return (this.l2 || (jk3Var = this.H3) == null || jk3Var.getFragment() == null) ? mo2.h(getThemedColor(lvb.d6)) > 0.699999988079071d : this.H3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // pn6
    public final k35 j() {
        return this.s4;
    }

    public final void j3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new tk3(this, parentActivity);
            FrameLayout.LayoutParams d = j0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
            kl3 kl3Var = (kl3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.y0 + 1;
            this.y0 = i2;
            kl3Var.addView(undoView, i2, d);
        }
    }

    public final /* synthetic */ void j4() {
        kh7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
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

    public final void k3(final long j, final long j2, boolean z, final f7c f7cVar) {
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
                qd qdVar = new qd(3, null, getParentActivity());
                TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
                tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new oj3(this, qdVar, user, chat, j, tL_messages_checkHistoryImportPeer));
                try {
                    qdVar.q(300L);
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
                    arrayList.add(zj7.a(j, j2));
                    if (this.E2.r(this, arrayList, null, false, this.L2, this.M2, this.N2, f7cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                }
                Runnable kg2Var = new kg2((Object) this, j, (Object) new l40((Object) this, j, j2, (Object) f7cVar, (byte) 2), (byte) 21);
                if (j < 0) {
                    m5(getMessagesController().M0(Long.valueOf(-j)), kg2Var, null);
                    return;
                }
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.I));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = ag6.a0(null, null, 2131754059, bjc.k(X12, true), bjc.k(X13, true));
                qd qdVar2 = alertDialog$Builder.a;
                qdVar2.S = a0;
                qdVar2.U = TextUtils.concat(pl.U2(ag6.a0(null, null, 2131754060, bjc.k(X12, true), bjc.k(X13, true))));
                alertDialog$Builder.j(ag6.a0("Send", null, 2131745312, new Object[0]), new dv2(kg2Var, (byte) 23));
                alertDialog$Builder.g(ag6.a0("Cancel", null, 2131752562, new Object[0]), new rla(b));
                showDialog(qdVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (uh3.B(j)) {
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (X14 == null) {
                        return;
                    }
                    M0 = ag6.M0(2131745268, null);
                    b0 = ag6.b0(this.h2, bjc.r(X14));
                    M02 = ag6.M0(2131745312, null);
                } else if (!uh3.D(j)) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                    if (M04 == null) {
                        return;
                    }
                    String str = M04.title;
                    if (j2 != 0 && (f = getMessagesController().j4.f(M04.id, j2)) != null) {
                        str = ((Object) str) + " " + f.title;
                    }
                    if (this.j2 != null) {
                        M0 = ag6.M0(2131754359, null);
                        b0 = ag6.b0(this.j2, str);
                        M02 = ag6.M0(2131754479, null);
                    } else {
                        M0 = ag6.M0(2131745268, null);
                        b0 = ag6.b0(this.i2, str);
                        M02 = ag6.M0(2131745312, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = ag6.M0(2131745268, null);
                    b0 = ag6.b0(this.i2, ag6.M0(2131745573, null));
                    M02 = ag6.M0(2131745312, null);
                } else {
                    TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                    if (X15 == null || this.h2 == null) {
                        return;
                    }
                    M0 = ag6.M0(2131745268, null);
                    b0 = ag6.b0(this.h2, bjc.r(X15));
                    M02 = ag6.M0(2131745312, null);
                }
                qd qdVar3 = alertDialog$Builder2.a;
                qdVar3.S = M0;
                qdVar3.U = pl.U2(b0);
                alertDialog$Builder2.j(M02, new nd() { // from class: pj3
                    @Override // nd
                    public final void n(qd qdVar4, int i2) {
                        rl3.this.k3(j, j2, false, f7cVar);
                    }
                });
                alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                if (showDialog(qdVar3) == null) {
                    qdVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void k4() {
        kh7.s1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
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
        lqc lqcVar;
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
                    lqcVar = this.b0;
                    if (lqcVar != null && yk3Var != null && !z5 && this.a3 == 0) {
                        lqc k = yk3Var.k(-2, false);
                        this.b0 = k;
                        this.a0.addView(k, 0, j0f.e(-1, -1, rt7.D1));
                    } else if (this.a0 != null && z5 && this.a3 == 0) {
                        pl.D2(lqcVar);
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
                        vk4 vk4Var = new vk4(R.drawable.search_users_filled, 4, uh3.t(chat));
                        vk4Var.f = this.b3;
                        B2(vk4Var);
                    } else if (this.Y2 != 0 && ((jk3Var = this.H3) == null || !jk3Var.c())) {
                        B2(new vk4(R.drawable.chats_archive, 2131754135, null, 7));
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
            lqcVar = this.b0;
            if (lqcVar != null) {
            }
            if (this.a0 != null) {
                pl.D2(lqcVar);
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
            pl.i3(getParentActivity(), this.classGuid);
        } else {
            pl.X2(getParentActivity(), this.classGuid);
        }
        if (!z && (gk3Var = this.F0) != null && this.H0) {
            gk3Var.setVisibility(0);
        }
        Object[] objArr = tla.o() == 0 || !rc6.e(32768);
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
                    g96 g96Var = yk3Var7.k0;
                    if (g96Var != null) {
                        g96Var.g1(0, 0);
                    }
                    g96 g96Var2 = yk3Var7.p0;
                    if (g96Var2 != null) {
                        g96Var2.g1(0, 0);
                    }
                    g96 g96Var3 = yk3Var7.w0;
                    if (g96Var3 != null) {
                        g96Var3.g1(0, 0);
                    }
                    yk3Var7.h.clear();
                }
                t5(true, null, null, false, false);
                lqc lqcVar2 = this.b0;
                if (lqcVar2 != null) {
                    lqcVar2.b(false, false);
                }
            } else {
                this.f0[0].a.setVisibility(0);
                this.f0[0].setVisibility(0);
            }
            U4(true, true);
            this.f0[0].a.setVerticalScrollBarEnabled(false);
            yk3 yk3Var8 = this.D0;
            if (yk3Var8 != null) {
                jwb.h(lvb.d6, getResourceProvider(), yk3Var8);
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
                    float M = pl.M(81.0f) + this.O + pl.M(48.0f);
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
                ql3VarArr2[0].a.g1();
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
                el3Var.setTranslationY(u3() + (z ? -pl.M(36.0f) : 0));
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
        zo5 zo5Var;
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
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (zo5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) zo5Var).n(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void l4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        kh7.s1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        q5();
    }

    public final void l5() {
        int i;
        int i2;
        if (this.N0 != null || tla.v) {
            return;
        }
        if (!this.L || this.F0.g()) {
            w7a[] w7aVarArr = new w7a[1];
            TLRPC.User f = nic.h(nic.t0).f();
            gta titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.F3.f();
                Drawable drawable = this.F3.f[0];
                Rect rect = pl.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - pl.M(16.0f);
                i = pl.M(4.0f) + (rect.centerX() - pl.M(16.0f));
                mn mnVar = this.G3;
                if (mnVar != null) {
                    mnVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            kk3 kk3Var = new kk3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), w7aVarArr);
            if (f != null && uh3.g(f.emoji_status) > 0) {
                kk3Var.setExpireDateHint(uh3.g(f.emoji_status));
            }
            Long l = this.D3;
            if (l != null) {
                kk3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.F3.f[0];
                kk3Var.setSelected(drawable2 instanceof em ? Long.valueOf(((em) drawable2).h()) : null);
            }
            kk3Var.setSaveState(1);
            kk3Var.y(this.F3, titleTextView);
            lk3 lk3Var = new lk3(this, kk3Var);
            this.N0 = lk3Var;
            w7aVarArr[0] = lk3Var;
            lk3Var.showAsDropDown(this.actionBar, pl.M(16.0f), i2, 48);
            w7aVarArr[0].a();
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
                            mh3Var.d0(z, true);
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
        kh7.s1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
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
        String a02 = ag6.a0(null, null, 2131754059, chat.title, bjc.k(X1, true));
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = a02;
        SpannableStringBuilder U2 = pl.U2(ag6.a0(null, null, 2131754060, chat.title, bjc.k(X1, true)));
        Boolean bool = this.H.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().z2(chat, X1)) {
            charSequence = r10;
        }
        if (this.H.bot_admin_rights == null) {
            a0 = ag6.a0(null, null, 2131754062, bjc.k(X1, true), chat.title);
        } else {
            String k = bjc.k(X1, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.H.bot_admin_rights;
            int i = oi9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                wx6.r(1, V ? ag6.M0(2131751281, null) : ag6.M0(2131751280, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                wx6.r(1, ag6.M0(2131751269, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                wx6.r(1, ag6.M0(2131751276, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                wx6.r(1, ag6.M0(V ? 2131751278 : 2131751273, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                wx6.r(1, ag6.M0(2131751285, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                wx6.r(1, ag6.M0(2131751287, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                wx6.r(1, ag6.M0(2131751270, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                wx6.r(1, ag6.M0(2131751288, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                wx6.r(1, ag6.M0(2131751260, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                wx6.r(1, ag6.M0(2131744499, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                wx6.r(1, ag6.M0(2131748435, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((pi9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((pi9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = ag6.a0(null, null, 2131754061, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", pl.U2(a0));
        qdVar.U = TextUtils.concat(U2, charSequence);
        alertDialog$Builder.j(ag6.a0("Send", null, 2131745312, new Object[0]), new be(runnable, (byte) 7));
        alertDialog$Builder.g(ag6.a0("Cancel", null, 2131752562, new Object[0]), new be(runnable2, (byte) 8));
        showDialog(qdVar);
    }

    public final void n4(mk0 mk0Var) {
        ArrayList arrayList = mk0Var.c;
        if (arrayList.size() != 1) {
            t05.a1(false, mk0Var);
            return;
        }
        q15 q15Var = new q15(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        q15Var.V0(true);
        showDialog(q15Var);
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
        qg7 qg7Var = (qg7) getMessagesController().T0().get(this.f0[c].h);
        boolean d = qg7Var.d();
        ql3[] ql3VarArr2 = this.f0;
        if (d) {
            ql3 ql3Var = ql3VarArr2[c];
            ql3Var.s = this.T0;
            nl3 nl3Var = ql3Var.a;
            int i4 = nl3.C3;
            nl3Var.J1();
        } else {
            if (ql3VarArr2[c ^ 1].s == 7) {
                ql3VarArr2[c].s = 8;
            } else {
                ql3VarArr2[c].s = 7;
            }
            ql3VarArr2[c].a.setScrollEnabled(true);
            kh7 messagesController = getMessagesController();
            char c2 = this.f0[c].s == 8 ? (char) 1 : (char) 0;
            qg7[] qg7VarArr = messagesController.N;
            qg7 qg7Var2 = qg7VarArr[c2];
            if (qg7Var2 != qg7Var) {
                qg7VarArr[c2] = qg7Var;
                int i5 = c2 ^ 1;
                if (qg7VarArr[i5] == qg7Var) {
                    qg7VarArr[i5] = null;
                }
                if (qg7VarArr[c2] != null) {
                    messagesController.i5(null);
                } else if (qg7Var2 != null) {
                    qg7Var2.k.clear();
                    qg7Var2.l.clear();
                }
            }
        }
        ql3[] ql3VarArr3 = this.f0;
        if (ql3VarArr3.length > 1) {
            ql3VarArr3[1].F = qg7Var.p;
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
        kh7 s1 = kh7.s1(k5.a(i).a);
        lm6 lm6Var = s1.T;
        ArrayList arrayList2 = s1.K;
        ArrayList arrayList3 = s1.J;
        ArrayList arrayList4 = s1.I;
        ArrayList arrayList5 = s1.H;
        ArrayList arrayList6 = s1.M;
        ArrayList arrayList7 = s1.G;
        if (i2 == 0) {
            return (i3 == 0 && E3()) ? s1.s4 : s1.W0(i3);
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
            qg7 qg7Var = s1.N[i2 != 7 ? 1 : 0];
            return qg7Var == null ? s1.W0(i3) : this.T0 == 3 ? qg7Var.l : qg7Var.k;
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
                    if (user != null && !lm6Var.d(user.id) && A4(user)) {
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
                        if (chat != null && !lm6Var.d(-chat.id) && z4(chat, X1)) {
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
                if (X12 != null && !bjc.z(X12)) {
                    if (!r9) {
                        if (X12.bot) {
                            if (this.C2) {
                                if (bjc.D(X12)) {
                                }
                            }
                        } else if (this.B2) {
                            if (bjc.D(X12)) {
                            }
                        }
                        this.Z3.add(dialog4);
                    } else if (!bjc.C(X12.id) && !kh7.K2(X12)) {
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
        kh7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.Z3;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.v4);
        }
        return this.Z3;
    }

    public final void o4() {
        ok0 a = ok0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        mk0 mk0Var = a.c;
        if (mk0Var != null && !set.contains(mk0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = kh7.s1(i).a4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            rt7.f(i).k(rt7.l5, new Object[0]);
        }
        kh7.s1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        q5();
        u31 G = c41.b0(this).G(R.raw.gift, 4, ag6.M0(2131753315, null));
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
        v2a v2aVar = this.a0;
        float measuredHeight = (v2aVar == null || v2aVar.getVisibility() == 8) ? 0.0f : this.a0.getMeasuredHeight();
        float M = this.L ? pl.M(81.0f) : 0.0f;
        boolean z = this.L;
        float f8 = this.O;
        float f9 = this.z1;
        if (z) {
            f = (measuredHeight * f9) + tg4.A(1.0f, f9, M, f8);
            f2 = this.z3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.z3;
        }
        float f10 = f + f2 + this.U;
        el3 el3Var = this.Y;
        float M2 = pl.M(4.0f) * ((el3Var == null || el3Var.getVisibility() != 0) ? 0.0f : this.Y.getAlpha());
        fl3 fl3Var = this.A0;
        if (fl3Var != null) {
            fl3Var.setTranslationY(f10 - M2);
            f4 = this.A0.getAlpha();
            f5 = (this.A0.getUnreadOnlyBannerHeight() + pl.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        ul3 ul3Var = this.L1;
        if (ul3Var != null) {
            ul3Var.setTranslationY(pl.T1(f3 - M2, (-pl.M(3.0f)) - (this.b0 == null ? pl.M(44.0f) : 0), this.b.e));
            f6 = this.L1.getMetadata().c.a;
            f7 = this.L1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        tl3 tl3Var = this.M1;
        if (tl3Var != null) {
            tl3Var.setTranslationY(f10 - M2);
            float W1 = pl.W1(Math.min(f6, f4), pl.M(7.0f), pl.M(50.0f));
            tl3 tl3Var2 = this.M1;
            float min = Math.min(pl.M(40.0f), (f7 + f5) - W1);
            Matrix matrix = tl3Var2.b;
            if (tl3Var2.e != W1 || tl3Var2.f != min) {
                tl3Var2.e = W1;
                tl3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, W1);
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
            ny5 ny5Var = this.M0;
            if (ny5Var == null) {
                fl3 fl3Var = this.A0;
                if (fl3Var == null || !fl3Var.n) {
                    a aVar = this.actionBar;
                    if (aVar == null || !aVar.C()) {
                        if (!this.b.f) {
                            fl3 fl3Var2 = this.A0;
                            if (fl3Var2 != null && fl3Var2.getVisibility() == 0 && !this.j3) {
                                fl3 fl3Var3 = this.A0;
                                if (!fl3Var3.Q && !this.o3) {
                                    ArrayList arrayList = fl3Var3.h;
                                    if (!arrayList.isEmpty() && fl3Var3.M != ((gj4) arrayList.get(0)).a) {
                                        if (z) {
                                            fl3 fl3Var4 = this.A0;
                                            ArrayList arrayList2 = fl3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                fl3Var4.i((gj4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            zj3 zj3Var = this.D1;
                            if (zj3Var == null || !zj3Var.T0()) {
                                gk3 gk3Var = this.F0;
                                if (gk3Var.P != 0 || gk3Var.T.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                gk3Var.h.C0(0);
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
                ny5Var.v();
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
        ok5 ok5Var;
        super.onBecomeFullyVisible();
        if (F3()) {
            SharedPreferences e1 = kh7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = o3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                kh7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                b5();
            }
        }
        if (this.s0 && !this.t0 && (ok5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            ok5Var.w();
        }
        pl.f3(new aj3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ny5 ny5Var = this.M0;
        if (ny5Var != null) {
            ny5Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        qd qdVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (qdVar = this.V1) != null && dialog == qdVar && getParentActivity() != null) {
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
            this.W1 = kh7.f1().getBoolean("askAboutContacts", true);
            tla.t();
        }
        rt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new ofa(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.e(rt7.n4);
            if (!this.n2) {
                this.L3.e(rt7.N4);
                this.L3.e(rt7.F4);
                this.L3.b(rt7.S2);
                this.L3.b(rt7.f2);
            }
            ofa ofaVar = this.L3;
            ofaVar.b(rt7.r);
            ofaVar.b(rt7.P2);
            ofaVar.b(rt7.Q2);
            ofaVar.b(rt7.R2);
            ofaVar.b(2);
            ofaVar.b(rt7.a0);
            ofaVar.b(rt7.N);
            ofaVar.b(rt7.J2);
            ofaVar.b(rt7.j0);
            ofaVar.b(rt7.h0);
            ofaVar.b(rt7.I);
            ofaVar.b(rt7.J);
            ofaVar.b(rt7.L);
            ofaVar.b(rt7.R0);
            ofaVar.b(rt7.u0);
            ofaVar.b(rt7.v5);
            ofaVar.b(rt7.U0);
            ofaVar.b(rt7.V1);
            ofaVar.b(rt7.g5);
            ofaVar.b(rt7.L2);
            ofaVar.b(rt7.f0);
            ofaVar.b(rt7.u1);
            ofaVar.b(rt7.d5);
            ofaVar.b(rt7.e5);
            ofaVar.b(rt7.M);
            ofaVar.b(rt7.r5);
            ofaVar.b(rt7.k5);
            this.L3.e(rt7.p0);
        }
        ofa ofaVar2 = this.L3;
        ofaVar2.b(rt7.v);
        ofaVar2.b(rt7.X4);
        ofaVar2.b(rt7.f5);
        ofaVar2.b(rt7.V);
        ofaVar2.b(rt7.Q4);
        ofaVar2.b(rt7.y5);
        ofaVar2.b(rt7.A5);
        ofaVar2.b(rt7.c3);
        ofaVar2.b(rt7.g3);
        ofaVar2.b(rt7.l5);
        ofaVar2.b(rt7.B3);
        ofaVar2.b(rt7.D3);
        ofaVar2.b(rt7.X5);
        ofaVar2.b(rt7.Y5);
        ofaVar2.b(rt7.T3);
        ofaVar2.b(rt7.U3);
        if (this.T0 == 0) {
            this.L3.b(rt7.E5);
            this.L3.b(rt7.R1);
        }
        x4(getAccountInstance());
        mdb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new qcb(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            cb3 cb3Var = this.X3;
            if (cb3Var.getParent() != null) {
                ((ViewGroup) cb3Var.getParent()).removeView(cb3Var);
            }
            this.X3 = null;
        }
        if (F3()) {
            mdb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().S3) {
            e0a F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().e3(0, this.a3, true);
        }
        ok0 a = ok0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = e21.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new gf(a, (byte) 3));
            }
        }
        this.o4 = this.X ? pl.M(72.0f) : 0;
        this.p4 = this.X ? pl.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        pl.r(this.T3);
        pl.r(this.Q3);
        this.P3.A();
        super.onFragmentDestroy();
        ofa ofaVar = this.L3;
        if (ofaVar != null) {
            ofaVar.a();
            this.L3 = null;
        }
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.f1();
        }
        nla nlaVar = this.I2;
        if (nlaVar != null) {
            nlaVar.j();
        }
        ui3 ui3Var = this.J2;
        if (ui3Var != null) {
            pl.r(ui3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = t15.h1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            zj3 zj3Var = this.D1;
            int i = 0;
            if (zj3Var == null || !zj3Var.T0()) {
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
                    u31 u31Var = this.q3;
                    if (u31Var != null) {
                        u31Var.l();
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
                u31 u31Var2 = this.q3;
                if (u31Var2 != null) {
                    u31Var2.l();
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
        pl.r(this.Q3);
        this.P3.A();
        u31 u31Var = this.T;
        if (u31Var != null) {
            u31Var.b();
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
        ny5 ny5Var = this.M0;
        if (ny5Var != null) {
            ny5Var.v();
        }
        zj3 zj3Var = this.D1;
        if (zj3Var != null) {
            zj3Var.h1();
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
        yb0 yb0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (yb0Var = FilesMigrationService.e) == null) {
                    return;
                }
                yb0Var.y0();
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
                            qv7.n(this.currentAccount).Y();
                            break;
                        } else {
                            av7.y0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            kr5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            pl.e3(new aj3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = kh7.f1().edit();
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
        z3a z3aVar;
        tb tbVar;
        super.onResume();
        w4();
        gk3 gk3Var = this.F0;
        if (gk3Var != null) {
            ArrayList arrayList = gk3Var.y;
            mdb mdbVar = gk3Var.s;
            mdbVar.k(mdbVar.g);
            mdbVar.k(mdbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = mdbVar.x(((ki3) arrayList.get(i)).c);
                if (x != null) {
                    mdbVar.Z(x);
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
            getMessagesController().i5(null);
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
            zj3Var.i1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        yk3 yk3Var = this.D0;
        if (yk3Var != null && (z3aVar = yk3Var.e0) != null) {
            z3aVar.f();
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
                boolean z3 = (i4 <= 28 || e21.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                rl3Var = this;
                sw2 sw2Var = new sw2(rl3Var, z4, z2, z3, parentActivity);
                if (rl3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                pl.f3(sw2Var, j);
            } else {
                rl3Var = this;
            }
        } else {
            rl3Var = this;
            if (!rl3Var.n2 && rl3Var.Y2 == 0 && rl3Var.a3 == 0 && vbf.b() && !vbf.a()) {
                if (rl3Var.getParentActivity() == null) {
                    return;
                }
                if (!kh7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl3Var.getParentActivity());
                    int i5 = lvb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, rl3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, rl3Var.getResourceProvider());
                    String M0 = ag6.M0(2131746972, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.U = M0;
                    alertDialog$Builder.j(ag6.M0(2131746974, null), new wi3(rl3Var, b));
                    alertDialog$Builder.g(ag6.M0(2131751729, null), new cc3((byte) 17));
                    rl3Var.showDialog(qdVar);
                }
            } else if (rl3Var.Y2 == 0 && rl3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (rl3Var.getParentActivity() == null) {
                    return;
                }
                if (!kh7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rl3Var.getParentActivity());
                    int i6 = lvb.L5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, rl3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, rl3Var.getResourceProvider());
                    String M02 = ag6.M0(2131746988, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.U = M02;
                    alertDialog$Builder2.j(ag6.M0(2131746974, null), new wi3(rl3Var, b2));
                    alertDialog$Builder2.g(ag6.M0(2131751729, null), new cc3((byte) 18));
                    rl3Var.showDialog(qdVar2);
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
        rl3Var.setBulletinDelegate(new ty(rl3Var, b2));
        if (rl3Var.s3) {
            pl.X2(rl3Var.getParentActivity(), rl3Var.classGuid);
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
            qg7 qg7Var = rl3Var.getMessagesController().N[i8 != 7 ? (char) 1 : (char) 0];
            if (qg7Var != null) {
                rl3Var.A0.k(qg7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (tla.o() <= 0) {
            boolean z2 = e21.a;
        } else if (this.f4 && this.g4 == null) {
            Z4(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(lvb.d6));
            H2();
            r5();
        } catch (Exception e) {
            ef4.g(e, true);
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
            u31 I = c41.b0(this).I(R.raw.gift, ag6.M0(2131746532, null), ag6.M0(2131746531, null));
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
            zt2.u(null, 2131743475, c41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = ag6.M0(2131746528, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131746529, null);
            alertDialog$Builder.j(ag6.M0(2131747505, null), null);
            showDialog(qdVar);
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
        s7 s7Var;
        ?? r5;
        b8 b8Var;
        s7 s7Var2;
        fl3 fl3Var;
        gj4 e;
        fl3 fl3Var2;
        gj4 e2;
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
                boolean H3 = H3(dialog);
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
                if (!uh3.D(j2) || j2 == j || j2 == 489000 || kh7.K2(getMessagesController().X1(Long.valueOf(j2)))) {
                    i7++;
                } else if (wx6.w("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.U2++;
                }
                if (uh3.x(dialog)) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (getMessagesController().G2(dialog.id, true)) {
                        this.T2++;
                        int i8 = getMessagesController().v2;
                        int i9 = kh7.u5;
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
                        int i10 = kh7.u5;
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
        s7 s7Var3 = this.l1;
        if (s7Var3 != null) {
            if (i2 != size || i3 > 0) {
                s7Var3.setVisibility(8);
            } else {
                s7Var3.setVisibility(0);
            }
        }
        b8 b8Var2 = this.t1;
        if (b8Var2 != null) {
            int i11 = this.T2;
            if ((i11 == 0 || i11 == size) && ((i4 == 0 || i4 == size) && i3 <= 0)) {
                b8Var2.setVisibility(0);
                int i12 = this.T2;
                b8 b8Var3 = this.t1;
                if (i12 != 0) {
                    b8Var3.setText(ag6.M0(2131752045, null));
                } else {
                    b8Var3.setText(ag6.M0(2131752046, null));
                }
            } else {
                b8Var2.setVisibility(8);
            }
        }
        b8 b8Var4 = this.s1;
        if (b8Var4 != null && this.o1 != null) {
            if (this.V2 != 0 && i3 == 0 && this.a3 == 0) {
                String M02 = ag6.M0(2131743511, null);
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
                String M03 = ag6.M0(2131754157, null);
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
                b8Var4.setVisibility(8);
                this.o1.setVisibility(8);
            }
        }
        s7 s7Var4 = this.m1;
        if (s7Var4 != null && this.p1 != null) {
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
                s7Var4.setVisibility(8);
                this.p1.setVisibility(8);
            }
        }
        b8 b8Var5 = this.v1;
        if (b8Var5 != null) {
            if (i7 != 0) {
                b8Var5.setVisibility(8);
            } else {
                b8Var5.setVisibility(0);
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
            b8 b8Var6 = this.r1;
            if (!z4) {
                z2 = false;
                b8Var6.setVisibility(0);
                if (this.q1 != null) {
                    if (this.Y2 != 1) {
                        if (this.A0 != null && p3(z2) > 0.5f && (e = (fl3Var = this.A0).e()) != null && e.a == fl3Var.M) {
                            int i13 = gk4.s1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().I0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                qg7 qg7Var = (qg7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!gk4.y0(this, qg7Var, arrayList6, true, true).isEmpty() && !qg7Var.d()) {
                                    arrayList4.add(qg7Var);
                                }
                                i14++;
                                arrayList3 = arrayList6;
                            }
                        }
                        this.q1.setVisibility(8);
                    }
                    this.q1.setVisibility(0);
                }
                s7Var = this.n1;
                if (s7Var != null) {
                    r5 = 0;
                } else if (this.S2 != 0) {
                    s7Var.setIcon(R.drawable.msg_unmute);
                    r5 = 0;
                    this.n1.setContentDescription(ag6.M0(2131752122, null));
                } else {
                    r5 = 0;
                    s7Var.setIcon(R.drawable.msg_mute);
                    this.n1.setContentDescription(ag6.M0(2131752132, null));
                }
                b8Var = this.u1;
                if (b8Var != 0) {
                    if (this.P2 != 0) {
                        b8Var.j(ag6.M0(2131748424, r5), R.drawable.msg_markread, r5);
                        this.u1.setVisibility(0);
                    } else if (this.W2 == 0 && i3 == 0) {
                        b8Var.j(ag6.M0(2131748423, r5), R.drawable.msg_markunread, r5);
                        this.u1.setVisibility(0);
                    } else {
                        b8Var.setVisibility(8);
                    }
                }
                s7Var2 = this.m1;
                if (s7Var2 != null || this.p1 == null) {
                }
                if (this.Q2 != 0) {
                    s7Var2.setIcon(R.drawable.msg_pin);
                    this.m1.setContentDescription(ag6.M0(2131746911, null));
                    this.p1.setText(ag6.M0(2131751410, null));
                    return;
                } else {
                    s7Var2.setIcon(R.drawable.msg_unpin);
                    this.m1.setContentDescription(ag6.M0(2131743441, null));
                    this.p1.setText(ag6.M0(2131751409, null));
                    return;
                }
            }
            b8Var6.setVisibility(8);
        }
        z2 = false;
        if (this.q1 != null) {
        }
        s7Var = this.n1;
        if (s7Var != null) {
        }
        b8Var = this.u1;
        if (b8Var != 0) {
        }
        s7Var2 = this.m1;
        if (s7Var2 != null) {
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
        ok5 ok5Var = this.q0;
        if (ok5Var != null) {
            ok5Var.f(true);
        }
        ok5 ok5Var2 = this.r0;
        if (ok5Var2 != null) {
            ok5Var2.f(true);
        }
        u31.e();
        return presentFragment;
    }

    public final int q3() {
        if (!this.L) {
            return pl.M(48.0f);
        }
        return pl.M(48.0f) + pl.M(81.0f);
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
        getConnectionsManager().sendRequest(updatebirthday, new do0((Object) this, (Object) Y1, (Object) tL_birthday2, (byte) 21), 1024);
        kh7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0a45  */
    /* JADX WARN: Removed duplicated region for block: B:354:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25, types: [hvb, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q5() {
        boolean z;
        boolean z2;
        m9 m9Var;
        jk3 jk3Var;
        cz4 cz4Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z3;
        boolean z4;
        jk3 jk3Var2;
        long j;
        mk0 b;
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
                ((u89) ((pc0) qm3Var.h.getImageReceiver().n0).K).N(null);
            } catch (Exception unused) {
            }
            qm3 qm3Var2 = this.O1;
            qm3Var2.setCompact(false);
            qm3Var2.a(nic.t0, null);
            bf0 bf0Var = qm3Var2.h;
            bf0Var.setVisibility(8);
            bf0Var.b();
        }
        byte b2 = 2;
        long j4 = 0;
        final byte b3 = 1;
        if (!isInPreviewMode()) {
            byte b4 = 12;
            if (getMessagesController().x2()) {
                this.O1.setOnClickListener(new vi3(this, b4));
                this.O1.c(ag6.M0(2131754696, null), ag6.M0(2131754697, null), false, true);
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3.contains("SETUP_PASSKEY")) {
                this.O1.setOnClickListener(new vi3(this, (byte) 19));
                this.O1.b(ux3.p(ag6.M0(2131747304, null), this.O1.c, new aj3(this, b4)), ag6.M0(2131747305, null));
                this.O1.setOnCloseListener(new vi3(this, (byte) 25));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3.contains("PREMIUM_GRACE")) {
                this.O1.setOnClickListener(new vi3(this, (byte) 26));
                this.O1.b(ux3.p(ag6.M0(2131749288, null), this.O1.c, new aj3(this, b4)), ag6.M0(2131749292, null));
                this.O1.setOnCloseListener(new vi3(this, (byte) 27));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().z3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().z3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                e97.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable C5 = e97.C5(ux3.m(spannableStringBuilder, this.O1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.O1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                e97.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.O1.b(C5, e97.C5(ux3.m(spannableStringBuilder2, this.O1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.O1.d.getPaint().getFontMetricsInt(), false));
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
                                l11.u(rl3Var.getParentActivity(), tL_pendingSuggestion2.url);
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
                                l11.u(rl3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                rl3Var.l4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.Y2 == 0 && this.a3 == 0 && kh7.s1(this.currentAccount).x3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    o4b v = o4b.v(this.currentAccount, false);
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
                            o4b v2 = o4b.v(this.currentAccount, false);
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
                                            sb2.append(bjc.r(X1));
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
                                    new h6b(rl3Var.getParentActivity(), rl3Var.getResourceProvider(), j2, 2, sb3, new pi3(rl3Var, (byte) 21), j3).show();
                                }
                            });
                            qm3 qm3Var4 = this.O1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            Object[] objArr2 = new Object[1];
                            objArr2[z7 ? 1 : 0] = sb3;
                            qm3Var4.b(t6b.b1(z7, ag6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', objArr2), 0.72f, null), ag6.M0(2131744587, null));
                            this.O1.setOnCloseListener(new vi3(this, (byte) 13));
                        }
                        if (this.Y2 != 0 && this.a3 == j && !getMessagesController().O3() && (b = ok0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().y3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            mk0 b6 = ok0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b6.c;
                            this.O1.setOnClickListener(new ig3(this, b6, (byte) 6));
                            this.O1.a(this.currentAccount, arrayList3);
                            qm3 qm3Var5 = this.O1;
                            if (arrayList3.size() == 1) {
                                r7 = 0;
                                G = ag6.a0(null, null, 2131753691, bjc.l((TLRPC.User) arrayList3.get(0)));
                            } else {
                                r7 = 0;
                                G = ag6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]);
                            }
                            qm3Var5.b(ux3.p(pl.P2(G, lvb.I6, 2, r7, r7), this.O1.c, new aj3(this, b4)), ag6.a0(null, null, arrayList3.size() == 1 ? 2131753692 : 2131753695, new Object[0]));
                            this.O1.setOnCloseListener(new vi3(this, (byte) 14));
                            o4b.v(this.currentAccount, false).U();
                        } else if (this.Y2 != 0 && this.a3 == j && kh7.s1(this.currentAccount).x3.contains("BIRTHDAY_SETUP") && getMessagesController().Y1(getUserConfig().e()) != null && getMessagesController().Y1(getUserConfig().e()).birthday == null) {
                            ix2.r(this.currentAccount).D(false);
                            this.O1.setOnClickListener(new vi3(this, (byte) 15));
                            this.O1.b(ux3.p(ag6.M0(2131753697, null), this.O1.c, new aj3(this, b4)), ag6.a0(null, null, 2131753698, new Object[0]));
                            this.O1.setOnCloseListener(new vi3(this, (byte) 16));
                        } else if (!((kh7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? kh7.s1(this.currentAccount).x3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.O1.setOnClickListener(new w10((byte) 3));
                            this.O1.b(ux3.m(pl.P2(ag6.M0(2131749454, null), lvb.I6, 2, null, null), null, false, null, 0), ag6.a0(null, null, 2131753316, new Object[0]));
                            this.O1.setOnCloseListener(new vi3(this, (byte) 17));
                        } else if (!kh7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j && kh7.s1(this.currentAccount).x3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && sw6.d0(this.currentAccount).i0(false) != null) {
                            this.O1.setOnClickListener(new vi3(this, (byte) 18));
                            this.O1.b(pl.P2(ag6.a0(null, null, 2131745735, sw6.d0(this.currentAccount).i0(false)), lvb.I6, 2, null, null), ag6.M0(2131745736, null));
                        } else if (kh7.s1(this.currentAccount).N3() || this.Y2 != 0 || this.a3 != j || ((!(kh7.s1(this.currentAccount).x3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!kh7.s1(this.currentAccount).x3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!nic.h(this.currentAccount).p() ? sw6.d0(this.currentAccount).i0(false) == null : e21.b() || sw6.d0(this.currentAccount).i0(true) == null))) {
                            if (this.Q1 != null && this.R1 != null) {
                                if (r0.longValue() / this.R1.longValue() < 0.3f) {
                                    kh7.e1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > kh7.e1().getLong("cache_hint_showafter", j)) {
                                    this.O1.setOnClickListener(new vi3(this, (byte) 22));
                                    this.O1.b(pl.P2(ag6.a0(null, null, 2131752005, pl.j0(this.Q1.longValue(), false, false)), lvb.I6, 2, null, null), ag6.M0(2131752006, null));
                                }
                            }
                            if (this.Y2 == 0 && this.a3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && kh7.s1(this.currentAccount).x3.contains("USERPIC_SETUP"))) {
                                this.O1.setOnClickListener(new vi3(this, (byte) 23));
                                this.O1.h.setVisibility(0);
                                pc0 pc0Var = new pc0((hvb) null);
                                pc0Var.setBounds(0, 0, pl.M(36.0f), pl.M(36.0f));
                                long e = getUserConfig().e();
                                pc0Var.A = true;
                                pc0Var.b = true;
                                pc0Var.c = false;
                                int i4 = lvb.p8[pc0.d(e)];
                                hvb hvbVar = pc0Var.z;
                                pc0Var.d = lvb.v0(i4, hvbVar);
                                pc0Var.e = lvb.v0(lvb.q8[pc0.d(e)], hvbVar);
                                pc0Var.n = (byte) 0;
                                pc0Var.m = false;
                                pc0.a("", "", "", pc0Var.q);
                                pc0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.O1.h.setImageDrawable(pc0Var);
                                this.O1.b(ux3.p(ag6.M0(2131749047, null), this.O1.c, new aj3(this, b4)), ag6.M0(2131749046, null));
                                this.O1.setOnCloseListener(new vi3(this, (byte) 24));
                            } else {
                                if (this.Y2 == 0 && this.a3 == 0 && org.telegram.messenger.a.a != null) {
                                    for (String str : kh7.s1(this.currentAccount).x3) {
                                        org.telegram.messenger.a.a.getClass();
                                    }
                                }
                                z5 = false;
                            }
                        } else {
                            this.C3 = kh7.s1(this.currentAccount).x3.contains("PREMIUM_UPGRADE");
                            this.O1.setOnClickListener(new vi3(this, (byte) 21));
                            this.O1.b(pl.P2(ag6.a0(null, null, this.C3 ? 2131745606 : 2131743402, sw6.d0(this.currentAccount).i0(false)), lvb.I6, 2, null, null), ag6.M0(this.C3 ? 2131743405 : 2131745607, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
                        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tL_getStarsSubscriptions.missing_balance = true;
                        tL_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tL_getStarsSubscriptions, new r3b(v, b2));
                    }
                }
                j = 0;
                if (this.Y2 != 0) {
                }
                if (this.Y2 != 0) {
                }
                if (!((kh7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? kh7.s1(this.currentAccount).x3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z5 = true;
        }
        jk3 jk3Var3 = this.H3;
        dn0 dn0Var = this.b;
        if ((jk3Var3 != null && jk3Var3.c()) || dn0Var.f) {
            z5 = false;
        }
        this.L1.j(this.O1, z5, true);
        L2(true);
        if (this.fragmentView != null && this.L1 != null) {
            boolean z8 = !isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0 && !getMessagesController().R1().b.isEmpty() && ((jk3Var2 = this.H3) == null || !jk3Var2.c()) && !dn0Var.f;
            if (z8) {
                if (this.P1 == null) {
                    mgc mgcVar = new mgc(getParentActivity());
                    this.P1 = mgcVar;
                    this.L1.addView(mgcVar);
                }
                mgc mgcVar2 = this.P1;
                int i5 = this.currentAccount;
                TextView textView = mgcVar2.c;
                TextView textView2 = mgcVar2.b;
                ArrayList arrayList4 = kh7.s1(i5).R1().b;
                lgc lgcVar = mgcVar2.d;
                lgcVar.setText(ag6.M0(2131743506, null));
                lgcVar.a(false, false);
                lgc lgcVar2 = mgcVar2.e;
                lgcVar2.setText(ag6.M0(2131743496, null));
                lgcVar2.a(false, false);
                if (arrayList4 != null) {
                    if (arrayList4.size() == 1) {
                        jgc jgcVar = (jgc) arrayList4.get(0);
                        boolean z9 = jgcVar.a;
                        String str2 = jgcVar.f;
                        textView2.setText(ag6.M0(z9 ? 2131743486 : 2131743487, null));
                        String valueOf = String.valueOf(jgcVar.e);
                        if (!TextUtils.isEmpty(str2) && !valueOf.isEmpty()) {
                            valueOf = valueOf.concat(", ");
                        }
                        String i6 = a10.i(valueOf, str2);
                        if (jgcVar.a) {
                            textView.setText(ag6.a0(null, null, 2131743488, "@" + uh3.s(jgcVar.c), i6));
                            z4 = true;
                        } else {
                            textView.setText(ag6.a0(null, null, 2131743489, i6));
                            z4 = false;
                        }
                        z3 = z4;
                        lgcVar.setOnClickListener(new xm1(this, z3, i5, arrayList4));
                        lgcVar2.setOnClickListener(new ie((Object) mgcVar2, i5, (Object) arrayList4, (byte) 20));
                    } else if (arrayList4.size() > 1) {
                        textView2.setText(ag6.M0(2131743487, null));
                        String str3 = ((jgc) arrayList4.get(0)).f;
                        int i7 = 1;
                        while (true) {
                            if (i7 >= arrayList4.size()) {
                                break;
                            }
                            if (!TextUtils.equals(str3, ((jgc) arrayList4.get(i7)).f)) {
                                str3 = null;
                                break;
                            }
                            i7++;
                        }
                        if (str3 == null) {
                            textView.setText(ag6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                        } else {
                            textView.setText(ag6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str3));
                        }
                    }
                }
                z3 = false;
                lgcVar.setOnClickListener(new xm1(this, z3, i5, arrayList4));
                lgcVar2.setOnClickListener(new ie((Object) mgcVar2, i5, (Object) arrayList4, (byte) 20));
            }
            mgc mgcVar3 = this.P1;
            if (mgcVar3 != null) {
                this.L1.j(mgcVar3, z8, true);
            }
        }
        if (this.fragmentView == null || this.L1 == null) {
            return;
        }
        if (!isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0) {
            gz4 giftAuctionsController = getGiftAuctionsController();
            if (!giftAuctionsController.d) {
                SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().a4;
                if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                    giftAuctionsController.d = true;
                    TL_payments.TL_getStarGiftActiveAuctions tL_getStarGiftActiveAuctions = new TL_payments.TL_getStarGiftActiveAuctions();
                    ArrayList arrayList5 = new ArrayList();
                    LongSparseArray longSparseArray = giftAuctionsController.b;
                    int size = longSparseArray.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        dz4 dz4Var = (dz4) longSparseArray.valueAt(i8);
                        cz4 cz4Var2 = dz4Var.b;
                        if (cz4Var2 != null && !cz4Var2.f() && (tL_starGiftAuctionState = (cz4Var = dz4Var.b).f) != null && (i = cz4Var.e.bid_date) > 0) {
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
                        j9 = sw6.r(sw6.r(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                    }
                    tL_getStarGiftActiveAuctions.hash = j9;
                    z = false;
                    giftAuctionsController.getConnectionsManager().sendRequestTyped(tL_getStarGiftActiveAuctions, new qc(0 == true ? 1 : 0), new ix4((Object) giftAuctionsController, (byte) 1));
                    if (!giftAuctionsController.c.isEmpty() && (((jk3Var = this.H3) == null || !jk3Var.c()) && !dn0Var.f)) {
                        z2 = true;
                        if (z2 && this.N1 == null) {
                            m9 m9Var2 = new m9(getParentActivity(), this.currentAccount);
                            this.N1 = m9Var2;
                            this.L1.addView(m9Var2);
                        }
                        m9Var = this.N1;
                        if (m9Var != null) {
                            this.L1.j(m9Var, z2, true);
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
                    m9 m9Var22 = new m9(getParentActivity(), this.currentAccount);
                    this.N1 = m9Var22;
                    this.L1.addView(m9Var22);
                }
                m9Var = this.N1;
                if (m9Var != null) {
                }
            }
        } else {
            z = false;
        }
        z2 = z;
        if (z2) {
        }
        m9Var = this.N1;
        if (m9Var != null) {
        }
    }

    public final int r3() {
        if (this.L) {
            return pl.M(81.0f);
        }
        return 0;
    }

    public final void r4() {
        kh7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
        u31 K = c41.b0(this).K(R.raw.chats_infotip, ag6.M0(2131753699, null), ag6.M0(2131745167, null), new pi3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void r5() {
        y2a y2aVar;
        nl3 nl3Var;
        try {
            zj3 zj3Var = this.D1;
            if (zj3Var != null && zj3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(lvb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(lvb.y8));
            }
            fl3 fl3Var = this.A0;
            int i = 0;
            if (fl3Var != null && (fl3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                ((GradientDrawable) this.A0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.C() ? lvb.xi : lvb.K8));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(lvb.Q8), false);
                    this.actionBar.P(getThemedColor(lvb.R8), true);
                }
                if (this.actionBar.C()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(lvb.d6));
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
                        nl3Var.setGlowColor(getThemedColor(lvb.d6));
                    }
                    i++;
                }
            }
            yk3 yk3Var = this.D0;
            if (yk3Var != null && (y2aVar = yk3Var.b0) != null) {
                y2aVar.setGlowColor(getThemedColor(lvb.d6));
            }
            bk3 bk3Var = this.E1;
            if (bk3Var != null) {
                bk3Var.setScrimViewBackgroundColor(getThemedColor(lvb.d6));
            }
            ok5 ok5Var = this.q0;
            if (ok5Var != null) {
                ok5Var.i(getThemedColor(lvb.wj));
            }
            ok5 ok5Var2 = this.r0;
            if (ok5Var2 != null) {
                ok5Var2.i(getThemedColor(lvb.wj));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final qg7 s3(ql3 ql3Var) {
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
        kh7.s1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        q5();
        u31 G = c41.b0(this).G(R.raw.gift, 4, ag6.M0(2131753315, null));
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
        qg7 qg7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.A0 == null || this.inPreviewMode || this.s3) {
            return;
        }
        jk3 jk3Var = this.H3;
        if (jk3Var == null || !jk3Var.c()) {
            ny5 ny5Var = this.M0;
            String str = null;
            if (ny5Var != null) {
                ny5Var.v();
                this.M0 = null;
            }
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            dn0 dn0Var = this.r;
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
                            dn0Var.a(false, z7);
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
                        dn0Var.a(this.x, z9);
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
                    if (((qg7) T0.get(i2)).d()) {
                        this.A0.b(i2, 0, ag6.M0(2131750764, str), null, false, true, ((qg7) T0.get(i2)).p);
                        z5 = z6;
                    } else {
                        qg7 qg7Var2 = (qg7) T0.get(i2);
                        z5 = z6;
                        this.A0.b(i2, qg7Var2.o, qg7Var2.b, qg7Var2.c, qg7Var2.n, false, ((qg7) T0.get(i2)).p);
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
                        if (((gj4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((gj4) arrayList.get(i4)).f;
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
                        fl3Var5.i((gj4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            p5(r5);
            int i5 = this.f0[r5].s;
            if ((i5 == 7 || i5 == 8) && (qg7Var = getMessagesController().N[i5 - 7]) != null) {
                for (int i6 = 0; i6 < T0.size(); i6++) {
                    qg7 qg7Var3 = (qg7) T0.get(i6);
                    if (qg7Var3 == null || qg7Var3.a != qg7Var.a) {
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
        cm cmVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (lk3Var = this.N0) != null && (lk3Var.getContentView() instanceof g8a)) {
            gta titleTextView = this.actionBar.getTitleTextView();
            g8a g8aVar = (g8a) this.N0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                cmVar = this.F3;
            }
            cmVar = null;
            g8aVar.y(cmVar, titleTextView);
        }
        gk3 gk3Var = this.F0;
        if (gk3Var != null) {
            vn vnVar = gk3Var.U;
            gk3Var.V.a(i == 2131751762 ? pl.G2(ag6.M0(2131743707, null), true, pl.M(2.6666667f), pl.M(2.0f)) : null, true);
            if (str != null) {
                gk3Var.h0 = true;
                if (gk3Var.i0 != i) {
                    gk3Var.i0 = i;
                    vnVar.c(ag6.M0(i, str), !ag6.a0, true);
                }
            } else {
                gk3Var.h0 = false;
                gk3Var.i0 = 0;
                vnVar.c(gk3Var.g0, !ag6.a0, true);
            }
            gk3Var.a.a(gk3Var.h0, true);
            gk3Var.M0.F(vnVar);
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
        kh7.s1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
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
        lqc lqcVar;
        if (!this.s3 || this.n2 || (yk3Var = this.D0) == null) {
            return;
        }
        ArrayList<vk4> currentSearchFilters = yk3Var.getCurrentSearchFilters();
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
                this.c0.J1(arrayList, arrayList2, z2);
                z4 = true;
                if (!z4) {
                    this.c0.J1(null, null, false);
                }
                if (!z3) {
                    this.c0.getAdapter().f();
                }
                lqcVar = this.b0;
                if (lqcVar != null) {
                    lqcVar.b(z4, true);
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
        lqcVar = this.b0;
        if (lqcVar != null) {
        }
        this.c0.setEnabled(z4);
        this.s.a(z4, true);
    }

    public final float u3() {
        return -pl.W1(this.b.e, pl.M(4.0f), pl.M(48.0f));
    }

    public final /* synthetic */ void u4() {
        kh7.s1(this.currentAccount).w4(0L, this.C3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        q5();
    }

    public final void u5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        at4 at4Var = this.u0;
        if (at4Var != null) {
            at4Var.setTranslationY(f);
        }
        at4 at4Var2 = this.v0;
        if (at4Var2 != null) {
            at4Var2.setTranslationY(f - pl.M(52.0f));
            ok5 ok5Var = this.q0;
            if (ok5Var != null) {
                ok5Var.setTranslationY(f - pl.M(52.0f));
            }
        }
    }

    @Override // pn6
    public final void v() {
        R4(true, true);
    }

    public final mdb v3() {
        return getMessagesController().O1();
    }

    public final /* synthetic */ void v4() {
        kh7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
        q5();
    }

    public final void v5(boolean z) {
        boolean z2 = this.n2;
        boolean z3 = (!z2 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && (!this.l2 || z2) && !this.a4;
        at4 at4Var = this.u0;
        if (at4Var != null) {
            at4Var.e(z3, z);
        }
        at4 at4Var2 = this.v0;
        if (at4Var2 != null) {
            at4Var2.e(z3, z);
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
        pl.r(aj3Var);
        pl.f3(aj3Var, 500L);
        ql3[] ql3VarArr = this.f0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        nl3 nl3Var = (ql3VarArr == null || (ql3Var = ql3VarArr[0]) == null) ? null : ql3Var.a;
        if (pl.Q1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).r0;
        }
        ofa ofaVar = this.P3;
        if (nl3Var != null && !this.s3 && nl3Var.getScrollState() == 0) {
            ap3 ap3Var = gd4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof qn6) && ((qn6) eVar).c0() == this) {
                        e = gd4.e(eVar) && !gd4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = nl3Var.getPaddingTop() + this.O;
                            float height = nl3Var.getHeight() - nl3Var.getPaddingBottom();
                            i = 0;
                            while (i < nl3Var.getChildCount()) {
                                View childAt = nl3Var.getChildAt(i);
                                if ((childAt instanceof mh3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((mh3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (ne2.V(getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().U.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    e97 e97Var = (e97) obj;
                                                    if (e97Var.f1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, e97Var.f1());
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
                            Object obj2 = ofaVar.a;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) ofaVar.d).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    ofaVar.k(jArr3, uptimeMillis);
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
                            ofaVar.A();
                            ofaVar.d = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = gd4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = nl3Var.getPaddingTop() + this.O;
                float height2 = nl3Var.getHeight() - nl3Var.getPaddingBottom();
                i = 0;
                while (i < nl3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = ofaVar.a;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                ofaVar.A();
                ofaVar.d = linkedHashMap2;
                return;
            }
        }
        ofaVar.A();
    }

    public final void w5(boolean z, boolean z2) {
        boolean z3;
        if (this.o0 != null) {
            s7 s7Var = this.n0;
            if (s7Var == null || s7Var.getVisibility() != 0) {
                int i = 0;
                while (true) {
                    if (i >= getDownloadController().H.size()) {
                        z3 = false;
                        break;
                    } else {
                        if (getFileLoader().U(((e97) getDownloadController().H.get(i)).T0())) {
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
                this.p0.setSubtext(ag6.M0(z4 ? z5 ? 2131748351 : 2131748350 : 2131748349, null));
                this.o0.b(z4, z5, z);
            }
        }
    }

    public final qg7 x3() {
        ql3[] ql3VarArr = this.f0;
        if (ql3VarArr != null && ql3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (qg7) T0.get(i);
            }
        }
        return null;
    }

    public final void x5() {
        if (!this.u3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.Y2 == 0 && this.a3 == 0) ? lvb.v8 : lvb.O8);
        a aVar = this.actionBar;
        int i = lvb.y8;
        aVar.L(mo2.f(this.z1, themedColor, getThemedColor(i)), false);
        this.actionBar.L(mo2.f(this.z1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(mo2.f(this.z1, getThemedColor((this.Y2 == 0 && this.a3 == 0) ? lvb.t8 : lvb.N8), getThemedColor(lvb.z8)), false);
    }

    public final boolean y3() {
        if (this.n2 || this.T0 != 0 || this.a3 != 0 || this.Y2 != 0) {
            return false;
        }
        kh7 messagesController = getMessagesController();
        messagesController.getClass();
        return tla.l1 && messagesController.T.f(2305843009213693953L) != null;
    }

    public final void y4(long j) {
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
                y4(((TLRPC.Dialog) obj).id);
            }
            return;
        }
        int i2 = -1;
        if ((!this.actionBar.C() || this.actionBar.D(null)) && H4(this.f0[0], dialog)) {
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
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            kh7 messagesController = getMessagesController();
            ak7 messagesStorage = messagesController.getMessagesStorage();
            pe7 pe7Var = new pe7(messagesController, j2);
            vq3 vq3Var = messagesStorage.a;
            kg2 kg2Var = new kg2((Object) messagesStorage, j2, (Object) pe7Var, (byte) 5);
            j2 = j2;
            vq3Var.b(kg2Var);
        }
        getMessagesController().w3(j2, 0L);
        kh7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void y5() {
        nla nlaVar;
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
            String M0 = ag6.M0((this.T0 == 3 && this.h2 == null) ? 2131750527 : 2131745341, null);
            boolean z = this.W3;
            boolean isEmpty = arrayList.isEmpty();
            a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.R(M0, true, 350L, j63.h);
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
                if (!this.c4 && (nlaVar = this.I2) != null) {
                    this.c4 = true;
                    String M02 = ag6.M0(2131745101, null);
                    nlaVar.j();
                    nlaVar.G = M02;
                    ((gta) nlaVar.a[0].f).l(M02, false);
                    ax9 ax9Var = new ax9(nlaVar, (byte) 29);
                    nlaVar.H = ax9Var;
                    pl.f3(ax9Var, 1000L);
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
                    M1 = uh3.j(getMessagesController().P2(longValue));
                }
                j += M1;
            }
            this.E1.i(i, j, true);
            this.D1.H2();
            boolean z2 = this.W3;
            boolean isEmpty2 = arrayList.isEmpty();
            a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(ag6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.R(ag6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, j63.h);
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
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.H.bot_participant) == null || !bool2.booleanValue() || getMessagesController().z2(chat, user) || ne2.b(chat)))) {
                Boolean bool3 = this.H.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.H.forum;
                if ((bool4 == null || bool4.booleanValue() == ne2.c0(chat)) && ((this.H.user_admin_rights == null || getMessagesController().C3(chat, getUserConfig().f(), this.H.user_admin_rights)) && (this.H.bot_admin_rights == null || getMessagesController().C3(chat, user, this.H.bot_admin_rights) || ne2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void z5() {
        nla nlaVar = this.I2;
        if (nlaVar != null) {
            int i = this.currentAccount;
            nlaVar.h(i);
            nlaVar.d = nic.h(k5.a(i).a).e();
            ArrayList arrayList = nlaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            ey3 ey3Var = nlaVar.a[0];
            if (nlaVar.b == 1) {
                ((gta) ey3Var.e).l(nlaVar.c(ey3Var), false);
            }
        }
    }

    @Override // pn6
    public final void G() {
    }
}
