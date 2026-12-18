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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class bp3 extends e implements r18, us4, df4, hv6 {
    public static boolean I4;
    public static final boolean[] J4 = new boolean[4];
    public static final il3 K4 = new il3((byte) 1);
    public static float L4;
    public s12 A0;
    public float A1;
    public boolean A2;
    public ValueAnimator A3;
    public final jn0 A4;
    public int B0;
    public AnimatorSet B1;
    public boolean B2;
    public float B3;
    public final jn0 B4;
    public final UndoView[] C0;
    public float C1;
    public boolean C2;
    public float C3;
    public tm3 C4;
    public po3 D0;
    public dd2 D1;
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
    public io3 G0;
    public jn3 G1;
    public boolean G2;
    public Long G3;
    public int G4;
    public boolean H;
    public e0b H0;
    public ln3 H1;
    public vo3 H2;
    public Drawable H3;
    public int H4;
    public boolean I;
    public qn3 I0;
    public t7 I1;
    public ArrayList I2;
    public pm I3;
    public boolean J;
    public cp3 J0;
    public final TextPaint J1;
    public String J2;
    public zn J3;
    public TLRPC.RequestPeerType K;
    public boolean K0;
    public hn3 K1;
    public CharSequence K2;
    public tn3 K3;
    public long L;
    public float L0;
    public FrameLayout L1;
    public cwa L2;
    public final in3 L3;
    public ValueAnimator M;
    public float M0;
    public hn3 M1;
    public gj3 M2;
    public final in3 M3;
    public ValueAnimator N;
    public float N0;
    public FrameLayout N1;
    public final ArrayList N2;
    public kn4 N3;
    public boolean O;
    public wb O0;
    public ep3 O1;
    public boolean O2;
    public zpa O3;
    public boolean P;
    public y56 P0;
    public dp3 P1;
    public int P2;
    public Drawable P3;
    public boolean Q;
    public vn3 Q0;
    public o9 Q1;
    public int Q2;
    public int Q3;
    public float R;
    public boolean R0;
    public aq3 R1;
    public boolean R2;
    public boolean R3;
    public boolean S;
    public boolean S0;
    public vrc S1;
    public int S2;
    public final zpa S3;
    public int T;
    public long T0;
    public Long T1;
    public int T2;
    public final lm3 T3;
    public boolean U;
    public long U0;
    public Long U1;
    public int U2;
    public boolean U3;
    public boolean V;
    public long V0;
    public as2 V1;
    public int V2;
    public boolean V3;
    public w41 W;
    public int W0;
    public ArrayList W1;
    public int W2;
    public final lm3 W3;
    public float X;
    public int X0;
    public boolean X1;
    public int X2;
    public int X3;
    public boolean Y;
    public int Y0;
    public ee Y1;
    public int Y2;
    public AnimatorSet Y3;
    public boolean Z;
    public boolean Z0;
    public boolean Z1;
    public int Z2;
    public boolean Z3;
    public final byte a;
    public boolean a0;
    public v98 a1;
    public boolean a2;
    public boolean a3;
    public ed3 a4;
    public final fo0 b;
    public oo3 b0;
    public yk3 b1;
    public long b2;
    public int b3;
    public String b4;
    public final fo0 c;
    public ida c0;
    public yk3 c1;
    public TLObject c2;
    public bp3 c3;
    public ArrayList c4;
    public final fo0 d;
    public vca d0;
    public boolean d1;
    public int d2;
    public long d3;
    public boolean d4;
    public final fo0 e;
    public o3d e0;
    public boolean e1;
    public int e2;
    public TLRPC.Chat e3;
    public CharSequence e4;
    public final fo0 f;
    public jp4 f0;
    public final ArrayList f1;
    public boolean f2;
    public TLRPC.ChatFull f3;
    public boolean f4;
    public float g0;
    public boolean g1;
    public boolean g2;
    public xf0 g3;
    public float g4;
    public final fo0 h;
    public ValueAnimator h0;
    public boolean h1;
    public boolean h2;
    public ld0 h3;
    public boolean h4;
    public ap3[] i0;
    public boolean i1;
    public int i2;
    public long i3;
    public boolean i4;
    public t7 j0;
    public af0 j1;
    public boolean j2;
    public boolean j3;
    public ValueAnimator j4;
    public t7 k0;
    public final Paint k1;
    public String k2;
    public boolean k3;
    public fz5 k4;
    public ew3 l0;
    public ImageView l1;
    public String l2;
    public AnimatorSet l3;
    public TLRPC.FileLocation l4;
    public boolean m0;
    public NumberTextView m1;
    public String m2;
    public boolean m3;
    public TLRPC.FileLocation m4;
    public final fo0 n;
    public t7 n0;
    public final ArrayList n1;
    public boolean n2;
    public boolean n3;
    public w41 n4;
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
    public final fo0 r;
    public cd9 r0;
    public t7 r1;
    public boolean r2;
    public boolean r3;
    public int r4;
    public final fo0 s;
    public c8 s0;
    public c8 s1;
    public String s2;
    public boolean s3;
    public int s4;
    public pr5 t0;
    public c8 t1;
    public String t2;
    public w41 t3;
    public int t4;
    public pr5 u0;
    public c8 u1;
    public final rr7 u2;
    public final ro u3;
    public final jw3 u4;
    public boolean v0;
    public c8 v1;
    public boolean v2;
    public boolean v3;
    public final ca5 v4;
    public final kod w;
    public boolean w0;
    public c8 w1;
    public boolean w2;
    public boolean w3;
    public final ca5 w4;
    public boolean x;
    public sx4 x0;
    public c8 x1;
    public boolean x2;
    public boolean x3;
    public final y95 x4;
    public int y;
    public sx4 y0;
    public c8 y1;
    public boolean y2;
    public boolean y3;
    public final jn0 y4;
    public f71 z0;
    public float z1;
    public boolean z2;
    public float z3;
    public final jn0 z4;

    public bp3(Bundle bundle) {
        super(bundle);
        jn0 jn0Var;
        jn0 jn0Var2;
        jn0 jn0Var3;
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 31 ? (byte) 48 : (byte) 0;
        i83 i83Var = i83.h;
        this.b = new fo0(1, this, i83Var, 350L, false);
        this.c = new fo0(2, this, i83Var, 350L, false);
        this.d = new fo0(3, this, i83Var, 350L, false);
        this.e = new fo0(4, this, i83Var, 350L, false);
        this.f = new fo0(5, this, i83Var, 350L, false);
        this.h = new fo0(6, this, i83Var, 350L, false);
        this.n = new fo0(7, this, i83Var, 350L, false);
        this.r = new fo0(8, this, i83Var, 350L, false);
        this.s = new fo0(9, this, i83Var, 350L, false);
        this.w = new kod(new lm3(this, (byte) 7));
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
        this.u2 = new rr7();
        this.N2 = new ArrayList();
        this.O2 = true;
        this.u3 = new ro((int[]) null);
        this.L3 = new in3(this, (byte) 0);
        this.M3 = new in3(this, (byte) 1);
        this.Q3 = -4;
        this.R3 = true;
        int i2 = this.currentAccount;
        HashMap hashMap = qh4.d;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new HashSet());
        }
        this.S3 = new zpa(new au3((byte) 27), (HashSet) hashMap.get(Integer.valueOf(i2)), new ue(i2, (byte) 5));
        this.T3 = new lm3(this, (byte) 8);
        this.U3 = true;
        this.W3 = new lm3(this, (byte) 9);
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
        y95 d = this.glassEngine.d(new hm3(this, (byte) 10));
        this.x4 = d;
        if (i >= 31) {
            jw3 jw3Var = new jw3(false);
            this.u4 = jw3Var;
            ca5 ca5Var = new ca5(d);
            this.w4 = ca5Var;
            ca5Var.f = d;
            ca5Var.d = jw3Var;
            ca5Var.e = -2;
            ca5 ca5Var2 = new ca5(null);
            this.v4 = ca5Var2;
            ca5Var2.f = d;
            ca5Var2.d = jw3Var;
            ca5Var2.e = -3;
            jn0Var2 = new jn0(ca5Var, ca5Var, ca5Var);
            this.A4 = jn0Var2;
            jn0Var2.k = true;
            int M = fk6.e(262144) ? cm.M(8.0f) : cm.M(48.0f);
            jn0Var2.d = M;
            jn0Var2.e = M;
            jn0Var = new jn0(ca5Var2, ca5Var2, ca5Var2);
            this.y4 = jn0Var;
            jn0Var.k = true;
            int M2 = cm.M(48.0f);
            jn0Var.d = M2;
            jn0Var.e = M2;
            jn0Var3 = new jn0(ca5Var2, ca5Var2, ca5Var2);
            this.z4 = jn0Var3;
        } else {
            this.u4 = null;
            this.v4 = null;
            this.w4 = null;
            jn0Var = new jn0(d, d, d);
            this.y4 = jn0Var;
            jn0Var2 = new jn0(d, d, d);
            this.A4 = jn0Var2;
            jn0Var3 = new jn0(d, d, d);
            this.z4 = jn0Var3;
        }
        jn0 jn0Var4 = new jn0(d, d, d);
        this.B4 = jn0Var4;
        b95 b95Var = this.glassEngine;
        jn0Var2.j = b95Var;
        jn0Var.j = b95Var;
        jn0Var3.j = b95Var;
        jn0Var4.j = b95Var;
    }

    public static void F4(k5 k5Var) {
        SharedPreferences.Editor editor;
        int i = k5Var.a;
        boolean[] zArr = J4;
        if (zArr[i]) {
            return;
        }
        ep7 s1 = ep7.s1(i);
        byte b = 4;
        byte b2 = 1;
        if (s1.p2 == 0 && !s1.getUserConfig().W) {
            SharedPreferences sharedPreferences = ep7.s1(s1.currentAccount).c4;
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
            s1.p2 = 4;
            for (int i2 = 0; i2 < 3; i2++) {
                TL_account.getNotifySettings getnotifysettings = new TL_account.getNotifySettings();
                if (i2 == 0) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyChats();
                } else if (i2 == 1) {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
                } else {
                    getnotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
                }
                s1.getConnectionsManager().sendRequest(getnotifysettings, new ik7(s1, i2, b2));
            }
            s1.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new pj7(s1, (byte) 7));
        }
        if (!s1.getUserConfig().X && !s1.q2) {
            s1.q2 = true;
            s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new pj7(s1, (byte) 13));
        }
        s1.d3(0, 0, 100, true, null);
        if (s1.s.isEmpty() && !TextUtils.isEmpty(s1.z3)) {
            TLRPC.TL_help_getRecentMeUrls tL_help_getRecentMeUrls = new TLRPC.TL_help_getRecentMeUrls();
            tL_help_getRecentMeUrls.referer = s1.z3;
            s1.getConnectionsManager().sendRequest(tL_help_getRecentMeUrls, new pj7(s1, (byte) 6));
        }
        s1.o3(0, ztc.h(i).f(), false);
        gz2.r(i).f();
        l47.d0(i).w(false);
        cm.g3(new pi3(k5Var, b), 200L);
        Iterator it = s1.E3.iterator();
        while (it.hasNext()) {
            l47.d0(i).e1((String) it.next(), true, true);
        }
        zArr[i] = true;
    }

    public static void J3(zw1 zw1Var, ug7 ug7Var) {
        if (ug7Var == null || !ug7Var.v2()) {
            return;
        }
        try {
            CharSequence charSequence = !TextUtils.isEmpty(ug7Var.z) ? ug7Var.z : ug7Var.v;
            CharSequence y1 = cm.y1(charSequence, ug7Var.a2, null);
            if (y1 instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) y1;
                bw4[] bw4VarArr = (bw4[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bw4.class);
                if (bw4VarArr.length > 0) {
                    int spanStart = spannableStringBuilder.getSpanStart(bw4VarArr[0]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(bw4VarArr[0]);
                    for (int i = 1; i < bw4VarArr.length; i++) {
                        int spanStart2 = spannableStringBuilder.getSpanStart(bw4VarArr[i]);
                        int spanStart3 = spannableStringBuilder.getSpanStart(bw4VarArr[i]);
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
                    zw1Var.Rb(ug7Var.M1(), spanStart, charSequence.subSequence(spanStart, spanEnd).toString());
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public static yk3 u3(ap3 ap3Var) {
        xo3 xo3Var = ap3Var.a;
        for (int i = 0; i < xo3Var.getChildCount(); i++) {
            View childAt = xo3Var.getChildAt(i);
            if (childAt instanceof yk3) {
                yk3 yk3Var = (yk3) childAt;
                if (yk3Var.V()) {
                    return yk3Var;
                }
            }
        }
        return null;
    }

    public final float A3() {
        tn3 tn3Var = this.K3;
        if (tn3Var == null || !tn3Var.c()) {
            return 0.0f;
        }
        return this.K3.e;
    }

    public final void A4() {
        ep7.s1(this.currentAccount).w4(0L, "PREMIUM_CHRISTMAS");
        z5();
        w41 G = d51.b0(this).G(R.raw.gift, 4, on6.M0(2131753317, null));
        G.j = 5000;
        G.j();
    }

    public final void A5() {
        mca mcaVar;
        xo3 xo3Var;
        try {
            jn3 jn3Var = this.G1;
            if (jn3Var != null && jn3Var.getEditField() != null) {
                this.G1.getEditField().setCursorColor(getThemedColor(j6c.He));
            }
            NumberTextView numberTextView = this.m1;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(j6c.s8));
            }
            po3 po3Var = this.D0;
            int i = 0;
            if (po3Var != null && (po3Var.getSelectorDrawable() instanceof GradientDrawable)) {
                a aVar = this.actionBar;
                ((GradientDrawable) this.D0.getSelectorDrawable()).setColor(getThemedColor(aVar != null && aVar.B() ? j6c.pi : j6c.E8));
                this.D0.invalidate();
            }
            a aVar2 = this.actionBar;
            if (aVar2 != null) {
                if (this.b3 != 0 || this.d3 != 0) {
                    aVar2.O(getThemedColor(j6c.K8), false);
                    this.actionBar.O(getThemedColor(j6c.L8), true);
                }
                if (this.actionBar.B()) {
                    this.actionBar.setActionModeOverrideColor(getThemedColor(j6c.X5));
                }
                G5();
            }
            if (this.i0 != null) {
                while (true) {
                    ap3[] ap3VarArr = this.i0;
                    if (i >= ap3VarArr.length) {
                        break;
                    }
                    ap3 ap3Var = ap3VarArr[i];
                    if (ap3Var != null && (xo3Var = ap3Var.a) != null) {
                        xo3Var.setGlowColor(getThemedColor(j6c.X5));
                    }
                    i++;
                }
            }
            io3 io3Var = this.G0;
            if (io3Var != null && (mcaVar = io3Var.e0) != null) {
                mcaVar.setGlowColor(getThemedColor(j6c.X5));
            }
            ln3 ln3Var = this.H1;
            if (ln3Var != null) {
                ln3Var.setScrimViewBackgroundColor(getThemedColor(j6c.X5));
            }
            pr5 pr5Var = this.t0;
            if (pr5Var != null) {
                pr5Var.i(getThemedColor(j6c.oj));
            }
            pr5 pr5Var2 = this.u0;
            if (pr5Var2 != null) {
                pr5Var2.i(getThemedColor(j6c.oj));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final float B3() {
        return -cm.X1(this.b.e, cm.M(4.0f), cm.M(48.0f));
    }

    public final /* synthetic */ void B4() {
        ep7.s1(this.currentAccount).w4(0L, "PREMIUM_RESTORE");
        z5();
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
    public final void B5(boolean z, boolean z2) {
        ?? r5;
        int K0;
        ko7 ko7Var;
        boolean z3;
        Object[] objArr;
        boolean z4;
        boolean z5;
        if (this.D0 == null || this.inPreviewMode || this.v3) {
            return;
        }
        tn3 tn3Var = this.K3;
        if (tn3Var == null || !tn3Var.c()) {
            y56 y56Var = this.P0;
            String str = null;
            if (y56Var != null) {
                y56Var.v();
                this.P0 = null;
            }
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            fo0 fo0Var = this.r;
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
                        gn3 gn3Var = this.i0[0].d;
                        gn3Var.h = 0;
                        gn3Var.f();
                        ap3 ap3Var = this.i0[0];
                        ap3Var.s = this.W0;
                        ap3Var.d.f();
                    }
                    this.i0[1].setVisibility(8);
                    ap3 ap3Var2 = this.i0[1];
                    ap3Var2.h = 0;
                    gn3 gn3Var2 = ap3Var2.d;
                    gn3Var2.h = 0;
                    gn3Var2.f();
                    ap3 ap3Var3 = this.i0[1];
                    ap3Var3.s = this.W0;
                    ap3Var3.d.f();
                    this.x = false;
                    if (this.fragmentView != null) {
                        boolean z7 = (this.isPaused || this.a4 != null) ? false : z2;
                        if (!this.v3) {
                            fo0Var.a(false, z7);
                        }
                    }
                    int i = 0;
                    while (true) {
                        ap3[] ap3VarArr = this.i0;
                        if (i >= ap3VarArr.length) {
                            break;
                        }
                        ap3 ap3Var4 = ap3VarArr[i];
                        if (ap3Var4.s == 0 && ap3Var4.w == 2 && F3() && ((K0 = this.i0[i].c.K0()) == 0 || K0 == 1)) {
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
                        fo0Var.a(this.x, z9);
                    }
                }
                int currentTabId = this.D0.getCurrentTabId();
                int currentTabStableId = this.D0.getCurrentTabStableId();
                if (currentTabId == this.D0.getDefaultTabId() || currentTabId < T0.size()) {
                    objArr = false;
                } else {
                    this.D0.P = -1;
                    objArr = true;
                }
                po3 po3Var = this.D0;
                po3Var.h.clear();
                po3Var.o0.clear();
                po3Var.q0.clear();
                po3Var.r0.clear();
                po3Var.s0.clear();
                po3Var.t0.clear();
                po3Var.Q = 0;
                int size2 = T0.size();
                int i2 = 0;
                while (i2 < size2) {
                    if (((ko7) T0.get(i2)).d()) {
                        this.D0.b(i2, 0, on6.M0(2131750766, str), null, false, true, ((ko7) T0.get(i2)).p);
                        z5 = z6;
                    } else {
                        ko7 ko7Var2 = (ko7) T0.get(i2);
                        z5 = z6;
                        this.D0.b(i2, ko7Var2.o, ko7Var2.b, ko7Var2.c, ko7Var2.n, false, ((ko7) T0.get(i2)).p);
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
                            po3 po3Var2 = this.D0;
                            if (po3Var2.k(po3Var2.p0.get(currentTabId, -1))) {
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
                    ap3[] ap3VarArr2 = this.i0;
                    if (i3 >= ap3VarArr2.length) {
                        break;
                    }
                    if (ap3VarArr2[i3].h >= T0.size()) {
                        this.i0[i3].h = T0.size() - 1;
                    }
                    this.i0[i3].a.setScrollingTouchSlop(1);
                    i3++;
                }
                po3 po3Var3 = this.D0;
                po3Var3.J.setItemAnimator(z8 ? po3Var3.x0 : null);
                po3Var3.M.f();
                if (isEmpty) {
                    w5(z10);
                }
                po3 po3Var4 = this.D0;
                int currentTabId2 = po3Var4.getCurrentTabId();
                ArrayList arrayList = po3Var4.h;
                int i4 = 0;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        z4 = false;
                        break;
                    } else {
                        if (((sn4) arrayList.get(i4)).a == currentTabId2) {
                            z4 = ((sn4) arrayList.get(i4)).f;
                            break;
                        }
                        i4++;
                    }
                }
                if (z4) {
                    po3 po3Var5 = this.D0;
                    ArrayList arrayList2 = po3Var5.h;
                    if (!arrayList2.isEmpty()) {
                        r5 = 0;
                        po3Var5.i((sn4) arrayList2.get(0), 0);
                    }
                }
                r5 = 0;
            } else {
                r5 = 0;
            }
            y5(r5);
            int i5 = this.i0[r5].s;
            if ((i5 == 7 || i5 == 8) && (ko7Var = getMessagesController().Q[i5 - 7]) != null) {
                for (int i6 = 0; i6 < T0.size(); i6++) {
                    ko7 ko7Var3 = (ko7) T0.get(i6);
                    if (ko7Var3 == null || ko7Var3.a != ko7Var.a) {
                    }
                }
                z3 = false;
                w5(false);
                O5(-1, this.D0.getVisibility() != 0 ? z3 : true);
            }
            z3 = false;
            O5(-1, this.D0.getVisibility() != 0 ? z3 : true);
        }
    }

    public final vnb C3() {
        return getMessagesController().O1();
    }

    public final /* synthetic */ void C4() {
        ep7.s1(this.currentAccount).w4(0L, this.F3 ? "PREMIUM_UPGRADE" : "PREMIUM_ANNUAL");
        z5();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C5(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2, boolean z3) {
        io3 io3Var;
        boolean z4;
        o3d o3dVar;
        if (!this.v3 || this.q2 || (io3Var = this.G0) == null) {
            return;
        }
        ArrayList<hp4> currentSearchFilters = io3Var.getCurrentSearchFilters();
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
                this.f0.K1(arrayList, arrayList2, z2);
                z4 = true;
                if (!z4) {
                    this.f0.K1(null, null, false);
                }
                if (!z3) {
                    this.f0.getAdapter().f();
                }
                o3dVar = this.e0;
                if (o3dVar != null) {
                    o3dVar.c(z4, true);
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
        o3dVar = this.e0;
        if (o3dVar != null) {
        }
        this.f0.setEnabled(z4);
        this.s.a(z4, true);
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
            uo3 uo3Var = (uo3) this.fragmentView;
            uo3Var.removeView(undoViewArr[0]);
            uo3Var.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final /* synthetic */ void D4() {
        ep7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
        z5();
    }

    public final void D5() {
        float f = (((-this.p4) - this.s4) - this.z1) - this.A1;
        sx4 sx4Var = this.x0;
        if (sx4Var != null) {
            sx4Var.setTranslationY(f);
        }
        sx4 sx4Var2 = this.y0;
        if (sx4Var2 != null) {
            sx4Var2.setTranslationY(f - cm.M(52.0f));
            pr5 pr5Var = this.t0;
            if (pr5Var != null) {
                pr5Var.setTranslationY(f - cm.M(52.0f));
            }
        }
    }

    @Override // hv6
    public final ca5 E() {
        return this.w4;
    }

    public final ko7 E3() {
        ap3[] ap3VarArr = this.i0;
        if (ap3VarArr != null && ap3VarArr[0] != null) {
            ArrayList T0 = getMessagesController().T0();
            int i = this.X3;
            if (i < 0) {
                i = this.i0[0].h;
            }
            if (i >= 0 && i < T0.size()) {
                return (ko7) T0.get(i);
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
        ap3 ap3Var;
        if (this.W0 != 0) {
            return;
        }
        lm3 lm3Var = this.T3;
        cm.r(lm3Var);
        cm.g3(lm3Var, 500L);
        ap3[] ap3VarArr = this.i0;
        ActionBarLayout actionBarLayout = null;
        int i5 = 0;
        xo3 xo3Var = (ap3VarArr == null || (ap3Var = ap3VarArr[0]) == null) ? null : ap3Var.a;
        if (cm.R1() && (getParentActivity() instanceof LaunchActivity)) {
            actionBarLayout = ((LaunchActivity) getParentActivity()).u0;
        }
        zpa zpaVar = this.S3;
        if (xo3Var != null && !this.v3 && xo3Var.getScrollState() == 0) {
            zh4 zh4Var = qh4.a;
            if (getParentLayout() != null) {
                for (e eVar : getParentLayout().getFragmentStack()) {
                    if ((eVar instanceof iv6) && ((iv6) eVar).j0() == this) {
                        e = qh4.e(eVar) && !qh4.b(this);
                        if (e && (actionBarLayout == null || actionBarLayout.getLastFragment() == null)) {
                            ArrayList arrayList = new ArrayList();
                            float paddingTop = xo3Var.getPaddingTop() + this.R;
                            float height = xo3Var.getHeight() - xo3Var.getPaddingBottom();
                            i = 0;
                            while (i < xo3Var.getChildCount()) {
                                View childAt = xo3Var.getChildAt(i);
                                if ((childAt instanceof yk3) && childAt.getY() >= paddingTop && childAt.getY() + childAt.getHeight() <= height) {
                                    long dialogId = ((yk3) childAt).getDialogId();
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(dialogId);
                                    if (dialog != null && dialog.unread_count > 0) {
                                        f = height;
                                        if (dg2.V(getMessagesController().M0(Long.valueOf(-dialogId)))) {
                                            int i6 = dialog.top_message;
                                            ArrayList arrayList2 = (ArrayList) getMessagesController().X.f(dialogId);
                                            if (arrayList2 != null) {
                                                int size2 = arrayList2.size();
                                                int i7 = i5;
                                                while (i7 < size2) {
                                                    Object obj = arrayList2.get(i7);
                                                    i7++;
                                                    ug7 ug7Var = (ug7) obj;
                                                    if (ug7Var.f1() > 0) {
                                                        i4 = i5;
                                                        i6 = Math.min(i6, ug7Var.f1());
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
                            Object obj2 = zpaVar.b;
                            long uptimeMillis = SystemClock.uptimeMillis();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            size = arrayList.size();
                            i2 = i8;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                long[] jArr2 = (long[]) obj3;
                                long[] jArr3 = (long[]) ((LinkedHashMap) zpaVar.e).remove(jArr2[i8] + ":" + jArr2[1]);
                                if (jArr3 != null && jArr3[2] != jArr2[2]) {
                                    zpaVar.p(uptimeMillis, jArr3);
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
                            zpaVar.P();
                            zpaVar.e = linkedHashMap;
                            return;
                        }
                    }
                }
            }
            e = qh4.e(this);
            if (e) {
                ArrayList arrayList3 = new ArrayList();
                float paddingTop2 = xo3Var.getPaddingTop() + this.R;
                float height2 = xo3Var.getHeight() - xo3Var.getPaddingBottom();
                i = 0;
                while (i < xo3Var.getChildCount()) {
                }
                int i82 = i5;
                Object obj22 = zpaVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                size = arrayList3.size();
                i2 = i82;
                while (i2 < size) {
                }
                zpaVar.P();
                zpaVar.e = linkedHashMap2;
                return;
            }
        }
        zpaVar.P();
    }

    public final void E5(boolean z) {
        boolean z2 = this.q2;
        boolean z3 = (!z2 || this.W0 == 10) && this.b3 == 0 && this.d3 == 0 && !this.inPreviewMode && (!this.o2 || z2) && !this.d4;
        sx4 sx4Var = this.x0;
        if (sx4Var != null) {
            sx4Var.e(z3, z);
        }
        sx4 sx4Var2 = this.y0;
        if (sx4Var2 != null) {
            sx4Var2.e(z3, z);
        }
    }

    public final boolean F3() {
        if (this.q2 || this.W0 != 0 || this.d3 != 0 || this.b3 != 0) {
            return false;
        }
        ep7 messagesController = getMessagesController();
        messagesController.getClass();
        return hwa.m1 && messagesController.W.f(2305843009213693953L) != null;
    }

    public final void F5(boolean z, boolean z2) {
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
                        if (getFileLoader().U(((ug7) getDownloadController().K.get(i)).T0())) {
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
                boolean z4 = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).getBoolean("proxy_enabled", false);
                int i2 = this.i2;
                boolean z5 = i2 == 3 || i2 == 5;
                this.s0.setSubtext(on6.M0(z4 ? z5 ? 2131748290 : 2131748289 : 2131748288, null));
                this.r0.b(z4, z5, z);
            }
        }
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
        if ((!this.actionBar.B() || this.actionBar.C(null)) && P4(this.i0[0], dialog)) {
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
        if (getMessagesController().v2(j2) || getMessagesController().C2(j2)) {
            ep7 messagesController = getMessagesController();
            sr7 messagesStorage = messagesController.getMessagesStorage();
            fm7 fm7Var = new fm7(messagesController, j2);
            iu3 iu3Var = messagesStorage.a;
            ei2 ei2Var = new ei2((Object) messagesStorage, j2, (Object) fm7Var, (byte) 5);
            j2 = j2;
            iu3Var.b(ei2Var);
        }
        getMessagesController().w3(j2, 0L);
        ep7 messagesController2 = getMessagesController();
        int i5 = dialog.top_message;
        messagesController2.r3(j2, i5, i5, dialog.last_message_date, false, 0L, 0, true, 0);
        if (i4 >= 0) {
            this.W1.remove(i4);
            this.i0[0].y.D();
            this.i0[0].b(true);
        }
    }

    public final void G5() {
        if (!this.x3 || this.actionBar == null) {
            return;
        }
        int themedColor = getThemedColor((this.b3 == 0 && this.d3 == 0) ? j6c.p8 : j6c.I8);
        a aVar = this.actionBar;
        int i = j6c.s8;
        aVar.J(lq2.f(this.C1, themedColor, getThemedColor(i)), false);
        this.actionBar.J(lq2.f(this.C1, getThemedColor(i), getThemedColor(i)), true);
        this.actionBar.I(lq2.f(this.C1, getThemedColor((this.b3 == 0 && this.d3 == 0) ? j6c.n8 : j6c.H8), getThemedColor(j6c.t8)), false);
    }

    @Override // us4
    public final List H() {
        return Arrays.asList(new ts4(on6.M0(2131751607, null)), new ts4(on6.M0(2131752035, null), new bm3(this, (byte) 28)), new ts4(on6.M0(2131751608, null), new bm3(this, (byte) 29)));
    }

    public final boolean H2(long j, View view) {
        if (this.q2 && getMessagesController().v2(j)) {
            return false;
        }
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.N2;
        if (arrayList.contains(valueOf)) {
            arrayList.remove(Long.valueOf(j));
            if (view instanceof yk3) {
                ((yk3) view).b0(false, true);
            } else if (view instanceof cb9) {
                ((cb9) view).w(false, true);
            }
            return false;
        }
        arrayList.add(Long.valueOf(j));
        if (view instanceof yk3) {
            ((yk3) view).b0(true, true);
        } else if (view instanceof cb9) {
            ((cb9) view).w(true, true);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H3(boolean z) {
        boolean z2;
        this.actionBar.A();
        this.N2.clear();
        af0 af0Var = this.j1;
        if (af0Var != null) {
            af0Var.c(true, 0.0f);
        }
        po3 po3Var = this.D0;
        if (po3Var != null) {
            po3Var.c(j6c.E8, j6c.C8, j6c.D8, j6c.F8, j6c.X5);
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
            ap3[] ap3VarArr = this.i0;
            if (i >= ap3VarArr.length) {
                break;
            }
            ap3 ap3Var = ap3VarArr[i];
            if (ap3Var != null) {
                ap3Var.a.O0(true);
            }
            i++;
        }
        float max = Math.max(0.0f, cm.M((this.O ? 81 : 0) + 48) + this.R);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z3, 0.0f);
        this.A3 = ofFloat;
        ofFloat.addUpdateListener(new pm3(this, max, (byte) 1));
        this.A3.addListener(new co3(this, max, b));
        this.A3.setInterpolator(i83.f);
        this.A3.setDuration(200L);
        this.A3.start();
        this.d1 = false;
        ArrayList arrayList = this.f1;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            for (int size = arrayList.size(); i2 < size; size = size) {
                ko7 ko7Var = (ko7) arrayList.get(i2);
                bn4.H0(ko7Var, ko7Var.g, ko7Var.b, ko7Var.c, ko7Var.n, ko7Var.m, ko7Var.h, ko7Var.i, ko7Var.j, false, false, true, true, false, this, null);
                i2++;
                arrayList = arrayList;
            }
            arrayList.clear();
        }
        if (this.e1) {
            getMessagesController().y4(this.b3, 0L, null);
            z2 = 0;
            this.e1 = false;
        } else {
            z2 = 0;
        }
        y5(true);
        if (this.i0 != null) {
            int i3 = z2;
            while (true) {
                ap3[] ap3VarArr2 = this.i0;
                if (i3 >= ap3VarArr2.length) {
                    break;
                }
                ap3VarArr2[i3].d.L = z2;
                i3++;
            }
        }
        int i4 = ep7.z5;
        int i5 = z2;
        if (z) {
            i5 = TLObject.FLAG_13;
        }
        P5(196608 | i5, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r1.booleanValue() == (dg2.K(r6, false) != null)) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H4(TLRPC.Chat chat, TLRPC.User user) {
        Boolean bool;
        Boolean bool2;
        if (chat != null) {
            boolean V = dg2.V(chat);
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (V == (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) && (((bool = requestPeerType.creator) == null || !bool.booleanValue() || chat.creator) && ((bool2 = this.K.bot_participant) == null || !bool2.booleanValue() || getMessagesController().z2(chat, user) || dg2.b(chat)))) {
                Boolean bool3 = this.K.has_username;
                if (bool3 != null) {
                }
                Boolean bool4 = this.K.forum;
                if ((bool4 == null || bool4.booleanValue() == dg2.c0(chat)) && ((this.K.user_admin_rights == null || getMessagesController().C3(chat, getUserConfig().f(), this.K.user_admin_rights)) && (this.K.bot_admin_rights == null || getMessagesController().C3(chat, user, this.K.bot_admin_rights) || dg2.w(4, chat)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void H5() {
        cwa cwaVar;
        jn3 jn3Var = this.G1;
        ArrayList arrayList = this.N2;
        if (jn3Var == null) {
            if (this.W0 == 10) {
                I3(arrayList.isEmpty());
                return;
            }
            return;
        }
        this.n.a(!arrayList.isEmpty(), true);
        I5();
        if (arrayList.isEmpty()) {
            String M0 = on6.M0((this.W0 == 3 && this.k2 == null) ? 2131750529 : 2131745267, null);
            boolean z = this.Z3;
            boolean isEmpty = arrayList.isEmpty();
            a aVar = this.actionBar;
            if (z == isEmpty) {
                aVar.setTitle(M0);
            } else {
                aVar.Q(M0, true, 350L, i83.h);
            }
            if (this.G1.getTag() != null) {
                this.G1.Q0(false, false, false);
                this.G1.V();
                this.G1.setTag(null);
                this.fragmentView.requestLayout();
            }
        } else {
            if (this.G1.getTag() == null) {
                if (!G3() && this.J2 == null) {
                    this.G1.setFieldText("");
                }
                this.G1.setTag(1);
                if (!this.f4 && (cwaVar = this.L2) != null) {
                    this.f4 = true;
                    String M02 = on6.M0(2131745027, null);
                    cwaVar.j();
                    cwaVar.J = M02;
                    ((t3b) cwaVar.a[0].f).l(M02, false);
                    cla claVar = new cla(cwaVar, (byte) 11);
                    cwaVar.K = claVar;
                    cm.g3(claVar, 1000L);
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
                long M1 = getMessagesController().M1(longValue);
                if (M1 <= 0 && longValue > 0) {
                    M1 = gl3.j(getMessagesController().P2(longValue));
                }
                j += M1;
            }
            this.H1.i(i, j, true);
            this.G1.K2();
            boolean z2 = this.Z3;
            boolean isEmpty2 = arrayList.isEmpty();
            a aVar2 = this.actionBar;
            if (z2 == isEmpty2) {
                aVar2.setTitle(on6.G(arrayList.size(), "Recipient", new Object[0]));
            } else {
                aVar2.Q(on6.G(arrayList.size(), "Recipient", new Object[0]), false, 350L, i83.h);
            }
        }
        this.Z3 = arrayList.isEmpty();
    }

    public final void I2(hp4 hp4Var) {
        io3 io3Var;
        if (!this.v3 || (io3Var = this.G0) == null) {
            return;
        }
        ArrayList arrayList = io3Var.G0;
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (hp4Var.b((hp4) arrayList.get(i))) {
                    return;
                }
            }
        }
        arrayList.add(hp4Var);
        oo3 oo3Var = this.b0;
        oo3Var.K.add(hp4Var);
        oo3Var.N = r1.size() - 1;
        oo3Var.f();
        this.b0.r.getText().clear();
        C5(true, null, null, false, true);
    }

    public final void I3(boolean z) {
        if (this.K3.c()) {
            z = true;
        }
        if (z && this.g2) {
            return;
        }
        this.d4 = z;
        E5(true);
        if (z) {
            pr5 pr5Var = this.t0;
            if (pr5Var != null) {
                pr5Var.f(true);
            }
            pr5 pr5Var2 = this.u0;
            if (pr5Var2 != null) {
                pr5Var2.f(true);
            }
        }
    }

    public final boolean I4(TLRPC.User user) {
        TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) this.K;
        if (user == null || muc.B(user) || muc.z(user)) {
            return false;
        }
        Boolean bool = tL_requestPeerTypeUser.bot;
        if (bool != null && bool.booleanValue() != user.bot) {
            return false;
        }
        Boolean bool2 = tL_requestPeerTypeUser.premium;
        return bool2 == null || bool2.booleanValue() == user.premium;
    }

    public final void I5() {
        cwa cwaVar = this.L2;
        if (cwaVar != null) {
            int i = this.currentAccount;
            cwaVar.h(i);
            cwaVar.d = ztc.h(k5.a(i).a).e();
            ArrayList arrayList = cwaVar.f;
            arrayList.clear();
            ArrayList arrayList2 = this.N2;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            v14 v14Var = cwaVar.a[0];
            if (cwaVar.b == 1) {
                ((t3b) v14Var.e).l(cwaVar.c(v14Var), false);
            }
        }
    }

    public final void J2(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            ArrayList arrayList = new ArrayList();
            byte b = 1;
            if (this.b3 == 0 && this.d3 == 0 && Build.VERSION.SDK_INT >= 33 && e38.y0(parentActivity)) {
                if (z) {
                    showDialog(new e38(parentActivity, !uhf.a(), new mm3(parentActivity, b)));
                    return;
                }
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
            if (getUserConfig().Y && this.Z1 && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (z) {
                    ee eeVar = ek.v(parentActivity, new am3(this, b)).a;
                    this.Y1 = eeVar;
                    showDialog(eeVar);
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
            } else if ((i <= 28 || g31.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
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
        jz0 i = wz8.i(getParentActivity(), false, 1, null);
        boolean z = getMessagesStorage().P != 0;
        int[] iArr = {z ? R.drawable.msg_markread : 0, hwa.m1 ? R.drawable.chats_pin : R.drawable.chats_unpin};
        CharSequence[] charSequenceArr = {z ? on6.M0(2131748364, null) : null, on6.M0(hwa.m1 ? 2131746852 : 2131749009, null)};
        i40 i40Var = new i40(this, b);
        i.O = charSequenceArr;
        i.P = iArr;
        i.N = i40Var;
        showDialog(i);
    }

    public final void J5(boolean z) {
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
            ug7 ug7Var = (ug7) obj;
            if (ug7Var.F0() != null && ug7Var.F0().size >= 157286400) {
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
            ug7 ug7Var2 = (ug7) obj2;
            if (ug7Var2.F0() != null && ug7Var2.F0().size >= 157286400) {
                z2 = true;
                break;
            }
        }
        if (!getUserConfig().p() && !getMessagesController().N3() && z2 && z) {
            z3 = true;
        }
        this.d.a(z3, true);
    }

    public final void K2(CharSequence charSequence) {
        if (this.G1 != null) {
            if (this.I2 == null && this.J2 == null && this.K2 == null) {
                return;
            }
            if (this.L2 == null) {
                cwa cwaVar = new cwa(getParentActivity(), getResourceProvider());
                this.L2 = cwaVar;
                byte b = 11;
                cwaVar.setLayoutClickListener(new gm3(this, b));
                this.L2.setOnModeChangeListener(new hm3(this, b));
                jn3 jn3Var = this.G1;
                cwa cwaVar2 = this.L2;
                if (cwaVar2 == null) {
                    jn3Var.getClass();
                } else {
                    jn3Var.y2 = cwaVar2;
                    jn3Var.addView(cwaVar2, 0, zdf.e(-1, 48, 51));
                    jn3Var.Y3 = false;
                    jn3Var.T();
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
                    cwa cwaVar3 = this.L2;
                    cwaVar3.g(this.currentAccount);
                    if (!str.isEmpty()) {
                        cwaVar3.e(str, true);
                    }
                } else {
                    CharSequence charSequence2 = this.K2;
                    if (charSequence2 != null) {
                        cwa cwaVar4 = this.L2;
                        cwaVar4.g(this.currentAccount);
                        if (charSequence2.length() > 0) {
                            cwaVar4.e(charSequence2, true);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(charSequence)) {
                this.G1.setFieldText(charSequence);
            }
            this.G1.setOverrideHint(on6.M0(G3() ? 2131754447 : 2131745060, null));
            Y2();
            if (this.L2.getMode() != 0) {
                this.G1.o2(false, false);
            }
            I5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K3(int i) {
        jw3 jw3Var;
        if (Build.VERSION.SDK_INT < 31 || (jw3Var = this.u4) == null) {
            return;
        }
        if (dfe.a(i, 4)) {
            int M = cm.M(48.0f);
            int measuredHeight = (this.fragmentView.getMeasuredHeight() - this.p4) - cm.M(8.0f);
            int M2 = measuredHeight - cm.M(56.0f);
            int M3 = cm.M(this.O ? 81.0f : 0.0f) + cm.M(48.0f) + this.actionBar.getMeasuredHeight();
            po3 po3Var = this.D0;
            boolean z = false;
            int measuredHeight2 = M3 + ((po3Var == null || po3Var.getVisibility() != 0) ? 0 : this.D0.getMeasuredHeight());
            ep3 ep3Var = this.O1;
            int sumHeightOfAllVisibleChild = measuredHeight2 + ((ep3Var == null || ep3Var.getVisibility() != 0) ? 0 : this.O1.getSumHeightOfAllVisibleChild()) + ((int) this.R);
            int measuredHeight3 = this.actionBar.getMeasuredHeight();
            this.E4.set(0.0f, -M, this.fragmentView.getMeasuredWidth(), cm.X1(this.b.e, sumHeightOfAllVisibleChild, cm.M(30.0f) + measuredHeight3 + (this.d0 != null ? r8.getMeasuredHeight() : 0)) + M);
            boolean z2 = this.a0;
            RectF rectF = this.F4;
            if (z2) {
                rectF.set(0.0f, M2, this.fragmentView.getMeasuredWidth(), measuredHeight);
                rectF.inset(0.0f, fk6.e(262144) ? 0.0f : -cm.M(48.0f));
            } else {
                if (this.G1 != null && this.D1 != null) {
                    rectF.set(0.0f, this.fragmentView.getMeasuredHeight() - M2(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                    rectF.inset(0.0f, fk6.e(262144) ? 0.0f : -cm.M(48.0f));
                }
                jw3Var.g(z ? 2 : 1, this.D4);
            }
            z = true;
            jw3Var.g(z ? 2 : 1, this.D4);
        }
        jw3Var.e(this.C4, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
    public final void K4(View view, int i, an9 an9Var) {
        an9 an9Var2;
        long j;
        boolean z;
        int i2;
        int i3;
        int i4;
        ug7 ug7Var;
        long j2;
        long j3;
        wda wdaVar;
        tn3 tn3Var;
        long j4;
        long j5;
        int i5;
        ug7 ug7Var2;
        long E;
        long j6;
        long j7;
        TLRPC.Chat M0;
        boolean z2;
        io3 io3Var;
        int i6;
        Object J;
        int indexOf;
        long j8;
        long j9;
        int i7;
        if (getParentActivity() != null) {
            boolean z3 = an9Var instanceof mp3;
            if (z3) {
                mp3 mp3Var = (mp3) an9Var;
                int i8 = mp3Var.h;
                if (i8 == 7 || i8 == 8) {
                    ko7 ko7Var = getMessagesController().Q[i8 == 7 ? (char) 0 : (char) 1];
                    if (ko7Var != null) {
                        i6 = ko7Var.a;
                        J = mp3Var.J(i);
                        if (this.H2 == null && mp3Var.n && an9Var.d(i) == 21) {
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
                                    if (this.actionBar.C(null)) {
                                        return;
                                    }
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("folderId", ((TLRPC.TL_dialogFolder) dialog).folder.id);
                                    presentFragment(new bp3(bundle));
                                    return;
                                }
                                j8 = dialog.id;
                                if (this.actionBar.C(null)) {
                                    p5(j8, view);
                                    return;
                                }
                                an9Var2 = an9Var;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                ug7Var = null;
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
                                        showDialog(new lmb(getParentActivity(), this, tL_inputStickerSetID, null, null, null));
                                        return;
                                    }
                                    return;
                                }
                                TLRPC.TL_recentMeUrlChatInvite tL_recentMeUrlChatInvite = (TLRPC.TL_recentMeUrlChatInvite) J;
                                an9Var2 = an9Var;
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
                                    showDialog(new d86(getParentActivity(), chatInvite, str, this, null));
                                    return;
                                }
                                if (dg2.T(chat)) {
                                    chat = chatInvite.chat;
                                }
                                String str2 = tL_recentMeUrlChatInvite.url;
                                indexOf = str2.indexOf(47);
                                if (indexOf > 0) {
                                }
                                showDialog(new d86(getParentActivity(), chatInvite, str2, this, null));
                                return;
                                i7 = 0;
                                i2 = i7;
                                z = false;
                                i3 = 0;
                                ug7Var = null;
                                i4 = i6;
                                j3 = j8;
                                j2 = 0;
                                j = 0;
                            }
                            j8 = -j9;
                        } else {
                            j8 = ((TLRPC.User) J).id;
                        }
                        an9Var2 = an9Var;
                        i7 = 0;
                        i2 = i7;
                        z = false;
                        i3 = 0;
                        ug7Var = null;
                        i4 = i6;
                        j3 = j8;
                        j2 = 0;
                        j = 0;
                    }
                }
                i6 = 0;
                J = mp3Var.J(i);
                if (this.H2 == null) {
                }
                if (J instanceof TLRPC.User) {
                }
                an9Var2 = an9Var;
                i7 = 0;
                i2 = i7;
                z = false;
                i3 = 0;
                ug7Var = null;
                i4 = i6;
                j3 = j8;
                j2 = 0;
                j = 0;
            } else {
                an9Var2 = an9Var;
                io3 io3Var2 = this.G0;
                if (io3Var2 == null || an9Var2 != (wdaVar = io3Var2.h0)) {
                    j = 0;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    ug7Var = null;
                    j2 = 0;
                    j3 = 0;
                } else {
                    Object I = wdaVar.I(i);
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
                        E = gl3.E(encryptedChat.id);
                        if (!this.q2) {
                            this.b2 = E;
                            this.c2 = encryptedChat;
                        }
                    } else {
                        if (I instanceof ug7) {
                            ug7Var2 = (ug7) I;
                            long B0 = ug7.B0(ug7Var2.k);
                            int f1 = ug7Var2.f1();
                            j = 0;
                            j5 = dg2.c0(getMessagesController().M0(Long.valueOf(-B0))) ? ug7.e2(ug7Var2.K1, ug7Var2.k, true, false) : 0L;
                            io3 io3Var3 = this.G0;
                            if (io3Var3 != null) {
                                wda wdaVar2 = io3Var3.h0;
                                wdaVar2.n0.a(wdaVar2.d0);
                            }
                            i5 = f1;
                            j4 = B0;
                        } else {
                            j = 0;
                            if (I instanceof String) {
                                String str3 = (String) I;
                                io3 io3Var4 = this.G0;
                                if (io3Var4 != null && !io3Var4.h0.N.isEmpty()) {
                                    this.b0.r.setText(str3);
                                    this.b0.r.setSelection(str3.length());
                                } else if (!str3.equals("section")) {
                                    jy7 jy7Var = new jy7(this, getParentActivity());
                                    jy7Var.C0(str3, true);
                                    jy7Var.show();
                                }
                            } else if (I instanceof dz2) {
                                dz2 dz2Var = (dz2) I;
                                ek.u(this, dz2Var.i, dz2Var.j, (String) dz2Var.e.get(0));
                            } else if ((I instanceof TLRPC.TL_forumTopic) && (tn3Var = this.K3) != null && (tn3Var.getFragment() instanceof lic)) {
                                j4 = -((lic) this.K3.getFragment()).a;
                                j5 = ((TLRPC.TL_forumTopic) I).id;
                                i5 = 0;
                                ug7Var2 = null;
                            }
                            i5 = 0;
                            ug7Var2 = null;
                            j5 = 0;
                            j4 = 0;
                        }
                        if (j4 == j && this.actionBar.B()) {
                            if (this.actionBar.C("search_dialogs_action_mode") && i5 == 0 && !z) {
                                p5(j4, view);
                                return;
                            }
                            return;
                        }
                        j3 = j4;
                        j2 = j5;
                        i4 = 0;
                        i3 = i5;
                        ug7Var = ug7Var2;
                        i2 = 0;
                    }
                    i5 = 0;
                    ug7Var2 = null;
                    j4 = E;
                    j5 = 0;
                    j = 0;
                    if (j4 == j) {
                    }
                    j3 = j4;
                    j2 = j5;
                    i4 = 0;
                    i3 = i5;
                    ug7Var = ug7Var2;
                    i2 = 0;
                }
            }
            if (j3 != j) {
                if (this.q2) {
                    if (Q5(j3)) {
                        if ((!getMessagesController().v2(j3) && !getMessagesController().n2(j3)) || O3(j3)) {
                            ArrayList arrayList = this.N2;
                            if (!arrayList.isEmpty() || (this.W0 == 3 && this.k2 != null)) {
                                if (arrayList.contains(Long.valueOf(j3)) || R2(j3)) {
                                    boolean H2 = H2(j3, view);
                                    io3 io3Var5 = this.G0;
                                    if (io3Var5 != null && an9Var2 == io3Var5.h0) {
                                        this.actionBar.r(true);
                                        t3(j3, H2);
                                    }
                                    H5();
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.r2 && getMessagesController().n2(j3)) {
                            Bundle bundle2 = new Bundle(this.arguments);
                            bundle2.putLong("community_id", -j3);
                            bp3 bp3Var = new bp3(bundle2);
                            bp3Var.c3 = this;
                            bp3Var.H2 = this.H2;
                            presentFragment(bp3Var);
                            return;
                        }
                        if (!this.r2 || ((!getMessagesController().v2(j3) || O3(j3)) && !getMessagesController().C2(j3))) {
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
                        lic licVar = new lic(bundle3);
                        licVar.P0 = this;
                        presentFragment(licVar);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (gl3.B(j3)) {
                    j6 = j2;
                    bundle4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else {
                    j6 = j2;
                    if (gl3.D(j3)) {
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
                    TLObject tLObject = this.c2;
                    if (tLObject != null) {
                        io3 io3Var6 = this.G0;
                        if (io3Var6 != null) {
                            io3Var6.h0.Q(this.b2, tLObject);
                        }
                        this.c2 = null;
                    }
                } else {
                    m3();
                }
                boolean z4 = (on6.a0 || this.o2 || (cm.R1() && i2 != 0) || !fk6.e(64) || this.d3 != j) ? false : true;
                bundle4.putInt("dialog_folder_id", i2);
                bundle4.putInt("dialog_filter_id", i4);
                if (cm.R1() && ((!getMessagesController().v2(j3) || !z4) && this.u2.a == j3 && ((io3Var = this.G0) == null || an9Var2 != io3Var.h0))) {
                    if (getParentActivity() instanceof LaunchActivity) {
                        LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
                        List fragmentStack = launchActivity.u0.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            return;
                        }
                        if (fragmentStack.size() == 1 && (fr1.n(1, fragmentStack) instanceof zw1)) {
                            ((zw1) fr1.n(1, fragmentStack)).na();
                            return;
                        }
                        if (fragmentStack.size() == 2) {
                            launchActivity.u0.j(true, false);
                            return;
                        } else {
                            if (getParentActivity() instanceof LaunchActivity) {
                                e eVar = (e) fragmentStack.get(0);
                                fragmentStack.clear();
                                fragmentStack.add(eVar);
                                launchActivity.u0.V(true, true);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                io3 io3Var7 = this.G0;
                if (io3Var7 != null && io3Var7.E0) {
                    io3Var7.R(false);
                }
                if (j3 == getUserConfig().e() && getMessagesController().V3) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("dialog_id", ztc.h(this.currentAccount).e());
                    bundle5.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                    bundle5.putInt("start_from", 11);
                    e0b e0bVar = this.H0;
                    if (e0bVar == null) {
                        e0bVar = new e0b(this);
                        this.H0 = e0bVar;
                    }
                    presentFragment(new uy6(bundle5, e0bVar));
                    return;
                }
                if (this.s2 != null) {
                    if (getMessagesController().C(bundle4, this, null, null)) {
                        getNotificationCenter().k(v18.s, new Object[0]);
                        zw1 zw1Var = new zw1(bundle4);
                        J3(zw1Var, ug7Var);
                        presentFragment(zw1Var);
                        return;
                    }
                    return;
                }
                this.E3 = true;
                if (getMessagesController().C(bundle4, this, null, null)) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-j3));
                    TLRPC.Dialog S0 = getMessagesController().S0(j3);
                    boolean V = dg2.V(M02);
                    boolean z5 = S0 != null && S0.view_forum_as_messages;
                    int b = (this.d3 == j || M02 == null) ? 0 : ws2.b(this.currentAccount, -M02.id);
                    if (b == 3) {
                        showDialog(new d86(getParentActivity(), M02, null, this, this.resourceProvider));
                        return;
                    }
                    if (b == 4) {
                        xv2.v(null, V ? 2131751889 : 2131751886, d51.b0(this), R.raw.e_hand_2, 36);
                        return;
                    }
                    if (M02 == null || !(((z2 = M02.monoforum) || M02.forum) && j6 == j)) {
                        if (dg2.Y(M02)) {
                            Bundle bundle6 = new Bundle();
                            bundle6.putLong("community_id", M02.id);
                            presentFragment(new bp3(bundle6));
                            return;
                        }
                        zw1 zw1Var2 = new zw1(bundle4);
                        if (j6 != j) {
                            lw4.a(zw1Var2, rr7.a(j3, j6));
                        }
                        if (z3 && gl3.D(j3) && getMessagesController().W.f(j3) == null) {
                            l47 mediaDataController = getMediaDataController();
                            TLRPC.Document document = mediaDataController.C0;
                            mediaDataController.p1();
                            if (document != null) {
                                zw1Var2.ha = document;
                                zw1Var2.ia = true;
                            }
                        }
                        if (cm.R1()) {
                            tn3 tn3Var2 = this.K3;
                            if (tn3Var2.a != null) {
                                tn3Var2.a();
                            }
                        }
                        J3(zw1Var2, ug7Var);
                        presentFragment(zw1Var2);
                        return;
                    }
                    if (z2) {
                        bundle4.putInt("chatMode", 8);
                        bundle4.putBoolean("isSubscriberSuggestions", !dg2.A(this.currentAccount, M02, 24));
                        zw1 zw1Var3 = new zw1(bundle4);
                        J3(zw1Var3, ug7Var);
                        presentFragment(zw1Var3);
                        return;
                    }
                    if (dg2.a(M02)) {
                        zw1 zw1Var4 = new zw1(bundle4);
                        lw4.a(zw1Var4, rr7.a(-M02.id, getMessagesController().d4.getLong(ny6.l(M02.id, "forumlasttopic"), 1L)));
                        presentFragment(zw1Var4);
                        return;
                    }
                    if (!fk6.e(64) || this.d3 != j) {
                        if (!z5) {
                            presentFragment(new lic(bundle4));
                            return;
                        }
                        zw1 zw1Var5 = new zw1(bundle4);
                        J3(zw1Var5, ug7Var);
                        presentFragment(zw1Var5);
                        return;
                    }
                    if (!z4) {
                        if (!z5) {
                            presentFragment(new lic(bundle4));
                            return;
                        }
                        zw1 zw1Var6 = new zw1(bundle4);
                        J3(zw1Var6, ug7Var);
                        presentFragment(zw1Var6);
                        return;
                    }
                    if (this.o2) {
                        return;
                    }
                    if (z5) {
                        zw1 zw1Var7 = new zw1(bundle4);
                        J3(zw1Var7, ug7Var);
                        presentFragment(zw1Var7);
                        return;
                    }
                    tn3 tn3Var3 = this.K3;
                    ao3 ao3Var = tn3Var3.a;
                    if (ao3Var == null || (-ao3Var.a) != j3) {
                        xo3 xo3Var = this.i0[0].a;
                        xo3Var.A3 = 0.0f;
                        xo3Var.B3 = xo3Var.z3;
                        xo3Var.C3 = xo3Var.t3 != 0.0f;
                        ao3 ao3Var2 = new ao3(bundle4);
                        ao3Var2.Q0 = this;
                        final tn3 tn3Var4 = this.K3;
                        aw5 parentLayout = getParentLayout();
                        ro roVar = tn3Var4.n;
                        if (!tn3Var4.r) {
                            tn3Var4.x = parentLayout;
                            ao3Var2.onFragmentCreate();
                            ao3Var2.setInPreviewMode(true);
                            ao3Var2.setParentLayout(parentLayout);
                            View performCreateView = ao3Var2.performCreateView(tn3Var4.getContext());
                            ao3Var2.onResume();
                            tn3Var4.b = performCreateView;
                            tn3Var4.addView(performCreateView);
                            final ao3 ao3Var3 = tn3Var4.a;
                            ylb ylbVar = ao3Var2.e;
                            tn3Var4.c = ylbVar;
                            tn3Var4.addView(ylbVar);
                            tn3Var4.a = ao3Var2;
                            n2a.U = j;
                            n2a.U = -ao3Var2.a;
                            if (ao3Var2.getActionBar() != null) {
                                a actionBar = ao3Var2.getActionBar();
                                tn3Var4.d = actionBar;
                                tn3Var4.addView(actionBar);
                                tn3Var4.d.i1 = new w0a(tn3Var4, (byte) 3);
                            }
                            byte b2 = 13;
                            if (ao3Var3 != null) {
                                final ao3 ao3Var4 = tn3Var4.a;
                                if (hwa.c()) {
                                    j7b j7bVar = tn3Var4.y;
                                    if (j7bVar != null) {
                                        j7bVar.d();
                                    }
                                    ao3Var4.onTransitionAnimationStart(true, false);
                                    tn3Var4.I = ao3Var3;
                                    tn3Var4.w = true;
                                    roVar.d();
                                    j7b j7bVar2 = new j7b(new ns4(0.0f));
                                    tn3Var4.y = j7bVar2;
                                    j7bVar2.m = fr1.k(1000.0f, 400.0f, 1.0f);
                                    n2a.f(ao3Var3, ao3Var4, 0.0f);
                                    tn3Var4.y.b(new z20(tn3Var4, b2));
                                    tn3Var4.y.a(new dy3() { // from class: l2a
                                        @Override // dy3
                                        public final void a(j7b j7bVar3, boolean z6, float f, float f2) {
                                            tn3 tn3Var5 = tn3.this;
                                            if (tn3Var5.y == null) {
                                                return;
                                            }
                                            tn3Var5.y = null;
                                            ao3 ao3Var5 = ao3Var4;
                                            ao3Var5.onTransitionAnimationEnd(true, false);
                                            ao3 ao3Var6 = ao3Var3;
                                            n2a.f(ao3Var6, ao3Var5, 1.0f);
                                            tn3Var5.w = false;
                                            tn3Var5.I = null;
                                            ao3Var6.onPause();
                                            ao3Var6.onFragmentDestroy();
                                            tn3Var5.removeView(ao3Var6.getFragmentView());
                                            tn3Var5.removeView(ao3Var6.getActionBar());
                                            tn3Var5.n.e();
                                        }
                                    });
                                    tn3Var4.y.h();
                                } else {
                                    ao3Var4.onTransitionAnimationStart(true, false);
                                    ao3Var4.onTransitionAnimationEnd(true, false);
                                    n2a.f(ao3Var3, ao3Var4, 1.0f);
                                    tn3Var4.w = false;
                                    tn3Var4.I = null;
                                    ao3Var3.onPause();
                                    ao3Var3.onFragmentDestroy();
                                    tn3Var4.removeView(ao3Var3.getFragmentView());
                                    tn3Var4.removeView(ao3Var3.getActionBar());
                                    roVar.e();
                                }
                            } else if (!tn3Var4.f) {
                                tn3Var4.f = true;
                                if (hwa.c()) {
                                    roVar.d();
                                    tn3Var4.h = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    tn3Var4.e = 0.0f;
                                    tn3Var4.e(true);
                                    tn3Var4.g();
                                    ao3Var2.onTransitionAnimationStart(true, false);
                                    tn3Var4.h.addUpdateListener(new v79(tn3Var4, (byte) 17));
                                    tn3Var4.h.addListener(new sf8(tn3Var4, ao3Var2, b2));
                                    tn3Var4.h.setDuration(250L);
                                    tn3Var4.h.setInterpolator(i83.f);
                                    tn3Var4.h.setStartDelay(hwa.o() >= 2 ? 50L : 150L);
                                    tn3Var4.h.start();
                                } else {
                                    tn3Var4.e(true);
                                    ao3Var2.onTransitionAnimationStart(true, false);
                                    ao3Var2.onTransitionAnimationEnd(true, false);
                                    tn3Var4.e = 1.0f;
                                    tn3Var4.g();
                                    tn3Var4.d(false);
                                }
                            }
                            ao3Var2.setPreviewDelegate(new dp9((Object) tn3Var4, (byte) 12));
                            WeakHashMap weakHashMap = c2d.a;
                            s1d.c(tn3Var4);
                        }
                    } else {
                        tn3Var3.a();
                    }
                    io3 io3Var8 = this.G0;
                    if (io3Var8 != null) {
                        io3Var8.S();
                    }
                }
            }
        }
    }

    public final void K5(TLRPC.User user, boolean z) {
        pm pmVar;
        qn3 qn3Var = this.I0;
        pm pmVar2 = null;
        if (qn3Var != null && (pmVar = qn3Var.e0) != null && qn3Var.u0 != null) {
            Long i = muc.i(user);
            if (i != null) {
                boolean z2 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
                pmVar.j(i.longValue(), z);
                pmVar.m(z2, z);
            } else {
                if (user != null) {
                    ep7.s1(qn3Var.f);
                    if (ep7.F2(user)) {
                        if (qn3Var.R0 == null) {
                            qn3Var.R0 = qn3Var.getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                            qn3Var.R0 = new sl3(cm.M(18.0f), cm.M(18.0f), qn3Var.R0);
                        }
                        Drawable drawable = qn3Var.R0;
                        int i2 = j6c.ii;
                        bp3 bp3Var = qn3Var.i0;
                        m7c.x(qn3Var, drawable, i2, bp3Var != null ? bp3Var.getResourceProvider() : null, PorterDuff.Mode.MULTIPLY);
                        pmVar.g(qn3Var.R0, z);
                        pmVar.m(false, z);
                    }
                }
                pmVar.g(null, z);
                pmVar.m(false, z);
            }
            pmVar.k(Integer.valueOf(qn3Var.f(j6c.ii)));
            qn3Var.d0.invalidate();
        }
        if (this.I3 == null || this.actionBar == null) {
            return;
        }
        Long i3 = muc.i(user);
        this.G3 = null;
        if (i3 != null) {
            boolean z3 = user.emoji_status instanceof TLRPC.TL_emojiStatusCollectible;
            this.I3.j(i3.longValue(), z);
            this.I3.m(z3, z);
            if (z3) {
                this.G3 = Long.valueOf(((TLRPC.TL_emojiStatusCollectible) user.emoji_status).collectible_id);
            }
            this.actionBar.setRightDrawableOnClick(new gm3(this, (byte) 1));
            iia.r(this.currentAccount);
        } else {
            if (user != null) {
                ep7.s1(this.currentAccount);
                if (ep7.F2(user)) {
                    if (this.P3 == null) {
                        this.P3 = getParentActivity().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
                        this.P3 = new go3(cm.M(18.0f), cm.M(18.0f), this.P3);
                    }
                    Drawable drawable2 = this.P3;
                    int themedColor = getThemedColor(j6c.ii);
                    this.H4 = themedColor;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    this.I3.g(this.P3, z);
                    this.I3.m(false, z);
                    this.actionBar.setRightDrawableOnClick(new gm3(this, (byte) 2));
                    iia.r(this.currentAccount);
                }
            }
            this.I3.g(null, z);
            this.I3.m(false, z);
            this.actionBar.setRightDrawableOnClick(null);
        }
        pm pmVar3 = this.I3;
        int i4 = j6c.ii;
        pmVar3.k(Integer.valueOf(getThemedColor(i4)));
        zn znVar = this.J3;
        if (znVar != null) {
            znVar.setColor(getThemedColor(i4));
        }
        vn3 vn3Var = this.Q0;
        if (vn3Var == null || !(vn3Var.getContentView() instanceof iia)) {
            return;
        }
        t3b titleTextView = this.actionBar.getTitleTextView();
        iia iiaVar = (iia) this.Q0.getContentView();
        if (titleTextView != null) {
            Drawable rightDrawable = titleTextView.getRightDrawable();
            pm pmVar4 = this.I3;
            if (rightDrawable == pmVar4) {
                pmVar2 = pmVar4;
            }
        }
        iiaVar.x(pmVar2, titleTextView);
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 1) {
            f3();
            h3();
            k3();
            X2();
            i3();
            oo3 oo3Var = this.b0;
            fo0 fo0Var = this.b;
            oo3Var.setBlurredBackgroundVisibility(fo0Var.e);
            float a = l7f.a(fo0Var.e);
            xf0 xf0Var = this.g3;
            if (xf0Var != null) {
                xf0Var.setScaleX(a);
                this.g3.setScaleY(a);
                this.g3.setAlpha(a);
                this.g3.setVisibility(a > 0.0f ? 0 : 8);
            }
            if (this.z0 != null) {
                float U1 = cm.U1(0.9f, 1.0f, a);
                this.z0.setScaleX(U1);
                this.z0.setScaleY(U1);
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

    public final String L2() {
        ArrayList arrayList = this.N2;
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() >= 3) {
            return on6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
                sb.append(on6.M0(2131745505, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.currentAccount;
                sb.append(size2 == 1 ? gl3.k(i2, longValue) : gl3.r(i2, longValue));
            }
        }
        return on6.a0(null, null, 2131745037, sb.toString());
    }

    public final void L3() {
        this.glassEngine.g();
    }

    public final boolean L4(View view, int i, float f, an9 an9Var) {
        wda wdaVar;
        wda wdaVar2;
        long E;
        if (getParentActivity() != null && !(view instanceof aq3) && an9Var.d(i) != 21) {
            if (!this.actionBar.B() && !cm.R1() && !this.q2 && (view instanceof yk3)) {
                yk3 yk3Var = (yk3) view;
                if (!getMessagesController().v2(yk3Var.getDialogId()) && !this.K3.c() && yk3Var.Y(f)) {
                    return k5(yk3Var);
                }
            }
            tn3 tn3Var = this.K3;
            if (tn3Var == null || !tn3Var.c()) {
                io3 io3Var = this.G0;
                char c = 1;
                if (io3Var != null && an9Var == (wdaVar2 = io3Var.h0)) {
                    Object I = wdaVar2.I(i);
                    io3 io3Var2 = this.G0;
                    if (!io3Var2.h0.R) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = on6.M0(2131752013, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        if (I instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) I;
                            if (chat.monoforum) {
                                eeVar.X = on6.a0("ClearSearchSingleChatAlertText", null, 2131752012, lw4.i(this.currentAccount, chat, false));
                            } else {
                                eeVar.X = on6.a0("ClearSearchSingleChatAlertText", null, 2131752012, chat.title);
                            }
                            E = -chat.id;
                        } else if (I instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) I;
                            if (user.id == getUserConfig().n) {
                                eeVar.X = on6.a0("ClearSearchSingleChatAlertText", null, 2131752012, on6.M0(2131745505, null));
                            } else {
                                eeVar.X = on6.a0("ClearSearchSingleUserAlertText", null, 2131752010, gz2.m(0, user.first_name, user.last_name));
                            }
                            E = user.id;
                        } else if (I instanceof TLRPC.EncryptedChat) {
                            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.EncryptedChat) I).user_id));
                            eeVar.X = on6.a0("ClearSearchSingleUserAlertText", null, 2131752010, gz2.m(0, X1.first_name, X1.last_name));
                            E = gl3.E(r14.id);
                        }
                        alertDialog$Builder.j(on6.M0(2131752014, null), new o22((Object) this, E, (byte) (c == true ? 1 : 0)));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        showDialog(eeVar);
                        TextView textView = (TextView) eeVar.d(-1);
                        if (textView != null) {
                            m7c.X(textView, j6c.k7, getResourceProvider());
                        }
                        return true;
                    }
                    io3Var = io3Var2;
                }
                if (io3Var == null || an9Var != (wdaVar = io3Var.h0)) {
                    Object J = ((mp3) an9Var).J(i);
                    if (J instanceof TLRPC.Dialog) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) J;
                        if (this.q2) {
                            if ((this.W0 == 3 || l3()) && Q5(dialog.id)) {
                                if (this.W0 != 1 || !l3() || !this.r2 || !getMessagesController().v2(dialog.id)) {
                                    H2(dialog.id, view);
                                    H5();
                                    return true;
                                }
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -dialog.id);
                                bundle.putBoolean("for_select", true);
                                bundle.putBoolean("forward_to", true);
                                bundle.putBoolean("bot_share_to", this.W0 == 1);
                                bundle.putBoolean("quote", this.S0);
                                bundle.putBoolean("reply_to", this.R0);
                                lic licVar = new lic(bundle);
                                licVar.P0 = this;
                                presentFragment(licVar);
                                return false;
                            }
                        } else {
                            if (dialog instanceof TLRPC.TL_dialogFolder) {
                                J4(view);
                                return false;
                            }
                            if (!this.actionBar.B() || !P3(dialog)) {
                                p5(dialog.id, view);
                                return true;
                            }
                        }
                    }
                } else {
                    if (this.q2) {
                        K4(view, i, an9Var);
                        return false;
                    }
                    long dialogId = (!(view instanceof cb9) || wdaVar.N(i)) ? 0L : ((cb9) view).getDialogId();
                    if (dialogId != 0) {
                        p5(dialogId, view);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void L5() {
        pr5 pr5Var;
        boolean l5 = getMessagesController().l5();
        if (this.U3 != l5) {
            D5();
            if (!this.U3 && l5 && (pr5Var = this.t0) != null) {
                pr5Var.x();
            }
            this.U3 = l5;
        }
        sx4 sx4Var = this.x0;
        if (sx4Var == null) {
            return;
        }
        if (this.W0 == 10) {
            sx4Var.setImageResource(R.drawable.floating_check);
            this.x0.setContentDescription(on6.M0(2131751313, null));
        } else {
            sx4Var.setImageResource(R.drawable.filled_fab_compose_32);
            this.x0.setContentDescription(on6.M0(2131747945, null));
        }
    }

    public final int M2() {
        if (this.G1 != null) {
            return (int) (this.D1.getInputBubbleHeight() + this.w.d() + cm.M(9.0f) + cm.M(7.0f) + cm.M(2.0f));
        }
        long j = this.d3;
        int i = this.p4;
        return j != 0 ? cm.M(72.0f) + i : i + this.r4;
    }

    public final boolean M3() {
        return this.D0 != null && this.W0 == 0 && !this.q2 && this.b3 == 0 && this.d3 == 0 && getMessagesController().l2();
    }

    public final void M4(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (ztc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new a43((byte) 12));
        y56 K = y56.K(this, view);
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
                int i3 = j6c.c6;
                Drawable V = j6c.V(getThemedColor(i3), 0, 0);
                i7c M = m7c.M(i3);
                f6c resourceProvider = getResourceProvider();
                linearLayout.setBackground(V);
                m7c.j(linearLayout, V, null, M, resourceProvider);
                TLRPC.User f = ztc.h(intValue).f();
                ld0 ld0Var = new ld0((f6c) null);
                ld0Var.q(f);
                no3 no3Var = new no3(this, getParentActivity(), z);
                linearLayout.addView(no3Var, zdf.t(34, 34, 16, 12, 0, 0, 0));
                xf0 xf0Var = new xf0(getParentActivity());
                if (z) {
                    xf0Var.setScaleX(0.833f);
                    xf0Var.setScaleY(0.833f);
                }
                xf0Var.setRoundRadius(cm.M(16.0f));
                xf0Var.getImageReceiver().d = intValue;
                xf0Var.g(f, ld0Var);
                no3Var.addView(xf0Var, zdf.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                m7c.X(textView, j6c.d5, getResourceProvider());
                textView.setText(muc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, zdf.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ve((Object) this, intValue, (Object) K, (byte) 7));
                K.r(linearLayout, zdf.o(v18.G3, 48));
            }
        }
        ShapeDrawable Y = j6c.Y(cm.M(24.0f), getThemedColor(j6c.X5));
        Y.getPaint().setShadowLayer(cm.M(6.0f), 0.0f, cm.M(1.0f), j6c.p1(0.15f, -16777216));
        K.G.set(-cm.M(4.0f), -cm.M(4.0f), -cm.M(4.0f), -cm.M(4.0f));
        K.Z(Y);
        K.d0(0.0f, -cm.M(4.0f));
        K.Y(5);
        K.c0();
    }

    public final void M5(float f) {
        float f2;
        float f3;
        float i = Utilities.i(this.C1 * 2.0f, 1.0f, 0.0f);
        qn3 qn3Var = this.I0;
        float f4 = (1.0f - this.z3) * f * this.L0;
        float f5 = 1.0f - i;
        qn3Var.setAlpha(f4 * f5);
        if (this.O || this.Q) {
            float i2 = Utilities.i((-this.R) / cm.M(81.0f), 1.0f, 0.0f);
            if (this.z3 == 1.0f) {
                i2 = 1.0f;
            }
            float i3 = Utilities.i(i2 / 0.5f, 1.0f, 0.0f);
            this.I0.setClipTop(0);
            if (this.O || !this.Q) {
                this.I0.setTranslationY(((this.X / 2.0f) + (Math.max(this.R, -y3()) + this.B3)) - cm.M(8.0f));
                this.I0.l(!this.K3.c(), i2);
                if (this.Q) {
                    f2 = 1.0f - i3;
                    this.actionBar.setTranslationY(0.0f);
                } else {
                    f3 = this.L0;
                }
            } else {
                this.I0.setTranslationY((-cm.M(81.0f)) - cm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                f3 = this.L0;
            }
            f2 = 1.0f - f3;
            this.actionBar.setTranslationY(0.0f);
        } else {
            if (this.P) {
                this.I0.setTranslationY((Math.max(this.R, -y3()) + (-cm.M(81.0f))) - cm.M(8.0f));
                this.I0.setProgressToCollapse(1.0f);
                qn3 qn3Var2 = this.I0;
                qn3Var2.setClipTop((int) (cm.m - qn3Var2.getY()));
            }
            f2 = 1.0f - this.L0;
            this.actionBar.setTranslationY(0.0f);
        }
        float f6 = f2 * f5;
        a aVar = this.actionBar;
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
        aVar.getTitlesContainer().setPivotY(cm.m);
        this.actionBar.getTitlesContainer().setPivotX(cm.M(20.0f));
        float f8 = (0.6f * f6) + 0.4f;
        this.actionBar.getTitlesContainer().setScaleY(f8);
        this.actionBar.getTitlesContainer().setScaleX(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotX(0.0f);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setPivotY(-cm.M(30.0f));
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleY(f8);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setScaleX(f8);
        float f9 = (1.0f - this.z3) * f6;
        this.actionBar.getTitlesContainer().setAlpha(f9);
        this.actionBar.getTitlesContainer().setVisibility(f9 > 0.0f ? 0 : 4);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setAlpha(f9);
        this.actionBar.getAdditionalSubTitleOverlayContainer().setVisibility(f9 <= 0.0f ? 4 : 0);
    }

    public final boolean N2() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.N2;
            if (i >= arrayList.size()) {
                return true;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-((Long) arrayList.get(i)).longValue()));
            if (M0 != null && !dg2.l(M0)) {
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
            ((bi9) ((ld0) this.R1.h.getImageReceiver().q0).K).D(true);
        } catch (Exception unused) {
        }
        byte b = 0;
        if (this.k4 == null) {
            fz5 fz5Var = new fz5(0, true, true);
            this.k4 = fz5Var;
            fz5Var.L = true;
            fz5Var.a = this;
            fz5Var.b = new mo3(this);
            getMediaDataController().z();
            getMessagesController().l3();
            getMessagesController().o3(this.classGuid, getUserConfig().f(), true);
        }
        TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(ztc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = ztc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        d42 d42Var = this.k4.c;
        if (d42Var != null) {
            d42Var.N();
        }
        fz5 fz5Var2 = this.k4;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        fz5Var2.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new bm3(this, (byte) 5), new dm3(this, b), 0);
    }

    public final void N5(boolean z) {
        a aVar;
        boolean z2;
        vnb C3;
        ArrayList arrayList;
        if (this.I0 == null || this.M != null) {
            return;
        }
        tn3 tn3Var = this.K3;
        if ((tn3Var != null && tn3Var.c()) || this.v3 || (aVar = this.actionBar) == null || aVar.B() || this.q2) {
            return;
        }
        qtb qtbVar = qtb.K2;
        int i = 0;
        if ((qtbVar != null && qtbVar.d) || (getLastStoryViewer() != null && getLastStoryViewer().N0)) {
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
                ofFloat.addUpdateListener(new wf0(this, (byte) 3));
                this.N.addListener(new bk2(this, (byte) 11));
                this.N.setDuration(200L);
                this.N.setInterpolator(i83.f);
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
                ofFloat2.addUpdateListener(new ho3(this, f, z2, x3));
                this.M.addListener(new zn3(this, z2, b));
                this.M.setDuration(200L);
                this.M.setInterpolator(i83.f);
                this.M.start();
                return;
            }
            this.O = z2;
            qn3 qn3Var = this.I0;
            if ((z2 || this.P) && !isInPreviewMode()) {
                i2 = 0;
            }
            qn3Var.setVisibility(i2);
            if (z2) {
                this.D3 = -cm.M(81.0f);
                e5(-x3());
            } else {
                e5(0.0f);
            }
            while (true) {
                ap3[] ap3VarArr = this.i0;
                if (i >= ap3VarArr.length) {
                    break;
                }
                ap3 ap3Var = ap3VarArr[i];
                if (ap3Var != null) {
                    ap3Var.a.requestLayout();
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

    public final void O2() {
        int themedColor;
        az8 az8Var;
        fn3 fn3Var;
        wda wdaVar;
        a7c a7cVar;
        io3 io3Var = this.G0;
        if (io3Var != null && (wdaVar = io3Var.h0) != null && (a7cVar = wdaVar.o0) != null) {
            int childCount = a7cVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = a7cVar.getChildAt(i);
                if (childAt instanceof jr5) {
                    jr5 jr5Var = (jr5) childAt;
                    ld0 ld0Var = jr5Var.c;
                    boolean D = gl3.D(jr5Var.f);
                    int i2 = jr5Var.h;
                    if (D) {
                        TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(jr5Var.f));
                        jr5Var.e = X1;
                        ld0Var.q(X1);
                    } else {
                        ld0Var.p(ep7.s1(i2).M0(Long.valueOf(-jr5Var.f)));
                        jr5Var.e = null;
                    }
                    jr5Var.c(true);
                }
            }
        }
        if (this.i0 != null) {
            int i3 = 0;
            while (true) {
                ap3[] ap3VarArr = this.i0;
                if (i3 >= ap3VarArr.length) {
                    break;
                }
                ap3 ap3Var = ap3VarArr[i3];
                if (ap3Var != null && (fn3Var = ap3Var.n) != null) {
                    fn3Var.h();
                }
                i3++;
            }
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.K(getThemedColor(j6c.A8), true);
            this.actionBar.M(getThemedColor(j6c.y8), false, true);
            this.actionBar.M(getThemedColor(j6c.z8), true, true);
            this.actionBar.N(getThemedColor(j6c.C5), true);
            this.actionBar.updateColors();
        }
        if (this.I3 != null) {
            int themedColor2 = getThemedColor(j6c.ii);
            Drawable drawable = this.P3;
            if (drawable != null && themedColor2 != this.H4) {
                this.H4 = themedColor2;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
            }
            pm pmVar = this.I3;
            if (pmVar != null) {
                pmVar.k(Integer.valueOf(themedColor2));
            }
            zn znVar = this.J3;
            if (znVar != null) {
                znVar.setColor(themedColor2);
            }
        }
        aq3 aq3Var = this.R1;
        if (aq3Var != null) {
            j6c.F1(aq3Var.getBackground(), j6c.v0(null, j6c.c6, false), true);
        }
        t7 t7Var = this.q0;
        if (t7Var != null) {
            t7Var.setIconColor(getThemedColor(j6c.p8));
        }
        jn3 jn3Var = this.G1;
        if (jn3Var != null) {
            jn3Var.updateColors();
        }
        po3 po3Var = this.D0;
        if (po3Var != null) {
            hn0 hn0Var = po3Var.J0;
            if (hn0Var != null) {
                hn0Var.updateColors();
            }
            iq0 iq0Var = po3Var.D0;
            if (iq0Var != null) {
                iq0Var.e();
            }
            po3Var.invalidate();
        }
        jp4 jp4Var = this.f0;
        if (jp4Var != null) {
            jp4Var.updateColors();
        }
        io3 io3Var2 = this.G0;
        if (io3Var2 != null && (az8Var = io3Var2.v0) != null) {
            az8Var.c();
        }
        o3d o3dVar = this.e0;
        if (o3dVar != null) {
            o3dVar.updateColors();
        }
        vca vcaVar = this.d0;
        if (vcaVar != null) {
            vcaVar.updateColors();
        }
        if (this.O0 != null) {
            int o = lq2.o(getThemedColor(j6c.X5), 100);
            boolean z = this.O0.getForeground() instanceof ColorDrawable;
            wb wbVar = this.O0;
            if (!z) {
                wbVar.setForeground(new ColorDrawable(o));
            } else if (((ColorDrawable) wbVar.getForeground()).getColor() != o) {
                ((ColorDrawable) this.O0.getForeground()).setColor(o);
            }
        }
        sx4 sx4Var = this.x0;
        if (sx4Var != null) {
            sx4Var.updateColors();
        }
        sx4 sx4Var2 = this.y0;
        if (sx4Var2 != null) {
            sx4Var2.updateColors();
        }
        int i4 = j6c.X5;
        this.x4.a(getThemedColor(i4));
        ep3 ep3Var = this.O1;
        if (ep3Var != null) {
            ep3Var.updateColors();
        }
        dp3 dp3Var = this.P1;
        if (dp3Var != null) {
            dp3Var.setColor(j6c.v0(null, i4, false));
        }
        hn3 hn3Var = this.M1;
        if (hn3Var != null) {
            hn3Var.updateColors();
        }
        hn3 hn3Var2 = this.K1;
        if (hn3Var2 != null) {
            hn3Var2.updateColors();
        }
        G5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        qn3 qn3Var = this.I0;
        if (qn3Var != null) {
            qn3Var.o();
        }
        if (this.H3 != null && (themedColor = getThemedColor(j6c.Pl)) != this.G4) {
            this.G4 = themedColor;
            this.H3.setColorFilter(themedColor, PorterDuff.Mode.MULTIPLY);
        }
        oo3 oo3Var = this.b0;
        if (oo3Var != null) {
            oo3Var.updateColors();
        }
    }

    public final boolean O3(long j) {
        if (j < 0) {
            return false;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        if (!muc.w(X1)) {
            return false;
        }
        ArrayList l = ep7.s1(this.currentAccount).m4.l(-X1.id);
        return (l == null || l.isEmpty()) && ep7.s1(this.currentAccount).m4.e(-X1.id);
    }

    public final void O4() {
        if (this.U3) {
            pr5 pr5Var = this.t0;
            if (pr5Var != null) {
                pr5Var.f(true);
            }
            zy n = ep7.s1(this.currentAccount).O1().n();
            if (n != null && n.a(this.currentAccount, 1)) {
                showDialog(new ig6(n.b(), this.currentAccount, null, getParentActivity(), this));
                return;
            } else {
                qtb D = qtb.D(getParentActivity(), this.currentAccount);
                D.y = new kn3(this);
                D.R(null);
                return;
            }
        }
        pr5 pr5Var2 = this.u0;
        if (pr5Var2 != null) {
            if (pr5Var2.c0) {
                return;
            } else {
                cm.E2(pr5Var2);
            }
        }
        SpannableStringBuilder Q2 = cm.Q2(on6.N0("StoriesPremiumHint2").replace('\n', ' '), j6c.pj, 0, new lm3(this, (byte) 16), null);
        pr5 pr5Var3 = new pr5(getParentActivity(), 2);
        pr5Var3.s(8.0f);
        pr5Var3.d = 8000L;
        pr5Var3.j(true);
        pr5Var3.r(true);
        pr5Var3.h = cm.q.x - cm.M(148.0f);
        pr5Var3.v(Q2);
        pr5Var3.p(1.0f, -40.0f);
        pr5Var3.i(getThemedColor(j6c.oj));
        this.u0 = pr5Var3;
        pr5Var3.setTranslationY((-this.p4) - this.r4);
        ((ViewGroup) this.fragmentView).addView(this.u0, zdf.d(-1, 240.0f, 87, 12.0f, 0.0f, 68.0f, 40.0f));
        this.u0.x();
    }

    public final void O5(int i, boolean z) {
        if (this.D0 == null || this.W0 != 0 || this.q2) {
            return;
        }
        this.X3 = i;
        ko7 E3 = E3();
        this.X3 = -1;
        boolean z2 = false;
        boolean z3 = E3 != null && getMessagesController().T0().size() > 1 && getMessagesController().u2(E3);
        po3 po3Var = this.D0;
        if (z && po3Var.getVisibility() == 0) {
            z2 = true;
        }
        po3Var.m(z3, z2);
    }

    public final void P2() {
        cm.g3(new bm3(this, (byte) 7), 300L);
    }

    public final boolean P3(TLRPC.Dialog dialog) {
        if (dialog != null) {
            int i = this.i0[0].s;
            ko7 ko7Var = null;
            if ((i == 7 || i == 8) && (!this.actionBar.B() || this.actionBar.C(null))) {
                ko7Var = getMessagesController().Q[this.i0[0].s == 8 ? (char) 1 : (char) 0];
            }
            if (ko7Var == null) {
                return dialog.pinned;
            }
            if (ko7Var.j.indexOfKey(dialog.id) >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean P4(ap3 ap3Var, TLRPC.Dialog dialog) {
        TLRPC.EncryptedChat a1;
        if (ap3Var != null && dialog != null) {
            if (!getMessagesController().u4.containsKey(Long.valueOf(dialog.id))) {
                if (S3(ap3Var)) {
                    return true;
                }
                ko7 z3 = z3(ap3Var);
                if (z3 != null) {
                    int i = z3.g;
                    int i2 = ep7.z5;
                    if ((i & 64) != 0) {
                        int i3 = this.currentAccount;
                        long j = dialog.id;
                        if (gl3.B(j) && (a1 = ep7.s1(i3).a1(Integer.valueOf((int) (4294967295L & j)))) != null) {
                            j = a1.user_id;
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

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P5(int i, boolean z) {
        RecyclerView recyclerView;
        int i2;
        int childCount;
        int i3;
        int i4 = 131072;
        if (this.X1) {
            int i5 = ep7.z5;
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
                io3 io3Var = this.G0;
                recyclerView = io3Var != null ? io3Var.e0 : null;
            } else {
                ap3[] ap3VarArr = this.i0;
                if (ap3VarArr != null) {
                    xo3 xo3Var = i6 < ap3VarArr.length ? ap3VarArr[i6].a : null;
                    if (xo3Var != null) {
                        r6 = ap3VarArr[i6].getVisibility() == 0 ? this.i0[i6] : null;
                    }
                    recyclerView = xo3Var;
                }
                i2 = i6;
                i6 = i2 + 1;
                i4 = 131072;
            }
            if (recyclerView != null && recyclerView.getAdapter() != null) {
                int i7 = ep7.z5;
                if (((i & 2048) != 0 || i == 0) && r6 != null) {
                    r6.b(false);
                } else {
                    int childCount2 = recyclerView.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount2) {
                        View childAt = recyclerView.getChildAt(i8);
                        boolean z2 = childAt instanceof yk3;
                        ArrayList arrayList = this.N2;
                        if (z2 && (this.G0 == null || recyclerView.getAdapter() != this.G0.h0)) {
                            yk3 yk3Var = (yk3) childAt;
                            int i9 = ep7.z5;
                            if ((i & i4) != 0) {
                                yk3Var.Z(this.actionBar.B(), true);
                                if (this.X1) {
                                    i2 = i6;
                                    i8++;
                                    i6 = i2;
                                    i4 = 131072;
                                }
                            }
                            if ((65536 & i) != 0) {
                                yk3Var.b0(false, (i & TLObject.FLAG_13) != 0);
                            } else {
                                if ((i & 512) == 0) {
                                    i2 = i6;
                                    if (yk3Var.h0(i, z)) {
                                        r6.b(false);
                                        break;
                                    }
                                } else if (this.i0[i6].a() && cm.R1()) {
                                    i2 = i6;
                                    yk3Var.setDialogSelected(yk3Var.getDialogId() == this.u2.a);
                                } else {
                                    i2 = i6;
                                }
                                if (arrayList != null) {
                                    yk3Var.b0(arrayList.contains(Long.valueOf(yk3Var.getDialogId())), false);
                                }
                                if (!(childAt instanceof wtc)) {
                                    ((wtc) childAt).i(i);
                                } else if (childAt instanceof cb9) {
                                    cb9 cb9Var = (cb9) childAt;
                                    cb9Var.y(i);
                                    if (arrayList != null) {
                                        cb9Var.w(arrayList.contains(Long.valueOf(cb9Var.getDialogId())), false);
                                    }
                                }
                                if (!this.X1 && (childAt instanceof bn9)) {
                                    bn9 bn9Var = (bn9) childAt;
                                    childCount = bn9Var.getChildCount();
                                    for (i3 = 0; i3 < childCount; i3++) {
                                        View childAt2 = bn9Var.getChildAt(i3);
                                        if (childAt2 instanceof jr5) {
                                            ((jr5) childAt2).b(i);
                                        }
                                    }
                                }
                                i8++;
                                i6 = i2;
                                i4 = 131072;
                            }
                        }
                        i2 = i6;
                        if (!(childAt instanceof wtc)) {
                        }
                        if (!this.X1) {
                            bn9 bn9Var2 = (bn9) childAt;
                            childCount = bn9Var2.getChildCount();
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

    public final boolean Q2(ap3 ap3Var) {
        if (this.K3.c()) {
            return false;
        }
        int i = (int) (-this.R);
        int x3 = x3();
        int y3 = y3();
        if (i == 0 || i == x3 || i == y3 || !ap3Var.a.canScrollVertically(-1)) {
            return false;
        }
        if (y3 >= i || i >= x3) {
            float i2 = this.z3 != 1.0f ? Utilities.i((-this.R) / cm.M(81.0f), 1.0f, 0.0f) : 1.0f;
            float f = this.I0.F0;
            lq lqVar = ap3Var.b;
            if (i2 < f) {
                lqVar.z(-i);
                return true;
            }
            lqVar.z(y3 - i);
            return true;
        }
        int M = cm.M(48.0f);
        int i3 = i - y3;
        int i4 = M / 2;
        lq lqVar2 = ap3Var.b;
        if (i3 < i4) {
            lqVar2.z(-i3);
            return true;
        }
        lqVar2.z(M - i3);
        return true;
    }

    public final boolean Q3(int i) {
        if (i == 0) {
            return M3();
        }
        if ((i == 7 || i == 8) && this.W0 == 0) {
            if (getMessagesController().u2(getMessagesController().Q[i == 8 ? (char) 1 : (char) 0])) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q4(ap3 ap3Var) {
        if (ap3Var == null) {
            return false;
        }
        if (S3(ap3Var)) {
            return true;
        }
        ko7 z3 = z3(ap3Var);
        if (z3 != null) {
            int i = z3.g;
            int i2 = ep7.z5;
            if ((i & 64) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean Q5(long j) {
        TLRPC.Chat M0;
        jn3 jn3Var;
        if ((this.X0 <= 1 && ((jn3Var = this.G1) == null || jn3Var.getVisibility() != 0 || TextUtils.isEmpty(this.G1.getFieldText()))) || !gl3.y(j) || (M0 = getMessagesController().M0(Long.valueOf(-j))) == null || dg2.N(M0) || !M0.slowmode_enabled) {
            return true;
        }
        ek.r0(this, on6.M0(2131744908, null), on6.M0(2131744900, null), null);
        return false;
    }

    public final boolean R2(long j) {
        int i;
        int i2 = this.W0;
        if (i2 == 15 || i2 == 16 || this.m2 != null || !this.x2) {
            return true;
        }
        if (!gl3.y(j)) {
            if (!gl3.B(j)) {
                return true;
            }
            if (this.Y0 == 0 && !this.Z0) {
                return true;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = on6.M0(2131745194, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            int i3 = this.Y0;
            if (i3 == 3) {
                eeVar.X = on6.M0(2131743610, null);
            } else if (i3 != 0) {
                eeVar.X = on6.M0(2131746782, null);
            } else {
                eeVar.X = on6.M0(2131748789, null);
            }
            alertDialog$Builder.g(on6.M0(2131747437, null), null);
            showDialog(eeVar);
            return false;
        }
        long j2 = -j;
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
        if (!dg2.T(M02) || M02.megagroup) {
            return true;
        }
        if (!this.v2) {
            TLRPC.Chat M03 = ep7.s1(this.currentAccount).M0(Long.valueOf(j2));
            if ((dg2.n(M03) || M03.megagroup) && (i = this.Y0) != 2 && i != 3) {
                return true;
            }
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
        String M04 = on6.M0(2131745194, null);
        ee eeVar2 = alertDialog$Builder2.a;
        eeVar2.V = M04;
        int i4 = this.Y0;
        if (i4 == 3) {
            eeVar2.X = on6.M0(2131743611, null);
        } else if (i4 == 2) {
            eeVar2.X = on6.M0(2131746193, null);
        } else {
            eeVar2.X = on6.M0(2131752408, null);
        }
        alertDialog$Builder2.g(on6.M0(2131747437, null), null);
        showDialog(eeVar2);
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
        } else if (dg2.r0(chat)) {
            getMessagesController().V(0, j, z2);
        } else {
            getMessagesController().e0(-j, getMessagesController().X1(Long.valueOf(getUserConfig().e())), null, z2, false);
        }
        if (cm.R1()) {
            getNotificationCenter().k(v18.s, Long.valueOf(j));
        }
        getMessagesController().H(this.b3);
    }

    public final void S2(boolean z) {
        as2 as2Var;
        TLRPC.ChatFull chatFull;
        ep3 ep3Var = this.O1;
        if (ep3Var == null || (as2Var = this.V1) == null || (chatFull = this.f3) == null) {
            return;
        }
        ep3Var.j(as2Var, (this.d3 == 0 || chatFull.requests_pending <= 0 || this.b.f) ? false : true, z);
        this.V1.setTitle(on6.G(this.f3.requests_pending, "CommunityPendingRequestsRow", new Object[0]));
    }

    public final boolean S3(ap3 ap3Var) {
        return ap3Var != null && Q3(ap3Var.s);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void S4(java.util.ArrayList r45, int r46, boolean r47, boolean r48, java.util.HashSet r49) {
        /*
            Method dump skipped, instructions count: 2667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bp3.S4(java.util.ArrayList, int, boolean, boolean, java.util.HashSet):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e8, code lost:
    
        if (getMessagesController().Z1.get(r14.b3) != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T2(ap3 ap3Var) {
        boolean z;
        final boolean z2;
        final boolean z3;
        final boolean z4;
        int i;
        int i2;
        int K0 = ap3Var.c.K0();
        int M0 = ap3Var.c.M0();
        if (this.m3 || this.r3) {
            return;
        }
        po3 po3Var = this.D0;
        if (po3Var != null && po3Var.getVisibility() == 0 && this.D0.T) {
            return;
        }
        final boolean z5 = true;
        int abs = Math.abs(M0 - K0) + 1;
        if (M0 != -1) {
            co9 N = ap3Var.a.N(M0);
            boolean z6 = N != null && N.f == 11;
            this.g2 = z6;
            if (z6) {
                I3(false);
            }
        } else {
            this.g2 = false;
        }
        int i3 = ap3Var.s;
        if (i3 == 7 || i3 == 8) {
            ArrayList T0 = getMessagesController().T0();
            int i4 = ap3Var.h;
            if (i4 >= 0 && i4 < T0.size()) {
                int i5 = ((ko7) T0.get(ap3Var.h)).g;
                int i6 = ep7.z5;
                if ((i5 & 128) == 0 && ((abs > 0 && M0 >= v3(this.currentAccount, ap3Var.s, 1, this.X1).size() - 10) || (abs == 0 && !getMessagesController().Z1.get(1)))) {
                    boolean z7 = getMessagesController().Z1.get(1);
                    z = !z7;
                    z2 = (z7 && getMessagesController().a2.get(1)) ? false : true;
                    if (abs > 0 || M0 < v3(this.currentAccount, ap3Var.s, this.b3, this.X1).size() - 10) {
                        if (abs == 0 && ((i = ap3Var.s) == 7 || i == 8 || S3(ap3Var))) {
                        }
                        z3 = false;
                        z4 = false;
                        if (!z3 || z2) {
                            i2 = ap3Var.s;
                            if (i2 != 7 && i2 != 8) {
                                z5 = false;
                            }
                            final boolean z8 = z;
                            cm.f3(new Runnable() { // from class: qm3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bp3 bp3Var = bp3.this;
                                    if (z3) {
                                        ep7 messagesController = bp3Var.getMessagesController();
                                        int i7 = bp3Var.b3;
                                        boolean z9 = z4;
                                        messagesController.d3(i7, -1, (z9 && z5) ? 500 : 100, z9, null);
                                    }
                                    if (z2) {
                                        bp3Var.getMessagesController().d3(1, -1, 100, z8, null);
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
                            i2 = ap3Var.s;
                            if (i2 != 7) {
                                z5 = false;
                            }
                            final boolean z82 = z;
                            cm.f3(new Runnable() { // from class: qm3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bp3 bp3Var = bp3.this;
                                    if (z3) {
                                        ep7 messagesController = bp3Var.getMessagesController();
                                        int i7 = bp3Var.b3;
                                        boolean z92 = z4;
                                        messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                                    }
                                    if (z2) {
                                        bp3Var.getMessagesController().d3(1, -1, 100, z82, null);
                                    }
                                }
                            });
                        }
                    }
                    z3 = true;
                    if (z3) {
                    }
                    i2 = ap3Var.s;
                    if (i2 != 7) {
                    }
                    final boolean z822 = z;
                    cm.f3(new Runnable() { // from class: qm3
                        @Override // java.lang.Runnable
                        public final void run() {
                            bp3 bp3Var = bp3.this;
                            if (z3) {
                                ep7 messagesController = bp3Var.getMessagesController();
                                int i7 = bp3Var.b3;
                                boolean z92 = z4;
                                messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                            }
                            if (z2) {
                                bp3Var.getMessagesController().d3(1, -1, 100, z822, null);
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
        i2 = ap3Var.s;
        if (i2 != 7) {
        }
        final boolean z8222 = z;
        cm.f3(new Runnable() { // from class: qm3
            @Override // java.lang.Runnable
            public final void run() {
                bp3 bp3Var = bp3.this;
                if (z3) {
                    ep7 messagesController = bp3Var.getMessagesController();
                    int i7 = bp3Var.b3;
                    boolean z92 = z4;
                    messagesController.d3(i7, -1, (z92 && z5) ? 500 : 100, z92, null);
                }
                if (z2) {
                    bp3Var.getMessagesController().d3(1, -1, 100, z8222, null);
                }
            }
        });
    }

    public final void T3() {
        d41 d41Var = new d41(getParentActivity(), this.resourceProvider);
        d41Var.h(R.raw.email_check_inbox, new String[0]);
        d41Var.b.setText(on6.M0(2131742230, null));
        w41.g(this, d41Var, 2750).j();
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void T4(long j, boolean z, ko7 ko7Var, int i, boolean z2) {
        boolean z3;
        int i2;
        boolean L3;
        int i3 = 0;
        int i4 = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
        int K0 = this.i0[0].c.K0();
        if (ko7Var != null) {
            int i5 = ko7Var.j.get(j, TLObject.FLAG_31);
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
        if (ko7Var != null) {
            LongSparseIntArray longSparseIntArray = ko7Var.j;
            if (z) {
                longSparseIntArray.put(j, i);
            } else {
                longSparseIntArray.delete(j);
            }
            if (z2) {
                getMessagesController().G3(ko7Var);
            }
            L3 = true;
        } else {
            L3 = getMessagesController().L3(j, z, null, -1L);
        }
        if (L3) {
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
                ap3 ap3Var = this.i0[0];
                cn3 cn3Var = ap3Var.c;
                if (ap3Var.s == 0 && F3() && this.i0[0].w == 2) {
                    i3 = 1;
                }
                cn3Var.g1(i3, (int) this.R);
                return;
            }
            if (i6 >= 0 && i2 == i6) {
                cm.g3(new bm3(this, (byte) 26), 200L);
                return;
            }
        }
        c5(false, true);
    }

    public final void U2() {
        getMessagesStorage().getClass();
    }

    public final void U3(int i) {
        zqc G = this.G0.u0.G(i);
        Object obj = G != null ? G.H : null;
        if (obj instanceof TLRPC.User) {
            int i2 = this.currentAccount;
            long j = ((TLRPC.User) obj).id;
            e m0 = nt0.m0(i2, j);
            if (m0 == null) {
                m0 = ProfileActivity.i3(j);
            }
            presentFragment(m0);
            return;
        }
        if (obj instanceof ug7) {
            ug7 ug7Var = (ug7) obj;
            Bundle bundle = new Bundle();
            long B0 = ug7.B0(ug7Var.k);
            TLRPC.Message message = ug7Var.k;
            if (B0 >= 0) {
                bundle.putLong("user_id", ug7.B0(message));
            } else {
                bundle.putLong("chat_id", -ug7.B0(message));
            }
            bundle.putInt("message_id", ug7Var.f1());
            zw1 zw1Var = new zw1(bundle);
            J3(zw1Var, ug7Var);
            presentFragment(zw1Var);
        }
    }

    public final void U4() {
        if (this.O0 == null) {
            return;
        }
        int measuredWidth = (int) (this.fragmentView.getMeasuredWidth() / 9.0f);
        int measuredHeight = (int) (this.fragmentView.getMeasuredHeight() / 9.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(getThemedColor(j6c.X5));
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.11111111f, 0.11111111f);
        this.fragmentView.draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(9, Math.max(measuredWidth, measuredHeight) / v18.J2));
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
            ap3[] ap3VarArr = this.i0;
            if (i >= ap3VarArr.length) {
                return;
            }
            ap3 ap3Var = ap3VarArr[i];
            if (ap3Var != null) {
                xo3 xo3Var = ap3Var.a;
                xo3Var.setPadding(0, xo3Var.k3, 0, M2);
            }
            i++;
        }
    }

    public final void V3(int i) {
        Object obj;
        rda rdaVar = this.G0.u0;
        if (i < rdaVar.d0 || i >= rdaVar.e0) {
            obj = Boolean.FALSE;
        } else {
            zqc G = rdaVar.G(i);
            obj = G != null ? G.H : null;
        }
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = on6.M0(2131754165, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.a0(null, null, 2131754164, "\"" + muc.r(user) + "\"");
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            alertDialog$Builder.j(on6.M0(2131745927, null), new oa2((Object) this, (Object) user, (byte) 25));
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final void V4(boolean z) {
        ap3[] ap3VarArr = this.i0;
        if (ap3VarArr != null && !this.X1) {
            for (ap3 ap3Var : ap3VarArr) {
                if (ap3Var.getVisibility() == 0) {
                    if (z) {
                        an3 an3Var = ap3Var.y;
                        an3Var.D();
                        an3Var.A = true;
                    }
                    ap3Var.b(z);
                    T2(ap3Var);
                }
            }
        }
        po3 po3Var = this.D0;
        if (po3Var == null || po3Var.getVisibility() != 0) {
            return;
        }
        this.D0.d();
    }

    public final void W2() {
        dd2 dd2Var = this.D1;
        if (dd2Var != null) {
            dd2Var.setBlurredBottomHeight(this.D1.getInputBubbleHeight() + this.w.d() + cm.M(9.0f) + cm.M(7.0f));
        }
    }

    public final void W3(ap3 ap3Var, View view, int i) {
        int i2;
        if (view instanceof og5) {
            return;
        }
        boolean z = view instanceof yk3;
        if (z) {
            yk3 yk3Var = (yk3) view;
            if (yk3Var.q2) {
                q5(yk3Var.getDialogId(), view);
                return;
            }
        }
        if (l3()) {
            L4(view, i, 0.0f, ap3Var.d);
            return;
        }
        int i3 = this.W0;
        if (i3 == 15 && (view instanceof b3c)) {
            ap3Var.d.L();
            return;
        }
        int i4 = 0;
        if ((i3 == 11 || i3 == 13) && i == 1) {
            Bundle m = xv2.m("forImport", true);
            m.putLongArray("result", new long[]{getUserConfig().e()});
            m.putInt("chatType", 4);
            String string = this.arguments.getString("importTitle");
            if (string != null) {
                m.putString("title", string);
            }
            co5 co5Var = new co5(m);
            co5Var.a0 = new dn3(this);
            presentFragment(co5Var);
            return;
        }
        if ((view instanceof aq3) && ((i2 = ap3Var.s) == 7 || i2 == 8)) {
            kp3 kp3Var = (kp3) ap3Var.d.Q.get(0);
            TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (kp3Var == null || kp3Var.a != 17) ? null : kp3Var.i;
            if (tL_chatlists_chatlistUpdates != null) {
                ko7 ko7Var = getMessagesController().Q[ap3Var.s - 7];
                if (ko7Var != null) {
                    int i5 = ko7Var.a;
                    jv4 jv4Var = new jv4(this, false);
                    jv4Var.S1 = -1;
                    jv4Var.W1 = "";
                    jv4Var.X1 = new ArrayList();
                    jv4Var.Z1 = "";
                    jv4Var.b2 = new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    jv4Var.c2 = arrayList;
                    jv4Var.t2 = -1;
                    jv4Var.w2 = -5;
                    jv4Var.S1 = i5;
                    jv4Var.U1 = tL_chatlists_chatlistUpdates;
                    arrayList.clear();
                    jv4Var.a2 = tL_chatlists_chatlistUpdates.missing_peers;
                    ArrayList arrayList2 = getMessagesController().L0;
                    if (arrayList2 != null) {
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (((ko7) arrayList2.get(i4)).a == i5) {
                                jv4Var.W1 = ((ko7) arrayList2.get(i4)).b;
                                break;
                            }
                            i4++;
                        }
                    }
                    jv4Var.V0();
                    showDialog(jv4Var);
                    return;
                }
                return;
            }
        } else if (z && !this.actionBar.B() && !this.K3.c()) {
            ImageReceiver imageReceiver = ((yk3) view).b2;
            cm.P.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        }
        K4(view, i, ap3Var.d);
    }

    public final void W4(ap3 ap3Var) {
        int i;
        if (ap3Var.getVisibility() != 0) {
            return;
        }
        int i2 = ap3Var.d.w;
        if (ap3Var.s == 0 && F3() && ap3Var.a.getChildCount() == 0 && ap3Var.w == 2) {
            ((ug6) ap3Var.a.getLayoutManager()).g1(1, (int) this.R);
        }
        ap3Var.d.getClass();
        ap3Var.d.Q();
        int b = ap3Var.d.b();
        if (b == 1 && i2 == 1 && ap3Var.d.d(0) == 5) {
            ap3Var.b(true);
        } else {
            ap3Var.b(false);
            if (b > i2 && (i = this.W0) != 11 && i != 12 && i != 13) {
                ap3Var.H.b(i2);
            }
        }
        try {
            ap3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? ap3Var.x : null);
        } catch (Exception e) {
            pj4.g(e, true);
        }
        T2(ap3Var);
    }

    public final void X2() {
        ap3 ap3Var;
        float w3 = w3(true);
        po3 po3Var = this.D0;
        if (po3Var != null) {
            boolean z = po3Var.getAlpha() != w3;
            float U1 = cm.U1(0.98f, 1.0f, w3);
            this.D0.setAlpha(w3);
            this.D0.setScaleX(U1);
            this.D0.setScaleY(U1);
            this.D0.setVisibility(w3 > 0.0f ? 0 : 8);
            if (z && (ap3Var = this.i0[0]) != null) {
                ap3Var.a.requestLayout();
            }
        }
        x5();
    }

    public final void X3() {
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).v()) {
            finishPreviewFragment();
            return;
        }
        if (this.W0 != 10) {
            if (ep7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ContactsActivity(xv2.m("destroyAfterSelect", true)));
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
                arrayList2.add(rr7.a(((Long) arrayList.get(i)).longValue(), 0L));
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
        animatorSet.setInterpolator(i83.f);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void Y2() {
        float f = this.n.e;
        float U1 = cm.U1(0.2f, 1.0f, f);
        ln3 ln3Var = this.H1;
        if (ln3Var != null) {
            ln3Var.setScaleX(U1);
            this.H1.setScaleY(U1);
            this.H1.setAlpha(f);
            this.H1.setVisibility(f > 0.0f ? 0 : 8);
        }
        dd2 dd2Var = this.D1;
        if (dd2Var != null) {
            dd2Var.setAlpha(f);
            this.D1.setVisibility(f > 0.0f ? 0 : 8);
            this.D1.getFadeView().setAlpha(f);
            this.D1.getFadeView().setVisibility(f > 0.0f ? 0 : 8);
        }
    }

    public final void Y3() {
        ep7.s1(this.currentAccount).d4.edit().putBoolean("storyhint", false).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y4(int i) {
        sn4 sn4Var;
        po3 po3Var = this.D0;
        if (po3Var == null) {
            B5(true, true);
            po3Var = this.D0;
            if (po3Var == null) {
                return;
            }
        }
        int tabsCount = po3Var.getTabsCount() - 1;
        ArrayList T0 = getMessagesController().T0();
        int i2 = 0;
        while (true) {
            if (i2 >= T0.size()) {
                break;
            }
            if (((ko7) T0.get(i2)).a == i) {
                tabsCount = i2;
                break;
            }
            i2++;
        }
        po3 po3Var2 = this.D0;
        if (tabsCount < 0) {
            po3Var2.getClass();
        } else if (tabsCount < po3Var2.getTabsCount()) {
            sn4Var = (sn4) po3Var2.h.get(tabsCount);
            if (sn4Var != null) {
                po3 po3Var3 = this.D0;
                ArrayList arrayList = po3Var3.h;
                if (arrayList.isEmpty()) {
                    return;
                }
                po3Var3.i((sn4) y40.g(1, arrayList), arrayList.size() - 1);
                return;
            }
            ap3[] ap3VarArr = this.i0;
            if (ap3VarArr == null || ap3VarArr.length <= 0 || ap3VarArr[0].h != sn4Var.a) {
                this.D0.i(sn4Var, tabsCount);
                return;
            }
            return;
        }
        sn4Var = null;
        if (sn4Var != null) {
        }
    }

    public final void Z2() {
        if (this.actionBar == null) {
            return;
        }
        float f = 1.0f - this.b.e;
        float A3 = 1.0f - A3();
        sx4.d(this.actionBar.getBackButton(), Math.max(this.z3, f * A3 * (1.0f - this.c.e)));
    }

    public final /* synthetic */ void Z3(ee[] eeVarArr) {
        ws2.e(eeVarArr, this, this.currentAccount, this.e3);
    }

    public final void Z4(boolean z, boolean z2) {
        tn3 tn3Var = this.K3;
        if (tn3Var == null || !tn3Var.c()) {
            int i = (this.i0[0].s == 0 && F3() && this.i0[0].w == 2) ? 1 : 0;
            int i2 = (!this.O || z2 || this.I0.g()) ? 0 : -cm.M(81.0f);
            ap3[] ap3VarArr = this.i0;
            if (!z) {
                ap3VarArr[0].c.g1(i, i2);
                X4();
            } else {
                f87 f87Var = ap3VarArr[0].r;
                f87Var.b = 1;
                f87Var.d(i, i2, false, false);
                X4();
            }
        }
    }

    public final void a3() {
        sx4.d(this.k0, cyb.C(this.m0 ? 1.0f : 0.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
    }

    public final void a4(ee eeVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        try {
            eeVar.dismiss();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (tLObject == null) {
            ek.c0(this.currentAccount, tL_error, this, tL_messages_checkHistoryImportPeer, new Object[0]);
            getNotificationCenter().k(v18.x1, Long.valueOf(j), tL_messages_checkHistoryImportPeer, tL_error);
            return;
        }
        this.arguments.getString("importTitle");
        String str = ((TLRPC.TL_messages_checkedHistoryImportPeer) tLObject).confirm_text;
        ju juVar = new ju((Object) this, j, (byte) 14);
        Pattern pattern = ek.a;
        if (getParentActivity() != null) {
            if (chat == null && user == null) {
                return;
            }
            int currentAccount = getCurrentAccount();
            Activity parentActivity = getParentActivity();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            long e2 = ztc.h(currentAccount).e();
            TextView textView = new TextView(parentActivity);
            m7c.X(textView, j6c.d5, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((on6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            alertDialog$Builder.n(frameLayout);
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.s(cm.M(12.0f));
            xf0 xf0Var = new xf0(parentActivity);
            xf0Var.setRoundRadius(cm.M(20.0f));
            frameLayout.addView(xf0Var, zdf.d(40, 40.0f, (on6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            nk4.w(textView2, j6c.y8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity((on6.a0 ? 5 : 3) | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(on6.M0(2131748930, null));
            boolean z = on6.a0;
            frameLayout.addView(textView2, zdf.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 11.0f, z ? 76 : 21, 0.0f));
            frameLayout.addView(textView, zdf.d(-2, -2.0f, (on6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            if (user == null) {
                ld0Var.p(chat);
                xf0Var.g(chat, ld0Var);
            } else if (muc.B(user)) {
                ld0Var.p = 0.8f;
                ld0Var.f(12);
                xf0Var.m(null, null, ld0Var, user);
            } else if (user.id == e2) {
                ld0Var.p = 0.8f;
                ld0Var.f(1);
                xf0Var.m(null, null, ld0Var, user);
            } else {
                ld0Var.p = 1.0f;
                ld0Var.q(user);
                xf0Var.g(user, ld0Var);
            }
            textView.setText(cm.V2(str));
            alertDialog$Builder.j(on6.M0(2131748950, null), new l0(juVar, (byte) 10));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            showDialog(alertDialog$Builder.a);
        }
    }

    public final void a5(String str, boolean z) {
        t5(true, false, true, false);
        ida idaVar = this.c0;
        if (idaVar != null) {
            idaVar.b(true);
        }
        oo3 oo3Var = this.b0;
        if (oo3Var != null) {
            oo3Var.r.setText(str);
            this.b0.r.setSelection(str.length());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.Rk));
        hashSet.add(Integer.valueOf(j6c.Qk));
        hashSet.add(Integer.valueOf(j6c.Vk));
        hashSet.add(Integer.valueOf(j6c.Uk));
        hashSet.add(Integer.valueOf(j6c.Tk));
        hashSet.add(Integer.valueOf(j6c.Sk));
        hashSet.add(Integer.valueOf(j6c.Li));
        hashSet.add(Integer.valueOf(j6c.a8));
        hashSet.add(Integer.valueOf(j6c.He));
        hashSet.add(Integer.valueOf(j6c.Bj));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.Ge));
        hashSet.add(Integer.valueOf(j6c.Fe));
        hashSet.add(Integer.valueOf(j6c.Ee));
        hashSet.add(Integer.valueOf(j6c.De));
        hashSet.add(Integer.valueOf(j6c.qj));
        hashSet.add(Integer.valueOf(j6c.oj));
        hashSet.add(Integer.valueOf(j6c.pj));
        hashSet.add(Integer.valueOf(j6c.N8));
        hashSet.add(Integer.valueOf(j6c.Z8));
        hashSet.add(Integer.valueOf(j6c.Q8));
        hashSet.add(Integer.valueOf(j6c.P8));
        hashSet.add(Integer.valueOf(j6c.O8));
        hashSet.add(Integer.valueOf(j6c.M9));
        hashSet.add(Integer.valueOf(j6c.L9));
        hashSet.add(Integer.valueOf(j6c.a9));
        hashSet.add(Integer.valueOf(j6c.g9));
        hashSet.add(Integer.valueOf(j6c.Rl));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.Y8));
        hashSet.add(Integer.valueOf(j6c.X8));
        hashSet.add(Integer.valueOf(j6c.W8));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.G7));
        hashSet.add(Integer.valueOf(j6c.H7));
        hashSet.add(Integer.valueOf(j6c.b9));
        hashSet.add(Integer.valueOf(j6c.h9));
        hashSet.add(Integer.valueOf(j6c.f9));
        hashSet.add(Integer.valueOf(j6c.S8));
        hashSet.add(Integer.valueOf(j6c.i9));
        hashSet.add(Integer.valueOf(j6c.d9));
        hashSet.add(Integer.valueOf(j6c.e9));
        hashSet.add(Integer.valueOf(j6c.F7));
        hashSet.add(Integer.valueOf(j6c.V7));
        hashSet.add(Integer.valueOf(j6c.U7));
        hashSet.add(Integer.valueOf(j6c.T7));
        hashSet.add(Integer.valueOf(j6c.S7));
        hashSet.add(Integer.valueOf(j6c.R7));
        hashSet.add(Integer.valueOf(j6c.Q7));
        hashSet.add(Integer.valueOf(j6c.P7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.E7));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.j6));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.e7));
        hashSet.add(Integer.valueOf(j6c.ik));
        hashSet.add(Integer.valueOf(j6c.T5));
        hashSet.add(Integer.valueOf(j6c.v9));
        hashSet.add(Integer.valueOf(j6c.t9));
        hashSet.add(Integer.valueOf(j6c.u9));
        hashSet.add(Integer.valueOf(j6c.s9));
        hashSet.add(Integer.valueOf(j6c.r9));
        hashSet.add(Integer.valueOf(j6c.q9));
        hashSet.add(Integer.valueOf(j6c.p9));
        hashSet.add(Integer.valueOf(j6c.o9));
        hashSet.add(Integer.valueOf(j6c.n9));
        hashSet.add(Integer.valueOf(j6c.m9));
        hashSet.add(Integer.valueOf(j6c.l9));
        hashSet.add(Integer.valueOf(j6c.k9));
        hashSet.add(Integer.valueOf(j6c.j9));
        hashSet.add(Integer.valueOf(j6c.c9));
        hashSet.add(Integer.valueOf(j6c.T8));
        hashSet.add(Integer.valueOf(j6c.R8));
        hashSet.add(Integer.valueOf(j6c.V8));
        hashSet.add(Integer.valueOf(j6c.U8));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.O9));
        hashSet.add(Integer.valueOf(j6c.N9));
        hashSet.add(Integer.valueOf(j6c.qi));
        hashSet.add(Integer.valueOf(j6c.C5));
        hashSet.add(Integer.valueOf(j6c.y8));
        hashSet.add(Integer.valueOf(j6c.A8));
    }

    public final void b3() {
        sx4.d(this.j0, cyb.C(hwa.r.isEmpty() ? 0.0f : 1.0f, 1.0f - this.b.e, 1.0f - A3(), 1.0f - this.c.e));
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
        for (ap3 ap3Var : this.i0) {
            xo3 xo3Var = ap3Var.a;
            for (int i = 0; i < xo3Var.getChildCount(); i++) {
                View childAt = xo3Var.getChildAt(i);
                if (childAt != null && RecyclerView.U(childAt) >= ap3Var.d.f + 1) {
                    childAt.setAlpha(f);
                }
            }
        }
    }

    public final void c3() {
        sx4.d(this.n0, cyb.C(this.W0 != 2 ? 1.0f : 0.0f, this.f.e, 1.0f - A3(), 1.0f - this.c.e));
        qn3 qn3Var = this.I0;
        if (qn3Var != null) {
            qn3Var.invalidate();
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
        getMessagesController().i5(null);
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
        ap3 ap3Var = this.i0[0];
        ap3Var.d.K = z;
        if (z || !z2) {
            return;
        }
        boolean g0 = ap3Var.a.g0();
        ap3[] ap3VarArr = this.i0;
        if (g0) {
            ap3VarArr[0].a.post(new bm3(this, b));
        } else {
            ap3VarArr[0].d.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        po3 po3Var;
        if (this.K3.c()) {
            return false;
        }
        return this.W0 != 3 || (po3Var = this.D0) == null || po3Var.getVisibility() != 0 || this.D0.O <= 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean closeLastFragment() {
        if (!this.K3.c()) {
            return super.closeLastFragment();
        }
        this.K3.a();
        io3 io3Var = this.G0;
        if (io3Var == null) {
            return true;
        }
        io3Var.S();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        o30 o30Var = new o30(this, context, this.resourceProvider, (byte) 1);
        o30Var.setAllowOverlayTitle(true);
        o30Var.K0 = true;
        if (o30Var.J0 == null) {
            b6 b6Var = new b6(o30Var.getContext(), (byte) 0);
            o30Var.J0 = b6Var;
            o30Var.addView(b6Var);
        }
        m7c.l(o30Var, 3, j6c.n8, getResourceProvider());
        m7c.a(o30Var, j6c.t8, getResourceProvider(), true);
        m7c.l(o30Var, 1, j6c.p8, getResourceProvider());
        m7c.b(o30Var, j6c.s8, getResourceProvider(), true);
        if (o30Var.D1 == null) {
            c6 c6Var = new c6(o30Var, o30Var.getContext(), o30Var.N0, o30Var.S0);
            o30Var.D1 = c6Var;
            c6Var.setClipChildren(false);
            o30Var.addView(o30Var.D1);
        }
        o30Var.getAdditionalSubTitleOverlayContainer().setTranslationX(cm.M(4.0f));
        o30Var.getAdditionalSubTitleOverlayContainer().setTranslationY(-cm.M(3.0f));
        if (!this.inPreviewMode && (!cm.R1() || this.b3 == 0 || N3())) {
            return o30Var;
        }
        o30Var.setOccupyStatusBar(false);
        return o30Var;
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
    /* JADX WARN: Removed duplicated region for block: B:180:0x0e29  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0da0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0c56  */
    /* JADX WARN: Type inference failed for: r0v181, types: [bn9, xo3] */
    /* JADX WARN: Type inference failed for: r0v28, types: [dd2] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r12v7, types: [bn9, xo3] */
    /* JADX WARN: Type inference failed for: r12v8, types: [bn9, xo3] */
    /* JADX WARN: Type inference failed for: r12v9, types: [androidx.recyclerview.widget.RecyclerView, xo3] */
    /* JADX WARN: Type inference failed for: r3v18, types: [n7, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r3v283, types: [android.view.ViewGroup, t7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.ui.ActionBar.a] */
    /* JADX WARN: Type inference failed for: r5v23, types: [jn0] */
    /* JADX WARN: Type inference failed for: r9v34, types: [android.graphics.drawable.BitmapDrawable] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        byte b;
        float f;
        float f2;
        zw1 zw1Var;
        po3 po3Var;
        oo3 oo3Var;
        oo3 oo3Var2;
        ep3 ep3Var;
        vo3 vo3Var;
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
        cm.f3(new di1(context2, b2));
        this.S1 = null;
        this.Q1 = null;
        this.R1 = null;
        this.V1 = null;
        this.O1 = null;
        s6 w = this.actionBar.w();
        w.setTranslationX(-cm.M(5.0f));
        t7 a = w.a(0, R.drawable.outline_header_search);
        a.N();
        this.n0 = a;
        a.setOnClickListener(new gm3(this, 0 == true ? 1 : 0));
        byte b3 = 8;
        if (this.W0 == 2 || (N3() && v3(this.currentAccount, this.W0, this.b3, false).isEmpty())) {
            this.n0.setVisibility(8);
        }
        this.n0.setVisibility(8);
        byte b4 = 7;
        byte b5 = 3;
        if (!this.q2 && this.s2 == null && this.b3 == 0 && this.d3 == 0) {
            int i2 = j6c.n8;
            int themedColor = getThemedColor(i2);
            int i3 = j6c.p8;
            t7 t7Var = new t7(context2, themedColor, getThemedColor(i3));
            this.q0 = t7Var;
            t7Var.setText(on6.L0(2131751313).toUpperCase());
            if (this.q0.getTextView() != null) {
                m7c.X(this.q0.getTextView(), i3, getResourceProvider());
            }
            t7 t7Var2 = this.q0;
            m7c.R(t7Var2, t7Var2.getBackground(), null, m7c.M(i2), getResourceProvider());
            this.actionBar.addView(this.q0, zdf.d(-2, -2.0f, 53, 0.0f, 0.0f, 10.0f, 0.0f));
            this.q0.setOnClickListener(new gm3(this, b4));
            this.q0.setAlpha(0.0f);
            this.q0.setVisibility(8);
            this.r0 = new cd9(context2);
            c8 c8Var = new c8(this.resourceProvider, context2, false, true);
            this.s0 = c8Var;
            c8Var.setItemHeight(56);
            this.s0.k(on6.L0(2131748287), 0, this.r0);
            this.s0.setContentDescription(on6.L0(2131746207));
            t7 a2 = w.a(1, R.drawable.outline_header_lock_24);
            this.j0 = a2;
            a2.setContentDescription(on6.L0(2131754808));
            ?? c = w.c(3, new ColorDrawable(0));
            this.k0 = c;
            ew3 ew3Var = new ew3(context2, this.currentAccount);
            this.l0 = ew3Var;
            c.addView(ew3Var);
            this.k0.setContentDescription(on6.L0(2131751302));
            this.k0.setVisibility(8);
            F5(false, false);
        }
        oo3 oo3Var3 = new oo3(context2, this.resourceProvider, r113 == true ? 1 : 0);
        this.b0 = oo3Var3;
        oo3Var3.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        this.b0.setPivotX(0.0f);
        this.b0.setPivotY(0.0f);
        if (this.W0 == 0) {
            t7 a3 = w.a(-47, R.drawable.avd_speed);
            this.p0 = a3;
            cm.E2(a3);
            this.p0.setOnClickListener(new gm3(this, b3));
            this.b0.a(this.p0);
            this.b0.updateColors();
        }
        byte b6 = 5;
        this.b0.setCloseButtonOnClickListener(new lm3(this, b6));
        this.b0.r.setOnFocusChangeListener(new qu0(this, b6));
        ?? r3 = this.b0.r;
        byte b7 = 10;
        ida idaVar = new ida(r3, new i30(this, b7));
        this.c0 = idaVar;
        r3.addTextChangedListener(idaVar);
        this.b0.setSearchFiltersListener(new fo3(this));
        this.c0.a();
        if (this.W0 == 0) {
            t7 a4 = w.a(4, R.drawable.ic_ab_other);
            this.o0 = a4;
            a4.setContentDescription(on6.L0(2131754834));
            this.o0.setOnClickListener(new gm3(this, (byte) 9));
            this.o0.setOnLongClickListener(new km3(this, b5));
        }
        this.n0.setSearchFieldHint(on6.L0(2131745440));
        this.n0.setContentDescription(on6.L0(2131745440));
        if (this.q2) {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            int i4 = this.W0;
            if (i4 == 16) {
                this.actionBar.setTitle(on6.L0(2131753087));
            } else if (this.R0) {
                this.actionBar.setTitle(on6.L0(2131745856));
            } else if (this.S0) {
                this.actionBar.setTitle(on6.L0(2131746035));
            } else if (i4 == 3 && this.k2 == null) {
                this.actionBar.setTitle(on6.L0(2131750529));
            } else if (i4 == 10) {
                this.actionBar.setTitle(on6.L0(2131745266));
            } else if (i4 == 14) {
                boolean z = this.F2;
                if (!z || this.E2 || this.A2 || this.D2) {
                    boolean z2 = this.E2;
                    if (!z2 || z || this.A2 || this.D2) {
                        boolean z3 = this.A2;
                        if (z3 && !z2 && !z && !this.D2) {
                            this.actionBar.setTitle(on6.L0(2131752084));
                        } else if (!this.D2 || z2 || z || z3) {
                            this.actionBar.setTitle(on6.L0(2131745267));
                        } else {
                            this.actionBar.setTitle(on6.L0(2131752094));
                        }
                    } else {
                        this.actionBar.setTitle(on6.L0(2131752069));
                    }
                } else {
                    this.actionBar.setTitle(on6.L0(2131752096));
                }
            } else {
                TLRPC.RequestPeerType requestPeerType = this.K;
                if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                    Boolean bool = ((TLRPC.TL_requestPeerTypeUser) requestPeerType).bot;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        a aVar = this.actionBar;
                        if (booleanValue) {
                            aVar.setTitle(on6.L0(2131752096));
                        } else {
                            aVar.setTitle(on6.L0(2131752069));
                        }
                    } else {
                        this.actionBar.setTitle(on6.L0(2131752069));
                    }
                } else {
                    boolean z4 = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                    a aVar2 = this.actionBar;
                    if (z4) {
                        aVar2.setTitle(on6.L0(2131752094));
                    } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat) {
                        aVar2.setTitle(on6.L0(2131752084));
                    } else {
                        aVar2.setTitle(on6.L0(2131745267));
                    }
                }
            }
            m7c.h(j6c.X5, getResourceProvider(), this.actionBar);
        } else {
            if (this.s2 != null || this.b3 != 0 || this.d3 != 0) {
                ?? r4 = this.actionBar;
                af0 af0Var = new af0(false);
                this.j1 = af0Var;
                r4.setBackButtonDrawable(af0Var);
            }
            if (this.b3 != 0) {
                this.actionBar.setTitle(on6.L0(2131754121));
            } else if (this.d3 != 0) {
                this.actionBar.setTitle(gl3.l(this.e3));
                this.actionBar.setAdditionalTextLeft(cm.M(28.0f));
                this.h3 = new ld0(this.e3);
                xf0 xf0Var = new xf0(getContext());
                this.g3 = xf0Var;
                xf0Var.setRoundRadius(cm.M(11.0f));
                this.g3.g(this.e3, this.h3);
                this.actionBar.addView(this.g3, zdf.d(32, 32.0f, 83, 58.0f, 0.0f, 0.0f, 12.0f));
            } else {
                pm pmVar = new pm(cm.M(26.0f), null);
                this.I3 = pmVar;
                pmVar.a = true;
                Drawable e = y40.e(context2, R.drawable.telegram_logo_2);
                this.H3 = e;
                e.setBounds(0, cm.M(2.0f), this.H3.getIntrinsicWidth(), this.H3.getIntrinsicHeight() + cm.M(2.0f));
                Drawable drawable = this.H3;
                int themedColor2 = getThemedColor(j6c.Pl);
                this.G4 = themedColor2;
                drawable.setColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.L0(R.string.AppName));
                spannableStringBuilder.setSpan(new ImageSpan(this.H3), 0, spannableStringBuilder.length(), 33);
                this.actionBar.P(spannableStringBuilder, this.I3);
                K5(ztc.h(this.currentAccount).f(), false);
            }
            if (this.b3 == 0) {
                this.actionBar.setSupportsHolidayImage(true);
            }
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setTitleActionRunnable(new lm3(this, (byte) 6));
        int i5 = this.W0;
        if (((i5 == 0 && !this.q2) || i5 == 3) && this.b3 == 0 && this.d3 == 0 && TextUtils.isEmpty(this.s2)) {
            po3 po3Var2 = new po3(this, context2, this.resourceProvider);
            this.D0 = po3Var2;
            po3Var2.setVisibility(8);
            this.x = false;
            this.r.a(false, false);
            this.D0.setDelegate(new so3(this, context2));
        }
        int i6 = 17;
        if (this.w2 && ztc.c() > 1) {
            this.I1 = w.f(11, 0, cm.M(56.0f));
            ld0 ld0Var = new ld0();
            ld0Var.s(cm.M(12.0f));
            xf0 xf0Var2 = new xf0(context2);
            xf0Var2.setRoundRadius(cm.M(18.0f));
            this.I1.addView(xf0Var2, zdf.e(36, 36, 17));
            this.I1.setOnClickListener(new gm3(this, b7));
            this.I1.setOnLongClickListener(new km3(this, (byte) 2));
            TLRPC.User f3 = getUserConfig().f();
            ld0Var.q(f3);
            ImageReceiver imageReceiver = xf0Var2.getImageReceiver();
            int i7 = this.currentAccount;
            imageReceiver.d = i7;
            xf0Var2.k(qy5.m(i7, 1, f3), "50_50", qy5.n(f3), "50_50", (f3 == null || (userProfilePhoto = f3.photo) == null || (r9 = userProfilePhoto.strippedBitmap) == null) ? ld0Var : r9, f3);
        }
        byte b8 = 13;
        this.actionBar.setActionBarMenuOnItemClick(new xj2(this, b8));
        uo3 uo3Var = new uo3(this, context2);
        this.fragmentView = uo3Var;
        this.C4 = new tm3(this, uo3Var, new PointF(), r112 == true ? 1 : 0);
        int i8 = (this.b3 == 0 && this.d3 == 0 && (((i = this.W0) == 0 && !this.q2) || i == 3)) ? 2 : 1;
        this.i0 = new ap3[i8];
        int i9 = 0;
        while (true) {
            byte b9 = 12;
            if (i9 >= i8) {
                break;
            }
            ap3 ap3Var = new ap3(this, context2);
            uo3Var.addView(ap3Var, zdf.c(-1.0f, -1));
            ap3Var.s = this.W0;
            this.i0[i9] = ap3Var;
            js4 js4Var = new js4(context2);
            ap3Var.x = js4Var;
            js4Var.setViewType(7);
            ap3Var.x.setVisibility(b3);
            ap3Var.addView(ap3Var.x, zdf.e(-2, -2, i6));
            xo3 xo3Var = new xo3(this, context2, ap3Var);
            ap3Var.a = xo3Var;
            this.glassEngine.b(xo3Var);
            xo3 xo3Var2 = ap3Var.a;
            ap3Var.b = new lq(xo3Var2, b8);
            xo3Var2.setAllowStopHeaveOperations(true);
            ap3Var.a.setAccessibilityEnabled(r11);
            ap3Var.a.w1(r11, true);
            ap3Var.a.setClipToPadding(r11);
            ap3Var.a.setPivotY(0.0f);
            if (this.W0 == 15) {
                m7c.h(j6c.U6, getResourceProvider(), ap3Var.a);
            }
            ap3Var.y = new an3(ap3Var.a, ap3Var);
            ap3Var.a.setVerticalScrollBarEnabled(true);
            ap3Var.a.setInstantClick(true);
            cn3 cn3Var = new cn3(this, ap3Var);
            ap3Var.c = cn3Var;
            cn3Var.i1(1);
            ap3Var.a.setLayoutManager(ap3Var.c);
            ap3Var.a.setVerticalScrollbarPosition(on6.a0 ? 1 : 2);
            ap3Var.addView(ap3Var.a, zdf.c(-1.0f, -1));
            byte b10 = 26;
            ap3Var.a.setOnItemClickListener(new oa2(this, ap3Var, b10));
            ap3Var.a.setOnItemLongClickListener(new yk2(this, ap3Var, r11, b10));
            ap3Var.f = new zo3(this, ap3Var);
            ap3Var.H = new fm9(ap3Var.a, r11);
            e66 e66Var = new e66(ap3Var.f);
            ap3Var.e = e66Var;
            e66Var.h(ap3Var.a);
            ap3Var.a.setOnScrollListener(new en3(this, ap3Var));
            ap3Var.w = hwa.m1 ? (byte) 2 : r11;
            if (ap3Var.n == null && this.b3 == 0 && this.d3 == 0) {
                ap3Var.n = new fn3(on6.L0(2131754715), on6.L0(2131754717), ap3Var);
                boolean F3 = F3();
                fn3 fn3Var = ap3Var.n;
                if (F3) {
                    fn3Var.g();
                } else {
                    fn3Var.b();
                }
                ap3Var.n.X = ap3Var.w != 0 ? true : r11;
            }
            uo3 uo3Var2 = uo3Var;
            int i10 = i9;
            int i11 = i8;
            gn3 gn3Var = new gn3(this, this, context, ap3Var.s, this.b3, this.q2, arrayList, this.currentAccount, this.K, ap3Var);
            context2 = context;
            ap3Var.d = gn3Var;
            gn3Var.O = ap3Var.a;
            gn3Var.U = this.y2;
            if (ap3Var.s == 3) {
                gn3Var.n = getMessagesController().l5() && (vo3Var = this.H2) != null && vo3Var.I();
            }
            if (cm.R1()) {
                long j = this.u2.a;
                if (j != 0) {
                    ap3Var.d.s = j;
                }
            }
            gn3 gn3Var2 = ap3Var.d;
            gn3Var2.P = ap3Var.n;
            ap3Var.a.setAdapter(gn3Var2);
            ap3Var.a.setEmptyView((this.b3 == 0 && this.d3 == 0) ? ap3Var.x : null);
            f87 f87Var = new f87(ap3Var.a, ap3Var.c);
            ap3Var.r = f87Var;
            f87Var.c = true;
            f87Var.d = true;
            f87Var.h = new hm3(this, b9);
            if (i10 != 0) {
                this.i0[i10].setVisibility(8);
            }
            i9 = i10 + 1;
            uo3Var = uo3Var2;
            i8 = i11;
            i6 = 17;
            b8 = 13;
            r11 = 0;
            b3 = 8;
        }
        uo3 uo3Var3 = uo3Var;
        byte b11 = 3;
        dp3 dp3Var = new dp3(context2);
        this.P1 = dp3Var;
        int i12 = j6c.X5;
        dp3Var.setColor(j6c.t0(i12));
        uo3Var3.addView(this.P1, zdf.e(-1, 100, 48));
        this.F0 = uo3Var3.getChildCount();
        vca vcaVar = new vca((Activity) getContext());
        this.d0 = vcaVar;
        uo3Var3.addView(vcaVar, zdf.d(-1, 50.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
        vca vcaVar2 = this.d0;
        nn0 n = pfe.n(this.resourceProvider);
        ?? r5 = this.A4;
        hn0 b12 = r5.b(vcaVar2, n);
        wz8.s(b12, cm.M(18.0f), 6.666f);
        this.d0.setPadding(0, cm.M(7.0f), 0, cm.M(7.0f));
        this.d0.setBlurredBackground(b12);
        jp4 jp4Var = new jp4(getParentActivity(), null);
        this.f0 = jp4Var;
        jp4Var.setPadding(0, cm.M(3.0f), 0, cm.M(3.0f));
        jp4 jp4Var2 = this.f0;
        jp4Var2.m3 = false;
        jp4Var2.setOnItemClickListener(new im3(this, b2));
        this.d0.addView(this.f0, zdf.e(-1, -1, 48));
        sx4 sx4Var = new sx4(this.resourceProvider, context2, true);
        this.y0 = sx4Var;
        sx4Var.setContentDescription(on6.L0(2131744079));
        this.y0.setImageResource(R.drawable.outline_fab_story_24);
        this.y0.setOnClickListener(new gm3(this, (byte) 19));
        uo3Var3.addView(this.y0, sx4.c());
        sx4 sx4Var2 = new sx4(context2, this.resourceProvider);
        this.x0 = sx4Var2;
        uo3Var3.addView(sx4Var2, sx4.b());
        this.x0.setOnClickListener(new gm3(this, (byte) 28));
        if (!N3() && this.W0 == 0 && ep7.s1(this.currentAccount).d4.getBoolean("storyhint", true)) {
            pr5 pr5Var = new pr5(context2, 2);
            pr5Var.s(8.0f);
            pr5Var.d = 8000L;
            pr5Var.j(true);
            pr5Var.h = cm.M(165.0f);
            pr5Var.r(true);
            pr5Var.v(cm.J2(on6.L0(2131744236), qtb.l(context2), "%s"));
            pr5Var.p(1.0f, -40.0f);
            pr5Var.i(getThemedColor(j6c.oj));
            pr5Var.u0 = new lm3(this, (byte) 13);
            this.t0 = pr5Var;
            uo3Var3.addView(pr5Var, zdf.d(-1, 160.0f, 87, 0.0f, 0.0f, 80.0f, 0.0f));
        }
        L5();
        this.e0 = null;
        if (this.q2 || this.W0 != 0) {
            b = 4;
            f = 72.0f;
            if (this.W0 == 3 || l3()) {
                dd2 dd2Var = new dd2(context2);
                this.D1 = dd2Var;
                dd2Var.setClipChildren(false);
                ?? r0 = this.D1;
                kod kodVar = this.w;
                r0.setWindowInsetsProvider(kodVar);
                dd2 dd2Var2 = this.D1;
                dd2Var2.setInputIslandBubbleDrawable(r5.b(dd2Var2, pfe.n(this.resourceProvider)));
                dd2 dd2Var3 = this.D1;
                dd2Var3.setUnderKeyboardBackgroundDrawable(this.y4.b(dd2Var3, pfe.n(this.resourceProvider)));
                rn0 rn0Var = new rn0(this.B4.b(this.D1, null));
                if (!hwa.f() || fk6.e(262144)) {
                    rn0Var.b(cm.M(72.0f), true);
                }
                this.D1.setBackgroundWithFadeDrawable(rn0Var);
                FrameLayout inputIslandBubbleContainer = this.D1.getInputIslandBubbleContainer();
                this.E1 = inputIslandBubbleContainer;
                inputIslandBubbleContainer.setClipChildren(false);
                this.F1 = this.D1.getInAppKeyboardBubbleContainer();
                jn3 jn3Var = this.G1;
                if (jn3Var != null) {
                    jn3Var.i1();
                }
                jn3 jn3Var2 = new jn3(this, getParentActivity(), uo3Var3);
                this.G1 = jn3Var2;
                jn3Var2.setInAppInsetsController(kodVar);
                this.G1.l6 = false;
                uo3Var3.setClipChildren(false);
                uo3Var3.setClipToPadding(false);
                jn3 jn3Var3 = this.G1;
                jn3Var3.getClass();
                jn3Var3.a3 = !cm.E && ((zw1Var = jn3Var3.H3) == null || !zw1Var.isInBubbleMode());
                this.G1.I1(false, false, false);
                this.G1.T1(true, false);
                this.G1.r2.setPadding(0, cm.M(1.0f), cm.M(20.0f), 0);
                f2 = 0.0f;
                this.G1.getSendButton().setAlpha(0.0f);
                this.G1.setViewParentForEmoji(this.F1);
                this.E1.addView(this.G1, zdf.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
                uo3Var3.addView(this.D1.getFadeView(), zdf.c(-1.0f, -1));
                uo3Var3.addView(this.D1, zdf.c(-1.0f, -1));
                if (G3() || this.J2 != null || this.K2 != null) {
                    K2(this.e4);
                    this.e4 = null;
                }
                this.G1.setDelegate(new kn3(this));
                ln3 ln3Var = new ln3(this, context2, this.resourceProvider);
                this.H1 = ln3Var;
                int M = cm.M(52.0f);
                int M2 = cm.M(38.0f);
                ln3Var.O = M;
                ln3Var.P = M2;
                ln3 ln3Var2 = this.H1;
                float M3 = cm.M(7.0f);
                float M4 = cm.M(8.0f);
                ln3Var2.S = M3;
                ln3Var2.T = M4;
                ln3 ln3Var3 = this.H1;
                ln3Var3.w0 = true;
                uo3Var3.addView(ln3Var3, zdf.e(v18.u1, 50, 85));
                this.H1.setScrimViewBackgroundColor(getThemedColor(i12));
                this.H1.setOnClickListener(new gm3(this, b));
                this.H1.setOnLongClickListener(new km3(this, (byte) 0));
                this.H1.setVisibility(8);
                this.H1.setScaleX(0.2f);
                this.H1.setScaleY(0.2f);
                this.H1.setAlpha(0.0f);
                le9.p(this.J1, cm.M(12.0f));
                po3Var = this.D0;
                if (po3Var != null) {
                    hn0 b13 = r5.b(po3Var, pfe.r(this.resourceProvider));
                    wz8.s(b13, cm.M(18.0f), 6.666f);
                    this.D0.setPadding(0, cm.M(7.0f), 0, cm.M(7.0f));
                    this.D0.setBlurredBackground(b13);
                    this.D0.l(new lm3(this, (byte) 2), new lm3(this, b));
                    uo3Var3.addView(this.D0, zdf.d(-1, -2.0f, 48, 4.0f, 0.0f, 4.0f, 0.0f));
                }
                oo3Var = this.b0;
                if (oo3Var != null) {
                    oo3Var.setupBlurredBackground(r5.b(oo3Var, pfe.n(this.resourceProvider)));
                }
                qn3 qn3Var = new qn3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
                this.I0 = qn3Var;
                qn3Var.setActionBar(this.actionBar);
                this.I0.setMenuItemsOffset(!N3() ? cm.M(68.0f) : cm.O(16.66f));
                qn3 qn3Var2 = this.I0;
                qn3Var2.p0 = false;
                qn3Var2.setVisibility(8);
                this.Q = false;
                this.P = false;
                this.O = false;
                if (this.q2 && this.W0 == 3) {
                    ep7.s1(this.currentAccount).I1();
                }
                uo3Var3.addView(this.actionBar, zdf.c(-2.0f, -1));
                if (!this.q2) {
                    zn znVar = new zn(context2);
                    this.J3 = znVar;
                    uo3Var3.addView(znVar, zdf.e(20, 20, 51));
                }
                oo3Var2 = this.b0;
                if (oo3Var2 != null) {
                    uo3Var3.addView(oo3Var2, zdf.d(-1, 48.0f, 48, 7.0f, -2.0f, 7.0f, 0.0f));
                }
                this.B0 = uo3Var3.getChildCount();
                UndoView[] undoViewArr = this.C0;
                undoViewArr[0] = null;
                undoViewArr[1] = null;
                if (this.a0) {
                    this.actionBar.getTitlesContainer().setTranslationX(cm.M(4.0f));
                    m7c.d(this.actionBar, j6c.Pl, getResourceProvider());
                }
                if (this.b3 == 0 || this.d3 != 0) {
                    this.i0[0].a.setGlowColor(getThemedColor(i12));
                    m7c.b(this.actionBar, j6c.I8, getResourceProvider(), false);
                    m7c.a(this.actionBar, j6c.H8, getResourceProvider(), false);
                    this.actionBar.O(getThemedColor(j6c.K8), false);
                    this.actionBar.O(getThemedColor(j6c.L8), true);
                }
                if (!this.q2 && this.W0 == 0) {
                    wb wbVar = new wb((byte) 12, context2, this);
                    this.O0 = wbVar;
                    wbVar.setForeground(new ColorDrawable(lq2.o(getThemedColor(i12), 100)));
                    this.O0.setFocusable(false);
                    this.O0.setImportantForAccessibility(2);
                    this.O0.setOnClickListener(new gm3(this, (byte) 6));
                    this.O0.setVisibility(8);
                    uo3Var3.addView(this.O0, zdf.c(-1.0f, -1));
                }
                this.k1.setColor(getThemedColor(i12));
                this.v3 = false;
                if (this.s2 == null) {
                    s5(true, false);
                    this.b0.r.setText(this.s2);
                    this.b0.r.setSelection(this.s2.length());
                } else if (this.t2 != null) {
                    t5(true, false, false, true);
                    this.c0.b(true);
                    this.b0.r.setText(this.t2);
                    this.b0.r.setSelection(this.t2.length());
                    this.t2 = null;
                    oo3 oo3Var4 = this.b0;
                    if (oo3Var4 != null) {
                        oo3Var4.setTranslationY(B3() + (-cm.M(36.0f)));
                    }
                } else {
                    s5(false, false);
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    FilesMigrationService.a(this);
                }
                a aVar3 = this.actionBar;
                uo3 uo3Var4 = (uo3) this.fragmentView;
                Objects.requireNonNull(uo3Var4);
                aVar3.setDrawBlurBackground(new lz2(uo3Var4, (byte) 23));
                this.K3 = new tn3(this, context2, uo3Var3, context2);
                B5(true, false);
                this.K3.setOpenProgress(f2);
                uo3Var3.addView(this.I0, zdf.c(81.0f, -1));
                uo3Var3.addView(this.K3, zdf.c(-1.0f, -1));
                this.J0 = new cp3(context2);
                ep3Var = this.O1;
                if (ep3Var != null) {
                    uo3Var3.addView(ep3Var, zdf.d(-1, -2.0f, 48, 0.0f, -14.0f, 0.0f, 0.0f));
                }
                if (this.d3 != 0 && this.W0 != 3 && dg2.c(this.e3)) {
                    mq2 mq2Var = new mq2(R.drawable.filled_add_album);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("+ ");
                    spannableStringBuilder2.append((CharSequence) on6.L0(2131751948));
                    spannableStringBuilder2.setSpan(mq2Var, 0, 1, 33);
                    f71 f71Var = new f71(context2, this.resourceProvider);
                    this.z0 = f71Var;
                    f71Var.f();
                    this.z0.setText(spannableStringBuilder2);
                    this.z0.setOnClickListener(new tj3(this, new ee[1], b11));
                    s12 s12Var = new s12(getContext());
                    this.A0 = s12Var;
                    s12Var.setupColorKey(j6c.U6);
                    this.A0.setFadeZoneBottom(cm.M(f) + cm.n);
                    this.A0.setFadeHeightBottom(cm.M(24.0f));
                    uo3Var3.addView(this.A0, zdf.g());
                    uo3Var3.addView(this.z0, zdf.f(48.0f, -1, 80, cm.M(12.0f), 0, cm.M(12.0f), cm.M(12.0f) + cm.n));
                }
                N5(false);
                E5(false);
                i3();
                f3();
                h3();
                g3();
                e3();
                Y2();
                this.b0.setBlurredBackgroundVisibility(this.b.e);
                this.glassEngine.a = new hm3(this, (byte) 6);
                View view = this.fragmentView;
                hm3 hm3Var = new hm3(this, (byte) 7);
                WeakHashMap weakHashMap = c2d.a;
                u1d.i(view, hm3Var);
                return this.fragmentView;
            }
        } else {
            ep3 ep3Var2 = new ep3(context2);
            this.O1 = ep3Var2;
            byte b14 = 17;
            ep3Var2.setOnAnimatedHeightChangedListener(new lm3(this, b14));
            hn0 a5 = r5.a(this.O1);
            a5.q(pfe.n(this.resourceProvider));
            a5.r(cm.M(7.0f));
            f = 72.0f;
            this.O1.setPadding(cm.M(11.0f), cm.M(21.0f), cm.M(11.0f), cm.M(21.0f));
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
            hn3 hn3Var = new hn3(this, context2, this, (byte) 0);
            this.K1 = hn3Var;
            this.L1.addView(hn3Var);
            hn3 hn3Var2 = new hn3(this, context2, this, (byte) 1);
            this.M1 = hn3Var2;
            this.N1.addView(hn3Var2);
            this.O1.setCallFragmentContextView(this.M1);
            aq3 aq3Var = new aq3(context2);
            this.R1 = aq3Var;
            aq3Var.setBackground(j6c.K0(false));
            z5();
            c91.k0(new cm3(this, (byte) 0));
            c91.t0(new ob2(this, b14));
            this.O1.addView(this.R1);
            if (this.d3 != 0) {
                as2 as2Var = new as2(this.resourceProvider, context2, true);
                this.V1 = as2Var;
                as2Var.a(-14899731, -15497247, R.drawable.filled_requests_24, on6.L0(2131751854), null, false);
                this.V1.setUnreadMode(true);
                this.V1.setBackground(j6c.K0(false));
                this.V1.setOnClickListener(new gm3(this, b11));
                this.O1.addView(this.V1);
                S2(false);
            }
        }
        f2 = 0.0f;
        po3Var = this.D0;
        if (po3Var != null) {
        }
        oo3Var = this.b0;
        if (oo3Var != null) {
        }
        qn3 qn3Var3 = new qn3(this, context2, this, this.currentAccount, N3() ? 1 : 0);
        this.I0 = qn3Var3;
        qn3Var3.setActionBar(this.actionBar);
        this.I0.setMenuItemsOffset(!N3() ? cm.M(68.0f) : cm.O(16.66f));
        qn3 qn3Var22 = this.I0;
        qn3Var22.p0 = false;
        qn3Var22.setVisibility(8);
        this.Q = false;
        this.P = false;
        this.O = false;
        if (this.q2) {
            ep7.s1(this.currentAccount).I1();
        }
        uo3Var3.addView(this.actionBar, zdf.c(-2.0f, -1));
        if (!this.q2) {
        }
        oo3Var2 = this.b0;
        if (oo3Var2 != null) {
        }
        this.B0 = uo3Var3.getChildCount();
        UndoView[] undoViewArr2 = this.C0;
        undoViewArr2[0] = null;
        undoViewArr2[1] = null;
        if (this.a0) {
        }
        if (this.b3 == 0) {
        }
        this.i0[0].a.setGlowColor(getThemedColor(i12));
        m7c.b(this.actionBar, j6c.I8, getResourceProvider(), false);
        m7c.a(this.actionBar, j6c.H8, getResourceProvider(), false);
        this.actionBar.O(getThemedColor(j6c.K8), false);
        this.actionBar.O(getThemedColor(j6c.L8), true);
        if (!this.q2) {
            wb wbVar2 = new wb((byte) 12, context2, this);
            this.O0 = wbVar2;
            wbVar2.setForeground(new ColorDrawable(lq2.o(getThemedColor(i12), 100)));
            this.O0.setFocusable(false);
            this.O0.setImportantForAccessibility(2);
            this.O0.setOnClickListener(new gm3(this, (byte) 6));
            this.O0.setVisibility(8);
            uo3Var3.addView(this.O0, zdf.c(-1.0f, -1));
        }
        this.k1.setColor(getThemedColor(i12));
        this.v3 = false;
        if (this.s2 == null) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
        }
        a aVar32 = this.actionBar;
        uo3 uo3Var42 = (uo3) this.fragmentView;
        Objects.requireNonNull(uo3Var42);
        aVar32.setDrawBlurBackground(new lz2(uo3Var42, (byte) 23));
        this.K3 = new tn3(this, context2, uo3Var3, context2);
        B5(true, false);
        this.K3.setOpenProgress(f2);
        uo3Var3.addView(this.I0, zdf.c(81.0f, -1));
        uo3Var3.addView(this.K3, zdf.c(-1.0f, -1));
        this.J0 = new cp3(context2);
        ep3Var = this.O1;
        if (ep3Var != null) {
        }
        if (this.d3 != 0) {
            mq2 mq2Var2 = new mq2(R.drawable.filled_add_album);
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder("+ ");
            spannableStringBuilder22.append((CharSequence) on6.L0(2131751948));
            spannableStringBuilder22.setSpan(mq2Var2, 0, 1, 33);
            f71 f71Var2 = new f71(context2, this.resourceProvider);
            this.z0 = f71Var2;
            f71Var2.f();
            this.z0.setText(spannableStringBuilder22);
            this.z0.setOnClickListener(new tj3(this, new ee[1], b11));
            s12 s12Var2 = new s12(getContext());
            this.A0 = s12Var2;
            s12Var2.setupColorKey(j6c.U6);
            this.A0.setFadeZoneBottom(cm.M(f) + cm.n);
            this.A0.setFadeHeightBottom(cm.M(24.0f));
            uo3Var3.addView(this.A0, zdf.g());
            uo3Var3.addView(this.z0, zdf.f(48.0f, -1, 80, cm.M(12.0f), 0, cm.M(12.0f), cm.M(12.0f) + cm.n));
        }
        N5(false);
        E5(false);
        i3();
        f3();
        h3();
        g3();
        e3();
        Y2();
        this.b0.setBlurredBackgroundVisibility(this.b.e);
        this.glassEngine.a = new hm3(this, (byte) 6);
        View view2 = this.fragmentView;
        hm3 hm3Var2 = new hm3(this, (byte) 7);
        WeakHashMap weakHashMap2 = c2d.a;
        u1d.i(view2, hm3Var2);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, hv6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        tn3 tn3Var;
        wb wbVar;
        po3 po3Var;
        if (!this.v3 && (((tn3Var = this.K3) == null || !tn3Var.c()) && (((wbVar = this.O0) == null || wbVar.getVisibility() != 0) && ((po3Var = this.D0) == null || !po3Var.n)))) {
            if (motionEvent.getY() >= this.actionBar.getMeasuredHeight()) {
                po3 po3Var2 = this.D0;
                boolean z2 = po3Var2 == null || po3Var2.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getFirstTabId();
                po3 po3Var3 = this.D0;
                boolean z3 = po3Var3 == null || po3Var3.getTabsCount() < 2 || this.D0.getCurrentTabId() == this.D0.getLastTabId();
                hwa.m(this.currentAccount);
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
        sx4.d(this.p0, cyb.C(this.b.e, 1.0f - A3(), 1.0f - this.c.e, this.d.e));
    }

    public final void d4(int i, y56 y56Var) {
        if (this.currentAccount != i) {
            y56Var.v();
            if (getParentActivity() == null) {
                return;
            }
            vo3 vo3Var = this.H2;
            LaunchActivity launchActivity = (LaunchActivity) getParentActivity();
            ArrayList arrayList = this.I2;
            String str = this.J2;
            CharSequence charSequence = this.K2;
            jn3 jn3Var = this.G1;
            CharSequence fieldText = jn3Var != null ? jn3Var.getFieldText() : null;
            launchActivity.N0(i);
            bp3 bp3Var = new bp3(this.arguments);
            bp3Var.H2 = vo3Var;
            if (arrayList == null || arrayList.isEmpty()) {
                if (str != null) {
                    bp3Var.g5(fieldText, str);
                } else if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        bp3Var.K2 = null;
                    } else {
                        bp3Var.K2 = charSequence;
                        bp3Var.J2 = null;
                        bp3Var.I2 = null;
                        if (bp3Var.G1 != null) {
                            bp3Var.K2(fieldText);
                        } else {
                            bp3Var.e4 = fieldText;
                        }
                    }
                }
            } else if (arrayList.isEmpty()) {
                bp3Var.I2 = null;
            } else {
                bp3Var.I2 = arrayList;
                bp3Var.J2 = null;
                bp3Var.R2 = false;
                if (bp3Var.G1 != null) {
                    bp3Var.K2(fieldText);
                } else {
                    bp3Var.e4 = fieldText;
                }
            }
            launchActivity.u0(bp3Var, false, true);
        }
    }

    public final void d5(boolean z) {
        ap3 ap3Var;
        if (hwa.o() <= 1 || !fk6.e(32768)) {
            return;
        }
        ap3[] ap3VarArr = this.i0;
        if (z) {
            if (ap3VarArr != null && (ap3Var = ap3VarArr[0]) != null) {
                ap3Var.setLayerType(2, null);
                this.i0[0].setClipChildren(false);
                this.i0[0].setClipToPadding(false);
                this.i0[0].a.setClipChildren(false);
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
        if (ap3VarArr != null) {
            int i = 0;
            while (true) {
                ap3[] ap3VarArr2 = this.i0;
                if (i >= ap3VarArr2.length) {
                    break;
                }
                ap3 ap3Var2 = ap3VarArr2[i];
                if (ap3Var2 != null) {
                    ap3Var2.setLayerType(0, null);
                    ap3Var2.setClipChildren(true);
                    ap3Var2.setClipToPadding(true);
                    ap3Var2.a.setClipChildren(true);
                }
                i++;
            }
        }
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            aVar2.setLayerType(0, null);
        }
        qn3 qn3Var = this.I0;
        if (qn3Var != null) {
            qn3Var.setLayerType(0, null);
        }
        View view2 = this.fragmentView;
        if (view2 != null) {
            ((ViewGroup) view2).setClipChildren(true);
            this.fragmentView.requestLayout();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:437:0x05a9, code lost:
    
        if (dg2.S(r1.N0, r11) == false) goto L368;
     */
    /* JADX WARN: Removed duplicated region for block: B:379:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:385:? A[RETURN, SYNTHETIC] */
    @Override // r18
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        int i3;
        ko7 ko7Var;
        int i4;
        char c;
        boolean booleanValue;
        boolean z2;
        wda wdaVar;
        wda wdaVar2;
        int i5;
        boolean z3;
        byte b = 2;
        int i6 = 0;
        if (i == v18.r) {
            if (this.i0 == null || this.X1) {
                return;
            }
            int i7 = 0;
            while (true) {
                ap3[] ap3VarArr = this.i0;
                if (i7 >= ap3VarArr.length) {
                    break;
                }
                ap3 ap3Var = ap3VarArr[i7];
                boolean Q4 = Q4(ap3Var);
                if (this.E3 && Q4) {
                    cm.g3(new l43(this, ap3Var, objArr, b), 160L);
                } else {
                    int length = objArr.length;
                    W4(ap3Var);
                }
                i7++;
            }
            po3 po3Var = this.D0;
            if (po3Var != null && po3Var.getVisibility() == 0) {
                this.D0.d();
            }
            O5(-1, true);
            this.E3 = false;
            return;
        }
        if (i == v18.v5) {
            P5(0, true);
            ap3[] ap3VarArr2 = this.i0;
            if (ap3VarArr2 != null) {
                int length2 = ap3VarArr2.length;
                while (i6 < length2) {
                    ap3 ap3Var2 = ap3VarArr2[i6];
                    if (ap3Var2.getVisibility() == 0 && Q4(ap3Var2)) {
                        lm3 lm3Var = this.W3;
                        cm.r(lm3Var);
                        cm.g3(lm3Var, 100L);
                        return;
                    }
                    i6++;
                }
                return;
            }
            return;
        }
        if (i == v18.V) {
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
                ap3[] ap3VarArr3 = this.i0;
                if (i6 >= ap3VarArr3.length) {
                    return;
                }
                W4(ap3VarArr3[i6]);
                i6++;
            }
        } else {
            ArrayList arrayList = null;
            if (i == v18.f2) {
                po3 po3Var2 = this.D0;
                if (po3Var2 == null || po3Var2.getVisibility() != 0) {
                    return;
                }
                po3 po3Var3 = this.D0;
                int defaultTabId = po3Var3.getDefaultTabId();
                ev evVar = po3Var3.J;
                ArrayList arrayList2 = po3Var3.h;
                int i8 = po3Var3.q0.get(defaultTabId, -1);
                if (i8 < 0 || i8 >= arrayList2.size()) {
                    return;
                }
                sn4 sn4Var = (sn4) arrayList2.get(i8);
                if (sn4Var.d == po3Var3.N.m(sn4Var.a) || po3Var3.N.m(sn4Var.a) < 0) {
                    return;
                }
                evVar.m1();
                if (po3Var3.r0.get(i8) != sn4Var.a(true) || po3Var3.m0) {
                    po3Var3.m0 = true;
                    po3Var3.requestLayout();
                    evVar.setItemAnimator(po3Var3.x0);
                    w92 w92Var = po3Var3.M;
                    if (w92Var != null) {
                        w92Var.f();
                    }
                    po3Var3.Q = 0;
                    sn4 e = po3Var3.e();
                    if (e != null) {
                        e.b(on6.M0(2131750766, null));
                    }
                    int size = arrayList2.size();
                    while (i6 < size) {
                        po3Var3.Q = le9.w(24.0f, ((sn4) arrayList2.get(i6)).a(true), po3Var3.Q);
                        i6++;
                    }
                    return;
                }
                return;
            }
            if (i == v18.e5) {
                P5(0, true);
                return;
            }
            if (i == v18.d5) {
                P5(0, true);
                return;
            }
            if (i == v18.n4) {
                if (this.i0 != null) {
                    int i9 = 0;
                    while (true) {
                        ap3[] ap3VarArr4 = this.i0;
                        if (i9 >= ap3VarArr4.length) {
                            break;
                        }
                        xo3 xo3Var = ap3VarArr4[i9].a;
                        if (xo3Var != null) {
                            for (int i10 = 0; i10 < xo3Var.getChildCount(); i10++) {
                                View childAt = xo3Var.getChildAt(i10);
                                if (childAt != null) {
                                    childAt.invalidate();
                                }
                            }
                        }
                        i9++;
                    }
                }
                po3 po3Var4 = this.D0;
                if (po3Var4 != null) {
                    po3Var4.getTabsContainer().m1();
                    return;
                }
                return;
            }
            if (i == v18.N4) {
                a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.r(true);
                    return;
                }
                return;
            }
            if (i == v18.F4) {
                F5(false, false);
                return;
            }
            if (i == 2) {
                Integer num = (Integer) objArr[0];
                P5(num.intValue(), true);
                po3 po3Var5 = this.D0;
                if (po3Var5 != null && po3Var5.getVisibility() == 0) {
                    int intValue = num.intValue();
                    int i11 = ep7.z5;
                    if ((intValue & 256) != 0) {
                        this.D0.d();
                    }
                }
                if (this.d3 != 0) {
                    int intValue2 = num.intValue();
                    int i12 = ep7.z5;
                    if ((intValue2 & TLObject.FLAG_13) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.d3));
                        this.e3 = M0;
                        this.actionBar.setTitle(gl3.l(M0));
                        this.g3.g(this.e3, this.h3);
                    }
                }
                if (this.i0 != null) {
                    while (i6 < this.i0.length) {
                        int intValue3 = num.intValue();
                        int i13 = ep7.z5;
                        if ((intValue3 & 4) != 0) {
                            this.i0[i6].d.P(true);
                        }
                        i6++;
                    }
                }
                K5(ztc.h(i2).f(), true);
                return;
            }
            int i14 = v18.J2;
            boolean[] zArr = J4;
            if (i == i14) {
                zArr[this.currentAccount] = false;
                return;
            }
            if (i == v18.a0) {
                P5(0, true);
                return;
            }
            if (i == v18.N) {
                if (this.i0 == null || this.X1) {
                    return;
                }
                sx4 sx4Var = this.x0;
                if (sx4Var != null) {
                    z3 = sx4Var.getProgressVisible();
                    this.x0.b.a(false, true);
                } else {
                    z3 = false;
                }
                for (ap3 ap3Var3 : this.i0) {
                    ap3Var3.d.e = false;
                }
                if (z3) {
                    b5(0.0f);
                    ValueAnimator valueAnimator = this.h0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(this.g0, 1.0f).setDuration(250L);
                    this.h0 = duration;
                    duration.setInterpolator(i83.f);
                    this.h0.addUpdateListener(new em3(this, (byte) 0));
                    this.h0.start();
                }
                int i15 = 0;
                boolean z4 = false;
                while (true) {
                    ap3[] ap3VarArr5 = this.i0;
                    if (i15 >= ap3VarArr5.length) {
                        break;
                    }
                    if (!ap3VarArr5[i15].a() || getMessagesController().D0() > 10) {
                        z4 = true;
                    } else {
                        this.i0[i15].d.f();
                    }
                    i15++;
                    z4 = z4;
                }
                if (z4) {
                    P5(0, true);
                    return;
                }
                return;
            }
            if (i != v18.j0) {
                if (i == v18.h0) {
                    P5(0, true);
                    return;
                }
                if (i == v18.I || i == v18.J || i == v18.L) {
                    int i16 = ep7.z5;
                    P5(TLObject.FLAG_12, true);
                    return;
                }
                if (i == v18.p0) {
                    b3();
                    return;
                }
                byte b2 = 15;
                if (i == v18.R0) {
                    io3 io3Var = this.G0;
                    if (io3Var == null || (wdaVar2 = io3Var.h0) == null || (i5 = wdaVar2.l0) == 15) {
                        return;
                    }
                    int i17 = wdaVar2.w0;
                    sr7.a0(i17).a.b(new cu(i17, i5, (Object) new sq3(wdaVar2), (byte) 6));
                    return;
                }
                if (i == v18.u0) {
                    int i18 = ep7.z5;
                    P5(32768, true);
                    return;
                }
                if (i == v18.U0) {
                    io3 io3Var2 = this.G0;
                    if (io3Var2 == null || (wdaVar = io3Var2.h0) == null) {
                        return;
                    }
                    wdaVar.f();
                    return;
                }
                if (i == v18.V1) {
                    int connectionState = ConnectionsManager.getInstance(k5.a(i2).a).getConnectionState();
                    if (this.i2 != connectionState) {
                        this.i2 = connectionState;
                        F5(true, false);
                        return;
                    }
                    return;
                }
                if (i == v18.g5) {
                    F5(true, false);
                    io3 io3Var3 = this.G0;
                    if (io3Var3 != null) {
                        int currentPosition = io3Var3.getCurrentPosition();
                        ap0 ap0Var = io3Var3.c0;
                        J5(ap0Var != null && ap0Var.h(currentPosition) == 2);
                        return;
                    }
                    return;
                }
                if (i == v18.L2) {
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
                        Runnable vm3Var = new vm3(this, chat, longValue, z5, user, z2);
                        q3();
                        if (this.C0[0] == null) {
                            vm3Var.run();
                            return;
                        }
                        if (dg2.c0(chat)) {
                            vm3Var.run();
                            return;
                        }
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(z5 ? 1 : 95, longValue, vm3Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == v18.f0) {
                    int intValue4 = ((Integer) objArr[0]).intValue();
                    int i19 = this.b3;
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
                if (i == v18.P2) {
                    B5(true, true);
                    O5(-1, true);
                    return;
                }
                if (i == v18.Q2) {
                    z = true;
                } else if (i == v18.R2) {
                    z = false;
                } else {
                    if (i == v18.S2) {
                        m5();
                        return;
                    }
                    if (i == v18.u1) {
                        o5();
                        z5();
                        ep7 messagesController = getMessagesController();
                        if (!messagesController.r5 && messagesController.I4 + 10 >= messagesController.getConnectionsManager().getCurrentTime()) {
                            boolean contains = messagesController.A3.contains("SETUP_LOGIN_EMAIL");
                            if (messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                                c = 2;
                            } else if (contains) {
                                c = 1;
                            }
                            if (c == 0) {
                                ut6 ut6Var = new ut6();
                                lm3 lm3Var2 = new lm3(this, (byte) 14);
                                lm3 lm3Var3 = new lm3(this, b2);
                                boolean z6 = c == 2;
                                ut6Var.J = (byte) 3;
                                ut6Var.a = 12;
                                ut6Var.j0 = lm3Var2;
                                ut6Var.k0 = lm3Var3;
                                ut6Var.m0 = z6;
                                ut6Var.n0 = true;
                                presentFragment(ut6Var);
                                getMessagesController().r5 = true;
                                return;
                            }
                            return;
                        }
                        c = 0;
                        if (c == 0) {
                        }
                    } else {
                        if (i == v18.M) {
                            sx4 sx4Var2 = this.x0;
                            if (sx4Var2 != null) {
                                sx4Var2.b.a(true, true);
                            }
                            ap3[] ap3VarArr6 = this.i0;
                            if (ap3VarArr6 != null) {
                                for (ap3 ap3Var4 : ap3VarArr6) {
                                    gn3 gn3Var = ap3Var4.d;
                                    gn3Var.U = false;
                                    gn3Var.e = true;
                                    gn3Var.f();
                                }
                                return;
                            }
                            return;
                        }
                        if (i == v18.v) {
                            if (!this.v3 || this.G0 == null) {
                                return;
                            }
                            ArrayList arrayList3 = (ArrayList) objArr[0];
                            long longValue2 = ((Long) objArr[1]).longValue();
                            io3 io3Var4 = this.G0;
                            HashMap hashMap = io3Var4.F0;
                            SparseArray sparseArray = io3Var4.h;
                            int size2 = sparseArray.size();
                            for (int i20 = 0; i20 < size2; i20++) {
                                View view = (View) sparseArray.valueAt(i20);
                                if (view instanceof po4) {
                                    ((po4) view).d(arrayList3, longValue2);
                                }
                            }
                            for (int i21 = 0; i21 < io3Var4.getChildCount(); i21++) {
                                if (io3Var4.getChildAt(i21) instanceof po4) {
                                    ((po4) io3Var4.getChildAt(i21)).d(arrayList3, longValue2);
                                }
                            }
                            io3Var4.S0.d(arrayList3, longValue2);
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ArrayList arrayList4 = new ArrayList(hashMap.keySet());
                            for (int i22 = 0; i22 < arrayList4.size(); i22++) {
                                ho4 ho4Var = (ho4) arrayList4.get(i22);
                                ug7 ug7Var = (ug7) hashMap.get(ho4Var);
                                if (ug7Var != null) {
                                    long B0 = ug7.B0(ug7Var.k);
                                    if (B0 < 0) {
                                        i4 = (int) (-B0);
                                    }
                                    i4 = 0;
                                    if (i4 == longValue2) {
                                        for (int i23 = 0; i23 < arrayList3.size(); i23++) {
                                            if (ug7Var.f1() == ((Integer) arrayList3.get(i23)).intValue()) {
                                                arrayList = new ArrayList();
                                                arrayList.add(ho4Var);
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
                                io3Var4.D0.a(hashMap.size(), true);
                                t7 t7Var = io3Var4.I0;
                                if (t7Var != null) {
                                    t7Var.setVisibility(hashMap.size() == 1 ? 0 : 8);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == v18.Q4) {
                            if (this.i0 != null) {
                                int i25 = 0;
                                while (true) {
                                    ap3[] ap3VarArr7 = this.i0;
                                    if (i25 >= ap3VarArr7.length) {
                                        break;
                                    }
                                    jp3 jp3Var = ap3VarArr7[i25].d.T;
                                    if (jp3Var != null) {
                                        jp3Var.a.clear();
                                        jp3Var.b.clear();
                                        jp3Var.c.clear();
                                        jp3Var.d.clear();
                                        cm.r(jp3Var.e);
                                    }
                                    i25++;
                                }
                            }
                            int i26 = x75.k1;
                            return;
                        }
                        if (i == v18.Y5) {
                            long longValue3 = ((Long) objArr[0]).longValue();
                            boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                            if (this.d3 != longValue3 || booleanValue2) {
                                return;
                            }
                            aw5 aw5Var = this.parentLayout;
                            if (aw5Var == null || aw5Var.getLastFragment() != this) {
                                removeSelfFromStack();
                                return;
                            } else {
                                finishFragment();
                                return;
                            }
                        }
                        if (i == v18.X5) {
                            if (this.d3 == ((Long) objArr[0]).longValue()) {
                                S2(true);
                                return;
                            }
                            return;
                        }
                        if (i == v18.X4) {
                            boolean booleanValue3 = ((Boolean) objArr[0]).booleanValue();
                            if (this.fragmentView != null) {
                                ed3 ed3Var = this.a4;
                                if (!booleanValue3) {
                                    if (ed3Var == null || ed3Var.getTag() == null) {
                                        return;
                                    }
                                    ed3 ed3Var2 = this.a4;
                                    ed3Var2.animate().setListener(null).cancel();
                                    ed3Var2.animate().setListener(new v5((Object) this, (Object) ed3Var2, (byte) 20)).alpha(0.0f).setStartDelay(0L).setDuration(150L).start();
                                    this.a4.setTag(null);
                                    return;
                                }
                                if (ed3Var == null) {
                                    Context context = this.fragmentView.getContext();
                                    ed3 ed3Var3 = new ed3(context);
                                    LinearLayout k = le9.k(context, 1);
                                    ei9 ei9Var = new ei9(context);
                                    ei9Var.f(R.raw.db_migration_placeholder, v18.f2, v18.f2, null);
                                    ei9Var.getAnimatedDrawable().G(1);
                                    ei9Var.d();
                                    k.addView(ei9Var, zdf.r(v18.f2, v18.f2, 1));
                                    TextView textView = new TextView(context);
                                    xv2.q(24.0f, 1, 2131747384, textView, null);
                                    int i27 = j6c.A6;
                                    m7c.X(textView, i27, null);
                                    textView.setGravity(1);
                                    TextView m = wz8.m(k, textView, zdf.q(-1, -2, 0.0f, 0, 50, 32, 50, 0), context);
                                    m.setLineSpacing(cm.M(2.0f), 1.0f);
                                    xv2.q(14.0f, 1, 2131747383, m, null);
                                    m7c.X(m, i27, null);
                                    m.setGravity(1);
                                    TextView m2 = wz8.m(k, m, zdf.q(-1, -2, 0.0f, 0, 36, 20, 36, 0), context);
                                    xv2.q(14.0f, 1, 2131747382, m2, null);
                                    m7c.X(m2, i27, null);
                                    m2.setGravity(1);
                                    k.addView(m2, zdf.q(-1, -2, 0.0f, 0, 36, 24, 36, 0));
                                    ed3Var3.addView(k, zdf.e(-1, -2, 16));
                                    m7c.h(j6c.X5, null, ed3Var3);
                                    ed3Var3.setOnTouchListener(new dd3());
                                    this.a4 = ed3Var3;
                                    ed3Var3.setAlpha(0.0f);
                                    ((uo3) this.fragmentView).addView(this.a4);
                                    this.a4.animate().alpha(1.0f).setDuration(300L).setStartDelay(1000L).start();
                                }
                                this.a4.setTag(1);
                                return;
                            }
                            return;
                        }
                        if (i == v18.f5) {
                            U2();
                            return;
                        }
                        if (i == v18.r5) {
                            K5((TLRPC.User) objArr[0], true);
                            return;
                        }
                        if (i == v18.k5) {
                            K5(ztc.h(i2).f(), true);
                            L5();
                            return;
                        }
                        if (i == v18.y5) {
                            zArr[this.currentAccount] = false;
                            F4(getAccountInstance());
                            getMessagesController().j3(this.b3);
                            return;
                        }
                        if (i == v18.E5) {
                            int intValue5 = ((Integer) objArr[0]).intValue();
                            int i28 = 0;
                            while (true) {
                                ap3[] ap3VarArr8 = this.i0;
                                if (i28 >= ap3VarArr8.length) {
                                    return;
                                }
                                ap3 ap3Var5 = ap3VarArr8[i28];
                                if (ap3Var5 != null && (((i3 = ap3Var5.s) == 7 || i3 == 8) && (ko7Var = getMessagesController().Q[ap3Var5.s - 7]) != null && intValue5 == ko7Var.a)) {
                                    ap3Var5.b(true);
                                    return;
                                }
                                i28++;
                            }
                        } else {
                            if (i != v18.R1) {
                                if (i == v18.A5) {
                                    N5(this.Z);
                                    P5(0, true);
                                    return;
                                }
                                if (i == v18.c3) {
                                    L5();
                                    return;
                                }
                                if (i == v18.g3) {
                                    z5();
                                    return;
                                }
                                if (i == v18.l5) {
                                    z5();
                                    return;
                                }
                                if (i == v18.B3 || i == v18.D3) {
                                    z5();
                                    return;
                                } else if (i == v18.T3) {
                                    z5();
                                    return;
                                } else {
                                    if (i == v18.U3) {
                                        z5();
                                        return;
                                    }
                                    return;
                                }
                            }
                            long longValue4 = ((Long) objArr[0]).longValue();
                            int i29 = 0;
                            while (true) {
                                ap3[] ap3VarArr9 = this.i0;
                                if (i29 >= ap3VarArr9.length) {
                                    return;
                                }
                                ap3 ap3Var6 = ap3VarArr9[i29];
                                if (ap3Var6.a != null) {
                                    int i30 = 0;
                                    while (true) {
                                        if (i30 < ap3Var6.a.getChildCount()) {
                                            View childAt2 = ap3Var6.a.getChildAt(i30);
                                            if (childAt2 instanceof yk3) {
                                                yk3 yk3Var = (yk3) childAt2;
                                                if (longValue4 == yk3Var.getDialogId()) {
                                                    yk3Var.x();
                                                    break;
                                                }
                                            }
                                            i30++;
                                        }
                                    }
                                }
                                i29++;
                            }
                        }
                    }
                }
                V4(z);
                O5(-1, true);
                return;
            }
            if (this.i0 == null) {
                return;
            }
            int i31 = 0;
            while (true) {
                ap3[] ap3VarArr10 = this.i0;
                if (i31 >= ap3VarArr10.length) {
                    int i32 = ep7.z5;
                    P5(512, true);
                    return;
                }
                if (ap3VarArr10[i31].a() && cm.R1()) {
                    boolean booleanValue4 = ((Boolean) objArr[2]).booleanValue();
                    long longValue5 = ((Long) objArr[i6]).longValue();
                    long longValue6 = ((Long) objArr[1]).longValue();
                    rr7 rr7Var = this.u2;
                    if (booleanValue4) {
                        long j = rr7Var.a;
                        if (longValue5 == j && longValue6 == rr7Var.b) {
                            rr7Var.a = 0L;
                            rr7Var.b = 0L;
                            longValue5 = 0;
                        } else {
                            longValue5 = j;
                        }
                    } else {
                        rr7Var.a = longValue5;
                        rr7Var.b = longValue6;
                    }
                    this.i0[i31].d.s = longValue5;
                }
                i31++;
                i6 = 0;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return !(dialog instanceof ty0) && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e3() {
        wb wbVar;
        boolean z = !this.o2 && ((wbVar = this.O0) == null || wbVar.getBackground() == null || this.O0.getAlpha() < 0.01f || this.O0.getVisibility() == 8);
        kn4 kn4Var = this.N3;
        if (kn4Var != null) {
            ((iv6) kn4Var.a).I.a(z, true);
        }
    }

    public final /* synthetic */ void e4() {
        ep7.s1(this.currentAccount).j0(null);
    }

    public final void e5(float f) {
        ap3[] ap3VarArr = this.i0;
        if (ap3VarArr != null) {
            int paddingTop = ap3VarArr[0].a.getPaddingTop() + ((int) f);
            int i = 0;
            while (true) {
                ap3[] ap3VarArr2 = this.i0;
                if (i >= ap3VarArr2.length) {
                    break;
                }
                ap3VarArr2[i].a.setTopGlowOffset(paddingTop);
                i++;
            }
        }
        if (this.fragmentView == null || f == this.R) {
            return;
        }
        this.R = f;
        w41 w41Var = this.t3;
        if (w41Var != null) {
            w41Var.l();
        }
        if (this.J3 != null) {
            float currentActionBarHeight = 1.0f - ((-f) / a.getCurrentActionBarHeight());
            zn znVar = this.J3;
            float f2 = (int) f;
            float f3 = znVar.f;
            znVar.h = f2;
            znVar.setTranslationY(f3 + f2);
            this.J3.setAlpha(dff.a(currentActionBarHeight, 0.0f, 1.0f));
            this.J3.setVisibility(currentActionBarHeight <= 0.0f ? 4 : 0);
        }
        h3();
        this.fragmentView.invalidate();
    }

    public final void f3() {
        Z2();
        sx4.d(this.o0, (1.0f - this.b.e) * (1.0f - A3()) * (1.0f - this.c.e));
        a3();
        d3();
        b3();
        c3();
    }

    public final /* synthetic */ void f4() {
        if (this.k4.g()) {
            ep7.s1(this.currentAccount).w4(0L, "USERPIC_SETUP");
            z5();
        }
    }

    public final void f5(float f) {
        this.C1 = f;
        G5();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        if (hwa.o() != 0) {
            fk6.e(32768);
        }
        x5();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        super.finishFragment();
        y56 y56Var = this.P0;
        if (y56Var != null) {
            y56Var.v();
        }
    }

    public final void g3() {
        String M0 = on6.M0(A3() > 0.5f ? 2131745310 : 2131745417, null);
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
        ep7 messagesController = getMessagesController();
        messagesController.o0 = false;
        messagesController.getNotificationCenter().k(v18.r, Boolean.TRUE);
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
    public final vv5 getBackButtonState() {
        return (N3() || this.K3.f) ? vv5.a : vv5.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g4, 1.0f);
            this.j4 = ofFloat;
            return ofFloat;
        }
        int i = (getLayoutContainer() == null || getLayoutContainer().getMeasuredWidth() <= 0) ? v18.f2 : (int) Utilities.i((200.0f / getLayoutContainer().getMeasuredWidth()) * f, 200.0f, 80.0f);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.g4, 1.0f);
        this.j4 = ofFloat2;
        ofFloat2.addUpdateListener(new em3(this, (byte) 1));
        this.j4.setInterpolator(i83.g);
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
            arrayList.add(new o7c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.n8));
        }
        int i2 = this.b3;
        io3 io3Var = this.G0;
        if (i2 == 0) {
            if (io3Var != null) {
                arrayList.add(new o7c(io3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
            }
            arrayList.add(new o7c(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{j6c.q1}, (n7c) null, !this.a0 ? j6c.u8 : j6c.Pl));
            arrayList.add(new o7c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.w8));
            arrayList.add(new o7c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.x8));
        } else {
            if (io3Var != null) {
                arrayList.add(new o7c(io3Var.e0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
            }
            arrayList.add(new o7c(this.actionBar, 128, (Class[]) null, (Paint) null, new Drawable[]{j6c.q1}, (n7c) null, !this.a0 ? j6c.J8 : j6c.Pl));
            arrayList.add(new o7c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.K8));
            arrayList.add(new o7c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.L8));
        }
        arrayList.add(new o7c(this.actionBar, TLObject.FLAG_21, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.r8));
        NumberTextView numberTextView = this.m1;
        int i3 = j6c.s8;
        arrayList.add(new o7c(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        if (this.D0 != null) {
            a aVar = this.actionBar;
            if (aVar == null || !aVar.B()) {
                arrayList.add(new o7c(this.D0, 0, new Class[]{wn4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (n7c) null, j6c.E8));
                arrayList.add(new o7c(this.D0.getTabsContainer(), 262148, new Class[]{un4.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.C8));
                arrayList.add(new o7c(this.D0.getTabsContainer(), 262148, new Class[]{un4.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.D8));
                arrayList.add(new o7c(this.D0.getTabsContainer(), TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.F8));
            } else {
                arrayList.add(new o7c(this.D0, 0, new Class[]{wn4.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (n7c) null, j6c.pi));
                arrayList.add(new o7c(this.D0.getTabsContainer(), 262148, new Class[]{un4.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.oi));
                arrayList.add(new o7c(this.D0.getTabsContainer(), 262148, new Class[]{un4.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.ni));
            }
        }
        byte b = 6;
        arrayList.addAll(dlf.a(new l20(this, b), j6c.q8, i3));
        int i4 = 0;
        while (i4 < 3) {
            if (i4 == 2) {
                io3 io3Var2 = this.G0;
                if (io3Var2 != null) {
                    view = io3Var2.e0;
                    view2 = view;
                    if (view2 == null) {
                        arrayList.add(new o7c(view2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.c6));
                        arrayList.add(new o7c(view2, 0, new Class[]{tm6.class}, new String[]{"progressBar"}, (Drawable[]) null, (n7c) null, j6c.b6));
                        int i5 = og5.h;
                        arrayList.add(new o7c(view2, 4, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.i6));
                    }
                    i4++;
                } else {
                    i4++;
                }
            } else {
                ap3[] ap3VarArr = this.i0;
                if (ap3VarArr == null) {
                    i4++;
                } else {
                    view = i4 < ap3VarArr.length ? ap3VarArr[i4].a : null;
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
                ap3[] ap3VarArr2 = this.i0;
                if (i6 >= ap3VarArr2.length) {
                    break;
                }
                if (this.b3 == 0) {
                    xo3 xo3Var = ap3VarArr2[i6].a;
                    int i7 = j6c.X5;
                    arrayList.add(new o7c(xo3Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i7));
                    i = i7;
                } else {
                    xo3 xo3Var2 = ap3VarArr2[i6].a;
                    int i8 = j6c.X5;
                    arrayList.add(new o7c(xo3Var2, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i8));
                    i = i8;
                }
                boolean z = hwa.a;
                int i9 = j6c.k6;
                arrayList.add(new o7c(this.i0[i6].a, 0, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, i9));
                arrayList.add(new o7c(this.i0[i6].a, 0, new Class[]{b3c.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, i9));
                arrayList.add(new o7c(this.i0[i6].x, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b6));
                this.i0[i6].d.getClass();
                arrayList.add(new o7c((View) null, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
                i6++;
            }
        }
        int i10 = 0;
        while (true) {
            UndoView[] undoViewArr = this.C0;
            if (i10 >= undoViewArr.length) {
                break;
            }
            arrayList.add(new o7c(undoViewArr[i10], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.oj));
            i10++;
        }
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.c5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.d5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.e5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.g5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.h5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.i5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.k7));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.j5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.k5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.l5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.D5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.j7));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.n5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.o5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.p5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.q5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.r5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.s5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.t5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.x5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.y5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.B5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.C5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.u5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.v5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.w5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.z5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.E5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.G5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.H5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.I5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.J5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.K5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.L5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.M5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.O5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.P5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.rj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.sj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.wj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.xj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.yj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.zj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Aj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Bj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Cj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Dj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ej));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Fj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Gj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ch));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Dh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Eh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Fh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Gh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Hh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ih));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Jh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Kh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Lh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Mh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Nh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Oh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Rh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Sh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Th));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ph));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Qh));
        jp4 jp4Var = this.f0;
        if (jp4Var != null) {
            arrayList.addAll(jp4Var.getThemeDescriptions());
            this.f0.updateColors();
        }
        ew3 ew3Var = this.l0;
        if (ew3Var != null) {
            ew3Var.updateColors();
            this.l0.invalidate();
        }
        io3 io3Var3 = this.G0;
        if (io3Var3 != null) {
            qda qdaVar = io3Var3.f0;
            SparseArray sparseArray = io3Var3.h;
            mca mcaVar = io3Var3.e0;
            for (int i11 = 0; i11 < mcaVar.getChildCount(); i11++) {
                View childAt = mcaVar.getChildAt(i11);
                if ((childAt instanceof cb9) || (childAt instanceof yk3) || (childAt instanceof bq5)) {
                    arrayList.add(new o7c(childAt, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
                }
            }
            for (int i12 = 0; i12 < io3Var3.getChildCount(); i12++) {
                if (io3Var3.getChildAt(i12) instanceof po4) {
                    arrayList.addAll(((po4) io3Var3.getChildAt(i12)).getThemeDescriptions());
                }
            }
            int size = sparseArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view3 = (View) sparseArray.valueAt(i13);
                if (view3 instanceof po4) {
                    arrayList.addAll(((po4) view3).getThemeDescriptions());
                }
            }
            po4 po4Var = io3Var3.S0;
            if (po4Var != null) {
                arrayList.addAll(po4Var.getThemeDescriptions());
            }
            arrayList.add(new o7c(qdaVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A6));
            arrayList.add(new o7c(qdaVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.s6));
            arrayList.addAll(dlf.a(new l20(io3Var3, (byte) 17), j6c.s8));
        }
        aq3 aq3Var = this.R1;
        byte b2 = 18;
        if (aq3Var != null) {
            arrayList.addAll(dlf.a(new l20(new pi3((Object) aq3Var, (byte) 5), b2), j6c.X5, j6c.A6, j6c.s6));
        }
        vrc vrcVar = this.S1;
        if (vrcVar != null) {
            arrayList.addAll(dlf.a(new l20(new pi3(vrcVar, b), b2), j6c.X5, j6c.A6, j6c.s6, j6c.C6, j6c.k7));
        }
        o9 o9Var = this.Q1;
        if (o9Var != null) {
            arrayList.addAll(dlf.a(new l20(new pi3((Object) o9Var, (byte) 7), b2), j6c.X5, j6c.A6, j6c.s6, j6c.C6, j6c.k7));
        }
        return arrayList;
    }

    public final void h3() {
        if (this.b0 == null) {
            return;
        }
        float a = 1.0f - dff.a(((-this.R) - y3()) / cm.M(48.0f), 0.0f, 1.0f);
        float max = (this.W0 != 2 ? 1.0f : 0.0f) * (1.0f - this.c.e) * (1.0f - Math.max(this.z3, this.h.e)) * Math.max(this.b.e, (1.0f - A3()) * a);
        this.b0.setAlpha(max);
        this.b0.setVisibility(max > 0.0f ? 0 : 8);
        this.f.a(max <= 0.01f, true);
    }

    public final void h4(final int i, final long j, TLRPC.Chat chat, final boolean z, final boolean z2) {
        final TLRPC.Chat chat2;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        H3(false);
        if (i == 103 && dg2.T(chat)) {
            chat2 = chat;
            if (!chat2.megagroup || dg2.t0(chat2)) {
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
            D3.j(i == 103 ? 0 : z2 ? 1 : 95, j, new Runnable() { // from class: om3
                @Override // java.lang.Runnable
                public final void run() {
                    bp3.this.R4(i, j, chat2, z, z2);
                }
            });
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
        if (hwa.o() <= 0) {
            boolean z = g31.a;
            return;
        }
        if (this.g4 != f) {
            boolean z2 = true;
            if (hwa.o() > 1 && fk6.e(32768)) {
                z2 = false;
            }
            this.h4 = z2;
            this.g4 = f;
            View view = this.fragmentView;
            if (view != null) {
                view.invalidate();
            }
            if (this.h4) {
                float f2 = (1.0f - this.g4) * (-cm.M(40.0f));
                qn3 qn3Var = this.I0;
                if (qn3Var != null) {
                    qn3Var.setTranslationX(f2);
                }
                oo3 oo3Var = this.b0;
                if (oo3Var != null) {
                    oo3Var.setTranslationX(f2);
                }
                tn3 tn3Var = this.K3;
                if (tn3Var == null || tn3Var.getFragmentView() == null || this.H) {
                    return;
                }
                this.K3.getFragmentView().setTranslationX(f2);
                return;
            }
            float f3 = -cm.M(4.0f);
            float f4 = 1.0f - this.g4;
            float f5 = f3 * f4;
            float f6 = 1.0f - (f4 * 0.05f);
            qn3 qn3Var2 = this.I0;
            if (qn3Var2 != null) {
                qn3Var2.setScaleX(f6);
                this.I0.setScaleY(f6);
                this.I0.setTranslationX(f5);
                this.I0.setPivotX(0.0f);
                this.I0.setPivotY(0.0f);
            }
            oo3 oo3Var2 = this.b0;
            if (oo3Var2 != null) {
                oo3Var2.setTranslationX(f5);
                this.b0.setScaleX(f6);
                this.b0.setScaleY(f6);
            }
            tn3 tn3Var2 = this.K3;
            if (tn3Var2 == null || tn3Var2.getFragmentView() == null) {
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
            float U1 = cm.U1(0.98f, 1.0f, f);
            this.d0.setScaleX(U1);
            this.d0.setScaleY(U1);
            this.d0.setAlpha(f);
            this.d0.setVisibility(f > 0.0f ? 0 : 8);
        }
        o3d o3dVar = this.e0;
        fo0 fo0Var = this.s;
        if (o3dVar != null) {
            float f2 = 1.0f - fo0Var.e;
            o3dVar.setAlpha(f2);
            this.e0.setVisibility(f2 > 0.0f ? 0 : 8);
        }
        jp4 jp4Var = this.f0;
        if (jp4Var != null) {
            float f3 = fo0Var.e;
            jp4Var.setAlpha(f3);
            this.f0.setVisibility(f3 > 0.0f ? 0 : 8);
        }
    }

    public final /* synthetic */ void i4() {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", ztc.h(this.currentAccount).e());
        presentFragment(new zw1(bundle));
    }

    public final void i5(ap3 ap3Var, float f) {
        if (this.X != f) {
            this.X = f;
            byte b = 0;
            if (f == 0.0f) {
                this.Y = false;
            }
            this.I0.setOverscroll(f);
            ap3Var.a.setViewsOffset(f);
            ap3Var.a.setOverScrollMode(f != 0.0f ? 2 : 0);
            this.fragmentView.invalidate();
            if (f <= cm.M(90.0f) || this.Y) {
                return;
            }
            qn3 qn3Var = this.I0;
            ValueAnimator valueAnimator = qn3Var.L0;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                qn3Var.i(qn3Var.t0, true);
                this.Y = true;
                getOrCreateStoryViewer().u(new lm3(this, b));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        tn3 tn3Var;
        return (this.o2 || (tn3Var = this.K3) == null || tn3Var.getFragment() == null) ? lq2.h(getThemedColor(j6c.X5)) > 0.699999988079071d : this.K3.getFragment().isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j3(boolean z) {
        if (this.G0 == null || this.actionBar == null) {
            return;
        }
        int i = cm.n;
        int M = cm.M(this.a);
        int i2 = this.t4;
        if (i2 < 0) {
            i2 = this.actionBar.getMeasuredHeight();
        }
        int M2 = M + i2 + (this.e0 != null ? cm.M(50.0f) : 0);
        ep3 ep3Var = this.O1;
        int c = M2 + (ep3Var != null ? (int) ep3Var.c(cm.M(7.0f)) : 0);
        io3 io3Var = this.G0;
        SparseArray sparseArray = io3Var.h;
        io3Var.Z0 = c;
        io3Var.a1 = i;
        mca mcaVar = io3Var.e0;
        if (z) {
            mcaVar.x1(0, c, 0, i);
        } else {
            mcaVar.setPadding(0, c, 0, i);
        }
        io3Var.S0.j(io3Var.Z0, io3Var.a1, z);
        qda qdaVar = io3Var.f0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qdaVar.getLayoutParams();
        int i3 = marginLayoutParams.topMargin;
        int i4 = io3Var.Z0;
        if (i3 != i4 || marginLayoutParams.bottomMargin != io3Var.a1) {
            marginLayoutParams.topMargin = i4;
            marginLayoutParams.bottomMargin = io3Var.a1;
            qdaVar.requestLayout();
        }
        dea.Q(io3Var.l0, io3Var.o0, io3Var.Z0, io3Var.a1, z);
        dea.Q(io3Var.q0, io3Var.t0, io3Var.Z0, io3Var.a1, z);
        dea.Q(io3Var.x0, io3Var.A0, io3Var.Z0, io3Var.a1, z);
        az8 az8Var = io3Var.v0;
        int i5 = io3Var.Z0;
        int i6 = io3Var.a1;
        az8Var.setClipToPadding(false);
        qsc qscVar = az8Var.c;
        az8Var.N = z;
        az8Var.setPadding(0, i5, 0, i6);
        if (z) {
            qscVar.x1(0, i5, 0, i6);
        } else {
            qscVar.setPadding(0, i5, 0, i6);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) qscVar.getLayoutParams();
        marginLayoutParams2.topMargin = -i5;
        marginLayoutParams2.bottomMargin = -i6;
        az8Var.N = false;
        rca rcaVar = io3Var.M0;
        if (rcaVar != null) {
            rcaVar.b(io3Var.Z0, io3Var.a1, z);
        }
        int size = sparseArray.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) sparseArray.valueAt(i7);
            if (view instanceof po4) {
                ((po4) view).j(io3Var.Z0, io3Var.a1, z);
            }
        }
        for (int i8 = 0; i8 < io3Var.getChildCount(); i8++) {
            if (io3Var.getChildAt(i8) instanceof po4) {
                ((po4) io3Var.getChildAt(i8)).j(io3Var.Z0, io3Var.a1, z);
            }
        }
    }

    public final void j4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
        l47 d0 = l47.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new zj7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void j5() {
        getContactsController().B();
        ys ysVar = new ys(getParentActivity(), this.currentAccount, getResourceProvider(), new gj3(this, r1, (byte) 2), new pi3((Object) r1, (byte) 3));
        jz0 i = wz8.i(getParentActivity(), false, 1, getResourceProvider());
        i.Q = ysVar;
        i.V0 = (byte) 49;
        i.show();
        jz0[] jz0VarArr = {i};
        i.G(j6c.b5);
    }

    @Override // hv6
    public final ca5 k() {
        return this.v4;
    }

    public final void k3() {
        if (this.O1 != null) {
            float U1 = cm.U1(0.98f, 1.0f, 1.0f);
            this.O1.setAlpha(1.0f);
            this.O1.setScaleX(U1);
            this.O1.setScaleY(U1);
            this.O1.setVisibility(0);
        }
    }

    public final /* synthetic */ void k4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ep7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new ep0((Object) this, (Object) tL_attachMenuBot, (Object) launchActivity, (byte) 22), 66);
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
    public final boolean k5(yk3 yk3Var) {
        long j;
        long j2;
        int b;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
        boolean z;
        boolean z2;
        int i;
        LinearLayout linearLayout;
        bp3 bp3Var;
        char c;
        long j3;
        ko7 ko7Var;
        boolean[] zArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr2;
        Object[] objArr;
        ?? r5;
        bp3 bp3Var2;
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
        bo3 bo3Var;
        c8 c8Var;
        boolean z6;
        final bp3 bp3Var3 = this;
        int i9 = v18.s;
        boolean Y = dg2.Y(yk3Var.j2);
        byte b2 = 0;
        if (!yk3Var.U()) {
            long dialogId = yk3Var.getDialogId();
            Bundle bundle = new Bundle();
            int messageId = yk3Var.getMessageId();
            if (!gl3.B(dialogId)) {
                if (gl3.D(dialogId)) {
                    bundle.putLong("user_id", dialogId);
                    j = 0;
                } else {
                    j = 0;
                    if (bp3Var3.d3 == 0 || ((b = ws2.b(bp3Var3.currentAccount, dialogId)) != 4 && b != 3)) {
                        TLRPC.Chat M0 = bp3Var3.getMessagesController().M0(Long.valueOf(-dialogId));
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
                boolean z7 = bp3Var3.d3 == j && bp3Var3.getMessagesController().q4.R0.f && bp3Var3.getMessagesController().Q0 && bp3Var3.getMessagesController().L0 != null && bp3Var3.getMessagesController().L0.size() > 0;
                ActionBarPopupWindow$ActionBarPopupWindowLayout[] actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = new ActionBarPopupWindow$ActionBarPopupWindowLayout[1];
                if (z7) {
                    LinearLayout linearLayout2 = new LinearLayout(bp3Var3.getParentActivity());
                    linearLayout2.setOrientation(1);
                    bo3 bo3Var2 = new bo3(bp3Var3.getParentActivity(), b2);
                    LinearLayout linearLayout3 = new LinearLayout(bp3Var3.getParentActivity());
                    linearLayout3.setOrientation(1);
                    bo3Var2.addView(linearLayout3);
                    int size = bp3Var3.getMessagesController().L0.size();
                    int i10 = 0;
                    c8 c8Var2 = null;
                    while (i10 < size) {
                        final ko7 ko7Var2 = (ko7) bp3Var3.getMessagesController().L0.get(i10);
                        if (ko7Var2.d()) {
                            j5 = dialogId;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                        } else {
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr3 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr5;
                            final boolean a = ko7Var2.a(k5.a(bp3Var3.currentAccount), dialogId);
                            j5 = dialogId;
                            final ArrayList x0 = so4.x0(bp3Var3, ko7Var2, arrayList3, true, false);
                            if (!a) {
                            }
                            c8 c8Var3 = new c8(2, null, bp3Var3.getParentActivity(), false, false);
                            c8Var3.setChecked(a);
                            String str = ko7Var2.b;
                            TextPaint paint = c8Var3.getTextView().getPaint();
                            ArrayList arrayList4 = arrayList3;
                            i7 = size;
                            Spannable H5 = ug7.H5(m14.m(str, paint.getFontMetricsInt(), false, null, 0), ko7Var2.c, c8Var3.getTextView().getPaint().getFontMetricsInt(), false);
                            c8Var3.setEmojiCacheType(ko7Var2.n ? 26 : 0);
                            c8Var3.k(H5, 0, new kv4(bp3Var3.getParentActivity(), R.drawable.msg_folders, ko7Var2.m));
                            c8Var3.getTextView().setEmojiColor(bp3Var3.getThemedColor(j6c.xi));
                            c8Var3.setMinimumWidth(v18.p2);
                            z5 = Y;
                            i8 = i10;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr4 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr3;
                            arrayList2 = arrayList4;
                            bo3Var = bo3Var2;
                            c8Var = c8Var3;
                            z6 = z7;
                            dialogId = j5;
                            c8Var.setOnClickListener(new View.OnClickListener() { // from class: um3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ArrayList arrayList5;
                                    long j6;
                                    ko7 ko7Var3 = ko7Var2;
                                    LongSparseIntArray longSparseIntArray = ko7Var3.j;
                                    bp3 bp3Var4 = bp3.this;
                                    boolean z8 = a;
                                    ArrayList arrayList6 = x0;
                                    long j7 = j5;
                                    if (z8) {
                                        ko7Var3.h.remove(Long.valueOf(j7));
                                        ko7Var3.i.add(Long.valueOf(j7));
                                        bn4.H0(ko7Var3, ko7Var3.g, ko7Var3.b, ko7Var3.c, ko7Var3.n, ko7Var3.m, ko7Var3.h, ko7Var3.i, longSparseIntArray, false, false, true, true, false, bp3Var4, null);
                                        bp3Var4.D3().k(j7, 21, Integer.valueOf(arrayList6.size()), ko7Var3, null, null);
                                    } else {
                                        if (arrayList6.isEmpty()) {
                                            arrayList5 = arrayList6;
                                            j6 = j7;
                                        } else {
                                            for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                                ko7Var3.i.remove(arrayList6.get(i11));
                                            }
                                            ko7Var3.h.addAll(arrayList6);
                                            j6 = j7;
                                            arrayList5 = arrayList6;
                                            bn4.H0(ko7Var3, ko7Var3.g, ko7Var3.b, ko7Var3.c, ko7Var3.n, ko7Var3.m, ko7Var3.h, ko7Var3.i, longSparseIntArray, false, false, true, true, false, bp3Var4, null);
                                            ko7Var3 = ko7Var3;
                                        }
                                        bp3Var4.D3().k(j6, 20, Integer.valueOf(arrayList5.size()), ko7Var3, null, null);
                                    }
                                    bp3Var4.H3(true);
                                    bp3Var4.finishPreviewFragment();
                                }
                            });
                            linearLayout3.addView(c8Var);
                            bp3Var3 = this;
                            actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                            bo3Var2 = bo3Var;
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
                        bo3Var = bo3Var2;
                        z6 = z7;
                        dialogId = j5;
                        bp3Var3 = this;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr5 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr4;
                        bo3Var2 = bo3Var;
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
                    bo3 bo3Var3 = bo3Var2;
                    if (c8Var4 != null) {
                        c8Var4.o(false, true);
                    }
                    if (linearLayout3.getChildCount() <= 0) {
                        z2 = false;
                        actionBarPopupWindow$ActionBarPopupWindowLayoutArr = actionBarPopupWindow$ActionBarPopupWindowLayoutArr6;
                        linearLayout = linearLayout2;
                    } else {
                        l8 l8Var = new l8(j6c.B8, getResourceProvider(), getParentActivity());
                        l8Var.setTag(R.id.fit_width_tag, 1);
                        c8 c8Var5 = new c8(getParentActivity(), true, false);
                        c8Var5.k(on6.M0(2131753742, null), R.drawable.ic_ab_back, null);
                        c8Var5.setMinimumWidth(v18.p2);
                        c8Var5.setOnClickListener(new kk3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr6, (byte) 1));
                        linearLayout2.addView(c8Var5);
                        linearLayout2.addView(l8Var, zdf.o(-1, 8));
                        linearLayout2.addView(bo3Var3);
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
                    c8Var6.k(on6.M0(2131750771, null), R.drawable.msg_addfolder, null);
                    c8Var6.setMinimumWidth(v18.p2);
                    c8Var6.setOnClickListener(new tj3(actionBarPopupWindow$ActionBarPopupWindowLayoutArr, iArr, (byte) 4));
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var6);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].getSwipeBack().setOnHeightUpdateListener(new lz2(objArr3, (byte) 24));
                }
                if (z) {
                    bp3Var = this;
                    c = 0;
                } else {
                    c8 c8Var7 = new c8(getParentActivity(), !z2, false);
                    if (yk3Var.getHasUnread()) {
                        c8Var7.k(on6.M0(2131748363, null), R.drawable.msg_markread, null);
                    } else {
                        c8Var7.k(on6.M0(2131748362, null), R.drawable.msg_markunread, null);
                    }
                    c8Var7.setMinimumWidth(v18.p2);
                    bp3Var = this;
                    long j6 = dialogId;
                    dialogId = j6;
                    c8Var7.setOnClickListener(new yg(bp3Var, yk3Var, j6, (byte) 3));
                    c = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr[0].addView(c8Var7);
                }
                boolean[] zArr2 = new boolean[1];
                zArr2[c] = true;
                TLRPC.Dialog dialog = (TLRPC.Dialog) bp3Var.getMessagesController().W.f(dialogId);
                int i11 = bp3Var.i0[c].s;
                boolean z8 = (i11 == 7 || i11 == i) && (!bp3Var.actionBar.B() || bp3Var.actionBar.C(null));
                if (z8) {
                    j3 = dialogId;
                    ko7Var = bp3Var.getMessagesController().Q[bp3Var.i0[0].s == i ? (char) 1 : (char) 0];
                } else {
                    j3 = dialogId;
                    ko7Var = null;
                }
                if (bp3Var.P3(dialog)) {
                    zArr = zArr2;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr;
                    objArr = objArr3;
                    r5 = 0;
                } else {
                    ArrayList W0 = bp3Var.getMessagesController().W0(bp3Var.b3);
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
                            if (!bp3Var.P3(dialog2)) {
                                i6 = size2;
                                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2 = actionBarPopupWindow$ActionBarPopupWindowLayoutArr7;
                                objArr2 = objArr3;
                                if (!bp3Var.getMessagesController().G2(dialog2.id, false)) {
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
                                if (gl3.B(dialog2.id)) {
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
                    if (dialog == null || bp3Var.P3(dialog)) {
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                    } else {
                        boolean B = gl3.B(j3);
                        int i15 = !B ? 1 : 0;
                        if (ko7Var == null || !ko7Var.h.contains(Long.valueOf(j3))) {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 0;
                        } else {
                            i5 = i15;
                            i4 = B ? 1 : 0;
                            i3 = 1;
                        }
                    }
                    int f = (!z4 || ko7Var == null) ? (bp3Var.b3 == 0 && ko7Var == null) ? bp3Var.getUserConfig().p() ? bp3Var.getMessagesController().q4.i1.f() : bp3Var.getMessagesController().q4.h1.f() : bp3Var.getUserConfig().p() ? bp3Var.getMessagesController().j3 : bp3Var.getMessagesController().i3 : 100 - ko7Var.h.size();
                    boolean z9 = i4 + i14 <= f && (i5 + i13) - i3 <= f;
                    r5 = 0;
                    zArr[0] = z9;
                    objArr = objArr2;
                }
                if (zArr[r5]) {
                    c8 c8Var8 = new c8(bp3Var.getParentActivity(), (z2 || !z) ? r5 : true, r5);
                    if (bp3Var.P3(dialog)) {
                        c8Var8.k(on6.M0(2131743366, null), R.drawable.msg_unpin, null);
                    } else {
                        c8Var8.k(on6.M0(2131746851, null), R.drawable.msg_pin, null);
                    }
                    c8Var8.setMinimumWidth(v18.p2);
                    long j7 = j3;
                    xp0 xp0Var = new xp0(bp3Var, ko7Var, dialog, j7, (byte) 2);
                    bp3Var2 = bp3Var;
                    j4 = j7;
                    c8Var8.setOnClickListener(xp0Var);
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var8);
                } else {
                    bp3Var2 = bp3Var;
                    j4 = j3;
                }
                if (gl3.D(j4) && muc.D(bp3Var2.getMessagesController().X1(Long.valueOf(j4)))) {
                    z3 = true;
                    i2 = 0;
                } else {
                    c8 c8Var9 = new c8(bp3Var2.getParentActivity(), false, false);
                    if (bp3Var2.getMessagesController().p2(j4, 0L, null)) {
                        c8Var9.k(on6.M0(2131743371, null), R.drawable.msg_unmute, null);
                    } else {
                        c8Var9.k(on6.M0(2131747989, null), R.drawable.msg_mute, null);
                    }
                    c8Var9.setMinimumWidth(v18.p2);
                    z3 = true;
                    c8Var9.setOnClickListener(new c00(bp3Var2, j4, true ? 1 : 0));
                    i2 = 0;
                    actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var9);
                }
                if (z) {
                    if (bp3Var2.s2 != null) {
                        bp3Var2.getNotificationCenter().k(i9, new Object[i2]);
                    }
                    bp3Var2.U4();
                    bp3Var2.parentLayout.setHighlightActionButtons(true);
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("community_id", -j4);
                    bp3 bp3Var4 = new bp3(bundle2);
                    Point point = cm.q;
                    if (point.x > point.y) {
                        objArr[0] = bp3Var4;
                        bp3Var2.presentFragmentAsPreview(bp3Var4);
                        return false;
                    }
                    objArr[0] = bp3Var4;
                    bp3Var2.presentFragmentAsPreviewWithMenu(bp3Var4, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                    return false;
                }
                c8 c8Var10 = new c8(bp3Var2.getParentActivity(), i2, z3);
                c8Var10.setIconColor(bp3Var2.getThemedColor(j6c.j7));
                int i16 = j6c.k7;
                c8Var10.setTextColor(bp3Var2.getThemedColor(i16));
                c8Var10.i(0.12f, i16);
                c8Var10.k(on6.M0(2131751557, null), R.drawable.msg_delete, null);
                c8Var10.setMinimumWidth(v18.p2);
                c8Var10.setOnClickListener(new tj3(bp3Var2, arrayList, (byte) 5));
                actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0].addView(c8Var10);
                if (!bp3Var2.getMessagesController().C(bundle, bp3Var2, null, null)) {
                    return false;
                }
                if (bp3Var2.s2 != null) {
                    bp3Var2.getNotificationCenter().k(i9, new Object[0]);
                }
                bp3Var2.U4();
                bp3Var2.parentLayout.setHighlightActionButtons(true);
                zw1 zw1Var = new zw1(bundle);
                Point point2 = cm.q;
                if (point2.x > point2.y) {
                    objArr[0] = zw1Var;
                    bp3Var2.presentFragmentAsPreview(zw1Var);
                    return true;
                }
                objArr[0] = zw1Var;
                bp3Var2.presentFragmentAsPreviewWithMenu(zw1Var, actionBarPopupWindow$ActionBarPopupWindowLayoutArr2[0]);
                zw1Var.pa = true;
                try {
                    zw1Var.s1.getAvatarImageView().performAccessibilityAction(64, null);
                } catch (Exception unused) {
                }
                return true;
            }
        } else if (yk3Var.getCurrentDialogFolderId() == 1) {
            J4(yk3Var);
            return false;
        }
        return false;
    }

    public boolean l3() {
        return this.W0 == 10;
    }

    public final void l4(TLRPC.TL_attachMenuBot tL_attachMenuBot, LaunchActivity launchActivity) {
        if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
            qid.a(getParentActivity(), new sd(this, tL_attachMenuBot, launchActivity, (byte) 14), null);
        } else {
            LaunchActivity.G0(launchActivity, this.currentAccount, tL_attachMenuBot, null, true);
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
        this.Y3.addListener(new zn3(this, z, b));
        this.Y3.start();
    }

    public final void m3() {
        if (!cm.R1()) {
            this.a2 = true;
            return;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.r(true);
        }
        TLObject tLObject = this.c2;
        if (tLObject != null) {
            io3 io3Var = this.G0;
            if (io3Var != null) {
                io3Var.h0.Q(this.b2, tLObject);
            }
            this.c2 = null;
        }
    }

    public final /* synthetic */ void m4(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        ty0.l(this.currentAccount, tL_attachMenuBot.bot_id, null);
    }

    public final void m5() {
        if (this.E0 || !getMessagesController().Q0 || !getMessagesController().s3 || this.D0 == null || !getMessagesController().T0().isEmpty() || this.isPaused || !getUserConfig().T || this.inPreviewMode) {
            return;
        }
        SharedPreferences e1 = ep7.e1();
        if (e1.getBoolean("filterhint", false)) {
            return;
        }
        e1.edit().putBoolean("filterhint", true).apply();
        cm.g3(new bm3(this, (byte) 2), 1000L);
    }

    public final void n3() {
        a aVar = this.actionBar;
        if (aVar == null || !aVar.r0) {
            return;
        }
        aVar.r(true);
        this.v3 = false;
        B5(true, true);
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

    /* JADX WARN: Removed duplicated region for block: B:86:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0295  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n5() {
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
        fm3 fm3Var;
        gj3 gj3Var;
        f6c f6cVar;
        int i4;
        int intValue;
        Integer num;
        int i5;
        y56 K = y56.K(this, this.o0);
        int i6 = j6c.u8;
        K.V(getThemedColor(i6), getThemedColor(i6));
        byte b3 = 8;
        K.s = (short) 8;
        Activity parentActivity = getParentActivity();
        LaunchActivity launchActivity2 = parentActivity instanceof LaunchActivity ? (LaunchActivity) parentActivity : null;
        float f2 = 64.0f;
        byte b4 = 1;
        byte b5 = 0;
        if (this.d3 != 0) {
            if (dg2.N(this.e3)) {
                K.b(R.drawable.msg_customize, on6.M0(2131751872, null), new bm3(this, b3), false);
                K.k();
            }
            K.h(new bm3(this, (byte) 11), on6.M0(2131751871, null), this.e3.collapsed_in_dialogs);
            K.h(new bm3(this, (byte) 12), on6.M0(2131751870, null), !this.e3.collapsed_in_dialogs);
            K.c0();
            K.a0(-cm.M(64.0f));
            return;
        }
        if (N3()) {
            K.b(R.drawable.msg_customize, on6.M0(2131754128, null), new bm3(this, (byte) 13), false);
            K.b(R.drawable.msg_help, on6.M0(2131748961, null), new bm3(this, (byte) 14), false);
            K.c0();
            K.a0(-cm.M(64.0f));
            return;
        }
        f6c f6cVar2 = this.resourceProvider;
        if (f6cVar2 != null ? f6cVar2.a() : j6c.I.o()) {
            i = R.drawable.menu_day_mode_24;
            i2 = 2131743820;
        } else {
            i = R.drawable.menu_night_mode_24;
            i2 = 2131743819;
        }
        K.b(i, on6.M0(i2, null), new bm3(this, (byte) 15), false);
        K.k();
        byte b6 = 16;
        K.b(R.drawable.msg_contacts, on6.M0(2131751739, null), new bm3(this, b6), false);
        K.b(R.drawable.msg_calls, on6.M0(2131752571, null), new bm3(this, (byte) 17), false);
        K.k();
        K.b(R.drawable.outline_groups_24, on6.M0(2131747948, null), new bm3(this, (byte) 18), false);
        K.b(R.drawable.outline_saved_24, on6.M0(2131745505, null), new bm3(this, (byte) 19), false);
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        if (getMessagesController().q4.x0.f) {
            K.b(R.drawable.ic_gram, on6.M0(2131742711, null), new bm3(this, (byte) 9), false);
        } else {
            TLRPC.TL_attachMenuBots tL_attachMenuBots = l47.d0(ztc.w0).b;
            if (launchActivity2 != null && tL_attachMenuBots != null && (arrayList = tL_attachMenuBots.bots) != null && !arrayList.isEmpty()) {
                ArrayList<TLRPC.TL_attachMenuBot> arrayList3 = tL_attachMenuBots.bots;
                int size = arrayList3.size();
                int i7 = 0;
                while (i7 < size) {
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList3.get(i7);
                    i7++;
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                    if (tL_attachMenuBot2.show_in_side_menu) {
                        fm3 fm3Var2 = new fm3(this, tL_attachMenuBot2, launchActivity2, b5);
                        gj3 gj3Var2 = new gj3(this, tL_attachMenuBot2, b4);
                        f6c f6cVar3 = K.d;
                        if (K.e != null) {
                            int i8 = j6c.z8;
                            b = b6;
                            int i9 = j6c.y8;
                            f = f2;
                            c8 c8Var = new c8(0, K.d, K.e, false, false);
                            c8Var.setPadding(cm.M(18.0f), b5, cm.M(18.0f), b5);
                            boolean z = tL_attachMenuBot2.side_menu_disclaimer_needed;
                            String str = tL_attachMenuBot2.short_name;
                            CharSequence charSequence = str;
                            if (z) {
                                charSequence = b3c.b(str);
                            }
                            Pattern pattern = l47.X1;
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
                                oyb f3 = av3.f(tL_attachMenuBotIcon.icon, j6c.W6, 1.0f, null);
                                if (f3 != null) {
                                    Integer num2 = K.D0;
                                    new PorterDuffColorFilter(num2 != null ? num2.intValue() : j6c.u0(i8, f6cVar3), PorterDuff.Mode.SRC_IN);
                                }
                                qy5 b7 = qy5.b(tL_attachMenuBotIcon.icon);
                                i4 = i8;
                                gj3Var = gj3Var2;
                                f6cVar = f6cVar3;
                                fm3Var = fm3Var2;
                                c8Var.l(charSequence, b7, "24_24", f3, tL_attachMenuBot2);
                                xf0 xf0Var = c8Var.h;
                                if (xf0Var != null) {
                                    xf0Var.setLayoutParams(zdf.e(24, 24, (on6.a0 ? 5 : 3) | 16));
                                }
                            } else {
                                i3 = size;
                                fm3Var = fm3Var2;
                                gj3Var = gj3Var2;
                                f6cVar = f6cVar3;
                                i4 = i8;
                                c8Var.k(charSequence, R.drawable.msg_bot, null);
                            }
                            Integer num3 = K.C0;
                            if (num3 != null) {
                                intValue = num3.intValue();
                            } else if (K.D0 == null) {
                                c8Var.c(i9, i4);
                                Integer num4 = K.D0;
                                c8Var.setIconColorImage(num4 == null ? num4.intValue() : j6c.u0(i4, f6cVar));
                                num = K.E0;
                                if (num == null) {
                                    c8Var.setSelectorColor(num.intValue());
                                } else {
                                    c8Var.i(0.12f, i9);
                                }
                                b2 = 1;
                                c8Var.setOnClickListener(new k36(K, fm3Var, b2));
                                c8Var.setOnLongClickListener(new u0(K, gj3Var, (byte) 4));
                                i5 = K.j0;
                                if (i5 <= 0) {
                                    c8Var.setMinimumWidth(cm.M(i5));
                                    K.r(c8Var, zdf.o(K.j0, -2));
                                } else {
                                    K.r(c8Var, zdf.o(-1, -2));
                                }
                                b4 = b2;
                                b6 = b;
                                arrayList3 = arrayList2;
                                launchActivity2 = launchActivity;
                                size = i3;
                                f2 = f;
                                b5 = 0;
                            } else {
                                intValue = j6c.u0(i9, f6cVar);
                            }
                            Integer num5 = K.D0;
                            c8Var.d(intValue, num5 != null ? num5.intValue() : j6c.u0(i4, f6cVar));
                            Integer num42 = K.D0;
                            c8Var.setIconColorImage(num42 == null ? num42.intValue() : j6c.u0(i4, f6cVar));
                            num = K.E0;
                            if (num == null) {
                            }
                            b2 = 1;
                            c8Var.setOnClickListener(new k36(K, fm3Var, b2));
                            c8Var.setOnLongClickListener(new u0(K, gj3Var, (byte) 4));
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
            K.b(R.drawable.msg_settings_old, on6.M0(2131745093, null), new bm3(this, (byte) 10), false);
        }
        c8 c8Var2 = this.s0;
        if (c8Var2 != null) {
            m7c.X(c8Var2.b, j6c.Ji, getResourceProvider());
            this.s0.setOnClickListener(new tj3(this, K, (byte) 2));
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            String string = sharedPreferences.getString("proxy_ip", "");
            if ((sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) || (getMessagesController().q3 && !hwa.v1.isEmpty())) {
                K.k();
                K.c(this.s0);
            }
        }
        K.c0();
        K.a0(-cm.M(f4));
    }

    public final void o3(String str) {
        if (this.actionBar.d(str)) {
            return;
        }
        s6 t = this.actionBar.t(str);
        boolean z = this.a0;
        byte b = 5;
        byte b2 = 1;
        ArrayList arrayList = this.n1;
        if (z) {
            ImageView imageView = new ImageView(getParentActivity());
            this.l1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.l1.setImageDrawable(new af0(true));
            m7c.s(this.l1, j6c.s8, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.l1;
            int i = j6c.t8;
            m7c.R(imageView2, j6c.c0(getThemedColor(i), 1, -1), null, m7c.M(i), getResourceProvider());
            this.l1.setOnClickListener(new gm3(this, b));
            t.addView(this.l1, zdf.r(54, 54, 16));
            arrayList.add(this.l1);
        }
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.m1 = numberTextView;
        numberTextView.setTextSize(18);
        this.m1.setTypeface(cm.o());
        this.m1.setTextColor(getThemedColor(j6c.s8));
        t.addView(this.m1, zdf.m(1.0f, 0, -1, this.a0 ? 18 : 72, 0, 0));
        this.m1.setOnTouchListener(new a72((byte) 3));
        this.p1 = t.f(100, R.drawable.msg_pin, cm.M(48.0f));
        this.q1 = t.f(v18.o1, R.drawable.msg_mute, cm.M(48.0f));
        this.r1 = t.f(v18.r1, R.drawable.msg_archive, cm.M(48.0f));
        this.o1 = t.g(v18.m1, R.drawable.msg_delete, cm.M(48.0f), on6.M0(2131751557, null));
        t7 g = t.g(0, R.drawable.ic_ab_other, cm.M(48.0f), on6.M0(2131754834, null));
        t.addView(new View(getParentActivity()), zdf.o(5, -1));
        this.v1 = g.e(v18.p1, R.drawable.msg_archive, on6.M0(2131754157, null));
        this.s1 = g.e(v18.s1, R.drawable.msg_pin, on6.M0(2131751412, null));
        this.t1 = g.e(v18.t1, R.drawable.msg_addfolder, on6.M0(2131750771, null));
        this.u1 = g.e(v18.u1, R.drawable.msg_removefolder, on6.M0(2131750669, null));
        this.x1 = g.e(101, R.drawable.msg_markread, on6.M0(2131748363, null));
        this.w1 = g.e(v18.n1, R.drawable.msg_clear, on6.M0(2131752048, null));
        this.y1 = g.e(v18.q1, R.drawable.msg_block, on6.M0(2131753678, null));
        this.q1.setOnLongClickListener(new km3(this, b2));
        arrayList.add(this.p1);
        arrayList.add(this.r1);
        arrayList.add(this.q1);
        arrayList.add(this.o1);
        arrayList.add(g);
        y5(false);
    }

    public final /* synthetic */ void o4() {
        presentFragment(new PrivacySettingsActivity());
        cm.i3(this.parentLayout, "newChatsRow");
    }

    public final void o5() {
        if (this.b4 == null) {
            for (String str : getMessagesController().A3) {
                if ("AUTOARCHIVE_POPULAR".equals(str)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = on6.M0(2131749004, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = cm.V2(on6.M0(2131749005, null));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    alertDialog$Builder.j(on6.M0(2131749235, null), new hm3(this, (byte) 5));
                    showDialog(eeVar, new dm3(this, (byte) 1));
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
            y56 y56Var = this.P0;
            if (y56Var == null) {
                po3 po3Var = this.D0;
                if (po3Var == null || !po3Var.n) {
                    a aVar = this.actionBar;
                    if (aVar == null || !aVar.B()) {
                        if (!this.b.f) {
                            po3 po3Var2 = this.D0;
                            if (po3Var2 != null && po3Var2.getVisibility() == 0 && !this.m3) {
                                po3 po3Var3 = this.D0;
                                if (!po3Var3.T && !this.r3) {
                                    ArrayList arrayList = po3Var3.h;
                                    if (!arrayList.isEmpty() && po3Var3.P != ((sn4) arrayList.get(0)).a) {
                                        if (z) {
                                            po3 po3Var4 = this.D0;
                                            ArrayList arrayList2 = po3Var4.h;
                                            if (!arrayList2.isEmpty()) {
                                                po3Var4.i((sn4) arrayList2.get(0), 0);
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                            jn3 jn3Var = this.G1;
                            if (jn3Var == null || !jn3Var.W0()) {
                                qn3 qn3Var = this.I0;
                                if (qn3Var.S != 0 || qn3Var.W.K0() == 0) {
                                    return super.onBackPressed(z);
                                }
                                qn3Var.h.E0(0);
                                return false;
                            }
                            if (z) {
                                this.G1.P0(true);
                            }
                        } else if (z) {
                            this.b0.r.getText().clear();
                            this.c0.b(false);
                            this.b0.r.clearFocus();
                            return false;
                        }
                    } else if (z) {
                        io3 io3Var = this.G0;
                        if (io3Var != null && io3Var.getVisibility() == 0) {
                            this.G0.R(false);
                        }
                        H3(true);
                        return false;
                    }
                } else if (z) {
                    po3Var.setIsEditing(false);
                    l5(false);
                    return false;
                }
            } else if (z) {
                y56Var.v();
                this.P0 = null;
                return false;
            }
        } else if (z) {
            this.K3.a();
            io3 io3Var2 = this.G0;
            if (io3Var2 != null) {
                io3Var2.S();
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        wb wbVar;
        po3 po3Var;
        if (this.a2) {
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.r(true);
            }
            TLObject tLObject = this.c2;
            if (tLObject != null) {
                io3 io3Var = this.G0;
                if (io3Var != null) {
                    io3Var.h0.Q(this.b2, tLObject);
                }
                this.c2 = null;
            }
            this.a2 = false;
            AnimatorSet animatorSet = this.B1;
            if (animatorSet != null) {
                animatorSet.end();
            }
        }
        if (!this.O && (po3Var = this.D0) != null && po3Var.getVisibility() == 0 && this.r.f) {
            int i = (int) (-this.R);
            int currentActionBarHeight = a.getCurrentActionBarHeight();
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
        pr5 pr5Var;
        super.onBecomeFullyVisible();
        if (N3()) {
            SharedPreferences e1 = ep7.e1();
            boolean z = e1.getBoolean("archivehint", true);
            boolean isEmpty = v3(this.currentAccount, this.W0, this.b3, false).isEmpty();
            if (z && isEmpty) {
                ep7.e1().edit().putBoolean("archivehint", false).commit();
                z = false;
            }
            if (z) {
                e1.edit().putBoolean("archivehint", false).commit();
                j5();
            }
        }
        if (this.v0 && !this.w0 && (pr5Var = this.t0) != null && this.U3) {
            this.w0 = true;
            this.v0 = false;
            pr5Var.x();
        }
        cm.g3(new lm3(this, (byte) 11), 200L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        y56 y56Var = this.P0;
        if (y56Var != null) {
            y56Var.v();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        ee eeVar;
        super.onDialogDismiss(dialog);
        if (this.b3 == 0 && this.d3 == 0 && (eeVar = this.Y1) != null && dialog == eeVar && getParentActivity() != null) {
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
                this.e3 = getMessagesController().M0(Long.valueOf(this.d3));
                this.f3 = getMessagesController().N0(this.d3);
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
            this.Z1 = ep7.f1().getBoolean("askAboutContacts", true);
            hwa.t();
        }
        v18 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        this.O3 = new zpa(notificationCenter, this);
        if (this.s2 == null) {
            this.i2 = getConnectionsManager().getConnectionState();
            this.O3.f(v18.n4);
            if (!this.q2) {
                this.O3.f(v18.N4);
                this.O3.f(v18.F4);
                this.O3.c(v18.S2);
                this.O3.c(v18.f2);
            }
            zpa zpaVar = this.O3;
            zpaVar.c(v18.r);
            zpaVar.c(v18.P2);
            zpaVar.c(v18.Q2);
            zpaVar.c(v18.R2);
            zpaVar.c(2);
            zpaVar.c(v18.a0);
            zpaVar.c(v18.N);
            zpaVar.c(v18.J2);
            zpaVar.c(v18.j0);
            zpaVar.c(v18.h0);
            zpaVar.c(v18.I);
            zpaVar.c(v18.J);
            zpaVar.c(v18.L);
            zpaVar.c(v18.R0);
            zpaVar.c(v18.u0);
            zpaVar.c(v18.v5);
            zpaVar.c(v18.U0);
            zpaVar.c(v18.V1);
            zpaVar.c(v18.g5);
            zpaVar.c(v18.L2);
            zpaVar.c(v18.f0);
            zpaVar.c(v18.u1);
            zpaVar.c(v18.d5);
            zpaVar.c(v18.e5);
            zpaVar.c(v18.M);
            zpaVar.c(v18.r5);
            zpaVar.c(v18.k5);
            this.O3.f(v18.p0);
        }
        zpa zpaVar2 = this.O3;
        zpaVar2.c(v18.v);
        zpaVar2.c(v18.X4);
        zpaVar2.c(v18.f5);
        zpaVar2.c(v18.V);
        zpaVar2.c(v18.Q4);
        zpaVar2.c(v18.y5);
        zpaVar2.c(v18.A5);
        zpaVar2.c(v18.c3);
        zpaVar2.c(v18.g3);
        zpaVar2.c(v18.l5);
        zpaVar2.c(v18.B3);
        zpaVar2.c(v18.D3);
        zpaVar2.c(v18.X5);
        zpaVar2.c(v18.Y5);
        zpaVar2.c(v18.T3);
        zpaVar2.c(v18.U3);
        if (this.W0 == 0) {
            this.O3.c(v18.E5);
            this.O3.c(v18.R1);
        }
        F4(getAccountInstance());
        vnb O1 = getMessagesController().O1();
        if (!O1.A) {
            O1.V();
            if (!O1.s) {
                ConnectionsManager.getInstance(O1.a).sendRequest(new TL_stories.TL_stories_getAllReadPeerStories(), new anb(O1, (byte) 4));
            }
        }
        getMessagesController().j3(this.b3);
        if (this.a4 != null && !getMessagesStorage().U) {
            ed3 ed3Var = this.a4;
            if (ed3Var.getParent() != null) {
                ((ViewGroup) ed3Var.getParent()).removeView(ed3Var);
            }
            this.a4 = null;
        }
        if (N3()) {
            vnb O12 = getMessagesController().O1();
            if (O12.z) {
                O12.S(true);
            }
        } else {
            getMessagesController().O1().V();
        }
        getContactsController().B();
        if (getMessagesController().V3) {
            caa F1 = getMessagesController().F1();
            if (!F1.e) {
                F1.g(true);
            }
        }
        if (this.d3 != 0) {
            getMessagesController().e3(0, this.d3, true);
        }
        kl0 a = kl0.a(this.currentAccount);
        if (!a.e) {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = a.b;
            boolean z = j2 == 0;
            if (!z) {
                long j3 = currentTimeMillis - j2;
                boolean z2 = g31.a;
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
                ConnectionsManager.getInstance(a.a).sendRequest(new TL_account.getBirthdays(), new uf(a, (byte) 3));
            }
        }
        this.r4 = this.a0 ? cm.M(72.0f) : 0;
        this.s4 = this.a0 ? cm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        cm.r(this.W3);
        cm.r(this.T3);
        this.S3.P();
        super.onFragmentDestroy();
        zpa zpaVar = this.O3;
        if (zpaVar != null) {
            zpaVar.a();
            this.O3 = null;
        }
        jn3 jn3Var = this.G1;
        if (jn3Var != null) {
            jn3Var.i1();
        }
        cwa cwaVar = this.L2;
        if (cwaVar != null) {
            cwaVar.j();
        }
        gj3 gj3Var = this.M2;
        if (gj3Var != null) {
            cm.r(gj3Var);
            this.M2 = null;
        }
        UndoView undoView = this.C0[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.u3.e();
        this.H2 = null;
        int i = x75.k1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        if (this.i0 != null) {
            this.N0 = f;
            jn3 jn3Var = this.G1;
            int i = 0;
            if (jn3Var == null || !jn3Var.W0()) {
                while (true) {
                    ap3[] ap3VarArr = this.i0;
                    if (i >= ap3VarArr.length) {
                        break;
                    }
                    ap3VarArr[i].setTranslationY(f);
                    i++;
                }
                if (!this.q2) {
                    this.actionBar.setTranslationY(f);
                    w41 w41Var = this.t3;
                    if (w41Var != null) {
                        w41Var.l();
                    }
                }
                io3 io3Var = this.G0;
                if (io3Var != null) {
                    io3Var.setTranslationY(this.N0 + this.M0);
                    return;
                }
                return;
            }
            this.fragmentView.setTranslationY(f);
            while (true) {
                ap3[] ap3VarArr2 = this.i0;
                if (i >= ap3VarArr2.length) {
                    break;
                }
                ap3VarArr2[i].setTranslationY(0.0f);
                i++;
            }
            if (!this.q2) {
                this.actionBar.setTranslationY(0.0f);
                w41 w41Var2 = this.t3;
                if (w41Var2 != null) {
                    w41Var2.l();
                }
            }
            io3 io3Var2 = this.G0;
            if (io3Var2 != null) {
                io3Var2.setTranslationY(this.M0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        cm.r(this.T3);
        this.S3.P();
        w41 w41Var = this.W;
        if (w41Var != null) {
            w41Var.b();
            this.W = null;
        }
        tn3 tn3Var = this.K3;
        if (tn3Var != null) {
            tn3Var.r = true;
            ao3 ao3Var = tn3Var.a;
            if (ao3Var != null) {
                ao3Var.onPause();
            }
        }
        y56 y56Var = this.P0;
        if (y56Var != null) {
            y56Var.v();
        }
        jn3 jn3Var = this.G1;
        if (jn3Var != null) {
            jn3Var.k1();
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
            ap3[] ap3VarArr = this.i0;
            if (i >= ap3VarArr.length) {
                return;
            }
            ap3VarArr[i].d.getClass();
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        vc0 vc0Var;
        if (i != 1) {
            if (i == 4) {
                for (int i2 : iArr) {
                    if (i2 != 0) {
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT < 30 || (vc0Var = FilesMigrationService.e) == null) {
                    return;
                }
                vc0Var.x0();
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
                            t38.n(this.currentAccount).Y();
                            break;
                        } else {
                            e38.x0();
                            break;
                        }
                    case "android.permission.WRITE_EXTERNAL_STORAGE":
                        if (iArr[i3] == 0) {
                            py5.z().e(null);
                            break;
                        } else {
                            break;
                        }
                    case "android.permission.READ_CONTACTS":
                        if (iArr[i3] == 0) {
                            cm.f3(new lm3(this, (byte) 10));
                            getContactsController().l();
                            break;
                        } else {
                            SharedPreferences.Editor edit = ep7.f1().edit();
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
        bp3 bp3Var;
        ap3 ap3Var;
        gn3 gn3Var;
        wda wdaVar;
        wb wbVar;
        super.onResume();
        E4();
        qn3 qn3Var = this.I0;
        if (qn3Var != null) {
            ArrayList arrayList = qn3Var.y;
            vnb vnbVar = qn3Var.s;
            vnbVar.k(vnbVar.g);
            vnbVar.k(vnbVar.h);
            for (int i = 0; i < arrayList.size(); i++) {
                TL_stories.PeerStories x = vnbVar.x(((wl3) arrayList.get(i)).c);
                if (x != null) {
                    vnbVar.Z(x);
                }
            }
        }
        tn3 tn3Var = this.K3;
        if (tn3Var != null) {
            tn3Var.r = false;
            ao3 ao3Var = tn3Var.a;
            if (ao3Var != null) {
                ao3Var.onResume();
            }
        }
        byte b = 8;
        if (!((ActionBarLayout) this.parentLayout).v() && (wbVar = this.O0) != null && wbVar.getVisibility() == 0) {
            this.O0.setVisibility(8);
            this.O0.setBackground(null);
        }
        if (this.i0 != null) {
            int i2 = 0;
            while (true) {
                ap3[] ap3VarArr = this.i0;
                if (i2 >= ap3VarArr.length) {
                    break;
                }
                ap3VarArr[i2].d.f();
                i2++;
            }
        }
        if (this.V3) {
            this.V3 = false;
            getMessagesController().i5(null);
            if (this.i0 != null) {
                int i3 = 0;
                while (true) {
                    ap3[] ap3VarArr2 = this.i0;
                    if (i3 >= ap3VarArr2.length) {
                        break;
                    }
                    ap3VarArr2[i3].d.f();
                    i3++;
                }
            }
        }
        O5(-1, false);
        jn3 jn3Var = this.G1;
        if (jn3Var != null) {
            jn3Var.l1();
        }
        long j = 0;
        if (!this.q2 && this.b3 == 0 && this.d3 == 0) {
            getMediaDataController().D(4);
        }
        io3 io3Var = this.G0;
        if (io3Var != null && (wdaVar = io3Var.h0) != null) {
            wdaVar.f();
        }
        boolean z = this.y2 || getUserConfig().d0 == null;
        NotificationManager notificationManager = (NotificationManager) getParentActivity().getSystemService("notification");
        byte b2 = 9;
        if (z && this.b3 == 0 && this.d3 == 0 && this.h2 && !this.q2) {
            Activity parentActivity = getParentActivity();
            if (parentActivity != null) {
                this.h2 = false;
                boolean z2 = parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0;
                int i4 = Build.VERSION.SDK_INT;
                boolean z3 = (i4 <= 28 || g31.b) && parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0;
                boolean z4 = i4 >= 33 && parentActivity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0;
                bp3Var = this;
                ry2 ry2Var = new ry2(bp3Var, z4, z2, z3, parentActivity);
                if (bp3Var.y2 && (z2 || z4)) {
                    j = 4000;
                }
                cm.g3(ry2Var, j);
            } else {
                bp3Var = this;
            }
        } else {
            bp3Var = this;
            if (!bp3Var.q2 && bp3Var.b3 == 0 && bp3Var.d3 == 0 && rpf.b() && !rpf.a()) {
                if (bp3Var.getParentActivity() == null) {
                    return;
                }
                if (!ep7.f1().getBoolean("askedAboutMiuiLockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bp3Var.getParentActivity());
                    int i5 = j6c.F5;
                    alertDialog$Builder.l(R.raw.permission_request_apk, 72, bp3Var.getThemedColor(i5), null);
                    alertDialog$Builder.m(i5, bp3Var.getResourceProvider());
                    String M0 = on6.M0(2131746904, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.X = M0;
                    alertDialog$Builder.j(on6.M0(2131746906, null), new hm3(bp3Var, b));
                    alertDialog$Builder.g(on6.M0(2131751731, null), new ie3((byte) 22));
                    bp3Var.showDialog(eeVar);
                }
            } else if (bp3Var.b3 == 0 && bp3Var.d3 == 0 && Build.VERSION.SDK_INT >= 34 && !notificationManager.canUseFullScreenIntent()) {
                if (bp3Var.getParentActivity() == null) {
                    return;
                }
                if (!ep7.f1().getBoolean("askedAboutFSILockscreen", false)) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bp3Var.getParentActivity());
                    int i6 = j6c.F5;
                    alertDialog$Builder2.l(R.raw.permission_request_apk, 72, bp3Var.getThemedColor(i6), null);
                    alertDialog$Builder2.m(i6, bp3Var.getResourceProvider());
                    String M02 = on6.M0(2131746920, null);
                    ee eeVar2 = alertDialog$Builder2.a;
                    eeVar2.X = M02;
                    alertDialog$Builder2.j(on6.M0(2131746906, null), new hm3(bp3Var, b2));
                    alertDialog$Builder2.g(on6.M0(2131751731, null), new ie3((byte) 23));
                    bp3Var.showDialog(eeVar2);
                }
            }
        }
        bp3Var.m5();
        if (bp3Var.i0 != null) {
            int i7 = 0;
            while (true) {
                ap3[] ap3VarArr3 = bp3Var.i0;
                if (i7 >= ap3VarArr3.length) {
                    break;
                }
                ap3 ap3Var2 = ap3VarArr3[i7];
                if (ap3Var2.s == 0 && ap3Var2.w == 2 && ap3Var2.c.K0() == 0 && bp3Var.F3()) {
                    bp3Var.i0[i7].c.g1(1, (int) bp3Var.R);
                }
                ap3[] ap3VarArr4 = bp3Var.i0;
                if (i7 == 0) {
                    ap3VarArr4[i7].d.getClass();
                } else {
                    ap3VarArr4[i7].d.getClass();
                }
                i7++;
            }
        }
        bp3Var.o5();
        bp3Var.setBulletinDelegate(new iz(bp3Var, b2));
        if (bp3Var.v3) {
            cm.Y2(bp3Var.getParentActivity(), bp3Var.classGuid);
        }
        bp3Var.P5(0, false);
        bp3Var.F5(false, true);
        bp3Var.N5(false);
        bp3Var.U2();
        bp3Var.e3();
        if (bp3Var.D0 == null || (ap3Var = bp3Var.i0[0]) == null || (gn3Var = ap3Var.d) == null) {
            return;
        }
        int i8 = gn3Var.h;
        if (i8 == 7 || i8 == 8) {
            ko7 ko7Var = bp3Var.getMessagesController().Q[i8 != 7 ? (char) 1 : (char) 0];
            if (ko7Var != null) {
                bp3Var.D0.k(ko7Var.o);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        if (hwa.o() <= 0) {
            boolean z2 = g31.a;
        } else if (this.i4 && this.j4 == null) {
            h5(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            this.k1.setColor(getThemedColor(j6c.X5));
            O2();
            A5();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        bp3 bp3Var;
        tn3 tn3Var = this.K3;
        if (tn3Var == null || !tn3Var.c()) {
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
        if (!z && (bp3Var = this.c3) != null) {
            bp3Var.removeSelfFromStack();
        }
        e3();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        tn3 tn3Var = this.K3;
        if (tn3Var == null || !tn3Var.c()) {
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
        io3 io3Var = this.G0;
        if ((io3Var != null && io3Var.getParent() == this.fragmentView) || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        byte b = 1;
        byte b2 = 2;
        byte b3 = 0;
        io3 io3Var2 = new io3(this, getParentActivity(), this, this.s2 != null ? 2 : !this.q2 ? 1 : 0, this.W0, this.b3, this.d3, new uu6(this));
        this.G0 = io3Var2;
        this.glassEngine.c(io3Var2);
        ((uo3) this.fragmentView).addView(this.G0, this.F0);
        io3 io3Var3 = this.G0;
        io3Var3.h0.Y = new ko3(this);
        io3Var3.o0.setOnItemClickListener(new hm3(this, b3));
        this.G0.t0.setOnItemClickListener(new hm3(this, b));
        this.G0.A0.setOnItemClickListener(new im3(this, b3));
        this.G0.t0.setOnItemLongClickListener(new hm3(this, b2));
        this.G0.e0.setOnItemClickListener(new hm3(this, (byte) 3));
        this.G0.e0.setOnItemLongClickListener(new dn3(this));
        this.G0.setFilteredSearchViewDelegate(new hm3(this, (byte) 4));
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
        TLRPC.EncryptedChat a1;
        ValueAnimator valueAnimator;
        int i2;
        ap3[] ap3VarArr;
        float max;
        po3 po3Var;
        af0 af0Var;
        H2(j, view);
        boolean B = this.actionBar.B();
        ArrayList arrayList = this.N2;
        boolean z = true;
        char c = 1;
        if (!B) {
            if (this.v3) {
                o3("search_dialogs_action_mode");
                if (this.actionBar.getBackButton() != null && (this.actionBar.getBackButton().getDrawable() instanceof fe7)) {
                    this.actionBar.setBackButtonDrawable(new af0(false));
                }
            } else {
                o3(null);
            }
            cm.w1(this.fragmentView.findFocus());
            this.actionBar.setActionModeOverrideColor(getThemedColor(j6c.X5));
            this.actionBar.U(null, null);
            int i3 = this.i0[0].s;
            if (!(i3 == 7 || i3 == 8) || (this.actionBar.B() && !this.actionBar.C(null))) {
                v3 = getMessagesController().W0(this.b3);
            } else if (S3(this.i0[0])) {
                ko7 z3 = z3(this.i0[0]);
                ArrayList arrayList2 = getMessagesController().y;
                int size = arrayList2.size();
                i = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i4);
                    if (!(dialog instanceof TLRPC.TL_dialogFolder) && z3.j.get(dialog.id, TLObject.FLAG_31) != Integer.MIN_VALUE) {
                        long j2 = dialog.id;
                        if (gl3.B(j2) && (a1 = getMessagesController().a1(Integer.valueOf((int) (4294967295L & j2)))) != null) {
                            j2 = a1.user_id;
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
                            ap3[] ap3VarArr2 = this.i0;
                            if (i5 >= ap3VarArr2.length) {
                                break;
                            }
                            ap3VarArr2[i5].d.L = true;
                            i5++;
                        }
                    }
                    int i6 = ep7.z5;
                    P5(131072, true);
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
                        view2.setPivotY(a.getCurrentActionBarHeight() / 2);
                        cm.y(view2);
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
                    ap3VarArr = this.i0;
                    if (i2 < ap3VarArr.length) {
                        break;
                    }
                    ap3 ap3Var = ap3VarArr[i2];
                    if (ap3Var != null) {
                        ap3Var.a.O0(true);
                    }
                    i2++;
                }
                max = Math.max(0.0f, cm.M((!this.O ? 81 : 0) + 48) + this.R);
                if (max != 0.0f) {
                    this.T = (int) max;
                    this.fragmentView.requestLayout();
                }
                this.A3.addUpdateListener(new pm3(this, max, (byte) 0));
                this.A3.addListener(new co3(this, max, c == true ? 1 : 0));
                this.A3.setInterpolator(i83.f);
                this.A3.setDuration(200L);
                this.A3.start();
                po3Var = this.D0;
                if (po3Var != null) {
                    po3Var.c(j6c.pi, j6c.oi, j6c.ni, j6c.qi, j6c.q8);
                }
                af0Var = this.j1;
                if (af0Var != null) {
                    af0Var.c(true, 1.0f);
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
            if (!this.v3) {
            }
            valueAnimator = this.A3;
            if (valueAnimator != null) {
            }
            this.A3 = ValueAnimator.ofFloat(this.z3, 1.0f);
            i2 = 0;
            while (true) {
                ap3VarArr = this.i0;
                if (i2 < ap3VarArr.length) {
                }
                i2++;
            }
            max = Math.max(0.0f, cm.M((!this.O ? 81 : 0) + 48) + this.R);
            if (max != 0.0f) {
            }
            this.A3.addUpdateListener(new pm3(this, max, (byte) 0));
            this.A3.addListener(new co3(this, max, c == true ? 1 : 0));
            this.A3.setInterpolator(i83.f);
            this.A3.setDuration(200L);
            this.A3.start();
            po3Var = this.D0;
            if (po3Var != null) {
            }
            af0Var = this.j1;
            if (af0Var != null) {
            }
            z = false;
        } else if (arrayList.isEmpty()) {
            H3(true);
            return;
        }
        y5(false);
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
                ap3[] ap3VarArr = this.i0;
                if (i >= ap3VarArr.length) {
                    break;
                }
                ap3VarArr[i].d.getClass();
                i++;
            }
        }
        pr5 pr5Var = this.t0;
        if (pr5Var != null) {
            pr5Var.f(true);
        }
        pr5 pr5Var2 = this.u0;
        if (pr5Var2 != null) {
            pr5Var2.f(true);
        }
        w41.e();
        return presentFragment;
    }

    public final void q3() {
        Activity parentActivity;
        UndoView[] undoViewArr = this.C0;
        if (undoViewArr[0] != null || (parentActivity = getParentActivity()) == null) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            undoViewArr[i] = new do3(this, parentActivity);
            FrameLayout.LayoutParams d = zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
            d.bottomMargin = this.p4 + this.r4 + d.bottomMargin;
            uo3 uo3Var = (uo3) this.fragmentView;
            UndoView undoView = undoViewArr[i];
            int i2 = this.B0 + 1;
            this.B0 = i2;
            uo3Var.addView(undoView, i2, d);
        }
    }

    public final void q4() {
        PasskeysActivity.m0(this.currentAccount, this.resourceProvider, getParentActivity(), true);
    }

    public final void q5(long j, View view) {
        int i = -this.Q3;
        this.Q3 = i;
        cm.D3(i, view, null);
        uy0.H.a();
        String r = j >= 0 ? muc.r(ep7.s1(this.currentAccount).X1(Long.valueOf(j))) : "";
        (getMessagesController().N3() ? d51.b0(this).Q(R.raw.star_premium_2, 36, cm.V2(on6.a0(null, null, 2131743282, r))) : d51.b0(this).K(R.raw.star_premium_2, cm.V2(on6.a0(null, null, 2131743282, r)), on6.M0(2131743281, null), new lm3(this, (byte) 3))).j();
    }

    public final void r3(final long j, final long j2, boolean z, final lic licVar) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String M0;
        String b0;
        String M02;
        TLRPC.TL_forumTopic f;
        if (R2(j)) {
            int i = this.W0;
            if (i == 11 || i == 12 || i == 13) {
                if (gl3.D(j)) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (!X1.mutual_contact) {
                        UndoView D3 = D3();
                        if (D3 != null) {
                            D3.j(45, j, null);
                            return;
                        }
                        return;
                    }
                    user = X1;
                    chat = null;
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(-j));
                    if (!dg2.N(M03) || !dg2.w(1, M03)) {
                        UndoView D32 = D3();
                        if (D32 != null) {
                            D32.j(46, j, null);
                            return;
                        }
                        return;
                    }
                    chat = M03;
                    user = null;
                }
                ee eeVar = new ee(3, null, getParentActivity());
                TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer = new TLRPC.TL_messages_checkHistoryImportPeer();
                tL_messages_checkHistoryImportPeer.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequest(tL_messages_checkHistoryImportPeer, new ym3(this, eeVar, user, chat, j, tL_messages_checkHistoryImportPeer));
                try {
                    eeVar.r(300L);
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
                    arrayList.add(rr7.a(j, j2));
                    if (this.H2.t(this, arrayList, null, false, this.O2, this.P2, this.Q2, licVar) && this.n2) {
                        this.H2 = null;
                        return;
                    }
                    return;
                }
                Runnable ei2Var = new ei2((Object) this, j, (Object) new g50((Object) this, j, j2, (Object) licVar, (byte) 2), (byte) 22);
                if (j < 0) {
                    v5(getMessagesController().M0(Long.valueOf(-j)), ei2Var, null);
                    return;
                }
                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(this.L));
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String a0 = on6.a0(null, null, 2131754059, muc.k(X12, true), muc.k(X13, true));
                ee eeVar2 = alertDialog$Builder.a;
                eeVar2.V = a0;
                eeVar2.X = TextUtils.concat(cm.V2(on6.a0(null, null, 2131754060, muc.k(X12, true), muc.k(X13, true))));
                alertDialog$Builder.j(on6.a0("Send", null, 2131745238, new Object[0]), new lz2(ei2Var, (byte) 21));
                alertDialog$Builder.g(on6.a0("Cancel", null, 2131752564, new Object[0]), new ffa((byte) 8));
                showDialog(eeVar2);
                return;
            }
            if (getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                if (gl3.B(j)) {
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(getMessagesController().a1(Integer.valueOf((int) (4294967295L & j))).user_id));
                    if (X14 == null) {
                        return;
                    }
                    M0 = on6.M0(2131745194, null);
                    b0 = on6.b0(this.k2, muc.r(X14));
                    M02 = on6.M0(2131745238, null);
                } else if (!gl3.D(j)) {
                    TLRPC.Chat M04 = getMessagesController().M0(Long.valueOf(-j));
                    if (M04 == null) {
                        return;
                    }
                    String str = M04.title;
                    if (j2 != 0 && (f = getMessagesController().m4.f(M04.id, j2)) != null) {
                        str = ((Object) str) + " " + f.title;
                    }
                    if (this.m2 != null) {
                        M0 = on6.M0(2131754359, null);
                        b0 = on6.b0(this.m2, str);
                        M02 = on6.M0(2131754479, null);
                    } else {
                        M0 = on6.M0(2131745194, null);
                        b0 = on6.b0(this.l2, str);
                        M02 = on6.M0(2131745238, null);
                    }
                } else if (j == getUserConfig().e()) {
                    M0 = on6.M0(2131745194, null);
                    b0 = on6.b0(this.l2, on6.M0(2131745505, null));
                    M02 = on6.M0(2131745238, null);
                } else {
                    TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j));
                    if (X15 == null || this.k2 == null) {
                        return;
                    }
                    M0 = on6.M0(2131745194, null);
                    b0 = on6.b0(this.k2, muc.r(X15));
                    M02 = on6.M0(2131745238, null);
                }
                ee eeVar3 = alertDialog$Builder2.a;
                eeVar3.V = M0;
                eeVar3.X = cm.V2(b0);
                alertDialog$Builder2.j(M02, new wd() { // from class: zm3
                    @Override // wd
                    public final void p(ee eeVar4, int i2) {
                        bp3.this.r3(j, j2, false, licVar);
                    }
                });
                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                if (showDialog(eeVar3) == null) {
                    eeVar3.show();
                }
            }
        }
    }

    public final /* synthetic */ void r4() {
        ep7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
        z5();
    }

    public final void r5(boolean z) {
        if (this.i0 == null || this.R3 == z) {
            return;
        }
        this.R3 = z;
        int i = 0;
        while (true) {
            ap3[] ap3VarArr = this.i0;
            if (i >= ap3VarArr.length) {
                return;
            }
            if (z) {
                ap3VarArr[i].a.setScrollbarFadingEnabled(false);
            }
            this.i0[i].a.setVerticalScrollBarEnabled(z);
            if (z) {
                this.i0[i].a.setScrollbarFadingEnabled(true);
            }
            i++;
        }
    }

    public final void s3(Canvas canvas, int i) {
        aw5 aw5Var;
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
            if (f <= 0.0f || f3 <= 0.0f || i <= 0 || (aw5Var = this.parentLayout) == null) {
                return;
            }
            ((ActionBarLayout) aw5Var).n(canvas, (int) (f * 255.0f * f3), i);
        }
    }

    public final /* synthetic */ void s4() {
        ep7.s1(this.currentAccount).w4(0L, "PREMIUM_GRACE");
        z5();
    }

    public final void s5(boolean z, boolean z2) {
        t5(z, false, z2, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setInPreviewMode(boolean z) {
        super.setInPreviewMode(z);
        qn3 qn3Var = this.I0;
        if (qn3Var != null) {
            if (!this.K0 || z) {
                qn3Var.setVisibility(8);
            } else {
                qn3Var.setVisibility(0);
            }
        }
        E5(true);
        z5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if (r2 != r3) goto L12;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        vn3 vn3Var;
        pm pmVar;
        super.setTitleOverlayText(str, i, runnable);
        if (this.actionBar != null && (vn3Var = this.Q0) != null && (vn3Var.getContentView() instanceof iia)) {
            t3b titleTextView = this.actionBar.getTitleTextView();
            iia iiaVar = (iia) this.Q0.getContentView();
            if (titleTextView != null) {
                Drawable rightDrawable = titleTextView.getRightDrawable();
                pmVar = this.I3;
            }
            pmVar = null;
            iiaVar.x(pmVar, titleTextView);
        }
        qn3 qn3Var = this.I0;
        if (qn3Var != null) {
            ko koVar = qn3Var.a0;
            qn3Var.b0.a(i == 2131751764 ? cm.H2(on6.M0(2131743633, null), true, cm.M(2.6666667f), cm.M(2.0f)) : null, true);
            if (str != null) {
                qn3Var.k0 = true;
                if (qn3Var.l0 != i) {
                    qn3Var.l0 = i;
                    koVar.c(on6.M0(i, str), !on6.a0, true);
                }
            } else {
                qn3Var.k0 = false;
                qn3Var.l0 = 0;
                koVar.c(qn3Var.j0, !on6.a0, true);
            }
            qn3Var.a.a(qn3Var.k0, true);
            qn3Var.P0.C(koVar);
        }
    }

    public final void t3(long j, boolean z) {
        if (this.i0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            ap3[] ap3VarArr = this.i0;
            if (i >= ap3VarArr.length) {
                return;
            }
            int childCount = ap3VarArr[i].a.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = this.i0[i].a.getChildAt(i2);
                    if (childAt instanceof yk3) {
                        yk3 yk3Var = (yk3) childAt;
                        if (yk3Var.getDialogId() == j) {
                            yk3Var.b0(z, true);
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
        ep7.s1(this.currentAccount).w4(0L, tL_pendingSuggestion.suggestion);
        z5();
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
    public final void t5(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        io3 io3Var;
        boolean z6;
        o3d o3dVar;
        TLRPC.Chat chat;
        tn3 tn3Var;
        io3 io3Var2;
        io3 io3Var3;
        float f;
        qn3 qn3Var;
        io3 io3Var4;
        boolean z7 = z3;
        this.b.a(z, z7);
        byte b = 0;
        if (z) {
            p3();
        } else {
            J5(false);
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
                    io3Var = this.G0;
                    if (io3Var != null) {
                        io3Var.U0 = z5;
                    }
                    z6 = z5 || this.O;
                    this.x3 = z6;
                    if (z6) {
                        this.y3 = true;
                    }
                    o3dVar = this.e0;
                    if (o3dVar != null && io3Var != null && !z5 && this.d3 == 0) {
                        o3d n = io3Var.n(-2, false);
                        this.e0 = n;
                        this.d0.addView(n, 0, zdf.e(-1, -1, v18.D1));
                    } else if (this.d0 != null && z5 && this.d3 == 0) {
                        cm.E2(o3dVar);
                        this.e0 = null;
                    }
                    if (this.G0 != null) {
                        j3(false);
                        this.G0.setKeyboardHeight(((uo3) this.fragmentView).getKeyboardHeight());
                        io3 io3Var5 = this.G0;
                        io3Var5.G0.clear();
                        io3Var5.L();
                    }
                    chat = this.e3;
                    if (chat == null) {
                        hp4 hp4Var = new hp4(R.drawable.search_users_filled, 4, gl3.t(chat));
                        hp4Var.f = this.e3;
                        I2(hp4Var);
                    } else if (this.b3 != 0 && ((tn3Var = this.K3) == null || !tn3Var.c())) {
                        I2(new hp4(R.drawable.chats_archive, 2131754135, null, 7));
                    }
                }
            }
            z5 = false;
            io3Var = this.G0;
            if (io3Var != null) {
            }
            if (z5) {
            }
            this.x3 = z6;
            if (z6) {
            }
            o3dVar = this.e0;
            if (o3dVar != null) {
            }
            if (this.d0 != null) {
                cm.E2(o3dVar);
                this.e0 = null;
            }
            if (this.G0 != null) {
            }
            chat = this.e3;
            if (chat == null) {
            }
        } else {
            B5(false, z7);
        }
        if (z7 && (io3Var4 = this.G0) != null && io3Var4.h0.M()) {
            cm.j3(getParentActivity(), this.classGuid);
        } else {
            cm.Y2(getParentActivity(), this.classGuid);
        }
        if (!z && (qn3Var = this.I0) != null && this.K0) {
            qn3Var.setVisibility(0);
        }
        Object[] objArr = hwa.o() == 0 || !fk6.e(32768);
        if (z7) {
            if (z) {
                io3 io3Var6 = this.G0;
                if (io3Var6 != null) {
                    io3Var6.setVisibility(0);
                    io3 io3Var7 = this.G0;
                    io3Var7.setPosition(0);
                    if (io3Var7.h0.b() > 0) {
                        io3Var7.i0.g1(0, 0);
                    }
                    ug6 ug6Var = io3Var7.n0;
                    if (ug6Var != null) {
                        ug6Var.g1(0, 0);
                    }
                    ug6 ug6Var2 = io3Var7.s0;
                    if (ug6Var2 != null) {
                        ug6Var2.g1(0, 0);
                    }
                    ug6 ug6Var3 = io3Var7.z0;
                    if (ug6Var3 != null) {
                        ug6Var3.g1(0, 0);
                    }
                    io3Var7.h.clear();
                }
                C5(true, null, null, false, false);
                o3d o3dVar2 = this.e0;
                if (o3dVar2 != null) {
                    o3dVar2.c(false, false);
                }
            } else {
                this.i0[0].a.setVisibility(0);
                this.i0[0].setVisibility(0);
            }
            c5(true, true);
            this.i0[0].a.setVerticalScrollBarEnabled(false);
            io3 io3Var8 = this.G0;
            if (io3Var8 != null) {
                m7c.h(j6c.X5, getResourceProvider(), io3Var8);
            }
            this.B1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            ap3 ap3Var = this.i0[0];
            Property property = View.ALPHA;
            arrayList2.add(ObjectAnimator.ofFloat(ap3Var, (Property<ap3, Float>) property, z ? 0.0f : 1.0f));
            ap3[] ap3VarArr = this.i0;
            if (objArr == true) {
                ap3VarArr[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                arrayList2.add(ObjectAnimator.ofFloat(ap3VarArr[0], (Property<ap3, Float>) View.SCALE_X, z ? 0.95f : 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.i0[0], (Property<ap3, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            }
            tn3 tn3Var2 = this.K3;
            if (tn3Var2 != null) {
                tn3Var2.setVisibility(0);
                arrayList2.add(ObjectAnimator.ofFloat(this.K3, (Property<tn3, Float>) property, z ? 0.0f : 1.0f));
            }
            io3 io3Var9 = this.G0;
            if (io3Var9 != null) {
                arrayList2.add(ObjectAnimator.ofFloat(io3Var9, (Property<io3, Float>) property, z ? 1.0f : 0.0f));
                if (this.O) {
                    float M = cm.M(81.0f) + this.R + cm.M(48.0f);
                    io3 io3Var10 = this.G0;
                    if (z) {
                        f = M;
                        M = 0.0f;
                    } else {
                        f = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(io3Var10, this.M3, f, M));
                }
                io3 io3Var11 = this.G0;
                if (objArr == true) {
                    io3Var11.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    arrayList2.add(ObjectAnimator.ofFloat(io3Var11, (Property<io3, Float>) View.SCALE_X, z ? 1.0f : 1.05f));
                    arrayList2.add(ObjectAnimator.ofFloat(this.G0, (Property<io3, Float>) View.SCALE_Y, z ? 1.0f : 1.05f));
                }
            }
            if (this.k0 != null) {
                F5(false, false);
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C1, z ? 1.0f : 0.0f);
            ofFloat.addUpdateListener(new em3(this, (byte) 2));
            arrayList2.add(ofFloat);
            this.B1.playTogether(arrayList2);
            this.B1.setDuration(z ? 200L : 180L);
            this.B1.setInterpolator(i83.g);
            if (!z) {
                this.B1.setStartDelay(20L);
            }
            this.B1.addListener(new zn3(this, z, b));
            this.u3.d();
            this.B1.start();
        } else {
            c5(false, true);
            ap3[] ap3VarArr2 = this.i0;
            if (z) {
                ap3VarArr2[0].a.h1();
            } else {
                xo3 xo3Var = ap3VarArr2[0].a;
                if (xo3Var.k1) {
                    xo3Var.k1 = false;
                    xo3Var.Q0(false);
                }
            }
            this.i0[0].setAlpha(z ? 0.0f : 1.0f);
            ap3[] ap3VarArr3 = this.i0;
            if (objArr == true) {
                ap3VarArr3[0].setScaleX(1.0f);
                this.i0[0].setScaleY(1.0f);
            } else {
                ap3VarArr3[0].setScaleX(z ? 0.95f : 1.0f);
                this.i0[0].setScaleY(z ? 0.95f : 1.0f);
            }
            io3 io3Var12 = this.G0;
            if (io3Var12 != null) {
                io3Var12.setAlpha(z ? 1.0f : 0.0f);
                io3 io3Var13 = this.G0;
                if (objArr == true) {
                    io3Var13.setScaleX(1.0f);
                    this.G0.setScaleY(1.0f);
                } else {
                    io3Var13.setScaleX(z ? 1.0f : 1.1f);
                    this.G0.setScaleY(z ? 1.0f : 1.1f);
                }
                this.G0.setVisibility(z ? 0 : 8);
            }
            oo3 oo3Var = this.b0;
            if (oo3Var != null) {
                oo3Var.setTranslationY(B3() + (z ? -cm.M(36.0f) : 0));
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
        if (i2 >= 0 && (io3Var3 = this.G0) != null) {
            io3Var3.setPosition(io3Var3.N(i2));
        }
        if (!z) {
            this.y = -1;
        } else if (z2 && (io3Var2 = this.G0) != null) {
            io3Var2.setPosition((io3Var2.w0 ? 1 : 0) + 5);
            J5(true);
        }
        i3();
        z5();
    }

    public final /* synthetic */ void u4() {
        ep7.s1(this.currentAccount).w4(0L, "STARS_SUBSCRIPTION_LOW_BALANCE");
        z5();
    }

    public final void u5() {
        int i;
        int i2;
        if (this.Q0 != null || hwa.w) {
            return;
        }
        if (!this.O || this.I0.g()) {
            zha[] zhaVarArr = new zha[1];
            TLRPC.User f = ztc.h(ztc.w0).f();
            t3b titleTextView = this.actionBar.getTitleTextView();
            if (titleTextView == null || titleTextView.getRightDrawable() == null) {
                i = 0;
                i2 = 0;
            } else {
                this.I3.f();
                Drawable drawable = this.I3.f[0];
                Rect rect = cm.Q;
                rect.set(titleTextView.getRightDrawable().getBounds());
                rect.offset((int) titleTextView.getX(), (int) titleTextView.getY());
                int M = (-(this.actionBar.getHeight() - rect.centerY())) - cm.M(16.0f);
                i = cm.M(4.0f) + (rect.centerX() - cm.M(16.0f));
                zn znVar = this.J3;
                if (znVar != null) {
                    znVar.b(rect.centerX(), rect.centerY());
                }
                i2 = M;
            }
            un3 un3Var = new un3(this, this, getParentActivity(), Integer.valueOf(i), getResourceProvider(), zhaVarArr);
            if (f != null && gl3.g(f.emoji_status) > 0) {
                un3Var.setExpireDateHint(gl3.g(f.emoji_status));
            }
            Long l = this.G3;
            if (l != null) {
                un3Var.setSelected(l);
            } else {
                Drawable drawable2 = this.I3.f[0];
                un3Var.setSelected(drawable2 instanceof rm ? Long.valueOf(((rm) drawable2).h()) : null);
            }
            un3Var.setSaveState(1);
            un3Var.x(this.I3, titleTextView);
            vn3 vn3Var = new vn3(this, un3Var);
            this.Q0 = vn3Var;
            zhaVarArr[0] = vn3Var;
            vn3Var.showAsDropDown(this.actionBar, cm.M(16.0f), i2, 48);
            zhaVarArr[0].a();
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
        ep7 s1 = ep7.s1(k5.a(i).a);
        cu6 cu6Var = s1.W;
        ArrayList arrayList2 = s1.N;
        ArrayList arrayList3 = s1.M;
        ArrayList arrayList4 = s1.L;
        ArrayList arrayList5 = s1.K;
        ArrayList arrayList6 = s1.P;
        ArrayList arrayList7 = s1.J;
        if (i2 == 0) {
            return (i3 == 0 && M3()) ? s1.v4 : s1.W0(i3);
        }
        if (i2 == 10 || i2 == 13) {
            return s1.I;
        }
        if (i2 == 2) {
            ArrayList arrayList8 = new ArrayList(arrayList4.size() + arrayList5.size() + arrayList7.size() + 2);
            if (arrayList5.size() > 0 && this.D2) {
                arrayList8.add(new wo3(0));
                arrayList8.addAll(arrayList5);
            }
            if (arrayList4.size() > 0 && this.A2) {
                arrayList8.add(new wo3(1));
                arrayList8.addAll(arrayList4);
            }
            if (arrayList7.size() > 0) {
                int size = arrayList7.size();
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList7.get(i4);
                    if ((this.D2 && dg2.U(i, -dialog.id)) || (this.A2 && (dg2.m0(i, -dialog.id) || !dg2.S(i, -dialog.id)))) {
                        if (r9) {
                            arrayList8.add(new wo3(2));
                            r9 = false;
                        }
                        arrayList8.add(dialog);
                    }
                }
            }
            return arrayList8;
        }
        if (i2 == 3) {
            return s1.H;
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
            ko7 ko7Var = s1.Q[i2 != 7 ? 1 : 0];
            return ko7Var == null ? s1.W0(i3) : this.W0 == 3 ? ko7Var.l : ko7Var.k;
        }
        if (i2 == 9) {
            return s1.O;
        }
        if (i2 != 1 && i2 != 16 && i2 != 14) {
            if (i2 != 15) {
                return new ArrayList();
            }
            ArrayList arrayList9 = new ArrayList();
            TLRPC.User X1 = s1.X1(Long.valueOf(this.L));
            TLRPC.RequestPeerType requestPeerType = this.K;
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                ConcurrentHashMap concurrentHashMap = s1.d;
                int size2 = arrayList2.size();
                while (r8 < size2) {
                    Object obj = arrayList2.get(r8);
                    r8++;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) obj;
                    if (I4(getMessagesController().X1(Long.valueOf(dialog2.id)))) {
                        arrayList9.add(dialog2);
                    }
                }
                for (TLRPC.User user : concurrentHashMap.values()) {
                    if (user != null && !cu6Var.d(user.id) && I4(user)) {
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
                        if (H4(getMessagesController().M0(Long.valueOf(-dialog3.id)), X1)) {
                            arrayList9.add(dialog3);
                        }
                    }
                    for (TLRPC.Chat chat : concurrentHashMap2.values()) {
                        if (chat != null && !cu6Var.d(-chat.id) && H4(chat, X1)) {
                            TLRPC.TL_dialog tL_dialog2 = new TLRPC.TL_dialog();
                            if (dg2.T(chat)) {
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
                TLRPC.User X12 = s1.X1(Long.valueOf(dialog4.id));
                if (X12 != null && !muc.z(X12)) {
                    if (!r9) {
                        if (X12.bot) {
                            if (this.F2) {
                                if (muc.D(X12)) {
                                }
                            }
                        } else if (this.E2) {
                            if (muc.D(X12)) {
                            }
                        }
                        this.c4.add(dialog4);
                    } else if (!muc.C(X12.id) && !ep7.K2(X12)) {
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
                TLRPC.Chat M0 = s1.M0(Long.valueOf(-dialog5.id));
                if (M0 != null && !dg2.V(M0)) {
                    if (r9) {
                        if (dg2.n0(M0)) {
                            this.c4.add(dialog5);
                        }
                    } else if (s1.x(dialog5)) {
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
                TLRPC.Chat M02 = s1.M0(Long.valueOf(-dialog6.id));
                if (M02 != null && !dg2.V(M02)) {
                    if (r9) {
                        if (dg2.n0(M02)) {
                            this.c4.add(dialog6);
                        }
                    } else if (s1.x(dialog6)) {
                        if (this.C2) {
                            if (!dg2.n0(M02)) {
                                this.c4.add(dialog6);
                            }
                        }
                        if (this.B2 && dg2.n0(M02)) {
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
                TLRPC.Chat M03 = s1.M0(Long.valueOf(-dialog7.id));
                if (r9) {
                    if (M03 instanceof TLRPC.TL_channel) {
                        this.c4.add(dialog7);
                    }
                } else if (s1.x(dialog7)) {
                    this.c4.add(dialog7);
                }
            }
        }
        ep7 messagesController = getMessagesController();
        ArrayList arrayList11 = this.c4;
        if (arrayList11 == null) {
            messagesController.getClass();
        } else {
            Collections.sort(arrayList11, messagesController.y4);
        }
        return this.c4;
    }

    public final void v4(il0 il0Var) {
        ArrayList arrayList = il0Var.c;
        if (arrayList.size() != 1) {
            y65.b1(false, il0Var);
            return;
        }
        u75 u75Var = new u75(getParentActivity(), this.currentAccount, ((TLRPC.User) arrayList.get(0)).id, null, null);
        u75Var.V0(true);
        showDialog(u75Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0069, code lost:
    
        if (r13.K.bot_admin_rights != null) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v0, types: [bp3, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v5(TLRPC.Chat chat, Runnable runnable, Runnable runnable2) {
        CharSequence charSequence;
        String a0;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.L));
        boolean V = dg2.V(chat);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String a02 = on6.a0(null, null, 2131754059, chat.title, muc.k(X1, true));
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = a02;
        SpannableStringBuilder V2 = cm.V2(on6.a0(null, null, 2131754060, chat.title, muc.k(X1, true)));
        Boolean bool = this.K.bot_participant;
        ?? r10 = "";
        if (bool == null || !bool.booleanValue() || getMessagesController().z2(chat, X1)) {
            charSequence = r10;
        }
        if (this.K.bot_admin_rights == null) {
            a0 = on6.a0(null, null, 2131754062, muc.k(X1, true), chat.title);
        } else {
            String k = muc.k(X1, true);
            String str = chat.title;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.K.bot_admin_rights;
            int i = yr9.c;
            ArrayList arrayList = new ArrayList();
            if (tL_chatAdminRights.change_info) {
                le9.o(1, V ? on6.M0(2131751283, null) : on6.M0(2131751282, null), arrayList);
            }
            if (tL_chatAdminRights.post_messages && V) {
                le9.o(1, on6.M0(2131751271, null), arrayList);
            }
            if (tL_chatAdminRights.edit_messages && V) {
                le9.o(1, on6.M0(2131751278, null), arrayList);
            }
            if (tL_chatAdminRights.delete_messages) {
                le9.o(1, on6.M0(V ? 2131751280 : 2131751275, null), arrayList);
            }
            if (tL_chatAdminRights.ban_users && !V) {
                le9.o(1, on6.M0(2131751287, null), arrayList);
            }
            if (tL_chatAdminRights.invite_users) {
                le9.o(1, on6.M0(2131751289, null), arrayList);
            }
            if (tL_chatAdminRights.pin_messages && !V) {
                le9.o(1, on6.M0(2131751272, null), arrayList);
            }
            if (tL_chatAdminRights.add_admins) {
                le9.o(1, on6.M0(2131751290, null), arrayList);
            }
            if (tL_chatAdminRights.anonymous && !V) {
                le9.o(1, on6.M0(2131751262, null), arrayList);
            }
            if (tL_chatAdminRights.manage_call) {
                le9.o(1, on6.M0(2131744425, null), arrayList);
            }
            if (tL_chatAdminRights.manage_topics && !V) {
                le9.o(1, on6.M0(2131748374, null), arrayList);
            }
            if (arrayList.size() == 1) {
                r10 = ((zr9) arrayList.get(0)).b.toString().toLowerCase();
            } else if (!arrayList.isEmpty()) {
                r10 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        r10.append(", ");
                    }
                    r10.append(((zr9) arrayList.get(i2)).b.toString().toLowerCase());
                }
            }
            a0 = on6.a0(null, null, 2131754061, new Object[]{k, str, r10});
        }
        charSequence = TextUtils.concat("\n\n", cm.V2(a0));
        eeVar.X = TextUtils.concat(V2, charSequence);
        alertDialog$Builder.j(on6.a0("Send", null, 2131745238, new Object[0]), new pe(runnable, (byte) 7));
        alertDialog$Builder.g(on6.a0("Cancel", null, 2131752564, new Object[0]), new pe(runnable2, (byte) 8));
        showDialog(eeVar);
    }

    public final float w3(boolean z) {
        return (z ? 1.0f - this.b.e : 1.0f) * (1.0f - A3()) * this.r.e;
    }

    public final void w4() {
        kl0 a = kl0.a(this.currentAccount);
        int i = a.a;
        Set<String> set = a.d;
        il0 il0Var = a.c;
        if (il0Var != null && !set.contains(il0Var.a)) {
            set.add(a.c.a);
            SharedPreferences.Editor edit = ep7.s1(i).d4.edit();
            edit.putStringSet("bday_hidden", set);
            edit.apply();
            v18.f(i).k(v18.l5, new Object[0]);
        }
        ep7.s1(this.currentAccount).w4(0L, "BIRTHDAY_CONTACTS_TODAY");
        z5();
        w41 G = d51.b0(this).G(R.raw.gift, 4, on6.M0(2131753317, null));
        G.j = 5000;
        G.j();
    }

    public final void w5(boolean z) {
        ap3[] ap3VarArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            ap3VarArr = this.i0;
            if (i2 >= ap3VarArr.length) {
                break;
            }
            ap3VarArr[i2].a.I0();
            i2++;
        }
        char c = (!z || ap3VarArr.length <= 1) ? (char) 0 : (char) 1;
        int i3 = ap3VarArr[c].h;
        if (i3 < 0 || i3 >= getMessagesController().T0().size()) {
            return;
        }
        ko7 ko7Var = (ko7) getMessagesController().T0().get(this.i0[c].h);
        boolean d = ko7Var.d();
        ap3[] ap3VarArr2 = this.i0;
        if (d) {
            ap3 ap3Var = ap3VarArr2[c];
            ap3Var.s = this.W0;
            xo3 xo3Var = ap3Var.a;
            int i4 = xo3.G3;
            xo3Var.K1();
        } else {
            if (ap3VarArr2[c ^ 1].s == 7) {
                ap3VarArr2[c].s = 8;
            } else {
                ap3VarArr2[c].s = 7;
            }
            ap3VarArr2[c].a.setScrollEnabled(true);
            ep7 messagesController = getMessagesController();
            char c2 = this.i0[c].s == 8 ? (char) 1 : (char) 0;
            ko7[] ko7VarArr = messagesController.Q;
            ko7 ko7Var2 = ko7VarArr[c2];
            if (ko7Var2 != ko7Var) {
                ko7VarArr[c2] = ko7Var;
                int i5 = c2 ^ 1;
                if (ko7VarArr[i5] == ko7Var) {
                    ko7VarArr[i5] = null;
                }
                if (ko7VarArr[c2] != null) {
                    messagesController.i5(null);
                } else if (ko7Var2 != null) {
                    ko7Var2.k.clear();
                    ko7Var2.l.clear();
                }
            }
        }
        ap3[] ap3VarArr3 = this.i0;
        if (ap3VarArr3.length > 1) {
            ap3VarArr3[1].I = ko7Var.p;
        }
        ap3 ap3Var2 = ap3VarArr3[c];
        gn3 gn3Var = ap3Var2.d;
        gn3Var.h = ap3Var2.s;
        gn3Var.f();
        ap3 ap3Var3 = this.i0[c];
        cn3 cn3Var = ap3Var3.c;
        if (ap3Var3.s == 0 && F3() && this.i0[c].w == 2) {
            i = 1;
        }
        cn3Var.g1(i, (int) this.R);
        T2(this.i0[c]);
    }

    @Override // hv6
    public final void x() {
        Z4(true, true);
    }

    public final int x3() {
        if (!this.O) {
            return cm.M(48.0f);
        }
        return cm.M(48.0f) + cm.M(81.0f);
    }

    public final void x4(TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        String str;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            w41 I = d51.b0(this).I(R.raw.gift, on6.M0(2131746464, null), on6.M0(2131746463, null));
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
            xv2.v(null, 2131743401, d51.b0(this), R.raw.error, 36);
            return;
        }
        if (getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            String M0 = on6.M0(2131746460, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131746461, null);
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            showDialog(eeVar);
        }
    }

    public final void x5() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        vca vcaVar = this.d0;
        float measuredHeight = (vcaVar == null || vcaVar.getVisibility() == 8) ? 0.0f : this.d0.getMeasuredHeight();
        float M = this.O ? cm.M(81.0f) : 0.0f;
        boolean z = this.O;
        float f8 = this.R;
        float f9 = this.C1;
        if (z) {
            f = (measuredHeight * f9) + nk4.z(1.0f, f9, M, f8);
            f2 = this.C3;
        } else {
            f = (measuredHeight * f9) + f8;
            f2 = this.C3;
        }
        float f10 = f + f2 + this.X;
        oo3 oo3Var = this.b0;
        float M2 = cm.M(4.0f) * ((oo3Var == null || oo3Var.getVisibility() != 0) ? 0.0f : this.b0.getAlpha());
        po3 po3Var = this.D0;
        if (po3Var != null) {
            po3Var.setTranslationY(f10 - M2);
            f4 = this.D0.getAlpha();
            f5 = (this.D0.getUnreadOnlyBannerHeight() + cm.M(43.0f)) * f4;
            f3 = f10 + f5;
        } else {
            f3 = f10;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        ep3 ep3Var = this.O1;
        if (ep3Var != null) {
            ep3Var.setTranslationY(cm.U1(f3 - M2, (-cm.M(3.0f)) - (this.e0 == null ? cm.M(44.0f) : 0), this.b.e));
            f6 = this.O1.getMetadata().c.a;
            f7 = this.O1.c(0.0f);
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        dp3 dp3Var = this.P1;
        if (dp3Var != null) {
            dp3Var.setTranslationY(f10 - M2);
            float X1 = cm.X1(Math.min(f6, f4), cm.M(7.0f), cm.M(50.0f));
            dp3 dp3Var2 = this.P1;
            float min = Math.min(cm.M(40.0f), (f7 + f5) - X1);
            Matrix matrix = dp3Var2.b;
            if (dp3Var2.e != X1 || dp3Var2.f != min) {
                dp3Var2.e = X1;
                dp3Var2.f = min;
                matrix.reset();
                matrix.setScale(1.0f, min);
                matrix.postTranslate(0.0f, X1);
                LinearGradient linearGradient = dp3Var2.c;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                dp3Var2.invalidate();
            }
            this.P1.setAlpha(Math.max(f4, f6));
        }
    }

    public final int y3() {
        if (this.O) {
            return cm.M(81.0f);
        }
        return 0;
    }

    public final /* synthetic */ void y4(TL_account.TL_birthday tL_birthday) {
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
        getConnectionsManager().sendRequest(updatebirthday, new ep0((Object) this, (Object) Y1, (Object) tL_birthday2, (byte) 21), 1024);
        ep7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        z5();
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
    public final void y5(boolean z) {
        boolean z2;
        t7 t7Var;
        ?? r5;
        c8 c8Var;
        t7 t7Var2;
        po3 po3Var;
        sn4 e;
        po3 po3Var2;
        sn4 e2;
        TLRPC.User X1;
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
                if (getMessagesController().v2(j2)) {
                    this.Z2++;
                }
                if (getMessagesController().p2(j2, 0L, null)) {
                    this.V2++;
                } else {
                    this.U2++;
                }
                if (z3) {
                    this.S2++;
                }
                if (this.b3 == 1 || dialog.folder_id == 1) {
                    this.Y2++;
                } else if (j2 != j && dialog.community_id == 0 && j2 != 777000 && !getMessagesController().G2(j2, false)) {
                    i5++;
                }
                if (dialog.community_id != 0) {
                    i3++;
                }
                if (!gl3.D(j2) || j2 == j || j2 == 489000 || ep7.K2(getMessagesController().X1(Long.valueOf(j2)))) {
                    i7++;
                } else if (ny6.w("dialog_bar_report", j2, notificationsSettings, true)) {
                    this.X2++;
                }
                if (gl3.x(dialog)) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (getMessagesController().G2(dialog.id, true)) {
                        this.W2++;
                        int i8 = getMessagesController().y2;
                        int i9 = ep7.z5;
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
                        if (M0 == null || !M0.megagroup) {
                            this.W2++;
                        } else if (dg2.t0(M0)) {
                            this.W2++;
                        }
                        i2++;
                    }
                } else {
                    boolean y = gl3.y(dialog.id);
                    if (y) {
                        getMessagesController().M0(Long.valueOf(-dialog.id));
                    }
                    if (gl3.B(dialog.id)) {
                        TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (dialog.id & 4294967295L)));
                        X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : new TLRPC.TL_userEmpty();
                    } else {
                        X1 = (y || !gl3.D(dialog.id)) ? null : getMessagesController().X1(Long.valueOf(dialog.id));
                    }
                    if (X1 != null && X1.bot) {
                        int i10 = ep7.z5;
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
                    c8Var3.setText(on6.M0(2131752047, null));
                } else {
                    c8Var3.setText(on6.M0(2131752048, null));
                }
            } else {
                c8Var2.setVisibility(8);
            }
        }
        c8 c8Var4 = this.v1;
        if (c8Var4 != null && this.r1 != null) {
            if (this.Y2 != 0 && i3 == 0 && this.d3 == 0) {
                String M02 = on6.M0(2131743437, null);
                this.v1.k(M02, R.drawable.msg_unarchive, null);
                this.r1.setIcon(R.drawable.msg_unarchive);
                this.r1.setContentDescription(M02);
                po3 po3Var3 = this.D0;
                if (po3Var3 == null || po3Var3.getVisibility() != 0) {
                    this.v1.setVisibility(0);
                    this.r1.setVisibility(8);
                } else {
                    this.r1.setVisibility(0);
                    this.v1.setVisibility(8);
                }
            } else if (i5 != 0 && i3 == 0 && this.d3 == 0) {
                String M03 = on6.M0(2131754157, null);
                this.v1.k(M03, R.drawable.msg_archive, null);
                this.r1.setIcon(R.drawable.msg_archive);
                this.r1.setContentDescription(M03);
                po3 po3Var4 = this.D0;
                if (po3Var4 == null || po3Var4.getVisibility() != 0) {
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
                po3 po3Var5 = this.D0;
                if (po3Var5 == null || po3Var5.getVisibility() != 0) {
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
            po3 po3Var6 = this.D0;
            boolean z4 = po3Var6 == null || po3Var6.getVisibility() != 0 || ((e2 = (po3Var2 = this.D0).e()) != null && e2.a == po3Var2.P);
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
                        if (this.D0 != null && w3(z2) > 0.5f && (e = (po3Var = this.D0).e()) != null && e.a == po3Var.P) {
                            int i13 = so4.v1;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = getMessagesController().L0;
                            int size2 = arrayList5.size();
                            int i14 = 0;
                            while (i14 < size2) {
                                ko7 ko7Var = (ko7) arrayList5.get(i14);
                                ArrayList arrayList6 = arrayList3;
                                if (!so4.x0(this, ko7Var, arrayList6, true, true).isEmpty() && !ko7Var.d()) {
                                    arrayList4.add(ko7Var);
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
                    this.q1.setContentDescription(on6.M0(2131752124, null));
                } else {
                    r5 = 0;
                    t7Var.setIcon(R.drawable.msg_mute);
                    this.q1.setContentDescription(on6.M0(2131752134, null));
                }
                c8Var = this.x1;
                if (c8Var != 0) {
                    if (this.S2 != 0) {
                        c8Var.k(on6.M0(2131748363, r5), R.drawable.msg_markread, r5);
                        this.x1.setVisibility(0);
                    } else if (this.Z2 == 0 && i3 == 0) {
                        c8Var.k(on6.M0(2131748362, r5), R.drawable.msg_markunread, r5);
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
                    this.p1.setContentDescription(on6.M0(2131746843, null));
                    this.s1.setText(on6.M0(2131751412, null));
                    return;
                } else {
                    t7Var2.setIcon(R.drawable.msg_unpin);
                    this.p1.setContentDescription(on6.M0(2131743367, null));
                    this.s1.setText(on6.M0(2131751411, null));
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

    @Override // df4
    public final void z0(float f, int i) {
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
        if (hwa.o() != 0) {
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = l47.d0(this.currentAccount).H;
            String w0 = PremiumPreviewFragment.w0(2);
            if (tL_help_premiumPromo != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_help_premiumPromo.video_sections.size()) {
                        i2 = -1;
                        break;
                    } else if (tL_help_premiumPromo.video_sections.get(i2).equals(w0)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    kj4.H(this.currentAccount).Z(tL_help_premiumPromo.videos.get(i2), tL_help_premiumPromo, 3, 0);
                }
            }
        }
    }

    public final ko7 z3(ap3 ap3Var) {
        if (ap3Var == null) {
            return null;
        }
        int i = ap3Var.s;
        if (i == 7 || i == 8) {
            return getMessagesController().Q[ap3Var.s == 8 ? (char) 1 : (char) 0];
        }
        return null;
    }

    public final void z4() {
        ep7.s1(this.currentAccount).w4(0L, "BIRTHDAY_SETUP");
        z5();
        w41 K = d51.b0(this).K(R.raw.chats_infotip, on6.M0(2131753700, null), on6.M0(2131745093, null), new bm3(this, (byte) 4));
        K.j = 5000;
        K.j();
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
    public final void z5() {
        boolean z;
        tn3 tn3Var;
        fo0 fo0Var;
        boolean z2;
        boolean z3;
        o9 o9Var;
        tn3 tn3Var2;
        e45 e45Var;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        int i;
        boolean z4;
        vrc vrcVar;
        boolean z5;
        tn3 tn3Var3;
        long j;
        il0 b;
        StringBuilder sb;
        final long j2;
        final long j3;
        if (this.O1 == null || this.R1 == null || this.fragmentView == null || getParentActivity() == null) {
            return;
        }
        aq3 aq3Var = this.R1;
        final byte b2 = 0;
        String str = null;
        if (aq3Var != null) {
            try {
                ((bi9) ((ld0) aq3Var.h.getImageReceiver().q0).K).N(null);
            } catch (Exception unused) {
            }
            aq3 aq3Var2 = this.R1;
            aq3Var2.setCompact(false);
            aq3Var2.a(ztc.w0, null);
            xf0 xf0Var = aq3Var2.h;
            xf0Var.setVisibility(8);
            xf0Var.c();
        }
        byte b3 = 20;
        byte b4 = 2;
        long j4 = 0;
        final byte b5 = 1;
        if (!isInPreviewMode()) {
            byte b6 = 12;
            if (getMessagesController().x2()) {
                this.R1.setOnClickListener(new gm3(this, b6));
                this.R1.c(on6.M0(2131754696, null), on6.M0(2131754697, null), false, true);
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("SETUP_PASSKEY")) {
                this.R1.setOnClickListener(new gm3(this, b3));
                this.R1.b(m14.q(on6.M0(2131747236, null), this.R1.c, new lm3(this, b6)), on6.M0(2131747237, null));
                this.R1.setOnCloseListener(new gm3(this, (byte) 25));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().A3.contains("PREMIUM_GRACE")) {
                this.R1.setOnClickListener(new gm3(this, (byte) 26));
                this.R1.b(m14.q(on6.M0(2131749227, null), this.R1.c, new lm3(this, b6)), on6.M0(2131749231, null));
                this.R1.setOnCloseListener(new gm3(this, (byte) 27));
            } else if (this.b3 == 0 && this.d3 == 0 && getMessagesController().C3 != null) {
                final TLRPC.TL_pendingSuggestion tL_pendingSuggestion = getMessagesController().C3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_pendingSuggestion.title.text);
                ug7.b(spannableStringBuilder, tL_pendingSuggestion.title.entities, false, false, true, true, 0);
                Spannable H5 = ug7.H5(m14.m(spannableStringBuilder, this.R1.c.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.title.entities, this.R1.c.getPaint().getFontMetricsInt(), false);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_pendingSuggestion.description.text);
                ug7.b(spannableStringBuilder2, tL_pendingSuggestion.description.entities, false, false, true, true, 0);
                this.R1.b(H5, ug7.H5(m14.m(spannableStringBuilder2, this.R1.d.getPaint().getFontMetricsInt(), false, null, 0), tL_pendingSuggestion.description.entities, this.R1.d.getPaint().getFontMetricsInt(), false));
                this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: wm3
                    public final /* synthetic */ bp3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b2;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        bp3 bp3Var = this.b;
                        switch (b7) {
                            case 0:
                                l21.u(bp3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                bp3Var.t4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
                this.R1.setOnCloseListener(new View.OnClickListener(this) { // from class: wm3
                    public final /* synthetic */ bp3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b5;
                        TLRPC.TL_pendingSuggestion tL_pendingSuggestion2 = tL_pendingSuggestion;
                        bp3 bp3Var = this.b;
                        switch (b7) {
                            case 0:
                                l21.u(bp3Var.getParentActivity(), tL_pendingSuggestion2.url);
                                break;
                            default:
                                bp3Var.t4(tL_pendingSuggestion2);
                                break;
                        }
                    }
                });
            } else {
                if (this.b3 == 0 && this.d3 == 0 && ep7.s1(this.currentAccount).A3.contains("STARS_SUBSCRIPTION_LOW_BALANCE")) {
                    afb v = afb.v(this.currentAccount, false);
                    ArrayList arrayList = v.z;
                    if (!arrayList.isEmpty()) {
                        long j5 = -v.f.amount;
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) arrayList.get(i2);
                            long j6 = j4;
                            long n = gl3.n(starsSubscription.peer);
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
                            afb v2 = afb.v(this.currentAccount, false);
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
                                    long n2 = gl3.n(starsSubscription2.peer);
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
                                            sb2.append(muc.r(X1));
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
                            this.R1.setOnClickListener(new View.OnClickListener() { // from class: xm3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    bp3 bp3Var = bp3.this;
                                    new ugb(bp3Var.getParentActivity(), bp3Var.getResourceProvider(), j2, 2, sb3, new bm3(bp3Var, (byte) 21), j3).show();
                                }
                            });
                            aq3 aq3Var3 = this.R1;
                            long j8 = j2 - v2.f.amount;
                            if (j8 > j) {
                                j2 = j8;
                            }
                            aq3Var3.b(fhb.j1(false, on6.K("StarsSubscriptionExpiredHintTitle2", (int) j2, ',', sb3), 0.72f, null), on6.M0(2131744513, null));
                            this.R1.setOnCloseListener(new gm3(this, (byte) 13));
                        }
                        if (this.b3 != 0 && this.d3 == j && !getMessagesController().O3() && (b = kl0.a(this.currentAccount).b()) != null && !b.c.isEmpty() && !getMessagesController().B3.contains("BIRTHDAY_CONTACTS_TODAY")) {
                            il0 b7 = kl0.a(this.currentAccount).b();
                            ArrayList arrayList3 = b7.c;
                            this.R1.setOnClickListener(new tj3(this, b7, (byte) 6));
                            this.R1.a(this.currentAccount, arrayList3);
                            this.R1.b(m14.q(cm.Q2(arrayList3.size() == 1 ? on6.a0(null, null, 2131753692, muc.l((TLRPC.User) arrayList3.get(0))) : on6.G(arrayList3.size(), "BirthdayTodayMultipleTitle", new Object[0]), j6c.C6, 2, null, null), this.R1.c, new lm3(this, b6)), on6.a0(null, null, arrayList3.size() == 1 ? 2131753693 : 2131753696, new Object[0]));
                            this.R1.setOnCloseListener(new gm3(this, (byte) 14));
                            afb.v(this.currentAccount, false).U();
                        } else if (this.b3 != 0 && this.d3 == j && ep7.s1(this.currentAccount).A3.contains("BIRTHDAY_SETUP") && getMessagesController().Y1(getUserConfig().e()) != null && getMessagesController().Y1(getUserConfig().e()).birthday == null) {
                            gz2.r(this.currentAccount).D(false);
                            this.R1.setOnClickListener(new gm3(this, (byte) 15));
                            this.R1.b(m14.q(on6.M0(2131753698, null), this.R1.c, new lm3(this, b6)), on6.a0(null, null, 2131753699, new Object[0]));
                            this.R1.setOnCloseListener(new gm3(this, (byte) 16));
                        } else if (!((ep7.s1(this.currentAccount).N3() && this.b3 == 0 && this.d3 == j) ? ep7.s1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                            this.R1.setOnClickListener(new p20((byte) 3));
                            this.R1.b(m14.m(cm.Q2(on6.M0(2131749405, null), j6c.C6, 2, null, null), null, false, null, 0), on6.a0(null, null, 2131753318, new Object[0]));
                            this.R1.setOnCloseListener(new gm3(this, (byte) 17));
                        } else if (!ep7.s1(this.currentAccount).N3() && this.b3 == 0 && this.d3 == j && ep7.s1(this.currentAccount).A3.contains("PREMIUM_RESTORE") && !getUserConfig().p() && l47.d0(this.currentAccount).i0(false) != null) {
                            this.R1.setOnClickListener(new gm3(this, (byte) 18));
                            this.R1.b(cm.Q2(on6.a0(null, null, 2131745667, l47.d0(this.currentAccount).i0(false)), j6c.C6, 2, null, null), on6.M0(2131745668, null));
                        } else if (ep7.s1(this.currentAccount).N3() || this.b3 != 0 || this.d3 != j || ((!(ep7.s1(this.currentAccount).A3.contains("PREMIUM_UPGRADE") && getUserConfig().p()) && (!ep7.s1(this.currentAccount).A3.contains("PREMIUM_ANNUAL") || getUserConfig().p())) || (!ztc.h(this.currentAccount).p() ? l47.d0(this.currentAccount).i0(false) == null : g31.b() || l47.d0(this.currentAccount).i0(true) == null))) {
                            if (this.T1 != null && this.U1 != null) {
                                if (r0.longValue() / this.U1.longValue() < 0.3f) {
                                    ep7.e1().edit().remove("cache_hint_showafter").remove("cache_hint_period").apply();
                                } else if (System.currentTimeMillis() > ep7.e1().getLong("cache_hint_showafter", j)) {
                                    this.R1.setOnClickListener(new gm3(this, (byte) 22));
                                    this.R1.b(cm.Q2(on6.a0(null, null, 2131752007, cm.j0(this.T1.longValue(), false, false)), j6c.C6, 2, null, null), on6.M0(2131752008, null));
                                }
                            }
                            if (this.b3 == 0 && this.d3 == 0 && getUserConfig().f() != null && ((getUserConfig().f().photo == null || (getUserConfig().f().photo instanceof TLRPC.TL_userProfilePhotoEmpty)) && ep7.s1(this.currentAccount).A3.contains("USERPIC_SETUP"))) {
                                this.R1.setOnClickListener(new gm3(this, (byte) 23));
                                this.R1.h.setVisibility(0);
                                ld0 ld0Var = new ld0((f6c) null);
                                ld0Var.setBounds(0, 0, cm.M(36.0f), cm.M(36.0f));
                                long e = getUserConfig().e();
                                ld0Var.A = true;
                                ld0Var.b = true;
                                ld0Var.c = false;
                                int i5 = j6c.j8[ld0.d(e)];
                                f6c f6cVar = ld0Var.z;
                                ld0Var.d = j6c.u0(i5, f6cVar);
                                ld0Var.e = j6c.u0(j6c.k8[ld0.d(e)], f6cVar);
                                ld0Var.n = (byte) 0;
                                ld0Var.m = false;
                                ld0.a("", "", "", ld0Var.q);
                                ld0Var.K = getParentActivity().getResources().getDrawable(R.drawable.filled_profile_photo_20);
                                this.R1.h.setImageDrawable(ld0Var);
                                this.R1.b(m14.q(on6.M0(2131748986, null), this.R1.c, new lm3(this, b6)), on6.M0(2131748985, null));
                                this.R1.setOnCloseListener(new gm3(this, (byte) 24));
                            } else if (this.b3 == 0 && this.d3 == 0 && org.telegram.messenger.a.a != null) {
                                for (String str2 : ep7.s1(this.currentAccount).A3) {
                                    org.telegram.messenger.a.a.getClass();
                                }
                            }
                        } else {
                            this.F3 = ep7.s1(this.currentAccount).A3.contains("PREMIUM_UPGRADE");
                            this.R1.setOnClickListener(new gm3(this, (byte) 21));
                            this.R1.b(cm.Q2(on6.a0(null, null, this.F3 ? 2131745538 : 2131743328, l47.d0(this.currentAccount).i0(false)), j6c.C6, 2, null, null), on6.M0(this.F3 ? 2131743331 : 2131745539, null));
                        }
                    } else if (!v.A) {
                        v.A = true;
                        TL_stars.TL_getStarsSubscriptions tL_getStarsSubscriptions = new TL_stars.TL_getStarsSubscriptions();
                        tL_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
                        tL_getStarsSubscriptions.missing_balance = true;
                        tL_getStarsSubscriptions.offset = "";
                        ConnectionsManager.getInstance(v.a).sendRequest(tL_getStarsSubscriptions, new deb(v, b4));
                    }
                }
                j = 0;
                if (this.b3 != 0) {
                }
                if (this.b3 != 0) {
                }
                if (!((ep7.s1(this.currentAccount).N3() && this.b3 == 0 && this.d3 == j) ? ep7.s1(this.currentAccount).A3.contains("PREMIUM_CHRISTMAS") : false)) {
                }
            }
            z = true;
            tn3Var = this.K3;
            fo0Var = this.b;
            if ((tn3Var != null && tn3Var.c()) || fo0Var.f) {
                z = false;
            }
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null && this.O1 != null) {
                z4 = isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0 && !getMessagesController().R1().b.isEmpty() && ((tn3Var3 = this.K3) == null || !tn3Var3.c()) && !fo0Var.f;
                if (z4) {
                    if (this.S1 == null) {
                        vrc vrcVar2 = new vrc(getParentActivity());
                        this.S1 = vrcVar2;
                        this.O1.addView(vrcVar2);
                    }
                    vrc vrcVar3 = this.S1;
                    int i6 = this.currentAccount;
                    TextView textView = vrcVar3.c;
                    TextView textView2 = vrcVar3.b;
                    ArrayList arrayList4 = ep7.s1(i6).R1().b;
                    urc urcVar = vrcVar3.d;
                    urcVar.setText(on6.M0(2131743432, null));
                    urcVar.a(false, false);
                    urc urcVar2 = vrcVar3.e;
                    urcVar2.setText(on6.M0(2131743422, null));
                    urcVar2.a(false, false);
                    if (arrayList4 != null) {
                        if (arrayList4.size() == 1) {
                            rrc rrcVar = (rrc) arrayList4.get(0);
                            boolean z6 = rrcVar.a;
                            String str3 = rrcVar.f;
                            textView2.setText(on6.M0(z6 ? 2131743412 : 2131743413, null));
                            String valueOf = String.valueOf(rrcVar.e);
                            if (!TextUtils.isEmpty(str3) && !valueOf.isEmpty()) {
                                valueOf = valueOf.concat(", ");
                            }
                            String i7 = y40.i(valueOf, str3);
                            if (rrcVar.a) {
                                textView.setText(on6.a0(null, null, 2131743414, "@" + gl3.s(rrcVar.c), i7));
                                z5 = true;
                            } else {
                                textView.setText(on6.a0(null, null, 2131743415, i7));
                                z5 = false;
                            }
                            urcVar.setOnClickListener(new zn1(this, z5, i6, arrayList4));
                            urcVar2.setOnClickListener(new ve((Object) vrcVar3, i6, (Object) arrayList4, (byte) 20));
                        } else if (arrayList4.size() > 1) {
                            textView2.setText(on6.M0(2131743413, null));
                            String str4 = ((rrc) arrayList4.get(0)).f;
                            int i8 = 1;
                            while (true) {
                                if (i8 >= arrayList4.size()) {
                                    str = str4;
                                    break;
                                } else if (!TextUtils.equals(str4, ((rrc) arrayList4.get(i8)).f)) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (str == null) {
                                textView.setText(on6.G(arrayList4.size(), "UnconfirmedAuthMultiple", new Object[0]));
                            } else {
                                textView.setText(on6.G(arrayList4.size(), "UnconfirmedAuthMultipleFrom", str));
                            }
                        }
                    }
                    z5 = false;
                    urcVar.setOnClickListener(new zn1(this, z5, i6, arrayList4));
                    urcVar2.setOnClickListener(new ve((Object) vrcVar3, i6, (Object) arrayList4, (byte) 20));
                }
                vrcVar = this.S1;
                if (vrcVar != null) {
                    this.O1.j(vrcVar, z4, true);
                }
            }
            if (this.fragmentView == null || this.O1 == null) {
                return;
            }
            if (!isInPreviewMode() && this.b3 == 0 && this.d3 == 0 && this.W0 == 0) {
                i45 giftAuctionsController = getGiftAuctionsController();
                if (!giftAuctionsController.d) {
                    SharedPreferences sharedPreferences = giftAuctionsController.getMessagesController().d4;
                    if (System.currentTimeMillis() - (sharedPreferences != null ? sharedPreferences.getLong("lastGiftAuctionTimeUpdate", 0L) : 0L) < 86400000) {
                        giftAuctionsController.d = true;
                        TL_payments.TL_getStarGiftActiveAuctions tL_getStarGiftActiveAuctions = new TL_payments.TL_getStarGiftActiveAuctions();
                        ArrayList arrayList5 = new ArrayList();
                        LongSparseArray longSparseArray = giftAuctionsController.b;
                        int size = longSparseArray.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            f45 f45Var = (f45) longSparseArray.valueAt(i9);
                            e45 e45Var2 = f45Var.b;
                            if (e45Var2 != null && !e45Var2.f() && (tL_starGiftAuctionState = (e45Var = f45Var.b).f) != null && (i = e45Var.e.bid_date) > 0) {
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
                            j9 = l47.r(l47.r(j9, l.longValue() & 4294967295L), l.longValue() >> 32);
                        }
                        tL_getStarGiftActiveAuctions.hash = j9;
                        z2 = false;
                        giftAuctionsController.getConnectionsManager().sendRequestTyped(tL_getStarGiftActiveAuctions, new tc(0 == true ? 1 : 0), new k25((Object) giftAuctionsController, (byte) 1));
                        if (!giftAuctionsController.c.isEmpty() && (((tn3Var2 = this.K3) == null || !tn3Var2.c()) && !fo0Var.f)) {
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
        tn3Var = this.K3;
        fo0Var = this.b;
        if (tn3Var != null) {
            z = false;
            this.O1.j(this.R1, z, true);
            S2(true);
            if (this.fragmentView != null) {
                if (isInPreviewMode()) {
                }
                if (z4) {
                }
                vrcVar = this.S1;
                if (vrcVar != null) {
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

    @Override // hv6
    public final void J() {
    }
}
