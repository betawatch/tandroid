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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class bm3 extends e implements zu7, mo4, ab4, bp6 {
    public static boolean F4;
    public static final boolean[] G4 = new boolean[4];
    public static final ii3 H4 = new ii3((byte) 1);
    public static float I4;
    public pl3 A0;
    public yb2 A1;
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
    public il3 D0;
    public jk3 D1;
    public boolean D2;
    public Long D3;
    public int D4;
    public boolean E;
    public cra E0;
    public lk3 E1;
    public vl3 E2;
    public Drawable E3;
    public int E4;
    public boolean F;
    public qk3 F0;
    public t7 F1;
    public ArrayList F2;
    public om F3;
    public boolean G;
    public cm3 G0;
    public final TextPaint G1;
    public String G2;
    public yn G3;
    public TLRPC.RequestPeerType H;
    public boolean H0;
    public hk3 H1;
    public CharSequence H2;
    public tk3 H3;
    public long I;
    public float I0;
    public FrameLayout I1;
    public vma I2;
    public final ik3 I3;
    public ValueAnimator J;
    public float J0;
    public hk3 J1;
    public gg3 J2;
    public final ik3 J3;
    public ValueAnimator K;
    public float K0;
    public FrameLayout K1;
    public final ArrayList K2;
    public cv4 K3;
    public boolean L;
    public wb L0;
    public em3 L1;
    public boolean L2;
    public t7d L3;
    public boolean M;
    public wz5 M0;
    public dm3 M1;
    public int M2;
    public Drawable M3;
    public boolean N;
    public vk3 N0;
    public n9 N1;
    public int N2;
    public int N3;
    public float O;
    public boolean O0;
    public an3 O1;
    public boolean O2;
    public boolean O3;
    public boolean P;
    public boolean P0;
    public nhc P1;
    public int P2;
    public final uga P3;
    public int Q;
    public long Q0;
    public Long Q1;
    public int Q2;
    public final lj3 Q3;
    public boolean R;
    public long R0;
    public Long R1;
    public int R2;
    public boolean R3;
    public boolean S;
    public long S0;
    public kq2 S1;
    public int S2;
    public boolean S3;
    public e41 T;
    public int T0;
    public ArrayList T1;
    public int T2;
    public final lj3 T3;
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
    public j28 X0;
    public boolean X1;
    public boolean X2;
    public mb3 X3;
    public ol3 Y;
    public yh3 Y0;
    public long Y1;
    public int Y2;
    public String Y3;
    public p4a Z;
    public yh3 Z0;
    public TLObject Z1;
    public bm3 Z2;
    public ArrayList Z3;
    public final byte a;
    public c4a a0;
    public boolean a1;
    public int a2;
    public long a3;
    public boolean a4;
    public final nn0 b;
    public lrc b0;
    public boolean b1;
    public int b2;
    public TLRPC.Chat b3;
    public CharSequence b4;
    public final nn0 c;
    public dl4 c0;
    public final ArrayList c1;
    public boolean c2;
    public TLRPC.ChatFull c3;
    public boolean c4;
    public final nn0 d;
    public float d0;
    public boolean d1;
    public boolean d2;
    public lf0 d3;
    public float d4;
    public final nn0 e;
    public ValueAnimator e0;
    public boolean e1;
    public boolean e2;
    public zc0 e3;
    public boolean e4;
    public final nn0 f;
    public am3[] f0;
    public boolean f1;
    public int f2;
    public long f3;
    public boolean f4;
    public t7 g0;
    public oe0 g1;
    public boolean g2;
    public boolean g3;
    public ValueAnimator g4;
    public final nn0 h;
    public t7 h0;
    public final Paint h1;
    public String h2;
    public boolean h3;
    public mt5 h4;
    public zs3 i0;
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
    public final nn0 n;
    public t7 n0;
    public t7 n1;
    public boolean n2;
    public int n3;
    public int n4;
    public n59 o0;
    public t7 o1;
    public boolean o2;
    public boolean o3;
    public int o4;
    public c8 p0;
    public c8 p1;
    public String p2;
    public boolean p3;
    public int p4;
    public yl5 q0;
    public c8 q1;
    public String q2;
    public e41 q3;
    public int q4;
    public final nn0 r;
    public yl5 r0;
    public c8 r1;
    public final ll7 r2;
    public final po r3;
    public final et3 r4;
    public final nn0 s;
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
    public it4 u0;
    public c8 u1;
    public boolean u2;
    public boolean u3;
    public final s45 u4;
    public it4 v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final sm0 v4;
    public final bcd w;
    public l61 w0;
    public float w1;
    public boolean w2;
    public float w3;
    public final sm0 w4;
    public boolean x;
    public t02 x0;
    public float x1;
    public boolean x2;
    public ValueAnimator x3;
    public final sm0 x4;
    public int y;
    public int y0;
    public AnimatorSet y1;
    public boolean y2;
    public float y3;
    public final sm0 y4;
    public final UndoView[] z0;
    public float z1;
    public boolean z2;
    public float z3;
    public tj3 z4;

    public bm3(Bundle bundle) {
        super(bundle);
        sm0 sm0Var;
        sm0 sm0Var2;
        sm0 sm0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        t63 t63Var = t63.h;
        this.b = new nn0(1, this, t63Var, 350L, false);
        this.c = new nn0(2, this, t63Var, 350L, false);
        this.d = new nn0(3, this, t63Var, 350L, false);
        this.e = new nn0(4, this, t63Var, 350L, false);
        this.f = new nn0(5, this, t63Var, 350L, false);
        this.h = new nn0(6, this, t63Var, 350L, false);
        this.n = new nn0(7, this, t63Var, 350L, false);
        this.r = new nn0(8, this, t63Var, 350L, false);
        this.s = new nn0(9, this, t63Var, 350L, false);
        this.w = new bcd(new lj3(this, (byte) 7));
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
        this.r2 = new ll7();
        this.K2 = new ArrayList();
        this.L2 = true;
        this.r3 = new po((int[]) null);
        this.I3 = new ik3(this, (byte) 0);
        this.J3 = new ik3(this, (byte) 1);
        this.N3 = -4;
        this.O3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = od4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.P3 = new uga(new hu3((byte) 23), (HashSet) hashMap.get(Integer.valueOf(i2)), new te(i2, (byte) 5));
        this.Q3 = new lj3(this, (byte) 8);
        this.R3 = true;
        this.T3 = new lj3(this, (byte) 9);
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
        s45 d = this.glassEngine.d(new hj3(this, (byte) 10));
        this.u4 = d;
        if (i >= 31) {
            et3 et3Var = new et3(false);
            this.r4 = et3Var;
            v45 v45Var = new v45(d);
            this.t4 = v45Var;
            v45Var.f = d;
            v45Var.d = et3Var;
            v45Var.e = -2;
            v45 v45Var2 = new v45(null);
            this.s4 = v45Var2;
            v45Var2.f = d;
            v45Var2.d = et3Var;
            v45Var2.e = -3;
            sm0Var2 = new sm0(v45Var, v45Var, v45Var);
            this.x4 = sm0Var2;
            sm0Var2.k = true;
            int M = be6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
            sm0Var2.d = M;
            sm0Var2.e = M;
            sm0Var = new sm0(v45Var2, v45Var2, v45Var2);
            this.v4 = sm0Var;
            sm0Var.k = true;
            int M2 = bm.M(48.0f);
            sm0Var.d = M2;
            sm0Var.e = M2;
            sm0Var3 = new sm0(v45Var2, v45Var2, v45Var2);
            this.w4 = sm0Var3;
        } else {
            this.r4 = null;
            this.s4 = null;
            this.t4 = null;
            sm0Var = new sm0(d, d, d);
            this.v4 = sm0Var;
            sm0Var2 = new sm0(d, d, d);
            this.x4 = sm0Var2;
            sm0Var3 = new sm0(d, d, d);
            this.w4 = sm0Var3;
        }
        sm0 sm0Var4 = new sm0(d, d, d);
        this.y4 = sm0Var4;
        y35 y35Var = this.glassEngine;
        sm0Var2.j = y35Var;
        sm0Var.j = y35Var;
        sm0Var3.j = y35Var;
        sm0Var4.j = y35Var;
    }

    public static void B3(kw1 kw1Var, pa7 pa7Var) {
        if (pa7Var == null || !pa7Var.s2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(pa7Var.z) ? pa7Var.z : pa7Var.v;
            CharSequence y1 = bm.y1(charSequence, pa7Var.a2, null);
            if (y1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) y1;
                rr4[] rr4VarArr = (rr4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), rr4.class);
                if (rr4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(rr4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(rr4VarArr[0]);
                    for (int i = 1; i < rr4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(rr4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(rr4VarArr[i]);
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
                    kw1Var.Mb(pa7Var.M1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public static yh3 m3(am3 am3Var) {
        xl3 xl3Var = am3Var.a;
        for (int i = 0; i < xl3Var.getChildCount(); i++) {
            View childAt = xl3Var.getChildAt(i);
            if (childAt instanceof yh3) {
                yh3 yh3Var = (yh3) childAt;
                if (yh3Var.V()) {
                    return yh3Var;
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
        xi7 s1 = xi7.s1(i);
        byte b = 1;
        if (s1.m2 == 0 && !s1.getUserConfig().T) {
            SharedPreferences sharedPreferences = xi7.s1(s1.currentAccount).Z3;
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
                s1.getConnectionsManager().sendRequest(getnotifysettings, new be7(s1, i2, b));
            }
            s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new id7(s1, (byte) 7));
        }
        if (!s1.getUserConfig().U && !s1.n2) {
            s1.n2 = true;
            s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new id7(s1, (byte) 13));
        }
        s1.d3(0, 0, 100, true, null);
        if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.w3)) {
            TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
            tL_help_getRecentMeUrls.referer = s1.w3;
            s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new id7(s1, (byte) 6));
        }
        s1.o3(0, njc.h(i).f(), false);
        sx2.r(i).f();
        dy6.d0(i).w(false);
        bm.g3(new ed3(k5Var, (byte) 5), 200L);
        Iterator it = s1.B3.iterator();
        while (it.hasNext()) {
            dy6.d0(i).e1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    public final void A2(bl4 bl4Var) {
        il3 il3Var;
        if (!this.s3 || (il3Var = this.D0) == null) {
            return;
        }
        ArrayList arrayList = il3Var.D0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (bl4Var.b((bl4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(bl4Var);
        ol3 ol3Var = this.Y;
        ol3Var.H.add(bl4Var);
        ol3Var.K = r1.size() - 1;
        ol3Var.f();
        this.Y.r.getText().clear();
        t5(true, null, null, false, true);
    }

    public final void A3(boolean z) {
        if (this.H3.c()) {
            z = true;
        }
        if (z && this.d2) {
            return;
        }
        this.a4 = z;
        v5(true);
        if (z) {
            yl5 yl5Var = this.q0;
            if (yl5Var != null) {
                yl5Var.f(true);
            }
            yl5 yl5Var2 = this.r0;
            if (yl5Var2 != null) {
                yl5Var2.f(true);
            }
        }
    }

    public final boolean A4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.H;
        if (user == null || bkc.B(user) || bkc.z(user)) {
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
            pa7 pa7Var = (pa7) obj;
            if (pa7Var.F0() != null && pa7Var.F0().size >= 157286400) {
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
            pa7 pa7Var2 = (pa7) obj2;
            if (pa7Var2.F0() != null && pa7Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().N3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    @Override // bp6
    public final v45 B() {
        return this.t4;
    }

    public final void B2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.Y2 == 0 && this.a3 == 0 && Build.VERSION.SDK_INT >= 33 && mw7.z0(parentActivity)) {
                if (z) {
                    showDialog(new mw7(parentActivity, !c5f.a(), new mj3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().V && this.W1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    de deVar = dk.v(parentActivity, new aj3(this, b)).a;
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
                e5();
            }
        }
    }

    public final void B4(View view) {
        try {
            view.performHapticFeedback(0, 2);
        } catch (Exception unused) {
        }
        byte b = 1;
        vy0 i = js8.i(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().M != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, bna.l1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? kh6.M0(2131748417, null) : null, kh6.M0(bna.l1 ? 2131746912 : 2131749062, null)};
        z30 z30Var = new z30(this, b);
        i.L = charSequenceArr;
        i.M = iArr;
        i.K = z30Var;
        showDialog(i);
    }

    public final void B5(TLRPC.User user, boolean z) {
        om omVar;
        qk3 qk3Var = this.F0;
        om omVar2 = null;
        if (qk3Var != null && (omVar = qk3Var.b0) != null && qk3Var.r0 != null) {
            Long i = bkc.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                omVar.j(i.longValue(), z);
                omVar.m(z2, z);
            } else {
                if (user != null) {
                    xi7.s1(qk3Var.f);
                    if (xi7.F2(user)) {
                        if (qk3Var.O0 == null) {
                            qk3Var.O0 = qk3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            qk3Var.O0 = new si3(bm.M(18.0f), bm.M(18.0f), qk3Var.O0);
                        }
                        Drawable drawable = qk3Var.O0;
                        int i2 = nwb.oi;
                        bm3 bm3Var = qk3Var.f0;
                        lxb.x(qk3Var, drawable, i2, bm3Var != null ? bm3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        omVar.g(qk3Var.O0, z);
                        omVar.m(false, z);
                    }
                }
                omVar.g(null, z);
                omVar.m(false, z);
            }
            omVar.k(Integer.valueOf(qk3Var.f(nwb.oi)));
            qk3Var.a0.invalidate();
        }
        if (this.F3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = bkc.i(user);
        this.D3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.F3.j(i3.longValue(), z);
            this.F3.m(z3, z);
            if (z3) {
                this.D3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new gj3(this, (byte) 1));
            m9a.s(this.currentAccount);
        } else {
            if (user != null) {
                xi7.s1(this.currentAccount);
                if (xi7.F2(user)) {
                    if (this.M3 == null) {
                        this.M3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.M3 = new gl3(bm.M(18.0f), bm.M(18.0f), this.M3);
                    }
                    Drawable drawable2 = this.M3;
                    int themedColor = getThemedColor(nwb.oi);
                    this.E4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.F3.g(this.M3, z);
                    this.F3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new gj3(this, (byte) 2));
                    m9a.s(this.currentAccount);
                }
            }
            this.F3.g(null, z);
            this.F3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        om omVar3 = this.F3;
        int i4 = nwb.oi;
        omVar3.k(Integer.valueOf(getThemedColor(i4)));
        yn ynVar = this.G3;
        if (ynVar != null) {
            ynVar.setColor(getThemedColor(i4));
        }
        vk3 vk3Var = this.N0;
        if (vk3Var == null || !(vk3Var.getContentView() instanceof m9a)) {
            return;
        }
        qua titleTextView = this.actionBar.getTitleTextView();
        m9a m9aVar = (m9a) this.N0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            om omVar4 = this.F3;
            if (rightDrawable == omVar4) {
                omVar2 = omVar4;
            }
        }
        m9aVar.y(omVar2, titleTextView);
    }

    public final void C2(CharSequence charSequence) {
        if (this.D1 != null) {
            if (this.F2 == null && this.G2 == null && this.H2 == null) {
                return;
            }
            if (this.I2 == null) {
                vma vmaVar = new vma(getParentActivity(), getResourceProvider());
                this.I2 = vmaVar;
                byte b = 11;
                vmaVar.setLayoutClickListener(new gj3(this, b));
                this.I2.setOnModeChangeListener(new hj3(this, b));
                jk3 jk3Var = this.D1;
                vma vmaVar2 = this.I2;
                if (vmaVar2 == null) {
                    jk3Var.getClass();
                } else {
                    jk3Var.v2 = vmaVar2;
                    jk3Var.addView(vmaVar2, 0, k1f.e(-1, 48, 51));
                    jk3Var.V3 = false;
                    jk3Var.T();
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
                    vma vmaVar3 = this.I2;
                    vmaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        vmaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.H2;
                    if (charSequence2 != null) {
                        vma vmaVar4 = this.I2;
                        vmaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            vmaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.D1.setFieldText(charSequence);
            }
            this.D1.setOverrideHint(kh6.M0(y3() ? 2131754447 : 2131745126, null));
            Q2();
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
    public final void C3(int i) {
        et3 et3Var;
        if (Build.VERSION.SDK_INT < 31 || (et3Var = this.r4) == null) {
            return;
        }
        if (o2e.a(i, 4)) {
            int M = bm.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.m4) - bm.M(8.0f);
            int M2 = measuredHeight - bm.M(56.0f);
            int M3 = bm.M(this.L ? 81.0f : 0.0f) + bm.M(48.0f) + this.actionBar.getMeasuredHeight();
            pl3 pl3Var = this.A0;
            boolean z = false;
            int measuredHeight2 = M3 + ((pl3Var == null || pl3Var.getVisibility() != 0) ? 0 : this.A0.getMeasuredHeight());
            em3 em3Var = this.L1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((em3Var == null || em3Var.getVisibility() != 0) ? 0 : this.L1.getSumHeightOfAllVisibleChild()) + ((int) this.O);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.B4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), bm.X1(this.b.e, sumHeightOfAllVisibleChild, bm.M(30.0f) + measuredHeight3 + (this.a0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.X;
            RectF rectF = this.C4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, be6.e(262144) ? 0.0f : -bm.M(48.0f));
            } else {
                if (this.D1 != null && this.A1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - E2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, be6.e(262144) ? 0.0f : -bm.M(48.0f));
                }
                et3Var.g(z ? 2 : 1, this.A4);
            }
            z = true;
            et3Var.g(z ? 2 : 1, this.A4);
        }
        et3Var.e(this.z4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C4(View view, int i, gf9 gf9Var) {
        gf9 gf9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        pa7 pa7Var;
        long j2;
        long j3;
        d5a d5aVar;
        tk3 tk3Var;
        long j4;
        long j5;
        int i5;
        pa7 pa7Var2;
        long E;
        long j6;
        long j7;
        TLRPC.Chat M0;
        boolean z2;
        int i6;
        boolean z3;
        boolean z4;
        il3 il3Var;
        int i7;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i8;
        if (getParentActivity() != null) {
            boolean z5 = gf9Var instanceof mm3;
            if (z5) {
                mm3 mm3Var = (mm3) gf9Var;
                int i9 = mm3Var.h;
                if (i9 == 7 || i9 == 8) {
                    di7 di7Var = getMessagesController().N[i9 == 7 ? (char) 0 : (char) 1];
                    if (di7Var != null) {
                        i7 = di7Var.a;
                        J = mm3Var.J(i);
                        if (this.E2 == null && mm3Var.n && gf9Var.d(i) == 21) {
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
                                    if (this.actionBar.E(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new bm3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.E(null)) {
                                    h5(j8, view);
                                    return;
                                }
                                gf9Var2 = gf9Var;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                pa7Var = null;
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
                                        showDialog(new fdb(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                gf9Var2 = gf9Var;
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
                                    showDialog(new z16(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (we2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new z16(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i8 = 0;
                                i2 = i8;
                                z = false;
                                i3 = 0;
                                pa7Var = null;
                                i4 = i7;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        gf9Var2 = gf9Var;
                        i8 = 0;
                        i2 = i8;
                        z = false;
                        i3 = 0;
                        pa7Var = null;
                        i4 = i7;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i7 = 0;
                J = mm3Var.J(i);
                if (this.E2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                gf9Var2 = gf9Var;
                i8 = 0;
                i2 = i8;
                z = false;
                i3 = 0;
                pa7Var = null;
                i4 = i7;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                gf9Var2 = gf9Var;
                il3 il3Var2 = this.D0;
                if (il3Var2 == null || gf9Var2 != (d5aVar = il3Var2.e0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    pa7Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = d5aVar.I(i);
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
                        E = gi3.E(encryptedChat.id);
                        if (!this.n2) {
                            this.Y1 = E;
                            this.Z1 = encryptedChat;
                        }
                    } else {
                        if (I instanceof pa7) {
                            pa7Var2 = (pa7) I;
                            long B0 = pa7.B0(pa7Var2.k);
                            int f1 = pa7Var2.f1();
                            j = 0;
                            j5 = we2.c0(getMessagesController().M0(Long.valueOf(-B0))) ? pa7.c2(pa7Var2.K1, pa7Var2.k, true, false) : 0L;
                            il3 il3Var3 = this.D0;
                            if (il3Var3 != null) {
                                d5a d5aVar2 = il3Var3.e0;
                                d5aVar2.k0.a(d5aVar2.a0);
                            }
                            i5 = f1;
                            j4 = B0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                il3 il3Var4 = this.D0;
                                if (il3Var4 != null && !il3Var4.e0.K.isEmpty()) {
                                    this.Y.r.setText(str3);
                                    this.Y.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    sr7 sr7Var = new sr7(this, getParentActivity());
                                    sr7Var.C0(str3, true);
                                    sr7Var.show();
                                }
                            } else if (I instanceof px2) {
                                px2 px2Var = (px2) I;
                                dk.u(this, px2Var.i, px2Var.j, (String) px2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (tk3Var = this.H3) != null && (tk3Var.getFragment() instanceof f8c)) {
                                j4 = -((f8c) this.H3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                pa7Var2 = null;
                            }
                            i5 = 0;
                            pa7Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.C()) {
                            if (this.actionBar.E("search_dialogs_action_mode") && i5 == 0 && !z) {
                                h5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        pa7Var = pa7Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    pa7Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    pa7Var = pa7Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.n2) {
                    if (H5(j3)) {
                        if ((!getMessagesController().v2(j3) && !getMessagesController().n2(j3)) || G3(j3)) {
                            ArrayList arrayList = this.K2;
                            if (!arrayList.isEmpty() || (this.T0 == 3 && this.h2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || J2(j3)) {
                                    boolean z22 = z2(j3, view);
                                    il3 il3Var5 = this.D0;
                                    if (il3Var5 != null && gf9Var2 == il3Var5.e0) {
                                        this.actionBar.r(true);
                                        l3(j3, z22);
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
                            bm3 bm3Var = new bm3(bundle2);
                            bm3Var.Z2 = this;
                            bm3Var.E2 = this.E2;
                            presentFragment(bm3Var);
                            return;
                        }
                        if (!this.o2 || ((!getMessagesController().v2(j3) || G3(j3)) && !getMessagesController().C2(j3))) {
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
                        f8c f8cVar = new f8c(bundle3);
                        f8cVar.M0 = this;
                        presentFragment(f8cVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (gi3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (gi3.D(j3)) {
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
                        il3 il3Var6 = this.D0;
                        if (il3Var6 != null) {
                            il3Var6.e0.Q(this.Y1, tLObject);
                        }
                        this.Z1 = null;
                    }
                } else {
                    e3();
                }
                boolean z6 = (kh6.a0 || this.l2 || (bm.R1() && i2 != 0) || !be6.e(64) || this.a3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (bm.R1() && ((!getMessagesController().v2(j3) || !z6) && this.r2.a == j3 && ((il3Var = this.D0) == null || gf9Var2 != il3Var.e0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.r0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (nq1.o(1, fragmentStack) instanceof kw1)) {
                            ((kw1) nq1.o(1, fragmentStack)).ja();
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
                il3 il3Var7 = this.D0;
                if (il3Var7 != null && il3Var7.B0) {
                    il3Var7.R(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().S3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", njc.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    cra craVar = this.E0;
                    if (craVar == null) {
                        craVar = new cra(this);
                        this.E0 = craVar;
                    }
                    presentFragment(new as6(bundle5, craVar));
                    return;
                }
                if (this.p2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(dv7.s, new Object[0]);
                        kw1 kw1Var = new kw1(bundle4);
                        B3(kw1Var, pa7Var);
                        presentFragment(kw1Var);
                        return;
                    }
                    return;
                }
                this.B3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-j3));
                    TLRPC.Dialog S0 = getMessagesController().S0(j3);
                    boolean V = we2.V(M02);
                    boolean z7 = S0 != null && S0.view_forum_as_messages;
                    if (this.a3 == j || M02 == null) {
                        z2 = z7;
                        i6 = 0;
                    } else {
                        z2 = z7;
                        i6 = gr2.b(this.currentAccount, -M02.id);
                    }
                    if (i6 == 3) {
                        showDialog(new z16(getParentActivity(), M02, null, this, this.resourceProvider));
                        return;
                    }
                    if (i6 == 4) {
                        lu2.u(null, V ? 2131751888 : 2131751885, m41.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (M02 == null || !(((z3 = M02.monoforum) || M02.forum) && j6 == j)) {
                        if (we2.Y(M02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", M02.id);
                            presentFragment(new bm3(bundle6));
                            return;
                        }
                        kw1 kw1Var2 = new kw1(bundle4);
                        if (j6 != j) {
                            bs4.a(kw1Var2, ll7.a(j3, j6));
                        }
                        if (z5 && gi3.D(j3) && getMessagesController().T.f(j3) == null) {
                            dy6 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.z0;
                            mediaDataController.p1();
                            if (document != null) {
                                kw1Var2.aa = document;
                                kw1Var2.ba = true;
                            }
                        }
                        if (bm.R1()) {
                            tk3 tk3Var2 = this.H3;
                            if (tk3Var2.a != null) {
                                tk3Var2.a();
                            }
                        }
                        B3(kw1Var2, pa7Var);
                        presentFragment(kw1Var2);
                        return;
                    }
                    if (z3) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !we2.A(this.currentAccount, M02, 24));
                        kw1 kw1Var3 = new kw1(bundle4);
                        B3(kw1Var3, pa7Var);
                        presentFragment(kw1Var3);
                        return;
                    }
                    if (we2.a(M02)) {
                        kw1 kw1Var4 = new kw1(bundle4);
                        bs4.a(kw1Var4, ll7.a(-M02.id, getMessagesController().a4.getLong(j07.n(M02.id, "forumlasttopic"), 1L)));
                        presentFragment(kw1Var4);
                        return;
                    }
                    if (!be6.e(64) || this.a3 != j) {
                        if (!z2) {
                            presentFragment(new f8c(bundle4));
                            return;
                        }
                        kw1 kw1Var5 = new kw1(bundle4);
                        B3(kw1Var5, pa7Var);
                        presentFragment(kw1Var5);
                        return;
                    }
                    if (!z6) {
                        if (!z2) {
                            presentFragment(new f8c(bundle4));
                            return;
                        }
                        kw1 kw1Var6 = new kw1(bundle4);
                        B3(kw1Var6, pa7Var);
                        presentFragment(kw1Var6);
                        return;
                    }
                    if (this.l2) {
                        return;
                    }
                    if (z2) {
                        kw1 kw1Var7 = new kw1(bundle4);
                        B3(kw1Var7, pa7Var);
                        presentFragment(kw1Var7);
                        return;
                    }
                    tk3 tk3Var3 = this.H3;
                    al3 al3Var = tk3Var3.a;
                    if (al3Var == null || (-al3Var.a) != j3) {
                        xl3 xl3Var = this.f0[0].a;
                        xl3Var.x3 = 0.0f;
                        xl3Var.y3 = xl3Var.w3;
                        xl3Var.z3 = xl3Var.q3 != 0.0f;
                        al3 al3Var2 = new al3(bundle4);
                        al3Var2.N0 = this;
                        final tk3 tk3Var4 = this.H3;
                        jq5 parentLayout = getParentLayout();
                        po poVar = tk3Var4.n;
                        if (!tk3Var4.r) {
                            tk3Var4.x = parentLayout;
                            al3Var2.onFragmentCreate();
                            al3Var2.setInPreviewMode(true);
                            al3Var2.setParentLayout(parentLayout);
                            View performCreateView = al3Var2.performCreateView(tk3Var4.getContext());
                            al3Var2.onResume();
                            tk3Var4.b = performCreateView;
                            tk3Var4.addView(performCreateView);
                            final al3 al3Var3 = tk3Var4.a;
                            rcb rcbVar = al3Var2.e;
                            tk3Var4.c = rcbVar;
                            tk3Var4.addView(rcbVar);
                            tk3Var4.a = al3Var2;
                            nu9.R = j;
                            nu9.R = -al3Var2.a;
                            if (al3Var2.getActionBar() != null) {
                                a actionBar = al3Var2.getActionBar();
                                tk3Var4.d = actionBar;
                                tk3Var4.addView(actionBar);
                                z4 = false;
                                tk3Var4.d.f1 = new ku9(tk3Var4, 0 == true ? 1 : 0);
                            } else {
                                z4 = false;
                            }
                            if (al3Var3 != null) {
                                final al3 al3Var4 = tk3Var4.a;
                                if (bna.c()) {
                                    fya fyaVar = tk3Var4.y;
                                    if (fyaVar != null) {
                                        fyaVar.d();
                                    }
                                    al3Var4.onTransitionAnimationStart(true, false);
                                    tk3Var4.F = al3Var3;
                                    tk3Var4.w = true;
                                    poVar.d();
                                    fya fyaVar2 = new fya(new fo4(0.0f));
                                    tk3Var4.y = fyaVar2;
                                    fyaVar2.m = nq1.l(1000.0f, 400.0f, 1.0f);
                                    nu9.f(al3Var3, al3Var4, 0.0f);
                                    tk3Var4.y.b(new q20(tk3Var4, (byte) 13));
                                    tk3Var4.y.a(new bv3() { // from class: lu9
                                        @Override // bv3
                                        public final void a(fya fyaVar3, boolean z8, float f, float f2) {
                                            tk3 tk3Var5 = tk3.this;
                                            if (tk3Var5.y == null) {
                                                return;
                                            }
                                            tk3Var5.y = null;
                                            al3 al3Var5 = al3Var4;
                                            al3Var5.onTransitionAnimationEnd(true, false);
                                            al3 al3Var6 = al3Var3;
                                            nu9.f(al3Var6, al3Var5, 1.0f);
                                            tk3Var5.w = false;
                                            tk3Var5.F = null;
                                            al3Var6.onPause();
                                            al3Var6.onFragmentDestroy();
                                            tk3Var5.removeView(al3Var6.getFragmentView());
                                            tk3Var5.removeView(al3Var6.getActionBar());
                                            tk3Var5.n.e();
                                        }
                                    });
                                    tk3Var4.y.h();
                                } else {
                                    al3Var4.onTransitionAnimationStart(true, z4);
                                    al3Var4.onTransitionAnimationEnd(true, z4);
                                    nu9.f(al3Var3, al3Var4, 1.0f);
                                    tk3Var4.w = z4;
                                    tk3Var4.F = null;
                                    al3Var3.onPause();
                                    al3Var3.onFragmentDestroy();
                                    tk3Var4.removeView(al3Var3.getFragmentView());
                                    tk3Var4.removeView(al3Var3.getActionBar());
                                    poVar.e();
                                }
                            } else if (!tk3Var4.f) {
                                tk3Var4.f = true;
                                if (bna.c()) {
                                    poVar.d();
                                    tk3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    tk3Var4.e = 0.0f;
                                    tk3Var4.e(true);
                                    tk3Var4.g();
                                    al3Var2.onTransitionAnimationStart(true, false);
                                    tk3Var4.h.addUpdateListener(new f09(tk3Var4, (byte) 17));
                                    tk3Var4.h.addListener(new qj8((Object) tk3Var4, (Object) al3Var2, (byte) 12));
                                    tk3Var4.h.setDuration(250L);
                                    tk3Var4.h.setInterpolator(t63.f);
                                    tk3Var4.h.setStartDelay(bna.o() >= 2 ? 50L : 150L);
                                    tk3Var4.h.start();
                                } else {
                                    tk3Var4.e(true);
                                    al3Var2.onTransitionAnimationStart(true, false);
                                    al3Var2.onTransitionAnimationEnd(true, false);
                                    tk3Var4.e = 1.0f;
                                    tk3Var4.g();
                                    tk3Var4.d(false);
                                }
                            }
                            al3Var2.setPreviewDelegate(new qj9(tk3Var4, (byte) 11));
                            WeakHashMap weakHashMap = aqc.a;
                            qpc.c(tk3Var4);
                        }
                    } else {
                        tk3Var3.a();
                    }
                    il3 il3Var8 = this.D0;
                    if (il3Var8 != null) {
                        il3Var8.S();
                    }
                }
            }
        }
    }

    public final void C5() {
        yl5 yl5Var;
        boolean l5 = getMessagesController().l5();
        if (this.R3 != l5) {
            u5();
            if (!this.R3 && l5 && (yl5Var = this.q0) != null) {
                yl5Var.w();
            }
            this.R3 = l5;
        }
        it4 it4Var = this.u0;
        if (it4Var == null) {
            return;
        }
        if (this.T0 == 10) {
            it4Var.setImageResource(R.drawable.floating_check);
            this.u0.setContentDescription(kh6.M0(2131751312, null));
        } else {
            it4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.u0.setContentDescription(kh6.M0(2131748005, null));
        }
    }

    @Override // ab4
    public final void D(float f, int i) {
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
        if (bna.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = dy6.d0(this.currentAccount).E;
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
                    hf4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final String D2() {
        ArrayList arrayList = this.K2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return kh6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(kh6.M0(2131745565, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? gi3.k(i2, longValue) : gi3.r(i2, longValue));
            }
        }
        return kh6.a0(null, null, 2131745103, sb.toString());
    }

    public final void D3() {
        this.glassEngine.g();
    }

    public final boolean D4(View view, int i, float f, gf9 gf9Var) {
        d5a d5aVar;
        d5a d5aVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof an3) && gf9Var.d(i) != 21) {
            if (!this.actionBar.C() && !bm.R1() && !this.n2 && (view instanceof yh3)) {
                yh3 yh3Var = (yh3) view;
                if (!getMessagesController().v2(yh3Var.getDialogId()) && !this.H3.c() && yh3Var.Y(f)) {
                    return c5(yh3Var);
                }
            }
            tk3 tk3Var = this.H3;
            if (tk3Var == null || !tk3Var.c()) {
                il3 il3Var = this.D0;
                char c = 1;
                if (il3Var != null && gf9Var == (d5aVar2 = il3Var.e0)) {
                    Object I = d5aVar2.I(i);
                    il3 il3Var2 = this.D0;
                    if (!il3Var2.e0.O) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = kh6.M0(2131752012, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                deVar.U = kh6.a0("ClearSearchSingleChatAlertText", null, 2131752011, bs4.j(this.currentAccount, chat, false));
                            } else {
                                deVar.U = kh6.a0("ClearSearchSingleChatAlertText", null, 2131752011, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                deVar.U = kh6.a0("ClearSearchSingleChatAlertText", null, 2131752011, kh6.M0(2131745565, null));
                            } else {
                                deVar.U = kh6.a0("ClearSearchSingleUserAlertText", null, 2131752009, sx2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            deVar.U = kh6.a0("ClearSearchSingleUserAlertText", null, 2131752009, sx2.m(0, X1.first_name, X1.last_name));
                            E = gi3.E(r14.id);
                        }
                        alertDialog$Builder.j(kh6.M0(2131752013, null), new q12((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        showDialog(deVar);
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            lxb.X(textView, nwb.q7, getResourceProvider());
                        }
                        return true;
                    }
                    il3Var = il3Var2;
                }
                if (il3Var == null || gf9Var != (d5aVar = il3Var.e0)) {
                    Object J = ((mm3) gf9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.n2) {
                            if ((this.T0 == 3 || d3()) && H5(dialog.id)) {
                                if (this.T0 != 1 || !d3() || !this.o2 || !getMessagesController().v2(dialog.id)) {
                                    z2(dialog.id, view);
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
                                f8c f8cVar = new f8c(bundle);
                                f8cVar.M0 = this;
                                presentFragment(f8cVar);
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
                        C4(view, i, gf9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof m39) || d5aVar.N(i)) ? 0L : ((m39) view).getDialogId();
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
        qk3 qk3Var = this.F0;
        float f4 = (1.0f - this.w3) * f * this.I0;
        float f5 = 1.0f - i;
        qk3Var.setAlpha(f4 * f5);
        if (this.L || this.N) {
            float i2 = Utilities.i((-this.O) / bm.M(81.0f), 1.0f, 0.0f);
            if (this.w3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.F0.setClipTop(0);
            if (this.L || !this.N) {
                this.F0.setTranslationY(((this.U / 2.0f) + (Math.max(this.O, -q3()) + this.y3)) - bm.M(8.0f));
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
                this.F0.setTranslationY((Math.max(this.O, -q3()) + (-bm.M(81.0f))) - bm.M(8.0f));
                this.F0.setProgressToCollapse(1.0f);
                qk3 qk3Var2 = this.F0;
                qk3Var2.setClipTop((int) (bm.m - qk3Var2.getY()));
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

    public final int E2() {
        if (this.D1 != null) {
            return (int) (this.A1.getInputBubbleHeight() + this.w.d() + bm.M(9.0f) + bm.M(7.0f) + bm.M(2.0f));
        }
        long j = this.a3;
        int i = this.m4;
        return j != 0 ? bm.M(72.0f) + i : i + this.o4;
    }

    public final boolean E3() {
        return this.A0 != null && this.T0 == 0 && !this.n2 && this.Y2 == 0 && this.a3 == 0 && getMessagesController().l2();
    }

    public final void E4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (njc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new l23((byte) 12));
        wz5 K = wz5.K(this, view);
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
                int i3 = nwb.i6;
                Drawable Y = nwb.Y(getThemedColor(i3), 0, 0);
                hxb M = lxb.M(i3);
                iwb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                lxb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = njc.h(intValue).f();
                zc0 zc0Var = new zc0((iwb) null);
                zc0Var.q(f);
                nl3 nl3Var = new nl3(this, getParentActivity(), z);
                linearLayout.addView(nl3Var, k1f.t(34, 34, 16, 12, 0, 0, 0));
                lf0 lf0Var = new lf0(getParentActivity());
                if (z) {
                    lf0Var.setScaleX(0.833f);
                    lf0Var.setScaleY(0.833f);
                }
                lf0Var.setRoundRadius(bm.M(16.0f));
                lf0Var.getImageReceiver().d = intValue;
                lf0Var.g(f, zc0Var);
                nl3Var.addView(lf0Var, k1f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                lxb.X(textView, nwb.j5, getResourceProvider());
                textView.setText(bkc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, k1f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ue((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, k1f.o(dv7.G3, 48));
            }
        }
        ShapeDrawable b0 = nwb.b0(bm.M(24.0f), getThemedColor(nwb.d6));
        b0.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), nwb.r1(0.15f, -16777216));
        K.G.set(-bm.M(4.0f), -bm.M(4.0f), -bm.M(4.0f), -bm.M(4.0f));
        K.Z(b0);
        K.d0(0.0f, -bm.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void E5(boolean z) {
        a aVar;
        boolean z2;
        reb u3;
        ArrayList arrayList;
        if (this.F0 == null || this.J != null) {
            return;
        }
        tk3 tk3Var = this.H3;
        if ((tk3Var != null && tk3Var.c()) || this.s3 || (aVar = this.actionBar) == null || aVar.C() || this.n2) {
            return;
        }
        gkb gkbVar = gkb.H2;
        int i = 0;
        if ((gkbVar != null && gkbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().K0)) {
            z = false;
        }
        boolean z3 = !F3() && u3().H();
        if (this.a3 != 0) {
            z2 = false;
        } else if (F3()) {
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
                this.K.setInterpolator(t63.f);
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
                ofFloat2.addUpdateListener(new hl3(this, f, z2, p3));
                this.J.addListener(new zk3(this, z2, b));
                this.J.setDuration(200L);
                this.J.setInterpolator(t63.f);
                this.J.start();
                return;
            }
            this.L = z2;
            qk3 qk3Var = this.F0;
            if ((z2 || this.M) && !isInPreviewMode()) {
                i2 = 0;
            }
            qk3Var.setVisibility(i2);
            if (z2) {
                this.A3 = -bm.M(81.0f);
                W4(-p3());
            } else {
                W4(0.0f);
            }
            while (true) {
                am3[] am3VarArr = this.f0;
                if (i >= am3VarArr.length) {
                    break;
                }
                am3 am3Var = am3VarArr[i];
                if (am3Var != null) {
                    am3Var.a.requestLayout();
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

    @Override // mo4
    public final List F() {
        return Arrays.asList(new lo4(kh6.M0(2131751606, null)), new lo4(kh6.M0(2131752034, null), new bj3(this, (byte) 28)), new lo4(kh6.M0(2131751607, null), new bj3(this, (byte) 29)));
    }

    public final boolean F2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K2;
            if (i >= arrayList.size()) {
                return true;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (M0 != null && !we2.l(M0)) {
                return false;
            }
            i++;
        }
    }

    public final boolean F3() {
        return this.Y2 == 1;
    }

    public final void F4() {
        try {
            ((ia9) ((zc0) this.O1.h.getImageReceiver().n0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.h4 == null) {
            mt5 mt5Var = new mt5(0, true, true);
            this.h4 = mt5Var;
            mt5Var.I = true;
            mt5Var.a = this;
            mt5Var.b = new ml3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = xi7.s1(this.currentAccount).X1(Long.valueOf(njc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = njc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        f32 f32Var = this.h4.c;
        if (f32Var != null) {
            f32Var.O();
        }
        mt5 mt5Var2 = this.h4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        mt5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new bj3(this, (byte) 5), new dj3(this, b), 0);
    }

    public final void F5(int i, boolean z) {
        if (this.A0 == null || this.T0 != 0 || this.n2) {
            return;
        }
        this.U3 = i;
        di7 w3 = w3();
        this.U3 = -1;
        boolean z2 = false;
        boolean z3 = w3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(w3);
        pl3 pl3Var = this.A0;
        if (z && pl3Var.getVisibility() == 0) {
            z2 = true;
        }
        pl3Var.m(z3, z2);
    }

    public final void G2() {
        int themedColor;
        nr8 nr8Var;
        fk3 fk3Var;
        d5a d5aVar;
        dxb dxbVar;
        il3 il3Var = this.D0;
        if (il3Var != null && (d5aVar = il3Var.e0) != null && (dxbVar = d5aVar.l0) != null) {
            int childCount = dxbVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = dxbVar.getChildAt(i);
                if (childAt instanceof sl5) {
                    sl5 sl5Var = (sl5) childAt;
                    zc0 zc0Var = sl5Var.c;
                    boolean D = gi3.D(sl5Var.f);
                    int i2 = sl5Var.h;
                    if (D) {
                        TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(sl5Var.f));
                        sl5Var.e = X1;
                        zc0Var.q(X1);
                    } else {
                        zc0Var.p(xi7.s1(i2).M0(Long.valueOf(-sl5Var.f)));
                        sl5Var.e = null;
                    }
                    sl5Var.c(true);
                }
            }
        }
        if (this.f0 != null) {
            int i3 = 0;
            while (true) {
                am3[] am3VarArr = this.f0;
                if (i3 >= am3VarArr.length) {
                    break;
                }
                am3 am3Var = am3VarArr[i3];
                if (am3Var != null && (fk3Var = am3Var.n) != null) {
                    fk3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.M(getThemedColor(nwb.G8), true);
            this.actionBar.N(getThemedColor(nwb.E8), false, true);
            this.actionBar.N(getThemedColor(nwb.F8), true, true);
            this.actionBar.O(getThemedColor(nwb.I5), true);
            this.actionBar.updateColors();
        }
        if (this.F3 != null) {
            int themedColor2 = getThemedColor(nwb.oi);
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
        an3 an3Var = this.O1;
        if (an3Var != null) {
            nwb.H1(an3Var.getBackground(), nwb.x0(null, nwb.i6, false), true);
        }
        t7 t7Var = this.n0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(nwb.v8));
        }
        jk3 jk3Var = this.D1;
        if (jk3Var != null) {
            jk3Var.updateColors();
        }
        pl3 pl3Var = this.A0;
        if (pl3Var != null) {
            qm0 qm0Var = pl3Var.G0;
            if (qm0Var != null) {
                qm0Var.updateColors();
            }
            rp0 rp0Var = pl3Var.A0;
            if (rp0Var != null) {
                rp0Var.e();
            }
            pl3Var.invalidate();
        }
        dl4 dl4Var = this.c0;
        if (dl4Var != null) {
            dl4Var.updateColors();
        }
        il3 il3Var2 = this.D0;
        if (il3Var2 != null && (nr8Var = il3Var2.s0) != null) {
            nr8Var.c();
        }
        lrc lrcVar = this.b0;
        if (lrcVar != null) {
            lrcVar.updateColors();
        }
        c4a c4aVar = this.a0;
        if (c4aVar != null) {
            c4aVar.updateColors();
        }
        if (this.L0 != null) {
            int o = vo2.o(getThemedColor(nwb.d6), 100);
            boolean z = this.L0.getForeground() instanceof ColorDrawable;
            wb wbVar = this.L0;
            if (!z) {
                wbVar.setForeground(new ColorDrawable(o));
            } else if (((ColorDrawable) wbVar.getForeground()).getColor() != o) {
                ((ColorDrawable) this.L0.getForeground()).setColor(o);
            }
        }
        it4 it4Var = this.u0;
        if (it4Var != null) {
            it4Var.updateColors();
        }
        it4 it4Var2 = this.v0;
        if (it4Var2 != null) {
            it4Var2.updateColors();
        }
        int i4 = nwb.d6;
        this.u4.a(getThemedColor(i4));
        em3 em3Var = this.L1;
        if (em3Var != null) {
            em3Var.updateColors();
        }
        dm3 dm3Var = this.M1;
        if (dm3Var != null) {
            dm3Var.setColor(nwb.x0(null, i4, false));
        }
        hk3 hk3Var = this.J1;
        if (hk3Var != null) {
            hk3Var.updateColors();
        }
        hk3 hk3Var2 = this.H1;
        if (hk3Var2 != null) {
            hk3Var2.updateColors();
        }
        x5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        qk3 qk3Var = this.F0;
        if (qk3Var != null) {
            qk3Var.o();
        }
        if (this.E3 != null && (themedColor = getThemedColor(nwb.Vl)) != this.D4) {
            this.D4 = themedColor;
            this.E3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        ol3 ol3Var = this.Y;
        if (ol3Var != null) {
            ol3Var.updateColors();
        }
    }

    public final boolean G3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!bkc.w(X1)) {
            return false;
        }
        ArrayList l = xi7.s1(this.currentAccount).j4.l(-X1.id);
        return (l == null || l.isEmpty()) && xi7.s1(this.currentAccount).j4.e(-X1.id);
    }

    public final void G4() {
        if (this.R3) {
            yl5 yl5Var = this.q0;
            if (yl5Var != null) {
                yl5Var.f(true);
            }
            uy n = xi7.s1(this.currentAccount).O1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new fa6(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                gkb D = gkb.D(getParentActivity(), this.currentAccount);
                D.y = new kk3(this);
                D.R(null);
                return;
            }
        }
        yl5 yl5Var2 = this.r0;
        if (yl5Var2 != null) {
            if (yl5Var2.W) {
                return;
            } else {
                bm.E2(yl5Var2);
            }
        }
        SpannableStringBuilder Q2 = bm.Q2(kh6.N0("StoriesPremiumHint2").replace('\n', ' '), nwb.vj, 0, new lj3(this, (byte) 16), null);
        yl5 yl5Var3 = new yl5(getParentActivity(), 2);
        yl5Var3.r(8.0f);
        yl5Var3.d = 8000L;
        yl5Var3.j(true);
        yl5Var3.q(true);
        yl5Var3.h = bm.q.x - bm.M(148.0f);
        yl5Var3.u(Q2);
        yl5Var3.o(1.0f, -40.0f);
        yl5Var3.i(getThemedColor(nwb.uj));
        this.r0 = yl5Var3;
        yl5Var3.setTranslationY((-this.m4) - this.o4);
        ((ViewGroup) this.fragmentView).addView(this.r0, k1f.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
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
            int i5 = xi7.w5;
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
                il3 il3Var = this.D0;
                recyclerView = il3Var != null ? il3Var.b0 : null;
            } else {
                am3[] am3VarArr = this.f0;
                if (am3VarArr != null) {
                    xl3 xl3Var = i6 < am3VarArr.length ? am3VarArr[i6].a : null;
                    if (xl3Var != null) {
                        r6 = am3VarArr[i6].getVisibility() == 0 ? this.f0[i6] : null;
                    }
                    recyclerView = xl3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = xi7.w5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof yh3;
                        ArrayList arrayList = this.K2;
                        if (z2 && (this.D0 == null || recyclerView.getAdapter() != this.D0.e0)) {
                            yh3 yh3Var = (yh3) childAt;
                            int i9 = xi7.w5;
                            if ((i & i4) != 0) {
                                yh3Var.Z(this.actionBar.C(), true);
                                if (this.U1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                yh3Var.c0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (yh3Var.i0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.f0[i6].a() && bm.R1()) {
                                    i2 = i6;
                                    yh3Var.setDialogSelected(yh3Var.getDialogId() == this.r2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    yh3Var.c0(arrayList.contains(Long.valueOf(yh3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof kjc)) {
                                    ((kjc) childAt).i(i);
                                } else if (childAt instanceof m39) {
                                    m39 m39Var = (m39) childAt;
                                    m39Var.y(i);
                                    if (arrayList != null) {
                                        m39Var.w(arrayList.contains(Long.valueOf(m39Var.getDialogId())), false);
                                    }
                                }
                                if (!this.U1 && (childAt instanceof hf9)) {
                                    hf9 hf9Var = (hf9) childAt;
                                    childCount = hf9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = hf9Var.getChildAt(i3);
                                        if (childAt2 instanceof sl5) {
                                            ((sl5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof kjc)) {
                        }
                        if (!this.U1) {
                            hf9 hf9Var2 = (hf9) childAt;
                            childCount = hf9Var2.getChildCount();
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
        bm.g3(new bj3(this, (byte) 7), 300L);
    }

    public final boolean H3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.f0[0].s;
            di7 di7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.C() || this.actionBar.E(null))) {
                di7Var = getMessagesController().N[this.f0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (di7Var == null) {
                return dialog.pinned;
            }
            if (di7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean H4(am3 am3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (am3Var != null && dialog != null) {
            if (!getMessagesController().r4.containsKey(Long.valueOf(dialog.id))) {
                if (K3(am3Var)) {
                    return true;
                }
                di7 r3 = r3(am3Var);
                if (r3 != null) {
                    int i = r3.g;
                    int i2 = xi7.w5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (gi3.B(j) && (a1 = xi7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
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

    public final boolean H5(long j) {
        TLRPC.Chat M0;
        jk3 jk3Var;
        if ((this.U0 <= 1 && ((jk3Var = this.D1) == null || jk3Var.getVisibility() != 0 || TextUtils.isEmpty(this.D1.getFieldText()))) || !gi3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || we2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        dk.r0(this, kh6.M0(2131744974, null), kh6.M0(2131744966, null), null);
        return false;
    }

    public final boolean I2(am3 am3Var) {
        if (this.H3.c()) {
            return false;
        }
        int i = (int) (-this.O);
        int p3 = p3();
        int q3 = q3();
        if (i == 0 || i == p3 || i == q3 || !am3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (q3 >= i || i >= p3) {
            float i2 = this.w3 != 1.0f ? Utilities.i((-this.O) / bm.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.F0.C0;
            jq jqVar = am3Var.b;
            if (i2 < f) {
                jqVar.z(-i);
                return true;
            }
            jqVar.z(q3 - i);
            return true;
        }
        int M = bm.M(48.0f);
        int i3 = i - q3;
        int i4 = M / 2;
        jq jqVar2 = am3Var.b;
        if (i3 < i4) {
            jqVar2.z(-i3);
            return true;
        }
        jqVar2.z(M - i3);
        return true;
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

    public final boolean I4(am3 am3Var) {
        if (am3Var == null) {
            return false;
        }
        if (K3(am3Var)) {
            return true;
        }
        di7 r3 = r3(am3Var);
        if (r3 != null) {
            int i = r3.g;
            int i2 = xi7.w5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean J2(long j) {
        int i;
        int i2 = this.T0;
        if (i2 == 15 || i2 == 16 || this.j2 != null || !this.u2) {
            return true;
        }
        if (!gi3.y(j)) {
            if (!gi3.B(j)) {
                return true;
            }
            if (this.V0 == 0 && !this.W0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = kh6.M0(2131745260, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            int i3 = this.V0;
            if (i3 == 3) {
                deVar.U = kh6.M0(2131743676, null);
            } else if (i3 != 0) {
                deVar.U = kh6.M0(2131746842, null);
            } else {
                deVar.U = kh6.M0(2131748842, null);
            }
            alertDialog$Builder.g(kh6.M0(2131747497, null), null);
            showDialog(deVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
        if (!we2.T(M02) || M02.megagroup) {
            return true;
        }
        if (!this.s2) {
            TLRPC.Chat M03 = xi7.s1(this.currentAccount).M0(Long.valueOf(j2));
            if ((we2.n(M03) || M03.megagroup) && (i = this.V0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M04 = kh6.M0(2131745260, null);
        de deVar2 = alertDialog$Builder2.a;
        deVar2.S = M04;
        int i4 = this.V0;
        if (i4 == 3) {
            deVar2.U = kh6.M0(2131743677, null);
        } else if (i4 == 2) {
            deVar2.U = kh6.M0(2131746253, null);
        } else {
            deVar2.U = kh6.M0(2131752407, null);
        }
        alertDialog$Builder2.g(kh6.M0(2131747497, null), null);
        showDialog(deVar2);
        return false;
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
        } else if (we2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().e0(-j, getMessagesController().X1(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (bm.R1()) {
            getNotificationCenter().k(dv7.s, Long.valueOf(j));
        }
        getMessagesController().H(this.Y2);
    }

    public final void K2(boolean z) {
        kq2 kq2Var;
        TLRPC.ChatFull chatFull;
        em3 em3Var = this.L1;
        if (em3Var == null || (kq2Var = this.S1) == null || (chatFull = this.c3) == null) {
            return;
        }
        em3Var.j(kq2Var, (this.a3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.S1.setTitle(kh6.G(this.c3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final boolean K3(am3 am3Var) {
        return am3Var != null && I3(am3Var.s);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void K4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        /*
            Method dump skipped, instructions count: 2667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bm3.K4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().W1.get(r14.Y2) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L2(am3 am3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = am3Var.c.K0();
        int M0 = am3Var.c.M0();
        if (this.j3 || this.o3) {
            return;
        }
        pl3 pl3Var = this.A0;
        if (pl3Var != null && pl3Var.getVisibility() == 0 && this.A0.Q) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            ig9 L = am3Var.a.L(M0);
            boolean z6 = L != null && L.f == 11;
            this.d2 = z6;
            if (z6) {
                A3(false);
            }
        } else {
            this.d2 = false;
        }
        int i3 = am3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList T0 = getMessagesController().T0();
            int i4 = am3Var.h;
            if (i4 >= 0 && i4 < T0.size()) {
                int i5 = ((di7) T0.get(am3Var.h)).g;
                int i6 = xi7.w5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= n3(this.currentAccount, am3Var.s, 1, this.U1).size() - 10) || (abs == 0 && !getMessagesController().W1.get(1)))) {
                    boolean z7 = getMessagesController().W1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().X1.get(1)) ? false : true;
                    if (abs > 0 || M0 < n3(this.currentAccount, am3Var.s, this.Y2, this.U1).size() - 10) {
                        if (abs == 0 && ((i = am3Var.s) == 7 || i == 8 || K3(am3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = am3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            bm.f3(new Runnable() { // from class: qj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bm3 bm3Var = bm3.this;
                                    if (z3) {
                                        xi7 messagesController = bm3Var.getMessagesController();
                                        int i7 = bm3Var.Y2;
                                        boolean z9 = z4;
                                        messagesController.d3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        bm3Var.getMessagesController().d3(1, -1, 100, z8, null);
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
                            i2 = am3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            bm.f3(new Runnable() { // from class: qj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bm3 bm3Var = bm3.this;
                                    if (z3) {
                                        xi7 messagesController = bm3Var.getMessagesController();
                                        int i7 = bm3Var.Y2;
                                        boolean z92 = z4;
                                        messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        bm3Var.getMessagesController().d3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = am3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    bm.f3(new Runnable() { // from class: qj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            bm3 bm3Var = bm3.this;
                            if (z3) {
                                xi7 messagesController = bm3Var.getMessagesController();
                                int i7 = bm3Var.Y2;
                                boolean z92 = z4;
                                messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                bm3Var.getMessagesController().d3(1, -1, 100, z822, null);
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
        i2 = am3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        bm.f3(new Runnable() { // from class: qj3
            @Override // java.lang.Runnable
            public final void run() {
                bm3 bm3Var = bm3.this;
                if (z3) {
                    xi7 messagesController = bm3Var.getMessagesController();
                    int i7 = bm3Var.Y2;
                    boolean z92 = z4;
                    messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    bm3Var.getMessagesController().d3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void L3() {
        l31 l31Var = new l31(getParentActivity(), this.resourceProvider);
        l31Var.h(R.raw.email_check_inbox, new String[0]);
        l31Var.b.setText(kh6.M0(2131742302, null));
        e41.g(this, l31Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void L4(long j, boolean z, di7 di7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean L3;
        int i3 = 0;
        int i4 = (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) ? 1 : 0;
        int K0 = this.f0[0].c.K0();
        if (di7Var != null) {
            int i5 = di7Var.j.get(j, TLObject.FLAG_31);
            if (!z && i5 == Integer.MIN_VALUE) {
                return;
            }
        }
        int i6 = -1;
        if (K0 > i4 || !z2) {
            z3 = true;
        } else {
            U4(true, true);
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
        if (di7Var != null) {
            LongSparseIntArray longSparseIntArray = di7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(di7Var);
            }
            L3 = true;
        } else {
            L3 = getMessagesController().L3(j, z, null, -1L);
        }
        if (L3) {
            if (z3) {
                if (this.T0 != 10) {
                    A3(false);
                }
                R4(true, false);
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
                am3 am3Var = this.f0[0];
                ck3 ck3Var = am3Var.c;
                if (am3Var.s == 0 && x3() && this.f0[0].w == 2) {
                    i3 = 1;
                }
                ck3Var.g1(i3, (int) this.O);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                bm.g3(new bj3(this, (byte) 26), 200L);
                return;
            }
        }
        U4(false, true);
    }

    public final void M2() {
        getMessagesStorage().getClass();
    }

    public final void M3(int i) {
        sgc G = this.D0.r0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e f0 = zs0.f0(i2, j);
            if (f0 == null) {
                f0 = ProfileActivity.a3(j);
            }
            presentFragment(f0);
            return;
        }
        if (obj instanceof pa7) {
            pa7 pa7Var = (pa7) obj;
            Bundle bundle = new Bundle();
            long B0 = pa7.B0(pa7Var.k);
            TLRPC.Message message = pa7Var.k;
            if (B0 >= 0) {
                bundle.putLong("user_id", pa7.B0(message));
            } else {
                bundle.putLong("chat_id", -pa7.B0(message));
            }
            bundle.putInt("message_id", pa7Var.f1());
            kw1 kw1Var = new kw1(bundle);
            B3(kw1Var, pa7Var);
            presentFragment(kw1Var);
        }
    }

    public final void M4() {
        if (this.L0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(nwb.d6));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / dv7.J2));
        this.L0.setBackground(new BitmapDrawable(createBitmap));
        this.L0.setAlpha(0.0f);
        this.L0.setVisibility(0);
        W2();
    }

    public final void N2() {
        if (this.f0 == null) {
            return;
        }
        int E2 = E2();
        int i = 0;
        while (true) {
            am3[] am3VarArr = this.f0;
            if (i >= am3VarArr.length) {
                return;
            }
            am3 am3Var = am3VarArr[i];
            if (am3Var != null) {
                xl3 xl3Var = am3Var.a;
                xl3Var.setPadding(0, xl3Var.h3, 0, E2);
            }
            i++;
        }
    }

    public final void N3(int i) {
        Object obj;
        y4a y4aVar = this.D0.r0;
        if (i < y4aVar.a0 || i >= y4aVar.b0) {
            obj = Boolean.FALSE;
        } else {
            sgc G = y4aVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = kh6.M0(2131754165, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.a0(null, null, 2131754164, "\"" + bkc.r(user) + "\"");
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            alertDialog$Builder.j(kh6.M0(2131745987, null), new n92((Object) this, (Object) user, (byte) 24));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void N4(boolean z) {
        am3[] am3VarArr = this.f0;
        if (am3VarArr != null && !this.U1) {
            for (am3 am3Var : am3VarArr) {
                if (am3Var.getVisibility() == 0) {
                    if (z) {
                        ak3 ak3Var = am3Var.y;
                        ak3Var.D();
                        ak3Var.A = true;
                    }
                    am3Var.b(z);
                    L2(am3Var);
                }
            }
        }
        pl3 pl3Var = this.A0;
        if (pl3Var == null || pl3Var.getVisibility() != 0) {
            return;
        }
        this.A0.d();
    }

    public final void O2() {
        yb2 yb2Var = this.A1;
        if (yb2Var != null) {
            yb2Var.setBlurredBottomHeight(this.A1.getInputBubbleHeight() + this.w.d() + bm.M(9.0f) + bm.M(7.0f));
        }
    }

    public final void O3(am3 am3Var, View view, int i) {
        int i2;
        if (view instanceof bb5) {
            return;
        }
        boolean z = view instanceof yh3;
        if (z) {
            yh3 yh3Var = (yh3) view;
            if (yh3Var.n2) {
                i5(yh3Var.getDialogId(), view);
                return;
            }
        }
        if (d3()) {
            D4(view, i, 0.0f, am3Var.d);
            return;
        }
        int i3 = this.T0;
        if (i3 == 15 && (view instanceof gtb)) {
            am3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle k = lu2.k("forImport", true);
            k.putLongArray("result", new long[]{getUserConfig().e()});
            k.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                k.putString("title", string);
            }
            ki5 ki5Var = new ki5(k);
            ki5Var.Z = new dk3(this);
            presentFragment(ki5Var);
            return;
        }
        if ((view instanceof an3) && ((i2 = am3Var.s) == 7 || i2 == 8)) {
            km3 km3Var = (km3) am3Var.d.N.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (km3Var == null || km3Var.a != 17) ? null : km3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                di7 di7Var = getMessagesController().N[am3Var.s - 7];
                if (di7Var != null) {
                    int i5 = di7Var.a;
                    zq4 zq4Var = new zq4(this, false);
                    zq4Var.P1 = -1;
                    zq4Var.T1 = "";
                    zq4Var.U1 = new ArrayList();
                    zq4Var.W1 = "";
                    zq4Var.Y1 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    zq4Var.Z1 = arrayList;
                    zq4Var.q2 = -1;
                    zq4Var.t2 = -5;
                    zq4Var.P1 = i5;
                    zq4Var.R1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    zq4Var.X1 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().I0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((di7) arrayList2.get(i4)).a == i5) {
                                zq4Var.T1 = ((di7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    zq4Var.V0();
                    showDialog(zq4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.C() && !this.H3.c()) {
            ImageReceiver imageReceiver = ((yh3) view).Y1;
            bm.P.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        }
        C4(view, i, am3Var.d);
    }

    public final void O4(am3 am3Var) {
        int i;
        if (am3Var.getVisibility() != 0) {
            return;
        }
        int i2 = am3Var.d.w;
        if (am3Var.s == 0 && x3() && am3Var.a.getChildCount() == 0 && am3Var.w == 2) {
            ((ra6) am3Var.a.getLayoutManager()).g1(1, (int) this.O);
        }
        am3Var.d.getClass();
        am3Var.d.Q();
        int b = am3Var.d.b();
        if (b == 1 && i2 == 1 && am3Var.d.d(0) == 5) {
            am3Var.b(true);
        } else {
            am3Var.b(false);
            if (b > i2 && (i = this.T0) != 11 && i != 12 && i != 13) {
                am3Var.E.b(i2);
            }
        }
        try {
            am3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? am3Var.x : null);
        } catch (Exception e) {
            mf4.g(e, true);
        }
        L2(am3Var);
    }

    public final void P2() {
        am3 am3Var;
        float o3 = o3(true);
        pl3 pl3Var = this.A0;
        if (pl3Var != null) {
            boolean z = pl3Var.getAlpha() != o3;
            float U1 = bm.U1(0.98f, 1.0f, o3);
            this.A0.setAlpha(o3);
            this.A0.setScaleX(U1);
            this.A0.setScaleY(U1);
            this.A0.setVisibility(o3 > 0.0f ? 0 : 8);
            if (z && (am3Var = this.f0[0]) != null) {
                am3Var.a.requestLayout();
            }
        }
        o5();
    }

    public final void P3() {
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).w()) {
            finishPreviewFragment();
            return;
        }
        if (this.T0 != 10) {
            if (xi7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(lu2.k("destroyAfterSelect", true)));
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
                arrayList2.add(ll7.a(((Long) arrayList.get(i)).longValue(), 0L));
            }
            this.E2.r(this, arrayList2, null, false, this.L2, this.M2, this.N2, null);
        }
    }

    public final void P4() {
        boolean z;
        if (this.O == 0.0f || (z = this.L)) {
            return;
        }
        float f = z ? -q3() : 0.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, this.I3, f));
        animatorSet.setInterpolator(t63.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Q2() {
        float f = this.n.e;
        float U1 = bm.U1(0.2f, 1.0f, f);
        lk3 lk3Var = this.E1;
        if (lk3Var != null) {
            lk3Var.setScaleX(U1);
            this.E1.setScaleY(U1);
            this.E1.setAlpha(f);
            this.E1.setVisibility(f > 0.0f ? 0 : 8);
        }
        yb2 yb2Var = this.A1;
        if (yb2Var != null) {
            yb2Var.setAlpha(f);
            this.A1.setVisibility(f > 0.0f ? 0 : 8);
            this.A1.getFadeView().setAlpha(f);
            this.A1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void Q3() {
        xi7.s1(this.currentAccount).a4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q4(int i) {
        nj4 nj4Var;
        pl3 pl3Var = this.A0;
        if (pl3Var == null) {
            s5(true, true);
            pl3Var = this.A0;
            if (pl3Var == null) {
                return;
            }
        }
        int tabsCount = pl3Var.getTabsCount() - 1;
        ArrayList T0 = getMessagesController().T0();
        int i2 = 0;
        while (true) {
            if (i2 >= T0.size()) {
                break;
            }
            if (((di7) T0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        pl3 pl3Var2 = this.A0;
        if (tabsCount < 0) {
            pl3Var2.getClass();
        } else if (tabsCount < pl3Var2.getTabsCount()) {
            nj4Var = (nj4) pl3Var2.h.get(tabsCount);
            if (nj4Var != null) {
                pl3 pl3Var3 = this.A0;
                ArrayList arrayList = pl3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                pl3Var3.i((nj4) k10.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            am3[] am3VarArr = this.f0;
            if (am3VarArr == null || am3VarArr.length <= 0 || am3VarArr[0].h != nj4Var.a) {
                this.A0.i(nj4Var, tabsCount);
                return;
            }
            return;
        }
        nj4Var = null;
        if (nj4Var != null) {
        }
    }

    public final void R2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float s3 = 1.0f - s3();
        it4.d(this.actionBar.getBackButton(), Math.max(this.w3, f * s3 * (1.0f - this.c.e)));
    }

    public final /* synthetic */ void R3(de[] deVarArr) {
        gr2.e(deVarArr, this, this.currentAccount, this.b3);
    }

    public final void R4(boolean z, boolean z2) {
        tk3 tk3Var = this.H3;
        if (tk3Var == null || !tk3Var.c()) {
            int i = (this.f0[0].s == 0 && x3() && this.f0[0].w == 2) ? 1 : 0;
            int i2 = (!this.L || z2 || this.F0.g()) ? 0 : -bm.M(81.0f);
            am3[] am3VarArr = this.f0;
            if (!z) {
                am3VarArr[0].c.g1(i, i2);
                P4();
            } else {
                z17 z17Var = am3VarArr[0].r;
                z17Var.b = 1;
                z17Var.n(i, i2, false, false);
                P4();
            }
        }
    }

    public final void S2() {
        it4.d(this.h0, kwb.C(this.j0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final void S3(de deVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        try {
            deVar.dismiss();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        if (tLObject == null) {
            dk.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(dv7.x1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
        gu guVar = new gu((Object) this, j, (byte) 14);
        Pattern pattern = dk.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = njc.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            lxb.X(textView, nwb.j5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((kh6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            zc0 zc0Var = new zc0((iwb) null);
            zc0Var.s(bm.M(12.0f));
            lf0 lf0Var = new lf0(parentActivity);
            lf0Var.setRoundRadius(bm.M(20.0f));
            frameLayout.addView(lf0Var, k1f.d(40, 40.0f, (kh6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            bh4.w(textView2, nwb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((kh6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(kh6.M0(2131748983, null));
            boolean z = kh6.a0;
            frameLayout.addView(textView2, k1f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, k1f.d(-2, -2.0f, (kh6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                zc0Var.p(chat);
                lf0Var.g(chat, zc0Var);
            } else if (bkc.B(user)) {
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
            textView.setText(bm.V2(str));
            alertDialog$Builder.j(kh6.M0(2131749003, null), new m0(guVar, (byte) 10));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void S4(String str, boolean z) {
        k5(true, false, true, false);
        p4a p4aVar = this.Z;
        if (p4aVar != null) {
            p4aVar.b(true);
        }
        ol3 ol3Var = this.Y;
        if (ol3Var != null) {
            ol3Var.r.setText(str);
            this.Y.r.setSelection(str.length());
        }
    }

    public final void T2() {
        it4.d(this.g0, kwb.C(bna.r.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - s3(), 1.0f - this.c.e));
    }

    public final /* synthetic */ void T3(float f, ValueAnimator valueAnimator) {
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

    public final void T4(float f) {
        this.d0 = f;
        for (am3 am3Var : this.f0) {
            xl3 xl3Var = am3Var.a;
            for (int i = 0; i < xl3Var.getChildCount(); i++) {
                View childAt = xl3Var.getChildAt(i);
                if (childAt != null && RecyclerView.S(childAt) >= am3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void U2() {
        it4.d(this.k0, kwb.C(this.T0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - s3(), 1.0f - this.c.e));
        qk3 qk3Var = this.F0;
        if (qk3Var != null) {
            qk3Var.invalidate();
        }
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
            this.T1 = new ArrayList(n3(this.currentAccount, this.f0[0].s, this.Y2, false));
        } else {
            this.T1 = null;
        }
        this.U1 = z;
        am3 am3Var = this.f0[0];
        am3Var.d.H = z;
        if (z || !z2) {
            return;
        }
        boolean e0 = am3Var.a.e0();
        am3[] am3VarArr = this.f0;
        if (e0) {
            am3VarArr[0].a.post(new bj3(this, b));
        } else {
            am3VarArr[0].d.f();
        }
    }

    public final void V2() {
        it4.d(this.m0, kwb.C(this.b.e, 1.0f - s3(), 1.0f - this.c.e, this.d.e));
    }

    public final void V3(int i, wz5 wz5Var) {
        if (this.currentAccount != i) {
            wz5Var.v();
            if (getParentActivity() == null) {
                return;
            }
            vl3 vl3Var = this.E2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.F2;
            String str = this.G2;
            CharSequence charSequence = this.H2;
            jk3 jk3Var = this.D1;
            CharSequence fieldText = jk3Var != null ? jk3Var.getFieldText() : null;
            launchActivity.N0(i);
            bm3 bm3Var = new bm3(this.arguments);
            bm3Var.E2 = vl3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    bm3Var.Y4(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        bm3Var.H2 = null;
                    } else {
                        bm3Var.H2 = charSequence;
                        bm3Var.G2 = null;
                        bm3Var.F2 = null;
                        if (bm3Var.D1 != null) {
                            bm3Var.C2(fieldText);
                        } else {
                            bm3Var.b4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                bm3Var.F2 = null;
            } else {
                bm3Var.F2 = arrayList;
                bm3Var.G2 = null;
                bm3Var.O2 = false;
                if (bm3Var.D1 != null) {
                    bm3Var.C2(fieldText);
                } else {
                    bm3Var.b4 = fieldText;
                }
            }
            launchActivity.u0(bm3Var, false, true);
        }
    }

    public final void V4(boolean z) {
        am3 am3Var;
        if (bna.o() <= 1 || !be6.e(32768)) {
            return;
        }
        am3[] am3VarArr = this.f0;
        if (z) {
            if (am3VarArr != null && (am3Var = am3VarArr[0]) != null) {
                am3Var.setLayerType(2, null);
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
        if (am3VarArr != null) {
            int i = 0;
            while (true) {
                am3[] am3VarArr2 = this.f0;
                if (i >= am3VarArr2.length) {
                    break;
                }
                am3 am3Var2 = am3VarArr2[i];
                if (am3Var2 != null) {
                    am3Var2.setLayerType(0, null);
                    am3Var2.setClipChildren(true);
                    am3Var2.setClipToPadding(true);
                    am3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        qk3 qk3Var = this.F0;
        if (qk3Var != null) {
            qk3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    public final void W2() {
        wb wbVar;
        boolean z = !this.l2 && ((wbVar = this.L0) == null || wbVar.getBackground() == null || this.L0.getAlpha() < 0.01f || this.L0.getVisibility() == 8);
        cv4 cv4Var = this.K3;
        if (cv4Var != null) {
            ((cp6) cv4Var.a).F.a(z, true);
        }
    }

    public final /* synthetic */ void W3() {
        xi7.s1(this.currentAccount).j0(null);
    }

    public final void W4(float f) {
        am3[] am3VarArr = this.f0;
        if (am3VarArr != null) {
            int paddingTop = am3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                am3[] am3VarArr2 = this.f0;
                if (i >= am3VarArr2.length) {
                    break;
                }
                am3VarArr2[i].a.setTopGlowOffset(paddingTop);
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
            this.G3.setAlpha(r2f.a(currentActionBarHeight, 0.0f, 1.0f));
            this.G3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        Z2();
        this.fragmentView.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e, bp6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        tk3 tk3Var;
        wb wbVar;
        pl3 pl3Var;
        if (!this.s3 && (((tk3Var = this.H3) == null || !tk3Var.c()) && (((wbVar = this.L0) == null || wbVar.getVisibility() != 0) && ((pl3Var = this.A0) == null || !pl3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                pl3 pl3Var2 = this.A0;
                boolean z2 = pl3Var2 == null || pl3Var2.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getFirstTabId();
                pl3 pl3Var3 = this.A0;
                boolean z3 = pl3Var3 == null || pl3Var3.getTabsCount() < 2 || this.A0.getCurrentTabId() == this.A0.getLastTabId();
                bna.m(this.currentAccount);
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
        R2();
        it4.d(this.l0, (1.0f - this.b.e) * (1.0f - s3()) * (1.0f - this.c.e));
        S2();
        V2();
        T2();
        U2();
    }

    public final /* synthetic */ void X3() {
        if (this.h4.g()) {
            xi7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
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
        if (bna.o() != 0) {
            be6.e(32768);
        }
        o5();
    }

    public final void Y2() {
        String M0 = kh6.M0(s3() > 0.5f ? 2131745370 : 2131745477, null);
        this.Y.r.setContentDescription(M0);
        this.Y.r.setHint(M0);
    }

    public final void Y3(int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        if (i != 102) {
            K4(arrayList, i, false, false, null);
            return;
        }
        getMessagesController().l0 = true;
        K4(arrayList, i, false, false, z ? hashSet : null);
        xi7 messagesController = getMessagesController();
        messagesController.l0 = false;
        messagesController.getNotificationCenter().k(dv7.r, Boolean.TRUE);
        getMessagesController().H(this.Y2);
        int i2 = this.Y2;
        if (i2 == 0 || n3(this.currentAccount, this.f0[0].s, i2, false).size() != 0) {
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
            C2(charSequence);
        } else {
            this.b4 = charSequence;
        }
    }

    public final void Z2() {
        if (this.Y == null) {
            return;
        }
        float a = 1.0f - r2f.a(((-this.O) - q3()) / bm.M(48.0f), 0.0f, 1.0f);
        float max = (this.T0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.w3, this.h.e)) * Math.max(this.b.e, (1.0f - s3()) * a);
        this.Y.setAlpha(max);
        this.Y.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final void Z3(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        z3(false);
        if (i == 103 && we2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || we2.t0(chat2)) {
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
            H2();
            i2 = i3;
        } else {
            i2 = -1;
        }
        UndoView v3 = v3();
        if (v3 != null) {
            v3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new Runnable() { // from class: oj3
                @Override // java.lang.Runnable
                public final void run() {
                    bm3.this.J4(i, j, chat2, z, z2);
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
                U4(false, true);
                return;
            }
            arrayList.remove(i2);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void Z4(float f) {
        if (bna.o() <= 0) {
            boolean z = o21.a;
            return;
        }
        if (this.d4 != f) {
            boolean z2 = true;
            if (bna.o() > 1 && be6.e(32768)) {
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
                qk3 qk3Var = this.F0;
                if (qk3Var != null) {
                    qk3Var.setTranslationX(f2);
                }
                ol3 ol3Var = this.Y;
                if (ol3Var != null) {
                    ol3Var.setTranslationX(f2);
                }
                tk3 tk3Var = this.H3;
                if (tk3Var == null || tk3Var.getFragmentView() == null || this.E) {
                    return;
                }
                this.H3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -bm.M(4.0f);
            float f4 = 1.0f - this.d4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            qk3 qk3Var2 = this.F0;
            if (qk3Var2 != null) {
                qk3Var2.setScaleX(f6);
                this.F0.setScaleY(f6);
                this.F0.setTranslationX(f5);
                this.F0.setPivotX(0.0f);
                this.F0.setPivotY(0.0f);
            }
            ol3 ol3Var2 = this.Y;
            if (ol3Var2 != null) {
                ol3Var2.setTranslationX(f5);
                this.Y.setScaleX(f6);
                this.Y.setScaleY(f6);
            }
            tk3 tk3Var2 = this.H3;
            if (tk3Var2 == null || tk3Var2.getFragmentView() == null) {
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
        if (this.a0 != null) {
            float f = (this.b0 != null ? 1.0f : 0.0f) * this.b.e;
            float U1 = bm.U1(0.98f, 1.0f, f);
            this.a0.setScaleX(U1);
            this.a0.setScaleY(U1);
            this.a0.setAlpha(f);
            this.a0.setVisibility(f > 0.0f ? 0 : 8);
        }
        lrc lrcVar = this.b0;
        nn0 nn0Var = this.s;
        if (lrcVar != null) {
            float f2 = 1.0f - nn0Var.e;
            lrcVar.setAlpha(f2);
            this.b0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        dl4 dl4Var = this.c0;
        if (dl4Var != null) {
            float f3 = nn0Var.e;
            dl4Var.setAlpha(f3);
            this.c0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void a4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", njc.h(this.currentAccount).e());
        presentFragment(new kw1(bundle));
    }

    public final void a5(am3 am3Var, float f) {
        if (this.U != f) {
            this.U = f;
            byte b = 0;
            if (f == 0.0f) {
                this.V = false;
            }
            this.F0.setOverscroll(f);
            am3Var.a.setViewsOffset(f);
            am3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= bm.M(90.0f) || this.V) {
                return;
            }
            qk3 qk3Var = this.F0;
            ValueAnimator valueAnimator = qk3Var.I0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                qk3Var.i(qk3Var.q0, true);
                this.V = true;
                getOrCreateStoryViewer().t(new lj3(this, b));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.Xk));
        hashSet.add(Integer.valueOf(nwb.Wk));
        hashSet.add(Integer.valueOf(nwb.bl));
        hashSet.add(Integer.valueOf(nwb.al));
        hashSet.add(Integer.valueOf(nwb.Zk));
        hashSet.add(Integer.valueOf(nwb.Yk));
        hashSet.add(Integer.valueOf(nwb.Ri));
        hashSet.add(Integer.valueOf(nwb.g8));
        hashSet.add(Integer.valueOf(nwb.Ne));
        hashSet.add(Integer.valueOf(nwb.Hj));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.Me));
        hashSet.add(Integer.valueOf(nwb.Le));
        hashSet.add(Integer.valueOf(nwb.Ke));
        hashSet.add(Integer.valueOf(nwb.Je));
        hashSet.add(Integer.valueOf(nwb.wj));
        hashSet.add(Integer.valueOf(nwb.uj));
        hashSet.add(Integer.valueOf(nwb.vj));
        hashSet.add(Integer.valueOf(nwb.T8));
        hashSet.add(Integer.valueOf(nwb.f9));
        hashSet.add(Integer.valueOf(nwb.W8));
        hashSet.add(Integer.valueOf(nwb.V8));
        hashSet.add(Integer.valueOf(nwb.U8));
        hashSet.add(Integer.valueOf(nwb.S9));
        hashSet.add(Integer.valueOf(nwb.R9));
        hashSet.add(Integer.valueOf(nwb.g9));
        hashSet.add(Integer.valueOf(nwb.m9));
        hashSet.add(Integer.valueOf(nwb.Xl));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.e9));
        hashSet.add(Integer.valueOf(nwb.d9));
        hashSet.add(Integer.valueOf(nwb.c9));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.M7));
        hashSet.add(Integer.valueOf(nwb.N7));
        hashSet.add(Integer.valueOf(nwb.h9));
        hashSet.add(Integer.valueOf(nwb.n9));
        hashSet.add(Integer.valueOf(nwb.l9));
        hashSet.add(Integer.valueOf(nwb.Y8));
        hashSet.add(Integer.valueOf(nwb.o9));
        hashSet.add(Integer.valueOf(nwb.j9));
        hashSet.add(Integer.valueOf(nwb.k9));
        hashSet.add(Integer.valueOf(nwb.L7));
        hashSet.add(Integer.valueOf(nwb.b8));
        hashSet.add(Integer.valueOf(nwb.a8));
        hashSet.add(Integer.valueOf(nwb.Z7));
        hashSet.add(Integer.valueOf(nwb.Y7));
        hashSet.add(Integer.valueOf(nwb.X7));
        hashSet.add(Integer.valueOf(nwb.W7));
        hashSet.add(Integer.valueOf(nwb.V7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.K7));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.p6));
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.k7));
        hashSet.add(Integer.valueOf(nwb.ok));
        hashSet.add(Integer.valueOf(nwb.Z5));
        hashSet.add(Integer.valueOf(nwb.B9));
        hashSet.add(Integer.valueOf(nwb.z9));
        hashSet.add(Integer.valueOf(nwb.A9));
        hashSet.add(Integer.valueOf(nwb.y9));
        hashSet.add(Integer.valueOf(nwb.x9));
        hashSet.add(Integer.valueOf(nwb.w9));
        hashSet.add(Integer.valueOf(nwb.v9));
        hashSet.add(Integer.valueOf(nwb.u9));
        hashSet.add(Integer.valueOf(nwb.t9));
        hashSet.add(Integer.valueOf(nwb.s9));
        hashSet.add(Integer.valueOf(nwb.r9));
        hashSet.add(Integer.valueOf(nwb.q9));
        hashSet.add(Integer.valueOf(nwb.p9));
        hashSet.add(Integer.valueOf(nwb.i9));
        hashSet.add(Integer.valueOf(nwb.Z8));
        hashSet.add(Integer.valueOf(nwb.X8));
        hashSet.add(Integer.valueOf(nwb.b9));
        hashSet.add(Integer.valueOf(nwb.a9));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.U9));
        hashSet.add(Integer.valueOf(nwb.T9));
        hashSet.add(Integer.valueOf(nwb.wi));
        hashSet.add(Integer.valueOf(nwb.I5));
        hashSet.add(Integer.valueOf(nwb.E8));
        hashSet.add(Integer.valueOf(nwb.G8));
    }

    public final void b3(boolean z) {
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
        em3 em3Var = this.L1;
        int c = M2 + (em3Var != null ? (int) em3Var.c(bm.M(7.0f)) : 0);
        il3 il3Var = this.D0;
        SparseArray sparseArray = il3Var.h;
        il3Var.W0 = c;
        il3Var.X0 = i;
        t3a t3aVar = il3Var.b0;
        if (z) {
            t3aVar.x1(0, c, 0, i);
        } else {
            t3aVar.setPadding(0, c, 0, i);
        }
        il3Var.P0.j(il3Var.W0, il3Var.X0, z);
        x4a x4aVar = il3Var.c0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) x4aVar.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = il3Var.W0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != il3Var.X0) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = il3Var.X0;
            x4aVar.requestLayout();
        }
        k5a.Q(il3Var.i0, il3Var.l0, il3Var.W0, il3Var.X0, z);
        k5a.Q(il3Var.n0, il3Var.q0, il3Var.W0, il3Var.X0, z);
        k5a.Q(il3Var.u0, il3Var.x0, il3Var.W0, il3Var.X0, z);
        nr8 nr8Var = il3Var.s0;
        int i5 = il3Var.W0;
        int i6 = il3Var.X0;
        nr8Var.setClipToPadding(false);
        gic gicVar = nr8Var.c;
        nr8Var.K = z;
        nr8Var.setPadding(0, i5, 0, i6);
        if (z) {
            gicVar.x1(0, i5, 0, i6);
        } else {
            gicVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) gicVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        nr8Var.K = false;
        y3a y3aVar = il3Var.J0;
        if (y3aVar != null) {
            y3aVar.b(il3Var.W0, il3Var.X0, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof kk4) {
                ((kk4) view).j(il3Var.W0, il3Var.X0, z);
            }
        }
        for (int i8 = 0; i8 < il3Var.getChildCount(); i8++) {
            if (il3Var.getChildAt(i8) instanceof kk4) {
                ((kk4) il3Var.getChildAt(i8)).j(il3Var.W0, il3Var.X0, z);
            }
        }
    }

    public final void b4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        dy6 d0 = dy6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new sd7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void b5() {
        getContactsController().B();
        ws wsVar = new ws(getParentActivity(), this.currentAccount, getResourceProvider(), new gg3(this, r1, (byte) 2), new ed3(r1, (byte) 4));
        vy0 i = js8.i(getParentActivity(), false, 1, getResourceProvider());
        i.N = wsVar;
        i.S0 = (byte) 49;
        i.show();
        vy0[] vy0VarArr = {i};
        i.I(nwb.h5);
    }

    public final void c3() {
        if (this.L1 != null) {
            float U1 = bm.U1(0.98f, 1.0f, 1.0f);
            this.L1.setAlpha(1.0f);
            this.L1.setScaleX(U1);
            this.L1.setScaleY(U1);
            this.L1.setVisibility(0);
        }
    }

    public final /* synthetic */ void c4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = xi7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new no0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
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
    public final boolean c5(yh3 yh3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        byte b2;
        LinearLayout linearLayout;
        bm3 bm3Var;
        char c;
        long j3;
        di7 di7Var;
        boolean[] zArr;
        ?? r4;
        bm3 bm3Var2;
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
        bl3 bl3Var;
        c8 c8Var;
        boolean z7;
        final bm3 bm3Var3 = this;
        int i6 = dv7.s;
        boolean Y = we2.Y(yh3Var.g2);
        byte b3 = 0;
        if (!yh3Var.U()) {
            long dialogId = yh3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = yh3Var.getMessageId();
            if (!gi3.B(dialogId)) {
                if (gi3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (bm3Var3.a3 == 0 || ((b = gr2.b(bm3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat M0 = bm3Var3.getMessagesController().M0(Long.valueOf(-dialogId));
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
                boolean z8 = bm3Var3.a3 == j && bm3Var3.getMessagesController().n4.S0.f && bm3Var3.getMessagesController().N0 && bm3Var3.getMessagesController().I0 != null && bm3Var3.getMessagesController().I0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z8) {
                    LinearLayout linearLayout2 = new LinearLayout(bm3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    bl3 bl3Var2 = new bl3(bm3Var3.getParentActivity(), b3);
                    LinearLayout linearLayout3 = new LinearLayout(bm3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    bl3Var2.addView(linearLayout3);
                    int size = bm3Var3.getMessagesController().I0.size();
                    int i7 = 0;
                    c8 c8Var2 = null;
                    while (i7 < size) {
                        final di7 di7Var2 = (di7) bm3Var3.getMessagesController().I0.get(i7);
                        if (di7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            final boolean a = di7Var2.a(k5.a(bm3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList y0 = mk4.y0(bm3Var3, di7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            c8 c8Var3 = new c8(2, null, bm3Var3.getParentActivity(), false, false);
                            c8Var3.setChecked(a);
                            String str = di7Var2.b;
                            TextPaint paint = c8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            bl3 bl3Var3 = bl3Var2;
                            Spannable C5 = pa7.C5(dy3.m(str, paint.getFontMetricsInt(), false, null, 0), di7Var2.c, c8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            c8Var3.setEmojiCacheType(di7Var2.n ? 26 : 0);
                            i4 = size;
                            c8Var3.k(C5, 0, new ar4(bm3Var3.getParentActivity(), R.drawable.msg_folders, di7Var2.m));
                            c8Var3.getTextView().setEmojiColor(bm3Var3.getThemedColor(nwb.Di));
                            c8Var3.setMinimumWidth(dv7.p2);
                            z6 = Y;
                            i5 = i7;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
                            arrayList2 = arrayList4;
                            bl3Var = bl3Var3;
                            c8Var = c8Var3;
                            z7 = z8;
                            dialogId = j5;
                            c8Var.setOnClickListener(new View.OnClickListener() { // from class: uj3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    di7 di7Var3 = di7Var2;
                                    LongSparseIntArray longSparseIntArray = di7Var3.j;
                                    bm3 bm3Var4 = bm3.this;
                                    boolean z9 = a;
                                    ArrayList arrayList6 = y0;
                                    long j7 = j5;
                                    if (z9) {
                                        di7Var3.h.remove(Long.valueOf(j7));
                                        di7Var3.i.add(Long.valueOf(j7));
                                        zi4.z0(di7Var3, di7Var3.g, di7Var3.b, di7Var3.c, di7Var3.n, di7Var3.m, di7Var3.h, di7Var3.i, longSparseIntArray, false, false, true, true, false, bm3Var4, null);
                                        bm3Var4.v3().k(j7, 21, Integer.valueOf(arrayList6.size()), di7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                                di7Var3.i.remove(arrayList6.get(i8));
                                            }
                                            di7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            zi4.z0(di7Var3, di7Var3.g, di7Var3.b, di7Var3.c, di7Var3.n, di7Var3.m, di7Var3.h, di7Var3.i, longSparseIntArray, false, false, true, true, false, bm3Var4, null);
                                            di7Var3 = di7Var3;
                                        }
                                        bm3Var4.v3().k(j6, 20, Integer.valueOf(arrayList5.size()), di7Var3, null, null);
                                    }
                                    bm3Var4.z3(true);
                                    bm3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(c8Var);
                            bm3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            bl3Var2 = bl3Var;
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
                        bl3Var = bl3Var2;
                        z7 = z8;
                        dialogId = j5;
                        bm3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                        bl3Var2 = bl3Var;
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
                    bl3 bl3Var4 = bl3Var2;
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
                        l8 l8Var = new l8(nwb.H8, getResourceProvider(), getParentActivity());
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        c8 c8Var5 = new c8(getParentActivity(), true, false);
                        c8Var5.k(kh6.M0(2131753741, null), R.drawable.ic_ab_back, null);
                        c8Var5.setMinimumWidth(dv7.p2);
                        c8Var5.setOnClickListener(new kh3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr5, (byte) 1));
                        linearLayout2.addView(c8Var5);
                        linearLayout2.addView(l8Var, k1f.o(-1, 8));
                        linearLayout2.addView(bl3Var4);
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
                    c8Var6.k(kh6.M0(2131750770, null), R.drawable.msg_addfolder, null);
                    c8Var6.setMinimumWidth(dv7.p2);
                    c8Var6.setOnClickListener(new tg3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new nv2(eVarArr, b2));
                }
                if (z) {
                    bm3Var = this;
                    c = 0;
                } else {
                    c8 c8Var7 = new c8(getParentActivity(), !z2, false);
                    if (yh3Var.getHasUnread()) {
                        c8Var7.k(kh6.M0(2131748416, null), R.drawable.msg_markread, null);
                    } else {
                        c8Var7.k(kh6.M0(2131748415, null), R.drawable.msg_markunread, null);
                    }
                    c8Var7.setMinimumWidth(dv7.p2);
                    bm3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    c8Var7.setOnClickListener(new xg(bm3Var, yh3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) bm3Var.getMessagesController().T.f(dialogId);
                int i8 = bm3Var.f0[c].s;
                boolean z9 = (i8 == 7 || i8 == 8) && (!bm3Var.actionBar.C() || bm3Var.actionBar.E(null));
                if (z9) {
                    j3 = dialogId;
                    di7Var = bm3Var.getMessagesController().N[bm3Var.f0[0].s == 8 ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    di7Var = null;
                }
                if (bm3Var.H3(dialog)) {
                    zArr = zArr2;
                    r4 = 0;
                } else {
                    ArrayList W0 = bm3Var.getMessagesController().W0(bm3Var.Y2);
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
                            if (!bm3Var.H3(dialog2)) {
                                z5 = z9;
                                if (!bm3Var.getMessagesController().G2(dialog2.id, false)) {
                                    break;
                                }
                                i9++;
                                W0 = arrayList5;
                                zArr2 = zArr;
                                z9 = z5;
                            } else if (gi3.B(dialog2.id)) {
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
                    if (dialog == null || bm3Var.H3(dialog)) {
                        i = 0;
                        i2 = 0;
                        i3 = 0;
                    } else {
                        boolean B = gi3.B(j3);
                        int i12 = !B ? 1 : 0;
                        if (di7Var == null || !di7Var.h.contains(Long.valueOf(j3))) {
                            i3 = i12;
                            i2 = B ? 1 : 0;
                            i = 0;
                        } else {
                            i3 = i12;
                            i2 = B ? 1 : 0;
                            i = 1;
                        }
                    }
                    int f = (!z5 || di7Var == null) ? (bm3Var.Y2 == 0 && di7Var == null) ? bm3Var.getUserConfig().p() ? bm3Var.getMessagesController().n4.j1.f() : bm3Var.getMessagesController().n4.i1.f() : bm3Var.getUserConfig().p() ? bm3Var.getMessagesController().g3 : bm3Var.getMessagesController().f3 : 100 - di7Var.h.size();
                    boolean z10 = i2 + i11 <= f && (i3 + i10) - i <= f;
                    r4 = 0;
                    zArr[0] = z10;
                }
                if (zArr[r4]) {
                    c8 c8Var8 = new c8(bm3Var.getParentActivity(), (z2 || !z) ? r4 : true, r4);
                    if (bm3Var.H3(dialog)) {
                        c8Var8.k(kh6.M0(2131743432, null), R.drawable.msg_unpin, null);
                    } else {
                        c8Var8.k(kh6.M0(2131746911, null), R.drawable.msg_pin, null);
                    }
                    c8Var8.setMinimumWidth(dv7.p2);
                    long j7 = j3;
                    gp0 gp0Var = new gp0(bm3Var, di7Var, dialog, j7, (byte) 2);
                    bm3Var2 = bm3Var;
                    j4 = j7;
                    c8Var8.setOnClickListener(gp0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var8);
                } else {
                    bm3Var2 = bm3Var;
                    j4 = j3;
                }
                if (gi3.D(j4) && bkc.D(bm3Var2.getMessagesController().X1(Long.valueOf(j4)))) {
                    z3 = true;
                    z4 = 0;
                } else {
                    c8 c8Var9 = new c8(bm3Var2.getParentActivity(), false, false);
                    if (bm3Var2.getMessagesController().p2(j4, 0L, null)) {
                        c8Var9.k(kh6.M0(2131743437, null), R.drawable.msg_unmute, null);
                    } else {
                        c8Var9.k(kh6.M0(2131748049, null), R.drawable.msg_mute, null);
                    }
                    c8Var9.setMinimumWidth(dv7.p2);
                    z3 = true;
                    c8Var9.setOnClickListener(new wz(bm3Var2, j4, true ? 1 : 0));
                    z4 = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var9);
                }
                if (z) {
                    int i13 = z4;
                    if (bm3Var2.p2 != null) {
                        bm3Var2.getNotificationCenter().k(i6, new Object[i13]);
                    }
                    bm3Var2.M4();
                    bm3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    bm3 bm3Var4 = new bm3(bundle2);
                    Point point = bm.q;
                    if (point.x > point.y) {
                        eVarArr[0] = bm3Var4;
                        bm3Var2.presentFragmentAsPreview(bm3Var4);
                        return false;
                    }
                    eVarArr[0] = bm3Var4;
                    bm3Var2.presentFragmentAsPreviewWithMenu(bm3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                    return false;
                }
                c8 c8Var10 = new c8(bm3Var2.getParentActivity(), z4, z3);
                c8Var10.setIconColor(bm3Var2.getThemedColor(nwb.p7));
                int i14 = nwb.q7;
                c8Var10.setTextColor(bm3Var2.getThemedColor(i14));
                c8Var10.i(0.12f, i14);
                c8Var10.k(kh6.M0(2131751556, null), R.drawable.msg_delete, null);
                c8Var10.setMinimumWidth(dv7.p2);
                c8Var10.setOnClickListener(new tg3(bm3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var10);
                if (!bm3Var2.getMessagesController().C(bundle, bm3Var2, null, null)) {
                    return false;
                }
                if (bm3Var2.p2 != null) {
                    bm3Var2.getNotificationCenter().k(i6, new Object[0]);
                }
                bm3Var2.M4();
                bm3Var2.parentLayout.setHighlightActionButtons(true);
                kw1 kw1Var = new kw1(bundle);
                Point point2 = bm.q;
                if (point2.x > point2.y) {
                    eVarArr[0] = kw1Var;
                    bm3Var2.presentFragmentAsPreview(kw1Var);
                    return true;
                }
                eVarArr[0] = kw1Var;
                bm3Var2.presentFragmentAsPreviewWithMenu(kw1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0]);
                kw1Var.ia = true;
                try {
                    kw1Var.p1.getAvatarImageView().performAccessibilityAction(64, null);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            }
        } else if (yh3Var.getCurrentDialogFolderId() == 1) {
            B4(yh3Var);
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        pl3 pl3Var;
        if (this.H3.c()) {
            return false;
        }
        return this.T0 != 3 || (pl3Var = this.A0) == null || pl3Var.getVisibility() != 0 || this.A0.L <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.H3.c()) {
            return super.closeLastFragment();
        }
        this.H3.a();
        il3 il3Var = this.D0;
        if (il3Var == null) {
            return true;
        }
        il3Var.S();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        f30 f30Var = new f30(this, context, this.resourceProvider, (byte) 1);
        f30Var.setAllowOverlayTitle(true);
        f30Var.H0 = true;
        if (f30Var.G0 == null) {
            b6 b6Var = new b6(f30Var.getContext(), (byte) 0);
            f30Var.G0 = b6Var;
            f30Var.addView(b6Var);
        }
        lxb.l(f30Var, 3, nwb.t8, getResourceProvider());
        lxb.a(f30Var, nwb.z8, getResourceProvider(), true);
        lxb.l(f30Var, 1, nwb.v8, getResourceProvider());
        lxb.b(f30Var, nwb.y8, getResourceProvider(), true);
        if (f30Var.A1 == null) {
            c6 c6Var = new c6(f30Var, f30Var.getContext(), f30Var.K0, f30Var.P0);
            f30Var.A1 = c6Var;
            c6Var.setClipChildren(false);
            f30Var.addView(f30Var.A1);
        }
        f30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(bm.M(4.0f));
        f30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-bm.M(3.0f));
        if (!this.inPreviewMode && (!bm.R1() || this.Y2 == 0 || F3())) {
            return f30Var;
        }
        f30Var.setOccupyStatusBar(false);
        return f30Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0c27  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0c50  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0c92  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0ca8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0cd0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0d87  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0de5  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e2a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0da1  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c58  */
    /* JADX WARN: Type inference failed for: r0v178, types: [hf9, xl3] */
    /* JADX WARN: Type inference failed for: r0v27, types: [yb2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v12, types: [hf9, xl3] */
    /* JADX WARN: Type inference failed for: r12v13, types: [hf9, xl3] */
    /* JADX WARN: Type inference failed for: r12v14, types: [androidx.recyclerview.widget.RecyclerView, xl3] */
    /* JADX WARN: Type inference failed for: r3v18, types: [n7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v286, types: [android.view.ViewGroup, t7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v22, types: [sm0] */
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
        kw1 kw1Var;
        pl3 pl3Var;
        ol3 ol3Var;
        ol3 ol3Var2;
        em3 em3Var;
        vl3 vl3Var;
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
        bm.f3(new ih1(context2, b2));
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
        a.setOnClickListener(new gj3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.T0 == 2 || (F3() && n3(this.currentAccount, this.T0, this.Y2, false).isEmpty())) {
            this.k0.setVisibility(8);
        }
        this.k0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.n2 && this.p2 == null && this.Y2 == 0 && this.a3 == 0) {
            int i2 = nwb.t8;
            int themedColor = getThemedColor(i2);
            int i3 = nwb.v8;
            t7 t7Var = new t7(context2, themedColor, getThemedColor(i3));
            this.n0 = t7Var;
            t7Var.setText(kh6.L0(2131751312).toUpperCase());
            if (this.n0.getTextView() != null) {
                lxb.X(this.n0.getTextView(), i3, getResourceProvider());
            }
            t7 t7Var2 = this.n0;
            lxb.R(t7Var2, t7Var2.getBackground(), null, lxb.M(i2), getResourceProvider());
            this.actionBar.addView(this.n0, k1f.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.n0.setOnClickListener(new gj3(this, b4));
            this.n0.setAlpha(0.0f);
            this.n0.setVisibility(8);
            this.o0 = new n59(context2);
            c8 c8Var = new c8(this.resourceProvider, context2, false, true);
            this.p0 = c8Var;
            c8Var.setItemHeight(56);
            this.p0.k(kh6.L0(2131748340), 0, this.o0);
            this.p0.setContentDescription(kh6.L0(2131746267));
            t7 a2 = x.a(1, R.drawable.outline_header_lock_24);
            this.g0 = a2;
            a2.setContentDescription(kh6.L0(2131754808));
            ?? d = x.d(3, new ColorDrawable(0));
            this.h0 = d;
            zs3 zs3Var = new zs3(context2, this.currentAccount);
            this.i0 = zs3Var;
            d.addView(zs3Var);
            this.h0.setContentDescription(kh6.L0(2131751301));
            this.h0.setVisibility(8);
            w5(false, false);
        }
        ol3 ol3Var3 = new ol3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.Y = ol3Var3;
        ol3Var3.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        this.Y.setPivotX(0.0f);
        this.Y.setPivotY(0.0f);
        if (this.T0 == 0) {
            t7 a3 = x.a(-47, R.drawable.avd_speed);
            this.m0 = a3;
            bm.E2(a3);
            this.m0.setOnClickListener(new gj3(this, b3));
            this.Y.a(this.m0);
            this.Y.updateColors();
        }
        byte b6 = 5;
        this.Y.setCloseButtonOnClickListener(new lj3(this, b6));
        this.Y.r.setOnFocusChangeListener(new cu0(this, b6));
        ?? r3 = this.Y.r;
        byte b7 = 10;
        p4a p4aVar = new p4a(r3, new z20(this, b7));
        this.Z = p4aVar;
        r3.addTextChangedListener(p4aVar);
        this.Y.setSearchFiltersListener(new fl3(this));
        this.Z.a();
        if (this.T0 == 0) {
            t7 a4 = x.a(4, R.drawable.ic_ab_other);
            this.l0 = a4;
            a4.setContentDescription(kh6.L0(2131754834));
            this.l0.setOnClickListener(new gj3(this, (byte) 9));
            this.l0.setOnLongClickListener(new kj3(this, b5));
        }
        this.k0.setSearchFieldHint(kh6.L0(2131745500));
        this.k0.setContentDescription(kh6.L0(2131745500));
        if (this.n2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.T0;
            if (i4 == 16) {
                this.actionBar.setTitle(kh6.L0(2131753086));
            } else if (this.O0) {
                this.actionBar.setTitle(kh6.L0(2131745916));
            } else if (this.P0) {
                this.actionBar.setTitle(kh6.L0(2131746095));
            } else if (i4 == 3 && this.h2 == null) {
                this.actionBar.setTitle(kh6.L0(2131750528));
            } else if (i4 == 10) {
                this.actionBar.setTitle(kh6.L0(2131745332));
            } else if (i4 == 14) {
                boolean z = this.C2;
                if (!z || this.B2 || this.x2 || this.A2) {
                    boolean z2 = this.B2;
                    if (!z2 || z || this.x2 || this.A2) {
                        boolean z3 = this.x2;
                        if (z3 && !z2 && !z && !this.A2) {
                            this.actionBar.setTitle(kh6.L0(2131752083));
                        } else if (!this.A2 || z2 || z || z3) {
                            this.actionBar.setTitle(kh6.L0(2131745333));
                        } else {
                            this.actionBar.setTitle(kh6.L0(2131752093));
                        }
                    } else {
                        this.actionBar.setTitle(kh6.L0(2131752068));
                    }
                } else {
                    this.actionBar.setTitle(kh6.L0(2131752095));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.H;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(kh6.L0(2131752095));
                        } else {
                            aVar.setTitle(kh6.L0(2131752068));
                        }
                    } else {
                        this.actionBar.setTitle(kh6.L0(2131752068));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(kh6.L0(2131752093));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(kh6.L0(2131752083));
                    } else {
                        aVar2.setTitle(kh6.L0(2131745333));
                    }
                }
            }
            lxb.h(nwb.d6, getResourceProvider(), this.actionBar);
        } else {
            if (this.p2 != null || this.Y2 != 0 || this.a3 != 0) {
                ?? r4 = this.actionBar;
                oe0 oe0Var = new oe0(false);
                this.g1 = oe0Var;
                r4.setBackButtonDrawable(oe0Var);
            }
            if (this.Y2 != 0) {
                this.actionBar.setTitle(kh6.L0(2131754121));
            } else if (this.a3 != 0) {
                this.actionBar.setTitle(gi3.l(this.b3));
                this.actionBar.setAdditionalTextLeft(bm.M(28.0f));
                this.e3 = new zc0(this.b3);
                lf0 lf0Var = new lf0(getContext());
                this.d3 = lf0Var;
                lf0Var.setRoundRadius(bm.M(11.0f));
                this.d3.g(this.b3, this.e3);
                this.actionBar.addView(this.d3, k1f.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                om omVar = new om(bm.M(26.0f), null);
                this.F3 = omVar;
                omVar.a = true;
                Drawable e = k10.e(context2, R.drawable.telegram_logo_2);
                this.E3 = e;
                e.setBounds(0, bm.M(2.0f), this.E3.getIntrinsicWidth(), this.E3.getIntrinsicHeight() + bm.M(2.0f));
                Drawable drawable = this.E3;
                int themedColor2 = getThemedColor(nwb.Vl);
                this.D4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.E3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.Q(spannableStringBuilder, this.F3);
                B5(njc.h(this.currentAccount).f(), false);
            }
            if (this.Y2 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new lj3(this, (byte) 6));
        int i5 = this.T0;
        if (((i5 == 0 && !this.n2) || i5 == 3) && this.Y2 == 0 && this.a3 == 0 && TextUtils.isEmpty(this.p2)) {
            pl3 pl3Var2 = new pl3(this, context2, this.resourceProvider);
            this.A0 = pl3Var2;
            pl3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.A0.setDelegate(new sl3(this, context2));
        }
        int i6 = 17;
        if (this.t2 && njc.c() > 1) {
            this.F1 = x.g(11, 0, bm.M(56.0f));
            zc0 zc0Var = new zc0();
            zc0Var.s(bm.M(12.0f));
            lf0 lf0Var2 = new lf0(context2);
            lf0Var2.setRoundRadius(bm.M(18.0f));
            this.F1.addView(lf0Var2, k1f.e(36, 36, 17));
            this.F1.setOnClickListener(new gj3(this, b7));
            this.F1.setOnLongClickListener(new kj3(this, (byte) 2));
            TLRPC.User f4 = getUserConfig().f();
            zc0Var.q(f4);
            ImageReceiver imageReceiver = lf0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            lf0Var2.k(ws5.m(i7, 1, f4), "50_50", ws5.n(f4), "50_50", (f4 == null || (userProfilePhoto = f4.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? zc0Var : r9, f4);
        }
        this.actionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 12));
        ul3 ul3Var = new ul3(this, context2);
        this.fragmentView = ul3Var;
        this.z4 = new tj3(this, ul3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.Y2 == 0 && this.a3 == 0 && (((i = this.T0) == 0 && !this.n2) || i == 3)) ? 2 : 1;
        this.f0 = new am3[i8];
        int i9 = 0;
        while (true) {
            byte b8 = 25;
            if (i9 >= i8) {
                break;
            }
            am3 am3Var = new am3(this, context2);
            ul3Var.addView(am3Var, k1f.c(-1.0f, -1));
            am3Var.s = this.T0;
            this.f0[i9] = am3Var;
            bo4 bo4Var = new bo4(context2);
            am3Var.x = bo4Var;
            bo4Var.setViewType(7);
            am3Var.x.setVisibility(b3);
            am3Var.addView(am3Var.x, k1f.e(-2, -2, i6));
            xl3 xl3Var = new xl3(this, context2, am3Var);
            am3Var.a = xl3Var;
            this.glassEngine.b(xl3Var);
            xl3 xl3Var2 = am3Var.a;
            am3Var.b = new jq(xl3Var2);
            xl3Var2.setAllowStopHeaveOperations(true);
            am3Var.a.setAccessibilityEnabled(r11);
            am3Var.a.w1(r11, true);
            am3Var.a.setClipToPadding(r11);
            am3Var.a.setPivotY(0.0f);
            if (this.T0 == 15) {
                lxb.h(nwb.a7, getResourceProvider(), am3Var.a);
            }
            am3Var.y = new ak3(am3Var.a, am3Var);
            am3Var.a.setVerticalScrollBarEnabled(true);
            am3Var.a.setInstantClick(true);
            ck3 ck3Var = new ck3(this, am3Var);
            am3Var.c = ck3Var;
            ck3Var.i1(1);
            am3Var.a.setLayoutManager(am3Var.c);
            am3Var.a.setVerticalScrollbarPosition(kh6.a0 ? 1 : 2);
            am3Var.addView(am3Var.a, k1f.c(-1.0f, -1));
            am3Var.a.setOnItemClickListener(new n92(this, am3Var, b8));
            am3Var.a.setOnItemLongClickListener(new jj2(this, am3Var, r11, (byte) 23));
            am3Var.f = new zl3(this, am3Var);
            am3Var.E = new le9(am3Var.a, r11);
            c06 c06Var = new c06(am3Var.f);
            am3Var.e = c06Var;
            c06Var.h(am3Var.a);
            am3Var.a.setOnScrollListener(new ek3(this, am3Var));
            am3Var.w = bna.l1 ? (byte) 2 : r11;
            if (am3Var.n == null && this.Y2 == 0 && this.a3 == 0) {
                am3Var.n = new fk3(kh6.L0(2131754715), kh6.L0(2131754717), am3Var);
                boolean x3 = x3();
                fk3 fk3Var = am3Var.n;
                if (x3) {
                    fk3Var.g();
                } else {
                    fk3Var.b();
                }
                am3Var.n.X = am3Var.w != 0;
            }
            ul3 ul3Var2 = ul3Var;
            int i10 = i9;
            byte b9 = 12;
            int i11 = i8;
            gk3 gk3Var = new gk3(this, this, context, am3Var.s, this.Y2, this.n2, arrayList, this.currentAccount, this.H, am3Var);
            context2 = context;
            am3Var.d = gk3Var;
            gk3Var.L = am3Var.a;
            gk3Var.R = this.v2;
            if (am3Var.s == 3) {
                gk3Var.n = getMessagesController().l5() && (vl3Var = this.E2) != null && vl3Var.G();
            }
            if (bm.R1()) {
                long j = this.r2.a;
                if (j != 0) {
                    am3Var.d.s = j;
                }
            }
            gk3 gk3Var2 = am3Var.d;
            gk3Var2.M = am3Var.n;
            am3Var.a.setAdapter(gk3Var2);
            am3Var.a.setEmptyView((this.Y2 == 0 && this.a3 == 0) ? am3Var.x : null);
            z17 z17Var = new z17(am3Var.a, am3Var.c);
            am3Var.r = z17Var;
            z17Var.c = true;
            z17Var.d = true;
            z17Var.n = new hj3(this, b9);
            if (i10 != 0) {
                this.f0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            ul3Var = ul3Var2;
            i8 = i11;
            i6 = 17;
            r11 = 0;
            b3 = 8;
        }
        ul3 ul3Var3 = ul3Var;
        byte b10 = 3;
        dm3 dm3Var = new dm3(context2);
        this.M1 = dm3Var;
        int i12 = nwb.d6;
        dm3Var.setColor(nwb.v0(i12));
        ul3Var3.addView(this.M1, k1f.e(-1, 100, 48));
        this.C0 = ul3Var3.getChildCount();
        c4a c4aVar = new c4a((Activity) getContext());
        this.a0 = c4aVar;
        ul3Var3.addView(c4aVar, k1f.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        c4a c4aVar2 = this.a0;
        wm0 n = v2e.n(this.resourceProvider);
        ?? r5 = this.x4;
        qm0 b11 = r5.b(c4aVar2, n);
        js8.r(b11, bm.M(18.0f), 6.666f);
        this.a0.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
        this.a0.setBlurredBackground(b11);
        dl4 dl4Var = new dl4(getParentActivity(), null);
        this.c0 = dl4Var;
        dl4Var.setPadding(0, bm.M(3.0f), 0, bm.M(3.0f));
        dl4 dl4Var2 = this.c0;
        dl4Var2.j3 = false;
        dl4Var2.setOnItemClickListener(new ij3(this, b2));
        this.a0.addView(this.c0, k1f.e(-1, -1, 48));
        it4 it4Var = new it4(this.resourceProvider, context2, true);
        this.v0 = it4Var;
        it4Var.setContentDescription(kh6.L0(2131744145));
        this.v0.setImageResource(R.drawable.outline_fab_story_24);
        this.v0.setOnClickListener(new gj3(this, (byte) 19));
        ul3Var3.addView(this.v0, it4.c());
        it4 it4Var2 = new it4(context2, this.resourceProvider);
        this.u0 = it4Var2;
        ul3Var3.addView(it4Var2, it4.b());
        this.u0.setOnClickListener(new gj3(this, (byte) 28));
        if (!F3() && this.T0 == 0 && xi7.s1(this.currentAccount).a4.getBoolean("storyhint", true)) {
            yl5 yl5Var = new yl5(context2, 2);
            yl5Var.r(8.0f);
            yl5Var.d = 8000L;
            yl5Var.j(true);
            yl5Var.h = bm.M(165.0f);
            yl5Var.q(true);
            f = 8.0f;
            yl5Var.u(bm.J2(kh6.L0(2131744302), gkb.l(context2), "%s"));
            yl5Var.o(1.0f, -40.0f);
            yl5Var.i(getThemedColor(nwb.uj));
            yl5Var.r0 = new lj3(this, (byte) 13);
            this.q0 = yl5Var;
            ul3Var3.addView(yl5Var, k1f.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        } else {
            f = 8.0f;
        }
        C5();
        this.b0 = null;
        if (this.n2 || this.T0 != 0) {
            b = 4;
            f2 = 72.0f;
            if (this.T0 == 3 || d3()) {
                yb2 yb2Var = new yb2(context2);
                this.A1 = yb2Var;
                yb2Var.setClipChildren(false);
                ?? r0 = this.A1;
                bcd bcdVar = this.w;
                r0.setWindowInsetsProvider(bcdVar);
                yb2 yb2Var2 = this.A1;
                yb2Var2.setInputIslandBubbleDrawable(r5.b(yb2Var2, v2e.n(this.resourceProvider)));
                yb2 yb2Var3 = this.A1;
                yb2Var3.setUnderKeyboardBackgroundDrawable(this.v4.b(yb2Var3, v2e.n(this.resourceProvider)));
                zm0 zm0Var = new zm0(this.y4.b(this.A1, null));
                if (!bna.f() || be6.e(262144)) {
                    zm0Var.b(bm.M(72.0f), true);
                }
                this.A1.setBackgroundWithFadeDrawable(zm0Var);
                FrameLayout inputIslandBubbleContainer = this.A1.getInputIslandBubbleContainer();
                this.B1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.C1 = this.A1.getInAppKeyboardBubbleContainer();
                jk3 jk3Var = this.D1;
                if (jk3Var != null) {
                    jk3Var.f1();
                }
                jk3 jk3Var2 = new jk3(this, getParentActivity(), ul3Var3);
                this.D1 = jk3Var2;
                jk3Var2.setInAppInsetsController(bcdVar);
                this.D1.i6 = false;
                ul3Var3.setClipChildren(false);
                ul3Var3.setClipToPadding(false);
                jk3 jk3Var3 = this.D1;
                jk3Var3.getClass();
                jk3Var3.X2 = !bm.E && ((kw1Var = jk3Var3.E3) == null || !kw1Var.isInBubbleMode());
                this.D1.F1(false, false, false);
                this.D1.Q1(true, false);
                this.D1.o2.setPadding(0, bm.M(1.0f), bm.M(20.0f), 0);
                f3 = 0.0f;
                this.D1.getSendButton().setAlpha(0.0f);
                this.D1.setViewParentForEmoji(this.C1);
                this.B1.addView(this.D1, k1f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                ul3Var3.addView(this.A1.getFadeView(), k1f.c(-1.0f, -1));
                ul3Var3.addView(this.A1, k1f.c(-1.0f, -1));
                if (y3() || this.G2 != null || this.H2 != null) {
                    C2(this.b4);
                    this.b4 = null;
                }
                this.D1.setDelegate(new kk3(this));
                lk3 lk3Var = new lk3(this, context2, this.resourceProvider);
                this.E1 = lk3Var;
                int M = bm.M(52.0f);
                int M2 = bm.M(38.0f);
                lk3Var.L = M;
                lk3Var.M = M2;
                lk3 lk3Var2 = this.E1;
                float M3 = bm.M(7.0f);
                float M4 = bm.M(f);
                lk3Var2.P = M3;
                lk3Var2.Q = M4;
                lk3 lk3Var3 = this.E1;
                lk3Var3.t0 = true;
                ul3Var3.addView(lk3Var3, k1f.e(dv7.u1, 50, 85));
                this.E1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.E1.setOnClickListener(new gj3(this, b));
                this.E1.setOnLongClickListener(new kj3(this, (byte) 0));
                this.E1.setVisibility(8);
                this.E1.setScaleX(0.2f);
                this.E1.setScaleY(0.2f);
                this.E1.setAlpha(0.0f);
                op9.p(this.G1, bm.M(12.0f));
                pl3Var = this.A0;
                if (pl3Var != null) {
                    qm0 b12 = r5.b(pl3Var, v2e.r(this.resourceProvider));
                    js8.r(b12, bm.M(18.0f), 6.666f);
                    this.A0.setPadding(0, bm.M(7.0f), 0, bm.M(7.0f));
                    this.A0.setBlurredBackground(b12);
                    this.A0.l(new lj3(this, (byte) 2), new lj3(this, b));
                    ul3Var3.addView(this.A0, k1f.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                ol3Var = this.Y;
                if (ol3Var != null) {
                    ol3Var.setupBlurredBackground(r5.b(ol3Var, v2e.n(this.resourceProvider)));
                }
                qk3 qk3Var = new qk3(this, context2, this, this.currentAccount, F3() ? 1 : 0);
                this.F0 = qk3Var;
                qk3Var.setActionBar(this.actionBar);
                this.F0.setMenuItemsOffset(!F3() ? bm.M(68.0f) : bm.O(16.66f));
                qk3 qk3Var2 = this.F0;
                qk3Var2.m0 = false;
                qk3Var2.setVisibility(8);
                this.N = false;
                this.M = false;
                this.L = false;
                if (this.n2 && this.T0 == 3) {
                    xi7.s1(this.currentAccount).I1();
                }
                ul3Var3.addView(this.actionBar, k1f.c(-2.0f, -1));
                if (!this.n2) {
                    yn ynVar = new yn(context2);
                    this.G3 = ynVar;
                    ul3Var3.addView(ynVar, k1f.e(20, 20, 51));
                }
                ol3Var2 = this.Y;
                if (ol3Var2 != null) {
                    ul3Var3.addView(ol3Var2, k1f.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.y0 = ul3Var3.getChildCount();
                UndoView[] undoViewArr = this.z0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.X) {
                    this.actionBar.getTitlesContainer().setTranslationX(bm.M(4.0f));
                    lxb.d(this.actionBar, nwb.Vl, getResourceProvider());
                }
                if (this.Y2 == 0 || this.a3 != 0) {
                    this.f0[0].a.setGlowColor(getThemedColor(i12));
                    lxb.b(this.actionBar, nwb.O8, getResourceProvider(), false);
                    lxb.a(this.actionBar, nwb.N8, getResourceProvider(), false);
                    this.actionBar.P(getThemedColor(nwb.Q8), false);
                    this.actionBar.P(getThemedColor(nwb.R8), true);
                }
                if (!this.n2 && this.T0 == 0) {
                    wb wbVar = new wb((byte) 12, context2, this);
                    this.L0 = wbVar;
                    wbVar.setForeground(new ColorDrawable(vo2.o(getThemedColor(i12), 100)));
                    this.L0.setFocusable(false);
                    this.L0.setImportantForAccessibility(2);
                    this.L0.setOnClickListener(new gj3(this, (byte) 6));
                    this.L0.setVisibility(8);
                    ul3Var3.addView(this.L0, k1f.c(-1.0f, -1));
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
                    ol3 ol3Var4 = this.Y;
                    if (ol3Var4 != null) {
                        ol3Var4.setTranslationY(t3() + (-bm.M(36.0f)));
                    }
                } else {
                    k5(false, false, false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                a aVar3 = this.actionBar;
                ul3 ul3Var4 = (ul3) this.fragmentView;
                Objects.requireNonNull(ul3Var4);
                aVar3.setDrawBlurBackground(new nv2(ul3Var4, (byte) 25));
                this.H3 = new tk3(this, context2, ul3Var3, context2);
                s5(true, false);
                this.H3.setOpenProgress(f3);
                ul3Var3.addView(this.F0, k1f.c(81.0f, -1));
                ul3Var3.addView(this.H3, k1f.c(-1.0f, -1));
                this.G0 = new cm3(context2);
                em3Var = this.L1;
                if (em3Var != null) {
                    ul3Var3.addView(em3Var, k1f.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.a3 != 0 && this.T0 != 3 && we2.c(this.b3)) {
                    wo2 wo2Var = new wo2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) kh6.L0(2131751947));
                    spannableStringBuilder2.setSpan(wo2Var, 0, 1, 33);
                    l61 l61Var = new l61(context2, this.resourceProvider);
                    this.w0 = l61Var;
                    l61Var.f();
                    this.w0.setText(spannableStringBuilder2);
                    this.w0.setOnClickListener(new tg3(this, new de[1], b10));
                    t02 t02Var = new t02(getContext());
                    this.x0 = t02Var;
                    t02Var.setupColorKey(nwb.a7);
                    this.x0.setFadeZoneBottom(bm.M(f2) + bm.n);
                    this.x0.setFadeHeightBottom(bm.M(24.0f));
                    ul3Var3.addView(this.x0, k1f.g());
                    ul3Var3.addView(this.w0, k1f.f(48.0f, -1, 80, bm.M(12.0f), 0, bm.M(12.0f), bm.M(12.0f) + bm.n));
                }
                E5(false);
                v5(false);
                a3();
                X2();
                Z2();
                Y2();
                W2();
                Q2();
                this.Y.setBlurredBackgroundVisibility(this.b.e);
                this.glassEngine.a = new hj3(this, (byte) 6);
                View view = this.fragmentView;
                hj3 hj3Var = new hj3(this, (byte) 7);
                WeakHashMap weakHashMap = aqc.a;
                spc.i(view, hj3Var);
                return this.fragmentView;
            }
        } else {
            em3 em3Var2 = new em3(context2);
            this.L1 = em3Var2;
            byte b13 = 17;
            em3Var2.setOnAnimatedHeightChangedListener(new lj3(this, b13));
            qm0 a5 = r5.a(this.L1);
            a5.q(v2e.n(this.resourceProvider));
            a5.r(bm.M(7.0f));
            f2 = 72.0f;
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
            hk3 hk3Var = new hk3(this, context2, this, (byte) 0);
            this.H1 = hk3Var;
            this.I1.addView(hk3Var);
            hk3 hk3Var2 = new hk3(this, context2, this, (byte) 1);
            this.J1 = hk3Var2;
            this.K1.addView(hk3Var2);
            this.L1.setCallFragmentContextView(this.J1);
            an3 an3Var = new an3(context2);
            this.O1 = an3Var;
            an3Var.setBackground(nwb.M0(false));
            q5();
            i81.d0(new cj3(this, (byte) 0));
            i81.m0(new ka2(this, b13));
            this.L1.addView(this.O1);
            if (this.a3 != 0) {
                kq2 kq2Var = new kq2(this.resourceProvider, context2, true);
                this.S1 = kq2Var;
                kq2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, kh6.L0(2131751853), null, false);
                this.S1.setUnreadMode(true);
                this.S1.setBackground(nwb.M0(false));
                this.S1.setOnClickListener(new gj3(this, b10));
                this.L1.addView(this.S1);
                K2(false);
            }
        }
        f3 = 0.0f;
        pl3Var = this.A0;
        if (pl3Var != null) {
        }
        ol3Var = this.Y;
        if (ol3Var != null) {
        }
        qk3 qk3Var3 = new qk3(this, context2, this, this.currentAccount, F3() ? 1 : 0);
        this.F0 = qk3Var3;
        qk3Var3.setActionBar(this.actionBar);
        this.F0.setMenuItemsOffset(!F3() ? bm.M(68.0f) : bm.O(16.66f));
        qk3 qk3Var22 = this.F0;
        qk3Var22.m0 = false;
        qk3Var22.setVisibility(8);
        this.N = false;
        this.M = false;
        this.L = false;
        if (this.n2) {
            xi7.s1(this.currentAccount).I1();
        }
        ul3Var3.addView(this.actionBar, k1f.c(-2.0f, -1));
        if (!this.n2) {
        }
        ol3Var2 = this.Y;
        if (ol3Var2 != null) {
        }
        this.y0 = ul3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.z0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.X) {
        }
        if (this.Y2 == 0) {
        }
        this.f0[0].a.setGlowColor(getThemedColor(i12));
        lxb.b(this.actionBar, nwb.O8, getResourceProvider(), false);
        lxb.a(this.actionBar, nwb.N8, getResourceProvider(), false);
        this.actionBar.P(getThemedColor(nwb.Q8), false);
        this.actionBar.P(getThemedColor(nwb.R8), true);
        if (!this.n2) {
            wb wbVar2 = new wb((byte) 12, context2, this);
            this.L0 = wbVar2;
            wbVar2.setForeground(new ColorDrawable(vo2.o(getThemedColor(i12), 100)));
            this.L0.setFocusable(false);
            this.L0.setImportantForAccessibility(2);
            this.L0.setOnClickListener(new gj3(this, (byte) 6));
            this.L0.setVisibility(8);
            ul3Var3.addView(this.L0, k1f.c(-1.0f, -1));
        }
        this.h1.setColor(getThemedColor(i12));
        this.s3 = false;
        if (this.p2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        a aVar32 = this.actionBar;
        ul3 ul3Var42 = (ul3) this.fragmentView;
        Objects.requireNonNull(ul3Var42);
        aVar32.setDrawBlurBackground(new nv2(ul3Var42, (byte) 25));
        this.H3 = new tk3(this, context2, ul3Var3, context2);
        s5(true, false);
        this.H3.setOpenProgress(f3);
        ul3Var3.addView(this.F0, k1f.c(81.0f, -1));
        ul3Var3.addView(this.H3, k1f.c(-1.0f, -1));
        this.G0 = new cm3(context2);
        em3Var = this.L1;
        if (em3Var != null) {
        }
        if (this.a3 != 0) {
            wo2 wo2Var2 = new wo2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) kh6.L0(2131751947));
            spannableStringBuilder22.setSpan(wo2Var2, 0, 1, 33);
            l61 l61Var2 = new l61(context2, this.resourceProvider);
            this.w0 = l61Var2;
            l61Var2.f();
            this.w0.setText(spannableStringBuilder22);
            this.w0.setOnClickListener(new tg3(this, new de[1], b10));
            t02 t02Var2 = new t02(getContext());
            this.x0 = t02Var2;
            t02Var2.setupColorKey(nwb.a7);
            this.x0.setFadeZoneBottom(bm.M(f2) + bm.n);
            this.x0.setFadeHeightBottom(bm.M(24.0f));
            ul3Var3.addView(this.x0, k1f.g());
            ul3Var3.addView(this.w0, k1f.f(48.0f, -1, 80, bm.M(12.0f), 0, bm.M(12.0f), bm.M(12.0f) + bm.n));
        }
        E5(false);
        v5(false);
        a3();
        X2();
        Z2();
        Y2();
        W2();
        Q2();
        this.Y.setBlurredBackgroundVisibility(this.b.e);
        this.glassEngine.a = new hj3(this, (byte) 6);
        View view2 = this.fragmentView;
        hj3 hj3Var2 = new hj3(this, (byte) 7);
        WeakHashMap weakHashMap2 = aqc.a;
        spc.i(view2, hj3Var2);
        return this.fragmentView;
    }

    public boolean d3() {
        return this.T0 == 10;
    }

    public final void d4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            l6d.a(getParentActivity(), new rd(this, tL_attachMenuBot, launchActivity, (byte) 14), null);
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
        this.V3.addListener(new zk3(this, z, b));
        this.V3.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x058b, code lost:
    
        if (we2.S(r1.K0, r12) == false) goto L366;
     */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:381:? A[RETURN, SYNTHETIC] */
    @Override // zu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        di7 di7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z;
        d5a d5aVar;
        d5a d5aVar2;
        int i5;
        boolean z2;
        byte b = 4;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        if (i == dv7.r) {
            if (this.f0 == null || this.U1) {
                return;
            }
            int i9 = 0;
            while (true) {
                am3[] am3VarArr = this.f0;
                if (i9 >= am3VarArr.length) {
                    break;
                }
                am3 am3Var = am3VarArr[i9];
                boolean I42 = I4(am3Var);
                if (this.B3 && I42) {
                    bm.g3(new nx2(this, am3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    O4(am3Var);
                }
                i9++;
            }
            pl3 pl3Var = this.A0;
            if (pl3Var != null && pl3Var.getVisibility() == 0) {
                this.A0.d();
            }
            F5(-1, true);
            this.B3 = false;
            return;
        }
        if (i == dv7.v5) {
            G5(0, true);
            am3[] am3VarArr2 = this.f0;
            if (am3VarArr2 != null) {
                for (am3 am3Var2 : am3VarArr2) {
                    if (am3Var2.getVisibility() == 0 && I4(am3Var2)) {
                        lj3 lj3Var = this.T3;
                        bm.r(lj3Var);
                        bm.g3(lj3Var, 100L);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == dv7.V) {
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
                am3[] am3VarArr3 = this.f0;
                if (i6 >= am3VarArr3.length) {
                    return;
                }
                O4(am3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == dv7.f2) {
                pl3 pl3Var2 = this.A0;
                if (pl3Var2 == null || pl3Var2.getVisibility() != 0) {
                    return;
                }
                pl3 pl3Var3 = this.A0;
                int defaultTabId = pl3Var3.getDefaultTabId();
                cv cvVar = pl3Var3.G;
                ArrayList arrayList2 = pl3Var3.h;
                int i10 = pl3Var3.n0.get(defaultTabId, -1);
                if (i10 < 0 || i10 >= arrayList2.size()) {
                    return;
                }
                nj4 nj4Var = (nj4) arrayList2.get(i10);
                if (nj4Var.d == pl3Var3.K.E(nj4Var.a) || pl3Var3.K.E(nj4Var.a) < 0) {
                    return;
                }
                cvVar.m1();
                if (pl3Var3.o0.get(i10) != nj4Var.a(true) || pl3Var3.j0) {
                    pl3Var3.j0 = true;
                    pl3Var3.requestLayout();
                    cvVar.setItemAnimator(pl3Var3.u0);
                    a40 a40Var = pl3Var3.J;
                    if (a40Var != null) {
                        a40Var.f();
                    }
                    pl3Var3.N = 0;
                    nj4 e = pl3Var3.e();
                    if (e != null) {
                        e.b(kh6.M0(2131750765, null));
                    }
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        pl3Var3.N = op9.w(24.0f, ((nj4) arrayList2.get(i11)).a(true), pl3Var3.N);
                    }
                    return;
                }
                return;
            }
            if (i == dv7.e5) {
                G5(0, true);
                return;
            }
            if (i == dv7.d5) {
                G5(0, true);
                return;
            }
            if (i == dv7.n4) {
                if (this.f0 != null) {
                    int i12 = 0;
                    while (true) {
                        am3[] am3VarArr4 = this.f0;
                        if (i12 >= am3VarArr4.length) {
                            break;
                        }
                        xl3 xl3Var = am3VarArr4[i12].a;
                        if (xl3Var != null) {
                            for (int i13 = 0; i13 < xl3Var.getChildCount(); i13++) {
                                View childAt = xl3Var.getChildAt(i13);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i12++;
                    }
                }
                pl3 pl3Var4 = this.A0;
                if (pl3Var4 != null) {
                    pl3Var4.getTabsContainer().m1();
                    return;
                }
                return;
            }
            if (i == dv7.N4) {
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.r(true);
                    return;
                }
                return;
            }
            if (i == dv7.F4) {
                w5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                G5(num.intValue(), true);
                pl3 pl3Var5 = this.A0;
                if (pl3Var5 != null && pl3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i14 = xi7.w5;
                    if ((intValue & 256) != 0) {
                        this.A0.d();
                    }
                }
                if (this.a3 != 0) {
                    int intValue2 = num.intValue();
                    int i15 = xi7.w5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.a3));
                        this.b3 = M0;
                        this.actionBar.setTitle(gi3.l(M0));
                        this.d3.g(this.b3, this.e3);
                    }
                }
                if (this.f0 != null) {
                    for (int i16 = 0; i16 < this.f0.length; i16++) {
                        int intValue3 = num.intValue();
                        int i17 = xi7.w5;
                        if ((intValue3 & 4) != 0) {
                            this.f0[i16].d.P(true);
                        }
                    }
                }
                B5(njc.h(i2).f(), true);
                return;
            }
            int i18 = dv7.J2;
            boolean[] zArr = G4;
            if (i == i18) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == dv7.a0) {
                G5(0, true);
                return;
            }
            if (i == dv7.N) {
                if (this.f0 == null || this.U1) {
                    return;
                }
                it4 it4Var = this.u0;
                if (it4Var != null) {
                    z2 = it4Var.getProgressVisible();
                    this.u0.f(false, true);
                } else {
                    z2 = false;
                }
                for (am3 am3Var3 : this.f0) {
                    am3Var3.d.e = false;
                }
                if (z2) {
                    T4(0.0f);
                    ValueAnimator valueAnimator = this.e0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.d0, 1.0f).setDuration(250L);
                    this.e0 = duration;
                    duration.setInterpolator(t63.f);
                    this.e0.addUpdateListener(new ej3(this, (byte) 0));
                    this.e0.start();
                }
                int i19 = 0;
                boolean z4 = false;
                while (true) {
                    am3[] am3VarArr5 = this.f0;
                    if (i19 >= am3VarArr5.length) {
                        break;
                    }
                    if (!am3VarArr5[i19].a() || getMessagesController().D0() > 10) {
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
            if (i != dv7.j0) {
                if (i == dv7.h0) {
                    G5(0, true);
                    return;
                }
                if (i == dv7.I || i == dv7.J || i == dv7.L) {
                    int i20 = xi7.w5;
                    G5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == dv7.p0) {
                    T2();
                    return;
                }
                byte b2 = 15;
                if (i == dv7.R0) {
                    il3 il3Var = this.D0;
                    if (il3Var == null || (d5aVar2 = il3Var.e0) == null || (i5 = d5aVar2.i0) == 15) {
                        return;
                    }
                    int i21 = d5aVar2.t0;
                    ml7.a0(i21).a.b(new zt(i21, i5, (Object) new rn3(d5aVar2), (byte) 6));
                    return;
                }
                if (i == dv7.u0) {
                    int i22 = xi7.w5;
                    G5(32768, true);
                    return;
                }
                if (i == dv7.U0) {
                    il3 il3Var2 = this.D0;
                    if (il3Var2 == null || (d5aVar = il3Var2.e0) == null) {
                        return;
                    }
                    d5aVar.f();
                    return;
                }
                if (i == dv7.V1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.f2 != connectionState) {
                        this.f2 = connectionState;
                        w5(true, false);
                        return;
                    }
                    return;
                }
                if (i == dv7.g5) {
                    w5(true, false);
                    il3 il3Var3 = this.D0;
                    if (il3Var3 != null) {
                        int currentPosition = il3Var3.getCurrentPosition();
                        jo0 jo0Var = il3Var3.W;
                        A5(jo0Var != null && jo0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == dv7.L2) {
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
                        Runnable vj3Var = new vj3(this, chat, longValue, booleanValue, user, z);
                        i3();
                        if (this.z0[0] == null) {
                            vj3Var.run();
                            return;
                        }
                        if (we2.c0(chat)) {
                            vj3Var.run();
                            return;
                        }
                        UndoView v3 = v3();
                        if (v3 != null) {
                            v3.j(booleanValue ? 1 : 95, longValue, vj3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == dv7.f0) {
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
                if (i == dv7.P2) {
                    s5(true, true);
                    F5(-1, true);
                    return;
                }
                if (i == dv7.Q2) {
                    z3 = true;
                } else if (i != dv7.R2) {
                    if (i == dv7.S2) {
                        e5();
                        return;
                    }
                    if (i == dv7.u1) {
                        g5();
                        q5();
                        xi7 messagesController = getMessagesController();
                        if (!messagesController.o5 && messagesController.F4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.x3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                nn6 nn6Var = new nn6();
                                lj3 lj3Var2 = new lj3(this, (byte) 14);
                                lj3 lj3Var3 = new lj3(this, b2);
                                boolean z5 = c == 2;
                                nn6Var.G = (byte) 3;
                                nn6Var.a = 12;
                                nn6Var.g0 = lj3Var2;
                                nn6Var.h0 = lj3Var3;
                                nn6Var.j0 = z5;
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
                        if (i == dv7.M) {
                            it4 it4Var2 = this.u0;
                            if (it4Var2 != null) {
                                it4Var2.f(true, true);
                            }
                            am3[] am3VarArr6 = this.f0;
                            if (am3VarArr6 != null) {
                                for (am3 am3Var4 : am3VarArr6) {
                                    gk3 gk3Var = am3Var4.d;
                                    gk3Var.R = false;
                                    gk3Var.e = true;
                                    gk3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == dv7.v) {
                            if (!this.s3 || this.D0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            il3 il3Var4 = this.D0;
                            HashMap hashMap = il3Var4.C0;
                            SparseArray sparseArray = il3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i24 = 0; i24 < size2; i24++) {
                                View view = (View) sparseArray.valueAt(i24);
                                if (view instanceof kk4) {
                                    ((kk4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i25 = 0; i25 < il3Var4.getChildCount(); i25++) {
                                if (il3Var4.getChildAt(i25) instanceof kk4) {
                                    ((kk4) il3Var4.getChildAt(i25)).d(arrayList3, longValue2);
                                }
                            }
                            il3Var4.P0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i26 = 0; i26 < arrayList4.size(); i26++) {
                                ck4 ck4Var = (ck4) arrayList4.get(i26);
                                pa7 pa7Var = (pa7) hashMap.get(ck4Var);
                                if (pa7Var != null) {
                                    long B0 = pa7.B0(pa7Var.k);
                                    if (B0 < 0) {
                                        i4 = (int) (-B0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i27 = 0; i27 < arrayList3.size(); i27++) {
                                            if (pa7Var.f1() == ((Integer) arrayList3.get(i27)).intValue()) {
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
                                il3Var4.A0.a(hashMap.size(), true);
                                t7 t7Var = il3Var4.F0;
                                if (t7Var != null) {
                                    t7Var.setVisibility(hashMap.size() != 1 ? 8 : 0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == dv7.Q4) {
                            if (this.f0 != null) {
                                while (true) {
                                    am3[] am3VarArr7 = this.f0;
                                    if (i7 >= am3VarArr7.length) {
                                        break;
                                    }
                                    jm3 jm3Var = am3VarArr7[i7].d.Q;
                                    if (jm3Var != null) {
                                        jm3Var.a.clear();
                                        jm3Var.b.clear();
                                        jm3Var.c.clear();
                                        jm3Var.d.clear();
                                        bm.r(jm3Var.e);
                                    }
                                    i7++;
                                }
                            }
                            int i29 = e35.h1;
                            return;
                        }
                        if (i == dv7.Y5) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.a3 != longValue3 || booleanValue2) {
                                return;
                            }
                            jq5 jq5Var = this.parentLayout;
                            if (jq5Var == null || jq5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == dv7.X5) {
                            if (this.a3 == ((Long) objArr[0]).longValue()) {
                                K2(true);
                                return;
                            }
                            return;
                        }
                        if (i == dv7.X4) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                mb3 mb3Var = this.X3;
                                if (!booleanValue3) {
                                    if (mb3Var == null || mb3Var.getTag() == null) {
                                        return;
                                    }
                                    mb3 mb3Var2 = this.X3;
                                    mb3Var2.animate().setListener(null).cancel();
                                    mb3Var2.animate().setListener(new v5(this, mb3Var2, (byte) 19)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.X3.setTag(null);
                                    return;
                                }
                                if (mb3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    mb3 mb3Var3 = new mb3(context);
                                    LinearLayout j = op9.j(context, 1);
                                    la9 la9Var = new la9(context);
                                    la9Var.f(R.raw.db_migration_placeholder, dv7.f2, dv7.f2, null);
                                    la9Var.getAnimatedDrawable().G(1);
                                    la9Var.d();
                                    j.addView(la9Var, k1f.r(dv7.f2, dv7.f2, 1));
                                    TextView textView = new TextView(context);
                                    lu2.q(24.0f, 1, 2131747444, textView, null);
                                    int i30 = nwb.G6;
                                    lxb.X(textView, i30, null);
                                    textView.setGravity(1);
                                    TextView m = js8.m(j, textView, k1f.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    m.setLineSpacing(bm.M(2.0f), 1.0f);
                                    lu2.q(14.0f, 1, 2131747443, m, null);
                                    lxb.X(m, i30, null);
                                    m.setGravity(1);
                                    TextView m2 = js8.m(j, m, k1f.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    lu2.q(14.0f, 1, 2131747442, m2, null);
                                    lxb.X(m2, i30, null);
                                    m2.setGravity(1);
                                    j.addView(m2, k1f.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    mb3Var3.addView(j, k1f.e(-1, -2, 16));
                                    lxb.h(nwb.d6, null, mb3Var3);
                                    mb3Var3.setOnTouchListener(new lb3());
                                    this.X3 = mb3Var3;
                                    mb3Var3.setAlpha(0.0f);
                                    ((ul3) this.fragmentView).addView(this.X3);
                                    this.X3.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.X3.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == dv7.f5) {
                            M2();
                            return;
                        }
                        if (i == dv7.r5) {
                            B5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == dv7.k5) {
                            B5(njc.h(i2).f(), true);
                            C5();
                            return;
                        }
                        if (i == dv7.y5) {
                            zArr[this.currentAccount] = false;
                            x4(getAccountInstance());
                            getMessagesController().j3(this.Y2);
                            return;
                        }
                        if (i == dv7.E5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            while (true) {
                                am3[] am3VarArr8 = this.f0;
                                if (i8 >= am3VarArr8.length) {
                                    return;
                                }
                                am3 am3Var5 = am3VarArr8[i8];
                                if (am3Var5 != null && (((i3 = am3Var5.s) == 7 || i3 == 8) && (di7Var = getMessagesController().N[am3Var5.s - 7]) != null && intValue5 == di7Var.a)) {
                                    am3Var5.b(true);
                                    return;
                                }
                                i8++;
                            }
                        } else {
                            if (i != dv7.R1) {
                                if (i == dv7.A5) {
                                    E5(this.W);
                                    G5(0, true);
                                    return;
                                }
                                if (i == dv7.c3) {
                                    C5();
                                    return;
                                }
                                if (i == dv7.g3) {
                                    q5();
                                    return;
                                }
                                if (i == dv7.l5) {
                                    q5();
                                    return;
                                }
                                if (i == dv7.B3 || i == dv7.D3) {
                                    q5();
                                    return;
                                } else if (i == dv7.T3) {
                                    q5();
                                    return;
                                } else {
                                    if (i == dv7.U3) {
                                        q5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i31 = 0;
                            while (true) {
                                am3[] am3VarArr9 = this.f0;
                                if (i31 >= am3VarArr9.length) {
                                    return;
                                }
                                am3 am3Var6 = am3VarArr9[i31];
                                if (am3Var6.a != null) {
                                    int i32 = 0;
                                    while (true) {
                                        if (i32 < am3Var6.a.getChildCount()) {
                                            View childAt2 = am3Var6.a.getChildAt(i32);
                                            if (childAt2 instanceof yh3) {
                                                yh3 yh3Var = (yh3) childAt2;
                                                if (longValue4 == yh3Var.getDialogId()) {
                                                    yh3Var.x();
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
                am3[] am3VarArr10 = this.f0;
                if (i33 >= am3VarArr10.length) {
                    int i34 = xi7.w5;
                    G5(512, true);
                    return;
                }
                if (am3VarArr10[i33].a() && bm.R1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[0]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    ll7 ll7Var = this.r2;
                    if (booleanValue4) {
                        long j2 = ll7Var.a;
                        if (longValue5 == j2 && longValue6 == ll7Var.b) {
                            ll7Var.a = 0L;
                            ll7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j2;
                        }
                    } else {
                        ll7Var.a = longValue5;
                        ll7Var.b = longValue6;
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

    public final void e3() {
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
            il3 il3Var = this.D0;
            if (il3Var != null) {
                il3Var.e0.Q(this.Y1, tLObject);
            }
            this.Z1 = null;
        }
    }

    public final /* synthetic */ void e4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        fy0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void e5() {
        if (this.B0 || !getMessagesController().N0 || !getMessagesController().p3 || this.A0 == null || !getMessagesController().T0().isEmpty() || this.isPaused || !getUserConfig().Q || this.inPreviewMode) {
            return;
        }
        SharedPreferences e1 = xi7.e1();
        if (e1.getBoolean("filterhint", false)) {
            return;
        }
        e1.edit().putBoolean("filterhint", true).apply();
        bm.g3(new bj3(this, (byte) 2), 1000L);
    }

    public final void f3() {
        a aVar = this.actionBar;
        if (aVar == null || !aVar.o0) {
            return;
        }
        aVar.r(true);
        this.s3 = false;
        s5(true, true);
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
        Z2();
        R2();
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
    public final void f5() {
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
        fj3 fj3Var;
        gg3 gg3Var;
        iwb iwbVar;
        int i4;
        int intValue;
        Integer num;
        int i5;
        wz5 K = wz5.K(this, this.l0);
        int i6 = nwb.A8;
        K.V(getThemedColor(i6), getThemedColor(i6));
        byte b3 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b4 = 1;
        byte b5 = 0;
        if (this.a3 != 0) {
            if (we2.N(this.b3)) {
                K.b(R.drawable.msg_customize, kh6.M0(2131751871, null), new bj3(this, b3), false);
                K.k();
            }
            K.h(new bj3(this, (byte) 11), kh6.M0(2131751870, null), this.b3.collapsed_in_dialogs);
            K.h(new bj3(this, (byte) 12), kh6.M0(2131751869, null), !this.b3.collapsed_in_dialogs);
            K.c0();
            K.a0(-bm.M(64.0f));
            return;
        }
        if (F3()) {
            K.b(R.drawable.msg_customize, kh6.M0(2131754128, null), new bj3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, kh6.M0(2131749014, null), new bj3(this, (byte) 14), false);
            K.c0();
            K.a0(-bm.M(64.0f));
            return;
        }
        iwb iwbVar2 = this.resourceProvider;
        if (iwbVar2 != null ? iwbVar2.b() : nwb.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743886;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743885;
        }
        K.b(i, kh6.M0(i2, null), new bj3(this, (byte) 15), false);
        K.k();
        byte b6 = 16;
        K.b(R.drawable.msg_contacts, kh6.M0(2131751738, null), new bj3(this, b6), false);
        K.b(R.drawable.msg_calls, kh6.M0(2131752570, null), new bj3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, kh6.M0(2131748008, null), new bj3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, kh6.M0(2131745565, null), new bj3(this, (byte) 19), false);
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        if (getMessagesController().n4.x0.f) {
            K.b(R.drawable.ic_gram, kh6.M0(2131742778, null), new bj3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = dy6.d0(njc.t0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i7 = 0;
                while (i7 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i7);
                    i7++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        fj3 fj3Var2 = new fj3(this, tL_attachMenuBot2, launchActivity2, b5);
                        gg3 gg3Var2 = new gg3(this, tL_attachMenuBot2, b4);
                        iwb iwbVar3 = K.d;
                        if (K.e != null) {
                            int i8 = nwb.F8;
                            b = b6;
                            int i9 = nwb.E8;
                            f = f2;
                            c8 c8Var = new c8(0, K.d, K.e, false, false);
                            c8Var.setPadding(bm.M(18.0f), b5, bm.M(18.0f), b5);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = gtb.b(str);
                            }
                            Pattern pattern = dy6.U1;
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
                                tob f3 = vr3.f(tL_attachMenuBotIcon.icon, nwb.c7, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.D0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : nwb.w0(i8, iwbVar3), PorterDuff.Mode.SRC_IN);
                                }
                                ws5 b7 = ws5.b(tL_attachMenuBotIcon.icon);
                                i4 = i8;
                                gg3Var = gg3Var2;
                                iwbVar = iwbVar3;
                                fj3Var = fj3Var2;
                                c8Var.l(charSequence, b7, "24_24", f3, tL_attachMenuBot2);
                                lf0 lf0Var = c8Var.h;
                                if (lf0Var != null) {
                                    lf0Var.setLayoutParams(k1f.e(24, 24, (kh6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                i3 = size;
                                fj3Var = fj3Var2;
                                gg3Var = gg3Var2;
                                iwbVar = iwbVar3;
                                i4 = i8;
                                c8Var.k(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.C0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.D0 == null) {
                                c8Var.c(i9, i4);
                                Integer num4 = K.D0;
                                c8Var.setIconColorImage(num4 == null ? num4.intValue() : nwb.w0(i4, iwbVar));
                                num = K.E0;
                                if (num == null) {
                                    c8Var.setSelectorColor(num.intValue());
                                } else {
                                    c8Var.i(0.12f, i9);
                                }
                                b2 = 1;
                                c8Var.setOnClickListener(new ix5(K, fj3Var, b2));
                                c8Var.setOnLongClickListener(new v0(K, gg3Var, (byte) 4));
                                i5 = K.j0;
                                if (i5 <= 0) {
                                    c8Var.setMinimumWidth(bm.M(i5));
                                    K.r(c8Var, k1f.o(K.j0, -2));
                                } else {
                                    K.r(c8Var, k1f.o(-1, -2));
                                }
                                b4 = b2;
                                b6 = b;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                size = i3;
                                f2 = f;
                                b5 = 0;
                            } else {
                                intValue = nwb.w0(i9, iwbVar);
                            }
                            Integer num5 = K.D0;
                            c8Var.d(intValue, num5 != null ? num5.intValue() : nwb.w0(i4, iwbVar));
                            Integer num42 = K.D0;
                            c8Var.setIconColorImage(num42 == null ? num42.intValue() : nwb.w0(i4, iwbVar));
                            num = K.E0;
                            if (num == null) {
                            }
                            b2 = 1;
                            c8Var.setOnClickListener(new ix5(K, fj3Var, b2));
                            c8Var.setOnLongClickListener(new v0(K, gg3Var, (byte) 4));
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
            K.b(R.drawable.msg_settings_old, kh6.M0(2131745159, null), new bj3(this, (byte) 10), false);
        }
        c8 c8Var2 = this.p0;
        if (c8Var2 != null) {
            lxb.X(c8Var2.b, nwb.Pi, getResourceProvider());
            this.p0.setOnClickListener(new tg3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().n3 && !bna.u1.isEmpty())) {
                K.k();
                K.c(this.p0);
            }
        }
        K.c0();
        K.a0(-bm.M(f4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        wz5 wz5Var = this.M0;
        if (wz5Var != null) {
            wz5Var.v();
        }
    }

    public final void g3(String str) {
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
            lxb.s(this.i1, nwb.y8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.i1;
            int i = nwb.z8;
            lxb.R(imageView2, nwb.f0(getThemedColor(i), 1, -1), null, lxb.M(i), getResourceProvider());
            this.i1.setOnClickListener(new gj3(this, b));
            u.addView(this.i1, k1f.r(54, 54, 16));
            arrayList.add(this.i1);
        }
        NumberTextView numberTextView = new NumberTextView(u.getContext());
        this.j1 = numberTextView;
        numberTextView.setTextSize(18);
        this.j1.setTypeface(bm.o());
        this.j1.setTextColor(getThemedColor(nwb.y8));
        u.addView(this.j1, k1f.m(1.0f, 0, -1, this.X ? 18 : 72, 0, 0));
        this.j1.setOnTouchListener(new m12((byte) 5));
        this.m1 = u.g(100, R.drawable.msg_pin, bm.M(48.0f));
        this.n1 = u.g(dv7.o1, R.drawable.msg_mute, bm.M(48.0f));
        this.o1 = u.g(dv7.r1, R.drawable.msg_archive, bm.M(48.0f));
        this.l1 = u.h(dv7.m1, R.drawable.msg_delete, bm.M(48.0f), kh6.M0(2131751556, null));
        t7 h = u.h(0, R.drawable.ic_ab_other, bm.M(48.0f), kh6.M0(2131754834, null));
        u.addView(new View(getParentActivity()), k1f.o(5, -1));
        this.s1 = h.e(dv7.p1, R.drawable.msg_archive, kh6.M0(2131754157, null));
        this.p1 = h.e(dv7.s1, R.drawable.msg_pin, kh6.M0(2131751411, null));
        this.q1 = h.e(dv7.t1, R.drawable.msg_addfolder, kh6.M0(2131750770, null));
        this.r1 = h.e(dv7.u1, R.drawable.msg_removefolder, kh6.M0(2131750668, null));
        this.u1 = h.e(101, R.drawable.msg_markread, kh6.M0(2131748416, null));
        this.t1 = h.e(dv7.n1, R.drawable.msg_clear, kh6.M0(2131752047, null));
        this.v1 = h.e(dv7.q1, R.drawable.msg_block, kh6.M0(2131753677, null));
        this.n1.setOnLongClickListener(new kj3(this, b2));
        arrayList.add(this.m1);
        arrayList.add(this.o1);
        arrayList.add(this.n1);
        arrayList.add(this.l1);
        arrayList.add(h);
        p5(false);
    }

    public final /* synthetic */ void g4() {
        presentFragment(new PrivacySettingsActivity());
        bm.i3(this.parentLayout, "newChatsRow");
    }

    public final void g5() {
        if (this.Y3 == null) {
            for (String str : getMessagesController().x3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = kh6.M0(2131749057, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = bm.V2(kh6.M0(2131749058, null));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    alertDialog$Builder.j(kh6.M0(2131749288, null), new hj3(this, (byte) 5));
                    showDialog(deVar, new dj3(this, (byte) 1));
                    this.Y3 = str;
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eq5 getBackButtonState() {
        return (F3() || this.H3.f) ? eq5.a : eq5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d4, 1.0f);
            this.g4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? dv7.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.d4, 1.0f);
        this.g4 = ofFloat2;
        ofFloat2.addUpdateListener(new ej3(this, (byte) 1));
        this.g4.setInterpolator(t63.g);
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
            arrayList.add(new nxb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.t8));
        }
        int i2 = this.Y2;
        il3 il3Var = this.D0;
        if (i2 == 0) {
            if (il3Var != null) {
                arrayList.add(new nxb(il3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
            }
            arrayList.add(new nxb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{nwb.s1}, (mxb) null, !this.X ? nwb.A8 : nwb.Vl));
            arrayList.add(new nxb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.C8));
            arrayList.add(new nxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.D8));
        } else {
            if (il3Var != null) {
                arrayList.add(new nxb(il3Var.b0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
            }
            arrayList.add(new nxb(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{nwb.s1}, (mxb) null, !this.X ? nwb.P8 : nwb.Vl));
            arrayList.add(new nxb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Q8));
            arrayList.add(new nxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.R8));
        }
        arrayList.add(new nxb(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.x8));
        NumberTextView numberTextView = this.j1;
        int i3 = nwb.y8;
        arrayList.add(new nxb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i3));
        if (this.A0 != null) {
            a aVar = this.actionBar;
            if (aVar == null || !aVar.C()) {
                arrayList.add(new nxb(this.A0, 0, new Class[]{rj4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (mxb) null, nwb.K8));
                arrayList.add(new nxb(this.A0.getTabsContainer(), 262148, new Class[]{pj4.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.I8));
                arrayList.add(new nxb(this.A0.getTabsContainer(), 262148, new Class[]{pj4.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.J8));
                arrayList.add(new nxb(this.A0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.L8));
            } else {
                arrayList.add(new nxb(this.A0, 0, new Class[]{rj4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (mxb) null, nwb.vi));
                arrayList.add(new nxb(this.A0.getTabsContainer(), 262148, new Class[]{pj4.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ui));
                arrayList.add(new nxb(this.A0.getTabsContainer(), 262148, new Class[]{pj4.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ti));
            }
        }
        byte b = 6;
        arrayList.addAll(o8f.a(new c20(this, b), nwb.w8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                il3 il3Var2 = this.D0;
                if (il3Var2 != null) {
                    view = il3Var2.b0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new nxb(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.i6));
                        arrayList.add(new nxb(view2, 0, new Class[]{pg6.class}, new String[]{"progressBar"}, (Drawable[]) null, (mxb) null, nwb.h6));
                        int i5 = bb5.h;
                        arrayList.add(new nxb(view2, 4, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.o6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                am3[] am3VarArr = this.f0;
                if (am3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < am3VarArr.length ? am3VarArr[i4].a : null;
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
                am3[] am3VarArr2 = this.f0;
                if (i6 >= am3VarArr2.length) {
                    break;
                }
                if (this.Y2 == 0) {
                    xl3 xl3Var = am3VarArr2[i6].a;
                    int i7 = nwb.d6;
                    arrayList.add(new nxb(xl3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i7));
                    i = i7;
                } else {
                    xl3 xl3Var2 = am3VarArr2[i6].a;
                    int i8 = nwb.d6;
                    arrayList.add(new nxb(xl3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i8));
                    i = i8;
                }
                boolean z = bna.a;
                int i9 = nwb.q6;
                arrayList.add(new nxb(this.f0[i6].a, 0, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, i9));
                arrayList.add(new nxb(this.f0[i6].a, 0, new Class[]{gtb.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, i9));
                arrayList.add(new nxb(this.f0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h6));
                this.f0[i6].d.getClass();
                arrayList.add(new nxb((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.z0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new nxb(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.uj));
            i10++;
        }
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.i5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.j5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.k5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.m5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.n5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.o5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.q7));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.p5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.q5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.r5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.s5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.J5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.p7));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.t5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.u5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.v5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.w5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.x5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.y5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.z5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.D5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.E5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.H5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.I5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.A5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.B5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.C5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.F5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.K5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.M5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.N5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.O5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.P5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Q5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.R5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.S5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.U5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.V5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.xj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.yj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Cj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Dj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ej));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Fj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Gj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Hj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ij));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Jj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Kj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Lj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Mj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ih));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Jh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Kh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Lh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Mh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Nh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Oh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ph));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Qh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Rh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Sh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Th));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Uh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Xh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Yh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Zh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Vh));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Wh));
        dl4 dl4Var = this.c0;
        if (dl4Var != null) {
            arrayList.addAll(dl4Var.getThemeDescriptions());
            this.c0.updateColors();
        }
        zs3 zs3Var = this.i0;
        if (zs3Var != null) {
            zs3Var.updateColors();
            this.i0.invalidate();
        }
        il3 il3Var3 = this.D0;
        if (il3Var3 != null) {
            x4a x4aVar = il3Var3.c0;
            SparseArray sparseArray = il3Var3.h;
            t3a t3aVar = il3Var3.b0;
            for (int i11 = 0; i11 < t3aVar.getChildCount(); i11++) {
                View childAt = t3aVar.getChildAt(i11);
                if ((childAt instanceof m39) || (childAt instanceof yh3) || (childAt instanceof kk5)) {
                    arrayList.add(new nxb(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
                }
            }
            for (int i12 = 0; i12 < il3Var3.getChildCount(); i12++) {
                if (il3Var3.getChildAt(i12) instanceof kk4) {
                    arrayList.addAll(((kk4) il3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof kk4) {
                    arrayList.addAll(((kk4) view3).getThemeDescriptions());
                }
            }
            kk4 kk4Var = il3Var3.P0;
            if (kk4Var != null) {
                arrayList.addAll(kk4Var.getThemeDescriptions());
            }
            arrayList.add(new nxb(x4aVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G6));
            arrayList.add(new nxb(x4aVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.y6));
            arrayList.addAll(o8f.a(new c20(il3Var3, (byte) 17), nwb.y8));
        }
        an3 an3Var = this.O1;
        byte b2 = 18;
        if (an3Var != null) {
            arrayList.addAll(o8f.a(new c20(new ed3(an3Var, b), b2), nwb.d6, nwb.G6, nwb.y6));
        }
        nhc nhcVar = this.P1;
        if (nhcVar != null) {
            arrayList.addAll(o8f.a(new c20(new ed3(nhcVar, (byte) 7), b2), nwb.d6, nwb.G6, nwb.y6, nwb.I6, nwb.q7));
        }
        n9 n9Var = this.N1;
        if (n9Var != null) {
            arrayList.addAll(o8f.a(new c20(new ed3(n9Var, (byte) 8), b2), nwb.d6, nwb.G6, nwb.y6, nwb.I6, nwb.q7));
        }
        return arrayList;
    }

    public final void h3() {
        il3 il3Var = this.D0;
        if ((il3Var != null && il3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        il3 il3Var2 = new il3(this, getParentActivity(), this, this.p2 != null ? 2 : !this.n2 ? 1 : 0, this.T0, this.Y2, this.a3, new xu9((Object) this, (byte) 26));
        this.D0 = il3Var2;
        this.glassEngine.c(il3Var2);
        ((ul3) this.fragmentView).addView(this.D0, this.C0);
        il3 il3Var3 = this.D0;
        il3Var3.e0.V = new kl3(this);
        il3Var3.l0.setOnItemClickListener(new hj3(this, b3));
        this.D0.q0.setOnItemClickListener(new hj3(this, b));
        this.D0.x0.setOnItemClickListener(new ij3(this, b3));
        this.D0.q0.setOnItemLongClickListener(new hj3(this, b2));
        this.D0.b0.setOnItemClickListener(new hj3(this, (byte) 3));
        this.D0.b0.setOnItemLongClickListener(new dk3(this));
        this.D0.setFilteredSearchViewDelegate(new hj3(this, (byte) 4));
        this.D0.setAlpha(0.0f);
        this.D0.setScaleX(1.05f);
        this.D0.setScaleY(1.05f);
        this.D0.setVisibility(8);
        this.D0.setBlurredBackgroundDrawableFactory(this.w4);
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
        ArrayList n3;
        int i;
        TLRPC.EncryptedChat a1;
        ValueAnimator valueAnimator;
        int i2;
        am3[] am3VarArr;
        float max;
        pl3 pl3Var;
        oe0 oe0Var;
        z2(j, view);
        boolean C = this.actionBar.C();
        ArrayList arrayList = this.K2;
        boolean z = true;
        char c = 1;
        if (!C) {
            if (this.s3) {
                g3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof a87)) {
                    this.actionBar.setBackButtonDrawable(new oe0(false));
                }
            } else {
                g3(null);
            }
            bm.w1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(nwb.d6));
            this.actionBar.V(null, null);
            int i3 = this.f0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.C() && !this.actionBar.E(null))) {
                n3 = getMessagesController().W0(this.Y2);
            } else if (K3(this.f0[0])) {
                di7 r3 = r3(this.f0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && r3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (gi3.B(j2) && (a1 = getMessagesController().a1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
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
                            am3[] am3VarArr2 = this.f0;
                            if (i5 >= am3VarArr2.length) {
                                break;
                            }
                            am3VarArr2[i5].d.I = true;
                            i5++;
                        }
                    }
                    int i6 = xi7.w5;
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
                    am3VarArr = this.f0;
                    if (i2 < am3VarArr.length) {
                        break;
                    }
                    am3 am3Var = am3VarArr[i2];
                    if (am3Var != null) {
                        am3Var.a.N0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, bm.M((!this.L ? 81 : 0) + 48) + this.O);
                if (max != 0.0f) {
                    this.Q = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.x3.addUpdateListener(new pj3(this, max, (byte) 0));
                this.x3.addListener(new cl3(this, max, c == true ? 1 : 0));
                this.x3.setInterpolator(t63.f);
                this.x3.setDuration(200L);
                this.x3.start();
                pl3Var = this.A0;
                if (pl3Var != null) {
                    pl3Var.c(nwb.vi, nwb.ui, nwb.ti, nwb.wi, nwb.w8);
                }
                oe0Var = this.g1;
                if (oe0Var != null) {
                    oe0Var.c(true, 1.0f);
                }
                z = false;
            } else {
                n3 = n3(this.currentAccount, this.f0[0].s, this.Y2, this.U1);
            }
            int size2 = n3.size();
            i = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) n3.get(i8);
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
                am3VarArr = this.f0;
                if (i2 < am3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, bm.M((!this.L ? 81 : 0) + 48) + this.O);
            if (max != 0.0f) {
            }
            this.x3.addUpdateListener(new pj3(this, max, (byte) 0));
            this.x3.addListener(new cl3(this, max, c == true ? 1 : 0));
            this.x3.setInterpolator(t63.f);
            this.x3.setDuration(200L);
            this.x3.start();
            pl3Var = this.A0;
            if (pl3Var != null) {
            }
            oe0Var = this.g1;
            if (oe0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            z3(true);
            return;
        }
        p5(false);
        this.j1.a(arrayList.size(), z);
    }

    public final void i3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.z0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new dl3(this, parentActivity);
            FrameLayout.LayoutParams d = k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.m4 + this.o4 + d.bottomMargin;
            ul3 ul3Var = (ul3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.y0 + 1;
            this.y0 = i2;
            ul3Var.addView(undoView, i2, d);
        }
    }

    public final void i4() {
        PasskeysActivity.f0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void i5(long j, View view) {
        int i = -this.N3;
        this.N3 = i;
        bm.D3(i, view, null);
        gy0.E.a();
        String r = j >= 0 ? bkc.r(xi7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
        (getMessagesController().N3() ? m41.b0(this).Q(R.raw.star_premium_2, 36, bm.V2(kh6.a0(null, null, 2131743348, r))) : m41.b0(this).K(R.raw.star_premium_2, bm.V2(kh6.a0(null, null, 2131743348, r)), kh6.M0(2131743347, null), new lj3(this, (byte) 3))).j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        tk3 tk3Var;
        return (this.l2 || (tk3Var = this.H3) == null || tk3Var.getFragment() == null) ? vo2.h(getThemedColor(nwb.d6)) > 0.699999988079071d : this.H3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // bp6
    public final v45 j() {
        return this.s4;
    }

    public final void j3(final long j, final long j2, boolean z, final f8c f8cVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (J2(j)) {
            int i = this.T0;
            if (i == 11 || i == 12 || i == 13) {
                if (gi3.D(j)) {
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
                    if (!we2.N(M03) || !we2.w(1, M03)) {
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
                de deVar = new de(3, null, getParentActivity());
                TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
                tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new yj3(this, deVar, user, chat, j, tL_messages_checkHistoryImportPeer));
                try {
                    deVar.r(300L);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (!z || ((this.h2 == null || this.i2 == null) && this.j2 == null)) {
                byte b = 0;
                if (i != 15) {
                    if (this.E2 == null) {
                        finishFragment();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ll7.a(j, j2));
                    if (this.E2.r(this, arrayList, null, false, this.L2, this.M2, this.N2, f8cVar) && this.k2) {
                        this.E2 = null;
                        return;
                    }
                    return;
                }
                Runnable tg2Var = new tg2((Object) this, j, (Object) new v40((Object) this, j, j2, (Object) f8cVar, (byte) 2), (byte) 21);
                if (j < 0) {
                    m5(getMessagesController().M0(Long.valueOf(-j)), tg2Var, null);
                    return;
                }
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.I));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = kh6.a0(null, null, 2131754059, bkc.k(X12, true), bkc.k(X13, true));
                de deVar2 = alertDialog$Builder.a;
                deVar2.S = a0;
                deVar2.U = TextUtils.concat(bm.V2(kh6.a0(null, null, 2131754060, bkc.k(X12, true), bkc.k(X13, true))));
                alertDialog$Builder.j(kh6.a0("Send", null, 2131745304, new Object[0]), new nv2(tg2Var, (byte) 23));
                alertDialog$Builder.g(kh6.a0("Cancel", null, 2131752563, new Object[0]), new zma(b));
                showDialog(deVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (gi3.B(j)) {
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (X14 == null) {
                        return;
                    }
                    M0 = kh6.M0(2131745260, null);
                    b0 = kh6.b0(this.h2, bkc.r(X14));
                    M02 = kh6.M0(2131745304, null);
                } else if (!gi3.D(j)) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                    if (M04 == null) {
                        return;
                    }
                    String str = M04.title;
                    if (j2 != 0 && (f = getMessagesController().j4.f(M04.id, j2)) != null) {
                        str = ((Object) str) + " " + f.title;
                    }
                    if (this.j2 != null) {
                        M0 = kh6.M0(2131754359, null);
                        b0 = kh6.b0(this.j2, str);
                        M02 = kh6.M0(2131754479, null);
                    } else {
                        M0 = kh6.M0(2131745260, null);
                        b0 = kh6.b0(this.i2, str);
                        M02 = kh6.M0(2131745304, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = kh6.M0(2131745260, null);
                    b0 = kh6.b0(this.i2, kh6.M0(2131745565, null));
                    M02 = kh6.M0(2131745304, null);
                } else {
                    TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                    if (X15 == null || this.h2 == null) {
                        return;
                    }
                    M0 = kh6.M0(2131745260, null);
                    b0 = kh6.b0(this.h2, bkc.r(X15));
                    M02 = kh6.M0(2131745304, null);
                }
                de deVar3 = alertDialog$Builder2.a;
                deVar3.S = M0;
                deVar3.U = bm.V2(b0);
                alertDialog$Builder2.j(M02, new vd() { // from class: zj3
                    @Override // vd
                    public final void m(de deVar4, int i2) {
                        bm3.this.j3(j, j2, false, f8cVar);
                    }
                });
                alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                if (showDialog(deVar3) == null) {
                    deVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void j4() {
        xi7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
        q5();
    }

    public final void j5(boolean z) {
        if (this.f0 == null || this.O3 == z) {
            return;
        }
        this.O3 = z;
        int i = 0;
        while (true) {
            am3[] am3VarArr = this.f0;
            if (i >= am3VarArr.length) {
                return;
            }
            if (z) {
                am3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.f0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.f0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void k3(Canvas canvas, int i) {
        jq5 jq5Var;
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
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (jq5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) jq5Var).n(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void k4() {
        xi7.s1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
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
        il3 il3Var;
        boolean z6;
        lrc lrcVar;
        TLRPC.Chat chat;
        tk3 tk3Var;
        il3 il3Var2;
        il3 il3Var3;
        float f;
        qk3 qk3Var;
        il3 il3Var4;
        boolean z7 = z3;
        this.b.a(z, z7);
        byte b = 0;
        if (z) {
            h3();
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
                    il3Var = this.D0;
                    if (il3Var != null) {
                        il3Var.R0 = z5;
                    }
                    z6 = z5 || this.L;
                    this.u3 = z6;
                    if (z6) {
                        this.v3 = true;
                    }
                    lrcVar = this.b0;
                    if (lrcVar != null && il3Var != null && !z5 && this.a3 == 0) {
                        lrc k = il3Var.k(-2, false);
                        this.b0 = k;
                        this.a0.addView(k, 0, k1f.e(-1, -1, dv7.D1));
                    } else if (this.a0 != null && z5 && this.a3 == 0) {
                        bm.E2(lrcVar);
                        this.b0 = null;
                    }
                    if (this.D0 != null) {
                        b3(false);
                        this.D0.setKeyboardHeight(((ul3) this.fragmentView).getKeyboardHeight());
                        il3 il3Var5 = this.D0;
                        il3Var5.D0.clear();
                        il3Var5.L();
                    }
                    chat = this.b3;
                    if (chat == null) {
                        bl4 bl4Var = new bl4(R.drawable.search_users_filled, 4, gi3.t(chat));
                        bl4Var.f = this.b3;
                        A2(bl4Var);
                    } else if (this.Y2 != 0 && ((tk3Var = this.H3) == null || !tk3Var.c())) {
                        A2(new bl4(R.drawable.chats_archive, 2131754135, null, 7));
                    }
                }
            }
            z5 = false;
            il3Var = this.D0;
            if (il3Var != null) {
            }
            if (z5) {
            }
            this.u3 = z6;
            if (z6) {
            }
            lrcVar = this.b0;
            if (lrcVar != null) {
            }
            if (this.a0 != null) {
                bm.E2(lrcVar);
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
        if (z7 && (il3Var4 = this.D0) != null && il3Var4.e0.M()) {
            bm.j3(getParentActivity(), this.classGuid);
        } else {
            bm.Y2(getParentActivity(), this.classGuid);
        }
        if (!z && (qk3Var = this.F0) != null && this.H0) {
            qk3Var.setVisibility(0);
        }
        Object[] objArr = bna.o() == 0 || !be6.e(32768);
        if (z7) {
            if (z) {
                il3 il3Var6 = this.D0;
                if (il3Var6 != null) {
                    il3Var6.setVisibility(0);
                    il3 il3Var7 = this.D0;
                    il3Var7.setPosition(0);
                    if (il3Var7.e0.b() > 0) {
                        il3Var7.f0.g1(0, 0);
                    }
                    ra6 ra6Var = il3Var7.k0;
                    if (ra6Var != null) {
                        ra6Var.g1(0, 0);
                    }
                    ra6 ra6Var2 = il3Var7.p0;
                    if (ra6Var2 != null) {
                        ra6Var2.g1(0, 0);
                    }
                    ra6 ra6Var3 = il3Var7.w0;
                    if (ra6Var3 != null) {
                        ra6Var3.g1(0, 0);
                    }
                    il3Var7.h.clear();
                }
                t5(true, null, null, false, false);
                lrc lrcVar2 = this.b0;
                if (lrcVar2 != null) {
                    lrcVar2.b(false, false);
                }
            } else {
                this.f0[0].a.setVisibility(0);
                this.f0[0].setVisibility(0);
            }
            U4(true, true);
            this.f0[0].a.setVerticalScrollBarEnabled(false);
            il3 il3Var8 = this.D0;
            if (il3Var8 != null) {
                lxb.h(nwb.d6, getResourceProvider(), il3Var8);
            }
            this.y1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            am3 am3Var = this.f0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(am3Var, (Property<am3, Float>) property, z ? 0.0f : 1.0f));
            am3[] am3VarArr = this.f0;
            if (objArr == true) {
                am3VarArr[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(am3VarArr[0], (Property<am3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.f0[0], (Property<am3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            tk3 tk3Var2 = this.H3;
            if (tk3Var2 != null) {
                tk3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.H3, (Property<tk3, Float>) property, z ? 0.0f : 1.0f));
            }
            il3 il3Var9 = this.D0;
            if (il3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(il3Var9, (Property<il3, Float>) property, z ? 1.0f : 0.0f));
                if (this.L) {
                    float M = bm.M(81.0f) + this.O + bm.M(48.0f);
                    il3 il3Var10 = this.D0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(il3Var10, this.J3, f, M));
                }
                il3 il3Var11 = this.D0;
                if (objArr == true) {
                    il3Var11.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(il3Var11, (Property<il3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.D0, (Property<il3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.h0 != null) {
                w5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new ej3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.y1.playTogether(arrayList2);
            this.y1.setDuration(z ? 200L : 180L);
            this.y1.setInterpolator(t63.g);
            if (!z) {
                this.y1.setStartDelay(20L);
            }
            this.y1.addListener(new zk3(this, z, b));
            this.r3.d();
            this.y1.start();
        } else {
            U4(false, true);
            am3[] am3VarArr2 = this.f0;
            if (z) {
                am3VarArr2[0].a.h1();
            } else {
                xl3 xl3Var = am3VarArr2[0].a;
                if (xl3Var.h1) {
                    xl3Var.h1 = false;
                    xl3Var.P0(false);
                }
            }
            this.f0[0].setAlpha(z ? 0.0f : 1.0f);
            am3[] am3VarArr3 = this.f0;
            if (objArr == true) {
                am3VarArr3[0].setScaleX(1.0f);
                this.f0[0].setScaleY(1.0f);
            } else {
                am3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.f0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            il3 il3Var12 = this.D0;
            if (il3Var12 != null) {
                il3Var12.setAlpha(z ? 1.0f : 0.0f);
                il3 il3Var13 = this.D0;
                if (objArr == true) {
                    il3Var13.setScaleX(1.0f);
                    this.D0.setScaleY(1.0f);
                } else {
                    il3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.D0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.D0.setVisibility(z ? 0 : 8);
            }
            ol3 ol3Var = this.Y;
            if (ol3Var != null) {
                ol3Var.setTranslationY(t3() + (z ? -bm.M(36.0f) : 0));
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
        if (i2 >= 0 && (il3Var3 = this.D0) != null) {
            il3Var3.setPosition(il3Var3.N(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (il3Var2 = this.D0) != null) {
            il3Var2.setPosition((il3Var2.t0 ? 1 : 0) + 5);
            A5(true);
        }
        a3();
        q5();
    }

    public final void l3(long j, boolean z) {
        if (this.f0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            am3[] am3VarArr = this.f0;
            if (i >= am3VarArr.length) {
                return;
            }
            int childCount = am3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.f0[i].a.getChildAt(i2);
                    if (childAt instanceof yh3) {
                        yh3 yh3Var = (yh3) childAt;
                        if (yh3Var.getDialogId() == j) {
                            yh3Var.c0(z, true);
                            break;
                        }
                    }
                    i2++;
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void l4(TLRPC.TL_pendingSuggestion tL_pendingSuggestion) {
        xi7.s1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        q5();
    }

    public final void l5() {
        int i;
        int i2;
        if (this.N0 != null || bna.w) {
            return;
        }
        if (!this.L || this.F0.g()) {
            c9a[] c9aVarArr = new c9a[1];
            TLRPC.User f = njc.h(njc.t0).f();
            qua titleTextView = this.actionBar.getTitleTextView();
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
            uk3 uk3Var = new uk3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), c9aVarArr);
            if (f != null && gi3.g(f.emoji_status) > 0) {
                uk3Var.setExpireDateHint(gi3.g(f.emoji_status));
            }
            Long l = this.D3;
            if (l != null) {
                uk3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.F3.f[0];
                uk3Var.setSelected(drawable2 instanceof qm ? Long.valueOf(((qm) drawable2).h()) : null);
            }
            uk3Var.setSaveState(1);
            uk3Var.y(this.F3, titleTextView);
            vk3 vk3Var = new vk3(this, uk3Var);
            this.N0 = vk3Var;
            c9aVarArr[0] = vk3Var;
            vk3Var.showAsDropDown(this.actionBar, bm.M(16.0f), i2, 48);
            c9aVarArr[0].a();
        }
    }

    public final /* synthetic */ void m4() {
        xi7.s1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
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
    /* JADX WARN: Type inference failed for: r13v0, types: [bm3, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        boolean V = we2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = kh6.a0(null, null, 2131754059, chat.title, bkc.k(X1, true));
        de deVar = alertDialog$Builder.a;
        deVar.S = a02;
        SpannableStringBuilder V2 = bm.V2(kh6.a0(null, null, 2131754060, chat.title, bkc.k(X1, true)));
        Boolean bool = this.H.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().z2(chat, X1)) {
            charSequence = r10;
        }
        if (this.H.bot_admin_rights == null) {
            a0 = kh6.a0(null, null, 2131754062, bkc.k(X1, true), chat.title);
        } else {
            String k = bkc.k(X1, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.H.bot_admin_rights;
            int i = ek9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                j07.q(1, V ? kh6.M0(2131751282, null) : kh6.M0(2131751281, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                j07.q(1, kh6.M0(2131751270, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                j07.q(1, kh6.M0(2131751277, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                j07.q(1, kh6.M0(V ? 2131751279 : 2131751274, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                j07.q(1, kh6.M0(2131751286, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                j07.q(1, kh6.M0(2131751288, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                j07.q(1, kh6.M0(2131751271, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                j07.q(1, kh6.M0(2131751289, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                j07.q(1, kh6.M0(2131751261, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                j07.q(1, kh6.M0(2131744491, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                j07.q(1, kh6.M0(2131748427, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((fk9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((fk9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = kh6.a0(null, null, 2131754061, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", bm.V2(a0));
        deVar.U = TextUtils.concat(V2, charSequence);
        alertDialog$Builder.j(kh6.a0("Send", null, 2131745304, new Object[0]), new oe(runnable, (byte) 7));
        alertDialog$Builder.g(kh6.a0("Cancel", null, 2131752563, new Object[0]), new oe(runnable2, (byte) 8));
        showDialog(deVar);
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
        xi7 s1 = xi7.s1(k5.a(i).a);
        wn6 wn6Var = s1.T;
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
                arrayList8.add(new wl3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.x2) {
                arrayList8.add(new wl3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.A2 && we2.U(i, -dialog.id)) || (this.x2 && (we2.m0(i, -dialog.id) || !we2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new wl3(2));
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
            di7 di7Var = s1.N[i2 != 7 ? 1 : 0];
            return di7Var == null ? s1.W0(i3) : this.T0 == 3 ? di7Var.l : di7Var.k;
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
                    if (user != null && !wn6Var.d(user.id) && A4(user)) {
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
                        if (chat != null && !wn6Var.d(-chat.id) && z4(chat, X1)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (we2.T(chat)) {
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
                if (X12 != null && !bkc.z(X12)) {
                    if (!r9) {
                        if (X12.bot) {
                            if (this.C2) {
                                if (bkc.D(X12)) {
                                }
                            }
                        } else if (this.B2) {
                            if (bkc.D(X12)) {
                            }
                        }
                        this.Z3.add(dialog4);
                    } else if (!bkc.C(X12.id) && !xi7.K2(X12)) {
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
                if (M0 != null && !we2.V(M0)) {
                    if (r9) {
                        if (we2.n0(M0)) {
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
                if (M02 != null && !we2.V(M02)) {
                    if (r9) {
                        if (we2.n0(M02)) {
                            this.Z3.add(dialog6);
                        }
                    } else if (s1.x(dialog6)) {
                        if (this.z2) {
                            if (!we2.n0(M02)) {
                                this.Z3.add(dialog6);
                            }
                        }
                        if (this.y2 && we2.n0(M02)) {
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
        xi7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.Z3;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.v4);
        }
        return this.Z3;
    }

    public final void n4(wk0 wk0Var) {
        ArrayList arrayList = wk0Var.c;
        if (arrayList.size() != 1) {
            d25.a1(false, wk0Var);
            return;
        }
        a35 a35Var = new a35(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        a35Var.V0(true);
        showDialog(a35Var);
    }

    public final void n5(boolean z) {
        am3[] am3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            am3VarArr = this.f0;
            if (i2 >= am3VarArr.length) {
                break;
            }
            am3VarArr[i2].a.G0();
            i2++;
        }
        char c = (!z || am3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = am3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().T0().size()) {
            return;
        }
        di7 di7Var = (di7) getMessagesController().T0().get(this.f0[c].h);
        boolean d = di7Var.d();
        am3[] am3VarArr2 = this.f0;
        if (d) {
            am3 am3Var = am3VarArr2[c];
            am3Var.s = this.T0;
            xl3 xl3Var = am3Var.a;
            int i4 = xl3.D3;
            xl3Var.K1();
        } else {
            if (am3VarArr2[c ^ 1].s == 7) {
                am3VarArr2[c].s = 8;
            } else {
                am3VarArr2[c].s = 7;
            }
            am3VarArr2[c].a.setScrollEnabled(true);
            xi7 messagesController = getMessagesController();
            char c2 = this.f0[c].s == 8 ? (char) 1 : (char) 0;
            di7[] di7VarArr = messagesController.N;
            di7 di7Var2 = di7VarArr[c2];
            if (di7Var2 != di7Var) {
                di7VarArr[c2] = di7Var;
                int i5 = c2 ^ 1;
                if (di7VarArr[i5] == di7Var) {
                    di7VarArr[i5] = null;
                }
                if (di7VarArr[c2] != null) {
                    messagesController.i5(null);
                } else if (di7Var2 != null) {
                    di7Var2.k.clear();
                    di7Var2.l.clear();
                }
            }
        }
        am3[] am3VarArr3 = this.f0;
        if (am3VarArr3.length > 1) {
            am3VarArr3[1].F = di7Var.p;
        }
        am3 am3Var2 = am3VarArr3[c];
        gk3 gk3Var = am3Var2.d;
        gk3Var.h = am3Var2.s;
        gk3Var.f();
        am3 am3Var3 = this.f0[c];
        ck3 ck3Var = am3Var3.c;
        if (am3Var3.s == 0 && x3() && this.f0[c].w == 2) {
            i = 1;
        }
        ck3Var.g1(i, (int) this.O);
        L2(this.f0[c]);
    }

    public final float o3(boolean z) {
        return (z ? 1.0f - this.b.e : 1.0f) * (1.0f - s3()) * this.r.e;
    }

    public final void o4() {
        yk0 a = yk0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        wk0 wk0Var = a.c;
        if (wk0Var != null && !set.contains(wk0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = xi7.s1(i).a4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            dv7.f(i).k(dv7.l5, new Object[0]);
        }
        xi7.s1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        q5();
        e41 G = m41.b0(this).G(R.raw.gift, 4, kh6.M0(2131753316, null));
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
        c4a c4aVar = this.a0;
        float measuredHeight = (c4aVar == null || c4aVar.getVisibility() == 8) ? 0.0f : this.a0.getMeasuredHeight();
        float M = this.L ? bm.M(81.0f) : 0.0f;
        boolean z = this.L;
        float f8 = this.O;
        float f9 = this.z1;
        if (z) {
            f = (measuredHeight * f9) + bh4.A(1.0f, f9, M, f8);
            f2 = this.z3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.z3;
        }
        float f10 = f + f2 + this.U;
        ol3 ol3Var = this.Y;
        float M2 = bm.M(4.0f) * ((ol3Var == null || ol3Var.getVisibility() != 0) ? 0.0f : this.Y.getAlpha());
        pl3 pl3Var = this.A0;
        if (pl3Var != null) {
            pl3Var.setTranslationY(f10 - M2);
            f4 = this.A0.getAlpha();
            f5 = (this.A0.getUnreadOnlyBannerHeight() + bm.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        em3 em3Var = this.L1;
        if (em3Var != null) {
            em3Var.setTranslationY(bm.U1(f3 - M2, (-bm.M(3.0f)) - (this.b0 == null ? bm.M(44.0f) : 0), this.b.e));
            f6 = this.L1.getMetadata().c.a;
            f7 = this.L1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        dm3 dm3Var = this.M1;
        if (dm3Var != null) {
            dm3Var.setTranslationY(f10 - M2);
            float X1 = bm.X1(Math.min(f6, f4), bm.M(7.0f), bm.M(50.0f));
            dm3 dm3Var2 = this.M1;
            float min = Math.min(bm.M(40.0f), (f7 + f5) - X1);
            Matrix matrix = dm3Var2.b;
            if (dm3Var2.e != X1 || dm3Var2.f != min) {
                dm3Var2.e = X1;
                dm3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, X1);
                LinearGradient linearGradient = dm3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                dm3Var2.invalidate();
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
            wz5 wz5Var = this.M0;
            if (wz5Var == null) {
                pl3 pl3Var = this.A0;
                if (pl3Var == null || !pl3Var.n) {
                    a aVar = this.actionBar;
                    if (aVar == null || !aVar.C()) {
                        if (!this.b.f) {
                            pl3 pl3Var2 = this.A0;
                            if (pl3Var2 != null && pl3Var2.getVisibility() == 0 && !this.j3) {
                                pl3 pl3Var3 = this.A0;
                                if (!pl3Var3.Q && !this.o3) {
                                    ArrayList arrayList = pl3Var3.h;
                                    if (!arrayList.isEmpty() && pl3Var3.M != ((nj4) arrayList.get(0)).a) {
                                        if (z) {
                                            pl3 pl3Var4 = this.A0;
                                            ArrayList arrayList2 = pl3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                pl3Var4.i((nj4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            jk3 jk3Var = this.D1;
                            if (jk3Var == null || !jk3Var.T0()) {
                                qk3 qk3Var = this.F0;
                                if (qk3Var.P != 0 || qk3Var.T.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                qk3Var.h.C0(0);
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
                        il3 il3Var = this.D0;
                        if (il3Var != null && il3Var.getVisibility() == 0) {
                            this.D0.R(false);
                        }
                        z3(true);
                        return false;
                    }
                } else if (z) {
                    pl3Var.setIsEditing(false);
                    d5(false);
                    return false;
                }
            } else if (z) {
                wz5Var.v();
                this.M0 = null;
                return false;
            }
        } else if (z) {
            this.H3.a();
            il3 il3Var2 = this.D0;
            if (il3Var2 != null) {
                il3Var2.S();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        wb wbVar;
        pl3 pl3Var;
        if (this.X1) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.Z1;
            if (tLObject != null) {
                il3 il3Var = this.D0;
                if (il3Var != null) {
                    il3Var.e0.Q(this.Y1, tLObject);
                }
                this.Z1 = null;
            }
            this.X1 = false;
        }
        if (!this.L && (pl3Var = this.A0) != null && pl3Var.getVisibility() == 0 && this.r.f) {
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
        W2();
        this.s0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        yl5 yl5Var;
        super.onBecomeFullyVisible();
        if (F3()) {
            SharedPreferences e1 = xi7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = n3(this.currentAccount, this.T0, this.Y2, false).isEmpty();
            if (z && isEmpty) {
                xi7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                b5();
            }
        }
        if (this.s0 && !this.t0 && (yl5Var = this.q0) != null && this.R3) {
            this.t0 = true;
            this.s0 = false;
            yl5Var.w();
        }
        bm.g3(new lj3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        wz5 wz5Var = this.M0;
        if (wz5Var != null) {
            wz5Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        de deVar;
        super.onDialogDismiss(dialog);
        if (this.Y2 == 0 && this.a3 == 0 && (deVar = this.V1) != null && dialog == deVar && getParentActivity() != null) {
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
            this.W1 = xi7.f1().getBoolean("askAboutContacts", true);
            bna.t();
        }
        dv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.L3 = new t7d(notificationCenter, this);
        if (this.p2 == null) {
            this.f2 = getConnectionsManager().getConnectionState();
            this.L3.c(dv7.n4);
            if (!this.n2) {
                this.L3.c(dv7.N4);
                this.L3.c(dv7.F4);
                this.L3.b(dv7.S2);
                this.L3.b(dv7.f2);
            }
            t7d t7dVar = this.L3;
            t7dVar.b(dv7.r);
            t7dVar.b(dv7.P2);
            t7dVar.b(dv7.Q2);
            t7dVar.b(dv7.R2);
            t7dVar.b(2);
            t7dVar.b(dv7.a0);
            t7dVar.b(dv7.N);
            t7dVar.b(dv7.J2);
            t7dVar.b(dv7.j0);
            t7dVar.b(dv7.h0);
            t7dVar.b(dv7.I);
            t7dVar.b(dv7.J);
            t7dVar.b(dv7.L);
            t7dVar.b(dv7.R0);
            t7dVar.b(dv7.u0);
            t7dVar.b(dv7.v5);
            t7dVar.b(dv7.U0);
            t7dVar.b(dv7.V1);
            t7dVar.b(dv7.g5);
            t7dVar.b(dv7.L2);
            t7dVar.b(dv7.f0);
            t7dVar.b(dv7.u1);
            t7dVar.b(dv7.d5);
            t7dVar.b(dv7.e5);
            t7dVar.b(dv7.M);
            t7dVar.b(dv7.r5);
            t7dVar.b(dv7.k5);
            this.L3.c(dv7.p0);
        }
        t7d t7dVar2 = this.L3;
        t7dVar2.b(dv7.v);
        t7dVar2.b(dv7.X4);
        t7dVar2.b(dv7.f5);
        t7dVar2.b(dv7.V);
        t7dVar2.b(dv7.Q4);
        t7dVar2.b(dv7.y5);
        t7dVar2.b(dv7.A5);
        t7dVar2.b(dv7.c3);
        t7dVar2.b(dv7.g3);
        t7dVar2.b(dv7.l5);
        t7dVar2.b(dv7.B3);
        t7dVar2.b(dv7.D3);
        t7dVar2.b(dv7.X5);
        t7dVar2.b(dv7.Y5);
        t7dVar2.b(dv7.T3);
        t7dVar2.b(dv7.U3);
        if (this.T0 == 0) {
            this.L3.b(dv7.E5);
            this.L3.b(dv7.R1);
        }
        x4(getAccountInstance());
        reb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new udb(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.Y2);
        if (this.X3 != null && !getMessagesStorage().R) {
            mb3 mb3Var = this.X3;
            if (mb3Var.getParent() != null) {
                ((ViewGroup) mb3Var.getParent()).removeView(mb3Var);
            }
            this.X3 = null;
        }
        if (F3()) {
            reb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().S3) {
            k1a F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.a3 != 0) {
            getMessagesController().e3(0, this.a3, true);
        }
        yk0 a = yk0.a(this.currentAccount);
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
        this.P3.Q();
        super.onFragmentDestroy();
        t7d t7dVar = this.L3;
        if (t7dVar != null) {
            t7dVar.a();
            this.L3 = null;
        }
        jk3 jk3Var = this.D1;
        if (jk3Var != null) {
            jk3Var.f1();
        }
        vma vmaVar = this.I2;
        if (vmaVar != null) {
            vmaVar.j();
        }
        gg3 gg3Var = this.J2;
        if (gg3Var != null) {
            bm.r(gg3Var);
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
            jk3 jk3Var = this.D1;
            int i = 0;
            if (jk3Var == null || !jk3Var.T0()) {
                while (true) {
                    am3[] am3VarArr = this.f0;
                    if (i >= am3VarArr.length) {
                        break;
                    }
                    am3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.n2) {
                    this.actionBar.setTranslationY(f);
                    e41 e41Var = this.q3;
                    if (e41Var != null) {
                        e41Var.l();
                    }
                }
                il3 il3Var = this.D0;
                if (il3Var != null) {
                    il3Var.setTranslationY(this.K0 + this.J0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                am3[] am3VarArr2 = this.f0;
                if (i >= am3VarArr2.length) {
                    break;
                }
                am3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.n2) {
                this.actionBar.setTranslationY(0.0f);
                e41 e41Var2 = this.q3;
                if (e41Var2 != null) {
                    e41Var2.l();
                }
            }
            il3 il3Var2 = this.D0;
            if (il3Var2 != null) {
                il3Var2.setTranslationY(this.J0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bm.r(this.Q3);
        this.P3.Q();
        e41 e41Var = this.T;
        if (e41Var != null) {
            e41Var.b();
            this.T = null;
        }
        tk3 tk3Var = this.H3;
        if (tk3Var != null) {
            tk3Var.r = true;
            al3 al3Var = tk3Var.a;
            if (al3Var != null) {
                al3Var.onPause();
            }
        }
        wz5 wz5Var = this.M0;
        if (wz5Var != null) {
            wz5Var.v();
        }
        jk3 jk3Var = this.D1;
        if (jk3Var != null) {
            jk3Var.h1();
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
            am3[] am3VarArr = this.f0;
            if (i >= am3VarArr.length) {
                return;
            }
            am3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        ic0 ic0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (ic0Var = FilesMigrationService.e) == null) {
                    return;
                }
                ic0Var.y0();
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
                            cx7.n(this.currentAccount).Y();
                            break;
                        } else {
                            mw7.y0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            vs5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            bm.f3(new lj3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = xi7.f1().edit();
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
        bm3 bm3Var;
        am3 am3Var;
        gk3 gk3Var;
        d5a d5aVar;
        wb wbVar;
        super.onResume();
        w4();
        qk3 qk3Var = this.F0;
        if (qk3Var != null) {
            ArrayList arrayList = qk3Var.y;
            reb rebVar = qk3Var.s;
            rebVar.k(rebVar.g);
            rebVar.k(rebVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = rebVar.x(((wi3) arrayList.get(i)).c);
                if (x != null) {
                    rebVar.Z(x);
                }
            }
        }
        tk3 tk3Var = this.H3;
        if (tk3Var != null) {
            tk3Var.r = false;
            al3 al3Var = tk3Var.a;
            if (al3Var != null) {
                al3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).w() && (wbVar = this.L0) != null && wbVar.getVisibility() == 0) {
            this.L0.setVisibility(8);
            this.L0.setBackground(null);
        }
        if (this.f0 != null) {
            int i2 = 0;
            while (true) {
                am3[] am3VarArr = this.f0;
                if (i2 >= am3VarArr.length) {
                    break;
                }
                am3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.S3) {
            this.S3 = false;
            getMessagesController().i5(null);
            if (this.f0 != null) {
                int i3 = 0;
                while (true) {
                    am3[] am3VarArr2 = this.f0;
                    if (i3 >= am3VarArr2.length) {
                        break;
                    }
                    am3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        F5(-1, false);
        jk3 jk3Var = this.D1;
        if (jk3Var != null) {
            jk3Var.i1();
        }
        long j = 0;
        if (!this.n2 && this.Y2 == 0 && this.a3 == 0) {
            getMediaDataController().D(4);
        }
        il3 il3Var = this.D0;
        if (il3Var != null && (d5aVar = il3Var.e0) != null) {
            d5aVar.f();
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
                bm3Var = this;
                cx2 cx2Var = new cx2(bm3Var, z4, z2, z3, parentActivity);
                if (bm3Var.v2 && (z2 || z4)) {
                    j = 4000;
                }
                bm.g3(cx2Var, j);
            } else {
                bm3Var = this;
            }
        } else {
            bm3Var = this;
            if (!bm3Var.n2 && bm3Var.Y2 == 0 && bm3Var.a3 == 0 && vcf.b() && !vcf.a()) {
                if (bm3Var.getParentActivity() == null) {
                    return;
                }
                if (!xi7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bm3Var.getParentActivity());
                    int i5 = nwb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, bm3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, bm3Var.getResourceProvider());
                    String M0 = kh6.M0(2131746964, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    alertDialog$Builder.j(kh6.M0(2131746966, null), new hj3(bm3Var, b));
                    alertDialog$Builder.g(kh6.M0(2131751730, null), new mc3((byte) 17));
                    bm3Var.showDialog(deVar);
                }
            } else if (bm3Var.Y2 == 0 && bm3Var.a3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (bm3Var.getParentActivity() == null) {
                    return;
                }
                if (!xi7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bm3Var.getParentActivity());
                    int i6 = nwb.L5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, bm3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, bm3Var.getResourceProvider());
                    String M02 = kh6.M0(2131746980, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.U = M02;
                    alertDialog$Builder2.j(kh6.M0(2131746966, null), new hj3(bm3Var, b2));
                    alertDialog$Builder2.g(kh6.M0(2131751730, null), new mc3((byte) 18));
                    bm3Var.showDialog(deVar2);
                }
            }
        }
        bm3Var.e5();
        if (bm3Var.f0 != null) {
            int i7 = 0;
            while (true) {
                am3[] am3VarArr3 = bm3Var.f0;
                if (i7 >= am3VarArr3.length) {
                    break;
                }
                am3 am3Var2 = am3VarArr3[i7];
                if (am3Var2.s == 0 && am3Var2.w == 2 && am3Var2.c.K0() == 0 && bm3Var.x3()) {
                    bm3Var.f0[i7].c.g1(1, (int) bm3Var.O);
                }
                am3[] am3VarArr4 = bm3Var.f0;
                if (i7 == 0) {
                    am3VarArr4[i7].d.getClass();
                } else {
                    am3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        bm3Var.g5();
        bm3Var.setBulletinDelegate(new ez(bm3Var, b2));
        if (bm3Var.s3) {
            bm.Y2(bm3Var.getParentActivity(), bm3Var.classGuid);
        }
        bm3Var.G5(0, false);
        bm3Var.w5(false, true);
        bm3Var.E5(false);
        bm3Var.M2();
        bm3Var.W2();
        if (bm3Var.A0 == null || (am3Var = bm3Var.f0[0]) == null || (gk3Var = am3Var.d) == null) {
            return;
        }
        int i8 = gk3Var.h;
        if (i8 == 7 || i8 == 8) {
            di7 di7Var = bm3Var.getMessagesController().N[i8 != 7 ? (char) 1 : (char) 0];
            if (di7Var != null) {
                bm3Var.A0.k(di7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (bna.o() <= 0) {
            boolean z2 = o21.a;
        } else if (this.f4 && this.g4 == null) {
            Z4(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.h1.setColor(getThemedColor(nwb.d6));
            G2();
            r5();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        bm3 bm3Var;
        tk3 tk3Var = this.H3;
        if (tk3Var == null || !tk3Var.c()) {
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
        if (!z && (bm3Var = this.Z2) != null) {
            bm3Var.removeSelfFromStack();
        }
        W2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        tk3 tk3Var = this.H3;
        if (tk3Var == null || !tk3Var.c()) {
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
        W2();
    }

    public final int p3() {
        if (!this.L) {
            return bm.M(48.0f);
        }
        return bm.M(48.0f) + bm.M(81.0f);
    }

    public final void p4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            e41 I = m41.b0(this).I(R.raw.gift, kh6.M0(2131746524, null), kh6.M0(2131746523, null));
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
            lu2.u(null, 2131743467, m41.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = kh6.M0(2131746520, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131746521, null);
            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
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
    public final void p5(boolean z) {
        boolean z2;
        t7 t7Var;
        ?? r5;
        c8 c8Var;
        t7 t7Var2;
        pl3 pl3Var;
        nj4 e;
        pl3 pl3Var2;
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
                if (!gi3.D(j2) || j2 == j || j2 == 489000 || xi7.K2(getMessagesController().X1(Long.valueOf(j2)))) {
                    i7++;
                } else if (j07.v("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.U2++;
                }
                if (gi3.x(dialog)) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (getMessagesController().G2(dialog.id, true)) {
                        this.T2++;
                        int i8 = getMessagesController().v2;
                        int i9 = xi7.w5;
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
                        } else if (we2.t0(M0)) {
                            this.T2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = gi3.y(dialog.id);
                    if (y) {
                        getMessagesController().M0(Long.valueOf(-dialog.id));
                    }
                    if (gi3.B(dialog.id)) {
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        X1 = (y || !gi3.D(dialog.id)) ? null : getMessagesController().X1(Long.valueOf(dialog.id));
                    }
                    if (X1 != null && X1.bot) {
                        int i10 = xi7.w5;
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
                    c8Var3.setText(kh6.M0(2131752046, null));
                } else {
                    c8Var3.setText(kh6.M0(2131752047, null));
                }
            } else {
                c8Var2.setVisibility(8);
            }
        }
        c8 c8Var4 = this.s1;
        if (c8Var4 != null && this.o1 != null) {
            if (this.V2 != 0 && i3 == 0 && this.a3 == 0) {
                String M02 = kh6.M0(2131743503, null);
                this.s1.k(M02, R.drawable.msg_unarchive, null);
                this.o1.setIcon(R.drawable.msg_unarchive);
                this.o1.setContentDescription(M02);
                pl3 pl3Var3 = this.A0;
                if (pl3Var3 == null || pl3Var3.getVisibility() != 0) {
                    this.s1.setVisibility(0);
                    this.o1.setVisibility(8);
                } else {
                    this.o1.setVisibility(0);
                    this.s1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.a3 == 0) {
                String M03 = kh6.M0(2131754157, null);
                this.s1.k(M03, R.drawable.msg_archive, null);
                this.o1.setIcon(R.drawable.msg_archive);
                this.o1.setContentDescription(M03);
                pl3 pl3Var4 = this.A0;
                if (pl3Var4 == null || pl3Var4.getVisibility() != 0) {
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
                pl3 pl3Var5 = this.A0;
                if (pl3Var5 == null || pl3Var5.getVisibility() != 0) {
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
            pl3 pl3Var6 = this.A0;
            boolean z4 = pl3Var6 == null || pl3Var6.getVisibility() != 0 || ((e2 = (pl3Var2 = this.A0).e()) != null && e2.a == pl3Var2.M);
            if (!z4) {
                try {
                    z4 = size >= n3(this.currentAccount, this.f0[0].d.h, this.Y2, this.U1).size();
                } catch (Exception unused) {
                }
            }
            c8 c8Var6 = this.r1;
            if (!z4) {
                z2 = false;
                c8Var6.setVisibility(0);
                if (this.q1 != null) {
                    if (this.Y2 != 1) {
                        if (this.A0 != null && o3(z2) > 0.5f && (e = (pl3Var = this.A0).e()) != null && e.a == pl3Var.M) {
                            int i13 = mk4.s1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().I0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                di7 di7Var = (di7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!mk4.y0(this, di7Var, arrayList6, true, true).isEmpty() && !di7Var.d()) {
                                    arrayList4.add(di7Var);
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
                    this.n1.setContentDescription(kh6.M0(2131752123, null));
                } else {
                    r5 = 0;
                    t7Var.setIcon(R.drawable.msg_mute);
                    this.n1.setContentDescription(kh6.M0(2131752133, null));
                }
                c8Var = this.u1;
                if (c8Var != 0) {
                    if (this.P2 != 0) {
                        c8Var.k(kh6.M0(2131748416, r5), R.drawable.msg_markread, r5);
                        this.u1.setVisibility(0);
                    } else if (this.W2 == 0 && i3 == 0) {
                        c8Var.k(kh6.M0(2131748415, r5), R.drawable.msg_markunread, r5);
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
                    this.m1.setContentDescription(kh6.M0(2131746903, null));
                    this.p1.setText(kh6.M0(2131751411, null));
                    return;
                } else {
                    t7Var2.setIcon(R.drawable.msg_unpin);
                    this.m1.setContentDescription(kh6.M0(2131743433, null));
                    this.p1.setText(kh6.M0(2131751410, null));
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
                am3[] am3VarArr = this.f0;
                if (i >= am3VarArr.length) {
                    break;
                }
                am3VarArr[i].d.getClass();
                i++;
            }
        }
        yl5 yl5Var = this.q0;
        if (yl5Var != null) {
            yl5Var.f(true);
        }
        yl5 yl5Var2 = this.r0;
        if (yl5Var2 != null) {
            yl5Var2.f(true);
        }
        e41.e();
        return presentFragment;
    }

    public final int q3() {
        if (this.L) {
            return bm.M(81.0f);
        }
        return 0;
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
        getConnectionsManager().sendRequest(updatebirthday, new no0((Object) this, (Object) Y1, (Object) tL_birthday2, (byte) 21), 1024);
        xi7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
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
    public final void q5() {
        boolean z;
        tk3 tk3Var;
        nn0 nn0Var;
        boolean z2;
        boolean z3;
        n9 n9Var;
        tk3 tk3Var2;
        mz4 mz4Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z4;
        nhc nhcVar;
        boolean z5;
        tk3 tk3Var3;
        long j;
        wk0 b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.L1 == null || this.O1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        an3 an3Var = this.O1;
        final byte b2 = 0;
        String str = null;
        if (an3Var != null) {
            try {
                ((ia9) ((zc0) an3Var.h.getImageReceiver().n0).K).N(null);
            } catch (Exception unused) {
            }
            an3 an3Var2 = this.O1;
            an3Var2.setCompact(false);
            an3Var2.a(njc.t0, null);
            lf0 lf0Var = an3Var2.h;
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
                this.O1.setOnClickListener(new gj3(this, b6));
                this.O1.c(kh6.M0(2131754696, null), kh6.M0(2131754697, null), false, true);
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3.contains("SETUP_PASSKEY")) {
                this.O1.setOnClickListener(new gj3(this, b3));
                this.O1.b(dy3.p(kh6.M0(2131747296, null), this.O1.c, new lj3(this, b6)), kh6.M0(2131747297, null));
                this.O1.setOnCloseListener(new gj3(this, (byte) 25));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().x3.contains("PREMIUM_GRACE")) {
                this.O1.setOnClickListener(new gj3(this, (byte) 26));
                this.O1.b(dy3.p(kh6.M0(2131749280, null), this.O1.c, new lj3(this, b6)), kh6.M0(2131749284, null));
                this.O1.setOnCloseListener(new gj3(this, (byte) 27));
            } else if (this.Y2 == 0 && this.a3 == 0 && getMessagesController().z3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().z3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                pa7.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable C5 = pa7.C5(dy3.m(spannableStringBuilder, this.O1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.O1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                pa7.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.O1.b(C5, pa7.C5(dy3.m(spannableStringBuilder2, this.O1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.O1.d.getPaint().getFontMetricsInt(), false));
                this.O1.setOnClickListener(new View.OnClickListener(this) { // from class: wj3
                    public final /* synthetic */ bm3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        bm3 bm3Var = this.b;
                        switch (b7) {
                            case 0:
                                v11.u(bm3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                bm3Var.l4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
                this.O1.setOnCloseListener(new View.OnClickListener(this) { // from class: wj3
                    public final /* synthetic */ bm3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        bm3 bm3Var = this.b;
                        switch (b7) {
                            case 0:
                                v11.u(bm3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                bm3Var.l4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.Y2 == 0 && this.a3 == 0 && xi7.s1(this.currentAccount).x3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    s5b v = s5b.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = gi3.n(starsSubscription.peer);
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
                            s5b v2 = s5b.v(this.currentAccount, false);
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
                                    long n2 = gi3.n(starsSubscription2.peer);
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
                                            sb2.append(bkc.r(X1));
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
                            this.O1.setOnClickListener(new View.OnClickListener() { // from class: xj3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    bm3 bm3Var = bm3.this;
                                    new m7b(bm3Var.getParentActivity(), bm3Var.getResourceProvider(), j2, 2, sb3, new bj3(bm3Var, (byte) 21), j3).show();
                                }
                            });
                            an3 an3Var3 = this.O1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            an3Var3.b(y7b.b1(false, kh6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), kh6.M0(2131744579, null));
                            this.O1.setOnCloseListener(new gj3(this, (byte) 13));
                        }
                        if (this.Y2 != 0 && this.a3 == j && !getMessagesController().O3() && (b = yk0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().y3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            wk0 b7 = yk0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b7.c;
                            this.O1.setOnClickListener(new tg3(this, b7, (byte) 6));
                            this.O1.a(this.currentAccount, arrayList3);
                            this.O1.b(dy3.p(bm.Q2(arrayList3.size() == 1 ? kh6.a0(null, null, 2131753691, bkc.l((TLRPC.User) arrayList3.get(0))) : kh6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), nwb.I6, 2, null, null), this.O1.c, new lj3(this, b6)), kh6.a0(null, null, arrayList3.size() == 1 ? 2131753692 : 2131753695, new Object[0]));
                            this.O1.setOnCloseListener(new gj3(this, (byte) 14));
                            s5b.v(this.currentAccount, false).U();
                        } else if (this.Y2 != 0 && this.a3 == j && xi7.s1(this.currentAccount).x3.contains("BIRTHDAY_SETUP") && getMessagesController().Y1(getUserConfig().e()) != null && getMessagesController().Y1(getUserConfig().e()).birthday == null) {
                            sx2.r(this.currentAccount).D(false);
                            this.O1.setOnClickListener(new gj3(this, (byte) 15));
                            this.O1.b(dy3.p(kh6.M0(2131753697, null), this.O1.c, new lj3(this, b6)), kh6.a0(null, null, 2131753698, new Object[0]));
                            this.O1.setOnCloseListener(new gj3(this, (byte) 16));
                        } else if (!((xi7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? xi7.s1(this.currentAccount).x3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.O1.setOnClickListener(new g20((byte) 3));
                            this.O1.b(dy3.m(bm.Q2(kh6.M0(2131749446, null), nwb.I6, 2, null, null), null, false, null, 0), kh6.a0(null, null, 2131753317, new Object[0]));
                            this.O1.setOnCloseListener(new gj3(this, (byte) 17));
                        } else if (!xi7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j && xi7.s1(this.currentAccount).x3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && dy6.d0(this.currentAccount).i0(false) != null) {
                            this.O1.setOnClickListener(new gj3(this, (byte) 18));
                            this.O1.b(bm.Q2(kh6.a0(null, null, 2131745727, dy6.d0(this.currentAccount).i0(false)), nwb.I6, 2, null, null), kh6.M0(2131745728, null));
                        } else if (xi7.s1(this.currentAccount).N3() || this.Y2 != 0 || this.a3 != j || ((!(xi7.s1(this.currentAccount).x3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!xi7.s1(this.currentAccount).x3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!njc.h(this.currentAccount).p() ? dy6.d0(this.currentAccount).i0(false) == null : o21.b() || dy6.d0(this.currentAccount).i0(true) == null))) {
                            if (this.Q1 != null && this.R1 != null) {
                                if (r0.longValue() / this.R1.longValue() < 0.3f) {
                                    xi7.e1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > xi7.e1().getLong("cache_hint_showafter", j)) {
                                    this.O1.setOnClickListener(new gj3(this, (byte) 22));
                                    this.O1.b(bm.Q2(kh6.a0(null, null, 2131752006, bm.j0(this.Q1.longValue(), false, false)), nwb.I6, 2, null, null), kh6.M0(2131752007, null));
                                }
                            }
                            if (this.Y2 == 0 && this.a3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && xi7.s1(this.currentAccount).x3.contains("USERPIC_SETUP"))) {
                                this.O1.setOnClickListener(new gj3(this, (byte) 23));
                                this.O1.h.setVisibility(0);
                                zc0 zc0Var = new zc0((iwb) null);
                                zc0Var.setBounds(0, 0, bm.M(36.0f), bm.M(36.0f));
                                long e = getUserConfig().e();
                                zc0Var.A = true;
                                zc0Var.b = true;
                                zc0Var.c = false;
                                int i5 = nwb.p8[zc0.d(e)];
                                iwb iwbVar = zc0Var.z;
                                zc0Var.d = nwb.w0(i5, iwbVar);
                                zc0Var.e = nwb.w0(nwb.q8[zc0.d(e)], iwbVar);
                                zc0Var.n = (byte) 0;
                                zc0Var.m = false;
                                zc0.a("", "", "", zc0Var.q);
                                zc0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.O1.h.setImageDrawable(zc0Var);
                                this.O1.b(dy3.p(kh6.M0(2131749039, null), this.O1.c, new lj3(this, b6)), kh6.M0(2131749038, null));
                                this.O1.setOnCloseListener(new gj3(this, (byte) 24));
                            } else if (this.Y2 == 0 && this.a3 == 0 && org.telegram.messenger.a.a != null) {
                                for (String str2 : xi7.s1(this.currentAccount).x3) {
                                    org.telegram.messenger.a.a.getClass();
                                }
                            }
                        } else {
                            this.C3 = xi7.s1(this.currentAccount).x3.contains("PREMIUM_UPGRADE");
                            this.O1.setOnClickListener(new gj3(this, (byte) 21));
                            this.O1.b(bm.Q2(kh6.a0(null, null, this.C3 ? 2131745598 : 2131743394, dy6.d0(this.currentAccount).i0(false)), nwb.I6, 2, null, null), kh6.M0(this.C3 ? 2131743397 : 2131745599, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
                        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tL_getStarsSubscriptions.missing_balance = true;
                        tL_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tL_getStarsSubscriptions, new w4b(v, b4));
                    }
                }
                j = 0;
                if (this.Y2 != 0) {
                }
                if (this.Y2 != 0) {
                }
                if (!((xi7.s1(this.currentAccount).N3() && this.Y2 == 0 && this.a3 == j) ? xi7.s1(this.currentAccount).x3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            tk3Var = this.H3;
            nn0Var = this.b;
            if ((tk3Var != null && tk3Var.c()) || nn0Var.f) {
                z = false;
            }
            this.L1.j(this.O1, z, true);
            K2(true);
            if (this.fragmentView != null && this.L1 != null) {
                z4 = isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0 && !getMessagesController().R1().b.isEmpty() && ((tk3Var3 = this.H3) == null || !tk3Var3.c()) && !nn0Var.f;
                if (z4) {
                    if (this.P1 == null) {
                        nhc nhcVar2 = new nhc(getParentActivity());
                        this.P1 = nhcVar2;
                        this.L1.addView(nhcVar2);
                    }
                    nhc nhcVar3 = this.P1;
                    int i6 = this.currentAccount;
                    TextView textView = nhcVar3.c;
                    TextView textView2 = nhcVar3.b;
                    ArrayList arrayList4 = xi7.s1(i6).R1().b;
                    mhc mhcVar = nhcVar3.d;
                    mhcVar.setText(kh6.M0(2131743498, null));
                    mhcVar.a(false, false);
                    mhc mhcVar2 = nhcVar3.e;
                    mhcVar2.setText(kh6.M0(2131743488, null));
                    mhcVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            khc khcVar = (khc) arrayList4.get(0);
                            boolean z6 = khcVar.a;
                            String str3 = khcVar.f;
                            textView2.setText(kh6.M0(z6 ? 2131743478 : 2131743479, null));
                            String valueOf = String.valueOf(khcVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = k10.i(valueOf, str3);
                            if (khcVar.a) {
                                textView.setText(kh6.a0(null, null, 2131743480, "@" + gi3.s(khcVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(kh6.a0(null, null, 2131743481, i7));
                                z5 = false;
                            }
                            mhcVar.setOnClickListener(new in1(this, z5, i6, arrayList4));
                            mhcVar2.setOnClickListener(new ue((Object) nhcVar3, i6, (Object) arrayList4, (byte) 20));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(kh6.M0(2131743479, null));
                            String str4 = ((khc) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((khc) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(kh6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(kh6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    mhcVar.setOnClickListener(new in1(this, z5, i6, arrayList4));
                    mhcVar2.setOnClickListener(new ue((Object) nhcVar3, i6, (Object) arrayList4, (byte) 20));
                }
                nhcVar = this.P1;
                if (nhcVar != null) {
                    this.L1.j(nhcVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.L1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.Y2 == 0 && this.a3 == 0 && this.T0 == 0) {
                qz4 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().a4;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        TL_payments.TL_getStarGiftActiveAuctions tL_getStarGiftActiveAuctions = new TL_payments.TL_getStarGiftActiveAuctions();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            nz4 nz4Var = (nz4) longSparseArray.valueAt(i9);
                            mz4 mz4Var2 = nz4Var.b;
                            if (mz4Var2 != null && !mz4Var2.f() && (tL_starGiftAuctionState = (mz4Var = nz4Var.b).f) != null && (i = mz4Var.e.bid_date) > 0) {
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
                            j9 = dy6.r(dy6.r(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        tL_getStarGiftActiveAuctions.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(tL_getStarGiftActiveAuctions, new tc(0 == true ? 1 : 0), new sx4((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((tk3Var2 = this.H3) == null || !tk3Var2.c()) && !nn0Var.f)) {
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
        tk3Var = this.H3;
        nn0Var = this.b;
        if (tk3Var != null) {
            z = false;
            this.L1.j(this.O1, z, true);
            K2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                nhcVar = this.P1;
                if (nhcVar != null) {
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

    public final di7 r3(am3 am3Var) {
        if (am3Var == null) {
            return null;
        }
        int i = am3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().N[am3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void r4() {
        xi7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        q5();
        e41 K = m41.b0(this).K(R.raw.chats_infotip, kh6.M0(2131753699, null), kh6.M0(2131745159, null), new bj3(this, (byte) 4));
        K.j = 5000;
        K.j();
    }

    public final void r5() {
        t3a t3aVar;
        xl3 xl3Var;
        try {
            jk3 jk3Var = this.D1;
            if (jk3Var != null && jk3Var.getEditField() != null) {
                this.D1.getEditField().setCursorColor(getThemedColor(nwb.Ne));
            }
            NumberTextView numberTextView = this.j1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(nwb.y8));
            }
            pl3 pl3Var = this.A0;
            int i = 0;
            if (pl3Var != null && (pl3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                ((GradientDrawable) this.A0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.C() ? nwb.vi : nwb.K8));
                this.A0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.Y2 != 0 || this.a3 != 0) {
                    aVar2.P(getThemedColor(nwb.Q8), false);
                    this.actionBar.P(getThemedColor(nwb.R8), true);
                }
                if (this.actionBar.C()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(nwb.d6));
                }
                x5();
            }
            if (this.f0 != null) {
                while (true) {
                    am3[] am3VarArr = this.f0;
                    if (i >= am3VarArr.length) {
                        break;
                    }
                    am3 am3Var = am3VarArr[i];
                    if (am3Var != null && (xl3Var = am3Var.a) != null) {
                        xl3Var.setGlowColor(getThemedColor(nwb.d6));
                    }
                    i++;
                }
            }
            il3 il3Var = this.D0;
            if (il3Var != null && (t3aVar = il3Var.b0) != null) {
                t3aVar.setGlowColor(getThemedColor(nwb.d6));
            }
            lk3 lk3Var = this.E1;
            if (lk3Var != null) {
                lk3Var.setScrimViewBackgroundColor(getThemedColor(nwb.d6));
            }
            yl5 yl5Var = this.q0;
            if (yl5Var != null) {
                yl5Var.i(getThemedColor(nwb.uj));
            }
            yl5 yl5Var2 = this.r0;
            if (yl5Var2 != null) {
                yl5Var2.i(getThemedColor(nwb.uj));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final float s3() {
        tk3 tk3Var = this.H3;
        if (tk3Var == null || !tk3Var.c()) {
            return 0.0f;
        }
        return this.H3.e;
    }

    public final void s4() {
        xi7.s1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        q5();
        e41 G = m41.b0(this).G(R.raw.gift, 4, kh6.M0(2131753316, null));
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
        di7 di7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.A0 == null || this.inPreviewMode || this.s3) {
            return;
        }
        tk3 tk3Var = this.H3;
        if (tk3Var == null || !tk3Var.c()) {
            wz5 wz5Var = this.M0;
            String str = null;
            if (wz5Var != null) {
                wz5Var.v();
                this.M0 = null;
            }
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            nn0 nn0Var = this.r;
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
                        gk3 gk3Var = this.f0[0].d;
                        gk3Var.h = 0;
                        gk3Var.f();
                        am3 am3Var = this.f0[0];
                        am3Var.s = this.T0;
                        am3Var.d.f();
                    }
                    this.f0[1].setVisibility(8);
                    am3 am3Var2 = this.f0[1];
                    am3Var2.h = 0;
                    gk3 gk3Var2 = am3Var2.d;
                    gk3Var2.h = 0;
                    gk3Var2.f();
                    am3 am3Var3 = this.f0[1];
                    am3Var3.s = this.T0;
                    am3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.X3 != null) ? false : z2;
                        if (!this.s3) {
                            nn0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        am3[] am3VarArr = this.f0;
                        if (i >= am3VarArr.length) {
                            break;
                        }
                        am3 am3Var4 = am3VarArr[i];
                        if (am3Var4.s == 0 && am3Var4.w == 2 && x3() && ((K0 = this.f0[i].c.K0()) == 0 || K0 == 1)) {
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
                        nn0Var.a(this.x, z9);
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
                pl3 pl3Var = this.A0;
                pl3Var.h.clear();
                pl3Var.l0.clear();
                pl3Var.n0.clear();
                pl3Var.o0.clear();
                pl3Var.p0.clear();
                pl3Var.q0.clear();
                pl3Var.N = 0;
                int size2 = T0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((di7) T0.get(i2)).d()) {
                        this.A0.b(i2, 0, kh6.M0(2131750765, str), null, false, true, ((di7) T0.get(i2)).p);
                        z5 = z6;
                    } else {
                        di7 di7Var2 = (di7) T0.get(i2);
                        z5 = z6;
                        this.A0.b(i2, di7Var2.o, di7Var2.b, di7Var2.c, di7Var2.n, false, ((di7) T0.get(i2)).p);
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
                            pl3 pl3Var2 = this.A0;
                            if (pl3Var2.k(pl3Var2.m0.get(currentTabId, -1))) {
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
                    am3[] am3VarArr2 = this.f0;
                    if (i3 >= am3VarArr2.length) {
                        break;
                    }
                    if (am3VarArr2[i3].h >= T0.size()) {
                        this.f0[i3].h = T0.size() - 1;
                    }
                    this.f0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                pl3 pl3Var3 = this.A0;
                pl3Var3.G.setItemAnimator(z8 ? pl3Var3.u0 : null);
                pl3Var3.J.f();
                if (isEmpty) {
                    n5(z10);
                }
                pl3 pl3Var4 = this.A0;
                int currentTabId2 = pl3Var4.getCurrentTabId();
                ArrayList arrayList = pl3Var4.h;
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
                    pl3 pl3Var5 = this.A0;
                    ArrayList arrayList2 = pl3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        pl3Var5.i((nj4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            p5(r5);
            int i5 = this.f0[r5].s;
            if ((i5 == 7 || i5 == 8) && (di7Var = getMessagesController().N[i5 - 7]) != null) {
                for (int i6 = 0; i6 < T0.size(); i6++) {
                    di7 di7Var3 = (di7) T0.get(i6);
                    if (di7Var3 == null || di7Var3.a != di7Var.a) {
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
        qk3 qk3Var = this.F0;
        if (qk3Var != null) {
            if (!this.H0 || z) {
                qk3Var.setVisibility(8);
            } else {
                qk3Var.setVisibility(0);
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
        vk3 vk3Var;
        om omVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (vk3Var = this.N0) != null && (vk3Var.getContentView() instanceof m9a)) {
            qua titleTextView = this.actionBar.getTitleTextView();
            m9a m9aVar = (m9a) this.N0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                omVar = this.F3;
            }
            omVar = null;
            m9aVar.y(omVar, titleTextView);
        }
        qk3 qk3Var = this.F0;
        if (qk3Var != null) {
            io ioVar = qk3Var.U;
            qk3Var.V.b(i == 2131751763 ? bm.H2(kh6.M0(2131743699, null), true, bm.M(2.6666667f), bm.M(2.0f)) : null, true);
            if (str != null) {
                qk3Var.h0 = true;
                if (qk3Var.i0 != i) {
                    qk3Var.i0 = i;
                    ioVar.c(kh6.M0(i, str), !kh6.a0, true);
                }
            } else {
                qk3Var.h0 = false;
                qk3Var.i0 = 0;
                ioVar.c(qk3Var.g0, !kh6.a0, true);
            }
            qk3Var.a.a(qk3Var.h0, true);
            qk3Var.M0.F(ioVar);
        }
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 1) {
            X2();
            Z2();
            c3();
            P2();
            a3();
            ol3 ol3Var = this.Y;
            nn0 nn0Var = this.b;
            ol3Var.setBlurredBackgroundVisibility(nn0Var.e);
            float a = iue.a(nn0Var.e);
            lf0 lf0Var = this.d3;
            if (lf0Var != null) {
                lf0Var.setScaleX(a);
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
        return -bm.X1(this.b.e, bm.M(4.0f), bm.M(48.0f));
    }

    public final /* synthetic */ void t4() {
        xi7.s1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        q5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        il3 il3Var;
        boolean z4;
        lrc lrcVar;
        if (!this.s3 || this.n2 || (il3Var = this.D0) == null) {
            return;
        }
        ArrayList<bl4> currentSearchFilters = il3Var.getCurrentSearchFilters();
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
                lrcVar = this.b0;
                if (lrcVar != null) {
                    lrcVar.b(z4, true);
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
        lrcVar = this.b0;
        if (lrcVar != null) {
        }
        this.c0.setEnabled(z4);
        this.s.a(z4, true);
    }

    public final reb u3() {
        return getMessagesController().O1();
    }

    public final /* synthetic */ void u4() {
        xi7.s1(this.currentAccount).w4(0L, this.C3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        q5();
    }

    public final void u5() {
        float f = (((-this.m4) - this.p4) - this.w1) - this.x1;
        it4 it4Var = this.u0;
        if (it4Var != null) {
            it4Var.setTranslationY(f);
        }
        it4 it4Var2 = this.v0;
        if (it4Var2 != null) {
            it4Var2.setTranslationY(f - bm.M(52.0f));
            yl5 yl5Var = this.q0;
            if (yl5Var != null) {
                yl5Var.setTranslationY(f - bm.M(52.0f));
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
            ul3 ul3Var = (ul3) this.fragmentView;
            ul3Var.removeView(undoViewArr[0]);
            ul3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final /* synthetic */ void v4() {
        xi7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
        q5();
    }

    public final void v5(boolean z) {
        boolean z2 = this.n2;
        boolean z3 = (!z2 || this.T0 == 10) && this.Y2 == 0 && this.a3 == 0 && !this.inPreviewMode && (!this.l2 || z2) && !this.a4;
        it4 it4Var = this.u0;
        if (it4Var != null) {
            it4Var.e(z3, z);
        }
        it4 it4Var2 = this.v0;
        if (it4Var2 != null) {
            it4Var2.e(z3, z);
        }
    }

    @Override // bp6
    public final void w() {
        R4(true, true);
    }

    public final di7 w3() {
        am3[] am3VarArr = this.f0;
        if (am3VarArr != null && am3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.U3;
            if (i < 0) {
                i = this.f0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (di7) T0.get(i);
            }
        }
        return null;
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
        am3 am3Var;
        if (this.T0 != 0) {
            return;
        }
        lj3 lj3Var = this.Q3;
        bm.r(lj3Var);
        bm.g3(lj3Var, 500L);
        am3[] am3VarArr = this.f0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        xl3 xl3Var = (am3VarArr == null || (am3Var = am3VarArr[0]) == null) ? null : am3Var.a;
        if (bm.R1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).r0;
        }
        uga ugaVar = this.P3;
        if (xl3Var != null && !this.s3 && xl3Var.getScrollState() == 0) {
            bi9 bi9Var = od4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof cp6) && ((cp6) eVar).c0() == this) {
                        e = od4.e(eVar) && !od4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = xl3Var.getPaddingTop() + this.O;
                            float height = xl3Var.getHeight() - xl3Var.getPaddingBottom();
                            i = 0;
                            while (i < xl3Var.getChildCount()) {
                                View childAt = xl3Var.getChildAt(i);
                                if ((childAt instanceof yh3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((yh3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().T.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (we2.V(getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().U.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    pa7 pa7Var = (pa7) obj;
                                                    if (pa7Var.f1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, pa7Var.f1());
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
                            Object obj2 = ugaVar.b;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) ugaVar.e).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    ugaVar.q(jArr3, uptimeMillis);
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
                            ugaVar.Q();
                            ugaVar.e = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = od4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = xl3Var.getPaddingTop() + this.O;
                float height2 = xl3Var.getHeight() - xl3Var.getPaddingBottom();
                i = 0;
                while (i < xl3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = ugaVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                ugaVar.Q();
                ugaVar.e = linkedHashMap2;
                return;
            }
        }
        ugaVar.Q();
    }

    public final void w5(boolean z, boolean z2) {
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
                        if (getFileLoader().U(((pa7) getDownloadController().H.get(i)).T0())) {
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
                this.p0.setSubtext(kh6.M0(z4 ? z5 ? 2131748343 : 2131748342 : 2131748341, null));
                this.o0.b(z4, z5, z);
            }
        }
    }

    public final boolean x3() {
        if (this.n2 || this.T0 != 0 || this.a3 != 0 || this.Y2 != 0) {
            return false;
        }
        xi7 messagesController = getMessagesController();
        messagesController.getClass();
        return bna.l1 && messagesController.T.f(2305843009213693953L) != null;
    }

    public final void x5() {
        if (!this.u3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.Y2 == 0 && this.a3 == 0) ? nwb.v8 : nwb.O8);
        a aVar = this.actionBar;
        int i = nwb.y8;
        aVar.L(vo2.f(this.z1, themedColor, getThemedColor(i)), false);
        this.actionBar.L(vo2.f(this.z1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.K(vo2.f(this.z1, getThemedColor((this.Y2 == 0 && this.a3 == 0) ? nwb.t8 : nwb.N8), getThemedColor(nwb.z8)), false);
    }

    public final boolean y3() {
        ArrayList arrayList = this.F2;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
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
        if ((!this.actionBar.C() || this.actionBar.E(null)) && H4(this.f0[0], dialog)) {
            U4(true, true);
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
                    U4(false, false);
                }
            }
        }
        int i4 = i2;
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            xi7 messagesController = getMessagesController();
            ml7 messagesStorage = messagesController.getMessagesStorage();
            zf7 zf7Var = new zf7(messagesController, j2);
            dr3 dr3Var = messagesStorage.a;
            tg2 tg2Var = new tg2((Object) messagesStorage, j2, (Object) zf7Var, (byte) 5);
            j2 = j2;
            dr3Var.b(tg2Var);
        }
        getMessagesController().w3(j2, 0L);
        xi7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.T1.remove(i4);
            this.f0[0].y.D();
            this.f0[0].b(true);
        }
    }

    public final void y5() {
        vma vmaVar;
        jk3 jk3Var = this.D1;
        ArrayList arrayList = this.K2;
        if (jk3Var == null) {
            if (this.T0 == 10) {
                A3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        z5();
        if (arrayList.isEmpty()) {
            String M0 = kh6.M0((this.T0 == 3 && this.h2 == null) ? 2131750528 : 2131745333, null);
            boolean z = this.W3;
            boolean isEmpty = arrayList.isEmpty();
            a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.R(M0, true, 350L, t63.h);
            }
            if (this.D1.getTag() != null) {
                this.D1.N0(false, false, false);
                this.D1.V();
                this.D1.setTag(null);
                this.fragmentView.requestLayout();
            }
        } else {
            if (this.D1.getTag() == null) {
                if (!y3() && this.G2 == null) {
                    this.D1.setFieldText("");
                }
                this.D1.setTag(1);
                if (!this.c4 && (vmaVar = this.I2) != null) {
                    this.c4 = true;
                    String M02 = kh6.M0(2131745093, null);
                    vmaVar.j();
                    vmaVar.G = M02;
                    ((qua) vmaVar.a[0].f).l(M02, false);
                    jea jeaVar = new jea(vmaVar, (byte) 5);
                    vmaVar.H = jeaVar;
                    bm.g3(jeaVar, 1000L);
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
                    M1 = gi3.j(getMessagesController().P2(longValue));
                }
                j += M1;
            }
            this.E1.i(i, j, true);
            this.D1.H2();
            boolean z2 = this.W3;
            boolean isEmpty2 = arrayList.isEmpty();
            a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(kh6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.R(kh6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, t63.h);
            }
        }
        this.W3 = arrayList.isEmpty();
    }

    public final boolean z2(long j, View view) {
        if (this.n2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.K2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof yh3) {
                ((yh3) view).c0(false, true);
            } else if (view instanceof m39) {
                ((m39) view).w(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof yh3) {
            ((yh3) view).c0(true, true);
        } else if (view instanceof m39) {
            ((m39) view).w(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z3(boolean z) {
        boolean z2;
        this.actionBar.B();
        this.K2.clear();
        oe0 oe0Var = this.g1;
        if (oe0Var != null) {
            oe0Var.c(true, 0.0f);
        }
        pl3 pl3Var = this.A0;
        if (pl3Var != null) {
            pl3Var.c(nwb.K8, nwb.I8, nwb.J8, nwb.L8, nwb.d6);
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        if (this.w3 == 0.0f) {
            return;
        }
        W4(-p3());
        byte b = 0;
        int i = 0;
        while (true) {
            am3[] am3VarArr = this.f0;
            if (i >= am3VarArr.length) {
                break;
            }
            am3 am3Var = am3VarArr[i];
            if (am3Var != null) {
                am3Var.a.N0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, bm.M((this.L ? 81 : 0) + 48) + this.O);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w3, 0.0f);
        this.x3 = ofFloat;
        ofFloat.addUpdateListener(new pj3(this, max, (byte) 1));
        this.x3.addListener(new cl3(this, max, b));
        this.x3.setInterpolator(t63.f);
        this.x3.setDuration(200L);
        this.x3.start();
        this.a1 = false;
        ArrayList arrayList = this.c1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                di7 di7Var = (di7) arrayList.get(i2);
                zi4.z0(di7Var, di7Var.g, di7Var.b, di7Var.c, di7Var.n, di7Var.m, di7Var.h, di7Var.i, di7Var.j, false, false, true, true, false, this, null);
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
                am3[] am3VarArr2 = this.f0;
                if (i3 >= am3VarArr2.length) {
                    break;
                }
                am3VarArr2[i3].d.I = z2;
                i3++;
            }
        }
        int i4 = xi7.w5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        G5(196608 | i5, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (we2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = we2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.H;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.H.bot_participant) == null || !bool2.booleanValue() || getMessagesController().z2(chat, user) || we2.b(chat)))) {
                Boolean bool3 = this.H.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.H.forum;
                if ((bool4 == null || bool4.booleanValue() == we2.c0(chat)) && ((this.H.user_admin_rights == null || getMessagesController().C3(chat, getUserConfig().f(), this.H.user_admin_rights)) && (this.H.bot_admin_rights == null || getMessagesController().C3(chat, user, this.H.bot_admin_rights) || we2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void z5() {
        vma vmaVar = this.I2;
        if (vmaVar != null) {
            int i = this.currentAccount;
            vmaVar.h(i);
            vmaVar.d = njc.h(k5.a(i).a).e();
            ArrayList arrayList = vmaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.K2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            my3 my3Var = vmaVar.a[0];
            if (vmaVar.b == 1) {
                ((qua) my3Var.e).l(vmaVar.c(my3Var), false);
            }
        }
    }

    @Override // bp6
    public final void H() {
    }
}
