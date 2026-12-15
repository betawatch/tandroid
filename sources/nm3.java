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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class nm3 extends e implements kv7, zo4, nb4, vp6 {
    public static boolean F4;
    public static final boolean[] G4 = new boolean[4];
    public static final ti3 H4 = new ti3((byte) 1);
    public static float I4;
    public bm3 A0;
    public ac2 A1;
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
    public ul3 D0;
    public vk3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public fsa E0;
    public xk3 E1;
    public hm3 E2;
    public Drawable E3;
    public int E4;
    public boolean F;
    public cl3 F0;
    public t7 F1;
    public ArrayList F2;
    public om F3;
    public boolean G;
    public om3 G0;
    public final TextPaint G1;
    public String G2;
    public yn G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public tk3 H1;
    public CharSequence H2;
    public fl3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public yna I2;
    public final uk3 I3;
    public ValueAnimator J;
    public float J0;
    public tk3 J1;
    public uj3 J2;
    public final uk3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public t64 K3;
    public boolean L;
    public wb L0;
    public qm3 L1;
    public boolean L2;
    public f9d L3;
    public boolean M;
    public q06 M0;
    public pm3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public hl3 N0;
    public o9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public mn3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public vic P1;
    public int P2;
    public final wha P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final xj3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public vq2 S1;
    public int S2;
    public boolean S3;
    public e41 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final xj3 T3;
    public float U;
    public int U0;
    public boolean U1;
    public int U2;
    public int U3;
    public boolean V;
    public int V0;
    public de V1;
    public int V2;
    public AnimatorSet V3;
    public boolean W;
    public boolean W0;
    public boolean W1;
    public int W2;
    public boolean W3;
    public boolean X;
    public a38 X0;
    public boolean X1;
    public boolean X2;
    public yb3 X3;
    public am3 Y;
    public ji3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public l5a Z;
    public ji3 Z0;
    public TLObject Z1;
    public nm3 Z2;
    public ArrayList Z3;
    public final byte a;
    public y4a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final on0 b;
    public usc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final on0 c;
    public pl4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final on0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public mf0 d3;
    public float d4;
    public final on0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public ad0 e3;
    public boolean e4;
    public final on0 f;
    public mm3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public t7 g0;
    public pe0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final on0 h;
    public t7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public gu5 h4;
    public lt3 i0;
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
    public e69 o0;
    public t7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public c8 p0;
    public c8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public sm5 q0;
    public c8 q1;
    public String q2;
    public e41 q3;
    public int q4;
    public final on0 r;
    public sm5 r0;
    public c8 r1;
    public final vl7 r2;
    public final qo r3;
    public final qt3 r4;
    public final on0 s;
    public boolean s0;
    public c8 s1;
    public boolean s2;
    public boolean s3;
    public final k55 s4;
    public boolean t0;
    public c8 t1;
    public boolean t2;
    public boolean t3;
    public final k55 t4;
    public tt4 u0;
    public c8 u1;
    public boolean u2;
    public boolean u3;
    public final g55 u4;
    public tt4 v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final tm0 v4;
    public final mdd w;
    public o61 w0;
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
    public fk3 z4;

    public nm3(Bundle bundle) {
        super(bundle);
        tm0 tm0Var;
        tm0 tm0Var2;
        tm0 tm0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        f73 f73Var = f73.h;
        this.b = new on0(1, this, f73Var, 350L, false);
        this.c = new on0(2, this, f73Var, 350L, false);
        this.d = new on0(3, this, f73Var, 350L, false);
        this.e = new on0(4, this, f73Var, 350L, false);
        this.f = new on0(5, this, f73Var, 350L, false);
        this.h = new on0(6, this, f73Var, 350L, false);
        this.n = new on0(7, this, f73Var, 350L, false);
        this.r = new on0(8, this, f73Var, 350L, false);
        this.s = new on0(9, this, f73Var, 350L, false);
        this.w = new mdd(new xj3(this, (byte) 7));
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
        this.r2 = new vl7();
        this.K2 = new ArrayList();
        this.L2 = true;
        this.r3 = new qo((int[]) null);
        this.I3 = new uk3(this, (byte) 0);
        this.J3 = new uk3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = be4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.P3 = new wha(new tu3((byte) 23), (HashSet) hashMap.get(Integer.valueOf(i2)), new te(i2, (byte) 5));
        this.Q3 = new xj3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new xj3(this, (byte) 9);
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
        g55 d = this.glassEngine.d(new sj3(this, (byte) 10));
        this.u4 = d;
        if (i >= 31) {
            qt3 qt3Var = new qt3(false);
            this.r4 = qt3Var;
            k55 k55Var = new k55(d);
            this.t4 = k55Var;
            k55Var.f = d;
            k55Var.d = qt3Var;
            k55Var.e = -2;
            k55 k55Var2 = new k55(null);
            this.s4 = k55Var2;
            k55Var2.f = d;
            k55Var2.d = qt3Var;
            k55Var2.e = -3;
            tm0Var2 = new tm0(k55Var, k55Var, k55Var);
            this.x4 = tm0Var2;
            tm0Var2.k = true;
            int M = we6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
            tm0Var2.d = M;
            tm0Var2.e = M;
            tm0Var = new tm0(k55Var2, k55Var2, k55Var2);
            this.v4 = tm0Var;
            tm0Var.k = true;
            int M2 = bm.M(48.0f);
            tm0Var.d = M2;
            tm0Var.e = M2;
            tm0Var3 = new tm0(k55Var2, k55Var2, k55Var2);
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
        j45 j45Var = this.glassEngine;
        tm0Var2.j = j45Var;
        tm0Var.j = j45Var;
        tm0Var3.j = j45Var;
        tm0Var4.j = j45Var;
    }

    public static void C3(gw1 gw1Var, xa7 xa7Var) {
        if (xa7Var == null || !xa7Var.s2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(xa7Var.z) ? xa7Var.z : xa7Var.v;
            CharSequence y1 = bm.y1(charSequence, xa7Var.a2, null);
            if (y1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) y1;
                cs4[] cs4VarArr = (cs4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cs4.class);
                if (cs4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(cs4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(cs4VarArr[0]);
                    for (int i = 1; i < cs4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(cs4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(cs4VarArr[i]);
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
                    gw1Var.Jb(xa7Var.M1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public static ji3 n3(mm3 mm3Var) {
        jm3 jm3Var = mm3Var.a;
        for (int i = 0; i < jm3Var.getChildCount(); i++) {
            View childAt = jm3Var.getChildAt(i);
            if (childAt instanceof ji3) {
                ji3 ji3Var = (ji3) childAt;
                if (ji3Var.W()) {
                    return ji3Var;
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
        ij7 s1 = ij7.s1(i);
        byte b = 3;
        byte b2 = 1;
        if (s1.m2 == 0 && !s1.getUserConfig().T) {
            SharedPreferences sharedPreferences = ij7.s1(s1.currentAccount).Z3;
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
                s1.getConnectionsManager().sendRequest(getnotifysettings, new me7(s1, i2, b2));
            }
            s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new td7(s1, (byte) 7));
        }
        if (!s1.getUserConfig().U && !s1.n2) {
            s1.n2 = true;
            s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new td7(s1, (byte) 13));
        }
        s1.d3(0, 0, 100, true, null);
        if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.w3)) {
            TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
            tL_help_getRecentMeUrls.referer = s1.w3;
            s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new td7(s1, (byte) 6));
        }
        s1.o3(0, wkc.h(i).f(), false);
        by2.r(i).f();
        my6.d0(i).w(false);
        bm.g3(new xf3(k5Var, b), 200L);
        Iterator it = s1.B3.iterator();
        while (it.hasNext()) {
            my6.d0(i).e1((String) it.next(), true, true);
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
            if (view instanceof ji3) {
                ((ji3) view).c0(false, true);
            } else if (view instanceof d49) {
                ((d49) view).y(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof ji3) {
            ((ji3) view).c0(true, true);
        } else if (view instanceof d49) {
            ((d49) view).y(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A3(boolean z) {
        boolean z2;
        this.actionBar.B();
        this.K2.clear();
        pe0 pe0Var = this.g1;
        if (pe0Var != null) {
            pe0Var.c(true, 0.0f);
        }
        bm3 bm3Var = this.A0;
        if (bm3Var != null) {
            bm3Var.c(vxb.E8, vxb.C8, vxb.D8, vxb.F8, vxb.X5);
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
            mm3[] mm3VarArr = this.f0;
            if (i >= mm3VarArr.length) {
                break;
            }
            mm3 mm3Var = mm3VarArr[i];
            if (mm3Var != null) {
                mm3Var.a.O0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, bm.M((this.L ? 81 : 0) + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new bk3(this, max, (byte) 1));
        this.x3.addListener(new ol3(this, max, b));
        this.x3.setInterpolator(f73.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                ni7 ni7Var = (ni7) arrayList.get(i2);
                kj4.A0(ni7Var, ni7Var.g, ni7Var.b, ni7Var.c, ni7Var.n, ni7Var.m, ni7Var.h, ni7Var.i, ni7Var.j, false, false, true, true, false, this, null);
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
                mm3[] mm3VarArr2 = this.f0;
                if (i3 >= mm3VarArr2.length) {
                    break;
                }
                mm3VarArr2[i3].d.I = z2;
                i3++;
            }
        }
        int i4 = ij7.w5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        H5(196608 | i5, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (bf2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = bf2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.H.bot_participant) == null || !bool2.booleanValue() || getMessagesController().z2(chat, user) || bf2.b(chat)))) {
                Boolean bool3 = this.H.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.H.forum;
                if ((bool4 == null || bool4.booleanValue() == bf2.c0(chat)) && ((this.H.user_admin_rights == null || getMessagesController().C3(chat, getUserConfig().f(), this.H.user_admin_rights)) && (this.H.bot_admin_rights == null || getMessagesController().C3(chat, user, this.H.bot_admin_rights) || bf2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void A5() {
        yna ynaVar = this.I2;
        if (ynaVar != null) {
            int i = this.currentAccount;
            ynaVar.h(i);
            ynaVar.d = wkc.h(k5.a(i).a).e();
            ArrayList arrayList = ynaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            yy3 yy3Var = ynaVar.a[0];
            if (ynaVar.b == 1) {
                ((sva) yy3Var.e).l(ynaVar.c(yy3Var), false);
            }
        }
    }

    @Override // vp6
    public final k55 B() {
        return this.t4;
    }

    public final void B2(nl4 nl4Var) {
        ul3 ul3Var;
        if (!this.s3 || (ul3Var = this.D0) == null) {
            return;
        }
        ArrayList arrayList = ul3Var.D0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (nl4Var.b((nl4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(nl4Var);
        am3 am3Var = this.Y;
        am3Var.H.add(nl4Var);
        am3Var.K = r1.size() - 1;
        am3Var.f();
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
            sm5 sm5Var = this.q0;
            if (sm5Var != null) {
                sm5Var.f(true);
            }
            sm5 sm5Var2 = this.r0;
            if (sm5Var2 != null) {
                sm5Var2.f(true);
            }
        }
    }

    public final boolean B4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user == null || klc.B(user) || klc.z(user)) {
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
            xa7 xa7Var = (xa7) obj;
            if (xa7Var.F0() != null && xa7Var.F0().size >= 157286400) {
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
            xa7 xa7Var2 = (xa7) obj2;
            if (xa7Var2.F0() != null && xa7Var2.F0().size >= 157286400) {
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
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && xw7.z0(parentActivity)) {
                if (z) {
                    showDialog(new xw7(parentActivity, !n6f.a(), new yj3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    de deVar = dk.v(parentActivity, new lj3(this, b)).a;
                    this.V1 = deVar;
                    showDialog(deVar);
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
        vy0 i = zs8.i(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().M != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, doa.m1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? fi6.M0(2131748400, null) : null, fi6.M0(doa.m1 ? 2131746888 : 2131749045, null)};
        y30 y30Var = new y30(this, b);
        i.L = charSequenceArr;
        i.M = iArr;
        i.K = y30Var;
        showDialog(i);
    }

    public final void C5(TLRPC.User user, boolean z) {
        om omVar;
        cl3 cl3Var = this.F0;
        om omVar2 = null;
        if (cl3Var != null && (omVar = cl3Var.b0) != null && cl3Var.r0 != null) {
            Long i = klc.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                omVar.j(i.longValue(), z);
                omVar.m(z2, z);
            } else {
                if (user != null) {
                    ij7.s1(cl3Var.f);
                    if (ij7.F2(user)) {
                        if (cl3Var.O0 == null) {
                            cl3Var.O0 = cl3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            cl3Var.O0 = new dj3(bm.M(18.0f), bm.M(18.0f), cl3Var.O0);
                        }
                        Drawable drawable = cl3Var.O0;
                        int i2 = vxb.ii;
                        nm3 nm3Var = cl3Var.f0;
                        xyb.x(cl3Var, drawable, i2, nm3Var != null ? nm3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        omVar.g(cl3Var.O0, z);
                        omVar.m(false, z);
                    }
                }
                omVar.g(null, z);
                omVar.m(false, z);
            }
            omVar.k(Integer.valueOf(cl3Var.f(vxb.ii)));
            cl3Var.a0.invalidate();
        }
        if (this.F3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = klc.i(user);
        this.D3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.F3.j(i3.longValue(), z);
            this.F3.m(z3, z);
            if (z3) {
                this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new rj3(this, (byte) 1));
            jaa.s(this.currentAccount);
        } else {
            if (user != null) {
                ij7.s1(this.currentAccount);
                if (ij7.F2(user)) {
                    if (this.M3 == null) {
                        this.M3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.M3 = new sl3(bm.M(18.0f), bm.M(18.0f), this.M3);
                    }
                    Drawable drawable2 = this.M3;
                    int themedColor = getThemedColor(vxb.ii);
                    this.E4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.F3.g(this.M3, z);
                    this.F3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new rj3(this, (byte) 2));
                    jaa.s(this.currentAccount);
                }
            }
            this.F3.g(null, z);
            this.F3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        om omVar3 = this.F3;
        int i4 = vxb.ii;
        omVar3.k(Integer.valueOf(getThemedColor(i4)));
        yn ynVar = this.G3;
        if (ynVar != null) {
            ynVar.setColor(getThemedColor(i4));
        }
        hl3 hl3Var = this.N0;
        if (hl3Var == null || !(hl3Var.getContentView() instanceof jaa)) {
            return;
        }
        sva titleTextView = this.actionBar.getTitleTextView();
        jaa jaaVar = (jaa) this.N0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            om omVar4 = this.F3;
            if (rightDrawable == omVar4) {
                omVar2 = omVar4;
            }
        }
        jaaVar.y(omVar2, titleTextView);
    }

    public final void D2(CharSequence charSequence) {
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                yna ynaVar = new yna(getParentActivity(), getResourceProvider());
                this.I2 = ynaVar;
                byte b = 11;
                ynaVar.setLayoutClickListener(new rj3(this, b));
                this.I2.setOnModeChangeListener(new sj3(this, b));
                vk3 vk3Var = this.D1;
                yna ynaVar2 = this.I2;
                if (ynaVar2 == null) {
                    vk3Var.getClass();
                } else {
                    vk3Var.v2 = ynaVar2;
                    vk3Var.addView(ynaVar2, 0, x2f.e(-1, 48, 51));
                    vk3Var.V3 = false;
                    vk3Var.T();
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
                    yna ynaVar3 = this.I2;
                    ynaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        ynaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        yna ynaVar4 = this.I2;
                        ynaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            ynaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            this.D1.setOverrideHint(fi6.M0(z3() ? 2131754447 : 2131745096, null));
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
        qt3 qt3Var;
        if (Build.VERSION.SDK_INT < 31 || (qt3Var = this.r4) == null) {
            return;
        }
        if (z3e.a(i, 4)) {
            int M = bm.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.m4) - bm.M(8.0f);
            int M2 = measuredHeight - bm.M(56.0f);
            int M3 = bm.M(this.L ? 81.0f : 0.0f) + bm.M(48.0f) + this.actionBar.getMeasuredHeight();
            bm3 bm3Var = this.A0;
            boolean z = false;
            int measuredHeight2 = M3 + ((bm3Var == null || bm3Var.getVisibility() != 0) ? 0 : this.A0.getMeasuredHeight());
            qm3 qm3Var = this.L1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((qm3Var == null || qm3Var.getVisibility() != 0) ? 0 : this.L1.getSumHeightOfAllVisibleChild()) + ((int) this.O);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.B4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), bm.X1(this.b.e, sumHeightOfAllVisibleChild, bm.M(30.0f) + measuredHeight3 + (this.a0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.X;
            RectF rectF = this.C4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, we6.e(262144) ? 0.0f : -bm.M(48.0f));
            } else {
                if (this.D1 != null && this.A1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - F2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, we6.e(262144) ? 0.0f : -bm.M(48.0f));
                }
                qt3Var.g(z ? 2 : 1, this.A4);
            }
            z = true;
            qt3Var.g(z ? 2 : 1, this.A4);
        }
        qt3Var.e(this.z4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
    public final void D4(View view, int i, zf9 zf9Var) {
        zf9 zf9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        xa7 xa7Var;
        long j2;
        long j3;
        z5a z5aVar;
        fl3 fl3Var;
        long j4;
        long j5;
        int i5;
        xa7 xa7Var2;
        long E;
        long j6;
        long j7;
        TLRPC.Chat M0;
        boolean z2;
        boolean z3;
        ul3 ul3Var;
        int i6;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i7;
        if (getParentActivity() != null) {
            boolean z4 = zf9Var instanceof ym3;
            if (z4) {
                ym3 ym3Var = (ym3) zf9Var;
                int i8 = ym3Var.h;
                if (i8 == 7 || i8 == 8) {
                    ni7 ni7Var = getMessagesController().N[i8 == 7 ? (char) 0 : (char) 1];
                    if (ni7Var != null) {
                        i6 = ni7Var.a;
                        J = ym3Var.J(i);
                        if (this.E2 == null && ym3Var.n && zf9Var.d(i) == 21) {
                            this.E2.u(this);
                            return;
                        }
                        if (J instanceof TLRPC.User) {
                            if (J instanceof TLRPC.Chat) {
                                j9 = ((TLRPC.Chat) J).id;
                            } else if (J instanceof TLRPC.Dialog) {
                                TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                                i7 = dialog.folder_id;
                                if (dialog instanceof TLRPC.TL_dialogFolder) {
                                    if (this.actionBar.D(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new nm3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.D(null)) {
                                    i5(j8, view);
                                    return;
                                }
                                zf9Var2 = zf9Var;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                xa7Var = null;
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
                                        showDialog(new meb(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                zf9Var2 = zf9Var;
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
                                    showDialog(new t26(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (bf2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new t26(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i7 = 0;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                xa7Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        zf9Var2 = zf9Var;
                        i7 = 0;
                        i2 = i7;
                        z = false;
                        i3 = 0;
                        xa7Var = null;
                        i4 = i6;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i6 = 0;
                J = ym3Var.J(i);
                if (this.E2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                zf9Var2 = zf9Var;
                i7 = 0;
                i2 = i7;
                z = false;
                i3 = 0;
                xa7Var = null;
                i4 = i6;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                zf9Var2 = zf9Var;
                ul3 ul3Var2 = this.D0;
                if (ul3Var2 == null || zf9Var2 != (z5aVar = ul3Var2.e0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    xa7Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = z5aVar.I(i);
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
                        E = ri3.E(encryptedChat.id);
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = encryptedChat;
                        }
                    } else {
                        if (I instanceof xa7) {
                            xa7Var2 = (xa7) I;
                            long B0 = xa7.B0(xa7Var2.k);
                            int f1 = xa7Var2.f1();
                            j = 0;
                            j5 = bf2.c0(getMessagesController().M0(Long.valueOf(-B0))) ? xa7.c2(xa7Var2.K1, xa7Var2.k, true, false) : 0L;
                            ul3 ul3Var3 = this.D0;
                            if (ul3Var3 != null) {
                                z5a z5aVar2 = ul3Var3.e0;
                                z5aVar2.k0.a(z5aVar2.a0);
                            }
                            i5 = f1;
                            j4 = B0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                ul3 ul3Var4 = this.D0;
                                if (ul3Var4 != null && !ul3Var4.e0.K.isEmpty()) {
                                    this.Y.r.setText(str3);
                                    this.Y.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    bs7 bs7Var = new bs7(this, getParentActivity());
                                    bs7Var.C0(str3, true);
                                    bs7Var.show();
                                }
                            } else if (I instanceof yx2) {
                                yx2 yx2Var = (yx2) I;
                                dk.u(this, yx2Var.i, yx2Var.j, (String) yx2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (fl3Var = this.H3) != null && (fl3Var.getFragment() instanceof s9c)) {
                                j4 = -((s9c) this.H3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                xa7Var2 = null;
                            }
                            i5 = 0;
                            xa7Var2 = null;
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
                        xa7Var = xa7Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    xa7Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    xa7Var = xa7Var2;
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
                                    ul3 ul3Var5 = this.D0;
                                    if (ul3Var5 != null && zf9Var2 == ul3Var5.e0) {
                                        this.actionBar.r(true);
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
                            nm3 nm3Var = new nm3(bundle2);
                            nm3Var.Z2 = this;
                            nm3Var.E2 = this.E2;
                            presentFragment(nm3Var);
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
                        s9c s9cVar = new s9c(bundle3);
                        s9cVar.M0 = this;
                        presentFragment(s9cVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (ri3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (ri3.D(j3)) {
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
                        ul3 ul3Var6 = this.D0;
                        if (ul3Var6 != null) {
                            ul3Var6.e0.Q(this.Y1, tLObject);
                        }
                        this.Z1 = null;
                    }
                } else {
                    f3();
                }
                boolean z5 = (fi6.a0 || this.l2 || (bm.R1() && i2 != 0) || !we6.e(64) || this.a3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (bm.R1() && ((!getMessagesController().v2(j3) || !z5) && this.r2.a == j3 && ((ul3Var = this.D0) == null || zf9Var2 != ul3Var.e0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.r0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (ds1.p(1, fragmentStack) instanceof gw1)) {
                            ((gw1) ds1.p(1, fragmentStack)).ga();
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
                ul3 ul3Var7 = this.D0;
                if (ul3Var7 != null && ul3Var7.B0) {
                    ul3Var7.R(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().S3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", wkc.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    fsa fsaVar = this.E0;
                    if (fsaVar == null) {
                        fsaVar = new fsa(this);
                        this.E0 = fsaVar;
                    }
                    presentFragment(new us6(bundle5, fsaVar));
                    return;
                }
                if (this.p2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(ov7.s, new Object[0]);
                        gw1 gw1Var = new gw1(bundle4);
                        C3(gw1Var, xa7Var);
                        presentFragment(gw1Var);
                        return;
                    }
                    return;
                }
                this.B3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-j3));
                    TLRPC.Dialog S0 = getMessagesController().S0(j3);
                    boolean V = bf2.V(M02);
                    boolean z6 = S0 != null && S0.view_forum_as_messages;
                    int b = (this.a3 == j || M02 == null) ? 0 : rr2.b(this.currentAccount, -M02.id);
                    if (b == 3) {
                        showDialog(new t26(getParentActivity(), M02, null, this, this.resourceProvider));
                        return;
                    }
                    if (b == 4) {
                        zu2.u(null, V ? 2131751889 : 2131751886, m41.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (M02 == null || !(((z2 = M02.monoforum) || M02.forum) && j6 == j)) {
                        if (bf2.Y(M02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", M02.id);
                            presentFragment(new nm3(bundle6));
                            return;
                        }
                        gw1 gw1Var2 = new gw1(bundle4);
                        if (j6 != j) {
                            ms4.a(gw1Var2, vl7.a(j3, j6));
                        }
                        if (z4 && ri3.D(j3) && getMessagesController().T.f(j3) == null) {
                            my6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.z0;
                            mediaDataController.p1();
                            if (document != null) {
                                gw1Var2.da = document;
                                gw1Var2.ea = true;
                            }
                        }
                        if (bm.R1()) {
                            fl3 fl3Var2 = this.H3;
                            if (fl3Var2.a != null) {
                                fl3Var2.a();
                            }
                        }
                        C3(gw1Var2, xa7Var);
                        presentFragment(gw1Var2);
                        return;
                    }
                    if (z2) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !bf2.A(this.currentAccount, M02, 24));
                        gw1 gw1Var3 = new gw1(bundle4);
                        C3(gw1Var3, xa7Var);
                        presentFragment(gw1Var3);
                        return;
                    }
                    if (bf2.a(M02)) {
                        gw1 gw1Var4 = new gw1(bundle4);
                        ms4.a(gw1Var4, vl7.a(-M02.id, getMessagesController().a4.getLong(a37.n(M02.id, "forumlasttopic"), 1L)));
                        presentFragment(gw1Var4);
                        return;
                    }
                    if (!we6.e(64) || this.a3 != j) {
                        if (!z6) {
                            presentFragment(new s9c(bundle4));
                            return;
                        }
                        gw1 gw1Var5 = new gw1(bundle4);
                        C3(gw1Var5, xa7Var);
                        presentFragment(gw1Var5);
                        return;
                    }
                    if (!z5) {
                        if (!z6) {
                            presentFragment(new s9c(bundle4));
                            return;
                        }
                        gw1 gw1Var6 = new gw1(bundle4);
                        C3(gw1Var6, xa7Var);
                        presentFragment(gw1Var6);
                        return;
                    }
                    if (this.l2) {
                        return;
                    }
                    if (z6) {
                        gw1 gw1Var7 = new gw1(bundle4);
                        C3(gw1Var7, xa7Var);
                        presentFragment(gw1Var7);
                        return;
                    }
                    fl3 fl3Var3 = this.H3;
                    ml3 ml3Var = fl3Var3.a;
                    if (ml3Var == null || (-ml3Var.a) != j3) {
                        jm3 jm3Var = this.f0[0].a;
                        jm3Var.x3 = 0.0f;
                        jm3Var.y3 = jm3Var.w3;
                        jm3Var.z3 = jm3Var.q3 != 0.0f;
                        ml3 ml3Var2 = new ml3(bundle4);
                        ml3Var2.N0 = this;
                        final fl3 fl3Var4 = this.H3;
                        dr5 parentLayout = getParentLayout();
                        qo qoVar = fl3Var4.n;
                        if (!fl3Var4.r) {
                            fl3Var4.x = parentLayout;
                            ml3Var2.onFragmentCreate();
                            ml3Var2.setInPreviewMode(true);
                            ml3Var2.setParentLayout(parentLayout);
                            View performCreateView = ml3Var2.performCreateView(fl3Var4.getContext());
                            ml3Var2.onResume();
                            fl3Var4.b = performCreateView;
                            fl3Var4.addView(performCreateView);
                            final ml3 ml3Var3 = fl3Var4.a;
                            bib bibVar = ml3Var2.e;
                            fl3Var4.c = bibVar;
                            fl3Var4.addView(bibVar);
                            fl3Var4.a = ml3Var2;
                            kv9.R = j;
                            kv9.R = -ml3Var2.a;
                            if (ml3Var2.getActionBar() != null) {
                                a actionBar = ml3Var2.getActionBar();
                                fl3Var4.d = actionBar;
                                fl3Var4.addView(actionBar);
                                z3 = true;
                                fl3Var4.d.f1 = new fv9(fl3Var4, 1 == true ? 1 : 0);
                            } else {
                                z3 = true;
                            }
                            byte b2 = 13;
                            if (ml3Var3 != null) {
                                final ml3 ml3Var4 = fl3Var4.a;
                                if (doa.c()) {
                                    jza jzaVar = fl3Var4.y;
                                    if (jzaVar != null) {
                                        jzaVar.d();
                                    }
                                    ml3Var4.onTransitionAnimationStart(true, false);
                                    fl3Var4.F = ml3Var3;
                                    fl3Var4.w = true;
                                    qoVar.d();
                                    jza jzaVar2 = new jza(new so4(0.0f));
                                    fl3Var4.y = jzaVar2;
                                    jzaVar2.m = ds1.n(1000.0f, 400.0f, 1.0f);
                                    kv9.f(ml3Var3, ml3Var4, 0.0f);
                                    fl3Var4.y.b(new p20(fl3Var4, b2));
                                    fl3Var4.y.a(new nv3() { // from class: iv9
                                        @Override // nv3
                                        public final void a(jza jzaVar3, boolean z7, float f, float f2) {
                                            fl3 fl3Var5 = fl3.this;
                                            if (fl3Var5.y == null) {
                                                return;
                                            }
                                            fl3Var5.y = null;
                                            ml3 ml3Var5 = ml3Var4;
                                            ml3Var5.onTransitionAnimationEnd(true, false);
                                            ml3 ml3Var6 = ml3Var3;
                                            kv9.f(ml3Var6, ml3Var5, 1.0f);
                                            fl3Var5.w = false;
                                            fl3Var5.F = null;
                                            ml3Var6.onPause();
                                            ml3Var6.onFragmentDestroy();
                                            fl3Var5.removeView(ml3Var6.getFragmentView());
                                            fl3Var5.removeView(ml3Var6.getActionBar());
                                            fl3Var5.n.e();
                                        }
                                    });
                                    fl3Var4.y.h();
                                } else {
                                    ml3Var4.onTransitionAnimationStart(z3, false);
                                    ml3Var4.onTransitionAnimationEnd(z3, false);
                                    kv9.f(ml3Var3, ml3Var4, 1.0f);
                                    fl3Var4.w = false;
                                    fl3Var4.F = null;
                                    ml3Var3.onPause();
                                    ml3Var3.onFragmentDestroy();
                                    fl3Var4.removeView(ml3Var3.getFragmentView());
                                    fl3Var4.removeView(ml3Var3.getActionBar());
                                    qoVar.e();
                                }
                            } else if (!fl3Var4.f) {
                                fl3Var4.f = true;
                                if (doa.c()) {
                                    qoVar.d();
                                    fl3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    fl3Var4.e = 0.0f;
                                    fl3Var4.e(true);
                                    fl3Var4.g();
                                    ml3Var2.onTransitionAnimationStart(true, false);
                                    fl3Var4.h.addUpdateListener(new b29(fl3Var4, (byte) 16));
                                    fl3Var4.h.addListener(new w88(fl3Var4, ml3Var2, b2));
                                    fl3Var4.h.setDuration(250L);
                                    fl3Var4.h.setInterpolator(f73.f);
                                    fl3Var4.h.setStartDelay(doa.o() >= 2 ? 50L : 150L);
                                    fl3Var4.h.start();
                                } else {
                                    fl3Var4.e(true);
                                    ml3Var2.onTransitionAnimationStart(true, false);
                                    ml3Var2.onTransitionAnimationEnd(true, false);
                                    fl3Var4.e = 1.0f;
                                    fl3Var4.g();
                                    fl3Var4.d(false);
                                }
                            }
                            ml3Var2.setPreviewDelegate(new qn9(fl3Var4, (byte) 10));
                            WeakHashMap weakHashMap = jrc.a;
                            zqc.c(fl3Var4);
                        }
                    } else {
                        fl3Var3.a();
                    }
                    ul3 ul3Var8 = this.D0;
                    if (ul3Var8 != null) {
                        ul3Var8.S();
                    }
                }
            }
        }
    }

    public final void D5() {
        sm5 sm5Var;
        boolean l5 = getMessagesController().l5();
        if (this.R3 != l5) {
            v5();
            if (!this.R3 && l5 && (sm5Var = this.q0) != null) {
                sm5Var.w();
            }
            this.R3 = l5;
        }
        tt4 tt4Var = this.u0;
        if (tt4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            tt4Var.setImageResource(R.drawable.floating_check);
            this.u0.setContentDescription(fi6.M0(2131751313, null));
        } else {
            tt4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.u0.setContentDescription(fi6.M0(2131747981, null));
        }
    }

    @Override // zo4
    public final List E() {
        return Arrays.asList(new yo4(fi6.M0(2131751607, null)), new yo4(fi6.M0(2131752035, null), new mj3(this, (byte) 28)), new yo4(fi6.M0(2131751608, null), new mj3(this, (byte) 29)));
    }

    public final String E2() {
        ArrayList arrayList = this.K2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return fi6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(fi6.M0(2131745541, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? ri3.k(i2, longValue) : ri3.r(i2, longValue));
            }
        }
        return fi6.a0(null, null, 2131745073, sb.toString());
    }

    public final void E3() {
        this.glassEngine.g();
    }

    public final boolean E4(View view, int i, float f, zf9 zf9Var) {
        z5a z5aVar;
        z5a z5aVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof mn3) && zf9Var.d(i) != 21) {
            if (!this.actionBar.C() && !bm.R1() && !this.n2 && (view instanceof ji3)) {
                ji3 ji3Var = (ji3) view;
                if (!getMessagesController().v2(ji3Var.getDialogId()) && !this.H3.c() && ji3Var.Z(f)) {
                    return d5(ji3Var);
                }
            }
            fl3 fl3Var = this.H3;
            if (fl3Var == null || !fl3Var.c()) {
                ul3 ul3Var = this.D0;
                char c = 1;
                if (ul3Var != null && zf9Var == (z5aVar2 = ul3Var.e0)) {
                    Object I = z5aVar2.I(i);
                    ul3 ul3Var2 = this.D0;
                    if (!ul3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = fi6.M0(2131752013, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                deVar.U = fi6.a0("ClearSearchSingleChatAlertText", null, 2131752012, ms4.i(this.currentAccount, chat, false));
                            } else {
                                deVar.U = fi6.a0("ClearSearchSingleChatAlertText", null, 2131752012, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                deVar.U = fi6.a0("ClearSearchSingleChatAlertText", null, 2131752012, fi6.M0(2131745541, null));
                            } else {
                                deVar.U = fi6.a0("ClearSearchSingleUserAlertText", null, 2131752010, by2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            deVar.U = fi6.a0("ClearSearchSingleUserAlertText", null, 2131752010, by2.m(0, X1.first_name, X1.last_name));
                            E = ri3.E(r14.id);
                        }
                        alertDialog$Builder.j(fi6.M0(2131752014, null), new m12((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                        showDialog(deVar);
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            xyb.X(textView, vxb.k7, getResourceProvider());
                        }
                        return true;
                    }
                    ul3Var = ul3Var2;
                }
                if (ul3Var == null || zf9Var != (z5aVar = ul3Var.e0)) {
                    Object J = ((ym3) zf9Var).J(i);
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
                                s9c s9cVar = new s9c(bundle);
                                s9cVar.M0 = this;
                                presentFragment(s9cVar);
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
                        D4(view, i, zf9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof d49) || z5aVar.N(i)) ? 0L : ((d49) view).getDialogId();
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
        cl3 cl3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i;
        cl3Var.setAlpha(f4 * f5);
        if (this.L || this.N) {
            float i2 = Utilities.i((-this.O) / bm.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (this.L || !this.N) {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -r3()) + this.y3)) - bm.M(8.0f));
                this.F0.l(!this.H3.c(), i2);
                if (this.N) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.I0;
                }
            } else {
                this.F0.setTranslationY((-bm.M(81.0f)) - bm.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                f3 = this.I0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.M) {
                this.F0.setTranslationY((Math.max(this.O, -r3()) + (-bm.M(81.0f))) - bm.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                cl3 cl3Var2 = this.F0;
                cl3Var2.setClipTop((int) (bm.m - cl3Var2.getY()));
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
        aVar.getTitlesContainer().setPivotY(bm.m);
        this.actionBar.getTitlesContainer().setPivotX(bm.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-bm.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.w3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    @Override // nb4
    public final void F(float f, int i) {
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
        if (doa.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = my6.d0(this.currentAccount).E;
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
                    uf4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final int F2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + bm.M(9.0f) + bm.M(7.0f) + bm.M(2.0f));
        }
        long j = this.a3;
        int i = this.m4;
        return j != 0 ? bm.M(72.0f) + i : i + this.o4;
    }

    public final boolean F3() {
        return this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2();
    }

    public final void F4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (wkc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new v23((byte) 12));
        q06 K = q06.K(this, view);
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
                int i3 = vxb.c6;
                Drawable V = vxb.V(getThemedColor(i3), 0, 0);
                tyb M = xyb.M(i3);
                rxb resourceProvider = getResourceProvider();
                linearLayout.setBackground(V);
                xyb.j(linearLayout, V, null, M, resourceProvider);
                TLRPC.User f = wkc.h(intValue).f();
                ad0 ad0Var = new ad0((rxb) null);
                ad0Var.q(f);
                zl3 zl3Var = new zl3(this, getParentActivity(), z);
                linearLayout.addView(zl3Var, x2f.t(34, 34, 16, 12, 0, 0, 0));
                mf0 mf0Var = new mf0(getParentActivity());
                if (z) {
                    mf0Var.setScaleX(0.833f);
                    mf0Var.setScaleY(0.833f);
                }
                mf0Var.setRoundRadius(bm.M(16.0f));
                mf0Var.getImageReceiver().d = intValue;
                mf0Var.g(f, ad0Var);
                zl3Var.addView(mf0Var, x2f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                xyb.X(textView, vxb.d5, getResourceProvider());
                textView.setText(klc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, x2f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ue((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, x2f.o(ov7.G3, 48));
            }
        }
        ShapeDrawable Y = vxb.Y(bm.M(24.0f), getThemedColor(vxb.X5));
        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), vxb.p1(0.15f, -16777216));
        K.G.set(-bm.M(4.0f), -bm.M(4.0f), -bm.M(4.0f), -bm.M(4.0f));
        K.Z(Y);
        K.d0(0.0f, -bm.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void F5(boolean z) {
        a aVar;
        boolean z2;
        yfb v3;
        ArrayList arrayList;
        if (this.F0 == null || this.J != null) {
            return;
        }
        fl3 fl3Var = this.H3;
        if ((fl3Var != null && fl3Var.c()) || this.s3 || (aVar = this.actionBar) == null || aVar.C() || this.n2) {
            return;
        }
        nlb nlbVar = nlb.H2;
        int i = 0;
        if ((nlbVar != null && nlbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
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
                ofFloat.addUpdateListener(new lf0(this, (byte) 4));
                this.K.addListener(new zi2(this, (byte) 10));
                this.K.setDuration(200L);
                this.K.setInterpolator(f73.f);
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
                ofFloat2.addUpdateListener(new tl3(this, f, z2, q3));
                this.J.addListener(new ll3(this, z2, b));
                this.J.setDuration(200L);
                this.J.setInterpolator(f73.f);
                this.J.start();
                return;
            }
            this.L = z2;
            cl3 cl3Var = this.F0;
            if ((z2 || this.M) && !isInPreviewMode()) {
                i2 = 0;
            }
            cl3Var.setVisibility(i2);
            if (z2) {
                this.A3 = -bm.M(81.0f);
                X4(-q3());
            } else {
                X4(0.0f);
            }
            while (true) {
                mm3[] mm3VarArr = this.f0;
                if (i >= mm3VarArr.length) {
                    break;
                }
                mm3 mm3Var = mm3VarArr[i];
                if (mm3Var != null) {
                    mm3Var.a.requestLayout();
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
            if (M0 != null && !bf2.l(M0)) {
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
            ((ab9) ((ad0) this.O1.h.getImageReceiver().n0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.h4 == null) {
            gu5 gu5Var = new gu5(0, true, true);
            this.h4 = gu5Var;
            gu5Var.I = true;
            gu5Var.a = this;
            gu5Var.b = new yl3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = ij7.s1(this.currentAccount).X1(Long.valueOf(wkc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = wkc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        b32 b32Var = this.h4.c;
        if (b32Var != null) {
            b32Var.O();
        }
        gu5 gu5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        gu5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new mj3(this, (byte) 5), new oj3(this, b), 0);
    }

    public final void G5(int i, boolean z) {
        if (this.A0 == null || this.T0 != 0 || this.n2) {
            return;
        }
        this.U3 = i;
        ni7 x3 = x3();
        this.U3 = -1;
        boolean z2 = false;
        boolean z3 = x3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(x3);
        bm3 bm3Var = this.A0;
        if (z && bm3Var.getVisibility() == 0) {
            z2 = true;
        }
        bm3Var.m(z3, z2);
    }

    public final void H2() {
        int themedColor;
        ds8 ds8Var;
        rk3 rk3Var;
        z5a z5aVar;
        lyb lybVar;
        ul3 ul3Var = this.D0;
        if (ul3Var != null && (z5aVar = ul3Var.e0) != null && (lybVar = z5aVar.l0) != null) {
            int childCount = lybVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = lybVar.getChildAt(i);
                if (childAt instanceof mm5) {
                    mm5 mm5Var = (mm5) childAt;
                    ad0 ad0Var = mm5Var.c;
                    boolean D = ri3.D(mm5Var.f);
                    int i2 = mm5Var.h;
                    if (D) {
                        TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(mm5Var.f));
                        mm5Var.e = X1;
                        ad0Var.q(X1);
                    } else {
                        ad0Var.p(ij7.s1(i2).M0(Long.valueOf(-mm5Var.f)));
                        mm5Var.e = null;
                    }
                    mm5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                mm3[] mm3VarArr = this.f0;
                if (i3 >= mm3VarArr.length) {
                    break;
                }
                mm3 mm3Var = mm3VarArr[i3];
                if (mm3Var != null && (rk3Var = mm3Var.n) != null) {
                    rk3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(vxb.A8), true);
            this.actionBar.N(getThemedColor(vxb.y8), false, true);
            this.actionBar.N(getThemedColor(vxb.z8), true, true);
            this.actionBar.O(getThemedColor(vxb.C5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(vxb.ii);
            Drawable drawable = this.M3;
            if (drawable != null && themedColor2 != this.E4) {
                this.E4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            om omVar = this.F3;
            if (omVar != null) {
                omVar.k(Integer.valueOf(themedColor2));
            }
            yn ynVar = this.G3;
            if (ynVar != null) {
                ynVar.setColor(themedColor2);
            }
        }
        mn3 mn3Var = this.O1;
        if (mn3Var != null) {
            vxb.F1(mn3Var.getBackground(), vxb.v0(null, vxb.c6, false), true);
        }
        t7 t7Var = this.n0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(vxb.p8));
        }
        vk3 vk3Var = this.D1;
        if (vk3Var != null) {
            vk3Var.updateColors();
        }
        bm3 bm3Var = this.A0;
        if (bm3Var != null) {
            rm0 rm0Var = bm3Var.G0;
            if (rm0Var != null) {
                rm0Var.updateColors();
            }
            sp0 sp0Var = bm3Var.A0;
            if (sp0Var != null) {
                sp0Var.e();
            }
            bm3Var.invalidate();
        }
        pl4 pl4Var = this.c0;
        if (pl4Var != null) {
            pl4Var.updateColors();
        }
        ul3 ul3Var2 = this.D0;
        if (ul3Var2 != null && (ds8Var = ul3Var2.s0) != null) {
            ds8Var.c();
        }
        usc uscVar = this.b0;
        if (uscVar != null) {
            uscVar.updateColors();
        }
        y4a y4aVar = this.a0;
        if (y4aVar != null) {
            y4aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = hp2.o(getThemedColor(vxb.X5), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            wb wbVar = this.L0;
            if (!z) {
                wbVar.setForeground(new ColorDrawable(o));
            } else if (((ColorDrawable) wbVar.getForeground()).getColor() != o) {
                ((ColorDrawable) this.L0.getForeground()).setColor(o);
            }
        }
        tt4 tt4Var = this.u0;
        if (tt4Var != null) {
            tt4Var.updateColors();
        }
        tt4 tt4Var2 = this.v0;
        if (tt4Var2 != null) {
            tt4Var2.updateColors();
        }
        int i4 = vxb.X5;
        this.u4.a(getThemedColor(i4));
        qm3 qm3Var = this.L1;
        if (qm3Var != null) {
            qm3Var.updateColors();
        }
        pm3 pm3Var = this.M1;
        if (pm3Var != null) {
            pm3Var.setColor(vxb.v0(null, i4, false));
        }
        tk3 tk3Var = this.J1;
        if (tk3Var != null) {
            tk3Var.updateColors();
        }
        tk3 tk3Var2 = this.H1;
        if (tk3Var2 != null) {
            tk3Var2.updateColors();
        }
        y5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        cl3 cl3Var = this.F0;
        if (cl3Var != null) {
            cl3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(vxb.Pl)) != this.D4) {
            this.D4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        am3 am3Var = this.Y;
        if (am3Var != null) {
            am3Var.updateColors();
        }
    }

    public final boolean H3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!klc.w(X1)) {
            return false;
        }
        ArrayList l = ij7.s1(this.currentAccount).j4.l(-X1.id);
        return (l == null || l.isEmpty()) && ij7.s1(this.currentAccount).j4.e(-X1.id);
    }

    public final void H4() {
        if (this.R3) {
            sm5 sm5Var = this.q0;
            if (sm5Var != null) {
                sm5Var.f(true);
            }
            uy n = ij7.s1(this.currentAccount).O1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new za6(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                nlb D = nlb.D(getParentActivity(), this.currentAccount);
                D.y = new wk3(this);
                D.R(null);
                return;
            }
        }
        sm5 sm5Var2 = this.r0;
        if (sm5Var2 != null) {
            if (sm5Var2.W) {
                return;
            } else {
                bm.E2(sm5Var2);
            }
        }
        SpannableStringBuilder Q2 = bm.Q2(fi6.N0("StoriesPremiumHint2").replace('\n', ' '), vxb.pj, 0, new xj3(this, (byte) 16), null);
        sm5 sm5Var3 = new sm5(getParentActivity(), 2);
        sm5Var3.r(8.0f);
        sm5Var3.d = 8000L;
        sm5Var3.j(true);
        sm5Var3.q(true);
        sm5Var3.h = bm.q.x - bm.M(148.0f);
        sm5Var3.u(Q2);
        sm5Var3.o(1.0f, -40.0f);
        sm5Var3.i(getThemedColor(vxb.oj));
        this.r0 = sm5Var3;
        sm5Var3.setTranslationY((-this.m4) - this.o4);
        ((ViewGroup) this.fragmentView).addView(this.r0, x2f.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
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
            int i5 = ij7.w5;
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
                ul3 ul3Var = this.D0;
                recyclerView = ul3Var != null ? ul3Var.b0 : null;
            } else {
                mm3[] mm3VarArr = this.f0;
                if (mm3VarArr != null) {
                    jm3 jm3Var = i6 < mm3VarArr.length ? mm3VarArr[i6].a : null;
                    if (jm3Var != null) {
                        r6 = mm3VarArr[i6].getVisibility() == 0 ? this.f0[i6] : null;
                    }
                    recyclerView = jm3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = ij7.w5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof ji3;
                        ArrayList arrayList = this.K2;
                        if (z2 && (this.D0 == null || recyclerView.getAdapter() != this.D0.e0)) {
                            ji3 ji3Var = (ji3) childAt;
                            int i9 = ij7.w5;
                            if ((i & i4) != 0) {
                                ji3Var.a0(this.actionBar.C(), true);
                                if (this.U1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                ji3Var.c0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (ji3Var.i0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.f0[i6].a() && bm.R1()) {
                                    i2 = i6;
                                    ji3Var.setDialogSelected(ji3Var.getDialogId() == this.r2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    ji3Var.c0(arrayList.contains(Long.valueOf(ji3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof tkc)) {
                                    ((tkc) childAt).i(i);
                                } else if (childAt instanceof d49) {
                                    d49 d49Var = (d49) childAt;
                                    d49Var.A(i);
                                    if (arrayList != null) {
                                        d49Var.y(arrayList.contains(Long.valueOf(d49Var.getDialogId())), false);
                                    }
                                }
                                if (!this.U1 && (childAt instanceof ag9)) {
                                    ag9 ag9Var = (ag9) childAt;
                                    childCount = ag9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = ag9Var.getChildAt(i3);
                                        if (childAt2 instanceof mm5) {
                                            ((mm5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof tkc)) {
                        }
                        if (!this.U1) {
                            ag9 ag9Var2 = (ag9) childAt;
                            childCount = ag9Var2.getChildCount();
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

    public final void I2() {
        bm.g3(new mj3(this, (byte) 7), 300L);
    }

    public final boolean I3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.f0[0].s;
            ni7 ni7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.C() || this.actionBar.D(null))) {
                ni7Var = getMessagesController().N[this.f0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (ni7Var == null) {
                return dialog.pinned;
            }
            if (ni7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean I4(mm3 mm3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (mm3Var != null && dialog != null) {
            if (!getMessagesController().r4.containsKey(Long.valueOf(dialog.id))) {
                if (L3(mm3Var)) {
                    return true;
                }
                ni7 s3 = s3(mm3Var);
                if (s3 != null) {
                    int i = s3.g;
                    int i2 = ij7.w5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (ri3.B(j) && (a1 = ij7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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
        vk3 vk3Var;
        if ((this.U0 <= 1 && ((vk3Var = this.D1) == null || vk3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !ri3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || bf2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        dk.r0(this, fi6.M0(2131744944, null), fi6.M0(2131744936, null), null);
        return false;
    }

    public final boolean J2(mm3 mm3Var) {
        if (this.H3.c()) {
            return false;
        }
        int i = (int) (-this.O);
        int q3 = q3();
        int r3 = r3();
        if (i == 0 || i == q3 || i == r3 || !mm3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (r3 >= i || i >= q3) {
            float i2 = this.w3 != 1.0f ? Utilities.i((-this.O) / bm.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.F0.C0;
            kq kqVar = mm3Var.b;
            if (i2 < f) {
                kqVar.y(-i);
                return true;
            }
            kqVar.y(r3 - i);
            return true;
        }
        int M = bm.M(48.0f);
        int i3 = i - r3;
        int i4 = M / 2;
        kq kqVar2 = mm3Var.b;
        if (i3 < i4) {
            kqVar2.y(-i3);
            return true;
        }
        kqVar2.y(M - i3);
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

    public final boolean J4(mm3 mm3Var) {
        if (mm3Var == null) {
            return false;
        }
        if (L3(mm3Var)) {
            return true;
        }
        ni7 s3 = s3(mm3Var);
        if (s3 != null) {
            int i = s3.g;
            int i2 = ij7.w5;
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
        if (!ri3.y(j)) {
            if (!ri3.B(j)) {
                return true;
            }
            if (this.V0 == 0 && !this.W0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fi6.M0(2131745230, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            int i3 = this.V0;
            if (i3 == 3) {
                deVar.U = fi6.M0(2131743646, null);
            } else if (i3 != 0) {
                deVar.U = fi6.M0(2131746818, null);
            } else {
                deVar.U = fi6.M0(2131748825, null);
            }
            alertDialog$Builder.g(fi6.M0(2131747473, null), null);
            showDialog(deVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
        if (!bf2.T(M02) || M02.megagroup) {
            return true;
        }
        if (!this.s2) {
            TLRPC.Chat M03 = ij7.s1(this.currentAccount).M0(Long.valueOf(j2));
            if ((bf2.n(M03) || M03.megagroup) && (i = this.V0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M04 = fi6.M0(2131745230, null);
        de deVar2 = alertDialog$Builder2.a;
        deVar2.S = M04;
        int i4 = this.V0;
        if (i4 == 3) {
            deVar2.U = fi6.M0(2131743647, null);
        } else if (i4 == 2) {
            deVar2.U = fi6.M0(2131746229, null);
        } else {
            deVar2.U = fi6.M0(2131752408, null);
        }
        alertDialog$Builder2.g(fi6.M0(2131747473, null), null);
        showDialog(deVar2);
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
        } else if (bf2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().e0(-j, getMessagesController().X1(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (bm.R1()) {
            getNotificationCenter().k(ov7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final void L2(boolean z) {
        vq2 vq2Var;
        TLRPC.ChatFull chatFull;
        qm3 qm3Var = this.L1;
        if (qm3Var == null || (vq2Var = this.S1) == null || (chatFull = this.c3) == null) {
            return;
        }
        qm3Var.j(vq2Var, (this.a3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.S1.setTitle(fi6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final boolean L3(mm3 mm3Var) {
        return mm3Var != null && J3(mm3Var.s);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void L4(java.util.ArrayList r46, int r47, boolean r48, boolean r49, java.util.HashSet r50) {
        /*
            Method dump skipped, instructions count: 2671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nm3.L4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().W1.get(r14.Y2) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M2(mm3 mm3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = mm3Var.c.K0();
        int M0 = mm3Var.c.M0();
        if (this.j3 || this.o3) {
            return;
        }
        bm3 bm3Var = this.A0;
        if (bm3Var != null && bm3Var.getVisibility() == 0 && this.A0.Q) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            bh9 M = mm3Var.a.M(M0);
            boolean z6 = M != null && M.f == 11;
            this.d2 = z6;
            if (z6) {
                B3(false);
            }
        } else {
            this.d2 = false;
        }
        int i3 = mm3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList T0 = getMessagesController().T0();
            int i4 = mm3Var.h;
            if (i4 >= 0 && i4 < T0.size()) {
                int i5 = ((ni7) T0.get(mm3Var.h)).g;
                int i6 = ij7.w5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= o3(this.currentAccount, mm3Var.s, 1, this.U1).size() - 10) || (abs == 0 && !getMessagesController().W1.get(1)))) {
                    boolean z7 = getMessagesController().W1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().X1.get(1)) ? false : true;
                    if (abs > 0 || M0 < o3(this.currentAccount, mm3Var.s, this.Y2, this.U1).size() - 10) {
                        if (abs == 0 && ((i = mm3Var.s) == 7 || i == 8 || L3(mm3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = mm3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            bm.f3(new Runnable() { // from class: ck3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    nm3 nm3Var = nm3.this;
                                    if (z3) {
                                        ij7 messagesController = nm3Var.getMessagesController();
                                        int i7 = nm3Var.Y2;
                                        boolean z9 = z4;
                                        messagesController.d3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        nm3Var.getMessagesController().d3(1, -1, 100, z8, null);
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
                            i2 = mm3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            bm.f3(new Runnable() { // from class: ck3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    nm3 nm3Var = nm3.this;
                                    if (z3) {
                                        ij7 messagesController = nm3Var.getMessagesController();
                                        int i7 = nm3Var.Y2;
                                        boolean z92 = z4;
                                        messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        nm3Var.getMessagesController().d3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = mm3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    bm.f3(new Runnable() { // from class: ck3
                        @Override // java.lang.Runnable
                        public final void run() {
                            nm3 nm3Var = nm3.this;
                            if (z3) {
                                ij7 messagesController = nm3Var.getMessagesController();
                                int i7 = nm3Var.Y2;
                                boolean z92 = z4;
                                messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                nm3Var.getMessagesController().d3(1, -1, 100, z822, null);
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
        i2 = mm3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        bm.f3(new Runnable() { // from class: ck3
            @Override // java.lang.Runnable
            public final void run() {
                nm3 nm3Var = nm3.this;
                if (z3) {
                    ij7 messagesController = nm3Var.getMessagesController();
                    int i7 = nm3Var.Y2;
                    boolean z92 = z4;
                    messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    nm3Var.getMessagesController().d3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void M3() {
        l31 l31Var = new l31(getParentActivity(), this.resourceProvider);
        l31Var.h(R.raw.email_check_inbox, new String[0]);
        l31Var.b.setText(fi6.M0(2131742268, null));
        e41.g(this, l31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void M4(long j, boolean z, ni7 ni7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean L3;
        int i3 = 0;
        int i4 = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
        int K0 = this.f0[0].c.K0();
        if (ni7Var != null) {
            int i5 = ni7Var.j.get(j, TLObject.FLAG_31);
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
        if (ni7Var != null) {
            LongSparseIntArray longSparseIntArray = ni7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(ni7Var);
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
                mm3 mm3Var = this.f0[0];
                ok3 ok3Var = mm3Var.c;
                if (mm3Var.s == 0 && y3() && this.f0[0].w == 2) {
                    i3 = 1;
                }
                ok3Var.g1(i3, (int) this.O);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                bm.g3(new mj3(this, (byte) 26), 200L);
                return;
            }
        }
        V4(false, true);
    }

    public final void N2() {
        getMessagesStorage().getClass();
    }

    public final void N3(int i) {
        zhc G = this.D0.r0.G(i);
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
        if (obj instanceof xa7) {
            xa7 xa7Var = (xa7) obj;
            Bundle bundle = new Bundle();
            long B0 = xa7.B0(xa7Var.k);
            TLRPC.Message message = xa7Var.k;
            if (B0 >= 0) {
                bundle.putLong("user_id", xa7.B0(message));
            } else {
                bundle.putLong("chat_id", -xa7.B0(message));
            }
            bundle.putInt("message_id", xa7Var.f1());
            gw1 gw1Var = new gw1(bundle);
            C3(gw1Var, xa7Var);
            presentFragment(gw1Var);
        }
    }

    public final void N4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(vxb.X5));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / ov7.J2));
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
            mm3[] mm3VarArr = this.f0;
            if (i >= mm3VarArr.length) {
                return;
            }
            mm3 mm3Var = mm3VarArr[i];
            if (mm3Var != null) {
                jm3 jm3Var = mm3Var.a;
                jm3Var.setPadding(0, jm3Var.h3, 0, F2);
            }
            i++;
        }
    }

    public final void O3(int i) {
        Object obj;
        u5a u5aVar = this.D0.r0;
        if (i < u5aVar.a0 || i >= u5aVar.b0) {
            obj = Boolean.FALSE;
        } else {
            zhc G = u5aVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = fi6.M0(2131754165, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.a0(null, null, 2131754164, "\"" + klc.r(user) + "\"");
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            alertDialog$Builder.j(fi6.M0(2131745963, null), new l92((Object) this, (Object) user, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void O4(boolean z) {
        mm3[] mm3VarArr = this.f0;
        if (mm3VarArr != null && !this.U1) {
            for (mm3 mm3Var : mm3VarArr) {
                if (mm3Var.getVisibility() == 0) {
                    if (z) {
                        mk3 mk3Var = mm3Var.y;
                        mk3Var.D();
                        mk3Var.A = true;
                    }
                    mm3Var.b(z);
                    M2(mm3Var);
                }
            }
        }
        bm3 bm3Var = this.A0;
        if (bm3Var == null || bm3Var.getVisibility() != 0) {
            return;
        }
        this.A0.d();
    }

    public final void P2() {
        ac2 ac2Var = this.A1;
        if (ac2Var != null) {
            ac2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + bm.M(9.0f) + bm.M(7.0f));
        }
    }

    public final void P3(mm3 mm3Var, View view, int i) {
        int i2;
        if (view instanceof sb5) {
            return;
        }
        boolean z = view instanceof ji3;
        if (z) {
            ji3 ji3Var = (ji3) view;
            if (ji3Var.n2) {
                j5(ji3Var.getDialogId(), view);
                return;
            }
        }
        if (e3()) {
            E4(view, i, 0.0f, mm3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof pub)) {
            mm3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle j = zu2.j("forImport", true);
            j.putLongArray("result", new long[]{getUserConfig().e()});
            j.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                j.putString("title", string);
            }
            ej5 ej5Var = new ej5(j);
            ej5Var.X = new pk3(this);
            presentFragment(ej5Var);
            return;
        }
        if ((view instanceof mn3) && ((i2 = mm3Var.s) == 7 || i2 == 8)) {
            wm3 wm3Var = (wm3) mm3Var.d.N.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (wm3Var == null || wm3Var.a != 17) ? null : wm3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                ni7 ni7Var = getMessagesController().N[mm3Var.s - 7];
                if (ni7Var != null) {
                    int i5 = ni7Var.a;
                    kr4 kr4Var = new kr4(this, false);
                    kr4Var.P1 = -1;
                    kr4Var.T1 = "";
                    kr4Var.U1 = new ArrayList();
                    kr4Var.W1 = "";
                    kr4Var.Y1 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    kr4Var.Z1 = arrayList;
                    kr4Var.q2 = -1;
                    kr4Var.t2 = -5;
                    kr4Var.P1 = i5;
                    kr4Var.R1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    kr4Var.X1 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().I0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((ni7) arrayList2.get(i4)).a == i5) {
                                kr4Var.T1 = ((ni7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    kr4Var.V0();
                    showDialog(kr4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.C() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((ji3) view).Y1;
            bm.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        D4(view, i, mm3Var.d);
    }

    public final void P4(mm3 mm3Var) {
        int i;
        if (mm3Var.getVisibility() != 0) {
            return;
        }
        int i2 = mm3Var.d.w;
        if (mm3Var.s == 0 && y3() && mm3Var.a.getChildCount() == 0 && mm3Var.w == 2) {
            ((lb6) mm3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        mm3Var.d.getClass();
        mm3Var.d.Q();
        int b = mm3Var.d.b();
        if (b == 1 && i2 == 1 && mm3Var.d.d(0) == 5) {
            mm3Var.b(true);
        } else {
            mm3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                mm3Var.E.b(i2);
            }
        }
        try {
            mm3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? mm3Var.x : null);
        } catch (Exception e) {
            zf4.g(e, true);
        }
        M2(mm3Var);
    }

    public final void Q2() {
        mm3 mm3Var;
        float p3 = p3(true);
        bm3 bm3Var = this.A0;
        if (bm3Var != null) {
            boolean z = bm3Var.getAlpha() != p3;
            float U1 = bm.U1(0.98f, 1.0f, p3);
            this.A0.setAlpha(p3);
            this.A0.setScaleX(U1);
            this.A0.setScaleY(U1);
            this.A0.setVisibility(p3 > 0.0f ? 0 : 8);
            if (z && (mm3Var = this.f0[0]) != null) {
                mm3Var.a.requestLayout();
            }
        }
        p5();
    }

    public final void Q3() {
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).v()) {
            finishPreviewFragment();
            return;
        }
        if (this.T0 != 10) {
            if (ij7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(zu2.j("destroyAfterSelect", true)));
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
                arrayList2.add(vl7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.E2.r(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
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
        animatorSet.setInterpolator(f73.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void R2() {
        float f = this.n.e;
        float U1 = bm.U1(0.2f, 1.0f, f);
        xk3 xk3Var = this.E1;
        if (xk3Var != null) {
            xk3Var.setScaleX(U1);
            this.E1.setScaleY(U1);
            this.E1.setAlpha(f);
            this.E1.setVisibility(f > 0.0f ? 0 : 8);
        }
        ac2 ac2Var = this.A1;
        if (ac2Var != null) {
            ac2Var.setAlpha(f);
            this.A1.setVisibility(f > 0.0f ? 0 : 8);
            this.A1.getFadeView().setAlpha(f);
            this.A1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void R3() {
        ij7.s1(this.currentAccount).a4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R4(int i) {
        zj4 zj4Var;
        bm3 bm3Var = this.A0;
        if (bm3Var == null) {
            t5(true, true);
            bm3Var = this.A0;
            if (bm3Var == null) {
                return;
            }
        }
        int tabsCount = bm3Var.getTabsCount() - 1;
        ArrayList T0 = getMessagesController().T0();
        int i2 = 0;
        while (true) {
            if (i2 >= T0.size()) {
                break;
            }
            if (((ni7) T0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        bm3 bm3Var2 = this.A0;
        if (tabsCount < 0) {
            bm3Var2.getClass();
        } else if (tabsCount < bm3Var2.getTabsCount()) {
            zj4Var = (zj4) bm3Var2.h.get(tabsCount);
            if (zj4Var != null) {
                bm3 bm3Var3 = this.A0;
                ArrayList arrayList = bm3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                bm3Var3.i((zj4) o40.h(1, arrayList), arrayList.size() - 1);
                return;
            }
            mm3[] mm3VarArr = this.f0;
            if (mm3VarArr == null || mm3VarArr.length <= 0 || mm3VarArr[0].h != zj4Var.a) {
                this.A0.i(zj4Var, tabsCount);
                return;
            }
            return;
        }
        zj4Var = null;
        if (zj4Var != null) {
        }
    }

    public final void S2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float t3 = 1.0f - t3();
        tt4.d(this.actionBar.getBackButton(), Math.max(this.w3, f * t3 * (1.0f - this.c.e)));
    }

    public final /* synthetic */ void S3(de[] deVarArr) {
        rr2.e(deVarArr, this, this.currentAccount, this.b3);
    }

    public final void S4(boolean z, boolean z2) {
        fl3 fl3Var = this.H3;
        if (fl3Var == null || !fl3Var.c()) {
            int i = (this.f0[0].s == 0 && y3() && this.f0[0].w == 2) ? 1 : 0;
            int i2 = (!this.L || z2 || this.F0.g()) ? 0 : -bm.M(81.0f);
            mm3[] mm3VarArr = this.f0;
            if (!z) {
                mm3VarArr[0].c.g1(i, i2);
                Q4();
            } else {
                h27 h27Var = mm3VarArr[0].r;
                h27Var.b = 1;
                h27Var.d(i, i2, false, false);
                Q4();
            }
        }
    }

    public final void T2() {
        tt4.d(this.h0, c4c.B(this.j0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
    }

    public final void T3(de deVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        try {
            deVar.dismiss();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (tLObject == null) {
            dk.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(ov7.x1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
        hu huVar = new hu((Object) this, j, (byte) 14);
        Pattern pattern = dk.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = wkc.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            xyb.X(textView, vxb.d5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((fi6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            ad0 ad0Var = new ad0((rxb) null);
            ad0Var.s(bm.M(12.0f));
            mf0 mf0Var = new mf0(parentActivity);
            mf0Var.setRoundRadius(bm.M(20.0f));
            frameLayout.addView(mf0Var, x2f.d(40, 40.0f, (fi6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            zu2.s(textView2, vxb.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((fi6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(fi6.M0(2131748966, null));
            boolean z = fi6.a0;
            frameLayout.addView(textView2, x2f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, x2f.d(-2, -2.0f, (fi6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                ad0Var.p(chat);
                mf0Var.g(chat, ad0Var);
            } else if (klc.B(user)) {
                ad0Var.p = 0.8f;
                ad0Var.f(12);
                mf0Var.n(null, null, ad0Var, user);
            } else if (user.id == e2) {
                ad0Var.p = 0.8f;
                ad0Var.f(1);
                mf0Var.n(null, null, ad0Var, user);
            } else {
                ad0Var.p = 1.0f;
                ad0Var.q(user);
                mf0Var.g(user, ad0Var);
            }
            textView.setText(bm.V2(str));
            alertDialog$Builder.j(fi6.M0(2131748986, null), new m0(huVar, (byte) 10));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void T4(String str, boolean z) {
        l5(true, false, true, false);
        l5a l5aVar = this.Z;
        if (l5aVar != null) {
            l5aVar.b(true);
        }
        am3 am3Var = this.Y;
        if (am3Var != null) {
            am3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void U2() {
        tt4.d(this.g0, c4c.B(doa.r.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - t3(), 1.0f - this.c.e));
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
        for (mm3 mm3Var : this.f0) {
            jm3 jm3Var = mm3Var.a;
            for (int i = 0; i < jm3Var.getChildCount(); i++) {
                View childAt = jm3Var.getChildAt(i);
                if (childAt != null && RecyclerView.T(childAt) >= mm3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void V2() {
        tt4.d(this.k0, c4c.B(this.T0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - t3(), 1.0f - this.c.e));
        cl3 cl3Var = this.F0;
        if (cl3Var != null) {
            cl3Var.invalidate();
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
        mm3 mm3Var = this.f0[0];
        mm3Var.d.H = z;
        if (z || !z2) {
            return;
        }
        boolean f0 = mm3Var.a.f0();
        mm3[] mm3VarArr = this.f0;
        if (f0) {
            mm3VarArr[0].a.post(new mj3(this, b));
        } else {
            mm3VarArr[0].d.f();
        }
    }

    public final void W2() {
        tt4.d(this.m0, c4c.B(this.b.e, 1.0f - t3(), 1.0f - this.c.e, this.d.e));
    }

    public final void W3(int i, q06 q06Var) {
        if (this.currentAccount != i) {
            q06Var.v();
            if (getParentActivity() == null) {
                return;
            }
            hm3 hm3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence = this.H2;
            vk3 vk3Var = this.D1;
            CharSequence fieldText = vk3Var != null ? vk3Var.getFieldText() : null;
            launchActivity.N0(i);
            nm3 nm3Var = new nm3(this.arguments);
            nm3Var.E2 = hm3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    nm3Var.Z4(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        nm3Var.H2 = null;
                    } else {
                        nm3Var.H2 = charSequence;
                        nm3Var.G2 = null;
                        nm3Var.F2 = null;
                        if (nm3Var.D1 != null) {
                            nm3Var.D2(fieldText);
                        } else {
                            nm3Var.b4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                nm3Var.F2 = null;
            } else {
                nm3Var.F2 = arrayList;
                nm3Var.G2 = null;
                nm3Var.O2 = false;
                if (nm3Var.D1 != null) {
                    nm3Var.D2(fieldText);
                } else {
                    nm3Var.b4 = fieldText;
                }
            }
            launchActivity.u0(nm3Var, false, true);
        }
    }

    public final void W4(boolean z) {
        mm3 mm3Var;
        if (doa.o() <= 1 || !we6.e(32768)) {
            return;
        }
        mm3[] mm3VarArr = this.f0;
        if (z) {
            if (mm3VarArr != null && (mm3Var = mm3VarArr[0]) != null) {
                mm3Var.setLayerType(2, null);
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
        if (mm3VarArr != null) {
            int i = 0;
            while (true) {
                mm3[] mm3VarArr2 = this.f0;
                if (i >= mm3VarArr2.length) {
                    break;
                }
                mm3 mm3Var2 = mm3VarArr2[i];
                if (mm3Var2 != null) {
                    mm3Var2.setLayerType(0, null);
                    mm3Var2.setClipChildren(true);
                    mm3Var2.setClipToPadding(true);
                    mm3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        cl3 cl3Var = this.F0;
        if (cl3Var != null) {
            cl3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    @Override // org.telegram.ui.ActionBar.e, vp6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        fl3 fl3Var;
        wb wbVar;
        bm3 bm3Var;
        if (!this.s3 && (((fl3Var = this.H3) == null || !fl3Var.c()) && (((wbVar = this.L0) == null || wbVar.getVisibility() != 0) && ((bm3Var = this.A0) == null || !bm3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                bm3 bm3Var2 = this.A0;
                boolean z2 = bm3Var2 == null || bm3Var2.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getFirstTabId();
                bm3 bm3Var3 = this.A0;
                boolean z3 = bm3Var3 == null || bm3Var3.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getLastTabId();
                doa.m(this.currentAccount);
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
        wb wbVar;
        boolean z = !this.l2 && ((wbVar = this.L0) == null || wbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8);
        t64 t64Var = this.K3;
        if (t64Var != null) {
            ((wp6) t64Var.a).F.a(z, true);
        }
    }

    public final /* synthetic */ void X3() {
        ij7.s1(this.currentAccount).j0(null);
    }

    public final void X4(float f) {
        mm3[] mm3VarArr = this.f0;
        if (mm3VarArr != null) {
            int paddingTop = mm3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                mm3[] mm3VarArr2 = this.f0;
                if (i >= mm3VarArr2.length) {
                    break;
                }
                mm3VarArr2[i].a.setTopGlowOffset(paddingTop);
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
            yn ynVar = this.G3;
            float f2 = (int) f;
            float f3 = ynVar.f;
            ynVar.h = f2;
            ynVar.setTranslationY(f3 + f2);
            this.G3.setAlpha(c4f.a(currentActionBarHeight, 0.0f, 1.0f));
            this.G3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        a3();
        this.fragmentView.invalidate();
    }

    public final void Y2() {
        S2();
        tt4.d(this.l0, (1.0f - this.b.e) * (1.0f - t3()) * (1.0f - this.c.e));
        T2();
        W2();
        U2();
        V2();
    }

    public final /* synthetic */ void Y3() {
        if (this.h4.g()) {
            ij7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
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
        if (doa.o() != 0) {
            we6.e(32768);
        }
        p5();
    }

    public final void Z2() {
        String M0 = fi6.M0(t3() > 0.5f ? 2131745346 : 2131745453, null);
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
        ij7 messagesController = getMessagesController();
        messagesController.l0 = false;
        messagesController.getNotificationCenter().k(ov7.r, Boolean.TRUE);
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
        float a = 1.0f - c4f.a(((-this.O) - r3()) / bm.M(48.0f), 0.0f, 1.0f);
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
        if (i == 103 && bf2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || bf2.t0(chat2)) {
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
            w3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new Runnable() { // from class: ak3
                @Override // java.lang.Runnable
                public final void run() {
                    nm3.this.K4(i, j, chat2, z, z2);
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
        if (doa.o() <= 0) {
            boolean z = o21.a;
            return;
        }
        if (this.d4 != f) {
            boolean z2 = true;
            if (doa.o() > 1 && we6.e(32768)) {
                z2 = false;
            }
            this.e4 = z2;
            this.d4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.e4) {
                float f2 = (1.0f - this.d4) * (-bm.M(40.0f));
                cl3 cl3Var = this.F0;
                if (cl3Var != null) {
                    cl3Var.setTranslationX(f2);
                }
                am3 am3Var = this.Y;
                if (am3Var != null) {
                    am3Var.setTranslationX(f2);
                }
                fl3 fl3Var = this.H3;
                if (fl3Var == null || fl3Var.getFragmentView() == null || this.E) {
                    return;
                }
                this.H3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -bm.M(4.0f);
            float f4 = 1.0f - this.d4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            cl3 cl3Var2 = this.F0;
            if (cl3Var2 != null) {
                cl3Var2.setScaleX(f6);
                this.F0.setScaleY(f6);
                this.F0.setTranslationX(f5);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            am3 am3Var2 = this.Y;
            if (am3Var2 != null) {
                am3Var2.setTranslationX(f5);
                this.Y.setScaleX(f6);
                this.Y.setScaleY(f6);
            }
            fl3 fl3Var2 = this.H3;
            if (fl3Var2 == null || fl3Var2.getFragmentView() == null) {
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
        hashSet.add(Integer.valueOf(vxb.Rk));
        hashSet.add(Integer.valueOf(vxb.Qk));
        hashSet.add(Integer.valueOf(vxb.Vk));
        hashSet.add(Integer.valueOf(vxb.Uk));
        hashSet.add(Integer.valueOf(vxb.Tk));
        hashSet.add(Integer.valueOf(vxb.Sk));
        hashSet.add(Integer.valueOf(vxb.Li));
        hashSet.add(Integer.valueOf(vxb.a8));
        hashSet.add(Integer.valueOf(vxb.He));
        hashSet.add(Integer.valueOf(vxb.Bj));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.Ge));
        hashSet.add(Integer.valueOf(vxb.Fe));
        hashSet.add(Integer.valueOf(vxb.Ee));
        hashSet.add(Integer.valueOf(vxb.De));
        hashSet.add(Integer.valueOf(vxb.qj));
        hashSet.add(Integer.valueOf(vxb.oj));
        hashSet.add(Integer.valueOf(vxb.pj));
        hashSet.add(Integer.valueOf(vxb.N8));
        hashSet.add(Integer.valueOf(vxb.Z8));
        hashSet.add(Integer.valueOf(vxb.Q8));
        hashSet.add(Integer.valueOf(vxb.P8));
        hashSet.add(Integer.valueOf(vxb.O8));
        hashSet.add(Integer.valueOf(vxb.M9));
        hashSet.add(Integer.valueOf(vxb.L9));
        hashSet.add(Integer.valueOf(vxb.a9));
        hashSet.add(Integer.valueOf(vxb.g9));
        hashSet.add(Integer.valueOf(vxb.Rl));
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.Y8));
        hashSet.add(Integer.valueOf(vxb.X8));
        hashSet.add(Integer.valueOf(vxb.W8));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.G7));
        hashSet.add(Integer.valueOf(vxb.H7));
        hashSet.add(Integer.valueOf(vxb.b9));
        hashSet.add(Integer.valueOf(vxb.h9));
        hashSet.add(Integer.valueOf(vxb.f9));
        hashSet.add(Integer.valueOf(vxb.S8));
        hashSet.add(Integer.valueOf(vxb.i9));
        hashSet.add(Integer.valueOf(vxb.d9));
        hashSet.add(Integer.valueOf(vxb.e9));
        hashSet.add(Integer.valueOf(vxb.F7));
        hashSet.add(Integer.valueOf(vxb.V7));
        hashSet.add(Integer.valueOf(vxb.U7));
        hashSet.add(Integer.valueOf(vxb.T7));
        hashSet.add(Integer.valueOf(vxb.S7));
        hashSet.add(Integer.valueOf(vxb.R7));
        hashSet.add(Integer.valueOf(vxb.Q7));
        hashSet.add(Integer.valueOf(vxb.P7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.E7));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.j6));
        hashSet.add(Integer.valueOf(vxb.u6));
        hashSet.add(Integer.valueOf(vxb.e7));
        hashSet.add(Integer.valueOf(vxb.ik));
        hashSet.add(Integer.valueOf(vxb.T5));
        hashSet.add(Integer.valueOf(vxb.v9));
        hashSet.add(Integer.valueOf(vxb.t9));
        hashSet.add(Integer.valueOf(vxb.u9));
        hashSet.add(Integer.valueOf(vxb.s9));
        hashSet.add(Integer.valueOf(vxb.r9));
        hashSet.add(Integer.valueOf(vxb.q9));
        hashSet.add(Integer.valueOf(vxb.p9));
        hashSet.add(Integer.valueOf(vxb.o9));
        hashSet.add(Integer.valueOf(vxb.n9));
        hashSet.add(Integer.valueOf(vxb.m9));
        hashSet.add(Integer.valueOf(vxb.l9));
        hashSet.add(Integer.valueOf(vxb.k9));
        hashSet.add(Integer.valueOf(vxb.j9));
        hashSet.add(Integer.valueOf(vxb.c9));
        hashSet.add(Integer.valueOf(vxb.T8));
        hashSet.add(Integer.valueOf(vxb.R8));
        hashSet.add(Integer.valueOf(vxb.V8));
        hashSet.add(Integer.valueOf(vxb.U8));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.O9));
        hashSet.add(Integer.valueOf(vxb.N9));
        hashSet.add(Integer.valueOf(vxb.qi));
        hashSet.add(Integer.valueOf(vxb.C5));
        hashSet.add(Integer.valueOf(vxb.y8));
        hashSet.add(Integer.valueOf(vxb.A8));
    }

    public final void b3() {
        if (this.a0 != null) {
            float f = (this.b0 != null ? 1.0f : 0.0f) * this.b.e;
            float U1 = bm.U1(0.98f, 1.0f, f);
            this.a0.setScaleX(U1);
            this.a0.setScaleY(U1);
            this.a0.setAlpha(f);
            this.a0.setVisibility(f > 0.0f ? 0 : 8);
        }
        usc uscVar = this.b0;
        on0 on0Var = this.s;
        if (uscVar != null) {
            float f2 = 1.0f - on0Var.e;
            uscVar.setAlpha(f2);
            this.b0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        pl4 pl4Var = this.c0;
        if (pl4Var != null) {
            float f3 = on0Var.e;
            pl4Var.setAlpha(f3);
            this.c0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void b4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", wkc.h(this.currentAccount).e());
        presentFragment(new gw1(bundle));
    }

    public final void b5(mm3 mm3Var, float f) {
        if (this.U != f) {
            this.U = f;
            byte b = 0;
            if (f == 0.0f) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            mm3Var.a.setViewsOffset(f);
            mm3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= bm.M(90.0f) || this.V) {
                return;
            }
            cl3 cl3Var = this.F0;
            ValueAnimator valueAnimator = cl3Var.I0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                cl3Var.i(cl3Var.q0, true);
                this.V = true;
                getOrCreateStoryViewer().u(new xj3(this, b));
            }
        }
    }

    public final void c3(boolean z) {
        if (this.D0 == null || this.actionBar == null) {
            return;
        }
        int i = bm.n;
        int M = bm.M(this.a);
        int i2 = this.q4;
        if (i2 < 0) {
            i2 = this.actionBar.getMeasuredHeight();
        }
        int M2 = M + i2 + (this.b0 != null ? bm.M(50.0f) : 0);
        qm3 qm3Var = this.L1;
        int c = M2 + (qm3Var != null ? (int) qm3Var.c(bm.M(7.0f)) : 0);
        ul3 ul3Var = this.D0;
        SparseArray sparseArray = ul3Var.h;
        ul3Var.W0 = c;
        ul3Var.X0 = i;
        tc9 tc9Var = ul3Var.b0;
        if (z) {
            tc9Var.x1(0, c, 0, i);
        } else {
            tc9Var.setPadding(0, c, 0, i);
        }
        ul3Var.P0.j(ul3Var.W0, ul3Var.X0, z);
        t5a t5aVar = ul3Var.c0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t5aVar.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = ul3Var.W0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != ul3Var.X0) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = ul3Var.X0;
            t5aVar.requestLayout();
        }
        g6a.Q(ul3Var.i0, ul3Var.l0, ul3Var.W0, ul3Var.X0, z);
        g6a.Q(ul3Var.n0, ul3Var.q0, ul3Var.W0, ul3Var.X0, z);
        g6a.Q(ul3Var.u0, ul3Var.x0, ul3Var.W0, ul3Var.X0, z);
        ds8 ds8Var = ul3Var.s0;
        int i5 = ul3Var.W0;
        int i6 = ul3Var.X0;
        ds8Var.setClipToPadding(false);
        pjc pjcVar = ds8Var.c;
        ds8Var.K = z;
        ds8Var.setPadding(0, i5, 0, i6);
        if (z) {
            pjcVar.x1(0, i5, 0, i6);
        } else {
            pjcVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) pjcVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        ds8Var.K = false;
        u4a u4aVar = ul3Var.J0;
        if (u4aVar != null) {
            u4aVar.b(ul3Var.W0, ul3Var.X0, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof wk4) {
                ((wk4) view).j(ul3Var.W0, ul3Var.X0, z);
            }
        }
        for (int i8 = 0; i8 < ul3Var.getChildCount(); i8++) {
            if (ul3Var.getChildAt(i8) instanceof wk4) {
                ((wk4) ul3Var.getChildAt(i8)).j(ul3Var.W0, ul3Var.X0, z);
            }
        }
    }

    public final void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        my6 d0 = my6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new de7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void c5() {
        getContactsController().B();
        xs xsVar = new xs(getParentActivity(), this.currentAccount, getResourceProvider(), new uj3(this, r1, (byte) 0), new xf3(r1, (byte) 2));
        vy0 i = zs8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = xsVar;
        i.S0 = (byte) 49;
        i.show();
        vy0[] vy0VarArr = {i};
        i.I(vxb.b5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        bm3 bm3Var;
        if (this.H3.c()) {
            return false;
        }
        return this.T0 != 3 || (bm3Var = this.A0) == null || bm3Var.getVisibility() != 0 || this.A0.L <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.H3.c()) {
            return super.closeLastFragment();
        }
        this.H3.a();
        ul3 ul3Var = this.D0;
        if (ul3Var == null) {
            return true;
        }
        ul3Var.S();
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
        xyb.l(e30Var, 3, vxb.n8, getResourceProvider());
        xyb.a(e30Var, vxb.t8, getResourceProvider(), true);
        xyb.l(e30Var, 1, vxb.p8, getResourceProvider());
        xyb.b(e30Var, vxb.s8, getResourceProvider(), true);
        if (e30Var.A1 == null) {
            c6 c6Var = new c6(e30Var, e30Var.getContext(), e30Var.K0, e30Var.P0);
            e30Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            e30Var.addView(e30Var.A1);
        }
        e30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(bm.M(4.0f));
        e30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-bm.M(3.0f));
        if (!this.inPreviewMode && (!bm.R1() || this.Y2 == 0 || G3())) {
            return e30Var;
        }
        e30Var.setOccupyStatusBar(false);
        return e30Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bd0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c23  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c4c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c8e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ca4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0ccd  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d84  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0de2  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e27  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0d9e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c54  */
    /* JADX WARN: Type inference failed for: r0v178, types: [ag9, jm3] */
    /* JADX WARN: Type inference failed for: r0v27, types: [ac2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r3v18, types: [n7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v284, types: [android.view.ViewGroup, t7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v22, types: [tm0] */
    /* JADX WARN: Type inference failed for: r5v41, types: [ag9, jm3] */
    /* JADX WARN: Type inference failed for: r5v42, types: [ag9, jm3] */
    /* JADX WARN: Type inference failed for: r5v43, types: [androidx.recyclerview.widget.RecyclerView, jm3] */
    /* JADX WARN: Type inference failed for: r9v45, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        byte b;
        float f;
        float f2;
        gw1 gw1Var;
        bm3 bm3Var;
        am3 am3Var;
        am3 am3Var2;
        qm3 qm3Var;
        hm3 hm3Var;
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
        bm.f3(new jh1(context2, b2));
        this.P1 = null;
        this.N1 = null;
        this.O1 = null;
        this.S1 = null;
        this.L1 = null;
        s6 x = this.actionBar.x();
        x.setTranslationX(-bm.M(5.0f));
        t7 a = x.a(0, R.drawable.outline_header_search);
        a.N();
        this.k0 = a;
        a.setOnClickListener(new rj3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.T0 == 2 || (G3() && o3(this.currentAccount, this.T0, this.Y2, false).isEmpty())) {
            this.k0.setVisibility(8);
        }
        this.k0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.n2 && this.p2 == null && this.Y2 == 0 && this.a3 == 0) {
            int i2 = vxb.n8;
            int themedColor = getThemedColor(i2);
            int i3 = vxb.p8;
            t7 t7Var = new t7(context2, themedColor, getThemedColor(i3));
            this.n0 = t7Var;
            t7Var.setText(fi6.L0(2131751313).toUpperCase());
            if (this.n0.getTextView() != null) {
                xyb.X(this.n0.getTextView(), i3, getResourceProvider());
            }
            t7 t7Var2 = this.n0;
            xyb.R(t7Var2, t7Var2.getBackground(), null, xyb.M(i2), getResourceProvider());
            this.actionBar.addView(this.n0, x2f.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.n0.setOnClickListener(new rj3(this, b4));
            this.n0.setAlpha(0.0f);
            this.n0.setVisibility(8);
            this.o0 = new e69(context2);
            c8 c8Var = new c8(this.resourceProvider, context2, false, true);
            this.p0 = c8Var;
            c8Var.setItemHeight(56);
            this.p0.k(fi6.L0(2131748323), 0, this.o0);
            this.p0.setContentDescription(fi6.L0(2131746243));
            t7 a2 = x.a(1, R.drawable.outline_header_lock_24);
            this.g0 = a2;
            a2.setContentDescription(fi6.L0(2131754808));
            ?? c = x.c(3, new ColorDrawable(0));
            this.h0 = c;
            lt3 lt3Var = new lt3(context2, this.currentAccount);
            this.i0 = lt3Var;
            c.addView(lt3Var);
            this.h0.setContentDescription(fi6.L0(2131751302));
            this.h0.setVisibility(8);
            x5(false, false);
        }
        am3 am3Var3 = new am3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.Y = am3Var3;
        am3Var3.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        if (this.T0 == 0) {
            t7 a3 = x.a(-47, R.drawable.avd_speed);
            this.m0 = a3;
            bm.E2(a3);
            this.m0.setOnClickListener(new rj3(this, b3));
            this.Y.a(this.m0);
            this.Y.updateColors();
        }
        byte b6 = 5;
        this.Y.setCloseButtonOnClickListener(new xj3(this, b6));
        this.Y.r.setOnFocusChangeListener(new cu0(this, b6));
        ?? r3 = this.Y.r;
        byte b7 = 10;
        l5a l5aVar = new l5a(r3, new y20(this, b7));
        this.Z = l5aVar;
        r3.addTextChangedListener(l5aVar);
        this.Y.setSearchFiltersListener(new rl3(this));
        this.Z.a();
        if (this.T0 == 0) {
            t7 a4 = x.a(4, R.drawable.ic_ab_other);
            this.l0 = a4;
            a4.setContentDescription(fi6.L0(2131754834));
            this.l0.setOnClickListener(new rj3(this, (byte) 9));
            this.l0.setOnLongClickListener(new wj3(this, b5));
        }
        this.k0.setSearchFieldHint(fi6.L0(2131745476));
        this.k0.setContentDescription(fi6.L0(2131745476));
        if (this.n2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.T0;
            if (i4 == 16) {
                this.actionBar.setTitle(fi6.L0(2131753087));
            } else if (this.O0) {
                this.actionBar.setTitle(fi6.L0(2131745892));
            } else if (this.P0) {
                this.actionBar.setTitle(fi6.L0(2131746071));
            } else if (i4 == 3 && this.h2 == null) {
                this.actionBar.setTitle(fi6.L0(2131750529));
            } else if (i4 == 10) {
                this.actionBar.setTitle(fi6.L0(2131745302));
            } else if (i4 == 14) {
                boolean z = this.C2;
                if (!z || this.B2 || this.x2 || this.A2) {
                    boolean z2 = this.B2;
                    if (!z2 || z || this.x2 || this.A2) {
                        boolean z3 = this.x2;
                        if (z3 && !z2 && !z && !this.A2) {
                            this.actionBar.setTitle(fi6.L0(2131752084));
                        } else if (!this.A2 || z2 || z || z3) {
                            this.actionBar.setTitle(fi6.L0(2131745303));
                        } else {
                            this.actionBar.setTitle(fi6.L0(2131752094));
                        }
                    } else {
                        this.actionBar.setTitle(fi6.L0(2131752069));
                    }
                } else {
                    this.actionBar.setTitle(fi6.L0(2131752096));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.H;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(fi6.L0(2131752096));
                        } else {
                            aVar.setTitle(fi6.L0(2131752069));
                        }
                    } else {
                        this.actionBar.setTitle(fi6.L0(2131752069));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(fi6.L0(2131752094));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(fi6.L0(2131752084));
                    } else {
                        aVar2.setTitle(fi6.L0(2131745303));
                    }
                }
            }
            xyb.h(vxb.X5, getResourceProvider(), this.actionBar);
        } else {
            if (this.p2 != null || this.Y2 != 0 || this.a3 != 0) {
                ?? r4 = this.actionBar;
                pe0 pe0Var = new pe0(false);
                this.g1 = pe0Var;
                r4.setBackButtonDrawable(pe0Var);
            }
            if (this.Y2 != 0) {
                this.actionBar.setTitle(fi6.L0(2131754121));
            } else if (this.a3 != 0) {
                this.actionBar.setTitle(ri3.l(this.b3));
                this.actionBar.setAdditionalTextLeft(bm.M(28.0f));
                this.e3 = new ad0(this.b3);
                mf0 mf0Var = new mf0(getContext());
                this.d3 = mf0Var;
                mf0Var.setRoundRadius(bm.M(11.0f));
                this.d3.g(this.b3, this.e3);
                this.actionBar.addView(this.d3, x2f.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                om omVar = new om(bm.M(26.0f), null);
                this.F3 = omVar;
                omVar.a = true;
                Drawable e = o40.e(context2, R.drawable.telegram_logo_2);
                this.E3 = e;
                e.setBounds(0, bm.M(2.0f), this.E3.getIntrinsicWidth(), this.E3.getIntrinsicHeight() + bm.M(2.0f));
                Drawable drawable = this.E3;
                int themedColor2 = getThemedColor(vxb.Pl);
                this.D4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.E3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.Q(spannableStringBuilder, this.F3);
                C5(wkc.h(this.currentAccount).f(), false);
            }
            if (this.Y2 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new xj3(this, (byte) 6));
        int i5 = this.T0;
        if (((i5 == 0 && !this.n2) || i5 == 3) && this.Y2 == 0 && this.a3 == 0 && TextUtils.isEmpty(this.p2)) {
            bm3 bm3Var2 = new bm3(this, context2, this.resourceProvider);
            this.A0 = bm3Var2;
            bm3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.A0.setDelegate(new em3(this, context2));
        }
        int i6 = 17;
        if (this.t2 && wkc.c() > 1) {
            this.F1 = x.f(11, 0, bm.M(56.0f));
            ad0 ad0Var = new ad0();
            ad0Var.s(bm.M(12.0f));
            mf0 mf0Var2 = new mf0(context2);
            mf0Var2.setRoundRadius(bm.M(18.0f));
            this.F1.addView(mf0Var2, x2f.e(36, 36, 17));
            this.F1.setOnClickListener(new rj3(this, b7));
            this.F1.setOnLongClickListener(new wj3(this, (byte) 2));
            TLRPC.User f3 = getUserConfig().f();
            ad0Var.q(f3);
            ImageReceiver imageReceiver = mf0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            mf0Var2.k(qt5.m(i7, 1, f3), "50_50", qt5.n(f3), "50_50", (f3 == null || (userProfilePhoto = f3.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? ad0Var : r9, f3);
        }
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 13));
        gm3 gm3Var = new gm3(this, context2);
        this.fragmentView = gm3Var;
        this.z4 = new fk3(this, gm3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.Y2 == 0 && this.a3 == 0 && (((i = this.T0) == 0 && !this.n2) || i == 3)) ? 2 : 1;
        this.f0 = new mm3[i8];
        int i9 = 0;
        while (true) {
            byte b8 = 12;
            if (i9 >= i8) {
                break;
            }
            mm3 mm3Var = new mm3(this, context2);
            gm3Var.addView(mm3Var, x2f.c(-1.0f, -1));
            mm3Var.s = this.T0;
            this.f0[i9] = mm3Var;
            oo4 oo4Var = new oo4(context2);
            mm3Var.x = oo4Var;
            oo4Var.setViewType(7);
            mm3Var.x.setVisibility(8);
            mm3Var.addView(mm3Var.x, x2f.e(-2, -2, i6));
            jm3 jm3Var = new jm3(this, context2, mm3Var);
            mm3Var.a = jm3Var;
            this.glassEngine.b(jm3Var);
            jm3 jm3Var2 = mm3Var.a;
            mm3Var.b = new kq(jm3Var2);
            jm3Var2.setAllowStopHeaveOperations(true);
            mm3Var.a.setAccessibilityEnabled(r11);
            mm3Var.a.w1(r11, true);
            mm3Var.a.setClipToPadding(r11);
            mm3Var.a.setPivotY(0.0f);
            if (this.T0 == 15) {
                xyb.h(vxb.U6, getResourceProvider(), mm3Var.a);
            }
            mm3Var.y = new mk3(mm3Var.a, mm3Var);
            mm3Var.a.setVerticalScrollBarEnabled(true);
            mm3Var.a.setInstantClick(true);
            ok3 ok3Var = new ok3(this, mm3Var);
            mm3Var.c = ok3Var;
            ok3Var.i1(1);
            mm3Var.a.setLayoutManager(mm3Var.c);
            mm3Var.a.setVerticalScrollbarPosition(fi6.a0 ? 1 : 2);
            mm3Var.addView(mm3Var.a, x2f.c(-1.0f, -1));
            mm3Var.a.setOnItemClickListener(new l92((Object) this, (Object) mm3Var, (byte) 25));
            mm3Var.a.setOnItemLongClickListener(new vj2(this, mm3Var, r11, (byte) 23));
            mm3Var.f = new lm3(this, mm3Var);
            mm3Var.E = new ef9(mm3Var.a, r11);
            w06 w06Var = new w06(mm3Var.f);
            mm3Var.e = w06Var;
            w06Var.h(mm3Var.a);
            mm3Var.a.setOnScrollListener(new qk3(this, mm3Var));
            mm3Var.w = doa.m1 ? (byte) 2 : r11;
            if (mm3Var.n == null && this.Y2 == 0 && this.a3 == 0) {
                mm3Var.n = new rk3(fi6.L0(2131754715), fi6.L0(2131754717), mm3Var);
                boolean y3 = y3();
                rk3 rk3Var = mm3Var.n;
                if (y3) {
                    rk3Var.g();
                } else {
                    rk3Var.b();
                }
                mm3Var.n.X = mm3Var.w != 0 ? true : r11;
            }
            gm3 gm3Var2 = gm3Var;
            int i10 = i9;
            int i11 = i8;
            sk3 sk3Var = new sk3(this, this, context, mm3Var.s, this.Y2, this.n2, arrayList, this.currentAccount, this.H, mm3Var);
            context2 = context;
            mm3Var.d = sk3Var;
            sk3Var.L = mm3Var.a;
            sk3Var.R = this.v2;
            if (mm3Var.s == 3) {
                sk3Var.n = getMessagesController().l5() && (hm3Var = this.E2) != null && hm3Var.G();
            }
            if (bm.R1()) {
                long j = this.r2.a;
                if (j != 0) {
                    mm3Var.d.s = j;
                }
            }
            sk3 sk3Var2 = mm3Var.d;
            sk3Var2.M = mm3Var.n;
            mm3Var.a.setAdapter(sk3Var2);
            mm3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? mm3Var.x : null);
            h27 h27Var = new h27(mm3Var.a, mm3Var.c);
            mm3Var.r = h27Var;
            h27Var.c = true;
            h27Var.d = true;
            h27Var.h = new sj3(this, b8);
            if (i10 != 0) {
                this.f0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            gm3Var = gm3Var2;
            i8 = i11;
            i6 = 17;
            r11 = 0;
        }
        gm3 gm3Var3 = gm3Var;
        byte b9 = 3;
        pm3 pm3Var = new pm3(context2);
        this.M1 = pm3Var;
        int i12 = vxb.X5;
        pm3Var.setColor(vxb.t0(i12));
        gm3Var3.addView(this.M1, x2f.e(-1, 100, 48));
        this.C0 = gm3Var3.getChildCount();
        y4a y4aVar = new y4a((Activity) getContext());
        this.a0 = y4aVar;
        gm3Var3.addView(y4aVar, x2f.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        y4a y4aVar2 = this.a0;
        xm0 n = g4e.n(this.resourceProvider);
        ?? r5 = this.x4;
        rm0 b10 = r5.b(y4aVar2, n);
        zs8.s(b10, bm.M(18.0f), 6.666f);
        this.a0.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
        this.a0.setBlurredBackground(b10);
        pl4 pl4Var = new pl4(getParentActivity(), null);
        this.c0 = pl4Var;
        pl4Var.setPadding(0, bm.M(3.0f), 0, bm.M(3.0f));
        pl4 pl4Var2 = this.c0;
        pl4Var2.j3 = false;
        pl4Var2.setOnItemClickListener(new tj3(this, b2));
        this.a0.addView(this.c0, x2f.e(-1, -1, 48));
        tt4 tt4Var = new tt4(this.resourceProvider, context2, true);
        this.v0 = tt4Var;
        tt4Var.setContentDescription(fi6.L0(2131744115));
        this.v0.setImageResource(R.drawable.outline_fab_story_24);
        this.v0.setOnClickListener(new rj3(this, (byte) 19));
        gm3Var3.addView(this.v0, tt4.c());
        tt4 tt4Var2 = new tt4(context2, this.resourceProvider);
        this.u0 = tt4Var2;
        gm3Var3.addView(tt4Var2, tt4.b());
        this.u0.setOnClickListener(new rj3(this, (byte) 28));
        if (!G3() && this.T0 == 0 && ij7.s1(this.currentAccount).a4.getBoolean("storyhint", true)) {
            sm5 sm5Var = new sm5(context2, 2);
            sm5Var.r(8.0f);
            sm5Var.d = 8000L;
            sm5Var.j(true);
            sm5Var.h = bm.M(165.0f);
            sm5Var.q(true);
            sm5Var.u(bm.J2(fi6.L0(2131744272), nlb.l(context2), "%s"));
            sm5Var.o(1.0f, -40.0f);
            sm5Var.i(getThemedColor(vxb.oj));
            sm5Var.r0 = new xj3(this, (byte) 13);
            this.q0 = sm5Var;
            gm3Var3.addView(sm5Var, x2f.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        }
        D5();
        this.b0 = null;
        if (this.n2 || this.T0 != 0) {
            b = 4;
            f = 72.0f;
            if (this.T0 == 3 || e3()) {
                ac2 ac2Var = new ac2(context2);
                this.A1 = ac2Var;
                ac2Var.setClipChildren(false);
                ?? r0 = this.A1;
                mdd mddVar = this.w;
                r0.setWindowInsetsProvider(mddVar);
                ac2 ac2Var2 = this.A1;
                ac2Var2.setInputIslandBubbleDrawable(r5.b(ac2Var2, g4e.n(this.resourceProvider)));
                ac2 ac2Var3 = this.A1;
                ac2Var3.setUnderKeyboardBackgroundDrawable(this.v4.b(ac2Var3, g4e.n(this.resourceProvider)));
                an0 an0Var = new an0(this.y4.b(this.A1, null));
                if (!doa.f() || we6.e(262144)) {
                    an0Var.b(bm.M(72.0f), true);
                }
                this.A1.setBackgroundWithFadeDrawable(an0Var);
                FrameLayout inputIslandBubbleContainer = this.A1.getInputIslandBubbleContainer();
                this.B1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.C1 = this.A1.getInAppKeyboardBubbleContainer();
                vk3 vk3Var = this.D1;
                if (vk3Var != null) {
                    vk3Var.f1();
                }
                vk3 vk3Var2 = new vk3(this, getParentActivity(), gm3Var3);
                this.D1 = vk3Var2;
                vk3Var2.setInAppInsetsController(mddVar);
                this.D1.i6 = false;
                gm3Var3.setClipChildren(false);
                gm3Var3.setClipToPadding(false);
                vk3 vk3Var3 = this.D1;
                vk3Var3.getClass();
                vk3Var3.X2 = !bm.E && ((gw1Var = vk3Var3.E3) == null || !gw1Var.isInBubbleMode());
                this.D1.F1(false, false, false);
                this.D1.Q1(true, false);
                this.D1.o2.setPadding(0, bm.M(1.0f), bm.M(20.0f), 0);
                f2 = 0.0f;
                this.D1.getSendButton().setAlpha(0.0f);
                this.D1.setViewParentForEmoji(this.C1);
                this.B1.addView(this.D1, x2f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                gm3Var3.addView(this.A1.getFadeView(), x2f.c(-1.0f, -1));
                gm3Var3.addView(this.A1, x2f.c(-1.0f, -1));
                if (z3() || this.G2 != null || this.H2 != null) {
                    D2(this.b4);
                    this.b4 = null;
                }
                this.D1.setDelegate(new wk3(this));
                xk3 xk3Var = new xk3(this, context2, this.resourceProvider);
                this.E1 = xk3Var;
                int M = bm.M(52.0f);
                int M2 = bm.M(38.0f);
                xk3Var.L = M;
                xk3Var.M = M2;
                xk3 xk3Var2 = this.E1;
                float M3 = bm.M(7.0f);
                float M4 = bm.M(8.0f);
                xk3Var2.P = M3;
                xk3Var2.Q = M4;
                xk3 xk3Var3 = this.E1;
                xk3Var3.t0 = true;
                gm3Var3.addView(xk3Var3, x2f.e(ov7.u1, 50, 85));
                this.E1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.E1.setOnClickListener(new rj3(this, b));
                this.E1.setOnLongClickListener(new wj3(this, (byte) 0));
                this.E1.setVisibility(8);
                this.E1.setScaleX(0.2f);
                this.E1.setScaleY(0.2f);
                this.E1.setAlpha(0.0f);
                ms9.o(this.G1, bm.M(12.0f));
                bm3Var = this.A0;
                if (bm3Var != null) {
                    rm0 b11 = r5.b(bm3Var, g4e.r(this.resourceProvider));
                    zs8.s(b11, bm.M(18.0f), 6.666f);
                    this.A0.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
                    this.A0.setBlurredBackground(b11);
                    this.A0.l(new xj3(this, (byte) 2), new xj3(this, b));
                    gm3Var3.addView(this.A0, x2f.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                am3Var = this.Y;
                if (am3Var != null) {
                    am3Var.setupBlurredBackground(r5.b(am3Var, g4e.n(this.resourceProvider)));
                }
                cl3 cl3Var = new cl3(this, context2, this, this.currentAccount, G3() ? 1 : 0);
                this.F0 = cl3Var;
                cl3Var.setActionBar(this.actionBar);
                this.F0.setMenuItemsOffset(!G3() ? bm.M(68.0f) : bm.O(16.66f));
                cl3 cl3Var2 = this.F0;
                cl3Var2.m0 = false;
                cl3Var2.setVisibility(8);
                this.N = false;
                this.M = false;
                this.L = false;
                if (this.n2 && this.T0 == 3) {
                    ij7.s1(this.currentAccount).I1();
                }
                gm3Var3.addView(this.actionBar, x2f.c(-2.0f, -1));
                if (!this.n2) {
                    yn ynVar = new yn(context2);
                    this.G3 = ynVar;
                    gm3Var3.addView(ynVar, x2f.e(20, 20, 51));
                }
                am3Var2 = this.Y;
                if (am3Var2 != null) {
                    gm3Var3.addView(am3Var2, x2f.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.y0 = gm3Var3.getChildCount();
                UndoView[] undoViewArr = this.z0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.X) {
                    this.actionBar.getTitlesContainer().setTranslationX(bm.M(4.0f));
                    xyb.d(this.actionBar, vxb.Pl, getResourceProvider());
                }
                if (this.Y2 == 0 || this.a3 != 0) {
                    this.f0[0].a.setGlowColor(getThemedColor(i12));
                    xyb.b(this.actionBar, vxb.I8, getResourceProvider(), false);
                    xyb.a(this.actionBar, vxb.H8, getResourceProvider(), false);
                    this.actionBar.P(getThemedColor(vxb.K8), false);
                    this.actionBar.P(getThemedColor(vxb.L8), true);
                }
                if (!this.n2 && this.T0 == 0) {
                    wb wbVar = new wb((byte) 12, context2, this);
                    this.L0 = wbVar;
                    wbVar.setForeground(new ColorDrawable(hp2.o(getThemedColor(i12), 100)));
                    this.L0.setFocusable(false);
                    this.L0.setImportantForAccessibility(2);
                    this.L0.setOnClickListener(new rj3(this, (byte) 6));
                    this.L0.setVisibility(8);
                    gm3Var3.addView(this.L0, x2f.c(-1.0f, -1));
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
                    am3 am3Var4 = this.Y;
                    if (am3Var4 != null) {
                        am3Var4.setTranslationY(u3() + (-bm.M(36.0f)));
                    }
                } else {
                    l5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                a aVar3 = this.actionBar;
                gm3 gm3Var4 = (gm3) this.fragmentView;
                Objects.requireNonNull(gm3Var4);
                aVar3.setDrawBlurBackground(new ow2(gm3Var4, (byte) 24));
                this.H3 = new fl3(this, context2, gm3Var3, context2);
                t5(true, false);
                this.H3.setOpenProgress(f2);
                gm3Var3.addView(this.F0, x2f.c(81.0f, -1));
                gm3Var3.addView(this.H3, x2f.c(-1.0f, -1));
                this.G0 = new om3(context2);
                qm3Var = this.L1;
                if (qm3Var != null) {
                    gm3Var3.addView(qm3Var, x2f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.a3 != 0 && this.T0 != 3 && bf2.c(this.b3)) {
                    ip2 ip2Var = new ip2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) fi6.L0(2131751948));
                    spannableStringBuilder2.setSpan(ip2Var, 0, 1, 33);
                    o61 o61Var = new o61(context2, this.resourceProvider);
                    this.w0 = o61Var;
                    o61Var.f();
                    this.w0.setText(spannableStringBuilder2);
                    this.w0.setOnClickListener(new eh3(this, new de[1], b9));
                    q02 q02Var = new q02(getContext());
                    this.x0 = q02Var;
                    q02Var.setupColorKey(vxb.U6);
                    this.x0.setFadeZoneBottom(bm.M(f) + bm.n);
                    this.x0.setFadeHeightBottom(bm.M(24.0f));
                    gm3Var3.addView(this.x0, x2f.g());
                    gm3Var3.addView(this.w0, x2f.f(48.0f, -1, 80, bm.M(12.0f), 0, bm.M(12.0f), bm.M(12.0f) + bm.n));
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
                this.glassEngine.a = new sj3(this, (byte) 6);
                View view = this.fragmentView;
                sj3 sj3Var = new sj3(this, (byte) 7);
                WeakHashMap weakHashMap = jrc.a;
                brc.i(view, sj3Var);
                return this.fragmentView;
            }
        } else {
            qm3 qm3Var2 = new qm3(context2);
            this.L1 = qm3Var2;
            byte b12 = 17;
            qm3Var2.setOnAnimatedHeightChangedListener(new xj3(this, b12));
            rm0 a5 = r5.a(this.L1);
            a5.q(g4e.n(this.resourceProvider));
            a5.r(bm.M(7.0f));
            f = 72.0f;
            this.L1.setPadding(bm.M(11.0f), bm.M(21.0f), bm.M(11.0f), bm.M(21.0f));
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
            tk3 tk3Var = new tk3(this, context2, this, (byte) 0);
            this.H1 = tk3Var;
            this.I1.addView(tk3Var);
            tk3 tk3Var2 = new tk3(this, context2, this, (byte) 1);
            this.J1 = tk3Var2;
            this.K1.addView(tk3Var2);
            this.L1.setCallFragmentContextView(this.J1);
            mn3 mn3Var = new mn3(context2);
            this.O1 = mn3Var;
            mn3Var.setBackground(vxb.K0(false));
            r5();
            l81.e0(new nj3(this, (byte) 0));
            l81.n0(new la2(this, b12));
            this.L1.addView(this.O1);
            if (this.a3 != 0) {
                vq2 vq2Var = new vq2(this.resourceProvider, context2, true);
                this.S1 = vq2Var;
                vq2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, fi6.L0(2131751854), null, false);
                this.S1.setUnreadMode(true);
                this.S1.setBackground(vxb.K0(false));
                this.S1.setOnClickListener(new rj3(this, b9));
                this.L1.addView(this.S1);
                L2(false);
            }
        }
        f2 = 0.0f;
        bm3Var = this.A0;
        if (bm3Var != null) {
        }
        am3Var = this.Y;
        if (am3Var != null) {
        }
        cl3 cl3Var3 = new cl3(this, context2, this, this.currentAccount, G3() ? 1 : 0);
        this.F0 = cl3Var3;
        cl3Var3.setActionBar(this.actionBar);
        this.F0.setMenuItemsOffset(!G3() ? bm.M(68.0f) : bm.O(16.66f));
        cl3 cl3Var22 = this.F0;
        cl3Var22.m0 = false;
        cl3Var22.setVisibility(8);
        this.N = false;
        this.M = false;
        this.L = false;
        if (this.n2) {
            ij7.s1(this.currentAccount).I1();
        }
        gm3Var3.addView(this.actionBar, x2f.c(-2.0f, -1));
        if (!this.n2) {
        }
        am3Var2 = this.Y;
        if (am3Var2 != null) {
        }
        this.y0 = gm3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.z0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.X) {
        }
        if (this.Y2 == 0) {
        }
        this.f0[0].a.setGlowColor(getThemedColor(i12));
        xyb.b(this.actionBar, vxb.I8, getResourceProvider(), false);
        xyb.a(this.actionBar, vxb.H8, getResourceProvider(), false);
        this.actionBar.P(getThemedColor(vxb.K8), false);
        this.actionBar.P(getThemedColor(vxb.L8), true);
        if (!this.n2) {
            wb wbVar2 = new wb((byte) 12, context2, this);
            this.L0 = wbVar2;
            wbVar2.setForeground(new ColorDrawable(hp2.o(getThemedColor(i12), 100)));
            this.L0.setFocusable(false);
            this.L0.setImportantForAccessibility(2);
            this.L0.setOnClickListener(new rj3(this, (byte) 6));
            this.L0.setVisibility(8);
            gm3Var3.addView(this.L0, x2f.c(-1.0f, -1));
        }
        this.h1.setColor(getThemedColor(i12));
        this.s3 = false;
        if (this.p2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        a aVar32 = this.actionBar;
        gm3 gm3Var42 = (gm3) this.fragmentView;
        Objects.requireNonNull(gm3Var42);
        aVar32.setDrawBlurBackground(new ow2(gm3Var42, (byte) 24));
        this.H3 = new fl3(this, context2, gm3Var3, context2);
        t5(true, false);
        this.H3.setOpenProgress(f2);
        gm3Var3.addView(this.F0, x2f.c(81.0f, -1));
        gm3Var3.addView(this.H3, x2f.c(-1.0f, -1));
        this.G0 = new om3(context2);
        qm3Var = this.L1;
        if (qm3Var != null) {
        }
        if (this.a3 != 0) {
            ip2 ip2Var2 = new ip2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) fi6.L0(2131751948));
            spannableStringBuilder22.setSpan(ip2Var2, 0, 1, 33);
            o61 o61Var2 = new o61(context2, this.resourceProvider);
            this.w0 = o61Var2;
            o61Var2.f();
            this.w0.setText(spannableStringBuilder22);
            this.w0.setOnClickListener(new eh3(this, new de[1], b9));
            q02 q02Var2 = new q02(getContext());
            this.x0 = q02Var2;
            q02Var2.setupColorKey(vxb.U6);
            this.x0.setFadeZoneBottom(bm.M(f) + bm.n);
            this.x0.setFadeHeightBottom(bm.M(24.0f));
            gm3Var3.addView(this.x0, x2f.g());
            gm3Var3.addView(this.w0, x2f.f(48.0f, -1, 80, bm.M(12.0f), 0, bm.M(12.0f), bm.M(12.0f) + bm.n));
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
        this.glassEngine.a = new sj3(this, (byte) 6);
        View view2 = this.fragmentView;
        sj3 sj3Var2 = new sj3(this, (byte) 7);
        WeakHashMap weakHashMap2 = jrc.a;
        brc.i(view2, sj3Var2);
        return this.fragmentView;
    }

    public final void d3() {
        if (this.L1 != null) {
            float U1 = bm.U1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(U1);
            this.L1.setScaleY(U1);
            this.L1.setVisibility(0);
        }
    }

    public final /* synthetic */ void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ij7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new oo0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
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
    public final boolean d5(ji3 ji3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        int i;
        LinearLayout linearLayout;
        nm3 nm3Var;
        char c;
        long j3;
        ni7 ni7Var;
        boolean[] zArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        Object[] objArr;
        ?? r5;
        nm3 nm3Var2;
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
        nl3 nl3Var;
        c8 c8Var;
        boolean z6;
        final nm3 nm3Var3 = this;
        int i9 = ov7.s;
        boolean Y = bf2.Y(ji3Var.g2);
        byte b2 = 0;
        if (!ji3Var.V()) {
            long dialogId = ji3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = ji3Var.getMessageId();
            if (!ri3.B(dialogId)) {
                if (ri3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (nm3Var3.a3 == 0 || ((b = rr2.b(nm3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat M0 = nm3Var3.getMessagesController().M0(Long.valueOf(-dialogId));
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
                boolean z7 = nm3Var3.a3 == j && nm3Var3.getMessagesController().n4.Q0.f && nm3Var3.getMessagesController().N0 && nm3Var3.getMessagesController().I0 != null && nm3Var3.getMessagesController().I0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(nm3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    nl3 nl3Var2 = new nl3(nm3Var3.getParentActivity(), b2);
                    LinearLayout linearLayout3 = new LinearLayout(nm3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    nl3Var2.addView(linearLayout3);
                    int size = nm3Var3.getMessagesController().I0.size();
                    int i10 = 0;
                    c8 c8Var2 = null;
                    while (i10 < size) {
                        final ni7 ni7Var2 = (ni7) nm3Var3.getMessagesController().I0.get(i10);
                        if (ni7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                            final boolean a = ni7Var2.a(k5.a(nm3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList y0 = yk4.y0(nm3Var3, ni7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            c8 c8Var3 = new c8(2, null, nm3Var3.getParentActivity(), false, false);
                            c8Var3.setChecked(a);
                            String str = ni7Var2.b;
                            TextPaint paint = c8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            i7 = size;
                            Spannable E5 = xa7.E5(oy3.m(str, paint.getFontMetricsInt(), false, null, 0), ni7Var2.c, c8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            c8Var3.setEmojiCacheType(ni7Var2.n ? 26 : 0);
                            c8Var3.k(E5, 0, new lr4(nm3Var3.getParentActivity(), R.drawable.msg_folders, ni7Var2.m));
                            c8Var3.getTextView().setEmojiColor(nm3Var3.getThemedColor(vxb.xi));
                            c8Var3.setMinimumWidth(ov7.p2);
                            z5 = Y;
                            i8 = i10;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            arrayList2 = arrayList4;
                            nl3Var = nl3Var2;
                            c8Var = c8Var3;
                            z6 = z7;
                            dialogId = j5;
                            c8Var.setOnClickListener(new View.OnClickListener() { // from class: gk3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    ni7 ni7Var3 = ni7Var2;
                                    LongSparseIntArray longSparseIntArray = ni7Var3.j;
                                    nm3 nm3Var4 = nm3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = y0;
                                    long j7 = j5;
                                    if (z8) {
                                        ni7Var3.h.remove(Long.valueOf(j7));
                                        ni7Var3.i.add(Long.valueOf(j7));
                                        kj4.A0(ni7Var3, ni7Var3.g, ni7Var3.b, ni7Var3.c, ni7Var3.n, ni7Var3.m, ni7Var3.h, ni7Var3.i, longSparseIntArray, false, false, true, true, false, nm3Var4, null);
                                        nm3Var4.w3().k(j7, 21, Integer.valueOf(arrayList6.size()), ni7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                ni7Var3.i.remove(arrayList6.get(i11));
                                            }
                                            ni7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            kj4.A0(ni7Var3, ni7Var3.g, ni7Var3.b, ni7Var3.c, ni7Var3.n, ni7Var3.m, ni7Var3.h, ni7Var3.i, longSparseIntArray, false, false, true, true, false, nm3Var4, null);
                                            ni7Var3 = ni7Var3;
                                        }
                                        nm3Var4.w3().k(j6, 20, Integer.valueOf(arrayList5.size()), ni7Var3, null, null);
                                    }
                                    nm3Var4.A3(true);
                                    nm3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(c8Var);
                            nm3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            nl3Var2 = nl3Var;
                            c8Var2 = c8Var;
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
                        c8Var = c8Var2;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        nl3Var = nl3Var2;
                        z6 = z7;
                        dialogId = j5;
                        nm3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        nl3Var2 = nl3Var;
                        c8Var2 = c8Var;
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
                    c8 c8Var4 = c8Var2;
                    i = 8;
                    nl3 nl3Var3 = nl3Var2;
                    if (c8Var4 != null) {
                        c8Var4.o(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    } else {
                        l8 l8Var = new l8(vxb.B8, getResourceProvider(), getParentActivity());
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        c8 c8Var5 = new c8(getParentActivity(), true, false);
                        c8Var5.k(fi6.M0(2131753742, null), R.drawable.ic_ab_back, null);
                        c8Var5.setMinimumWidth(ov7.p2);
                        c8Var5.setOnClickListener(new vh3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr6, (byte) 1));
                        linearLayout2.addView(c8Var5);
                        linearLayout2.addView(l8Var, x2f.o(-1, 8));
                        linearLayout2.addView(nl3Var3);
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
                    c8 c8Var6 = new c8(getParentActivity(), true, false);
                    c8Var6.k(fi6.M0(2131750771, null), R.drawable.msg_addfolder, null);
                    c8Var6.setMinimumWidth(ov7.p2);
                    c8Var6.setOnClickListener(new eh3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new ow2(objArr3, (byte) 25));
                }
                if (z) {
                    nm3Var = this;
                    c = 0;
                } else {
                    c8 c8Var7 = new c8(getParentActivity(), !z2, false);
                    if (ji3Var.getHasUnread()) {
                        c8Var7.k(fi6.M0(2131748399, null), R.drawable.msg_markread, null);
                    } else {
                        c8Var7.k(fi6.M0(2131748398, null), R.drawable.msg_markunread, null);
                    }
                    c8Var7.setMinimumWidth(ov7.p2);
                    nm3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    c8Var7.setOnClickListener(new xg(nm3Var, ji3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) nm3Var.getMessagesController().T.f(dialogId);
                int i11 = nm3Var.f0[c].s;
                boolean z8 = (i11 == 7 || i11 == i) && (!nm3Var.actionBar.C() || nm3Var.actionBar.D(null));
                if (z8) {
                    j3 = dialogId;
                    ni7Var = nm3Var.getMessagesController().N[nm3Var.f0[0].s == i ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    ni7Var = null;
                }
                if (nm3Var.I3(dialog)) {
                    zArr = zArr2;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    objArr = objArr3;
                    r5 = 0;
                } else {
                    ArrayList W0 = nm3Var.getMessagesController().W0(nm3Var.Y2);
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
                            if (!nm3Var.I3(dialog2)) {
                                i6 = size2;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                                objArr2 = objArr3;
                                if (!nm3Var.getMessagesController().G2(dialog2.id, false)) {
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
                                if (ri3.B(dialog2.id)) {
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
                    if (dialog == null || nm3Var.I3(dialog)) {
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                    } else {
                        boolean B = ri3.B(j3);
                        int i15 = !B ? 1 : 0;
                        if (ni7Var == null || !ni7Var.h.contains(Long.valueOf(j3))) {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 0;
                        } else {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 1;
                        }
                    }
                    int f = (!z4 || ni7Var == null) ? (nm3Var.Y2 == 0 && ni7Var == null) ? nm3Var.getUserConfig().p() ? nm3Var.getMessagesController().n4.h1.f() : nm3Var.getMessagesController().n4.g1.f() : nm3Var.getUserConfig().p() ? nm3Var.getMessagesController().g3 : nm3Var.getMessagesController().f3 : 100 - ni7Var.h.size();
                    boolean z9 = i4 + i14 <= f && (i5 + i13) - i3 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                    objArr = objArr2;
                }
                if (zArr[r5]) {
                    c8 c8Var8 = new c8(nm3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (nm3Var.I3(dialog)) {
                        c8Var8.k(fi6.M0(2131743402, null), R.drawable.msg_unpin, null);
                    } else {
                        c8Var8.k(fi6.M0(2131746887, null), R.drawable.msg_pin, null);
                    }
                    c8Var8.setMinimumWidth(ov7.p2);
                    long j7 = j3;
                    hp0 hp0Var = new hp0(nm3Var, ni7Var, dialog, j7, (byte) 2);
                    nm3Var2 = nm3Var;
                    j4 = j7;
                    c8Var8.setOnClickListener(hp0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var8);
                } else {
                    nm3Var2 = nm3Var;
                    j4 = j3;
                }
                if (ri3.D(j4) && klc.D(nm3Var2.getMessagesController().X1(Long.valueOf(j4)))) {
                    z3 = true;
                    i2 = 0;
                } else {
                    c8 c8Var9 = new c8(nm3Var2.getParentActivity(), false, false);
                    if (nm3Var2.getMessagesController().p2(j4, 0L, null)) {
                        c8Var9.k(fi6.M0(2131743407, null), R.drawable.msg_unmute, null);
                    } else {
                        c8Var9.k(fi6.M0(2131748025, null), R.drawable.msg_mute, null);
                    }
                    c8Var9.setMinimumWidth(ov7.p2);
                    z3 = true;
                    c8Var9.setOnClickListener(new wz(nm3Var2, j4, true ? 1 : 0));
                    i2 = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var9);
                }
                if (z) {
                    if (nm3Var2.p2 != null) {
                        nm3Var2.getNotificationCenter().k(i9, new Object[i2]);
                    }
                    nm3Var2.N4();
                    nm3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    nm3 nm3Var4 = new nm3(bundle2);
                    Point point = bm.q;
                    if (point.x > point.y) {
                        objArr[0] = nm3Var4;
                        nm3Var2.presentFragmentAsPreview(nm3Var4);
                        return false;
                    }
                    objArr[0] = nm3Var4;
                    nm3Var2.presentFragmentAsPreviewWithMenu(nm3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                    return false;
                }
                c8 c8Var10 = new c8(nm3Var2.getParentActivity(), i2, z3);
                c8Var10.setIconColor(nm3Var2.getThemedColor(vxb.j7));
                int i16 = vxb.k7;
                c8Var10.setTextColor(nm3Var2.getThemedColor(i16));
                c8Var10.i(0.12f, i16);
                c8Var10.k(fi6.M0(2131751557, null), R.drawable.msg_delete, null);
                c8Var10.setMinimumWidth(ov7.p2);
                c8Var10.setOnClickListener(new eh3(nm3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var10);
                if (!nm3Var2.getMessagesController().C(bundle, nm3Var2, null, null)) {
                    return false;
                }
                if (nm3Var2.p2 != null) {
                    nm3Var2.getNotificationCenter().k(i9, new Object[0]);
                }
                nm3Var2.N4();
                nm3Var2.parentLayout.setHighlightActionButtons(true);
                gw1 gw1Var = new gw1(bundle);
                Point point2 = bm.q;
                if (point2.x > point2.y) {
                    objArr[0] = gw1Var;
                    nm3Var2.presentFragmentAsPreview(gw1Var);
                    return true;
                }
                objArr[0] = gw1Var;
                nm3Var2.presentFragmentAsPreviewWithMenu(gw1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                gw1Var.la = true;
                try {
                    gw1Var.p1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (ji3Var.getCurrentDialogFolderId() == 1) {
            C4(ji3Var);
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:437:0x05a9, code lost:
    
        if (bf2.S(r1.K0, r11) == false) goto L368;
     */
    /* JADX WARN: Removed duplicated region for block: B:379:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:385:? A[RETURN, SYNTHETIC] */
    @Override // kv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        int i3;
        ni7 ni7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z2;
        z5a z5aVar;
        z5a z5aVar2;
        int i5;
        boolean z3;
        byte b = 2;
        int i6 = 0;
        if (i == ov7.r) {
            if (this.f0 == null || this.U1) {
                return;
            }
            int i7 = 0;
            while (true) {
                mm3[] mm3VarArr = this.f0;
                if (i7 >= mm3VarArr.length) {
                    break;
                }
                mm3 mm3Var = mm3VarArr[i7];
                boolean J4 = J4(mm3Var);
                if (this.B3 && J4) {
                    bm.g3(new g33(this, mm3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    P4(mm3Var);
                }
                i7++;
            }
            bm3 bm3Var = this.A0;
            if (bm3Var != null && bm3Var.getVisibility() == 0) {
                this.A0.d();
            }
            G5(-1, true);
            this.B3 = false;
            return;
        }
        if (i == ov7.v5) {
            H5(0, true);
            mm3[] mm3VarArr2 = this.f0;
            if (mm3VarArr2 != null) {
                int length2 = mm3VarArr2.length;
                while (i6 < length2) {
                    mm3 mm3Var2 = mm3VarArr2[i6];
                    if (mm3Var2.getVisibility() == 0 && J4(mm3Var2)) {
                        xj3 xj3Var = this.T3;
                        bm.r(xj3Var);
                        bm.g3(xj3Var, 100L);
                        return;
                    }
                    i6++;
                }
                return;
            }
            return;
        }
        if (i == ov7.V) {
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
                mm3[] mm3VarArr3 = this.f0;
                if (i6 >= mm3VarArr3.length) {
                    return;
                }
                P4(mm3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == ov7.f2) {
                bm3 bm3Var2 = this.A0;
                if (bm3Var2 == null || bm3Var2.getVisibility() != 0) {
                    return;
                }
                bm3 bm3Var3 = this.A0;
                int defaultTabId = bm3Var3.getDefaultTabId();
                cv cvVar = bm3Var3.G;
                ArrayList arrayList2 = bm3Var3.h;
                int i8 = bm3Var3.n0.get(defaultTabId, -1);
                if (i8 < 0 || i8 >= arrayList2.size()) {
                    return;
                }
                zj4 zj4Var = (zj4) arrayList2.get(i8);
                if (zj4Var.d == bm3Var3.K.N(zj4Var.a) || bm3Var3.K.N(zj4Var.a) < 0) {
                    return;
                }
                cvVar.m1();
                if (bm3Var3.o0.get(i8) != zj4Var.a(true) || bm3Var3.j0) {
                    bm3Var3.j0 = true;
                    bm3Var3.requestLayout();
                    cvVar.setItemAnimator(bm3Var3.u0);
                    t82 t82Var = bm3Var3.J;
                    if (t82Var != null) {
                        t82Var.f();
                    }
                    bm3Var3.N = 0;
                    zj4 e = bm3Var3.e();
                    if (e != null) {
                        e.b(fi6.M0(2131750766, null));
                    }
                    int size = arrayList2.size();
                    while (i6 < size) {
                        bm3Var3.N = ms9.v(24.0f, ((zj4) arrayList2.get(i6)).a(true), bm3Var3.N);
                        i6++;
                    }
                    return;
                }
                return;
            }
            if (i == ov7.e5) {
                H5(0, true);
                return;
            }
            if (i == ov7.d5) {
                H5(0, true);
                return;
            }
            if (i == ov7.n4) {
                if (this.f0 != null) {
                    int i9 = 0;
                    while (true) {
                        mm3[] mm3VarArr4 = this.f0;
                        if (i9 >= mm3VarArr4.length) {
                            break;
                        }
                        jm3 jm3Var = mm3VarArr4[i9].a;
                        if (jm3Var != null) {
                            for (int i10 = 0; i10 < jm3Var.getChildCount(); i10++) {
                                View childAt = jm3Var.getChildAt(i10);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i9++;
                    }
                }
                bm3 bm3Var4 = this.A0;
                if (bm3Var4 != null) {
                    bm3Var4.getTabsContainer().m1();
                    return;
                }
                return;
            }
            if (i == ov7.N4) {
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.r(true);
                    return;
                }
                return;
            }
            if (i == ov7.F4) {
                x5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                H5(num.intValue(), true);
                bm3 bm3Var5 = this.A0;
                if (bm3Var5 != null && bm3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i11 = ij7.w5;
                    if ((intValue & 256) != 0) {
                        this.A0.d();
                    }
                }
                if (this.a3 != 0) {
                    int intValue2 = num.intValue();
                    int i12 = ij7.w5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.a3));
                        this.b3 = M0;
                        this.actionBar.setTitle(ri3.l(M0));
                        this.d3.g(this.b3, this.e3);
                    }
                }
                if (this.f0 != null) {
                    while (i6 < this.f0.length) {
                        int intValue3 = num.intValue();
                        int i13 = ij7.w5;
                        if ((intValue3 & 4) != 0) {
                            this.f0[i6].d.P(true);
                        }
                        i6++;
                    }
                }
                C5(wkc.h(i2).f(), true);
                return;
            }
            int i14 = ov7.J2;
            boolean[] zArr = G4;
            if (i == i14) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == ov7.a0) {
                H5(0, true);
                return;
            }
            if (i == ov7.N) {
                if (this.f0 == null || this.U1) {
                    return;
                }
                tt4 tt4Var = this.u0;
                if (tt4Var != null) {
                    z3 = tt4Var.getProgressVisible();
                    this.u0.b.a(false, true);
                } else {
                    z3 = false;
                }
                for (mm3 mm3Var3 : this.f0) {
                    mm3Var3.d.e = false;
                }
                if (z3) {
                    U4(0.0f);
                    ValueAnimator valueAnimator = this.e0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.d0, 1.0f).setDuration(250L);
                    this.e0 = duration;
                    duration.setInterpolator(f73.f);
                    this.e0.addUpdateListener(new pj3(this, (byte) 0));
                    this.e0.start();
                }
                int i15 = 0;
                boolean z4 = false;
                while (true) {
                    mm3[] mm3VarArr5 = this.f0;
                    if (i15 >= mm3VarArr5.length) {
                        break;
                    }
                    if (!mm3VarArr5[i15].a() || getMessagesController().D0() > 10) {
                        z4 = true;
                    } else {
                        this.f0[i15].d.f();
                    }
                    i15++;
                    z4 = z4;
                }
                if (z4) {
                    H5(0, true);
                    return;
                }
                return;
            }
            if (i != ov7.j0) {
                if (i == ov7.h0) {
                    H5(0, true);
                    return;
                }
                if (i == ov7.I || i == ov7.J || i == ov7.L) {
                    int i16 = ij7.w5;
                    H5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == ov7.p0) {
                    U2();
                    return;
                }
                byte b2 = 15;
                if (i == ov7.R0) {
                    ul3 ul3Var = this.D0;
                    if (ul3Var == null || (z5aVar2 = ul3Var.e0) == null || (i5 = z5aVar2.i0) == 15) {
                        return;
                    }
                    int i17 = z5aVar2.t0;
                    wl7.a0(i17).a.b(new au(i17, i5, (Object) new do3(z5aVar2), (byte) 6));
                    return;
                }
                if (i == ov7.u0) {
                    int i18 = ij7.w5;
                    H5(32768, true);
                    return;
                }
                if (i == ov7.U0) {
                    ul3 ul3Var2 = this.D0;
                    if (ul3Var2 == null || (z5aVar = ul3Var2.e0) == null) {
                        return;
                    }
                    z5aVar.f();
                    return;
                }
                if (i == ov7.V1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.f2 != connectionState) {
                        this.f2 = connectionState;
                        x5(true, false);
                        return;
                    }
                    return;
                }
                if (i == ov7.g5) {
                    x5(true, false);
                    ul3 ul3Var3 = this.D0;
                    if (ul3Var3 != null) {
                        int currentPosition = ul3Var3.getCurrentPosition();
                        ko0 ko0Var = ul3Var3.W;
                        B5(ko0Var != null && ko0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == ov7.L2) {
                    if (this.fragmentView != null) {
                        long longValue = ((Long) objArr[0]).longValue();
                        TLRPC.User user = (TLRPC.User) objArr[1];
                        TLRPC.Chat chat = (TLRPC.Chat) objArr[2];
                        if (user == null || !user.bot) {
                            booleanValue = ((Boolean) objArr[3]).booleanValue();
                            z2 = false;
                        } else {
                            z2 = ((Boolean) objArr[3]).booleanValue();
                            booleanValue = false;
                        }
                        boolean z5 = booleanValue;
                        Runnable hk3Var = new hk3(this, chat, longValue, z5, user, z2);
                        j3();
                        if (this.z0[0] == null) {
                            hk3Var.run();
                            return;
                        }
                        if (bf2.c0(chat)) {
                            hk3Var.run();
                            return;
                        }
                        UndoView w3 = w3();
                        if (w3 != null) {
                            w3.j(z5 ? 1 : 95, longValue, hk3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == ov7.f0) {
                    int intValue4 = ((Integer) objArr[0]).intValue();
                    int i19 = this.Y2;
                    if (i19 != intValue4 || i19 == 0) {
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
                if (i == ov7.P2) {
                    t5(true, true);
                    G5(-1, true);
                    return;
                }
                if (i == ov7.Q2) {
                    z = true;
                } else if (i == ov7.R2) {
                    z = false;
                } else {
                    if (i == ov7.S2) {
                        f5();
                        return;
                    }
                    if (i == ov7.u1) {
                        h5();
                        r5();
                        ij7 messagesController = getMessagesController();
                        if (!messagesController.o5 && messagesController.F4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.x3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                io6 io6Var = new io6();
                                xj3 xj3Var2 = new xj3(this, (byte) 14);
                                xj3 xj3Var3 = new xj3(this, b2);
                                boolean z6 = c == 2;
                                io6Var.G = (byte) 3;
                                io6Var.a = 12;
                                io6Var.g0 = xj3Var2;
                                io6Var.h0 = xj3Var3;
                                io6Var.j0 = z6;
                                io6Var.k0 = true;
                                presentFragment(io6Var);
                                getMessagesController().o5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == ov7.M) {
                            tt4 tt4Var2 = this.u0;
                            if (tt4Var2 != null) {
                                tt4Var2.b.a(true, true);
                            }
                            mm3[] mm3VarArr6 = this.f0;
                            if (mm3VarArr6 != null) {
                                for (mm3 mm3Var4 : mm3VarArr6) {
                                    sk3 sk3Var = mm3Var4.d;
                                    sk3Var.R = false;
                                    sk3Var.e = true;
                                    sk3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == ov7.v) {
                            if (!this.s3 || this.D0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            ul3 ul3Var4 = this.D0;
                            HashMap hashMap = ul3Var4.C0;
                            SparseArray sparseArray = ul3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i20 = 0; i20 < size2; i20++) {
                                View view = (View) sparseArray.valueAt(i20);
                                if (view instanceof wk4) {
                                    ((wk4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i21 = 0; i21 < ul3Var4.getChildCount(); i21++) {
                                if (ul3Var4.getChildAt(i21) instanceof wk4) {
                                    ((wk4) ul3Var4.getChildAt(i21)).d(arrayList3, longValue2);
                                }
                            }
                            ul3Var4.P0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i22 = 0; i22 < arrayList4.size(); i22++) {
                                ok4 ok4Var = (ok4) arrayList4.get(i22);
                                xa7 xa7Var = (xa7) hashMap.get(ok4Var);
                                if (xa7Var != null) {
                                    long B0 = xa7.B0(xa7Var.k);
                                    if (B0 < 0) {
                                        i4 = (int) (-B0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                                            if (xa7Var.f1() == ((Integer) arrayList3.get(i23)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(ok4Var);
                                            }
                                        }
                                    }
                                }
                            }
                            if (arrayList != null) {
                                int size3 = arrayList.size();
                                for (int i24 = 0; i24 < size3; i24++) {
                                    hashMap.remove(arrayList.get(i24));
                                }
                                ul3Var4.A0.a(hashMap.size(), true);
                                t7 t7Var = ul3Var4.F0;
                                if (t7Var != null) {
                                    t7Var.setVisibility(hashMap.size() == 1 ? 0 : 8);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == ov7.Q4) {
                            if (this.f0 != null) {
                                int i25 = 0;
                                while (true) {
                                    mm3[] mm3VarArr7 = this.f0;
                                    if (i25 >= mm3VarArr7.length) {
                                        break;
                                    }
                                    vm3 vm3Var = mm3VarArr7[i25].d.Q;
                                    if (vm3Var != null) {
                                        vm3Var.a.clear();
                                        vm3Var.b.clear();
                                        vm3Var.c.clear();
                                        vm3Var.d.clear();
                                        bm.r(vm3Var.e);
                                    }
                                    i25++;
                                }
                            }
                            int i26 = q35.h1;
                            return;
                        }
                        if (i == ov7.Y5) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.a3 != longValue3 || booleanValue2) {
                                return;
                            }
                            dr5 dr5Var = this.parentLayout;
                            if (dr5Var == null || dr5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == ov7.X5) {
                            if (this.a3 == ((Long) objArr[0]).longValue()) {
                                L2(true);
                                return;
                            }
                            return;
                        }
                        if (i == ov7.X4) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                yb3 yb3Var = this.X3;
                                if (!booleanValue3) {
                                    if (yb3Var == null || yb3Var.getTag() == null) {
                                        return;
                                    }
                                    yb3 yb3Var2 = this.X3;
                                    yb3Var2.animate().setListener(null).cancel();
                                    yb3Var2.animate().setListener(new v5((Object) this, (Object) yb3Var2, (byte) 20)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.X3.setTag(null);
                                    return;
                                }
                                if (yb3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    yb3 yb3Var3 = new yb3(context);
                                    LinearLayout i27 = ms9.i(context, 1);
                                    db9 db9Var = new db9(context);
                                    db9Var.f(R.raw.db_migration_placeholder, ov7.f2, ov7.f2, null);
                                    db9Var.getAnimatedDrawable().G(1);
                                    db9Var.d();
                                    i27.addView(db9Var, x2f.r(ov7.f2, ov7.f2, 1));
                                    TextView textView = new TextView(context);
                                    zu2.p(24.0f, 1, 2131747420, textView, null);
                                    int i28 = vxb.A6;
                                    xyb.X(textView, i28, null);
                                    textView.setGravity(1);
                                    TextView m = zs8.m(i27, textView, x2f.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    m.setLineSpacing(bm.M(2.0f), 1.0f);
                                    zu2.p(14.0f, 1, 2131747419, m, null);
                                    xyb.X(m, i28, null);
                                    m.setGravity(1);
                                    TextView m2 = zs8.m(i27, m, x2f.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    zu2.p(14.0f, 1, 2131747418, m2, null);
                                    xyb.X(m2, i28, null);
                                    m2.setGravity(1);
                                    i27.addView(m2, x2f.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    yb3Var3.addView(i27, x2f.e(-1, -2, 16));
                                    xyb.h(vxb.X5, null, yb3Var3);
                                    yb3Var3.setOnTouchListener(new xb3());
                                    this.X3 = yb3Var3;
                                    yb3Var3.setAlpha(0.0f);
                                    ((gm3) this.fragmentView).addView(this.X3);
                                    this.X3.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.X3.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == ov7.f5) {
                            N2();
                            return;
                        }
                        if (i == ov7.r5) {
                            C5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == ov7.k5) {
                            C5(wkc.h(i2).f(), true);
                            D5();
                            return;
                        }
                        if (i == ov7.y5) {
                            zArr[this.currentAccount] = false;
                            y4(getAccountInstance());
                            getMessagesController().j3(this.Y2);
                            return;
                        }
                        if (i == ov7.E5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            int i29 = 0;
                            while (true) {
                                mm3[] mm3VarArr8 = this.f0;
                                if (i29 >= mm3VarArr8.length) {
                                    return;
                                }
                                mm3 mm3Var5 = mm3VarArr8[i29];
                                if (mm3Var5 != null && (((i3 = mm3Var5.s) == 7 || i3 == 8) && (ni7Var = getMessagesController().N[mm3Var5.s - 7]) != null && intValue5 == ni7Var.a)) {
                                    mm3Var5.b(true);
                                    return;
                                }
                                i29++;
                            }
                        } else {
                            if (i != ov7.R1) {
                                if (i == ov7.A5) {
                                    F5(this.W);
                                    H5(0, true);
                                    return;
                                }
                                if (i == ov7.c3) {
                                    D5();
                                    return;
                                }
                                if (i == ov7.g3) {
                                    r5();
                                    return;
                                }
                                if (i == ov7.l5) {
                                    r5();
                                    return;
                                }
                                if (i == ov7.B3 || i == ov7.D3) {
                                    r5();
                                    return;
                                } else if (i == ov7.T3) {
                                    r5();
                                    return;
                                } else {
                                    if (i == ov7.U3) {
                                        r5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i30 = 0;
                            while (true) {
                                mm3[] mm3VarArr9 = this.f0;
                                if (i30 >= mm3VarArr9.length) {
                                    return;
                                }
                                mm3 mm3Var6 = mm3VarArr9[i30];
                                if (mm3Var6.a != null) {
                                    int i31 = 0;
                                    while (true) {
                                        if (i31 < mm3Var6.a.getChildCount()) {
                                            View childAt2 = mm3Var6.a.getChildAt(i31);
                                            if (childAt2 instanceof ji3) {
                                                ji3 ji3Var = (ji3) childAt2;
                                                if (longValue4 == ji3Var.getDialogId()) {
                                                    ji3Var.z();
                                                    break;
                                                }
                                            }
                                            i31++;
                                        }
                                    }
                                }
                                i30++;
                            }
                        }
                    }
                }
                O4(z);
                G5(-1, true);
                return;
            }
            if (this.f0 == null) {
                return;
            }
            int i32 = 0;
            while (true) {
                mm3[] mm3VarArr10 = this.f0;
                if (i32 >= mm3VarArr10.length) {
                    int i33 = ij7.w5;
                    H5(512, true);
                    return;
                }
                if (mm3VarArr10[i32].a() && bm.R1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[i6]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    vl7 vl7Var = this.r2;
                    if (booleanValue4) {
                        long j = vl7Var.a;
                        if (longValue5 == j && longValue6 == vl7Var.b) {
                            vl7Var.a = 0L;
                            vl7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j;
                        }
                    } else {
                        vl7Var.a = longValue5;
                        vl7Var.b = longValue6;
                    }
                    this.f0[i32].d.s = longValue5;
                }
                i32++;
                i6 = 0;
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
            v7d.a(getParentActivity(), new rd(this, tL_attachMenuBot, launchActivity, (byte) 14), null);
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
        this.V3.addListener(new ll3(this, z, b));
        this.V3.start();
    }

    public final void f3() {
        if (!bm.R1()) {
            this.X1 = true;
            return;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.r(true);
        }
        TLObject tLObject = this.Z1;
        if (tLObject != null) {
            ul3 ul3Var = this.D0;
            if (ul3Var != null) {
                ul3Var.e0.Q(this.Y1, tLObject);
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
        SharedPreferences e1 = ij7.e1();
        if (e1.getBoolean("filterhint", false)) {
            return;
        }
        e1.edit().putBoolean("filterhint", true).apply();
        bm.g3(new mj3(this, (byte) 2), 1000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        q06 q06Var = this.M0;
        if (q06Var != null) {
            q06Var.v();
        }
    }

    public final void g3() {
        a aVar = this.actionBar;
        if (aVar == null || !aVar.o0) {
            return;
        }
        aVar.r(true);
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

    /* JADX WARN: Removed duplicated region for block: B:86:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0297  */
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
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        qj3 qj3Var;
        ty2 ty2Var;
        rxb rxbVar;
        int i4;
        int intValue;
        Integer num;
        int i5;
        q06 K = q06.K(this, this.l0);
        int i6 = vxb.u8;
        K.V(getThemedColor(i6), getThemedColor(i6));
        byte b2 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b3 = 0;
        if (this.a3 != 0) {
            if (bf2.N(this.b3)) {
                K.b(R.drawable.msg_customize, fi6.M0(2131751872, null), new mj3(this, b2), false);
                K.k();
            }
            K.h(new mj3(this, (byte) 11), fi6.M0(2131751871, null), this.b3.collapsed_in_dialogs);
            K.h(new mj3(this, (byte) 12), fi6.M0(2131751870, null), !this.b3.collapsed_in_dialogs);
            K.c0();
            K.a0(-bm.M(64.0f));
            return;
        }
        if (G3()) {
            K.b(R.drawable.msg_customize, fi6.M0(2131754128, null), new mj3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, fi6.M0(2131748997, null), new mj3(this, (byte) 14), false);
            K.c0();
            K.a0(-bm.M(64.0f));
            return;
        }
        rxb rxbVar2 = this.resourceProvider;
        if (rxbVar2 != null ? rxbVar2.a() : vxb.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743856;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743855;
        }
        K.b(i, fi6.M0(i2, null), new mj3(this, (byte) 15), false);
        K.k();
        byte b4 = 16;
        K.b(R.drawable.msg_contacts, fi6.M0(2131751739, null), new mj3(this, b4), false);
        K.b(R.drawable.msg_calls, fi6.M0(2131752571, null), new mj3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, fi6.M0(2131747984, null), new mj3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, fi6.M0(2131745541, null), new mj3(this, (byte) 19), false);
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        if (getMessagesController().n4.w0.f) {
            K.b(R.drawable.ic_gram, fi6.M0(2131742747, null), new mj3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = my6.d0(wkc.t0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i7 = 0;
                while (i7 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i7);
                    i7++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        qj3 qj3Var2 = new qj3(this, tL_attachMenuBot2, launchActivity2, b3);
                        ty2 ty2Var2 = new ty2((Object) this, (Object) tL_attachMenuBot2, (byte) 29);
                        rxb rxbVar3 = K.d;
                        if (K.e != null) {
                            int i8 = vxb.z8;
                            b = b4;
                            int i9 = vxb.y8;
                            f = f2;
                            c8 c8Var = new c8(0, K.d, K.e, false, false);
                            c8Var.setPadding(bm.M(18.0f), b3, bm.M(18.0f), b3);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = pub.b(str);
                            }
                            Pattern pattern = my6.U1;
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
                                aqb f3 = is3.f(tL_attachMenuBotIcon.icon, vxb.W6, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.D0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : vxb.u0(i8, rxbVar3), PorterDuff.Mode.SRC_IN);
                                }
                                qt5 b5 = qt5.b(tL_attachMenuBotIcon.icon);
                                i4 = i8;
                                ty2Var = ty2Var2;
                                rxbVar = rxbVar3;
                                qj3Var = qj3Var2;
                                c8Var.l(charSequence, b5, "24_24", f3, tL_attachMenuBot2);
                                mf0 mf0Var = c8Var.h;
                                if (mf0Var != null) {
                                    mf0Var.setLayoutParams(x2f.e(24, 24, (fi6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                i3 = size;
                                qj3Var = qj3Var2;
                                ty2Var = ty2Var2;
                                rxbVar = rxbVar3;
                                i4 = i8;
                                c8Var.k(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.C0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.D0 == null) {
                                c8Var.c(i9, i4);
                                Integer num4 = K.D0;
                                c8Var.setIconColorImage(num4 == null ? num4.intValue() : vxb.u0(i4, rxbVar));
                                num = K.E0;
                                if (num == null) {
                                    c8Var.setSelectorColor(num.intValue());
                                } else {
                                    c8Var.i(0.12f, i9);
                                }
                                c8Var.setOnClickListener(new cy5(K, qj3Var, (byte) 1));
                                c8Var.setOnLongClickListener(new v0(K, ty2Var, (byte) 4));
                                i5 = K.j0;
                                if (i5 <= 0) {
                                    c8Var.setMinimumWidth(bm.M(i5));
                                    K.r(c8Var, x2f.o(K.j0, -2));
                                } else {
                                    K.r(c8Var, x2f.o(-1, -2));
                                }
                                b4 = b;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                size = i3;
                                f2 = f;
                                b3 = 0;
                            } else {
                                intValue = vxb.u0(i9, rxbVar);
                            }
                            Integer num5 = K.D0;
                            c8Var.d(intValue, num5 != null ? num5.intValue() : vxb.u0(i4, rxbVar));
                            Integer num42 = K.D0;
                            c8Var.setIconColorImage(num42 == null ? num42.intValue() : vxb.u0(i4, rxbVar));
                            num = K.E0;
                            if (num == null) {
                            }
                            c8Var.setOnClickListener(new cy5(K, qj3Var, (byte) 1));
                            c8Var.setOnLongClickListener(new v0(K, ty2Var, (byte) 4));
                            i5 = K.j0;
                            if (i5 <= 0) {
                            }
                            b4 = b;
                            arrayList3 = arrayList2;
                            launchActivity2 = launchActivity;
                            size = i3;
                            f2 = f;
                            b3 = 0;
                        }
                    }
                    arrayList2 = arrayList3;
                    launchActivity = launchActivity2;
                    i3 = size;
                    b = b4;
                    f = f2;
                    b4 = b;
                    arrayList3 = arrayList2;
                    launchActivity2 = launchActivity;
                    size = i3;
                    f2 = f;
                    b3 = 0;
                }
            }
        }
        float f4 = f2;
        if (getMessagesController().w()) {
            K.b(R.drawable.msg_settings_old, fi6.M0(2131745129, null), new mj3(this, (byte) 10), false);
        }
        c8 c8Var2 = this.p0;
        if (c8Var2 != null) {
            xyb.X(c8Var2.b, vxb.Ji, getResourceProvider());
            this.p0.setOnClickListener(new eh3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().n3 && !doa.v1.isEmpty())) {
                K.k();
                K.c(this.p0);
            }
        }
        K.c0();
        K.a0(-bm.M(f4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final yq5 getBackButtonState() {
        return (G3() || this.H3.f) ? yq5.a : yq5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d4, 1.0f);
            this.g4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? ov7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.d4, 1.0f);
        this.g4 = ofFloat2;
        ofFloat2.addUpdateListener(new pj3(this, (byte) 1));
        this.g4.setInterpolator(f73.g);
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
            arrayList.add(new zyb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.n8));
        }
        int i2 = this.Y2;
        ul3 ul3Var = this.D0;
        if (i2 == 0) {
            if (ul3Var != null) {
                arrayList.add(new zyb(ul3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
            }
            arrayList.add(new zyb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{vxb.q1}, (yyb) null, !this.X ? vxb.u8 : vxb.Pl));
            arrayList.add(new zyb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.w8));
            arrayList.add(new zyb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.x8));
        } else {
            if (ul3Var != null) {
                arrayList.add(new zyb(ul3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
            }
            arrayList.add(new zyb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{vxb.q1}, (yyb) null, !this.X ? vxb.J8 : vxb.Pl));
            arrayList.add(new zyb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.K8));
            arrayList.add(new zyb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.L8));
        }
        arrayList.add(new zyb(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.r8));
        NumberTextView numberTextView = this.j1;
        int i3 = vxb.s8;
        arrayList.add(new zyb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i3));
        if (this.A0 != null) {
            a aVar = this.actionBar;
            if (aVar == null || !aVar.C()) {
                arrayList.add(new zyb(this.A0, 0, new Class[]{dk4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (yyb) null, vxb.E8));
                arrayList.add(new zyb(this.A0.getTabsContainer(), 262148, new Class[]{bk4.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.C8));
                arrayList.add(new zyb(this.A0.getTabsContainer(), 262148, new Class[]{bk4.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.D8));
                arrayList.add(new zyb(this.A0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.F8));
            } else {
                arrayList.add(new zyb(this.A0, 0, new Class[]{dk4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (yyb) null, vxb.pi));
                arrayList.add(new zyb(this.A0.getTabsContainer(), 262148, new Class[]{bk4.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.oi));
                arrayList.add(new zyb(this.A0.getTabsContainer(), 262148, new Class[]{bk4.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.ni));
            }
        }
        byte b = 6;
        arrayList.addAll(z9f.a(new b20(this, b), vxb.q8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                ul3 ul3Var2 = this.D0;
                if (ul3Var2 != null) {
                    view = ul3Var2.b0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new zyb(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.c6));
                        arrayList.add(new zyb(view2, 0, new Class[]{kh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (yyb) null, vxb.b6));
                        int i5 = sb5.h;
                        arrayList.add(new zyb(view2, 4, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.i6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                mm3[] mm3VarArr = this.f0;
                if (mm3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < mm3VarArr.length ? mm3VarArr[i4].a : null;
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
                mm3[] mm3VarArr2 = this.f0;
                if (i6 >= mm3VarArr2.length) {
                    break;
                }
                if (this.Y2 == 0) {
                    jm3 jm3Var = mm3VarArr2[i6].a;
                    int i7 = vxb.X5;
                    arrayList.add(new zyb(jm3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i7));
                    i = i7;
                } else {
                    jm3 jm3Var2 = mm3VarArr2[i6].a;
                    int i8 = vxb.X5;
                    arrayList.add(new zyb(jm3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i8));
                    i = i8;
                }
                boolean z = doa.a;
                int i9 = vxb.k6;
                arrayList.add(new zyb(this.f0[i6].a, 0, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, i9));
                arrayList.add(new zyb(this.f0[i6].a, 0, new Class[]{pub.class}, new String[]{"imageView"}, (Drawable[]) null, (yyb) null, i9));
                arrayList.add(new zyb(this.f0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.b6));
                this.f0[i6].d.getClass();
                arrayList.add(new zyb((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.z0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new zyb(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.oj));
            i10++;
        }
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.b5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.c5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.d5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.e5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.f5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.g5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.h5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.i5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.k7));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.j5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.k5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.l5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.m5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.D5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.j7));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.n5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.o5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.p5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.q5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.r5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.s5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.t5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.x5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.y5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.B5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.C5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.u5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.v5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.w5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.z5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.A5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.E5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.G5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.H5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.I5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.J5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.K5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.L5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.M5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.O5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.P5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.rj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.sj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.wj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.xj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.yj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.zj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Aj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Bj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Cj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Dj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Ej));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Fj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Gj));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Ch));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Dh));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Eh));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Fh));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Gh));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Hh));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Ih));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Jh));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Kh));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Lh));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Mh));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Nh));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Oh));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Rh));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Sh));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Th));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Ph));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Qh));
        pl4 pl4Var = this.c0;
        if (pl4Var != null) {
            arrayList.addAll(pl4Var.getThemeDescriptions());
            this.c0.updateColors();
        }
        lt3 lt3Var = this.i0;
        if (lt3Var != null) {
            lt3Var.updateColors();
            this.i0.invalidate();
        }
        ul3 ul3Var3 = this.D0;
        if (ul3Var3 != null) {
            t5a t5aVar = ul3Var3.c0;
            SparseArray sparseArray = ul3Var3.h;
            tc9 tc9Var = ul3Var3.b0;
            for (int i11 = 0; i11 < tc9Var.getChildCount(); i11++) {
                View childAt = tc9Var.getChildAt(i11);
                if ((childAt instanceof d49) || (childAt instanceof ji3) || (childAt instanceof el5)) {
                    arrayList.add(new zyb(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
                }
            }
            for (int i12 = 0; i12 < ul3Var3.getChildCount(); i12++) {
                if (ul3Var3.getChildAt(i12) instanceof wk4) {
                    arrayList.addAll(((wk4) ul3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof wk4) {
                    arrayList.addAll(((wk4) view3).getThemeDescriptions());
                }
            }
            wk4 wk4Var = ul3Var3.P0;
            if (wk4Var != null) {
                arrayList.addAll(wk4Var.getThemeDescriptions());
            }
            arrayList.add(new zyb(t5aVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.A6));
            arrayList.add(new zyb(t5aVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.s6));
            arrayList.addAll(z9f.a(new b20(ul3Var3, (byte) 17), vxb.s8));
        }
        mn3 mn3Var = this.O1;
        byte b2 = 18;
        if (mn3Var != null) {
            arrayList.addAll(z9f.a(new b20(new xf3(mn3Var, (byte) 4), b2), vxb.X5, vxb.A6, vxb.s6));
        }
        vic vicVar = this.P1;
        if (vicVar != null) {
            arrayList.addAll(z9f.a(new b20(new xf3(vicVar, (byte) 5), b2), vxb.X5, vxb.A6, vxb.s6, vxb.C6, vxb.k7));
        }
        o9 o9Var = this.N1;
        if (o9Var != null) {
            arrayList.addAll(z9f.a(new b20(new xf3(o9Var, b), b2), vxb.X5, vxb.A6, vxb.s6, vxb.C6, vxb.k7));
        }
        return arrayList;
    }

    public final void h3(String str) {
        if (this.actionBar.d(str)) {
            return;
        }
        s6 t = this.actionBar.t(str);
        boolean z = this.X;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.k1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.i1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.i1.setImageDrawable(new pe0(true));
            xyb.s(this.i1, vxb.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = vxb.t8;
            xyb.R(imageView2, vxb.c0(getThemedColor(i), 1, -1), null, xyb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new rj3(this, b));
            t.addView(this.i1, x2f.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.j1 = numberTextView;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(bm.o());
        this.j1.setTextColor(getThemedColor(vxb.s8));
        t.addView(this.j1, x2f.m(1.0f, 0, -1, this.X ? 18 : 72, 0, 0));
        this.j1.setOnTouchListener(new y52((byte) 3));
        this.m1 = t.f(100, R.drawable.msg_pin, bm.M(48.0f));
        this.n1 = t.f(ov7.o1, R.drawable.msg_mute, bm.M(48.0f));
        this.o1 = t.f(ov7.r1, R.drawable.msg_archive, bm.M(48.0f));
        this.l1 = t.g(ov7.m1, R.drawable.msg_delete, bm.M(48.0f), fi6.M0(2131751557, null));
        t7 g = t.g(0, R.drawable.ic_ab_other, bm.M(48.0f), fi6.M0(2131754834, null));
        t.addView(new View(getParentActivity()), x2f.o(5, -1));
        this.s1 = g.e(ov7.p1, R.drawable.msg_archive, fi6.M0(2131754157, null));
        this.p1 = g.e(ov7.s1, R.drawable.msg_pin, fi6.M0(2131751412, null));
        this.q1 = g.e(ov7.t1, R.drawable.msg_addfolder, fi6.M0(2131750771, null));
        this.r1 = g.e(ov7.u1, R.drawable.msg_removefolder, fi6.M0(2131750669, null));
        this.u1 = g.e(101, R.drawable.msg_markread, fi6.M0(2131748399, null));
        this.t1 = g.e(ov7.n1, R.drawable.msg_clear, fi6.M0(2131752048, null));
        this.v1 = g.e(ov7.q1, R.drawable.msg_block, fi6.M0(2131753678, null));
        this.n1.setOnLongClickListener(new wj3(this, b2));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(g);
        q5(false);
    }

    public final /* synthetic */ void h4() {
        presentFragment(new PrivacySettingsActivity());
        bm.i3(this.parentLayout, "newChatsRow");
    }

    public final void h5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().x3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fi6.M0(2131749040, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = bm.V2(fi6.M0(2131749041, null));
                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                    alertDialog$Builder.j(fi6.M0(2131749271, null), new sj3(this, (byte) 5));
                    showDialog(deVar, new oj3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    public final void i3() {
        ul3 ul3Var = this.D0;
        if ((ul3Var != null && ul3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        ul3 ul3Var2 = new ul3(this, getParentActivity(), this, this.p2 != null ? 2 : !this.n2 ? 1 : 0, this.T0, this.Y2, this.a3, new ui9(this));
        this.D0 = ul3Var2;
        this.glassEngine.c(ul3Var2);
        ((gm3) this.fragmentView).addView(this.D0, this.C0);
        ul3 ul3Var3 = this.D0;
        ul3Var3.e0.V = new wl3(this);
        ul3Var3.l0.setOnItemClickListener(new sj3(this, b3));
        this.D0.q0.setOnItemClickListener(new sj3(this, b));
        this.D0.x0.setOnItemClickListener(new tj3(this, b3));
        this.D0.q0.setOnItemLongClickListener(new sj3(this, b2));
        this.D0.b0.setOnItemClickListener(new sj3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new pk3(this));
        this.D0.setFilteredSearchViewDelegate(new sj3(this, (byte) 4));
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
        mm3[] mm3VarArr;
        float max;
        bm3 bm3Var;
        pe0 pe0Var;
        A2(j, view);
        boolean C = this.actionBar.C();
        ArrayList arrayList = this.K2;
        boolean z = true;
        char c = 1;
        if (!C) {
            if (this.s3) {
                h3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof j87)) {
                    this.actionBar.setBackButtonDrawable(new pe0(false));
                }
            } else {
                h3(null);
            }
            bm.w1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(vxb.X5));
            this.actionBar.V(null, null);
            int i3 = this.f0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.C() && !this.actionBar.D(null))) {
                o3 = getMessagesController().W0(this.Y2);
            } else if (L3(this.f0[0])) {
                ni7 s3 = s3(this.f0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && s3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (ri3.B(j2) && (a1 = getMessagesController().a1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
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
                            mm3[] mm3VarArr2 = this.f0;
                            if (i5 >= mm3VarArr2.length) {
                                break;
                            }
                            mm3VarArr2[i5].d.I = true;
                            i5++;
                        }
                    }
                    int i6 = ij7.w5;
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
                        bm.y(view2);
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
                    mm3VarArr = this.f0;
                    if (i2 < mm3VarArr.length) {
                        break;
                    }
                    mm3 mm3Var = mm3VarArr[i2];
                    if (mm3Var != null) {
                        mm3Var.a.O0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, bm.M((!this.L ? 81 : 0) + 48) + this.O);
                if (max != 0.0f) {
                    this.Q = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.x3.addUpdateListener(new bk3(this, max, (byte) 0));
                this.x3.addListener(new ol3(this, max, c == true ? 1 : 0));
                this.x3.setInterpolator(f73.f);
                this.x3.setDuration(200L);
                this.x3.start();
                bm3Var = this.A0;
                if (bm3Var != null) {
                    bm3Var.c(vxb.pi, vxb.oi, vxb.ni, vxb.qi, vxb.q8);
                }
                pe0Var = this.g1;
                if (pe0Var != null) {
                    pe0Var.c(true, 1.0f);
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
                mm3VarArr = this.f0;
                if (i2 < mm3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, bm.M((!this.L ? 81 : 0) + 48) + this.O);
            if (max != 0.0f) {
            }
            this.x3.addUpdateListener(new bk3(this, max, (byte) 0));
            this.x3.addListener(new ol3(this, max, c == true ? 1 : 0));
            this.x3.setInterpolator(f73.f);
            this.x3.setDuration(200L);
            this.x3.start();
            bm3Var = this.A0;
            if (bm3Var != null) {
            }
            pe0Var = this.g1;
            if (pe0Var != null) {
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
        fl3 fl3Var;
        return (this.l2 || (fl3Var = this.H3) == null || fl3Var.getFragment() == null) ? hp2.h(getThemedColor(vxb.X5)) > 0.699999988079071d : this.H3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // vp6
    public final k55 j() {
        return this.s4;
    }

    public final void j3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new pl3(this, parentActivity);
            FrameLayout.LayoutParams d = x2f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
            gm3 gm3Var = (gm3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.y0 + 1;
            this.y0 = i2;
            gm3Var.addView(undoView, i2, d);
        }
    }

    public final void j4() {
        PasskeysActivity.g0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void j5(long j, View view) {
        int i = -this.N3;
        this.N3 = i;
        bm.D3(i, view, null);
        gy0.E.a();
        String r = j >= 0 ? klc.r(ij7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
        (getMessagesController().N3() ? m41.b0(this).Q(R.raw.star_premium_2, 36, bm.V2(fi6.a0(null, null, 2131743318, r))) : m41.b0(this).K(R.raw.star_premium_2, bm.V2(fi6.a0(null, null, 2131743318, r)), fi6.M0(2131743317, null), new xj3(this, (byte) 3))).j();
    }

    public final void k3(final long j, final long j2, boolean z, final s9c s9cVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        char c;
        String M0;
        String b0;
        String M02;
        if (K2(j)) {
            int i = this.T0;
            byte b = 3;
            if (i == 11 || i == 12 || i == 13) {
                if (ri3.D(j)) {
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
                    if (!bf2.N(M03) || !bf2.w(1, M03)) {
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
                de deVar = new de(3, null, getParentActivity());
                TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
                tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new kk3(this, deVar, user, chat, j, tL_messages_checkHistoryImportPeer));
                try {
                    deVar.r(300L);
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
                    arrayList.add(vl7.a(j, j2));
                    if (this.E2.r(this, arrayList, null, false, this.L2, this.M2, this.N2, s9cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                }
                Runnable bh2Var = new bh2((Object) this, j, (Object) new w40((Object) this, j, j2, (Object) s9cVar, (byte) 2), (byte) 21);
                if (j < 0) {
                    n5(getMessagesController().M0(Long.valueOf(-j)), bh2Var, null);
                    return;
                }
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.I));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = fi6.a0(null, null, 2131754059, klc.k(X12, true), klc.k(X13, true));
                de deVar2 = alertDialog$Builder.a;
                deVar2.S = a0;
                deVar2.U = TextUtils.concat(bm.V2(fi6.a0(null, null, 2131754060, klc.k(X12, true), klc.k(X13, true))));
                alertDialog$Builder.j(fi6.a0("Send", null, 2131745274, new Object[0]), new ow2(bh2Var, (byte) 22));
                alertDialog$Builder.g(fi6.a0("Cancel", null, 2131752564, new Object[0]), new gja(b));
                showDialog(deVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (ri3.B(j)) {
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (X14 == null) {
                        return;
                    }
                    M0 = fi6.M0(2131745230, null);
                    b0 = fi6.b0(this.h2, klc.r(X14));
                    M02 = fi6.M0(2131745274, null);
                } else if (!ri3.D(j)) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                    if (M04 == null) {
                        return;
                    }
                    String str = M04.title;
                    if (j2 != 0) {
                        c = 0;
                        TLRPC.TL_forumTopic f = getMessagesController().j4.f(M04.id, j2);
                        if (f != null) {
                            str = ((Object) str) + " " + f.title;
                        }
                    } else {
                        c = 0;
                    }
                    if (this.j2 != null) {
                        M0 = fi6.M0(2131754359, null);
                        String str2 = this.j2;
                        Object[] objArr = new Object[1];
                        objArr[c] = str;
                        b0 = fi6.b0(str2, objArr);
                        M02 = fi6.M0(2131754479, null);
                    } else {
                        M0 = fi6.M0(2131745230, null);
                        String str3 = this.i2;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = str;
                        b0 = fi6.b0(str3, objArr2);
                        M02 = fi6.M0(2131745274, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = fi6.M0(2131745230, null);
                    b0 = fi6.b0(this.i2, fi6.M0(2131745541, null));
                    M02 = fi6.M0(2131745274, null);
                } else {
                    TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                    if (X15 == null || this.h2 == null) {
                        return;
                    }
                    M0 = fi6.M0(2131745230, null);
                    b0 = fi6.b0(this.h2, klc.r(X15));
                    M02 = fi6.M0(2131745274, null);
                }
                de deVar3 = alertDialog$Builder2.a;
                deVar3.S = M0;
                deVar3.U = bm.V2(b0);
                alertDialog$Builder2.j(M02, new vd() { // from class: lk3
                    @Override // vd
                    public final void o(de deVar4, int i2) {
                        nm3.this.k3(j, j2, false, s9cVar);
                    }
                });
                alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
                if (showDialog(deVar3) == null) {
                    deVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void k4() {
        ij7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
        r5();
    }

    public final void k5(boolean z) {
        if (this.f0 == null || this.O3 == z) {
            return;
        }
        this.O3 = z;
        int i = 0;
        while (true) {
            mm3[] mm3VarArr = this.f0;
            if (i >= mm3VarArr.length) {
                return;
            }
            if (z) {
                mm3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.f0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.f0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void l3(Canvas canvas, int i) {
        dr5 dr5Var;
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
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (dr5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) dr5Var).n(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void l4() {
        ij7.s1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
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
        ul3 ul3Var;
        boolean z6;
        usc uscVar;
        TLRPC.Chat chat;
        fl3 fl3Var;
        ul3 ul3Var2;
        ul3 ul3Var3;
        float f;
        cl3 cl3Var;
        ul3 ul3Var4;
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
                    ul3Var = this.D0;
                    if (ul3Var != null) {
                        ul3Var.R0 = z5;
                    }
                    z6 = z5 || this.L;
                    this.u3 = z6;
                    if (z6) {
                        this.v3 = true;
                    }
                    uscVar = this.b0;
                    if (uscVar != null && ul3Var != null && !z5 && this.a3 == 0) {
                        usc l = ul3Var.l(-2, false);
                        this.b0 = l;
                        this.a0.addView(l, 0, x2f.e(-1, -1, ov7.D1));
                    } else if (this.a0 != null && z5 && this.a3 == 0) {
                        bm.E2(uscVar);
                        this.b0 = null;
                    }
                    if (this.D0 != null) {
                        c3(false);
                        this.D0.setKeyboardHeight(((gm3) this.fragmentView).getKeyboardHeight());
                        ul3 ul3Var5 = this.D0;
                        ul3Var5.D0.clear();
                        ul3Var5.L();
                    }
                    chat = this.b3;
                    if (chat == null) {
                        nl4 nl4Var = new nl4(R.drawable.search_users_filled, 4, ri3.t(chat));
                        nl4Var.f = this.b3;
                        B2(nl4Var);
                    } else if (this.Y2 != 0 && ((fl3Var = this.H3) == null || !fl3Var.c())) {
                        B2(new nl4(R.drawable.chats_archive, 2131754135, null, 7));
                    }
                }
            }
            z5 = false;
            ul3Var = this.D0;
            if (ul3Var != null) {
            }
            if (z5) {
            }
            this.u3 = z6;
            if (z6) {
            }
            uscVar = this.b0;
            if (uscVar != null) {
            }
            if (this.a0 != null) {
                bm.E2(uscVar);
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
        if (z7 && (ul3Var4 = this.D0) != null && ul3Var4.e0.M()) {
            bm.j3(getParentActivity(), this.classGuid);
        } else {
            bm.Y2(getParentActivity(), this.classGuid);
        }
        if (!z && (cl3Var = this.F0) != null && this.H0) {
            cl3Var.setVisibility(0);
        }
        Object[] objArr = doa.o() == 0 || !we6.e(32768);
        if (z7) {
            if (z) {
                ul3 ul3Var6 = this.D0;
                if (ul3Var6 != null) {
                    ul3Var6.setVisibility(0);
                    ul3 ul3Var7 = this.D0;
                    ul3Var7.setPosition(0);
                    if (ul3Var7.e0.b() > 0) {
                        ul3Var7.f0.g1(0, 0);
                    }
                    lb6 lb6Var = ul3Var7.k0;
                    if (lb6Var != null) {
                        lb6Var.g1(0, 0);
                    }
                    lb6 lb6Var2 = ul3Var7.p0;
                    if (lb6Var2 != null) {
                        lb6Var2.g1(0, 0);
                    }
                    lb6 lb6Var3 = ul3Var7.w0;
                    if (lb6Var3 != null) {
                        lb6Var3.g1(0, 0);
                    }
                    ul3Var7.h.clear();
                }
                u5(true, null, null, false, false);
                usc uscVar2 = this.b0;
                if (uscVar2 != null) {
                    uscVar2.c(false, false);
                }
            } else {
                this.f0[0].a.setVisibility(0);
                this.f0[0].setVisibility(0);
            }
            V4(true, true);
            this.f0[0].a.setVerticalScrollBarEnabled(false);
            ul3 ul3Var8 = this.D0;
            if (ul3Var8 != null) {
                xyb.h(vxb.X5, getResourceProvider(), ul3Var8);
            }
            this.y1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            mm3 mm3Var = this.f0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(mm3Var, (Property<mm3, Float>) property, z ? 0.0f : 1.0f));
            mm3[] mm3VarArr = this.f0;
            if (objArr == true) {
                mm3VarArr[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(mm3VarArr[0], (Property<mm3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.f0[0], (Property<mm3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            fl3 fl3Var2 = this.H3;
            if (fl3Var2 != null) {
                fl3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.H3, (Property<fl3, Float>) property, z ? 0.0f : 1.0f));
            }
            ul3 ul3Var9 = this.D0;
            if (ul3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(ul3Var9, (Property<ul3, Float>) property, z ? 1.0f : 0.0f));
                if (this.L) {
                    float M = bm.M(81.0f) + this.O + bm.M(48.0f);
                    ul3 ul3Var10 = this.D0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(ul3Var10, this.J3, f, M));
                }
                ul3 ul3Var11 = this.D0;
                if (objArr == true) {
                    ul3Var11.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(ul3Var11, (Property<ul3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.D0, (Property<ul3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.h0 != null) {
                x5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new pj3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.y1.playTogether(arrayList2);
            this.y1.setDuration(z ? 200L : 180L);
            this.y1.setInterpolator(f73.g);
            if (!z) {
                this.y1.setStartDelay(20L);
            }
            this.y1.addListener(new ll3(this, z, b));
            this.r3.d();
            this.y1.start();
        } else {
            V4(false, true);
            mm3[] mm3VarArr2 = this.f0;
            if (z) {
                mm3VarArr2[0].a.h1();
            } else {
                jm3 jm3Var = mm3VarArr2[0].a;
                if (jm3Var.h1) {
                    jm3Var.h1 = false;
                    jm3Var.Q0(false);
                }
            }
            this.f0[0].setAlpha(z ? 0.0f : 1.0f);
            mm3[] mm3VarArr3 = this.f0;
            if (objArr == true) {
                mm3VarArr3[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                mm3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.f0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            ul3 ul3Var12 = this.D0;
            if (ul3Var12 != null) {
                ul3Var12.setAlpha(z ? 1.0f : 0.0f);
                ul3 ul3Var13 = this.D0;
                if (objArr == true) {
                    ul3Var13.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    ul3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.D0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.D0.setVisibility(z ? 0 : 8);
            }
            am3 am3Var = this.Y;
            if (am3Var != null) {
                am3Var.setTranslationY(u3() + (z ? -bm.M(36.0f) : 0));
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
        if (i2 >= 0 && (ul3Var3 = this.D0) != null) {
            ul3Var3.setPosition(ul3Var3.N(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (ul3Var2 = this.D0) != null) {
            ul3Var2.setPosition((ul3Var2.t0 ? 1 : 0) + 5);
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
            mm3[] mm3VarArr = this.f0;
            if (i >= mm3VarArr.length) {
                return;
            }
            int childCount = mm3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.f0[i].a.getChildAt(i2);
                    if (childAt instanceof ji3) {
                        ji3 ji3Var = (ji3) childAt;
                        if (ji3Var.getDialogId() == j) {
                            ji3Var.c0(z, true);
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
        ij7.s1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        r5();
    }

    public final void m5() {
        int i;
        int i2;
        if (this.N0 != null || doa.w) {
            return;
        }
        if (!this.L || this.F0.g()) {
            y9a[] y9aVarArr = new y9a[1];
            TLRPC.User f = wkc.h(wkc.t0).f();
            sva titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.F3.f();
                Drawable drawable = this.F3.f[0];
                Rect rect = bm.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - bm.M(16.0f);
                i = bm.M(4.0f) + (rect.centerX() - bm.M(16.0f));
                yn ynVar = this.G3;
                if (ynVar != null) {
                    ynVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            gl3 gl3Var = new gl3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), y9aVarArr);
            if (f != null && ri3.g(f.emoji_status) > 0) {
                gl3Var.setExpireDateHint(ri3.g(f.emoji_status));
            }
            Long l = this.D3;
            if (l != null) {
                gl3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.F3.f[0];
                gl3Var.setSelected(drawable2 instanceof qm ? Long.valueOf(((qm) drawable2).h()) : null);
            }
            gl3Var.setSaveState(1);
            gl3Var.y(this.F3, titleTextView);
            hl3 hl3Var = new hl3(this, gl3Var);
            this.N0 = hl3Var;
            y9aVarArr[0] = hl3Var;
            hl3Var.showAsDropDown(this.actionBar, bm.M(16.0f), i2, 48);
            y9aVarArr[0].a();
        }
    }

    public final /* synthetic */ void n4() {
        ij7.s1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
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
    /* JADX WARN: Type inference failed for: r13v0, types: [nm3, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        boolean V = bf2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = fi6.a0(null, null, 2131754059, chat.title, klc.k(X1, true));
        de deVar = alertDialog$Builder.a;
        deVar.S = a02;
        SpannableStringBuilder V2 = bm.V2(fi6.a0(null, null, 2131754060, chat.title, klc.k(X1, true)));
        Boolean bool = this.H.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().z2(chat, X1)) {
            charSequence = r10;
        }
        if (this.H.bot_admin_rights == null) {
            a0 = fi6.a0(null, null, 2131754062, klc.k(X1, true), chat.title);
        } else {
            String k = klc.k(X1, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.H.bot_admin_rights;
            int i = wk9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                a37.q(1, V ? fi6.M0(2131751283, null) : fi6.M0(2131751282, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                a37.q(1, fi6.M0(2131751271, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                a37.q(1, fi6.M0(2131751278, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                a37.q(1, fi6.M0(V ? 2131751280 : 2131751275, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                a37.q(1, fi6.M0(2131751287, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                a37.q(1, fi6.M0(2131751289, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                a37.q(1, fi6.M0(2131751272, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                a37.q(1, fi6.M0(2131751290, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                a37.q(1, fi6.M0(2131751262, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                a37.q(1, fi6.M0(2131744461, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                a37.q(1, fi6.M0(2131748410, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((xk9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((xk9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = fi6.a0(null, null, 2131754061, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", bm.V2(a0));
        deVar.U = TextUtils.concat(V2, charSequence);
        alertDialog$Builder.j(fi6.a0("Send", null, 2131745274, new Object[0]), new oe(runnable, (byte) 7));
        alertDialog$Builder.g(fi6.a0("Cancel", null, 2131752564, new Object[0]), new oe(runnable2, (byte) 8));
        showDialog(deVar);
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
        ij7 s1 = ij7.s1(k5.a(i).a);
        ro6 ro6Var = s1.T;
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
                arrayList8.add(new im3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.x2) {
                arrayList8.add(new im3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.A2 && bf2.U(i, -dialog.id)) || (this.x2 && (bf2.m0(i, -dialog.id) || !bf2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new im3(2));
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
            ni7 ni7Var = s1.N[i2 != 7 ? 1 : 0];
            return ni7Var == null ? s1.W0(i3) : this.T0 == 3 ? ni7Var.l : ni7Var.k;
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
                    if (user != null && !ro6Var.d(user.id) && B4(user)) {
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
                        if (chat != null && !ro6Var.d(-chat.id) && A4(chat, X1)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (bf2.T(chat)) {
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
                if (X12 != null && !klc.z(X12)) {
                    if (!r9) {
                        if (X12.bot) {
                            if (this.C2) {
                                if (klc.D(X12)) {
                                }
                            }
                        } else if (this.B2) {
                            if (klc.D(X12)) {
                            }
                        }
                        this.Z3.add(dialog4);
                    } else if (!klc.C(X12.id) && !ij7.K2(X12)) {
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
                if (M0 != null && !bf2.V(M0)) {
                    if (r9) {
                        if (bf2.n0(M0)) {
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
                if (M02 != null && !bf2.V(M02)) {
                    if (r9) {
                        if (bf2.n0(M02)) {
                            this.Z3.add(dialog6);
                        }
                    } else if (s1.x(dialog6)) {
                        if (this.z2) {
                            if (!bf2.n0(M02)) {
                                this.Z3.add(dialog6);
                            }
                        }
                        if (this.y2 && bf2.n0(M02)) {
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
        ij7 messagesController = getMessagesController();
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
            r25.a1(false, xk0Var);
            return;
        }
        n35 n35Var = new n35(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        n35Var.V0(true);
        showDialog(n35Var);
    }

    public final void o5(boolean z) {
        mm3[] mm3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            mm3VarArr = this.f0;
            if (i2 >= mm3VarArr.length) {
                break;
            }
            mm3VarArr[i2].a.H0();
            i2++;
        }
        char c = (!z || mm3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = mm3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().T0().size()) {
            return;
        }
        ni7 ni7Var = (ni7) getMessagesController().T0().get(this.f0[c].h);
        boolean d = ni7Var.d();
        mm3[] mm3VarArr2 = this.f0;
        if (d) {
            mm3 mm3Var = mm3VarArr2[c];
            mm3Var.s = this.T0;
            jm3 jm3Var = mm3Var.a;
            int i4 = jm3.D3;
            jm3Var.K1();
        } else {
            if (mm3VarArr2[c ^ 1].s == 7) {
                mm3VarArr2[c].s = 8;
            } else {
                mm3VarArr2[c].s = 7;
            }
            mm3VarArr2[c].a.setScrollEnabled(true);
            ij7 messagesController = getMessagesController();
            char c2 = this.f0[c].s == 8 ? (char) 1 : (char) 0;
            ni7[] ni7VarArr = messagesController.N;
            ni7 ni7Var2 = ni7VarArr[c2];
            if (ni7Var2 != ni7Var) {
                ni7VarArr[c2] = ni7Var;
                int i5 = c2 ^ 1;
                if (ni7VarArr[i5] == ni7Var) {
                    ni7VarArr[i5] = null;
                }
                if (ni7VarArr[c2] != null) {
                    messagesController.i5(null);
                } else if (ni7Var2 != null) {
                    ni7Var2.k.clear();
                    ni7Var2.l.clear();
                }
            }
        }
        mm3[] mm3VarArr3 = this.f0;
        if (mm3VarArr3.length > 1) {
            mm3VarArr3[1].F = ni7Var.p;
        }
        mm3 mm3Var2 = mm3VarArr3[c];
        sk3 sk3Var = mm3Var2.d;
        sk3Var.h = mm3Var2.s;
        sk3Var.f();
        mm3 mm3Var3 = this.f0[c];
        ok3 ok3Var = mm3Var3.c;
        if (mm3Var3.s == 0 && y3() && this.f0[c].w == 2) {
            i = 1;
        }
        ok3Var.g1(i, (int) this.O);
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
            q06 q06Var = this.M0;
            if (q06Var == null) {
                bm3 bm3Var = this.A0;
                if (bm3Var == null || !bm3Var.n) {
                    a aVar = this.actionBar;
                    if (aVar == null || !aVar.C()) {
                        if (!this.b.f) {
                            bm3 bm3Var2 = this.A0;
                            if (bm3Var2 != null && bm3Var2.getVisibility() == 0 && !this.j3) {
                                bm3 bm3Var3 = this.A0;
                                if (!bm3Var3.Q && !this.o3) {
                                    ArrayList arrayList = bm3Var3.h;
                                    if (!arrayList.isEmpty() && bm3Var3.M != ((zj4) arrayList.get(0)).a) {
                                        if (z) {
                                            bm3 bm3Var4 = this.A0;
                                            ArrayList arrayList2 = bm3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                bm3Var4.i((zj4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            vk3 vk3Var = this.D1;
                            if (vk3Var == null || !vk3Var.T0()) {
                                cl3 cl3Var = this.F0;
                                if (cl3Var.P != 0 || cl3Var.T.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                cl3Var.h.D0(0);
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
                        ul3 ul3Var = this.D0;
                        if (ul3Var != null && ul3Var.getVisibility() == 0) {
                            this.D0.R(false);
                        }
                        A3(true);
                        return false;
                    }
                } else if (z) {
                    bm3Var.setIsEditing(false);
                    e5(false);
                    return false;
                }
            } else if (z) {
                q06Var.v();
                this.M0 = null;
                return false;
            }
        } else if (z) {
            this.H3.a();
            ul3 ul3Var2 = this.D0;
            if (ul3Var2 != null) {
                ul3Var2.S();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        wb wbVar;
        bm3 bm3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                ul3 ul3Var = this.D0;
                if (ul3Var != null) {
                    ul3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
            AnimatorSet animatorSet = this.y1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.L && (bm3Var = this.A0) != null && bm3Var.getVisibility() == 0 && this.r.f) {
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
        if (!isInPreviewMode() && (wbVar = this.L0) != null && wbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        super.onBecomeFullyHidden();
        X2();
        this.s0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        sm5 sm5Var;
        super.onBecomeFullyVisible();
        if (G3()) {
            SharedPreferences e1 = ij7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = o3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                ij7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                c5();
            }
        }
        if (this.s0 && !this.t0 && (sm5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            sm5Var.w();
        }
        bm.g3(new xj3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        q06 q06Var = this.M0;
        if (q06Var != null) {
            q06Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        de deVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (deVar = this.V1) != null && dialog == deVar && getParentActivity() != null) {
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
            this.W1 = ij7.f1().getBoolean("askAboutContacts", true);
            doa.t();
        }
        ov7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new f9d(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.c(ov7.n4);
            if (!this.n2) {
                this.L3.c(ov7.N4);
                this.L3.c(ov7.F4);
                this.L3.b(ov7.S2);
                this.L3.b(ov7.f2);
            }
            f9d f9dVar = this.L3;
            f9dVar.b(ov7.r);
            f9dVar.b(ov7.P2);
            f9dVar.b(ov7.Q2);
            f9dVar.b(ov7.R2);
            f9dVar.b(2);
            f9dVar.b(ov7.a0);
            f9dVar.b(ov7.N);
            f9dVar.b(ov7.J2);
            f9dVar.b(ov7.j0);
            f9dVar.b(ov7.h0);
            f9dVar.b(ov7.I);
            f9dVar.b(ov7.J);
            f9dVar.b(ov7.L);
            f9dVar.b(ov7.R0);
            f9dVar.b(ov7.u0);
            f9dVar.b(ov7.v5);
            f9dVar.b(ov7.U0);
            f9dVar.b(ov7.V1);
            f9dVar.b(ov7.g5);
            f9dVar.b(ov7.L2);
            f9dVar.b(ov7.f0);
            f9dVar.b(ov7.u1);
            f9dVar.b(ov7.d5);
            f9dVar.b(ov7.e5);
            f9dVar.b(ov7.M);
            f9dVar.b(ov7.r5);
            f9dVar.b(ov7.k5);
            this.L3.c(ov7.p0);
        }
        f9d f9dVar2 = this.L3;
        f9dVar2.b(ov7.v);
        f9dVar2.b(ov7.X4);
        f9dVar2.b(ov7.f5);
        f9dVar2.b(ov7.V);
        f9dVar2.b(ov7.Q4);
        f9dVar2.b(ov7.y5);
        f9dVar2.b(ov7.A5);
        f9dVar2.b(ov7.c3);
        f9dVar2.b(ov7.g3);
        f9dVar2.b(ov7.l5);
        f9dVar2.b(ov7.B3);
        f9dVar2.b(ov7.D3);
        f9dVar2.b(ov7.X5);
        f9dVar2.b(ov7.Y5);
        f9dVar2.b(ov7.T3);
        f9dVar2.b(ov7.U3);
        if (this.T0 == 0) {
            this.L3.b(ov7.E5);
            this.L3.b(ov7.R1);
        }
        y4(getAccountInstance());
        yfb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new bfb(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            yb3 yb3Var = this.X3;
            if (yb3Var.getParent() != null) {
                ((ViewGroup) yb3Var.getParent()).removeView(yb3Var);
            }
            this.X3 = null;
        }
        if (G3()) {
            yfb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().S3) {
            h2a F1 = getMessagesController().F1();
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new tf(a, (byte) 3));
            }
        }
        this.o4 = this.X ? bm.M(72.0f) : 0;
        this.p4 = this.X ? bm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        bm.r(this.T3);
        bm.r(this.Q3);
        this.P3.R();
        super.onFragmentDestroy();
        f9d f9dVar = this.L3;
        if (f9dVar != null) {
            f9dVar.a();
            this.L3 = null;
        }
        vk3 vk3Var = this.D1;
        if (vk3Var != null) {
            vk3Var.f1();
        }
        yna ynaVar = this.I2;
        if (ynaVar != null) {
            ynaVar.j();
        }
        uj3 uj3Var = this.J2;
        if (uj3Var != null) {
            bm.r(uj3Var);
            this.J2 = null;
        }
        UndoView undoView = this.z0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.r3.e();
        this.E2 = null;
        int i = q35.h1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.f0 != null) {
            this.K0 = f;
            vk3 vk3Var = this.D1;
            int i = 0;
            if (vk3Var == null || !vk3Var.T0()) {
                while (true) {
                    mm3[] mm3VarArr = this.f0;
                    if (i >= mm3VarArr.length) {
                        break;
                    }
                    mm3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(f);
                    e41 e41Var = this.q3;
                    if (e41Var != null) {
                        e41Var.l();
                    }
                }
                ul3 ul3Var = this.D0;
                if (ul3Var != null) {
                    ul3Var.setTranslationY(this.K0 + this.J0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                mm3[] mm3VarArr2 = this.f0;
                if (i >= mm3VarArr2.length) {
                    break;
                }
                mm3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(0.0f);
                e41 e41Var2 = this.q3;
                if (e41Var2 != null) {
                    e41Var2.l();
                }
            }
            ul3 ul3Var2 = this.D0;
            if (ul3Var2 != null) {
                ul3Var2.setTranslationY(this.J0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bm.r(this.Q3);
        this.P3.R();
        e41 e41Var = this.T;
        if (e41Var != null) {
            e41Var.b();
            this.T = null;
        }
        fl3 fl3Var = this.H3;
        if (fl3Var != null) {
            fl3Var.r = true;
            ml3 ml3Var = fl3Var.a;
            if (ml3Var != null) {
                ml3Var.onPause();
            }
        }
        q06 q06Var = this.M0;
        if (q06Var != null) {
            q06Var.v();
        }
        vk3 vk3Var = this.D1;
        if (vk3Var != null) {
            vk3Var.h1();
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
            mm3[] mm3VarArr = this.f0;
            if (i >= mm3VarArr.length) {
                return;
            }
            mm3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        kc0 kc0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (kc0Var = FilesMigrationService.e) == null) {
                    return;
                }
                kc0Var.y0();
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
                            mx7.n(this.currentAccount).Y();
                            break;
                        } else {
                            xw7.y0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            pt5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            bm.f3(new xj3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = ij7.f1().edit();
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
        nm3 nm3Var;
        mm3 mm3Var;
        sk3 sk3Var;
        z5a z5aVar;
        wb wbVar;
        super.onResume();
        x4();
        cl3 cl3Var = this.F0;
        if (cl3Var != null) {
            ArrayList arrayList = cl3Var.y;
            yfb yfbVar = cl3Var.s;
            yfbVar.k(yfbVar.g);
            yfbVar.k(yfbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = yfbVar.x(((hj3) arrayList.get(i)).c);
                if (x != null) {
                    yfbVar.Z(x);
                }
            }
        }
        fl3 fl3Var = this.H3;
        if (fl3Var != null) {
            fl3Var.r = false;
            ml3 ml3Var = fl3Var.a;
            if (ml3Var != null) {
                ml3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).v() && (wbVar = this.L0) != null && wbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                mm3[] mm3VarArr = this.f0;
                if (i2 >= mm3VarArr.length) {
                    break;
                }
                mm3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().i5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    mm3[] mm3VarArr2 = this.f0;
                    if (i3 >= mm3VarArr2.length) {
                        break;
                    }
                    mm3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        G5(-1, false);
        vk3 vk3Var = this.D1;
        if (vk3Var != null) {
            vk3Var.i1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        ul3 ul3Var = this.D0;
        if (ul3Var != null && (z5aVar = ul3Var.e0) != null) {
            z5aVar.f();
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
                nm3Var = this;
                nx2 nx2Var = new nx2(nm3Var, z4, z2, z3, parentActivity);
                if (nm3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                bm.g3(nx2Var, j);
            } else {
                nm3Var = this;
            }
        } else {
            nm3Var = this;
            if (!nm3Var.n2 && nm3Var.Y2 == 0 && nm3Var.a3 == 0 && hef.b() && !hef.a()) {
                if (nm3Var.getParentActivity() == null) {
                    return;
                }
                if (!ij7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nm3Var.getParentActivity());
                    int i5 = vxb.F5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, nm3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, nm3Var.getResourceProvider());
                    String M0 = fi6.M0(2131746940, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    alertDialog$Builder.j(fi6.M0(2131746942, null), new sj3(nm3Var, b));
                    alertDialog$Builder.g(fi6.M0(2131751731, null), new yc3((byte) 17));
                    nm3Var.showDialog(deVar);
                }
            } else if (nm3Var.Y2 == 0 && nm3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (nm3Var.getParentActivity() == null) {
                    return;
                }
                if (!ij7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nm3Var.getParentActivity());
                    int i6 = vxb.F5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, nm3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, nm3Var.getResourceProvider());
                    String M02 = fi6.M0(2131746956, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.U = M02;
                    alertDialog$Builder2.j(fi6.M0(2131746942, null), new sj3(nm3Var, b2));
                    alertDialog$Builder2.g(fi6.M0(2131751731, null), new yc3((byte) 18));
                    nm3Var.showDialog(deVar2);
                }
            }
        }
        nm3Var.f5();
        if (nm3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                mm3[] mm3VarArr3 = nm3Var.f0;
                if (i7 >= mm3VarArr3.length) {
                    break;
                }
                mm3 mm3Var2 = mm3VarArr3[i7];
                if (mm3Var2.s == 0 && mm3Var2.w == 2 && mm3Var2.c.K0() == 0 && nm3Var.y3()) {
                    nm3Var.f0[i7].c.g1(1, (int) nm3Var.O);
                }
                mm3[] mm3VarArr4 = nm3Var.f0;
                if (i7 == 0) {
                    mm3VarArr4[i7].d.getClass();
                } else {
                    mm3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        nm3Var.h5();
        nm3Var.setBulletinDelegate(new dz(nm3Var, b2));
        if (nm3Var.s3) {
            bm.Y2(nm3Var.getParentActivity(), nm3Var.classGuid);
        }
        nm3Var.H5(0, false);
        nm3Var.x5(false, true);
        nm3Var.F5(false);
        nm3Var.N2();
        nm3Var.X2();
        if (nm3Var.A0 == null || (mm3Var = nm3Var.f0[0]) == null || (sk3Var = mm3Var.d) == null) {
            return;
        }
        int i8 = sk3Var.h;
        if (i8 == 7 || i8 == 8) {
            ni7 ni7Var = nm3Var.getMessagesController().N[i8 != 7 ? (char) 1 : (char) 0];
            if (ni7Var != null) {
                nm3Var.A0.k(ni7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (doa.o() <= 0) {
            boolean z2 = o21.a;
        } else if (this.f4 && this.g4 == null) {
            a5(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(vxb.X5));
            H2();
            s5();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        nm3 nm3Var;
        fl3 fl3Var = this.H3;
        if (fl3Var == null || !fl3Var.c()) {
            if (z && (wbVar = this.L0) != null && wbVar.getVisibility() == 0) {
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
        if (!z && (nm3Var = this.Z2) != null) {
            nm3Var.removeSelfFromStack();
        }
        X2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        fl3 fl3Var = this.H3;
        if (fl3Var == null || !fl3Var.c()) {
            wb wbVar = this.L0;
            if (wbVar != null && wbVar.getVisibility() == 0) {
                wb wbVar2 = this.L0;
                if (z) {
                    wbVar2.setAlpha(1.0f - f);
                } else {
                    wbVar2.setAlpha(f);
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
            SharedPreferences.Editor edit = ij7.s1(i).a4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            ov7.f(i).k(ov7.l5, new Object[0]);
        }
        ij7.s1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        r5();
        e41 G = m41.b0(this).G(R.raw.gift, 4, fi6.M0(2131753317, null));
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
        y4a y4aVar = this.a0;
        float measuredHeight = (y4aVar == null || y4aVar.getVisibility() == 8) ? 0.0f : this.a0.getMeasuredHeight();
        float M = this.L ? bm.M(81.0f) : 0.0f;
        boolean z = this.L;
        float f8 = this.O;
        float f9 = this.z1;
        if (z) {
            f = (measuredHeight * f9) + go4.z(1.0f, f9, M, f8);
            f2 = this.z3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.z3;
        }
        float f10 = f + f2 + this.U;
        am3 am3Var = this.Y;
        float M2 = bm.M(4.0f) * ((am3Var == null || am3Var.getVisibility() != 0) ? 0.0f : this.Y.getAlpha());
        bm3 bm3Var = this.A0;
        if (bm3Var != null) {
            bm3Var.setTranslationY(f10 - M2);
            f4 = this.A0.getAlpha();
            f5 = (this.A0.getUnreadOnlyBannerHeight() + bm.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        qm3 qm3Var = this.L1;
        if (qm3Var != null) {
            qm3Var.setTranslationY(bm.U1(f3 - M2, (-bm.M(3.0f)) - (this.b0 == null ? bm.M(44.0f) : 0), this.b.e));
            f6 = this.L1.getMetadata().c.a;
            f7 = this.L1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        pm3 pm3Var = this.M1;
        if (pm3Var != null) {
            pm3Var.setTranslationY(f10 - M2);
            float X1 = bm.X1(Math.min(f6, f4), bm.M(7.0f), bm.M(50.0f));
            pm3 pm3Var2 = this.M1;
            float min = Math.min(bm.M(40.0f), (f7 + f5) - X1);
            Matrix matrix = pm3Var2.b;
            if (pm3Var2.e != X1 || pm3Var2.f != min) {
                pm3Var2.e = X1;
                pm3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, X1);
                LinearGradient linearGradient = pm3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                pm3Var2.invalidate();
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
                mm3[] mm3VarArr = this.f0;
                if (i >= mm3VarArr.length) {
                    break;
                }
                mm3VarArr[i].d.getClass();
                i++;
            }
        }
        sm5 sm5Var = this.q0;
        if (sm5Var != null) {
            sm5Var.f(true);
        }
        sm5 sm5Var2 = this.r0;
        if (sm5Var2 != null) {
            sm5Var2.f(true);
        }
        e41.e();
        return presentFragment;
    }

    public final int q3() {
        if (!this.L) {
            return bm.M(48.0f);
        }
        return bm.M(48.0f) + bm.M(81.0f);
    }

    public final void q4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            e41 I = m41.b0(this).I(R.raw.gift, fi6.M0(2131746500, null), fi6.M0(2131746499, null));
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
            getMessagesStorage().o2(userFull, false);
        }
        if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
            zu2.u(null, 2131743437, m41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = fi6.M0(2131746496, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131746497, null);
            alertDialog$Builder.j(fi6.M0(2131747473, null), null);
            showDialog(deVar);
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
        bm3 bm3Var;
        zj4 e;
        bm3 bm3Var2;
        zj4 e2;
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
                if (!ri3.D(j2) || j2 == j || j2 == 489000 || ij7.K2(getMessagesController().X1(Long.valueOf(j2)))) {
                    i7++;
                } else if (a37.v("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.U2++;
                }
                if (ri3.x(dialog)) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (getMessagesController().G2(dialog.id, true)) {
                        this.T2++;
                        int i8 = getMessagesController().v2;
                        int i9 = ij7.w5;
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
                        } else if (bf2.t0(M0)) {
                            this.T2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = ri3.y(dialog.id);
                    if (y) {
                        getMessagesController().M0(Long.valueOf(-dialog.id));
                    }
                    if (ri3.B(dialog.id)) {
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        X1 = (y || !ri3.D(dialog.id)) ? null : getMessagesController().X1(Long.valueOf(dialog.id));
                    }
                    if (X1 != null && X1.bot) {
                        int i10 = ij7.w5;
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
                    c8Var3.setText(fi6.M0(2131752047, null));
                } else {
                    c8Var3.setText(fi6.M0(2131752048, null));
                }
            } else {
                c8Var2.setVisibility(8);
            }
        }
        c8 c8Var4 = this.s1;
        if (c8Var4 != null && this.o1 != null) {
            if (this.V2 != 0 && i3 == 0 && this.a3 == 0) {
                String M02 = fi6.M0(2131743473, null);
                this.s1.k(M02, R.drawable.msg_unarchive, null);
                this.o1.setIcon(R.drawable.msg_unarchive);
                this.o1.setContentDescription(M02);
                bm3 bm3Var3 = this.A0;
                if (bm3Var3 == null || bm3Var3.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.a3 == 0) {
                String M03 = fi6.M0(2131754157, null);
                this.s1.k(M03, R.drawable.msg_archive, null);
                this.o1.setIcon(R.drawable.msg_archive);
                this.o1.setContentDescription(M03);
                bm3 bm3Var4 = this.A0;
                if (bm3Var4 == null || bm3Var4.getVisibility() != 0) {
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
                bm3 bm3Var5 = this.A0;
                if (bm3Var5 == null || bm3Var5.getVisibility() != 0) {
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
            bm3 bm3Var6 = this.A0;
            boolean z4 = bm3Var6 == null || bm3Var6.getVisibility() != 0 || ((e2 = (bm3Var2 = this.A0).e()) != null && e2.a == bm3Var2.M);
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
                        if (this.A0 != null && p3(z2) > 0.5f && (e = (bm3Var = this.A0).e()) != null && e.a == bm3Var.M) {
                            int i13 = yk4.s1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().I0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                ni7 ni7Var = (ni7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!yk4.y0(this, ni7Var, arrayList6, true, true).isEmpty() && !ni7Var.d()) {
                                    arrayList4.add(ni7Var);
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
                    this.n1.setContentDescription(fi6.M0(2131752124, null));
                } else {
                    r5 = 0;
                    t7Var.setIcon(R.drawable.msg_mute);
                    this.n1.setContentDescription(fi6.M0(2131752134, null));
                }
                c8Var = this.u1;
                if (c8Var != 0) {
                    if (this.P2 != 0) {
                        c8Var.k(fi6.M0(2131748399, r5), R.drawable.msg_markread, r5);
                        this.u1.setVisibility(0);
                    } else if (this.W2 == 0 && i3 == 0) {
                        c8Var.k(fi6.M0(2131748398, r5), R.drawable.msg_markunread, r5);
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
                    this.m1.setContentDescription(fi6.M0(2131746879, null));
                    this.p1.setText(fi6.M0(2131751412, null));
                    return;
                } else {
                    t7Var2.setIcon(R.drawable.msg_unpin);
                    this.m1.setContentDescription(fi6.M0(2131743403, null));
                    this.p1.setText(fi6.M0(2131751411, null));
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
            return bm.M(81.0f);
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
        ij7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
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
        fl3 fl3Var;
        on0 on0Var;
        boolean z2;
        boolean z3;
        o9 o9Var;
        fl3 fl3Var2;
        yz4 yz4Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z4;
        vic vicVar;
        boolean z5;
        fl3 fl3Var3;
        long j;
        xk0 b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.L1 == null || this.O1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        mn3 mn3Var = this.O1;
        final byte b2 = 0;
        String str = null;
        if (mn3Var != null) {
            try {
                ((ab9) ((ad0) mn3Var.h.getImageReceiver().n0).K).N(null);
            } catch (Exception unused) {
            }
            mn3 mn3Var2 = this.O1;
            mn3Var2.setCompact(false);
            mn3Var2.a(wkc.t0, null);
            mf0 mf0Var = mn3Var2.h;
            mf0Var.setVisibility(8);
            mf0Var.c();
        }
        byte b3 = 20;
        byte b4 = 2;
        long j4 = 0;
        final byte b5 = 1;
        if (!isInPreviewMode()) {
            byte b6 = 12;
            if (getMessagesController().x2()) {
                this.O1.setOnClickListener(new rj3(this, b6));
                this.O1.c(fi6.M0(2131754696, null), fi6.M0(2131754697, null), false, true);
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3.contains("SETUP_PASSKEY")) {
                this.O1.setOnClickListener(new rj3(this, b3));
                this.O1.b(oy3.q(fi6.M0(2131747272, null), this.O1.c, new xj3(this, b6)), fi6.M0(2131747273, null));
                this.O1.setOnCloseListener(new rj3(this, (byte) 25));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3.contains("PREMIUM_GRACE")) {
                this.O1.setOnClickListener(new rj3(this, (byte) 26));
                this.O1.b(oy3.q(fi6.M0(2131749263, null), this.O1.c, new xj3(this, b6)), fi6.M0(2131749267, null));
                this.O1.setOnCloseListener(new rj3(this, (byte) 27));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().z3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().z3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                xa7.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable E5 = xa7.E5(oy3.m(spannableStringBuilder, this.O1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.O1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                xa7.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.O1.b(E5, xa7.E5(oy3.m(spannableStringBuilder2, this.O1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.O1.d.getPaint().getFontMetricsInt(), false));
                this.O1.setOnClickListener(new View.OnClickListener(this) { // from class: ik3
                    public final /* synthetic */ nm3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        nm3 nm3Var = this.b;
                        switch (b7) {
                            case 0:
                                v11.u(nm3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                nm3Var.m4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
                this.O1.setOnCloseListener(new View.OnClickListener(this) { // from class: ik3
                    public final /* synthetic */ nm3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        nm3 nm3Var = this.b;
                        switch (b7) {
                            case 0:
                                v11.u(nm3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                nm3Var.m4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.Y2 == 0 && this.a3 == 0 && ij7.s1(this.currentAccount).x3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    a7b v = a7b.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = ri3.n(starsSubscription.peer);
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
                            a7b v2 = a7b.v(this.currentAccount, false);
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
                                    long n2 = ri3.n(starsSubscription2.peer);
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
                                            sb2.append(klc.r(X1));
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
                            this.O1.setOnClickListener(new View.OnClickListener() { // from class: jk3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    nm3 nm3Var = nm3.this;
                                    new v8b(nm3Var.getParentActivity(), nm3Var.getResourceProvider(), j2, 2, sb3, new mj3(nm3Var, (byte) 21), j3).show();
                                }
                            });
                            mn3 mn3Var3 = this.O1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            mn3Var3.b(g9b.c1(false, fi6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), fi6.M0(2131744549, null));
                            this.O1.setOnCloseListener(new rj3(this, (byte) 13));
                        }
                        if (this.Y2 != 0 && this.a3 == j && !getMessagesController().O3() && (b = zk0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().y3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            xk0 b7 = zk0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b7.c;
                            this.O1.setOnClickListener(new eh3(this, b7, (byte) 6));
                            this.O1.a(this.currentAccount, arrayList3);
                            this.O1.b(oy3.q(bm.Q2(arrayList3.size() == 1 ? fi6.a0(null, null, 2131753692, klc.l((TLRPC.User) arrayList3.get(0))) : fi6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), vxb.C6, 2, null, null), this.O1.c, new xj3(this, b6)), fi6.a0(null, null, arrayList3.size() == 1 ? 2131753693 : 2131753696, new Object[0]));
                            this.O1.setOnCloseListener(new rj3(this, (byte) 14));
                            a7b.v(this.currentAccount, false).U();
                        } else if (this.Y2 != 0 && this.a3 == j && ij7.s1(this.currentAccount).x3.contains("BIRTHDAY_SETUP") && getMessagesController().Y1(getUserConfig().e()) != null && getMessagesController().Y1(getUserConfig().e()).birthday == null) {
                            by2.r(this.currentAccount).D(false);
                            this.O1.setOnClickListener(new rj3(this, (byte) 15));
                            this.O1.b(oy3.q(fi6.M0(2131753698, null), this.O1.c, new xj3(this, b6)), fi6.a0(null, null, 2131753699, new Object[0]));
                            this.O1.setOnCloseListener(new rj3(this, (byte) 16));
                        } else if (!((ij7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? ij7.s1(this.currentAccount).x3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.O1.setOnClickListener(new f20((byte) 3));
                            this.O1.b(oy3.m(bm.Q2(fi6.M0(2131749429, null), vxb.C6, 2, null, null), null, false, null, 0), fi6.a0(null, null, 2131753318, new Object[0]));
                            this.O1.setOnCloseListener(new rj3(this, (byte) 17));
                        } else if (!ij7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j && ij7.s1(this.currentAccount).x3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && my6.d0(this.currentAccount).i0(false) != null) {
                            this.O1.setOnClickListener(new rj3(this, (byte) 18));
                            this.O1.b(bm.Q2(fi6.a0(null, null, 2131745703, my6.d0(this.currentAccount).i0(false)), vxb.C6, 2, null, null), fi6.M0(2131745704, null));
                        } else if (ij7.s1(this.currentAccount).N3() || this.Y2 != 0 || this.a3 != j || ((!(ij7.s1(this.currentAccount).x3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!ij7.s1(this.currentAccount).x3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!wkc.h(this.currentAccount).p() ? my6.d0(this.currentAccount).i0(false) == null : o21.b() || my6.d0(this.currentAccount).i0(true) == null))) {
                            if (this.Q1 != null && this.R1 != null) {
                                if (r0.longValue() / this.R1.longValue() < 0.3f) {
                                    ij7.e1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > ij7.e1().getLong("cache_hint_showafter", j)) {
                                    this.O1.setOnClickListener(new rj3(this, (byte) 22));
                                    this.O1.b(bm.Q2(fi6.a0(null, null, 2131752007, bm.j0(this.Q1.longValue(), false, false)), vxb.C6, 2, null, null), fi6.M0(2131752008, null));
                                }
                            }
                            if (this.Y2 == 0 && this.a3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && ij7.s1(this.currentAccount).x3.contains("USERPIC_SETUP"))) {
                                this.O1.setOnClickListener(new rj3(this, (byte) 23));
                                this.O1.h.setVisibility(0);
                                ad0 ad0Var = new ad0((rxb) null);
                                ad0Var.setBounds(0, 0, bm.M(36.0f), bm.M(36.0f));
                                long e = getUserConfig().e();
                                ad0Var.A = true;
                                ad0Var.b = true;
                                ad0Var.c = false;
                                int i5 = vxb.j8[ad0.d(e)];
                                rxb rxbVar = ad0Var.z;
                                ad0Var.d = vxb.u0(i5, rxbVar);
                                ad0Var.e = vxb.u0(vxb.k8[ad0.d(e)], rxbVar);
                                ad0Var.n = (byte) 0;
                                ad0Var.m = false;
                                ad0.a("", "", "", ad0Var.q);
                                ad0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.O1.h.setImageDrawable(ad0Var);
                                this.O1.b(oy3.q(fi6.M0(2131749022, null), this.O1.c, new xj3(this, b6)), fi6.M0(2131749021, null));
                                this.O1.setOnCloseListener(new rj3(this, (byte) 24));
                            } else if (this.Y2 == 0 && this.a3 == 0 && org.telegram.messenger.a.a != null) {
                                for (String str2 : ij7.s1(this.currentAccount).x3) {
                                    org.telegram.messenger.a.a.getClass();
                                }
                            }
                        } else {
                            this.C3 = ij7.s1(this.currentAccount).x3.contains("PREMIUM_UPGRADE");
                            this.O1.setOnClickListener(new rj3(this, (byte) 21));
                            this.O1.b(bm.Q2(fi6.a0(null, null, this.C3 ? 2131745574 : 2131743364, my6.d0(this.currentAccount).i0(false)), vxb.C6, 2, null, null), fi6.M0(this.C3 ? 2131743367 : 2131745575, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
                        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tL_getStarsSubscriptions.missing_balance = true;
                        tL_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tL_getStarsSubscriptions, new d6b(v, b4));
                    }
                }
                j = 0;
                if (this.Y2 != 0) {
                }
                if (this.Y2 != 0) {
                }
                if (!((ij7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? ij7.s1(this.currentAccount).x3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            fl3Var = this.H3;
            on0Var = this.b;
            if ((fl3Var != null && fl3Var.c()) || on0Var.f) {
                z = false;
            }
            this.L1.j(this.O1, z, true);
            L2(true);
            if (this.fragmentView != null && this.L1 != null) {
                z4 = isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0 && !getMessagesController().R1().b.isEmpty() && ((fl3Var3 = this.H3) == null || !fl3Var3.c()) && !on0Var.f;
                if (z4) {
                    if (this.P1 == null) {
                        vic vicVar2 = new vic(getParentActivity());
                        this.P1 = vicVar2;
                        this.L1.addView(vicVar2);
                    }
                    vic vicVar3 = this.P1;
                    int i6 = this.currentAccount;
                    TextView textView = vicVar3.c;
                    TextView textView2 = vicVar3.b;
                    ArrayList arrayList4 = ij7.s1(i6).R1().b;
                    uic uicVar = vicVar3.d;
                    uicVar.setText(fi6.M0(2131743468, null));
                    uicVar.a(false, false);
                    uic uicVar2 = vicVar3.e;
                    uicVar2.setText(fi6.M0(2131743458, null));
                    uicVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            ric ricVar = (ric) arrayList4.get(0);
                            boolean z6 = ricVar.a;
                            String str3 = ricVar.f;
                            textView2.setText(fi6.M0(z6 ? 2131743448 : 2131743449, null));
                            String valueOf = String.valueOf(ricVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String j9 = o40.j(valueOf, str3);
                            if (ricVar.a) {
                                textView.setText(fi6.a0(null, null, 2131743450, "@" + ri3.s(ricVar.c), j9));
                                z5 = true;
                            } else {
                                textView.setText(fi6.a0(null, null, 2131743451, j9));
                                z5 = false;
                            }
                            uicVar.setOnClickListener(new en1(this, z5, i6, arrayList4));
                            uicVar2.setOnClickListener(new ue((Object) vicVar3, i6, (Object) arrayList4, (byte) 20));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(fi6.M0(2131743449, null));
                            String str4 = ((ric) arrayList4.get(0)).f;
                            int i7 = 1;
                            while (true) {
                                if (i7 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((ric) arrayList4.get(i7)).f)) {
                                    break;
                                } else {
                                    i7++;
                                }
                            }
                            if (str == null) {
                                textView.setText(fi6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(fi6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    uicVar.setOnClickListener(new en1(this, z5, i6, arrayList4));
                    uicVar2.setOnClickListener(new ue((Object) vicVar3, i6, (Object) arrayList4, (byte) 20));
                }
                vicVar = this.P1;
                if (vicVar != null) {
                    this.L1.j(vicVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.L1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0) {
                c05 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().a4;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        TL_payments.TL_getStarGiftActiveAuctions tL_getStarGiftActiveAuctions = new TL_payments.TL_getStarGiftActiveAuctions();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            zz4 zz4Var = (zz4) longSparseArray.valueAt(i8);
                            yz4 yz4Var2 = zz4Var.b;
                            if (yz4Var2 != null && !yz4Var2.f() && (tL_starGiftAuctionState = (yz4Var = zz4Var.b).f) != null && (i = yz4Var.e.bid_date) > 0) {
                                arrayList5.add(Long.valueOf((i << 32) | tL_starGiftAuctionState.version));
                            }
                        }
                        Collections.sort(arrayList5);
                        int size2 = arrayList5.size();
                        long j10 = 0;
                        int i9 = 0;
                        while (i9 < size2) {
                            Object obj = arrayList5.get(i9);
                            i9++;
                            Long l = (Long) obj;
                            j10 = my6.r(my6.r(j10, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        tL_getStarGiftActiveAuctions.hash = j10;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(tL_getStarGiftActiveAuctions, new tc(0 == true ? 1 : 0), new ey4((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((fl3Var2 = this.H3) == null || !fl3Var2.c()) && !on0Var.f)) {
                            z3 = true;
                            if (z3 && this.N1 == null) {
                                o9 o9Var2 = new o9(getParentActivity(), this.currentAccount);
                                this.N1 = o9Var2;
                                this.L1.addView(o9Var2);
                            }
                            o9Var = this.N1;
                            if (o9Var != null) {
                                this.L1.j(o9Var, z3, true);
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
                        this.N1 = o9Var22;
                        this.L1.addView(o9Var22);
                    }
                    o9Var = this.N1;
                    if (o9Var != null) {
                    }
                }
            } else {
                z2 = false;
            }
            z3 = z2;
            if (z3) {
            }
            o9Var = this.N1;
            if (o9Var != null) {
            }
        }
        z = false;
        fl3Var = this.H3;
        on0Var = this.b;
        if (fl3Var != null) {
            z = false;
            this.L1.j(this.O1, z, true);
            L2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                vicVar = this.P1;
                if (vicVar != null) {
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

    public final ni7 s3(mm3 mm3Var) {
        if (mm3Var == null) {
            return null;
        }
        int i = mm3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().N[mm3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void s4() {
        ij7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        r5();
        e41 K = m41.b0(this).K(R.raw.chats_infotip, fi6.M0(2131753700, null), fi6.M0(2131745129, null), new mj3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void s5() {
        tc9 tc9Var;
        jm3 jm3Var;
        try {
            vk3 vk3Var = this.D1;
            if (vk3Var != null && vk3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(vxb.He));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(vxb.s8));
            }
            bm3 bm3Var = this.A0;
            int i = 0;
            if (bm3Var != null && (bm3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                ((GradientDrawable) this.A0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.C() ? vxb.pi : vxb.E8));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(vxb.K8), false);
                    this.actionBar.P(getThemedColor(vxb.L8), true);
                }
                if (this.actionBar.C()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(vxb.X5));
                }
                y5();
            }
            if (this.f0 != null) {
                while (true) {
                    mm3[] mm3VarArr = this.f0;
                    if (i >= mm3VarArr.length) {
                        break;
                    }
                    mm3 mm3Var = mm3VarArr[i];
                    if (mm3Var != null && (jm3Var = mm3Var.a) != null) {
                        jm3Var.setGlowColor(getThemedColor(vxb.X5));
                    }
                    i++;
                }
            }
            ul3 ul3Var = this.D0;
            if (ul3Var != null && (tc9Var = ul3Var.b0) != null) {
                tc9Var.setGlowColor(getThemedColor(vxb.X5));
            }
            xk3 xk3Var = this.E1;
            if (xk3Var != null) {
                xk3Var.setScrimViewBackgroundColor(getThemedColor(vxb.X5));
            }
            sm5 sm5Var = this.q0;
            if (sm5Var != null) {
                sm5Var.i(getThemedColor(vxb.oj));
            }
            sm5 sm5Var2 = this.r0;
            if (sm5Var2 != null) {
                sm5Var2.i(getThemedColor(vxb.oj));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        cl3 cl3Var = this.F0;
        if (cl3Var != null) {
            if (!this.H0 || z) {
                cl3Var.setVisibility(8);
            } else {
                cl3Var.setVisibility(0);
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
        hl3 hl3Var;
        om omVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (hl3Var = this.N0) != null && (hl3Var.getContentView() instanceof jaa)) {
            sva titleTextView = this.actionBar.getTitleTextView();
            jaa jaaVar = (jaa) this.N0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                omVar = this.F3;
            }
            omVar = null;
            jaaVar.y(omVar, titleTextView);
        }
        cl3 cl3Var = this.F0;
        if (cl3Var != null) {
            jo joVar = cl3Var.U;
            cl3Var.V.a(i == 2131751764 ? bm.H2(fi6.M0(2131743669, null), true, bm.M(2.6666667f), bm.M(2.0f)) : null, true);
            if (str != null) {
                cl3Var.h0 = true;
                if (cl3Var.i0 != i) {
                    cl3Var.i0 = i;
                    joVar.c(fi6.M0(i, str), !fi6.a0, true);
                }
            } else {
                cl3Var.h0 = false;
                cl3Var.i0 = 0;
                joVar.c(cl3Var.g0, !fi6.a0, true);
            }
            cl3Var.a.a(cl3Var.h0, true);
            cl3Var.M0.F(joVar);
        }
    }

    public final float t3() {
        fl3 fl3Var = this.H3;
        if (fl3Var == null || !fl3Var.c()) {
            return 0.0f;
        }
        return this.H3.e;
    }

    public final void t4() {
        ij7.s1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        r5();
        e41 G = m41.b0(this).G(R.raw.gift, 4, fi6.M0(2131753317, null));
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
        ni7 ni7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.A0 == null || this.inPreviewMode || this.s3) {
            return;
        }
        fl3 fl3Var = this.H3;
        if (fl3Var == null || !fl3Var.c()) {
            q06 q06Var = this.M0;
            String str = null;
            if (q06Var != null) {
                q06Var.v();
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
                        sk3 sk3Var = this.f0[0].d;
                        sk3Var.h = 0;
                        sk3Var.f();
                        mm3 mm3Var = this.f0[0];
                        mm3Var.s = this.T0;
                        mm3Var.d.f();
                    }
                    this.f0[1].setVisibility(8);
                    mm3 mm3Var2 = this.f0[1];
                    mm3Var2.h = 0;
                    sk3 sk3Var2 = mm3Var2.d;
                    sk3Var2.h = 0;
                    sk3Var2.f();
                    mm3 mm3Var3 = this.f0[1];
                    mm3Var3.s = this.T0;
                    mm3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.X3 != null) ? false : z2;
                        if (!this.s3) {
                            on0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        mm3[] mm3VarArr = this.f0;
                        if (i >= mm3VarArr.length) {
                            break;
                        }
                        mm3 mm3Var4 = mm3VarArr[i];
                        if (mm3Var4.s == 0 && mm3Var4.w == 2 && y3() && ((K0 = this.f0[i].c.K0()) == 0 || K0 == 1)) {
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
                bm3 bm3Var = this.A0;
                bm3Var.h.clear();
                bm3Var.l0.clear();
                bm3Var.n0.clear();
                bm3Var.o0.clear();
                bm3Var.p0.clear();
                bm3Var.q0.clear();
                bm3Var.N = 0;
                int size2 = T0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((ni7) T0.get(i2)).d()) {
                        this.A0.b(i2, 0, fi6.M0(2131750766, str), null, false, true, ((ni7) T0.get(i2)).p);
                        z5 = z6;
                    } else {
                        ni7 ni7Var2 = (ni7) T0.get(i2);
                        z5 = z6;
                        this.A0.b(i2, ni7Var2.o, ni7Var2.b, ni7Var2.c, ni7Var2.n, false, ((ni7) T0.get(i2)).p);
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
                            bm3 bm3Var2 = this.A0;
                            if (bm3Var2.k(bm3Var2.m0.get(currentTabId, -1))) {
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
                    mm3[] mm3VarArr2 = this.f0;
                    if (i3 >= mm3VarArr2.length) {
                        break;
                    }
                    if (mm3VarArr2[i3].h >= T0.size()) {
                        this.f0[i3].h = T0.size() - 1;
                    }
                    this.f0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                bm3 bm3Var3 = this.A0;
                bm3Var3.G.setItemAnimator(z8 ? bm3Var3.u0 : null);
                bm3Var3.J.f();
                if (isEmpty) {
                    o5(z10);
                }
                bm3 bm3Var4 = this.A0;
                int currentTabId2 = bm3Var4.getCurrentTabId();
                ArrayList arrayList = bm3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((zj4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((zj4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    bm3 bm3Var5 = this.A0;
                    ArrayList arrayList2 = bm3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        bm3Var5.i((zj4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            q5(r5);
            int i5 = this.f0[r5].s;
            if ((i5 == 7 || i5 == 8) && (ni7Var = getMessagesController().N[i5 - 7]) != null) {
                for (int i6 = 0; i6 < T0.size(); i6++) {
                    ni7 ni7Var3 = (ni7) T0.get(i6);
                    if (ni7Var3 == null || ni7Var3.a != ni7Var.a) {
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
        return -bm.X1(this.b.e, bm.M(4.0f), bm.M(48.0f));
    }

    public final /* synthetic */ void u4() {
        ij7.s1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        r5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        ul3 ul3Var;
        boolean z4;
        usc uscVar;
        if (!this.s3 || this.n2 || (ul3Var = this.D0) == null) {
            return;
        }
        ArrayList<nl4> currentSearchFilters = ul3Var.getCurrentSearchFilters();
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
                uscVar = this.b0;
                if (uscVar != null) {
                    uscVar.c(z4, true);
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
        uscVar = this.b0;
        if (uscVar != null) {
        }
        this.c0.setEnabled(z4);
        this.s.a(z4, true);
    }

    @Override // vp6
    public final void v() {
        S4(true, true);
    }

    public final yfb v3() {
        return getMessagesController().O1();
    }

    public final /* synthetic */ void v4() {
        ij7.s1(this.currentAccount).w4(0L, this.C3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        r5();
    }

    public final void v5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        tt4 tt4Var = this.u0;
        if (tt4Var != null) {
            tt4Var.setTranslationY(f);
        }
        tt4 tt4Var2 = this.v0;
        if (tt4Var2 != null) {
            tt4Var2.setTranslationY(f - bm.M(52.0f));
            sm5 sm5Var = this.q0;
            if (sm5Var != null) {
                sm5Var.setTranslationY(f - bm.M(52.0f));
            }
        }
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        if (i == 1) {
            Y2();
            a3();
            d3();
            Q2();
            b3();
            am3 am3Var = this.Y;
            on0 on0Var = this.b;
            am3Var.setBlurredBackgroundVisibility(on0Var.e);
            float a = wve.a(on0Var.e);
            mf0 mf0Var = this.d3;
            if (mf0Var != null) {
                mf0Var.setScaleX(a);
                this.d3.setScaleY(a);
                this.d3.setAlpha(a);
                this.d3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.w0 != null) {
                float U1 = bm.U1(0.9f, 1.0f, a);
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

    public final UndoView w3() {
        j3();
        UndoView[] undoViewArr = this.z0;
        UndoView undoView = undoViewArr[0];
        if (undoView != null && undoView.getVisibility() == 0) {
            UndoView undoView2 = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView2;
            undoView2.d(2, true);
            gm3 gm3Var = (gm3) this.fragmentView;
            gm3Var.removeView(undoViewArr[0]);
            gm3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final /* synthetic */ void w4() {
        ij7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
        r5();
    }

    public final void w5(boolean z) {
        boolean z2 = this.n2;
        boolean z3 = (!z2 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && (!this.l2 || z2) && !this.a4;
        tt4 tt4Var = this.u0;
        if (tt4Var != null) {
            tt4Var.e(z3, z);
        }
        tt4 tt4Var2 = this.v0;
        if (tt4Var2 != null) {
            tt4Var2.e(z3, z);
        }
    }

    public final ni7 x3() {
        mm3[] mm3VarArr = this.f0;
        if (mm3VarArr != null && mm3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (ni7) T0.get(i);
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
        mm3 mm3Var;
        if (this.T0 != 0) {
            return;
        }
        xj3 xj3Var = this.Q3;
        bm.r(xj3Var);
        bm.g3(xj3Var, 500L);
        mm3[] mm3VarArr = this.f0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        jm3 jm3Var = (mm3VarArr == null || (mm3Var = mm3VarArr[0]) == null) ? null : mm3Var.a;
        if (bm.R1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).r0;
        }
        wha whaVar = this.P3;
        if (jm3Var != null && !this.s3 && jm3Var.getScrollState() == 0) {
            pd3 pd3Var = be4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof wp6) && ((wp6) eVar).d0() == this) {
                        e = be4.e(eVar) && !be4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = jm3Var.getPaddingTop() + this.O;
                            float height = jm3Var.getHeight() - jm3Var.getPaddingBottom();
                            i = 0;
                            while (i < jm3Var.getChildCount()) {
                                View childAt = jm3Var.getChildAt(i);
                                if ((childAt instanceof ji3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((ji3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (bf2.V(getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().U.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    xa7 xa7Var = (xa7) obj;
                                                    if (xa7Var.f1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, xa7Var.f1());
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
                            Object obj2 = whaVar.b;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) whaVar.e).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    whaVar.r(jArr3, uptimeMillis);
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
                            whaVar.R();
                            whaVar.e = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = be4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = jm3Var.getPaddingTop() + this.O;
                float height2 = jm3Var.getHeight() - jm3Var.getPaddingBottom();
                i = 0;
                while (i < jm3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = whaVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                whaVar.R();
                whaVar.e = linkedHashMap2;
                return;
            }
        }
        whaVar.R();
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
                        if (getFileLoader().U(((xa7) getDownloadController().H.get(i)).T0())) {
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
                this.p0.setSubtext(fi6.M0(z4 ? z5 ? 2131748326 : 2131748325 : 2131748324, null));
                this.o0.b(z4, z5, z);
            }
        }
    }

    public final boolean y3() {
        if (this.n2 || this.T0 != 0 || this.a3 != 0 || this.Y2 != 0) {
            return false;
        }
        ij7 messagesController = getMessagesController();
        messagesController.getClass();
        return doa.m1 && messagesController.T.f(2305843009213693953L) != null;
    }

    public final void y5() {
        if (!this.u3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.Y2 == 0 && this.a3 == 0) ? vxb.p8 : vxb.I8);
        a aVar = this.actionBar;
        int i = vxb.s8;
        aVar.L(hp2.f(this.z1, themedColor, getThemedColor(i)), false);
        this.actionBar.L(hp2.f(this.z1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(hp2.f(this.z1, getThemedColor((this.Y2 == 0 && this.a3 == 0) ? vxb.n8 : vxb.H8), getThemedColor(vxb.t8)), false);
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
            ij7 messagesController = getMessagesController();
            wl7 messagesStorage = messagesController.getMessagesStorage();
            kg7 kg7Var = new kg7(messagesController, j2);
            qr3 qr3Var = messagesStorage.a;
            bh2 bh2Var = new bh2((Object) messagesStorage, j2, (Object) kg7Var, (byte) 5);
            j2 = j2;
            qr3Var.b(bh2Var);
        }
        getMessagesController().w3(j2, 0L);
        ij7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void z5() {
        yna ynaVar;
        vk3 vk3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (vk3Var == null) {
            if (this.T0 == 10) {
                B3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        A5();
        if (arrayList.isEmpty()) {
            String M0 = fi6.M0((this.T0 == 3 && this.h2 == null) ? 2131750529 : 2131745303, null);
            boolean z = this.W3;
            boolean isEmpty = arrayList.isEmpty();
            a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.R(M0, true, 350L, f73.h);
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
                if (!this.c4 && (ynaVar = this.I2) != null) {
                    this.c4 = true;
                    String M02 = fi6.M0(2131745063, null);
                    ynaVar.j();
                    ynaVar.G = M02;
                    ((sva) ynaVar.a[0].f).l(M02, false);
                    wea weaVar = new wea(ynaVar, (byte) 6);
                    ynaVar.H = weaVar;
                    bm.g3(weaVar, 1000L);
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
                    M1 = ri3.j(getMessagesController().P2(longValue));
                }
                j += M1;
            }
            this.E1.i(i, j, true);
            this.D1.H2();
            boolean z2 = this.W3;
            boolean isEmpty2 = arrayList.isEmpty();
            a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(fi6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.R(fi6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, f73.h);
            }
        }
        this.W3 = arrayList.isEmpty();
    }

    @Override // vp6
    public final void H() {
    }
}
